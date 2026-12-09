package org.rusherhack.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.serialization.Codec;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10017;
import net.minecraft.class_1011;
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
import net.minecraft.class_364;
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
import net.minecraft.class_9779;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_303.class_7590;
import net.minecraft.class_338.class_12233;
import net.minecraft.class_7172.class_7174;
import net.minecraft.class_7172.class_7277;
import net.minecraft.class_7172.class_7303;
import net.minecraft.class_758.class_4596;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4fc;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinOptions;
import org.rusherhack.client.api.events.client.chat.EventChatCommand;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse.Key;
import org.rusherhack.client.api.events.client.input.EventMouse.Move;
import org.rusherhack.client.api.events.client.input.EventMouse.Scroll;
import org.rusherhack.client.api.events.client.screen.EventResizeDisplay;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.network.EventPlayerConnection.Action;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.player.EventMove.FallOnBlock;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity.Armor;
import org.rusherhack.client.api.events.render.EventRenderEntity.ItemFrameParts;
import org.rusherhack.client.api.events.render.EventRenderEntity.State;
import org.rusherhack.client.api.events.render.EventRenderEntity.ItemFrameParts.Part;
import org.rusherhack.client.api.events.render.EventRenderEntity.Nametag.Check;
import org.rusherhack.client.api.events.render.EventRenderScreen.Background;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.events.world.EventChunk.Load;
import org.rusherhack.client.api.events.world.EventChunk.Unload;
import org.rusherhack.client.api.events.world.EventEntity.Add;
import org.rusherhack.client.api.events.world.EventEntity.Remove;
import org.rusherhack.client.impl.yd;
import org.rusherhack.client.impl.Ʃ;
import org.rusherhack.client.impl.ɾ;
import org.rusherhack.client.impl.Բ;
import org.rusherhack.client.impl.events.game.D;
import org.rusherhack.client.impl.events.game.ţ;
import org.rusherhack.client.impl.events.game.Ɔ;
import org.rusherhack.client.impl.events.game.Ʈ;
import org.rusherhack.client.impl.events.game.Ǽ;
import org.rusherhack.client.impl.events.game.Ȭ;
import org.rusherhack.client.impl.events.game.Ȼ;
import org.rusherhack.client.impl.events.game.ɇ;
import org.rusherhack.client.impl.events.game.ʊ;
import org.rusherhack.client.impl.events.game.ʕ;
import org.rusherhack.client.impl.events.game.ʛ;
import org.rusherhack.client.impl.events.game.Μ;
import org.rusherhack.client.impl.events.game.ϗ;
import org.rusherhack.client.impl.events.game.Ϣ;
import org.rusherhack.client.impl.events.game.ш;
import org.rusherhack.client.impl.events.game.ѡ;
import org.rusherhack.client.impl.events.game.ѵ;
import org.rusherhack.client.impl.events.game.ԟ;
import org.rusherhack.client.impl.events.game.Ր;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.client.impl.events.game.render.É;
import org.rusherhack.client.impl.events.game.render.Ő;
import org.rusherhack.client.impl.events.game.render.Ş;
import org.rusherhack.client.impl.events.game.render.ŭ;
import org.rusherhack.client.impl.events.game.render.ɗ;
import org.rusherhack.client.impl.events.game.render.ʰ;
import org.rusherhack.client.impl.events.game.render.ʳ;
import org.rusherhack.client.impl.events.game.render.π;
import org.rusherhack.client.impl.events.game.render.Ў;
import org.rusherhack.client.impl.events.game.render.Ъ;
import org.rusherhack.client.impl.events.game.render.ї;
import org.rusherhack.client.impl.events.game.render.ѳ;
import org.rusherhack.client.impl.events.game.render.Ҡ;
import org.rusherhack.client.impl.events.game.render.Ԑ;
import org.rusherhack.client.impl.events.game.render.Ճ;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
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
   private static final long a = yd.a(2438389824165003956L, 6683177084896148168L, MethodHandles.lookup().lookupClass()).a(135488811005380L);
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
      class_2248 var4 = var1;
      class_1297 var6 = var0;
      if (c<"Á">(var6, c<"O">(c<"Y">(-2935286300837598047L, var2), -2906149631817642629L, var2), -2912075099703284650L, var2)) {
         FallOnBlock var5 = new FallOnBlock(var4, c<"Á">(c<"O">(c<"Y">(-2935286300837598047L, var2), -2906149631817642629L, var2), -2900717299421249063L, var2));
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
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 20360472589784
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 7264558229964241273
      // 0c: lload 4
      // 0e: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: astore 7
      // 18: aload 7
      // 1a: aload 6
      // 1c: ifnonnull 43
      // 1f: instanceof net/minecraft/class_1309
      // 22: ifeq 70
      // 25: goto 33
      // 28: ldc2_w 7217800359361255286
      // 2b: lload 4
      // 2d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 7
      // 35: goto 43
      // 38: ldc2_w 7217800359361255286
      // 3b: lload 4
      // 3d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: checkcast net/minecraft/class_1309
      // 46: astore 0
      // 47: ldc2_w 7260901961813332828
      // 4a: lload 4
      // 4c: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: new org/rusherhack/client/impl/events/game/ï
      // 54: dup
      // 55: aload 0
      // 56: dload 1
      // 57: d2f
      // 58: invokespecial org/rusherhack/client/impl/events/game/ï.<init> (Lnet/minecraft/class_1309;F)V
      // 5b: iload 3
      // 5c: ldc2_w 7236231680099714030
      // 5f: lload 4
      // 61: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc2_w 7212025510907536160
      // 69: lload 4
      // 6b: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: return
      // try (10 -> 15): 16 java/lang/MatchException
      // try (13 -> 21): 22 java/lang/MatchException
   }

   public static boolean shouldTridentBoost() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 96297134105374
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -5614123787819913281
      // 0b: lload 0
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: ldc2_w -5552371751978404033
      // 15: lload 0
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ɲ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w -5554815864125124418
      // 1e: lload 0
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 2
      // 25: ifnonnull 95
      // 28: ifeq 91
      // 2b: goto 38
      // 2e: ldc2_w -5553921033197665872
      // 31: lload 0
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w -5552371751978404033
      // 3b: lload 0
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ɲ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w -5554709811639878490
      // 44: lload 0
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w -5554378723668914919
      // 4d: lload 0
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w -5549057682673176173
      // 59: lload 0
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: aload 2
      // 60: ifnonnull 95
      // 63: goto 70
      // 66: ldc2_w -5553921033197665872
      // 69: lload 0
      // 6a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: ifeq 91
      // 73: goto 80
      // 76: ldc2_w -5553921033197665872
      // 79: lload 0
      // 7a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: bipush 5
      // 81: bipush 2
      // 82: ishr
      // 83: dup
      // 84: dup
      // 85: pop2
      // 86: ireturn
      // 87: ldc2_w -5553921033197665872
      // 8a: lload 0
      // 8b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: bipush 0
      // 92: bipush 1
      // 93: dup
      // 94: pop2
      // 95: ireturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 37): 38 java/lang/MatchException
      // try (22 -> 43): 44 java/lang/MatchException
      // try (42 -> 55): 55 java/lang/MatchException
   }

   public static void sendPacket(class_2596<?> param0, CallbackInfo param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // try (10 -> 17): 18 java/lang/MatchException
      // try (12 -> 26): 27 java/lang/MatchException
      // try (22 -> 34): 35 java/lang/MatchException
      // try (39 -> 44): 44 java/lang/MatchException
      // try (48 -> 54): 54 java/lang/MatchException
      // try (67 -> 84): 85 java/lang/MatchException
   }

   public static void Ϯ(CallbackInfoReturnable<Float> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 18940951137011
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2016458721533544018
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 2017360988780980765
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 1946701589650389331
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull 6c
      // 28: ifeq 90
      // 2b: goto 38
      // 2e: ldc2_w 1946052645034420317
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 2017360988780980765
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 1958719844301688450
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 1947709344412378356
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w 1950216826437654654
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 6c
      // 62: ldc2_w 1946052645034420317
      // 65: lload 1
      // 66: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: ifeq 90
      // 6f: aload 0
      // 70: fconst_1
      // 71: ldc2_w 1948830847797597181
      // 74: lload 1
      // 75: invokedynamic s (FJJ)Ljava/lang/Float; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ldc2_w 1954138853595889509
      // 7d: lload 1
      // 7e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: goto 90
      // 86: ldc2_w 1946052645034420317
      // 89: lload 1
      // 8a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 35): 36 java/lang/MatchException
      // try (40 -> 49): 50 java/lang/MatchException
   }

   public static void spawnItemParticles(class_1799 var0, CallbackInfo var1) {
      long var2 = a ^ 41511734490600L;
      class_1799 var4 = var0;
      if (c<"Á">(c<"Á">(var4, 2660817232165683406L, var2), c<"Y">(2618957110957092365L, var2), 2619791284607345584L, var2)) {
         Ş var6 = new Ş();

         try {
            c<"Á">(c<"Y">(2662701160126632812L, var2), var6, 2663258538339494371L, var2);
            if (c<"Á">(var6, 2603450817141704272L, var2)) {
               c<"Á">(var1, 2657916480945255527L, var2);
            }
         } catch (MatchException var5) {
            throw c<"s">(var5, 2601656076338616134L, var2);
         }
      }
   }

   public static void onScreenInit(class_437 param0, List<class_4068> param1, int param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 12: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: new org/rusherhack/client/api/events/client/screen/EventScreen$BuildButtons
      // 1a: dup
      // 1b: aload 1
      // 1c: aload 0
      // 1d: invokespecial org/rusherhack/client/api/events/client/screen/EventScreen$BuildButtons.<init> (Lnet/minecraft/class_437;Ljava/util/List;)V
      // 20: astore 0
      // 21: astore 6
      // 23: aload 6
      // 25: ifnonnull 68
      // 28: iload 3
      // 29: ifeq 69
      // 2c: goto 3a
      // 2f: ldc2_w -3231908907433418631
      // 32: lload 4
      // 34: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: ldc2_w -3184938792465554349
      // 3d: lload 4
      // 3f: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: aload 0
      // 45: iload 2
      // 46: ldc2_w -3214595382496643871
      // 49: lload 4
      // 4b: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w -3235424932551044049
      // 53: lload 4
      // 55: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: goto 68
      // 5d: ldc2_w -3231908907433418631
      // 60: lload 4
      // 62: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: return
      // 69: new org/rusherhack/client/api/events/client/screen/EventScreen$Initialize
      // 6c: dup
      // 6d: aload 1
      // 6e: invokespecial org/rusherhack/client/api/events/client/screen/EventScreen$Initialize.<init> (Lnet/minecraft/class_437;)V
      // 71: astore 3
      // 72: ldc2_w -3184938792465554349
      // 75: lload 4
      // 77: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: aload 3
      // 7d: iload 2
      // 7e: ldc2_w -3214595382496643871
      // 81: lload 4
      // 83: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: ldc2_w -3235424932551044049
      // 8b: lload 4
      // 8d: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ldc2_w -3184938792465554349
      // 95: lload 4
      // 97: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: aload 0
      // 9d: iload 2
      // 9e: ldc2_w -3214595382496643871
      // a1: lload 4
      // a3: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: ldc2_w -3235424932551044049
      // ab: lload 4
      // ad: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: return
      // try (18 -> 22): 23 java/lang/MatchException
      // try (20 -> 38): 39 java/lang/MatchException
   }

   public static class_11743 getEndFlashState(class_11743 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 20286618600512
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1533728351836358881
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 1539778573028352049
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Č; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 38
      // 1f: ifnull 98
      // 22: goto 2f
      // 25: ldc2_w 1563531754355320558
      // 28: lload 1
      // 29: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: ldc2_w 1539778573028352049
      // 32: lload 1
      // 33: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Č; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ldc2_w 1564738642605553632
      // 3b: lload 1
      // 3c: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: aload 3
      // 42: ifnonnull 89
      // 45: ifeq 98
      // 48: goto 55
      // 4b: ldc2_w 1563531754355320558
      // 4e: lload 1
      // 4f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: ldc2_w 1539778573028352049
      // 58: lload 1
      // 59: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Č; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w 1552410566312184483
      // 61: lload 1
      // 62: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ldc2_w 1564055415592888903
      // 6a: lload 1
      // 6b: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: checkcast java/lang/Boolean
      // 73: ldc2_w 1559244478967338701
      // 76: lload 1
      // 77: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: goto 89
      // 7f: ldc2_w 1563531754355320558
      // 82: lload 1
      // 83: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: ifeq 98
      // 8c: aconst_null
      // 8d: areturn
      // 8e: ldc2_w 1563531754355320558
      // 91: lload 1
      // 92: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: aload 0
      // 99: areturn
      // try (8 -> 14): 15 java/lang/MatchException
      // try (22 -> 28): 29 java/lang/MatchException
      // try (27 -> 46): 47 java/lang/MatchException
      // try (51 -> 54): 54 java/lang/MatchException
   }

   public static boolean isUsingPortalGui() {
      long var0 = a ^ 121906276044142L;
      return c<"Á">(c<"Y">(-7167361013292568240L, var0), -7162573689863455026L, var0);
   }

   public static void onContainerClose(CallbackInfoReturnable<Boolean> var0) {
      long var1 = a ^ 85943448940468L;
      CallbackInfoReturnable var3 = var0;
      Ǽ var5 = new Ǽ();

      try {
         c<"Á">(c<"Y">(-4706336980687861456L, var1), var5, -4708055546462276673L, var1);
         if (c<"Á">(var5, -4720551610883761140L, var1)) {
            int var10003 = 3 & 5;
            c<"Á">(var3, c<"s">(true & true, -4734615934068051549L, var1), -4730712552893605342L, var1);
         }
      } catch (MatchException var4) {
         throw c<"s">(var4, -4735926977072411366L, var1);
      }
   }

   public static boolean shouldAddExplosionEffect() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 102628437466996
      // 06: lxor
      // 07: lstore 0
      // 08: new org/rusherhack/client/impl/events/game/render/Ա
      // 0b: dup
      // 0c: invokespecial org/rusherhack/client/impl/events/game/render/Ա.<init> ()V
      // 0f: astore 3
      // 10: ldc2_w 1043897140106744789
      // 13: lload 0
      // 14: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: ldc2_w 1040234820382325232
      // 1c: lload 0
      // 1d: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 3
      // 23: ldc2_w 1038558077055353727
      // 26: lload 0
      // 27: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: astore 2
      // 2d: aload 3
      // 2e: ldc2_w 1062049270637636812
      // 31: lload 0
      // 32: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: aload 2
      // 38: ifnonnull 60
      // 3b: ifne 5c
      // 3e: goto 4b
      // 41: ldc2_w 1046674583322197466
      // 44: lload 0
      // 45: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: bipush 2
      // 4c: bipush 3
      // 4d: ixor
      // 4e: dup
      // 4f: dup
      // 50: pop2
      // 51: ireturn
      // 52: ldc2_w 1046674583322197466
      // 55: lload 0
      // 56: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: bipush 0
      // 5d: bipush 1
      // 5e: dup
      // 5f: pop2
      // 60: ireturn
      // try (19 -> 26): 27 java/lang/MatchException
      // try (25 -> 38): 38 java/lang/MatchException
   }

   public static boolean shouldCancelBaseFeatureRendering() {
      long var0 = a ^ 121184364846239L;
      return c<"Y">(-3656090696575312368L, var0);
   }

   public static void resizeDisplay() {
      long var0 = a ^ 140158701013459L;
      c<"Á">(c<"Y">(1785829126355578711L, var0), new EventResizeDisplay(), 1787525805025678808L, var0);
   }

   public static Object[] shouldRenderChatBackground(class_7590 param0, class_332 param1, int param2, int param3, int param4, int param5, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 012: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: new org/rusherhack/client/impl/events/game/render/ԇ
      // 01a: dup
      // 01b: aload 1
      // 01c: aload 0
      // 01d: iload 2
      // 01e: iload 3
      // 01f: iload 4
      // 021: iload 5
      // 023: iload 6
      // 025: invokespecial org/rusherhack/client/impl/events/game/render/ԇ.<init> (Lnet/minecraft/class_303$class_7590;Lnet/minecraft/class_332;IIIII)V
      // 028: astore 0
      // 029: astore 9
      // 02b: ldc2_w 5427637305583484109
      // 02e: lload 7
      // 030: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: aload 0
      // 036: ldc2_w 5428188026849723970
      // 039: lload 7
      // 03b: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: bipush 3
      // 041: bipush 1
      // 042: dup
      // 043: pop2
      // 044: anewarray 4
      // 047: bipush 1
      // 048: dup
      // 049: pop2
      // 04a: dup
      // 04b: bipush 3
      // 04c: bipush 3
      // 04d: ixor
      // 04e: bipush 1
      // 04f: dup
      // 050: pop2
      // 051: aload 0
      // 052: ldc2_w 5440444552320575985
      // 055: lload 7
      // 057: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: aload 9
      // 05e: ifnonnull 087
      // 061: ifne 086
      // 064: goto 072
      // 067: ldc2_w 5457227697120753895
      // 06a: lload 7
      // 06c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: bipush 5
      // 073: bipush 2
      // 074: ishr
      // 075: dup
      // 076: dup
      // 077: pop2
      // 078: goto 08a
      // 07b: ldc2_w 5457227697120753895
      // 07e: lload 7
      // 080: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: bipush 0
      // 087: bipush 1
      // 088: dup
      // 089: pop2
      // 08a: ldc2_w 5455600536623432798
      // 08d: lload 7
      // 08f: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aastore
      // 095: dup
      // 096: bipush 1
      // 097: dup
      // 098: pop2
      // 099: bipush 4
      // 09a: bipush 1
      // 09b: dup
      // 09c: pop2
      // 09d: newarray 10
      // 09f: bipush 1
      // 0a0: dup
      // 0a1: pop2
      // 0a2: dup
      // 0a3: bipush 3
      // 0a4: bipush 4
      // 0a5: iand
      // 0a6: bipush 1
      // 0a7: dup
      // 0a8: pop2
      // 0a9: aload 0
      // 0aa: ldc2_w 5430568064638420062
      // 0ad: lload 7
      // 0af: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: iastore
      // 0b5: dup
      // 0b6: bipush 4
      // 0b7: bipush 5
      // 0b8: ixor
      // 0b9: dup_x2
      // 0ba: bipush 1
      // 0bb: dup
      // 0bc: pop2
      // 0bd: aload 0
      // 0be: ldc2_w 5454080519446964239
      // 0c1: lload 7
      // 0c3: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: iastore
      // 0c9: dup
      // 0ca: bipush 2
      // 0cb: bipush 1
      // 0cc: dup
      // 0cd: pop2
      // 0ce: aload 0
      // 0cf: ldc2_w 5422344095431867654
      // 0d2: lload 7
      // 0d4: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: iastore
      // 0da: dup
      // 0db: bipush 3
      // 0dc: bipush 1
      // 0dd: dup
      // 0de: pop2
      // 0df: aload 0
      // 0e0: ldc2_w 5456760004576800651
      // 0e3: lload 7
      // 0e5: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: iastore
      // 0eb: aastore
      // 0ec: dup
      // 0ed: bipush 2
      // 0ee: bipush 1
      // 0ef: dup
      // 0f0: pop2
      // 0f1: aload 0
      // 0f2: ldc2_w 5455308216920474334
      // 0f5: lload 7
      // 0f7: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w 5441566230386222751
      // 0ff: lload 7
      // 101: invokedynamic s (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: aastore
      // 107: aload 9
      // 109: ifnull 141
      // 10c: ldc2_w 5456644699279956543
      // 10f: lload 7
      // 111: invokedynamic s (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ifeq 136
      // 119: goto 127
      // 11c: ldc2_w 5457227697120753895
      // 11f: lload 7
      // 121: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: bipush 0
      // 128: goto 137
      // 12b: ldc2_w 5457227697120753895
      // 12e: lload 7
      // 130: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: bipush 1
      // 137: ldc2_w 5441637409884871410
      // 13a: lload 7
      // 13c: invokedynamic s (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: areturn
      // try (23 -> 52): 53 java/lang/MatchException
      // try (51 -> 64): 64 java/lang/MatchException
      // try (72 -> 153): 154 java/lang/MatchException
      // try (149 -> 160): 160 java/lang/MatchException
   }

   public static void onRenderBeaconBeam(CallbackInfo param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 25894475201738
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1314241640056344469
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w -1309314344708728645
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Č; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w -1351901777169461398
      // 22: lload 1
      // 23: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 58
      // 2b: goto 38
      // 2e: ldc2_w -1353118215749198236
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w -1309314344708728645
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Č; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w -1353118215749198236
      // 47: lload 1
      // 48: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: ldc2_w -1359089305985545710
      // 52: lload 1
      // 53: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (13 -> 25): 26 java/lang/MatchException
   }

   public static boolean isUsingNoSlowSneak() {
      long var0 = a ^ 33674256210710L;
      return c<"Á">(c<"Y">(5338288786047093290L, var0), 5393333187041498157L, var0);
   }

   public static void onRegisterPacket(class_2598 param0, class_9145 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 21451319607095
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1279052811931470954
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -1280204912820455037
      // 1b: lload 2
      // 1c: invokedynamic Y (JJ)Lnet/minecraft/class_2598; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 4
      // 23: ifnonnull 55
      // 26: if_acmpne 4b
      // 29: goto 36
      // 2c: ldc2_w -1241368241203405415
      // 2f: lload 2
      // 30: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: ldc2_w -1237314798685206617
      // 3a: lload 2
      // 3b: invokedynamic s (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: return
      // 41: ldc2_w -1241368241203405415
      // 44: lload 2
      // 45: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 1
      // 4c: ldc2_w -1240132523178997154
      // 4f: lload 2
      // 50: invokedynamic Y (JJ)Lnet/minecraft/class_2598; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: if_acmpne 6f
      // 58: aload 0
      // 59: ldc2_w -1284559777976680499
      // 5c: lload 2
      // 5d: invokedynamic s (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: goto 6f
      // 65: ldc2_w -1241368241203405415
      // 68: lload 2
      // 69: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: return
      // try (12 -> 19): 20 java/lang/MatchException
      // try (18 -> 29): 29 java/lang/MatchException
      // try (37 -> 42): 43 java/lang/MatchException
   }

   public static int getTabListItemColor(class_315 param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 82206302655342
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4438652059014455345
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: ldc2_w -4435672313809659316
      // 1a: lload 2
      // 1b: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ѱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w -4424424661780963122
      // 23: lload 2
      // 24: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: aload 4
      // 2b: ifnonnull b8
      // 2e: ifeq ad
      // 31: goto 3e
      // 34: ldc2_w -4423485431662661184
      // 37: lload 2
      // 38: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: ldc2_w -4435672313809659316
      // 41: lload 2
      // 42: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ѱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w -4416861805401804017
      // 4a: lload 2
      // 4b: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w -4423945875207389847
      // 53: lload 2
      // 54: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: checkcast java/lang/Boolean
      // 5c: ldc2_w -4427649621055798813
      // 5f: lload 2
      // 60: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: aload 4
      // 67: ifnonnull b8
      // 6a: goto 77
      // 6d: ldc2_w -4423485431662661184
      // 70: lload 2
      // 71: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: ifeq ad
      // 7a: goto 87
      // 7d: ldc2_w -4423485431662661184
      // 80: lload 2
      // 81: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: ldc2_w -4435672313809659316
      // 8a: lload 2
      // 8b: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ѱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: ldc2_w -4429893971649913304
      // 93: lload 2
      // 94: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: ldc2_w -4417893258406484898
      // 9c: lload 2
      // 9d: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: ireturn
      // a3: ldc2_w -4423485431662661184
      // a6: lload 2
      // a7: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: aload 1
      // ae: iload 0
      // af: ldc2_w -4418637157722574120
      // b2: lload 2
      // b3: invokedynamic Á (Ljava/lang/Object;IJJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: ireturn
      // try (12 -> 21): 22 java/lang/MatchException
      // try (20 -> 41): 42 java/lang/MatchException
      // try (26 -> 47): 48 java/lang/MatchException
      // try (46 -> 62): 62 java/lang/MatchException
   }

   public static void onTick(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 135725410727994
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6254782120209648485
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: iload 0
      // 13: istore 4
      // 15: iload 4
      // 17: aload 3
      // 18: ifnonnull b5
      // 1b: ifne 8b
      // 1e: goto 2b
      // 21: ldc2_w -6212523430651962732
      // 24: lload 1
      // 25: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: ldc2_w -6262943718250491145
      // 2e: lload 1
      // 2f: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: aload 3
      // 35: ifnonnull 74
      // 38: goto 45
      // 3b: ldc2_w -6212523430651962732
      // 3e: lload 1
      // 3f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: ldc2_w -6199364769065050651
      // 48: lload 1
      // 49: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ifnull 80
      // 51: goto 5e
      // 54: ldc2_w -6212523430651962732
      // 57: lload 1
      // 58: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: ldc2_w -6262943718250491145
      // 61: lload 1
      // 62: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: goto 74
      // 6a: ldc2_w -6212523430651962732
      // 6d: lload 1
      // 6e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: ldc2_w -6197796167757335763
      // 77: lload 1
      // 78: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: ifnonnull 8b
      // 80: return
      // 81: ldc2_w -6212523430651962732
      // 84: lload 1
      // 85: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: ldc2_w -6213058340173894498
      // 8e: lload 1
      // 8f: invokedynamic s (JJ)Lnet/minecraft/class_3695; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: sipush 14482
      // 97: ldc2_w 4134751558028355214
      // 9a: lload 1
      // 9b: lxor
      // 9c: invokedynamic u (IJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: ldc2_w -6197639628274383749
      // a4: lload 1
      // a5: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: ldc2_w -6199891559178908642
      // ad: lload 1
      // ae: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: iload 4
      // b5: ldc2_w -6228993224546103796
      // b8: lload 1
      // b9: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: astore 0
      // bf: ldc2_w -6259565701321007426
      // c2: lload 1
      // c3: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: new org/rusherhack/client/api/events/client/EventUpdate
      // cb: dup
      // cc: invokespecial org/rusherhack/client/api/events/client/EventUpdate.<init> ()V
      // cf: aload 0
      // d0: ldc2_w -6200283472499953982
      // d3: lload 1
      // d4: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: ldc2_w -6213058340173894498
      // dc: lload 1
      // dd: invokedynamic s (JJ)Lnet/minecraft/class_3695; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: ldc2_w -6230054658762032385
      // e5: lload 1
      // e6: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: return
      // try (10 -> 14): 15 java/lang/MatchException
      // try (13 -> 24): 25 java/lang/MatchException
      // try (19 -> 33): 34 java/lang/MatchException
      // try (29 -> 41): 42 java/lang/MatchException
      // try (46 -> 51): 51 java/lang/MatchException
   }

   public static void onGameShutdown() {
      long var0 = a ^ 109404630455716L;
      c<"Á">(c<"Y">(-8899409679587945918L, var0), -8885759830466293692L, var0);
   }

   public static void addParticle(class_2394 var0, double var1, double var3, double var5, CallbackInfoReturnable<class_703> var7) {
      long var8 = a ^ 109694759827682L;
      CallbackInfoReturnable var11 = var7;
      class_2394 var13 = var0;
      Ҡ var12 = new Ҡ(var13, var1, var3, var5);

      try {
         c<"Á">(c<"Y">(7636300246407913062L, var8), var12, 7637979085947348201L, var8);
         if (c<"Á">(var12, 7578175794706369370L, var8)) {
            c<"Á">(var11, null, 7570282767259553140L, var8);
         }
      } catch (MatchException var10) {
         throw c<"s">(var10, 7570751564301146700L, var8);
      }
   }

   public static void getMapDecorations(CallbackInfoReturnable<Iterable<class_20>> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 116156514603817
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -9069794345235882104
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w -9063740937210661032
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Č; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w -9016652482630377335
      // 22: lload 1
      // 23: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 58
      // 2b: goto 38
      // 2e: ldc2_w -9017407055495106169
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w -9063740937210661032
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Č; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w -9017407055495106169
      // 47: lload 1
      // 48: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: ldc2_w -9023622085484815286
      // 52: lload 1
      // 53: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (13 -> 25): 26 java/lang/MatchException
   }

   public static void onRenderTooltip(class_332 var0, List<class_5684> var1, int var2, int var3, class_8000 var4, int var5, CallbackInfo var6) {
      long var7 = a ^ 2067697994412L;
      List var10 = var1;
      class_332 var12 = var0;
      Ъ var11 = new Ъ(var12, var10, var2, var3, var4);

      try {
         c<"Á">(c<"Y">(-7226038003296506840L, var7), var11, c<"s">(var5, -7270972287461983078L, var7), -7250142736191775660L, var7);
         if (c<"Á">(var11, -7249259824138340076L, var7)) {
            c<"Á">(var6, -7230822954669290717L, var7);
         }
      } catch (MatchException var9) {
         throw c<"s">(var9, -7251124933417113598L, var7);
      }
   }

   public static void getBlockCollisionShape(class_2338 param0, class_2680 param1, class_3726 param2, CallbackInfoReturnable<class_265> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 104831324992440
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 2499683524495802137
      // 00c: lload 4
      // 00e: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: ldc2_w 2475622929349993107
      // 01c: lload 4
      // 01e: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: ifeq 083
      // 026: ldc2_w 2492647801665476981
      // 029: lload 4
      // 02b: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: aload 6
      // 032: ifnonnull 076
      // 035: goto 043
      // 038: ldc2_w 2470940160841568534
      // 03b: lload 4
      // 03d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: ldc2_w 2485746338693413039
      // 046: lload 4
      // 048: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ifnull 083
      // 050: goto 05e
      // 053: ldc2_w 2470940160841568534
      // 056: lload 4
      // 058: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: ldc2_w 2492647801665476981
      // 061: lload 4
      // 063: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: goto 076
      // 06b: ldc2_w 2470940160841568534
      // 06e: lload 4
      // 070: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: ldc2_w 2482972891147785831
      // 079: lload 4
      // 07b: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ifnonnull 08f
      // 083: return
      // 084: ldc2_w 2470940160841568534
      // 087: lload 4
      // 089: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: new org/rusherhack/client/impl/events/game/μ
      // 092: dup
      // 093: aload 1
      // 094: aload 0
      // 095: aload 2
      // 096: aload 3
      // 097: ldc2_w 2482212009826151204
      // 09a: lload 4
      // 09c: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: checkcast net/minecraft/class_265
      // 0a4: invokespecial org/rusherhack/client/impl/events/game/μ.<init> (Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_3726;Lnet/minecraft/class_265;)V
      // 0a7: astore 0
      // 0a8: ldc2_w 2496025596632323388
      // 0ab: lload 4
      // 0ad: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: aload 0
      // 0b3: ldc2_w 2496596257017130931
      // 0b6: lload 4
      // 0b8: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: aload 6
      // 0bf: ifnonnull 115
      // 0c2: aload 0
      // 0c3: ldc2_w 2481811254167830528
      // 0c6: lload 4
      // 0c8: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ifeq 0ff
      // 0d0: goto 0de
      // 0d3: ldc2_w 2470940160841568534
      // 0d6: lload 4
      // 0d8: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 3
      // 0df: ldc2_w 2454087447856026482
      // 0e2: lload 4
      // 0e4: invokedynamic s (JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ldc2_w 2473936909157926446
      // 0ec: lload 4
      // 0ee: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: return
      // 0f4: ldc2_w 2470940160841568534
      // 0f7: lload 4
      // 0f9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 3
      // 100: aload 0
      // 101: ldc2_w 2483768653784949473
      // 104: lload 4
      // 106: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w 2473936909157926446
      // 10e: lload 4
      // 110: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: return
      // try (12 -> 21): 22 java/lang/MatchException
      // try (16 -> 30): 31 java/lang/MatchException
      // try (26 -> 38): 39 java/lang/MatchException
      // try (43 -> 48): 48 java/lang/MatchException
      // try (64 -> 78): 79 java/lang/MatchException
      // try (73 -> 91): 91 java/lang/MatchException
   }

   public static void multiTaskHook(int param0, CallbackInfoReturnable<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 69658742130308
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7526419984105321947
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: iload 0
      // 14: aload 1
      // 15: astore 0
      // 16: istore 1
      // 17: ldc2_w -7525634336047413106
      // 1a: lload 2
      // 1b: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ц; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w -7533611056607644380
      // 23: lload 2
      // 24: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: aload 4
      // 2b: ifnonnull 40
      // 2e: ifne 3f
      // 31: goto 3e
      // 34: ldc2_w -7532575004492110806
      // 37: lload 2
      // 38: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: return
      // 3f: iload 1
      // 40: bipush -1
      // 41: bipush 1
      // 42: dup
      // 43: pop2
      // 44: aload 4
      // 46: ifnonnull 8c
      // 49: if_icmpne 73
      // 4c: goto 59
      // 4f: ldc2_w -7532575004492110806
      // 52: lload 2
      // 53: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: bipush 2
      // 5a: bipush 3
      // 5b: ixor
      // 5c: dup
      // 5d: dup
      // 5e: pop2
      // 5f: ldc2_w -7539701352622509848
      // 62: lload 2
      // 63: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: return
      // 69: ldc2_w -7532575004492110806
      // 6c: lload 2
      // 6d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: iload 1
      // 74: aload 4
      // 76: ifnonnull aa
      // 79: bipush 2
      // 7a: bipush 3
      // 7b: ixor
      // 7c: dup
      // 7d: dup
      // 7e: pop2
      // 7f: goto 8c
      // 82: ldc2_w -7532575004492110806
      // 85: lload 2
      // 86: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: if_icmpne a9
      // 8f: bipush 3
      // 90: bipush 4
      // 91: iand
      // 92: bipush 1
      // 93: dup
      // 94: pop2
      // 95: ldc2_w -7539701352622509848
      // 98: lload 2
      // 99: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: return
      // 9f: ldc2_w -7532575004492110806
      // a2: lload 2
      // a3: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: iload 1
      // aa: aload 4
      // ac: ifnonnull c8
      // af: ifne f1
      // b2: goto bf
      // b5: ldc2_w -7532575004492110806
      // b8: lload 2
      // b9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: ldc2_w -7539701352622509848
      // c2: lload 2
      // c3: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: ifeq f1
      // cb: aload 0
      // cc: bipush 5
      // cd: bipush 3
      // ce: ishr
      // cf: bipush 1
      // d0: dup
      // d1: pop2
      // d2: ldc2_w -7531370338835097453
      // d5: lload 2
      // d6: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: ldc2_w -7536403923458739438
      // de: lload 2
      // df: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: goto f1
      // e7: ldc2_w -7532575004492110806
      // ea: lload 2
      // eb: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0: athrow
      // f1: return
      // try (12 -> 21): 22 java/lang/MatchException
      // try (28 -> 35): 36 java/lang/MatchException
      // try (34 -> 50): 50 java/lang/MatchException
      // try (54 -> 63): 64 java/lang/MatchException
      // try (68 -> 79): 79 java/lang/MatchException
      // try (84 -> 87): 88 java/lang/MatchException
      // try (95 -> 109): 110 java/lang/MatchException
   }

   public static EventRenderFog onSetupFog(
      class_4596 var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      long var11 = a ^ 134481171135826L;
      float var13 = var1;
      class_4596 var15 = var0;
      EventRenderFog var14 = new EventRenderFog(var15, var5, var6, var7, var8, var9, var10, var13, var2, var3, var4);
      c<"Á">(c<"Y">(3191239138204539862L, var11), var14, 3192933430704693593L, var11);
      return var14;
   }

   public static void onRenderEntityState(class_1297 var0, float var1, CallbackInfoReturnable<class_10017> var2) {
      long var3 = a ^ 30960183061025L;
      float var5 = var1;
      class_1297 var7 = var0;
      State var6 = new State(var7, (class_10017)c<"Á">(var2, -4905592260874145091L, var3), var5);
      c<"Á">(c<"Y">(-4955391765359571803L, var3), var6, -4954818931521554902L, var3);
   }

   public static void onHitBlock(class_2338 param0, class_2350 param1, CallbackInfoReturnable<Boolean> param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 12: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: new org/rusherhack/client/impl/events/game/Ŭ
      // 1a: dup
      // 1b: aload 1
      // 1c: aload 0
      // 1d: invokespecial org/rusherhack/client/impl/events/game/Ŭ.<init> (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 20: astore 0
      // 21: astore 6
      // 23: ldc2_w -7945758884587706843
      // 26: lload 4
      // 28: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: aload 0
      // 2e: iload 3
      // 2f: ldc2_w -7992380918567700841
      // 32: lload 4
      // 34: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: ldc2_w -7967048867854281127
      // 3c: lload 4
      // 3e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: aload 0
      // 44: ldc2_w -7968980705469385959
      // 47: lload 4
      // 49: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: aload 6
      // 50: ifnonnull 90
      // 53: ifeq ae
      // 56: goto 64
      // 59: ldc2_w -7974785776153599473
      // 5c: lload 4
      // 5e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 2
      // 65: aload 6
      // 67: ifnonnull 94
      // 6a: goto 78
      // 6d: ldc2_w -7974785776153599473
      // 70: lload 4
      // 72: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: ldc2_w -7944698257554911690
      // 7b: lload 4
      // 7d: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: goto 90
      // 85: ldc2_w -7974785776153599473
      // 88: lload 4
      // 8a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: ifeq ae
      // 93: aload 2
      // 94: bipush 3
      // 95: bipush 5
      // 96: iand
      // 97: dup
      // 98: dup
      // 99: pop2
      // 9a: ldc2_w -7971926647503446346
      // 9d: lload 4
      // 9f: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: ldc2_w -7976889891249867465
      // a7: lload 4
      // a9: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: return
      // try (18 -> 36): 37 java/lang/MatchException
      // try (35 -> 44): 45 java/lang/MatchException
      // try (41 -> 52): 53 java/lang/MatchException
   }

   public static boolean isSpectator(boolean param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 29229801656903
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4373015950280810778
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: iload 0
      // 13: istore 4
      // 15: ldc2_w -4351575690468289978
      // 18: lload 1
      // 19: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: aload 3
      // 1f: ifnonnull 34
      // 22: ifeq 35
      // 25: goto 32
      // 28: ldc2_w -4344338398418849559
      // 2b: lload 1
      // 2c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: iload 4
      // 34: ireturn
      // 35: new org/rusherhack/client/impl/events/game/render/Ї
      // 38: dup
      // 39: invokespecial org/rusherhack/client/impl/events/game/render/Ї.<init> ()V
      // 3c: astore 0
      // 3d: ldc2_w -4369353877466663741
      // 40: lload 1
      // 41: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: aload 0
      // 47: ldc2_w -4369911301049053620
      // 4a: lload 1
      // 4b: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: aload 0
      // 51: ldc2_w -4355420722262220289
      // 54: lload 1
      // 55: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: aload 3
      // 5b: ifnonnull 81
      // 5e: ifeq 7f
      // 61: goto 6e
      // 64: ldc2_w -4344338398418849559
      // 67: lload 1
      // 68: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: bipush 4
      // 6f: bipush 5
      // 70: ixor
      // 71: dup
      // 72: dup
      // 73: pop2
      // 74: ireturn
      // 75: ldc2_w -4344338398418849559
      // 78: lload 1
      // 79: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: iload 4
      // 81: ireturn
      // try (10 -> 16): 17 java/lang/MatchException
      // try (27 -> 41): 42 java/lang/MatchException
      // try (40 -> 53): 53 java/lang/MatchException
   }

   public static void onCameraSetup(class_4184 param0, class_1297 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 00f: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: new org/rusherhack/client/impl/events/game/render/խ
      // 017: dup
      // 018: aload 6
      // 01a: aload 1
      // 01b: invokespecial org/rusherhack/client/impl/events/game/render/խ.<init> (Lnet/minecraft/class_4184;Lnet/minecraft/class_1297;)V
      // 01e: astore 0
      // 01f: ldc2_w -5104601423527227721
      // 022: lload 3
      // 023: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 0
      // 029: iload 2
      // 02a: ldc2_w -5077960802013323771
      // 02d: lload 3
      // 02e: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ldc2_w -5044747173853118773
      // 036: lload 3
      // 037: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: astore 5
      // 03e: iload 2
      // 03f: bipush -1
      // 040: bipush 1
      // 041: dup
      // 042: pop2
      // 043: aload 5
      // 045: ifnonnull 0d1
      // 048: if_icmpne 0ca
      // 04b: goto 058
      // 04e: ldc2_w -5061499528733209955
      // 051: lload 3
      // 052: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: aload 0
      // 059: ldc2_w -5057951886626814898
      // 05c: lload 3
      // 05d: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: aload 5
      // 064: ifnonnull 0a4
      // 067: goto 074
      // 06a: ldc2_w -5061499528733209955
      // 06d: lload 3
      // 06e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 1
      // 075: if_acmpeq 11f
      // 078: goto 085
      // 07b: ldc2_w -5061499528733209955
      // 07e: lload 3
      // 07f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: ldc2_w -5107974802969967874
      // 088: lload 3
      // 089: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w -5098948752553690286
      // 091: lload 3
      // 092: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: goto 0a4
      // 09a: ldc2_w -5061499528733209955
      // 09d: lload 3
      // 09e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: ldc2_w -5099102118255904202
      // 0a7: lload 3
      // 0a8: invokedynamic ¢ (Lnet/minecraft/class_1297;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc2_w -5107974802969967874
      // 0b0: lload 3
      // 0b1: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 0
      // 0b7: ldc2_w -5057951886626814898
      // 0ba: lload 3
      // 0bb: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w -5102147620899751255
      // 0c3: lload 3
      // 0c4: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: return
      // 0ca: iload 2
      // 0cb: bipush 3
      // 0cc: bipush 5
      // 0cd: iand
      // 0ce: dup
      // 0cf: dup
      // 0d0: pop2
      // 0d1: if_icmpne 11f
      // 0d4: ldc2_w -5099102118255904202
      // 0d7: lload 3
      // 0d8: invokedynamic Y (JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ifnull 11f
      // 0e0: goto 0ed
      // 0e3: ldc2_w -5061499528733209955
      // 0e6: lload 3
      // 0e7: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: ldc2_w -5107974802969967874
      // 0f0: lload 3
      // 0f1: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w -5099102118255904202
      // 0f9: lload 3
      // 0fa: invokedynamic Y (JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ldc2_w -5102147620899751255
      // 102: lload 3
      // 103: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: aconst_null
      // 109: ldc2_w -5099102118255904202
      // 10c: lload 3
      // 10d: invokedynamic ¢ (Lnet/minecraft/class_1297;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: goto 11f
      // 115: ldc2_w -5061499528733209955
      // 118: lload 3
      // 119: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: return
      // try (27 -> 35): 36 java/lang/MatchException
      // try (34 -> 46): 47 java/lang/MatchException
      // try (40 -> 53): 54 java/lang/MatchException
      // try (51 -> 64): 65 java/lang/MatchException
      // try (90 -> 95): 96 java/lang/MatchException
      // try (91 -> 113): 114 java/lang/MatchException
   }

   public static void getMaxInventoryArmorSlotStackSize(CallbackInfoReturnable<Integer> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 50524954054464
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6793920073953477601
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 6818605249903413584
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ԥ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 6824974345750117600
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull 6c
      // 28: ifeq 9f
      // 2b: goto 38
      // 2e: ldc2_w 6823789442867015150
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 6818605249903413584
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ԥ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 6791533862256398516
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 6824250436236796231
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w 6819491173201354189
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 6c
      // 62: ldc2_w 6823789442867015150
      // 65: lload 1
      // 66: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: ifeq 9f
      // 6f: aload 0
      // 70: sipush 25038
      // 73: ldc2_w 9058128292675900440
      // 76: lload 1
      // 77: lxor
      // 78: invokedynamic d (IJ)I bsm=org/rusherhack/mixin/MixinHelper.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: bipush 1
      // 7e: dup
      // 7f: pop2
      // 80: ldc2_w 6813203320862585750
      // 83: lload 1
      // 84: invokedynamic s (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w 6822181745186929366
      // 8c: lload 1
      // 8d: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: goto 9f
      // 95: ldc2_w 6823789442867015150
      // 98: lload 1
      // 99: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 35): 36 java/lang/MatchException
      // try (40 -> 56): 57 java/lang/MatchException
   }

   public static void preStupidArrowKeyShitInScreens(CallbackInfoReturnable<Boolean> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 67276015990875
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1633739503160249094
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w -1632144159736812436
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ә; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w -1608841843717551109
      // 22: lload 1
      // 23: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 58
      // 2b: goto 38
      // 2e: ldc2_w -1609499737925444875
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w -1632144159736812436
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ә; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w -1609499737925444875
      // 47: lload 1
      // 48: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: ldc2_w -1630483393132729958
      // 52: lload 1
      // 53: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (13 -> 25): 26 java/lang/MatchException
   }

   public static void onScreenshot(class_1011 var0, CallbackInfo var1) {
      long var2 = a ^ 103262802011490L;
      class_1011 var4 = var0;
      ѡ var6 = new ѡ(var4);

      try {
         c<"Á">(c<"Y">(-830447167594331162L, var2), var6, -828746254152255127L, var2);
         if (c<"Á">(var6, -816514295822068006L, var2)) {
            c<"Á">(var1, -835232057227205395L, var2);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, -824008917519988788L, var2);
      }
   }

   public static void onUnloadChunk(int var0, int var1, CallbackInfo var2) {
      long var3 = a ^ 10559760299477L;
      int var5 = var1;
      var1 = var0;
      c<"Á">(c<"Y">(-1959350871553961135L, var3), new Unload(new class_1923(var1, var5)), -1961062705033729570L, var3);
   }

   public static class_1297 getCurrentRenderEntity() {
      long var0 = a ^ 31615533639280L;
      return c<"Y">(-602091854622686178L, var0);
   }

   public static void onEntityPushed(class_1297 var0, double var1, double var3, double var5, CallbackInfo var7) {
      long var8 = a ^ 78016439493889L;
      CallbackInfo var12 = var7;
      class_1297 var14 = var0;

      try {
         if (!c<"Á">(var14, c<"O">(c<"Y">(-5463235390923649076L, var8), -5420578320921727466L, var8), -5405639164067934405L, var8)) {
            return;
         }
      } catch (MatchException var11) {
         throw c<"s">(var11, -5407816689230297169L, var8);
      }

      Ȭ var13 = new Ȭ(c<"Y">(-5468985121290245326L, var8));

      try {
         c<"Á">(c<"Y">(-5468861240496897147L, var8), var13, -5468310364660041462L, var8);
         if (c<"Á">(var13, -5420025471595768135L, var8)) {
            c<"Á">(var12, -5473083282180774770L, var8);
         }
      } catch (MatchException var10) {
         throw c<"s">(var10, -5407816689230297169L, var8);
      }
   }

   public static void getDayTime(CallbackInfoReturnable<Long> var0) {
      long var1 = a ^ 121138474293077L;
      String[] var3 = c<"s">(-8764680452848067596L, var1);

      ɾ var10000;
      label26: {
         try {
            var10000 = c<"Y">(-8771636648364023014L, var1);
            if (var3 != null) {
               break label26;
            }

            if (var10000 == null) {
               return;
            }
         } catch (MatchException var5) {
            throw c<"s">(var5, -8743813961504459269L, var1);
         }

         var10000 = c<"Y">(-8771636648364023014L, var1);
      }

      try {
         if (c<"Á">(var10000, -8745306723300137739L, var1)) {
            c<"Á">(
               var0, c<"s">(c<"Á">(c<"Y">(-8771636648364023014L, var1), -8741452145814008908L, var1), -8770189523497254726L, var1), -8739232905180503357L, var1
            );
         }
      } catch (MatchException var4) {
         throw c<"s">(var4, -8743813961504459269L, var1);
      }
   }

   public static void onRender2D(class_332 var0, float var1, int var2) {
      long var3 = a ^ 107772717936765L;
      int var5 = var2;
      class_332 var8 = var0;
      Stage var6 = c<"s">(var5, -6788839025816353205L, var3);
      c<"Á">(
         c<"s">(-6808931164575947559L, var3),
         a<"u">(31744, 7992014967592987230L ^ var3) + c<"Á">(var6, -6796530132424929980L, var3),
         -6795203907530800039L,
         var3
      );
      c<"Á">(c<"Á">(var8, -6792130410394775037L, var3), -6813084637770926115L, var3);
      EventRender2D var7 = new EventRender2D(var8, var1);
      c<"Á">(c<"Y">(-6816594560173484295L, var3), var7, var6, -6795031898161731963L, var3);
      c<"Á">(c<"Á">(var8, -6792130410394775037L, var3), -6798599416502201863L, var3);
      c<"Á">(c<"s">(-6808931164575947559L, var3), -6787629158856019272L, var3);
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
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 65619225312399
      // 006: lxor
      // 007: lstore 12
      // 009: ldc2_w 7892501250393616430
      // 00c: lload 12
      // 00e: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 14
      // 015: aload 0
      // 016: astore 17
      // 018: aload 1
      // 019: aload 14
      // 01b: ifnonnull 041
      // 01e: instanceof net/minecraft/class_10042
      // 021: ifeq 054
      // 024: goto 032
      // 027: ldc2_w 7889723830943030817
      // 02a: lload 12
      // 02c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: athrow
      // 032: aload 1
      // 033: goto 041
      // 036: ldc2_w 7889723830943030817
      // 039: lload 12
      // 03b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: checkcast net/minecraft/class_10042
      // 044: dup
      // 045: astore 16
      // 047: ldc2_w 7889770212855733807
      // 04a: lload 12
      // 04c: invokedynamic O (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: goto 055
      // 054: fconst_0
      // 055: fstore 15
      // 057: aload 1
      // 058: aload 14
      // 05a: ifnonnull 080
      // 05d: instanceof org/rusherhack/mixin/duck/ExtEntityRenderState
      // 060: ifeq 092
      // 063: goto 071
      // 066: ldc2_w 7889723830943030817
      // 069: lload 12
      // 06b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 1
      // 072: goto 080
      // 075: ldc2_w 7889723830943030817
      // 078: lload 12
      // 07a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: checkcast org/rusherhack/mixin/duck/ExtEntityRenderState
      // 083: dup
      // 084: astore 0
      // 085: ldc2_w 7881492066068184137
      // 088: lload 12
      // 08a: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: goto 093
      // 092: fconst_0
      // 093: fstore 16
      // 095: new org/rusherhack/client/api/events/render/EventRenderEntity
      // 098: dup
      // 099: aload 17
      // 09b: aload 1
      // 09c: dload 2
      // 09d: dload 4
      // 09f: dload 6
      // 0a1: fload 15
      // 0a3: fload 16
      // 0a5: aload 8
      // 0a7: aload 9
      // 0a9: aload 1
      // 0aa: ldc2_w 7874250744732611312
      // 0ad: lload 12
      // 0af: invokedynamic O (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: invokespecial org/rusherhack/client/api/events/render/EventRenderEntity.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_10017;DDDFFLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V
      // 0b7: astore 0
      // 0b8: ldc2_w 7896163610814257675
      // 0bb: lload 12
      // 0bd: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: aload 0
      // 0c3: iload 11
      // 0c5: ldc2_w 7871002924365941433
      // 0c8: lload 12
      // 0ca: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w 7872692196402784887
      // 0d2: lload 12
      // 0d4: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: iload 11
      // 0db: bipush -1
      // 0dc: bipush 1
      // 0dd: dup
      // 0de: pop2
      // 0df: aload 14
      // 0e1: ifnonnull 118
      // 0e4: if_icmpne 110
      // 0e7: goto 0f5
      // 0ea: ldc2_w 7889723830943030817
      // 0ed: lload 12
      // 0ef: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: aload 17
      // 0f8: ldc2_w 7880129238973849313
      // 0fb: lload 12
      // 0fd: invokedynamic ¢ (Lnet/minecraft/class_1297;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: goto 135
      // 105: ldc2_w 7889723830943030817
      // 108: lload 12
      // 10a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: iload 11
      // 112: bipush 2
      // 113: bipush 3
      // 114: ixor
      // 115: dup
      // 116: dup
      // 117: pop2
      // 118: if_icmpne 134
      // 11b: aconst_null
      // 11c: ldc2_w 7880129238973849313
      // 11f: lload 12
      // 121: invokedynamic ¢ (Lnet/minecraft/class_1297;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: goto 134
      // 129: ldc2_w 7889723830943030817
      // 12c: lload 12
      // 12e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: aload 0
      // 135: ldc2_w 7874067681266356023
      // 138: lload 12
      // 13a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 14
      // 141: ifnonnull 17a
      // 144: ifeq 16f
      // 147: goto 155
      // 14a: ldc2_w 7889723830943030817
      // 14d: lload 12
      // 14f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 10
      // 157: ldc2_w 7891941083255979264
      // 15a: lload 12
      // 15c: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: goto 16f
      // 164: ldc2_w 7889723830943030817
      // 167: lload 12
      // 169: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: aload 0
      // 170: ldc2_w 7874914258506668666
      // 173: lload 12
      // 175: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: ldc2_w 7890303081116384505
      // 17d: lload 12
      // 17f: invokedynamic s (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ifne 1a3
      // 187: bipush 1
      // 188: anewarray 1112
      // 18b: ldc2_w 7898488604911059765
      // 18e: lload 12
      // 190: invokedynamic s (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: goto 1a3
      // 198: ldc2_w 7889723830943030817
      // 19b: lload 12
      // 19d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: ireturn
      // try (10 -> 15): 16 java/lang/MatchException
      // try (13 -> 21): 22 java/lang/MatchException
      // try (35 -> 40): 41 java/lang/MatchException
      // try (38 -> 46): 47 java/lang/MatchException
      // try (77 -> 96): 97 java/lang/MatchException
      // try (95 -> 107): 107 java/lang/MatchException
      // try (118 -> 123): 124 java/lang/MatchException
      // try (129 -> 135): 136 java/lang/MatchException
      // try (134 -> 144): 145 java/lang/MatchException
      // try (153 -> 162): 163 java/lang/MatchException
   }

   public static void onInteract(
      class_1657 param0, class_1297 param1, class_3966 param2, class_1268 param3, CallbackInfoReturnable<class_1269> param4, int param5
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 48846059470761
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -1251477531315326200
      // 00c: lload 6
      // 00e: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 025: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: aload 0
      // 02b: ifnonnull 047
      // 02e: ldc2_w -1288290836469190366
      // 031: lload 6
      // 033: invokedynamic Y (JJ)Lorg/rusherhack/client/api/events/player/EventInteract$Action; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: aload 0
      // 039: goto 052
      // 03c: ldc2_w -1271147835738055417
      // 03f: lload 6
      // 041: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: ldc2_w -1245957671019206653
      // 04a: lload 6
      // 04c: invokedynamic Y (JJ)Lorg/rusherhack/client/api/events/player/EventInteract$Action; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: aload 0
      // 052: invokespecial org/rusherhack/client/api/events/player/EventInteract.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_1268;ZLorg/rusherhack/client/api/events/player/EventInteract$Action;Lnet/minecraft/class_3966;)V
      // 055: astore 9
      // 057: ldc2_w -1246695324896224979
      // 05a: lload 6
      // 05c: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: aload 9
      // 063: iload 5
      // 065: ldc2_w -1288736789137454689
      // 068: lload 6
      // 06a: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w -1267908337928017583
      // 072: lload 6
      // 074: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: aload 9
      // 07b: ldc2_w -1269917150037193711
      // 07e: lload 6
      // 080: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: aload 8
      // 087: ifnonnull 0ca
      // 08a: ifeq 0c8
      // 08d: goto 09b
      // 090: ldc2_w -1271147835738055417
      // 093: lload 6
      // 095: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 4
      // 09d: dup
      // 09e: ldc2_w -1248388244601480710
      // 0a1: lload 6
      // 0a3: invokedynamic Y (JJ)Lnet/minecraft/class_1269$class_9857; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w -1277821929080698305
      // 0ab: lload 6
      // 0ad: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w -1271011301808707781
      // 0b5: lload 6
      // 0b7: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: return
      // 0bd: ldc2_w -1271147835738055417
      // 0c0: lload 6
      // 0c2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: iload 5
      // 0ca: bipush -1
      // 0cb: bipush 1
      // 0cc: dup
      // 0cd: pop2
      // 0ce: aload 8
      // 0d0: ifnonnull 109
      // 0d3: if_icmpne 2c2
      // 0d6: goto 0e4
      // 0d9: ldc2_w -1271147835738055417
      // 0dc: lload 6
      // 0de: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 9
      // 0e6: ldc2_w -1264417971290566012
      // 0e9: lload 6
      // 0eb: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 2
      // 0f1: ldc2_w -1275429425007063841
      // 0f4: lload 6
      // 0f6: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: goto 109
      // 0fe: ldc2_w -1271147835738055417
      // 101: lload 6
      // 103: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: if_icmpeq 2c2
      // 10c: aload 0
      // 10d: aload 8
      // 10f: ifnonnull 1e1
      // 112: goto 120
      // 115: ldc2_w -1271147835738055417
      // 118: lload 6
      // 11a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: ifnonnull 1e0
      // 123: goto 131
      // 126: ldc2_w -1271147835738055417
      // 129: lload 6
      // 12b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: ldc2_w -1259078513717471900
      // 134: lload 6
      // 136: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ldc2_w -1265979729095510850
      // 13e: lload 6
      // 140: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w -1275000701943734011
      // 148: lload 6
      // 14a: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: aload 1
      // 150: aload 9
      // 152: ldc2_w -1264417971290566012
      // 155: lload 6
      // 157: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aload 3
      // 15d: ldc2_w -1264646831766997254
      // 160: lload 6
      // 162: invokedynamic s (Ljava/lang/Object;ZLjava/lang/Object;JJ)Lnet/minecraft/class_2824; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ldc2_w -1271544794207962245
      // 16a: lload 6
      // 16c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: aload 4
      // 173: ldc2_w -1259078513717471900
      // 176: lload 6
      // 178: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: ldc2_w -1271312586026173733
      // 180: lload 6
      // 182: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc2_w -1268204454903611398
      // 18a: lload 6
      // 18c: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1934; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ldc2_w -1266083381769263375
      // 194: lload 6
      // 196: invokedynamic Y (JJ)Lnet/minecraft/class_1934; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: if_acmpne 1c4
      // 19e: goto 1ac
      // 1a1: ldc2_w -1271147835738055417
      // 1a4: lload 6
      // 1a6: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: athrow
      // 1ac: ldc2_w -1288476592135052766
      // 1af: lload 6
      // 1b1: invokedynamic Y (JJ)Lnet/minecraft/class_1269$class_9859; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: goto 1d1
      // 1b9: ldc2_w -1271147835738055417
      // 1bc: lload 6
      // 1be: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: aload 2
      // 1c5: aload 1
      // 1c6: aload 3
      // 1c7: ldc2_w -1266625079244415304
      // 1ca: lload 6
      // 1cc: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ldc2_w -1277821929080698305
      // 1d4: lload 6
      // 1d6: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 4
      // 1dd: goto 2b7
      // 1e0: aload 0
      // 1e1: ldc2_w -1262721093762919957
      // 1e4: lload 6
      // 1e6: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: aload 1
      // 1ec: ldc2_w -1276669901783771574
      // 1ef: lload 6
      // 1f1: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: aload 1
      // 1f7: ldc2_w -1258949267750395422
      // 1fa: lload 6
      // 1fc: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: aload 1
      // 202: ldc2_w -1247553241881661233
      // 205: lload 6
      // 207: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ldc2_w -1243518901649362915
      // 20f: lload 6
      // 211: invokedynamic Á (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: astore 0
      // 217: ldc2_w -1259078513717471900
      // 21a: lload 6
      // 21c: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ldc2_w -1265979729095510850
      // 224: lload 6
      // 226: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: ldc2_w -1275000701943734011
      // 22e: lload 6
      // 230: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: aload 1
      // 236: aload 9
      // 238: ldc2_w -1264417971290566012
      // 23b: lload 6
      // 23d: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: aload 3
      // 243: aload 0
      // 244: ldc2_w -1261168596447864243
      // 247: lload 6
      // 249: invokedynamic s (Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2824; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: ldc2_w -1271544794207962245
      // 251: lload 6
      // 253: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: aload 4
      // 25a: ldc2_w -1259078513717471900
      // 25d: lload 6
      // 25f: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: ldc2_w -1271312586026173733
      // 267: lload 6
      // 269: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: ldc2_w -1268204454903611398
      // 271: lload 6
      // 273: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1934; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: ldc2_w -1266083381769263375
      // 27b: lload 6
      // 27d: invokedynamic Y (JJ)Lnet/minecraft/class_1934; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: if_acmpne 29d
      // 285: ldc2_w -1288476592135052766
      // 288: lload 6
      // 28a: invokedynamic Y (JJ)Lnet/minecraft/class_1269$class_9859; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: goto 2ab
      // 292: ldc2_w -1271147835738055417
      // 295: lload 6
      // 297: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: athrow
      // 29d: aload 1
      // 29e: aload 2
      // 29f: aload 0
      // 2a0: aload 3
      // 2a1: ldc2_w -1249734791452241427
      // 2a4: lload 6
      // 2a6: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: ldc2_w -1277821929080698305
      // 2ae: lload 6
      // 2b0: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: aload 4
      // 2b7: ldc2_w -1271011301808707781
      // 2ba: lload 6
      // 2bc: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: return
      // 2c2: return
      // try (12 -> 27): 27 java/lang/MatchException
      // try (37 -> 55): 56 java/lang/MatchException
      // try (54 -> 72): 72 java/lang/MatchException
      // try (77 -> 84): 85 java/lang/MatchException
      // try (83 -> 97): 98 java/lang/MatchException
      // try (102 -> 106): 107 java/lang/MatchException
      // try (103 -> 112): 113 java/lang/MatchException
      // try (111 -> 152): 153 java/lang/MatchException
      // try (117 -> 161): 161 java/lang/MatchException
      // try (196 -> 236): 236 java/lang/MatchException
   }

   public static Vector4fc getGlintColorModulator(Vector4fc param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 33807434104770
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5851608564949486749
      // 00b: lload 2
      // 00c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -5908590017963652490
      // 01a: lload 2
      // 01b: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʪ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: aload 4
      // 022: ifnonnull 03e
      // 025: ifnull 0a2
      // 028: goto 035
      // 02b: ldc2_w -5894988623088984724
      // 02e: lload 2
      // 02f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: ldc2_w -5908590017963652490
      // 038: lload 2
      // 039: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʪ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w -5893772318672483230
      // 041: lload 2
      // 042: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ifeq 0a2
      // 04a: aload 0
      // 04b: aload 4
      // 04d: ifnonnull 06e
      // 050: goto 05d
      // 053: ldc2_w -5894988623088984724
      // 056: lload 2
      // 057: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: ifnull 0a2
      // 060: goto 06d
      // 063: ldc2_w -5894988623088984724
      // 066: lload 2
      // 067: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 0
      // 06e: sipush 16087
      // 071: ldc2_w 9211493405539362615
      // 074: lload 2
      // 075: lxor
      // 076: invokedynamic u (IJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: ldc2_w -5907057679692512381
      // 07e: lload 2
      // 07f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w -5898076389732492645
      // 087: lload 2
      // 088: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: aload 4
      // 08f: ifnonnull 0c0
      // 092: ifne 0ae
      // 095: goto 0a2
      // 098: ldc2_w -5894988623088984724
      // 09b: lload 2
      // 09c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 1
      // 0a3: areturn
      // 0a4: ldc2_w -5894988623088984724
      // 0a7: lload 2
      // 0a8: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: ldc2_w -5905718033601830463
      // 0b1: lload 2
      // 0b2: invokedynamic Y (JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: ldc2_w -5900796304933992206
      // 0ba: lload 2
      // 0bb: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w -5894891813974341395
      // 0c3: lload 2
      // 0c4: invokedynamic s (IJJ)[F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: astore 0
      // 0ca: ldc2_w -5892403527376432185
      // 0cd: lload 2
      // 0ce: invokedynamic Y (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w -5893337445963198011
      // 0d6: lload 2
      // 0d7: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: checkcast java/lang/Boolean
      // 0df: ldc2_w -5899292906023424689
      // 0e2: lload 2
      // 0e3: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ifeq 131
      // 0eb: new org/joml/Vector4f
      // 0ee: dup
      // 0ef: ldc_w 0.35
      // 0f2: aload 0
      // 0f3: bipush 2
      // 0f4: bipush 5
      // 0f5: iand
      // 0f6: bipush 1
      // 0f7: dup
      // 0f8: pop2
      // 0f9: faload
      // 0fa: ldc_w 1.65
      // 0fd: fmul
      // 0fe: fadd
      // 0ff: ldc_w 0.35
      // 102: aload 0
      // 103: bipush 4
      // 104: bipush 5
      // 105: ixor
      // 106: dup
      // 107: dup
      // 108: pop2
      // 109: faload
      // 10a: ldc_w 1.65
      // 10d: fmul
      // 10e: fadd
      // 10f: ldc_w 0.35
      // 112: aload 0
      // 113: bipush 2
      // 114: bipush 1
      // 115: dup
      // 116: pop2
      // 117: faload
      // 118: ldc_w 1.65
      // 11b: fmul
      // 11c: fadd
      // 11d: aload 0
      // 11e: bipush 3
      // 11f: bipush 1
      // 120: dup
      // 121: pop2
      // 122: faload
      // 123: invokespecial org/joml/Vector4f.<init> (FFFF)V
      // 126: areturn
      // 127: ldc2_w -5894988623088984724
      // 12a: lload 2
      // 12b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: new org/joml/Vector4f
      // 134: dup
      // 135: fconst_1
      // 136: aload 0
      // 137: bipush 5
      // 138: bipush 3
      // 139: ishr
      // 13a: bipush 1
      // 13b: dup
      // 13c: pop2
      // 13d: faload
      // 13e: fadd
      // 13f: ldc_w 0.5
      // 142: fmul
      // 143: fconst_1
      // 144: aload 0
      // 145: bipush 5
      // 146: bipush 2
      // 147: ishr
      // 148: dup
      // 149: dup
      // 14a: pop2
      // 14b: faload
      // 14c: fadd
      // 14d: ldc_w 0.5
      // 150: fmul
      // 151: fconst_1
      // 152: aload 0
      // 153: bipush 2
      // 154: bipush 1
      // 155: dup
      // 156: pop2
      // 157: faload
      // 158: fadd
      // 159: ldc_w 0.5
      // 15c: fmul
      // 15d: aload 0
      // 15e: bipush 3
      // 15f: bipush 1
      // 160: dup
      // 161: pop2
      // 162: faload
      // 163: invokespecial org/joml/Vector4f.<init> (FFFF)V
      // 166: areturn
      // try (12 -> 18): 19 java/lang/MatchException
      // try (26 -> 33): 34 java/lang/MatchException
      // try (30 -> 39): 40 java/lang/MatchException
      // try (45 -> 59): 60 java/lang/MatchException
      // try (58 -> 66): 66 java/lang/MatchException
      // try (80 -> 135): 135 java/lang/MatchException
   }

   public static void onRenderHotbarItem(class_332 var0, int var1, int var2, float var3, class_1799 var4, CallbackInfo var5, int var6) {
      long var7 = a ^ 116222008341534L;
      int var9 = var1;
      class_332 var11 = var0;
      ʰ var10 = new ʰ(var11, var9, var2, var3, var4);
      c<"Á">(c<"Y">(-6555661137492585830L, var7), var10, c<"s">(var6, -6509327161600753112L, var7), -6498630708564909338L, var7);
   }

   public static class_2561 onRenderEntityNametag(
      class_1297 param0, class_2561 param1, class_4587 param2, class_11659 param3, int param4, CallbackInfo param5, int param6
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // try (12 -> 16): 16 java/lang/MatchException
      // try (29 -> 47): 48 java/lang/MatchException
      // try (43 -> 56): 57 java/lang/MatchException
   }

   public static class_1297 getCameraEntityForPick(class_310 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 37478328516157
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3401860020137226908
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 3441745356974400414
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʜ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 38
      // 1f: ifnull 8c
      // 22: goto 2f
      // 25: ldc2_w 3445244635371494547
      // 28: lload 1
      // 29: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: ldc2_w 3441745356974400414
      // 32: lload 1
      // 33: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʜ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ldc2_w 3443602128417033629
      // 3b: lload 1
      // 3c: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: aload 3
      // 42: ifnonnull 74
      // 45: ifeq 8c
      // 48: goto 55
      // 4b: ldc2_w 3445244635371494547
      // 4e: lload 1
      // 4f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: ldc2_w 3441745356974400414
      // 58: lload 1
      // 59: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʜ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w 3397336803794874395
      // 61: lload 1
      // 62: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: goto 74
      // 6a: ldc2_w 3445244635371494547
      // 6d: lload 1
      // 6e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: ifeq 8c
      // 77: aload 0
      // 78: ldc2_w 3457172825047725354
      // 7b: lload 1
      // 7c: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: areturn
      // 82: ldc2_w 3445244635371494547
      // 85: lload 1
      // 86: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 0
      // 8d: ldc2_w 3401029557085678940
      // 90: lload 1
      // 91: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: areturn
      // try (8 -> 14): 15 java/lang/MatchException
      // try (22 -> 28): 29 java/lang/MatchException
      // try (27 -> 39): 40 java/lang/MatchException
      // try (44 -> 50): 50 java/lang/MatchException
   }

   public static void loadWorld(boolean var0) {
      long var1 = a ^ 62408079700518L;

      EventBus var10000;
      EventLoadWorld var10001;
      Stage var10002;
      label17: {
         try {
            var10000 = c<"Y">(-2072274186591169374L, var1);
            var10001 = new EventLoadWorld();
            if (var0) {
               var10002 = c<"Y">(-2024393241722644198L, var1);
               break label17;
            }
         } catch (MatchException var3) {
            throw c<"s">(var3, -2029736495086202744L, var1);
         }

         var10002 = c<"Y">(-2080471457696964235L, var1);
      }

      c<"Á">(var10000, var10001, var10002, -2024252876755999522L, var1);
   }

   public static void getPlayerSkin(CallbackInfoReturnable<class_8685> var0, class_742 var1, class_640 var2) {
      long var3 = a ^ 88592319550356L;
      class_742 var6 = var1;
      CallbackInfoReturnable var8 = var0;
      if (var2 != null) {
         ʊ var7 = new ʊ((class_8685)c<"Á">(var8, -9052629498432140536L, var3), var6, var2);

         try {
            c<"Á">(c<"Y">(-9038823636654164720L, var3), var7, -9040484952662290529L, var3);
            if (c<"Á">(var7, -9054577814832924973L, var3)) {
               c<"Á">(var8, c<"Á">(var7, -9052167021209823981L, var3), -9045128806258858494L, var3);
            }
         } catch (MatchException var5) {
            throw c<"s">(var5, -9050399921757556422L, var3);
         }
      }
   }

   public static void onCompleteUsingItem(class_1309 var0, class_1799 var1, int var2) {
      long var3 = a ^ 64325933825281L;
      class_1799 var5 = var1;
      class_1309 var7 = var0;
      ţ var6 = new ţ(var7, var5);
      c<"Á">(c<"Y">(7789767035331877765L, var3), var6, c<"s">(var2, 7833284062500784951L, var3), 7840603090840579065L, var3);
   }

   public static double getEntityReach(double param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 63031509071112
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2594300914129041833
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: ldc2_w 2646347084435011567
      // 16: lload 2
      // 17: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʤ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: ldc2_w 2665913970758747816
      // 1f: lload 2
      // 20: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 4
      // 27: ifnonnull 78
      // 2a: ifeq e3
      // 2d: goto 3a
      // 30: ldc2_w 2664702680771024806
      // 33: lload 2
      // 34: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: ldc2_w 2657856452188844696
      // 3d: lload 2
      // 3e: invokedynamic Y (JJ)[I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ldc2_w 2646347084435011567
      // 46: lload 2
      // 47: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʤ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ldc2_w 2657660691645824700
      // 4f: lload 2
      // 50: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 2665162575636306703
      // 58: lload 2
      // 59: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: checkcast org/rusherhack/client/impl/ƃ
      // 61: ldc2_w 2600946030347066438
      // 64: lload 2
      // 65: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: iaload
      // 6b: goto 78
      // 6e: ldc2_w 2664702680771024806
      // 71: lload 2
      // 72: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: lookupswitch 28 2 1 48 2 103
      // 94: new java/lang/MatchException
      // 97: dup
      // 98: aconst_null
      // 99: dup
      // 9a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 9d: athrow
      // 9e: ldc2_w 2664702680771024806
      // a1: lload 2
      // a2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: ldc2_w 2646347084435011567
      // ab: lload 2
      // ac: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʤ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: bipush 0
      // b2: ifne b1
      // b5: ldc2_w 2602636017878286819
      // b8: lload 2
      // b9: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: ldc2_w 2665162575636306703
      // c1: lload 2
      // c2: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: checkcast java/lang/Float
      // ca: ldc2_w 2648416471624006173
      // cd: lload 2
      // ce: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: f2d
      // d4: dreturn
      // d5: ldc2_w 2664702680771024806
      // d8: lload 2
      // d9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: athrow
      // df: ldc2_w 128.0
      // e2: dreturn
      // e3: dload 0
      // e4: dreturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 39): 40 java/lang/MatchException
      // try (44 -> 51): 51 java/lang/MatchException
      // try (58 -> 72): 72 java/lang/MatchException
   }

   public static boolean shouldRenderString(
      class_12233 param0, class_332 param1, class_327 param2, class_5481 param3, int param4, int param5, int param6, class_7590 param7
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 12: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: new org/rusherhack/client/impl/events/game/render/ͱ
      // 1a: dup
      // 1b: aload 1
      // 1c: aload 0
      // 1d: aload 3
      // 1e: aload 7
      // 20: iload 4
      // 22: iload 5
      // 24: iload 6
      // 26: invokespecial org/rusherhack/client/impl/events/game/render/ͱ.<init> (Lnet/minecraft/class_338$class_12233;Lnet/minecraft/class_332;Lnet/minecraft/class_5481;Lnet/minecraft/class_303$class_7590;III)V
      // 29: astore 0
      // 2a: astore 10
      // 2c: ldc2_w 4579304029407823891
      // 2f: lload 8
      // 31: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 0
      // 37: ldc2_w 4578735716221088412
      // 3a: lload 8
      // 3c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: aload 0
      // 42: ldc2_w 4566215582569897263
      // 45: lload 8
      // 47: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: aload 10
      // 4e: ifnonnull 78
      // 51: ifne 74
      // 54: goto 62
      // 57: ldc2_w 4568290710648147001
      // 5a: lload 8
      // 5c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: bipush 4
      // 63: bipush 5
      // 64: ixor
      // 65: dup
      // 66: dup
      // 67: pop2
      // 68: ireturn
      // 69: ldc2_w 4568290710648147001
      // 6c: lload 8
      // 6e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: bipush 0
      // 75: bipush 1
      // 76: dup
      // 77: pop2
      // 78: ireturn
      // try (23 -> 37): 38 java/lang/MatchException
      // try (36 -> 49): 49 java/lang/MatchException
   }

   public static class_1297 getEntityRenderStateEntity(class_10017 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 34406512146174
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2879745158809385567
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: aload 3
      // 18: ifnonnull 3d
      // 1b: instanceof org/rusherhack/mixin/duck/ExtEntityRenderState
      // 1e: ifeq 67
      // 21: goto 2e
      // 24: ldc2_w 2813846935020590160
      // 27: lload 1
      // 28: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 4
      // 30: goto 3d
      // 33: ldc2_w 2813846935020590160
      // 36: lload 1
      // 37: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: checkcast org/rusherhack/mixin/duck/ExtEntityRenderState
      // 40: astore 0
      // 41: ldc2_w 2869331607408466995
      // 44: lload 1
      // 45: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 2824613131480060705
      // 4d: lload 1
      // 4e: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: aload 3
      // 54: ifnonnull 85
      // 57: ifnonnull 73
      // 5a: goto 67
      // 5d: ldc2_w 2813846935020590160
      // 60: lload 1
      // 61: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aconst_null
      // 68: areturn
      // 69: ldc2_w 2813846935020590160
      // 6c: lload 1
      // 6d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: ldc2_w 2869331607408466995
      // 76: lload 1
      // 77: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ldc2_w 2824613131480060705
      // 7f: lload 1
      // 80: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: aload 0
      // 86: ldc2_w 2880486050271463141
      // 89: lload 1
      // 8a: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: ldc2_w 2814283086260535968
      // 92: lload 1
      // 93: invokedynamic Á (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: areturn
      // try (10 -> 15): 16 java/lang/MatchException
      // try (13 -> 21): 22 java/lang/MatchException
      // try (28 -> 37): 38 java/lang/MatchException
      // try (36 -> 44): 44 java/lang/MatchException
   }

   public static void shouldRenderBlockFace(class_2680 param0, CallbackInfoReturnable<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 135941303373963
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 109084882043264042
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 101340907240800672
      // 1a: lload 2
      // 1b: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifeq 9f
      // 23: ldc2_w 93135804204950431
      // 26: lload 2
      // 27: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/b; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: aload 4
      // 2e: ifnonnull 57
      // 31: goto 3e
      // 34: ldc2_w 106307418435056165
      // 37: lload 2
      // 38: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: ifnull 9f
      // 41: goto 4e
      // 44: ldc2_w 106307418435056165
      // 47: lload 2
      // 48: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 93135804204950431
      // 51: lload 2
      // 52: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/b; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w 107092781972824875
      // 5a: lload 2
      // 5b: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ifeq 9f
      // 63: aload 0
      // 64: ldc2_w 93135804204950431
      // 67: lload 2
      // 68: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/b; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: aload 1
      // 6e: ldc2_w 88024911814827382
      // 71: lload 2
      // 72: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: ldc2_w 109322607339977009
      // 7a: lload 2
      // 7b: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: ldc2_w 104838904349167260
      // 83: lload 2
      // 84: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w 100790540176205085
      // 8c: lload 2
      // 8d: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: goto 9f
      // 95: ldc2_w 106307418435056165
      // 98: lload 2
      // 99: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: return
      // try (12 -> 21): 22 java/lang/MatchException
      // try (16 -> 27): 28 java/lang/MatchException
      // try (35 -> 56): 57 java/lang/MatchException
   }

   public static void onApplyItemTransforms(class_4587 var0, class_1306 var1, boolean var2, CallbackInfo var3) {
      long var4 = a ^ 59128233423323L;
      class_1306 var6 = var1;
      class_4587 var8 = var0;
      Ő var7 = new Ő(var8, var6, var2);
      c<"Á">(c<"Y">(6971784012590683999L, var4), var7, 6973502417369902544L, var4);
   }

   public static void onRenderScreenBackground(class_437 var0, class_332 var1, CallbackInfo var2) {
      long var3 = a ^ 44080940641477L;
      class_332 var6 = var1;
      class_437 var8 = var0;
      Background var7 = new Background(var8, var6);

      try {
         c<"Á">(c<"Y">(-153442007377737151L, var3), var7, -155156132153872178L, var3);
         if (c<"Á">(var7, -212692350381564035L, var3)) {
            c<"Á">(var2, -157664318037742262L, var3);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, -200412672333148565L, var3);
      }
   }

   public static void setBoatInput(class_10255 param0, boolean param1, boolean param2, CallbackInfo param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 120362009383379
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 4673499239144529266
      // 00c: lload 4
      // 00e: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 0
      // 016: aload 3
      // 017: astore 0
      // 018: astore 3
      // 019: ldc2_w 4668815243167661051
      // 01c: lload 4
      // 01e: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: ifeq 032
      // 026: return
      // 027: ldc2_w 4621177948010328957
      // 02a: lload 4
      // 02c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: athrow
      // 032: ldc2_w 4682789064965798686
      // 035: lload 4
      // 037: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ldc2_w 4617341081485253316
      // 03f: lload 4
      // 041: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ifnull 16d
      // 049: aload 3
      // 04a: ldc2_w 4682789064965798686
      // 04d: lload 4
      // 04f: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ldc2_w 4617341081485253316
      // 057: lload 4
      // 059: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ldc2_w 4621664271263677753
      // 061: lload 4
      // 063: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ldc2_w 4624385628483136140
      // 06b: lload 4
      // 06d: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: aload 6
      // 074: ifnonnull 0b8
      // 077: goto 085
      // 07a: ldc2_w 4621177948010328957
      // 07d: lload 4
      // 07f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: ifeq 16d
      // 088: goto 096
      // 08b: ldc2_w 4621177948010328957
      // 08e: lload 4
      // 090: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: ldc2_w 4629297834120518832
      // 099: lload 4
      // 09b: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/с; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w 4621940638868759155
      // 0a3: lload 4
      // 0a5: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: goto 0b8
      // 0ad: ldc2_w 4621177948010328957
      // 0b0: lload 4
      // 0b2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 6
      // 0ba: ifnonnull 107
      // 0bd: ifeq 16d
      // 0c0: goto 0ce
      // 0c3: ldc2_w 4621177948010328957
      // 0c6: lload 4
      // 0c8: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: ldc2_w 4629297834120518832
      // 0d1: lload 4
      // 0d3: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/с; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w 4612075467825755236
      // 0db: lload 4
      // 0dd: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc2_w 4622904445910581204
      // 0e5: lload 4
      // 0e7: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: checkcast java/lang/Boolean
      // 0ef: ldc2_w 4625464630141256542
      // 0f2: lload 4
      // 0f4: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: goto 107
      // 0fc: ldc2_w 4621177948010328957
      // 0ff: lload 4
      // 101: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 6
      // 109: ifnonnull 131
      // 10c: ifeq 16d
      // 10f: goto 11d
      // 112: ldc2_w 4621177948010328957
      // 115: lload 4
      // 117: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: bipush 3
      // 11e: bipush 1
      // 11f: ishr
      // 120: dup
      // 121: dup
      // 122: pop2
      // 123: goto 131
      // 126: ldc2_w 4621177948010328957
      // 129: lload 4
      // 12b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: ldc2_w 4668815243167661051
      // 134: lload 4
      // 136: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 0
      // 13c: aload 3
      // 13d: bipush 3
      // 13e: bipush 3
      // 13f: ixor
      // 140: bipush 1
      // 141: dup
      // 142: pop2
      // 143: bipush 3
      // 144: bipush 2
      // 145: ishr
      // 146: dup_x2
      // 147: bipush 1
      // 148: dup
      // 149: pop2
      // 14a: iload 1
      // 14b: iload 2
      // 14c: ldc2_w 4615151370043857477
      // 14f: lload 4
      // 151: invokedynamic Á (Ljava/lang/Object;ZZZZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: bipush 1
      // 157: dup
      // 158: pop2
      // 159: ldc2_w 4668815243167661051
      // 15c: lload 4
      // 15e: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ldc2_w 4672933505318359132
      // 166: lload 4
      // 168: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: return
      // try (12 -> 17): 17 java/lang/MatchException
      // try (21 -> 43): 44 java/lang/MatchException
      // try (28 -> 49): 50 java/lang/MatchException
      // try (48 -> 60): 61 java/lang/MatchException
      // try (65 -> 68): 69 java/lang/MatchException
      // try (67 -> 86): 87 java/lang/MatchException
      // try (91 -> 94): 95 java/lang/MatchException
      // try (93 -> 105): 106 java/lang/MatchException
   }

   public static void getSwingSpeed(class_1309 param0, CallbackInfoReturnable<Integer> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 80963210167478
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3044787258928068585
      // 00b: lload 2
      // 00c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 4
      // 01a: ifnonnull 02e
      // 01d: ifnull 111
      // 020: goto 02d
      // 023: ldc2_w -3079164681358170600
      // 026: lload 2
      // 027: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: athrow
      // 02d: aload 1
      // 02e: ldc2_w -3055200808180175237
      // 031: lload 2
      // 032: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ldc2_w -3066612788042494047
      // 03a: lload 2
      // 03b: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: ldc2_w -3070527240927992361
      // 043: lload 2
      // 044: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 4
      // 04b: ifnonnull 08f
      // 04e: ifeq 111
      // 051: goto 05e
      // 054: ldc2_w -3079164681358170600
      // 057: lload 2
      // 058: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: ldc2_w -3053186600608374108
      // 061: lload 2
      // 062: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ϱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: aload 4
      // 069: ifnonnull 0bb
      // 06c: goto 079
      // 06f: ldc2_w -3079164681358170600
      // 072: lload 2
      // 073: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: ldc2_w -3080098959985248490
      // 07c: lload 2
      // 07d: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: goto 08f
      // 085: ldc2_w -3079164681358170600
      // 088: lload 2
      // 089: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: ifeq 111
      // 092: aload 0
      // 093: aload 4
      // 095: ifnonnull 0bf
      // 098: goto 0a5
      // 09b: ldc2_w -3079164681358170600
      // 09e: lload 2
      // 09f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: ldc2_w -3063432502478136278
      // 0a8: lload 2
      // 0a9: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: goto 0bb
      // 0b1: ldc2_w -3079164681358170600
      // 0b4: lload 2
      // 0b5: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: ifnull 111
      // 0be: aload 0
      // 0bf: dup
      // 0c0: ldc2_w -3063432502478136278
      // 0c3: lload 2
      // 0c4: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: checkcast java/lang/Integer
      // 0cc: ldc2_w -3046419024726698225
      // 0cf: lload 2
      // 0d0: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: i2f
      // 0d6: ldc2_w -3053186600608374108
      // 0d9: lload 2
      // 0da: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ϱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w -3066264113849433074
      // 0e2: lload 2
      // 0e3: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w -3079617939492345167
      // 0eb: lload 2
      // 0ec: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: checkcast java/lang/Float
      // 0f4: ldc2_w -3062623329746302045
      // 0f7: lload 2
      // 0f8: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: fdiv
      // 0fe: f2i
      // 0ff: ldc2_w -3063793531730053024
      // 102: lload 2
      // 103: invokedynamic s (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ldc2_w -3072820025295048416
      // 10b: lload 2
      // 10c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: return
      // try (12 -> 16): 17 java/lang/MatchException
      // try (22 -> 34): 35 java/lang/MatchException
      // try (33 -> 44): 45 java/lang/MatchException
      // try (39 -> 52): 53 java/lang/MatchException
      // try (57 -> 61): 62 java/lang/MatchException
      // try (58 -> 69): 70 java/lang/MatchException
   }

   public static void onRenderPanorama(class_332 var0, CallbackInfo var1) {
      long var2 = a ^ 52711567616414L;
      class_332 var4 = var0;
      ї var6 = new ї(var4);

      try {
         c<"Á">(c<"Y">(8684587876143140634L, var2), var6, 8683997495416796565L, var2);
         if (c<"Á">(var6, 8671499150163827238L, var2)) {
            c<"Á">(var1, 8688810120262887441L, var2);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, 8677585851784694576L, var2);
      }
   }

   public static void getPigInput(class_1452 param0, CallbackInfoReturnable<class_243> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 97535588667855
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -9167166062099604114
      // 00b: lload 2
      // 00c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -9160130212567745790
      // 019: lload 2
      // 01a: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: ldc2_w -9221081765803533608
      // 022: lload 2
      // 023: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: ifnull 073
      // 02b: aload 5
      // 02d: ldc2_w -9160130212567745790
      // 030: lload 2
      // 031: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: ldc2_w -9221081765803533608
      // 039: lload 2
      // 03a: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w -9215371914100976116
      // 042: lload 2
      // 043: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w -9210564066804287345
      // 04b: lload 2
      // 04c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: aload 4
      // 053: ifnonnull 086
      // 056: goto 063
      // 059: ldc2_w -9206046900538838175
      // 05c: lload 2
      // 05d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: ifne 074
      // 066: goto 073
      // 069: ldc2_w -9206046900538838175
      // 06c: lload 2
      // 06d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: return
      // 074: ldc2_w -9163790555315779204
      // 077: lload 2
      // 078: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ϣ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: ldc2_w -9207509076307926417
      // 080: lload 2
      // 081: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: aload 4
      // 088: ifnonnull 0cf
      // 08b: ifeq 107
      // 08e: goto 09b
      // 091: ldc2_w -9206046900538838175
      // 094: lload 2
      // 095: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: ldc2_w -9163790555315779204
      // 09e: lload 2
      // 09f: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ϣ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ldc2_w -9211173846986978930
      // 0a7: lload 2
      // 0a8: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc2_w -9206502388832190520
      // 0b0: lload 2
      // 0b1: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: checkcast java/lang/Boolean
      // 0b9: ldc2_w -9210769083589868734
      // 0bc: lload 2
      // 0bd: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: goto 0cf
      // 0c5: ldc2_w -9206046900538838175
      // 0c8: lload 2
      // 0c9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: ifeq 107
      // 0d2: ldc2_w -9223158962214315717
      // 0d5: lload 2
      // 0d6: invokedynamic s (JJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: astore 0
      // 0dc: new net/minecraft/class_243
      // 0df: aload 1
      // 0e0: dup_x1
      // 0e1: dup
      // 0e2: pop2
      // 0e3: dup
      // 0e4: aload 0
      // 0e5: ldc2_w -9212769870132697649
      // 0e8: lload 2
      // 0e9: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: f2d
      // 0ef: dconst_0
      // 0f0: aload 0
      // 0f1: ldc2_w -9218254323309190803
      // 0f4: lload 2
      // 0f5: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: f2d
      // 0fb: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 0fe: ldc2_w -9213741000631475111
      // 101: lload 2
      // 102: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: return
      // try (10 -> 32): 33 java/lang/MatchException
      // try (17 -> 38): 39 java/lang/MatchException
      // try (50 -> 53): 54 java/lang/MatchException
      // try (52 -> 71): 72 java/lang/MatchException
   }

   public static void sendChatCommand(String var0, CallbackInfo var1, class_634 var2) {
      long var3 = a ^ 24881076127392L;
      String var7 = var0;
      EventChatCommand var6 = new EventChatCommand(var7);

      try {
         c<"Á">(c<"Y">(6321897159991631908L, var3), var6, 6322483125423446699L, var3);
         if (c<"Á">(var6, 6298675339097470232L, var3)) {
            c<"Á">(var1, 6317111657216706351L, var3);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, 6292306081240720398L, var3);
      }
   }

   public static void onMouseScroll(long var0, double var2, double var4, CallbackInfo var6) {
      long var7 = a ^ 15198762089648L;
      Scroll var1 = new Scroll(var2, var4);

      try {
         c<"Á">(c<"Y">(-5932374806354798028L, var7), var1, -5931834908407177029L, var7);
         if (c<"Á">(var1, -5946589157382025464L, var7)) {
            c<"Á">(var6, -5928152290580660929L, var7);
         }
      } catch (MatchException var9) {
         throw c<"s">(var9, -5961964940988850658L, var7);
      }
   }

   public static void getTabListPlayers(CallbackInfoReturnable<List<class_640>> var0, Comparator<class_640> var1) {
      long var2 = a ^ 76709184232055L;
      Comparator var5 = var1;
      CallbackInfoReturnable var6 = var0;

      try {
         if (c<"Á">(c<"Y">(5433694690573390677L, var2), 5440425548306966999L, var2)) {
            c<"Á">(
               var6,
               c<"Á">(
                  c<"Y">(5433694690573390677L, var2),
                  c<"Á">(
                     c<"Á">(
                        c<"Á">(
                           c<"Á">(
                              c<"O">(c<"O">(c<"Y">(5429286626664886458L, var2), 5453929020108444000L, var2), 5444887361696400603L, var2),
                              5447479920722631876L,
                              var2
                           ),
                           5435162412828580616L,
                           var2
                        ),
                        var5,
                        5457345053053629950L,
                        var2
                     ),
                     5457653900089411051L,
                     var2
                  ),
                  5449203376483202850L,
                  var2
               ),
               5447712952387399649L,
               var2
            );
         }
      } catch (MatchException var4) {
         throw c<"s">(var4, 5441914534828390617L, var2);
      }
   }

   public static void addParticle(class_703 var0, double var1, double var3, double var5, CallbackInfo var7) {
      long var8 = a ^ 25450178074667L;
      CallbackInfo var11 = var7;
      class_703 var13 = var0;
      Ҡ var12 = new Ҡ(var13, var1, var3, var5);

      try {
         c<"Á">(c<"Y">(-3949407849511338321L, var8), var12, -3947693819442330592L, var8);
         if (c<"Á">(var12, -3899446172136477805L, var8)) {
            c<"Á">(var11, -3953630432368059996L, var8);
         }
      } catch (MatchException var10) {
         throw c<"s">(var10, -3901873685102544251L, var8);
      }
   }

   public static void isKeyMappingDown(CallbackInfoReturnable<Boolean> var0, class_304 var1) {
      long var2 = a ^ 26166805584876L;
      class_304 var5 = var1;
      CallbackInfoReturnable var7 = var0;
      D var6 = new D(var5, c<"Á">((Boolean)c<"Á">(var7, -3880169729312128144L, var2), -3886737146068694687L, var2));

      try {
         c<"Á">(c<"Y">(-3821336626483118744L, var2), var6, -3823000233636886553L, var2);
         if (c<"Á">(var6, -3880736075463635859L, var2) != c<"Á">(var7, -3884606080951918534L, var2)) {
            c<"Á">(var7, c<"s">(c<"Á">(var6, -3880736075463635859L, var2), -3885733454538586629L, var2), -3890696552325058950L, var2);
         }
      } catch (MatchException var4) {
         throw c<"s">(var4, -3882452078778336958L, var2);
      }
   }

   public static void getPigPassenger(class_1452 param0, CallbackInfoReturnable<class_1309> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 123423712706657
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7968688545712223040
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w -7976289528115402068
      // 1a: lload 2
      // 1b: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w -7951657058894165130
      // 23: lload 2
      // 24: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ifnull 73
      // 2c: aload 1
      // 2d: ldc2_w -7976289528115402068
      // 30: lload 2
      // 31: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: ldc2_w -7951657058894165130
      // 39: lload 2
      // 3a: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ldc2_w -7948214645532768350
      // 42: lload 2
      // 43: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ldc2_w -7961334781449918175
      // 4b: lload 2
      // 4c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 4
      // 53: ifnonnull 86
      // 56: goto 63
      // 59: ldc2_w -7956833686968868145
      // 5c: lload 2
      // 5d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: ifne 74
      // 66: goto 73
      // 69: ldc2_w -7956833686968868145
      // 6c: lload 2
      // 6d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: return
      // 74: ldc2_w -7963061235207710510
      // 77: lload 2
      // 78: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ϣ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: ldc2_w -7956044480058281023
      // 80: lload 2
      // 81: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: aload 4
      // 88: ifnonnull cf
      // 8b: ifeq fb
      // 8e: goto 9b
      // 91: ldc2_w -7956833686968868145
      // 94: lload 2
      // 95: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: ldc2_w -7963061235207710510
      // 9e: lload 2
      // 9f: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ϣ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: ldc2_w -7960817377683630048
      // a7: lload 2
      // a8: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: ldc2_w -7956235263304323482
      // b0: lload 2
      // b1: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: checkcast java/lang/Boolean
      // b9: ldc2_w -7961538802342046996
      // bc: lload 2
      // bd: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: goto cf
      // c5: ldc2_w -7956833686968868145
      // c8: lload 2
      // c9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: athrow
      // cf: ifeq fb
      // d2: aload 0
      // d3: ldc2_w -7976289528115402068
      // d6: lload 2
      // d7: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: ldc2_w -7951657058894165130
      // df: lload 2
      // e0: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5: ldc2_w -7958951713296566793
      // e8: lload 2
      // e9: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee: goto fb
      // f1: ldc2_w -7956833686968868145
      // f4: lload 2
      // f5: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fa: athrow
      // fb: return
      // try (12 -> 34): 35 java/lang/MatchException
      // try (19 -> 40): 41 java/lang/MatchException
      // try (52 -> 55): 56 java/lang/MatchException
      // try (54 -> 73): 74 java/lang/MatchException
      // try (78 -> 89): 90 java/lang/MatchException
   }

   public static void mayInteractWithInventoryArmorSlot(CallbackInfoReturnable<Boolean> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 100699284719530
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6242741329349872395
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 6218058483690062266
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ԥ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 6223227463653061642
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull 6c
      // 28: ifeq 95
      // 2b: goto 38
      // 2e: ldc2_w 6221879282232075524
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 6218058483690062266
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ԥ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 6244828532237424734
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 6223673400164542893
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w 6217717850211882279
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 6c
      // 62: ldc2_w 6221879282232075524
      // 65: lload 1
      // 66: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: ifeq 95
      // 6f: aload 0
      // 70: bipush 3
      // 71: bipush 5
      // 72: iand
      // 73: dup
      // 74: dup
      // 75: pop2
      // 76: ldc2_w 6220973410069961149
      // 79: lload 1
      // 7a: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w 6216995264317452860
      // 82: lload 1
      // 83: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: goto 95
      // 8b: ldc2_w 6221879282232075524
      // 8e: lload 1
      // 8f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 35): 36 java/lang/MatchException
      // try (40 -> 54): 55 java/lang/MatchException
   }

   public static void getFramerateLimit(CallbackInfoReturnable<Integer> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 93177742406856
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6503018630192007063
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w -6545095743455599133
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ifeq bc
      // 1e: ldc2_w -6555686016833355152
      // 21: lload 1
      // 22: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ē; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 3
      // 28: ifnonnull 51
      // 2b: goto 38
      // 2e: ldc2_w -6540773580401355162
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ifnull bc
      // 3b: goto 48
      // 3e: ldc2_w -6540773580401355162
      // 41: lload 1
      // 42: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: ldc2_w -6555686016833355152
      // 4b: lload 1
      // 4c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ē; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ldc2_w -6539412146963740824
      // 54: lload 1
      // 55: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: aload 3
      // 5b: ifnonnull 8d
      // 5e: ifeq bc
      // 61: goto 6e
      // 64: ldc2_w -6540773580401355162
      // 67: lload 1
      // 68: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: ldc2_w -6492042142797373947
      // 71: lload 1
      // 72: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: ldc2_w -6497007073116469115
      // 7a: lload 1
      // 7b: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: goto 8d
      // 83: ldc2_w -6540773580401355162
      // 86: lload 1
      // 87: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: ifne bc
      // 90: aload 0
      // 91: ldc2_w -6521400319580351707
      // 94: lload 1
      // 95: invokedynamic Y (JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: ldc2_w -6540103172009092401
      // 9d: lload 1
      // 9e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: checkcast java/lang/Integer
      // a6: ldc2_w -6546761149465394850
      // a9: lload 1
      // aa: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: goto bc
      // b2: ldc2_w -6540773580401355162
      // b5: lload 1
      // b6: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: athrow
      // bc: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (12 -> 23): 24 java/lang/MatchException
      // try (31 -> 37): 38 java/lang/MatchException
      // try (36 -> 48): 49 java/lang/MatchException
      // try (53 -> 65): 66 java/lang/MatchException
   }

   public static void getBlockShadeBrightness(CallbackInfoReturnable<Float> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 43549059580427
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1370167579983662762
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 1434490199289549600
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ifeq 7e
      // 1e: ldc2_w 1426161955246354719
      // 21: lload 1
      // 22: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/b; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 3
      // 28: ifnonnull 51
      // 2b: goto 38
      // 2e: ldc2_w 1439447845704589477
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ifnull 7e
      // 3b: goto 48
      // 3e: ldc2_w 1439447845704589477
      // 41: lload 1
      // 42: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: ldc2_w 1426161955246354719
      // 4b: lload 1
      // 4c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/b; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ldc2_w 1440066016798093739
      // 54: lload 1
      // 55: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ifeq 7e
      // 5d: aload 0
      // 5e: fconst_1
      // 5f: ldc2_w 1437657586313501445
      // 62: lload 1
      // 63: invokedynamic s (FJJ)Ljava/lang/Float; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: ldc2_w 1433913033705338781
      // 6b: lload 1
      // 6c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: goto 7e
      // 74: ldc2_w 1439447845704589477
      // 77: lload 1
      // 78: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (12 -> 23): 24 java/lang/MatchException
      // try (31 -> 43): 44 java/lang/MatchException
   }

   public static boolean isUsingNoSlowItems() {
      long var0 = a ^ 77281173841420L;
      return c<"Á">(c<"Y">(3967444459225331504L, var0), 3971414861987139333L, var0);
   }

   public static boolean onRenderScreen(
      class_437 param0, class_332 param1, CallbackInfoReturnable<Integer> param2, CallbackInfoReturnable<Integer> param3, float param4, int param5
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 12: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 40: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: aload 0
      // 46: iload 5
      // 48: ldc2_w 862514517464116346
      // 4b: lload 6
      // 4d: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: ldc2_w 829300873743535284
      // 55: lload 6
      // 57: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: aload 3
      // 5d: aload 0
      // 5e: dup_x1
      // 5f: aload 2
      // 60: aload 0
      // 61: ldc2_w 815723172841633025
      // 64: lload 6
      // 66: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: ldc2_w 829054961074562714
      // 6e: lload 6
      // 70: invokedynamic s (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: ldc2_w 838086711192596442
      // 78: lload 6
      // 7a: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w 811642817510217192
      // 82: lload 6
      // 84: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w 829054961074562714
      // 8c: lload 6
      // 8e: invokedynamic s (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: ldc2_w 838086711192596442
      // 96: lload 6
      // 98: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: ldc2_w 830177188693649908
      // a0: lload 6
      // a2: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: aload 8
      // a9: ifnonnull d3
      // ac: ifne cf
      // af: goto bd
      // b2: ldc2_w 846326065608489186
      // b5: lload 6
      // b7: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: bipush 3
      // be: bipush 1
      // bf: ishr
      // c0: dup
      // c1: dup
      // c2: pop2
      // c3: ireturn
      // c4: ldc2_w 846326065608489186
      // c7: lload 6
      // c9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: athrow
      // cf: bipush 0
      // d0: bipush 1
      // d1: dup
      // d2: pop2
      // d3: ireturn
      // try (27 -> 67): 68 java/lang/MatchException
      // try (66 -> 79): 79 java/lang/MatchException
   }

   public static void onRenderBlock(class_2680 param0, CallbackInfo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 38751805665271
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 9151266625235231574
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 9084976068028841692
      // 1a: lload 2
      // 1b: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifeq b8
      // 23: ldc2_w 9094661113706241251
      // 26: lload 2
      // 27: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/b; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: aload 4
      // 2e: ifnonnull 57
      // 31: goto 3e
      // 34: ldc2_w 9080935345591815513
      // 37: lload 2
      // 38: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: ifnull b8
      // 41: goto 4e
      // 44: ldc2_w 9080935345591815513
      // 47: lload 2
      // 48: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 9094661113706241251
      // 51: lload 2
      // 52: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/b; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w 9079292911706365015
      // 5a: lload 2
      // 5b: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: aload 4
      // 62: ifnonnull 9e
      // 65: ifeq b8
      // 68: goto 75
      // 6b: ldc2_w 9080935345591815513
      // 6e: lload 2
      // 6f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: ldc2_w 9094661113706241251
      // 78: lload 2
      // 79: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/b; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: aload 1
      // 7f: ldc2_w 9098646380768846346
      // 82: lload 2
      // 83: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: ldc2_w 9149129476434445901
      // 8b: lload 2
      // 8c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: goto 9e
      // 94: ldc2_w 9080935345591815513
      // 97: lload 2
      // 98: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: ifne b8
      // a1: aload 0
      // a2: ldc2_w 9150705359122968184
      // a5: lload 2
      // a6: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: goto b8
      // ae: ldc2_w 9080935345591815513
      // b1: lload 2
      // b2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: athrow
      // b8: return
      // try (12 -> 21): 22 java/lang/MatchException
      // try (16 -> 27): 28 java/lang/MatchException
      // try (35 -> 41): 42 java/lang/MatchException
      // try (40 -> 56): 57 java/lang/MatchException
      // try (61 -> 66): 67 java/lang/MatchException
   }

   public static void onTurn(class_1297 var0, double var1, double var3, CallbackInfo var5) {
      long var6 = a ^ 105646922700807L;
      CallbackInfo var10 = var5;
      class_1297 var12 = var0;

      try {
         if (!c<"Á">(var12, c<"O">(c<"Y">(-8563428964918201654L, var6), -8520781504607694064L, var6), -8503524852153470403L, var6)) {
            return;
         }
      } catch (MatchException var9) {
         throw c<"s">(var9, -8505692492721882455L, var6);
      }

      ϗ var11 = new ϗ(var12, var1, var3);

      try {
         c<"Á">(c<"Y">(-8566808237060194685L, var6), var11, -8567378852614192116L, var6);
         if (c<"Á">(var11, -8516846284822139969L, var6)) {
            c<"Á">(var10, -8571030542922196600L, var6);
         }
      } catch (MatchException var8) {
         throw c<"s">(var8, -8505692492721882455L, var6);
      }
   }

   public static void getItemTooltip(class_1799 var0, CallbackInfoReturnable<List<class_2561>> var1) {
      long var2 = a ^ 24860498213553L;
      class_1799 var4 = var0;
      ѵ var5 = new ѵ(var4, new ArrayList((Collection)c<"Á">(var1, 3133343570621915693L, var2)));
      c<"Á">(c<"Y">(3146577727155625013L, var2), var5, 3147163858298889914L, var2);
      c<"Á">(var1, c<"Á">(var5, 3145769663517246276L, var2), 3124505597334982439L, var2);
   }

   public static class_327 getChatFont(class_327 var0) {
      long var1 = a ^ 115736013956681L;
      return c<"Á">(c<"Y">(-629245532230182120L, var1), var0, -603423135604805678L, var1);
   }

   public static void onUpdateLightmapTexture(Vector3f var0) {
      long var1 = a ^ 121114119979193L;
      Vector3f var3 = var0;
      if (c<"Y">(5884820144788640546L, var1)) {
         Color var4;
         Color var10001 = var4 = c<"Á">(c<"O">(c<"Y">(5887722299346788439L, var1), 5881727267285620548L, var1), 5883238635587144357L, var1);
         c<"Ç">(var3, c<"Á">(var4, 5864033280851944838L, var1) / 255.0F, 5867697764240941569L, var1);
         c<"Ç">(var3, c<"Á">(var4, 5860816519792173812L, var1) / 255.0F, 5868187440225823763L, var1);
         c<"Ç">(var3, c<"Á">(var10001, 5855094283892275982L, var1) / 255.0F, 5872558364360817599L, var1);
      }
   }

   public static boolean shouldCancelItemFramePart(int var0) {
      long var1 = a ^ 69295309729321L;
      int var3 = var0;

      Part var10000;
      label17: {
         try {
            if (var3 == 0) {
               var10000 = c<"Y">(4609132865214541836L, var1);
               break label17;
            }
         } catch (MatchException var4) {
            throw c<"s">(var4, 4601529477191978119L, var1);
         }

         var10000 = c<"Y">(4552129730064577547L, var1);
      }

      Part var5 = var10000;
      ItemFrameParts var6 = new ItemFrameParts(var5);
      c<"Á">(c<"Y">(4553924686324189357L, var1), var6, 4554495198480200226L, var1);
      return c<"Á">(var6, 4602760725802032529L, var1);
   }

   public static void postGameStart() {
      long var0 = a ^ 85948064301092L;
      c<"s">(-7933310967951797768L, var0);
      int var10002 = 4 ^ 5;
      c<"¢">(true ^ true, -7942312842839764721L, var0);
   }

   public static void onBoatScale(class_4587 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 110151249592916
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7828219794459570443
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w -7802037190984741065
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/с; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w -7808283132184219148
      // 22: lload 1
      // 23: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 58
      // 2b: goto 38
      // 2e: ldc2_w -7807357717268602630
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w -7802037190984741065
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/с; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w -7807357717268602630
      // 47: lload 1
      // 48: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: ldc2_w -7803539523639504104
      // 52: lload 1
      // 53: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (13 -> 25): 26 java/lang/MatchException
   }

   public static void forcePlaceItemHook(class_746 param0, class_1268 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 132585022046861
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6018373886975970860
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 6026535632118655040
      // 1b: lload 2
      // 1c: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: ldc2_w 6001612605214099866
      // 24: lload 2
      // 25: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: ldc2_w 6019445192902164669
      // 2d: lload 2
      // 2e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 4
      // 35: ifnonnull 79
      // 38: ifeq 7c
      // 3b: goto 48
      // 3e: ldc2_w 6016718110045904931
      // 41: lload 2
      // 42: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: ldc2_w 5997256195779010873
      // 4b: lload 2
      // 4c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ñ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 4
      // 53: ifnonnull 86
      // 56: goto 63
      // 59: ldc2_w 6016718110045904931
      // 5c: lload 2
      // 5d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: ldc2_w 6015255938062283053
      // 66: lload 2
      // 67: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: goto 79
      // 6f: ldc2_w 6016718110045904931
      // 72: lload 2
      // 73: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: ifne 7d
      // 7c: return
      // 7d: ldc2_w 5997256195779010873
      // 80: lload 2
      // 81: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ñ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: aload 1
      // 87: aload 0
      // 88: ldc2_w 6023984944204988654
      // 8b: lload 2
      // 8c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: ldc2_w 6025424509318543406
      // 94: lload 2
      // 95: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: ldc2_w 6018663424303458759
      // 9d: lload 2
      // 9e: invokedynamic Ç (Ljava/lang/Object;Lnet/minecraft/class_1792;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: return
      // try (12 -> 25): 26 java/lang/MatchException
      // try (24 -> 35): 36 java/lang/MatchException
      // try (30 -> 43): 44 java/lang/MatchException
   }

   public static void onEntityAdd(int var0, class_1297 var1, CallbackInfo var2, int var3) {
      long var4 = a ^ 138523649348829L;
      class_1297 var7 = var1;
      Add var8 = new Add(var7);

      try {
         c<"Á">(c<"Y">(-8807201777942793639L, var4), var8, c<"s">(var3, -8833479545587735829L, var4), -8857685989516705243L, var4);
         if (c<"Á">(var8, -8857445200860600475L, var4)) {
            c<"Á">(var2, -8802416551115598510L, var4);
         }
      } catch (MatchException var6) {
         throw c<"s">(var6, -8849669649378314637L, var4);
      }
   }

   static {
      _clinit_done: {
      long var20 = a ^ 79205887287769L;
      b();
      c<"s">(null, -5707360151402832285L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[13];
      int var16 = 0;
      String var15 = "\t\u009aQú$(Û\u0093l[e=¥^\b\u0081(uVã\u001aGã\u001dÎ\u000fe\u009eÍöí\u0083³wg\u008bé\n'ç\u0003\u0089\u009fVñ³Ñ±GbÍ\u000b§^\u009aÃä(þ\u0017n\u001ak½\b«ý?\u0095kÑ\u0001p;\r{ª\n\u0092Ú=Rk°>üÊ\u008b\u009b´3\u008eÃ~ï¦Ð\u008e \u0090_\u0003 d4Ä\u0004\u008a\u0088£EbñÚ>\u0014J\u007fyüç\u0099\u009b¾\u0004dý\nf\u0007' â)\tÅC´\u0017÷\u0080Î³¿\u0012.#V\b\u001e\u0095üJm\u0004\u0083ÇAïÙÛ.5ö(\u0007:Ñ÷å¿}j=x®Ã\u000b\u0002\u0092Þ6µ\u007fªèÈóKW\u0095ì¢4\u00853\u000f\u0080Í\u0098\u009e\u00936\u0015C(ÀôÝbïÊØx÷\u0090×rUËNõè\u009c\u00923¢ÁW#¦óPÁ\u0012\u0096Â½0SÜ&\u0011H°\u0094(\u001edh\u0019,\u0011?\u000bÏ\u0096y \u0099äF/_ä\nÊ×Ø\u0083ºì\u009dÓî\u0083\nXgÓ\u001a{¿ÑÌY¿(\u009aÌ\u00058\u0082,Én}38\u007fâ \u008c\u0098Üþ\u0081ë¤nÏ\u0011\u0097Å&gf$Äc\u001fu\u008a\u000bJ:I÷ ¤V\u0094\u0016¥Ný\th¢Á\u0097\u0007\u0085x34\u0088&\u008dÊï1zú\u00adÔ\u0081!\u008báz\u0010!\u001cv2ö{ðêYº\fâ!\u0093ó(";
      int var17 = "\t\u009aQú$(Û\u0093l[e=¥^\b\u0081(uVã\u001aGã\u001dÎ\u000fe\u009eÍöí\u0083³wg\u008bé\n'ç\u0003\u0089\u009fVñ³Ñ±GbÍ\u000b§^\u009aÃä(þ\u0017n\u001ak½\b«ý?\u0095kÑ\u0001p;\r{ª\n\u0092Ú=Rk°>üÊ\u008b\u009b´3\u008eÃ~ï¦Ð\u008e \u0090_\u0003 d4Ä\u0004\u008a\u0088£EbñÚ>\u0014J\u007fyüç\u0099\u009b¾\u0004dý\nf\u0007' â)\tÅC´\u0017÷\u0080Î³¿\u0012.#V\b\u001e\u0095üJm\u0004\u0083ÇAïÙÛ.5ö(\u0007:Ñ÷å¿}j=x®Ã\u000b\u0002\u0092Þ6µ\u007fªèÈóKW\u0095ì¢4\u00853\u000f\u0080Í\u0098\u009e\u00936\u0015C(ÀôÝbïÊØx÷\u0090×rUËNõè\u009c\u00923¢ÁW#¦óPÁ\u0012\u0096Â½0SÜ&\u0011H°\u0094(\u001edh\u0019,\u0011?\u000bÏ\u0096y \u0099äF/_ä\nÊ×Ø\u0083ºì\u009dÓî\u0083\nXgÓ\u001a{¿ÑÌY¿(\u009aÌ\u00058\u0082,Én}38\u007fâ \u008c\u0098Üþ\u0081ë¤nÏ\u0011\u0097Å&gf$Äc\u001fu\u008a\u000bJ:I÷ ¤V\u0094\u0016¥Ný\th¢Á\u0097\u0007\u0085x34\u0088&\u008dÊï1zú\u00adÔ\u0081!\u008báz\u0010!\u001cv2ö{ðêYº\fâ!\u0093ó(".length();
      int var14 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var41 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var41;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[13];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "ÂÄ\u0081´\b!\u009b\t\u009f§\u0080gü\u000eº«59_³\u0093\u0089È\u001cµ\u009dd\u0082¯Ñ\u0001y";
                     int var5 = "ÂÄ\u0081´\b!\u009b\t\u009f§\u0080gü\u000eº«59_³\u0093\u0089È\u001cµ\u009dd\u0082¯Ñ\u0001y".length();
                     int var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        int var7 = (int)var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var45 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
                        int var53 = -1;

                        while (true) {
                           long var8 = var45;
                           int var10 = (int)var0.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
                           long var55 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
                           switch (var53) {
                              case 0:
                                 var28[var10001] = var55;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[6];
                                    Ŭ = c<"Á">(c<"s">(c<"s">(a<"u">(5411, 8811963895961146067L ^ var20), -5755955600505676392L, var20), c<"s">(a<"u">(20769, 5359286864414873296L ^ var20), -5747450561489483707L, var20), -5704413096976329659L, var20), c<"s">(a<"u">(12818, 2644337918862685669L ^ var20), -5755955600505676392L, var20), -5755949583746366945L, var20);
                                    int var29 = 3 >> 2;
                                    boolean var47 = true;
                                    c<"¢">((var29 != 0), -5748217453598314254L, var20);
                                    int var30 = 3 >> 2;
                                    boolean var48 = true;
                                    c<"¢">((var30 != 0), -5707412506491784638L, var20);
                                    c<"¢">(null, -5756467031342449712L, var20);
                                    c<"¢">(null, -5760767558442597449L, var20);
                                    c<"¢">(null, -5704313607996165156L, var20);
                                    int var31 = 5 >> 3;
                                    boolean var49 = true;
                                    c<"¢">((var31 != 0), -5764345005469263947L, var20);
                                    б = new HashMap<>();
                                    int var32 = 5 >> 3;
                                    boolean var50 = true;
                                    c<"¢">((var32 != 0), -5707224798403626724L, var20);
                                    int var33 = 3 & 4;
                                    boolean var51 = true;
                                    c<"¢">((var33 != 0), -5763249766871407786L, var20);
                                    break _clinit_done;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var55;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u009b\u001c:\u0096BZßôá\u0098À\u0093ÎÂ\n\"";
                                 var5 = "\u009b\u001c:\u0096BZßôá\u0098À\u0093ÎÂ\n\"".length();
                                 var2 = 0;
                           }

                           var10001 = var2;
                           var2 += 8;
                           var7 = (int)var4.substring(var10001, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var45 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
                           var53 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var41;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "l\u0013²B\u0005=^ªë\t\u008a\fwÅ\u008d\u008c¸6Ýþ\u0019\u0004#6\u0085\u000bT.!\u0086\u009d·L\u000e\u0087x\u009cð¥R\u0088\u0091â4î\u0088½y\u0010\u009f¾Ëã6\u000b>\u0013\u009c«cÕÑ\"\u0084\u0098";
                  var17 = "l\u0013²B\u0005=^ªë\t\u008a\fwÅ\u008d\u008c¸6Ýþ\u0019\u0004#6\u0085\u000bT.!\u0086\u009d·L\u000e\u0087x\u009cð¥R\u0088\u0091â4î\u0088½y\u0010\u009f¾Ëã6\u000b>\u0013\u009c«cÕÑ\"\u0084\u0098".length();
                  var14 = 48;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
      }
   }

   public static void getBlockSpeedFactor(class_2248 var0, CallbackInfoReturnable<Float> var1) {
      long var2 = a ^ 7878879912193L;
      class_2248 var4 = var0;
      Ȼ var6 = new Ȼ(var4, c<"Á">((Float)c<"Á">(var1, -5707240682384459363L, var2), -5708261099299492332L, var2));

      try {
         c<"Á">(c<"Y">(-5757022594721593467L, var2), var6, -5756469569474069238L, var2);
         if (c<"Á">(var6, -5751128697994547112L, var2) != c<"Á">(var1, -5695914305619856744L, var2)) {
            c<"Á">(var1, c<"s">(c<"Á">(var6, -5751128697994547112L, var2), -5694320946627725297L, var2), -5698063982307076969L, var2);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, -5695977649717853265L, var2);
      }
   }

   public static class_437 onSetScreen(class_437 param0, CallbackInfo param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 0f: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: new org/rusherhack/client/api/events/client/screen/EventScreen$Change
      // 17: dup
      // 18: ldc2_w 8762225461725725307
      // 1b: lload 3
      // 1c: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: ldc2_w 8765498195992152447
      // 24: lload 3
      // 25: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: aload 6
      // 2c: invokespecial org/rusherhack/client/api/events/client/screen/EventScreen$Change.<init> (Lnet/minecraft/class_437;Lnet/minecraft/class_437;)V
      // 2f: astore 0
      // 30: astore 5
      // 32: ldc2_w 8767855726265306674
      // 35: lload 3
      // 36: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: aload 0
      // 3c: iload 2
      // 3d: ldc2_w 8719544845648830080
      // 40: lload 3
      // 41: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: ldc2_w 8752758471650967118
      // 49: lload 3
      // 4a: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: aload 0
      // 50: aload 5
      // 52: ifnonnull 85
      // 55: ldc2_w 8754767283703503630
      // 58: lload 3
      // 59: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ifeq 84
      // 61: goto 6e
      // 64: ldc2_w 8738266021096524312
      // 67: lload 3
      // 68: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aconst_null
      // 6f: aload 1
      // 70: ldc2_w 8772077737349261625
      // 73: lload 3
      // 74: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: areturn
      // 7a: ldc2_w 8738266021096524312
      // 7d: lload 3
      // 7e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 0
      // 85: ldc2_w 8773000628319673765
      // 88: lload 3
      // 89: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: areturn
      // try (21 -> 39): 40 java/lang/MatchException
      // try (35 -> 50): 50 java/lang/MatchException
   }

   public static void initOptions(class_315 var0) {
      long var1 = a ^ 138522695734213L;
      IMixinOptions var10000 = (IMixinOptions)var0;
      String var10003 = c<"s">(a<"u">(4171, 4735305711661606319L ^ var1), -9070036482838168999L, var1);
      class_7277 var10004 = c<"s">(-9021505115320005824L, var1);
      class_7303 var10005 = (var0x, var1x) -> {
         long var2 = a ^ 132104746015229L;
         Integer var6 = var1x;
         class_2561 var7 = var0x;

         class_2561 var8;
         try {
            switch (c<"Á">(var6, -8578297854362645948L, var2)) {
               case 70:
                  var8 = var7;
                  break;
               case 110:
                  return c<"s">(
                     var7,
                     c<"s">(c<"s">(a<"u">(8655, 5813403847157505561L ^ var2), -8639940355581546399L, var2), -8640048929129076044L, var2),
                     -8583798972116516155L,
                     var2
                  );
               default:
                  return c<"s">(var7, c<"Á">(var6, -8578297854362645948L, var2), -8642796281931334302L, var2);
            }
         } catch (MatchException var5) {
            throw c<"s">(var5, -8642498334811751597L, var2);
         }

         try {
            while (false) {
            }

            return c<"s">(
               var8,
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
      Codec var10007 = c<"Á">(c<"Y">(-9068026710785357179L, var1), (Function<Double, Integer>)var0x -> {
         long var1x = a ^ 57160763317317L;
         return c<"s">((int)(c<"Á">(var0x, 988418232979093478L, var1x) * 40.0 + 70.0), 975102288899661971L, var1x);
      }, (Function<Integer, Double>)var0x -> {
         long var1x = a ^ 90896836315239L;
         return c<"s">((c<"Á">(var0x, -2780435106485085218L, var1x) - 70.0) / 40.0, -2763449606589320311L, var1x);
      }, -9047284295681160212L, var1);
      var10008 = b<"d">(25323, 964320269305482170L ^ var1);
      var10010 = true;
      c<"Á">(var10000, new class_7172<>(var10003, var10004, var10005, var10006, var10007, c<"s">(var10008, -9076991454867067117L, var1), var0x -> {
         long var1x = a ^ 77715198653639L;
         c<"Á">(c<"O">(c<"s">(2683050542712825526L, var1x), 2671721922920424880L, var1x), 2679173068221745906L, var1x);
      }), -9061505805551656968L, var1);
   }

   public static void onMousePress(long var0, int var2, int var3, int var4, CallbackInfo var5, int var6) {
      long var7 = a ^ 118460165313227L;
      int var10 = var6;
      var6 = var2;
      Key var1 = new Key(var6, var3, var4);

      try {
         c<"Á">(c<"Y">(-4336791735234677681L, var7), var1, c<"s">(var10, -4359700604622527235L, var7), -4394040146784402381L, var7);
         if (c<"Á">(var1, -4394916453194899085L, var7)) {
            c<"Á">(var5, -4341014254203759804L, var7);
         }
      } catch (MatchException var9) {
         throw c<"s">(var9, -4379260157490319259L, var7);
      }
   }

   public static class_11659 onRenderEntityMain(class_1297 param0, class_10017 param1, class_4587 param2, class_11659 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 139869537499188
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -1640286038325971819
      // 00c: lload 4
      // 00e: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 0
      // 01a: aload 6
      // 01c: ifnonnull 042
      // 01f: instanceof net/minecraft/class_10042
      // 022: ifeq 055
      // 025: goto 033
      // 028: ldc2_w -1601405021636879718
      // 02b: lload 4
      // 02d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: aload 0
      // 034: goto 042
      // 037: ldc2_w -1601405021636879718
      // 03a: lload 4
      // 03c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: checkcast net/minecraft/class_10042
      // 045: dup
      // 046: astore 8
      // 048: ldc2_w -1601772184962016620
      // 04b: lload 4
      // 04d: invokedynamic O (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: goto 056
      // 055: fconst_0
      // 056: fstore 7
      // 058: aload 0
      // 059: aload 6
      // 05b: ifnonnull 081
      // 05e: instanceof org/rusherhack/mixin/duck/ExtEntityRenderState
      // 061: ifeq 094
      // 064: goto 072
      // 067: ldc2_w -1601405021636879718
      // 06a: lload 4
      // 06c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 0
      // 073: goto 081
      // 076: ldc2_w -1601405021636879718
      // 079: lload 4
      // 07b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: checkcast org/rusherhack/mixin/duck/ExtEntityRenderState
      // 084: dup
      // 085: astore 9
      // 087: ldc2_w -1595422306630878990
      // 08a: lload 4
      // 08c: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: goto 095
      // 094: fconst_0
      // 095: fstore 8
      // 097: new org/rusherhack/client/api/events/render/EventRenderEntity
      // 09a: dup
      // 09b: aload 0
      // 09c: aload 1
      // 09d: dup_x1
      // 09e: ldc2_w -1597361541070204457
      // 0a1: lload 4
      // 0a3: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: aload 1
      // 0a9: ldc2_w -1650002917779642753
      // 0ac: lload 4
      // 0ae: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: aload 1
      // 0b4: ldc2_w -1643075307766499502
      // 0b7: lload 4
      // 0b9: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: fload 7
      // 0c0: fload 8
      // 0c2: aload 2
      // 0c3: aload 3
      // 0c4: aload 0
      // 0c5: ldc2_w -1585915991406021045
      // 0c8: lload 4
      // 0ca: invokedynamic O (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: invokespecial org/rusherhack/client/api/events/render/EventRenderEntity.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_10017;DDDFFLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V
      // 0d2: astore 9
      // 0d4: ldc2_w -1643943141860532560
      // 0d7: lload 4
      // 0d9: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: aload 9
      // 0e0: ldc2_w -1601879455886589102
      // 0e3: lload 4
      // 0e5: invokedynamic Y (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ldc2_w -1586903912544833844
      // 0ed: lload 4
      // 0ef: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: aload 9
      // 0f6: ldc2_w -1589467707363567149
      // 0f9: lload 4
      // 0fb: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: aload 6
      // 102: ifnonnull 12f
      // 105: ifnull 12e
      // 108: goto 116
      // 10b: ldc2_w -1601405021636879718
      // 10e: lload 4
      // 110: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: aload 9
      // 118: ldc2_w -1589467707363567149
      // 11b: lload 4
      // 11d: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: areturn
      // 123: ldc2_w -1601405021636879718
      // 126: lload 4
      // 128: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: aload 3
      // 12f: areturn
      // try (12 -> 17): 18 java/lang/MatchException
      // try (15 -> 23): 24 java/lang/MatchException
      // try (37 -> 42): 43 java/lang/MatchException
      // try (40 -> 48): 49 java/lang/MatchException
      // try (88 -> 105): 106 java/lang/MatchException
      // try (104 -> 115): 115 java/lang/MatchException
   }

   public static void onRenderSignText(CallbackInfo param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 13987380392011
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2214650594163802902
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w -2209725077799824326
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Č; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w -2180851306255596565
      // 22: lload 1
      // 23: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 58
      // 2b: goto 38
      // 2e: ldc2_w -2181473867430587675
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w -2209725077799824326
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Č; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w -2181473867430587675
      // 47: lload 1
      // 48: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: ldc2_w -2161862964176678676
      // 52: lload 1
      // 53: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (13 -> 25): 26 java/lang/MatchException
   }

   public static void isPlayerPushedByFluid(class_1657 var0, CallbackInfoReturnable<Boolean> var1) {
      long var2 = a ^ 140067739891126L;
      class_1657 var4 = var0;

      try {
         if (!c<"Á">(var4, c<"O">(c<"Y">(7248976584201183099L, var2), 7237571762723896993L, var2), 7251646210936759934L, var2)) {
            return;
         }
      } catch (MatchException var6) {
         throw c<"s">(var6, 7225087512173549336L, var2);
      }

      Ȭ var7 = new Ȭ(c<"Y">(7238795845405678122L, var2));

      try {
         c<"Á">(c<"Y">(7254606572642308914L, var2), var7, 7254051202324834749L, var2);
         if (c<"Á">(var7, 7241517842321884686L, var2)) {
            int var10001 = 3 ^ 3;
            boolean var10003 = true;
            c<"Á">(var1, c<"s">((var10001 != 0), 7226433155164007329L, var2), 7231391979422367776L, var2);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, 7225087512173549336L, var2);
      }
   }

   public static float getLightmapBrightness(float param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 63851608567798
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 9150977642720568151
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 9089469037688706721
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ĝ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 9079601960307711062
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull 9f
      // 28: ifeq 80
      // 2b: goto 38
      // 2e: ldc2_w 9080646328574545240
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 9089469037688706721
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ĝ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 9081550707904875268
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 9079974266621968881
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w 9085349201404378491
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: aload 3
      // 60: ifnonnull 9f
      // 63: goto 70
      // 66: ldc2_w 9080646328574545240
      // 69: lload 1
      // 6a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: ifeq a2
      // 73: goto 80
      // 76: ldc2_w 9080646328574545240
      // 79: lload 1
      // 7a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: ldc2_w 9094917420206447842
      // 83: lload 1
      // 84: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/b; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w 9079601960307711062
      // 8c: lload 1
      // 8d: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: goto 9f
      // 95: ldc2_w 9080646328574545240
      // 98: lload 1
      // 99: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: ifeq a4
      // a2: fconst_1
      // a3: fstore 0
      // a4: fload 0
      // a5: freturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 37): 38 java/lang/MatchException
      // try (22 -> 43): 44 java/lang/MatchException
      // try (42 -> 54): 55 java/lang/MatchException
   }

   public static void mayPlaceInShulkerSlot(CallbackInfoReturnable<Boolean> var0) {
      long var1 = a ^ 71739596157460L;
      String[] var3 = c<"s">(2530097765182209717L, var1);

      Ʃ var10000;
      label26: {
         try {
            var10000 = c<"Y">(2588632254018743900L, var1);
            if (var3 != null) {
               break label26;
            }

            if (var10000 == null) {
               return;
            }
         } catch (MatchException var5) {
            throw c<"s">(var5, 2586918402718388410L, var1);
         }

         var10000 = c<"Y">(2588632254018743900L, var1);
      }

      try {
         if (c<"Á">(var10000, 2585984060270805428L, var1)) {
            int var10003 = 5 >> 2;
            c<"Á">(var0, c<"s">((5 >> 2 != 0), 2588247012925484035L, var1), 2592154644022036354L, var1);
         }
      } catch (MatchException var4) {
         throw c<"s">(var4, 2586918402718388410L, var1);
      }
   }

   public static void onPushOutOfBlocks(class_746 var0, CallbackInfo var1) {
      long var2 = a ^ 100046872223605L;
      class_746 var4 = var0;

      try {
         if (!c<"Á">(var4, c<"O">(c<"Y">(-8189043503766342216L, var2), -8164427208611802014L, var2), -8182618402494472891L, var2)) {
            return;
         }
      } catch (MatchException var6) {
         throw c<"s">(var6, -8176408998408225317L, var2);
      }

      Ȭ var7 = new Ȭ(c<"Y">(-8178714405032528402L, var2));

      try {
         c<"Á">(c<"Y">(-8183410353067394575L, var2), var7, -8185093605401574530L, var2);
         if (c<"Á">(var7, -8161596173344756531L, var2)) {
            c<"Á">(var1, -8178625117118374150L, var2);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, -8176408998408225317L, var2);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void postChatEdited(class_342 var0) {
      long var1 = a ^ 72591076210069L;
      String[] var3 = c<"s">(-6584907272145897164L, var1);
      class_364 var10;
      class_364 var10000 = var10 = c<"O">(c<"Y">(-6576745661222265000L, var1), -6591485198926719908L, var1);

      class_342 var5;
      label48: {
         label52: {
            label53: {
               label54: {
                  try {
                     var11 = var10000 instanceof class_408;
                     if (var3 != null) {
                        break label54;
                     }

                     if (!var11) {
                        break label52;
                     }
                  } catch (MatchException var9) {
                     throw c<"s">(var9, -6600139953016285381L, var1);
                  }

                  var10000 = var10 = c<"Á">(var10, -6606249045103943460L, var1);

                  try {
                     if (var3 != null) {
                        break label53;
                     }

                     var11 = var10000 instanceof class_342;
                  } catch (MatchException var8) {
                     throw c<"s">(var8, -6600139953016285381L, var1);
                  }
               }

               if (!var11) {
                  break label52;
               }

               var10000 = var10;
            }

            class_342 var13 = var5 = (class_342)var10000;

            try {
               if (c<"Á">(var13, -6608622603095481652L, var1)) {
                  break label48;
               }
            } catch (MatchException var7) {
               throw c<"s">(var7, -6600139953016285381L, var1);
            }
         }

         try {
            return;
         } catch (MatchException var6) {
            throw c<"s">(var6, -6600139953016285381L, var1);
         }
      }

      c<"Á">(c<"Á">(c<"Á">(c<"Y">(-6606829540749479309L, var1), -6589017234464458074L, var1), -6587118860066831830L, var1), var5, -6619452630122483463L, var1);
   }

   public static void sendChatMessage(String param0, CallbackInfo param1, class_634 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 039: invokedynamic Y (JJ)Lorg/rusherhack/client/џ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w -7933043129969963071
      // 041: lload 3
      // 042: invokedynamic Á (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ӹ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 080: invokedynamic Y (JJ)Lorg/rusherhack/client/џ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w -7933043129969963071
      // 088: lload 3
      // 089: invokedynamic Á (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ӹ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // try (10 -> 16): 17 java/lang/MatchException
      // try (37 -> 40): 41 java/lang/MatchException
      // try (39 -> 74): 74 java/lang/MatchException
      // try (87 -> 101): 102 java/lang/MatchException
      // try (100 -> 111): 111 java/lang/MatchException
      // try (123 -> 126): 127 java/lang/MatchException
      // try (125 -> 158): 159 java/lang/MatchException
   }

   public static int getBlockEntityViewDistance(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 25256670543141
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3183448196067422596
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 3228359749089164267
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ǒ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 3229667017896660613
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull bc
      // 28: ifeq bb
      // 2b: goto 38
      // 2e: ldc2_w 3231266020575829899
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 3228359749089164267
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ǒ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 3212686692221900906
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 3229538977147163426
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w 3226415838919946152
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: aload 3
      // 60: ifnonnull bc
      // 63: goto 70
      // 66: ldc2_w 3231266020575829899
      // 69: lload 1
      // 6a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: ifeq bb
      // 73: goto 80
      // 76: ldc2_w 3231266020575829899
      // 79: lload 1
      // 7a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: ldc2_w 3228359749089164267
      // 83: lload 1
      // 84: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ǒ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w 3180091987998971083
      // 8c: lload 1
      // 8d: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ldc2_w 3229538977147163426
      // 95: lload 1
      // 96: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: checkcast java/lang/Double
      // 9e: ldc2_w 3231249312061249158
      // a1: lload 1
      // a2: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: ldc2_w 3234192792037843827
      // aa: lload 1
      // ab: invokedynamic s (DJJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: ireturn
      // b1: ldc2_w 3231266020575829899
      // b4: lload 1
      // b5: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: athrow
      // bb: iload 0
      // bc: ireturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 37): 38 java/lang/MatchException
      // try (22 -> 43): 44 java/lang/MatchException
      // try (42 -> 65): 65 java/lang/MatchException
   }

   public static void updateMatrices(class_4184 var0, Matrix4f var1, Matrix4f var2, Matrix4f var3, class_4604 var4) {
      long var5 = a ^ 87271227037549L;
      class_4604 var7 = var4;
      class_4184 var8 = var0;
      c<"Á">(c<"Y">(-8738231842297094624L, var5), var8, var1, var2, var3, var7, -8740284821973534629L, var5);
   }

   public static class_11659 onRenderHands(float param0, class_4587 param1, class_11659 param2, class_746 param3, int param4, CallbackInfo param5, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 12: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: new org/rusherhack/client/impl/events/game/render/Í
      // 1a: dup
      // 1b: aload 0
      // 1c: fload 1
      // 1d: aload 2
      // 1e: invokespecial org/rusherhack/client/impl/events/game/render/Í.<init> (Lnet/minecraft/class_4587;FLnet/minecraft/class_11659;)V
      // 21: astore 0
      // 22: astore 9
      // 24: ldc2_w 7994596128662559085
      // 27: lload 7
      // 29: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: aload 0
      // 2f: iload 6
      // 31: ldc2_w 7952555744001427935
      // 34: lload 7
      // 36: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ldc2_w 7937356792454310161
      // 3e: lload 7
      // 40: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: aload 0
      // 46: aload 9
      // 48: ifnonnull 81
      // 4b: ldc2_w 7935345789920201809
      // 4e: lload 7
      // 50: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ifeq 80
      // 58: goto 66
      // 5b: ldc2_w 7934113428109335879
      // 5e: lload 7
      // 60: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 5
      // 68: ldc2_w 7990373923195633254
      // 6b: lload 7
      // 6d: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: goto 80
      // 75: ldc2_w 7934113428109335879
      // 78: lload 7
      // 7a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: ldc2_w 7995807715364172163
      // 84: lload 7
      // 86: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: areturn
      // try (19 -> 37): 38 java/lang/MatchException
      // try (33 -> 46): 47 java/lang/MatchException
   }

   private static boolean o() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 36792745237700
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -8228966253975941019
      // 0b: lload 0
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: ldc2_w -8230280567805051862
      // 15: lload 0
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 2
      // 1c: ifnonnull 38
      // 1f: ifnull ae
      // 22: goto 2f
      // 25: ldc2_w -8271154432921239958
      // 28: lload 0
      // 29: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: ldc2_w -8230280567805051862
      // 32: lload 0
      // 33: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ldc2_w -8272230138391548060
      // 3b: lload 0
      // 3c: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: aload 2
      // 42: ifnonnull b2
      // 45: ifeq ae
      // 48: goto 55
      // 4b: ldc2_w -8271154432921239958
      // 4e: lload 0
      // 4f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: ldc2_w -8230280567805051862
      // 58: lload 0
      // 59: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w -8273339964931093815
      // 61: lload 0
      // 62: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ldc2_w -8272946385116974397
      // 6a: lload 0
      // 6b: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: checkcast java/lang/Boolean
      // 73: ldc2_w -8275435154254148023
      // 76: lload 0
      // 77: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: aload 2
      // 7d: ifnonnull b2
      // 80: goto 8d
      // 83: ldc2_w -8271154432921239958
      // 86: lload 0
      // 87: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: ifeq ae
      // 90: goto 9d
      // 93: ldc2_w -8271154432921239958
      // 96: lload 0
      // 97: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: bipush 3
      // 9e: bipush 1
      // 9f: ishr
      // a0: dup
      // a1: dup
      // a2: pop2
      // a3: ireturn
      // a4: ldc2_w -8271154432921239958
      // a7: lload 0
      // a8: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: bipush 0
      // af: bipush 1
      // b0: dup
      // b1: pop2
      // b2: ireturn
      // try (8 -> 14): 15 java/lang/MatchException
      // try (22 -> 28): 29 java/lang/MatchException
      // try (27 -> 48): 49 java/lang/MatchException
      // try (33 -> 54): 55 java/lang/MatchException
      // try (53 -> 66): 66 java/lang/MatchException
   }

   public static void decorateName(class_640 param0, CallbackInfoReturnable<class_2561> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 97499322047750
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3742861753455734361
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w -3739885581697280988
      // 1a: lload 2
      // 1b: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ѱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: aload 4
      // 22: ifnonnull 55
      // 25: ldc2_w -3679058958043943258
      // 28: lload 2
      // 29: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ifeq cd
      // 31: goto 3e
      // 34: ldc2_w -3678159933617815640
      // 37: lload 2
      // 38: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: ldc2_w -3689414218526587494
      // 42: lload 2
      // 43: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: goto 55
      // 4b: ldc2_w -3678159933617815640
      // 4e: lload 2
      // 4f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 4
      // 57: ifnonnull 81
      // 5a: ifnull 90
      // 5d: goto 6a
      // 60: ldc2_w -3678159933617815640
      // 63: lload 2
      // 64: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 0
      // 6b: ldc2_w -3689414218526587494
      // 6e: lload 2
      // 6f: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: goto 81
      // 77: ldc2_w -3678159933617815640
      // 7a: lload 2
      // 7b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: checkcast net/minecraft/class_2561
      // 84: ldc2_w -3685910695766521373
      // 87: lload 2
      // 88: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: goto ac
      // 90: aload 1
      // 91: ldc2_w -3678902853893425716
      // 94: lload 2
      // 95: invokedynamic Á (Ljava/lang/Object;JJ)Lcom/mojang/authlib/GameProfile; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: ldc2_w -3692357882795647332
      // 9d: lload 2
      // 9e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: ldc2_w -3746205929520920224
      // a6: lload 2
      // a7: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: astore 5
      // ae: aload 0
      // af: ldc2_w -3739885581697280988
      // b2: lload 2
      // b3: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ѱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: aload 1
      // b9: aload 5
      // bb: ldc2_w -3684384729793297839
      // be: lload 2
      // bf: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: ldc2_w -3680787274150057840
      // c7: lload 2
      // c8: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: return
      // try (12 -> 21): 22 java/lang/MatchException
      // try (17 -> 30): 31 java/lang/MatchException
      // try (35 -> 38): 39 java/lang/MatchException
      // try (37 -> 47): 48 java/lang/MatchException
   }

   public static void onClearChatMessages(CallbackInfo param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 27933715009926
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 40232074593819943
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: iload 0
      // 18: aload 4
      // 1a: ifnonnull 4c
      // 1d: ifeq af
      // 20: goto 2d
      // 23: ldc2_w 32876274766541608
      // 26: lload 2
      // 27: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: ldc2_w 39134507302776023
      // 30: lload 2
      // 31: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ƥ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: ldc2_w 31835902931083814
      // 39: lload 2
      // 3a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: goto 4c
      // 42: ldc2_w 32876274766541608
      // 45: lload 2
      // 46: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 4
      // 4e: ifnonnull 95
      // 51: ifeq af
      // 54: goto 61
      // 57: ldc2_w 32876274766541608
      // 5a: lload 2
      // 5b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: ldc2_w 39134507302776023
      // 64: lload 2
      // 65: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ƥ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: ldc2_w 40329752474715147
      // 6d: lload 2
      // 6e: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ldc2_w 32280603033059201
      // 76: lload 2
      // 77: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: checkcast java/lang/Boolean
      // 7f: ldc2_w 28577970118279947
      // 82: lload 2
      // 83: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: goto 95
      // 8b: ldc2_w 32876274766541608
      // 8e: lload 2
      // 8f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: ifeq af
      // 98: aload 1
      // 99: ldc2_w 39666341967089673
      // 9c: lload 2
      // 9d: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: goto af
      // a5: ldc2_w 32876274766541608
      // a8: lload 2
      // a9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: return
      // try (12 -> 16): 17 java/lang/MatchException
      // try (15 -> 27): 28 java/lang/MatchException
      // try (32 -> 35): 36 java/lang/MatchException
      // try (34 -> 53): 54 java/lang/MatchException
      // try (58 -> 63): 64 java/lang/MatchException
   }

   public static void onReleaseKey(class_304 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 27063937138101
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1387690183774752492
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 3
      // 13: ifnonnull e9
      // 16: ldc2_w -1416828232399901538
      // 19: lload 1
      // 1a: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: ifeq dc
      // 22: goto 2f
      // 25: ldc2_w -1420941522554216677
      // 28: lload 1
      // 29: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: ldc2_w -1389553747902092926
      // 32: lload 1
      // 33: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ә; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: aload 3
      // 39: ifnonnull 62
      // 3c: goto 49
      // 3f: ldc2_w -1420941522554216677
      // 42: lload 1
      // 43: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: ifnull dc
      // 4c: goto 59
      // 4f: ldc2_w -1420941522554216677
      // 52: lload 1
      // 53: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: ldc2_w -1389553747902092926
      // 5c: lload 1
      // 5d: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ә; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: ldc2_w -1422544367561912811
      // 65: lload 1
      // 66: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: aload 3
      // 6c: ifnonnull a4
      // 6f: ifeq dc
      // 72: goto 7f
      // 75: ldc2_w -1420941522554216677
      // 78: lload 1
      // 79: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: ldc2_w -1389553747902092926
      // 82: lload 1
      // 83: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ә; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: bipush 3
      // 89: bipush 4
      // 8a: iand
      // 8b: bipush 1
      // 8c: dup
      // 8d: pop2
      // 8e: ldc2_w -1392760386349916705
      // 91: lload 1
      // 92: invokedynamic Á (Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: goto a4
      // 9a: ldc2_w -1420941522554216677
      // 9d: lload 1
      // 9e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: aload 3
      // a5: ifnonnull d8
      // a8: ifeq dc
      // ab: goto b8
      // ae: ldc2_w -1420941522554216677
      // b1: lload 1
      // b2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: athrow
      // b8: ldc2_w -1414373957457758325
      // bb: lload 1
      // bc: invokedynamic Y (JJ)Ljava/util/List; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: aload 0
      // c2: ldc2_w -1441108680694602462
      // c5: lload 1
      // c6: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: goto d8
      // ce: ldc2_w -1420941522554216677
      // d1: lload 1
      // d2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: ifeq dc
      // db: return
      // dc: aload 0
      // dd: checkcast org/rusherhack/client/api/accessors/client/IMixinKeyMapping
      // e0: ldc2_w -1440122318792844679
      // e3: lload 1
      // e4: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: return
      // try (8 -> 14): 15 java/lang/MatchException
      // try (10 -> 24): 25 java/lang/MatchException
      // try (19 -> 30): 31 java/lang/MatchException
      // try (38 -> 44): 45 java/lang/MatchException
      // try (43 -> 61): 62 java/lang/MatchException
      // try (66 -> 69): 70 java/lang/MatchException
      // try (68 -> 81): 82 java/lang/MatchException
   }

   public static void getCameraDistance(class_4184 var0, CallbackInfoReturnable<Float> var1) {
      long var2 = a ^ 44929177243051L;
      class_4184 var4 = var0;
      É var6 = new É(var4, c<"Á">(var1, 6655796781123018290L, var2));
      c<"Á">(c<"Y">(6679081811492481839L, var2), var6, 6680745463678112160L, var2);
      float var7;
      float var10000 = var7 = c<"Á">(var6, 6681998517666722665L, var2);

      try {
         if (var10000 != c<"Á">(var1, 6655796781123018290L, var2)) {
            c<"Á">(var1, c<"s">(var7, 6652831164945978533L, var2), 6649080008022390845L, var2);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, 6654628612067569413L, var2);
      }
   }

   public static void setBlockEntityRenderStateBlockEntity(class_11954 param0, class_2586 param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 44781775475323
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4362898394708631846
      // 0b: lload 3
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: astore 6
      // 16: aload 6
      // 18: aload 5
      // 1a: ifnonnull 3f
      // 1d: instanceof org/rusherhack/mixin/duck/ExtBlockEntityRenderState
      // 20: ifeq 73
      // 23: goto 30
      // 26: ldc2_w -4356672913101311787
      // 29: lload 3
      // 2a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 6
      // 32: goto 3f
      // 35: ldc2_w -4356672913101311787
      // 38: lload 3
      // 39: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: checkcast org/rusherhack/mixin/duck/ExtBlockEntityRenderState
      // 42: astore 0
      // 43: aload 1
      // 44: ifnull 73
      // 47: fload 2
      // 48: aload 0
      // 49: dup_x1
      // 4a: aload 1
      // 4b: ldc2_w -4361074107005294254
      // 4e: lload 3
      // 4f: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ldc2_w -4342728314420879586
      // 57: lload 3
      // 58: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ldc2_w -4355275744895224538
      // 60: lload 3
      // 61: invokedynamic Á (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: goto 73
      // 69: ldc2_w -4356672913101311787
      // 6c: lload 3
      // 6d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: return
      // try (10 -> 15): 16 java/lang/MatchException
      // try (13 -> 21): 22 java/lang/MatchException
      // try (28 -> 43): 44 java/lang/MatchException
   }

   public static void Ɖ(CallbackInfoReturnable<Integer> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 106279266971377
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 9221567828742677072
      // 00b: lload 1
      // 00c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w 9222644927234248223
      // 018: lload 1
      // 019: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: ldc2_w 9153112535297350993
      // 021: lload 1
      // 022: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 3
      // 028: ifnonnull 06f
      // 02b: ifeq 072
      // 02e: goto 03b
      // 031: ldc2_w 9152357892037413983
      // 034: lload 1
      // 035: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: ldc2_w 9222644927234248223
      // 03e: lload 1
      // 03f: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: ldc2_w 9163898083069799040
      // 047: lload 1
      // 048: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ldc2_w 9152957969333666038
      // 050: lload 1
      // 051: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: checkcast java/lang/Boolean
      // 059: ldc2_w 9156660603082783868
      // 05c: lload 1
      // 05d: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: goto 06f
      // 065: ldc2_w 9152357892037413983
      // 068: lload 1
      // 069: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: ifne 073
      // 072: return
      // 073: ldc2_w 9162253189250712900
      // 076: lload 1
      // 077: invokedynamic s (JJ)Lorg/rusherhack/client/api/utils/objects/Dimension; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: dup
      // 07d: astore 0
      // 07e: ifnonnull 082
      // 081: return
      // 082: ldc2_w 9217720905184705153
      // 085: lload 1
      // 086: invokedynamic Y (JJ)[I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 0
      // 08c: ldc2_w 9169861989151606425
      // 08f: lload 1
      // 090: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: iaload
      // 096: tableswitch 361 1 3 26 156 259
      // 0b0: ldc2_w 9222644927234248223
      // 0b3: lload 1
      // 0b4: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: goto 0c6
      // 0bc: ldc2_w 9152357892037413983
      // 0bf: lload 1
      // 0c0: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: bipush 0
      // 0c7: ifne 196
      // 0ca: ldc2_w 9219687767276254607
      // 0cd: lload 1
      // 0ce: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w 9152957969333666038
      // 0d6: lload 1
      // 0d7: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: checkcast java/lang/Boolean
      // 0df: ldc2_w 9156660603082783868
      // 0e2: lload 1
      // 0e3: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ifeq 1ff
      // 0eb: goto 0f8
      // 0ee: ldc2_w 9152357892037413983
      // 0f1: lload 1
      // 0f2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 4
      // 0fa: ldc2_w 9222644927234248223
      // 0fd: lload 1
      // 0fe: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w 9214507875476181804
      // 106: lload 1
      // 107: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ldc2_w 9164639493919414721
      // 10f: lload 1
      // 110: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w 9168221668995404327
      // 118: lload 1
      // 119: invokedynamic s (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ldc2_w 9159212767599745895
      // 121: lload 1
      // 122: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: return
      // 128: ldc2_w 9152357892037413983
      // 12b: lload 1
      // 12c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: ldc2_w 9222644927234248223
      // 135: lload 1
      // 136: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ldc2_w 9157366878813318064
      // 13e: lload 1
      // 13f: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc2_w 9152957969333666038
      // 147: lload 1
      // 148: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: checkcast java/lang/Boolean
      // 150: ldc2_w 9156660603082783868
      // 153: lload 1
      // 154: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ifeq 1ff
      // 15c: aload 4
      // 15e: ldc2_w 9222644927234248223
      // 161: lload 1
      // 162: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ldc2_w 9160375134152154879
      // 16a: lload 1
      // 16b: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ldc2_w 9164639493919414721
      // 173: lload 1
      // 174: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w 9168221668995404327
      // 17c: lload 1
      // 17d: invokedynamic s (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: ldc2_w 9159212767599745895
      // 185: lload 1
      // 186: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: return
      // 18c: ldc2_w 9152357892037413983
      // 18f: lload 1
      // 190: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: goto 0c6
      // 199: ldc2_w 9222644927234248223
      // 19c: lload 1
      // 19d: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ldc2_w 9164521459252679563
      // 1a5: lload 1
      // 1a6: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: ldc2_w 9152957969333666038
      // 1ae: lload 1
      // 1af: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: checkcast java/lang/Boolean
      // 1b7: ldc2_w 9156660603082783868
      // 1ba: lload 1
      // 1bb: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ifeq 1ff
      // 1c3: aload 4
      // 1c5: ldc2_w 9222644927234248223
      // 1c8: lload 1
      // 1c9: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: ldc2_w 9157782921905467448
      // 1d1: lload 1
      // 1d2: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: ldc2_w 9164639493919414721
      // 1da: lload 1
      // 1db: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: ldc2_w 9168221668995404327
      // 1e3: lload 1
      // 1e4: invokedynamic s (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: ldc2_w 9159212767599745895
      // 1ec: lload 1
      // 1ed: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: goto 1ff
      // 1f5: ldc2_w 9152357892037413983
      // 1f8: lload 1
      // 1f9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: athrow
      // 1ff: return
      // try (10 -> 19): 20 java/lang/MatchException
      // try (18 -> 37): 38 java/lang/MatchException
      // try (51 -> 63): 64 java/lang/MatchException
      // try (68 -> 81): 82 java/lang/MatchException
      // try (70 -> 103): 103 java/lang/MatchException
      // try (107 -> 138): 138 java/lang/MatchException
      // try (143 -> 173): 174 java/lang/MatchException
   }

   public static class_243 onPlayerMove(class_746 param0, class_243 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 71519863019010
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -8715953261698131293
      // 0b: lload 3
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -8706100590078755633
      // 1b: lload 3
      // 1c: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: ldc2_w -8663453144758821611
      // 24: lload 3
      // 25: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: ldc2_w -8717169959773531086
      // 2d: lload 3
      // 2e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: ifne 42
      // 36: aload 0
      // 37: areturn
      // 38: ldc2_w -8651251435409640276
      // 3b: lload 3
      // 3c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: ifnonnull 52
      // 46: aconst_null
      // 47: areturn
      // 48: ldc2_w -8651251435409640276
      // 4b: lload 3
      // 4c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: iload 2
      // 53: ldc2_w -8667720816730939340
      // 56: lload 3
      // 57: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: astore 2
      // 5d: new org/rusherhack/client/api/events/player/EventMove
      // 60: dup
      // 61: aload 0
      // 62: invokespecial org/rusherhack/client/api/events/player/EventMove.<init> (Lnet/minecraft/class_243;)V
      // 65: astore 0
      // 66: ldc2_w -8711733723643907962
      // 69: lload 3
      // 6a: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: aload 0
      // 70: aload 2
      // 71: ldc2_w -8661528787822247686
      // 74: lload 3
      // 75: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: aload 0
      // 7b: aload 5
      // 7d: ifnonnull ae
      // 80: ldc2_w -8661771784257198662
      // 83: lload 3
      // 84: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ifeq ad
      // 8c: goto 99
      // 8f: ldc2_w -8651251435409640276
      // 92: lload 3
      // 93: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: ldc2_w -8657823986969795515
      // 9c: lload 3
      // 9d: invokedynamic Y (JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: areturn
      // a3: ldc2_w -8651251435409640276
      // a6: lload 3
      // a7: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: aload 0
      // ae: ldc2_w -8662129973769183250
      // b1: lload 3
      // b2: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: areturn
      // try (12 -> 25): 25 java/lang/MatchException
      // try (29 -> 33): 33 java/lang/MatchException
      // try (47 -> 62): 63 java/lang/MatchException
      // try (58 -> 71): 71 java/lang/MatchException
   }

   public static void getBlockFriction(class_2248 var0, CallbackInfoReturnable<Float> var1) {
      long var2 = a ^ 90401243706310L;
      class_2248 var4 = var0;
      Ʈ var6 = new Ʈ(var4, c<"Á">((Float)c<"Á">(var1, -6769864872906527910L, var2), -6769055563297801005L, var2));

      try {
         c<"Á">(c<"Y">(-6711023830859852478L, var2), var6, -6711563567479066675L, var2);
         if (c<"Á">(var6, -6769456713065221722L, var2) != c<"Á">(var1, -6758960706174558113L, var2)) {
            c<"Á">(var1, c<"s">(c<"Á">(var6, -6769456713065221722L, var2), -6755715728673723704L, var2), -6761242326561880496L, var2);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, -6758628071926738584L, var2);
      }
   }

   public static void onRenderTablistPingIcon(class_332 var0, int var1, int var2, class_640 var3, CallbackInfo var4) {
      long var5 = a ^ 11110743991278L;
      String[] var7 = c<"s">(-943788178548576433L, var5);
      class_640 var11 = var3;
      class_332 var14 = var0;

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
            (Բ)c<"Á">(c<"O">(c<"Y">(-940949583065634100L, var5), -984059700736939117L, var5), -1001280757845438999L, var5),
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
            (Բ)c<"Á">(c<"O">(c<"Y">(-940949583065634100L, var5), -984059700736939117L, var5), -1001280757845438999L, var5),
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

         var16 = c<"Á">(var11, -1008453813655356546L, var5);
      }

      int var12 = var16;
      var16 = c<"Á">(c<"Y">(-1008676919201790195L, var5), -937122432542190013L, var5);
      int var10001 = c<"Á">(c<"Y">(-942312391555437303L, var5), -937122432542190013L, var5);
      int var10003 = 2 & 5;
      boolean var10005 = true;
      int var10004 = b<"d">(12150, 1684873955392534029L ^ var5);
      boolean var10006 = true;
      int var15 = c<"s">(var16, var10001, c<"s">(var12, var10003, var10004, -1002914775417688113L, var5) / 200.0F, -941257319291792270L, var5);
      String var13 = c<"s">(var12, -991355777593019652L, var5);
      c<"Á">(
         var14,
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
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 114539119607391
      // 06: lxor
      // 07: lstore 0
      // 08: new org/rusherhack/client/impl/events/game/render/Ş
      // 0b: dup
      // 0c: invokespecial org/rusherhack/client/impl/events/game/render/Ş.<init> ()V
      // 0f: astore 3
      // 10: ldc2_w 8023056702915851006
      // 13: lload 0
      // 14: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: ldc2_w 8017706366689286363
      // 1c: lload 0
      // 1d: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 3
      // 23: ldc2_w 8017118079475065428
      // 26: lload 0
      // 27: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: astore 2
      // 2d: aload 3
      // 2e: ldc2_w 8040646433383632359
      // 31: lload 0
      // 32: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: aload 2
      // 38: ifnonnull 60
      // 3b: ifne 5c
      // 3e: goto 4b
      // 41: ldc2_w 8047296500228627697
      // 44: lload 0
      // 45: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: bipush 2
      // 4c: bipush 3
      // 4d: ixor
      // 4e: dup
      // 4f: dup
      // 50: pop2
      // 51: ireturn
      // 52: ldc2_w 8047296500228627697
      // 55: lload 0
      // 56: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: bipush 0
      // 5d: bipush 1
      // 5e: dup
      // 5f: pop2
      // 60: ireturn
      // try (19 -> 26): 27 java/lang/MatchException
      // try (25 -> 38): 38 java/lang/MatchException
   }

   public static boolean ӆ(class_1937 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 27418875494133
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8069869251202232916
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 8003919401208750730
      // 16: lload 1
      // 17: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: aload 3
      // 1d: ifnonnull 74
      // 20: ifne 63
      // 23: goto 30
      // 26: ldc2_w 8000588955282250843
      // 29: lload 1
      // 2a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: checkcast org/rusherhack/client/api/accessors/world/IMixinLevel
      // 34: ldc2_w 8067404173701417606
      // 37: lload 1
      // 38: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: f2d
      // 3e: ldc2_w 0.2
      // 41: dcmpl
      // 42: aload 3
      // 43: ifnonnull 79
      // 46: goto 53
      // 49: ldc2_w 8000588955282250843
      // 4c: lload 1
      // 4d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: ifle 75
      // 56: goto 63
      // 59: ldc2_w 8000588955282250843
      // 5c: lload 1
      // 5d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: bipush 1
      // 64: dup
      // 65: dup
      // 66: pop2
      // 67: goto 74
      // 6a: ldc2_w 8000588955282250843
      // 6d: lload 1
      // 6e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: ireturn
      // 75: bipush 0
      // 76: bipush 1
      // 77: dup
      // 78: pop2
      // 79: ireturn
      // try (8 -> 15): 16 java/lang/MatchException
      // try (14 -> 30): 31 java/lang/MatchException
      // try (20 -> 36): 37 java/lang/MatchException
      // try (35 -> 45): 46 java/lang/MatchException
   }

   public static void onReleaseUseItem(CallbackInfo var0) {
      long var1 = a ^ 80809469266821L;
      CallbackInfo var3 = var0;
      Ր var5 = new Ր();

      try {
         c<"Á">(c<"Y">(-2693508650762523391L, var1), var5, -2695220516187957362L, var1);
         if (c<"Á">(var5, -2716730475951720387L, var1)) {
            c<"Á">(var3, -2697730622153029110L, var1);
         }
      } catch (MatchException var4) {
         throw c<"s">(var4, -2704520612329314005L, var1);
      }
   }

   public static class_332 unwrapChatGraphics(class_12233 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 66304076991901
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2551909375214091972
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: instanceof org/rusherhack/client/api/accessors/gui/IMixinChatComponent$DrawingBackgroundGraphicsAccess
      // 16: aload 3
      // 17: ifnonnull 59
      // 1a: ifeq 44
      // 1d: goto 2a
      // 20: ldc2_w -2562572486832902349
      // 23: lload 1
      // 24: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: checkcast org/rusherhack/client/api/accessors/gui/IMixinChatComponent$DrawingBackgroundGraphicsAccess
      // 2e: dup
      // 2f: pop
      // 30: ldc2_w -2583737155432972478
      // 33: lload 1
      // 34: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: areturn
      // 3a: ldc2_w -2562572486832902349
      // 3d: lload 1
      // 3e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 0
      // 45: aload 3
      // 46: ifnonnull 5d
      // 49: instanceof org/rusherhack/client/api/accessors/gui/IMixinChatComponent$DrawingFocusedGraphicsAccess
      // 4c: goto 59
      // 4f: ldc2_w -2562572486832902349
      // 52: lload 1
      // 53: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: ifeq 6c
      // 5c: aload 0
      // 5d: checkcast org/rusherhack/client/api/accessors/gui/IMixinChatComponent$DrawingFocusedGraphicsAccess
      // 60: dup
      // 61: pop
      // 62: ldc2_w -2565868821472624467
      // 65: lload 1
      // 66: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: areturn
      // 6c: aconst_null
      // 6d: areturn
      // try (8 -> 13): 14 java/lang/MatchException
      // try (12 -> 26): 26 java/lang/MatchException
      // try (30 -> 34): 35 java/lang/MatchException
   }

   public static void ō(CallbackInfoReturnable<Integer> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 66499661995002
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 788916940993189723
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 789878573280557844
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 724304973774301274
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull 6c
      // 28: ifeq 95
      // 2b: goto 38
      // 2e: ldc2_w 723084823201937748
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 789878573280557844
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 731808633679863691
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 724668414722422269
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w 727791622185503095
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 6c
      // 62: ldc2_w 723084823201937748
      // 65: lload 1
      // 66: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: ifeq 95
      // 6f: aload 0
      // 70: bipush 5
      // 71: bipush 3
      // 72: ishr
      // 73: bipush 1
      // 74: dup
      // 75: pop2
      // 76: ldc2_w 736142664471013164
      // 79: lload 1
      // 7a: invokedynamic s (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w 727141872477023852
      // 82: lload 1
      // 83: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: goto 95
      // 8b: ldc2_w 723084823201937748
      // 8e: lload 1
      // 8f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 35): 36 java/lang/MatchException
      // try (40 -> 54): 55 java/lang/MatchException
   }

   public static EventRenderBlockEntity onRenderBlockEntity(class_2586 param0, class_11954 param1, class_4587 param2, class_11659 param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // try (12 -> 17): 18 java/lang/MatchException
      // try (15 -> 23): 24 java/lang/MatchException
      // try (37 -> 55): 55 java/lang/MatchException
   }

   public static void onDestroyBlock(class_2338 var0, CallbackInfoReturnable<Boolean> var1) {
      long var2 = a ^ 103268615500886L;
      class_2338 var5 = var0;
      ʛ var4 = new ʛ(var5);
      c<"Á">(c<"Y">(-6535381985323724078L, var2), var4, -6535932888790800291L, var2);
   }

   public static void isElytraFlying(class_1309 param0, CallbackInfoReturnable<Boolean> param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 34297626208602
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -5164810128066124293
      // 00b: lload 3
      // 00c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w -5154957331890617449
      // 01b: lload 3
      // 01c: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -5143843626744487347
      // 024: lload 3
      // 025: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w -5147863769449117637
      // 02d: lload 3
      // 02e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ifne 041
      // 036: return
      // 037: ldc2_w -5140636210057327628
      // 03a: lload 3
      // 03b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: new org/rusherhack/client/impl/events/game/Ѓ
      // 044: dup
      // 045: aload 1
      // 046: ldc2_w -5142807703537806708
      // 049: lload 3
      // 04a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: invokespecial org/rusherhack/client/impl/events/game/Ѓ.<init> (Z)V
      // 052: astore 0
      // 053: ldc2_w -5169593163677052962
      // 056: lload 3
      // 057: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: aload 0
      // 05d: iload 2
      // 05e: ldc2_w -5121067856751337620
      // 061: lload 3
      // 062: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w -5146401300235337822
      // 06a: lload 3
      // 06b: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: aload 0
      // 071: ldc2_w -5146653084099994910
      // 074: lload 3
      // 075: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: aload 5
      // 07c: ifnonnull 0b4
      // 07f: ifeq 0b3
      // 082: goto 08f
      // 085: ldc2_w -5140636210057327628
      // 088: lload 3
      // 089: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 1
      // 090: bipush 3
      // 091: bipush 3
      // 092: ixor
      // 093: bipush 1
      // 094: dup
      // 095: pop2
      // 096: ldc2_w -5141682511795636403
      // 099: lload 3
      // 09a: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w -5136512722969125684
      // 0a2: lload 3
      // 0a3: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: return
      // 0a9: ldc2_w -5140636210057327628
      // 0ac: lload 3
      // 0ad: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: iload 2
      // 0b4: aload 5
      // 0b6: ifnonnull 0e0
      // 0b9: ifne 117
      // 0bc: goto 0c9
      // 0bf: ldc2_w -5140636210057327628
      // 0c2: lload 3
      // 0c3: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: ldc2_w -5141339046176006057
      // 0cd: lload 3
      // 0ce: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: goto 0e0
      // 0d6: ldc2_w -5140636210057327628
      // 0d9: lload 3
      // 0da: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aload 1
      // 0e1: ldc2_w -5142807703537806708
      // 0e4: lload 3
      // 0e5: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: if_icmpeq 117
      // 0ed: aload 1
      // 0ee: aload 0
      // 0ef: ldc2_w -5141339046176006057
      // 0f2: lload 3
      // 0f3: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ldc2_w -5141682511795636403
      // 0fb: lload 3
      // 0fc: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w -5136512722969125684
      // 104: lload 3
      // 105: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: goto 117
      // 10d: ldc2_w -5140636210057327628
      // 110: lload 3
      // 111: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: return
      // try (10 -> 22): 22 java/lang/MatchException
      // try (34 -> 52): 53 java/lang/MatchException
      // try (51 -> 71): 71 java/lang/MatchException
      // try (76 -> 79): 80 java/lang/MatchException
      // try (78 -> 88): 89 java/lang/MatchException
      // try (93 -> 109): 110 java/lang/MatchException
   }

   public static void onRenderArmorLayer(CallbackInfo var0) {
      long var1 = a ^ 6114729937256L;
      CallbackInfo var3 = var0;
      Armor var5 = new Armor();

      try {
         c<"Á">(c<"Y">(6373702701689090028L, var1), var5, 6374260097018631523L, var1);
         if (c<"Á">(var5, 6386509957034998480L, var1)) {
            c<"Á">(var3, 6368917511405799655L, var1);
         }
      } catch (MatchException var4) {
         throw c<"s">(var4, 6384644276258089926L, var1);
      }
   }

   private static void Ĭ(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 105347063024503
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1909429948969502678
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 3
      // 13: ifnonnull 65
      // 16: ldc2_w 1902149142782301106
      // 19: lload 1
      // 1a: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: ifeq 3a
      // 22: goto 2f
      // 25: ldc2_w 1911085881592343001
      // 28: lload 1
      // 29: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: return
      // 30: ldc2_w 1911085881592343001
      // 33: lload 1
      // 34: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: ldc2_w 1921282663261160918
      // 3d: lload 1
      // 3e: invokedynamic Y (JJ)Ljava/util/HashMap; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: aload 0
      // 44: ldc2_w 1916414308304552696
      // 47: lload 1
      // 48: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: checkcast net/minecraft/class_3545
      // 50: ldc2_w 1912493646783857826
      // 53: lload 1
      // 54: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: checkcast java/lang/Runnable
      // 5c: ldc2_w 1929198578891818035
      // 5f: lload 1
      // 60: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: return
      // try (8 -> 14): 15 java/lang/MatchException
      // try (10 -> 20): 20 java/lang/MatchException
   }

   public static float getTimerSpeed() {
      long var0 = a ^ 125590590640800L;
      return c<"Y">(-4344627303233303520L, var0);
   }

   public static boolean canStartSprintingWhileElytraFlying(boolean param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 132985803022942
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5524070322751901953
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: iload 0
      // 13: aload 3
      // 14: ifnonnull 6b
      // 17: ifne 5a
      // 1a: goto 27
      // 1d: ldc2_w -5499830447995436816
      // 20: lload 1
      // 21: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: ldc2_w -5499137734318991663
      // 2a: lload 1
      // 2b: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ű; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: ldc2_w -5500730224592416258
      // 33: lload 1
      // 34: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: aload 3
      // 3a: ifnonnull 70
      // 3d: goto 4a
      // 40: ldc2_w -5499830447995436816
      // 43: lload 1
      // 44: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: ifeq 6c
      // 4d: goto 5a
      // 50: ldc2_w -5499830447995436816
      // 53: lload 1
      // 54: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: bipush 1
      // 5b: dup
      // 5c: dup
      // 5d: pop2
      // 5e: goto 6b
      // 61: ldc2_w -5499830447995436816
      // 64: lload 1
      // 65: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: ireturn
      // 6c: bipush 0
      // 6d: bipush 1
      // 6e: dup
      // 6f: pop2
      // 70: ireturn
      // try (8 -> 12): 13 java/lang/MatchException
      // try (11 -> 25): 26 java/lang/MatchException
      // try (17 -> 31): 32 java/lang/MatchException
      // try (30 -> 40): 41 java/lang/MatchException
   }

   public static int getChatLineLimit(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 100694431984287
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8905776079139874366
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 8898032264333343668
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 95
      // 1f: ifeq 94
      // 22: goto 2f
      // 25: ldc2_w 8893921241871616049
      // 28: lload 1
      // 29: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: ldc2_w 8904261137546975182
      // 32: lload 1
      // 33: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ƥ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ldc2_w 8892454662200875327
      // 3b: lload 1
      // 3c: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: aload 3
      // 42: ifnonnull 95
      // 45: goto 52
      // 48: ldc2_w 8893921241871616049
      // 4b: lload 1
      // 4c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: ifeq 94
      // 55: goto 62
      // 58: ldc2_w 8893921241871616049
      // 5b: lload 1
      // 5c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: ldc2_w 8904261137546975182
      // 65: lload 1
      // 66: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ƥ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: ldc2_w 8903481575490318900
      // 6e: lload 1
      // 6f: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: ldc2_w 8893463551333352600
      // 77: lload 1
      // 78: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: checkcast java/lang/Integer
      // 80: ldc2_w 8904144502337632550
      // 83: lload 1
      // 84: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ireturn
      // 8a: ldc2_w 8893921241871616049
      // 8d: lload 1
      // 8e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: iload 0
      // 95: ireturn
      // try (8 -> 14): 15 java/lang/MatchException
      // try (13 -> 27): 28 java/lang/MatchException
      // try (19 -> 33): 34 java/lang/MatchException
      // try (32 -> 52): 52 java/lang/MatchException
   }

   public static void onPlayerTick(class_746 param0, int param1, CallbackInfo param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 00f: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: iload 1
      // 015: ldc2_w 4725165817340864017
      // 018: lload 3
      // 019: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: astore 1
      // 01f: astore 5
      // 021: ldc2_w 4686152858274151146
      // 024: lload 3
      // 025: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: aload 5
      // 02c: ifnonnull 05e
      // 02f: ldc2_w 4746798223555631920
      // 032: lload 3
      // 033: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ifnull 06a
      // 03b: goto 048
      // 03e: ldc2_w 4743887131586605705
      // 041: lload 3
      // 042: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: ldc2_w 4686152858274151146
      // 04b: lload 3
      // 04c: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: goto 05e
      // 054: ldc2_w 4743887131586605705
      // 057: lload 3
      // 058: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: ldc2_w 4749728029250991608
      // 061: lload 3
      // 062: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ifnonnull 075
      // 06a: return
      // 06b: ldc2_w 4743887131586605705
      // 06e: lload 3
      // 06f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: ldc2_w 4745609520512681091
      // 078: lload 3
      // 079: invokedynamic s (JJ)Lnet/minecraft/class_3695; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: sipush 7448
      // 081: ldc2_w 8079968121446673183
      // 084: lload 3
      // 085: lxor
      // 086: invokedynamic u (IJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ldc2_w 4738567179016354235
      // 08e: lload 3
      // 08f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w 4749201478567339011
      // 097: lload 3
      // 098: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: new org/rusherhack/client/api/events/player/EventPlayerUpdate
      // 0a0: dup
      // 0a1: aload 6
      // 0a3: invokespecial org/rusherhack/client/api/events/player/EventPlayerUpdate.<init> (Lnet/minecraft/class_746;)V
      // 0a6: astore 0
      // 0a7: ldc2_w 4700786886346290851
      // 0aa: lload 3
      // 0ab: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: aload 0
      // 0b1: aload 1
      // 0b2: ldc2_w 4749373345212712671
      // 0b5: lload 3
      // 0b6: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w 4745609520512681091
      // 0be: lload 3
      // 0bf: invokedynamic s (JJ)Lnet/minecraft/class_3695; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w 4726357004062184162
      // 0c7: lload 3
      // 0c8: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: aload 0
      // 0ce: ldc2_w 4750748838582346655
      // 0d1: lload 3
      // 0d2: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: aload 5
      // 0d9: ifnonnull 114
      // 0dc: ifeq 101
      // 0df: goto 0ec
      // 0e2: ldc2_w 4743887131586605705
      // 0e5: lload 3
      // 0e6: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 2
      // 0ed: ldc2_w 4696564646516593064
      // 0f0: lload 3
      // 0f1: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: return
      // 0f7: ldc2_w 4743887131586605705
      // 0fa: lload 3
      // 0fb: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 1
      // 102: ldc2_w 4748667908577704731
      // 105: lload 3
      // 106: invokedynamic Y (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w 4740674772105850782
      // 10e: lload 3
      // 10f: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: aload 5
      // 116: ifnonnull 1bb
      // 119: ifeq 1a7
      // 11c: goto 129
      // 11f: ldc2_w 4743887131586605705
      // 122: lload 3
      // 123: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 6
      // 12b: dup
      // 12c: dup2
      // 12d: dup2
      // 12e: ldc2_w 4737863739560945882
      // 131: lload 3
      // 132: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w 4696417780170186361
      // 13a: lload 3
      // 13b: invokedynamic ¢ (FJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ldc2_w 4698998141572263989
      // 143: lload 3
      // 144: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w 4742257366198786251
      // 14c: lload 3
      // 14d: invokedynamic ¢ (FJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc2_w 4692816430304996973
      // 155: lload 3
      // 156: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w 4750328088485471498
      // 15e: lload 3
      // 15f: invokedynamic ¢ (DJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ldc2_w 4695725935337300305
      // 167: lload 3
      // 168: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w 4693136914815690518
      // 170: lload 3
      // 171: invokedynamic ¢ (DJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w 4739705488702291777
      // 179: lload 3
      // 17a: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ldc2_w 4753148259803006524
      // 182: lload 3
      // 183: invokedynamic ¢ (DJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ldc2_w 4696662674858142455
      // 18b: lload 3
      // 18c: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ldc2_w 4697066206307725073
      // 194: lload 3
      // 195: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: goto 1a7
      // 19d: ldc2_w 4743887131586605705
      // 1a0: lload 3
      // 1a1: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: ldc2_w 4751439372638236296
      // 1aa: lload 3
      // 1ab: invokedynamic Y (JJ)[I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: aload 1
      // 1b1: ldc2_w 4724864210870126678
      // 1b4: lload 3
      // 1b5: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: iaload
      // 1bb: lookupswitch 246 2 1 25 2 149
      // 1d4: aload 6
      // 1d6: bipush 0
      // 1d7: ifne 24d
      // 1da: aload 0
      // 1db: aload 6
      // 1dd: dup_x1
      // 1de: aload 6
      // 1e0: aload 0
      // 1e1: dup_x1
      // 1e2: ldc2_w 4751651598321439365
      // 1e5: lload 3
      // 1e6: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: ldc2_w 4693037166454662293
      // 1ee: lload 3
      // 1ef: invokedynamic Á (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: ldc2_w 4745007231816976988
      // 1f7: lload 3
      // 1f8: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: ldc2_w 4743097833115068910
      // 200: lload 3
      // 201: invokedynamic Á (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: ldc2_w 4745552133357947744
      // 209: lload 3
      // 20a: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: aload 0
      // 210: ldc2_w 4744124111189537672
      // 213: lload 3
      // 214: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: aload 0
      // 21a: ldc2_w 4753858885490528856
      // 21d: lload 3
      // 21e: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: ldc2_w 4741311174602134566
      // 226: lload 3
      // 227: invokedynamic Á (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 22f: aload 0
      // 230: ldc2_w 4755681622809804238
      // 233: lload 3
      // 234: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ldc2_w 4700861925798289716
      // 23c: lload 3
      // 23d: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: return
      // 243: ldc2_w 4743887131586605705
      // 246: lload 3
      // 247: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: athrow
      // 24d: goto 1d6
      // 250: aload 6
      // 252: dup
      // 253: dup2
      // 254: ldc2_w 4696417780170186361
      // 257: lload 3
      // 258: invokedynamic Y (JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: ldc2_w 4693037166454662293
      // 260: lload 3
      // 261: invokedynamic Á (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: ldc2_w 4742257366198786251
      // 269: lload 3
      // 26a: invokedynamic Y (JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: ldc2_w 4743097833115068910
      // 272: lload 3
      // 273: invokedynamic Á (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: ldc2_w 4750328088485471498
      // 27b: lload 3
      // 27c: invokedynamic Y (JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: ldc2_w 4693136914815690518
      // 284: lload 3
      // 285: invokedynamic Y (JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: ldc2_w 4753148259803006524
      // 28d: lload 3
      // 28e: invokedynamic Y (JJ)D bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: ldc2_w 4741311174602134566
      // 296: lload 3
      // 297: invokedynamic Á (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 29f: ldc2_w 4697066206307725073
      // 2a2: lload 3
      // 2a3: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: ldc2_w 4700861925798289716
      // 2ab: lload 3
      // 2ac: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: return
      // try (15 -> 24): 25 java/lang/MatchException
      // try (20 -> 32): 33 java/lang/MatchException
      // try (37 -> 42): 42 java/lang/MatchException
      // try (65 -> 86): 87 java/lang/MatchException
      // try (85 -> 96): 96 java/lang/MatchException
      // try (107 -> 110): 111 java/lang/MatchException
      // try (109 -> 155): 156 java/lang/MatchException
      // try (170 -> 213): 213 java/lang/MatchException
   }

   public static Object getCameraEntity(Object param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 138149993499477
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2711859558265059340
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w -2689820398346578186
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʜ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull b5
      // 1f: ldc2_w -2692450712483301131
      // 22: lload 1
      // 23: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq b4
      // 2b: goto 38
      // 2e: ldc2_w -2690997472492279301
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w -2703695749391638120
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w -2697084510152523710
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: aload 3
      // 4b: ifnonnull b5
      // 4e: goto 5b
      // 51: ldc2_w -2690997472492279301
      // 54: lload 1
      // 55: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: ifnull b4
      // 5e: goto 6b
      // 61: ldc2_w -2690997472492279301
      // 64: lload 1
      // 65: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: ldc2_w -2703695749391638120
      // 6e: lload 1
      // 6f: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: ldc2_w -2697084510152523710
      // 77: lload 1
      // 78: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: aload 3
      // 7e: ifnonnull b5
      // 81: goto 8e
      // 84: ldc2_w -2690997472492279301
      // 87: lload 1
      // 88: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: aload 0
      // 8f: ldc2_w -2715291574946739867
      // 92: lload 1
      // 93: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: ifeq b4
      // 9b: goto a8
      // 9e: ldc2_w -2690997472492279301
      // a1: lload 1
      // a2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: aconst_null
      // a9: areturn
      // aa: ldc2_w -2690997472492279301
      // ad: lload 1
      // ae: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: aload 0
      // b5: areturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (13 -> 30): 31 java/lang/MatchException
      // try (22 -> 36): 37 java/lang/MatchException
      // try (35 -> 49): 50 java/lang/MatchException
      // try (41 -> 59): 60 java/lang/MatchException
      // try (54 -> 66): 66 java/lang/MatchException
   }

   public static void onHealthUpdate(float var0) {
      long var1 = a ^ 101115731545484L;

      try {
         if (var0 <= 0.0F) {
            c<"Á">(c<"Y">(-7163064615211046136L, var1), new ш(), -7164745763280203385L, var1);
         }
      } catch (MatchException var3) {
         throw c<"s">(var3, -7170137025795526878L, var1);
      }
   }

   public static void onDamageBlock(class_2338 param0, class_2350 param1, CallbackInfoReturnable<Boolean> param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 12: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: new org/rusherhack/client/impl/events/game/Ⱥ
      // 1a: dup
      // 1b: aload 1
      // 1c: aload 0
      // 1d: invokespecial org/rusherhack/client/impl/events/game/Ⱥ.<init> (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 20: astore 0
      // 21: astore 6
      // 23: ldc2_w 2626950547879842795
      // 26: lload 4
      // 28: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: aload 0
      // 2e: iload 3
      // 2f: ldc2_w 2655830858005660505
      // 32: lload 4
      // 34: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: ldc2_w 2639506006543278999
      // 3c: lload 4
      // 3e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: aload 0
      // 44: ldc2_w 2640883698820810455
      // 47: lload 4
      // 49: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: aload 6
      // 50: ifnonnull 7d
      // 53: ifeq 9f
      // 56: goto 64
      // 59: ldc2_w 2638525990885480385
      // 5c: lload 4
      // 5e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 2
      // 65: ldc2_w 2625863536925867000
      // 68: lload 4
      // 6a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: goto 7d
      // 72: ldc2_w 2638525990885480385
      // 75: lload 4
      // 77: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: ifeq 9f
      // 80: aload 0
      // 81: bipush 2
      // 82: bipush 3
      // 83: ixor
      // 84: dup
      // 85: dup
      // 86: pop2
      // 87: ldc2_w 2640595913730800435
      // 8a: lload 4
      // 8c: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: goto 9f
      // 94: ldc2_w 2638525990885480385
      // 97: lload 4
      // 99: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: return
      // try (18 -> 36): 37 java/lang/MatchException
      // try (35 -> 45): 46 java/lang/MatchException
      // try (50 -> 61): 62 java/lang/MatchException
   }

   public static void onDisconnect(int param0, CallbackInfo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 11: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: astore 5
      // 18: ldc2_w 7859485826599465147
      // 1b: lload 2
      // 1c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: new org/rusherhack/client/api/events/client/EventQuit
      // 24: dup
      // 25: ldc2_w 7869451604136876498
      // 28: lload 2
      // 29: invokedynamic Y (JJ)Lorg/rusherhack/client/api/events/client/EventQuit$Reason; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: invokespecial org/rusherhack/client/api/events/client/EventQuit.<init> (Lorg/rusherhack/client/api/events/client/EventQuit$Reason;)V
      // 31: astore 0
      // 32: astore 4
      // 34: ldc2_w 7854702513916156574
      // 37: lload 2
      // 38: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: aload 0
      // 3e: aload 5
      // 40: ldc2_w 7913993817927707362
      // 43: lload 2
      // 44: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: aload 0
      // 4a: ldc2_w 7913671665444704162
      // 4d: lload 2
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: ifeq 83
      // 56: aload 1
      // 57: aload 4
      // 59: ifnonnull 7a
      // 5c: goto 69
      // 5f: ldc2_w 7919758753613684404
      // 62: lload 2
      // 63: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: ifnull 83
      // 6c: goto 79
      // 6f: ldc2_w 7919758753613684404
      // 72: lload 2
      // 73: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 1
      // 7a: ldc2_w 7858924561007164821
      // 7d: lload 2
      // 7e: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: return
      // try (22 -> 38): 39 java/lang/MatchException
      // try (35 -> 44): 45 java/lang/MatchException
   }

   public static class_2561 onAddMessage(class_2561 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 0f: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: new org/rusherhack/client/api/events/client/chat/EventAddChat
      // 17: dup
      // 18: aload 4
      // 1a: invokespecial org/rusherhack/client/api/events/client/chat/EventAddChat.<init> (Lnet/minecraft/class_2561;)V
      // 1d: astore 0
      // 1e: ldc2_w 7594439552488840955
      // 21: lload 1
      // 22: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 0
      // 28: ldc2_w 7593849171763274868
      // 2b: lload 1
      // 2c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: astore 3
      // 32: aload 0
      // 33: aload 3
      // 34: ifnonnull 5d
      // 37: ldc2_w 7617379898410585031
      // 3a: lload 1
      // 3b: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ifeq 5c
      // 43: goto 50
      // 46: ldc2_w 7606015150402706129
      // 49: lload 1
      // 4a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aconst_null
      // 51: areturn
      // 52: ldc2_w 7606015150402706129
      // 55: lload 1
      // 56: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: ldc2_w 7602169099244314981
      // 60: lload 1
      // 61: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: areturn
      // try (22 -> 29): 30 java/lang/MatchException
      // try (25 -> 36): 36 java/lang/MatchException
   }

   public static void onLoadChunk(int var0, int var1, class_2818 var2, CallbackInfoReturnable<class_2818> var3, int var4) {
      long var5 = a ^ 67078078031743L;
      int var7 = var1;
      var1 = var0;
      Load var8 = new Load(new class_1923(var1, var7), var2);
      c<"Á">(c<"Y">(8531163874855813627L, var5), var8, c<"s">(var4, 8560056303768736073L, var5), 8552737532185276807L, var5);
   }

   public static void onRenderItemSlot(class_332 var0, class_1735 var1, int var2, CallbackInfo var3) {
      long var4 = a ^ 133305314916289L;
      class_1735 var7 = var1;
      class_332 var9 = var0;
      Ԑ var8 = new Ԑ(var9, var7);

      try {
         c<"Á">(c<"Y">(2799704480623317317L, var4), var8, c<"s">(var2, 2771167216514154999L, var4), 2742456073448300857L, var4);
         if (c<"Á">(var8, 2740453867005117561L, var4)) {
            c<"Á">(var3, 2795481966993274446L, var4);
         }
      } catch (MatchException var6) {
         throw c<"s">(var6, 2752733559279539567L, var4);
      }
   }

   public static void onRenderLevel(class_9779 param0, class_765 param1, Operation<Void> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 26302729788215
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -8484816538383591530
      // 0b: lload 3
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: astore 6
      // 16: ldc2_w -8438885975665590579
      // 19: lload 3
      // 1a: invokedynamic s (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: dup
      // 20: istore 0
      // 21: aload 5
      // 23: ifnonnull 91
      // 26: ifeq 56
      // 29: goto 36
      // 2c: ldc2_w -8447131911820936807
      // 2f: lload 3
      // 30: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: checkcast org/rusherhack/client/api/accessors/render/IMixinLightTexture
      // 3a: bipush 3
      // 3b: bipush 5
      // 3c: iand
      // 3d: dup
      // 3e: dup
      // 3f: pop2
      // 40: ldc2_w -8431159867857610048
      // 43: lload 3
      // 44: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 56
      // 4c: ldc2_w -8447131911820936807
      // 4f: lload 3
      // 50: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: iload 0
      // 57: ldc2_w -8492261172623161172
      // 5a: lload 3
      // 5b: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: aload 2
      // 61: bipush 3
      // 62: bipush 1
      // 63: ishr
      // 64: dup
      // 65: dup
      // 66: pop2
      // 67: anewarray 4
      // 6a: bipush 1
      // 6b: dup
      // 6c: pop2
      // 6d: dup
      // 6e: bipush 2
      // 6f: bipush 5
      // 70: iand
      // 71: bipush 1
      // 72: dup
      // 73: pop2
      // 74: aload 6
      // 76: aastore
      // 77: ldc2_w -8485825637402742901
      // 7a: lload 3
      // 7b: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: pop
      // 81: bipush 3
      // 82: bipush 2
      // 83: ishr
      // 84: bipush 1
      // 85: dup
      // 86: pop2
      // 87: ldc2_w -8492261172623161172
      // 8a: lload 3
      // 8b: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: iload 0
      // 91: goto a8
      // 94: astore 7
      // 96: bipush 5
      // 97: bipush 3
      // 98: ishr
      // 99: bipush 1
      // 9a: dup
      // 9b: pop2
      // 9c: ldc2_w -8492261172623161172
      // 9f: lload 3
      // a0: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: aload 7
      // a7: athrow
      // a8: ifeq d6
      // ab: aload 1
      // ac: checkcast org/rusherhack/client/api/accessors/render/IMixinLightTexture
      // af: bipush 5
      // b0: bipush 2
      // b1: ishr
      // b2: dup
      // b3: dup
      // b4: pop2
      // b5: ldc2_w -8431159867857610048
      // b8: lload 3
      // b9: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: aload 1
      // bf: fconst_1
      // c0: ldc2_w -8485091282955517593
      // c3: lload 3
      // c4: invokedynamic Á (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: goto d6
      // cc: ldc2_w -8447131911820936807
      // cf: lload 3
      // d0: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: return
      // try (17 -> 34): 35 java/lang/MatchException
      // try (15 -> 18): 19 java/lang/MatchException
      // try (43 -> 67): 78 null
      // try (78 -> 79): 78 null
      // try (90 -> 107): 108 java/lang/MatchException
   }

   public static void isPlayerControllingCamera(class_746 param0, CallbackInfoReturnable<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 5429655001442
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5218250626831259075
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 5210086837282321327
      // 1b: lload 2
      // 1c: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: ldc2_w 5234729471680385653
      // 24: lload 2
      // 25: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: ldc2_w 5216894495858219858
      // 2d: lload 2
      // 2e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 4
      // 35: ifnonnull 67
      // 38: ifeq 90
      // 3b: goto 48
      // 3e: ldc2_w 5228909359731194828
      // 41: lload 2
      // 42: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: ldc2_w 5232250161749705921
      // 4b: lload 2
      // 4c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʜ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ldc2_w 5230094248083122882
      // 54: lload 2
      // 55: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: goto 67
      // 5d: ldc2_w 5228909359731194828
      // 60: lload 2
      // 61: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: ifeq 90
      // 6a: aload 0
      // 6b: bipush 3
      // 6c: bipush 1
      // 6d: ishr
      // 6e: dup
      // 6f: dup
      // 70: pop2
      // 71: ldc2_w 5232348507891746677
      // 74: lload 2
      // 75: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ldc2_w 5228515499769162996
      // 7d: lload 2
      // 7e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: goto 90
      // 86: ldc2_w 5228909359731194828
      // 89: lload 2
      // 8a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: return
      // try (12 -> 25): 26 java/lang/MatchException
      // try (24 -> 36): 37 java/lang/MatchException
      // try (41 -> 55): 56 java/lang/MatchException
   }

   public static void onReceivePacket(class_2596<?> param0, CallbackInfo param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 127879127088563
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -6000057002390884078
      // 00b: lload 3
      // 00c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: iload 2
      // 015: istore 0
      // 016: astore 2
      // 017: aload 2
      // 018: ifnull 071
      // 01b: ldc2_w -6008783896508934274
      // 01e: lload 3
      // 01f: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 5
      // 026: ifnonnull 065
      // 029: goto 036
      // 02c: ldc2_w -6034364017422115043
      // 02f: lload 3
      // 030: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: ldc2_w -6020171382357297500
      // 039: lload 3
      // 03a: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ifnull 071
      // 042: goto 04f
      // 045: ldc2_w -6034364017422115043
      // 048: lload 3
      // 049: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: ldc2_w -6008783896508934274
      // 052: lload 3
      // 053: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: goto 065
      // 05b: ldc2_w -6034364017422115043
      // 05e: lload 3
      // 05f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: ldc2_w -6017264670558431124
      // 068: lload 3
      // 069: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ifnonnull 07c
      // 071: return
      // 072: ldc2_w -6034364017422115043
      // 075: lload 3
      // 076: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: iload 0
      // 07d: aload 5
      // 07f: ifnonnull 12f
      // 082: ifne 12e
      // 085: goto 092
      // 088: ldc2_w -6034364017422115043
      // 08b: lload 3
      // 08c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: ldc2_w -6029997407480149248
      // 095: lload 3
      // 096: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ϩ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: aload 5
      // 09d: ifnonnull 0c6
      // 0a0: goto 0ad
      // 0a3: ldc2_w -6034364017422115043
      // 0a6: lload 3
      // 0a7: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: ifnull 12e
      // 0b0: goto 0bd
      // 0b3: ldc2_w -6034364017422115043
      // 0b6: lload 3
      // 0b7: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: ldc2_w -6029997407480149248
      // 0c0: lload 3
      // 0c1: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ϩ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc2_w -6033565950432309741
      // 0c9: lload 3
      // 0ca: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: aload 5
      // 0d1: ifnonnull 12f
      // 0d4: ifeq 12e
      // 0d7: goto 0e4
      // 0da: ldc2_w -6034364017422115043
      // 0dd: lload 3
      // 0de: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: ldc2_w -6029997407480149248
      // 0e7: lload 3
      // 0e8: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ϩ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 2
      // 0ee: ldc2_w -5999568130433788719
      // 0f1: lload 3
      // 0f2: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: aload 5
      // 0f9: ifnonnull 12f
      // 0fc: goto 109
      // 0ff: ldc2_w -6034364017422115043
      // 102: lload 3
      // 103: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: ifeq 12e
      // 10c: goto 119
      // 10f: ldc2_w -6034364017422115043
      // 112: lload 3
      // 113: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 1
      // 11a: ldc2_w -6000622667229266884
      // 11d: lload 3
      // 11e: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: return
      // 124: ldc2_w -6034364017422115043
      // 127: lload 3
      // 128: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: iload 0
      // 12f: ifeq 148
      // 132: ldc2_w -6001641649435283744
      // 135: lload 3
      // 136: invokedynamic Y (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: goto 151
      // 13e: ldc2_w -6034364017422115043
      // 141: lload 3
      // 142: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: ldc2_w -6020567653080246641
      // 14b: lload 3
      // 14c: invokedynamic Y (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: astore 0
      // 152: new org/rusherhack/client/api/events/network/EventPacket$Receive
      // 155: dup
      // 156: aload 2
      // 157: invokespecial org/rusherhack/client/api/events/network/EventPacket$Receive.<init> (Lnet/minecraft/class_2596;)V
      // 15a: astore 6
      // 15c: ldc2_w -6005408163528975561
      // 15f: lload 3
      // 160: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: aload 6
      // 167: aload 0
      // 168: ldc2_w -6017613706710537397
      // 16b: lload 3
      // 16c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: aload 6
      // 173: ldc2_w -6018496618973688309
      // 176: lload 3
      // 177: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: ifeq 196
      // 17f: aload 1
      // 180: ldc2_w -6000622667229266884
      // 183: lload 3
      // 184: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: goto 196
      // 18c: ldc2_w -6034364017422115043
      // 18f: lload 3
      // 190: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: return
      // try (12 -> 19): 20 java/lang/MatchException
      // try (14 -> 28): 29 java/lang/MatchException
      // try (24 -> 36): 37 java/lang/MatchException
      // try (41 -> 46): 46 java/lang/MatchException
      // try (50 -> 54): 55 java/lang/MatchException
      // try (53 -> 64): 65 java/lang/MatchException
      // try (59 -> 70): 71 java/lang/MatchException
      // try (78 -> 84): 85 java/lang/MatchException
      // try (83 -> 98): 99 java/lang/MatchException
      // try (89 -> 104): 105 java/lang/MatchException
      // try (103 -> 114): 114 java/lang/MatchException
      // try (119 -> 124): 124 java/lang/MatchException
      // try (137 -> 154): 155 java/lang/MatchException
   }

   public static void onRenderChat(class_332 var0, int var1, int var2, int var3, int var4, CallbackInfo var5) {
      long var6 = a ^ 87095902375824L;
      int var10 = var1;
      class_332 var12 = var0;

      try {
         if (c<"Á">(c<"Á">(c<"O">(c<"Y">(-7007678426339580579L, var6), -7032755523489461840L, var6), -7042894484281159098L, var6), -7032856356148684333L, var6)
            == c<"Y">(-7024518201237808836L, var6)) {
            return;
         }
      } catch (MatchException var9) {
         throw c<"s">(var9, -7033889666792886978L, var6);
      }

      Stage var13 = c<"s">(var4, -7051476010999776858L, var6);
      ʳ var11 = new ʳ(var12, var10, var2, var3);

      try {
         c<"Á">(c<"Y">(-7022314206636742380L, var6), var11, var13, -7035151140214007448L, var6);
         if (c<"Á">(var11, -7036528832525091800L, var6)) {
            c<"Á">(var5, -7018092548782076385L, var6);
         }
      } catch (MatchException var8) {
         throw c<"s">(var8, -7033889666792886978L, var6);
      }
   }

   public static void modifyTridentCollision(Args var0, class_1309 var1) {
      long var2 = a ^ 58617532946152L;
      String[] var4 = c<"s">(-8655704130768184759L, var2);
      class_1309 var7 = var1;
      Args var8 = var0;

      boolean var9;
      label30: {
         try {
            var9 = var7 instanceof class_746;
            if (var4 != null) {
               break label30;
            }

            if (!var9) {
               return;
            }
         } catch (MatchException var6) {
            throw c<"s">(var6, -8711403259053673402L, var2);
         }

         var9 = c<"Á">(c<"Y">(-8717735689473768759L, var2), -8710182965120064184L, var2);
      }

      try {
         if (var9) {
            int var10001 = 3 & 4;
            boolean var10003 = true;
            c<"Á">(var8, var10001, c<"s">(1.0, -8707385673913094906L, var2), -8715605417358959879L, var2);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, -8711403259053673402L, var2);
      }
   }

   public static void onBlockPlacePacket(class_1268 param0, class_3965 param1, class_1269 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 95432337826226
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -5712075642425807597
      // 0b: lload 3
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: ldc2_w -5737002303837190495
      // 1a: lload 3
      // 1b: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ɉ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: aload 5
      // 22: ifnonnull 54
      // 25: ldc2_w -5745092044108459502
      // 28: lload 3
      // 29: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ifeq 60
      // 31: goto 3e
      // 34: ldc2_w -5746448674183003364
      // 37: lload 3
      // 38: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: ldc2_w -5737002303837190495
      // 41: lload 3
      // 42: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ɉ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: goto 54
      // 4a: ldc2_w -5746448674183003364
      // 4d: lload 3
      // 4e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 2
      // 55: aload 1
      // 56: aload 0
      // 57: ldc2_w -5715253270564171570
      // 5a: lload 3
      // 5b: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: return
      // try (12 -> 21): 22 java/lang/MatchException
      // try (17 -> 29): 30 java/lang/MatchException
   }

   public static void getEntityStepHeight(class_1297 param0, CallbackInfoReturnable<Float> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 114704599342897
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3586659780460997744
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 5
      // 18: aload 4
      // 1a: ifnonnull 3f
      // 1d: instanceof net/minecraft/class_1309
      // 20: ifeq 86
      // 23: goto 30
      // 26: ldc2_w -3547783202763194977
      // 29: lload 2
      // 2a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 5
      // 32: goto 3f
      // 35: ldc2_w -3547783202763194977
      // 38: lload 2
      // 39: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: checkcast net/minecraft/class_1309
      // 42: astore 0
      // 43: new org/rusherhack/client/impl/events/game/ѐ
      // 46: dup
      // 47: aload 0
      // 48: aload 1
      // 49: ldc2_w -3547601313346548568
      // 4c: lload 2
      // 4d: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: invokespecial org/rusherhack/client/impl/events/game/ѐ.<init> (Lnet/minecraft/class_1309;F)V
      // 55: astore 0
      // 56: ldc2_w -3590885080382588491
      // 59: lload 2
      // 5a: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: aload 0
      // 60: ldc2_w -3590347381522726086
      // 63: lload 2
      // 64: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: aload 1
      // 6a: aload 0
      // 6b: ldc2_w -3591814276149145598
      // 6e: lload 2
      // 6f: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: ldc2_w -3546063279874685377
      // 77: lload 2
      // 78: invokedynamic s (FJJ)Ljava/lang/Float; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: ldc2_w -3540946927865501017
      // 80: lload 2
      // 81: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: return
      // try (10 -> 15): 16 java/lang/MatchException
      // try (13 -> 21): 22 java/lang/MatchException
   }

   private static void ҁ(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 21258132676802
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8199617763290295395
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 3
      // 13: ifnonnull 65
      // 16: ldc2_w 8201202344859088903
      // 19: lload 1
      // 1a: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: ifeq 3a
      // 22: goto 2f
      // 25: ldc2_w 8156237721248203372
      // 28: lload 1
      // 29: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: return
      // 30: ldc2_w 8156237721248203372
      // 33: lload 1
      // 34: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: ldc2_w 8150539932796661347
      // 3d: lload 1
      // 3e: invokedynamic Y (JJ)Ljava/util/HashMap; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: aload 0
      // 44: ldc2_w 8155231869824100685
      // 47: lload 1
      // 48: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: checkcast net/minecraft/class_3545
      // 50: ldc2_w 8151252216496506253
      // 53: lload 1
      // 54: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: checkcast java/lang/Runnable
      // 5c: ldc2_w 8174226181956988806
      // 5f: lload 1
      // 60: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: return
      // try (8 -> 14): 15 java/lang/MatchException
      // try (10 -> 20): 20 java/lang/MatchException
   }

   public static void onHotbarScroll(double var0, CallbackInfo var2) {
      long var3 = a ^ 87750845057844L;
      ʕ var1 = new ʕ(var0);

      try {
         c<"Á">(c<"Y">(-2724754092477076048L, var3), var1, -2726470487147112641L, var3);
         if (c<"Á">(var1, -2666910845200729972L, var3)) {
            c<"Á">(var2, -2720531537003607365L, var3);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, -2682286769736210022L, var3);
      }
   }

   public static void forcePlaceHook(class_1657 param0, CallbackInfoReturnable<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 83352034315365
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7102813835556208444
      // 00b: lload 2
      // 00c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -7112664437002377560
      // 01b: lload 2
      // 01c: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -7088048408072894606
      // 024: lload 2
      // 025: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w -7102122305987960915
      // 02d: lload 2
      // 02e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: aload 4
      // 035: ifnonnull 067
      // 038: ifeq 0af
      // 03b: goto 048
      // 03e: ldc2_w -7091024931412775221
      // 041: lload 2
      // 042: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: ldc2_w -7074385463646425135
      // 04b: lload 2
      // 04c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ñ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w -7092527036358246459
      // 054: lload 2
      // 055: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: goto 067
      // 05d: ldc2_w -7091024931412775221
      // 060: lload 2
      // 061: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: ifeq 0af
      // 06a: ldc2_w -7112664437002377560
      // 06d: lload 2
      // 06e: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w -7098517224769753764
      // 076: lload 2
      // 077: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: dup
      // 07d: astore 8
      // 07f: aload 4
      // 081: ifnonnull 0a6
      // 084: instanceof net/minecraft/class_3965
      // 087: ifeq 0af
      // 08a: goto 097
      // 08d: ldc2_w -7091024931412775221
      // 090: lload 2
      // 091: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 8
      // 099: goto 0a6
      // 09c: ldc2_w -7091024931412775221
      // 09f: lload 2
      // 0a0: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: checkcast net/minecraft/class_3965
      // 0a9: pop
      // 0aa: aload 4
      // 0ac: ifnull 0ba
      // 0af: return
      // 0b0: ldc2_w -7091024931412775221
      // 0b3: lload 2
      // 0b4: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: ldc2_w -7083833961181229713
      // 0bd: lload 2
      // 0be: invokedynamic s (JJ)[Lnet/minecraft/class_1268; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: dup
      // 0c4: astore 8
      // 0c6: arraylength
      // 0c7: istore 7
      // 0c9: bipush 3
      // 0ca: bipush 2
      // 0cb: ishr
      // 0cc: bipush 1
      // 0cd: dup
      // 0ce: pop2
      // 0cf: dup
      // 0d0: istore 6
      // 0d2: iload 7
      // 0d4: if_icmpge 167
      // 0d7: aload 8
      // 0d9: iload 6
      // 0db: aaload
      // 0dc: astore 0
      // 0dd: aload 5
      // 0df: aload 0
      // 0e0: ldc2_w -7104562159125283206
      // 0e3: lload 2
      // 0e4: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: astore 0
      // 0ea: ldc2_w -7074385463646425135
      // 0ed: lload 2
      // 0ee: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ñ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: aload 0
      // 0f4: ldc2_w -7100302005274609978
      // 0f7: lload 2
      // 0f8: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w -7083572966917770550
      // 100: lload 2
      // 101: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: aload 4
      // 108: ifnonnull 149
      // 10b: ifeq 13f
      // 10e: goto 11b
      // 111: ldc2_w -7091024931412775221
      // 114: lload 2
      // 115: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: aload 1
      // 11c: bipush 2
      // 11d: bipush 3
      // 11e: ixor
      // 11f: dup
      // 120: dup
      // 121: pop2
      // 122: ldc2_w -7090277696703098254
      // 125: lload 2
      // 126: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ldc2_w -7095381510469928461
      // 12e: lload 2
      // 12f: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: return
      // 135: ldc2_w -7091024931412775221
      // 138: lload 2
      // 139: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: aload 0
      // 140: ldc2_w -7083951113102324229
      // 143: lload 2
      // 144: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: aload 4
      // 14b: ifnonnull 164
      // 14e: ifne 15f
      // 151: goto 15e
      // 154: ldc2_w -7091024931412775221
      // 157: lload 2
      // 158: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: return
      // 15f: iinc 6 1
      // 162: iload 6
      // 164: goto 0d2
      // 167: return
      // try (10 -> 23): 24 java/lang/MatchException
      // try (22 -> 34): 35 java/lang/MatchException
      // try (48 -> 52): 53 java/lang/MatchException
      // try (50 -> 58): 59 java/lang/MatchException
      // try (63 -> 68): 68 java/lang/MatchException
      // try (99 -> 112): 113 java/lang/MatchException
      // try (111 -> 131): 131 java/lang/MatchException
      // try (139 -> 142): 143 java/lang/MatchException
   }

   public static boolean onClickCommand(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 85370424615047
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8182963663825644582
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: sipush 19203
      // 16: ldc2_w 8445533227128081827
      // 19: lload 1
      // 1a: lxor
      // 1b: invokedynamic u (IJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w 8160726269049412806
      // 23: lload 1
      // 24: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ldc2_w 8183228962102968370
      // 2c: lload 1
      // 2d: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: aload 3
      // 33: ifnonnull 8d
      // 36: ifeq 89
      // 39: goto 46
      // 3c: ldc2_w 8175607889759765033
      // 3f: lload 1
      // 40: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: bipush 3
      // 47: bipush 5
      // 48: iand
      // 49: aload 0
      // 4a: sipush 13062
      // 4d: ldc2_w 761982014662784427
      // 50: lload 1
      // 51: lxor
      // 52: invokedynamic u (IJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w 8170358236954691867
      // 5a: lload 1
      // 5b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ldc2_w 8157583427587242585
      // 63: lload 1
      // 64: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w 8171691606908999382
      // 6c: lload 1
      // 6d: invokedynamic Á (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w 8189903462305070143
      // 75: lload 1
      // 76: invokedynamic s (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: bipush 1
      // 7c: dup
      // 7d: pop2
      // 7e: ireturn
      // 7f: ldc2_w 8175607889759765033
      // 82: lload 1
      // 83: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: bipush 0
      // 8a: bipush 1
      // 8b: dup
      // 8c: pop2
      // 8d: ireturn
      // try (8 -> 23): 24 java/lang/MatchException
      // try (22 -> 53): 53 java/lang/MatchException
   }

   public static void getCameraFov(class_4184 param0, float param1, boolean param2, CallbackInfoReturnable<Float> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 93369578139878
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -6778300793794757561
      // 0c: lload 4
      // 0e: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 3
      // 17: astore 0
      // 18: astore 3
      // 19: iload 2
      // 1a: aload 6
      // 1c: ifnonnull 92
      // 1f: ifeq 7e
      // 22: goto 30
      // 25: ldc2_w -6839699819349421496
      // 28: lload 4
      // 2a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: dup
      // 32: ldc2_w -6832913811116136326
      // 35: lload 4
      // 37: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: checkcast java/lang/Float
      // 3f: ldc2_w -6832104640036880397
      // 42: lload 4
      // 44: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ldc2_w -6774449465020382544
      // 4c: lload 4
      // 4e: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ȗ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: ldc2_w -6829131309117345712
      // 56: lload 4
      // 58: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: fdiv
      // 5e: ldc2_w -6836773721396532760
      // 61: lload 4
      // 63: invokedynamic s (FJJ)Ljava/lang/Float; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: ldc2_w -6842310069934324368
      // 6b: lload 4
      // 6d: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: return
      // 73: ldc2_w -6839699819349421496
      // 76: lload 4
      // 78: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: ldc2_w -6828069543814829608
      // 81: lload 4
      // 83: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/լ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: ldc2_w -6840590592587660474
      // 8b: lload 4
      // 8d: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: aload 6
      // 94: ifnonnull a9
      // 97: ifeq e6
      // 9a: goto a8
      // 9d: ldc2_w -6839699819349421496
      // a0: lload 4
      // a2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: iload 2
      // a9: ifne e6
      // ac: aload 0
      // ad: ldc2_w -6828069543814829608
      // b0: lload 4
      // b2: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/լ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: ldc2_w -6836212118097251009
      // ba: lload 4
      // bc: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: ldc2_w -6840155822974361887
      // c4: lload 4
      // c6: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: checkcast java/lang/Float
      // ce: ldc2_w -6842310069934324368
      // d1: lload 4
      // d3: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: goto e6
      // db: ldc2_w -6839699819349421496
      // de: lload 4
      // e0: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5: athrow
      // e6: return
      // try (12 -> 16): 17 java/lang/MatchException
      // try (15 -> 44): 44 java/lang/MatchException
      // try (54 -> 57): 58 java/lang/MatchException
      // try (63 -> 78): 79 java/lang/MatchException
   }

   public static void isNoGravity(class_1297 param0, CallbackInfoReturnable<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 10772402985568
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3789499328824600895
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w -3796535156881346387
      // 1a: lload 2
      // 1b: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w -3771919151402086025
      // 23: lload 2
      // 24: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: aload 4
      // 2b: ifnonnull 3f
      // 2e: ifnull c0
      // 31: goto 3e
      // 34: ldc2_w -3777714799239579442
      // 37: lload 2
      // 38: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 1
      // 3f: ldc2_w -3796535156881346387
      // 42: lload 2
      // 43: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ldc2_w -3771919151402086025
      // 4b: lload 2
      // 4c: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ldc2_w -3778494176558467446
      // 54: lload 2
      // 55: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ldc2_w -3775704329711521702
      // 5d: lload 2
      // 5e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: aload 4
      // 65: ifnonnull 97
      // 68: ifeq c0
      // 6b: goto 78
      // 6e: ldc2_w -3777714799239579442
      // 71: lload 2
      // 72: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: ldc2_w -3779094712352401661
      // 7b: lload 2
      // 7c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/с; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: ldc2_w -3776538500264465984
      // 84: lload 2
      // 85: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: goto 97
      // 8d: ldc2_w -3777714799239579442
      // 90: lload 2
      // 91: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: ifeq c0
      // 9a: aload 0
      // 9b: bipush 3
      // 9c: bipush 5
      // 9d: iand
      // 9e: dup
      // 9f: dup
      // a0: pop2
      // a1: ldc2_w -3774293551848471433
      // a4: lload 2
      // a5: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: ldc2_w -3779252253664874506
      // ad: lload 2
      // ae: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: goto c0
      // b6: ldc2_w -3777714799239579442
      // b9: lload 2
      // ba: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: return
      // try (12 -> 21): 22 java/lang/MatchException
      // try (27 -> 42): 43 java/lang/MatchException
      // try (41 -> 53): 54 java/lang/MatchException
      // try (58 -> 72): 73 java/lang/MatchException
   }

   public static void onStopDestroyBlock(CallbackInfo var0) {
      long var1 = a ^ 68201208700680L;

      try {
         if (c<"Á">(c<"Y">(5682289818790987678L, var1), 5687621654314914325L, var1)) {
            c<"Á">(var0, 5621278706585869959L, var1);
         }
      } catch (MatchException var3) {
         throw c<"s">(var3, 5691120206072987046L, var1);
      }
   }

   public static void onRender3D(class_4587 var0, float var1, int var2) {
      long var3 = a ^ 94235920453867L;
      int var5 = var2;
      class_4587 var8 = var0;
      Stage var6 = c<"s">(var5, 4710489706279315165L, var3);
      c<"Á">(
         c<"s">(4690471109976179791L, var3), a<"u">(108, 4231711041694643874L ^ var3) + c<"Á">(var6, 4700606184222305746L, var3), 4694054547889726671L, var3
      );
      c<"Á">(var8, 4749180407945631700L, var3);
      EventRender3D var7 = new EventRender3D(c<"s">(4709233030103747160L, var3), var8, var1);
      c<"Á">(c<"Y">(4751474545821365871L, var3), var7, var6, 4694164561553442323L, var3);
      c<"Á">(var8, 4749862406464207003L, var3);
      c<"Á">(c<"s">(4690471109976179791L, var3), 4709437617707176494L, var3);
   }

   public static boolean shouldUseStrongGlint() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 95923703744826
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -7479739550972164709
      // 0b: lload 0
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: ldc2_w -7424129913868010354
      // 15: lload 0
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʪ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 2
      // 1c: ifnonnull 38
      // 1f: ifnull a5
      // 22: goto 2f
      // 25: ldc2_w -7437551203315094636
      // 28: lload 0
      // 29: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: ldc2_w -7424129913868010354
      // 32: lload 0
      // 33: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʪ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ldc2_w -7436194157721339238
      // 3b: lload 0
      // 3c: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: aload 2
      // 42: ifnonnull a9
      // 45: ifeq a5
      // 48: goto 55
      // 4b: ldc2_w -7437551203315094636
      // 4e: lload 0
      // 4f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: ldc2_w -7439467521093655233
      // 58: lload 0
      // 59: invokedynamic Y (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w -7435758184963561667
      // 61: lload 0
      // 62: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: checkcast java/lang/Boolean
      // 6a: ldc2_w -7432687776083092553
      // 6d: lload 0
      // 6e: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 2
      // 74: ifnonnull a9
      // 77: goto 84
      // 7a: ldc2_w -7437551203315094636
      // 7d: lload 0
      // 7e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: ifeq a5
      // 87: goto 94
      // 8a: ldc2_w -7437551203315094636
      // 8d: lload 0
      // 8e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: bipush 3
      // 95: bipush 1
      // 96: ishr
      // 97: dup
      // 98: dup
      // 99: pop2
      // 9a: ireturn
      // 9b: ldc2_w -7437551203315094636
      // 9e: lload 0
      // 9f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: bipush 0
      // a6: bipush 1
      // a7: dup
      // a8: pop2
      // a9: ireturn
      // try (8 -> 14): 15 java/lang/MatchException
      // try (22 -> 28): 29 java/lang/MatchException
      // try (27 -> 45): 46 java/lang/MatchException
      // try (33 -> 51): 52 java/lang/MatchException
      // try (50 -> 63): 63 java/lang/MatchException
   }

   public static void onInputTick(class_744 param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 00f: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: iload 1
      // 015: ldc2_w -4973923295190229637
      // 018: lload 2
      // 019: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: astore 0
      // 01f: astore 4
      // 021: aload 5
      // 023: ldc2_w -5016247570518621824
      // 026: lload 2
      // 027: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: ldc2_w -5005124751636307878
      // 02f: lload 2
      // 030: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: ldc2_w -4993705553011862521
      // 038: lload 2
      // 039: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_744; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 041: ifne 04f
      // 044: return
      // 045: ldc2_w -4990104465436915229
      // 048: lload 2
      // 049: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: new org/rusherhack/client/api/utils/objects/PlayerInput$Builder
      // 052: dup
      // 053: aload 5
      // 055: ldc2_w -5007042812043251091
      // 058: lload 2
      // 059: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_10185; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: invokespecial org/rusherhack/client/api/utils/objects/PlayerInput$Builder.<init> (Lnet/minecraft/class_10185;)V
      // 061: astore 7
      // 063: iload 1
      // 064: ifgt 185
      // 067: aload 7
      // 069: ldc2_w -5016247570518621824
      // 06c: lload 2
      // 06d: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ldc2_w -4991203429713924755
      // 075: lload 2
      // 076: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: ldc2_w -5003640002930045780
      // 07e: lload 2
      // 07f: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w -5020226125526467529
      // 087: lload 2
      // 088: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w -5005558635901509529
      // 090: lload 2
      // 091: invokedynamic Á (Ljava/lang/Object;ZJJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w -5016247570518621824
      // 099: lload 2
      // 09a: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w -4991203429713924755
      // 0a2: lload 2
      // 0a3: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w -4997422604100500286
      // 0ab: lload 2
      // 0ac: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w -5020226125526467529
      // 0b4: lload 2
      // 0b5: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ldc2_w -5016093548665373893
      // 0bd: lload 2
      // 0be: invokedynamic Á (Ljava/lang/Object;ZJJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w -5016247570518621824
      // 0c6: lload 2
      // 0c7: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w -4991203429713924755
      // 0cf: lload 2
      // 0d0: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w -4993364515314537752
      // 0d8: lload 2
      // 0d9: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ldc2_w -5020226125526467529
      // 0e1: lload 2
      // 0e2: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w -5025954207480327171
      // 0ea: lload 2
      // 0eb: invokedynamic Á (Ljava/lang/Object;ZJJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ldc2_w -5016247570518621824
      // 0f3: lload 2
      // 0f4: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ldc2_w -4991203429713924755
      // 0fc: lload 2
      // 0fd: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ldc2_w -5017124758861341149
      // 105: lload 2
      // 106: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w -5020226125526467529
      // 10e: lload 2
      // 10f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc2_w -4991851038140797091
      // 117: lload 2
      // 118: invokedynamic Á (Ljava/lang/Object;ZJJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w -5016247570518621824
      // 120: lload 2
      // 121: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ldc2_w -4991203429713924755
      // 129: lload 2
      // 12a: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: ldc2_w -4995474908159635101
      // 132: lload 2
      // 133: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w -5020226125526467529
      // 13b: lload 2
      // 13c: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ldc2_w -5002458790972307864
      // 144: lload 2
      // 145: invokedynamic Á (Ljava/lang/Object;ZJJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ldc2_w -5016247570518621824
      // 14d: lload 2
      // 14e: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: ldc2_w -4991203429713924755
      // 156: lload 2
      // 157: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: ldc2_w -5015930894773565852
      // 15f: lload 2
      // 160: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc2_w -5020226125526467529
      // 168: lload 2
      // 169: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: ldc2_w -5016667773643427418
      // 171: lload 2
      // 172: invokedynamic Á (Ljava/lang/Object;ZJJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: pop
      // 178: goto 185
      // 17b: ldc2_w -4990104465436915229
      // 17e: lload 2
      // 17f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 7
      // 187: dup
      // 188: ldc2_w -5022214970971771595
      // 18b: lload 2
      // 18c: invokedynamic Á (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: astore 6
      // 193: new org/rusherhack/client/api/events/client/input/EventInputTick
      // 196: dup
      // 197: aload 7
      // 199: invokespecial org/rusherhack/client/api/events/client/input/EventInputTick.<init> (Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;)V
      // 19c: astore 7
      // 19e: ldc2_w -5019623939564712503
      // 1a1: lload 2
      // 1a2: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: aload 7
      // 1a9: aload 0
      // 1aa: ldc2_w -5007136646318899787
      // 1ad: lload 2
      // 1ae: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: ldc2_w -5022214970971771595
      // 1b6: lload 2
      // 1b7: invokedynamic Á (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: astore 0
      // 1bd: aload 6
      // 1bf: aload 0
      // 1c0: ldc2_w -4998608632718505353
      // 1c3: lload 2
      // 1c4: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: aload 4
      // 1cb: ifnonnull 1ea
      // 1ce: ifeq 1df
      // 1d1: goto 1de
      // 1d4: ldc2_w -4990104465436915229
      // 1d7: lload 2
      // 1d8: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: return
      // 1df: aload 6
      // 1e1: ldc2_w -4972149713461838806
      // 1e4: lload 2
      // 1e5: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: aload 0
      // 1eb: ldc2_w -4972149713461838806
      // 1ee: lload 2
      // 1ef: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: aload 4
      // 1f6: ifnonnull 21e
      // 1f9: if_icmpeq 21c
      // 1fc: goto 209
      // 1ff: ldc2_w -4990104465436915229
      // 202: lload 2
      // 203: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: bipush 4
      // 20a: bipush 5
      // 20b: ixor
      // 20c: dup
      // 20d: dup
      // 20e: pop2
      // 20f: goto 220
      // 212: ldc2_w -4990104465436915229
      // 215: lload 2
      // 216: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: bipush 0
      // 21d: bipush 1
      // 21e: dup
      // 21f: pop2
      // 220: istore 7
      // 222: aload 6
      // 224: ldc2_w -5019088793854901093
      // 227: lload 2
      // 228: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: aload 0
      // 22e: ldc2_w -5019088793854901093
      // 231: lload 2
      // 232: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: aload 4
      // 239: ifnonnull 261
      // 23c: if_icmpeq 25f
      // 23f: goto 24c
      // 242: ldc2_w -4990104465436915229
      // 245: lload 2
      // 246: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: athrow
      // 24c: bipush 5
      // 24d: bipush 2
      // 24e: ishr
      // 24f: dup
      // 250: dup
      // 251: pop2
      // 252: goto 263
      // 255: ldc2_w -4990104465436915229
      // 258: lload 2
      // 259: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: athrow
      // 25f: bipush 0
      // 260: bipush 1
      // 261: dup
      // 262: pop2
      // 263: istore 8
      // 265: aload 6
      // 267: ldc2_w -5020974435931627535
      // 26a: lload 2
      // 26b: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: aload 0
      // 271: ldc2_w -5020974435931627535
      // 274: lload 2
      // 275: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: aload 4
      // 27c: ifnonnull 2a4
      // 27f: if_icmpeq 2a2
      // 282: goto 28f
      // 285: ldc2_w -4990104465436915229
      // 288: lload 2
      // 289: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: athrow
      // 28f: bipush 5
      // 290: bipush 2
      // 291: ishr
      // 292: dup
      // 293: dup
      // 294: pop2
      // 295: goto 2a6
      // 298: ldc2_w -4990104465436915229
      // 29b: lload 2
      // 29c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: athrow
      // 2a2: bipush 0
      // 2a3: bipush 1
      // 2a4: dup
      // 2a5: pop2
      // 2a6: istore 9
      // 2a8: aload 6
      // 2aa: ldc2_w -5018251297273302015
      // 2ad: lload 2
      // 2ae: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: aload 0
      // 2b4: ldc2_w -5018251297273302015
      // 2b7: lload 2
      // 2b8: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: aload 4
      // 2bf: ifnonnull 2e7
      // 2c2: if_icmpeq 2e5
      // 2c5: goto 2d2
      // 2c8: ldc2_w -4990104465436915229
      // 2cb: lload 2
      // 2cc: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: athrow
      // 2d2: bipush 3
      // 2d3: bipush 1
      // 2d4: ishr
      // 2d5: dup
      // 2d6: dup
      // 2d7: pop2
      // 2d8: goto 2e9
      // 2db: ldc2_w -4990104465436915229
      // 2de: lload 2
      // 2df: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: athrow
      // 2e5: bipush 0
      // 2e6: bipush 1
      // 2e7: dup
      // 2e8: pop2
      // 2e9: istore 10
      // 2eb: aload 6
      // 2ed: ldc2_w -4973829255796358683
      // 2f0: lload 2
      // 2f1: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: aload 0
      // 2f7: ldc2_w -4973829255796358683
      // 2fa: lload 2
      // 2fb: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: aload 4
      // 302: ifnonnull 32a
      // 305: if_icmpeq 328
      // 308: goto 315
      // 30b: ldc2_w -4990104465436915229
      // 30e: lload 2
      // 30f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: athrow
      // 315: bipush 4
      // 316: bipush 5
      // 317: ixor
      // 318: dup
      // 319: dup
      // 31a: pop2
      // 31b: goto 32c
      // 31e: ldc2_w -4990104465436915229
      // 321: lload 2
      // 322: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: athrow
      // 328: bipush 0
      // 329: bipush 1
      // 32a: dup
      // 32b: pop2
      // 32c: istore 11
      // 32e: aload 6
      // 330: ldc2_w -5024983131126508091
      // 333: lload 2
      // 334: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: aload 0
      // 33a: ldc2_w -5024983131126508091
      // 33d: lload 2
      // 33e: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: aload 4
      // 345: ifnonnull 36d
      // 348: if_icmpeq 36b
      // 34b: goto 358
      // 34e: ldc2_w -4990104465436915229
      // 351: lload 2
      // 352: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: athrow
      // 358: bipush 2
      // 359: bipush 3
      // 35a: ixor
      // 35b: dup
      // 35c: dup
      // 35d: pop2
      // 35e: goto 36f
      // 361: ldc2_w -4990104465436915229
      // 364: lload 2
      // 365: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: athrow
      // 36b: bipush 0
      // 36c: bipush 1
      // 36d: dup
      // 36e: pop2
      // 36f: istore 6
      // 371: iload 1
      // 372: aload 4
      // 374: ifnonnull 389
      // 377: ifgt 55f
      // 37a: goto 387
      // 37d: ldc2_w -4990104465436915229
      // 380: lload 2
      // 381: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: athrow
      // 387: iload 7
      // 389: aload 4
      // 38b: ifnonnull 3db
      // 38e: ifeq 3d9
      // 391: goto 39e
      // 394: ldc2_w -4990104465436915229
      // 397: lload 2
      // 398: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: athrow
      // 39e: ldc2_w -5016247570518621824
      // 3a1: lload 2
      // 3a2: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: ldc2_w -4991203429713924755
      // 3aa: lload 2
      // 3ab: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: ldc2_w -5003640002930045780
      // 3b3: lload 2
      // 3b4: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: aload 0
      // 3ba: ldc2_w -4972149713461838806
      // 3bd: lload 2
      // 3be: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: ldc2_w -5020444041161123857
      // 3c6: lload 2
      // 3c7: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: goto 3d9
      // 3cf: ldc2_w -4990104465436915229
      // 3d2: lload 2
      // 3d3: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d8: athrow
      // 3d9: iload 8
      // 3db: aload 4
      // 3dd: ifnonnull 42d
      // 3e0: ifeq 42b
      // 3e3: goto 3f0
      // 3e6: ldc2_w -4990104465436915229
      // 3e9: lload 2
      // 3ea: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: athrow
      // 3f0: ldc2_w -5016247570518621824
      // 3f3: lload 2
      // 3f4: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f9: ldc2_w -4991203429713924755
      // 3fc: lload 2
      // 3fd: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: ldc2_w -4997422604100500286
      // 405: lload 2
      // 406: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: aload 0
      // 40c: ldc2_w -5019088793854901093
      // 40f: lload 2
      // 410: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: ldc2_w -5020444041161123857
      // 418: lload 2
      // 419: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41e: goto 42b
      // 421: ldc2_w -4990104465436915229
      // 424: lload 2
      // 425: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42a: athrow
      // 42b: iload 9
      // 42d: aload 4
      // 42f: ifnonnull 47f
      // 432: ifeq 47d
      // 435: goto 442
      // 438: ldc2_w -4990104465436915229
      // 43b: lload 2
      // 43c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 441: athrow
      // 442: ldc2_w -5016247570518621824
      // 445: lload 2
      // 446: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: ldc2_w -4991203429713924755
      // 44e: lload 2
      // 44f: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 454: ldc2_w -4993364515314537752
      // 457: lload 2
      // 458: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45d: aload 0
      // 45e: ldc2_w -5020974435931627535
      // 461: lload 2
      // 462: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 467: ldc2_w -5020444041161123857
      // 46a: lload 2
      // 46b: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 470: goto 47d
      // 473: ldc2_w -4990104465436915229
      // 476: lload 2
      // 477: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47c: athrow
      // 47d: iload 10
      // 47f: aload 4
      // 481: ifnonnull 4d1
      // 484: ifeq 4cf
      // 487: goto 494
      // 48a: ldc2_w -4990104465436915229
      // 48d: lload 2
      // 48e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 493: athrow
      // 494: ldc2_w -5016247570518621824
      // 497: lload 2
      // 498: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49d: ldc2_w -4991203429713924755
      // 4a0: lload 2
      // 4a1: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: ldc2_w -5017124758861341149
      // 4a9: lload 2
      // 4aa: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: aload 0
      // 4b0: ldc2_w -5018251297273302015
      // 4b3: lload 2
      // 4b4: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b9: ldc2_w -5020444041161123857
      // 4bc: lload 2
      // 4bd: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c2: goto 4cf
      // 4c5: ldc2_w -4990104465436915229
      // 4c8: lload 2
      // 4c9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ce: athrow
      // 4cf: iload 11
      // 4d1: aload 4
      // 4d3: ifnonnull 523
      // 4d6: ifeq 521
      // 4d9: goto 4e6
      // 4dc: ldc2_w -4990104465436915229
      // 4df: lload 2
      // 4e0: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e5: athrow
      // 4e6: ldc2_w -5016247570518621824
      // 4e9: lload 2
      // 4ea: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ef: ldc2_w -4991203429713924755
      // 4f2: lload 2
      // 4f3: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f8: ldc2_w -4995474908159635101
      // 4fb: lload 2
      // 4fc: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 501: aload 0
      // 502: ldc2_w -4973829255796358683
      // 505: lload 2
      // 506: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50b: ldc2_w -5020444041161123857
      // 50e: lload 2
      // 50f: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 514: goto 521
      // 517: ldc2_w -4990104465436915229
      // 51a: lload 2
      // 51b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: athrow
      // 521: iload 6
      // 523: ifeq 5d8
      // 526: ldc2_w -5016247570518621824
      // 529: lload 2
      // 52a: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52f: ldc2_w -4991203429713924755
      // 532: lload 2
      // 533: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 538: ldc2_w -5015930894773565852
      // 53b: lload 2
      // 53c: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 541: aload 0
      // 542: ldc2_w -5024983131126508091
      // 545: lload 2
      // 546: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54b: ldc2_w -5020444041161123857
      // 54e: lload 2
      // 54f: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 554: return
      // 555: ldc2_w -4990104465436915229
      // 558: lload 2
      // 559: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55e: athrow
      // 55f: aload 5
      // 561: dup
      // 562: new net/minecraft/class_10185
      // 565: dup
      // 566: aload 0
      // 567: ldc2_w -4972149713461838806
      // 56a: lload 2
      // 56b: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 570: aload 0
      // 571: ldc2_w -5019088793854901093
      // 574: lload 2
      // 575: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57a: aload 0
      // 57b: ldc2_w -5020974435931627535
      // 57e: lload 2
      // 57f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 584: aload 0
      // 585: ldc2_w -5018251297273302015
      // 588: lload 2
      // 589: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58e: aload 0
      // 58f: ldc2_w -4973829255796358683
      // 592: lload 2
      // 593: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 598: aload 0
      // 599: ldc2_w -5024983131126508091
      // 59c: lload 2
      // 59d: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: aload 5
      // 5a4: ldc2_w -5007042812043251091
      // 5a7: lload 2
      // 5a8: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_10185; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ad: ldc2_w -5016597171479200557
      // 5b0: lload 2
      // 5b1: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b6: invokespecial net/minecraft/class_10185.<init> (ZZZZZZZ)V
      // 5b9: ldc2_w -5007042812043251091
      // 5bc: lload 2
      // 5bd: invokedynamic Ç (Ljava/lang/Object;Lnet/minecraft/class_10185;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c2: checkcast org/rusherhack/client/api/accessors/client/IMixinClientInput
      // 5c5: aload 0
      // 5c6: ldc2_w -5007492055617462531
      // 5c9: lload 2
      // 5ca: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_241; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cf: ldc2_w -4998267690112467216
      // 5d2: lload 2
      // 5d3: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d8: return
      // try (15 -> 28): 28 java/lang/MatchException
      // try (40 -> 134): 135 java/lang/MatchException
      // try (162 -> 170): 171 java/lang/MatchException
      // try (180 -> 187): 188 java/lang/MatchException
      // try (186 -> 199): 199 java/lang/MatchException
      // try (208 -> 219): 220 java/lang/MatchException
      // try (218 -> 231): 231 java/lang/MatchException
      // try (240 -> 251): 252 java/lang/MatchException
      // try (250 -> 263): 263 java/lang/MatchException
      // try (272 -> 283): 284 java/lang/MatchException
      // try (282 -> 295): 295 java/lang/MatchException
      // try (304 -> 315): 316 java/lang/MatchException
      // try (314 -> 327): 327 java/lang/MatchException
      // try (336 -> 347): 348 java/lang/MatchException
      // try (346 -> 359): 359 java/lang/MatchException
      // try (368 -> 372): 373 java/lang/MatchException
      // try (378 -> 381): 382 java/lang/MatchException
      // try (380 -> 402): 403 java/lang/MatchException
      // try (408 -> 411): 412 java/lang/MatchException
      // try (410 -> 432): 433 java/lang/MatchException
      // try (438 -> 441): 442 java/lang/MatchException
      // try (440 -> 462): 463 java/lang/MatchException
      // try (468 -> 471): 472 java/lang/MatchException
      // try (470 -> 492): 493 java/lang/MatchException
      // try (498 -> 501): 502 java/lang/MatchException
      // try (500 -> 522): 523 java/lang/MatchException
      // try (528 -> 546): 546 java/lang/MatchException
   }

   public static boolean stopFireworkBoost() {
      long var0 = a ^ 31322243163305L;
      Μ var2 = new Μ();
      c<"Á">(c<"Y">(8481097393604067885L, var0), var2, 8481670330272528546L, var0);
      return c<"Á">(var2, 8457875568433813265L, var0);
   }

   public static boolean shouldUseCustomSky() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 73145151062121
      // 006: lxor
      // 007: lstore 0
      // 008: ldc2_w 1252481433963580616
      // 00b: lload 0
      // 00c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 2
      // 012: ldc2_w 1253487914299449479
      // 015: lload 0
      // 016: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: aload 2
      // 01c: ifnonnull 038
      // 01f: ifnull 09d
      // 022: goto 02f
      // 025: ldc2_w 1268773941903188679
      // 028: lload 0
      // 029: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: ldc2_w 1253487914299449479
      // 032: lload 0
      // 033: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ldc2_w 1269524113464603593
      // 03b: lload 0
      // 03c: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: aload 2
      // 042: ifnonnull 0ae
      // 045: ifeq 09d
      // 048: goto 055
      // 04b: ldc2_w 1268773941903188679
      // 04e: lload 0
      // 04f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: ldc2_w 1253487914299449479
      // 058: lload 0
      // 059: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ldc2_w 1275810545278731288
      // 061: lload 0
      // 062: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w 1269439947954040430
      // 06a: lload 0
      // 06b: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: checkcast java/lang/Boolean
      // 073: ldc2_w 1264064961326043876
      // 076: lload 0
      // 077: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: aload 2
      // 07d: ifnonnull 0ae
      // 080: goto 08d
      // 083: ldc2_w 1268773941903188679
      // 086: lload 0
      // 087: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: ifne 0af
      // 090: goto 09d
      // 093: ldc2_w 1268773941903188679
      // 096: lload 0
      // 097: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: bipush 0
      // 09e: bipush 1
      // 09f: dup
      // 0a0: pop2
      // 0a1: goto 0ae
      // 0a4: ldc2_w 1268773941903188679
      // 0a7: lload 0
      // 0a8: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: ireturn
      // 0af: ldc2_w 1278739256368557020
      // 0b2: lload 0
      // 0b3: invokedynamic s (JJ)Lorg/rusherhack/client/api/utils/objects/Dimension; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: dup
      // 0b9: astore 3
      // 0ba: ifnonnull 0ce
      // 0bd: bipush 3
      // 0be: bipush 4
      // 0bf: iand
      // 0c0: bipush 1
      // 0c1: dup
      // 0c2: pop2
      // 0c3: ireturn
      // 0c4: ldc2_w 1268773941903188679
      // 0c7: lload 0
      // 0c8: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: ldc2_w 1257575753465369625
      // 0d1: lload 0
      // 0d2: invokedynamic Y (JJ)[I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: aload 3
      // 0d8: ldc2_w 1286277740986001409
      // 0db: lload 0
      // 0dc: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: iaload
      // 0e2: aload 2
      // 0e3: ifnonnull 1a6
      // 0e6: tableswitch 36 1 3 56 110 153
      // 100: ldc2_w 1268773941903188679
      // 103: lload 0
      // 104: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: new java/lang/MatchException
      // 10d: dup
      // 10e: aconst_null
      // 10f: dup
      // 110: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 113: athrow
      // 114: ldc2_w 1268773941903188679
      // 117: lload 0
      // 118: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: ldc2_w 1253487914299449479
      // 121: lload 0
      // 122: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: bipush 0
      // 128: ifne 17c
      // 12b: ldc2_w 1255038657166351127
      // 12e: lload 0
      // 12f: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc2_w 1269439947954040430
      // 137: lload 0
      // 138: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: checkcast java/lang/Boolean
      // 140: ldc2_w 1264064961326043876
      // 143: lload 0
      // 144: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ireturn
      // 14a: ldc2_w 1268773941903188679
      // 14d: lload 0
      // 14e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: ldc2_w 1253487914299449479
      // 157: lload 0
      // 158: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w 1264845775072068904
      // 160: lload 0
      // 161: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ldc2_w 1269439947954040430
      // 169: lload 0
      // 16a: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: checkcast java/lang/Boolean
      // 172: ldc2_w 1264064961326043876
      // 175: lload 0
      // 176: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ireturn
      // 17c: goto 127
      // 17f: ldc2_w 1253487914299449479
      // 182: lload 0
      // 183: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ldc2_w 1276429204924677395
      // 18b: lload 0
      // 18c: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ldc2_w 1269439947954040430
      // 194: lload 0
      // 195: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: checkcast java/lang/Boolean
      // 19d: ldc2_w 1264064961326043876
      // 1a0: lload 0
      // 1a1: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ireturn
      // try (8 -> 14): 15 java/lang/MatchException
      // try (22 -> 28): 29 java/lang/MatchException
      // try (27 -> 48): 49 java/lang/MatchException
      // try (33 -> 54): 55 java/lang/MatchException
      // try (53 -> 63): 64 java/lang/MatchException
      // try (74 -> 82): 82 java/lang/MatchException
      // try (86 -> 97): 97 java/lang/MatchException
      // try (96 -> 107): 107 java/lang/MatchException
      // try (114 -> 127): 127 java/lang/MatchException
   }

   public static void shouldShowEntityNametag(class_1297 var0, CallbackInfoReturnable<Boolean> var1) {
      long var2 = a ^ 96072988674283L;
      class_1297 var4 = var0;
      Check var6 = new Check(var4, c<"Á">(var1, -2805641459893275843L, var2));

      try {
         c<"Á">(c<"Y">(-2742513805489426833L, var2), var6, -2740799749364083488L, var2);
         if (c<"Á">(var6, -2738521423907657312L, var2) != c<"Á">(var1, -2805641459893275843L, var2)) {
            c<"Á">(var1, c<"s">(c<"Á">(var6, -2738521423907657312L, var2), -2804516962877942020L, var2), -2808494964782531203L, var2);
         }
      } catch (MatchException var5) {
         throw c<"s">(var5, -2803065483169191355L, var2);
      }
   }

   public static <Value> void getEnvironmentAttribute(class_12197<Value> param0, CallbackInfoReturnable<Value> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 2343186028062
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5122551683277232831
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 5121164771884414704
      // 1a: lload 2
      // 1b: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifnonnull 2e
      // 23: return
      // 24: ldc2_w 5182754260866249904
      // 27: lload 2
      // 28: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 1
      // 2f: ldc2_w 5119871745967290416
      // 32: lload 2
      // 33: invokedynamic Y (JJ)Lnet/minecraft/class_12197; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: aload 4
      // 3a: ifnonnull 6c
      // 3d: if_acmpne 62
      // 40: goto 4d
      // 43: ldc2_w 5182754260866249904
      // 46: lload 2
      // 47: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: ldc2_w 5174801907630956318
      // 51: lload 2
      // 52: invokedynamic s (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: return
      // 58: ldc2_w 5182754260866249904
      // 5b: lload 2
      // 5c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 1
      // 63: ldc2_w 5175253739818557428
      // 66: lload 2
      // 67: invokedynamic Y (JJ)Lnet/minecraft/class_12197; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: aload 4
      // 6e: ifnonnull a0
      // 71: if_acmpne 96
      // 74: goto 81
      // 77: ldc2_w 5182754260866249904
      // 7a: lload 2
      // 7b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 0
      // 82: ldc2_w 5182545575602501016
      // 85: lload 2
      // 86: invokedynamic s (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: return
      // 8c: ldc2_w 5182754260866249904
      // 8f: lload 2
      // 90: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: aload 1
      // 97: ldc2_w 5182186646110024831
      // 9a: lload 2
      // 9b: invokedynamic Y (JJ)Lnet/minecraft/class_12197; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: if_acmpne ba
      // a3: aload 0
      // a4: ldc2_w 5173428695926436604
      // a7: lload 2
      // a8: invokedynamic s (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: goto ba
      // b0: ldc2_w 5182754260866249904
      // b3: lload 2
      // b4: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: return
      // try (12 -> 17): 17 java/lang/MatchException
      // try (21 -> 28): 29 java/lang/MatchException
      // try (27 -> 38): 38 java/lang/MatchException
      // try (46 -> 49): 50 java/lang/MatchException
      // try (48 -> 59): 59 java/lang/MatchException
      // try (67 -> 72): 73 java/lang/MatchException
   }

   public static void onConnectToServer(class_639 var0, class_642 var1) {
      long var2 = a ^ 129642838180908L;
      class_642 var4 = var1;
      class_639 var5 = var0;
      c<"Á">(c<"Y">(6140518115164758696L, var2), new Ϣ(var5, var4), 6138858940145932327L, var2);
   }

   public static double getBlockReach(double param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 24927200506226
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6952116467214761427
      // 0b: lload 2
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: ldc2_w 6972585283455349653
      // 16: lload 2
      // 17: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʤ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: ldc2_w 6954988674870723282
      // 1f: lload 2
      // 20: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 4
      // 27: ifnonnull 78
      // 2a: ifeq e3
      // 2d: goto 3a
      // 30: ldc2_w 6953772230320329692
      // 33: lload 2
      // 34: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: ldc2_w 6960512944289969890
      // 3d: lload 2
      // 3e: invokedynamic Y (JJ)[I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ldc2_w 6972585283455349653
      // 46: lload 2
      // 47: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʤ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ldc2_w 6961377177850493638
      // 4f: lload 2
      // 50: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 6955423445025611637
      // 58: lload 2
      // 59: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: checkcast org/rusherhack/client/impl/ƃ
      // 61: ldc2_w 6945189828754921532
      // 64: lload 2
      // 65: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: iaload
      // 6b: goto 78
      // 6e: ldc2_w 6953772230320329692
      // 71: lload 2
      // 72: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: lookupswitch 28 2 1 48 2 103
      // 94: new java/lang/MatchException
      // 97: dup
      // 98: aconst_null
      // 99: dup
      // 9a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 9d: athrow
      // 9e: ldc2_w 6953772230320329692
      // a1: lload 2
      // a2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: ldc2_w 6972585283455349653
      // ab: lload 2
      // ac: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʤ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: bipush 0
      // b2: ifne b1
      // b5: ldc2_w 6972057989054184113
      // b8: lload 2
      // b9: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: ldc2_w 6955423445025611637
      // c1: lload 2
      // c2: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: checkcast java/lang/Float
      // ca: ldc2_w 6970234425584549479
      // cd: lload 2
      // ce: invokedynamic Á (Ljava/lang/Object;JJ)F bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: f2d
      // d4: dreturn
      // d5: ldc2_w 6953772230320329692
      // d8: lload 2
      // d9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: athrow
      // df: ldc2_w 128.0
      // e2: dreturn
      // e3: dload 0
      // e4: dreturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 39): 40 java/lang/MatchException
      // try (44 -> 51): 51 java/lang/MatchException
      // try (58 -> 72): 72 java/lang/MatchException
   }

   public static boolean shouldCancelElytraSpin() {
      long var0 = a ^ 4445137330290L;
      return c<"Y">(-1041910591150424327L, var0);
   }

   public static void onRenderEffect(CallbackInfo var0, int var1) {
      long var2 = a ^ 101549163302502L;
      CallbackInfo var5 = var0;
      String[] var10000 = c<"s">(6876622692894278343L, var2);
      ɗ var8 = null;
      String[] var4 = var10000;
      switch (var1) {
         case 0:
            var8 = new ɗ();
      }

      label33: {
         try {
            var9 = var8;
            if (var4 != null) {
               break label33;
            }

            if (var8 == null) {
               return;
            }
         } catch (MatchException var7) {
            throw c<"s">(var7, 6887281394647051464L, var2);
         }

         c<"Á">(c<"Y">(6880841631975614690L, var2), var8, 6880288694557610605L, var2);
         var9 = var8;
      }

      try {
         if (c<"Á">(var9, 6894774787178036702L, var2)) {
            c<"Á">(var5, 6876057029532422121L, var2);
         }
      } catch (MatchException var6) {
         throw c<"s">(var6, 6887281394647051464L, var2);
      }
   }

   public static void onRenderOverlay(CallbackInfo var0, int var1) {
      long var2 = a ^ 62693242790737L;
      int var5 = var1;
      CallbackInfo var8 = var0;
      Ճ var6 = c<"s">(var5, 8264480724995839680L, var2);
      Ў var7 = new Ў(var6);

      try {
         c<"Á">(c<"Y">(8235619569010017749L, var2), var7, 8236194498875965274L, var2);
         if (c<"Á">(var7, 8257434015022829801L, var2)) {
            c<"Á">(var8, 8240404453310767838L, var2);
         }
      } catch (MatchException var4) {
         throw c<"s">(var4, 8260706378119709183L, var2);
      }
   }

   public static void onKeyPress(long var0, int var2, int var3, int var4, int var5, CallbackInfo var6, int var7) {
      long var8 = a ^ 54691159463446L;
      int var11 = var7;
      var7 = var2;
      Stage var1 = c<"s">(var11, -4061576819036905440L, var8);
      EventKeyboard var13 = new EventKeyboard(var7, var3, var4, var5);

      try {
         c<"Á">(c<"Y">(-4103407201743294318L, var8), var13, var1, -4046376768382222098L, var8);
         if (c<"Á">(var13, -4044438325124176466L, var8)) {
            c<"Á">(var6, -4099185463922518119L, var8);
         }
      } catch (MatchException var10) {
         throw c<"s">(var10, -4042855781744790344L, var8);
      }
   }

   public static void onViewTransform(CallbackInfo var0, int var1) {
      long var2 = a ^ 35885236372152L;
      CallbackInfo var4 = var0;
      Object var6 = null;
      Object var10000;
      switch (var1) {
         case 1:
            var10000 = var6 = new ѳ();
            break;
         case 2:
            var6 = new ŭ();
         default:
            var10000 = var6;
      }

      if (var10000 != null) {
         try {
            c<"Á">(c<"Y">(6026895999873197116L, var2), var6, 6027451162070097587L, var2);
            if (c<"Á">(var6, 6012681378265231616L, var2)) {
               c<"Á">(var4, 6031117695847596855L, var2);
            }
         } catch (MatchException var5) {
            throw c<"s">(var5, 6001878871540113430L, var2);
         }
      }
   }

   public static void onAttack(class_1657 param0, class_1297 param1, CallbackInfo param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // try (28 -> 46): 47 java/lang/MatchException
      // try (45 -> 56): 56 java/lang/MatchException
      // try (61 -> 68): 69 java/lang/MatchException
      // try (67 -> 78): 79 java/lang/MatchException
      // try (83 -> 106): 107 java/lang/MatchException
      // try (84 -> 124): 125 java/lang/MatchException
      // try (111 -> 138): 139 java/lang/MatchException
   }

   public static boolean onRenderChatInput(class_332 var0, int var1, class_342 var2) {
      long var3 = a ^ 90832611837730L;
      class_342 var5 = var2;
      class_332 var8 = var0;
      Stage var7 = c<"s">(var1, 1627490822056964372L, var3);
      π var6 = new π(var8, var5);
      c<"Á">(c<"Y">(1601495608432943526L, var3), var6, var7, 1651698349526389210L, var3);
      return c<"Á">(var6, 1651457552062264474L, var3);
   }

   public static void getLiquidBlockShape(class_2680 param0, class_1922 param1, class_2338 param2, class_3726 param3, CallbackInfoReturnable<class_265> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 28014011916095
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -8198822060207746146
      // 0c: lload 5
      // 0e: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: aload 4
      // 18: astore 0
      // 19: astore 4
      // 1b: ldc2_w -8145010897426091973
      // 1e: lload 5
      // 20: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ž; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 7
      // 27: ifnonnull 45
      // 2a: ifnull 65
      // 2d: goto 3b
      // 30: ldc2_w -8156638150451724911
      // 33: lload 5
      // 35: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: ldc2_w -8145010897426091973
      // 3e: lload 5
      // 40: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ž; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ldc2_w -8158241551091487585
      // 48: lload 5
      // 4a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: aload 7
      // 51: ifnonnull 8e
      // 54: ifne 66
      // 57: goto 65
      // 5a: ldc2_w -8156638150451724911
      // 5d: lload 5
      // 5f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: return
      // 66: ldc2_w -8209798420899793422
      // 69: lload 5
      // 6b: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: ldc2_w -8144650857362369496
      // 73: lload 5
      // 75: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ldc2_w -8155534002758601626
      // 7d: lload 5
      // 7f: invokedynamic Y (JJ)Lnet/minecraft/class_6862; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ldc2_w -8149717112514359987
      // 87: lload 5
      // 89: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: aload 7
      // 90: ifnonnull da
      // 93: ifne dd
      // 96: goto a4
      // 99: ldc2_w -8156638150451724911
      // 9c: lload 5
      // 9e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: ldc2_w -8209798420899793422
      // a7: lload 5
      // a9: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: ldc2_w -8144650857362369496
      // b1: lload 5
      // b3: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: ldc2_w -8198874457849029727
      // bb: lload 5
      // bd: invokedynamic Y (JJ)Lnet/minecraft/class_6862; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: ldc2_w -8149717112514359987
      // c5: lload 5
      // c7: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: goto da
      // cf: ldc2_w -8156638150451724911
      // d2: lload 5
      // d4: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: athrow
      // da: ifeq de
      // dd: return
      // de: aload 0
      // df: ldc2_w -8149395207661815033
      // e2: lload 5
      // e4: invokedynamic s (JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: ldc2_w -8155325478542005591
      // ec: lload 5
      // ee: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f3: return
      // try (12 -> 18): 19 java/lang/MatchException
      // try (26 -> 32): 33 java/lang/MatchException
      // try (50 -> 53): 54 java/lang/MatchException
      // try (52 -> 70): 71 java/lang/MatchException
   }

   public static void onEntityRemove(class_1297 var0, class_5529 var1, CallbackInfo var2, int var3) {
      long var4 = a ^ 120193887989014L;
      class_5529 var7 = var1;
      class_1297 var9 = var0;
      Remove var8 = new Remove(var9, var7);

      try {
         c<"Á">(c<"Y">(8938968000318475154L, var4), var8, c<"s">(var3, 8980808278158514976L, var4), 8996007504591846382L, var4);
         if (c<"Á">(var8, 8997937143206764206L, var4)) {
            c<"Á">(var2, 8943190519285722265L, var4);
         }
      } catch (MatchException var6) {
         throw c<"s">(var6, 8999521344444501944L, var4);
      }
   }

   public static void onGameStop(CallbackInfo param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 0f: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: new org/rusherhack/client/api/events/client/EventQuit
      // 17: dup
      // 18: ldc2_w 6335137671675735137
      // 1b: lload 1
      // 1c: invokedynamic Y (JJ)Lorg/rusherhack/client/api/events/client/EventQuit$Reason; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: invokespecial org/rusherhack/client/api/events/client/EventQuit.<init> (Lorg/rusherhack/client/api/events/client/EventQuit$Reason;)V
      // 24: astore 0
      // 25: astore 3
      // 26: ldc2_w 6278172471959232703
      // 29: lload 1
      // 2a: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: aload 0
      // 30: ldc2_w 6339564213621107975
      // 33: lload 1
      // 34: invokedynamic Y (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: ldc2_w 6338017925603315907
      // 3c: lload 1
      // 3d: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: aload 3
      // 43: ifnonnull 97
      // 46: aload 0
      // 47: ldc2_w 6337141610554652035
      // 4a: lload 1
      // 4b: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ifeq a2
      // 53: goto 60
      // 56: ldc2_w 6325776730208085141
      // 59: lload 1
      // 5a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: ldc2_w 6274797890693278966
      // 63: lload 1
      // 64: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w 6281449801619285064
      // 6c: lload 1
      // 6d: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w 6324362466313336576
      // 75: lload 1
      // 76: invokedynamic Á (Ljava/lang/Object;JJ)J bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: bipush 5
      // 7c: bipush 3
      // 7d: ishr
      // 7e: bipush 1
      // 7f: dup
      // 80: pop2
      // 81: ldc2_w 6338736180210116839
      // 84: lload 1
      // 85: invokedynamic s (JZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: goto 97
      // 8d: ldc2_w 6325776730208085141
      // 90: lload 1
      // 91: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: aload 4
      // 99: ldc2_w 6282957936587147188
      // 9c: lload 1
      // 9d: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: return
      // try (17 -> 34): 35 java/lang/MatchException
      // try (29 -> 57): 58 java/lang/MatchException
   }

   public static void getWeatherLevel(CallbackInfoReturnable<Float> var0, int var1) {
      long var2 = a ^ 126074370005708L;
      int var6 = var1;
      CallbackInfoReturnable var9 = var0;

      ɇ var10;
      label27: {
         try {
            if (var6 == 0) {
               var10 = c<"Y">(827935463512860697L, var2);
               break label27;
            }
         } catch (MatchException var5) {
            throw c<"s">(var5, 810268610539583586L, var2);
         }

         var10 = c<"Y">(846735293545566059L, var2);
      }

      ɇ var7 = var10;
      Ɔ var8 = new Ɔ(var7);

      try {
         c<"Á">(c<"Y">(853300120184454216L, var2), var8, 851634356957628103L, var2);
         if (c<"Á">(var8, 794049506614487412L, var2)) {
            c<"Á">(var9, c<"s">(0.0F, 807482195629081538L, var2), 801954630836629338L, var2);
         }
      } catch (MatchException var4) {
         throw c<"s">(var4, 810268610539583586L, var2);
      }
   }

   public static void onBlockChange(class_2338 param0, class_2680 param1, int param2, CallbackInfoReturnable<Boolean> param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 12: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: ifeq 63
      // 1a: ldc2_w 5295640013727380127
      // 1d: lload 5
      // 1f: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: ldc2_w 5304967409683447181
      // 27: lload 5
      // 29: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ifnull 63
      // 31: goto 3f
      // 34: ldc2_w 5305459769191447292
      // 37: lload 5
      // 39: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 1
      // 40: ifnull 63
      // 43: goto 51
      // 46: ldc2_w 5305459769191447292
      // 49: lload 5
      // 4b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: ifnonnull 6f
      // 55: goto 63
      // 58: ldc2_w 5305459769191447292
      // 5b: lload 5
      // 5d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: return
      // 64: ldc2_w 5305459769191447292
      // 67: lload 5
      // 69: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: new org/rusherhack/client/impl/events/game/մ
      // 72: dup
      // 73: aload 1
      // 74: aload 0
      // 75: iload 2
      // 76: invokespecial org/rusherhack/client/impl/events/game/մ.<init> (Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;I)V
      // 79: astore 0
      // 7a: ldc2_w 5281006570068524758
      // 7d: lload 5
      // 7f: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: aload 0
      // 85: iload 4
      // 87: ldc2_w 5325017260239597156
      // 8a: lload 5
      // 8c: invokedynamic s (IJJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: ldc2_w 5304187434224897706
      // 94: lload 5
      // 96: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: aload 0
      // 9c: ldc2_w 5303946645367483370
      // 9f: lload 5
      // a1: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ifeq d2
      // a9: aload 3
      // aa: bipush 2
      // ab: bipush 5
      // ac: iand
      // ad: bipush 1
      // ae: dup
      // af: pop2
      // b0: ldc2_w 5308934624755893829
      // b3: lload 5
      // b5: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: ldc2_w 5314104563923119556
      // bd: lload 5
      // bf: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: goto d2
      // c7: ldc2_w 5305459769191447292
      // ca: lload 5
      // cc: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: athrow
      // d2: return
      // try (8 -> 19): 20 java/lang/MatchException
      // try (12 -> 26): 27 java/lang/MatchException
      // try (24 -> 33): 34 java/lang/MatchException
      // try (31 -> 39): 39 java/lang/MatchException
      // try (50 -> 79): 80 java/lang/MatchException
   }

   public static void setEntityRenderStateEntity(class_10017 param0, class_1297 param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 113247055652185
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 3769954081696836088
      // 0b: lload 3
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: astore 6
      // 16: aload 6
      // 18: aload 5
      // 1a: ifnonnull 3f
      // 1d: instanceof org/rusherhack/mixin/duck/ExtEntityRenderState
      // 20: ifeq 83
      // 23: goto 30
      // 26: ldc2_w 3795324286618585079
      // 29: lload 3
      // 2a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 6
      // 32: goto 3f
      // 35: ldc2_w 3795324286618585079
      // 38: lload 3
      // 39: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: checkcast org/rusherhack/mixin/duck/ExtEntityRenderState
      // 42: astore 0
      // 43: aload 1
      // 44: ifnull 83
      // 47: bipush 3
      // 48: bipush 5
      // 49: iand
      // 4a: aload 0
      // 4b: dup_x1
      // 4c: fload 2
      // 4d: aload 0
      // 4e: aload 1
      // 4f: ldc2_w 3798709569582284905
      // 52: lload 3
      // 53: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: ldc2_w 3790814682556548556
      // 5b: lload 3
      // 5c: invokedynamic Á (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 3796030183348762309
      // 64: lload 3
      // 65: invokedynamic Á (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: bipush 1
      // 6b: dup
      // 6c: pop2
      // 6d: ldc2_w 3773584599108842462
      // 70: lload 3
      // 71: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: goto 83
      // 79: ldc2_w 3795324286618585079
      // 7c: lload 3
      // 7d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: return
      // try (10 -> 15): 16 java/lang/MatchException
      // try (13 -> 21): 22 java/lang/MatchException
      // try (28 -> 53): 54 java/lang/MatchException
   }

   public static void onSocialManagerRemovePlayer(UUID var0, String var1) {
      long var2 = a ^ 26252798263416L;
      String var5 = var1;
      UUID var7 = var0;

      EventPlayerConnection var8;
      EventPlayerConnection var10001;
      Action var10002;
      UUID var10003;
      String var10004;
      label17: {
         try {
            var8 = new EventPlayerConnection;
            var10001 = var8;
            var10002 = c<"Y">(1276805568139556502L, var2);
            var10003 = var7;
            if (var5 != null) {
               var10004 = var5;
               break label17;
            }
         } catch (MatchException var4) {
            throw c<"s">(var4, 1264036275248259798L, var2);
         }

         var10004 = c<"Á">(var7, 1268984613489501600L, var2);
      }

      var10001./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004, null);
      EventPlayerConnection var6 = var8;
      c<"Á">(c<"Y">(1253094408637212412L, var2), var6, 1253682566717201523L, var2);
   }

   public static int getTabListBackgroundColor(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 16824427832556
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8495188512165832781
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 8499161116271422926
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ѱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 8438352341965330252
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull a7
      // 28: ifeq a6
      // 2b: goto 38
      // 2e: ldc2_w 8439423436804916802
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 8499161116271422926
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ѱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 8446046040497603725
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 8437697463896885995
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w 8435120785352242785
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: aload 3
      // 60: ifnonnull a7
      // 63: goto 70
      // 66: ldc2_w 8439423436804916802
      // 69: lload 1
      // 6a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: ifeq a6
      // 73: goto 80
      // 76: ldc2_w 8439423436804916802
      // 79: lload 1
      // 7a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: ldc2_w 8499161116271422926
      // 83: lload 1
      // 84: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ѱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w 8444418524243387310
      // 8c: lload 1
      // 8d: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ldc2_w 8444874872272327644
      // 95: lload 1
      // 96: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: ireturn
      // 9c: ldc2_w 8439423436804916802
      // 9f: lload 1
      // a0: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: iload 0
      // a7: ireturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 37): 38 java/lang/MatchException
      // try (22 -> 43): 44 java/lang/MatchException
      // try (42 -> 58): 58 java/lang/MatchException
   }

   public static void onUpdateHitResult(float param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 0e: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: ifeq 38
      // 16: ldc2_w 3130432347076350099
      // 19: lload 1
      // 1a: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: ldc2_w 3141554608850170185
      // 22: lload 1
      // 23: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifnonnull 43
      // 2b: goto 38
      // 2e: ldc2_w 3147071273783810288
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: return
      // 39: ldc2_w 3147071273783810288
      // 3c: lload 1
      // 3d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: new org/rusherhack/client/impl/events/game/Ɯ
      // 46: dup
      // 47: fload 3
      // 48: invokespecial org/rusherhack/client/impl/events/game/Ɯ.<init> (F)V
      // 4b: astore 0
      // 4c: ldc2_w 3118043815030578394
      // 4f: lload 1
      // 50: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 0
      // 56: ldc2_w 3117510512340788821
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: return
      // try (6 -> 17): 18 java/lang/MatchException
      // try (10 -> 23): 23 java/lang/MatchException
   }

   public static void onMouseMove(long var0, double var2, double var4, CallbackInfo var6) {
      long var7 = a ^ 12920227959666L;
      Move var1 = new Move(var2, var4);

      try {
         c<"Á">(c<"Y">(173949997840561654L, var7), var1, 175611277390466937L, var7);
         if (c<"Á">(var1, 196890339410682058L, var7)) {
            c<"Á">(var6, 178172509287142141L, var7);
         }
      } catch (MatchException var9) {
         throw c<"s">(var9, 180388539933880796L, var7);
      }
   }

   public static int getTabListHeight(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 3128690687803
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3329274361380860826
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 3324812749294269977
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ѱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 3372071502539754651
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull 6b
      // 28: ifeq 6a
      // 2b: goto 38
      // 2e: ldc2_w 3371462687428533653
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 3324812749294269977
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ѱ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 3324550482912298467
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 3373113340568899900
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Integer
      // 56: ldc2_w 3329771404713438338
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ireturn
      // 60: ldc2_w 3371462687428533653
      // 63: lload 1
      // 64: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: iload 0
      // 6b: ireturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 36): 36 java/lang/MatchException
   }

   public static void playerHasForwardImpulse(CallbackInfoReturnable<Boolean> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 8305127595955
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1061706233401758482
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 1033448563508411748
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʬ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 1027951561244453907
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull 6c
      // 28: ifeq c8
      // 2b: goto 38
      // 2e: ldc2_w 1027333252110122269
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 1033448563508411748
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʬ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 1041759946156425052
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 1028986632552624564
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w 1031492992231951678
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 6c
      // 62: ldc2_w 1027333252110122269
      // 65: lload 1
      // 66: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 3
      // 6d: ifnonnull 9f
      // 70: ifeq c8
      // 73: goto 80
      // 76: ldc2_w 1027333252110122269
      // 79: lload 1
      // 7a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: ldc2_w 1033448563508411748
      // 83: lload 1
      // 84: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ʬ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w 1009486085540017298
      // 8c: lload 1
      // 8d: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: goto 9f
      // 95: ldc2_w 1027333252110122269
      // 98: lload 1
      // 99: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: ifeq c8
      // a2: aload 0
      // a3: bipush 3
      // a4: bipush 1
      // a5: ishr
      // a6: dup
      // a7: dup
      // a8: pop2
      // a9: ldc2_w 1030209699408544164
      // ac: lload 1
      // ad: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: ldc2_w 1035379694374693413
      // b5: lload 1
      // b6: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: goto c8
      // be: ldc2_w 1027333252110122269
      // c1: lload 1
      // c2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 35): 36 java/lang/MatchException
      // try (40 -> 43): 44 java/lang/MatchException
      // try (42 -> 54): 55 java/lang/MatchException
      // try (59 -> 73): 74 java/lang/MatchException
   }

   public static boolean isPlayerDestroyingBlock(class_636 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 44179638479871
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8860796611613992798
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 8803581052416308073
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ε; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 8798182006945720034
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull 53
      // 28: ifeq 49
      // 2b: goto 38
      // 2e: ldc2_w 8794964398125746513
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: bipush 2
      // 39: bipush 5
      // 3a: iand
      // 3b: bipush 1
      // 3c: dup
      // 3d: pop2
      // 3e: ireturn
      // 3f: ldc2_w 8794964398125746513
      // 42: lload 1
      // 43: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: ldc2_w 8799206489247778781
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: ireturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 29): 29 java/lang/MatchException
   }

   public static void onSocialManagerAddPlayer(class_640 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 50149010812217
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4885884288799776360
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: ldc2_w -4893482929369954316
      // 18: lload 1
      // 19: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: aload 3
      // 1f: ifnonnull 51
      // 22: ldc2_w -4828325181517273554
      // 25: lload 1
      // 26: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ifnull a9
      // 2e: goto 3b
      // 31: ldc2_w -4842504055505825897
      // 34: lload 1
      // 35: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: ldc2_w -4893482929369954316
      // 3e: lload 1
      // 3f: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: goto 51
      // 47: ldc2_w -4842504055505825897
      // 4a: lload 1
      // 4b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 3
      // 52: ifnonnull 84
      // 55: ldc2_w -4831174396581033754
      // 58: lload 1
      // 59: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ifnull a9
      // 61: goto 6e
      // 64: ldc2_w -4842504055505825897
      // 67: lload 1
      // 68: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: ldc2_w -4893482929369954316
      // 71: lload 1
      // 72: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: goto 84
      // 7a: ldc2_w -4842504055505825897
      // 7d: lload 1
      // 7e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: ldc2_w -4828325181517273554
      // 87: lload 1
      // 88: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ldc2_w -4843478513383839293
      // 90: lload 1
      // 91: invokedynamic O (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: sipush 13952
      // 99: ldc2_w 4444638227885973800
      // 9c: lload 1
      // 9d: lxor
      // 9e: invokedynamic d (IJ)I bsm=org/rusherhack/mixin/MixinHelper.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: bipush 1
      // a4: dup
      // a5: pop2
      // a6: if_icmpge b4
      // a9: return
      // aa: ldc2_w -4842504055505825897
      // ad: lload 1
      // ae: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: aload 4
      // b6: ldc2_w -4841760576821557773
      // b9: lload 1
      // ba: invokedynamic Á (Ljava/lang/Object;JJ)Lcom/mojang/authlib/GameProfile; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: astore 0
      // c0: new org/rusherhack/client/api/events/network/EventPlayerConnection
      // c3: dup
      // c4: ldc2_w -4890427559047401718
      // c7: lload 1
      // c8: invokedynamic Y (JJ)Lorg/rusherhack/client/api/events/network/EventPlayerConnection$Action; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: aload 0
      // ce: ldc2_w -4883333978750731208
      // d1: lload 1
      // d2: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: aload 0
      // d8: ldc2_w -4828587633374957917
      // db: lload 1
      // dc: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: aload 4
      // e3: invokespecial org/rusherhack/client/api/events/network/EventPlayerConnection.<init> (Lorg/rusherhack/client/api/events/network/EventPlayerConnection$Action;Ljava/util/UUID;Ljava/lang/String;Lnet/minecraft/class_640;)V
      // e6: astore 0
      // e7: ldc2_w -4890107900630414403
      // ea: lload 1
      // eb: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0: aload 0
      // f1: ldc2_w -4889567951142129358
      // f4: lload 1
      // f5: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fa: return
      // try (10 -> 19): 20 java/lang/MatchException
      // try (15 -> 27): 28 java/lang/MatchException
      // try (32 -> 38): 39 java/lang/MatchException
      // try (34 -> 46): 47 java/lang/MatchException
      // try (51 -> 67): 67 java/lang/MatchException
   }

   public static void canOccludeBlock(CallbackInfoReturnable<Boolean> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 75894445706469
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2156576310878453828
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 2091420243354115534
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ifeq 83
      // 1e: ldc2_w 2100045360518053873
      // 21: lload 1
      // 22: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/b; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 3
      // 28: ifnonnull 51
      // 2b: goto 38
      // 2e: ldc2_w 2096303226024128075
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ifnull 83
      // 3b: goto 48
      // 3e: ldc2_w 2096303226024128075
      // 41: lload 1
      // 42: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: ldc2_w 2100045360518053873
      // 4b: lload 1
      // 4c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/b; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ldc2_w 2094814793069018949
      // 54: lload 1
      // 55: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ifeq 83
      // 5d: aload 0
      // 5e: bipush 3
      // 5f: bipush 4
      // 60: iand
      // 61: bipush 1
      // 62: dup
      // 63: pop2
      // 64: ldc2_w 2097068601738302194
      // 67: lload 1
      // 68: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: ldc2_w 2091969115182807411
      // 70: lload 1
      // 71: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: goto 83
      // 79: ldc2_w 2096303226024128075
      // 7c: lload 1
      // 7d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (12 -> 23): 24 java/lang/MatchException
      // try (31 -> 48): 49 java/lang/MatchException
   }

   public static void onPlaceBlock(class_1750 var0, class_2680 var1, CallbackInfoReturnable<Boolean> var2) {
      long var3 = a ^ 20758297479595L;
      class_2680 var5 = var1;
      class_1750 var7 = var0;
      ԟ var6 = new ԟ(var7, var5);
      c<"Á">(c<"Y">(-7444195402714386641L, var3), var6, -7442483537107561056L, var3);
   }

   public static class_241 onPlayerTravel(class_241 var0, boolean var1, int var2) {
      long var3 = a ^ 104453661634661L;
      boolean var6 = var1;
      class_241 var8 = var0;

      EventTravel var9;
      EventTravel var10001;
      class_241 var10002;
      org.rusherhack.client.api.events.player.EventTravel.Action var10003;
      label17: {
         try {
            var9 = new EventTravel;
            var10001 = var9;
            var10002 = var8;
            if (var6) {
               var10003 = c<"Y">(-6786670088519924936L, var3);
               break label17;
            }
         } catch (MatchException var5) {
            throw c<"s">(var5, -6802816241205259573L, var3);
         }

         var10003 = c<"Y">(-6785109451838102680L, var3);
      }

      var10001./* $VF: Unable to resugar constructor */<init>(var10002, var10003);
      EventTravel var7 = var9;
      c<"Á">(c<"Y">(-6809818283835140383L, var3), var7, c<"s">(var2, -6786625729173109165L, var3), -6797322198988413283L, var3);
      return c<"Á">(var7, -6795902178499894862L, var3);
   }

   public static void noSlowHook(int param0, CallbackInfo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 105420915038891
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5450385092401010186
      // 00b: lload 2
      // 00c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: iload 0
      // 014: aload 1
      // 015: astore 0
      // 016: istore 1
      // 017: ldc2_w 5451651463865224087
      // 01a: lload 2
      // 01b: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ζ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: ldc2_w 5430316488153622795
      // 023: lload 2
      // 024: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 4
      // 02b: ifnonnull 05d
      // 02e: ifeq 072
      // 031: goto 03e
      // 034: ldc2_w 5429522879926974469
      // 037: lload 2
      // 038: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: ldc2_w 5451651463865224087
      // 041: lload 2
      // 042: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ζ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w 5428540211319865032
      // 04a: lload 2
      // 04b: invokedynamic O (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: goto 05d
      // 053: ldc2_w 5429522879926974469
      // 056: lload 2
      // 057: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: aload 4
      // 05f: ifnonnull 074
      // 062: ifne 073
      // 065: goto 072
      // 068: ldc2_w 5429522879926974469
      // 06b: lload 2
      // 06c: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: return
      // 073: iload 1
      // 074: bipush -1
      // 075: bipush 1
      // 076: dup
      // 077: pop2
      // 078: aload 4
      // 07a: ifnonnull 0c0
      // 07d: if_icmpne 0a7
      // 080: goto 08d
      // 083: ldc2_w 5429522879926974469
      // 086: lload 2
      // 087: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: bipush 3
      // 08e: bipush 1
      // 08f: ishr
      // 090: dup
      // 091: dup
      // 092: pop2
      // 093: ldc2_w 5436681661469355207
      // 096: lload 2
      // 097: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: return
      // 09d: ldc2_w 5429522879926974469
      // 0a0: lload 2
      // 0a1: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: iload 1
      // 0a8: aload 4
      // 0aa: ifnonnull 0de
      // 0ad: bipush 5
      // 0ae: bipush 2
      // 0af: ishr
      // 0b0: dup
      // 0b1: dup
      // 0b2: pop2
      // 0b3: goto 0c0
      // 0b6: ldc2_w 5429522879926974469
      // 0b9: lload 2
      // 0ba: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: if_icmpne 0dd
      // 0c3: bipush 5
      // 0c4: bipush 3
      // 0c5: ishr
      // 0c6: bipush 1
      // 0c7: dup
      // 0c8: pop2
      // 0c9: ldc2_w 5436681661469355207
      // 0cc: lload 2
      // 0cd: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: return
      // 0d3: ldc2_w 5429522879926974469
      // 0d6: lload 2
      // 0d7: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: iload 1
      // 0de: aload 4
      // 0e0: ifnonnull 0fc
      // 0e3: ifne 153
      // 0e6: goto 0f3
      // 0e9: ldc2_w 5429522879926974469
      // 0ec: lload 2
      // 0ed: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: ldc2_w 5436681661469355207
      // 0f6: lload 2
      // 0f7: invokedynamic Y (JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: aload 4
      // 0fe: ifnonnull 134
      // 101: ifeq 153
      // 104: goto 111
      // 107: ldc2_w 5429522879926974469
      // 10a: lload 2
      // 10b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: aload 0
      // 112: aload 4
      // 114: ifnonnull 138
      // 117: goto 124
      // 11a: ldc2_w 5429522879926974469
      // 11d: lload 2
      // 11e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: instanceof org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable
      // 127: goto 134
      // 12a: ldc2_w 5429522879926974469
      // 12d: lload 2
      // 12e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: ifeq 153
      // 137: aload 0
      // 138: checkcast org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable
      // 13b: bipush 2
      // 13c: bipush 5
      // 13d: iand
      // 13e: bipush 1
      // 13f: dup
      // 140: pop2
      // 141: ldc2_w 5428053816487953596
      // 144: lload 2
      // 145: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ldc2_w 5424075801694072637
      // 14d: lload 2
      // 14e: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: return
      // try (12 -> 21): 22 java/lang/MatchException
      // try (20 -> 32): 33 java/lang/MatchException
      // try (37 -> 40): 41 java/lang/MatchException
      // try (47 -> 54): 55 java/lang/MatchException
      // try (53 -> 69): 69 java/lang/MatchException
      // try (73 -> 82): 83 java/lang/MatchException
      // try (87 -> 98): 98 java/lang/MatchException
      // try (103 -> 106): 107 java/lang/MatchException
      // try (114 -> 117): 118 java/lang/MatchException
      // try (116 -> 125): 126 java/lang/MatchException
      // try (122 -> 131): 132 java/lang/MatchException
   }

   public static void isMobSaddled(CallbackInfoReturnable<Boolean> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 130233471474013
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 600528848535868924
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 594901545024307694
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ϣ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 624440692062071549
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull 6c
      // 28: ifeq 95
      // 2b: goto 38
      // 2e: ldc2_w 625899028618968051
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 594901545024307694
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ϣ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 628666627196092700
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 624241250128410458
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w 630196731667696592
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 6c
      // 62: ldc2_w 625899028618968051
      // 65: lload 1
      // 66: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: ifeq 95
      // 6f: aload 0
      // 70: bipush 3
      // 71: bipush 1
      // 72: ishr
      // 73: dup
      // 74: dup
      // 75: pop2
      // 76: ldc2_w 622195748305930058
      // 79: lload 1
      // 7a: invokedynamic s (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w 626028554550455499
      // 82: lload 1
      // 83: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: goto 95
      // 8b: ldc2_w 625899028618968051
      // 8e: lload 1
      // 8f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 35): 36 java/lang/MatchException
      // try (40 -> 54): 55 java/lang/MatchException
   }

   public static void ђ(CallbackInfoReturnable<Integer> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 98116141365361
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6234760342454111024
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w -6233734878057211745
      // 15: lload 1
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w -6231193191871804463
      // 1e: lload 1
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 3
      // 25: ifnonnull 6c
      // 28: ifeq aa
      // 2b: goto 38
      // 2e: ldc2_w -6231982876698158369
      // 31: lload 1
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w -6233734878057211745
      // 3b: lload 1
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w -6233876674468967227
      // 44: lload 1
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w -6231311373024749962
      // 4d: lload 1
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w -6227695601763161348
      // 59: lload 1
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 6c
      // 62: ldc2_w -6231982876698158369
      // 65: lload 1
      // 66: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: ifeq aa
      // 6f: aload 0
      // 70: ldc2_w -6233734878057211745
      // 73: lload 1
      // 74: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/Ҁ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ldc2_w -6225332800515945868
      // 7c: lload 1
      // 7d: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: ldc2_w -6219631041361883327
      // 85: lload 1
      // 86: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: ldc2_w -6216048729918126937
      // 8e: lload 1
      // 8f: invokedynamic s (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: ldc2_w -6225040208778916377
      // 97: lload 1
      // 98: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: goto aa
      // a0: ldc2_w -6231982876698158369
      // a3: lload 1
      // a4: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: return
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 35): 36 java/lang/MatchException
      // try (40 -> 57): 58 java/lang/MatchException
   }

   public static Color getCurrentModelColor() {
      long var0 = a ^ 93967847898356L;
      return c<"Y">(-5966716705364056323L, var0);
   }

   public static class_2586 getBlockEntityRenderStateBlockEntity(class_11954 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 86360556170643
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -244398107212570318
      // 0b: lload 1
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: aload 3
      // 18: ifnonnull 3d
      // 1b: instanceof org/rusherhack/mixin/duck/ExtBlockEntityRenderState
      // 1e: ifeq 67
      // 21: goto 2e
      // 24: ldc2_w -260756739394924739
      // 27: lload 1
      // 28: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 4
      // 30: goto 3d
      // 33: ldc2_w -260756739394924739
      // 36: lload 1
      // 37: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: checkcast org/rusherhack/mixin/duck/ExtBlockEntityRenderState
      // 40: astore 0
      // 41: ldc2_w -235110613560653986
      // 44: lload 1
      // 45: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w -261671204758288308
      // 4d: lload 1
      // 4e: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: aload 3
      // 54: ifnonnull 85
      // 57: ifnonnull 73
      // 5a: goto 67
      // 5d: ldc2_w -260756739394924739
      // 60: lload 1
      // 61: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aconst_null
      // 68: areturn
      // 69: ldc2_w -260756739394924739
      // 6c: lload 1
      // 6d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: ldc2_w -235110613560653986
      // 76: lload 1
      // 77: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ldc2_w -261671204758288308
      // 7f: lload 1
      // 80: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: aload 0
      // 86: ldc2_w -277390784319102140
      // 89: lload 1
      // 8a: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: ldc2_w -265846081622532657
      // 92: lload 1
      // 93: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2586; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: areturn
      // try (10 -> 15): 16 java/lang/MatchException
      // try (13 -> 21): 22 java/lang/MatchException
      // try (28 -> 37): 38 java/lang/MatchException
      // try (36 -> 44): 44 java/lang/MatchException
   }

   public static class_243 onEntityMove(class_1297 param0, class_243 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 003: ldc2_w 24835860741125
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3246498479278452900
      // 00b: lload 2
      // 00c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 3254660217977624264
      // 01a: lload 2
      // 01b: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: ldc2_w 3297317580121274130
      // 023: lload 2
      // 024: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 4
      // 02b: ifnonnull 066
      // 02e: ifnull 0b0
      // 031: goto 03e
      // 034: ldc2_w 3312330719484599979
      // 037: lload 2
      // 038: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: ldc2_w 3254660217977624264
      // 041: lload 2
      // 042: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w 3297317580121274130
      // 04a: lload 2
      // 04b: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w 3311562766786056431
      // 053: lload 2
      // 054: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: goto 066
      // 05c: ldc2_w 3312330719484599979
      // 05f: lload 2
      // 060: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 4
      // 068: ifnonnull 0a3
      // 06b: ifnull 0b0
      // 06e: goto 07b
      // 071: ldc2_w 3312330719484599979
      // 074: lload 2
      // 075: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: ldc2_w 3254660217977624264
      // 07e: lload 2
      // 07f: invokedynamic Y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w 3297317580121274130
      // 087: lload 2
      // 088: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w 3311562766786056431
      // 090: lload 2
      // 091: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: goto 0a3
      // 099: ldc2_w 3312330719484599979
      // 09c: lload 2
      // 09d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 1
      // 0a4: ldc2_w 3314402691597932095
      // 0a7: lload 2
      // 0a8: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ifne 0bc
      // 0b0: aload 0
      // 0b1: areturn
      // 0b2: ldc2_w 3312330719484599979
      // 0b5: lload 2
      // 0b6: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: new org/rusherhack/client/api/events/player/EventMove$Mount
      // 0bf: dup
      // 0c0: aload 1
      // 0c1: aload 0
      // 0c2: invokespecial org/rusherhack/client/api/events/player/EventMove$Mount.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_243;)V
      // 0c5: astore 0
      // 0c6: ldc2_w 3251286460292553345
      // 0c9: lload 2
      // 0ca: invokedynamic Y (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: aload 0
      // 0d0: ldc2_w 3297979932929972025
      // 0d3: lload 2
      // 0d4: invokedynamic Y (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ldc2_w 3299809147622959869
      // 0dc: lload 2
      // 0dd: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: aload 0
      // 0e3: aload 4
      // 0e5: ifnonnull 116
      // 0e8: ldc2_w 3300122504054869949
      // 0eb: lload 2
      // 0ec: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifeq 115
      // 0f4: goto 101
      // 0f7: ldc2_w 3312330719484599979
      // 0fa: lload 2
      // 0fb: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: ldc2_w 3305199499783212610
      // 104: lload 2
      // 105: invokedynamic Y (JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: areturn
      // 10b: ldc2_w 3312330719484599979
      // 10e: lload 2
      // 10f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 0
      // 116: ldc2_w 3300779211032557033
      // 119: lload 2
      // 11a: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: areturn
      // try (12 -> 21): 22 java/lang/MatchException
      // try (20 -> 35): 36 java/lang/MatchException
      // try (40 -> 43): 44 java/lang/MatchException
      // try (42 -> 57): 58 java/lang/MatchException
      // try (62 -> 69): 69 java/lang/MatchException
      // try (79 -> 96): 97 java/lang/MatchException
      // try (92 -> 105): 105 java/lang/MatchException
   }

   public static boolean shouldInstantTrident() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/MixinHelper.a J
      // 03: ldc2_w 100251448822538
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -2737435882126964821
      // 0b: lload 0
      // 0c: invokedynamic s (JJ)[Ljava/lang/String; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: ldc2_w -2673431778052563157
      // 15: lload 0
      // 16: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ɲ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w -2666877687156934486
      // 1e: lload 0
      // 1f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 2
      // 25: ifnonnull 95
      // 28: ifeq 91
      // 2b: goto 38
      // 2e: ldc2_w -2668226070923662940
      // 31: lload 0
      // 32: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w -2673431778052563157
      // 3b: lload 0
      // 3c: invokedynamic Y (JJ)Lorg/rusherhack/client/impl/ɲ; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w -2729752394710940415
      // 44: lload 0
      // 45: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w -2666433053643217651
      // 4d: lload 0
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: checkcast java/lang/Boolean
      // 56: ldc2_w -2672387435083949689
      // 59: lload 0
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: aload 2
      // 60: ifnonnull 95
      // 63: goto 70
      // 66: ldc2_w -2668226070923662940
      // 69: lload 0
      // 6a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: ifeq 91
      // 73: goto 80
      // 76: ldc2_w -2668226070923662940
      // 79: lload 0
      // 7a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: bipush 3
      // 81: bipush 1
      // 82: ishr
      // 83: dup
      // 84: dup
      // 85: pop2
      // 86: ireturn
      // 87: ldc2_w -2668226070923662940
      // 8a: lload 0
      // 8b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/mixin/MixinHelper.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: bipush 0
      // 92: bipush 1
      // 93: dup
      // 94: pop2
      // 95: ireturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (16 -> 37): 38 java/lang/MatchException
      // try (22 -> 43): 44 java/lang/MatchException
      // try (42 -> 55): 55 java/lang/MatchException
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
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
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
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
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = e[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])g.get(var8);

         int var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = (int)var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/mixin/MixinHelper", var14);
         }

         int var15 = (((Object[])var10)[4] & 0xFF) << 24
            | (((Object[])var10)[5] & 0xFF) << 16
            | (((Object[])var10)[6] & 0xFF) << 8
            | ((Object[])var10)[7] & 0xFF;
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
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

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
      }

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

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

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
      }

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

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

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

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 79 && var8 != 199 && var8 != 89 && var8 != 162) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 115) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 79) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 89) {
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
