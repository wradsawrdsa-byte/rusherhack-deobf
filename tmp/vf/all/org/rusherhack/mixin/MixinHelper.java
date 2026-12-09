package org.rusherhack.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10017;
import net.minecraft.class_1011;
import net.minecraft.class_10209;
import net.minecraft.class_10255;
import net.minecraft.class_11659;
import net.minecraft.class_11743;
import net.minecraft.class_11954;
import net.minecraft.class_12197;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1452;
import net.minecraft.class_1657;
import net.minecraft.class_1659;
import net.minecraft.class_1735;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_20;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2394;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2596;
import net.minecraft.class_2598;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_3545;
import net.minecraft.class_3695;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4068;
import net.minecraft.class_408;
import net.minecraft.class_4184;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_4604;
import net.minecraft.class_5481;
import net.minecraft.class_5684;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_639;
import net.minecraft.class_640;
import net.minecraft.class_642;
import net.minecraft.class_703;
import net.minecraft.class_7172;
import net.minecraft.class_742;
import net.minecraft.class_744;
import net.minecraft.class_746;
import net.minecraft.class_765;
import net.minecraft.class_8000;
import net.minecraft.class_8685;
import net.minecraft.class_9145;
import net.minecraft.class_9323;
import net.minecraft.class_9334;
import net.minecraft.class_9779;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_303.class_7590;
import net.minecraft.class_338.class_12233;
import net.minecraft.class_7172.class_7174;
import net.minecraft.class_7172.class_7277;
import net.minecraft.class_7172.class_7303;
import net.minecraft.class_758.class_4596;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4fc;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinOptions;
import org.rusherhack.client.api.events.client.chat.EventChatCommand;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.input.EventMouse$Move;
import org.rusherhack.client.api.events.client.input.EventMouse$Scroll;
import org.rusherhack.client.api.events.client.screen.EventResizeDisplay;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.network.EventPlayerConnection$Action;
import org.rusherhack.client.api.events.player.EventMove$FallOnBlock;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.player.EventTravel$Action;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity$Armor;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts$Part;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag$Check;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.events.render.EventRenderScreen$Background;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.events.world.EventChunk$Unload;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.C_6C712C;
import org.rusherhack.client.impl.C_7A0C66;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.C_DBFDE9;
import org.rusherhack.client.impl.Enum_3B2FE6;
import org.rusherhack.client.impl.Module_15DF97;
import org.rusherhack.client.impl.Module_3FE478;
import org.rusherhack.client.impl.Module_43DA93;
import org.rusherhack.client.impl.Module_474312;
import org.rusherhack.client.impl.Module_8756DD;
import org.rusherhack.client.impl.Module_8B4286;
import org.rusherhack.client.impl.Module_A5BC58;
import org.rusherhack.client.impl.Module_ADEFEA;
import org.rusherhack.client.impl.Module_CC6D98;
import org.rusherhack.client.impl.Module_DDD435;
import org.rusherhack.client.impl.events.game.C_107C0D;
import org.rusherhack.client.impl.events.game.C_3EE415;
import org.rusherhack.client.impl.events.game.C_517463;
import org.rusherhack.client.impl.events.game.C_65EBA6;
import org.rusherhack.client.impl.events.game.C_661859;
import org.rusherhack.client.impl.events.game.C_7701DF;
import org.rusherhack.client.impl.events.game.C_778CDE;
import org.rusherhack.client.impl.events.game.C_7F95E1;
import org.rusherhack.client.impl.events.game.C_830321;
import org.rusherhack.client.impl.events.game.C_8FBDD2;
import org.rusherhack.client.impl.events.game.C_B475E8;
import org.rusherhack.client.impl.events.game.C_BBF07A;
import org.rusherhack.client.impl.events.game.C_DAC10A;
import org.rusherhack.client.impl.events.game.C_E8E57D;
import org.rusherhack.client.impl.events.game.C_EA0288;
import org.rusherhack.client.impl.events.game.C_F3E832;
import org.rusherhack.client.impl.events.game.C_F85F1A;
import org.rusherhack.client.impl.events.game.C_FE5CEA;
import org.rusherhack.client.impl.events.game.Enum_8A3BC9;
import org.rusherhack.client.impl.events.game.Enum_E21A9E;
import org.rusherhack.client.impl.events.game.render.C_3B33FE;
import org.rusherhack.client.impl.events.game.render.C_482E1A;
import org.rusherhack.client.impl.events.game.render.C_6180E0;
import org.rusherhack.client.impl.events.game.render.C_68C14B;
import org.rusherhack.client.impl.events.game.render.C_6D9C63;
import org.rusherhack.client.impl.events.game.render.C_70260F;
import org.rusherhack.client.impl.events.game.render.C_763167;
import org.rusherhack.client.impl.events.game.render.C_7CAB7A;
import org.rusherhack.client.impl.events.game.render.C_AFA953;
import org.rusherhack.client.impl.events.game.render.C_C4FD03;
import org.rusherhack.client.impl.events.game.render.C_DBF8AA;
import org.rusherhack.client.impl.events.game.render.C_E4FEAC;
import org.rusherhack.client.impl.events.game.render.C_EECB6D;
import org.rusherhack.client.impl.events.game.render.C_F6DCC9;
import org.rusherhack.client.impl.events.game.render.Enum_9629E1;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.client.impl.render.C_95F83B;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

public final class MixinHelper implements Globals {
   private static boolean ǻ;
   private static final boolean Ŭ;
   private static boolean Ѱ;
   public static boolean ϒ;
   private static class_1297 պ;
   private static final HashMap<String, class_3545<Runnable, Runnable>> б;
   private static boolean Մ;
   private static double П;
   private static double ҹ;
   private static double ζ;
   public static Color Ў;
   public static boolean ǖ;
   private static class_1297 Ε;
   private static float ԏ;
   private static boolean ǿ;
   private static boolean Ŕ;
   private static float ȏ;
   private static boolean ȭ;
   private static String[] ӳ;
   private static final long a = C_D10D50.a(2438389824165003956L, 6683177084896148168L, MethodHandles.lookup().lookupClass()).a(135488811005380L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[650];
   private static final String[] i = new String[650];
   private static final String gPJN = "803cc37e68e9bdab3d82a87d802b6b4114816b03";

   public static void onEntityFallOnBlock(class_1297 var0, class_2248 var1) {
      long var2 = a ^ 55004120467052L;
      if (c<"Á">(var0, c<"O">(c<"Y">(-2935286300837598047L, var2), -2906149631817642629L, var2), -2912075099703284650L, var2)) {
         EventMove$FallOnBlock var5 = new EventMove$FallOnBlock(
            var1, c<"Á">(c<"O">(c<"Y">(-2935286300837598047L, var2), -2906149631817642629L, var2), -2900717299421249063L, var2)
         );
         c<"Á">(c<"Y">(-2920646620722650904L, var2), var5, c<"Y">(-2905415673585881776L, var2), -2908654107717709676L, var2);
         c<"Á">(
            c<"O">(c<"Y">(-2935286300837598047L, var2), -2906149631817642629L, var2), c<"Á">(var5, -2907181704962568320L, var2), -2911947773074960920L, var2
         );
      }
   }

   public static void onEntityStep(class_1297 param0, double param1, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 20360472589784
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 7264558229964241273
      // 0c: lload 4
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 13: astore 6
      // 15: aload 0
      // 16: astore 7
      // 18: aload 7
      // 1a: aload 6
      // 1c: ifnonnull 49
      // 1f: instanceof net/minecraft/class_1309
      // 22: ifeq 7c
      // 25: goto 36
      // 28: ldc2_w 7217800359361255286
      // 2b: lload 4
      // 2d: pop2
      // 2e: pop2
      // 2f: checkcast java/lang/MatchException
      // 32: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 35: athrow
      // 36: aload 7
      // 38: goto 49
      // 3b: ldc2_w 7217800359361255286
      // 3e: lload 4
      // 40: pop2
      // 41: pop2
      // 42: checkcast java/lang/MatchException
      // 45: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 48: athrow
      // 49: checkcast net/minecraft/class_1309
      // 4c: astore 0
      // 4d: ldc2_w 7260901961813332828
      // 50: lload 4
      // 52: pop2
      // 53: pop2
      // 54: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 57: new org/rusherhack/client/impl/events/game/C_6BC624
      // 5a: dup
      // 5b: aload 0
      // 5c: dload 1
      // 5d: d2f
      // 5e: invokespecial org/rusherhack/client/impl/events/game/C_6BC624.<init> (Lnet/minecraft/class_1309;F)V
      // 61: iload 3
      // 62: ldc2_w 7236231680099714030
      // 65: lload 4
      // 67: pop2
      // 68: pop2
      // 69: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 6c: ldc2_w 7212025510907536160
      // 6f: lload 4
      // 71: pop2
      // 72: pop2
      // 73: checkcast org/rusherhack/core/event/stage/Stage
      // 76: checkcast org/rusherhack/core/event/type/Event
      // 79: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 7c: return
   }

   public static boolean shouldTridentBoost() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 96297134105374
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -5614123787819913281
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 2
      // 12: ldc2_w -5552371751978404033
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_474312.μ Lorg/rusherhack/client/impl/Module_474312;
      // 1b: ldc2_w -5554815864125124418
      // 1e: lload 0
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 2
      // 25: ifnonnull a1
      // 28: ifeq 9d
      // 2b: goto 3b
      // 2e: ldc2_w -5553921033197665872
      // 31: lload 0
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w -5552371751978404033
      // 3e: lload 0
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_474312.μ Lorg/rusherhack/client/impl/Module_474312;
      // 44: ldc2_w -5554709811639878490
      // 47: lload 0
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_474312.җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w -5554378723668914919
      // 50: lload 0
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w -5549057682673176173
      // 5c: lload 0
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: aload 2
      // 63: ifnonnull a1
      // 66: goto 76
      // 69: ldc2_w -5553921033197665872
      // 6c: lload 0
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/MatchException
      // 72: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 75: athrow
      // 76: ifeq 9d
      // 79: goto 89
      // 7c: ldc2_w -5553921033197665872
      // 7f: lload 0
      // 80: pop2
      // 81: pop2
      // 82: checkcast java/lang/MatchException
      // 85: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 88: athrow
      // 89: bipush 5
      // 8a: bipush 2
      // 8b: ishr
      // 8c: dup
      // 8d: dup
      // 8e: pop2
      // 8f: ireturn
      // 90: ldc2_w -5553921033197665872
      // 93: lload 0
      // 94: pop2
      // 95: pop2
      // 96: checkcast java/lang/MatchException
      // 99: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9c: athrow
      // 9d: bipush 0
      // 9e: bipush 1
      // 9f: dup
      // a0: pop2
      // a1: ireturn
   }

   public static void sendPacket(class_2596<?> param0, CallbackInfo param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 26192331237484
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8747363140939654349
      // 0b: lload 3
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: astore 6
      // 16: aload 6
      // 18: ifnull 71
      // 1b: ldc2_w 8738075631181857441
      // 1e: lload 3
      // 1f: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 5
      // 26: ifnonnull 65
      // 29: goto 36
      // 2c: ldc2_w 8763655752092945090
      // 2f: lload 3
      // 30: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: ldc2_w 8767221609660818299
      // 39: lload 3
      // 3a: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ifnull 71
      // 42: goto 4f
      // 45: ldc2_w 8763655752092945090
      // 48: lload 3
      // 49: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: ldc2_w 8738075631181857441
      // 52: lload 3
      // 53: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: goto 65
      // 5b: ldc2_w 8763655752092945090
      // 5e: lload 3
      // 5f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: ldc2_w 8764288780702289331
      // 68: lload 3
      // 69: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: ifnonnull 7c
      // 71: return
      // 72: ldc2_w 8763655752092945090
      // 75: lload 3
      // 76: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: iload 2
      // 7d: ifeq 96
      // 80: ldc2_w 8748947250040847167
      // 83: lload 3
      // 84: invokedynamic Y (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: goto 9f
      // 8c: ldc2_w 8763655752092945090
      // 8f: lload 3
      // 90: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: ldc2_w 8767881763173761872
      // 99: lload 3
      // 9a: invokedynamic Y (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: astore 2
      // a0: new org/rusherhack/client/api/events/network/EventPacket$Send
      // a3: dup
      // a4: aload 6
      // a6: invokespecial org/rusherhack/client/api/events/network/EventPacket$Send.<init> (Lnet/minecraft/class_2596;)V
      // a9: astore 0
      // aa: ldc2_w 8752713490348052200
      // ad: lload 3
      // ae: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: aload 0
      // b4: aload 2
      // b5: ldc2_w 8764646625295990420
      // b8: lload 3
      // b9: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: aload 0
      // bf: ldc2_w 8765520732790184916
      // c2: lload 3
      // c3: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: ifeq e2
      // cb: aload 1
      // cc: ldc2_w 8747928805257816547
      // cf: lload 3
      // d0: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: goto e2
      // d8: ldc2_w 8763655752092945090
      // db: lload 3
      // dc: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: athrow
      // e2: return
   }

   public static void Ϯ(CallbackInfoReturnable<Float> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 18940951137011
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2016458721533544018
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 2017360988780980765
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 1b: ldc2_w 1946701589650389331
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 3
      // 25: ifnonnull 72
      // 28: ifeq 99
      // 2b: goto 3b
      // 2e: ldc2_w 1946052645034420317
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w 2017360988780980765
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 44: ldc2_w 1958719844301688450
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_15DF97.Щ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 1947709344412378356
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w 1950216826437654654
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: goto 72
      // 65: ldc2_w 1946052645034420317
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/MatchException
      // 6e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71: athrow
      // 72: ifeq 99
      // 75: aload 0
      // 76: fconst_1
      // 77: ldc2_w 1948830847797597181
      // 7a: lload 1
      // 7b: pop2
      // 7c: pop2
      // 7d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 80: ldc2_w 1954138853595889509
      // 83: lload 1
      // 84: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: goto 99
      // 8c: ldc2_w 1946052645034420317
      // 8f: lload 1
      // 90: pop2
      // 91: pop2
      // 92: checkcast java/lang/MatchException
      // 95: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 98: athrow
      // 99: return
   }

   public static void spawnItemParticles(class_1799 var0, CallbackInfo var1) {
      long var2 = a ^ 41511734490600L;
      long var10001 = 2660817232165683406L;
      class_9323 var10000 = var0.method_57353();
      var10001 = 2618957110957092365L;
      long var10002 = 2619791284607345584L;
      if (var10000.method_57832(class_9334.field_50075)) {
         C_7CAB7A var6 = new C_7CAB7A();

         try {
            long var7 = 2662701160126632812L;
            var10002 = 2663258538339494371L;
            C_D4316F.Վ.post(var6);
            var10001 = 2603450817141704272L;
            if (var6.isCancelled()) {
               c<"Á">(var1, 2657916480945255527L, var2);
            }
         } catch (MatchException var5) {
            var10001 = 2601656076338616134L;
            throw a(var5);
         }
      }
   }

   public static void onScreenInit(class_437 param0, List<class_4068> param1, int param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 42138995049175
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 1
      // 0b: astore 0
      // 0c: astore 1
      // 0d: ldc2_w -3179591986428506506
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 17: new org/rusherhack/client/api/events/client/screen/EventScreen$BuildButtons
      // 1a: dup
      // 1b: aload 1
      // 1c: aload 0
      // 1d: invokespecial org/rusherhack/client/api/events/client/screen/EventScreen$BuildButtons.<init> (Lnet/minecraft/class_437;Ljava/util/List;)V
      // 20: astore 0
      // 21: astore 6
      // 23: aload 6
      // 25: ifnonnull 74
      // 28: iload 3
      // 29: ifeq 75
      // 2c: goto 3d
      // 2f: ldc2_w -3231908907433418631
      // 32: lload 4
      // 34: pop2
      // 35: pop2
      // 36: checkcast java/lang/MatchException
      // 39: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3c: athrow
      // 3d: ldc2_w -3184938792465554349
      // 40: lload 4
      // 42: pop2
      // 43: pop2
      // 44: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 47: aload 0
      // 48: iload 2
      // 49: ldc2_w -3214595382496643871
      // 4c: lload 4
      // 4e: pop2
      // 4f: pop2
      // 50: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 53: ldc2_w -3235424932551044049
      // 56: lload 4
      // 58: pop2
      // 59: pop2
      // 5a: checkcast org/rusherhack/core/event/stage/Stage
      // 5d: checkcast org/rusherhack/core/event/type/Event
      // 60: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 63: goto 74
      // 66: ldc2_w -3231908907433418631
      // 69: lload 4
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast java/lang/MatchException
      // 70: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 73: athrow
      // 74: return
      // 75: new org/rusherhack/client/api/events/client/screen/EventScreen$Initialize
      // 78: dup
      // 79: aload 1
      // 7a: invokespecial org/rusherhack/client/api/events/client/screen/EventScreen$Initialize.<init> (Lnet/minecraft/class_437;)V
      // 7d: astore 3
      // 7e: ldc2_w -3184938792465554349
      // 81: lload 4
      // 83: pop2
      // 84: pop2
      // 85: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 88: aload 3
      // 89: iload 2
      // 8a: ldc2_w -3214595382496643871
      // 8d: lload 4
      // 8f: pop2
      // 90: pop2
      // 91: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 94: ldc2_w -3235424932551044049
      // 97: lload 4
      // 99: pop2
      // 9a: pop2
      // 9b: checkcast org/rusherhack/core/event/stage/Stage
      // 9e: checkcast org/rusherhack/core/event/type/Event
      // a1: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // a4: ldc2_w -3184938792465554349
      // a7: lload 4
      // a9: pop2
      // aa: pop2
      // ab: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // ae: aload 0
      // af: iload 2
      // b0: ldc2_w -3214595382496643871
      // b3: lload 4
      // b5: pop2
      // b6: pop2
      // b7: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // ba: ldc2_w -3235424932551044049
      // bd: lload 4
      // bf: pop2
      // c0: pop2
      // c1: checkcast org/rusherhack/core/event/stage/Stage
      // c4: checkcast org/rusherhack/core/event/type/Event
      // c7: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // ca: return
   }

   public static class_11743 getEndFlashState(class_11743 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 20286618600512
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1533728351836358881
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 1539778573028352049
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_6562B6.Ƥ Lorg/rusherhack/client/impl/Module_6562B6;
      // 1b: aload 3
      // 1c: ifnonnull 3b
      // 1f: ifnull a4
      // 22: goto 32
      // 25: ldc2_w 1563531754355320558
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast java/lang/MatchException
      // 2e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 31: athrow
      // 32: ldc2_w 1539778573028352049
      // 35: lload 1
      // 36: pop2
      // 37: pop2
      // 38: getstatic org/rusherhack/client/impl/Module_6562B6.Ƥ Lorg/rusherhack/client/impl/Module_6562B6;
      // 3b: ldc2_w 1564738642605553632
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 44: aload 3
      // 45: ifnonnull 92
      // 48: ifeq a4
      // 4b: goto 5b
      // 4e: ldc2_w 1563531754355320558
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: checkcast java/lang/MatchException
      // 57: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5a: athrow
      // 5b: ldc2_w 1539778573028352049
      // 5e: lload 1
      // 5f: pop2
      // 60: pop2
      // 61: getstatic org/rusherhack/client/impl/Module_6562B6.Ƥ Lorg/rusherhack/client/impl/Module_6562B6;
      // 64: ldc2_w 1552410566312184483
      // 67: lload 1
      // 68: pop2
      // 69: pop2
      // 6a: getfield org/rusherhack/client/impl/Module_6562B6.ϳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6d: ldc2_w 1564055415592888903
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 76: checkcast java/lang/Boolean
      // 79: ldc2_w 1559244478967338701
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 82: goto 92
      // 85: ldc2_w 1563531754355320558
      // 88: lload 1
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast java/lang/MatchException
      // 8e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 91: athrow
      // 92: ifeq a4
      // 95: aconst_null
      // 96: areturn
      // 97: ldc2_w 1563531754355320558
      // 9a: lload 1
      // 9b: pop2
      // 9c: pop2
      // 9d: checkcast java/lang/MatchException
      // a0: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a3: athrow
      // a4: aload 0
      // a5: areturn
   }

   public static boolean isUsingPortalGui() {
      long var0 = a ^ 121906276044142L;
      long var10000 = -7167361013292568240L;
      long var10001 = -7162573689863455026L;
      return Module_3FE478.Ѝ.isToggled();
   }

   public static void onContainerClose(CallbackInfoReturnable<Boolean> var0) {
      long var1 = a ^ 85943448940468L;
      CallbackInfoReturnable var3 = var0;
      C_FE5CEA var5 = new C_FE5CEA();

      try {
         long var10000 = -4706336980687861456L;
         long var10002 = -4708055546462276673L;
         C_D4316F.Վ.post(var5);
         long var6 = -4720551610883761140L;
         if (var5.isCancelled()) {
            int var7 = 3 & 5;
            int var10003 = 3 & 5;
            var10002 = -4734615934068051549L;
            c<"Á">(var3, Boolean.valueOf((boolean)var7), -4730712552893605342L, var1);
         }
      } catch (MatchException var4) {
         long var10001 = -4735926977072411366L;
         throw a(var4);
      }
   }

   public static boolean shouldAddExplosionEffect() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 102628437466996
      // 06: lxor
      // 07: lstore 0
      // 08: new org/rusherhack/client/impl/events/game/render/C_B63244
      // 0b: dup
      // 0c: invokespecial org/rusherhack/client/impl/events/game/render/C_B63244.<init> ()V
      // 0f: astore 3
      // 10: ldc2_w 1043897140106744789
      // 13: lload 0
      // 14: pop2
      // 15: pop2
      // 16: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 19: ldc2_w 1040234820382325232
      // 1c: lload 0
      // 1d: pop2
      // 1e: pop2
      // 1f: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 22: aload 3
      // 23: ldc2_w 1038558077055353727
      // 26: lload 0
      // 27: pop2
      // 28: pop2
      // 29: checkcast org/rusherhack/core/event/type/Event
      // 2c: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 2f: astore 2
      // 30: aload 3
      // 31: ldc2_w 1062049270637636812
      // 34: lload 0
      // 35: pop2
      // 36: pop2
      // 37: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 3a: aload 2
      // 3b: ifnonnull 69
      // 3e: ifne 65
      // 41: goto 51
      // 44: ldc2_w 1046674583322197466
      // 47: lload 0
      // 48: pop2
      // 49: pop2
      // 4a: checkcast java/lang/MatchException
      // 4d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 50: athrow
      // 51: bipush 2
      // 52: bipush 3
      // 53: ixor
      // 54: dup
      // 55: dup
      // 56: pop2
      // 57: ireturn
      // 58: ldc2_w 1046674583322197466
      // 5b: lload 0
      // 5c: pop2
      // 5d: pop2
      // 5e: checkcast java/lang/MatchException
      // 61: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 64: athrow
      // 65: bipush 0
      // 66: bipush 1
      // 67: dup
      // 68: pop2
      // 69: ireturn
   }

   public static boolean shouldCancelBaseFeatureRendering() {
      long var0 = a ^ 121184364846239L;
      long var10000 = -3656090696575312368L;
      return ϒ;
   }

   public static void resizeDisplay() {
      long var0 = a ^ 140158701013459L;
      long var10000 = 1785829126355578711L;
      EventBus var2 = C_D4316F.Վ;
      EventResizeDisplay var10001 = new EventResizeDisplay();
      long var10002 = 1787525805025678808L;
      var2.post(var10001);
   }

   public static Object[] shouldRenderChatBackground(class_7590 param0, class_332 param1, int param2, int param3, int param4, int param5, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 37412060813897
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w 5422850424074704616
      // 010: lload 7
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 017: new org/rusherhack/client/impl/events/game/render/C_3A8199
      // 01a: dup
      // 01b: aload 1
      // 01c: aload 0
      // 01d: iload 2
      // 01e: iload 3
      // 01f: iload 4
      // 021: iload 5
      // 023: iload 6
      // 025: invokespecial org/rusherhack/client/impl/events/game/render/C_3A8199.<init> (Lnet/minecraft/class_303$class_7590;Lnet/minecraft/class_332;IIIII)V
      // 028: astore 0
      // 029: astore 9
      // 02b: ldc2_w 5427637305583484109
      // 02e: lload 7
      // 030: pop2
      // 031: pop2
      // 032: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 035: aload 0
      // 036: ldc2_w 5428188026849723970
      // 039: lload 7
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast org/rusherhack/core/event/type/Event
      // 040: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 043: bipush 3
      // 044: bipush 1
      // 045: dup
      // 046: pop2
      // 047: anewarray 4
      // 04a: bipush 1
      // 04b: dup
      // 04c: pop2
      // 04d: dup
      // 04e: bipush 3
      // 04f: bipush 3
      // 050: ixor
      // 051: bipush 1
      // 052: dup
      // 053: pop2
      // 054: aload 0
      // 055: ldc2_w 5440444552320575985
      // 058: lload 7
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 05f: aload 9
      // 061: ifnonnull 090
      // 064: ifne 08f
      // 067: goto 078
      // 06a: ldc2_w 5457227697120753895
      // 06d: lload 7
      // 06f: pop2
      // 070: pop2
      // 071: checkcast java/lang/MatchException
      // 074: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 077: athrow
      // 078: bipush 5
      // 079: bipush 2
      // 07a: ishr
      // 07b: dup
      // 07c: dup
      // 07d: pop2
      // 07e: goto 093
      // 081: ldc2_w 5457227697120753895
      // 084: lload 7
      // 086: pop2
      // 087: pop2
      // 088: checkcast java/lang/MatchException
      // 08b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08e: athrow
      // 08f: bipush 0
      // 090: bipush 1
      // 091: dup
      // 092: pop2
      // 093: ldc2_w 5455600536623432798
      // 096: lload 7
      // 098: pop2
      // 099: pop2
      // 09a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 09d: aastore
      // 09e: dup
      // 09f: bipush 1
      // 0a0: dup
      // 0a1: pop2
      // 0a2: bipush 4
      // 0a3: bipush 1
      // 0a4: dup
      // 0a5: pop2
      // 0a6: newarray 10
      // 0a8: bipush 1
      // 0a9: dup
      // 0aa: pop2
      // 0ab: dup
      // 0ac: bipush 3
      // 0ad: bipush 4
      // 0ae: iand
      // 0af: bipush 1
      // 0b0: dup
      // 0b1: pop2
      // 0b2: aload 0
      // 0b3: ldc2_w 5430568064638420062
      // 0b6: lload 7
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokevirtual org/rusherhack/client/impl/events/game/render/C_3A8199.ƥ ()I
      // 0bd: iastore
      // 0be: dup
      // 0bf: bipush 4
      // 0c0: bipush 5
      // 0c1: ixor
      // 0c2: dup_x2
      // 0c3: bipush 1
      // 0c4: dup
      // 0c5: pop2
      // 0c6: aload 0
      // 0c7: ldc2_w 5454080519446964239
      // 0ca: lload 7
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokevirtual org/rusherhack/client/impl/events/game/render/C_3A8199.Ћ ()I
      // 0d1: iastore
      // 0d2: dup
      // 0d3: bipush 2
      // 0d4: bipush 1
      // 0d5: dup
      // 0d6: pop2
      // 0d7: aload 0
      // 0d8: ldc2_w 5422344095431867654
      // 0db: lload 7
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokevirtual org/rusherhack/client/impl/events/game/render/C_3A8199.Ϙ ()I
      // 0e2: iastore
      // 0e3: dup
      // 0e4: bipush 3
      // 0e5: bipush 1
      // 0e6: dup
      // 0e7: pop2
      // 0e8: aload 0
      // 0e9: ldc2_w 5456760004576800651
      // 0ec: lload 7
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual org/rusherhack/client/impl/events/game/render/C_3A8199.Ж ()I
      // 0f3: iastore
      // 0f4: aastore
      // 0f5: dup
      // 0f6: bipush 2
      // 0f7: bipush 1
      // 0f8: dup
      // 0f9: pop2
      // 0fa: aload 0
      // 0fb: ldc2_w 5455308216920474334
      // 0fe: lload 7
      // 100: pop2
      // 101: pop2
      // 102: invokevirtual org/rusherhack/client/impl/events/game/render/C_3A8199.ӧ ()I
      // 105: ldc2_w 5441566230386222751
      // 108: lload 7
      // 10a: pop2
      // 10b: pop2
      // 10c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10f: aastore
      // 110: aload 9
      // 112: ifnull 150
      // 115: ldc2_w 5456644699279956543
      // 118: lload 7
      // 11a: pop2
      // 11b: pop2
      // 11c: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 11f: ifeq 145
      // 122: goto 133
      // 125: ldc2_w 5457227697120753895
      // 128: lload 7
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast java/lang/MatchException
      // 12f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 132: athrow
      // 133: bipush 0
      // 134: goto 146
      // 137: ldc2_w 5457227697120753895
      // 13a: lload 7
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast java/lang/MatchException
      // 141: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 144: athrow
      // 145: bipush 1
      // 146: ldc2_w 5441637409884871410
      // 149: lload 7
      // 14b: pop2
      // 14c: pop2
      // 14d: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 150: areturn
   }

   public static void onRenderBeaconBeam(CallbackInfo param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 25894475201738
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1314241640056344469
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -1309314344708728645
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_6562B6.Ƥ Lorg/rusherhack/client/impl/Module_6562B6;
      // 1b: aload 3
      // 1c: ifnonnull 54
      // 1f: ldc2_w -1351901777169461398
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 28: ifeq 61
      // 2b: goto 3b
      // 2e: ldc2_w -1353118215749198236
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w -1309314344708728645
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_6562B6.Ƥ Lorg/rusherhack/client/impl/Module_6562B6;
      // 44: goto 54
      // 47: ldc2_w -1353118215749198236
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast java/lang/MatchException
      // 50: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 53: athrow
      // 54: aload 0
      // 55: ldc2_w -1359089305985545710
      // 58: lload 1
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast org/spongepowered/asm/mixin/injection/callback/CallbackInfo
      // 5e: invokevirtual org/rusherhack/client/impl/Module_6562B6.ĩ (Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V
      // 61: return
   }

   public static boolean isUsingNoSlowSneak() {
      long var0 = a ^ 33674256210710L;
      long var10000 = 5338288786047093290L;
      long var10001 = 5393333187041498157L;
      return Module_CC6D98.Ֆ.ɜ();
   }

   public static void onRegisterPacket(class_2598 param0, class_9145 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 21451319607095
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1279052811931470954
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -1280204912820455037
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic net/minecraft/class_2598.field_11942 Lnet/minecraft/class_2598;
      // 21: aload 4
      // 23: ifnonnull 5e
      // 26: if_acmpne 54
      // 29: goto 39
      // 2c: ldc2_w -1241368241203405415
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast java/lang/MatchException
      // 35: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 38: athrow
      // 39: aload 0
      // 3a: ldc2_w -1237314798685206617
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast net/minecraft/class_9145
      // 43: invokestatic org/rusherhack/client/impl/C_21404A.ɫ (Lnet/minecraft/class_9145;)V
      // 46: return
      // 47: ldc2_w -1241368241203405415
      // 4a: lload 2
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast java/lang/MatchException
      // 50: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 53: athrow
      // 54: aload 1
      // 55: ldc2_w -1240132523178997154
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: getstatic net/minecraft/class_2598.field_11941 Lnet/minecraft/class_2598;
      // 5e: if_acmpne 7e
      // 61: aload 0
      // 62: ldc2_w -1284559777976680499
      // 65: lload 2
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_9145
      // 6b: invokestatic org/rusherhack/client/impl/C_21404A.ԏ (Lnet/minecraft/class_9145;)V
      // 6e: goto 7e
      // 71: ldc2_w -1241368241203405415
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: checkcast java/lang/MatchException
      // 7a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7d: athrow
      // 7e: return
   }

   public static int getTabListItemColor(class_315 param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 82206302655342
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4438652059014455345
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: ldc2_w -4435672313809659316
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/impl/Module_43DA93.v Lorg/rusherhack/client/impl/Module_43DA93;
      // 20: ldc2_w -4424424661780963122
      // 23: lload 2
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 29: aload 4
      // 2b: ifnonnull c4
      // 2e: ifeq b9
      // 31: goto 41
      // 34: ldc2_w -4423485431662661184
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: checkcast java/lang/MatchException
      // 3d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 40: athrow
      // 41: ldc2_w -4435672313809659316
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: getstatic org/rusherhack/client/impl/Module_43DA93.v Lorg/rusherhack/client/impl/Module_43DA93;
      // 4a: ldc2_w -4416861805401804017
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: getfield org/rusherhack/client/impl/Module_43DA93.ϑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 53: ldc2_w -4423945875207389847
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5c: checkcast java/lang/Boolean
      // 5f: ldc2_w -4427649621055798813
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 68: aload 4
      // 6a: ifnonnull c4
      // 6d: goto 7d
      // 70: ldc2_w -4423485431662661184
      // 73: lload 2
      // 74: pop2
      // 75: pop2
      // 76: checkcast java/lang/MatchException
      // 79: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7c: athrow
      // 7d: ifeq b9
      // 80: goto 90
      // 83: ldc2_w -4423485431662661184
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: checkcast java/lang/MatchException
      // 8c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8f: athrow
      // 90: ldc2_w -4435672313809659316
      // 93: lload 2
      // 94: pop2
      // 95: pop2
      // 96: getstatic org/rusherhack/client/impl/Module_43DA93.v Lorg/rusherhack/client/impl/Module_43DA93;
      // 99: ldc2_w -4429893971649913304
      // 9c: lload 2
      // 9d: pop2
      // 9e: pop2
      // 9f: getfield org/rusherhack/client/impl/Module_43DA93.ɹ Lorg/rusherhack/client/api/setting/ColorSetting;
      // a2: ldc2_w -4417893258406484898
      // a5: lload 2
      // a6: pop2
      // a7: pop2
      // a8: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // ab: ireturn
      // ac: ldc2_w -4423485431662661184
      // af: lload 2
      // b0: pop2
      // b1: pop2
      // b2: checkcast java/lang/MatchException
      // b5: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b8: athrow
      // b9: aload 1
      // ba: iload 0
      // bb: ldc2_w -4418637157722574120
      // be: lload 2
      // bf: pop2
      // c0: pop2
      // c1: invokevirtual net/minecraft/class_315.method_19344 (I)I
      // c4: ireturn
   }

   public static void onTick(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 135725410727994
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -6254782120209648485
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 3
      // 012: iload 0
      // 013: istore 4
      // 015: iload 4
      // 017: aload 3
      // 018: ifnonnull 0cc
      // 01b: ifne 09a
      // 01e: goto 02e
      // 021: ldc2_w -6212523430651962732
      // 024: lload 1
      // 025: pop2
      // 026: pop2
      // 027: checkcast java/lang/MatchException
      // 02a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02d: athrow
      // 02e: ldc2_w -6262943718250491145
      // 031: lload 1
      // 032: pop2
      // 033: pop2
      // 034: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 037: aload 3
      // 038: ifnonnull 080
      // 03b: goto 04b
      // 03e: ldc2_w -6212523430651962732
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: checkcast java/lang/MatchException
      // 047: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04a: athrow
      // 04b: ldc2_w -6199364769065050651
      // 04e: lload 1
      // 04f: pop2
      // 050: pop2
      // 051: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 054: ifnull 08c
      // 057: goto 067
      // 05a: ldc2_w -6212523430651962732
      // 05d: lload 1
      // 05e: pop2
      // 05f: pop2
      // 060: checkcast java/lang/MatchException
      // 063: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 066: athrow
      // 067: ldc2_w -6262943718250491145
      // 06a: lload 1
      // 06b: pop2
      // 06c: pop2
      // 06d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 070: goto 080
      // 073: ldc2_w -6212523430651962732
      // 076: lload 1
      // 077: pop2
      // 078: pop2
      // 079: checkcast java/lang/MatchException
      // 07c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07f: athrow
      // 080: ldc2_w -6197796167757335763
      // 083: lload 1
      // 084: pop2
      // 085: pop2
      // 086: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 089: ifnonnull 09a
      // 08c: return
      // 08d: ldc2_w -6212523430651962732
      // 090: lload 1
      // 091: pop2
      // 092: pop2
      // 093: checkcast java/lang/MatchException
      // 096: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 099: athrow
      // 09a: ldc2_w -6213058340173894498
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokestatic net/minecraft/class_10209.method_64146 ()Lnet/minecraft/class_3695;
      // 0a3: sipush 14482
      // 0a6: ldc2_w 4134751558028355214
      // 0a9: lload 1
      // 0aa: lxor
      // 0ab: pop2
      // 0ac: pop
      // 0ad: ldc_w "<enc:adb1197>"
      // 0b0: ldc2_w -6197639628274383749
      // 0b3: lload 1
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast java/lang/String
      // 0b9: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0bc: ldc2_w -6199891559178908642
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast java/lang/String
      // 0c5: invokeinterface net/minecraft/class_3695.method_15396 (Ljava/lang/String;)V 2
      // 0ca: iload 4
      // 0cc: ldc2_w -6228993224546103796
      // 0cf: lload 1
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 0d5: astore 0
      // 0d6: ldc2_w -6259565701321007426
      // 0d9: lload 1
      // 0da: pop2
      // 0db: pop2
      // 0dc: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 0df: new org/rusherhack/client/api/events/client/EventUpdate
      // 0e2: dup
      // 0e3: invokespecial org/rusherhack/client/api/events/client/EventUpdate.<init> ()V
      // 0e6: aload 0
      // 0e7: ldc2_w -6200283472499953982
      // 0ea: lload 1
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast org/rusherhack/core/event/stage/Stage
      // 0f0: checkcast org/rusherhack/core/event/type/Event
      // 0f3: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 0f6: ldc2_w -6213058340173894498
      // 0f9: lload 1
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokestatic net/minecraft/class_10209.method_64146 ()Lnet/minecraft/class_3695;
      // 0ff: ldc2_w -6230054658762032385
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: invokeinterface net/minecraft/class_3695.method_15407 ()V 1
      // 10a: return
   }

   public static void onGameShutdown() {
      long var0 = a ^ 109404630455716L;
      long var10000 = -8899409679587945918L;
      long var10001 = -8885759830466293692L;
      C_D4316F.π.a();
   }

   public static void addParticle(class_2394 var0, double var1, double var3, double var5, CallbackInfoReturnable<class_703> var7) {
      long var8 = a ^ 109694759827682L;
      CallbackInfoReturnable var11 = var7;
      C_E4FEAC var12 = new C_E4FEAC(var0, var1, var3, var5);

      try {
         long var14 = 7636300246407913062L;
         long var10002 = 7637979085947348201L;
         C_D4316F.Վ.post(var12);
         long var15 = 7578175794706369370L;
         if (var12.isCancelled()) {
            c<"Á">(var11, null, 7570282767259553140L, var8);
         }
      } catch (MatchException var10) {
         long var10001 = 7570751564301146700L;
         throw a(var10);
      }
   }

   public static void getMapDecorations(CallbackInfoReturnable<Iterable<class_20>> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 116156514603817
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -9069794345235882104
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -9063740937210661032
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_6562B6.Ƥ Lorg/rusherhack/client/impl/Module_6562B6;
      // 1b: aload 3
      // 1c: ifnonnull 54
      // 1f: ldc2_w -9016652482630377335
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 28: ifeq 61
      // 2b: goto 3b
      // 2e: ldc2_w -9017407055495106169
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w -9063740937210661032
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_6562B6.Ƥ Lorg/rusherhack/client/impl/Module_6562B6;
      // 44: goto 54
      // 47: ldc2_w -9017407055495106169
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast java/lang/MatchException
      // 50: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 53: athrow
      // 54: aload 0
      // 55: ldc2_w -9023622085484815286
      // 58: lload 1
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable
      // 5e: invokevirtual org/rusherhack/client/impl/Module_6562B6.ʀ (Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;)V
      // 61: return
   }

   public static void onRenderTooltip(class_332 var0, List<class_5684> var1, int var2, int var3, class_8000 var4, int var5, CallbackInfo var6) {
      long var7 = a ^ 2067697994412L;
      C_AFA953 var11 = new C_AFA953(var0, var1, var2, var3, var4);

      try {
         long var13 = -7226038003296506840L;
         EventBus var14 = C_D4316F.Վ;
         long var10003 = -7270972287461983078L;
         Stage var10002 = Stage.getStage(var5);
         var10003 = -7250142736191775660L;
         var14.post(var11, (Event)var10002);
         long var15 = -7249259824138340076L;
         if (var11.isCancelled()) {
            c<"Á">(var6, -7230822954669290717L, var7);
         }
      } catch (MatchException var9) {
         long var10001 = -7251124933417113598L;
         throw a(var9);
      }
   }

   public static void getBlockCollisionShape(class_2338 param0, class_2680 param1, class_3726 param2, CallbackInfoReturnable<class_265> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 104831324992440
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 2499683524495802137
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 013: astore 6
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: ldc2_w 2475622929349993107
      // 01c: lload 4
      // 01e: pop2
      // 01f: pop2
      // 020: getstatic org/rusherhack/mixin/MixinHelper.Մ Z
      // 023: ifeq 08c
      // 026: ldc2_w 2492647801665476981
      // 029: lload 4
      // 02b: pop2
      // 02c: pop2
      // 02d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 030: aload 6
      // 032: ifnonnull 07f
      // 035: goto 046
      // 038: ldc2_w 2470940160841568534
      // 03b: lload 4
      // 03d: pop2
      // 03e: pop2
      // 03f: checkcast java/lang/MatchException
      // 042: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 045: athrow
      // 046: ldc2_w 2485746338693413039
      // 049: lload 4
      // 04b: pop2
      // 04c: pop2
      // 04d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 050: ifnull 08c
      // 053: goto 064
      // 056: ldc2_w 2470940160841568534
      // 059: lload 4
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast java/lang/MatchException
      // 060: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 063: athrow
      // 064: ldc2_w 2492647801665476981
      // 067: lload 4
      // 069: pop2
      // 06a: pop2
      // 06b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 06e: goto 07f
      // 071: ldc2_w 2470940160841568534
      // 074: lload 4
      // 076: pop2
      // 077: pop2
      // 078: checkcast java/lang/MatchException
      // 07b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07e: athrow
      // 07f: ldc2_w 2482972891147785831
      // 082: lload 4
      // 084: pop2
      // 085: pop2
      // 086: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 089: ifnonnull 09b
      // 08c: return
      // 08d: ldc2_w 2470940160841568534
      // 090: lload 4
      // 092: pop2
      // 093: pop2
      // 094: checkcast java/lang/MatchException
      // 097: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09a: athrow
      // 09b: new org/rusherhack/client/impl/events/game/C_8ADD44
      // 09e: dup
      // 09f: aload 1
      // 0a0: aload 0
      // 0a1: aload 2
      // 0a2: aload 3
      // 0a3: ldc2_w 2482212009826151204
      // 0a6: lload 4
      // 0a8: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: checkcast net/minecraft/class_265
      // 0b0: invokespecial org/rusherhack/client/impl/events/game/C_8ADD44.<init> (Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_3726;Lnet/minecraft/class_265;)V
      // 0b3: astore 0
      // 0b4: ldc2_w 2496025596632323388
      // 0b7: lload 4
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 0be: aload 0
      // 0bf: ldc2_w 2496596257017130931
      // 0c2: lload 4
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast org/rusherhack/core/event/type/Event
      // 0c9: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 0cc: aload 6
      // 0ce: ifnonnull 12a
      // 0d1: aload 0
      // 0d2: ldc2_w 2481811254167830528
      // 0d5: lload 4
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 0dc: ifeq 114
      // 0df: goto 0f0
      // 0e2: ldc2_w 2470940160841568534
      // 0e5: lload 4
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast java/lang/MatchException
      // 0ec: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ef: athrow
      // 0f0: aload 3
      // 0f1: ldc2_w 2454087447856026482
      // 0f4: lload 4
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokestatic net/minecraft/class_259.method_1073 ()Lnet/minecraft/class_265;
      // 0fb: ldc2_w 2473936909157926446
      // 0fe: lload 4
      // 100: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: return
      // 106: ldc2_w 2470940160841568534
      // 109: lload 4
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast java/lang/MatchException
      // 110: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 113: athrow
      // 114: aload 3
      // 115: aload 0
      // 116: ldc2_w 2483768653784949473
      // 119: lload 4
      // 11b: pop2
      // 11c: pop2
      // 11d: invokevirtual org/rusherhack/client/impl/events/game/C_8ADD44.ы ()Lnet/minecraft/class_265;
      // 120: ldc2_w 2473936909157926446
      // 123: lload 4
      // 125: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: return
   }

   public static void multiTaskHook(int param0, CallbackInfoReturnable<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 69658742130308
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7526419984105321947
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 4
      // 013: iload 0
      // 014: aload 1
      // 015: astore 0
      // 016: istore 1
      // 017: ldc2_w -7525634336047413106
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/impl/Module_CC334E.n Lorg/rusherhack/client/impl/Module_CC334E;
      // 020: ldc2_w -7533611056607644380
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 029: aload 4
      // 02b: ifnonnull 043
      // 02e: ifne 042
      // 031: goto 041
      // 034: ldc2_w -7532575004492110806
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast java/lang/MatchException
      // 03d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 040: athrow
      // 041: return
      // 042: iload 1
      // 043: bipush -1
      // 044: bipush 1
      // 045: dup
      // 046: pop2
      // 047: aload 4
      // 049: ifnonnull 098
      // 04c: if_icmpne 07c
      // 04f: goto 05f
      // 052: ldc2_w -7532575004492110806
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: checkcast java/lang/MatchException
      // 05b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05e: athrow
      // 05f: bipush 2
      // 060: bipush 3
      // 061: ixor
      // 062: dup
      // 063: dup
      // 064: pop2
      // 065: ldc2_w -7539701352622509848
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: putstatic org/rusherhack/mixin/MixinHelper.ǿ Z
      // 06e: return
      // 06f: ldc2_w -7532575004492110806
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: checkcast java/lang/MatchException
      // 078: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07b: athrow
      // 07c: iload 1
      // 07d: aload 4
      // 07f: ifnonnull 0b9
      // 082: bipush 2
      // 083: bipush 3
      // 084: ixor
      // 085: dup
      // 086: dup
      // 087: pop2
      // 088: goto 098
      // 08b: ldc2_w -7532575004492110806
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: checkcast java/lang/MatchException
      // 094: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 097: athrow
      // 098: if_icmpne 0b8
      // 09b: bipush 3
      // 09c: bipush 4
      // 09d: iand
      // 09e: bipush 1
      // 09f: dup
      // 0a0: pop2
      // 0a1: ldc2_w -7539701352622509848
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: putstatic org/rusherhack/mixin/MixinHelper.ǿ Z
      // 0aa: return
      // 0ab: ldc2_w -7532575004492110806
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast java/lang/MatchException
      // 0b4: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b7: athrow
      // 0b8: iload 1
      // 0b9: aload 4
      // 0bb: ifnonnull 0da
      // 0be: ifne 106
      // 0c1: goto 0d1
      // 0c4: ldc2_w -7532575004492110806
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast java/lang/MatchException
      // 0cd: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d0: athrow
      // 0d1: ldc2_w -7539701352622509848
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: getstatic org/rusherhack/mixin/MixinHelper.ǿ Z
      // 0da: ifeq 106
      // 0dd: aload 0
      // 0de: bipush 5
      // 0df: bipush 3
      // 0e0: ishr
      // 0e1: bipush 1
      // 0e2: dup
      // 0e3: pop2
      // 0e4: ldc2_w -7531370338835097453
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0ed: ldc2_w -7536403923458739438
      // 0f0: lload 2
      // 0f1: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: goto 106
      // 0f9: ldc2_w -7532575004492110806
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast java/lang/MatchException
      // 102: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 105: athrow
      // 106: return
   }

   public static EventRenderFog onSetupFog(
      class_4596 var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      long var11 = a ^ 134481171135826L;
      EventRenderFog var14 = new EventRenderFog(var0, var5, var6, var7, var8, var9, var10, var1, var2, var3, var4);
      long var16 = 3191239138204539862L;
      long var10002 = 3192933430704693593L;
      C_D4316F.Վ.post(var14);
      return var14;
   }

   public static void onRenderEntityState(class_1297 var0, float var1, CallbackInfoReturnable<class_10017> var2) {
      long var3 = a ^ 30960183061025L;
      EventRenderEntity$State var6 = new EventRenderEntity$State(var0, (class_10017)c<"Á">(var2, -4905592260874145091L, var3), var1);
      long var8 = -4955391765359571803L;
      long var10002 = -4954818931521554902L;
      C_D4316F.Վ.post(var6);
   }

   public static void onHitBlock(class_2338 param0, class_2350 param1, CallbackInfoReturnable<Boolean> param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 12358119358625
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 1
      // 0b: astore 0
      // 0c: astore 1
      // 0d: ldc2_w -7950546034675659776
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 17: new org/rusherhack/client/impl/events/game/C_DB2AA1
      // 1a: dup
      // 1b: aload 1
      // 1c: aload 0
      // 1d: invokespecial org/rusherhack/client/impl/events/game/C_DB2AA1.<init> (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 20: astore 0
      // 21: astore 6
      // 23: ldc2_w -7945758884587706843
      // 26: lload 4
      // 28: pop2
      // 29: pop2
      // 2a: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 2d: aload 0
      // 2e: iload 3
      // 2f: ldc2_w -7992380918567700841
      // 32: lload 4
      // 34: pop2
      // 35: pop2
      // 36: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 39: ldc2_w -7967048867854281127
      // 3c: lload 4
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast org/rusherhack/core/event/stage/Stage
      // 43: checkcast org/rusherhack/core/event/type/Event
      // 46: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 49: aload 0
      // 4a: ldc2_w -7968980705469385959
      // 4d: lload 4
      // 4f: pop2
      // 50: pop2
      // 51: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 54: aload 6
      // 56: ifnonnull 9f
      // 59: ifeq bd
      // 5c: goto 6d
      // 5f: ldc2_w -7974785776153599473
      // 62: lload 4
      // 64: pop2
      // 65: pop2
      // 66: checkcast java/lang/MatchException
      // 69: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6c: athrow
      // 6d: aload 2
      // 6e: aload 6
      // 70: ifnonnull a3
      // 73: goto 84
      // 76: ldc2_w -7974785776153599473
      // 79: lload 4
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast java/lang/MatchException
      // 80: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 83: athrow
      // 84: ldc2_w -7944698257554911690
      // 87: lload 4
      // 89: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: goto 9f
      // 91: ldc2_w -7974785776153599473
      // 94: lload 4
      // 96: pop2
      // 97: pop2
      // 98: checkcast java/lang/MatchException
      // 9b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9e: athrow
      // 9f: ifeq bd
      // a2: aload 2
      // a3: bipush 3
      // a4: bipush 5
      // a5: iand
      // a6: dup
      // a7: dup
      // a8: pop2
      // a9: ldc2_w -7971926647503446346
      // ac: lload 4
      // ae: pop2
      // af: pop2
      // b0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // b3: ldc2_w -7976889891249867465
      // b6: lload 4
      // b8: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: return
   }

   public static boolean isSpectator(boolean param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 29229801656903
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4373015950280810778
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: iload 0
      // 13: istore 4
      // 15: ldc2_w -4351575690468289978
      // 18: lload 1
      // 19: pop2
      // 1a: pop2
      // 1b: getstatic org/rusherhack/mixin/MixinHelper.Ŭ Z
      // 1e: aload 3
      // 1f: ifnonnull 37
      // 22: ifeq 38
      // 25: goto 35
      // 28: ldc2_w -4344338398418849559
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast java/lang/MatchException
      // 31: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 34: athrow
      // 35: iload 4
      // 37: ireturn
      // 38: new org/rusherhack/client/impl/events/game/render/C_78B05A
      // 3b: dup
      // 3c: invokespecial org/rusherhack/client/impl/events/game/render/C_78B05A.<init> ()V
      // 3f: astore 0
      // 40: ldc2_w -4369353877466663741
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 49: aload 0
      // 4a: ldc2_w -4369911301049053620
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast org/rusherhack/core/event/type/Event
      // 53: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 56: aload 0
      // 57: ldc2_w -4355420722262220289
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 60: aload 3
      // 61: ifnonnull 8d
      // 64: ifeq 8b
      // 67: goto 77
      // 6a: ldc2_w -4344338398418849559
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast java/lang/MatchException
      // 73: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 76: athrow
      // 77: bipush 4
      // 78: bipush 5
      // 79: ixor
      // 7a: dup
      // 7b: dup
      // 7c: pop2
      // 7d: ireturn
      // 7e: ldc2_w -4344338398418849559
      // 81: lload 1
      // 82: pop2
      // 83: pop2
      // 84: checkcast java/lang/MatchException
      // 87: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8a: athrow
      // 8b: iload 4
      // 8d: ireturn
   }

   public static void onCameraSetup(class_4184 param0, class_1297 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 41047989856307
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w -5099250253902748526
      // 00e: lload 3
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 014: new org/rusherhack/client/impl/events/game/render/C_7FEA84
      // 017: dup
      // 018: aload 6
      // 01a: aload 1
      // 01b: invokespecial org/rusherhack/client/impl/events/game/render/C_7FEA84.<init> (Lnet/minecraft/class_4184;Lnet/minecraft/class_1297;)V
      // 01e: astore 0
      // 01f: ldc2_w -5104601423527227721
      // 022: lload 3
      // 023: pop2
      // 024: pop2
      // 025: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 028: aload 0
      // 029: iload 2
      // 02a: ldc2_w -5077960802013323771
      // 02d: lload 3
      // 02e: pop2
      // 02f: pop2
      // 030: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 033: ldc2_w -5044747173853118773
      // 036: lload 3
      // 037: pop2
      // 038: pop2
      // 039: checkcast org/rusherhack/core/event/stage/Stage
      // 03c: checkcast org/rusherhack/core/event/type/Event
      // 03f: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 042: astore 5
      // 044: iload 2
      // 045: bipush -1
      // 046: bipush 1
      // 047: dup
      // 048: pop2
      // 049: aload 5
      // 04b: ifnonnull 0e6
      // 04e: if_icmpne 0df
      // 051: goto 061
      // 054: ldc2_w -5061499528733209955
      // 057: lload 3
      // 058: pop2
      // 059: pop2
      // 05a: checkcast java/lang/MatchException
      // 05d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 060: athrow
      // 061: aload 0
      // 062: ldc2_w -5057951886626814898
      // 065: lload 3
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual org/rusherhack/client/impl/events/game/render/C_7FEA84.ʄ ()Lnet/minecraft/class_1297;
      // 06b: aload 5
      // 06d: ifnonnull 0b6
      // 070: goto 080
      // 073: ldc2_w -5061499528733209955
      // 076: lload 3
      // 077: pop2
      // 078: pop2
      // 079: checkcast java/lang/MatchException
      // 07c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07f: athrow
      // 080: aload 1
      // 081: if_acmpeq 13d
      // 084: goto 094
      // 087: ldc2_w -5061499528733209955
      // 08a: lload 3
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast java/lang/MatchException
      // 090: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 093: athrow
      // 094: ldc2_w -5107974802969967874
      // 097: lload 3
      // 098: pop2
      // 099: pop2
      // 09a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09d: ldc2_w -5098948752553690286
      // 0a0: lload 3
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokevirtual net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // 0a6: goto 0b6
      // 0a9: ldc2_w -5061499528733209955
      // 0ac: lload 3
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast java/lang/MatchException
      // 0b2: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b5: athrow
      // 0b6: ldc2_w -5099102118255904202
      // 0b9: lload 3
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: putstatic org/rusherhack/mixin/MixinHelper.Ε Lnet/minecraft/class_1297;
      // 0bf: ldc2_w -5107974802969967874
      // 0c2: lload 3
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c8: aload 0
      // 0c9: ldc2_w -5057951886626814898
      // 0cc: lload 3
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokevirtual org/rusherhack/client/impl/events/game/render/C_7FEA84.ʄ ()Lnet/minecraft/class_1297;
      // 0d2: ldc2_w -5102147620899751255
      // 0d5: lload 3
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast net/minecraft/class_1297
      // 0db: invokevirtual net/minecraft/class_310.method_1504 (Lnet/minecraft/class_1297;)V
      // 0de: return
      // 0df: iload 2
      // 0e0: bipush 3
      // 0e1: bipush 5
      // 0e2: iand
      // 0e3: dup
      // 0e4: dup
      // 0e5: pop2
      // 0e6: if_icmpne 13d
      // 0e9: ldc2_w -5099102118255904202
      // 0ec: lload 3
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: getstatic org/rusherhack/mixin/MixinHelper.Ε Lnet/minecraft/class_1297;
      // 0f2: ifnull 13d
      // 0f5: goto 105
      // 0f8: ldc2_w -5061499528733209955
      // 0fb: lload 3
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast java/lang/MatchException
      // 101: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 104: athrow
      // 105: ldc2_w -5107974802969967874
      // 108: lload 3
      // 109: pop2
      // 10a: pop2
      // 10b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 10e: ldc2_w -5099102118255904202
      // 111: lload 3
      // 112: pop2
      // 113: pop2
      // 114: getstatic org/rusherhack/mixin/MixinHelper.Ε Lnet/minecraft/class_1297;
      // 117: ldc2_w -5102147620899751255
      // 11a: lload 3
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast net/minecraft/class_1297
      // 120: invokevirtual net/minecraft/class_310.method_1504 (Lnet/minecraft/class_1297;)V
      // 123: aconst_null
      // 124: ldc2_w -5099102118255904202
      // 127: lload 3
      // 128: pop2
      // 129: pop2
      // 12a: putstatic org/rusherhack/mixin/MixinHelper.Ε Lnet/minecraft/class_1297;
      // 12d: goto 13d
      // 130: ldc2_w -5061499528733209955
      // 133: lload 3
      // 134: pop2
      // 135: pop2
      // 136: checkcast java/lang/MatchException
      // 139: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 13c: athrow
      // 13d: return
   }

   public static void getMaxInventoryArmorSlotStackSize(CallbackInfoReturnable<Integer> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 50524954054464
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6793920073953477601
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 6818605249903413584
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_E56D34.կ Lorg/rusherhack/client/impl/Module_E56D34;
      // 1b: ldc2_w 6824974345750117600
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 3
      // 25: ifnonnull 72
      // 28: ifeq a8
      // 2b: goto 3b
      // 2e: ldc2_w 6823789442867015150
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w 6818605249903413584
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_E56D34.կ Lorg/rusherhack/client/impl/Module_E56D34;
      // 44: ldc2_w 6791533862256398516
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_E56D34.І Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 6824250436236796231
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w 6819491173201354189
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: goto 72
      // 65: ldc2_w 6823789442867015150
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/MatchException
      // 6e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71: athrow
      // 72: ifeq a8
      // 75: aload 0
      // 76: sipush 25038
      // 79: ldc2_w 9058128292675900440
      // 7c: lload 1
      // 7d: lxor
      // 7e: invokedynamic d (IJ)I bsm=org/rusherhack/mixin/MixinHelper.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: bipush 1
      // 84: dup
      // 85: pop2
      // 86: ldc2_w 6813203320862585750
      // 89: lload 1
      // 8a: pop2
      // 8b: pop2
      // 8c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8f: ldc2_w 6822181745186929366
      // 92: lload 1
      // 93: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: goto a8
      // 9b: ldc2_w 6823789442867015150
      // 9e: lload 1
      // 9f: pop2
      // a0: pop2
      // a1: checkcast java/lang/MatchException
      // a4: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a7: athrow
      // a8: return
   }

   public static void preStupidArrowKeyShitInScreens(CallbackInfoReturnable<Boolean> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 67276015990875
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1633739503160249094
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -1632144159736812436
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_E99F29.ϭ Lorg/rusherhack/client/impl/Module_E99F29;
      // 1b: aload 3
      // 1c: ifnonnull 54
      // 1f: ldc2_w -1608841843717551109
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 28: ifeq 61
      // 2b: goto 3b
      // 2e: ldc2_w -1609499737925444875
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w -1632144159736812436
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_E99F29.ϭ Lorg/rusherhack/client/impl/Module_E99F29;
      // 44: goto 54
      // 47: ldc2_w -1609499737925444875
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast java/lang/MatchException
      // 50: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 53: athrow
      // 54: aload 0
      // 55: ldc2_w -1630483393132729958
      // 58: lload 1
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable
      // 5e: invokevirtual org/rusherhack/client/impl/Module_E99F29.ɞ (Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;)V
      // 61: return
   }

   public static void onScreenshot(class_1011 var0, CallbackInfo var1) {
      long var2 = a ^ 103262802011490L;
      C_7701DF var6 = new C_7701DF(var0);

      try {
         long var10000 = -830447167594331162L;
         long var10002 = -828746254152255127L;
         C_D4316F.Վ.post(var6);
         long var7 = -816514295822068006L;
         if (var6.isCancelled()) {
            c<"Á">(var1, -835232057227205395L, var2);
         }
      } catch (MatchException var5) {
         long var10001 = -824008917519988788L;
         throw a(var5);
      }
   }

   public static void onUnloadChunk(int var0, int var1, CallbackInfo var2) {
      long var3 = a ^ 10559760299477L;
      long var7 = -1959350871553961135L;
      EventBus var8 = C_D4316F.Վ;
      EventChunk$Unload var10001 = new EventChunk$Unload(new class_1923(var0, var1));
      long var10002 = -1961062705033729570L;
      var8.post(var10001);
   }

   public static class_1297 getCurrentRenderEntity() {
      long var0 = a ^ 31615533639280L;
      long var10000 = -602091854622686178L;
      return պ;
   }

   public static void onEntityPushed(class_1297 var0, double var1, double var3, double var5, CallbackInfo var7) {
      long var8 = a ^ 78016439493889L;
      CallbackInfo var12 = var7;
      class_1297 var14 = var0;

      try {
         long var16 = -5463235390923649076L;
         long var10002 = -5420578320921727466L;
         var10002 = -5405639164067934405L;
         if (!var14.equals(Globals.mc.field_1724)) {
            return;
         }
      } catch (MatchException var11) {
         long var10001 = -5407816689230297169L;
         throw a(var11);
      }

      long var20 = -5468985121290245326L;
      C_8FBDD2 var13 = new C_8FBDD2(Enum_8A3BC9.ENTITY);

      try {
         long var15 = -5468861240496897147L;
         var20 = -5468310364660041462L;
         C_D4316F.Վ.post(var13);
         long var18 = -5420025471595768135L;
         if (var13.isCancelled()) {
            c<"Á">(var12, -5473083282180774770L, var8);
         }
      } catch (MatchException var10) {
         long var17 = -5407816689230297169L;
         throw a(var10);
      }
   }

   public static void getDayTime(CallbackInfoReturnable<Long> var0) {
      long var1 = a ^ 121138474293077L;
      long var10000 = -8764680452848067596L;
      String[] var3 = Ì();

      label26: {
         try {
            var10000 = -8771636648364023014L;
            var7 = Module_8B4286.ȓ;
            if (var3 != null) {
               break label26;
            }

            if (Module_8B4286.ȓ == null) {
               return;
            }
         } catch (MatchException var5) {
            long var10001 = -8743813961504459269L;
            throw a(var5);
         }

         var10000 = -8771636648364023014L;
         var7 = Module_8B4286.ȓ;
      }

      try {
         long var10 = -8745306723300137739L;
         if (var7.isToggled()) {
            var10 = -8771636648364023014L;
            long var10002 = -8741452145814008908L;
            var10 = Module_8B4286.ȓ.Г();
            var10002 = -8770189523497254726L;
            c<"Á">(var0, var10, -8739232905180503357L, var1);
         }
      } catch (MatchException var4) {
         long var9 = -8743813961504459269L;
         throw a(var4);
      }
   }

   public static void onRender2D(class_332 var0, float var1, int var2) {
      long var3 = a ^ 107772717936765L;
      long var10001 = -6788839025816353205L;
      Stage var6 = Stage.getStage(var2);
      long var9 = -6808931164575947559L;
      class_3695 var10 = class_10209.method_64146();
      long var10002 = -6796530132424929980L;
      String var12 = var6.name();
      short var18 = 31744;
      long var10003 = 7992014967592987230L ^ var3;
      String var13 = "rusherhack_render2d_" + var12;
      var10002 = -6795203907530800039L;
      var10.method_15396(var13);
      var10001 = -6792130410394775037L;
      Matrix3x2fStack var11 = var0.method_51448();
      var10001 = -6813084637770926115L;
      var11.pushMatrix();
      EventRender2D var7 = new EventRender2D(var0, var1);
      var10001 = -6816594560173484295L;
      long var10004 = -6795031898161731963L;
      C_D4316F.Վ.post(var7, (Event)var6);
      var10002 = -6792130410394775037L;
      Matrix3x2fStack var17 = var0.method_51448();
      var10002 = -6798599416502201863L;
      var17.popMatrix();
      var10002 = -6808931164575947559L;
      class_3695 var23 = class_10209.method_64146();
      var10003 = -6787629158856019272L;
      var23.method_15407();
   }

   public static boolean onRenderEntity(
      class_1297 param0,
      class_10017 param1,
      double param2,
      double param4,
      double param6,
      class_4587 param8,
      class_11659 param9,
      CallbackInfo param10,
      int param11
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 65619225312399
      // 006: lxor
      // 007: lstore 12
      // 009: ldc2_w 7892501250393616430
      // 00c: lload 12
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 013: astore 14
      // 015: aload 0
      // 016: astore 17
      // 018: aload 1
      // 019: aload 14
      // 01b: ifnonnull 047
      // 01e: instanceof net/minecraft/class_10042
      // 021: ifeq 05a
      // 024: goto 035
      // 027: ldc2_w 7889723830943030817
      // 02a: lload 12
      // 02c: pop2
      // 02d: pop2
      // 02e: checkcast java/lang/MatchException
      // 031: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 034: athrow
      // 035: aload 1
      // 036: goto 047
      // 039: ldc2_w 7889723830943030817
      // 03c: lload 12
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast java/lang/MatchException
      // 043: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 046: athrow
      // 047: checkcast net/minecraft/class_10042
      // 04a: dup
      // 04b: astore 16
      // 04d: ldc2_w 7889770212855733807
      // 050: lload 12
      // 052: pop2
      // 053: pop2
      // 054: getfield net/minecraft/class_10042.field_53447 F
      // 057: goto 05b
      // 05a: fconst_0
      // 05b: fstore 15
      // 05d: aload 1
      // 05e: aload 14
      // 060: ifnonnull 08c
      // 063: instanceof org/rusherhack/mixin/duck/ExtEntityRenderState
      // 066: ifeq 0a0
      // 069: goto 07a
      // 06c: ldc2_w 7889723830943030817
      // 06f: lload 12
      // 071: pop2
      // 072: pop2
      // 073: checkcast java/lang/MatchException
      // 076: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 079: athrow
      // 07a: aload 1
      // 07b: goto 08c
      // 07e: ldc2_w 7889723830943030817
      // 081: lload 12
      // 083: pop2
      // 084: pop2
      // 085: checkcast java/lang/MatchException
      // 088: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08b: athrow
      // 08c: checkcast org/rusherhack/mixin/duck/ExtEntityRenderState
      // 08f: dup
      // 090: astore 0
      // 091: ldc2_w 7881492066068184137
      // 094: lload 12
      // 096: pop2
      // 097: pop2
      // 098: invokeinterface org/rusherhack/mixin/duck/ExtEntityRenderState.rusherhack$getPartialTick ()F 1
      // 09d: goto 0a1
      // 0a0: fconst_0
      // 0a1: fstore 16
      // 0a3: new org/rusherhack/client/api/events/render/EventRenderEntity
      // 0a6: dup
      // 0a7: aload 17
      // 0a9: aload 1
      // 0aa: dload 2
      // 0ab: dload 4
      // 0ad: dload 6
      // 0af: fload 15
      // 0b1: fload 16
      // 0b3: aload 8
      // 0b5: aload 9
      // 0b7: aload 1
      // 0b8: ldc2_w 7874250744732611312
      // 0bb: lload 12
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getfield net/minecraft/class_10017.field_61820 I
      // 0c2: invokespecial org/rusherhack/client/api/events/render/EventRenderEntity.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_10017;DDDFFLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V
      // 0c5: astore 0
      // 0c6: ldc2_w 7896163610814257675
      // 0c9: lload 12
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 0d0: aload 0
      // 0d1: iload 11
      // 0d3: ldc2_w 7871002924365941433
      // 0d6: lload 12
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 0dd: ldc2_w 7872692196402784887
      // 0e0: lload 12
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast org/rusherhack/core/event/stage/Stage
      // 0e7: checkcast org/rusherhack/core/event/type/Event
      // 0ea: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 0ed: iload 11
      // 0ef: bipush -1
      // 0f0: bipush 1
      // 0f1: dup
      // 0f2: pop2
      // 0f3: aload 14
      // 0f5: ifnonnull 132
      // 0f8: if_icmpne 12a
      // 0fb: goto 10c
      // 0fe: ldc2_w 7889723830943030817
      // 101: lload 12
      // 103: pop2
      // 104: pop2
      // 105: checkcast java/lang/MatchException
      // 108: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10b: athrow
      // 10c: aload 0
      // 10d: aload 17
      // 10f: ldc2_w 7880129238973849313
      // 112: lload 12
      // 114: pop2
      // 115: pop2
      // 116: putstatic org/rusherhack/mixin/MixinHelper.պ Lnet/minecraft/class_1297;
      // 119: goto 152
      // 11c: ldc2_w 7889723830943030817
      // 11f: lload 12
      // 121: pop2
      // 122: pop2
      // 123: checkcast java/lang/MatchException
      // 126: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 129: athrow
      // 12a: iload 11
      // 12c: bipush 2
      // 12d: bipush 3
      // 12e: ixor
      // 12f: dup
      // 130: dup
      // 131: pop2
      // 132: if_icmpne 151
      // 135: aconst_null
      // 136: ldc2_w 7880129238973849313
      // 139: lload 12
      // 13b: pop2
      // 13c: pop2
      // 13d: putstatic org/rusherhack/mixin/MixinHelper.պ Lnet/minecraft/class_1297;
      // 140: goto 151
      // 143: ldc2_w 7889723830943030817
      // 146: lload 12
      // 148: pop2
      // 149: pop2
      // 14a: checkcast java/lang/MatchException
      // 14d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 150: athrow
      // 151: aload 0
      // 152: ldc2_w 7874067681266356023
      // 155: lload 12
      // 157: pop2
      // 158: pop2
      // 159: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 15c: aload 14
      // 15e: ifnonnull 19d
      // 161: ifeq 192
      // 164: goto 175
      // 167: ldc2_w 7889723830943030817
      // 16a: lload 12
      // 16c: pop2
      // 16d: pop2
      // 16e: checkcast java/lang/MatchException
      // 171: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 174: athrow
      // 175: aload 10
      // 177: ldc2_w 7891941083255979264
      // 17a: lload 12
      // 17c: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: goto 192
      // 184: ldc2_w 7889723830943030817
      // 187: lload 12
      // 189: pop2
      // 18a: pop2
      // 18b: checkcast java/lang/MatchException
      // 18e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 191: athrow
      // 192: aload 0
      // 193: ldc2_w 7874914258506668666
      // 196: lload 12
      // 198: pop2
      // 199: pop2
      // 19a: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity.shouldRenderModel ()Z
      // 19d: ldc2_w 7890303081116384505
      // 1a0: lload 12
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 1a7: ifne 1c9
      // 1aa: bipush 1
      // 1ab: anewarray 709
      // 1ae: ldc2_w 7898488604911059765
      // 1b1: lload 12
      // 1b3: invokedynamic s (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: goto 1c9
      // 1bb: ldc2_w 7889723830943030817
      // 1be: lload 12
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast java/lang/MatchException
      // 1c5: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c8: athrow
      // 1c9: ireturn
   }

   public static void onInteract(
      class_1657 param0, class_1297 param1, class_3966 param2, class_1268 param3, CallbackInfoReturnable<class_1269> param4, int param5
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 48846059470761
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -1251477531315326200
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 013: astore 8
      // 015: aload 0
      // 016: aload 2
      // 017: astore 0
      // 018: astore 2
      // 019: new org/rusherhack/client/api/events/player/EventInteract
      // 01c: dup
      // 01d: aload 1
      // 01e: aload 3
      // 01f: aload 2
      // 020: ldc2_w -1275429425007063841
      // 023: lload 6
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual net/minecraft/class_1657.method_21823 ()Z
      // 02a: aload 0
      // 02b: ifnonnull 04a
      // 02e: ldc2_w -1288290836469190366
      // 031: lload 6
      // 033: pop2
      // 034: pop2
      // 035: getstatic org/rusherhack/client/api/events/player/EventInteract$Action.INTERACT Lorg/rusherhack/client/api/events/player/EventInteract$Action;
      // 038: aload 0
      // 039: goto 055
      // 03c: ldc2_w -1271147835738055417
      // 03f: lload 6
      // 041: pop2
      // 042: pop2
      // 043: checkcast java/lang/MatchException
      // 046: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 049: athrow
      // 04a: ldc2_w -1245957671019206653
      // 04d: lload 6
      // 04f: pop2
      // 050: pop2
      // 051: getstatic org/rusherhack/client/api/events/player/EventInteract$Action.INTERACT_AT Lorg/rusherhack/client/api/events/player/EventInteract$Action;
      // 054: aload 0
      // 055: invokespecial org/rusherhack/client/api/events/player/EventInteract.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_1268;ZLorg/rusherhack/client/api/events/player/EventInteract$Action;Lnet/minecraft/class_3966;)V
      // 058: astore 9
      // 05a: ldc2_w -1246695324896224979
      // 05d: lload 6
      // 05f: pop2
      // 060: pop2
      // 061: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 064: aload 9
      // 066: iload 5
      // 068: ldc2_w -1288736789137454689
      // 06b: lload 6
      // 06d: pop2
      // 06e: pop2
      // 06f: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 072: ldc2_w -1267908337928017583
      // 075: lload 6
      // 077: pop2
      // 078: pop2
      // 079: checkcast org/rusherhack/core/event/stage/Stage
      // 07c: checkcast org/rusherhack/core/event/type/Event
      // 07f: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 082: aload 9
      // 084: ldc2_w -1269917150037193711
      // 087: lload 6
      // 089: pop2
      // 08a: pop2
      // 08b: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 08e: aload 8
      // 090: ifnonnull 0d9
      // 093: ifeq 0d7
      // 096: goto 0a7
      // 099: ldc2_w -1271147835738055417
      // 09c: lload 6
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast java/lang/MatchException
      // 0a3: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a6: athrow
      // 0a7: aload 4
      // 0a9: dup
      // 0aa: ldc2_w -1248388244601480710
      // 0ad: lload 6
      // 0af: pop2
      // 0b0: pop2
      // 0b1: getstatic net/minecraft/class_1269.field_5814 Lnet/minecraft/class_1269$class_9857;
      // 0b4: ldc2_w -1277821929080698305
      // 0b7: lload 6
      // 0b9: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w -1271011301808707781
      // 0c1: lload 6
      // 0c3: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: return
      // 0c9: ldc2_w -1271147835738055417
      // 0cc: lload 6
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast java/lang/MatchException
      // 0d3: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d6: athrow
      // 0d7: iload 5
      // 0d9: bipush -1
      // 0da: bipush 1
      // 0db: dup
      // 0dc: pop2
      // 0dd: aload 8
      // 0df: ifnonnull 11e
      // 0e2: if_icmpne 30a
      // 0e5: goto 0f6
      // 0e8: ldc2_w -1271147835738055417
      // 0eb: lload 6
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast java/lang/MatchException
      // 0f2: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f5: athrow
      // 0f6: aload 9
      // 0f8: ldc2_w -1264417971290566012
      // 0fb: lload 6
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: invokevirtual org/rusherhack/client/api/events/player/EventInteract.isUsingSecondaryAction ()Z
      // 102: aload 2
      // 103: ldc2_w -1275429425007063841
      // 106: lload 6
      // 108: pop2
      // 109: pop2
      // 10a: invokevirtual net/minecraft/class_1657.method_21823 ()Z
      // 10d: goto 11e
      // 110: ldc2_w -1271147835738055417
      // 113: lload 6
      // 115: pop2
      // 116: pop2
      // 117: checkcast java/lang/MatchException
      // 11a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11d: athrow
      // 11e: if_icmpeq 30a
      // 121: aload 0
      // 122: aload 8
      // 124: ifnonnull 211
      // 127: goto 138
      // 12a: ldc2_w -1271147835738055417
      // 12d: lload 6
      // 12f: pop2
      // 130: pop2
      // 131: checkcast java/lang/MatchException
      // 134: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 137: athrow
      // 138: ifnonnull 210
      // 13b: goto 14c
      // 13e: ldc2_w -1271147835738055417
      // 141: lload 6
      // 143: pop2
      // 144: pop2
      // 145: checkcast java/lang/MatchException
      // 148: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14b: athrow
      // 14c: ldc2_w -1259078513717471900
      // 14f: lload 6
      // 151: pop2
      // 152: pop2
      // 153: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 156: ldc2_w -1265979729095510850
      // 159: lload 6
      // 15b: pop2
      // 15c: pop2
      // 15d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 160: ldc2_w -1275000701943734011
      // 163: lload 6
      // 165: pop2
      // 166: pop2
      // 167: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 16a: aload 1
      // 16b: aload 9
      // 16d: ldc2_w -1264417971290566012
      // 170: lload 6
      // 172: pop2
      // 173: pop2
      // 174: invokevirtual org/rusherhack/client/api/events/player/EventInteract.isUsingSecondaryAction ()Z
      // 177: aload 3
      // 178: ldc2_w -1264646831766997254
      // 17b: lload 6
      // 17d: pop2
      // 17e: pop2
      // 17f: checkcast net/minecraft/class_1268
      // 182: checkcast net/minecraft/class_1297
      // 185: invokestatic net/minecraft/class_2824.method_34207 (Lnet/minecraft/class_1297;ZLnet/minecraft/class_1268;)Lnet/minecraft/class_2824;
      // 188: ldc2_w -1271544794207962245
      // 18b: lload 6
      // 18d: pop2
      // 18e: pop2
      // 18f: checkcast net/minecraft/class_2596
      // 192: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 195: aload 4
      // 197: ldc2_w -1259078513717471900
      // 19a: lload 6
      // 19c: pop2
      // 19d: pop2
      // 19e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a1: ldc2_w -1271312586026173733
      // 1a4: lload 6
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 1ab: ldc2_w -1268204454903611398
      // 1ae: lload 6
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: invokevirtual net/minecraft/class_636.method_2920 ()Lnet/minecraft/class_1934;
      // 1b5: ldc2_w -1266083381769263375
      // 1b8: lload 6
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: getstatic net/minecraft/class_1934.field_9219 Lnet/minecraft/class_1934;
      // 1bf: if_acmpne 1ee
      // 1c2: goto 1d3
      // 1c5: ldc2_w -1271147835738055417
      // 1c8: lload 6
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast java/lang/MatchException
      // 1cf: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d2: athrow
      // 1d3: ldc2_w -1288476592135052766
      // 1d6: lload 6
      // 1d8: pop2
      // 1d9: pop2
      // 1da: getstatic net/minecraft/class_1269.field_5811 Lnet/minecraft/class_1269$class_9859;
      // 1dd: goto 201
      // 1e0: ldc2_w -1271147835738055417
      // 1e3: lload 6
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: checkcast java/lang/MatchException
      // 1ea: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ed: athrow
      // 1ee: aload 2
      // 1ef: aload 1
      // 1f0: aload 3
      // 1f1: ldc2_w -1266625079244415304
      // 1f4: lload 6
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: checkcast net/minecraft/class_1268
      // 1fb: checkcast net/minecraft/class_1297
      // 1fe: invokevirtual net/minecraft/class_1657.method_7287 (Lnet/minecraft/class_1297;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;
      // 201: ldc2_w -1277821929080698305
      // 204: lload 6
      // 206: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: aload 4
      // 20d: goto 2ff
      // 210: aload 0
      // 211: ldc2_w -1262721093762919957
      // 214: lload 6
      // 216: pop2
      // 217: pop2
      // 218: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // 21b: aload 1
      // 21c: ldc2_w -1276669901783771574
      // 21f: lload 6
      // 221: pop2
      // 222: pop2
      // 223: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 226: aload 1
      // 227: ldc2_w -1258949267750395422
      // 22a: lload 6
      // 22c: pop2
      // 22d: pop2
      // 22e: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 231: aload 1
      // 232: ldc2_w -1247553241881661233
      // 235: lload 6
      // 237: pop2
      // 238: pop2
      // 239: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 23c: ldc2_w -1243518901649362915
      // 23f: lload 6
      // 241: pop2
      // 242: pop2
      // 243: invokevirtual net/minecraft/class_243.method_1023 (DDD)Lnet/minecraft/class_243;
      // 246: astore 0
      // 247: ldc2_w -1259078513717471900
      // 24a: lload 6
      // 24c: pop2
      // 24d: pop2
      // 24e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 251: ldc2_w -1265979729095510850
      // 254: lload 6
      // 256: pop2
      // 257: pop2
      // 258: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 25b: ldc2_w -1275000701943734011
      // 25e: lload 6
      // 260: pop2
      // 261: pop2
      // 262: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 265: aload 1
      // 266: aload 9
      // 268: ldc2_w -1264417971290566012
      // 26b: lload 6
      // 26d: pop2
      // 26e: pop2
      // 26f: invokevirtual org/rusherhack/client/api/events/player/EventInteract.isUsingSecondaryAction ()Z
      // 272: aload 3
      // 273: aload 0
      // 274: ldc2_w -1261168596447864243
      // 277: lload 6
      // 279: pop2
      // 27a: pop2
      // 27b: checkcast net/minecraft/class_243
      // 27e: checkcast net/minecraft/class_1268
      // 281: checkcast net/minecraft/class_1297
      // 284: invokestatic net/minecraft/class_2824.method_34208 (Lnet/minecraft/class_1297;ZLnet/minecraft/class_1268;Lnet/minecraft/class_243;)Lnet/minecraft/class_2824;
      // 287: ldc2_w -1271544794207962245
      // 28a: lload 6
      // 28c: pop2
      // 28d: pop2
      // 28e: checkcast net/minecraft/class_2596
      // 291: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 294: aload 4
      // 296: ldc2_w -1259078513717471900
      // 299: lload 6
      // 29b: pop2
      // 29c: pop2
      // 29d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2a0: ldc2_w -1271312586026173733
      // 2a3: lload 6
      // 2a5: pop2
      // 2a6: pop2
      // 2a7: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 2aa: ldc2_w -1268204454903611398
      // 2ad: lload 6
      // 2af: pop2
      // 2b0: pop2
      // 2b1: invokevirtual net/minecraft/class_636.method_2920 ()Lnet/minecraft/class_1934;
      // 2b4: ldc2_w -1266083381769263375
      // 2b7: lload 6
      // 2b9: pop2
      // 2ba: pop2
      // 2bb: getstatic net/minecraft/class_1934.field_9219 Lnet/minecraft/class_1934;
      // 2be: if_acmpne 2dc
      // 2c1: ldc2_w -1288476592135052766
      // 2c4: lload 6
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: getstatic net/minecraft/class_1269.field_5811 Lnet/minecraft/class_1269$class_9859;
      // 2cb: goto 2f3
      // 2ce: ldc2_w -1271147835738055417
      // 2d1: lload 6
      // 2d3: pop2
      // 2d4: pop2
      // 2d5: checkcast java/lang/MatchException
      // 2d8: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2db: athrow
      // 2dc: aload 1
      // 2dd: aload 2
      // 2de: aload 0
      // 2df: aload 3
      // 2e0: ldc2_w -1249734791452241427
      // 2e3: lload 6
      // 2e5: pop2
      // 2e6: pop2
      // 2e7: checkcast net/minecraft/class_1268
      // 2ea: checkcast net/minecraft/class_243
      // 2ed: checkcast net/minecraft/class_1657
      // 2f0: invokevirtual net/minecraft/class_1297.method_5664 (Lnet/minecraft/class_1657;Lnet/minecraft/class_243;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;
      // 2f3: ldc2_w -1277821929080698305
      // 2f6: lload 6
      // 2f8: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: aload 4
      // 2ff: ldc2_w -1271011301808707781
      // 302: lload 6
      // 304: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: return
      // 30a: return
   }

   public static Vector4fc getGlintColorModulator(Vector4fc param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 33807434104770
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5851608564949486749
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -5908590017963652490
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/impl/Module_0FEF57.Ĝ Lorg/rusherhack/client/impl/Module_0FEF57;
      // 020: aload 4
      // 022: ifnonnull 041
      // 025: ifnull 0b4
      // 028: goto 038
      // 02b: ldc2_w -5894988623088984724
      // 02e: lload 2
      // 02f: pop2
      // 030: pop2
      // 031: checkcast java/lang/MatchException
      // 034: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 037: athrow
      // 038: ldc2_w -5908590017963652490
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: getstatic org/rusherhack/client/impl/Module_0FEF57.Ĝ Lorg/rusherhack/client/impl/Module_0FEF57;
      // 041: ldc2_w -5893772318672483230
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 04a: ifeq 0b4
      // 04d: aload 0
      // 04e: aload 4
      // 050: ifnonnull 077
      // 053: goto 063
      // 056: ldc2_w -5894988623088984724
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast java/lang/MatchException
      // 05f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 062: athrow
      // 063: ifnull 0b4
      // 066: goto 076
      // 069: ldc2_w -5894988623088984724
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: checkcast java/lang/MatchException
      // 072: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 075: athrow
      // 076: aload 0
      // 077: sipush 16087
      // 07a: ldc2_w 9211493405539362615
      // 07d: lload 2
      // 07e: lxor
      // 07f: pop2
      // 080: pop
      // 081: ldc_w "<enc:ac94285>"
      // 084: ldc2_w -5907057679692512381
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: checkcast java/lang/String
      // 08d: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 090: ldc2_w -5898076389732492645
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: checkcast java/lang/CharSequence
      // 099: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 09c: aload 4
      // 09e: ifnonnull 0d5
      // 0a1: ifne 0c3
      // 0a4: goto 0b4
      // 0a7: ldc2_w -5894988623088984724
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast java/lang/MatchException
      // 0b0: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b3: athrow
      // 0b4: aload 1
      // 0b5: areturn
      // 0b6: ldc2_w -5894988623088984724
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast java/lang/MatchException
      // 0bf: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c2: athrow
      // 0c3: ldc2_w -5905718033601830463
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getstatic org/rusherhack/client/impl/Module_0FEF57.r Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0cc: ldc2_w -5900796304933992206
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 0d5: ldc2_w -5894891813974341395
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: invokestatic org/rusherhack/core/utils/ColorUtils.getRGBA (I)[F
      // 0de: astore 0
      // 0df: ldc2_w -5892403527376432185
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getstatic org/rusherhack/client/impl/Module_0FEF57.ȧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e8: ldc2_w -5893337445963198011
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f1: checkcast java/lang/Boolean
      // 0f4: ldc2_w -5899292906023424689
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0fd: ifeq 149
      // 100: new org/joml/Vector4f
      // 103: dup
      // 104: ldc_w 0.35
      // 107: aload 0
      // 108: bipush 2
      // 109: bipush 5
      // 10a: iand
      // 10b: bipush 1
      // 10c: dup
      // 10d: pop2
      // 10e: faload
      // 10f: ldc_w 1.65
      // 112: fmul
      // 113: fadd
      // 114: ldc_w 0.35
      // 117: aload 0
      // 118: bipush 4
      // 119: bipush 5
      // 11a: ixor
      // 11b: dup
      // 11c: dup
      // 11d: pop2
      // 11e: faload
      // 11f: ldc_w 1.65
      // 122: fmul
      // 123: fadd
      // 124: ldc_w 0.35
      // 127: aload 0
      // 128: bipush 2
      // 129: bipush 1
      // 12a: dup
      // 12b: pop2
      // 12c: faload
      // 12d: ldc_w 1.65
      // 130: fmul
      // 131: fadd
      // 132: aload 0
      // 133: bipush 3
      // 134: bipush 1
      // 135: dup
      // 136: pop2
      // 137: faload
      // 138: invokespecial org/joml/Vector4f.<init> (FFFF)V
      // 13b: areturn
      // 13c: ldc2_w -5894988623088984724
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: checkcast java/lang/MatchException
      // 145: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 148: athrow
      // 149: new org/joml/Vector4f
      // 14c: dup
      // 14d: fconst_1
      // 14e: aload 0
      // 14f: bipush 5
      // 150: bipush 3
      // 151: ishr
      // 152: bipush 1
      // 153: dup
      // 154: pop2
      // 155: faload
      // 156: fadd
      // 157: ldc_w 0.5
      // 15a: fmul
      // 15b: fconst_1
      // 15c: aload 0
      // 15d: bipush 5
      // 15e: bipush 2
      // 15f: ishr
      // 160: dup
      // 161: dup
      // 162: pop2
      // 163: faload
      // 164: fadd
      // 165: ldc_w 0.5
      // 168: fmul
      // 169: fconst_1
      // 16a: aload 0
      // 16b: bipush 2
      // 16c: bipush 1
      // 16d: dup
      // 16e: pop2
      // 16f: faload
      // 170: fadd
      // 171: ldc_w 0.5
      // 174: fmul
      // 175: aload 0
      // 176: bipush 3
      // 177: bipush 1
      // 178: dup
      // 179: pop2
      // 17a: faload
      // 17b: invokespecial org/joml/Vector4f.<init> (FFFF)V
      // 17e: areturn
   }

   public static void onRenderHotbarItem(class_332 var0, int var1, int var2, float var3, class_1799 var4, CallbackInfo var5, int var6) {
      long var7 = a ^ 116222008341534L;
      C_6180E0 var10 = new C_6180E0(var0, var1, var2, var3, var4);
      long var12 = -6555661137492585830L;
      EventBus var13 = C_D4316F.Վ;
      long var10003 = -6509327161600753112L;
      Stage var10002 = Stage.getStage(var6);
      var10003 = -6498630708564909338L;
      var13.post(var10, (Event)var10002);
   }

   public static class_2561 onRenderEntityNametag(
      class_1297 param0, class_2561 param1, class_4587 param2, class_11659 param3, int param4, CallbackInfo param5, int param6
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 93761369397058
      // 06: lxor
      // 07: lstore 7
      // 09: ldc2_w -4158332109074129949
      // 0c: lload 7
      // 0e: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 9
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 1
      // 1a: ifnonnull 2a
      // 1d: aload 0
      // 1e: areturn
      // 1f: ldc2_w -4129659101279177236
      // 22: lload 7
      // 24: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: new org/rusherhack/client/api/events/render/EventRenderEntity$Nametag
      // 2d: dup
      // 2e: aload 1
      // 2f: aload 0
      // 30: aload 2
      // 31: aload 3
      // 32: iload 4
      // 34: invokespecial org/rusherhack/client/api/events/render/EventRenderEntity$Nametag.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2561;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V
      // 37: astore 0
      // 38: ldc2_w -4154113125035822650
      // 3b: lload 7
      // 3d: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: aload 0
      // 43: iload 6
      // 45: ldc2_w -4110091434917093004
      // 48: lload 7
      // 4a: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: ldc2_w -4139928185845104198
      // 52: lload 7
      // 54: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: aload 0
      // 5a: aload 9
      // 5c: ifnonnull 95
      // 5f: ldc2_w -4140179978408729350
      // 62: lload 7
      // 64: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ifeq 94
      // 6c: goto 7a
      // 6f: ldc2_w -4129659101279177236
      // 72: lload 7
      // 74: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: aload 5
      // 7c: ldc2_w -4158897841298204979
      // 7f: lload 7
      // 81: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: goto 94
      // 89: ldc2_w -4129659101279177236
      // 8c: lload 7
      // 8e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: aload 0
      // 95: ldc2_w -4154964272301745582
      // 98: lload 7
      // 9a: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: areturn
   }

   public static class_1297 getCameraEntityForPick(class_310 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 37478328516157
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3401860020137226908
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 3441745356974400414
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_E42AA4.հ Lorg/rusherhack/client/impl/Module_E42AA4;
      // 1b: aload 3
      // 1c: ifnonnull 3b
      // 1f: ifnull 98
      // 22: goto 32
      // 25: ldc2_w 3445244635371494547
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast java/lang/MatchException
      // 2e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 31: athrow
      // 32: ldc2_w 3441745356974400414
      // 35: lload 1
      // 36: pop2
      // 37: pop2
      // 38: getstatic org/rusherhack/client/impl/Module_E42AA4.հ Lorg/rusherhack/client/impl/Module_E42AA4;
      // 3b: ldc2_w 3443602128417033629
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 44: aload 3
      // 45: ifnonnull 7d
      // 48: ifeq 98
      // 4b: goto 5b
      // 4e: ldc2_w 3445244635371494547
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: checkcast java/lang/MatchException
      // 57: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5a: athrow
      // 5b: ldc2_w 3441745356974400414
      // 5e: lload 1
      // 5f: pop2
      // 60: pop2
      // 61: getstatic org/rusherhack/client/impl/Module_E42AA4.հ Lorg/rusherhack/client/impl/Module_E42AA4;
      // 64: ldc2_w 3397336803794874395
      // 67: lload 1
      // 68: pop2
      // 69: pop2
      // 6a: invokevirtual org/rusherhack/client/impl/Module_E42AA4.ú ()Z
      // 6d: goto 7d
      // 70: ldc2_w 3445244635371494547
      // 73: lload 1
      // 74: pop2
      // 75: pop2
      // 76: checkcast java/lang/MatchException
      // 79: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7c: athrow
      // 7d: ifeq 98
      // 80: aload 0
      // 81: ldc2_w 3457172825047725354
      // 84: lload 1
      // 85: pop2
      // 86: pop2
      // 87: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 8a: areturn
      // 8b: ldc2_w 3445244635371494547
      // 8e: lload 1
      // 8f: pop2
      // 90: pop2
      // 91: checkcast java/lang/MatchException
      // 94: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 97: athrow
      // 98: aload 0
      // 99: ldc2_w 3401029557085678940
      // 9c: lload 1
      // 9d: pop2
      // 9e: pop2
      // 9f: invokevirtual net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // a2: areturn
   }

   public static void loadWorld(boolean var0) {
      long var1 = a ^ 62408079700518L;

      EventBus var4;
      EventLoadWorld var5;
      Stage var6;
      label17: {
         try {
            long var10000 = -2072274186591169374L;
            var4 = C_D4316F.Վ;
            var5 = new EventLoadWorld();
            if (var0) {
               long var7 = -2024393241722644198L;
               var6 = Stage.PRE;
               break label17;
            }
         } catch (MatchException var3) {
            long var10001 = -2029736495086202744L;
            throw a(var3);
         }

         long var10002 = -2080471457696964235L;
         var6 = Stage.POST;
      }

      long var10003 = -2024252876755999522L;
      var4.post(var5, (Event)var6);
   }

   public static void getPlayerSkin(CallbackInfoReturnable<class_8685> var0, class_742 var1, class_640 var2) {
      long var3 = a ^ 88592319550356L;
      CallbackInfoReturnable var8 = var0;
      if (var2 != null) {
         C_517463 var7 = new C_517463((class_8685)c<"Á">(var0, -9052629498432140536L, var3), var1, var2);

         try {
            long var9 = -9038823636654164720L;
            long var10002 = -9040484952662290529L;
            C_D4316F.Վ.post(var7);
            long var10 = -9054577814832924973L;
            if (var7.խ()) {
               var10002 = -9052167021209823981L;
               c<"Á">(var8, var7.Ѹ(), -9045128806258858494L, var3);
            }
         } catch (MatchException var5) {
            long var10001 = -9050399921757556422L;
            throw a(var5);
         }
      }
   }

   public static void onCompleteUsingItem(class_1309 var0, class_1799 var1, int var2) {
      long var3 = a ^ 64325933825281L;
      C_F85F1A var6 = new C_F85F1A(var0, var1);
      c<"Á">(c<"Y">(7789767035331877765L, var3), var6, c<"s">(var2, 7833284062500784951L, var3), 7840603090840579065L, var3);
   }

   public static double getEntityReach(double param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 63031509071112
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2594300914129041833
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: ldc2_w 2646347084435011567
      // 16: lload 2
      // 17: pop2
      // 18: pop2
      // 19: getstatic org/rusherhack/client/impl/Module_76467B.Ų Lorg/rusherhack/client/impl/Module_76467B;
      // 1c: ldc2_w 2665913970758747816
      // 1f: lload 2
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 25: aload 4
      // 27: ifnonnull 7e
      // 2a: ifeq ed
      // 2d: goto 3d
      // 30: ldc2_w 2664702680771024806
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast java/lang/MatchException
      // 39: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3c: athrow
      // 3d: ldc2_w 2657856452188844696
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: getstatic org/rusherhack/mixin/Mixin_7D923F.k [I
      // 46: ldc2_w 2646347084435011567
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: getstatic org/rusherhack/client/impl/Module_76467B.Ų Lorg/rusherhack/client/impl/Module_76467B;
      // 4f: ldc2_w 2657660691645824700
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: getfield org/rusherhack/client/impl/Module_76467B.Ȳ Lorg/rusherhack/core/setting/EnumSetting;
      // 58: ldc2_w 2665162575636306703
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 61: checkcast org/rusherhack/client/impl/Enum_A8B4FB
      // 64: ldc2_w 2600946030347066438
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: invokevirtual java/lang/Enum.ordinal ()I
      // 6d: iaload
      // 6e: goto 7e
      // 71: ldc2_w 2664702680771024806
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: checkcast java/lang/MatchException
      // 7a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7d: athrow
      // 7e: lookupswitch 26 2 1 49 2 107
      // 98: new java/lang/MatchException
      // 9b: dup
      // 9c: aconst_null
      // 9d: dup
      // 9e: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // a1: athrow
      // a2: ldc2_w 2664702680771024806
      // a5: lload 2
      // a6: pop2
      // a7: pop2
      // a8: checkcast java/lang/MatchException
      // ab: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ae: athrow
      // af: ldc2_w 2646347084435011567
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: getstatic org/rusherhack/client/impl/Module_76467B.Ų Lorg/rusherhack/client/impl/Module_76467B;
      // b8: bipush 0
      // b9: ifne b8
      // bc: ldc2_w 2602636017878286819
      // bf: lload 2
      // c0: pop2
      // c1: pop2
      // c2: getfield org/rusherhack/client/impl/Module_76467B.ț Lorg/rusherhack/core/setting/NumberSetting;
      // c5: ldc2_w 2665162575636306703
      // c8: lload 2
      // c9: pop2
      // ca: pop2
      // cb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // ce: checkcast java/lang/Float
      // d1: ldc2_w 2648416471624006173
      // d4: lload 2
      // d5: pop2
      // d6: pop2
      // d7: invokevirtual java/lang/Float.floatValue ()F
      // da: f2d
      // db: dreturn
      // dc: ldc2_w 2664702680771024806
      // df: lload 2
      // e0: pop2
      // e1: pop2
      // e2: checkcast java/lang/MatchException
      // e5: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e8: athrow
      // e9: ldc2_w 128.0
      // ec: dreturn
      // ed: dload 0
      // ee: dreturn
   }

   public static boolean shouldRenderString(
      class_12233 param0, class_332 param1, class_327 param2, class_5481 param3, int param4, int param5, int param6, class_7590 param7
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 1758439943831
      // 06: lxor
      // 07: lstore 8
      // 09: aload 0
      // 0a: aload 1
      // 0b: astore 0
      // 0c: astore 1
      // 0d: ldc2_w 4584653586249867830
      // 10: lload 8
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 17: new org/rusherhack/client/impl/events/game/render/C_4A7B47
      // 1a: dup
      // 1b: aload 1
      // 1c: aload 0
      // 1d: aload 3
      // 1e: aload 7
      // 20: iload 4
      // 22: iload 5
      // 24: iload 6
      // 26: invokespecial org/rusherhack/client/impl/events/game/render/C_4A7B47.<init> (Lnet/minecraft/class_338$class_12233;Lnet/minecraft/class_332;Lnet/minecraft/class_5481;Lnet/minecraft/class_303$class_7590;III)V
      // 29: astore 0
      // 2a: astore 10
      // 2c: ldc2_w 4579304029407823891
      // 2f: lload 8
      // 31: pop2
      // 32: pop2
      // 33: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 36: aload 0
      // 37: ldc2_w 4578735716221088412
      // 3a: lload 8
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast org/rusherhack/core/event/type/Event
      // 41: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 44: aload 0
      // 45: ldc2_w 4566215582569897263
      // 48: lload 8
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 4f: aload 10
      // 51: ifnonnull 81
      // 54: ifne 7d
      // 57: goto 68
      // 5a: ldc2_w 4568290710648147001
      // 5d: lload 8
      // 5f: pop2
      // 60: pop2
      // 61: checkcast java/lang/MatchException
      // 64: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 67: athrow
      // 68: bipush 4
      // 69: bipush 5
      // 6a: ixor
      // 6b: dup
      // 6c: dup
      // 6d: pop2
      // 6e: ireturn
      // 6f: ldc2_w 4568290710648147001
      // 72: lload 8
      // 74: pop2
      // 75: pop2
      // 76: checkcast java/lang/MatchException
      // 79: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7c: athrow
      // 7d: bipush 0
      // 7e: bipush 1
      // 7f: dup
      // 80: pop2
      // 81: ireturn
   }

   public static class_1297 getEntityRenderStateEntity(class_10017 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 34406512146174
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2879745158809385567
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: aload 3
      // 18: ifnonnull 43
      // 1b: instanceof org/rusherhack/mixin/duck/ExtEntityRenderState
      // 1e: ifeq 70
      // 21: goto 31
      // 24: ldc2_w 2813846935020590160
      // 27: lload 1
      // 28: pop2
      // 29: pop2
      // 2a: checkcast java/lang/MatchException
      // 2d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 30: athrow
      // 31: aload 4
      // 33: goto 43
      // 36: ldc2_w 2813846935020590160
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast java/lang/MatchException
      // 3f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 42: athrow
      // 43: checkcast org/rusherhack/mixin/duck/ExtEntityRenderState
      // 46: astore 0
      // 47: ldc2_w 2869331607408466995
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 50: ldc2_w 2824613131480060705
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 59: aload 3
      // 5a: ifnonnull 91
      // 5d: ifnonnull 7f
      // 60: goto 70
      // 63: ldc2_w 2813846935020590160
      // 66: lload 1
      // 67: pop2
      // 68: pop2
      // 69: checkcast java/lang/MatchException
      // 6c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6f: athrow
      // 70: aconst_null
      // 71: areturn
      // 72: ldc2_w 2813846935020590160
      // 75: lload 1
      // 76: pop2
      // 77: pop2
      // 78: checkcast java/lang/MatchException
      // 7b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7e: athrow
      // 7f: ldc2_w 2869331607408466995
      // 82: lload 1
      // 83: pop2
      // 84: pop2
      // 85: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 88: ldc2_w 2824613131480060705
      // 8b: lload 1
      // 8c: pop2
      // 8d: pop2
      // 8e: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 91: aload 0
      // 92: ldc2_w 2880486050271463141
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: invokeinterface org/rusherhack/mixin/duck/ExtEntityRenderState.rusherhack$getEntityId ()I 1
      // 9d: ldc2_w 2814283086260535968
      // a0: lload 1
      // a1: pop2
      // a2: pop2
      // a3: invokevirtual net/minecraft/class_638.method_8469 (I)Lnet/minecraft/class_1297;
      // a6: areturn
   }

   public static void shouldRenderBlockFace(class_2680 param0, CallbackInfoReturnable<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 135941303373963
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 109084882043264042
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 101340907240800672
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/mixin/MixinHelper.Մ Z
      // 20: ifeq ab
      // 23: ldc2_w 93135804204950431
      // 26: lload 2
      // 27: pop2
      // 28: pop2
      // 29: getstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 2c: aload 4
      // 2e: ifnonnull 5d
      // 31: goto 41
      // 34: ldc2_w 106307418435056165
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: checkcast java/lang/MatchException
      // 3d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 40: athrow
      // 41: ifnull ab
      // 44: goto 54
      // 47: ldc2_w 106307418435056165
      // 4a: lload 2
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast java/lang/MatchException
      // 50: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 53: athrow
      // 54: ldc2_w 93135804204950431
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: getstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 5d: ldc2_w 107092781972824875
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 66: ifeq ab
      // 69: aload 0
      // 6a: ldc2_w 93135804204950431
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: getstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 73: aload 1
      // 74: ldc2_w 88024911814827382
      // 77: lload 2
      // 78: pop2
      // 79: pop2
      // 7a: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 7d: ldc2_w 109322607339977009
      // 80: lload 2
      // 81: pop2
      // 82: pop2
      // 83: checkcast net/minecraft/class_2248
      // 86: invokevirtual org/rusherhack/client/impl/Module_A93C6F.ǡ (Lnet/minecraft/class_2248;)Z
      // 89: ldc2_w 104838904349167260
      // 8c: lload 2
      // 8d: pop2
      // 8e: pop2
      // 8f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 92: ldc2_w 100790540176205085
      // 95: lload 2
      // 96: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: goto ab
      // 9e: ldc2_w 106307418435056165
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: checkcast java/lang/MatchException
      // a7: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // aa: athrow
      // ab: return
   }

   public static void onApplyItemTransforms(class_4587 var0, class_1306 var1, boolean var2, CallbackInfo var3) {
      long var4 = a ^ 59128233423323L;
      C_70260F var7 = new C_70260F(var0, var1, var2);
      long var9 = 6971784012590683999L;
      long var10002 = 6973502417369902544L;
      C_D4316F.Վ.post(var7);
   }

   public static void onRenderScreenBackground(class_437 var0, class_332 var1, CallbackInfo var2) {
      long var3 = a ^ 44080940641477L;
      EventRenderScreen$Background var7 = new EventRenderScreen$Background(var0, var1);

      try {
         long var9 = -153442007377737151L;
         long var10002 = -155156132153872178L;
         C_D4316F.Վ.post(var7);
         long var10 = -212692350381564035L;
         if (var7.isCancelled()) {
            c<"Á">(var2, -157664318037742262L, var3);
         }
      } catch (MatchException var5) {
         long var10001 = -200412672333148565L;
         throw a(var5);
      }
   }

   public static void setBoatInput(class_10255 param0, boolean param1, boolean param2, CallbackInfo param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 120362009383379
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 4673499239144529266
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 013: astore 6
      // 015: aload 0
      // 016: aload 3
      // 017: astore 0
      // 018: astore 3
      // 019: ldc2_w 4668815243167661051
      // 01c: lload 4
      // 01e: pop2
      // 01f: pop2
      // 020: getstatic org/rusherhack/mixin/MixinHelper.Ѱ Z
      // 023: ifeq 035
      // 026: return
      // 027: ldc2_w 4621177948010328957
      // 02a: lload 4
      // 02c: pop2
      // 02d: pop2
      // 02e: checkcast java/lang/MatchException
      // 031: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 034: athrow
      // 035: ldc2_w 4682789064965798686
      // 038: lload 4
      // 03a: pop2
      // 03b: pop2
      // 03c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03f: ldc2_w 4617341081485253316
      // 042: lload 4
      // 044: pop2
      // 045: pop2
      // 046: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 049: ifnull 185
      // 04c: aload 3
      // 04d: ldc2_w 4682789064965798686
      // 050: lload 4
      // 052: pop2
      // 053: pop2
      // 054: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 057: ldc2_w 4617341081485253316
      // 05a: lload 4
      // 05c: pop2
      // 05d: pop2
      // 05e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 061: ldc2_w 4621664271263677753
      // 064: lload 4
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual net/minecraft/class_1297.method_49694 ()Lnet/minecraft/class_1297;
      // 06b: ldc2_w 4624385628483136140
      // 06e: lload 4
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 075: aload 6
      // 077: ifnonnull 0c4
      // 07a: goto 08b
      // 07d: ldc2_w 4621177948010328957
      // 080: lload 4
      // 082: pop2
      // 083: pop2
      // 084: checkcast java/lang/MatchException
      // 087: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08a: athrow
      // 08b: ifeq 185
      // 08e: goto 09f
      // 091: ldc2_w 4621177948010328957
      // 094: lload 4
      // 096: pop2
      // 097: pop2
      // 098: checkcast java/lang/MatchException
      // 09b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09e: athrow
      // 09f: ldc2_w 4629297834120518832
      // 0a2: lload 4
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: getstatic org/rusherhack/client/impl/Module_7C0FA7.ȝ Lorg/rusherhack/client/impl/Module_7C0FA7;
      // 0a9: ldc2_w 4621940638868759155
      // 0ac: lload 4
      // 0ae: pop2
      // 0af: pop2
      // 0b0: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 0b3: goto 0c4
      // 0b6: ldc2_w 4621177948010328957
      // 0b9: lload 4
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast java/lang/MatchException
      // 0c0: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c3: athrow
      // 0c4: aload 6
      // 0c6: ifnonnull 119
      // 0c9: ifeq 185
      // 0cc: goto 0dd
      // 0cf: ldc2_w 4621177948010328957
      // 0d2: lload 4
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast java/lang/MatchException
      // 0d9: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0dc: athrow
      // 0dd: ldc2_w 4629297834120518832
      // 0e0: lload 4
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: getstatic org/rusherhack/client/impl/Module_7C0FA7.ȝ Lorg/rusherhack/client/impl/Module_7C0FA7;
      // 0e7: ldc2_w 4612075467825755236
      // 0ea: lload 4
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: getfield org/rusherhack/client/impl/Module_7C0FA7.Ѽ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f1: ldc2_w 4622904445910581204
      // 0f4: lload 4
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0fb: checkcast java/lang/Boolean
      // 0fe: ldc2_w 4625464630141256542
      // 101: lload 4
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 108: goto 119
      // 10b: ldc2_w 4621177948010328957
      // 10e: lload 4
      // 110: pop2
      // 111: pop2
      // 112: checkcast java/lang/MatchException
      // 115: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 118: athrow
      // 119: aload 6
      // 11b: ifnonnull 149
      // 11e: ifeq 185
      // 121: goto 132
      // 124: ldc2_w 4621177948010328957
      // 127: lload 4
      // 129: pop2
      // 12a: pop2
      // 12b: checkcast java/lang/MatchException
      // 12e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 131: athrow
      // 132: bipush 3
      // 133: bipush 1
      // 134: ishr
      // 135: dup
      // 136: dup
      // 137: pop2
      // 138: goto 149
      // 13b: ldc2_w 4621177948010328957
      // 13e: lload 4
      // 140: pop2
      // 141: pop2
      // 142: checkcast java/lang/MatchException
      // 145: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 148: athrow
      // 149: ldc2_w 4668815243167661051
      // 14c: lload 4
      // 14e: pop2
      // 14f: pop2
      // 150: putstatic org/rusherhack/mixin/MixinHelper.Ѱ Z
      // 153: aload 0
      // 154: aload 3
      // 155: bipush 3
      // 156: bipush 3
      // 157: ixor
      // 158: bipush 1
      // 159: dup
      // 15a: pop2
      // 15b: bipush 3
      // 15c: bipush 2
      // 15d: ishr
      // 15e: dup_x2
      // 15f: bipush 1
      // 160: dup
      // 161: pop2
      // 162: iload 1
      // 163: iload 2
      // 164: ldc2_w 4615151370043857477
      // 167: lload 4
      // 169: pop2
      // 16a: pop2
      // 16b: invokevirtual net/minecraft/class_10255.method_64487 (ZZZZ)V
      // 16e: bipush 1
      // 16f: dup
      // 170: pop2
      // 171: ldc2_w 4668815243167661051
      // 174: lload 4
      // 176: pop2
      // 177: pop2
      // 178: putstatic org/rusherhack/mixin/MixinHelper.Ѱ Z
      // 17b: ldc2_w 4672933505318359132
      // 17e: lload 4
      // 180: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: return
   }

   public static void getSwingSpeed(class_1309 param0, CallbackInfoReturnable<Integer> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 80963210167478
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3044787258928068585
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 4
      // 01a: ifnonnull 031
      // 01d: ifnull 123
      // 020: goto 030
      // 023: ldc2_w -3079164681358170600
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: checkcast java/lang/MatchException
      // 02c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02f: athrow
      // 030: aload 1
      // 031: ldc2_w -3055200808180175237
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03a: ldc2_w -3066612788042494047
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 043: ldc2_w -3070527240927992361
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 04c: aload 4
      // 04e: ifnonnull 09b
      // 051: ifeq 123
      // 054: goto 064
      // 057: ldc2_w -3079164681358170600
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast java/lang/MatchException
      // 060: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 063: athrow
      // 064: ldc2_w -3053186600608374108
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: getstatic org/rusherhack/client/impl/Module_0285D3.Ϛ Lorg/rusherhack/client/impl/Module_0285D3;
      // 06d: aload 4
      // 06f: ifnonnull 0cd
      // 072: goto 082
      // 075: ldc2_w -3079164681358170600
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast java/lang/MatchException
      // 07e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 081: athrow
      // 082: ldc2_w -3080098959985248490
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 08b: goto 09b
      // 08e: ldc2_w -3079164681358170600
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: checkcast java/lang/MatchException
      // 097: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09a: athrow
      // 09b: ifeq 123
      // 09e: aload 0
      // 09f: aload 4
      // 0a1: ifnonnull 0d1
      // 0a4: goto 0b4
      // 0a7: ldc2_w -3079164681358170600
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast java/lang/MatchException
      // 0b0: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b3: athrow
      // 0b4: ldc2_w -3063432502478136278
      // 0b7: lload 2
      // 0b8: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: goto 0cd
      // 0c0: ldc2_w -3079164681358170600
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast java/lang/MatchException
      // 0c9: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cc: athrow
      // 0cd: ifnull 123
      // 0d0: aload 0
      // 0d1: dup
      // 0d2: ldc2_w -3063432502478136278
      // 0d5: lload 2
      // 0d6: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: checkcast java/lang/Integer
      // 0de: ldc2_w -3046419024726698225
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokevirtual java/lang/Integer.intValue ()I
      // 0e7: i2f
      // 0e8: ldc2_w -3053186600608374108
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: getstatic org/rusherhack/client/impl/Module_0285D3.Ϛ Lorg/rusherhack/client/impl/Module_0285D3;
      // 0f1: ldc2_w -3066264113849433074
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getfield org/rusherhack/client/impl/Module_0285D3.Ǵ Lorg/rusherhack/core/setting/NumberSetting;
      // 0fa: ldc2_w -3079617939492345167
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 103: checkcast java/lang/Float
      // 106: ldc2_w -3062623329746302045
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: invokevirtual java/lang/Float.floatValue ()F
      // 10f: fdiv
      // 110: f2i
      // 111: ldc2_w -3063793531730053024
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11a: ldc2_w -3072820025295048416
      // 11d: lload 2
      // 11e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: return
   }

   public static void onRenderPanorama(class_332 var0, CallbackInfo var1) {
      long var2 = a ^ 52711567616414L;
      C_68C14B var6 = new C_68C14B(var0);

      try {
         long var10000 = 8684587876143140634L;
         long var10002 = 8683997495416796565L;
         C_D4316F.Վ.post(var6);
         long var7 = 8671499150163827238L;
         if (var6.isCancelled()) {
            c<"Á">(var1, 8688810120262887441L, var2);
         }
      } catch (MatchException var5) {
         long var10001 = 8677585851784694576L;
         throw a(var5);
      }
   }

   public static void getPigInput(class_1452 param0, CallbackInfoReturnable<class_243> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 97535588667855
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -9167166062099604114
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -9160130212567745790
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: ldc2_w -9221081765803533608
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 028: ifnull 079
      // 02b: aload 5
      // 02d: ldc2_w -9160130212567745790
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 036: ldc2_w -9221081765803533608
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 03f: ldc2_w -9215371914100976116
      // 042: lload 2
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 048: ldc2_w -9210564066804287345
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 051: aload 4
      // 053: ifnonnull 08c
      // 056: goto 066
      // 059: ldc2_w -9206046900538838175
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast java/lang/MatchException
      // 062: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 065: athrow
      // 066: ifne 07a
      // 069: goto 079
      // 06c: ldc2_w -9206046900538838175
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: checkcast java/lang/MatchException
      // 075: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 078: athrow
      // 079: return
      // 07a: ldc2_w -9163790555315779204
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: getstatic org/rusherhack/client/impl/Module_E4C5BA.Ε Lorg/rusherhack/client/impl/Module_E4C5BA;
      // 083: ldc2_w -9207509076307926417
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 08c: aload 4
      // 08e: ifnonnull 0db
      // 091: ifeq 113
      // 094: goto 0a4
      // 097: ldc2_w -9206046900538838175
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast java/lang/MatchException
      // 0a0: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a3: athrow
      // 0a4: ldc2_w -9163790555315779204
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getstatic org/rusherhack/client/impl/Module_E4C5BA.Ε Lorg/rusherhack/client/impl/Module_E4C5BA;
      // 0ad: ldc2_w -9211173846986978930
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getfield org/rusherhack/client/impl/Module_E4C5BA.û Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b6: ldc2_w -9206502388832190520
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0bf: checkcast java/lang/Boolean
      // 0c2: ldc2_w -9210769083589868734
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0cb: goto 0db
      // 0ce: ldc2_w -9206046900538838175
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast java/lang/MatchException
      // 0d7: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0da: athrow
      // 0db: ifeq 113
      // 0de: ldc2_w -9223158962214315717
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 0e7: astore 0
      // 0e8: new net/minecraft/class_243
      // 0eb: aload 1
      // 0ec: dup_x1
      // 0ed: dup
      // 0ee: pop2
      // 0ef: dup
      // 0f0: aload 0
      // 0f1: ldc2_w -9212769870132697649
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.x ()F
      // 0fa: f2d
      // 0fb: dconst_0
      // 0fc: aload 0
      // 0fd: ldc2_w -9218254323309190803
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.y ()F
      // 106: f2d
      // 107: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 10a: ldc2_w -9213741000631475111
      // 10d: lload 2
      // 10e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: return
   }

   public static void sendChatCommand(String var0, CallbackInfo var1, class_634 var2) {
      long var3 = a ^ 24881076127392L;
      EventChatCommand var6 = new EventChatCommand(var0);

      try {
         long var10000 = 6321897159991631908L;
         long var10002 = 6322483125423446699L;
         C_D4316F.Վ.post(var6);
         long var7 = 6298675339097470232L;
         if (var6.isCancelled()) {
            c<"Á">(var1, 6317111657216706351L, var3);
         }
      } catch (MatchException var5) {
         long var10001 = 6292306081240720398L;
         throw a(var5);
      }
   }

   public static void onMouseScroll(long var0, double var2, double var4, CallbackInfo var6) {
      long var7 = a ^ 15198762089648L;
      EventMouse$Scroll var1 = new EventMouse$Scroll(var2, var4);

      try {
         long var10000 = -5932374806354798028L;
         long var10002 = -5931834908407177029L;
         C_D4316F.Վ.post(var1);
         long var10 = -5946589157382025464L;
         if (var1.isCancelled()) {
            c<"Á">(var6, -5928152290580660929L, var7);
         }
      } catch (MatchException var9) {
         long var10001 = -5961964940988850658L;
         throw a(var9);
      }
   }

   public static void getTabListPlayers(CallbackInfoReturnable<List<class_640>> var0, Comparator<class_640> var1) {
      long var2 = a ^ 76709184232055L;
      Comparator var5 = var1;
      CallbackInfoReturnable var6 = var0;

      try {
         long var7 = 5433694690573390677L;
         long var8 = 5440425548306966999L;
         if (Module_43DA93.v.isToggled()) {
            var8 = 5433694690573390677L;
            Module_43DA93 var10 = Module_43DA93.v;
            long var10002 = 5429286626664886458L;
            long var10003 = 5453929020108444000L;
            var10003 = 5444887361696400603L;
            var10003 = 5447479920722631876L;
            Collection var11 = Globals.mc.field_1724.field_3944.method_45732();
            var10003 = 5435162412828580616L;
            Stream var12 = var11.stream();
            long var10004 = 5457345053053629950L;
            Stream var13 = var12.sorted(var5);
            var10003 = 5457653900089411051L;
            List var14 = var13.toList();
            var10003 = 5449203376483202850L;
            c<"Á">(var6, var10.ȹ(var14), 5447712952387399649L, var2);
         }
      } catch (MatchException var4) {
         long var10001 = 5441914534828390617L;
         throw a(var4);
      }
   }

   public static void addParticle(class_703 var0, double var1, double var3, double var5, CallbackInfo var7) {
      long var8 = a ^ 25450178074667L;
      CallbackInfo var11 = var7;
      C_E4FEAC var12 = new C_E4FEAC(var0, var1, var3, var5);

      try {
         long var14 = -3949407849511338321L;
         long var10002 = -3947693819442330592L;
         C_D4316F.Վ.post(var12);
         long var15 = -3899446172136477805L;
         if (var12.isCancelled()) {
            c<"Á">(var11, -3953630432368059996L, var8);
         }
      } catch (MatchException var10) {
         long var10001 = -3901873685102544251L;
         throw a(var10);
      }
   }

   public static void isKeyMappingDown(CallbackInfoReturnable<Boolean> var0, class_304 var1) {
      long var2 = a ^ 26166805584876L;
      CallbackInfoReturnable var7 = var0;
      Boolean var10003 = (Boolean)c<"Á">(var0, -3880169729312128144L, var2);
      long var10004 = -3886737146068694687L;
      C_3EE415 var6 = new C_3EE415(var1, var10003);

      try {
         long var8 = -3821336626483118744L;
         long var10002 = -3823000233636886553L;
         C_D4316F.Վ.post(var6);
         long var9 = -3880736075463635859L;
         if (var6.ѓ() != c<"Á">(var7, -3884606080951918534L, var2)) {
            var10002 = -3880736075463635859L;
            boolean var10 = var6.ѓ();
            var10002 = -3885733454538586629L;
            c<"Á">(var7, var10, -3890696552325058950L, var2);
         }
      } catch (MatchException var4) {
         long var10001 = -3882452078778336958L;
         throw a(var4);
      }
   }

   public static void getPigPassenger(class_1452 param0, CallbackInfoReturnable<class_1309> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 123423712706657
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7968688545712223040
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -7976289528115402068
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w -7951657058894165130
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 029: ifnull 079
      // 02c: aload 1
      // 02d: ldc2_w -7976289528115402068
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 036: ldc2_w -7951657058894165130
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 03f: ldc2_w -7948214645532768350
      // 042: lload 2
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 048: ldc2_w -7961334781449918175
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 051: aload 4
      // 053: ifnonnull 08c
      // 056: goto 066
      // 059: ldc2_w -7956833686968868145
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast java/lang/MatchException
      // 062: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 065: athrow
      // 066: ifne 07a
      // 069: goto 079
      // 06c: ldc2_w -7956833686968868145
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: checkcast java/lang/MatchException
      // 075: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 078: athrow
      // 079: return
      // 07a: ldc2_w -7963061235207710510
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: getstatic org/rusherhack/client/impl/Module_E4C5BA.Ε Lorg/rusherhack/client/impl/Module_E4C5BA;
      // 083: ldc2_w -7956044480058281023
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 08c: aload 4
      // 08e: ifnonnull 0db
      // 091: ifeq 10a
      // 094: goto 0a4
      // 097: ldc2_w -7956833686968868145
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast java/lang/MatchException
      // 0a0: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a3: athrow
      // 0a4: ldc2_w -7963061235207710510
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getstatic org/rusherhack/client/impl/Module_E4C5BA.Ε Lorg/rusherhack/client/impl/Module_E4C5BA;
      // 0ad: ldc2_w -7960817377683630048
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getfield org/rusherhack/client/impl/Module_E4C5BA.û Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b6: ldc2_w -7956235263304323482
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0bf: checkcast java/lang/Boolean
      // 0c2: ldc2_w -7961538802342046996
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0cb: goto 0db
      // 0ce: ldc2_w -7956833686968868145
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast java/lang/MatchException
      // 0d7: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0da: athrow
      // 0db: ifeq 10a
      // 0de: aload 0
      // 0df: ldc2_w -7976289528115402068
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e8: ldc2_w -7951657058894165130
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f1: ldc2_w -7958951713296566793
      // 0f4: lload 2
      // 0f5: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: goto 10a
      // 0fd: ldc2_w -7956833686968868145
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: checkcast java/lang/MatchException
      // 106: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 109: athrow
      // 10a: return
   }

   public static void mayInteractWithInventoryArmorSlot(CallbackInfoReturnable<Boolean> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 100699284719530
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6242741329349872395
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 6218058483690062266
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_E56D34.կ Lorg/rusherhack/client/impl/Module_E56D34;
      // 1b: ldc2_w 6223227463653061642
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 3
      // 25: ifnonnull 72
      // 28: ifeq 9e
      // 2b: goto 3b
      // 2e: ldc2_w 6221879282232075524
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w 6218058483690062266
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_E56D34.կ Lorg/rusherhack/client/impl/Module_E56D34;
      // 44: ldc2_w 6244828532237424734
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_E56D34.І Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 6223673400164542893
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w 6217717850211882279
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: goto 72
      // 65: ldc2_w 6221879282232075524
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/MatchException
      // 6e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71: athrow
      // 72: ifeq 9e
      // 75: aload 0
      // 76: bipush 3
      // 77: bipush 5
      // 78: iand
      // 79: dup
      // 7a: dup
      // 7b: pop2
      // 7c: ldc2_w 6220973410069961149
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 85: ldc2_w 6216995264317452860
      // 88: lload 1
      // 89: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: goto 9e
      // 91: ldc2_w 6221879282232075524
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: checkcast java/lang/MatchException
      // 9a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9d: athrow
      // 9e: return
   }

   public static void getFramerateLimit(CallbackInfoReturnable<Integer> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 93177742406856
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6503018630192007063
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -6545095743455599133
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/mixin/MixinHelper.Մ Z
      // 1b: ifeq cb
      // 1e: ldc2_w -6555686016833355152
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: getstatic org/rusherhack/client/impl/Module_8F57E9.Ƚ Lorg/rusherhack/client/impl/Module_8F57E9;
      // 27: aload 3
      // 28: ifnonnull 57
      // 2b: goto 3b
      // 2e: ldc2_w -6540773580401355162
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ifnull cb
      // 3e: goto 4e
      // 41: ldc2_w -6540773580401355162
      // 44: lload 1
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/MatchException
      // 4a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4d: athrow
      // 4e: ldc2_w -6555686016833355152
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: getstatic org/rusherhack/client/impl/Module_8F57E9.Ƚ Lorg/rusherhack/client/impl/Module_8F57E9;
      // 57: ldc2_w -6539412146963740824
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 60: aload 3
      // 61: ifnonnull 99
      // 64: ifeq cb
      // 67: goto 77
      // 6a: ldc2_w -6540773580401355162
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast java/lang/MatchException
      // 73: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 76: athrow
      // 77: ldc2_w -6492042142797373947
      // 7a: lload 1
      // 7b: pop2
      // 7c: pop2
      // 7d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 80: ldc2_w -6497007073116469115
      // 83: lload 1
      // 84: pop2
      // 85: pop2
      // 86: invokevirtual net/minecraft/class_310.method_1569 ()Z
      // 89: goto 99
      // 8c: ldc2_w -6540773580401355162
      // 8f: lload 1
      // 90: pop2
      // 91: pop2
      // 92: checkcast java/lang/MatchException
      // 95: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 98: athrow
      // 99: ifne cb
      // 9c: aload 0
      // 9d: ldc2_w -6521400319580351707
      // a0: lload 1
      // a1: pop2
      // a2: pop2
      // a3: getstatic org/rusherhack/client/impl/Module_8F57E9.ɱ Lorg/rusherhack/core/setting/NumberSetting;
      // a6: ldc2_w -6540103172009092401
      // a9: lload 1
      // aa: pop2
      // ab: pop2
      // ac: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // af: checkcast java/lang/Integer
      // b2: ldc2_w -6546761149465394850
      // b5: lload 1
      // b6: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: goto cb
      // be: ldc2_w -6540773580401355162
      // c1: lload 1
      // c2: pop2
      // c3: pop2
      // c4: checkcast java/lang/MatchException
      // c7: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ca: athrow
      // cb: return
   }

   public static void getBlockShadeBrightness(CallbackInfoReturnable<Float> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 43549059580427
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1370167579983662762
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 1434490199289549600
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/mixin/MixinHelper.Մ Z
      // 1b: ifeq 87
      // 1e: ldc2_w 1426161955246354719
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: getstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 27: aload 3
      // 28: ifnonnull 57
      // 2b: goto 3b
      // 2e: ldc2_w 1439447845704589477
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ifnull 87
      // 3e: goto 4e
      // 41: ldc2_w 1439447845704589477
      // 44: lload 1
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/MatchException
      // 4a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4d: athrow
      // 4e: ldc2_w 1426161955246354719
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: getstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 57: ldc2_w 1440066016798093739
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 60: ifeq 87
      // 63: aload 0
      // 64: fconst_1
      // 65: ldc2_w 1437657586313501445
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6e: ldc2_w 1433913033705338781
      // 71: lload 1
      // 72: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: goto 87
      // 7a: ldc2_w 1439447845704589477
      // 7d: lload 1
      // 7e: pop2
      // 7f: pop2
      // 80: checkcast java/lang/MatchException
      // 83: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 86: athrow
      // 87: return
   }

   public static boolean isUsingNoSlowItems() {
      long var0 = a ^ 77281173841420L;
      long var10000 = 3967444459225331504L;
      long var10001 = 3971414861987139333L;
      return Module_CC6D98.Ֆ.Ʋ();
   }

   public static boolean onRenderScreen(
      class_437 param0, class_332 param1, CallbackInfoReturnable<Integer> param2, CallbackInfoReturnable<Integer> param3, float param4, int param5
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 22786905545292
      // 06: lxor
      // 07: lstore 6
      // 09: aload 0
      // 0a: aload 1
      // 0b: astore 0
      // 0c: astore 1
      // 0d: ldc2_w 812023445544883949
      // 10: lload 6
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 17: new org/rusherhack/client/api/events/render/EventRenderScreen
      // 1a: dup
      // 1b: aload 1
      // 1c: aload 0
      // 1d: aload 2
      // 1e: ldc2_w 843727479595904146
      // 21: lload 6
      // 23: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 3
      // 29: ldc2_w 843727479595904146
      // 2c: lload 6
      // 2e: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: fload 4
      // 35: invokespecial org/rusherhack/client/api/events/render/EventRenderScreen.<init> (Lnet/minecraft/class_437;Lnet/minecraft/class_332;IIF)V
      // 38: astore 0
      // 39: astore 8
      // 3b: ldc2_w 817370212550016200
      // 3e: lload 6
      // 40: pop2
      // 41: pop2
      // 42: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 45: aload 0
      // 46: iload 5
      // 48: ldc2_w 862514517464116346
      // 4b: lload 6
      // 4d: pop2
      // 4e: pop2
      // 4f: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 52: ldc2_w 829300873743535284
      // 55: lload 6
      // 57: pop2
      // 58: pop2
      // 59: checkcast org/rusherhack/core/event/stage/Stage
      // 5c: checkcast org/rusherhack/core/event/type/Event
      // 5f: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 62: aload 3
      // 63: aload 0
      // 64: dup_x1
      // 65: aload 2
      // 66: aload 0
      // 67: ldc2_w 815723172841633025
      // 6a: lload 6
      // 6c: pop2
      // 6d: pop2
      // 6e: invokevirtual org/rusherhack/client/api/events/render/EventRenderScreen.getMouseX ()I
      // 71: ldc2_w 829054961074562714
      // 74: lload 6
      // 76: pop2
      // 77: pop2
      // 78: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7b: ldc2_w 838086711192596442
      // 7e: lload 6
      // 80: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: ldc2_w 811642817510217192
      // 88: lload 6
      // 8a: pop2
      // 8b: pop2
      // 8c: invokevirtual org/rusherhack/client/api/events/render/EventRenderScreen.getMouseY ()I
      // 8f: ldc2_w 829054961074562714
      // 92: lload 6
      // 94: pop2
      // 95: pop2
      // 96: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 99: ldc2_w 838086711192596442
      // 9c: lload 6
      // 9e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: ldc2_w 830177188693649908
      // a6: lload 6
      // a8: pop2
      // a9: pop2
      // aa: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // ad: aload 8
      // af: ifnonnull df
      // b2: ifne db
      // b5: goto c6
      // b8: ldc2_w 846326065608489186
      // bb: lload 6
      // bd: pop2
      // be: pop2
      // bf: checkcast java/lang/MatchException
      // c2: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // c5: athrow
      // c6: bipush 3
      // c7: bipush 1
      // c8: ishr
      // c9: dup
      // ca: dup
      // cb: pop2
      // cc: ireturn
      // cd: ldc2_w 846326065608489186
      // d0: lload 6
      // d2: pop2
      // d3: pop2
      // d4: checkcast java/lang/MatchException
      // d7: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // da: athrow
      // db: bipush 0
      // dc: bipush 1
      // dd: dup
      // de: pop2
      // df: ireturn
   }

   public static void onRenderBlock(class_2680 param0, CallbackInfo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 38751805665271
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 9151266625235231574
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 9084976068028841692
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/mixin/MixinHelper.Մ Z
      // 20: ifeq ca
      // 23: ldc2_w 9094661113706241251
      // 26: lload 2
      // 27: pop2
      // 28: pop2
      // 29: getstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 2c: aload 4
      // 2e: ifnonnull 5d
      // 31: goto 41
      // 34: ldc2_w 9080935345591815513
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: checkcast java/lang/MatchException
      // 3d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 40: athrow
      // 41: ifnull ca
      // 44: goto 54
      // 47: ldc2_w 9080935345591815513
      // 4a: lload 2
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast java/lang/MatchException
      // 50: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 53: athrow
      // 54: ldc2_w 9094661113706241251
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: getstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 5d: ldc2_w 9079292911706365015
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 66: aload 4
      // 68: ifnonnull ad
      // 6b: ifeq ca
      // 6e: goto 7e
      // 71: ldc2_w 9080935345591815513
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: checkcast java/lang/MatchException
      // 7a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7d: athrow
      // 7e: ldc2_w 9094661113706241251
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: getstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 87: aload 1
      // 88: ldc2_w 9098646380768846346
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 91: ldc2_w 9149129476434445901
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_2248
      // 9a: invokevirtual org/rusherhack/client/impl/Module_A93C6F.ǡ (Lnet/minecraft/class_2248;)Z
      // 9d: goto ad
      // a0: ldc2_w 9080935345591815513
      // a3: lload 2
      // a4: pop2
      // a5: pop2
      // a6: checkcast java/lang/MatchException
      // a9: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ac: athrow
      // ad: ifne ca
      // b0: aload 0
      // b1: ldc2_w 9150705359122968184
      // b4: lload 2
      // b5: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: goto ca
      // bd: ldc2_w 9080935345591815513
      // c0: lload 2
      // c1: pop2
      // c2: pop2
      // c3: checkcast java/lang/MatchException
      // c6: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // c9: athrow
      // ca: return
   }

   public static void onTurn(class_1297 var0, double var1, double var3, CallbackInfo var5) {
      long var6 = a ^ 105646922700807L;
      CallbackInfo var10 = var5;
      class_1297 var12 = var0;

      try {
         long var14 = -8563428964918201654L;
         long var10002 = -8520781504607694064L;
         var10002 = -8503524852153470403L;
         if (!var12.equals(Globals.mc.field_1724)) {
            return;
         }
      } catch (MatchException var9) {
         long var10001 = -8505692492721882455L;
         throw a(var9);
      }

      C_EA0288 var11 = new C_EA0288(var0, var1, var3);

      try {
         long var13 = -8566808237060194685L;
         long var18 = -8567378852614192116L;
         C_D4316F.Վ.post(var11);
         long var16 = -8516846284822139969L;
         if (var11.isCancelled()) {
            c<"Á">(var10, -8571030542922196600L, var6);
         }
      } catch (MatchException var8) {
         long var15 = -8505692492721882455L;
         throw a(var8);
      }
   }

   public static void getItemTooltip(class_1799 var0, CallbackInfoReturnable<List<class_2561>> var1) {
      long var2 = a ^ 24860498213553L;
      C_778CDE var5 = new C_778CDE(var0, new ArrayList<>((Collection<? extends class_2561>)c<"Á">(var1, 3133343570621915693L, var2)));
      long var10000 = 3146577727155625013L;
      long var10002 = 3147163858298889914L;
      C_D4316F.Վ.post(var5);
      var10002 = 3145769663517246276L;
      c<"Á">(var1, var5.ǯ(), 3124505597334982439L, var2);
   }

   public static class_327 getChatFont(class_327 var0) {
      long var1 = a ^ 115736013956681L;
      long var10000 = -629245532230182120L;
      long var10002 = -603423135604805678L;
      return Module_DDD435.ā.ǽ(var0);
   }

   public static void onUpdateLightmapTexture(Vector3f var0) {
      long var1 = a ^ 121114119979193L;
      long var10000 = 5884820144788640546L;
      if (ǻ) {
         var10000 = 5887722299346788439L;
         long var10001 = 5881727267285620548L;
         var10001 = 5883238635587144357L;
         Color var4;
         Color var7 = var4 = Module_15DF97.Ӝ.ʡ.getValue();
         long var10006 = 5864033280851944838L;
         float var10005 = (float)var4.getRed() / 255.0F;
         var10006 = 5867697764240941569L;
         var0.x = var10005;
         long var10004 = 5860816519792173812L;
         float var10003 = (float)var4.getGreen() / 255.0F;
         var10004 = 5868187440225823763L;
         var0.y = var10003;
         long var10002 = 5855094283892275982L;
         float var8 = (float)var7.getBlue() / 255.0F;
         var10002 = 5872558364360817599L;
         var0.z = var8;
      }
   }

   public static boolean shouldCancelItemFramePart(int var0) {
      long var1 = a ^ 69295309729321L;
      int var3 = var0;

      EventRenderEntity$ItemFrameParts$Part var7;
      label17: {
         try {
            if (var3 == 0) {
               long var8 = 4609132865214541836L;
               var7 = EventRenderEntity$ItemFrameParts$Part.ENTITY;
               break label17;
            }
         } catch (MatchException var4) {
            long var10001 = 4601529477191978119L;
            throw a(var4);
         }

         long var10000 = 4552129730064577547L;
         var7 = EventRenderEntity$ItemFrameParts$Part.ITEM;
      }

      EventRenderEntity$ItemFrameParts$Part var5 = var7;
      EventRenderEntity$ItemFrameParts var6 = new EventRenderEntity$ItemFrameParts(var5);
      long var9 = 4553924686324189357L;
      long var10002 = 4554495198480200226L;
      C_D4316F.Վ.post(var6);
      long var10 = 4602760725802032529L;
      return var6.isCancelled();
   }

   public static void postGameStart() {
      long var0 = a ^ 85948064301092L;
      long var10000 = -7933310967951797768L;
      C_D4316F.Ѫ();
      int var2 = 4 ^ 5;
      int var10002 = 4 ^ 5;
      long var10001 = -7942312842839764721L;
      Մ = (boolean)var2;
   }

   public static void onBoatScale(class_4587 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 110151249592916
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7828219794459570443
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -7802037190984741065
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_7C0FA7.ȝ Lorg/rusherhack/client/impl/Module_7C0FA7;
      // 1b: aload 3
      // 1c: ifnonnull 54
      // 1f: ldc2_w -7808283132184219148
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 28: ifeq 61
      // 2b: goto 3b
      // 2e: ldc2_w -7807357717268602630
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w -7802037190984741065
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_7C0FA7.ȝ Lorg/rusherhack/client/impl/Module_7C0FA7;
      // 44: goto 54
      // 47: ldc2_w -7807357717268602630
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast java/lang/MatchException
      // 50: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 53: athrow
      // 54: aload 0
      // 55: ldc2_w -7803539523639504104
      // 58: lload 1
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast net/minecraft/class_4587
      // 5e: invokevirtual org/rusherhack/client/impl/Module_7C0FA7.Φ (Lnet/minecraft/class_4587;)V
      // 61: return
   }

   public static void forcePlaceItemHook(class_746 param0, class_1268 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 132585022046861
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6018373886975970860
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 6026535632118655040
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21: ldc2_w 6001612605214099866
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2a: ldc2_w 6019445192902164669
      // 2d: lload 2
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 33: aload 4
      // 35: ifnonnull 82
      // 38: ifeq 85
      // 3b: goto 4b
      // 3e: ldc2_w 6016718110045904931
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: checkcast java/lang/MatchException
      // 47: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4a: athrow
      // 4b: ldc2_w 5997256195779010873
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: getstatic org/rusherhack/client/impl/Module_3A39C1.Î Lorg/rusherhack/client/impl/Module_3A39C1;
      // 54: aload 4
      // 56: ifnonnull 8f
      // 59: goto 69
      // 5c: ldc2_w 6016718110045904931
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast java/lang/MatchException
      // 65: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 68: athrow
      // 69: ldc2_w 6015255938062283053
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 72: goto 82
      // 75: ldc2_w 6016718110045904931
      // 78: lload 2
      // 79: pop2
      // 7a: pop2
      // 7b: checkcast java/lang/MatchException
      // 7e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 81: athrow
      // 82: ifne 86
      // 85: return
      // 86: ldc2_w 5997256195779010873
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: getstatic org/rusherhack/client/impl/Module_3A39C1.Î Lorg/rusherhack/client/impl/Module_3A39C1;
      // 8f: aload 1
      // 90: aload 0
      // 91: ldc2_w 6023984944204988654
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_1268
      // 9a: invokevirtual net/minecraft/class_1309.method_5998 (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
      // 9d: ldc2_w 6025424509318543406
      // a0: lload 2
      // a1: pop2
      // a2: pop2
      // a3: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // a6: ldc2_w 6018663424303458759
      // a9: lload 2
      // aa: pop2
      // ab: pop2
      // ac: putfield org/rusherhack/client/impl/Module_3A39C1.ϣ Lnet/minecraft/class_1792;
      // af: return
   }

   public static void onEntityAdd(int var0, class_1297 var1, CallbackInfo var2, int var3) {
      long var4 = a ^ 138523649348829L;
      EventEntity$Add var7 = new EventEntity$Add(var1);

      try {
         long var10000 = -8807201777942793639L;
         EventBus var8 = C_D4316F.Վ;
         long var10003 = -8833479545587735829L;
         Stage var10002 = Stage.getStage(var3);
         var10003 = -8857685989516705243L;
         var8.post(var7, (Event)var10002);
         long var9 = -8857445200860600475L;
         if (var7.isCancelled()) {
            c<"Á">(var2, -8802416551115598510L, var4);
         }
      } catch (MatchException var6) {
         long var10001 = -8849669649378314637L;
         throw a(var6);
      }
   }

   static {
      long var20 = a ^ 79205887287769L;
      b();
      c<"s">(null, -5707360151402832285L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[13];
      int var16 = 0;
      String var15 = "\t\u009aQú$(Û\u0093l[e=¥^\b\u0081(uVã\u001aGã\u001dÎ\u000fe\u009eÍöí\u0083³wg\u008bé\n'ç\u0003\u0089\u009fVñ³Ñ±GbÍ\u000b§^\u009aÃä(þ\u0017n\u001ak½\b«ý?\u0095kÑ\u0001p;\r{ª\n\u0092Ú=Rk°>üÊ\u008b\u009b´3\u008eÃ~ï¦Ð\u008e \u0090_\u0003 d4Ä\u0004\u008a\u0088£EbñÚ>\u0014J\u007fyüç\u0099\u009b¾\u0004dý\nf\u0007' â)\tÅC´\u0017÷\u0080Î³¿\u0012.#V\b\u001e\u0095üJm\u0004\u0083ÇAïÙÛ.5ö(\u0007:Ñ÷å¿}j=x®Ã\u000b\u0002\u0092Þ6µ\u007fªèÈóKW\u0095ì¢4\u00853\u000f\u0080Í\u0098\u009e\u00936\u0015C(ÀôÝbïÊØx÷\u0090×rUËNõè\u009c\u00923¢ÁW#¦óPÁ\u0012\u0096Â½0SÜ&\u0011H°\u0094(\u001edh\u0019,\u0011?\u000bÏ\u0096y \u0099äF/_ä\nÊ×Ø\u0083ºì\u009dÓî\u0083\nXgÓ\u001a{¿ÑÌY¿(\u009aÌ\u00058\u0082,Én}38\u007fâ \u008c\u0098Üþ\u0081ë¤nÏ\u0011\u0097Å&gf$Äc\u001fu\u008a\u000bJ:I÷ ¤V\u0094\u0016¥Ný\th¢Á\u0097\u0007\u0085x34\u0088&\u008dÊï1zú\u00adÔ\u0081!\u008báz\u0010!\u001cv2ö{ðêYº\fâ!\u0093ó(";
      int var17 = "\t\u009aQú$(Û\u0093l[e=¥^\b\u0081(uVã\u001aGã\u001dÎ\u000fe\u009eÍöí\u0083³wg\u008bé\n'ç\u0003\u0089\u009fVñ³Ñ±GbÍ\u000b§^\u009aÃä(þ\u0017n\u001ak½\b«ý?\u0095kÑ\u0001p;\r{ª\n\u0092Ú=Rk°>üÊ\u008b\u009b´3\u008eÃ~ï¦Ð\u008e \u0090_\u0003 d4Ä\u0004\u008a\u0088£EbñÚ>\u0014J\u007fyüç\u0099\u009b¾\u0004dý\nf\u0007' â)\tÅC´\u0017÷\u0080Î³¿\u0012.#V\b\u001e\u0095üJm\u0004\u0083ÇAïÙÛ.5ö(\u0007:Ñ÷å¿}j=x®Ã\u000b\u0002\u0092Þ6µ\u007fªèÈóKW\u0095ì¢4\u00853\u000f\u0080Í\u0098\u009e\u00936\u0015C(ÀôÝbïÊØx÷\u0090×rUËNõè\u009c\u00923¢ÁW#¦óPÁ\u0012\u0096Â½0SÜ&\u0011H°\u0094(\u001edh\u0019,\u0011?\u000bÏ\u0096y \u0099äF/_ä\nÊ×Ø\u0083ºì\u009dÓî\u0083\nXgÓ\u001a{¿ÑÌY¿(\u009aÌ\u00058\u0082,Én}38\u007fâ \u008c\u0098Üþ\u0081ë¤nÏ\u0011\u0097Å&gf$Äc\u001fu\u008a\u000bJ:I÷ ¤V\u0094\u0016¥Ný\th¢Á\u0097\u0007\u0085x34\u0088&\u008dÊï1zú\u00adÔ\u0081!\u008báz\u0010!\u001cv2ö{ðêYº\fâ!\u0093ó("
         .length();
      char var14 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var58 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var58;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[13];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "ÂÄ\u0081´\b!\u009b\t\u009f§\u0080gü\u000eº«59_³\u0093\u0089È\u001cµ\u009dd\u0082¯Ñ\u0001y";
                     int var5 = "ÂÄ\u0081´\b!\u009b\t\u009f§\u0080gü\u000eº«59_³\u0093\u0089È\u001cµ\u009dd\u0082¯Ñ\u0001y".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var62 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var76 = -1;

                        while (true) {
                           long var8 = var62;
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
                           long var78 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var76) {
                              case 0:
                                 var28[var10001] = var78;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[6];
                                    short var29 = 5411;
                                    long var43 = 8811963895961146067L ^ var20;
                                    long var44 = -5755955600505676392L;
                                    String var30 = BlockReference.$("<enc:53a86a22>");
                                    short var45 = 20769;
                                    long var64 = 5359286864414873296L ^ var20;
                                    long var65 = -5747450561489483707L;
                                    String var46 = C_1F2043.ӭ("<enc:3ef77de8>");
                                    long var66 = -5704413096976329659L;
                                    String var31 = System.getProperty(var30, var46);
                                    var45 = 12818;
                                    long var67 = 2644337918862685669L ^ var20;
                                    long var68 = -5755955600505676392L;
                                    String var48 = BlockReference.$("<enc:7e9ffdff>");
                                    long var69 = -5755949583746366945L;
                                    Ŭ = var31.equalsIgnoreCase(var48);
                                    int var32 = 3 >> 2;
                                    boolean var70 = true;
                                    long var49 = -5748217453598314254L;
                                    Մ = (boolean)var32;
                                    int var33 = 3 >> 2;
                                    boolean var71 = true;
                                    long var50 = -5707412506491784638L;
                                    ǻ = (boolean)var33;
                                    long var51 = -5756467031342449712L;
                                    Ў = null;
                                    long var52 = -5760767558442597449L;
                                    պ = null;
                                    long var53 = -5704313607996165156L;
                                    Ε = null;
                                    int var34 = 5 >> 3;
                                    boolean var72 = true;
                                    long var54 = -5764345005469263947L;
                                    ǿ = (boolean)var34;
                                    б = new HashMap<>();
                                    int var35 = 5 >> 3;
                                    boolean var73 = true;
                                    long var55 = -5707224798403626724L;
                                    ǖ = (boolean)var35;
                                    int var36 = 3 & 4;
                                    boolean var74 = true;
                                    long var56 = -5763249766871407786L;
                                    ϒ = (boolean)var36;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var78;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u009b\u001c:\u0096BZßôá\u0098À\u0093ÎÂ\n\"";
                                 var5 = "\u009b\u001c:\u0096BZßôá\u0098À\u0093ÎÂ\n\"".length();
                                 var2 = 0;
                           }

                           byte var42 = var2;
                           var2 += 8;
                           var7 = var4.substring(var42, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var62 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var76 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var58;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "l\u0013²B\u0005=^ªë\t\u008a\fwÅ\u008d\u008c¸6Ýþ\u0019\u0004#6\u0085\u000bT.!\u0086\u009d·L\u000e\u0087x\u009cð¥R\u0088\u0091â4î\u0088½y\u0010\u009f¾Ëã6\u000b>\u0013\u009c«cÕÑ\"\u0084\u0098";
                  var17 = "l\u0013²B\u0005=^ªë\t\u008a\fwÅ\u008d\u008c¸6Ýþ\u0019\u0004#6\u0085\u000bT.!\u0086\u009d·L\u000e\u0087x\u009cð¥R\u0088\u0091â4î\u0088½y\u0010\u009f¾Ëã6\u000b>\u0013\u009c«cÕÑ\"\u0084\u0098"
                     .length();
                  var14 = '0';
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   public static void getBlockSpeedFactor(class_2248 var0, CallbackInfoReturnable<Float> var1) {
      long var2 = a ^ 7878879912193L;
      Float var10003 = (Float)c<"Á">(var1, -5707240682384459363L, var2);
      long var10004 = -5708261099299492332L;
      C_107C0D var6 = new C_107C0D(var0, var10003);

      try {
         long var10000 = -5757022594721593467L;
         long var10002 = -5756469569474069238L;
         C_D4316F.Վ.post(var6);
         long var7 = -5751128697994547112L;
         if (var6.A() != c<"Á">(var1, -5695914305619856744L, var2)) {
            var10002 = -5751128697994547112L;
            float var8 = var6.A();
            var10002 = -5694320946627725297L;
            c<"Á">(var1, var8, -5698063982307076969L, var2);
         }
      } catch (MatchException var5) {
         long var10001 = -5695977649717853265L;
         throw a(var5);
      }
   }

   public static class_437 onSetScreen(class_437 param0, CallbackInfo param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 100115578972342
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w 8772639004535399447
      // 0e: lload 3
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 14: new org/rusherhack/client/api/events/client/screen/EventScreen$Change
      // 17: dup
      // 18: ldc2_w 8762225461725725307
      // 1b: lload 3
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21: ldc2_w 8765498195992152447
      // 24: lload 3
      // 25: pop2
      // 26: pop2
      // 27: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 2a: aload 6
      // 2c: invokespecial org/rusherhack/client/api/events/client/screen/EventScreen$Change.<init> (Lnet/minecraft/class_437;Lnet/minecraft/class_437;)V
      // 2f: astore 0
      // 30: astore 5
      // 32: ldc2_w 8767855726265306674
      // 35: lload 3
      // 36: pop2
      // 37: pop2
      // 38: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 3b: aload 0
      // 3c: iload 2
      // 3d: ldc2_w 8719544845648830080
      // 40: lload 3
      // 41: pop2
      // 42: pop2
      // 43: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 46: ldc2_w 8752758471650967118
      // 49: lload 3
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast org/rusherhack/core/event/stage/Stage
      // 4f: checkcast org/rusherhack/core/event/type/Event
      // 52: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 55: aload 0
      // 56: aload 5
      // 58: ifnonnull 91
      // 5b: ldc2_w 8754767283703503630
      // 5e: lload 3
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 64: ifeq 90
      // 67: goto 77
      // 6a: ldc2_w 8738266021096524312
      // 6d: lload 3
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast java/lang/MatchException
      // 73: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 76: athrow
      // 77: aconst_null
      // 78: aload 1
      // 79: ldc2_w 8772077737349261625
      // 7c: lload 3
      // 7d: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: areturn
      // 83: ldc2_w 8738266021096524312
      // 86: lload 3
      // 87: pop2
      // 88: pop2
      // 89: checkcast java/lang/MatchException
      // 8c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8f: athrow
      // 90: aload 0
      // 91: ldc2_w 8773000628319673765
      // 94: lload 3
      // 95: pop2
      // 96: pop2
      // 97: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen$Change.getTo ()Lnet/minecraft/class_437;
      // 9a: areturn
   }

   public static void initOptions(class_315 var0) {
      long var1 = a ^ 138522695734213L;
      IMixinOptions var10000 = (IMixinOptions)var0;
      short var10003 = 4171;
      long var10004 = 4735305711661606319L ^ var1;
      var10004 = -9070036482838168999L;
      String var3 = C_1F2043.ӭ("<enc:65cae15a>");
      var10004 = -9021505115320005824L;
      class_7277 var6 = class_7172.method_42399();
      class_7303 var10005 = (var0x, var1x) -> {
         long var2 = a ^ 132104746015229L;
         Integer var6x = var1x;
         class_2561 var7x = var0x;

         class_2561 var8x;
         try {
            switch (c<"Á">(var6x, -8578297854362645948L, var2)) {
               case 70:
                  var8x = var7x;
                  break;
               case 110:
                  return c<"s">(
                     var0x,
                     c<"s">(c<"s">(a<"u">(8655, 5813403847157505561L ^ var2), -8639940355581546399L, var2), -8640048929129076044L, var2),
                     -8583798972116516155L,
                     var2
                  );
               default:
                  return c<"s">(var0x, c<"Á">(var1x, -8578297854362645948L, var2), -8642796281931334302L, var2);
            }
         } catch (MatchException var5x) {
            throw c<"s">(var5x, -8642498334811751597L, var2);
         }

         try {
            while (false) {
            }

            return c<"s">(
               var8x,
               c<"s">(c<"s">(a<"u">(9611, 4986066488914631250L ^ var2), -8630430914305628740L, var2), -8640048929129076044L, var2),
               -8583798972116516155L,
               var2
            );
         } catch (MatchException var4x) {
            throw c<"s">(var4x, -8642498334811751597L, var2);
         }
      };
      int var10008 = b<"d">(2748, 7972122679642186734L ^ var1);
      boolean var10010 = true;
      int var10009 = b<"d">(9619, 6823930444223007942L ^ var1);
      boolean var10011 = true;
      class_7174 var10006 = new class_7174(var10008, var10009);
      long var10007 = -9068026710785357179L;
      PrimitiveCodec var7 = Codec.DOUBLE;
      Function var9 = var0x -> {
         long var1x = a ^ 57160763317317L;
         long var10001x = 988418232979093478L;
         int var10000x = (int)(var0x * 40.0 + 70.0);
         var10001x = 975102288899661971L;
         return var10000x;
      };
      Function var11 = var0x -> {
         long var1x = a ^ 90896836315239L;
         long var10001x = -2780435106485085218L;
         double var10000x = ((double)var0x.intValue() - 70.0) / 40.0;
         var10001x = -2763449606589320311L;
         return var10000x;
      };
      long var13 = -9047284295681160212L;
      Codec var8 = var7.xmap(var9, var11);
      var10008 = b<"d">(25323, 964320269305482170L ^ var1);
      var10010 = true;
      long var12 = -9076991454867067117L;
      class_7172 var10001 = new class_7172(var3, var6, var10005, var10006, var8, var10008, var0x -> {
         long var1x = a ^ 77715198653639L;
         long var10000x = 2683050542712825526L;
         class_310 var3x = class_310.method_1551();
         long var10001x = 2671721922920424880L;
         var10001x = 2679173068221745906L;
         var3x.field_1769.method_3292();
      });
      long var10002 = -9061505805551656968L;
      var10000.setFov(var10001);
   }

   public static void onMousePress(long var0, int var2, int var3, int var4, CallbackInfo var5, int var6) {
      long var7 = a ^ 118460165313227L;
      int var10 = var6;
      EventMouse$Key var1 = new EventMouse$Key(var2, var3, var4);

      try {
         long var12 = -4336791735234677681L;
         EventBus var13 = C_D4316F.Վ;
         long var10003 = -4359700604622527235L;
         Stage var10002 = Stage.getStage(var10);
         var10003 = -4394040146784402381L;
         var13.post(var1, (Event)var10002);
         long var14 = -4394916453194899085L;
         if (var1.isCancelled()) {
            c<"Á">(var5, -4341014254203759804L, var7);
         }
      } catch (MatchException var9) {
         long var10001 = -4379260157490319259L;
         throw a(var9);
      }
   }

   public static class_11659 onRenderEntityMain(class_1297 param0, class_10017 param1, class_4587 param2, class_11659 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 139869537499188
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -1640286038325971819
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 013: astore 6
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 0
      // 01a: aload 6
      // 01c: ifnonnull 048
      // 01f: instanceof net/minecraft/class_10042
      // 022: ifeq 05b
      // 025: goto 036
      // 028: ldc2_w -1601405021636879718
      // 02b: lload 4
      // 02d: pop2
      // 02e: pop2
      // 02f: checkcast java/lang/MatchException
      // 032: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 035: athrow
      // 036: aload 0
      // 037: goto 048
      // 03a: ldc2_w -1601405021636879718
      // 03d: lload 4
      // 03f: pop2
      // 040: pop2
      // 041: checkcast java/lang/MatchException
      // 044: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 047: athrow
      // 048: checkcast net/minecraft/class_10042
      // 04b: dup
      // 04c: astore 8
      // 04e: ldc2_w -1601772184962016620
      // 051: lload 4
      // 053: pop2
      // 054: pop2
      // 055: getfield net/minecraft/class_10042.field_53447 F
      // 058: goto 05c
      // 05b: fconst_0
      // 05c: fstore 7
      // 05e: aload 0
      // 05f: aload 6
      // 061: ifnonnull 08d
      // 064: instanceof org/rusherhack/mixin/duck/ExtEntityRenderState
      // 067: ifeq 0a2
      // 06a: goto 07b
      // 06d: ldc2_w -1601405021636879718
      // 070: lload 4
      // 072: pop2
      // 073: pop2
      // 074: checkcast java/lang/MatchException
      // 077: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07a: athrow
      // 07b: aload 0
      // 07c: goto 08d
      // 07f: ldc2_w -1601405021636879718
      // 082: lload 4
      // 084: pop2
      // 085: pop2
      // 086: checkcast java/lang/MatchException
      // 089: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08c: athrow
      // 08d: checkcast org/rusherhack/mixin/duck/ExtEntityRenderState
      // 090: dup
      // 091: astore 9
      // 093: ldc2_w -1595422306630878990
      // 096: lload 4
      // 098: pop2
      // 099: pop2
      // 09a: invokeinterface org/rusherhack/mixin/duck/ExtEntityRenderState.rusherhack$getPartialTick ()F 1
      // 09f: goto 0a3
      // 0a2: fconst_0
      // 0a3: fstore 8
      // 0a5: new org/rusherhack/client/api/events/render/EventRenderEntity
      // 0a8: dup
      // 0a9: aload 0
      // 0aa: aload 1
      // 0ab: dup_x1
      // 0ac: ldc2_w -1597361541070204457
      // 0af: lload 4
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 0b6: aload 1
      // 0b7: ldc2_w -1650002917779642753
      // 0ba: lload 4
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 0c1: aload 1
      // 0c2: ldc2_w -1643075307766499502
      // 0c5: lload 4
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 0cc: fload 7
      // 0ce: fload 8
      // 0d0: aload 2
      // 0d1: aload 3
      // 0d2: aload 0
      // 0d3: ldc2_w -1585915991406021045
      // 0d6: lload 4
      // 0d8: pop2
      // 0d9: pop2
      // 0da: getfield net/minecraft/class_10017.field_61820 I
      // 0dd: invokespecial org/rusherhack/client/api/events/render/EventRenderEntity.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_10017;DDDFFLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V
      // 0e0: astore 9
      // 0e2: ldc2_w -1643943141860532560
      // 0e5: lload 4
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 0ec: aload 9
      // 0ee: ldc2_w -1601879455886589102
      // 0f1: lload 4
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getstatic org/rusherhack/core/event/stage/Stage.ON Lorg/rusherhack/core/event/stage/Stage;
      // 0f8: ldc2_w -1586903912544833844
      // 0fb: lload 4
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast org/rusherhack/core/event/stage/Stage
      // 102: checkcast org/rusherhack/core/event/type/Event
      // 105: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 108: aload 9
      // 10a: ldc2_w -1589467707363567149
      // 10d: lload 4
      // 10f: pop2
      // 110: pop2
      // 111: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity.getNodeCollector ()Lnet/minecraft/class_11659;
      // 114: aload 6
      // 116: ifnonnull 149
      // 119: ifnull 148
      // 11c: goto 12d
      // 11f: ldc2_w -1601405021636879718
      // 122: lload 4
      // 124: pop2
      // 125: pop2
      // 126: checkcast java/lang/MatchException
      // 129: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12c: athrow
      // 12d: aload 9
      // 12f: ldc2_w -1589467707363567149
      // 132: lload 4
      // 134: pop2
      // 135: pop2
      // 136: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity.getNodeCollector ()Lnet/minecraft/class_11659;
      // 139: areturn
      // 13a: ldc2_w -1601405021636879718
      // 13d: lload 4
      // 13f: pop2
      // 140: pop2
      // 141: checkcast java/lang/MatchException
      // 144: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 147: athrow
      // 148: aload 3
      // 149: areturn
   }

   public static void onRenderSignText(CallbackInfo param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 13987380392011
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2214650594163802902
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -2209725077799824326
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_6562B6.Ƥ Lorg/rusherhack/client/impl/Module_6562B6;
      // 1b: aload 3
      // 1c: ifnonnull 54
      // 1f: ldc2_w -2180851306255596565
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 28: ifeq 61
      // 2b: goto 3b
      // 2e: ldc2_w -2181473867430587675
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w -2209725077799824326
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_6562B6.Ƥ Lorg/rusherhack/client/impl/Module_6562B6;
      // 44: goto 54
      // 47: ldc2_w -2181473867430587675
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast java/lang/MatchException
      // 50: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 53: athrow
      // 54: aload 0
      // 55: ldc2_w -2161862964176678676
      // 58: lload 1
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast org/spongepowered/asm/mixin/injection/callback/CallbackInfo
      // 5e: invokevirtual org/rusherhack/client/impl/Module_6562B6.Ϛ (Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V
      // 61: return
   }

   public static void isPlayerPushedByFluid(class_1657 var0, CallbackInfoReturnable<Boolean> var1) {
      long var2 = a ^ 140067739891126L;
      class_1657 var4 = var0;

      try {
         long var8 = 7248976584201183099L;
         long var10002 = 7237571762723896993L;
         var10002 = 7251646210936759934L;
         if (!var4.equals(Globals.mc.field_1724)) {
            return;
         }
      } catch (MatchException var6) {
         long var10001 = 7225087512173549336L;
         throw a(var6);
      }

      long var13 = 7238795845405678122L;
      C_8FBDD2 var7 = new C_8FBDD2(Enum_8A3BC9.WATER);

      try {
         long var10000 = 7254606572642308914L;
         var13 = 7254051202324834749L;
         C_D4316F.Վ.post(var7);
         long var10 = 7241517842321884686L;
         if (var7.isCancelled()) {
            int var11 = 3 ^ 3;
            boolean var10003 = true;
            var13 = 7226433155164007329L;
            c<"Á">(var1, Boolean.valueOf((boolean)var11), 7231391979422367776L, var2);
         }
      } catch (MatchException var5) {
         long var9 = 7225087512173549336L;
         throw a(var5);
      }
   }

   public static float getLightmapBrightness(float param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 63851608567798
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 9150977642720568151
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 9089469037688706721
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_CDEB30.ѻ Lorg/rusherhack/client/impl/Module_CDEB30;
      // 1b: ldc2_w 9079601960307711062
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 3
      // 25: ifnonnull ab
      // 28: ifeq 89
      // 2b: goto 3b
      // 2e: ldc2_w 9080646328574545240
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w 9089469037688706721
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_CDEB30.ѻ Lorg/rusherhack/client/impl/Module_CDEB30;
      // 44: ldc2_w 9081550707904875268
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_CDEB30.ռ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 9079974266621968881
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w 9085349201404378491
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: aload 3
      // 63: ifnonnull ab
      // 66: goto 76
      // 69: ldc2_w 9080646328574545240
      // 6c: lload 1
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/MatchException
      // 72: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 75: athrow
      // 76: ifeq ae
      // 79: goto 89
      // 7c: ldc2_w 9080646328574545240
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: checkcast java/lang/MatchException
      // 85: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 88: athrow
      // 89: ldc2_w 9094917420206447842
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: getstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 92: ldc2_w 9079601960307711062
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 9b: goto ab
      // 9e: ldc2_w 9080646328574545240
      // a1: lload 1
      // a2: pop2
      // a3: pop2
      // a4: checkcast java/lang/MatchException
      // a7: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // aa: athrow
      // ab: ifeq b0
      // ae: fconst_1
      // af: fstore 0
      // b0: fload 0
      // b1: freturn
   }

   public static void mayPlaceInShulkerSlot(CallbackInfoReturnable<Boolean> var0) {
      long var1 = a ^ 71739596157460L;
      long var10000 = 2530097765182209717L;
      String[] var3 = Ì();

      label26: {
         try {
            var10000 = 2588632254018743900L;
            var7 = Module_A5BC58.ԁ;
            if (var3 != null) {
               break label26;
            }

            if (Module_A5BC58.ԁ == null) {
               return;
            }
         } catch (MatchException var5) {
            long var10001 = 2586918402718388410L;
            throw a(var5);
         }

         var10000 = 2588632254018743900L;
         var7 = Module_A5BC58.ԁ;
      }

      try {
         long var10 = 2585984060270805428L;
         if (var7.isToggled()) {
            int var11 = 5 >> 2;
            int var10003 = 5 >> 2;
            long var10002 = 2588247012925484035L;
            c<"Á">(var0, Boolean.valueOf((boolean)var11), 2592154644022036354L, var1);
         }
      } catch (MatchException var4) {
         long var9 = 2586918402718388410L;
         throw a(var4);
      }
   }

   public static void onPushOutOfBlocks(class_746 var0, CallbackInfo var1) {
      long var2 = a ^ 100046872223605L;
      class_746 var4 = var0;

      try {
         long var8 = -8189043503766342216L;
         long var10002 = -8164427208611802014L;
         var10002 = -8182618402494472891L;
         if (!var4.equals(Globals.mc.field_1724)) {
            return;
         }
      } catch (MatchException var6) {
         long var10001 = -8176408998408225317L;
         throw a(var6);
      }

      long var12 = -8178714405032528402L;
      C_8FBDD2 var7 = new C_8FBDD2(Enum_8A3BC9.BLOCK);

      try {
         long var10000 = -8183410353067394575L;
         var12 = -8185093605401574530L;
         C_D4316F.Վ.post(var7);
         long var10 = -8161596173344756531L;
         if (var7.isCancelled()) {
            c<"Á">(var1, -8178625117118374150L, var2);
         }
      } catch (MatchException var5) {
         long var9 = -8176408998408225317L;
         throw a(var5);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void postChatEdited(class_342 var0) {
      long var1 = a ^ 72591076210069L;
      long var10000 = -6584907272145897164L;
      String[] var3 = Ì();
      var10000 = -6576745661222265000L;
      long var10001 = -6591485198926719908L;
      Object var10;
      Object var12 = var10 = Globals.mc.field_1755;

      class_342 var5;
      label52: {
         label51: {
            label56: {
               label57: {
                  label58: {
                     try {
                        var13 = var12 instanceof class_408;
                        if (var3 != null) {
                           break label58;
                        }

                        if (!var13) {
                           break label56;
                        }
                     } catch (MatchException var9) {
                        var10001 = -6600139953016285381L;
                        throw a(var9);
                     }

                     var10001 = -6606249045103943460L;
                     var14 = var10 = var10.method_25399();

                     try {
                        if (var3 != null) {
                           break label57;
                        }

                        var13 = var14 instanceof class_342;
                     } catch (MatchException var8) {
                        var10001 = -6600139953016285381L;
                        throw a(var8);
                     }
                  }

                  if (!var13) {
                     break label56;
                  }

                  var14 = var10;
               }

               class_342 var15 = var5 = (class_342)var14;

               try {
                  var10001 = -6608622603095481652L;
                  if (var15.method_20315()) {
                     break label52;
                  }
               } catch (MatchException var7) {
                  var16 = var7;
                  boolean var23 = false;
                  break label51;
               }
            }

            try {
               return;
            } catch (MatchException var6) {
               var16 = var6;
               boolean var27 = false;
            }
         }

         var10001 = -6600139953016285381L;
         throw a(var16);
      }

      var10000 = -6606829540749479309L;
      var10001 = -6589017234464458074L;
      C_6C712C var18 = C_D4316F.π.ü();
      var10001 = -6587118860066831830L;
      C_DBFDE9 var19 = var18.ӎ();
      long var10002 = -6619452630122483463L;
      var19.Ҿ(var5);
   }

   public static void sendChatMessage(String param0, CallbackInfo param1, class_634 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 126395650375922
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -7927877646421898157
      // 00b: lload 3
      // 00c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: ldc2_w -7991350249532792809
      // 019: lload 3
      // 01a: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: aload 5
      // 021: ifnonnull 05d
      // 024: ifeq 035
      // 027: goto 034
      // 02a: ldc2_w -7998208911175720356
      // 02d: lload 3
      // 02e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: athrow
      // 034: return
      // 035: ldc2_w -7986883833825212652
      // 038: lload 3
      // 039: invokedynamic Y (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w -7933043129969963071
      // 041: lload 3
      // 042: invokedynamic Á (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w -7989059055318234410
      // 04a: lload 3
      // 04b: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: astore 0
      // 051: aload 6
      // 053: aload 0
      // 054: ldc2_w -7933772224063545273
      // 057: lload 3
      // 058: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: aload 5
      // 05f: ifnonnull 0c7
      // 062: ifeq 0be
      // 065: goto 072
      // 068: ldc2_w -7998208911175720356
      // 06b: lload 3
      // 06c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 1
      // 073: ldc2_w -7928437881079447171
      // 076: lload 3
      // 077: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w -7986883833825212652
      // 07f: lload 3
      // 080: invokedynamic Y (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w -7933043129969963071
      // 088: lload 3
      // 089: invokedynamic Á (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: aload 6
      // 090: aload 0
      // 091: ldc2_w -7980183135785477588
      // 094: lload 3
      // 095: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w -7993166510386776413
      // 09d: lload 3
      // 09e: invokedynamic Á (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: bipush 4
      // 0a4: bipush 5
      // 0a5: ixor
      // 0a6: dup
      // 0a7: dup
      // 0a8: pop2
      // 0a9: ldc2_w -7929282815790495198
      // 0ac: lload 3
      // 0ad: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Lorg/rusherhack/client/api/events/internal/EventCommand; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: pop
      // 0b3: return
      // 0b4: ldc2_w -7998208911175720356
      // 0b7: lload 3
      // 0b8: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: ldc2_w -7991350249532792809
      // 0c1: lload 3
      // 0c2: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ifne 18e
      // 0ca: new org/rusherhack/client/api/events/client/chat/EventChatMessage
      // 0cd: dup
      // 0ce: aload 6
      // 0d0: invokespecial org/rusherhack/client/api/events/client/chat/EventChatMessage.<init> (Ljava/lang/String;)V
      // 0d3: astore 0
      // 0d4: ldc2_w -7932660091340593546
      // 0d7: lload 3
      // 0d8: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: aload 0
      // 0de: ldc2_w -7930948129364910855
      // 0e1: lload 3
      // 0e2: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 0
      // 0e8: ldc2_w -7981777614391397558
      // 0eb: lload 3
      // 0ec: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 5
      // 0f3: ifnonnull 130
      // 0f6: ifeq 11b
      // 0f9: goto 106
      // 0fc: ldc2_w -7998208911175720356
      // 0ff: lload 3
      // 100: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 1
      // 107: ldc2_w -7928437881079447171
      // 10a: lload 3
      // 10b: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: return
      // 111: ldc2_w -7998208911175720356
      // 114: lload 3
      // 115: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: aload 0
      // 11c: ldc2_w -7928620071359794336
      // 11f: lload 3
      // 120: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: aload 6
      // 127: ldc2_w -7997008328841929214
      // 12a: lload 3
      // 12b: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aload 5
      // 132: ifnonnull 185
      // 135: ifne 18e
      // 138: goto 145
      // 13b: ldc2_w -7998208911175720356
      // 13e: lload 3
      // 13f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: bipush 3
      // 146: bipush 3
      // 147: ixor
      // 148: aload 2
      // 149: bipush 2
      // 14a: bipush 3
      // 14b: ixor
      // 14c: aload 1
      // 14d: ldc2_w -7928437881079447171
      // 150: lload 3
      // 151: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: bipush 1
      // 157: dup
      // 158: pop2
      // 159: ldc2_w -7991350249532792809
      // 15c: lload 3
      // 15d: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: aload 0
      // 163: ldc2_w -7928620071359794336
      // 166: lload 3
      // 167: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w -7997214904023281096
      // 16f: lload 3
      // 170: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: bipush 1
      // 176: dup
      // 177: pop2
      // 178: goto 185
      // 17b: ldc2_w -7998208911175720356
      // 17e: lload 3
      // 17f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: ldc2_w -7991350249532792809
      // 188: lload 3
      // 189: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: return
   }

   public static int getBlockEntityViewDistance(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 25256670543141
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3183448196067422596
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 3228359749089164267
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 1b: ldc2_w 3229667017896660613
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 3
      // 25: ifnonnull c8
      // 28: ifeq c7
      // 2b: goto 3b
      // 2e: ldc2_w 3231266020575829899
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w 3228359749089164267
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 44: ldc2_w 3212686692221900906
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_4CD29A.ź Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 3229538977147163426
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w 3226415838919946152
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: aload 3
      // 63: ifnonnull c8
      // 66: goto 76
      // 69: ldc2_w 3231266020575829899
      // 6c: lload 1
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/MatchException
      // 72: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 75: athrow
      // 76: ifeq c7
      // 79: goto 89
      // 7c: ldc2_w 3231266020575829899
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: checkcast java/lang/MatchException
      // 85: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 88: athrow
      // 89: ldc2_w 3228359749089164267
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 92: ldc2_w 3180091987998971083
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: getfield org/rusherhack/client/impl/Module_4CD29A.Ð Lorg/rusherhack/core/setting/NumberSetting;
      // 9b: ldc2_w 3229538977147163426
      // 9e: lload 1
      // 9f: pop2
      // a0: pop2
      // a1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a4: checkcast java/lang/Double
      // a7: ldc2_w 3231249312061249158
      // aa: lload 1
      // ab: pop2
      // ac: pop2
      // ad: invokevirtual java/lang/Double.doubleValue ()D
      // b0: ldc2_w 3234192792037843827
      // b3: lload 1
      // b4: pop2
      // b5: pop2
      // b6: invokestatic net/minecraft/class_3532.method_15384 (D)I
      // b9: ireturn
      // ba: ldc2_w 3231266020575829899
      // bd: lload 1
      // be: pop2
      // bf: pop2
      // c0: checkcast java/lang/MatchException
      // c3: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // c6: athrow
      // c7: iload 0
      // c8: ireturn
   }

   public static void updateMatrices(class_4184 var0, Matrix4f var1, Matrix4f var2, Matrix4f var3, class_4604 var4) {
      long var5 = a ^ 87271227037549L;
      long var9 = -8738231842297094624L;
      long var10006 = -8740284821973534629L;
      C_95F83B.Ӑ.ҿ(var0, var1, var2, var3, (class_4184)((Matrix4f)var4));
   }

   public static class_11659 onRenderHands(float param0, class_4587 param1, class_11659 param2, class_746 param3, int param4, CallbackInfo param5, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 131441833508841
      // 06: lxor
      // 07: lstore 7
      // 09: fload 0
      // 0a: aload 1
      // 0b: astore 0
      // 0c: fstore 1
      // 0d: ldc2_w 7989808190569034568
      // 10: lload 7
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 17: new org/rusherhack/client/impl/events/game/render/C_2E2A31
      // 1a: dup
      // 1b: aload 0
      // 1c: fload 1
      // 1d: aload 2
      // 1e: invokespecial org/rusherhack/client/impl/events/game/render/C_2E2A31.<init> (Lnet/minecraft/class_4587;FLnet/minecraft/class_11659;)V
      // 21: astore 0
      // 22: astore 9
      // 24: ldc2_w 7994596128662559085
      // 27: lload 7
      // 29: pop2
      // 2a: pop2
      // 2b: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 2e: aload 0
      // 2f: iload 6
      // 31: ldc2_w 7952555744001427935
      // 34: lload 7
      // 36: pop2
      // 37: pop2
      // 38: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 3b: ldc2_w 7937356792454310161
      // 3e: lload 7
      // 40: pop2
      // 41: pop2
      // 42: checkcast org/rusherhack/core/event/stage/Stage
      // 45: checkcast org/rusherhack/core/event/type/Event
      // 48: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 4b: aload 0
      // 4c: aload 9
      // 4e: ifnonnull 8d
      // 51: ldc2_w 7935345789920201809
      // 54: lload 7
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 5b: ifeq 8c
      // 5e: goto 6f
      // 61: ldc2_w 7934113428109335879
      // 64: lload 7
      // 66: pop2
      // 67: pop2
      // 68: checkcast java/lang/MatchException
      // 6b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6e: athrow
      // 6f: aload 5
      // 71: ldc2_w 7990373923195633254
      // 74: lload 7
      // 76: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: goto 8c
      // 7e: ldc2_w 7934113428109335879
      // 81: lload 7
      // 83: pop2
      // 84: pop2
      // 85: checkcast java/lang/MatchException
      // 88: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8b: athrow
      // 8c: aload 0
      // 8d: ldc2_w 7995807715364172163
      // 90: lload 7
      // 92: pop2
      // 93: pop2
      // 94: invokevirtual org/rusherhack/client/impl/events/game/render/C_2E2A31.Õ ()Lnet/minecraft/class_11659;
      // 97: areturn
   }

   private static boolean o() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 36792745237700
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -8228966253975941019
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 2
      // 12: ldc2_w -8230280567805051862
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 1b: aload 2
      // 1c: ifnonnull 3b
      // 1f: ifnull bd
      // 22: goto 32
      // 25: ldc2_w -8271154432921239958
      // 28: lload 0
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast java/lang/MatchException
      // 2e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 31: athrow
      // 32: ldc2_w -8230280567805051862
      // 35: lload 0
      // 36: pop2
      // 37: pop2
      // 38: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 3b: ldc2_w -8272230138391548060
      // 3e: lload 0
      // 3f: pop2
      // 40: pop2
      // 41: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 44: aload 2
      // 45: ifnonnull c1
      // 48: ifeq bd
      // 4b: goto 5b
      // 4e: ldc2_w -8271154432921239958
      // 51: lload 0
      // 52: pop2
      // 53: pop2
      // 54: checkcast java/lang/MatchException
      // 57: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5a: athrow
      // 5b: ldc2_w -8230280567805051862
      // 5e: lload 0
      // 5f: pop2
      // 60: pop2
      // 61: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 64: ldc2_w -8273339964931093815
      // 67: lload 0
      // 68: pop2
      // 69: pop2
      // 6a: getfield org/rusherhack/client/impl/Module_15DF97.ʱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6d: ldc2_w -8272946385116974397
      // 70: lload 0
      // 71: pop2
      // 72: pop2
      // 73: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 76: checkcast java/lang/Boolean
      // 79: ldc2_w -8275435154254148023
      // 7c: lload 0
      // 7d: pop2
      // 7e: pop2
      // 7f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 82: aload 2
      // 83: ifnonnull c1
      // 86: goto 96
      // 89: ldc2_w -8271154432921239958
      // 8c: lload 0
      // 8d: pop2
      // 8e: pop2
      // 8f: checkcast java/lang/MatchException
      // 92: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 95: athrow
      // 96: ifeq bd
      // 99: goto a9
      // 9c: ldc2_w -8271154432921239958
      // 9f: lload 0
      // a0: pop2
      // a1: pop2
      // a2: checkcast java/lang/MatchException
      // a5: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a8: athrow
      // a9: bipush 3
      // aa: bipush 1
      // ab: ishr
      // ac: dup
      // ad: dup
      // ae: pop2
      // af: ireturn
      // b0: ldc2_w -8271154432921239958
      // b3: lload 0
      // b4: pop2
      // b5: pop2
      // b6: checkcast java/lang/MatchException
      // b9: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // bc: athrow
      // bd: bipush 0
      // be: bipush 1
      // bf: dup
      // c0: pop2
      // c1: ireturn
   }

   public static void decorateName(class_640 param0, CallbackInfoReturnable<class_2561> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 97499322047750
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3742861753455734361
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w -3739885581697280988
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/impl/Module_43DA93.v Lorg/rusherhack/client/impl/Module_43DA93;
      // 20: aload 4
      // 22: ifnonnull 5b
      // 25: ldc2_w -3679058958043943258
      // 28: lload 2
      // 29: pop2
      // 2a: pop2
      // 2b: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 2e: ifeq e4
      // 31: goto 41
      // 34: ldc2_w -3678159933617815640
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: checkcast java/lang/MatchException
      // 3d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 40: athrow
      // 41: aload 0
      // 42: ldc2_w -3689414218526587494
      // 45: lload 2
      // 46: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: goto 5b
      // 4e: ldc2_w -3678159933617815640
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: checkcast java/lang/MatchException
      // 57: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5a: athrow
      // 5b: aload 4
      // 5d: ifnonnull 8d
      // 60: ifnull 9e
      // 63: goto 73
      // 66: ldc2_w -3678159933617815640
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: checkcast java/lang/MatchException
      // 6f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 72: athrow
      // 73: aload 0
      // 74: ldc2_w -3689414218526587494
      // 77: lload 2
      // 78: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: goto 8d
      // 80: ldc2_w -3678159933617815640
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: checkcast java/lang/MatchException
      // 89: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8c: athrow
      // 8d: checkcast net/minecraft/class_2561
      // 90: ldc2_w -3685910695766521373
      // 93: lload 2
      // 94: pop2
      // 95: pop2
      // 96: invokeinterface net/minecraft/class_2561.method_27661 ()Lnet/minecraft/class_5250; 1
      // 9b: goto bd
      // 9e: aload 1
      // 9f: ldc2_w -3678902853893425716
      // a2: lload 2
      // a3: pop2
      // a4: pop2
      // a5: invokevirtual net/minecraft/class_640.method_2966 ()Lcom/mojang/authlib/GameProfile;
      // a8: ldc2_w -3692357882795647332
      // ab: lload 2
      // ac: pop2
      // ad: pop2
      // ae: invokevirtual com/mojang/authlib/GameProfile.name ()Ljava/lang/String;
      // b1: ldc2_w -3746205929520920224
      // b4: lload 2
      // b5: pop2
      // b6: pop2
      // b7: checkcast java/lang/String
      // ba: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // bd: astore 5
      // bf: aload 0
      // c0: ldc2_w -3739885581697280988
      // c3: lload 2
      // c4: pop2
      // c5: pop2
      // c6: getstatic org/rusherhack/client/impl/Module_43DA93.v Lorg/rusherhack/client/impl/Module_43DA93;
      // c9: aload 1
      // ca: aload 5
      // cc: ldc2_w -3684384729793297839
      // cf: lload 2
      // d0: pop2
      // d1: pop2
      // d2: checkcast net/minecraft/class_5250
      // d5: checkcast net/minecraft/class_640
      // d8: invokevirtual org/rusherhack/client/impl/Module_43DA93.ѹ (Lnet/minecraft/class_640;Lnet/minecraft/class_5250;)Lnet/minecraft/class_5250;
      // db: ldc2_w -3680787274150057840
      // de: lload 2
      // df: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: return
   }

   public static void onClearChatMessages(CallbackInfo param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 27933715009926
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 40232074593819943
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: iload 0
      // 18: aload 4
      // 1a: ifnonnull 52
      // 1d: ifeq be
      // 20: goto 30
      // 23: ldc2_w 32876274766541608
      // 26: lload 2
      // 27: pop2
      // 28: pop2
      // 29: checkcast java/lang/MatchException
      // 2c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2f: athrow
      // 30: ldc2_w 39134507302776023
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: getstatic org/rusherhack/client/impl/Module_DDD435.ā Lorg/rusherhack/client/impl/Module_DDD435;
      // 39: ldc2_w 31835902931083814
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 42: goto 52
      // 45: ldc2_w 32876274766541608
      // 48: lload 2
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast java/lang/MatchException
      // 4e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 51: athrow
      // 52: aload 4
      // 54: ifnonnull a1
      // 57: ifeq be
      // 5a: goto 6a
      // 5d: ldc2_w 32876274766541608
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: checkcast java/lang/MatchException
      // 66: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 69: athrow
      // 6a: ldc2_w 39134507302776023
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: getstatic org/rusherhack/client/impl/Module_DDD435.ā Lorg/rusherhack/client/impl/Module_DDD435;
      // 73: ldc2_w 40329752474715147
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: getfield org/rusherhack/client/impl/Module_DDD435.Ȁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 7c: ldc2_w 32280603033059201
      // 7f: lload 2
      // 80: pop2
      // 81: pop2
      // 82: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 85: checkcast java/lang/Boolean
      // 88: ldc2_w 28577970118279947
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 91: goto a1
      // 94: ldc2_w 32876274766541608
      // 97: lload 2
      // 98: pop2
      // 99: pop2
      // 9a: checkcast java/lang/MatchException
      // 9d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a0: athrow
      // a1: ifeq be
      // a4: aload 1
      // a5: ldc2_w 39666341967089673
      // a8: lload 2
      // a9: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: goto be
      // b1: ldc2_w 32876274766541608
      // b4: lload 2
      // b5: pop2
      // b6: pop2
      // b7: checkcast java/lang/MatchException
      // ba: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // bd: athrow
      // be: return
   }

   public static void onReleaseKey(class_304 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 27063937138101
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -1387690183774752492
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 3
      // 012: aload 3
      // 013: ifnonnull 102
      // 016: ldc2_w -1416828232399901538
      // 019: lload 1
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/mixin/MixinHelper.Մ Z
      // 01f: ifeq 0f3
      // 022: goto 032
      // 025: ldc2_w -1420941522554216677
      // 028: lload 1
      // 029: pop2
      // 02a: pop2
      // 02b: checkcast java/lang/MatchException
      // 02e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 031: athrow
      // 032: ldc2_w -1389553747902092926
      // 035: lload 1
      // 036: pop2
      // 037: pop2
      // 038: getstatic org/rusherhack/client/impl/Module_E99F29.ϭ Lorg/rusherhack/client/impl/Module_E99F29;
      // 03b: aload 3
      // 03c: ifnonnull 06b
      // 03f: goto 04f
      // 042: ldc2_w -1420941522554216677
      // 045: lload 1
      // 046: pop2
      // 047: pop2
      // 048: checkcast java/lang/MatchException
      // 04b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04e: athrow
      // 04f: ifnull 0f3
      // 052: goto 062
      // 055: ldc2_w -1420941522554216677
      // 058: lload 1
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast java/lang/MatchException
      // 05e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 061: athrow
      // 062: ldc2_w -1389553747902092926
      // 065: lload 1
      // 066: pop2
      // 067: pop2
      // 068: getstatic org/rusherhack/client/impl/Module_E99F29.ϭ Lorg/rusherhack/client/impl/Module_E99F29;
      // 06b: ldc2_w -1422544367561912811
      // 06e: lload 1
      // 06f: pop2
      // 070: pop2
      // 071: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 074: aload 3
      // 075: ifnonnull 0b3
      // 078: ifeq 0f3
      // 07b: goto 08b
      // 07e: ldc2_w -1420941522554216677
      // 081: lload 1
      // 082: pop2
      // 083: pop2
      // 084: checkcast java/lang/MatchException
      // 087: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08a: athrow
      // 08b: ldc2_w -1389553747902092926
      // 08e: lload 1
      // 08f: pop2
      // 090: pop2
      // 091: getstatic org/rusherhack/client/impl/Module_E99F29.ϭ Lorg/rusherhack/client/impl/Module_E99F29;
      // 094: bipush 3
      // 095: bipush 4
      // 096: iand
      // 097: bipush 1
      // 098: dup
      // 099: pop2
      // 09a: ldc2_w -1392760386349916705
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokevirtual org/rusherhack/client/impl/Module_E99F29.ϣ (Z)Z
      // 0a3: goto 0b3
      // 0a6: ldc2_w -1420941522554216677
      // 0a9: lload 1
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: checkcast java/lang/MatchException
      // 0af: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b2: athrow
      // 0b3: aload 3
      // 0b4: ifnonnull 0ef
      // 0b7: ifeq 0f3
      // 0ba: goto 0ca
      // 0bd: ldc2_w -1420941522554216677
      // 0c0: lload 1
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: checkcast java/lang/MatchException
      // 0c6: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c9: athrow
      // 0ca: ldc2_w -1414373957457758325
      // 0cd: lload 1
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: getstatic org/rusherhack/client/impl/Module_E99F29.ƪ Ljava/util/List;
      // 0d3: aload 0
      // 0d4: ldc2_w -1441108680694602462
      // 0d7: lload 1
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 0df: goto 0ef
      // 0e2: ldc2_w -1420941522554216677
      // 0e5: lload 1
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast java/lang/MatchException
      // 0eb: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ee: athrow
      // 0ef: ifeq 0f3
      // 0f2: return
      // 0f3: aload 0
      // 0f4: checkcast org/rusherhack/client/api/accessors/client/IMixinKeyMapping
      // 0f7: ldc2_w -1440122318792844679
      // 0fa: lload 1
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokeinterface org/rusherhack/client/api/accessors/client/IMixinKeyMapping.invokeReleaseKey ()V 1
      // 102: return
   }

   public static void getCameraDistance(class_4184 var0, CallbackInfoReturnable<Float> var1) {
      long var2 = a ^ 44929177243051L;
      C_DBF8AA var6 = new C_DBF8AA(var0, c<"Á">(var1, 6655796781123018290L, var2));
      long var10000 = 6679081811492481839L;
      long var10002 = 6680745463678112160L;
      C_D4316F.Վ.post(var6);
      long var10001 = 6681998517666722665L;
      float var7;
      float var8 = var7 = var6.ͳ();

      try {
         if (var8 != c<"Á">(var1, 6655796781123018290L, var2)) {
            var10002 = 6652831164945978533L;
            c<"Á">(var1, var7, 6649080008022390845L, var2);
         }
      } catch (MatchException var5) {
         var10001 = 6654628612067569413L;
         throw a(var5);
      }
   }

   public static void setBlockEntityRenderStateBlockEntity(class_11954 param0, class_2586 param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 44781775475323
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4362898394708631846
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: astore 6
      // 16: aload 6
      // 18: aload 5
      // 1a: ifnonnull 45
      // 1d: instanceof org/rusherhack/mixin/duck/ExtBlockEntityRenderState
      // 20: ifeq 83
      // 23: goto 33
      // 26: ldc2_w -4356672913101311787
      // 29: lload 3
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/MatchException
      // 2f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 32: athrow
      // 33: aload 6
      // 35: goto 45
      // 38: ldc2_w -4356672913101311787
      // 3b: lload 3
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast java/lang/MatchException
      // 41: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 44: athrow
      // 45: checkcast org/rusherhack/mixin/duck/ExtBlockEntityRenderState
      // 48: astore 0
      // 49: aload 1
      // 4a: ifnull 83
      // 4d: fload 2
      // 4e: aload 0
      // 4f: dup_x1
      // 50: aload 1
      // 51: ldc2_w -4361074107005294254
      // 54: lload 3
      // 55: pop2
      // 56: pop2
      // 57: invokevirtual net/minecraft/class_2586.method_11016 ()Lnet/minecraft/class_2338;
      // 5a: ldc2_w -4342728314420879586
      // 5d: lload 3
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast net/minecraft/class_2338
      // 63: invokeinterface org/rusherhack/mixin/duck/ExtBlockEntityRenderState.rusherhack$setBlockEntityPos (Lnet/minecraft/class_2338;)V 2
      // 68: ldc2_w -4355275744895224538
      // 6b: lload 3
      // 6c: pop2
      // 6d: pop2
      // 6e: invokeinterface org/rusherhack/mixin/duck/ExtBlockEntityRenderState.rusherhack$setPartialTick (F)V 2
      // 73: goto 83
      // 76: ldc2_w -4356672913101311787
      // 79: lload 3
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast java/lang/MatchException
      // 7f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 82: athrow
      // 83: return
   }

   public static void Ɖ(CallbackInfoReturnable<Integer> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 106279266971377
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 9221567828742677072
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w 9222644927234248223
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 01e: ldc2_w 9153112535297350993
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 027: aload 3
      // 028: ifnonnull 075
      // 02b: ifeq 078
      // 02e: goto 03e
      // 031: ldc2_w 9152357892037413983
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast java/lang/MatchException
      // 03a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03d: athrow
      // 03e: ldc2_w 9222644927234248223
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 047: ldc2_w 9163898083069799040
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: getfield org/rusherhack/client/impl/Module_15DF97.Щ Lorg/rusherhack/core/setting/BooleanSetting;
      // 050: ldc2_w 9152957969333666038
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 059: checkcast java/lang/Boolean
      // 05c: ldc2_w 9156660603082783868
      // 05f: lload 1
      // 060: pop2
      // 061: pop2
      // 062: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 065: goto 075
      // 068: ldc2_w 9152357892037413983
      // 06b: lload 1
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast java/lang/MatchException
      // 071: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 074: athrow
      // 075: ifne 079
      // 078: return
      // 079: ldc2_w 9162253189250712900
      // 07c: lload 1
      // 07d: pop2
      // 07e: pop2
      // 07f: invokestatic org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 082: dup
      // 083: astore 0
      // 084: ifnonnull 088
      // 087: return
      // 088: ldc2_w 9217720905184705153
      // 08b: lload 1
      // 08c: pop2
      // 08d: pop2
      // 08e: getstatic org/rusherhack/mixin/Mixin_7D923F.ֆ [I
      // 091: aload 0
      // 092: ldc2_w 9169861989151606425
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: invokevirtual java/lang/Enum.ordinal ()I
      // 09b: iaload
      // 09c: tableswitch 378 1 3 28 167 273
      // 0b8: ldc2_w 9222644927234248223
      // 0bb: lload 1
      // 0bc: pop2
      // 0bd: pop2
      // 0be: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 0c1: goto 0d1
      // 0c4: ldc2_w 9152357892037413983
      // 0c7: lload 1
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast java/lang/MatchException
      // 0cd: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d0: athrow
      // 0d1: bipush 0
      // 0d2: ifne 1aa
      // 0d5: ldc2_w 9219687767276254607
      // 0d8: lload 1
      // 0d9: pop2
      // 0da: pop2
      // 0db: getfield org/rusherhack/client/impl/Module_15DF97.ӄ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0de: ldc2_w 9152957969333666038
      // 0e1: lload 1
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e7: checkcast java/lang/Boolean
      // 0ea: ldc2_w 9156660603082783868
      // 0ed: lload 1
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0f3: ifeq 216
      // 0f6: goto 106
      // 0f9: ldc2_w 9152357892037413983
      // 0fc: lload 1
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast java/lang/MatchException
      // 102: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 105: athrow
      // 106: aload 4
      // 108: ldc2_w 9222644927234248223
      // 10b: lload 1
      // 10c: pop2
      // 10d: pop2
      // 10e: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 111: ldc2_w 9214507875476181804
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: getfield org/rusherhack/client/impl/Module_15DF97.Ƶ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 11a: ldc2_w 9164639493919414721
      // 11d: lload 1
      // 11e: pop2
      // 11f: pop2
      // 120: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 123: ldc2_w 9168221668995404327
      // 126: lload 1
      // 127: pop2
      // 128: pop2
      // 129: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12c: ldc2_w 9159212767599745895
      // 12f: lload 1
      // 130: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: return
      // 136: ldc2_w 9152357892037413983
      // 139: lload 1
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast java/lang/MatchException
      // 13f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 142: athrow
      // 143: ldc2_w 9222644927234248223
      // 146: lload 1
      // 147: pop2
      // 148: pop2
      // 149: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 14c: ldc2_w 9157366878813318064
      // 14f: lload 1
      // 150: pop2
      // 151: pop2
      // 152: getfield org/rusherhack/client/impl/Module_15DF97.Э Lorg/rusherhack/core/setting/BooleanSetting;
      // 155: ldc2_w 9152957969333666038
      // 158: lload 1
      // 159: pop2
      // 15a: pop2
      // 15b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 15e: checkcast java/lang/Boolean
      // 161: ldc2_w 9156660603082783868
      // 164: lload 1
      // 165: pop2
      // 166: pop2
      // 167: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 16a: ifeq 216
      // 16d: aload 4
      // 16f: ldc2_w 9222644927234248223
      // 172: lload 1
      // 173: pop2
      // 174: pop2
      // 175: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 178: ldc2_w 9160375134152154879
      // 17b: lload 1
      // 17c: pop2
      // 17d: pop2
      // 17e: getfield org/rusherhack/client/impl/Module_15DF97.ώ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 181: ldc2_w 9164639493919414721
      // 184: lload 1
      // 185: pop2
      // 186: pop2
      // 187: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 18a: ldc2_w 9168221668995404327
      // 18d: lload 1
      // 18e: pop2
      // 18f: pop2
      // 190: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 193: ldc2_w 9159212767599745895
      // 196: lload 1
      // 197: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: return
      // 19d: ldc2_w 9152357892037413983
      // 1a0: lload 1
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: checkcast java/lang/MatchException
      // 1a6: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a9: athrow
      // 1aa: goto 0d1
      // 1ad: ldc2_w 9222644927234248223
      // 1b0: lload 1
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 1b6: ldc2_w 9164521459252679563
      // 1b9: lload 1
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: getfield org/rusherhack/client/impl/Module_15DF97.Ơ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1bf: ldc2_w 9152957969333666038
      // 1c2: lload 1
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1c8: checkcast java/lang/Boolean
      // 1cb: ldc2_w 9156660603082783868
      // 1ce: lload 1
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1d4: ifeq 216
      // 1d7: aload 4
      // 1d9: ldc2_w 9222644927234248223
      // 1dc: lload 1
      // 1dd: pop2
      // 1de: pop2
      // 1df: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 1e2: ldc2_w 9157782921905467448
      // 1e5: lload 1
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: getfield org/rusherhack/client/impl/Module_15DF97.l Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1eb: ldc2_w 9164639493919414721
      // 1ee: lload 1
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 1f4: ldc2_w 9168221668995404327
      // 1f7: lload 1
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fd: ldc2_w 9159212767599745895
      // 200: lload 1
      // 201: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: goto 216
      // 209: ldc2_w 9152357892037413983
      // 20c: lload 1
      // 20d: pop2
      // 20e: pop2
      // 20f: checkcast java/lang/MatchException
      // 212: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 215: athrow
      // 216: return
   }

   public static class_243 onPlayerMove(class_746 param0, class_243 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 71519863019010
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -8715953261698131293
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -8706100590078755633
      // 1b: lload 3
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21: ldc2_w -8663453144758821611
      // 24: lload 3
      // 25: pop2
      // 26: pop2
      // 27: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2a: ldc2_w -8717169959773531086
      // 2d: lload 3
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 33: ifne 45
      // 36: aload 0
      // 37: areturn
      // 38: ldc2_w -8651251435409640276
      // 3b: lload 3
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast java/lang/MatchException
      // 41: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 44: athrow
      // 45: aload 0
      // 46: ifnonnull 58
      // 49: aconst_null
      // 4a: areturn
      // 4b: ldc2_w -8651251435409640276
      // 4e: lload 3
      // 4f: pop2
      // 50: pop2
      // 51: checkcast java/lang/MatchException
      // 54: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 57: athrow
      // 58: iload 2
      // 59: ldc2_w -8667720816730939340
      // 5c: lload 3
      // 5d: pop2
      // 5e: pop2
      // 5f: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 62: astore 2
      // 63: new org/rusherhack/client/api/events/player/EventMove
      // 66: dup
      // 67: aload 0
      // 68: invokespecial org/rusherhack/client/api/events/player/EventMove.<init> (Lnet/minecraft/class_243;)V
      // 6b: astore 0
      // 6c: ldc2_w -8711733723643907962
      // 6f: lload 3
      // 70: pop2
      // 71: pop2
      // 72: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 75: aload 0
      // 76: aload 2
      // 77: ldc2_w -8661528787822247686
      // 7a: lload 3
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast org/rusherhack/core/event/stage/Stage
      // 80: checkcast org/rusherhack/core/event/type/Event
      // 83: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 86: aload 0
      // 87: aload 5
      // 89: ifnonnull c0
      // 8c: ldc2_w -8661771784257198662
      // 8f: lload 3
      // 90: pop2
      // 91: pop2
      // 92: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 95: ifeq bf
      // 98: goto a8
      // 9b: ldc2_w -8651251435409640276
      // 9e: lload 3
      // 9f: pop2
      // a0: pop2
      // a1: checkcast java/lang/MatchException
      // a4: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a7: athrow
      // a8: ldc2_w -8657823986969795515
      // ab: lload 3
      // ac: pop2
      // ad: pop2
      // ae: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // b1: areturn
      // b2: ldc2_w -8651251435409640276
      // b5: lload 3
      // b6: pop2
      // b7: pop2
      // b8: checkcast java/lang/MatchException
      // bb: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // be: athrow
      // bf: aload 0
      // c0: ldc2_w -8662129973769183250
      // c3: lload 3
      // c4: pop2
      // c5: pop2
      // c6: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // c9: areturn
   }

   public static void getBlockFriction(class_2248 var0, CallbackInfoReturnable<Float> var1) {
      long var2 = a ^ 90401243706310L;
      Float var10003 = (Float)c<"Á">(var1, -6769864872906527910L, var2);
      long var10004 = -6769055563297801005L;
      C_F3E832 var6 = new C_F3E832(var0, var10003);

      try {
         long var10000 = -6711023830859852478L;
         long var10002 = -6711563567479066675L;
         C_D4316F.Վ.post(var6);
         long var7 = -6769456713065221722L;
         if (var6.ˣ() != c<"Á">(var1, -6758960706174558113L, var2)) {
            var10002 = -6769456713065221722L;
            float var8 = var6.ˣ();
            var10002 = -6755715728673723704L;
            c<"Á">(var1, var8, -6761242326561880496L, var2);
         }
      } catch (MatchException var5) {
         long var10001 = -6758628071926738584L;
         throw a(var5);
      }
   }

   public static void onRenderTablistPingIcon(class_332 var0, int var1, int var2, class_640 var3, CallbackInfo var4) {
      long var5 = a ^ 11110743991278L;
      String[] var7 = c<"s">(-943788178548576433L, var5);

      int var16;
      label56: {
         try {
            var16 = c<"Á">(c<"Y">(-940949583065634100L, var5), -1001758545821806514L, var5);
            if (var7 != null) {
               break label56;
            }

            if (var16 == 0) {
               return;
            }
         } catch (MatchException var10) {
            throw c<"s">(var10, -1000679065643613888L, var5);
         }

         var16 = c<"Á">(
            (Enum_3B2FE6)c<"Á">(c<"O">(c<"Y">(-940949583065634100L, var5), -984059700736939117L, var5), -1001280757845438999L, var5),
            c<"Y">(-996257445322386727L, var5),
            -1002689994465242478L,
            var5
         );
      }

      label46: {
         try {
            if (var7 != null) {
               break label46;
            }

            if (var16 != 0) {
               return;
            }
         } catch (MatchException var9) {
            throw c<"s">(var9, -1000679065643613888L, var5);
         }

         c<"Á">(var4, -944349445206105503L, var5);
         var16 = c<"Á">(
            (Enum_3B2FE6)c<"Á">(c<"O">(c<"Y">(-940949583065634100L, var5), -984059700736939117L, var5), -1001280757845438999L, var5),
            c<"Y">(-954374465456605028L, var5),
            -1002689994465242478L,
            var5
         );
      }

      label36: {
         try {
            if (var7 != null) {
               break label36;
            }

            if (var16 == 0) {
               return;
            }
         } catch (MatchException var8) {
            throw c<"s">(var8, -1000679065643613888L, var5);
         }

         var16 = c<"Á">(var3, -1008453813655356546L, var5);
      }

      int var12 = var16;
      var16 = c<"Á">(c<"Y">(-1008676919201790195L, var5), -937122432542190013L, var5);
      int var10001 = c<"Á">(c<"Y">(-942312391555437303L, var5), -937122432542190013L, var5);
      int var10003 = 2 & 5;
      boolean var10005 = true;
      int var10004 = b<"d">(12150, 1684873955392534029L ^ var5);
      boolean var10006 = true;
      int var15 = c<"s">(var16, var10001, (double)((float)c<"s">(var12, var10003, var10004, -1002914775417688113L, var5) / 200.0F), -941257319291792270L, var5);
      String var13 = c<"s">(var12, -991355777593019652L, var5);
      c<"Á">(
         var0,
         c<"O">(c<"Y">(-954203791530653405L, var5), -993087957807373033L, var5),
         var13,
         var1 - c<"Á">(c<"O">(c<"Y">(-954203791530653405L, var5), -993087957807373033L, var5), var13, -991318080950398327L, var5),
         var2,
         var15,
         -999496566955570226L,
         var5
      );
   }

   public static boolean shouldAddEatEffect() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 114539119607391
      // 06: lxor
      // 07: lstore 0
      // 08: new org/rusherhack/client/impl/events/game/render/C_7CAB7A
      // 0b: dup
      // 0c: invokespecial org/rusherhack/client/impl/events/game/render/C_7CAB7A.<init> ()V
      // 0f: astore 3
      // 10: ldc2_w 8023056702915851006
      // 13: lload 0
      // 14: pop2
      // 15: pop2
      // 16: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 19: ldc2_w 8017706366689286363
      // 1c: lload 0
      // 1d: pop2
      // 1e: pop2
      // 1f: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 22: aload 3
      // 23: ldc2_w 8017118079475065428
      // 26: lload 0
      // 27: pop2
      // 28: pop2
      // 29: checkcast org/rusherhack/core/event/type/Event
      // 2c: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 2f: astore 2
      // 30: aload 3
      // 31: ldc2_w 8040646433383632359
      // 34: lload 0
      // 35: pop2
      // 36: pop2
      // 37: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 3a: aload 2
      // 3b: ifnonnull 69
      // 3e: ifne 65
      // 41: goto 51
      // 44: ldc2_w 8047296500228627697
      // 47: lload 0
      // 48: pop2
      // 49: pop2
      // 4a: checkcast java/lang/MatchException
      // 4d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 50: athrow
      // 51: bipush 2
      // 52: bipush 3
      // 53: ixor
      // 54: dup
      // 55: dup
      // 56: pop2
      // 57: ireturn
      // 58: ldc2_w 8047296500228627697
      // 5b: lload 0
      // 5c: pop2
      // 5d: pop2
      // 5e: checkcast java/lang/MatchException
      // 61: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 64: athrow
      // 65: bipush 0
      // 66: bipush 1
      // 67: dup
      // 68: pop2
      // 69: ireturn
   }

   public static boolean ӆ(class_1937 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 27418875494133
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8069869251202232916
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 8003919401208750730
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual net/minecraft/class_1937.method_8419 ()Z
      // 1c: aload 3
      // 1d: ifnonnull 82
      // 20: ifne 6e
      // 23: goto 33
      // 26: ldc2_w 8000588955282250843
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/MatchException
      // 2f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 32: athrow
      // 33: aload 0
      // 34: checkcast org/rusherhack/client/api/accessors/world/IMixinLevel
      // 37: ldc2_w 8067404173701417606
      // 3a: lload 1
      // 3b: pop2
      // 3c: pop2
      // 3d: invokeinterface org/rusherhack/client/api/accessors/world/IMixinLevel.getRainLevel ()F 1
      // 42: f2d
      // 43: ldc2_w 0.2
      // 46: dcmpl
      // 47: aload 3
      // 48: ifnonnull 87
      // 4b: goto 5b
      // 4e: ldc2_w 8000588955282250843
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: checkcast java/lang/MatchException
      // 57: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5a: athrow
      // 5b: ifle 83
      // 5e: goto 6e
      // 61: ldc2_w 8000588955282250843
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: checkcast java/lang/MatchException
      // 6a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6d: athrow
      // 6e: bipush 1
      // 6f: dup
      // 70: dup
      // 71: pop2
      // 72: goto 82
      // 75: ldc2_w 8000588955282250843
      // 78: lload 1
      // 79: pop2
      // 7a: pop2
      // 7b: checkcast java/lang/MatchException
      // 7e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 81: athrow
      // 82: ireturn
      // 83: bipush 0
      // 84: bipush 1
      // 85: dup
      // 86: pop2
      // 87: ireturn
   }

   public static void onReleaseUseItem(CallbackInfo var0) {
      long var1 = a ^ 80809469266821L;
      CallbackInfo var3 = var0;
      C_7F95E1 var5 = new C_7F95E1();

      try {
         long var10000 = -2693508650762523391L;
         long var10002 = -2695220516187957362L;
         C_D4316F.Վ.post(var5);
         long var6 = -2716730475951720387L;
         if (var5.isCancelled()) {
            c<"Á">(var3, -2697730622153029110L, var1);
         }
      } catch (MatchException var4) {
         long var10001 = -2704520612329314005L;
         throw a(var4);
      }
   }

   public static class_332 unwrapChatGraphics(class_12233 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 66304076991901
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2551909375214091972
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: instanceof org/rusherhack/client/api/accessors/gui/IMixinChatComponent$DrawingBackgroundGraphicsAccess
      // 16: aload 3
      // 17: ifnonnull 64
      // 1a: ifeq 4c
      // 1d: goto 2d
      // 20: ldc2_w -2562572486832902349
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: checkcast java/lang/MatchException
      // 29: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2c: athrow
      // 2d: aload 0
      // 2e: checkcast org/rusherhack/client/api/accessors/gui/IMixinChatComponent$DrawingBackgroundGraphicsAccess
      // 31: dup
      // 32: pop
      // 33: ldc2_w -2583737155432972478
      // 36: lload 1
      // 37: pop2
      // 38: pop2
      // 39: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinChatComponent$DrawingBackgroundGraphicsAccess.rusherhack$getGraphics ()Lnet/minecraft/class_332; 1
      // 3e: areturn
      // 3f: ldc2_w -2562572486832902349
      // 42: lload 1
      // 43: pop2
      // 44: pop2
      // 45: checkcast java/lang/MatchException
      // 48: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4b: athrow
      // 4c: aload 0
      // 4d: aload 3
      // 4e: ifnonnull 68
      // 51: instanceof org/rusherhack/client/api/accessors/gui/IMixinChatComponent$DrawingFocusedGraphicsAccess
      // 54: goto 64
      // 57: ldc2_w -2562572486832902349
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast java/lang/MatchException
      // 60: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 63: athrow
      // 64: ifeq 79
      // 67: aload 0
      // 68: checkcast org/rusherhack/client/api/accessors/gui/IMixinChatComponent$DrawingFocusedGraphicsAccess
      // 6b: dup
      // 6c: pop
      // 6d: ldc2_w -2565868821472624467
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinChatComponent$DrawingFocusedGraphicsAccess.rusherhack$getGraphics ()Lnet/minecraft/class_332; 1
      // 78: areturn
      // 79: aconst_null
      // 7a: areturn
   }

   public static void ō(CallbackInfoReturnable<Integer> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 66499661995002
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 788916940993189723
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 789878573280557844
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 1b: ldc2_w 724304973774301274
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 3
      // 25: ifnonnull 72
      // 28: ifeq 9e
      // 2b: goto 3b
      // 2e: ldc2_w 723084823201937748
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w 789878573280557844
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 44: ldc2_w 731808633679863691
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_15DF97.Щ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 724668414722422269
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w 727791622185503095
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: goto 72
      // 65: ldc2_w 723084823201937748
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/MatchException
      // 6e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71: athrow
      // 72: ifeq 9e
      // 75: aload 0
      // 76: bipush 5
      // 77: bipush 3
      // 78: ishr
      // 79: bipush 1
      // 7a: dup
      // 7b: pop2
      // 7c: ldc2_w 736142664471013164
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 85: ldc2_w 727141872477023852
      // 88: lload 1
      // 89: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: goto 9e
      // 91: ldc2_w 723084823201937748
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: checkcast java/lang/MatchException
      // 9a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9d: athrow
      // 9e: return
   }

   public static EventRenderBlockEntity onRenderBlockEntity(class_2586 param0, class_11954 param1, class_4587 param2, class_11659 param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 10388761902103
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 7863283638683742390
      // 0c: lload 5
      // 0e: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 0
      // 1a: aload 7
      // 1c: ifnonnull 42
      // 1f: instanceof org/rusherhack/mixin/duck/ExtBlockEntityRenderState
      // 22: ifeq 55
      // 25: goto 33
      // 28: ldc2_w 7918978345300139705
      // 2b: lload 5
      // 2d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: goto 42
      // 37: ldc2_w 7918978345300139705
      // 3a: lload 5
      // 3c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: checkcast org/rusherhack/mixin/duck/ExtBlockEntityRenderState
      // 45: dup
      // 46: astore 9
      // 48: ldc2_w 7916659688079501404
      // 4b: lload 5
      // 4d: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: goto 56
      // 55: fconst_0
      // 56: fstore 8
      // 58: aload 3
      // 59: ldc2_w 7870321674354726618
      // 5c: lload 5
      // 5e: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: ldc2_w 7924836620568186394
      // 66: lload 5
      // 68: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_757; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: ldc2_w 7910013194132344889
      // 70: lload 5
      // 72: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: if_acmpne 8e
      // 7a: bipush 2
      // 7b: bipush 3
      // 7c: ixor
      // 7d: dup
      // 7e: dup
      // 7f: pop2
      // 80: goto 92
      // 83: ldc2_w 7918978345300139705
      // 86: lload 5
      // 88: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: bipush 0
      // 8f: bipush 1
      // 90: dup
      // 91: pop2
      // 92: istore 9
      // 94: new org/rusherhack/client/api/events/render/EventRenderBlockEntity
      // 97: dup
      // 98: aload 1
      // 99: aload 0
      // 9a: fload 8
      // 9c: aload 2
      // 9d: aload 3
      // 9e: aload 0
      // 9f: ldc2_w 7854845500346344916
      // a2: lload 5
      // a4: invokedynamic O (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: iload 9
      // ab: invokespecial org/rusherhack/client/api/events/render/EventRenderBlockEntity.<init> (Lnet/minecraft/class_2586;Lnet/minecraft/class_11954;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;IZ)V
      // ae: astore 0
      // af: ldc2_w 7857932711973362323
      // b2: lload 5
      // b4: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: aload 0
      // ba: iload 4
      // bc: ldc2_w 7900256757682768417
      // bf: lload 5
      // c1: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: ldc2_w 7915455726417930991
      // c9: lload 5
      // cb: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: aload 0
      // d1: areturn
   }

   public static void onDestroyBlock(class_2338 var0, CallbackInfoReturnable<Boolean> var1) {
      long var2 = a ^ 103268615500886L;
      C_65EBA6 var4 = new C_65EBA6(var0);
      long var10000 = -6535381985323724078L;
      long var10002 = -6535932888790800291L;
      C_D4316F.Վ.post(var4);
   }

   public static void isElytraFlying(class_1309 param0, CallbackInfoReturnable<Boolean> param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 34297626208602
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -5164810128066124293
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w -5154957331890617449
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 021: ldc2_w -5143843626744487347
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02a: ldc2_w -5147863769449117637
      // 02d: lload 3
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 033: ifne 044
      // 036: return
      // 037: ldc2_w -5140636210057327628
      // 03a: lload 3
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast java/lang/MatchException
      // 040: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 043: athrow
      // 044: new org/rusherhack/client/impl/events/game/C_72D21F
      // 047: dup
      // 048: aload 1
      // 049: ldc2_w -5142807703537806708
      // 04c: lload 3
      // 04d: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: invokespecial org/rusherhack/client/impl/events/game/C_72D21F.<init> (Z)V
      // 055: astore 0
      // 056: ldc2_w -5169593163677052962
      // 059: lload 3
      // 05a: pop2
      // 05b: pop2
      // 05c: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 05f: aload 0
      // 060: iload 2
      // 061: ldc2_w -5121067856751337620
      // 064: lload 3
      // 065: pop2
      // 066: pop2
      // 067: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 06a: ldc2_w -5146401300235337822
      // 06d: lload 3
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast org/rusherhack/core/event/stage/Stage
      // 073: checkcast org/rusherhack/core/event/type/Event
      // 076: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 079: aload 0
      // 07a: ldc2_w -5146653084099994910
      // 07d: lload 3
      // 07e: pop2
      // 07f: pop2
      // 080: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 083: aload 5
      // 085: ifnonnull 0c3
      // 088: ifeq 0c2
      // 08b: goto 09b
      // 08e: ldc2_w -5140636210057327628
      // 091: lload 3
      // 092: pop2
      // 093: pop2
      // 094: checkcast java/lang/MatchException
      // 097: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09a: athrow
      // 09b: aload 1
      // 09c: bipush 3
      // 09d: bipush 3
      // 09e: ixor
      // 09f: bipush 1
      // 0a0: dup
      // 0a1: pop2
      // 0a2: ldc2_w -5141682511795636403
      // 0a5: lload 3
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0ab: ldc2_w -5136512722969125684
      // 0ae: lload 3
      // 0af: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: return
      // 0b5: ldc2_w -5140636210057327628
      // 0b8: lload 3
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast java/lang/MatchException
      // 0be: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c1: athrow
      // 0c2: iload 2
      // 0c3: aload 5
      // 0c5: ifnonnull 0f5
      // 0c8: ifne 12f
      // 0cb: goto 0db
      // 0ce: ldc2_w -5140636210057327628
      // 0d1: lload 3
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast java/lang/MatchException
      // 0d7: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0da: athrow
      // 0db: aload 0
      // 0dc: ldc2_w -5141339046176006057
      // 0df: lload 3
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: invokevirtual org/rusherhack/client/impl/events/game/C_72D21F.m ()Z
      // 0e5: goto 0f5
      // 0e8: ldc2_w -5140636210057327628
      // 0eb: lload 3
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast java/lang/MatchException
      // 0f1: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f4: athrow
      // 0f5: aload 1
      // 0f6: ldc2_w -5142807703537806708
      // 0f9: lload 3
      // 0fa: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: if_icmpeq 12f
      // 102: aload 1
      // 103: aload 0
      // 104: ldc2_w -5141339046176006057
      // 107: lload 3
      // 108: pop2
      // 109: pop2
      // 10a: invokevirtual org/rusherhack/client/impl/events/game/C_72D21F.m ()Z
      // 10d: ldc2_w -5141682511795636403
      // 110: lload 3
      // 111: pop2
      // 112: pop2
      // 113: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 116: ldc2_w -5136512722969125684
      // 119: lload 3
      // 11a: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: goto 12f
      // 122: ldc2_w -5140636210057327628
      // 125: lload 3
      // 126: pop2
      // 127: pop2
      // 128: checkcast java/lang/MatchException
      // 12b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12e: athrow
      // 12f: return
   }

   public static void onRenderArmorLayer(CallbackInfo var0) {
      long var1 = a ^ 6114729937256L;
      CallbackInfo var3 = var0;
      EventRenderEntity$Armor var5 = new EventRenderEntity$Armor();

      try {
         long var10000 = 6373702701689090028L;
         long var10002 = 6374260097018631523L;
         C_D4316F.Վ.post(var5);
         long var6 = 6386509957034998480L;
         if (var5.isCancelled()) {
            c<"Á">(var3, 6368917511405799655L, var1);
         }
      } catch (MatchException var4) {
         long var10001 = 6384644276258089926L;
         throw a(var4);
      }
   }

   private static void Ĭ(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 105347063024503
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1909429948969502678
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 3
      // 13: ifnonnull 6d
      // 16: ldc2_w 1902149142782301106
      // 19: lload 1
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/mixin/MixinHelper.ǖ Z
      // 1f: ifeq 40
      // 22: goto 32
      // 25: ldc2_w 1911085881592343001
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast java/lang/MatchException
      // 2e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 31: athrow
      // 32: return
      // 33: ldc2_w 1911085881592343001
      // 36: lload 1
      // 37: pop2
      // 38: pop2
      // 39: checkcast java/lang/MatchException
      // 3c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3f: athrow
      // 40: ldc2_w 1921282663261160918
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: getstatic org/rusherhack/mixin/MixinHelper.б Ljava/util/HashMap;
      // 49: aload 0
      // 4a: ldc2_w 1916414308304552696
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 53: checkcast net/minecraft/class_3545
      // 56: ldc2_w 1912493646783857826
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: invokevirtual net/minecraft/class_3545.method_15442 ()Ljava/lang/Object;
      // 5f: checkcast java/lang/Runnable
      // 62: ldc2_w 1929198578891818035
      // 65: lload 1
      // 66: pop2
      // 67: pop2
      // 68: invokeinterface java/lang/Runnable.run ()V 1
      // 6d: return
   }

   public static float getTimerSpeed() {
      long var0 = a ^ 125590590640800L;
      long var10000 = -4344627303233303520L;
      return Module_ADEFEA.Ѹ;
   }

   public static boolean canStartSprintingWhileElytraFlying(boolean param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 132985803022942
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5524070322751901953
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: iload 0
      // 13: aload 3
      // 14: ifnonnull 77
      // 17: ifne 63
      // 1a: goto 2a
      // 1d: ldc2_w -5499830447995436816
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: checkcast java/lang/MatchException
      // 26: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 29: athrow
      // 2a: ldc2_w -5499137734318991663
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: getstatic org/rusherhack/client/impl/Module_C7F15E.ӊ Lorg/rusherhack/client/impl/Module_C7F15E;
      // 33: ldc2_w -5500730224592416258
      // 36: lload 1
      // 37: pop2
      // 38: pop2
      // 39: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 3c: aload 3
      // 3d: ifnonnull 7c
      // 40: goto 50
      // 43: ldc2_w -5499830447995436816
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast java/lang/MatchException
      // 4c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4f: athrow
      // 50: ifeq 78
      // 53: goto 63
      // 56: ldc2_w -5499830447995436816
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast java/lang/MatchException
      // 5f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 62: athrow
      // 63: bipush 1
      // 64: dup
      // 65: dup
      // 66: pop2
      // 67: goto 77
      // 6a: ldc2_w -5499830447995436816
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast java/lang/MatchException
      // 73: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 76: athrow
      // 77: ireturn
      // 78: bipush 0
      // 79: bipush 1
      // 7a: dup
      // 7b: pop2
      // 7c: ireturn
   }

   public static int getChatLineLimit(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 100694431984287
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8905776079139874366
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 8898032264333343668
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/mixin/MixinHelper.Մ Z
      // 1b: aload 3
      // 1c: ifnonnull a1
      // 1f: ifeq a0
      // 22: goto 32
      // 25: ldc2_w 8893921241871616049
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast java/lang/MatchException
      // 2e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 31: athrow
      // 32: ldc2_w 8904261137546975182
      // 35: lload 1
      // 36: pop2
      // 37: pop2
      // 38: getstatic org/rusherhack/client/impl/Module_DDD435.ā Lorg/rusherhack/client/impl/Module_DDD435;
      // 3b: ldc2_w 8892454662200875327
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 44: aload 3
      // 45: ifnonnull a1
      // 48: goto 58
      // 4b: ldc2_w 8893921241871616049
      // 4e: lload 1
      // 4f: pop2
      // 50: pop2
      // 51: checkcast java/lang/MatchException
      // 54: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 57: athrow
      // 58: ifeq a0
      // 5b: goto 6b
      // 5e: ldc2_w 8893921241871616049
      // 61: lload 1
      // 62: pop2
      // 63: pop2
      // 64: checkcast java/lang/MatchException
      // 67: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6a: athrow
      // 6b: ldc2_w 8904261137546975182
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: getstatic org/rusherhack/client/impl/Module_DDD435.ā Lorg/rusherhack/client/impl/Module_DDD435;
      // 74: ldc2_w 8903481575490318900
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: getfield org/rusherhack/client/impl/Module_DDD435.Ǫ Lorg/rusherhack/core/setting/NumberSetting;
      // 7d: ldc2_w 8893463551333352600
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 86: checkcast java/lang/Integer
      // 89: ldc2_w 8904144502337632550
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: invokevirtual java/lang/Integer.intValue ()I
      // 92: ireturn
      // 93: ldc2_w 8893921241871616049
      // 96: lload 1
      // 97: pop2
      // 98: pop2
      // 99: checkcast java/lang/MatchException
      // 9c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9f: athrow
      // a0: iload 0
      // a1: ireturn
   }

   public static void onPlayerTick(class_746 param0, int param1, CallbackInfo param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 133717919158311
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 4697129211448958086
      // 00e: lload 3
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 014: iload 1
      // 015: ldc2_w 4725165817340864017
      // 018: lload 3
      // 019: pop2
      // 01a: pop2
      // 01b: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 01e: astore 1
      // 01f: astore 5
      // 021: ldc2_w 4686152858274151146
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02a: aload 5
      // 02c: ifnonnull 064
      // 02f: ldc2_w 4746798223555631920
      // 032: lload 3
      // 033: pop2
      // 034: pop2
      // 035: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 038: ifnull 070
      // 03b: goto 04b
      // 03e: ldc2_w 4743887131586605705
      // 041: lload 3
      // 042: pop2
      // 043: pop2
      // 044: checkcast java/lang/MatchException
      // 047: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04a: athrow
      // 04b: ldc2_w 4686152858274151146
      // 04e: lload 3
      // 04f: pop2
      // 050: pop2
      // 051: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 054: goto 064
      // 057: ldc2_w 4743887131586605705
      // 05a: lload 3
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast java/lang/MatchException
      // 060: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 063: athrow
      // 064: ldc2_w 4749728029250991608
      // 067: lload 3
      // 068: pop2
      // 069: pop2
      // 06a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 06d: ifnonnull 07e
      // 070: return
      // 071: ldc2_w 4743887131586605705
      // 074: lload 3
      // 075: pop2
      // 076: pop2
      // 077: checkcast java/lang/MatchException
      // 07a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07d: athrow
      // 07e: ldc2_w 4745609520512681091
      // 081: lload 3
      // 082: pop2
      // 083: pop2
      // 084: invokestatic net/minecraft/class_10209.method_64146 ()Lnet/minecraft/class_3695;
      // 087: sipush 7448
      // 08a: ldc2_w 8079968121446673183
      // 08d: lload 3
      // 08e: lxor
      // 08f: pop2
      // 090: pop
      // 091: ldc_w "<enc:f5d20d8>"
      // 094: ldc2_w 4738567179016354235
      // 097: lload 3
      // 098: pop2
      // 099: pop2
      // 09a: checkcast java/lang/String
      // 09d: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 0a0: ldc2_w 4749201478567339011
      // 0a3: lload 3
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast java/lang/String
      // 0a9: invokeinterface net/minecraft/class_3695.method_15396 (Ljava/lang/String;)V 2
      // 0ae: new org/rusherhack/client/api/events/player/EventPlayerUpdate
      // 0b1: dup
      // 0b2: aload 6
      // 0b4: invokespecial org/rusherhack/client/api/events/player/EventPlayerUpdate.<init> (Lnet/minecraft/class_746;)V
      // 0b7: astore 0
      // 0b8: ldc2_w 4700786886346290851
      // 0bb: lload 3
      // 0bc: pop2
      // 0bd: pop2
      // 0be: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 0c1: aload 0
      // 0c2: aload 1
      // 0c3: ldc2_w 4749373345212712671
      // 0c6: lload 3
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: checkcast org/rusherhack/core/event/stage/Stage
      // 0cc: checkcast org/rusherhack/core/event/type/Event
      // 0cf: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 0d2: ldc2_w 4745609520512681091
      // 0d5: lload 3
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: invokestatic net/minecraft/class_10209.method_64146 ()Lnet/minecraft/class_3695;
      // 0db: ldc2_w 4726357004062184162
      // 0de: lload 3
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokeinterface net/minecraft/class_3695.method_15407 ()V 1
      // 0e6: aload 0
      // 0e7: ldc2_w 4750748838582346655
      // 0ea: lload 3
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 0f0: aload 5
      // 0f2: ifnonnull 133
      // 0f5: ifeq 120
      // 0f8: goto 108
      // 0fb: ldc2_w 4743887131586605705
      // 0fe: lload 3
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast java/lang/MatchException
      // 104: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 107: athrow
      // 108: aload 2
      // 109: ldc2_w 4696564646516593064
      // 10c: lload 3
      // 10d: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: return
      // 113: ldc2_w 4743887131586605705
      // 116: lload 3
      // 117: pop2
      // 118: pop2
      // 119: checkcast java/lang/MatchException
      // 11c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11f: athrow
      // 120: aload 1
      // 121: ldc2_w 4748667908577704731
      // 124: lload 3
      // 125: pop2
      // 126: pop2
      // 127: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 12a: ldc2_w 4740674772105850782
      // 12d: lload 3
      // 12e: pop2
      // 12f: pop2
      // 130: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 133: aload 5
      // 135: ifnonnull 1e0
      // 138: ifeq 1cc
      // 13b: goto 14b
      // 13e: ldc2_w 4743887131586605705
      // 141: lload 3
      // 142: pop2
      // 143: pop2
      // 144: checkcast java/lang/MatchException
      // 147: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14a: athrow
      // 14b: aload 6
      // 14d: dup
      // 14e: dup2
      // 14f: dup2
      // 150: ldc2_w 4737863739560945882
      // 153: lload 3
      // 154: pop2
      // 155: pop2
      // 156: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 159: ldc2_w 4696417780170186361
      // 15c: lload 3
      // 15d: pop2
      // 15e: pop2
      // 15f: putstatic org/rusherhack/mixin/MixinHelper.ԏ F
      // 162: ldc2_w 4698998141572263989
      // 165: lload 3
      // 166: pop2
      // 167: pop2
      // 168: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 16b: ldc2_w 4742257366198786251
      // 16e: lload 3
      // 16f: pop2
      // 170: pop2
      // 171: putstatic org/rusherhack/mixin/MixinHelper.ȏ F
      // 174: ldc2_w 4692816430304996973
      // 177: lload 3
      // 178: pop2
      // 179: pop2
      // 17a: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 17d: ldc2_w 4750328088485471498
      // 180: lload 3
      // 181: pop2
      // 182: pop2
      // 183: putstatic org/rusherhack/mixin/MixinHelper.ζ D
      // 186: ldc2_w 4695725935337300305
      // 189: lload 3
      // 18a: pop2
      // 18b: pop2
      // 18c: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 18f: ldc2_w 4693136914815690518
      // 192: lload 3
      // 193: pop2
      // 194: pop2
      // 195: putstatic org/rusherhack/mixin/MixinHelper.П D
      // 198: ldc2_w 4739705488702291777
      // 19b: lload 3
      // 19c: pop2
      // 19d: pop2
      // 19e: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 1a1: ldc2_w 4753148259803006524
      // 1a4: lload 3
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: putstatic org/rusherhack/mixin/MixinHelper.ҹ D
      // 1aa: ldc2_w 4696662674858142455
      // 1ad: lload 3
      // 1ae: pop2
      // 1af: pop2
      // 1b0: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 1b3: ldc2_w 4697066206307725073
      // 1b6: lload 3
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: putstatic org/rusherhack/mixin/MixinHelper.Ŕ Z
      // 1bc: goto 1cc
      // 1bf: ldc2_w 4743887131586605705
      // 1c2: lload 3
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: checkcast java/lang/MatchException
      // 1c8: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1cb: athrow
      // 1cc: ldc2_w 4751439372638236296
      // 1cf: lload 3
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: getstatic org/rusherhack/mixin/Mixin_7D923F.ѳ [I
      // 1d5: aload 1
      // 1d6: ldc2_w 4724864210870126678
      // 1d9: lload 3
      // 1da: pop2
      // 1db: pop2
      // 1dc: invokevirtual java/lang/Enum.ordinal ()I
      // 1df: iaload
      // 1e0: lookupswitch 256 2 1 28 2 157
      // 1fc: aload 6
      // 1fe: bipush 0
      // 1ff: ifne 27a
      // 202: aload 0
      // 203: aload 6
      // 205: dup_x1
      // 206: aload 6
      // 208: aload 0
      // 209: dup_x1
      // 20a: ldc2_w 4751651598321439365
      // 20d: lload 3
      // 20e: pop2
      // 20f: pop2
      // 210: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getYaw ()F
      // 213: ldc2_w 4693037166454662293
      // 216: lload 3
      // 217: pop2
      // 218: pop2
      // 219: invokevirtual net/minecraft/class_1297.method_36456 (F)V
      // 21c: ldc2_w 4745007231816976988
      // 21f: lload 3
      // 220: pop2
      // 221: pop2
      // 222: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getPitch ()F
      // 225: ldc2_w 4743097833115068910
      // 228: lload 3
      // 229: pop2
      // 22a: pop2
      // 22b: invokevirtual net/minecraft/class_1297.method_36457 (F)V
      // 22e: ldc2_w 4745552133357947744
      // 231: lload 3
      // 232: pop2
      // 233: pop2
      // 234: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getX ()D
      // 237: aload 0
      // 238: ldc2_w 4744124111189537672
      // 23b: lload 3
      // 23c: pop2
      // 23d: pop2
      // 23e: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getY ()D
      // 241: aload 0
      // 242: ldc2_w 4753858885490528856
      // 245: lload 3
      // 246: pop2
      // 247: pop2
      // 248: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getZ ()D
      // 24b: ldc2_w 4741311174602134566
      // 24e: lload 3
      // 24f: pop2
      // 250: pop2
      // 251: invokevirtual net/minecraft/class_1297.method_5814 (DDD)V
      // 254: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 257: aload 0
      // 258: ldc2_w 4755681622809804238
      // 25b: lload 3
      // 25c: pop2
      // 25d: pop2
      // 25e: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.isOnGround ()Z
      // 261: ldc2_w 4700861925798289716
      // 264: lload 3
      // 265: pop2
      // 266: pop2
      // 267: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinEntity.setOnGround (Z)V 2
      // 26c: return
      // 26d: ldc2_w 4743887131586605705
      // 270: lload 3
      // 271: pop2
      // 272: pop2
      // 273: checkcast java/lang/MatchException
      // 276: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 279: athrow
      // 27a: goto 1fe
      // 27d: aload 6
      // 27f: dup
      // 280: dup2
      // 281: ldc2_w 4696417780170186361
      // 284: lload 3
      // 285: pop2
      // 286: pop2
      // 287: getstatic org/rusherhack/mixin/MixinHelper.ԏ F
      // 28a: ldc2_w 4693037166454662293
      // 28d: lload 3
      // 28e: pop2
      // 28f: pop2
      // 290: invokevirtual net/minecraft/class_1297.method_36456 (F)V
      // 293: ldc2_w 4742257366198786251
      // 296: lload 3
      // 297: pop2
      // 298: pop2
      // 299: getstatic org/rusherhack/mixin/MixinHelper.ȏ F
      // 29c: ldc2_w 4743097833115068910
      // 29f: lload 3
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: invokevirtual net/minecraft/class_1297.method_36457 (F)V
      // 2a5: ldc2_w 4750328088485471498
      // 2a8: lload 3
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: getstatic org/rusherhack/mixin/MixinHelper.ζ D
      // 2ae: ldc2_w 4693136914815690518
      // 2b1: lload 3
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: getstatic org/rusherhack/mixin/MixinHelper.П D
      // 2b7: ldc2_w 4753148259803006524
      // 2ba: lload 3
      // 2bb: pop2
      // 2bc: pop2
      // 2bd: getstatic org/rusherhack/mixin/MixinHelper.ҹ D
      // 2c0: ldc2_w 4741311174602134566
      // 2c3: lload 3
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: invokevirtual net/minecraft/class_1297.method_5814 (DDD)V
      // 2c9: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 2cc: ldc2_w 4697066206307725073
      // 2cf: lload 3
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: getstatic org/rusherhack/mixin/MixinHelper.Ŕ Z
      // 2d5: ldc2_w 4700861925798289716
      // 2d8: lload 3
      // 2d9: pop2
      // 2da: pop2
      // 2db: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinEntity.setOnGround (Z)V 2
      // 2e0: return
   }

   public static Object getCameraEntity(Object param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 138149993499477
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2711859558265059340
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -2689820398346578186
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_E42AA4.հ Lorg/rusherhack/client/impl/Module_E42AA4;
      // 1b: aload 3
      // 1c: ifnonnull c7
      // 1f: ldc2_w -2692450712483301131
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 28: ifeq c6
      // 2b: goto 3b
      // 2e: ldc2_w -2690997472492279301
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w -2703695749391638120
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44: ldc2_w -2697084510152523710
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4d: aload 3
      // 4e: ifnonnull c7
      // 51: goto 61
      // 54: ldc2_w -2690997472492279301
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: checkcast java/lang/MatchException
      // 5d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 60: athrow
      // 61: ifnull c6
      // 64: goto 74
      // 67: ldc2_w -2690997472492279301
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast java/lang/MatchException
      // 70: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 73: athrow
      // 74: ldc2_w -2703695749391638120
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 7d: ldc2_w -2697084510152523710
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 86: aload 3
      // 87: ifnonnull c7
      // 8a: goto 9a
      // 8d: ldc2_w -2690997472492279301
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: checkcast java/lang/MatchException
      // 96: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 99: athrow
      // 9a: aload 0
      // 9b: ldc2_w -2715291574946739867
      // 9e: lload 1
      // 9f: pop2
      // a0: pop2
      // a1: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // a4: ifeq c6
      // a7: goto b7
      // aa: ldc2_w -2690997472492279301
      // ad: lload 1
      // ae: pop2
      // af: pop2
      // b0: checkcast java/lang/MatchException
      // b3: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b6: athrow
      // b7: aconst_null
      // b8: areturn
      // b9: ldc2_w -2690997472492279301
      // bc: lload 1
      // bd: pop2
      // be: pop2
      // bf: checkcast java/lang/MatchException
      // c2: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // c5: athrow
      // c6: aload 0
      // c7: areturn
   }

   public static void onHealthUpdate(float var0) {
      long var1 = a ^ 101115731545484L;

      try {
         if (var0 <= 0.0F) {
            long var10000 = -7163064615211046136L;
            EventBus var4 = C_D4316F.Վ;
            C_BBF07A var5 = new C_BBF07A();
            long var10002 = -7164745763280203385L;
            var4.post(var5);
         }
      } catch (MatchException var3) {
         long var10001 = -7170137025795526878L;
         throw a(var3);
      }
   }

   public static void onDamageBlock(class_2338 param0, class_2350 param1, CallbackInfoReturnable<Boolean> param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 62410782881135
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 1
      // 0b: astore 0
      // 0c: astore 1
      // 0d: ldc2_w 2623293452957252046
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 17: new org/rusherhack/client/impl/events/game/C_D027E0
      // 1a: dup
      // 1b: aload 1
      // 1c: aload 0
      // 1d: invokespecial org/rusherhack/client/impl/events/game/C_D027E0.<init> (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 20: astore 0
      // 21: astore 6
      // 23: ldc2_w 2626950547879842795
      // 26: lload 4
      // 28: pop2
      // 29: pop2
      // 2a: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 2d: aload 0
      // 2e: iload 3
      // 2f: ldc2_w 2655830858005660505
      // 32: lload 4
      // 34: pop2
      // 35: pop2
      // 36: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 39: ldc2_w 2639506006543278999
      // 3c: lload 4
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast org/rusherhack/core/event/stage/Stage
      // 43: checkcast org/rusherhack/core/event/type/Event
      // 46: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 49: aload 0
      // 4a: ldc2_w 2640883698820810455
      // 4d: lload 4
      // 4f: pop2
      // 50: pop2
      // 51: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 54: aload 6
      // 56: ifnonnull 89
      // 59: ifeq ae
      // 5c: goto 6d
      // 5f: ldc2_w 2638525990885480385
      // 62: lload 4
      // 64: pop2
      // 65: pop2
      // 66: checkcast java/lang/MatchException
      // 69: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6c: athrow
      // 6d: aload 2
      // 6e: ldc2_w 2625863536925867000
      // 71: lload 4
      // 73: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: goto 89
      // 7b: ldc2_w 2638525990885480385
      // 7e: lload 4
      // 80: pop2
      // 81: pop2
      // 82: checkcast java/lang/MatchException
      // 85: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 88: athrow
      // 89: ifeq ae
      // 8c: aload 0
      // 8d: bipush 2
      // 8e: bipush 3
      // 8f: ixor
      // 90: dup
      // 91: dup
      // 92: pop2
      // 93: ldc2_w 2640595913730800435
      // 96: lload 4
      // 98: pop2
      // 99: pop2
      // 9a: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 9d: goto ae
      // a0: ldc2_w 2638525990885480385
      // a3: lload 4
      // a5: pop2
      // a6: pop2
      // a7: checkcast java/lang/MatchException
      // aa: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ad: athrow
      // ae: return
   }

   public static void onDisconnect(int param0, CallbackInfo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 130892521110554
      // 06: lxor
      // 07: lstore 2
      // 08: iload 0
      // 09: istore 6
      // 0b: iload 6
      // 0d: ldc2_w 7903298174486350380
      // 10: lload 2
      // 11: pop2
      // 12: pop2
      // 13: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 16: astore 5
      // 18: ldc2_w 7859485826599465147
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 21: new org/rusherhack/client/api/events/client/EventQuit
      // 24: dup
      // 25: ldc2_w 7869451604136876498
      // 28: lload 2
      // 29: pop2
      // 2a: pop2
      // 2b: getstatic org/rusherhack/client/api/events/client/EventQuit$Reason.DISCONNECT Lorg/rusherhack/client/api/events/client/EventQuit$Reason;
      // 2e: invokespecial org/rusherhack/client/api/events/client/EventQuit.<init> (Lorg/rusherhack/client/api/events/client/EventQuit$Reason;)V
      // 31: astore 0
      // 32: astore 4
      // 34: ldc2_w 7854702513916156574
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 3d: aload 0
      // 3e: aload 5
      // 40: ldc2_w 7913993817927707362
      // 43: lload 2
      // 44: pop2
      // 45: pop2
      // 46: checkcast org/rusherhack/core/event/stage/Stage
      // 49: checkcast org/rusherhack/core/event/type/Event
      // 4c: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 4f: aload 0
      // 50: ldc2_w 7913671665444704162
      // 53: lload 2
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 59: ifeq 8f
      // 5c: aload 1
      // 5d: aload 4
      // 5f: ifnonnull 86
      // 62: goto 72
      // 65: ldc2_w 7919758753613684404
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/MatchException
      // 6e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71: athrow
      // 72: ifnull 8f
      // 75: goto 85
      // 78: ldc2_w 7919758753613684404
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: checkcast java/lang/MatchException
      // 81: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 84: athrow
      // 85: aload 1
      // 86: ldc2_w 7858924561007164821
      // 89: lload 2
      // 8a: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: return
   }

   public static class_2561 onAddMessage(class_2561 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 48176617257087
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: ldc2_w 7599785256916137182
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 14: new org/rusherhack/client/api/events/client/chat/EventAddChat
      // 17: dup
      // 18: aload 4
      // 1a: invokespecial org/rusherhack/client/api/events/client/chat/EventAddChat.<init> (Lnet/minecraft/class_2561;)V
      // 1d: astore 0
      // 1e: ldc2_w 7594439552488840955
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 27: aload 0
      // 28: ldc2_w 7593849171763274868
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast org/rusherhack/core/event/type/Event
      // 31: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 34: astore 3
      // 35: aload 0
      // 36: aload 3
      // 37: ifnonnull 66
      // 3a: ldc2_w 7617379898410585031
      // 3d: lload 1
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 43: ifeq 65
      // 46: goto 56
      // 49: ldc2_w 7606015150402706129
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast java/lang/MatchException
      // 52: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 55: athrow
      // 56: aconst_null
      // 57: areturn
      // 58: ldc2_w 7606015150402706129
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: checkcast java/lang/MatchException
      // 61: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 64: athrow
      // 65: aload 0
      // 66: ldc2_w 7602169099244314981
      // 69: lload 1
      // 6a: pop2
      // 6b: pop2
      // 6c: invokevirtual org/rusherhack/client/api/events/client/chat/EventAddChat.getChatComponent ()Lnet/minecraft/class_2561;
      // 6f: areturn
   }

   public static void onLoadChunk(int var0, int var1, class_2818 var2, CallbackInfoReturnable<class_2818> var3, int var4) {
      long var5 = a ^ 67078078031743L;
      EventChunk$Load var8 = new EventChunk$Load(new class_1923(var0, var1), var2);
      long var10 = 8531163874855813627L;
      EventBus var11 = C_D4316F.Վ;
      long var10003 = 8560056303768736073L;
      Stage var10002 = Stage.getStage(var4);
      var10003 = 8552737532185276807L;
      var11.post(var8, (Event)var10002);
   }

   public static void onRenderItemSlot(class_332 var0, class_1735 var1, int var2, CallbackInfo var3) {
      long var4 = a ^ 133305314916289L;
      C_3B33FE var8 = new C_3B33FE(var0, var1);

      try {
         long var10 = 2799704480623317317L;
         EventBus var11 = C_D4316F.Վ;
         long var10003 = 2771167216514154999L;
         Stage var10002 = Stage.getStage(var2);
         var10003 = 2742456073448300857L;
         var11.post(var8, (Event)var10002);
         long var12 = 2740453867005117561L;
         if (var8.isCancelled()) {
            c<"Á">(var3, 2795481966993274446L, var4);
         }
      } catch (MatchException var6) {
         long var10001 = 2752733559279539567L;
         throw a(var6);
      }
   }

   public static void onRenderLevel(class_9779 param0, class_765 param1, Operation<Void> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 26302729788215
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -8484816538383591530
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: astore 6
      // 16: ldc2_w -8438885975665590579
      // 19: lload 3
      // 1a: pop2
      // 1b: pop2
      // 1c: invokestatic org/rusherhack/mixin/MixinHelper.o ()Z
      // 1f: dup
      // 20: istore 0
      // 21: aload 5
      // 23: ifnonnull 99
      // 26: ifeq 5e
      // 29: goto 39
      // 2c: ldc2_w -8447131911820936807
      // 2f: lload 3
      // 30: pop2
      // 31: pop2
      // 32: checkcast java/lang/MatchException
      // 35: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 38: athrow
      // 39: aload 1
      // 3a: checkcast org/rusherhack/client/api/accessors/render/IMixinLightTexture
      // 3d: bipush 3
      // 3e: bipush 5
      // 3f: iand
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ldc2_w -8431159867857610048
      // 46: lload 3
      // 47: pop2
      // 48: pop2
      // 49: invokeinterface org/rusherhack/client/api/accessors/render/IMixinLightTexture.setUpdateLightTexture (Z)V 2
      // 4e: goto 5e
      // 51: ldc2_w -8447131911820936807
      // 54: lload 3
      // 55: pop2
      // 56: pop2
      // 57: checkcast java/lang/MatchException
      // 5a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5d: athrow
      // 5e: iload 0
      // 5f: ldc2_w -8492261172623161172
      // 62: lload 3
      // 63: pop2
      // 64: pop2
      // 65: putstatic org/rusherhack/mixin/MixinHelper.ǻ Z
      // 68: aload 2
      // 69: bipush 3
      // 6a: bipush 1
      // 6b: ishr
      // 6c: dup
      // 6d: dup
      // 6e: pop2
      // 6f: anewarray 4
      // 72: bipush 1
      // 73: dup
      // 74: pop2
      // 75: dup
      // 76: bipush 2
      // 77: bipush 5
      // 78: iand
      // 79: bipush 1
      // 7a: dup
      // 7b: pop2
      // 7c: aload 6
      // 7e: aastore
      // 7f: ldc2_w -8485825637402742901
      // 82: lload 3
      // 83: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: pop
      // 89: bipush 3
      // 8a: bipush 2
      // 8b: ishr
      // 8c: bipush 1
      // 8d: dup
      // 8e: pop2
      // 8f: ldc2_w -8492261172623161172
      // 92: lload 3
      // 93: pop2
      // 94: pop2
      // 95: putstatic org/rusherhack/mixin/MixinHelper.ǻ Z
      // 98: iload 0
      // 99: goto b0
      // 9c: astore 7
      // 9e: bipush 5
      // 9f: bipush 3
      // a0: ishr
      // a1: bipush 1
      // a2: dup
      // a3: pop2
      // a4: ldc2_w -8492261172623161172
      // a7: lload 3
      // a8: pop2
      // a9: pop2
      // aa: putstatic org/rusherhack/mixin/MixinHelper.ǻ Z
      // ad: aload 7
      // af: athrow
      // b0: ifeq e3
      // b3: aload 1
      // b4: checkcast org/rusherhack/client/api/accessors/render/IMixinLightTexture
      // b7: bipush 5
      // b8: bipush 2
      // b9: ishr
      // ba: dup
      // bb: dup
      // bc: pop2
      // bd: ldc2_w -8431159867857610048
      // c0: lload 3
      // c1: pop2
      // c2: pop2
      // c3: invokeinterface org/rusherhack/client/api/accessors/render/IMixinLightTexture.setUpdateLightTexture (Z)V 2
      // c8: aload 1
      // c9: fconst_1
      // ca: ldc2_w -8485091282955517593
      // cd: lload 3
      // ce: pop2
      // cf: pop2
      // d0: invokevirtual net/minecraft/class_765.method_3313 (F)V
      // d3: goto e3
      // d6: ldc2_w -8447131911820936807
      // d9: lload 3
      // da: pop2
      // db: pop2
      // dc: checkcast java/lang/MatchException
      // df: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e2: athrow
      // e3: return
   }

   public static void isPlayerControllingCamera(class_746 param0, CallbackInfoReturnable<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 5429655001442
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5218250626831259075
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 5210086837282321327
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21: ldc2_w 5234729471680385653
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2a: ldc2_w 5216894495858219858
      // 2d: lload 2
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 33: aload 4
      // 35: ifnonnull 6d
      // 38: ifeq 99
      // 3b: goto 4b
      // 3e: ldc2_w 5228909359731194828
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: checkcast java/lang/MatchException
      // 47: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4a: athrow
      // 4b: ldc2_w 5232250161749705921
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: getstatic org/rusherhack/client/impl/Module_E42AA4.հ Lorg/rusherhack/client/impl/Module_E42AA4;
      // 54: ldc2_w 5230094248083122882
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 5d: goto 6d
      // 60: ldc2_w 5228909359731194828
      // 63: lload 2
      // 64: pop2
      // 65: pop2
      // 66: checkcast java/lang/MatchException
      // 69: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6c: athrow
      // 6d: ifeq 99
      // 70: aload 0
      // 71: bipush 3
      // 72: bipush 1
      // 73: ishr
      // 74: dup
      // 75: dup
      // 76: pop2
      // 77: ldc2_w 5232348507891746677
      // 7a: lload 2
      // 7b: pop2
      // 7c: pop2
      // 7d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 80: ldc2_w 5228515499769162996
      // 83: lload 2
      // 84: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: goto 99
      // 8c: ldc2_w 5228909359731194828
      // 8f: lload 2
      // 90: pop2
      // 91: pop2
      // 92: checkcast java/lang/MatchException
      // 95: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 98: athrow
      // 99: return
   }

   public static void onReceivePacket(class_2596<?> param0, CallbackInfo param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 127879127088563
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -6000057002390884078
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: iload 2
      // 015: istore 0
      // 016: astore 2
      // 017: aload 2
      // 018: ifnull 07a
      // 01b: ldc2_w -6008783896508934274
      // 01e: lload 3
      // 01f: pop2
      // 020: pop2
      // 021: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 024: aload 5
      // 026: ifnonnull 06e
      // 029: goto 039
      // 02c: ldc2_w -6034364017422115043
      // 02f: lload 3
      // 030: pop2
      // 031: pop2
      // 032: checkcast java/lang/MatchException
      // 035: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 038: athrow
      // 039: ldc2_w -6020171382357297500
      // 03c: lload 3
      // 03d: pop2
      // 03e: pop2
      // 03f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 042: ifnull 07a
      // 045: goto 055
      // 048: ldc2_w -6034364017422115043
      // 04b: lload 3
      // 04c: pop2
      // 04d: pop2
      // 04e: checkcast java/lang/MatchException
      // 051: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 054: athrow
      // 055: ldc2_w -6008783896508934274
      // 058: lload 3
      // 059: pop2
      // 05a: pop2
      // 05b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05e: goto 06e
      // 061: ldc2_w -6034364017422115043
      // 064: lload 3
      // 065: pop2
      // 066: pop2
      // 067: checkcast java/lang/MatchException
      // 06a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06d: athrow
      // 06e: ldc2_w -6017264670558431124
      // 071: lload 3
      // 072: pop2
      // 073: pop2
      // 074: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 077: ifnonnull 088
      // 07a: return
      // 07b: ldc2_w -6034364017422115043
      // 07e: lload 3
      // 07f: pop2
      // 080: pop2
      // 081: checkcast java/lang/MatchException
      // 084: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 087: athrow
      // 088: iload 0
      // 089: aload 5
      // 08b: ifnonnull 153
      // 08e: ifne 152
      // 091: goto 0a1
      // 094: ldc2_w -6034364017422115043
      // 097: lload 3
      // 098: pop2
      // 099: pop2
      // 09a: checkcast java/lang/MatchException
      // 09d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a0: athrow
      // 0a1: ldc2_w -6029997407480149248
      // 0a4: lload 3
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: getstatic org/rusherhack/client/impl/Module_425F2B.ά Lorg/rusherhack/client/impl/Module_425F2B;
      // 0aa: aload 5
      // 0ac: ifnonnull 0db
      // 0af: goto 0bf
      // 0b2: ldc2_w -6034364017422115043
      // 0b5: lload 3
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast java/lang/MatchException
      // 0bb: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0be: athrow
      // 0bf: ifnull 152
      // 0c2: goto 0d2
      // 0c5: ldc2_w -6034364017422115043
      // 0c8: lload 3
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast java/lang/MatchException
      // 0ce: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d1: athrow
      // 0d2: ldc2_w -6029997407480149248
      // 0d5: lload 3
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: getstatic org/rusherhack/client/impl/Module_425F2B.ά Lorg/rusherhack/client/impl/Module_425F2B;
      // 0db: ldc2_w -6033565950432309741
      // 0de: lload 3
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 0e4: aload 5
      // 0e6: ifnonnull 153
      // 0e9: ifeq 152
      // 0ec: goto 0fc
      // 0ef: ldc2_w -6034364017422115043
      // 0f2: lload 3
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast java/lang/MatchException
      // 0f8: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fb: athrow
      // 0fc: ldc2_w -6029997407480149248
      // 0ff: lload 3
      // 100: pop2
      // 101: pop2
      // 102: getstatic org/rusherhack/client/impl/Module_425F2B.ά Lorg/rusherhack/client/impl/Module_425F2B;
      // 105: aload 2
      // 106: ldc2_w -5999568130433788719
      // 109: lload 3
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_2596
      // 10f: invokevirtual org/rusherhack/client/impl/Module_425F2B.ą (Lnet/minecraft/class_2596;)Z
      // 112: aload 5
      // 114: ifnonnull 153
      // 117: goto 127
      // 11a: ldc2_w -6034364017422115043
      // 11d: lload 3
      // 11e: pop2
      // 11f: pop2
      // 120: checkcast java/lang/MatchException
      // 123: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 126: athrow
      // 127: ifeq 152
      // 12a: goto 13a
      // 12d: ldc2_w -6034364017422115043
      // 130: lload 3
      // 131: pop2
      // 132: pop2
      // 133: checkcast java/lang/MatchException
      // 136: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 139: athrow
      // 13a: aload 1
      // 13b: ldc2_w -6000622667229266884
      // 13e: lload 3
      // 13f: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: return
      // 145: ldc2_w -6034364017422115043
      // 148: lload 3
      // 149: pop2
      // 14a: pop2
      // 14b: checkcast java/lang/MatchException
      // 14e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 151: athrow
      // 152: iload 0
      // 153: ifeq 16f
      // 156: ldc2_w -6001641649435283744
      // 159: lload 3
      // 15a: pop2
      // 15b: pop2
      // 15c: getstatic org/rusherhack/core/event/stage/Stage.POST Lorg/rusherhack/core/event/stage/Stage;
      // 15f: goto 178
      // 162: ldc2_w -6034364017422115043
      // 165: lload 3
      // 166: pop2
      // 167: pop2
      // 168: checkcast java/lang/MatchException
      // 16b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16e: athrow
      // 16f: ldc2_w -6020567653080246641
      // 172: lload 3
      // 173: pop2
      // 174: pop2
      // 175: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 178: astore 0
      // 179: new org/rusherhack/client/api/events/network/EventPacket$Receive
      // 17c: dup
      // 17d: aload 2
      // 17e: invokespecial org/rusherhack/client/api/events/network/EventPacket$Receive.<init> (Lnet/minecraft/class_2596;)V
      // 181: astore 6
      // 183: ldc2_w -6005408163528975561
      // 186: lload 3
      // 187: pop2
      // 188: pop2
      // 189: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 18c: aload 6
      // 18e: aload 0
      // 18f: ldc2_w -6017613706710537397
      // 192: lload 3
      // 193: pop2
      // 194: pop2
      // 195: checkcast org/rusherhack/core/event/stage/Stage
      // 198: checkcast org/rusherhack/core/event/type/Event
      // 19b: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 19e: aload 6
      // 1a0: ldc2_w -6018496618973688309
      // 1a3: lload 3
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 1a9: ifeq 1c6
      // 1ac: aload 1
      // 1ad: ldc2_w -6000622667229266884
      // 1b0: lload 3
      // 1b1: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: goto 1c6
      // 1b9: ldc2_w -6034364017422115043
      // 1bc: lload 3
      // 1bd: pop2
      // 1be: pop2
      // 1bf: checkcast java/lang/MatchException
      // 1c2: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c5: athrow
      // 1c6: return
   }

   public static void onRenderChat(class_332 var0, int var1, int var2, int var3, int var4, CallbackInfo var5) {
      long var6 = a ^ 87095902375824L;

      try {
         long var14 = -7007678426339580579L;
         long var18 = -7032755523489461840L;
         var18 = -7042894484281159098L;
         class_7172 var15 = Globals.mc.field_1690.method_42539();
         var18 = -7032856356148684333L;
         Object var16 = var15.method_41753();
         var18 = -7024518201237808836L;
         if (var16 == class_1659.field_7536) {
            return;
         }
      } catch (MatchException var9) {
         long var10001 = -7033889666792886978L;
         throw a(var9);
      }

      long var22 = -7051476010999776858L;
      Stage var13 = Stage.getStage(var4);
      C_482E1A var11 = new C_482E1A(var0, var1, var2, var3);

      try {
         long var17 = -7022314206636742380L;
         long var10003 = -7035151140214007448L;
         C_D4316F.Վ.post(var11, (Event)var13);
         var22 = -7036528832525091800L;
         if (var11.isCancelled()) {
            c<"Á">(var5, -7018092548782076385L, var6);
         }
      } catch (MatchException var8) {
         var22 = -7033889666792886978L;
         throw a(var8);
      }
   }

   public static void modifyTridentCollision(Args var0, class_1309 var1) {
      long var2 = a ^ 58617532946152L;
      long var10000 = -8655704130768184759L;
      String[] var4 = Ì();
      class_1309 var7 = var1;
      Args var8 = var0;

      label30: {
         try {
            var10 = var7 instanceof class_746;
            if (var4 != null) {
               break label30;
            }

            if (!var10) {
               return;
            }
         } catch (MatchException var6) {
            long var10001 = -8711403259053673402L;
            throw a(var6);
         }

         var10000 = -8717735689473768759L;
         long var12 = -8710182965120064184L;
         var10 = Module_474312.μ.isToggled();
      }

      try {
         if (var10) {
            int var14 = 3 & 4;
            boolean var10003 = true;
            long var15 = -8707385673913094906L;
            c<"Á">(var8, var14, 1.0, -8715605417358959879L, var2);
         }
      } catch (MatchException var5) {
         long var13 = -8711403259053673402L;
         throw a(var5);
      }
   }

   public static void onBlockPlacePacket(class_1268 param0, class_3965 param1, class_1269 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 95432337826226
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -5712075642425807597
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: ldc2_w -5737002303837190495
      // 1a: lload 3
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/impl/Module_E4D625.D Lorg/rusherhack/client/impl/Module_E4D625;
      // 20: aload 5
      // 22: ifnonnull 5a
      // 25: ldc2_w -5745092044108459502
      // 28: lload 3
      // 29: pop2
      // 2a: pop2
      // 2b: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 2e: ifeq 6f
      // 31: goto 41
      // 34: ldc2_w -5746448674183003364
      // 37: lload 3
      // 38: pop2
      // 39: pop2
      // 3a: checkcast java/lang/MatchException
      // 3d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 40: athrow
      // 41: ldc2_w -5737002303837190495
      // 44: lload 3
      // 45: pop2
      // 46: pop2
      // 47: getstatic org/rusherhack/client/impl/Module_E4D625.D Lorg/rusherhack/client/impl/Module_E4D625;
      // 4a: goto 5a
      // 4d: ldc2_w -5746448674183003364
      // 50: lload 3
      // 51: pop2
      // 52: pop2
      // 53: checkcast java/lang/MatchException
      // 56: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 59: athrow
      // 5a: aload 2
      // 5b: aload 1
      // 5c: aload 0
      // 5d: ldc2_w -5715253270564171570
      // 60: lload 3
      // 61: pop2
      // 62: pop2
      // 63: checkcast net/minecraft/class_1269
      // 66: checkcast net/minecraft/class_3965
      // 69: checkcast net/minecraft/class_1268
      // 6c: invokevirtual org/rusherhack/client/impl/Module_E4D625.ɔ (Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;Lnet/minecraft/class_1269;)V
      // 6f: return
   }

   public static void getEntityStepHeight(class_1297 param0, CallbackInfoReturnable<Float> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 114704599342897
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3586659780460997744
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 5
      // 18: aload 4
      // 1a: ifnonnull 45
      // 1d: instanceof net/minecraft/class_1309
      // 20: ifeq 8f
      // 23: goto 33
      // 26: ldc2_w -3547783202763194977
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/MatchException
      // 2f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 32: athrow
      // 33: aload 5
      // 35: goto 45
      // 38: ldc2_w -3547783202763194977
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast java/lang/MatchException
      // 41: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 44: athrow
      // 45: checkcast net/minecraft/class_1309
      // 48: astore 0
      // 49: new org/rusherhack/client/impl/events/game/C_42E663
      // 4c: dup
      // 4d: aload 0
      // 4e: aload 1
      // 4f: ldc2_w -3547601313346548568
      // 52: lload 2
      // 53: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: invokespecial org/rusherhack/client/impl/events/game/C_42E663.<init> (Lnet/minecraft/class_1309;F)V
      // 5b: astore 0
      // 5c: ldc2_w -3590885080382588491
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 65: aload 0
      // 66: ldc2_w -3590347381522726086
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: checkcast org/rusherhack/core/event/type/Event
      // 6f: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 72: aload 1
      // 73: aload 0
      // 74: ldc2_w -3591814276149145598
      // 77: lload 2
      // 78: pop2
      // 79: pop2
      // 7a: invokevirtual org/rusherhack/client/impl/events/game/C_6BC624.ǯ ()F
      // 7d: ldc2_w -3546063279874685377
      // 80: lload 2
      // 81: pop2
      // 82: pop2
      // 83: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 86: ldc2_w -3540946927865501017
      // 89: lload 2
      // 8a: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: return
   }

   private static void ҁ(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 21258132676802
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8199617763290295395
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 3
      // 13: ifnonnull 6d
      // 16: ldc2_w 8201202344859088903
      // 19: lload 1
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/mixin/MixinHelper.ǖ Z
      // 1f: ifeq 40
      // 22: goto 32
      // 25: ldc2_w 8156237721248203372
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast java/lang/MatchException
      // 2e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 31: athrow
      // 32: return
      // 33: ldc2_w 8156237721248203372
      // 36: lload 1
      // 37: pop2
      // 38: pop2
      // 39: checkcast java/lang/MatchException
      // 3c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3f: athrow
      // 40: ldc2_w 8150539932796661347
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: getstatic org/rusherhack/mixin/MixinHelper.б Ljava/util/HashMap;
      // 49: aload 0
      // 4a: ldc2_w 8155231869824100685
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 53: checkcast net/minecraft/class_3545
      // 56: ldc2_w 8151252216496506253
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: invokevirtual net/minecraft/class_3545.method_15441 ()Ljava/lang/Object;
      // 5f: checkcast java/lang/Runnable
      // 62: ldc2_w 8174226181956988806
      // 65: lload 1
      // 66: pop2
      // 67: pop2
      // 68: invokeinterface java/lang/Runnable.run ()V 1
      // 6d: return
   }

   public static void onHotbarScroll(double var0, CallbackInfo var2) {
      long var3 = a ^ 87750845057844L;
      C_E8E57D var1 = new C_E8E57D(var0);

      try {
         long var10000 = -2724754092477076048L;
         long var10002 = -2726470487147112641L;
         C_D4316F.Վ.post(var1);
         long var6 = -2666910845200729972L;
         if (var1.isCancelled()) {
            c<"Á">(var2, -2720531537003607365L, var3);
         }
      } catch (MatchException var5) {
         long var10001 = -2682286769736210022L;
         throw a(var5);
      }
   }

   public static void forcePlaceHook(class_1657 param0, CallbackInfoReturnable<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 83352034315365
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7102813835556208444
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -7112664437002377560
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 021: ldc2_w -7088048408072894606
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02a: ldc2_w -7102122305987960915
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 033: aload 4
      // 035: ifnonnull 06d
      // 038: ifeq 0bb
      // 03b: goto 04b
      // 03e: ldc2_w -7091024931412775221
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast java/lang/MatchException
      // 047: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04a: athrow
      // 04b: ldc2_w -7074385463646425135
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: getstatic org/rusherhack/client/impl/Module_3A39C1.Î Lorg/rusherhack/client/impl/Module_3A39C1;
      // 054: ldc2_w -7092527036358246459
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 05d: goto 06d
      // 060: ldc2_w -7091024931412775221
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: checkcast java/lang/MatchException
      // 069: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06c: athrow
      // 06d: ifeq 0bb
      // 070: ldc2_w -7112664437002377560
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 079: ldc2_w -7098517224769753764
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 082: dup
      // 083: astore 8
      // 085: aload 4
      // 087: ifnonnull 0b2
      // 08a: instanceof net/minecraft/class_3965
      // 08d: ifeq 0bb
      // 090: goto 0a0
      // 093: ldc2_w -7091024931412775221
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: checkcast java/lang/MatchException
      // 09c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09f: athrow
      // 0a0: aload 8
      // 0a2: goto 0b2
      // 0a5: ldc2_w -7091024931412775221
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast java/lang/MatchException
      // 0ae: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b1: athrow
      // 0b2: checkcast net/minecraft/class_3965
      // 0b5: pop
      // 0b6: aload 4
      // 0b8: ifnull 0c9
      // 0bb: return
      // 0bc: ldc2_w -7091024931412775221
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast java/lang/MatchException
      // 0c5: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c8: athrow
      // 0c9: ldc2_w -7083833961181229713
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokestatic net/minecraft/class_1268.values ()[Lnet/minecraft/class_1268;
      // 0d2: dup
      // 0d3: astore 8
      // 0d5: arraylength
      // 0d6: istore 7
      // 0d8: bipush 3
      // 0d9: bipush 2
      // 0da: ishr
      // 0db: bipush 1
      // 0dc: dup
      // 0dd: pop2
      // 0de: dup
      // 0df: istore 6
      // 0e1: iload 7
      // 0e3: if_icmpge 185
      // 0e6: aload 8
      // 0e8: iload 6
      // 0ea: aaload
      // 0eb: astore 0
      // 0ec: aload 5
      // 0ee: aload 0
      // 0ef: ldc2_w -7104562159125283206
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast net/minecraft/class_1268
      // 0f8: invokevirtual net/minecraft/class_1309.method_5998 (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
      // 0fb: astore 0
      // 0fc: ldc2_w -7074385463646425135
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: getstatic org/rusherhack/client/impl/Module_3A39C1.Î Lorg/rusherhack/client/impl/Module_3A39C1;
      // 105: aload 0
      // 106: ldc2_w -7100302005274609978
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 10f: ldc2_w -7083572966917770550
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: checkcast net/minecraft/class_1792
      // 118: invokevirtual org/rusherhack/client/impl/Module_3A39C1.ǵ (Lnet/minecraft/class_1792;)Z
      // 11b: aload 4
      // 11d: ifnonnull 164
      // 120: ifeq 15a
      // 123: goto 133
      // 126: ldc2_w -7091024931412775221
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast java/lang/MatchException
      // 12f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 132: athrow
      // 133: aload 1
      // 134: bipush 2
      // 135: bipush 3
      // 136: ixor
      // 137: dup
      // 138: dup
      // 139: pop2
      // 13a: ldc2_w -7090277696703098254
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 143: ldc2_w -7095381510469928461
      // 146: lload 2
      // 147: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: return
      // 14d: ldc2_w -7091024931412775221
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: checkcast java/lang/MatchException
      // 156: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 159: athrow
      // 15a: aload 0
      // 15b: ldc2_w -7083951113102324229
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 164: aload 4
      // 166: ifnonnull 182
      // 169: ifne 17d
      // 16c: goto 17c
      // 16f: ldc2_w -7091024931412775221
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: checkcast java/lang/MatchException
      // 178: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17b: athrow
      // 17c: return
      // 17d: iinc 6 1
      // 180: iload 6
      // 182: goto 0e1
      // 185: return
   }

   public static boolean onClickCommand(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 85370424615047
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8182963663825644582
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: sipush 19203
      // 16: ldc2_w 8445533227128081827
      // 19: lload 1
      // 1a: lxor
      // 1b: pop2
      // 1c: pop
      // 1d: ldc_w "<enc:79948bcf>"
      // 20: ldc2_w 8160726269049412806
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: checkcast java/lang/String
      // 29: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2c: ldc2_w 8183228962102968370
      // 2f: lload 1
      // 30: pop2
      // 31: pop2
      // 32: checkcast java/lang/String
      // 35: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 38: aload 3
      // 39: ifnonnull 9f
      // 3c: ifeq 9b
      // 3f: goto 4f
      // 42: ldc2_w 8175607889759765033
      // 45: lload 1
      // 46: pop2
      // 47: pop2
      // 48: checkcast java/lang/MatchException
      // 4b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4e: athrow
      // 4f: bipush 3
      // 50: bipush 5
      // 51: iand
      // 52: aload 0
      // 53: sipush 13062
      // 56: ldc2_w 761982014662784427
      // 59: lload 1
      // 5a: lxor
      // 5b: pop2
      // 5c: pop
      // 5d: ldc_w "<enc:5c8ba2ed>"
      // 60: ldc2_w 8170358236954691867
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: checkcast java/lang/String
      // 69: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 6c: ldc2_w 8157583427587242585
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual java/lang/String.length ()I
      // 75: ldc2_w 8171691606908999382
      // 78: lload 1
      // 79: pop2
      // 7a: pop2
      // 7b: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 7e: ldc2_w 8189903462305070143
      // 81: lload 1
      // 82: pop2
      // 83: pop2
      // 84: checkcast java/lang/String
      // 87: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 8a: bipush 1
      // 8b: dup
      // 8c: pop2
      // 8d: ireturn
      // 8e: ldc2_w 8175607889759765033
      // 91: lload 1
      // 92: pop2
      // 93: pop2
      // 94: checkcast java/lang/MatchException
      // 97: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9a: athrow
      // 9b: bipush 0
      // 9c: bipush 1
      // 9d: dup
      // 9e: pop2
      // 9f: ireturn
   }

   public static void getCameraFov(class_4184 param0, float param1, boolean param2, CallbackInfoReturnable<Float> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 93369578139878
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -6778300793794757561
      // 0c: lload 4
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 13: astore 6
      // 15: aload 0
      // 16: aload 3
      // 17: astore 0
      // 18: astore 3
      // 19: iload 2
      // 1a: aload 6
      // 1c: ifnonnull 98
      // 1f: ifeq 84
      // 22: goto 33
      // 25: ldc2_w -6839699819349421496
      // 28: lload 4
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/MatchException
      // 2f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 32: athrow
      // 33: aload 0
      // 34: dup
      // 35: ldc2_w -6832913811116136326
      // 38: lload 4
      // 3a: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: checkcast java/lang/Float
      // 42: ldc2_w -6832104640036880397
      // 45: lload 4
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual java/lang/Float.floatValue ()F
      // 4c: ldc2_w -6774449465020382544
      // 4f: lload 4
      // 51: pop2
      // 52: pop2
      // 53: getstatic org/rusherhack/client/impl/Module_9B45A9.ˡ Lorg/rusherhack/client/impl/Module_9B45A9;
      // 56: ldc2_w -6829131309117345712
      // 59: lload 4
      // 5b: pop2
      // 5c: pop2
      // 5d: invokevirtual org/rusherhack/client/impl/Module_9B45A9.Ҩ ()F
      // 60: fdiv
      // 61: ldc2_w -6836773721396532760
      // 64: lload 4
      // 66: pop2
      // 67: pop2
      // 68: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6b: ldc2_w -6842310069934324368
      // 6e: lload 4
      // 70: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: return
      // 76: ldc2_w -6839699819349421496
      // 79: lload 4
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast java/lang/MatchException
      // 80: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 83: athrow
      // 84: ldc2_w -6828069543814829608
      // 87: lload 4
      // 89: pop2
      // 8a: pop2
      // 8b: getstatic org/rusherhack/client/impl/Module_B1E7B6.Ŗ Lorg/rusherhack/client/impl/Module_B1E7B6;
      // 8e: ldc2_w -6840590592587660474
      // 91: lload 4
      // 93: pop2
      // 94: pop2
      // 95: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 98: aload 6
      // 9a: ifnonnull b2
      // 9d: ifeq f2
      // a0: goto b1
      // a3: ldc2_w -6839699819349421496
      // a6: lload 4
      // a8: pop2
      // a9: pop2
      // aa: checkcast java/lang/MatchException
      // ad: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b0: athrow
      // b1: iload 2
      // b2: ifne f2
      // b5: aload 0
      // b6: ldc2_w -6828069543814829608
      // b9: lload 4
      // bb: pop2
      // bc: pop2
      // bd: getstatic org/rusherhack/client/impl/Module_B1E7B6.Ŗ Lorg/rusherhack/client/impl/Module_B1E7B6;
      // c0: ldc2_w -6836212118097251009
      // c3: lload 4
      // c5: pop2
      // c6: pop2
      // c7: getfield org/rusherhack/client/impl/Module_B1E7B6.Υ Lorg/rusherhack/core/setting/NumberSetting;
      // ca: ldc2_w -6840155822974361887
      // cd: lload 4
      // cf: pop2
      // d0: pop2
      // d1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // d4: checkcast java/lang/Float
      // d7: ldc2_w -6842310069934324368
      // da: lload 4
      // dc: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: goto f2
      // e4: ldc2_w -6839699819349421496
      // e7: lload 4
      // e9: pop2
      // ea: pop2
      // eb: checkcast java/lang/MatchException
      // ee: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // f1: athrow
      // f2: return
   }

   public static void isNoGravity(class_1297 param0, CallbackInfoReturnable<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 10772402985568
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3789499328824600895
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w -3796535156881346387
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 20: ldc2_w -3771919151402086025
      // 23: lload 2
      // 24: pop2
      // 25: pop2
      // 26: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 29: aload 4
      // 2b: ifnonnull 42
      // 2e: ifnull cc
      // 31: goto 41
      // 34: ldc2_w -3777714799239579442
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: checkcast java/lang/MatchException
      // 3d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 40: athrow
      // 41: aload 1
      // 42: ldc2_w -3796535156881346387
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4b: ldc2_w -3771919151402086025
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 54: ldc2_w -3778494176558467446
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: invokevirtual net/minecraft/class_1297.method_49694 ()Lnet/minecraft/class_1297;
      // 5d: ldc2_w -3775704329711521702
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 66: aload 4
      // 68: ifnonnull a0
      // 6b: ifeq cc
      // 6e: goto 7e
      // 71: ldc2_w -3777714799239579442
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: checkcast java/lang/MatchException
      // 7a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7d: athrow
      // 7e: ldc2_w -3779094712352401661
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: getstatic org/rusherhack/client/impl/Module_7C0FA7.ȝ Lorg/rusherhack/client/impl/Module_7C0FA7;
      // 87: ldc2_w -3776538500264465984
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 90: goto a0
      // 93: ldc2_w -3777714799239579442
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: checkcast java/lang/MatchException
      // 9c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9f: athrow
      // a0: ifeq cc
      // a3: aload 0
      // a4: bipush 3
      // a5: bipush 5
      // a6: iand
      // a7: dup
      // a8: dup
      // a9: pop2
      // aa: ldc2_w -3774293551848471433
      // ad: lload 2
      // ae: pop2
      // af: pop2
      // b0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // b3: ldc2_w -3779252253664874506
      // b6: lload 2
      // b7: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: goto cc
      // bf: ldc2_w -3777714799239579442
      // c2: lload 2
      // c3: pop2
      // c4: pop2
      // c5: checkcast java/lang/MatchException
      // c8: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // cb: athrow
      // cc: return
   }

   public static void onStopDestroyBlock(CallbackInfo var0) {
      long var1 = a ^ 68201208700680L;

      try {
         long var10000 = 5682289818790987678L;
         long var4 = 5687621654314914325L;
         if (Module_8756DD.ҍ.ļ()) {
            c<"Á">(var0, 5621278706585869959L, var1);
         }
      } catch (MatchException var3) {
         long var10001 = 5691120206072987046L;
         throw a(var3);
      }
   }

   public static void onRender3D(class_4587 var0, float var1, int var2) {
      long var3 = a ^ 94235920453867L;
      long var10001 = 4710489706279315165L;
      Stage var6 = Stage.getStage(var2);
      long var9 = 4690471109976179791L;
      class_3695 var10 = class_10209.method_64146();
      long var10002 = 4700606184222305746L;
      String var13 = var6.name();
      byte var18 = 108;
      long var10003 = 4231711041694643874L ^ var3;
      String var14 = "rusherhack_render3d_" + var13;
      var10002 = 4694054547889726671L;
      var10.method_15396(var14);
      var10002 = 4749180407945631700L;
      var0.method_22903();
      var10003 = 4709233030103747160L;
      EventRender3D var7 = new EventRender3D(RusherHackAPI.getRenderer3D(), var0, var1);
      var10001 = 4751474545821365871L;
      long var10004 = 4694164561553442323L;
      C_D4316F.Վ.post(var7, (Event)var6);
      var10001 = 4749862406464207003L;
      var0.method_22909();
      var9 = 4690471109976179791L;
      class_3695 var12 = class_10209.method_64146();
      var10001 = 4709437617707176494L;
      var12.method_15407();
   }

   public static boolean shouldUseStrongGlint() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 95923703744826
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -7479739550972164709
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 2
      // 12: ldc2_w -7424129913868010354
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_0FEF57.Ĝ Lorg/rusherhack/client/impl/Module_0FEF57;
      // 1b: aload 2
      // 1c: ifnonnull 3b
      // 1f: ifnull b4
      // 22: goto 32
      // 25: ldc2_w -7437551203315094636
      // 28: lload 0
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast java/lang/MatchException
      // 2e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 31: athrow
      // 32: ldc2_w -7424129913868010354
      // 35: lload 0
      // 36: pop2
      // 37: pop2
      // 38: getstatic org/rusherhack/client/impl/Module_0FEF57.Ĝ Lorg/rusherhack/client/impl/Module_0FEF57;
      // 3b: ldc2_w -7436194157721339238
      // 3e: lload 0
      // 3f: pop2
      // 40: pop2
      // 41: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 44: aload 2
      // 45: ifnonnull b8
      // 48: ifeq b4
      // 4b: goto 5b
      // 4e: ldc2_w -7437551203315094636
      // 51: lload 0
      // 52: pop2
      // 53: pop2
      // 54: checkcast java/lang/MatchException
      // 57: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5a: athrow
      // 5b: ldc2_w -7439467521093655233
      // 5e: lload 0
      // 5f: pop2
      // 60: pop2
      // 61: getstatic org/rusherhack/client/impl/Module_0FEF57.ȧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 64: ldc2_w -7435758184963561667
      // 67: lload 0
      // 68: pop2
      // 69: pop2
      // 6a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6d: checkcast java/lang/Boolean
      // 70: ldc2_w -7432687776083092553
      // 73: lload 0
      // 74: pop2
      // 75: pop2
      // 76: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 79: aload 2
      // 7a: ifnonnull b8
      // 7d: goto 8d
      // 80: ldc2_w -7437551203315094636
      // 83: lload 0
      // 84: pop2
      // 85: pop2
      // 86: checkcast java/lang/MatchException
      // 89: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8c: athrow
      // 8d: ifeq b4
      // 90: goto a0
      // 93: ldc2_w -7437551203315094636
      // 96: lload 0
      // 97: pop2
      // 98: pop2
      // 99: checkcast java/lang/MatchException
      // 9c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9f: athrow
      // a0: bipush 3
      // a1: bipush 1
      // a2: ishr
      // a3: dup
      // a4: dup
      // a5: pop2
      // a6: ireturn
      // a7: ldc2_w -7437551203315094636
      // aa: lload 0
      // ab: pop2
      // ac: pop2
      // ad: checkcast java/lang/MatchException
      // b0: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b3: athrow
      // b4: bipush 0
      // b5: bipush 1
      // b6: dup
      // b7: pop2
      // b8: ireturn
   }

   public static void onInputTick(class_744 param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 74520037469005
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -5024411370804189204
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 014: iload 1
      // 015: ldc2_w -4973923295190229637
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 01e: astore 0
      // 01f: astore 4
      // 021: aload 5
      // 023: ldc2_w -5016247570518621824
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02c: ldc2_w -5005124751636307878
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 035: ldc2_w -4993705553011862521
      // 038: lload 2
      // 039: pop2
      // 03a: pop2
      // 03b: getfield net/minecraft/class_746.field_3913 Lnet/minecraft/class_744;
      // 03e: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 041: ifne 052
      // 044: return
      // 045: ldc2_w -4990104465436915229
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: checkcast java/lang/MatchException
      // 04e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 051: athrow
      // 052: new org/rusherhack/client/api/utils/objects/PlayerInput$Builder
      // 055: dup
      // 056: aload 5
      // 058: ldc2_w -5007042812043251091
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: getfield net/minecraft/class_744.field_54155 Lnet/minecraft/class_10185;
      // 061: invokespecial org/rusherhack/client/api/utils/objects/PlayerInput$Builder.<init> (Lnet/minecraft/class_10185;)V
      // 064: astore 7
      // 066: iload 1
      // 067: ifgt 18b
      // 06a: aload 7
      // 06c: ldc2_w -5016247570518621824
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 075: ldc2_w -4991203429713924755
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 07e: ldc2_w -5003640002930045780
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: getfield net/minecraft/class_315.field_1894 Lnet/minecraft/class_304;
      // 087: ldc2_w -5020226125526467529
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 090: ldc2_w -5005558635901509529
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.forward (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 099: ldc2_w -5016247570518621824
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a2: ldc2_w -4991203429713924755
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 0ab: ldc2_w -4997422604100500286
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: getfield net/minecraft/class_315.field_1881 Lnet/minecraft/class_304;
      // 0b4: ldc2_w -5020226125526467529
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 0bd: ldc2_w -5016093548665373893
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.backwards (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 0c6: ldc2_w -5016247570518621824
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0cf: ldc2_w -4991203429713924755
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 0d8: ldc2_w -4993364515314537752
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: getfield net/minecraft/class_315.field_1913 Lnet/minecraft/class_304;
      // 0e1: ldc2_w -5020226125526467529
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 0ea: ldc2_w -5025954207480327171
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.left (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 0f3: ldc2_w -5016247570518621824
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0fc: ldc2_w -4991203429713924755
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 105: ldc2_w -5017124758861341149
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: getfield net/minecraft/class_315.field_1849 Lnet/minecraft/class_304;
      // 10e: ldc2_w -5020226125526467529
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 117: ldc2_w -4991851038140797091
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.right (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 120: ldc2_w -5016247570518621824
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 129: ldc2_w -4991203429713924755
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 132: ldc2_w -4995474908159635101
      // 135: lload 2
      // 136: pop2
      // 137: pop2
      // 138: getfield net/minecraft/class_315.field_1903 Lnet/minecraft/class_304;
      // 13b: ldc2_w -5020226125526467529
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 144: ldc2_w -5002458790972307864
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.jump (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 14d: ldc2_w -5016247570518621824
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 156: ldc2_w -4991203429713924755
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 15f: ldc2_w -5015930894773565852
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: getfield net/minecraft/class_315.field_1832 Lnet/minecraft/class_304;
      // 168: ldc2_w -5020226125526467529
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 171: ldc2_w -5016667773643427418
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.sneak (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 17a: pop
      // 17b: goto 18b
      // 17e: ldc2_w -4990104465436915229
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: checkcast java/lang/MatchException
      // 187: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 18a: athrow
      // 18b: aload 7
      // 18d: dup
      // 18e: ldc2_w -5022214970971771595
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.build ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 197: astore 6
      // 199: new org/rusherhack/client/api/events/client/input/EventInputTick
      // 19c: dup
      // 19d: aload 7
      // 19f: invokespecial org/rusherhack/client/api/events/client/input/EventInputTick.<init> (Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;)V
      // 1a2: astore 7
      // 1a4: ldc2_w -5019623939564712503
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 1ad: aload 7
      // 1af: aload 0
      // 1b0: ldc2_w -5007136646318899787
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: checkcast org/rusherhack/core/event/stage/Stage
      // 1b9: checkcast org/rusherhack/core/event/type/Event
      // 1bc: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 1bf: ldc2_w -5022214970971771595
      // 1c2: lload 2
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.build ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 1c8: astore 0
      // 1c9: aload 6
      // 1cb: aload 0
      // 1cc: ldc2_w -4998608632718505353
      // 1cf: lload 2
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.equals (Ljava/lang/Object;)Z
      // 1d5: aload 4
      // 1d7: ifnonnull 1f9
      // 1da: ifeq 1ee
      // 1dd: goto 1ed
      // 1e0: ldc2_w -4990104465436915229
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: checkcast java/lang/MatchException
      // 1e9: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ec: athrow
      // 1ed: return
      // 1ee: aload 6
      // 1f0: ldc2_w -4972149713461838806
      // 1f3: lload 2
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.forward ()Z
      // 1f9: aload 0
      // 1fa: ldc2_w -4972149713461838806
      // 1fd: lload 2
      // 1fe: pop2
      // 1ff: pop2
      // 200: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.forward ()Z
      // 203: aload 4
      // 205: ifnonnull 233
      // 208: if_icmpeq 231
      // 20b: goto 21b
      // 20e: ldc2_w -4990104465436915229
      // 211: lload 2
      // 212: pop2
      // 213: pop2
      // 214: checkcast java/lang/MatchException
      // 217: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 21a: athrow
      // 21b: bipush 4
      // 21c: bipush 5
      // 21d: ixor
      // 21e: dup
      // 21f: dup
      // 220: pop2
      // 221: goto 235
      // 224: ldc2_w -4990104465436915229
      // 227: lload 2
      // 228: pop2
      // 229: pop2
      // 22a: checkcast java/lang/MatchException
      // 22d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 230: athrow
      // 231: bipush 0
      // 232: bipush 1
      // 233: dup
      // 234: pop2
      // 235: istore 7
      // 237: aload 6
      // 239: ldc2_w -5019088793854901093
      // 23c: lload 2
      // 23d: pop2
      // 23e: pop2
      // 23f: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.backwards ()Z
      // 242: aload 0
      // 243: ldc2_w -5019088793854901093
      // 246: lload 2
      // 247: pop2
      // 248: pop2
      // 249: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.backwards ()Z
      // 24c: aload 4
      // 24e: ifnonnull 27c
      // 251: if_icmpeq 27a
      // 254: goto 264
      // 257: ldc2_w -4990104465436915229
      // 25a: lload 2
      // 25b: pop2
      // 25c: pop2
      // 25d: checkcast java/lang/MatchException
      // 260: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 263: athrow
      // 264: bipush 5
      // 265: bipush 2
      // 266: ishr
      // 267: dup
      // 268: dup
      // 269: pop2
      // 26a: goto 27e
      // 26d: ldc2_w -4990104465436915229
      // 270: lload 2
      // 271: pop2
      // 272: pop2
      // 273: checkcast java/lang/MatchException
      // 276: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 279: athrow
      // 27a: bipush 0
      // 27b: bipush 1
      // 27c: dup
      // 27d: pop2
      // 27e: istore 8
      // 280: aload 6
      // 282: ldc2_w -5020974435931627535
      // 285: lload 2
      // 286: pop2
      // 287: pop2
      // 288: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.left ()Z
      // 28b: aload 0
      // 28c: ldc2_w -5020974435931627535
      // 28f: lload 2
      // 290: pop2
      // 291: pop2
      // 292: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.left ()Z
      // 295: aload 4
      // 297: ifnonnull 2c5
      // 29a: if_icmpeq 2c3
      // 29d: goto 2ad
      // 2a0: ldc2_w -4990104465436915229
      // 2a3: lload 2
      // 2a4: pop2
      // 2a5: pop2
      // 2a6: checkcast java/lang/MatchException
      // 2a9: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2ac: athrow
      // 2ad: bipush 5
      // 2ae: bipush 2
      // 2af: ishr
      // 2b0: dup
      // 2b1: dup
      // 2b2: pop2
      // 2b3: goto 2c7
      // 2b6: ldc2_w -4990104465436915229
      // 2b9: lload 2
      // 2ba: pop2
      // 2bb: pop2
      // 2bc: checkcast java/lang/MatchException
      // 2bf: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2c2: athrow
      // 2c3: bipush 0
      // 2c4: bipush 1
      // 2c5: dup
      // 2c6: pop2
      // 2c7: istore 9
      // 2c9: aload 6
      // 2cb: ldc2_w -5018251297273302015
      // 2ce: lload 2
      // 2cf: pop2
      // 2d0: pop2
      // 2d1: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.right ()Z
      // 2d4: aload 0
      // 2d5: ldc2_w -5018251297273302015
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.right ()Z
      // 2de: aload 4
      // 2e0: ifnonnull 30e
      // 2e3: if_icmpeq 30c
      // 2e6: goto 2f6
      // 2e9: ldc2_w -4990104465436915229
      // 2ec: lload 2
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: checkcast java/lang/MatchException
      // 2f2: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2f5: athrow
      // 2f6: bipush 3
      // 2f7: bipush 1
      // 2f8: ishr
      // 2f9: dup
      // 2fa: dup
      // 2fb: pop2
      // 2fc: goto 310
      // 2ff: ldc2_w -4990104465436915229
      // 302: lload 2
      // 303: pop2
      // 304: pop2
      // 305: checkcast java/lang/MatchException
      // 308: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 30b: athrow
      // 30c: bipush 0
      // 30d: bipush 1
      // 30e: dup
      // 30f: pop2
      // 310: istore 10
      // 312: aload 6
      // 314: ldc2_w -4973829255796358683
      // 317: lload 2
      // 318: pop2
      // 319: pop2
      // 31a: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 31d: aload 0
      // 31e: ldc2_w -4973829255796358683
      // 321: lload 2
      // 322: pop2
      // 323: pop2
      // 324: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 327: aload 4
      // 329: ifnonnull 357
      // 32c: if_icmpeq 355
      // 32f: goto 33f
      // 332: ldc2_w -4990104465436915229
      // 335: lload 2
      // 336: pop2
      // 337: pop2
      // 338: checkcast java/lang/MatchException
      // 33b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 33e: athrow
      // 33f: bipush 4
      // 340: bipush 5
      // 341: ixor
      // 342: dup
      // 343: dup
      // 344: pop2
      // 345: goto 359
      // 348: ldc2_w -4990104465436915229
      // 34b: lload 2
      // 34c: pop2
      // 34d: pop2
      // 34e: checkcast java/lang/MatchException
      // 351: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 354: athrow
      // 355: bipush 0
      // 356: bipush 1
      // 357: dup
      // 358: pop2
      // 359: istore 11
      // 35b: aload 6
      // 35d: ldc2_w -5024983131126508091
      // 360: lload 2
      // 361: pop2
      // 362: pop2
      // 363: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 366: aload 0
      // 367: ldc2_w -5024983131126508091
      // 36a: lload 2
      // 36b: pop2
      // 36c: pop2
      // 36d: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 370: aload 4
      // 372: ifnonnull 3a0
      // 375: if_icmpeq 39e
      // 378: goto 388
      // 37b: ldc2_w -4990104465436915229
      // 37e: lload 2
      // 37f: pop2
      // 380: pop2
      // 381: checkcast java/lang/MatchException
      // 384: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 387: athrow
      // 388: bipush 2
      // 389: bipush 3
      // 38a: ixor
      // 38b: dup
      // 38c: dup
      // 38d: pop2
      // 38e: goto 3a2
      // 391: ldc2_w -4990104465436915229
      // 394: lload 2
      // 395: pop2
      // 396: pop2
      // 397: checkcast java/lang/MatchException
      // 39a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 39d: athrow
      // 39e: bipush 0
      // 39f: bipush 1
      // 3a0: dup
      // 3a1: pop2
      // 3a2: istore 6
      // 3a4: iload 1
      // 3a5: aload 4
      // 3a7: ifnonnull 3bf
      // 3aa: ifgt 5b6
      // 3ad: goto 3bd
      // 3b0: ldc2_w -4990104465436915229
      // 3b3: lload 2
      // 3b4: pop2
      // 3b5: pop2
      // 3b6: checkcast java/lang/MatchException
      // 3b9: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3bc: athrow
      // 3bd: iload 7
      // 3bf: aload 4
      // 3c1: ifnonnull 417
      // 3c4: ifeq 415
      // 3c7: goto 3d7
      // 3ca: ldc2_w -4990104465436915229
      // 3cd: lload 2
      // 3ce: pop2
      // 3cf: pop2
      // 3d0: checkcast java/lang/MatchException
      // 3d3: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3d6: athrow
      // 3d7: ldc2_w -5016247570518621824
      // 3da: lload 2
      // 3db: pop2
      // 3dc: pop2
      // 3dd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3e0: ldc2_w -4991203429713924755
      // 3e3: lload 2
      // 3e4: pop2
      // 3e5: pop2
      // 3e6: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 3e9: ldc2_w -5003640002930045780
      // 3ec: lload 2
      // 3ed: pop2
      // 3ee: pop2
      // 3ef: getfield net/minecraft/class_315.field_1894 Lnet/minecraft/class_304;
      // 3f2: aload 0
      // 3f3: ldc2_w -4972149713461838806
      // 3f6: lload 2
      // 3f7: pop2
      // 3f8: pop2
      // 3f9: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.forward ()Z
      // 3fc: ldc2_w -5020444041161123857
      // 3ff: lload 2
      // 400: pop2
      // 401: pop2
      // 402: invokevirtual net/minecraft/class_304.method_23481 (Z)V
      // 405: goto 415
      // 408: ldc2_w -4990104465436915229
      // 40b: lload 2
      // 40c: pop2
      // 40d: pop2
      // 40e: checkcast java/lang/MatchException
      // 411: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 414: athrow
      // 415: iload 8
      // 417: aload 4
      // 419: ifnonnull 46f
      // 41c: ifeq 46d
      // 41f: goto 42f
      // 422: ldc2_w -4990104465436915229
      // 425: lload 2
      // 426: pop2
      // 427: pop2
      // 428: checkcast java/lang/MatchException
      // 42b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 42e: athrow
      // 42f: ldc2_w -5016247570518621824
      // 432: lload 2
      // 433: pop2
      // 434: pop2
      // 435: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 438: ldc2_w -4991203429713924755
      // 43b: lload 2
      // 43c: pop2
      // 43d: pop2
      // 43e: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 441: ldc2_w -4997422604100500286
      // 444: lload 2
      // 445: pop2
      // 446: pop2
      // 447: getfield net/minecraft/class_315.field_1881 Lnet/minecraft/class_304;
      // 44a: aload 0
      // 44b: ldc2_w -5019088793854901093
      // 44e: lload 2
      // 44f: pop2
      // 450: pop2
      // 451: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.backwards ()Z
      // 454: ldc2_w -5020444041161123857
      // 457: lload 2
      // 458: pop2
      // 459: pop2
      // 45a: invokevirtual net/minecraft/class_304.method_23481 (Z)V
      // 45d: goto 46d
      // 460: ldc2_w -4990104465436915229
      // 463: lload 2
      // 464: pop2
      // 465: pop2
      // 466: checkcast java/lang/MatchException
      // 469: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 46c: athrow
      // 46d: iload 9
      // 46f: aload 4
      // 471: ifnonnull 4c7
      // 474: ifeq 4c5
      // 477: goto 487
      // 47a: ldc2_w -4990104465436915229
      // 47d: lload 2
      // 47e: pop2
      // 47f: pop2
      // 480: checkcast java/lang/MatchException
      // 483: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 486: athrow
      // 487: ldc2_w -5016247570518621824
      // 48a: lload 2
      // 48b: pop2
      // 48c: pop2
      // 48d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 490: ldc2_w -4991203429713924755
      // 493: lload 2
      // 494: pop2
      // 495: pop2
      // 496: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 499: ldc2_w -4993364515314537752
      // 49c: lload 2
      // 49d: pop2
      // 49e: pop2
      // 49f: getfield net/minecraft/class_315.field_1913 Lnet/minecraft/class_304;
      // 4a2: aload 0
      // 4a3: ldc2_w -5020974435931627535
      // 4a6: lload 2
      // 4a7: pop2
      // 4a8: pop2
      // 4a9: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.left ()Z
      // 4ac: ldc2_w -5020444041161123857
      // 4af: lload 2
      // 4b0: pop2
      // 4b1: pop2
      // 4b2: invokevirtual net/minecraft/class_304.method_23481 (Z)V
      // 4b5: goto 4c5
      // 4b8: ldc2_w -4990104465436915229
      // 4bb: lload 2
      // 4bc: pop2
      // 4bd: pop2
      // 4be: checkcast java/lang/MatchException
      // 4c1: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4c4: athrow
      // 4c5: iload 10
      // 4c7: aload 4
      // 4c9: ifnonnull 51f
      // 4cc: ifeq 51d
      // 4cf: goto 4df
      // 4d2: ldc2_w -4990104465436915229
      // 4d5: lload 2
      // 4d6: pop2
      // 4d7: pop2
      // 4d8: checkcast java/lang/MatchException
      // 4db: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4de: athrow
      // 4df: ldc2_w -5016247570518621824
      // 4e2: lload 2
      // 4e3: pop2
      // 4e4: pop2
      // 4e5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4e8: ldc2_w -4991203429713924755
      // 4eb: lload 2
      // 4ec: pop2
      // 4ed: pop2
      // 4ee: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 4f1: ldc2_w -5017124758861341149
      // 4f4: lload 2
      // 4f5: pop2
      // 4f6: pop2
      // 4f7: getfield net/minecraft/class_315.field_1849 Lnet/minecraft/class_304;
      // 4fa: aload 0
      // 4fb: ldc2_w -5018251297273302015
      // 4fe: lload 2
      // 4ff: pop2
      // 500: pop2
      // 501: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.right ()Z
      // 504: ldc2_w -5020444041161123857
      // 507: lload 2
      // 508: pop2
      // 509: pop2
      // 50a: invokevirtual net/minecraft/class_304.method_23481 (Z)V
      // 50d: goto 51d
      // 510: ldc2_w -4990104465436915229
      // 513: lload 2
      // 514: pop2
      // 515: pop2
      // 516: checkcast java/lang/MatchException
      // 519: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 51c: athrow
      // 51d: iload 11
      // 51f: aload 4
      // 521: ifnonnull 577
      // 524: ifeq 575
      // 527: goto 537
      // 52a: ldc2_w -4990104465436915229
      // 52d: lload 2
      // 52e: pop2
      // 52f: pop2
      // 530: checkcast java/lang/MatchException
      // 533: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 536: athrow
      // 537: ldc2_w -5016247570518621824
      // 53a: lload 2
      // 53b: pop2
      // 53c: pop2
      // 53d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 540: ldc2_w -4991203429713924755
      // 543: lload 2
      // 544: pop2
      // 545: pop2
      // 546: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 549: ldc2_w -4995474908159635101
      // 54c: lload 2
      // 54d: pop2
      // 54e: pop2
      // 54f: getfield net/minecraft/class_315.field_1903 Lnet/minecraft/class_304;
      // 552: aload 0
      // 553: ldc2_w -4973829255796358683
      // 556: lload 2
      // 557: pop2
      // 558: pop2
      // 559: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 55c: ldc2_w -5020444041161123857
      // 55f: lload 2
      // 560: pop2
      // 561: pop2
      // 562: invokevirtual net/minecraft/class_304.method_23481 (Z)V
      // 565: goto 575
      // 568: ldc2_w -4990104465436915229
      // 56b: lload 2
      // 56c: pop2
      // 56d: pop2
      // 56e: checkcast java/lang/MatchException
      // 571: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 574: athrow
      // 575: iload 6
      // 577: ifeq 634
      // 57a: ldc2_w -5016247570518621824
      // 57d: lload 2
      // 57e: pop2
      // 57f: pop2
      // 580: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 583: ldc2_w -4991203429713924755
      // 586: lload 2
      // 587: pop2
      // 588: pop2
      // 589: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 58c: ldc2_w -5015930894773565852
      // 58f: lload 2
      // 590: pop2
      // 591: pop2
      // 592: getfield net/minecraft/class_315.field_1832 Lnet/minecraft/class_304;
      // 595: aload 0
      // 596: ldc2_w -5024983131126508091
      // 599: lload 2
      // 59a: pop2
      // 59b: pop2
      // 59c: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 59f: ldc2_w -5020444041161123857
      // 5a2: lload 2
      // 5a3: pop2
      // 5a4: pop2
      // 5a5: invokevirtual net/minecraft/class_304.method_23481 (Z)V
      // 5a8: return
      // 5a9: ldc2_w -4990104465436915229
      // 5ac: lload 2
      // 5ad: pop2
      // 5ae: pop2
      // 5af: checkcast java/lang/MatchException
      // 5b2: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5b5: athrow
      // 5b6: aload 5
      // 5b8: dup
      // 5b9: new net/minecraft/class_10185
      // 5bc: dup
      // 5bd: aload 0
      // 5be: ldc2_w -4972149713461838806
      // 5c1: lload 2
      // 5c2: pop2
      // 5c3: pop2
      // 5c4: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.forward ()Z
      // 5c7: aload 0
      // 5c8: ldc2_w -5019088793854901093
      // 5cb: lload 2
      // 5cc: pop2
      // 5cd: pop2
      // 5ce: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.backwards ()Z
      // 5d1: aload 0
      // 5d2: ldc2_w -5020974435931627535
      // 5d5: lload 2
      // 5d6: pop2
      // 5d7: pop2
      // 5d8: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.left ()Z
      // 5db: aload 0
      // 5dc: ldc2_w -5018251297273302015
      // 5df: lload 2
      // 5e0: pop2
      // 5e1: pop2
      // 5e2: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.right ()Z
      // 5e5: aload 0
      // 5e6: ldc2_w -4973829255796358683
      // 5e9: lload 2
      // 5ea: pop2
      // 5eb: pop2
      // 5ec: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 5ef: aload 0
      // 5f0: ldc2_w -5024983131126508091
      // 5f3: lload 2
      // 5f4: pop2
      // 5f5: pop2
      // 5f6: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 5f9: aload 5
      // 5fb: ldc2_w -5007042812043251091
      // 5fe: lload 2
      // 5ff: pop2
      // 600: pop2
      // 601: getfield net/minecraft/class_744.field_54155 Lnet/minecraft/class_10185;
      // 604: ldc2_w -5016597171479200557
      // 607: lload 2
      // 608: pop2
      // 609: pop2
      // 60a: invokevirtual net/minecraft/class_10185.comp_3165 ()Z
      // 60d: invokespecial net/minecraft/class_10185.<init> (ZZZZZZZ)V
      // 610: ldc2_w -5007042812043251091
      // 613: lload 2
      // 614: pop2
      // 615: pop2
      // 616: putfield net/minecraft/class_744.field_54155 Lnet/minecraft/class_10185;
      // 619: checkcast org/rusherhack/client/api/accessors/client/IMixinClientInput
      // 61c: aload 0
      // 61d: ldc2_w -5007492055617462531
      // 620: lload 2
      // 621: pop2
      // 622: pop2
      // 623: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.horizontalVector ()Lnet/minecraft/class_241;
      // 626: ldc2_w -4998267690112467216
      // 629: lload 2
      // 62a: pop2
      // 62b: pop2
      // 62c: checkcast net/minecraft/class_241
      // 62f: invokeinterface org/rusherhack/client/api/accessors/client/IMixinClientInput.setMoveVector (Lnet/minecraft/class_241;)V 2
      // 634: return
   }

   public static boolean stopFireworkBoost() {
      long var0 = a ^ 31322243163305L;
      C_B475E8 var2 = new C_B475E8();
      long var10000 = 8481097393604067885L;
      long var10002 = 8481670330272528546L;
      C_D4316F.Վ.post(var2);
      long var10001 = 8457875568433813265L;
      return var2.isCancelled();
   }

   public static boolean shouldUseCustomSky() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 73145151062121
      // 006: lxor
      // 007: lstore 0
      // 008: ldc2_w 1252481433963580616
      // 00b: lload 0
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 2
      // 012: ldc2_w 1253487914299449479
      // 015: lload 0
      // 016: pop2
      // 017: pop2
      // 018: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 01b: aload 2
      // 01c: ifnonnull 03b
      // 01f: ifnull 0a9
      // 022: goto 032
      // 025: ldc2_w 1268773941903188679
      // 028: lload 0
      // 029: pop2
      // 02a: pop2
      // 02b: checkcast java/lang/MatchException
      // 02e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 031: athrow
      // 032: ldc2_w 1253487914299449479
      // 035: lload 0
      // 036: pop2
      // 037: pop2
      // 038: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 03b: ldc2_w 1269524113464603593
      // 03e: lload 0
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 044: aload 2
      // 045: ifnonnull 0bd
      // 048: ifeq 0a9
      // 04b: goto 05b
      // 04e: ldc2_w 1268773941903188679
      // 051: lload 0
      // 052: pop2
      // 053: pop2
      // 054: checkcast java/lang/MatchException
      // 057: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05a: athrow
      // 05b: ldc2_w 1253487914299449479
      // 05e: lload 0
      // 05f: pop2
      // 060: pop2
      // 061: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 064: ldc2_w 1275810545278731288
      // 067: lload 0
      // 068: pop2
      // 069: pop2
      // 06a: getfield org/rusherhack/client/impl/Module_15DF97.Щ Lorg/rusherhack/core/setting/BooleanSetting;
      // 06d: ldc2_w 1269439947954040430
      // 070: lload 0
      // 071: pop2
      // 072: pop2
      // 073: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 076: checkcast java/lang/Boolean
      // 079: ldc2_w 1264064961326043876
      // 07c: lload 0
      // 07d: pop2
      // 07e: pop2
      // 07f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 082: aload 2
      // 083: ifnonnull 0bd
      // 086: goto 096
      // 089: ldc2_w 1268773941903188679
      // 08c: lload 0
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast java/lang/MatchException
      // 092: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 095: athrow
      // 096: ifne 0be
      // 099: goto 0a9
      // 09c: ldc2_w 1268773941903188679
      // 09f: lload 0
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast java/lang/MatchException
      // 0a5: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a8: athrow
      // 0a9: bipush 0
      // 0aa: bipush 1
      // 0ab: dup
      // 0ac: pop2
      // 0ad: goto 0bd
      // 0b0: ldc2_w 1268773941903188679
      // 0b3: lload 0
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast java/lang/MatchException
      // 0b9: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bc: athrow
      // 0bd: ireturn
      // 0be: ldc2_w 1278739256368557020
      // 0c1: lload 0
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokestatic org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 0c7: dup
      // 0c8: astore 3
      // 0c9: ifnonnull 0e0
      // 0cc: bipush 3
      // 0cd: bipush 4
      // 0ce: iand
      // 0cf: bipush 1
      // 0d0: dup
      // 0d1: pop2
      // 0d2: ireturn
      // 0d3: ldc2_w 1268773941903188679
      // 0d6: lload 0
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast java/lang/MatchException
      // 0dc: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0df: athrow
      // 0e0: ldc2_w 1257575753465369625
      // 0e3: lload 0
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: getstatic org/rusherhack/mixin/Mixin_7D923F.ֆ [I
      // 0e9: aload 3
      // 0ea: ldc2_w 1286277740986001409
      // 0ed: lload 0
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual java/lang/Enum.ordinal ()I
      // 0f3: iaload
      // 0f4: aload 2
      // 0f5: ifnonnull 1c3
      // 0f8: tableswitch 41 1 3 64 121 164
      // 114: ldc2_w 1268773941903188679
      // 117: lload 0
      // 118: pop2
      // 119: pop2
      // 11a: checkcast java/lang/MatchException
      // 11d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 120: athrow
      // 121: new java/lang/MatchException
      // 124: dup
      // 125: aconst_null
      // 126: dup
      // 127: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 12a: athrow
      // 12b: ldc2_w 1268773941903188679
      // 12e: lload 0
      // 12f: pop2
      // 130: pop2
      // 131: checkcast java/lang/MatchException
      // 134: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 137: athrow
      // 138: ldc2_w 1253487914299449479
      // 13b: lload 0
      // 13c: pop2
      // 13d: pop2
      // 13e: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 141: bipush 0
      // 142: ifne 199
      // 145: ldc2_w 1255038657166351127
      // 148: lload 0
      // 149: pop2
      // 14a: pop2
      // 14b: getfield org/rusherhack/client/impl/Module_15DF97.ӄ Lorg/rusherhack/core/setting/BooleanSetting;
      // 14e: ldc2_w 1269439947954040430
      // 151: lload 0
      // 152: pop2
      // 153: pop2
      // 154: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 157: checkcast java/lang/Boolean
      // 15a: ldc2_w 1264064961326043876
      // 15d: lload 0
      // 15e: pop2
      // 15f: pop2
      // 160: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 163: ireturn
      // 164: ldc2_w 1268773941903188679
      // 167: lload 0
      // 168: pop2
      // 169: pop2
      // 16a: checkcast java/lang/MatchException
      // 16d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 170: athrow
      // 171: ldc2_w 1253487914299449479
      // 174: lload 0
      // 175: pop2
      // 176: pop2
      // 177: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 17a: ldc2_w 1264845775072068904
      // 17d: lload 0
      // 17e: pop2
      // 17f: pop2
      // 180: getfield org/rusherhack/client/impl/Module_15DF97.Э Lorg/rusherhack/core/setting/BooleanSetting;
      // 183: ldc2_w 1269439947954040430
      // 186: lload 0
      // 187: pop2
      // 188: pop2
      // 189: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 18c: checkcast java/lang/Boolean
      // 18f: ldc2_w 1264064961326043876
      // 192: lload 0
      // 193: pop2
      // 194: pop2
      // 195: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 198: ireturn
      // 199: goto 141
      // 19c: ldc2_w 1253487914299449479
      // 19f: lload 0
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 1a5: ldc2_w 1276429204924677395
      // 1a8: lload 0
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: getfield org/rusherhack/client/impl/Module_15DF97.Ơ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1ae: ldc2_w 1269439947954040430
      // 1b1: lload 0
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1b7: checkcast java/lang/Boolean
      // 1ba: ldc2_w 1264064961326043876
      // 1bd: lload 0
      // 1be: pop2
      // 1bf: pop2
      // 1c0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1c3: ireturn
   }

   public static void shouldShowEntityNametag(class_1297 var0, CallbackInfoReturnable<Boolean> var1) {
      long var2 = a ^ 96072988674283L;
      EventRenderEntity$Nametag$Check var6 = new EventRenderEntity$Nametag$Check(var0, c<"Á">(var1, -2805641459893275843L, var2));

      try {
         long var10000 = -2742513805489426833L;
         long var10002 = -2740799749364083488L;
         C_D4316F.Վ.post(var6);
         long var7 = -2738521423907657312L;
         if (var6.shouldShowName() != c<"Á">(var1, -2805641459893275843L, var2)) {
            var10002 = -2738521423907657312L;
            boolean var8 = var6.shouldShowName();
            var10002 = -2804516962877942020L;
            c<"Á">(var1, var8, -2808494964782531203L, var2);
         }
      } catch (MatchException var5) {
         long var10001 = -2803065483169191355L;
         throw a(var5);
      }
   }

   public static <Value> void getEnvironmentAttribute(class_12197<Value> param0, CallbackInfoReturnable<Value> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 2343186028062
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5122551683277232831
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 5121164771884414704
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 20: ifnonnull 31
      // 23: return
      // 24: ldc2_w 5182754260866249904
      // 27: lload 2
      // 28: pop2
      // 29: pop2
      // 2a: checkcast java/lang/MatchException
      // 2d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 30: athrow
      // 31: aload 1
      // 32: ldc2_w 5119871745967290416
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: getstatic net/minecraft/class_12206.field_63746 Lnet/minecraft/class_12197;
      // 3b: aload 4
      // 3d: ifnonnull 78
      // 40: if_acmpne 6e
      // 43: goto 53
      // 46: ldc2_w 5182754260866249904
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast java/lang/MatchException
      // 4f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 52: athrow
      // 53: aload 0
      // 54: ldc2_w 5174801907630956318
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable
      // 5d: invokestatic org/rusherhack/mixin/MixinHelper.Ɖ (Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;)V
      // 60: return
      // 61: ldc2_w 5182754260866249904
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: checkcast java/lang/MatchException
      // 6a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6d: athrow
      // 6e: aload 1
      // 6f: ldc2_w 5175253739818557428
      // 72: lload 2
      // 73: pop2
      // 74: pop2
      // 75: getstatic net/minecraft/class_12206.field_64126 Lnet/minecraft/class_12197;
      // 78: aload 4
      // 7a: ifnonnull b5
      // 7d: if_acmpne ab
      // 80: goto 90
      // 83: ldc2_w 5182754260866249904
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: checkcast java/lang/MatchException
      // 8c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8f: athrow
      // 90: aload 0
      // 91: ldc2_w 5182545575602501016
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: checkcast org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable
      // 9a: invokestatic org/rusherhack/mixin/MixinHelper.ђ (Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;)V
      // 9d: return
      // 9e: ldc2_w 5182754260866249904
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: checkcast java/lang/MatchException
      // a7: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // aa: athrow
      // ab: aload 1
      // ac: ldc2_w 5182186646110024831
      // af: lload 2
      // b0: pop2
      // b1: pop2
      // b2: getstatic net/minecraft/class_12206.field_64339 Lnet/minecraft/class_12197;
      // b5: if_acmpne d5
      // b8: aload 0
      // b9: ldc2_w 5173428695926436604
      // bc: lload 2
      // bd: pop2
      // be: pop2
      // bf: checkcast org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable
      // c2: invokestatic org/rusherhack/mixin/MixinHelper.ō (Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;)V
      // c5: goto d5
      // c8: ldc2_w 5182754260866249904
      // cb: lload 2
      // cc: pop2
      // cd: pop2
      // ce: checkcast java/lang/MatchException
      // d1: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // d4: athrow
      // d5: return
   }

   public static void onConnectToServer(class_639 var0, class_642 var1) {
      long var2 = a ^ 129642838180908L;
      long var6 = 6140518115164758696L;
      EventBus var7 = C_D4316F.Վ;
      C_830321 var10001 = new C_830321(var0, var1);
      long var10002 = 6138858940145932327L;
      var7.post(var10001);
   }

   public static double getBlockReach(double param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 24927200506226
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6952116467214761427
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: ldc2_w 6972585283455349653
      // 16: lload 2
      // 17: pop2
      // 18: pop2
      // 19: getstatic org/rusherhack/client/impl/Module_76467B.Ų Lorg/rusherhack/client/impl/Module_76467B;
      // 1c: ldc2_w 6954988674870723282
      // 1f: lload 2
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 25: aload 4
      // 27: ifnonnull 7e
      // 2a: ifeq ed
      // 2d: goto 3d
      // 30: ldc2_w 6953772230320329692
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast java/lang/MatchException
      // 39: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3c: athrow
      // 3d: ldc2_w 6960512944289969890
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: getstatic org/rusherhack/mixin/Mixin_7D923F.k [I
      // 46: ldc2_w 6972585283455349653
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: getstatic org/rusherhack/client/impl/Module_76467B.Ų Lorg/rusherhack/client/impl/Module_76467B;
      // 4f: ldc2_w 6961377177850493638
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: getfield org/rusherhack/client/impl/Module_76467B.Ȳ Lorg/rusherhack/core/setting/EnumSetting;
      // 58: ldc2_w 6955423445025611637
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 61: checkcast org/rusherhack/client/impl/Enum_A8B4FB
      // 64: ldc2_w 6945189828754921532
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: invokevirtual java/lang/Enum.ordinal ()I
      // 6d: iaload
      // 6e: goto 7e
      // 71: ldc2_w 6953772230320329692
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: checkcast java/lang/MatchException
      // 7a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7d: athrow
      // 7e: lookupswitch 26 2 1 49 2 107
      // 98: new java/lang/MatchException
      // 9b: dup
      // 9c: aconst_null
      // 9d: dup
      // 9e: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // a1: athrow
      // a2: ldc2_w 6953772230320329692
      // a5: lload 2
      // a6: pop2
      // a7: pop2
      // a8: checkcast java/lang/MatchException
      // ab: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ae: athrow
      // af: ldc2_w 6972585283455349653
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: getstatic org/rusherhack/client/impl/Module_76467B.Ų Lorg/rusherhack/client/impl/Module_76467B;
      // b8: bipush 0
      // b9: ifne b8
      // bc: ldc2_w 6972057989054184113
      // bf: lload 2
      // c0: pop2
      // c1: pop2
      // c2: getfield org/rusherhack/client/impl/Module_76467B.Ҟ Lorg/rusherhack/core/setting/NumberSetting;
      // c5: ldc2_w 6955423445025611637
      // c8: lload 2
      // c9: pop2
      // ca: pop2
      // cb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // ce: checkcast java/lang/Float
      // d1: ldc2_w 6970234425584549479
      // d4: lload 2
      // d5: pop2
      // d6: pop2
      // d7: invokevirtual java/lang/Float.floatValue ()F
      // da: f2d
      // db: dreturn
      // dc: ldc2_w 6953772230320329692
      // df: lload 2
      // e0: pop2
      // e1: pop2
      // e2: checkcast java/lang/MatchException
      // e5: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e8: athrow
      // e9: ldc2_w 128.0
      // ec: dreturn
      // ed: dload 0
      // ee: dreturn
   }

   public static boolean shouldCancelElytraSpin() {
      long var0 = a ^ 4445137330290L;
      long var10000 = -1041910591150424327L;
      return C_7A0C66.Ǵ;
   }

   public static void onRenderEffect(CallbackInfo var0, int var1) {
      long var2 = a ^ 101549163302502L;
      CallbackInfo var5 = var0;
      long var10000 = 6876622692894278343L;
      String[] var9 = Ì();
      C_EECB6D var8 = null;
      String[] var4 = var9;
      switch (var1) {
         case 0:
            var8 = new C_EECB6D();
      }

      label33: {
         try {
            var10 = var8;
            if (var4 != null) {
               break label33;
            }

            if (var8 == null) {
               return;
            }
         } catch (MatchException var7) {
            long var10001 = 6887281394647051464L;
            throw a(var7);
         }

         var10000 = 6880841631975614690L;
         long var10002 = 6880288694557610605L;
         C_D4316F.Վ.post(var8);
         var10 = var8;
      }

      try {
         long var13 = 6894774787178036702L;
         if (var10.isCancelled()) {
            c<"Á">(var5, 6876057029532422121L, var2);
         }
      } catch (MatchException var6) {
         long var12 = 6887281394647051464L;
         throw a(var6);
      }
   }

   public static void onRenderOverlay(CallbackInfo var0, int var1) {
      long var2 = a ^ 62693242790737L;
      CallbackInfo var8 = var0;
      long var10001 = 8264480724995839680L;
      Enum_9629E1 var6 = Enum_9629E1.ύ(var1);
      C_C4FD03 var7 = new C_C4FD03(var6);

      try {
         long var9 = 8235619569010017749L;
         long var10002 = 8236194498875965274L;
         C_D4316F.Վ.post(var7);
         var10001 = 8257434015022829801L;
         if (var7.isCancelled()) {
            c<"Á">(var8, 8240404453310767838L, var2);
         }
      } catch (MatchException var4) {
         var10001 = 8260706378119709183L;
         throw a(var4);
      }
   }

   public static void onKeyPress(long var0, int var2, int var3, int var4, int var5, CallbackInfo var6, int var7) {
      long var8 = a ^ 54691159463446L;
      long var10001 = -4061576819036905440L;
      Stage var1 = Stage.getStage(var7);
      EventKeyboard var13 = new EventKeyboard(var2, var3, var4, var5);

      try {
         long var14 = -4103407201743294318L;
         long var10003 = -4046376768382222098L;
         C_D4316F.Վ.post(var13, (Event)var1);
         var10001 = -4044438325124176466L;
         if (var13.isCancelled()) {
            c<"Á">(var6, -4099185463922518119L, var8);
         }
      } catch (MatchException var10) {
         var10001 = -4042855781744790344L;
         throw a(var10);
      }
   }

   public static void onViewTransform(CallbackInfo var0, int var1) {
      long var2 = a ^ 35885236372152L;
      CallbackInfo var4 = var0;
      Object var6 = null;
      Object var10000;
      switch (var1) {
         case 1:
            var10000 = var6 = new C_763167();
            break;
         case 2:
            var6 = new C_6D9C63();
         default:
            var10000 = var6;
      }

      if (var10000 != null) {
         try {
            long var7 = 6026895999873197116L;
            long var10002 = 6027451162070097587L;
            C_D4316F.Վ.post((Event)var6);
            long var8 = 6012681378265231616L;
            if (((EventCancellable)var6).isCancelled()) {
               c<"Á">(var4, 6031117695847596855L, var2);
            }
         } catch (MatchException var5) {
            long var10001 = 6001878871540113430L;
            throw a(var5);
         }
      }
   }

   public static void onAttack(class_1657 param0, class_1297 param1, CallbackInfo param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 41167564605758
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: astore 8
      // 00c: ldc2_w -7478558352964565601
      // 00f: lload 4
      // 011: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 8
      // 018: ldc2_w -7432956655794382134
      // 01b: lload 4
      // 01d: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: istore 7
      // 024: new org/rusherhack/client/api/events/player/EventInteract
      // 027: dup
      // 028: aload 1
      // 029: ldc2_w -7454499120426493511
      // 02c: lload 4
      // 02e: invokedynamic Y (JJ)Lnet/minecraft/class_1268; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: iload 7
      // 035: ldc2_w -7431176434730886587
      // 038: lload 4
      // 03a: invokedynamic Y (JJ)Lorg/rusherhack/client/api/events/player/EventInteract$Action; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: aconst_null
      // 040: invokespecial org/rusherhack/client/api/events/player/EventInteract.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_1268;ZLorg/rusherhack/client/api/events/player/EventInteract$Action;Lnet/minecraft/class_3966;)V
      // 043: astore 0
      // 044: astore 6
      // 046: ldc2_w -7483346331856080966
      // 049: lload 4
      // 04b: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 0
      // 051: iload 3
      // 052: ldc2_w -7455016859408433400
      // 055: lload 4
      // 057: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w -7426307106835390522
      // 05f: lload 4
      // 061: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: aload 0
      // 067: ldc2_w -7424377459504694650
      // 06a: lload 4
      // 06c: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: aload 6
      // 073: ifnonnull 09f
      // 076: ifeq 09e
      // 079: goto 087
      // 07c: ldc2_w -7436304061444985968
      // 07f: lload 4
      // 081: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: aload 2
      // 088: ldc2_w -7479124085591160655
      // 08b: lload 4
      // 08d: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: return
      // 093: ldc2_w -7436304061444985968
      // 096: lload 4
      // 098: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: iload 3
      // 09f: bipush -1
      // 0a0: bipush 1
      // 0a1: dup
      // 0a2: pop2
      // 0a3: aload 6
      // 0a5: ifnonnull 0d4
      // 0a8: if_icmpne 193
      // 0ab: goto 0b9
      // 0ae: ldc2_w -7436304061444985968
      // 0b1: lload 4
      // 0b3: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 0
      // 0ba: ldc2_w -7429554480815905773
      // 0bd: lload 4
      // 0bf: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: iload 7
      // 0c6: goto 0d4
      // 0c9: ldc2_w -7436304061444985968
      // 0cc: lload 4
      // 0ce: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: if_icmpeq 193
      // 0d7: ldc2_w -7488971750816979981
      // 0da: lload 4
      // 0dc: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w -7423797811847642583
      // 0e4: lload 4
      // 0e6: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w -7432838790855501934
      // 0ee: lload 4
      // 0f0: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: aload 1
      // 0f6: aload 0
      // 0f7: ldc2_w -7429554480815905773
      // 0fa: lload 4
      // 0fc: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w -7422083460907698582
      // 104: lload 4
      // 106: invokedynamic s (Ljava/lang/Object;ZJJ)Lnet/minecraft/class_2824; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w -7436118484642574868
      // 10e: lload 4
      // 110: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: aload 6
      // 117: ifnonnull 192
      // 11a: goto 128
      // 11d: ldc2_w -7436304061444985968
      // 120: lload 4
      // 122: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: ldc2_w -7488971750816979981
      // 12b: lload 4
      // 12d: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ldc2_w -7436451316383593396
      // 135: lload 4
      // 137: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w -7426040125815813779
      // 13f: lload 4
      // 141: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1934; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: ldc2_w -7423340924382785434
      // 149: lload 4
      // 14b: invokedynamic Y (JJ)Lnet/minecraft/class_1934; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: if_acmpeq 187
      // 153: goto 161
      // 156: ldc2_w -7436304061444985968
      // 159: lload 4
      // 15b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: aload 8
      // 163: dup
      // 164: aload 1
      // 165: ldc2_w -7425754205868459865
      // 168: lload 4
      // 16a: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ldc2_w -7455627252060267964
      // 172: lload 4
      // 174: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: goto 187
      // 17c: ldc2_w -7436304061444985968
      // 17f: lload 4
      // 181: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: aload 2
      // 188: ldc2_w -7479124085591160655
      // 18b: lload 4
      // 18d: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: return
      // 193: return
   }

   public static boolean onRenderChatInput(class_332 var0, int var1, class_342 var2) {
      long var3 = a ^ 90832611837730L;
      long var10001 = 1627490822056964372L;
      Stage var7 = Stage.getStage(var1);
      C_F6DCC9 var6 = new C_F6DCC9(var0, var2);
      long var9 = 1601495608432943526L;
      long var10003 = 1651698349526389210L;
      C_D4316F.Վ.post(var6, (Event)var7);
      var10001 = 1651457552062264474L;
      return var6.isCancelled();
   }

   public static void getLiquidBlockShape(class_2680 param0, class_1922 param1, class_2338 param2, class_3726 param3, CallbackInfoReturnable<class_265> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 28014011916095
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -8198822060207746146
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 013: astore 7
      // 015: aload 0
      // 016: aload 4
      // 018: astore 0
      // 019: astore 4
      // 01b: ldc2_w -8145010897426091973
      // 01e: lload 5
      // 020: pop2
      // 021: pop2
      // 022: getstatic org/rusherhack/client/impl/Module_973884.С Lorg/rusherhack/client/impl/Module_973884;
      // 025: aload 7
      // 027: ifnonnull 048
      // 02a: ifnull 06b
      // 02d: goto 03e
      // 030: ldc2_w -8156638150451724911
      // 033: lload 5
      // 035: pop2
      // 036: pop2
      // 037: checkcast java/lang/MatchException
      // 03a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03d: athrow
      // 03e: ldc2_w -8145010897426091973
      // 041: lload 5
      // 043: pop2
      // 044: pop2
      // 045: getstatic org/rusherhack/client/impl/Module_973884.С Lorg/rusherhack/client/impl/Module_973884;
      // 048: ldc2_w -8158241551091487585
      // 04b: lload 5
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 052: aload 7
      // 054: ifnonnull 097
      // 057: ifne 06c
      // 05a: goto 06b
      // 05d: ldc2_w -8156638150451724911
      // 060: lload 5
      // 062: pop2
      // 063: pop2
      // 064: checkcast java/lang/MatchException
      // 067: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06a: athrow
      // 06b: return
      // 06c: ldc2_w -8209798420899793422
      // 06f: lload 5
      // 071: pop2
      // 072: pop2
      // 073: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 076: ldc2_w -8144650857362369496
      // 079: lload 5
      // 07b: pop2
      // 07c: pop2
      // 07d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 080: ldc2_w -8155534002758601626
      // 083: lload 5
      // 085: pop2
      // 086: pop2
      // 087: getstatic net/minecraft/class_3486.field_15517 Lnet/minecraft/class_6862;
      // 08a: ldc2_w -8149717112514359987
      // 08d: lload 5
      // 08f: pop2
      // 090: pop2
      // 091: checkcast net/minecraft/class_6862
      // 094: invokevirtual net/minecraft/class_1297.method_5777 (Lnet/minecraft/class_6862;)Z
      // 097: aload 7
      // 099: ifnonnull 0ec
      // 09c: ifne 0ef
      // 09f: goto 0b0
      // 0a2: ldc2_w -8156638150451724911
      // 0a5: lload 5
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: checkcast java/lang/MatchException
      // 0ac: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0af: athrow
      // 0b0: ldc2_w -8209798420899793422
      // 0b3: lload 5
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ba: ldc2_w -8144650857362369496
      // 0bd: lload 5
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c4: ldc2_w -8198874457849029727
      // 0c7: lload 5
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getstatic net/minecraft/class_3486.field_15518 Lnet/minecraft/class_6862;
      // 0ce: ldc2_w -8149717112514359987
      // 0d1: lload 5
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: checkcast net/minecraft/class_6862
      // 0d8: invokevirtual net/minecraft/class_1297.method_5777 (Lnet/minecraft/class_6862;)Z
      // 0db: goto 0ec
      // 0de: ldc2_w -8156638150451724911
      // 0e1: lload 5
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast java/lang/MatchException
      // 0e8: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0eb: athrow
      // 0ec: ifeq 0f0
      // 0ef: return
      // 0f0: aload 0
      // 0f1: ldc2_w -8149395207661815033
      // 0f4: lload 5
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokestatic net/minecraft/class_259.method_1077 ()Lnet/minecraft/class_265;
      // 0fb: ldc2_w -8155325478542005591
      // 0fe: lload 5
      // 100: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: return
   }

   public static void onEntityRemove(class_1297 var0, class_5529 var1, CallbackInfo var2, int var3) {
      long var4 = a ^ 120193887989014L;
      EventEntity$Remove var8 = new EventEntity$Remove(var0, var1);

      try {
         long var10 = 8938968000318475154L;
         EventBus var11 = C_D4316F.Վ;
         long var10003 = 8980808278158514976L;
         Stage var10002 = Stage.getStage(var3);
         var10003 = 8996007504591846382L;
         var11.post(var8, (Event)var10002);
         long var12 = 8997937143206764206L;
         if (var8.isCancelled()) {
            c<"Á">(var2, 8943190519285722265L, var4);
         }
      } catch (MatchException var6) {
         long var10001 = 8999521344444501944L;
         throw a(var6);
      }
   }

   public static void onGameStop(CallbackInfo param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 133866910795323
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: ldc2_w 6283522569685338778
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 14: new org/rusherhack/client/api/events/client/EventQuit
      // 17: dup
      // 18: ldc2_w 6335137671675735137
      // 1b: lload 1
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic org/rusherhack/client/api/events/client/EventQuit$Reason.GAME_QUIT Lorg/rusherhack/client/api/events/client/EventQuit$Reason;
      // 21: invokespecial org/rusherhack/client/api/events/client/EventQuit.<init> (Lorg/rusherhack/client/api/events/client/EventQuit$Reason;)V
      // 24: astore 0
      // 25: astore 3
      // 26: ldc2_w 6278172471959232703
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 2f: aload 0
      // 30: ldc2_w 6339564213621107975
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 39: ldc2_w 6338017925603315907
      // 3c: lload 1
      // 3d: pop2
      // 3e: pop2
      // 3f: checkcast org/rusherhack/core/event/stage/Stage
      // 42: checkcast org/rusherhack/core/event/type/Event
      // 45: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 48: aload 3
      // 49: ifnonnull a3
      // 4c: aload 0
      // 4d: ldc2_w 6337141610554652035
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 56: ifeq ae
      // 59: goto 69
      // 5c: ldc2_w 6325776730208085141
      // 5f: lload 1
      // 60: pop2
      // 61: pop2
      // 62: checkcast java/lang/MatchException
      // 65: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 68: athrow
      // 69: ldc2_w 6274797890693278966
      // 6c: lload 1
      // 6d: pop2
      // 6e: pop2
      // 6f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 72: ldc2_w 6281449801619285064
      // 75: lload 1
      // 76: pop2
      // 77: pop2
      // 78: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 7b: ldc2_w 6324362466313336576
      // 7e: lload 1
      // 7f: pop2
      // 80: pop2
      // 81: invokevirtual net/minecraft/class_1041.method_4490 ()J
      // 84: bipush 5
      // 85: bipush 3
      // 86: ishr
      // 87: bipush 1
      // 88: dup
      // 89: pop2
      // 8a: ldc2_w 6338736180210116839
      // 8d: lload 1
      // 8e: pop2
      // 8f: pop2
      // 90: invokestatic org/lwjgl/glfw/GLFW.glfwSetWindowShouldClose (JZ)V
      // 93: goto a3
      // 96: ldc2_w 6325776730208085141
      // 99: lload 1
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast java/lang/MatchException
      // 9f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a2: athrow
      // a3: aload 4
      // a5: ldc2_w 6282957936587147188
      // a8: lload 1
      // a9: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: return
   }

   public static void getWeatherLevel(CallbackInfoReturnable<Float> var0, int var1) {
      long var2 = a ^ 126074370005708L;
      int var6 = var1;
      CallbackInfoReturnable var9 = var0;

      Enum_E21A9E var11;
      label27: {
         try {
            if (var6 == 0) {
               long var12 = 827935463512860697L;
               var11 = Enum_E21A9E.RAINSNOW;
               break label27;
            }
         } catch (MatchException var5) {
            long var10001 = 810268610539583586L;
            throw a(var5);
         }

         long var10 = 846735293545566059L;
         var11 = Enum_E21A9E.THUNDER;
      }

      Enum_E21A9E var7 = var11;
      C_DAC10A var8 = new C_DAC10A(var7);

      try {
         long var13 = 853300120184454216L;
         long var10002 = 851634356957628103L;
         C_D4316F.Վ.post(var8);
         long var15 = 794049506614487412L;
         if (var8.isCancelled()) {
            var10002 = 807482195629081538L;
            c<"Á">(var9, 0.0F, 801954630836629338L, var2);
         }
      } catch (MatchException var4) {
         long var14 = 810268610539583586L;
         throw a(var4);
      }
   }

   public static void onBlockChange(class_2338 param0, class_2680 param1, int param2, CallbackInfoReturnable<Boolean> param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 19959067334738
      // 06: lxor
      // 07: lstore 5
      // 09: aload 0
      // 0a: aload 1
      // 0b: astore 0
      // 0c: astore 1
      // 0d: ldc2_w 5310131542566799737
      // 10: lload 5
      // 12: pop2
      // 13: pop2
      // 14: getstatic org/rusherhack/mixin/MixinHelper.Մ Z
      // 17: ifeq 6c
      // 1a: ldc2_w 5295640013727380127
      // 1d: lload 5
      // 1f: pop2
      // 20: pop2
      // 21: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 24: ldc2_w 5304967409683447181
      // 27: lload 5
      // 29: pop2
      // 2a: pop2
      // 2b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 2e: ifnull 6c
      // 31: goto 42
      // 34: ldc2_w 5305459769191447292
      // 37: lload 5
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast java/lang/MatchException
      // 3e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 41: athrow
      // 42: aload 1
      // 43: ifnull 6c
      // 46: goto 57
      // 49: ldc2_w 5305459769191447292
      // 4c: lload 5
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast java/lang/MatchException
      // 53: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 56: athrow
      // 57: aload 0
      // 58: ifnonnull 7b
      // 5b: goto 6c
      // 5e: ldc2_w 5305459769191447292
      // 61: lload 5
      // 63: pop2
      // 64: pop2
      // 65: checkcast java/lang/MatchException
      // 68: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6b: athrow
      // 6c: return
      // 6d: ldc2_w 5305459769191447292
      // 70: lload 5
      // 72: pop2
      // 73: pop2
      // 74: checkcast java/lang/MatchException
      // 77: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7a: athrow
      // 7b: new org/rusherhack/client/impl/events/game/C_5D8593
      // 7e: dup
      // 7f: aload 1
      // 80: aload 0
      // 81: iload 2
      // 82: invokespecial org/rusherhack/client/impl/events/game/C_5D8593.<init> (Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;I)V
      // 85: astore 0
      // 86: ldc2_w 5281006570068524758
      // 89: lload 5
      // 8b: pop2
      // 8c: pop2
      // 8d: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 90: aload 0
      // 91: iload 4
      // 93: ldc2_w 5325017260239597156
      // 96: lload 5
      // 98: pop2
      // 99: pop2
      // 9a: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 9d: ldc2_w 5304187434224897706
      // a0: lload 5
      // a2: pop2
      // a3: pop2
      // a4: checkcast org/rusherhack/core/event/stage/Stage
      // a7: checkcast org/rusherhack/core/event/type/Event
      // aa: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // ad: aload 0
      // ae: ldc2_w 5303946645367483370
      // b1: lload 5
      // b3: pop2
      // b4: pop2
      // b5: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // b8: ifeq e7
      // bb: aload 3
      // bc: bipush 2
      // bd: bipush 5
      // be: iand
      // bf: bipush 1
      // c0: dup
      // c1: pop2
      // c2: ldc2_w 5308934624755893829
      // c5: lload 5
      // c7: pop2
      // c8: pop2
      // c9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // cc: ldc2_w 5314104563923119556
      // cf: lload 5
      // d1: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: goto e7
      // d9: ldc2_w 5305459769191447292
      // dc: lload 5
      // de: pop2
      // df: pop2
      // e0: checkcast java/lang/MatchException
      // e3: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e6: athrow
      // e7: return
   }

   public static void setEntityRenderStateEntity(class_10017 param0, class_1297 param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 113247055652185
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 3769954081696836088
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: astore 6
      // 16: aload 6
      // 18: aload 5
      // 1a: ifnonnull 45
      // 1d: instanceof org/rusherhack/mixin/duck/ExtEntityRenderState
      // 20: ifeq 92
      // 23: goto 33
      // 26: ldc2_w 3795324286618585079
      // 29: lload 3
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/MatchException
      // 2f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 32: athrow
      // 33: aload 6
      // 35: goto 45
      // 38: ldc2_w 3795324286618585079
      // 3b: lload 3
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast java/lang/MatchException
      // 41: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 44: athrow
      // 45: checkcast org/rusherhack/mixin/duck/ExtEntityRenderState
      // 48: astore 0
      // 49: aload 1
      // 4a: ifnull 92
      // 4d: bipush 3
      // 4e: bipush 5
      // 4f: iand
      // 50: aload 0
      // 51: dup_x1
      // 52: fload 2
      // 53: aload 0
      // 54: aload 1
      // 55: ldc2_w 3798709569582284905
      // 58: lload 3
      // 59: pop2
      // 5a: pop2
      // 5b: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 5e: ldc2_w 3790814682556548556
      // 61: lload 3
      // 62: pop2
      // 63: pop2
      // 64: invokeinterface org/rusherhack/mixin/duck/ExtEntityRenderState.rusherhack$setEntityId (I)V 2
      // 69: ldc2_w 3796030183348762309
      // 6c: lload 3
      // 6d: pop2
      // 6e: pop2
      // 6f: invokeinterface org/rusherhack/mixin/duck/ExtEntityRenderState.rusherhack$setPartialTick (F)V 2
      // 74: bipush 1
      // 75: dup
      // 76: pop2
      // 77: ldc2_w 3773584599108842462
      // 7a: lload 3
      // 7b: pop2
      // 7c: pop2
      // 7d: invokeinterface org/rusherhack/mixin/duck/ExtEntityRenderState.rusherhack$setShouldRenderModel (Z)V 2
      // 82: goto 92
      // 85: ldc2_w 3795324286618585079
      // 88: lload 3
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast java/lang/MatchException
      // 8e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 91: athrow
      // 92: return
   }

   public static void onSocialManagerRemovePlayer(UUID var0, String var1) {
      long var2 = a ^ 26252798263416L;
      String var5 = var1;
      UUID var7 = var0;

      EventPlayerConnection var8;
      EventPlayerConnection var10;
      EventPlayerConnection$Action var11;
      UUID var10003;
      String var10004;
      label17: {
         try {
            var8 = new EventPlayerConnection;
            var10 = var8;
            long var10002 = 1276805568139556502L;
            var11 = EventPlayerConnection$Action.LEAVE;
            var10003 = var7;
            if (var5 != null) {
               var10004 = var5;
               break label17;
            }
         } catch (MatchException var4) {
            long var10001 = 1264036275248259798L;
            throw a(var4);
         }

         long var10005 = 1268984613489501600L;
         var10004 = var0.toString();
      }

      var10./* $VF: Unable to resugar constructor */<init>(var11, var10003, var10004, null);
      EventPlayerConnection var6 = var8;
      long var9 = 1253094408637212412L;
      long var12 = 1253682566717201523L;
      C_D4316F.Վ.post(var6);
   }

   public static int getTabListBackgroundColor(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 16824427832556
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8495188512165832781
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 8499161116271422926
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_43DA93.v Lorg/rusherhack/client/impl/Module_43DA93;
      // 1b: ldc2_w 8438352341965330252
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 3
      // 25: ifnonnull b3
      // 28: ifeq b2
      // 2b: goto 3b
      // 2e: ldc2_w 8439423436804916802
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w 8499161116271422926
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_43DA93.v Lorg/rusherhack/client/impl/Module_43DA93;
      // 44: ldc2_w 8446046040497603725
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_43DA93.ϑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 8437697463896885995
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w 8435120785352242785
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: aload 3
      // 63: ifnonnull b3
      // 66: goto 76
      // 69: ldc2_w 8439423436804916802
      // 6c: lload 1
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/MatchException
      // 72: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 75: athrow
      // 76: ifeq b2
      // 79: goto 89
      // 7c: ldc2_w 8439423436804916802
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: checkcast java/lang/MatchException
      // 85: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 88: athrow
      // 89: ldc2_w 8499161116271422926
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: getstatic org/rusherhack/client/impl/Module_43DA93.v Lorg/rusherhack/client/impl/Module_43DA93;
      // 92: ldc2_w 8444418524243387310
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: getfield org/rusherhack/client/impl/Module_43DA93.ҝ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 9b: ldc2_w 8444874872272327644
      // 9e: lload 1
      // 9f: pop2
      // a0: pop2
      // a1: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // a4: ireturn
      // a5: ldc2_w 8439423436804916802
      // a8: lload 1
      // a9: pop2
      // aa: pop2
      // ab: checkcast java/lang/MatchException
      // ae: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b1: athrow
      // b2: iload 0
      // b3: ireturn
   }

   public static void onUpdateHitResult(float param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 124303491086942
      // 06: lxor
      // 07: lstore 1
      // 08: fload 0
      // 09: fstore 3
      // 0a: ldc2_w 3151679344204245877
      // 0d: lload 1
      // 0e: pop2
      // 0f: pop2
      // 10: getstatic org/rusherhack/mixin/MixinHelper.Մ Z
      // 13: ifeq 3b
      // 16: ldc2_w 3130432347076350099
      // 19: lload 1
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f: ldc2_w 3141554608850170185
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 28: ifnonnull 49
      // 2b: goto 3b
      // 2e: ldc2_w 3147071273783810288
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: return
      // 3c: ldc2_w 3147071273783810288
      // 3f: lload 1
      // 40: pop2
      // 41: pop2
      // 42: checkcast java/lang/MatchException
      // 45: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 48: athrow
      // 49: new org/rusherhack/client/impl/events/game/C_2A19AA
      // 4c: dup
      // 4d: fload 3
      // 4e: invokespecial org/rusherhack/client/impl/events/game/C_2A19AA.<init> (F)V
      // 51: astore 0
      // 52: ldc2_w 3118043815030578394
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 5b: aload 0
      // 5c: ldc2_w 3117510512340788821
      // 5f: lload 1
      // 60: pop2
      // 61: pop2
      // 62: checkcast org/rusherhack/core/event/type/Event
      // 65: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 68: return
   }

   public static void onMouseMove(long var0, double var2, double var4, CallbackInfo var6) {
      long var7 = a ^ 12920227959666L;
      EventMouse$Move var1 = new EventMouse$Move(var2, var4);

      try {
         long var10000 = 173949997840561654L;
         long var10002 = 175611277390466937L;
         C_D4316F.Վ.post(var1);
         long var10 = 196890339410682058L;
         if (var1.isCancelled()) {
            c<"Á">(var6, 178172509287142141L, var7);
         }
      } catch (MatchException var9) {
         long var10001 = 180388539933880796L;
         throw a(var9);
      }
   }

   public static int getTabListHeight(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 3128690687803
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3329274361380860826
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 3324812749294269977
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_43DA93.v Lorg/rusherhack/client/impl/Module_43DA93;
      // 1b: ldc2_w 3372071502539754651
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 3
      // 25: ifnonnull 71
      // 28: ifeq 70
      // 2b: goto 3b
      // 2e: ldc2_w 3371462687428533653
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w 3324812749294269977
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_43DA93.v Lorg/rusherhack/client/impl/Module_43DA93;
      // 44: ldc2_w 3324550482912298467
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_43DA93.á Lorg/rusherhack/core/setting/NumberSetting;
      // 4d: ldc2_w 3373113340568899900
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Integer
      // 59: ldc2_w 3329771404713438338
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Integer.intValue ()I
      // 62: ireturn
      // 63: ldc2_w 3371462687428533653
      // 66: lload 1
      // 67: pop2
      // 68: pop2
      // 69: checkcast java/lang/MatchException
      // 6c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6f: athrow
      // 70: iload 0
      // 71: ireturn
   }

   public static void playerHasForwardImpulse(CallbackInfoReturnable<Boolean> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 8305127595955
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1061706233401758482
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 1033448563508411748
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_1ECB3E.Ý Lorg/rusherhack/client/impl/Module_1ECB3E;
      // 1b: ldc2_w 1027951561244453907
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 3
      // 25: ifnonnull 72
      // 28: ifeq d7
      // 2b: goto 3b
      // 2e: ldc2_w 1027333252110122269
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w 1033448563508411748
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_1ECB3E.Ý Lorg/rusherhack/client/impl/Module_1ECB3E;
      // 44: ldc2_w 1041759946156425052
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_1ECB3E.ű Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 1028986632552624564
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w 1031492992231951678
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: goto 72
      // 65: ldc2_w 1027333252110122269
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/MatchException
      // 6e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71: athrow
      // 72: aload 3
      // 73: ifnonnull ab
      // 76: ifeq d7
      // 79: goto 89
      // 7c: ldc2_w 1027333252110122269
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: checkcast java/lang/MatchException
      // 85: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 88: athrow
      // 89: ldc2_w 1033448563508411748
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: getstatic org/rusherhack/client/impl/Module_1ECB3E.Ý Lorg/rusherhack/client/impl/Module_1ECB3E;
      // 92: ldc2_w 1009486085540017298
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.Լ ()Z
      // 9b: goto ab
      // 9e: ldc2_w 1027333252110122269
      // a1: lload 1
      // a2: pop2
      // a3: pop2
      // a4: checkcast java/lang/MatchException
      // a7: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // aa: athrow
      // ab: ifeq d7
      // ae: aload 0
      // af: bipush 3
      // b0: bipush 1
      // b1: ishr
      // b2: dup
      // b3: dup
      // b4: pop2
      // b5: ldc2_w 1030209699408544164
      // b8: lload 1
      // b9: pop2
      // ba: pop2
      // bb: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // be: ldc2_w 1035379694374693413
      // c1: lload 1
      // c2: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: goto d7
      // ca: ldc2_w 1027333252110122269
      // cd: lload 1
      // ce: pop2
      // cf: pop2
      // d0: checkcast java/lang/MatchException
      // d3: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // d6: athrow
      // d7: return
   }

   public static boolean isPlayerDestroyingBlock(class_636 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 44179638479871
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8860796611613992798
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 8803581052416308073
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_8756DD.ҍ Lorg/rusherhack/client/impl/Module_8756DD;
      // 1b: ldc2_w 8798182006945720034
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/impl/Module_8756DD.ļ ()Z
      // 24: aload 3
      // 25: ifnonnull 59
      // 28: ifeq 4f
      // 2b: goto 3b
      // 2e: ldc2_w 8794964398125746513
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: bipush 2
      // 3c: bipush 5
      // 3d: iand
      // 3e: bipush 1
      // 3f: dup
      // 40: pop2
      // 41: ireturn
      // 42: ldc2_w 8794964398125746513
      // 45: lload 1
      // 46: pop2
      // 47: pop2
      // 48: checkcast java/lang/MatchException
      // 4b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4e: athrow
      // 4f: aload 0
      // 50: ldc2_w 8799206489247778781
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual net/minecraft/class_636.method_2923 ()Z
      // 59: ireturn
   }

   public static void onSocialManagerAddPlayer(class_640 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 50149010812217
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4885884288799776360
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w -4893482929369954316
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: aload 3
      // 01f: ifnonnull 057
      // 022: ldc2_w -4828325181517273554
      // 025: lload 1
      // 026: pop2
      // 027: pop2
      // 028: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02b: ifnull 0b5
      // 02e: goto 03e
      // 031: ldc2_w -4842504055505825897
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast java/lang/MatchException
      // 03a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03d: athrow
      // 03e: ldc2_w -4893482929369954316
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 047: goto 057
      // 04a: ldc2_w -4842504055505825897
      // 04d: lload 1
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast java/lang/MatchException
      // 053: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 056: athrow
      // 057: aload 3
      // 058: ifnonnull 090
      // 05b: ldc2_w -4831174396581033754
      // 05e: lload 1
      // 05f: pop2
      // 060: pop2
      // 061: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 064: ifnull 0b5
      // 067: goto 077
      // 06a: ldc2_w -4842504055505825897
      // 06d: lload 1
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast java/lang/MatchException
      // 073: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 076: athrow
      // 077: ldc2_w -4893482929369954316
      // 07a: lload 1
      // 07b: pop2
      // 07c: pop2
      // 07d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 080: goto 090
      // 083: ldc2_w -4842504055505825897
      // 086: lload 1
      // 087: pop2
      // 088: pop2
      // 089: checkcast java/lang/MatchException
      // 08c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08f: athrow
      // 090: ldc2_w -4828325181517273554
      // 093: lload 1
      // 094: pop2
      // 095: pop2
      // 096: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 099: ldc2_w -4843478513383839293
      // 09c: lload 1
      // 09d: pop2
      // 09e: pop2
      // 09f: getfield net/minecraft/class_1297.field_6012 I
      // 0a2: sipush 13952
      // 0a5: ldc2_w 4444638227885973800
      // 0a8: lload 1
      // 0a9: lxor
      // 0aa: invokedynamic d (IJ)I bsm=org/rusherhack/mixin/MixinHelper.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: bipush 1
      // 0b0: dup
      // 0b1: pop2
      // 0b2: if_icmpge 0c3
      // 0b5: return
      // 0b6: ldc2_w -4842504055505825897
      // 0b9: lload 1
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast java/lang/MatchException
      // 0bf: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c2: athrow
      // 0c3: aload 4
      // 0c5: ldc2_w -4841760576821557773
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: invokevirtual net/minecraft/class_640.method_2966 ()Lcom/mojang/authlib/GameProfile;
      // 0ce: astore 0
      // 0cf: new org/rusherhack/client/api/events/network/EventPlayerConnection
      // 0d2: dup
      // 0d3: ldc2_w -4890427559047401718
      // 0d6: lload 1
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: getstatic org/rusherhack/client/api/events/network/EventPlayerConnection$Action.JOIN Lorg/rusherhack/client/api/events/network/EventPlayerConnection$Action;
      // 0dc: aload 0
      // 0dd: ldc2_w -4883333978750731208
      // 0e0: lload 1
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokevirtual com/mojang/authlib/GameProfile.id ()Ljava/util/UUID;
      // 0e6: aload 0
      // 0e7: ldc2_w -4828587633374957917
      // 0ea: lload 1
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual com/mojang/authlib/GameProfile.name ()Ljava/lang/String;
      // 0f0: aload 4
      // 0f2: invokespecial org/rusherhack/client/api/events/network/EventPlayerConnection.<init> (Lorg/rusherhack/client/api/events/network/EventPlayerConnection$Action;Ljava/util/UUID;Ljava/lang/String;Lnet/minecraft/class_640;)V
      // 0f5: astore 0
      // 0f6: ldc2_w -4890107900630414403
      // 0f9: lload 1
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 0ff: aload 0
      // 100: ldc2_w -4889567951142129358
      // 103: lload 1
      // 104: pop2
      // 105: pop2
      // 106: checkcast org/rusherhack/core/event/type/Event
      // 109: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 10c: return
   }

   public static void canOccludeBlock(CallbackInfoReturnable<Boolean> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 75894445706469
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2156576310878453828
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 2091420243354115534
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/mixin/MixinHelper.Մ Z
      // 1b: ifeq 8c
      // 1e: ldc2_w 2100045360518053873
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: getstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 27: aload 3
      // 28: ifnonnull 57
      // 2b: goto 3b
      // 2e: ldc2_w 2096303226024128075
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ifnull 8c
      // 3e: goto 4e
      // 41: ldc2_w 2096303226024128075
      // 44: lload 1
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/MatchException
      // 4a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4d: athrow
      // 4e: ldc2_w 2100045360518053873
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: getstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 57: ldc2_w 2094814793069018949
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 60: ifeq 8c
      // 63: aload 0
      // 64: bipush 3
      // 65: bipush 4
      // 66: iand
      // 67: bipush 1
      // 68: dup
      // 69: pop2
      // 6a: ldc2_w 2097068601738302194
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 73: ldc2_w 2091969115182807411
      // 76: lload 1
      // 77: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: goto 8c
      // 7f: ldc2_w 2096303226024128075
      // 82: lload 1
      // 83: pop2
      // 84: pop2
      // 85: checkcast java/lang/MatchException
      // 88: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8b: athrow
      // 8c: return
   }

   public static void onPlaceBlock(class_1750 var0, class_2680 var1, CallbackInfoReturnable<Boolean> var2) {
      long var3 = a ^ 20758297479595L;
      C_661859 var6 = new C_661859(var0, var1);
      long var8 = -7444195402714386641L;
      long var10002 = -7442483537107561056L;
      C_D4316F.Վ.post(var6);
   }

   public static class_241 onPlayerTravel(class_241 var0, boolean var1, int var2) {
      long var3 = a ^ 104453661634661L;
      boolean var6 = var1;
      class_241 var8 = var0;

      EventTravel var9;
      EventTravel var12;
      EventTravel$Action var15;
      class_241 var10002;
      label17: {
         try {
            var9 = new EventTravel;
            var12 = var9;
            var10002 = var8;
            if (var6) {
               long var16 = -6786670088519924936L;
               var15 = EventTravel$Action.JUMP;
               break label17;
            }
         } catch (MatchException var5) {
            long var10001 = -6802816241205259573L;
            throw a(var5);
         }

         long var10003 = -6785109451838102680L;
         var15 = EventTravel$Action.MOVE;
      }

      var12./* $VF: Unable to resugar constructor */<init>(var10002, var15);
      EventTravel var7 = var9;
      long var10 = -6809818283835140383L;
      EventBus var11 = C_D4316F.Վ;
      long var17 = -6786625729173109165L;
      Stage var14 = Stage.getStage(var2);
      long var18 = -6797322198988413283L;
      var11.post(var7, (Event)var14);
      long var13 = -6795902178499894862L;
      return var7.getRotationVector();
   }

   public static void noSlowHook(int param0, CallbackInfo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 105420915038891
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5450385092401010186
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 4
      // 013: iload 0
      // 014: aload 1
      // 015: astore 0
      // 016: istore 1
      // 017: ldc2_w 5451651463865224087
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/impl/Module_CC6D98.Ֆ Lorg/rusherhack/client/impl/Module_CC6D98;
      // 020: ldc2_w 5430316488153622795
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 029: aload 4
      // 02b: ifnonnull 063
      // 02e: ifeq 07b
      // 031: goto 041
      // 034: ldc2_w 5429522879926974469
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast java/lang/MatchException
      // 03d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 040: athrow
      // 041: ldc2_w 5451651463865224087
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/impl/Module_CC6D98.Ֆ Lorg/rusherhack/client/impl/Module_CC6D98;
      // 04a: ldc2_w 5428540211319865032
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getfield org/rusherhack/client/impl/Module_CC6D98.Ǡ Z
      // 053: goto 063
      // 056: ldc2_w 5429522879926974469
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast java/lang/MatchException
      // 05f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 062: athrow
      // 063: aload 4
      // 065: ifnonnull 07d
      // 068: ifne 07c
      // 06b: goto 07b
      // 06e: ldc2_w 5429522879926974469
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast java/lang/MatchException
      // 077: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07a: athrow
      // 07b: return
      // 07c: iload 1
      // 07d: bipush -1
      // 07e: bipush 1
      // 07f: dup
      // 080: pop2
      // 081: aload 4
      // 083: ifnonnull 0d2
      // 086: if_icmpne 0b6
      // 089: goto 099
      // 08c: ldc2_w 5429522879926974469
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: checkcast java/lang/MatchException
      // 095: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 098: athrow
      // 099: bipush 3
      // 09a: bipush 1
      // 09b: ishr
      // 09c: dup
      // 09d: dup
      // 09e: pop2
      // 09f: ldc2_w 5436681661469355207
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: putstatic org/rusherhack/mixin/MixinHelper.ǿ Z
      // 0a8: return
      // 0a9: ldc2_w 5429522879926974469
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast java/lang/MatchException
      // 0b2: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b5: athrow
      // 0b6: iload 1
      // 0b7: aload 4
      // 0b9: ifnonnull 0f3
      // 0bc: bipush 5
      // 0bd: bipush 2
      // 0be: ishr
      // 0bf: dup
      // 0c0: dup
      // 0c1: pop2
      // 0c2: goto 0d2
      // 0c5: ldc2_w 5429522879926974469
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast java/lang/MatchException
      // 0ce: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d1: athrow
      // 0d2: if_icmpne 0f2
      // 0d5: bipush 5
      // 0d6: bipush 3
      // 0d7: ishr
      // 0d8: bipush 1
      // 0d9: dup
      // 0da: pop2
      // 0db: ldc2_w 5436681661469355207
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: putstatic org/rusherhack/mixin/MixinHelper.ǿ Z
      // 0e4: return
      // 0e5: ldc2_w 5429522879926974469
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast java/lang/MatchException
      // 0ee: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f1: athrow
      // 0f2: iload 1
      // 0f3: aload 4
      // 0f5: ifnonnull 114
      // 0f8: ifne 174
      // 0fb: goto 10b
      // 0fe: ldc2_w 5429522879926974469
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: checkcast java/lang/MatchException
      // 107: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10a: athrow
      // 10b: ldc2_w 5436681661469355207
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: getstatic org/rusherhack/mixin/MixinHelper.ǿ Z
      // 114: aload 4
      // 116: ifnonnull 155
      // 119: ifeq 174
      // 11c: goto 12c
      // 11f: ldc2_w 5429522879926974469
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: checkcast java/lang/MatchException
      // 128: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12b: athrow
      // 12c: aload 0
      // 12d: aload 4
      // 12f: ifnonnull 159
      // 132: goto 142
      // 135: ldc2_w 5429522879926974469
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: checkcast java/lang/MatchException
      // 13e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 141: athrow
      // 142: instanceof org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable
      // 145: goto 155
      // 148: ldc2_w 5429522879926974469
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: checkcast java/lang/MatchException
      // 151: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 154: athrow
      // 155: ifeq 174
      // 158: aload 0
      // 159: checkcast org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable
      // 15c: bipush 2
      // 15d: bipush 5
      // 15e: iand
      // 15f: bipush 1
      // 160: dup
      // 161: pop2
      // 162: ldc2_w 5428053816487953596
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 16b: ldc2_w 5424075801694072637
      // 16e: lload 2
      // 16f: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: return
   }

   public static void isMobSaddled(CallbackInfoReturnable<Boolean> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 130233471474013
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 600528848535868924
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 594901545024307694
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_E4C5BA.Ε Lorg/rusherhack/client/impl/Module_E4C5BA;
      // 1b: ldc2_w 624440692062071549
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 3
      // 25: ifnonnull 72
      // 28: ifeq 9e
      // 2b: goto 3b
      // 2e: ldc2_w 625899028618968051
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w 594901545024307694
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_E4C5BA.Ε Lorg/rusherhack/client/impl/Module_E4C5BA;
      // 44: ldc2_w 628666627196092700
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_E4C5BA.û Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 624241250128410458
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w 630196731667696592
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: goto 72
      // 65: ldc2_w 625899028618968051
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/MatchException
      // 6e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71: athrow
      // 72: ifeq 9e
      // 75: aload 0
      // 76: bipush 3
      // 77: bipush 1
      // 78: ishr
      // 79: dup
      // 7a: dup
      // 7b: pop2
      // 7c: ldc2_w 622195748305930058
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 85: ldc2_w 626028554550455499
      // 88: lload 1
      // 89: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: goto 9e
      // 91: ldc2_w 625899028618968051
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: checkcast java/lang/MatchException
      // 9a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9d: athrow
      // 9e: return
   }

   public static void ђ(CallbackInfoReturnable<Integer> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 98116141365361
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6234760342454111024
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -6233734878057211745
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 1b: ldc2_w -6231193191871804463
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 3
      // 25: ifnonnull 72
      // 28: ifeq b3
      // 2b: goto 3b
      // 2e: ldc2_w -6231982876698158369
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w -6233734878057211745
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 44: ldc2_w -6233876674468967227
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_15DF97.Х Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w -6231311373024749962
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w -6227695601763161348
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: goto 72
      // 65: ldc2_w -6231982876698158369
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/MatchException
      // 6e: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71: athrow
      // 72: ifeq b3
      // 75: aload 0
      // 76: ldc2_w -6233734878057211745
      // 79: lload 1
      // 7a: pop2
      // 7b: pop2
      // 7c: getstatic org/rusherhack/client/impl/Module_15DF97.Ӝ Lorg/rusherhack/client/impl/Module_15DF97;
      // 7f: ldc2_w -6225332800515945868
      // 82: lload 1
      // 83: pop2
      // 84: pop2
      // 85: getfield org/rusherhack/client/impl/Module_15DF97.ɣ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 88: ldc2_w -6219631041361883327
      // 8b: lload 1
      // 8c: pop2
      // 8d: pop2
      // 8e: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 91: ldc2_w -6216048729918126937
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9a: ldc2_w -6225040208778916377
      // 9d: lload 1
      // 9e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: goto b3
      // a6: ldc2_w -6231982876698158369
      // a9: lload 1
      // aa: pop2
      // ab: pop2
      // ac: checkcast java/lang/MatchException
      // af: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b2: athrow
      // b3: return
   }

   public static Color getCurrentModelColor() {
      long var0 = a ^ 93967847898356L;
      long var10000 = -5966716705364056323L;
      return Ў;
   }

   public static class_2586 getBlockEntityRenderStateBlockEntity(class_11954 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 86360556170643
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -244398107212570318
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: aload 3
      // 18: ifnonnull 43
      // 1b: instanceof org/rusherhack/mixin/duck/ExtBlockEntityRenderState
      // 1e: ifeq 70
      // 21: goto 31
      // 24: ldc2_w -260756739394924739
      // 27: lload 1
      // 28: pop2
      // 29: pop2
      // 2a: checkcast java/lang/MatchException
      // 2d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 30: athrow
      // 31: aload 4
      // 33: goto 43
      // 36: ldc2_w -260756739394924739
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast java/lang/MatchException
      // 3f: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 42: athrow
      // 43: checkcast org/rusherhack/mixin/duck/ExtBlockEntityRenderState
      // 46: astore 0
      // 47: ldc2_w -235110613560653986
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 50: ldc2_w -261671204758288308
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 59: aload 3
      // 5a: ifnonnull 91
      // 5d: ifnonnull 7f
      // 60: goto 70
      // 63: ldc2_w -260756739394924739
      // 66: lload 1
      // 67: pop2
      // 68: pop2
      // 69: checkcast java/lang/MatchException
      // 6c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6f: athrow
      // 70: aconst_null
      // 71: areturn
      // 72: ldc2_w -260756739394924739
      // 75: lload 1
      // 76: pop2
      // 77: pop2
      // 78: checkcast java/lang/MatchException
      // 7b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7e: athrow
      // 7f: ldc2_w -235110613560653986
      // 82: lload 1
      // 83: pop2
      // 84: pop2
      // 85: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 88: ldc2_w -261671204758288308
      // 8b: lload 1
      // 8c: pop2
      // 8d: pop2
      // 8e: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 91: aload 0
      // 92: ldc2_w -277390784319102140
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: invokeinterface org/rusherhack/mixin/duck/ExtBlockEntityRenderState.rusherhack$getBlockEntityPos ()Lnet/minecraft/class_2338; 1
      // 9d: ldc2_w -265846081622532657
      // a0: lload 1
      // a1: pop2
      // a2: pop2
      // a3: checkcast net/minecraft/class_2338
      // a6: invokevirtual net/minecraft/class_1937.method_8321 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;
      // a9: areturn
   }

   public static class_243 onEntityMove(class_1297 param0, class_243 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 24835860741125
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3246498479278452900
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 3254660217977624264
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w 3297317580121274130
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 029: aload 4
      // 02b: ifnonnull 06c
      // 02e: ifnull 0bc
      // 031: goto 041
      // 034: ldc2_w 3312330719484599979
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast java/lang/MatchException
      // 03d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 040: athrow
      // 041: ldc2_w 3254660217977624264
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04a: ldc2_w 3297317580121274130
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 053: ldc2_w 3311562766786056431
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: invokevirtual net/minecraft/class_1297.method_49694 ()Lnet/minecraft/class_1297;
      // 05c: goto 06c
      // 05f: ldc2_w 3312330719484599979
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: checkcast java/lang/MatchException
      // 068: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06b: athrow
      // 06c: aload 4
      // 06e: ifnonnull 0af
      // 071: ifnull 0bc
      // 074: goto 084
      // 077: ldc2_w 3312330719484599979
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast java/lang/MatchException
      // 080: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 083: athrow
      // 084: ldc2_w 3254660217977624264
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 08d: ldc2_w 3297317580121274130
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 096: ldc2_w 3311562766786056431
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: invokevirtual net/minecraft/class_1297.method_49694 ()Lnet/minecraft/class_1297;
      // 09f: goto 0af
      // 0a2: ldc2_w 3312330719484599979
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast java/lang/MatchException
      // 0ab: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ae: athrow
      // 0af: aload 1
      // 0b0: ldc2_w 3314402691597932095
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 0b9: ifne 0cb
      // 0bc: aload 0
      // 0bd: areturn
      // 0be: ldc2_w 3312330719484599979
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: checkcast java/lang/MatchException
      // 0c7: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ca: athrow
      // 0cb: new org/rusherhack/client/api/events/player/EventMove$Mount
      // 0ce: dup
      // 0cf: aload 1
      // 0d0: aload 0
      // 0d1: invokespecial org/rusherhack/client/api/events/player/EventMove$Mount.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_243;)V
      // 0d4: astore 0
      // 0d5: ldc2_w 3251286460292553345
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 0de: aload 0
      // 0df: ldc2_w 3297979932929972025
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 0e8: ldc2_w 3299809147622959869
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast org/rusherhack/core/event/stage/Stage
      // 0f1: checkcast org/rusherhack/core/event/type/Event
      // 0f4: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 0f7: aload 0
      // 0f8: aload 4
      // 0fa: ifnonnull 131
      // 0fd: ldc2_w 3300122504054869949
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 106: ifeq 130
      // 109: goto 119
      // 10c: ldc2_w 3312330719484599979
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: checkcast java/lang/MatchException
      // 115: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 118: athrow
      // 119: ldc2_w 3305199499783212610
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 122: areturn
      // 123: ldc2_w 3312330719484599979
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: checkcast java/lang/MatchException
      // 12c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12f: athrow
      // 130: aload 0
      // 131: ldc2_w 3300779211032557033
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 13a: areturn
   }

   public static boolean shouldInstantTrident() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 100251448822538
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -2737435882126964821
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/mixin/MixinHelper.Ì ()[Ljava/lang/String;
      // 11: astore 2
      // 12: ldc2_w -2673431778052563157
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_474312.μ Lorg/rusherhack/client/impl/Module_474312;
      // 1b: ldc2_w -2666877687156934486
      // 1e: lload 0
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 24: aload 2
      // 25: ifnonnull a1
      // 28: ifeq 9d
      // 2b: goto 3b
      // 2e: ldc2_w -2668226070923662940
      // 31: lload 0
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w -2673431778052563157
      // 3e: lload 0
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_474312.μ Lorg/rusherhack/client/impl/Module_474312;
      // 44: ldc2_w -2729752394710940415
      // 47: lload 0
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_474312.ě Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w -2666433053643217651
      // 50: lload 0
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 56: checkcast java/lang/Boolean
      // 59: ldc2_w -2672387435083949689
      // 5c: lload 0
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62: aload 2
      // 63: ifnonnull a1
      // 66: goto 76
      // 69: ldc2_w -2668226070923662940
      // 6c: lload 0
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/MatchException
      // 72: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 75: athrow
      // 76: ifeq 9d
      // 79: goto 89
      // 7c: ldc2_w -2668226070923662940
      // 7f: lload 0
      // 80: pop2
      // 81: pop2
      // 82: checkcast java/lang/MatchException
      // 85: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 88: athrow
      // 89: bipush 3
      // 8a: bipush 1
      // 8b: ishr
      // 8c: dup
      // 8d: dup
      // 8e: pop2
      // 8f: ireturn
      // 90: ldc2_w -2668226070923662940
      // 93: lload 0
      // 94: pop2
      // 95: pop2
      // 96: checkcast java/lang/MatchException
      // 99: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9c: athrow
      // 9d: bipush 0
      // 9e: bipush 1
      // 9f: dup
      // a0: pop2
      // a1: ireturn
   }

   public static void X(String[] var0) {
      ӳ = var0;
   }

   public static String[] Ì() {
      return ӳ;
   }

   private static MatchException a(MatchException var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30636;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/mixin/MixinHelper", var10);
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/mixin/MixinHelper" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27419;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/mixin/MixinHelper", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/mixin/MixinHelper" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 10;
               case 1 -> 2;
               case 2 -> 47;
               case 3 -> 51;
               case 4 -> 48;
               case 5 -> 25;
               case 6 -> 40;
               case 7 -> 59;
               case 8 -> 46;
               case 9 -> 38;
               case 10 -> 26;
               case 11 -> 43;
               case 12 -> 42;
               case 13 -> 62;
               case 14 -> 55;
               case 15 -> 16;
               case 16 -> 54;
               case 17 -> 13;
               case 18 -> 30;
               case 19 -> 63;
               case 20 -> 34;
               case 21 -> 6;
               case 22 -> 35;
               case 23 -> 8;
               case 24 -> 9;
               case 25 -> 22;
               case 26 -> 7;
               case 27 -> 15;
               case 28 -> 50;
               case 29 -> 14;
               case 30 -> 36;
               case 31 -> 27;
               case 32 -> 29;
               case 33 -> 53;
               case 34 -> 57;
               case 35 -> 28;
               case 36 -> 41;
               case 37 -> 20;
               case 38 -> 49;
               case 39 -> 39;
               case 40 -> 60;
               case 41 -> 31;
               case 42 -> 18;
               case 43 -> 17;
               case 44 -> 58;
               case 45 -> 33;
               case 46 -> 45;
               case 47 -> 19;
               case 48 -> 11;
               case 49 -> 37;
               case 50 -> 44;
               case 51 -> 12;
               case 52 -> 24;
               case 53 -> 32;
               case 54 -> 56;
               case 55 -> 0;
               case 56 -> 21;
               case 57 -> 52;
               case 58 -> 3;
               case 59 -> 23;
               case 60 -> 61;
               case 61 -> 1;
               case 62 -> 4;
               default -> 5;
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
      h[0] = "b\u0015GUI|~\u000fE\tShn\f\u000e\u0016Rqd\t\u000e6Rqd\th\u001eWyh\u0015";
      h[1] = "(4\u001dLd\u0011]\u0014\u0016Cu^ \f\u0005D|\u0017H";
      h[2] = "0\u0013\bD\u0013$0\u0013\u001f\u0018\u001f+*X\u001f\u0006\u001f>-)O^L";
      h[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      h[4] = "y#\u0011\u0010:>e9\u0013L *u:X]$\"s?\u0002\u0010З";
      h[5] = "|z+kg7``)7}#pcb&y+vf8k|/cdbҽ";
      h[6] = "`Cs]9\b|Yq\u0001#\u001clZ:\u0010'\u0014j_`]\"\u0010\u007f]:Ѯ";
      h[7] = "\u001b\u0017/w\u0013O\u001b\u00178+\u001f@\u0001\\85\u001fU\u0006-ojI";
      h[8] = "\u001bI\u000f?4r\u001bI\u0018c8}\u0001\u0002\u0018}8h\u0006sH'm";
      h[9] = "l\u0007|\u0010;\u000bg\bm_X\u0006r\u0005b4m\u0004c\u0016~\u0018z\t";
      h[10] = "\\vODnB\\vX\u0018bMF=X\u0006bXAL\b[3";
      h[11] = "(\u0012\u0002^\u0014\u00054\b\u0000\u0002\u000e\u0011$\u000bK\u0013\n\u0019\"\u000e\u0011^\u0007\u0000.N\"\u001c\t\u0012&\f\u0016";
      h[12] = void.class;
      i[12] = "java/lang/Void";
      h[13] = "3e\u0011\n\u0019p/\u007f\u0013V\u0003d?|XG\u0004w99\u0013R\u000ek(93R\u000ek(U\u0003W";
      h[14] = "bR\u0002P\\\f~H\u0000\fF\u0018nKK\u001dA\u000bh\u000e\u0000\bK\u0017y\u000e\u0011\u0007^\u001c#e\u0013\u001b@\r";
      h[15] = "i\u001d<\fN u\u0007>PT4e\u0004uAP<c\u0001/\fU8v\u0003uĮ";
      h[16] = "\u0017!P\u001f?l\u0017=PT<s\u000f6ET(2\u0019 Z\u001f!u\u0000:Y\u001f%r\u00126TE%s\u0016}TP p\u001a2TZb_\u0019?[S-\u007f\u0013\u001aYW#";
      h[17] = "D\u0000\u0001*X$X\u001a\u0003vB0H\u0019HgF8N\u001c\u0012*K!B\\\u0000aK%^\u0000\u0003*G>O\u0007\na\u0004\u0005D\u0015\u0001hO0I\u001e\u0003IE5^\u001e\u0003";
      h[18] = "t\u000etS\n\u0013h\u0014v\u000f\u0010\u0007x\u0017=\u001e\u0017\u0014~Rv\u000b\u001d\boR`\t\u0019\u0001~R@\t\u0019\u0001~";
      h[19] = "G\u0016~I|w[\f|\u0015fcK\u000f7\u0004bkM\nmIorAJ|\u0011kl\\\u00177\u0017bcQ\u0001kIKtM\nm*atM";
      h[20] = "\u0016j{\r{w\u0016jlQwx\f!lOwm\u000bP=\u0017%";
      h[21] = "&\f\u0010y4A&\f\u0007%8N<G\u0007;8[;6Sco";
      h[22] = "#H>db\u007f#H)8np9\u0003)&ne>r{x6!";
      h[23] = "n\b\u0006|\u001aEe\u0007\u00173{Kn\f\u0013i";
      h[24] = "0\u000e*\u0010i*,\u0014(Ls><\u0017c]t-:R(H~1+R9Gk:q9;[u+\u001c\u001d#]~33\u001d/R~";
      h[25] = "G\r\u0006=Dy[\u0017\u0004a^mK\u0014OpZeM\u0011\u0015=_aX\u0013Oϻ";
      h[26] = "t!O%68t!Xy:7njXg:\"i\u001b\t>bg";
      h[27] = "K:\u0013`Q/K:\u0004<] Qq\u0004\"]5V\u0000Q}\u0004";
      h[28] = "i\u00062gd.i\u0006%;h!sM%%h4t<u\u007f0r";
      h[29] = "(2\u0004!\u001b=4(\u0006}\u0001)$+Ml\u0005!\".\u0017!\b8.n\u0005j\b<22\u0006!\n'*-\u0002a\rf&2\u0004!+$(#\b]\f.\"2\u0006a\n-";
      h[30] = ",\u001csJMC'\u0013b\u00050[4\u0014kL";
      h[31] = "R\u0006=20+R\u0006*n<$HM*p<1O<x,or\u0005";
      h[32] = int.class;
      i[32] = "java/lang/Integer";
      h[33] = "wqpd\u0000\"wqg8\f-m:g&\f8jK7\u007fY~";
      h[34] = "M\u0019Aq?[S\u0011[>YOT\u0010zqa";
      h[35] = "\u001f$s<gC\u0014+bs\u001bZ\u001b+d?%J";
      h[36] = "/H\u0001r%a3R\u0003.?u#QH?;}%T\u0012r6d)\u0014\u0007?4q3I\t.$:2_\b82fns+5/}.v\u000f;?`\u0014_\u001e(\"f%";
      h[37] = "$%T\u001dbQ&'X_oYpdTZvT)/AG|\\4dP]dX$>VA J5+I\\~X5+MZaSi\u0005IV|\\3#V]";
      h[38] = "\u0014N-\t@jan&\u0006Q%\u0000`-\rU\u007ft";
      h[39] = "O4\u001dw\u001b:O4\n+\u00175U\u007f\n5\u0017 R\u000e^oC";
      h[40] = float.class;
      i[40] = "java/lang/Float";
      h[41] = "EO\u007f%\u000f`N@njecZLe!";
      h[42] = double.class;
      i[42] = "java/lang/Double";
      h[43] = "\\Su9jG@IwepSPJ<tt[VOf9q_CM<ɥ";
      h[44] = "*\u001cjl/\u001a*\u0000j',\u00052\u000b\u007f'8D$\u001d`l1\u0003=\u0007cl5\u0004/\u000bn65\u0005+@d,*\u0005.\u000b##.\rk/\u007f%/";
      h[45] = "[L<kDz[P< GeC[) S$UM6kZcLW5k^d^[81^eZ\u00108$[fV_8.\u0019IUR7'Vi_w5#XXQJ.7YkVR>";
      h[46] = "J,hL\rrV6j\u0010\u0017fF5!\u000f\u0016\u007fL0!\u0006\ndNpJ\u001a\u000bEI1l\t:iQ7{\u001b-bK:j\u0010,sD*j";
      h[47] = "/J?KZ9/J(\u0017V65\u0001(\tV#2pzT\u000eeu";
      h[48] = "m\u0005?\u0012%\u0011m\u0005(N)\u001ewN(P)\u000bp?|\t\u007f";
      h[49] = "\\4V%C6\\4AyO9F\u007fAgO,A\u000e\u0013:\u0018i\u0003";
      h[50] = "*\\=o\u0019C(Bt\f\u0012X7G\"r\u000b\u001e#}. \u0010G";
      h[51] = "w4\n4)zw4\u001dh%um\u007f\u001dv%`j\u000eM)v";
      h[52] = ".wA\u0006W\u00142mCZM\u0000\"n\bKI\b$kR\u0006D\u0011(+C^@\u000f5v\bZ@\u000f%`T\u0006`\u0017$kRz@\u000f%`TmK\u0015(q_";
      h[53] = "\u0000?v:U>\u001c%tfO*\f&?wH9\ncbqS?\u0006#v:t.\u001b9xz@";
      h[54] = "SNB|=\u0004OT@ '\u0010_W\u000b?&\tUR\u000b6:\u0012W\u0012`*;4RHL&6#YRA7=\"H]Q7";
      h[55] = "q8ydv\bq8n8z\u0007ksn&z\u0012l\u0002<z+U-";
      h[56] = "\u000e\u001aT\u000ew?{:_\u0001fp\u0006\"L\u0006o9n";
      h[57] = "H\u0015-\u007fx8H\u0015:#t7R^:=t\"U/ha%`\u0011";
      h[58] = "`toKAX`tx\u0017MWz?x\tMB}N)P\u0015\t";
      h[59] = "L!\u001a/NMP;\u0018sTY@8SbPQF=\t/UUS?Sг";
      h[60] = "\u0003^\u0015\u0006:)\u0003^\u0002Z6&\u0019\u0015\u0002D63\u001edX\u0019cu";
      h[61] = "eqz#\u001fQykx\u007f\u0005Eih3n\u0001Momi#\u0004Izo3Θ";
      h[62] = "8{\u0003+(\t8{\u0014w$\u0006\"0\u0014i$\u0013%AA6s";
      h[63] = "?KN\fV5#QLPL!3R\u0007AH)5W]\fM- U\u0007π";
      h[64] = ".\u0019XIBr.\u0019O\u0015N}4RO\u000bNh3#\u001dS\u001a)";
      h[65] = "\u001ev\u0004\u001bFf\u0015y\u0015T*e\u001b{\u0017\u001b\u0006";
      h[66] = "G\bF\u000b\u0004W[\u0012DW\u001eCK\u0011\u000fF\u0019PMTR@\u0002VA\u0014F\u000b4MG\u0016DD\u0018qM\u000eUL\u0018E";
      h[67] = "7dK_(\u0011+~I\u00032\u0005;}\u0002\u00126\r=xX_3\t(z\u0002ӱ";
      h[68] = "?UHwA]?U_+MR%\u001e_5MG\"o\rk\u001e\u0004g";
      h[69] = "cQI=$qcQ^a(~y\u001a^\u007f(k~k\f!x!:";
      h[70] = "0sq\f\u000b9,isP\u0011-<j8A\u0015%:ob\f\u0018<6/cV\u0010 ,/y@\u0013)<ue\f) >xsP0\"/tb";
      h[71] = "Fm\u0018[KJFm\u000f\u0007GE\\&\u000f\u0019GP[W^A\u0017";
      h[72] = "^\u0005Vc\u001e\u0002B\u001fT?\u0004\u0016R\u001c\u001f.\u0000\u001eT\u0019Ec\r\u0007XYD9\u0005\u001bBY^/\u0006\u0012R\u0003Bc<\u001bP\u000eT?%\u0019A\u0002Ei.\u0002X\u001bU(\u001e";
      h[73] = "28`)3\u001228wu?\u001d(swk?\b/\u0002'6k";
      h[74] = "\u0019m\u000bN\u0003\u001d\u0019m\u001c\u0012\u000f\u0012\u0003&\u001c\f\u000f\u0007\u0004WLPZ";
      h[75] = "pP5)X\u001apP\"uT\u0015j\u001b\"kT\u0000mjv3\u0001";
      h[76] = "i\u0003n7zhi\u0003ykvgsHyuvrt9+)&92";
      h[77] = "y|03Z\u000bef2o@\u001fuey~D\u0017s`#3I\u000e\u007f 6~K\u001be}8o[Pub>xF\n8G\u001atP\u0017xM;tM\u0010bG9m]\n";
      h[78] = "\u007f\u007f\u007f^3ece}\u0002)qsf6\u0013-yucl^(}`a6ҩ";
      h[79] = "\\wPC*\u0011WxA\fM\u0013BsAGv";
      h[80] = "bno==$~tma'0nw&p#8hr|=.!d2}g&=~2gq%4nh{=\u000b8`yf`&>c";
      h[81] = "?3<r}0#)>.g$3*u1f=9/uŨ";
      h[82] = "8w";
      h[83] = "W,&&*\u001bK6$z0\u000f[5ok4\u0007]05&1\u0003H2om.\u000bV*2&?\u000fU;oʻ";
      h[84] = " \u000b\"\u001cW\u0010 \u000b5@[\u001f:@5^[\n=1g\u0004\u000fN";
      h[85] = ":\u0015}1\u0019w:\u0015jm\u0015x ^js\u0015m'/;)L.";
      h[86] = "65ZN\fe65M\u0012\u0000j,~M\f\u0000\u007f+\u000f\u001cRU4";
      h[87] = "\b>93p!\u0014$;oj5\u0004'p~n=\u0002\"*3k9\u0017 p\u007f";
      h[88] = "Ag\u00008\u0011F]}\u0002d\u000bRM~Iu\u000fZK{\u00138\n^^yIѧ";
      h[89] = "Hh<@g\u0002Tr>\u001c}\u0016Dqu\rz\u0005B4(\u000ba\u0003Nt<@[\u0002Jx>\u001cF\u0012Sn2\u0000r";
      h[90] = "2H)\u0015x\u0010.R+Ib\u0004>Q`Xf\f8T:\u0015c\b-V`Ħ";
      h[91] = "\u000bB;]\u0003o\u000bB,\u0001\u000f`\u0011\t,\u001f\u000fu\u0016xy@Z";
      h[92] = "A0x\u001fT}A0oCXr[{o]Xg\\\n>\t\u000b ";
      h[93] = "\u000726o1'\u001b(43+3\u000b+\u007f\"/;\r.%o\"\"\u0001n47&<\u001c3\u007f1/3\u0011%#o\u0006$\r.%\b-&\r20\"7v)#%(,<";
      h[94] = "L\u0012}5\u000bIL\u0012ji\u0007FVYjw\u0007SQ(8\"U\u0014";
      h[95] = "D$!\u0011s%D$6M\u007f*^o6S\u007f?Y\u001ed\r(t";
      h[96] = "\u0016N!s\u0011p\nT#/\u000bd\u001aWh>\u000fl\u001cR2s\u0002u\u0010\u0012#+\u0006k\rOh-\u000fd\u0000Y4s&s\u001cR2\u0014\rq\u001cN'>\u0017";
      h[97] = ":HS\u001d\u0007[1GBRo[?HQ";
      h[98] = "8E[\u0012:\t$_YN \u001d4\\\u0012_$\u00152YH\u0012!\u0011'[\u0012Y>\u00199CO\u0012/\u001d:R\u0012ƒ";
      h[99] = "\r\u001ev-;~\u0011\u0004tq!j\u0001\u0007?`%b\u0007\u0002e- f\u0012\u0000?ʟ";
      h[100] = "\u000fC\u000b\u001ave\u0006M\bS5y\t^\u000fUwc\u0016M\u0012]tdBO\tP~i\u001f\u00026Frg\u0005X\u000fB~I\u0003H\u0003W";
      h[101] = "\u000br<tP:\u0015z&;\u0018:\u000fp>|\u0011!OU?{\u001d;\b|$";
      h[102] = "K5Dz\t(B;G3J4M(@5\b.R;]=\u000b)\u0006\u0019F0\u0001$";
      h[103] = "1}bX\u0017S-g`\u0004\rG=d+\u0015\tO;aqX\fK.c+\u0004\u0000H:jwXż";
      h[104] = "\u0019^4<\u0017J\u0005D6`\r^\u0015G}q\tV\u0013B'<\u0004O\u001f\u00022q\u0006Z\u0005_<`\u0016\u0011\u0015@:w\u000bKXe\u001e{\u001dV\u0018c#f\fP\u0018_";
      h[105] = "oR\r\u001aKroR\u001aFG}u\u0019\u001aXGhrhN\u0005\u0011)";
      h[106] = "\u0007\u0001\u0017:}\u001c\u0007\u0001\u0000fq\u0013\u001dJ\u0000xq\u0006\u001a;T%'GM\u0007\u000fuc\u00066SQ#'";
      h[107] = "\u001f]1FIv\u0003G3\u001aSb\u0013Dx\u000bWj\u0015A\"FRn\u0000Cx\rMf\u001e[%F\\b\u001dJx\u001a^m\u0014J$Fո";
      h[108] = "\u001ei2a\u001d`\u001ei%=\u0011o\u0004\"%#\u0011z\u0003Sw\u007fD8";
      h[109] = long.class;
      i[109] = "java/lang/Long";
      h[110] = "KQLO\f\u0019WKN\u0013\u0016\rGH\u0005\u0002\u0012\u0005AM_O\u001f\u001cM\rN\u0017\u001b\u0002PP\u0005\u0002\u0012\u0005AM_O;\u001aAM_0\u000b\u0005P\u0007y\u0004\u001f\u001fKM";
      h[111] = "_fc2\u0019rZsh2\u0012iVc*[9Cg";
      h[112] = "b)QzO\u0017~3S&U\u0003n0\u00187Q\u000bh5Bz\\\u0012duE1I\u0016d5Qz~\ra4D\u0007X\u0016y2X3";
      h[113] = "s\u000b%%{Ws\u000b2ywXi@2gwMn1c8%\u0006";
      h[114] = "s\"k\u0014:]s\"|H6Rii|V6Gn\u0018-\u000fo\u0002";
      h[115] = "\u0019\u0016}i\u0001\u0000\u0019\u0016j5\r\u000f\u0003]j+\r\u001a\u0004,8pUP";
      h[116] = "%\u001e\u001a7Y\u000f9\u0004\u0018kC\u001b)\u0007SzG\u0013/\u0002\t7B\u0017:\u0000Sè";
      h[117] = "y&PQ%Yy&G\r)VcmG\u0013)Cd\u001c\u0015Hq\u0002";
      h[118] = "b\u000e=sz$~\u0014?/`0n\u0017t>d8h\u0012.si!dR?+m?y\u000ft>d8h\u0012.s{2\u007f\u0019?3&\u0014{\u00194)[2\u007f\u0019?3,\u0012e\u001d4:m";
      h[119] = "\u0019\u00147y\u0019_\u0004\u0001o[XR\u001c\u0007";
      h[120] = "L,xY\u0002.P6z\u0005\u0018:@51\u0014\u001c2F0kY\u00196S21\u0012\u0006>M*lY\u0017:N;1Ȱ";
      h[121] = "\u0000\br2]c\t\u0006q{\u001em\u0016\u0013wpYnM ~qU\\\u0011\byu\\i";
      h[122] = ".M~(&W0Edg]w\rh";
      h[123] = "\u000f_}=tk\u0013E\u007fan\u007f\u0003F4pjw\u0005Cn=gn\t\u0003\u007fecp\u0014^4}cj\u0017Bhx([\u0016HtgVr\u0001T\u007faEq\u000eC\u007fprw\u000fC>Rej\tBt";
      h[124] = "Ph\u007f-*6Phhq&9J#ho&,MR=7w";
      h[125] = "k@i3\u0012\u0019wZko\b\rgY ~\f\u0005a\\z3\t\u0001t^ ћ";
      h[126] = "\u001d\u0005h!vs\u0001\u001fj}lg\u0011\u001c!lho\u0017\u0019{!ev\u001bYz{mj\u0001Y_ce\u007f\u0017\u0005Z{mj\u0001";
      h[127] = "V)lq>\u0000J3n-$\u0014Z0%< \u001c\\5\u007fq%\u0018I7%˵";
      h[128] = "}\u0016k\u000b\u00178}\u0016|W\u001b7g]|I\u001b\"`,(\u0013K";
      h[129] = "+5P0\u0002x7/Rl\u0018l',\u0019}\u001cd!)C0\u0019`4+\u0019џ";
      h[130] = "}6yv\u001f\u0018}6n*\u0013\u0017g}n4\u0013\u0002`\f<iDD*";
      h[131] = "D]#i\u0017eXG!5\rqHDj$\tyNA0i\f}[Cj\"\u0013uE[7i\u0002qFJjɼ";
      h[132] = "'5\u001c}fD;/\u001e!|P+,U0xX-)\u000f}}\\8+UǷ";
      h[133] = "\u0005{M\t\u00165\u0005{ZU\u001a:\u001f0ZK\u001a/\u0018A\n\u0012Hn";
      h[134] = "0=fJYd,'d\u0016Cp<$/\u0007Gx:!uJB|/#/Ƶ";
      h[135] = "\u001e.i{\u007f\u000b\u00024k'e\u001f\u00127 6a\u0017\u00142z{d\u0013\u00010 σ";
      h[136] = "\u0003z\u0013\u0012wq\u0003z\u0004N{~\u00191\u0004P{k\u001e@V\n/!";
      h[137] = "\u007f_q\tq1cEsUk%sF8Do-uCb\tj)`A8ʃ";
      h[138] = "l\u0007i2\u0003Kp\u001dkn\u0019_`\u001e \u007f\u001eLf[}y\u0005Jj\u001bi24Pv\u0018]y\u0005Jj\u001bi";
      h[139] = "\u0014\u0003nE\f\u0016\b\u0019l\u0019\u0016\u0002\u0018\u001a'\b\u0012\n\u001e\u001f}E\u0017\u000e\u000b\u001d'Ǩ";
      h[140] = "zy";
      h[141] = "z:\u0013v<=z:\u0004*02`q\u000440'g\u0000Smic";
      h[142] = "!,%-W\u0013=6'qM\u0007-5l`I\u000f+06-L\u000b>2lϲ";
      h[143] = "\u0018o\u001fD&I\u0018o\b\u0018*F\u0002$\b\u0006*S\u0005UZY{\u0019";
      h[144] = "\u0015\r>\u0015\t+\t\u0017<I\u0013?\u0019\u0014wX\u00177\u001f\u0011-\u0015\u001a.\u0013Q<M\u001e0\u000e\fwI\u001e0\u001e\u001a+\u0015>(\u001f\u0011-i\u001e0\u001e\u001a+~\u0015*\u0013\u000b \u001f5?\u0017\u001a-Z\u001c";
      h[145] = "D\u001eNkKgD\u001eY7Gh^UY)G}Y$\bp\u0010?";
      h[146] = "Y$\u0013W$\u000fE>\u0011\u000b>\u001bU=Z\u001a:\u0013S8\u0000W?\u0017F:ZՋ";
      h[147] = "7/<\u0012sU7/+N\u007fZ-d+P\u007fO*\u0015{\u000e)";
      h[148] = "s\u0017d\u0004i{o\rfXso\u007f\u000e-It|yKv^rboK@Ewan0wCw}";
      h[149] = "M\u000eQ^\u0014\u0004Q\u0014S\u0002\u000e\u0010A\u0017\u0018\u0013\t\u0003GRC\u0004\u000f\u001dQR{\u0011\u0012\u0019w\b_\u001c\u0015";
      h[150] = "r\u0018z\u0000k>n\u0002x\\q*~\u00013Mu\"x\u0004i\u0000p&m\u00063я";
      h[151] = "\u0016\u001eU6?S\u0016\u001eBj3\\\fUBt3I\u000b$\u0014*g\n";
      h[152] = "{U\u0017 ocgO\u0015|uwwL^mq\u007fqI\u0004 |f}\t\u0015xxx`T^|xxpB\u0002 X`qI\u0004\\xxpB\u0002Ksb}S\t*TbqJ6||{qw\u0011|ie0w\u0011|i";
      h[153] = "\u0000/\u001b\\`K\u001c5\u0019\u0000z_\f6R\u0011~W\n3\b\\sN\u0006s\u0019\u0004wP\u001b.R\u001b|J\n/\u0012\u0013~\u0010*+\u0019\u001cf}\u00000\u0011\u0013|Z";
      h[154] = "hp\u0012=c\u0018tj\u0010ay\fdi[p}\u0004bl\u0001=p\u001dn,\u0010et\u0003sq[p}\u0004bl\u0001=r\u0005fv[Vg\biv6{p\u0019Jg\u0006`p\nb";
      h[155] = "JzD*FTV`Fv\\@Fc\rgXH@fW*UQL&FrQOQ{\rvQOAmQ*qW@fWVQOAmQAZUL|Z z@HmWeS\u0005f`Fg_";
      h[156] = "\u000e)eF@`\u00123g\u001aZt\u00020,\u000b^|\u00045vF[x\u00117,\rDp\u000f/qFUt\f>,\u001aW{\u0005>pF՟";
      h[157] = "@9\u0006\u001bvfK6\u0017T\u001bbK*#\u001f)\u007fO6\u0013\u001f";
      h[158] = "2T";
      h[159] = "\t\u0007ha\u0000?\u0015\u001dj=\u001a+\u0005\u001e!,\u001e#\u0003\u001b{a\u001b'\u0016\u0019!Ծ";
      h[160] = "\u0010\u0001qr\\A\f\u001bs.FU\u001c\u00188?B]\u001a\u001dbrGY\u000f\u001f89XQ\u0011\u0007erIU\u0012\u00168.KZ\u001b\u0016drç";
      h[161] = "y&F0H6e<DlR\"u?\u000f}V*s:U0S.f8\u000f{L&x R0]\"{1\u000fʔ";
      h[162] = "\"M-Tu[\"M:\byT8\u0006:\u0016yA?waL \u0007";
      h[163] = "\\G*H\r_@](\u0014\u0017KP^c\u0005\u0013CV[9H\u0016GCYcՂ";
      h[164] = "}cG\fj\u001cayEPp\bqz\u000eAt\u0000w\u007fT\fy\u0019{?UVq\u0005a?cJy\u001dGeINk";
      h[165] = "\u000f\u0005\u0013v\u0019f\u0013\u001f\u0011*\u0003r\u0003\u001cZ;\u0007z\u0005\u0019\u0000v\nc\tY\u0011.\u000e}\u0014\u0004Z;\u0007z\u0005\u0019\u0000v\b{\u0001\u0003Z\u001d\u001dv\u000e\u00035<\u000fP\b\u0016\u0000";
      h[166] = "h\u00123@\fmt\b1\u001c\u0016yd\u000bz\r\u0012qb\u000e @\u0017uw\fz\u001c\u001bvc\u0005&@ε";
      h[167] = "3KaUk\u007f3Kv\tgp)\u0000v\u0017ge.q!J>\"";
      h[168] = "<@V\u0005kQ>^\u001ff`J![I\u001fg";
      h[169] = "r5)\u0013Lmr5>O@bh~>Q@wo\u000fi\u000b\u00110";
      h[170] = "6/\rn\u0000\\*5\u000f2\u001aH:6D#\u001e@<3\u001en\u001bD)1Dѥ";
      h[171] = "\u007f!v=Q$c;taK0s8?pO8u=e=J<`??vU4~'b=D0}6?А";
      h[172] = "JK-\u00076GVQ/[,SFRdJ([@W>\u0007-_UUdř";
      h[173] = "\u001b\u001e-vtx\u0007\u0004/*nl\u0017\u0007d;jd\u0011\u0002>vg}\u001dB+;eh\u0007\u001f%*u#\u0013\u0019#vO@\u001d\u0014#6Ee\u0015\u0018\t7k}\u001b\u0002/6r)0\u001e+/oc\u0013*%;s~\u0011\b\r*g}\u001c\u0005)+Gn\u0017\t9+";
      h[174] = "s/e?]\u0006o5gcG\u0012\u007f6,rC\u001ay3v?N\u0003uscrL\u0016o.mc\\]{(k?f>u%k\u007fl\u001b})A~B\u0003s3g\u007f[WX/cfF\u001d{\u001fcrD\u0014n2w\u007fK4n<ryF\u0010o\u001carJ\u0000o";
      h[175] = "lTP|\rIpNR \u0017]`M\u00191\u0013UfHC|\u0016QsJ\u00197\tYmRD|\u0018]nC\u0019\u0016";
      h[176] = "4[\r@.m(A\u000f\u001c4y8BD\r0q>G\u001e@5u+EDȦ";
      h[177] = "ug'\u0019 2ug0E,=o,0[,(h]`\u000e{n";
      h[178] = "[0`a\u001f\u0016[0w=\u0013\u0019A{w#\u0013\fF\n%}DF";
      h[179] = "l\u0004xW\u0011EZ!xW\u0006\u0019V.b\u001c\u0006\u0007V;emTY\u0001p-";
      h[180] = "\u0004y\u0019Z[\u000b\u0004y\u000e\u0006W\u0004\u001e2\u000e\u0018W\u0011\u0019C_G\u000f";
      h[181] = "\\P\bo\u001e%@J\n3\u00041PIA\"\u00009VL\u001bo\u0005=CNA$\u001a5]V\u001co\u000b1^GAϽ";
      h[182] = ":i.\u0001uq:i9]y~ \"9Cyk'Sh\u0019-";
      h[183] = "-]\u0000$5:-]\u0017x957\u0016\u0017f9 0gF?a";
      h[184] = "*\u0018D+aK6\u0002Fw{_&\u0001\rf\u007fW \u0004W+rN,Dqp`V \u0018kdpU\u0004:j";
      h[185] = "\\b\u0012](\u000f@x\u0010\u00012\u001bP{[\u00106\u0013V~\u0001];\nZ>\u0007\u00164\u001eVb[:\b\u001f]t\u0010\u0001?\b\u0000T";
      h[186] = "p$HE)\u0016l>J\u00193\u0002|=\u0001\b7\nz8[E:\u0013vxN\b8\u0006l%@\u0019(Mh9]\u0007?MV\u001bF\u00132\rS3Y\u000e7";
      h[187] = "]j\b\u000bBB]j\u001fWNMG!\u001fINX@PM\u001c\u001c\u001c";
      h[188] = "(\u0000n~\u0001'4\u001al\"\u001b3$\u0019'3\u001f;\"\u001c}~\u0012\".\\l&\u0016<3\u0001' \u001f3>\u0017{~6$\"\u001c}\u0004\u000131\u0017e";
      h[189] = "=ah3FQ!{jo\\E1x!~XM7}{3UT;=jkQJ&`!mXE+v}3qR7}{IFE$vc9uG&z`s";
      h[190] = "Du||\u0001~Z}f3\\\u007f\\qkp\u0001XZfo|B";
      h[191] = "l&W1Tdr.M~9~k7@\"\u001bei5";
      h[192] = "k\u0014\u001c,8lu\u001c\u0006cUvm\u0019\u000f.bpn\u001b";
      h[193] = "J<c\bNLT4yG,PS)";
      h[194] = "\u001em=\r;Y\u001em*Q7V\u0004&*O7C\u0003Wp\u0010e\u0004";
      h[195] = "}O&\u0019\"\u007f}O1E.pg\u00041[.e`uk\u0004|'";
      h[196] = "BEMxz/BEZ$v X\u000eZ:v5_\u007f\u0000e%u";
      h[197] = "\u001b\noo\td\u0010\u0005~ tq\u0002\u001f|c";
      h[198] = "[j9?X\"Gp;cB6WsprF>Qv*?C:Dtpս";
      h[199] = ".Mm\b-K2WoT7_\"T$E3W$Q~\b6S1S$Ȱ";
      h[200] = "'$\u0017U16;>\u0015\t+\"+=^\u0018/*-8\u0004U*.8:^\u001e5&&\"\u0003U$\"%3^Ў";
      h[201] = "JA8Up:V[:\tj.FXq\u0018n&@]+Uk\"U_qǒ";
      h[202] = "\u001d'L_v<\u0001=N\u0003l(\u0011>\u0005\u0012h \u0017;__m$\u00029\u0005˝";
      h[203] = "\u0003w\u0006S<^\u0003w\u0011\u000f0Q\u0019<\u0011\u00110D\u001eMADg\u0001";
      h[204] = "h\u0015\r\u0000\u0004Kh\u0015\u001a\\\bDr^\u001aB\bQu/H\u001c_\u001b\"\u0013\u0015O\u001aQYIA\u001b^";
      h[205] = "v\b\u000bd!-v\b\u001c8-\"lC\u001c&-7k2Nxz}<\u000e\u0013+?7GTG\u007fu";
      h[206] = "8*#dZ;$0!8@/43j)D'260dA#'4j/^+9,7dO/:=j8M 3=6då";
      h[207] = "\u0012%\u001fzy\u001b\u000e?\u001d&c\u000f\u001e<V7g\u0007\u00189\fzj\u001e\u0014y\u001d\"n\u0000\t$V$g\u000f\u00042\nzN\u0018\u00189\f\u0004g\u000f\u00042\n\u0001{\n\u001c#\u001d";
      h[208] = "\u0013q;3%9\u000fk9o?-\u001fhr~;%\u0019m(36<\u0015-=~4)\u000fp3o$b\u0019m(t#5RJ\u0011t/%\u0012F2i>8\u0005";
      h[209] = "`f";
      h[210] = "mBo\u0010!]mBxL-Rw\txR-Gpx*\u000e~\u00016";
      h[211] = "\u0019\u00033eK1\u0005\u001919Q%\u0015\u001az(U-\u0013\u001f eP)\u0006\u001dzř";
      h[212] = ",\u0005O\u0014\u0016D.\u001b\u0006l\u0019H7\u0018Z\t\u001a";
      h[213] = "\u00005L;D\u0015\u001c/Ng^\u0001\f,\u0005vZ\t\n)_;_\r\u001f+\u0005ɫ";
      h[214] = "\u0013Wg(#\u001d\u0018XvgA\u001e\u0017Q";
      h[215] = "(s\u000f&\r34i\rz\u0017'$jFk\u0013/\"o\u001c&\u001e6./\r~\u001a(3rFz\u001a(#d\u001a&:0\"o\u001cZ\u001a(#d\u001a[\u001c4\"d\u0006";
      h[216] = "\t<]a|A\u0015&_=fU\u0005%\u0014,b]\u0003 NaoD\u000f`[,mQ\u0015=U=}\u001a\u0005\"S*`@H\u0007w&v]\b\u0005_6CU\u0016>S!i";
      h[217] = "]9\rTxBA#\u000f\bbVQ D\u0019f^W%\u001eTcZB'D\u001f|R\\?\u0019TmV_.D\boYV.\u0018Tԍ";
      h[218] = "\\\u0011<\u0005\u0014^@\u000b>Y\u000eJP\buH\nBV\r/\u0005\u000fFC\u000fuN\u0010N]\u0017(\u0005\u0001J^\u0006uÄ";
      h[219] = "\u001a#\u0001nIc\u001a#\u00162El\u0000h\u0016,Ey\u0007\u0019Ft\u001c<";
      h[220] = "b[E\u0016?\u0003b[RJ3\fx\u0010RT3\u0019\u007fa\u0007\u0000dX";
      h[221] = "H=\u0000W{cT'\u0002\u000bawD$I\u001ae\u007fB!\u0013W`{W#IĄ";
      h[222] = "G}\u001e\"\u0015Z\u00175L:\u00141ȿ\u0005\u0018;\fX\u00079C`\u0014_\u001b";
      h[223] = "#\"LqW\u0006i\u007fI\"\u00169b3\n.CCx'\u001a-\u0002Vu2>4GAx/\u001a5.Ku!A\"\u0014V\u007f~\u0016N";
      h[224] = "qb\u0010xE\u0002-n\u0016.\u001bl-j\b)\u001a\u0000\u001f8OtElxvK-\u0010\u0005,{\u00063}";
      h[225] = "j\u0014{vK\f,PfwL~\u0012)@D}7\u00183\u001c0\\\u0019,\u0003nv\u0018\u0004-\u0004";
      h[226] = "%{wc2U/t4s%-{t0a,AI t>p-%x/b1\\~%#o&-";
      h[227] = "(X\u0013mdH+\u0006\u001co=%u\u0003\u001f7<HN\b\u0005=6^y&\f!_\u0015eZ\u0005=6Ah\u0017\u001bP";
      h[228] = "\\YE?L\u001f\u0001PE\"\rd\tVH=\u001b3Z\u0007\u001c`w_\u0016ZO&\u0011\u001b\u000e\u0006G9";
      h[229] = "1\u0011:?}rp\u0016+k%Iɴ+mx\u007f2iB8e%p|";
      h[230] = "],.jGF\u0017,04Nv¡\u001cq5E\u0019\u0000,;5[G\t";
      h[231] = "\u001b\u0006N}M1H\u0002\t'.ӡ']\u001a+^,K\u0005\u000f&_W\u0017\u0015K#C>C\u0018\u0006=.";
      h[232] = "H\u001eo8+HE\nahMIN\u0007_}$IN{an,^X\u001f|ptZ#\u0010ajt@M\u001dud$&";
      h[233] = "/!Y\u0013f0q1\u000bEk\nt0\u0000R;lyM_Pkdlp\u0015T*k\u0016";
      h[234] = ",E\u00196\u000e\bgX\u001b(\u0012reP\u001c2nKdZH8\tHhI\u0015;nKdZH8\tHhI\u0015;nKg\u0005H)TBdO\u001e:n";
      h[235] = "\u0002\u001fPZ\u001a\u001c\u0000\u0014W\u0007\"Ϋk\u0017QW[\u0015\u000f\u0013VR\u0018y[\fU\u000fO\u0010\u000f\u0001\u0018\u0011\"";
      h[236] = "P?X\u0007m\t]+VW\u000b\u0000A6RXb\u0003;?\\_s\u001c_\"B\u0007wg";
      h[237] = "vAEVjc'B\u000fM3\u0002&_\u001bCbc+C}P2o5\u0003\fR6k18GE:l7\u0005\rA{cM";
      h[238] = "p0\\\u0011`Fog\u0018\t\u001f@rpC\u001aeZf`@[pWsAG\u0010tYBm_\u0016cKWlXw%\u0004rbRN{Gte@w";
      h[239] = "\b\u0015}Ps#K\b/\u0001'Xq.\u00060JcUM{Q1 H\u001f*\u0005";
      h[240] = "kZ-F(&4W-C~Z<G?\u001c/\ro\u0016jHCc.Yl\u0013?<#YiE";
      h[241] = "\u0010-yFo\u0005N=+\u0010b?G&?\u0000:EEA\u007f\u0005bQS|5\u0001#^)";
      h[242] = "r;c0\u001dD'-!'eK{747\u0005/s>:3\u001eKn b7e";
      h[243] = "~ MCP\u0005|!V\u0015.Ad\"(\u0015_\u0004})AARIcD";
      h[244] = "v V\u0003\u0011W|>\u0010\u001d\u001f4(6\u0013\u0007\u001aX\u001afPWF\u000eM`\u0015\u000e\u0007K2?\u000f\u0005\u0000\nMa\u0015V\u0013Np+\u0011\u0017\u001c4";
      h[245] = "DJm\u0004[\u001b\u0007W?U\u000f`:k\rqb[\u0019\u0012k\u0005\u0019\u0018\u0004@:Q";
      h[246] = "B%\\l:}\u0012'\u001e$jB\u001e.\u0010=`.,yRg?~{z\u000blz&\u0005{\u0014%a {";
      h[247] = "\u000frz_[9P)~H\\@ң\u0014!_\u001a;Q}tB@yD";
      h[248] = "\u0006!8\u0004\u001cXT<!L\u00143S95Z\u0000d\u0000``\u0001Q3\u0006\"1D\u0013LY8:CR";
      h[249] = " D?)\u0015;#\u001at)oa/Wd*\u0003S{\u00168uP\u0004rZ;)\u0002m&Wv7o";
      h[250] = ">\u0007R$\\gz\u0006\t}D\u0004ŶcPsLe;\u001bW$Znj";
      h[251] = "6\u0007UR;+s\u0019EA0Nh\u001f[X='keRV:6t\u0001OHb2\u000f";
      h[252] = ";\"lW\r.\u007f1i\u0017\b\u0017Դ]4\u0011\\yz`~\u0015\u001dv\u0000";
      h[253] = ":<LT\u001dH18FVR5Z\u001fcs{sG\t\"\u000fJ[ak_\u0004NQc$";
      h[254] = "-gFt7m{x\u0006&o\fyhBG8jzhDp/7Z\u0005\u0005~/ijwGw/0&\u0005";
      h[255] = "bj[_R\u0018=1_HUaĢ\f\u0003@L\u0018$u\\\u001bH\u000f#";
      h[256] = ".eJpoXs J'\f\u001cx#_L=\u0014r%R+0\u001da8#'i\u000f&>M*}\u0001vX\u0013=3\u0000r1G0~\u001e\u001f";
      h[257] = "aI\u0019<\u001d~;\u0016\u0011\"\u0014\u00026G\u0019\"\tUe\u001aM{X\u0002aFD:\u001f| IL-\u000b";
      h[258] = "e\u001c\u0017\u0002dleAUXb\u0000ȋy\u0017\u001e)n%D]\u001aha_";
      h[259] = "w:\u001d\u000b`\re\"\u001eoƅad7\u001e\u0010t\u0013p$B\u001f\u0004Qkc\u0018\u0002m\u0005f.\u0006o";
      h[260] = "z#\u0016#\u0001\u0019. PqK%&qV \u001cI\u0014&\u001bzC%z`C|\u0004\u001f2vF|\u0000%";
      h[261] = "\u0010T\\)1\"\r^\u0003~]}\u000fES~1OX\u0004\b!f\u0018XECf>d]IWua\u0018\u0006S\u000bb%sSEIu]}\rXKb9`\u0013\u0000O\u00198w\u0003AH}%i[E3|2y\u001aBWa,!\u001e9\u0003hb|\u000fPWe/bb";
      h[262] = "zA?b^<y\u001ftb$fuRdaHT!\u0013?7\u001a\u0003|D<}\\h)R~j$3i\u0011`kMgd\\~\u0006";
      h[263] = "gt\u0019i|%/cIl1F2w\u000f\u0012h> fsjbzd&I4r(2+s";
      h[264] = "p7,#5:,;*ukT,?4rj8\u001ems(1T'/$}j)y\"x-\rd8m,\u007fd05 2\u0012";
      h[265] = "y;o\u0019O4%+.\u0014US.02\u0002C\u0004~mf\\\u0011Sy:0\u0014I6{!f\u001cI";
      h[266] = "\u0010\u0015v(2XUCa2o#ELu-\u0004NVwz43DUs{5\"GFc\u007f5$N*\u0012'o'AKOqi-A*\u0012ac1Y\u0017Xe\">#\u001aY$62JNTi(_";
      h[267] = "\nPvx\t\u0001T@$.\u0004;S[0 G\\U@#%kVX@-;5\u0002_\\+3STCZv;5";
      h[268] = "]Ed6TGX[fpM\"\u001aM|tIe\n$}fEZ\u001f@`x\u001d^d\u001dyu\u001bR\u0001\u0018gw]Kd";
      h[269] = "2B@&op6\u001eU\"S\"lOK6\u0004u3\u0012\u0010Z1tpGHam%hO";
      h[270] = "gjjK\u0006*&m{\u001f^\u0011ɮP8OW/dkyHF{<";
      h[271] = "\u001f\nJ1\u0000t\u0019\fT:\u0002\tǂ2\u0002{Wg\\\u000fH\u007f\u0016h&\u0002I>\u0002dOVDs\u001c\t";
      h[272] = "y\u0002\u0017OlI&\u0017U\u0017\u001cT{\u0000#BzD{\u0018\fFp/,\u0006YEf\u0012f\u0002\u0018J\u001c\u001fgC\fFuKj\u000e\u0012+";
      h[273] = "C2Rwoy\u0019k\u0017sj\u000b\u00043kr~wxoV+lj\u0019>Uaw3x";
      h[274] = "\u0016=\u0006K\u0019\u001b\u0002.ZDi\u0006\u0005*>Y\u0015\u0014\u00120:]\r\u0014\u0005V\u000b\r\u0004\u0011S'\t\t\u0000\u0015h";
      h[275] = "\nx\u0010Op5\u0015/TW\u000f3\b8\u000fDu)\u001c(\f\u0005`$\t\u001b\u0006Ss(\u001c'3Hd*u8\u0006R~-\u0016z\u000f\u0012kI";
      h[276] = "\"f``\f\u0006 mg=4ΘK=k!U\\3:<7^\r";
      h[277] = "~dlC\f\u0003$=)G\tq>ek[\u000b\u001dE9vG[I\u007fglJ\u0004\u0011E9wZ\u0002\u001b7c.\u001f\u0006\u001eE";
      h[278] = "^}`\\F`Lec8Μ\fO`hUDh\n}lV";
      h[279] = "1-ahY?'9cx#:0)Ze_4:3\u001foM.,2eaQe6U";
      h[280] = "2\"X<\u001b_q'K1\u001d3ˠ]O>\u0007Bo>\r7GW\u000b";
      h[281] = "`[v%n\u0019.\u0015 \"+`ѵj'h>\u001ca\u0013i&h\u001b$";
      h[282] = ">\b]\u001d]^d\u0014\r\u001b\u000f`ўdV\r\\\u000e\u007fY\u001c\t\u001d\u0001\u0005";
      h[283] = "k\u0005#\u001c<\u0019>\u0011.\u001fap+jv\u001c<\u000e;\u000f5\u001e:\u00116";
      h[284] = "<R\u0012\u0004f~cGP\\\u0016y(g\u0004\u0006}u7H\u0000\f\u0016\")\u001d\u0003\u001a+h-\\\f`";
      h[285] = "^\u0012|9/\u0002\u001d\u0006u+,\u007f\t\b`!m!\u000e\bz%\u0011\u0004\u000e\u0017v,rF\u0007WcH";
      h[286] = "{kc\u0013!.0)b\u0000uB,1l\u0005|\u0015|i1[(B'?`\u0019k&:!8\u001d";
      h[287] = "V[a\u001a\b?_Q3@s'CC\rR\u001f5RR\u0014K\u001c<Rc=Z\u000f!TRP\u0010\tm@EmZ\r,O?`[L8CV4V\u0001&.";
      h[288] = ":m# \u000649>~r]Lx5 f[ Y8!wR6F2+v[L9/vuEqs+7z?";
      h[289] = "\u001d\u001bD\u0003=eY\bAC8\\şd\u001f\u000e-=\u0019\u001c\u0018Y;6H";
      h[290] = "{&ny\u00109|mb\u007fPS5\u001dz+[\"#~8\"\u001b7";
      h[291] = "6Sy\u0000+2kN?\u001a*JΠ/9\u0006&1iFl\u001b|s|";
      h[292] = "z\\\u001b[/K~\u0000\u000e_\u0013\u0019$Q\u0010KDNz\u0006H'~\u0010&M\bNi\u00185\u0007";
      h[293] = "zie=z>'5u#&A%gs\"\u007f-\u001732y(}@vt+u'$3i/vA%en:c%8{6>\u0018";
      h[294] = "\u007fR\u001exOF{\t\u0007b4\u0014\u001cR\u0017 O@w\u0007\u0001bX8x\\EcLS-J\u0007t4";
      h[295] = "@uf\u0013\\s\u0015c$\u0004$u]b7\f_YKy9\u0012ISMd3h@r\u001cd&\u0003\u0015d^s^R^)Jec\u0018ZhE\u001f";
      h[296] = "\u0012a8\u000fb\u0010Hhj\u0002rsNcfS\u0003\u0017B2xFhBTpo>";
      h[297] = "\u0006\u00132p,E\u0004[/}o'ǀjwe.\\X\u0003\"xt\u001eM";
      h[298] = ".JQV//f\\TV+\u0015yWU\u000e<B&\f\u0001[P,k_\u0004\u0015jd}Z\u0004\u0011";
      h[299] = "pL.})x+Z()Dg!B$#(Uv\u0003\u007fuu\u0002qD%>.z/G<+D";
      h[300] = "\u0018\u001aL;a)\u001bI\u0011i:QNOTF?=LiOd<<J^OzXk@BBf48XDP{X";
      h[301] = "\u0006@[\u0000cwZL]V=\u0019ZHCQ<uh\u001a\u0005\u0001d\u0019QXS^<d\u000fU\u000f\u000e[ CZ\u0001Z'\u007fNZ\u0004\f[\"QEY\n \u007fXEDK[";
      h[302] = "Ds>@\u001bb\u0013rf@K\u0019\u0013y}BCc\u0011\u001e=G\u001bw\u0007#wCZx}'j\u0004W(\u0006pk\\Wx}";
      h[303] = "~E{\u00106.l]xtєB)I!\u0017,x}\u0018u\u0010?";
      h[304] = "\u001cm:\b<\u001dIy7\u000batĲ\u0002oYmJ\u0018k:M`IE";
      h[305] = "-\tLv+S-\u001c\u0019a8hz\u0006\u0018u9?-WD-UQz\u0007\u000f}%\n+\u0006\u0010~";
      h[306] = "(.@UE\b(,\u000bS\\bkjK\fT\u0018q~[\u000f\u0015\u0019|k}\nE\u0003mfq\u00009\u0007~vH\u0017]\u001a`.Ll\t\u0013.s]\u0005]\u001ecm0";
      h[307] = "\u000f\u0004BiD\u0014_\u0016Q6\u0006%s?q\u001cta5BW0\r\\\u0004\u0012E#R\u001e";
      h[308] = "0$f\u0017\u0005Sr\u007ffWnђ\u000b),\u0014\n]b}!Y\u00140";
      h[309] = "kS\u0011\\(\u0015;\rH\u001c\"h\r~/,\u0018hkS\u0011\\(\u0015;\rH\u001c\"";
      h[310] = "2\tI\rlUk\u0002R\f`0լ2\u0017\u0007a^s\u000f]\u0003 Q\t";
      h[311] = "QF\u001eY#\u001eQSKN0%\rE[^:I?\u0011\u0016\u0005a\u0019hMH_%^\fPV\u0007!%\rGFF&A\u0010Y\u001eB]";
      h[312] = "jL\u000b\u0011\"H8O\nV /В,A\t:L+]\u001aT6A<,";
      h[313] = "9n{rHW~pj\"N5GO_\u0016n59n{rHW~pj\"N";
      h[314] = "r1>fI\u0004o;a1%[m 11Ii=emj\u0015>rl)kLWm2 2%";
      h[315] = "2~ ~C\u0012-)df<\u00140>?uF\u000e$.<4G\u00031\u000f;\u007fW\r\u0000##y@\u001f\u0015\"$\u0018\u0006P0,.!X\u00136+<\u0018\f\u001fr!2qX\u0012??_";
      h[316] = "r\u001e\u0010fg>:]Vb2X.\bQy<4\u001c^\u0011#cfK\u000bPu4?6U])dXq\u001f\u001cw!e;\u001b]x[a0XR%=)s\u001eVp[";
      h[317] = "UBd kO\u0014M.c\u0016\\GGcwQL._es{DJ\u001axwx\"UBd kO\u0014M.c\u0016";
      h[318] = "\u0014\\[i6s\u0019HU9PE%t0;5vF_^6!x\u0016";
      h[319] = "o\u0012XSk\u000bm\u001fC\u0012)fǮu\u0004\u0005tW,\u0018\u0006\bo\u0016n";
      h[320] = ";\u0016lo\u0010\"o\t{yOOo\tlLu3{\r}x\u0011vf\t~\u001e";
      h[321] = "qp&-UE2r 2X $#d\rVD6#B\u001cu .!y+DD3?!/?";
      h[322] = "d:6|\u0004\u001c3;n|Tg?*jy5]'fa{\b\u0017#'n\u0001\f\nd*>z[\u000b<*n\u0001";
      h[323] = "I~LI~g[fO-У\u000bBbDU&t\u001e)KG";
      h[324] = "&,/~)U oq <4y=kx4XKj(&m\r\u001cjh\u007f>Wp4uh!F\u001c";
      h[325] = "qN{|5\u001e-\rlurn(\u001au\u007fm\u0002\u001aI5#:QMMs.d\u0014p\u0007woknw\r8qpS=\ty~\nT7Fge7\u001e3\u0007h\u001f0\u0014|\u0019s\"z\u0010=\u0016\t/{Q)\u001a`{v\u001c7w";
      h[326] = "d\u000f)\u0001wf5O7\u0007r\u0006\u00139\t+VW^E%\u0016a{>\u0014e\bg~";
      h[327] = "$g\bASIt=^JU4Ƶ\r\n\tYU\"u\r^O^s";
      h[328] = "_F\u0019N\u0000z[]_S\u000b\u0001ӄ:\u001d_\u0000p\u0000Y_V@ed";
      h[329] = "Q\n~M\u0004%\t\u001fsL\u007f,\u0005\u0018rZ\u0013\u001eR\\)\u0004BIR\u001e#S\u0005t\u0018\u001ab\\\u007f";
      h[330] = "hBBi}\u00124\u0013Za\u001aLg\u0006_kv~:A\u00055\u001a\u00134\u0007V}#Mw\u0001Qo\u001a\u00135FNa'\u0012jJ\u0007c\u001a";
      h[331] = "d\u0004\u0006@dD4LTXe/ӈ|\u0000\u0001>Q7\u0019C\u00038N:";
      h[332] = "r\b@\u0014(4,\u0018\u0012B%\u000e:d\u0007Do\u007f/\u0007EM/jK";
      h[333] = "]K\u001f{6{V\u0002\nxOrUF\u000f\u007f#@\u0001\u0007S$v\u0017W\u0003\u0002`tfU\u0007\u0006dO";
      h[334] = "_xh\t\u0004?\u000f\">\u0002\u0002Bч\u0012jA\u000e#Yjm\u0016\u0018(\b";
      h[335] = "-\u00178%\u00161?\u000f;AΨ]z\u000bh/\b`0\u000f) ";
      h[336] = "E\"2\u000f?<\u0015j`\u0017>WΥZ7A+6C\"0\u0016==\u0012";
      h[337] = "n\u0001pT\u0016 &B6PCF2\u00171KM*\u0000Aq\u0011\u0012yW\u00140GE!*J=\u001b\u0015Fm\u0000|EP{'\u0004=J*\u007f+\u0005s@V &\u0005v\u0016*\u007f,G2\u0017L7o\u00016B*";
      h[338] = "zCk\u0005 \ryNk\u0005<t\"EW\u001b;\u0012,eg\u000b=\u0012/Wp\u0011\u0013\u001f?_m\u0006ZN9\u000fd\u001ag\u0004=Nk`";
      h[339] = "'@\u00176B6e\u001b\u0017v)Ν\u001cF\u00111\u0015>\u007f\u0004J1U";
      h[340] = "RI\u001aEB]\\UQ_%I^J\u0005Xr\u001e\u0004\u001aZ4HIDV\u0006NFU\u000fL";
      h[341] = "%*>\u001fm\t72={ŭer6n\u0015sX82/\u001a";
      h[342] = "NC's^\bQ\u001d.*7\u0019[\u000b\u001a'K\u001b]\u0003_<\u0007\u0019\u0001\u001a6#Y\u0010Xs";
      h[343] = "}}\nFI` `L\\H\u0018Ę\u0001HE\u0000gvy\u0015XF}w";
      h[344] = "8hq\u0006\u0011\u001dl9%\u0001\u0002'mo6?\u0002K\u0002g%\u0004\u0017\\fz;\\\u0013'";
      h[345] = "\u0003W~vk S\u001f,njKы/xdn0_I9{q(F/xvh&YC&k\u007f9H/xvh&YC&k\u007f9H/";
      h[346] = "~i5.&_*v\"8y2$`\u000e9\fH\"f/3C\b?*'%~B;k(_";
      h[347] = "H\u007fJL\u0011[Bp\t\\\u0006#\u0016p\rN\u000fO$$I\u0011W#H|\u0012M\u0012R\u0013!\u001e@\u0005#";
      h[348] = "0\u0012\u0004Z\u0019\u0003'\u001a\u0017\u0010e\u000f0\t\u0007L\t=`JX\u0014eVlOV\u0017U\r<\u001f\u0019OeP'D\tQX\u001a#\u0005\u0006+";
      h[349] = "yPx\u0012(x\u007f\u0014s\u001cl\u001dӵo,@i`{\u0012i\u000b\"$'o,@(%<\u000bu\b;p!o,@(%<\u000bu\b;p!o,@(%<\u000bu\b;p!o,A0}3\u001djK?'0o'\u0001my/\u0006s\f gB";
      h[350] = "NU\u0018\u0006&oJ\t\r\u0002\u001a=\u0010X\u0013\u0016MjN\nMz /\u0001J\u0014\u0006%#\u0015YK";
      h[351] = "\u0013\u001dhU\"\u0005\u0001\u0005k1ƱiD\u00018_<T\u000e\u0005yP";
      h[352] = "X>v'\fT\u0010}0#Y2\u0004(78W^6~wb\b\u0002a+64_U\u001cu;h\u000f2[?z6J\u000f\u0011;;90\u000b\u001d:u3LT\u0010:pe0_\u000f>:?JQ\u0013u X\tI\\:w>A\n\u001a>\"X";
      h[353] = "/7l:r@{({,--{(l\u001a~R\u0014>y0fIw|pps-";
      h[354] = "\u001f\u001fc7gJ\u0019[h9#/Ӽ 7jrM^E1.yC\u001a";
      h[355] = "\u000f;m\u007fW{\bpay\u0017\u0011B\u0000y-\u001c`Wc;$\\u";
      h[356] = "E`LODV\u000f`R\u0011MfƂP\u0013\u0011L\u0014\u0006!N^\u001e\u001a\u000eP\u0013Z\u0012\b\u0005mY^S\u0007\u007f";
      h[357] = "{\u00020\"sy|I<$3\u001379$p8b#Zfyxw";
      h[358] = "_;}z4b\u0001`#:|\u0007НX$:}{V1~y/\u007f\u0017";
      h[359] = "$9\u0010[5Ia'\u0000H>,r6\u000et2Eq6\u001e0lN\u007f0\u0012U)Po#\u00190";
      h[360] = "m\u001e\u0018M\u0014.2\u0013\u0018HBR*\u000b\u0003\u000e\u0012)TY\b\u0011G52\r\u000eH\u0002+T";
      h[361] = "5fKt&2'~H\u0010%^bz\u001b~8c(~ZqB";
      h[362] = "j\u0003\f,8)x\u001b\u000fHԮEi\u0018\u0001';87\u0015]w";
      h[363] = "\rrRNay\t.GJ]+S\u007fY^\n|\r,\f2g*IjY\u000e/$\fsZ";
      h[364] = "KS=\u007f\u00011@\\<zVH\u001f[\"N\b4\u0019J?s\t\u0016\u001d]\"s\u0015HIZ>u\u001d.\u001fF8(\u0015H";
      h[365] = "y\u0017O\"G&*TU}\u000eE.\u0014WzS>C\u0002\u0013~O~2\u0000\u0017zKEy\u0017\u001b}Mx3\u0013Zr7";
      h[366] = ";\u0014,\f8\thB8\f7ydI9]n\u0015V\u001bt\u00031y;^tSsDqZ5\\\t";
      h[367] = "D?b^Z\\V'a:Ż0W2aENBC!=J>\u0000XfgWWTU+y:";
      h[368] = "W\u0015\u000fU\u001eJSP\u0016[O&НlHBPH^\u0000L\u0007IF\u000f";
      h[369] = "\fla\u001cST\th!\u000b\u00139т\rbD\u0018X\tue\u0013\u000eSX";
      h[370] = "\u0005l}B\r\b\u0005y(U\u001e3Yo8E\u0014_k>~\u0018H\u0002<8|X\u0017\tM3%\u001dN\u000e<";
      h[371] = "\u0015\u000bP\u0019_[\u0002\u0003CS#W\u0015\u0010S\u000fOeA\\\fY\u00132\u0015\u0002H\u0019DH\u001b\u001e\u0003\u0003#";
      h[372] = "\u0017@W\u0004l\u000e]ZR\u0016\u0000\u001cAZk\u0007m\u001dMV3\u0019jKW^XL|\t@&";
      h[373] = "A\u0004\u0007|bVV\f\u00146\u001eZA\u001f\u0004jrh\u0011SY1\u001eQQ\u000f\u000bjc\u000f\\S[\r";
      h[374] = "\u0005f_\b\u0012\u001ePp\u001d\u001fj\u000b\bh\u001a\u001e-\u001bai\b\u0012\u0012\u000e\u0005t\u0016J\u0016u\u0005f_\b\u0012\u001ePp\u001d\u001fj";
      h[375] = "}FZx\u0011t$\u001d\u001b?N\u000bӁx\u0019~\u000f3 \u0007@%Nt\u007f";
      h[376] = "&zPe!bf.Mbb\fQ\u0017\u0004u3q`yD!.v#";
      h[377] = "-z\n\nv1(v\u001e\u0019)Mrk\u0006\u0015r!@?EO*MslB\u000em&&z\u0000\u0019\u0015(xg\u0002\u000eq5f?\u0006u";
      h[378] = "7`quRK2}\"j\u001c0i}3n\u0004\\[)p1S\f\f}!u\u0012Wvs=>\b0";
      h[379] = "\u001d|\u0015S,F\u0010h\u001b\u0003JN\u001f|\u0013j.BNb\u0006\u0001{T\fu~";
      h[380] = "\u0014N,\u0019K\u0003D\u0014z\u0012M~ϫ$-^\u000f\u0000GAn\\\t\u001fJ";
      h[381] = "G\u0010^\u0011/\u0018[\u0001\u0019RP\u0010Z\u0000\u0006\n<\"\bFWThuFB\u001fT6\u0004F\u001a\u0001\tP";
      h[382] = ".\u001c[(\u000e\f<\u0004XLӛ`?\u0001S!\f\u0004z\u001cW\"";
      h[383] = "\u001f_mqgM\u001b\u0018<p\"'j*C\u0006\r~x\"ZK`\u001bNY;!d\\\u001fX~";
      h[384] = "\u001f\rz]IpK\\.ZZJj=\fsqJ\u001f\rz]IpK\\.ZZ";
      h[385] = "-*:3\u001b`)*vj\u0015\u000fq={l\u0017cCl:3K5\u0014k\u007flKml?wc\u00020\u0014";
      h[386] = "|\u000b7F\"W\"\u0006k\u0016EO\u007f\n;N)}/Ha\u0019EO}\u0017#R!RcO')";
      h[387] = "W\u0015ohU,\u000fE=d^\u0012\u0005D3}\\ER\u0018c \u000f\u0012W\u0014d(\f\"\fD4gT";
      h[388] = "d*>(\u0007\u0018%5!0\u001e~;*#3\u0005\u0012\t}nnS~;(>+\u0019\u001a&6f/b";
      h[389] = "]@c\u0002\u0016\u0004\u0001\u000bl\u0010*\u0014VF\n\u0015\u0013\u0016C\u0001{\u0017\u0017\u0012G:eCG\u0003\u0000KgGC\u0007;";
      h[390] = "PP\u000e\u0001k\u0010\bKK\u0003fv\u0012\\J\"<\b\u0004o[\f'\u0011\u00131\u000f\u000b;\u0017\u001bWY\u0017=J\u00131\u0006\u0016d\u0012\u0004XR\u001b)\fi";
      h[391] = "?\u0013\u0004#\tA?\u0011O%\u0010+|W\u000fz\u0018QfC\u001fyYDkV,s\u000fWgC\u0010F\u0014@e*\u000fs\u000eZbIMzNO\u0006";
      h[392] = "G\u0004\u0010\u001c<]W\u0011E\u001a\u0001Α;\u0004\u0007L:\u0018C\u0014\u0012\u0019<";
      h[393] = "]i(\u0007\u0016G\u0003yzQ\u001b}\t|iWN\u0006dj-SRF\u0015h)WV}^\u007f%PP@\u0014{d_*";
      h[394] = "\"X(\u0007&+ S/Z\u001eˆKDyTa>9Pj\bnN{K-Rs'/F`L\u001e";
      h[395] = "):.o\\4}kzhO\u000e|=iCXc~6\u0015iMok+qtS7oP";
      h[396] = "2lHg@r&\u007f\u0014h0{!{puL}6atqT}!\u0007E!]xwvG%Y|L7['Tm%cVjJ\u0000";
      h[397] = "+\u0018M,;V&\fC|]U9\u0000Oq&8/DKmfI-@Oi]\u0002:LHo`H>\rG\u0015";
      h[398] = "\u0018o\u0003Q\u001b9\u001dkCF[Tȷ\u000e\u0003Y\u001a=\u0019c\u0006]Z*Y";
      h[399] = "+'/3r6/{:7Ndu*$#\u00193+x{O>f,;?\"\"wkx";
      h[400] = "[P;^S\u0010\u000b\nmUUmȉ::\u0019\u0017\u0013\b_y\u001b\u0011\f\u0005";
      h[401] = "[j`\u001cUG^6j\u001dH!ǀ\u000b<[\u0000H\u0003jmXJSZ";
      h[402] = "\u001ev79;`@feo6ZW\u001api|+Cy2`<>'";
      h[403] = "#\u0014\u0015Z\u0017\f}OK\u001a_iywL\u001a^\u0015*\u001e\u0016Y\f\u0011k";
      h[404] = "V\u001d~AP!D\u0005}%ȑM\u0001\u0001.KNpK\u0005oD";
      h[405] = "_-)$+8\u000fw\u007f/-E˟G+l!$Y?,;7/\b";
      h[406] = "E$IUn\u001fR,Z\u001f\u0012\u0013E?JC~!\u0015s\u0013\u0018\u0012\nS*GBvON.D$n\rA.L@+\u0010E-*Xi\u001fE%N\u001dt\u001bFC\u001aU-\u0012E*NX`\f(";
      h[407] = ".\u001dxuB^~U*mC5ɦe~4\u0018K}\u0000=6\u001eTp";
      h[408] = "\u0007\t\"W\u0018iC\by\u000e\u0000\nǿm#UCl]\u000egT\u00185E";
      h[409] = "-|D2\u001c1}4\u0016*\u001dZȥ\u0004C4@3ue\u00127\n(,\u0004C4@3ue\u00127\n(,\u0004";
      h[410] = "aj\u0013r1\u007fa\u007fFe\"D6eGq#\u0013a4\u001a,O}6dPy?&geOz";
      h[411] = "\u0012a^ejR\u0000y]\u0001ȉ>\u0004nDpj]Fg\u0004e";
      h[412] = "8vG\n\r[kz\r\bNjǷ\u0014\r\u001d\u0005\u0015ah\b\u0011\u0011\u0006>\u0014\r\u001d\u0005\u0015ah\b\u0011\u0011\u0006>\u0014";
      h[413] = "%&glE1m(\"uF\rz$`tFaHr&%\u001b\r/8#pLd{5nn!";
      h[414] = "C(a9cl\u001cse.d\u0015ɃN9&b|\u0000rb}z{\u001c";
      h[415] = "EYI\u000er'GRNSJţ,QH\u00033.HUO\u0006pB\u001cJL['+HG\u0001EJ";
      h[416] = "\u0017WS;e\u0014N\f\u0012|:kĚi\u0013y0\u0005TTY}q\n.";
      h[417] = "9Tb\u00149H9Dp\u001e\"\"І+6Z3\u0013gA6J!\u0019|";
      h[418] = "\\'yCxX\u0000+\u007f\u0015&6\u0000/a\u0012'Z2\u007f\"K}6_8,\u001c:\u000b\u0015<m\u0013@";
      h[419] = "DA\u0003EpZ\u0006\u0018\u0004^rf\u001aIATw\n(\u0014\u0001\r!fE^\fZj[\u000fZMU\u0010";
      h[420] = "7pb@\u0014\u0005 xq\nh\u0002;ze]?Wk+=1Q\u0016g(j^U\u0016+qd";
      h[421] = "vj\":7\u0005ab1pK\tvq!,'; 3}vwl`d::/\u000f\"mz/K";
      h[422] = "\u0016\\c\u001f2SCJ!\bJS\u0015P'\r+^\t6`\\7UK\f;Zu\u0004\u00146a\u001e{V\b\u000b+\u001a:Yr";
      h[423] = "\u001f\u0013\u001fI\u0000nOIIB\u0006\u0013By\u001e\u000eDmL\u001c]\fBrA";
      h[424] = "ix`uR\u00112y+h\f./s\u0000eJO5{[}Z\u0016(l0(LT?\u0014";
      h[425] = "G#\u00053<~D\u007f\u001fn;O\u008d\u001cCgs.AdD0e%\u0010";
      h[426] = "E~\u001f{\u001d`\u0015$Ip\u001b\u001dљ\u0014\u001d3\u0017|Cl\u001ad\u0001w\u0012";
      h[427] = "\u0013\u0001BA\u000ehW\u0012G\u0001\u000bQý~\u001b\u0002\fmHG_\u0011\t-M";
      h[428] = "_\u0001%I];Y\u0005!\u0010\u0016IѸ=%LY1\u0001\\x\u001a_;\u0001=";
      h[429] = "VR>{U@P\u0011`%@!\tCz}HM;\u0012=!\u0010\u0018lJl%TY\u0007\u001fzgC!VQapLM\bLvo]!";
      h[430] = "s}(3\u0002\u0003/q.e\\m/u0b]\u0001\u001d\"u2\u0000VJ\"63T\u0017wh2r[m";
      h[431] = "\"#x!a\u000b 4e-8sӾQf$i\bc:32+\u001f\u001b5hv*\u000bp`~4=s";
      h[432] = "l)e\\5Gvv$[LΟ\f(}O&Bp2\"\u000e!";
      h[433] = "a\u0002e8\u001f*5\u0001#jU\u0016=P%;\u0002z\u000f\u0007ha^\u0016bGh5\u001f+(C):e";
      h[434] = "V\u0013\f\u0011\f\u007f\r]S\u0012U\u001d\u0002Z\u0016\u0004TfoLR\u0000H&\u001eNV\u0004L\u001dUYZ\u0003J \u001f]\u001b\f0";
      h[435] = "L\u0019&=\u000e\u0010E\u001alk\u001d*9,KJ)guRfl\u0011J\u000f\u0019{n\u000fV";
      h[436] = ")lp\u0015?\u0013;tsqԗ\u007f~p \u001f!B4ta\u0010";
      h[437] = "\u000b3\tQ&<Y~GS/\u0007ɑ\u000fAP67Pk\u0011VzmY\u000fH\u001ctc_f\u001c\u00119}2";
      h[438] = "'\u00016\u0015Sc0Pf\f/x7\u001cV\n@b\"\u001b2\u0017^:&`9VB{a\u0011;RF\u007fZP'PKn3\u0004*\u001dU\u0003";
      h[439] = "WLc0\r\u0001\u0012\fs<K\u007f\u0004\u001ae5\u001f\u0016\b#k5\u000f\u0012nGx`\u001c\u0005S\r|!\u0013\u007f";
      h[440] = "!hS3\bw%o]bY\u0007ϞR\b<Q\u007f`6\u0015\"\t{\u001bhWmP?klPc\u0001n\u001b";
      h[441] = "S\u0002 5@QV\u0006`\"\u0000<χc $\t\u0006\u0013\u0005s9FV\u0013c*-DX\u0004\n~ \tFi";
      h[442] = "O2K|eF\u001a$\tk\u001dVV2\b{gLM7sbrLS#\u0017\u007fl\u0014WX\u0017m%VS3B{gA+";
      h[443] = "M\u0016\u0006y\u0013\u001b\u001c\u0012Y*\u0013iԑ+^.\u0019\u0003\u001fY\u000f*FP\u001f";
      h[444] = "@X~\u0015%2\u001eU\"EB*CYr\u001d.\u0018\u0014\u001e)C}OR^{\u0017$+\u0017C\u007f\u0014B";
      h[445] = "5mFK\u0019\u0017s)[J\u001eeEJ}}>&\f/ZS\n\t~i\u001eN\u000b\u000e";
      h[446] = "_w9\u0004XD_bl\u0013K\u007f\bxm\u0007J(_(8X&F\byz\u000fV\u001dYxe\f";
      h[447] = "\\\u0005R\u000e\r\u0005K\rADq\t\\\u001eQ\u0018\u001d;\u000bY\nEHlM\u0019X\u0012\u0017\b\b\u0004\\\u0011q";
      h[448] = "-Xn\u0002\u0010[q\u001by\u000bW+|\u0018a\bKP\u0011\u000e%\fW\u0010`\f!\bS++\u001b-\u000fU\u0016a\u001fl\u0000/";
      h[449] = "T\\#`\u0013YP\u0019:nB5ԙ%d?STR]chE_\u0003";
      h[450] = "\u00174\u001dI\u0016<C+\n_IQC+\u001d`\u0012-G&aC\u001a*]\"\u0002\u0001\u0013jHF";
      h[451] = "t\u0007U*}],FV $!Եw\u0005`u\u001b,\u000b]!v\u0011u";
      h[452] = "*hp5\b\u0010z$p(\u000ea~;l\u000f\u000e\bm\u001dw!\u0016\u0006w;v8n[mnv>\u000f].0(+n";
      h[453] = ">\"N\u000f`g{b^\u0003&\u0019yzK\u0013r^i\u0013\u0015\u0014.w}._\u0010ox\u0007*\u001e\u000f~fyo^\u001fr \u0007";
      h[454] = "\u0004'u1\u001dc\u0000p\"l\u0011\u0011[qc<J}i #m\u0015\u0011\u0004 \"$OpYv$.O\u0011";
      h[455] = "cl*cQmtd9)-jof-~z??2r\u0012\u0014kcq1nN4ko8";
      h[456] = "\u0011;C[X4G9J\u0007\u0017\tOR\t\u001f\u0016gPoC\u001bWh*";
      h[457] = "y;/b~#::*?4\u001bҪ\u0005$6ec>a9(=gE";
      h[458] = "\tF+noS]Y<x0>]Y+O\nBI]:yn\u0007TY9\u001f";
      h[459] = "Z>8\u0001D-R:4X}xS&>^\u0011J\u0000fg\u0005C\u001d\\5e]\u0007\"_k.]}";
      h[460] = "\u000bv%v\u0015\u0007\u000b+g,\u0013kǙ\u0013%jX\u0005K.on\u0019\n";
      h[461] = ")\rx+ \u000bwSqx!h~Pq%&?)\b-}sh)\rx+ \u000bwSqx!";
      h[462] = "4\u0014m\u000fvB?]x\f\u000fK<\u0019}\u000bcyhX!P5.>\\p\u00144_<Xt\u0010\u000f";
      h[463] = "CB\u0001S\fX\u0017\u0011\u0012O\u0017f˴z\u0004N\u0012\t\u001f\u0007ZCNYx";
      h[464] = "<&\u000f.YEo&W$R+}sN\u0018DU\u0006$\n+G\u0011w/Sn\u001e\u0016\u0006.CiGFozN$Y+";
      h[465] = "\u0001v\u00132;d_{Ob\\t\u0016v\u00169'\u0019\u00002\u0012%gh\u00026\u0016!\\#\u0015:\u0011'ai\u0011{\u001e]";
      h[466] = "4ETJ-l5^MGb\u0006e_CFj\u0006kTK[ibvJ\u0013_\u0012caZRXv~\u007f\u0002V#wioCQGjw7G*F}gv@N[c?r;";
      h[467] = "B\u001c1D\\\u001fU\u0014\"\u000e \u0013B\u00072RL!\u0016Km\u0004\u0011vB\u0015)DG\fL\tb^ F^D6XI\u0012S\t(5";
      h[468] = "s\u001da)ldwAt-P=!\u0001n2<\u000fu@3lPg,\u0012rilcp\u0007vU";
      h[469] = "BnZ74*V}\u00068D7Qyb%8%Fcf! %QW8r>iR\u007f\u00058:(]\u0005";
      h[470] = ",PJgl\u000byDGd1bȹ?\u001ch\"\u0003)G\u001b?4\bx";
      h[471] = "\u0012JdT]dBXw\u000b\u001fUEOp\r@.(Y4\t\\nY[0\rXU\u0012L<\n^hXH}\u0005$";
      h[472] = "$(R[\u0003\"%#\u000fZUOǣAU\u001cY!e|\u001f\u0018\u0018.";
      h[473] = "rdm!1\u001e&59&\"$'c*\b+Y%\u000e3-.\\3j.3vXH";
      h[474] = "\u0005\u0003\b9\u001ckGM\u001bf\u001b\u0011Է}]$\brD\u0007\u001fj\u001b-C";
      h[475] = "\u007fy. J\u001e<m'2Ic8n1,\u0019$(\u0007.8\u000f\u0012\"dl1O\u0007F>+*\u0005];}?#\u0017^F";
      h[476] = "z.32\u0006Hz;f%\u0015s-!g1\u0014$zq3nxJ- p9\b\u0011|!o:";
      h[477] = "`\u00104:DBk\u001cw<^>!\u0006w8TD;\u0012g;\u0015Q6\u0007C\"PF;\u001ag#9L6\u0014<4\u0003Q<KkX";
      h[478] = "#{\u0002]h+`z\u0007\u0000\"\u0013МE\t\tskd!\u0014\u0017+o\u001f";
      h[479] = "wsu ;?c`)/K\"ddM270s~I6/0dY\u0017:$,qcs':tu\u0018";
      h[480] = "[\u0000\n&0v_\u0000F\u007f>\u0019\u0007\u0017Ky<u5F\n&a(b\u001e]! a\tKKc7\u0019R\u000b\b}6p\u0006\u0006Ec[";
      h[481] = "S\u0007L\u0016^SX^\tOY\"\fRM\u0012\u0003N>\u0003\bMY\u0019iP\b\u001f\u001c\u0019\u0018R\f\u001b\u0018\"";
      h[482] = "O0$E(/Kl1A\u0014}\u0011=/UC*Nas9-}I75\u0002-h\u001c &";
      h[483] = "\u0001k;\u0010\u00021T}y\u0007z7\u001c|j\u000f\u0001Z\n8n\u0013A+\b<j\u0017z`\u001f0m\u0011G*\u001bqbk";
      h[484] = "`}fp\u000ej`\u007f-v\u0017\u0000#9m)\u001fz9-}*^{48N \b|8-r\u0015\u0013k:Dm \tq='/)IdYtgv\u0016m0 j;\b\u0000";
      h[485] = "L:\u00058AyTxS:*e]\u0019[+E`K)<~P5H?\u00014TtGE";
      h[486] = "y\rU,W\fi\u0018\u0000*jӫ\u0005H\u000fg\u000bK}OXq\u0000\u001a";
      h[487] = "I\u00104d0A\b\u000f+|)'\u0016\u0010)\u007f2K$Gd!k'I\u0016n.4D\u0013\u001f<#$'";
      h[488] = "^\"\u001eo*\u0014\u0007)\u0005n&qЕ\u0019A#y\u0013\t&\u0019qjK^\u0019";
      h[489] = "\b-Wb@\u001f_,\u000fb\u0010dK!\u0001\u007f\rd\u000b:_q\u000bYA>\u001e~q]\\y\u0013.\n\n]!\u0013~q";
      h[490] = "W\u00175_\"=\u000b\u0007tR8Z\u0000\u001chD.\rPA>\u001bsZW\u0016jR$?U\r<Z$";
      h[491] = "\u001eF]r% \u0018@Cy']H\u0013S\u001c*9Z\u0013/-z0_E^/~4[~";
      h[492] = "\u0018\u007f\u000fX\u001b\u0017\flSWk\u000e\u000fr\u0006J\u000feVeRC\u0006\f\u0002h\u001f]k";
      h[493] = "S\u0005_#\u0019\u000eG\u0016\u0003,i\u0013@\u0012g1\u0015\u0001W\bc5\r\u0001@ ='\u0000\u0007\\\n^e\tGIn";
      h[494] = "p\rR\u0000CnoZ\u0016\u0018<hrMM\u000bFrf]NJG\u007fsnD\u001c@sfRq\u0007Wq\u000fMD\u001dMvl\u000fM]X\u0012?G\u0012\u0002Q{kJ_\u001c<";
      h[495] = "0nT;;''fGqG+0uW-+\u0019f7\u000bwxN&`L;#-di\f.G~,6S'.*!{MJ";
      h[496] = "\u0015$$hZu\u0011x1lf'K)/x1p\u0015zr\u0014_v\u0016'1(\u000buPu{";
      h[497] = "Zy<S*\u000eHa?7ДbIt?H>\u0010]gcGNRF 9Z'\u0006Km'7";
      h[498] = "\u0003U\u007f\u0014]\u000f\u0011M|pPcP\u0002.M\u0007\u001aWB.\f9]_\u0003#N@Z\u001f\u0003bp";
      h[499] = "K~tpB\u0015\nq>3?\u0014Wbd.R&Y{s'?\u0004Kvc,[AVr`J";
      h[500] = "  \u001dYJ\fc!\u0018\u0004\u00004Ђ\u001e\u0016\rQLgz\u000b\u0013\tH\u001c";
      h[501] = "<V1,M\u007f<Wv:V\u001aiF5\u001fyPO+,*Wb}O14\u000ff\u0006\u0010p<[kzVt'\u000e'\u0006";
      h[502] = "f\u0002]\u0005?Cf\u0017\b\u0012,x:\u0001\u0018\u0002&\u0014\bP]]qB_V\u0018Z'\u0002>P[\u0004y\u0017_\t\u000b\u00039\u0003;\u0014\u0015[=xe\u0010\\\u0004;\u0019cS\u0002Z.x";
      h[503] = ",(@Mp\"((\f\u0014~Mp?\u0001\u0012|!BoGM+r\u00153\u0014\u000e*1|(CLrM%#B\u0016v$q.\u000f\b\u001b";
      h[504] = "dnX1L\u001b8?@9+Ek*E3Gw6j\u001be+Ei7]/OXwoYTE]j9B)\u001bP6i%";
      h[505] = "C-E+ODT%Va3HC6F=_z\u0012{\u0018k\u000f-@7J5TP\u001e:\u0016e3";
      h[506] = "\u001d\u0018gga\u0011\u001b\u001eylclϿ /-6\u0002^\u001de)w\r$";
      h[507] = "h.!O[.e:/\u001f=\u0007EK!\u0013Vye%,\u0007X)";
      h[508] = "\u001f\u0013+A|0\u001bF,\u0019*ZӦyl\u001aokK\u0013hOh3\u001d";
      h[509] = "\u001a\u0003nBAL\u0013\tr\u0004StMXg^P#\u001e\u00026\u0006\u0003tXPqKX\u0017\u001aY1^";
      h[510] = "k\u001a%\u001f?j?\u00052\t`\u0007?\u0005%?Z{+\u00014\b>>6\u00057n";
      h[511] = "{&b\u0005Q\u000el.qO-\tw,e\u0018zY.x;tH\bw9z\u0010U\u0016/=";
      h[512] = "wbv\u000f}\u007fh<\u007fV\u0014nx)nw}j\u007f3~2f&}og[yxt6\u000e";
      h[513] = "w\u00070S*\"mXqTSœ\u0017\u0007 Eb\"~\u001cw\u0007:^-\u001cxW)cg\u00189XS";
      h[514] = "t&\nW\u007fA*6X\u0001r{6,[\u0007 \u001a+%6T9J#0\u000b\u001e=\u000b,J";
      h[515] = "i\u00158\byYl\u000b:N`<1\u00128i`X-\u0019DRf](\u000f Ox\u0005,t";
      h[516] = "`\u0015Hg0\u0004r\rK\u0003ωhc\u000eEl3\u0015=\u0003\u0019<";
      h[517] = " \u0004bDC\u0010\"\ty\u0005\u0001}ǰc>\u0012\b\u0000}\u001d?\rA\u001b{c=\u000f\b\u0013c^w\u000bI\u001c\u0019";
      h[518] = "IQMKhrM\rXOT+\u001bMBP8\u0019O\f\u001c\u000fT \u000b]MP)~\u0006\u0001\u001d7";
      h[519] = "#!BxT+zm\u00028\u0003\u0016pq\u0007G_kdq*\u0002]y~d\u0000f@g&`{";
      h[520] = "\b,\u000ekZe\u0003(\u0004i\u0015\u0018n\u0006=L+UhFZ`\ty\u000f;Qd\u0003{@";
      h[521] = "{1NWMH+k\u0018\\K5Җ[LD\fL8&\u001c\u001eZG>";
      h[522] = "\u0006\u001cBXpuXBK\u000bq\u0016QAKVvA\u0006\u0019\u0017\u000e \u0016\u0006\u001cBXpuXBK\u000bq";
      h[523] = "G\u001dicZk\u0000\bu8D\u000f\u0013\u000bo\u0006Oh\u0004\u000bi\"D\u000f\u0018\f+%MdM\u001ai25k\u0016^h&^>\u0000\u001c\u007f^QeD\u001dk5\u0004s\u0006\n\u0013";
      h[524] = "UK>\u001c\u0001W\u0002Jf\u001cQ,\bKi\u001d0\u0016\u0016\u0017i\u001b\r\\\u0012Vfa\tAU[6\u001a^@\r[fa";
      h[525] = "Roo\u0012S\u0010\u0001c%\u0010\u0010!š\r%\u001b[J\u0010<v\u0017\u0011HS";
      h[526] = "\u001c\u00119n`*\u000b\u0019*$\u001c&\u001c\n:xp\u0014KMa&,C\r\r3rz'H\u00107q\u001c";
      h[527] = "&\u0005ec`wv_3hf\nвog+jk \u0017`||`q";
      h[528] = "1<\u0001yxA#$\u0002\u001dԛ-'3\u001blxNe:[y";
      h[529] = ",:F\b\u0012z|d\u001fH\u0018\u0007_\u001ac~;\u0007,:F\b\u0012z|d\u001fH\u0018";
      h[530] = "\u000b]Due\u000e\u000fZA6\t\u0001\b\u0000\u0013amjQ\u0017Ghd\u0003\u0005\u001a\nv\t";
      h[531] = "~n\u0014U>3if\u0007\u001fB?~u\u0017C.\r)5G\u001erZ)sFJ8gcw\u0007EB";
      h[532] = ">^7'a\u0015x\u00031o\u001f\u001c.\u0002?\u0016f\f\"\u001f2tu\u0018!\u0016[y&\u001a?]*{\"\u001e;f";
      h[533] = "+t\u0001x\u0011Si/\u00018zY\u0010yK{\u001e]y-F6\u00000";
      h[534] = "Rhgn\r\t\u0018hy0\u00049\u0383X80\u0005K\u0011)e\u007fWE\u0019";
      h[535] = "\u0014\u001f\u0003\u000f\u000f\u0007\u0014\u001dX\u000f\u000bwHr_\u001bT\u000e\u0013\u0002_\u0019\u000f\u000e\u0017";
      h[536] = "1e\u0015%:x:<P|=\tn0\u0014!ge\\aRz18\u000bgQ#c7`-\u0018}0d\u000b";
      h[537] = "\tTb .y\u001bLaDĖ\u0015^H2*0(\u0014Ls%";
      h[538] = "_\u0001#dwtM\u0019 \u0000×\u0018\u000b\\\"ong\u000e\u0002(yv\u0018";
      h[539] = "U4\u001bjD9\rdIfO\u0007\u0007eG\u007fMPP9\u0017\"\u0011\u0007U5\u0010*\u001d7\u000ee@eE";
      h[540] = "s7\u0002D%i ;HFfXɁUK\u001e-9v-LI;2'";
      h[541] = "\u0011#JV;-R\"O\u000bq\u0015Ͻ\u001dA\u0002 mVy\\\u001cxi-";
      h[542] = "\u0010'|N3N\u0000uf\u001dSO\u00075b\u0018?}Qr;DSQ\u00032s\u001b0\u0013\nrf\u007fc[U-o\u00167V\u00183\u0002";
      h[543] = "J:/\u0016*p\u001b)oA=\u0010\u001f>j%+\u0010L!|@!j\u00177z\u0014L";
      h[544] = "\r\u0004jXkp\u001a\fy\u0012\u0017|\r\u001fiN{N[]5\u0014)\u0019\u001b\nrXszY\u00032M\u0017)\u0011\\mD~}\u001c\u0011s)";
      h[545] = "\u000f~<-SU\u001df?IР9\u001ec4$Q][~0'";
      h[546] = "bK\u0001Ll[<F]\u001c\u000bCaJ\rDgq6\rV\u00192&pM\u0004NmB5P\u0000M\u000b";
      h[547] = "/FE\u001f\u000e^\"RKOhh\u0003xr&\u0003U/\u001aHH\u000eA!J";
      h[548] = "]+u<[uJ#fv'y]0v*KK\nw-t\u0018\u001cL7\u007f Ax\t*{#'";
      h[549] = "Pbav,1P`*p5[\u0013&j/=!\t2z,| \u0004'J/7&\r7K\"67\u0004!T(<6\r[+5a5\u0013fa1 :ik`p46\u0000?m=*[";
      h[550] = "Ii\u001f3sJ\u0003s\u001a!\u001fƋrk\u0011rdO\u0019>\u00070s7HuJ$e\n\u0002q\u000b+\u001f\r\u0003i\u0004u.N\u0003s\u0012:\u001f";
      h[551] = "H=\u0010\u001aj\u0012H?[\u001csx\u000by\u001bC{\u0002\u0011m\u000b@:\u0017\u001cx-Ej\u0019\ru!O\u0016\u001d\u001ee\u0018Xr\u0000\u0000=\u001c#";
      h[552] = "\u0007zq&'\u007f\u0002&{':\u0019ɨ\u001bhs(fNi|`ti>+g'.tW\u007fjj0\u0019";
      h[553] = "\u001bE\u007f}mQ\fMl7\u0011U\u000f_uhj8\u0019\u001bqt*I\u001b\u001fup\u0011\u0002\f\u0013rv,H\bR}\f";
      h[554] = "\u0003k\u0016:^MGjMcF.á\u000f\u0014%\u0003U]fA8Y\u0017H";
      h[555] = "WHHR\u0014*Q\u000b\u0016\f\u0001K\bY\fT\t':\bK\bQsmP\u001a\f\u00153\u0006\u0005\fN\u0002KWK\u0017Y\r'\tV\u0000F\u001cK";
      h[556] = "A%R `B\u0010eL&e\":\tc\u000e\u001d\u0018\u000b)E6}IK7C3";
      h[557] = "^2Ys{Y\rdMst)\u0001oL\"-E3?\u000fyw\u0012d9K{.E\u00073U=0Kd";
      h[558] = "2d):n8om)'/Cgk$89\u00144:p`Uxyxs;1{h0\"m";
      h[559] = "\u00143h[\bv\u00170y\u000b@\u0019A/h.\\bU+{\u00061}Dzo\u0013Z(R8xk";
      h[560] = "#}\u007f{\u0006\u007f&!uz\u001b\u0019Ͽ\u001c!$\f'wz$x\u0006&j";
      h[561] = "?n_CCRk?\u000bDPh_I( \u0007\u0002>g\u001a\u001aSSj`\t";
      h[562] = "D\u001fpl\u0010\f\u0018\u0013v:Nb\u0018\u0017h=O\u000e*G%l\u0018bD\u0006kcC\u001e\u001b\u000bkf\u0015bGJ}l\u0019\u0012\u0014\u001cil\u0016b";
      h[563] = "\bf^\u000e}c\f:K\nA:ZzQ\u0015-\b\u000e;\tNA1Jj^\u0015<oG6\u000erq.\bb\\\u001b%#E|1";
      h[564] = "\u0019n\u001f2/h\u00193]h)\u0004ս\u000b\u001f1ib_g\u001fl+8Y";
      h[565] = "\bb>\b`x[\u007fqX`\u001eWw0R}re v\u0003\"%2*=\r~s[~0@`\u001e";
      h[566] = "(2\n\u0001\u0004\u0010r;X\f\u0014ss51\n\tH~;\u000eQ\b\u0003ce1";
      h[567] = "W7%\u0003/M\u0007ms\b)0Ң]'K%QQ% \u001c3Z\u0000";
      h[568] = "d\n\u0012K\u0000E5\u000eM\u0018\u00007ё7H\u0010\u0019V`OOG\u000f]1";
      h[569] = "1m@ZD\u0004t8\u001a\u0002\\oed^aT\u000elMOEP\u000b\nrK@L\u000bi0B\u0000Yo";
      h[570] = "ZQsX?>\rP+XoE\tA+AbEZPv\u001c2\u007f\u0004@$J?E";
      h[571] = "H\u0015,,Dp\u0002\u000f)>(ӋsO*o\u0012n\u0015\u001c.(H\r";
      h[572] = "cH+\u0016BLb\u0017'_@q<\u001ak\u0007H\u001d\u000eN._\u0016OYM)\u001aF\u0000`\u0013j\u001cA\u0012Y";
      h[573] = "aeWq\"m?h\u000b!Eubd[y)G2&\u0005\"E)j|\n&+ufz\\xE}acJy?s}(P\u001e|lp&Pb#ap#\u0006\u001e~~o~\u0000e#wocA\u001e";
      h[574] = "u\u0019\u0005cc;u\u0018Bux^.\u0002\u0001gb&(\u0000\u0014vu\u0015(\u0000\u001ap\u0018; \u0005\u0005q|&>]\u0001\n}1.\u001c\u0006n`/v\u0018}vc7\"\u0002\u00193~3!d\u0018ey&4\u0000\u0005{!\"O";
      h[575] = "\u000b\u0006|',\u0007X\u001b3w,aT\u0013r}1\rfD4,nP1N\u007f\"2\fX\u001aro,a";
      h[576] = ")x\u0018\u0010u4+s\u001fMMǽ@s@\u001b|i%qK\u001c!";
      h[577] = ";Lgj#8b\u0000'*t\u0005h\u001c\"U(x|\u001c\u000e\u0010*jf\t%t7t>\r^";
      h[578] = "9R\u0017kBF<\u000e\u001dj_ ϫ3J/\u001eNz\u000e\u0000+_A\u0000\t\ndAZ=C\u000e%N ";
      h[579] = "p'Q\u0001>T+vP\u001e=$,$M\u001b5H\u001es\nGb\u001dIsKJ<^t9O\u000b3$y8\u000e\u001f?M-5C\u0001R";
      h[580] = "e~\u001d&eL(!Qvb\"'+\u000520e7B[s`Z;#\u0006%fP;B]s!Ka,\u0010,m\u001bfB";
      h[581] = "X\u0000\u0002.\u007fm\bHP6~\u0006\u001fx\u0007)'y\u0005\u0013Waua\u0004";
      h[582] = "\u000eYB\tu\u0012\u001aJ\u001e\u0006\u0005\u0001\u000byI\u0010n\r\u0014VI\u001ca\rp\bZGk\u001aMB^\u0006d`";
      h[583] = "u\u0003\u0019\fP\b5\u000eLV\u000ek\u0093q\u001c\\V\u0001(\u001dODP\u00135q";
      h[584] = "/a\t~nXi%\u0014\u007fi*W\\2LXc]F9H^*/a\t~nXi%\u0014\u007fi";
      h[585] = "1\u000bI\u001b{\u0019r\tO\u0004v|dX\u000b;x\u0018vXw_{GhKM\u000b*\u0013oXw";
      h[586] = "K%_GD'HyE\u001aC\u0016ϯ\u001a\u0019\u001d\u0004sM+\u001aA\u001e.J";
      h[587] = "(\u001a@Zr\u001cv\n\u0012\f\u007f&u\u001b\u0012\u001fN\u001ckG\u0012\u0019sVo\u0006\u001dc";
      h[588] = "A\u001d:\u001a\u00135A\bo\r\u0000\u000e\u001d\u001e\u007f\u001d\nb/O:B]5xI\u007fE\u000bt\u0019O<\u001bUaxI\u007fE\u000bt\u0019O<\u001bUaxI\u007fE\u000bt\u0019O<\u001bUax";
      h[589] = "K\u0015\u0005\tj6\u000bA\u0018\u000e)XȬxS\bhf\u001b\u0004\f\u0005hcMxQ\u0019gd\u000f\b\tH(#\rxQ\u001aw>K\u0003\f\u0013w#\nxZ\u0005(<\u001d\u0011\u000e\be\"p";
      h[590] = "j&^\u0016cF7c^A\u0000\u0002<`K*1\n6fFM<\u0003%{7\u001aqE?v^N|\b!\u001b";
      h[591] = "E\u0005\"Kc\u000bAY7O_R\u0017\u0019-P3`CXs\u0006_\r\u0000T#MbG\u0004\u0015,7";
      h[592] = "Y\u0018iime\u001bCi)\u0006òb\u001e41\u007fj\u001fT.4m\u0006";
      h[593] = "Y>I<2!]%\u000f!9ZʋB\r86\"\u00199\t#p?\u0012";
      h[594] = "u\u001d4j\u0006L!\u0015;#[45\u0019.<\rQN^2,\u0000^<\u0004ki\u0004[N";
      h[595] = "\u0000\u0002\u00063s\u0013^YXs;vַa_s:\n\t\b\u00050h\u000eH";
      h[596] = "I\u00039T\u0017w\u001bNwV\u001eLշ?qU\u0007|\u0012[!SK&\u001b?x\u0019E(\u001dV,\u0014\b6p";
      h[597] = ";Lh\u0005[Bk\u00121EQ?OnVymn\u0002\u0011nZ\fU\u007fA0\u0003L_";
      h[598] = "U\u0006T\u001a,\u0000\u0017]TZGԥn\nRO{\u0000RW\u0017O,";
      h[599] = "\r\u0016E1\b~IQAu[\u0011JCW\bS^KIV)Y\u0011\u000bT\u001a!O,AP[.5!@\u0011O\"\\uM\\QO";
      h[600] = "\u001eye\u0013\r;\u001a%p\u00171i@tn\u0003f>\u001e'7o\ng\u001d\"6\u000fShD`2";
      h[601] = "\b\u001aIMWXXR\u001bUV3ØbLK\u000eHU\u000b\u0019VT\n@";
      h[602] = "m2yol\u001a5sze5f¦B*/<\b.\u007f`+}\u0007T";
      h[603] = "\u0002oB\u001f\u0018{EqSO\u001e\u0019zDncs#Tn\u0015N\u0011dJ\u007fEH";
      h[604] = "Hl\u001em\u0000,\u00186Hf\u0006Q˘\u0006\u001f*D/\u001bc\\(B0\u0016";
      h[605] = "\u0002II||-BT^zwMǞ4\fb*$XU]a`?\u00014";
      h[606] = "_]t>\u0014/\u0004\fu!\u0017_\u0003^h$\u001f31\n(\u007fD_\\I%*\u0002b\u0016Md%x";
      h[607] = "N\t12'\u001e\\\u00112Vлr\u0019\u0015a89OS\u0011 7";
      h[608] = "US:\\4*\n\b>K3Sɼ5a\\u(\u000b\\4A/j\u001e";
      h[609] = "x\u000f\u0016A[[{\r\u001dOU'ƣ0\u0004D\\V SFM\u001cCD";
      h[610] = "3\b{z\\?m\u0018),Q\u0005p\u0005(#\u001c\u00050\u001ev-\u001a8z\u001a7\"`";
      h[611] = "\rv\u001f\u0015]}\u000f>\u0002\u0018\u001e\u001fϥ\u000fY\u0000\u001es\bm[H\u0003~K";
      h[612] = "#M(-\u000ba'\u0011=)78qQ'6[\n&\u0017ya\f]&\u0016-<\u0007/\"Aza\u000b]";
      h[613] = ":6#P[@4*hJ<_:$8FPmn`b\u001a<F,15GX\u0003156!@A>5>E\u0005\\:6X]GS:><\u0018ZW9X5OGK0\";S\fQW";
      h[614] = "9ft+1ylp6<Ii!e6,2M<p,P-xew4;xn'`Lj3#3vq 7b<\f";
      h[615] = "U(\u007f\u001778E=*\u0011\nœ)m%\\k\u007fQjrJ`.";
      h[616] = "|&gf\u0007_?'b;Mgǭ\u0018l2\u001c\u001f;|q,D\u001b@";
      h[617] = "\u000fH0\u001dU\u0006\u0018@#W)\n\u000fS3\u000bE8_\u001eb\\)V\u001ePm\u0007U\t\u0013PhQ)URFb]Y\u0006\u0004RbR)";
      h[618] = "-\u0012t\u0012g\u0019+\u000bw\\x\u007fx\u0005z!{\u0004o\fo\u001c\\\u0016r\u0005\u0006WfGq\u0012gQ%\u0019/\u0007\u0006";
      h[619] = "P\"Jrq~\bf\u0000i,\u0003Л\u0018Kxhr\u000f{\tq(g";
      h[620] = "P$a#ZJ\f(gu\u0004$\u00048x{\u0006_i.<\u007f\u001a\u001f\u0018,8{\u001e$S;4|\u0018\u0019\u0019?usb";
      h[621] = "tA*<q-2B*.\u0000#jT?!Ws1\u0007ds\u0000(dX#6d5z\u0000'";
      h[622] = "Q\u0007NAT\u000e\u000f\u0017\u001c\u0017Y4\u0002\u0002\u0019\u001b\u0017]\u0012\u0007\txRNY\u0005\bE\u0018J\u0018\nr";
      h[623] = "y6&tyW&rwvx-9nym-A\u0019nyo\u000fD'c\u001e*3\u001c,t#`7]#\u000e";
      h[624] = "\u0006*\u001bU\u0006\u001f\u00142\u00181ƑsQ6K_\u0018N\u001b2\nP";
      h[625] = "#b5NTt1z6*`\u0018w?4EMgra>SU\u0018~ukN]q*x&P0";
      h[626] = "A$\u0011 b\u0018A1D7q#\u0016+E#ptAz\u0014v\u001c\u001a\u0016*R+lAG+M(";
      h[627] = "\u0004Vq\b\u0001B\u0016Nrlƻ.SJ!\u0002\u001f\u0013\u0019N`\r";
      h[628] = "\u000e+F\u00059\u001dR;\u0007\b#zY \u001b\u001e5-\tzIFgz\u000e*\u0019\b?\u001f\f1O\u0000?";
      h[629] = "JZ\u0002bg\u000eN\u0006\u0017f[\\\u0014W\tr\f\u000bJ\u0007P\u001eg@\u001f\u0003\u0000d<V\u0019W";
      h[630] = "==Qn%\u000bnkEn*{b`D?s\u0017P2\tg%{=<W-m\n`s\u0005#e{";
      h[631] = "C[$S|zE\u0000m\u0002m\u0016\u0017_9\u0007nAF\u0003o]\u0002,\u001cNd\u001dn*G\u00075\f";
      h[632] = "t(%b\u0015Ap\u007f4f\u0015>)58a\tW*O1o\u000eF5+,qVBN";
      h[633] = "\u000fuH\u0011\u0010/W<@\u0006F\u001e͏NX\u001e[oP-\u001a\u0017\u001bz4";
      h[634] = "h\u0014]I\u00060;\u0018\u0017KE\u0001ưv\u0014[Cz6\u001fAF\u00198#";
      h[635] = "_N\\L1\u0010\u000b\u001f\bK\"*\nI\u001bu\u0000`eA\bN7Q\u0001\\\u0016\u00163*";
      h[636] = "\u001d\u000eKvO\u0015\n\u0006X<3\u0019\u001d\u0015H`_+KW\u0014:\u000e|\u000b\u0000SvW\u001fI\t\u0013c3";
      h[637] = "n`,\u0000:\u0000n=nZ<lǮ\u0005,\u001cw\u0002.8f\u00186\rT";
      h[638] = "\u000e\u000eY*ll^T\u000f!j\u0011ƊdXm(o]\u0001\u001bo.pP";
      h[639] = "\u0001%1tz;\u0007!5-1IȦ\u00197qyp\u0004k1u})O";
      h[640] = "\u0019;G\u0016\u001boG6\u001bF|w\u001a:K\u001e\u0010EM}\u0010@L\u0012\u000b=B\u0014\u001avN F\u0017|";
      h[641] = "f{irX%1z1r\b^5\u007f;l\u00167%z+\u000fS$nx*2\u0019 /wP6\u0004g\"'+a\u0005?\"wP";
      h[642] = "GZnO\u0011RB^gKW>48$E\u0013O\u0019[fLSZ}";
      h[643] = "g6k!\"1g#>61\n09?\"0]ghi|\\308(*,ha97)";
      h[644] = "9cL;/|iq_dmMEB`A\u001b\u0017\u0003%Ybf42uKq9v";
      h[645] = ";y\u0014jLln(FfF\u0013x=\u001co\u000b\u0013d-Er\u000fx1;\u0007ew#qx\u0019d\u001ew|5\u0007\t";
      h[646] = "kg,W?^4uz\u0000_I?\u0019}X0Ph%y\u0004%T";
      h[647] = "`qN\u0004iXd6\u001f\u0005,2\u0016\f~u\u0013t\u001c\u0000nbT\bf&\u001f\u0003>\f!w\u001eF";
      h[648] = ":)BXILm(\u001aX\u00197x\"\u0016L\u001b79>JK\u0002\ns:\u000bDx\u000en}\u0006\u0014\u0003Yo%\u0006Dx";
      h[649] = "\u0013as\u001a\u0004\fRn{\r\u0010rAf&\u001e)I\u0013?~fD\b\u001bo9[\u000e\fZ`C";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = f(1628932173623381L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1628932173623381L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = f(1628932173623381L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'O' && var8 != 199 && var8 != 'Y' && var8 != 162) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 's') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Y') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/mixin/MixinHelper" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
