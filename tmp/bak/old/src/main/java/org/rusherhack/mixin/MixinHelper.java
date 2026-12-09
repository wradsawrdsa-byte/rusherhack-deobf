/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.mojang.serialization.Codec
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 *  org.lwjgl.glfw.GLFW
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.invoke.arg.Args
 */
package org.rusherhack.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.serialization.Codec;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_1011;
import net.minecraft.class_10185;
import net.minecraft.class_10209;
import net.minecraft.class_10255;
import net.minecraft.class_11659;
import net.minecraft.class_11743;
import net.minecraft.class_11954;
import net.minecraft.class_12197;
import net.minecraft.class_12206;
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
import net.minecraft.class_1934;
import net.minecraft.class_1937;
import net.minecraft.class_20;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_2394;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_2596;
import net.minecraft.class_2598;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2824;
import net.minecraft.class_303;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_338;
import net.minecraft.class_342;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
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
import net.minecraft.class_4970;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_5684;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_639;
import net.minecraft.class_640;
import net.minecraft.class_642;
import net.minecraft.class_703;
import net.minecraft.class_7172;
import net.minecraft.class_742;
import net.minecraft.class_744;
import net.minecraft.class_746;
import net.minecraft.class_758;
import net.minecraft.class_765;
import net.minecraft.class_8000;
import net.minecraft.class_8685;
import net.minecraft.class_9145;
import net.minecraft.class_9334;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.lwjgl.glfw.GLFW;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinClientInput;
import org.rusherhack.client.api.accessors.client.IMixinKeyMapping;
import org.rusherhack.client.api.accessors.client.IMixinOptions;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.accessors.gui.IMixinChatComponent$DrawingBackgroundGraphicsAccess;
import org.rusherhack.client.api.accessors.gui.IMixinChatComponent$DrawingFocusedGraphicsAccess;
import org.rusherhack.client.api.accessors.render.IMixinLightTexture;
import org.rusherhack.client.api.accessors.world.IMixinLevel;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.client.chat.EventChatCommand;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.input.EventMouse$Move;
import org.rusherhack.client.api.events.client.input.EventMouse$Scroll;
import org.rusherhack.client.api.events.client.screen.EventResizeDisplay;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.events.client.screen.EventScreen$Change;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.network.EventPlayerConnection$Action;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$FallOnBlock;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.player.EventTravel$Action;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity$Armor;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts$Part;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag$Check;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.events.render.EventRenderScreen$Background;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.events.world.EventChunk$Unload;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.client.impl.RusherhackImpl4;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$190;
import org.rusherhack.client.impl.Swing;
import org.rusherhack.client.impl.RainbowEnchant;
import org.rusherhack.client.impl.Environment;
import org.rusherhack.client.impl.Sprint;
import org.rusherhack.client.impl.ForcePlace;
import org.rusherhack.client.impl.PortalGui;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.ExtraTab;
import org.rusherhack.client.impl.TridentTweaks;
import org.rusherhack.client.impl.ESP;
import org.rusherhack.client.impl.NoRender;
import org.rusherhack.client.impl.BoatFly;
import org.rusherhack.client.impl.BlockTweaks;
import org.rusherhack.client.impl.ClientSideTime;
import org.rusherhack.client.impl.LagReducer;
import org.rusherhack.client.impl.LiquidInteract;
import org.rusherhack.client.impl.Zoom;
import org.rusherhack.client.impl.ToggleableModuleImpl2;
import org.rusherhack.client.impl.Xray;
import org.rusherhack.client.impl.Timer;
import org.rusherhack.client.impl.ViewModel;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.MultiTask;
import org.rusherhack.client.impl.NoSlow;
import org.rusherhack.client.impl.FullBright;
import org.rusherhack.client.impl.ExtraChat;
import org.rusherhack.client.impl.Freecam;
import org.rusherhack.client.impl.EntityControl;
import org.rusherhack.client.impl.AirPlace;
import org.rusherhack.client.impl.XCarry;
import org.rusherhack.client.impl.InventoryMove;
import org.rusherhack.client.impl.events.game.EventImpl;
import org.rusherhack.client.impl.events.game.EventImpl3;
import org.rusherhack.client.impl.events.game.Game;
import org.rusherhack.client.impl.events.game.Game$2;
import org.rusherhack.client.impl.events.game.EventImpl4;
import org.rusherhack.client.impl.events.game.Game$3;
import org.rusherhack.client.impl.events.game.Game$4;
import org.rusherhack.client.impl.events.game.Game$5;
import org.rusherhack.client.impl.events.game.EventImpl5;
import org.rusherhack.client.impl.events.game.EventCancellableImpl5;
import org.rusherhack.client.impl.events.game.EventCancellableImpl6;
import org.rusherhack.client.impl.events.game.EventImpl6;
import org.rusherhack.client.impl.events.game.EventCancellableImpl8;
import org.rusherhack.client.impl.events.game.EventImpl7;
import org.rusherhack.client.impl.events.game.EventCancellableImpl9;
import org.rusherhack.client.impl.events.game.EventCancellableImpl10;
import org.rusherhack.client.impl.events.game.EventCancellableImpl13;
import org.rusherhack.client.impl.events.game.EventImpl9;
import org.rusherhack.client.impl.events.game.Game$6;
import org.rusherhack.client.impl.events.game.EventCancellableImpl16;
import org.rusherhack.client.impl.events.game.Game$7;
import org.rusherhack.client.impl.events.game.EventCancellableImpl17;
import org.rusherhack.client.impl.events.game.EventCancellableImpl18;
import org.rusherhack.client.impl.events.game.EventImpl11;
import org.rusherhack.client.impl.events.game.EventImpl12;
import org.rusherhack.client.impl.events.game.EventCancellableImpl20;
import org.rusherhack.client.impl.events.game.Game$8;
import org.rusherhack.client.impl.events.game.Game$9;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl;
import org.rusherhack.client.impl.events.game.render.EventCancellable$2;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl2;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl3;
import org.rusherhack.client.impl.events.game.render.EventCancellable$3;
import org.rusherhack.client.impl.events.game.render.Event$2;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl4;
import org.rusherhack.client.impl.events.game.render.Render$14;
import org.rusherhack.client.impl.events.game.render.Event$3;
import org.rusherhack.client.impl.events.game.render.Render$15;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl7;
import org.rusherhack.client.impl.events.game.render.Render$16;
import org.rusherhack.client.impl.events.game.render.Render$17;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl12;
import org.rusherhack.client.impl.events.game.render.Render$22;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl14;
import org.rusherhack.client.impl.events.game.render.Render$25;
import org.rusherhack.client.impl.events.game.render.Render$27;
import org.rusherhack.client.impl.events.game.render.Render$28;
import org.rusherhack.client.impl.events.game.render.EventCancellable$4;
import org.rusherhack.client.impl.events.game.render.Render$30;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.client.impl.render.Renderer3DImpl;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.mixin.Mixin;
import org.rusherhack.mixin.duck.ExtBlockEntityRenderState;
import org.rusherhack.mixin.duck.ExtEntityRenderState;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

public final class MixinHelper
implements Globals {
    private static boolean string51;
    private static final boolean field131;
    private static boolean string118;
    public static boolean field391;
    private static class_1297 field631;
    private static final HashMap<String, class_3545<Runnable, Runnable>> field453;
    private static boolean string151;
    private static double field442;
    private static double string129;
    private static double string82;
    public static Color string96;
    public static boolean field190;
    private static class_1297 field351;
    private static float field581;
    private static boolean field218;
    private static boolean field114;
    private static float field229;
    private static boolean field245;
    private static String[] string136;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static final String gPJN = "803cc37e68e9bdab3d82a87d802b6b4114816b03";

    public static void onEntityFallOnBlock(class_1297 object, class_2248 object2) {
        long l = a ^ 0x3206A50FC66CL;
        class_1297 class_12972 = object;
        object = object2;
        object2 = class_12972;
        if (MixinHelper.c("\u00c1", (Object)object2, (Object)MixinHelper.c("O", (Object)MixinHelper.c("Y", (long)-2935286300837598047L, (long)l), (long)-2906149631817642629L, (long)l), (long)-2912075099703284650L, (long)l) != false) {
            object = new EventMove$FallOnBlock((class_2248)object, (class_243)((Object)MixinHelper.c("\u00c1", (Object)MixinHelper.c("O", (Object)MixinHelper.c("Y", (long)-2935286300837598047L, (long)l), (long)-2906149631817642629L, (long)l), (long)-2900717299421249063L, (long)l)));
            MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)-2920646620722650904L, (long)l), (Object)object, (Object)MixinHelper.c("Y", (long)-2905415673585881776L, (long)l), (long)-2908654107717709676L, (long)l);
            MixinHelper.c("\u00c1", (Object)MixinHelper.c("O", (Object)MixinHelper.c("Y", (long)-2935286300837598047L, (long)l), (long)-2906149631817642629L, (long)l), (Object)MixinHelper.c("\u00c1", (Object)object, (long)-2907181704962568320L, (long)l), (long)-2911947773074960920L, (long)l);
        }
    }

    public static void onEntityStep(class_1297 class_12972, double d, int n) {
        block5: {
            class_1297 class_12973;
            block4: {
                long l = a ^ 0x12848ABC75D8L;
                String[] stringArray = MixinHelper.string5();
                class_1297 class_12974 = class_12972;
                try {
                    try {
                        class_12973 = class_12974;
                        if (stringArray != null) break block4;
                        if (!(class_12973 instanceof class_1309)) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    class_12973 = class_12974;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            class_12972 = (class_1309)class_12973;
            RusherhackImpl49.invoke132.post((Event)new EventImpl5((class_1309)class_12972, (float)d), (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
        }
    }

    public static boolean shouldTridentBoost() {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0x5794EC78A31EL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        try {
                            try {
                                bl = TridentTweaks.field378.isToggled();
                                if (stringArray != null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            bl = (Boolean)TridentTweaks.field378.field503.getValue();
                            if (stringArray != null) break block10;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return 5 >> 2;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void sendPacket(class_2596<?> object, CallbackInfo callbackInfo, boolean bl) {
        CallSite callSite;
        CallSite callSite2;
        Object object2;
        long l;
        block13: {
            l = a ^ 0x17D26099686CL;
            CallSite callSite3 = MixinHelper.c("s", (long)8747363140939654349L, (long)l);
            object2 = object;
            try {
                try {
                    try {
                        if (object2 == null) return;
                        callSite2 = MixinHelper.c("Y", (long)8738075631181857441L, (long)l);
                        if (callSite3 != null) break block13;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.c("s", (Object)matchException, (long)8763655752092945090L, (long)l);
                    }
                    if (MixinHelper.c("O", (Object)callSite2, (long)8767221609660818299L, (long)l) == null) return;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.c("s", (Object)matchException, (long)8763655752092945090L, (long)l);
                }
                callSite2 = MixinHelper.c("Y", (long)8738075631181857441L, (long)l);
            }
            catch (MatchException matchException) {
                throw MixinHelper.c("s", (Object)matchException, (long)8763655752092945090L, (long)l);
            }
        }
        try {
            if (MixinHelper.c("O", (Object)callSite2, (long)8764288780702289331L, (long)l) == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.c("s", (Object)matchException, (long)8763655752092945090L, (long)l);
        }
        try {
            callSite = bl ? MixinHelper.c("Y", (long)8748947250040847167L, (long)l) : MixinHelper.c("Y", (long)8767881763173761872L, (long)l);
        }
        catch (MatchException matchException) {
            throw MixinHelper.c("s", (Object)matchException, (long)8763655752092945090L, (long)l);
        }
        CallSite callSite4 = callSite;
        object = new EventPacket$Send((class_2596<?>)object2);
        try {
            MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)8752713490348052200L, (long)l), (Object)object, (Object)callSite4, (long)8764646625295990420L, (long)l);
            if (MixinHelper.c("\u00c1", (Object)object, (long)8765520732790184916L, (long)l) == false) return;
            MixinHelper.c("\u00c1", (Object)callbackInfo, (long)8747928805257816547L, (long)l);
            return;
        }
        catch (MatchException matchException) {
            throw MixinHelper.c("s", (Object)matchException, (long)8763655752092945090L, (long)l);
        }
    }

    public static void field412(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        block9: {
            boolean bl;
            long l;
            block8: {
                l = a ^ 0x113A08AA0AF3L;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        bl = Environment.field552.isToggled();
                        if (stringArray != null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = (Boolean)Environment.field552.field449.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)Float.valueOf(1.0f), (long)1954138853595889509L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void spawnItemParticles(class_1799 object, CallbackInfo callbackInfo) {
        long l = a ^ 0x25C1343035E8L;
        class_1799 class_17992 = object;
        if (class_17992.method_57353().method_57832(class_9334.field_50075)) {
            object = new Render$16();
            try {
                RusherhackImpl49.invoke132.post((Event)object);
                if (((EventCancellable)object).isCancelled()) {
                    MixinHelper.c("\u00c1", (Object)callbackInfo, (long)2657916480945255527L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onScreenInit(class_437 object, List<class_4068> object2, int n, boolean bl) {
        block6: {
            block5: {
                long l = a ^ 0x26533FD4C2D7L;
                class_437 class_4372 = object;
                object = object2;
                object2 = class_4372;
                object = new EventScreen$BuildButtons((class_437)object2, (List<class_4068>)object);
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        if (stringArray != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            return;
        }
        EventScreen$Initialize eventScreen$Initialize = new EventScreen$Initialize((class_437)object2);
        RusherhackImpl49.invoke132.post((Event)eventScreen$Initialize, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
        RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
    }

    public static class_11743 getEndFlashState(class_11743 class_117432) {
        block12: {
            boolean bl;
            block13: {
                NoRender module_6562B6;
                String[] stringArray;
                block11: {
                    long l = a ^ 0x127358B20440L;
                    stringArray = MixinHelper.string5();
                    try {
                        module_6562B6 = NoRender.field166;
                        if (stringArray != null) break block11;
                        if (module_6562B6 != null) {
                        }
                        break block12;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_6562B6 = NoRender.field166;
                }
                try {
                    try {
                        bl = module_6562B6.isToggled();
                        if (stringArray != null) break block13;
                        if (bl) {
                        }
                        break block12;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = (Boolean)NoRender.field166.field416.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    return null;
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        return class_117432;
    }

    public static boolean isUsingPortalGui() {
        long l = a ^ 0x6EDF84478D6EL;
        return PortalGui.field432.isToggled();
    }

    public static void onContainerClose(CallbackInfoReturnable<Boolean> object) {
        long l = a ^ 0x4E2A44BEAFB4L;
        CallbackInfoReturnable<Boolean> callbackInfoReturnable = object;
        object = new EventCancellableImpl20();
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((3 & 5) != 0), (long)-4730712552893605342L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static boolean shouldAddExplosionEffect() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x5D570B8F1F74L;
                Render$22 c_B63244 = new Render$22();
                String[] stringArray = MixinHelper.string5();
                RusherhackImpl49.invoke132.post(c_B63244);
                String[] stringArray2 = stringArray;
                try {
                    try {
                        bl = c_B63244.isCancelled();
                        if (stringArray2 != null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static boolean shouldCancelBaseFeatureRendering() {
        long l = a ^ 0x6E376F04DC9FL;
        return field391;
    }

    public static void resizeDisplay() {
        long l = a ^ 0x7F793D9609D3L;
        RusherhackImpl49.invoke132.post(new EventResizeDisplay());
    }

    public static Object[] shouldRenderChatBackground(class_303.class_7590 object, class_332 object2, int n, int n2, int n3, int n4, int n5) {
        Object[] objectArray;
        block10: {
            boolean bl;
            block12: {
                block11: {
                    boolean bl2;
                    Object[] objectArray2;
                    String[] stringArray;
                    block8: {
                        block9: {
                            long l = a ^ 0x2206AC985A49L;
                            Object object3 = object;
                            object = object2;
                            object2 = object3;
                            object = new EventCancellable$2((class_303.class_7590)object2, (class_332)object, n, n2, n3, n4, n5);
                            stringArray = MixinHelper.string5();
                            try {
                                try {
                                    RusherhackImpl49.invoke132.post((Event)object);
                                    Object[] objectArray2 = new Object[3];
                                    objectArray2 = objectArray2;
                                    objectArray2 = objectArray3;
                                    int n6 = 3 ^ 3;
                                    bl2 = ((EventCancellable)object).isCancelled();
                                    if (stringArray != null) break block8;
                                    if (bl2) break block9;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                bl2 = 5 >> 2;
                                break block8;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                        }
                        bl2 = false;
                    }
                    try {
                        try {
                            objectArray4[n6] = bl2;
                            int[] nArray = new int[4];
                            nArray[3 & 4] = ((EventCancellable$2)object).field167();
                            int n7 = 4 ^ 5;
                            nArray[n7] = ((EventCancellable$2)object).invoke85();
                            nArray[2] = ((EventCancellable$2)object).field396();
                            nArray[3] = ((EventCancellable$2)object).invoke87();
                            objectArray2[n7] = nArray;
                            objectArray = objectArray2;
                            objectArray2[2] = ((EventCancellable$2)object).string134();
                            if (stringArray == null) break block10;
                            if (!Setting.string87()) break block11;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        bl = false;
                        break block12;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
        return objectArray;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void onRenderBeaconBeam(CallbackInfo callbackInfo) {
        block5: {
            NoRender module_6562B6;
            block4: {
                long l = a ^ 0x178D06FEFCCAL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        module_6562B6 = NoRender.field166;
                        if (stringArray != null) break block4;
                        if (!module_6562B6.isToggled()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_6562B6 = NoRender.field166;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            module_6562B6.string17(callbackInfo);
        }
    }

    public static boolean isUsingNoSlowSneak() {
        long l = a ^ 0x1EA066145B16L;
        return NoSlow.invoke135.field277();
    }

    public static void onRegisterPacket(class_2598 object, class_9145 object2) {
        class_2598 class_25982;
        Object object3;
        block8: {
            block9: {
                long l = a ^ 0x13828648FF37L;
                String[] stringArray = MixinHelper.string5();
                class_2598 class_25983 = object;
                object = object2;
                object2 = class_25983;
                try {
                    try {
                        object3 = object2;
                        class_25982 = class_2598.field_11942;
                        if (stringArray != null) break block8;
                        if (object3 == class_25982) {
                        }
                        break block9;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    RusherhackImpl4.invoke58((class_9145)object);
                    return;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object3 = object2;
            class_25982 = class_2598.field_11941;
        }
        try {
            if (object3 == class_25982) {
                RusherhackImpl4.field581((class_9145)object);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static int getTabListItemColor(class_315 class_3152, int n) {
        int n2;
        block10: {
            class_315 class_3153;
            int n3;
            block11: {
                long l = a ^ 0x4AC42577D36EL;
                String[] stringArray = MixinHelper.string5();
                n3 = n;
                class_3153 = class_3152;
                try {
                    try {
                        try {
                            try {
                                n2 = ExtraTab.v.isToggled();
                                if (stringArray != null) break block10;
                                if (n2 != 0) {
                                }
                                break block11;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            n2 = ((Boolean)ExtraTab.v.field390.getValue()).booleanValue() ? 1 : 0;
                            if (stringArray != null) break block10;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (n2 != 0) {
                        }
                        break block11;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return ExtraTab.v.field295.getValueRGB();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            n2 = class_3153.method_19344(n3);
        }
        return n2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void onTick(int n) {
        int n2;
        block13: {
            int n3;
            long l;
            block14: {
                class_310 class_3102;
                block15: {
                    l = a ^ 0x7B7108E4B83AL;
                    String[] stringArray = MixinHelper.string5();
                    n3 = n;
                    try {
                        try {
                            try {
                                try {
                                    n2 = n3;
                                    if (stringArray != null) break block13;
                                    if (n2 == 0) {
                                    }
                                    break block14;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                class_3102 = Globals.mc;
                                if (stringArray == null) {
                                }
                                break block15;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            if (class_3102.field_1687 == null) return;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        class_3102 = Globals.mc;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                try {
                    if (class_3102.field_1724 == null) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            long unused0 = 0x396196A29AC5E68EL ^ l;
            class_10209.method_64146().method_15396(BlockReference.$("<enc:adb1197>"));
            n2 = n3;
        }
        Stage stage = Stage.getStage(n2);
        RusherhackImpl49.invoke132.post((Event)new EventUpdate(), (Stage)((Object)((Event)((Object)stage))));
        class_10209.method_64146().method_15407();
    }

    public static void onGameShutdown() {
        long l = a ^ 0x6380C02295A4L;
        RusherhackImpl49.field381.a();
    }

    public static void addParticle(class_2394 callbackInfoReturnable, double d, double d2, double d3, CallbackInfoReturnable<class_703> callbackInfoReturnable2) {
        long l = a ^ 0x63C44D3178E2L;
        CallbackInfoReturnable<class_703> callbackInfoReturnable3 = callbackInfoReturnable;
        callbackInfoReturnable = callbackInfoReturnable2;
        callbackInfoReturnable2 = callbackInfoReturnable3;
        Render$27 c_E4FEAC = new Render$27((class_2394)callbackInfoReturnable2, d, d2, d3);
        try {
            RusherhackImpl49.invoke132.post(c_E4FEAC);
            if (c_E4FEAC.isCancelled()) {
                MixinHelper.c("\u00c1", callbackInfoReturnable, null, (long)7570282767259553140L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void getMapDecorations(CallbackInfoReturnable<Iterable<class_20>> callbackInfoReturnable) {
        block5: {
            NoRender module_6562B6;
            block4: {
                long l = a ^ 0x69A4CBCA9329L;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        module_6562B6 = NoRender.field166;
                        if (stringArray != null) break block4;
                        if (!module_6562B6.isToggled()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_6562B6 = NoRender.field166;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            module_6562B6.invoke60(callbackInfoReturnable);
        }
    }

    public static void onRenderTooltip(class_332 object, List<class_5684> object2, int n, int n2, class_8000 class_80002, int n3, CallbackInfo callbackInfo) {
        long l = a ^ 0x1E16C678AACL;
        class_332 class_3322 = object;
        object = object2;
        object2 = class_3322;
        object = new EventCancellableImpl12((class_332)object2, (List<class_5684>)object, n, n2, class_80002);
        try {
            RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n3)))));
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-7230822954669290717L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void getBlockCollisionShape(class_2338 object, class_2680 object2, class_3726 class_37262, CallbackInfoReturnable<class_265> callbackInfoReturnable) {
        long l;
        block16: {
            class_310 class_3102;
            String[] stringArray;
            block15: {
                l = a ^ 0x5F57F1E333B8L;
                stringArray = MixinHelper.string5();
                Object object3 = object;
                object = object2;
                object2 = object3;
                try {
                    try {
                        try {
                            if (!string151) return;
                            class_3102 = Globals.mc;
                            if (stringArray == null) {
                            }
                            break block15;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (class_3102.field_1724 == null) return;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    class_3102 = Globals.mc;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (class_3102.field_1687 == null) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
            object = new EventCancellableImpl9((class_2338)object2, (class_2680)object, class_37262, (class_265)((Object)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)2482212009826151204L, (long)l)));
            try {
                try {
                    RusherhackImpl49.invoke132.post((Event)object);
                    if (stringArray != null) return;
                    if (((EventCancellable)object).isCancelled()) {
                    }
                    break block16;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)class_259.method_1073(), (long)2473936909157926446L, (long)l);
                return;
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((EventCancellableImpl9)object).string111(), (long)2473936909157926446L, (long)l);
    }

    public static void multiTaskHook(int n, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block24: {
            int n2;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable2;
            long l;
            block23: {
                String[] stringArray;
                block22: {
                    int n3;
                    int n4;
                    block20: {
                        block21: {
                            block18: {
                                block19: {
                                    l = a ^ 0x3F5AB0948684L;
                                    stringArray = MixinHelper.string5();
                                    callbackInfoReturnable2 = callbackInfoReturnable;
                                    n4 = n;
                                    try {
                                        n2 = MultiTask.n.isToggled();
                                        if (stringArray != null) break block18;
                                        if (n2 != 0) break block19;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.a(matchException);
                                    }
                                    return;
                                }
                                n2 = n4;
                            }
                            try {
                                try {
                                    n3 = -1;
                                    if (stringArray != null) break block20;
                                    if (n2 == n3) {
                                    }
                                    break block21;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                field218 = 2 ^ 3;
                                return;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                        }
                        try {
                            n2 = n4;
                            if (stringArray != null) break block22;
                            n3 = 2 ^ 3;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    try {
                        if (n2 == n3) {
                            field218 = 3 & 4;
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    n2 = n4;
                }
                try {
                    if (stringArray != null) break block23;
                    if (n2 == 0) {
                    }
                    break block24;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                n2 = field218 ? 1 : 0;
            }
            try {
                if (n2 != 0) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable2, (Object)(5 >> 3), (long)-7536403923458739438L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static EventRenderFog onSetupFog(class_758.class_4596 class_45962, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        long l = a ^ 0x7A4F566F3D52L;
        float f11 = f;
        class_758.class_4596 class_45963 = class_45962;
        EventRenderFog eventRenderFog = new EventRenderFog(class_45963, f5, f6, f7, f8, f9, f10, f11, f2, f3, f4);
        RusherhackImpl49.invoke132.post(eventRenderFog);
        return eventRenderFog;
    }

    public static void onRenderEntityState(class_1297 class_12972, float f, CallbackInfoReturnable<class_10017> callbackInfoReturnable) {
        long l = a ^ 0x1C287AB6AA21L;
        float f2 = f;
        class_1297 class_12973 = class_12972;
        EventRenderEntity$State eventRenderEntity$State = new EventRenderEntity$State(class_12973, (class_10017)((Object)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-4905592260874145091L, (long)l)), f2);
        RusherhackImpl49.invoke132.post(eventRenderEntity$State);
    }

    public static void onHitBlock(class_2338 object, class_2350 object2, CallbackInfoReturnable<Boolean> callbackInfoReturnable, int n) {
        block9: {
            CallbackInfoReturnable<Boolean> callbackInfoReturnable2;
            long l;
            block10: {
                Object object3;
                block8: {
                    l = a ^ 0xB3D595080A1L;
                    class_2338 class_23382 = object;
                    object = object2;
                    object2 = class_23382;
                    object = new Game$7((class_2338)object2, (class_2350)object);
                    String[] stringArray = MixinHelper.string5();
                    try {
                        try {
                            try {
                                RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
                                object3 = ((EventCancellable)object).isCancelled();
                                if (stringArray != null) break block8;
                                if (!object3) break block9;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            callbackInfoReturnable2 = callbackInfoReturnable;
                            if (stringArray != null) break block10;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        object3 = MixinHelper.c("\u00c1", callbackInfoReturnable2, (long)-7944698257554911690L, (long)l);
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                if (!object3) break block9;
                callbackInfoReturnable2 = callbackInfoReturnable;
            }
            MixinHelper.c("\u00c1", callbackInfoReturnable2, (Object)((3 & 5) != 0), (long)-7976889891249867465L, (long)l);
        }
    }

    public static boolean isSpectator(boolean bl) {
        boolean bl2;
        block9: {
            boolean bl3;
            block10: {
                String[] stringArray;
                block8: {
                    boolean bl4;
                    block7: {
                        long l = a ^ 0x1A9597F1D247L;
                        stringArray = MixinHelper.string5();
                        bl3 = bl;
                        try {
                            bl4 = field131;
                            if (stringArray != null) break block7;
                            if (!bl4) break block8;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        bl4 = bl3;
                    }
                    return bl4;
                }
                EventCancellableImpl7 c_78B05A = new EventCancellableImpl7();
                try {
                    try {
                        RusherhackImpl49.invoke132.post(c_78B05A);
                        bl2 = c_78B05A.isCancelled();
                        if (stringArray != null) break block9;
                        if (bl2) {
                        }
                        break block10;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl2 = bl3;
        }
        return bl2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void onCameraSetup(class_4184 object, class_1297 class_12972, int n) {
        int n2;
        int n3;
        block12: {
            block13: {
                class_1297 class_12973;
                block14: {
                    long l = a ^ 0x25553ADAA833L;
                    Object object2 = object;
                    String[] stringArray = MixinHelper.string5();
                    object = new Render$17((class_4184)object2, class_12972);
                    RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
                    String[] stringArray2 = stringArray;
                    try {
                        try {
                            try {
                                try {
                                    n3 = n;
                                    n2 = -1;
                                    if (stringArray2 != null) break block12;
                                    if (n3 != n2) break block13;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                class_12973 = ((Render$17)object).field299();
                                if (stringArray2 != null) break block14;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            if (class_12973 == class_12972) return;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        class_12973 = Globals.mc.method_1560();
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                field351 = class_12973;
                Globals.mc.method_1504(((Render$17)object).field299());
                return;
            }
            n3 = n;
            n2 = 3 & 5;
        }
        try {
            try {
                if (n3 != n2) return;
                if (field351 == null) return;
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
            Globals.mc.method_1504(field351);
            field351 = null;
            return;
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void getMaxInventoryArmorSlotStackSize(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        block9: {
            boolean bl;
            long l;
            block8: {
                l = a ^ 0x2DF3C1F04F40L;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        bl = XCarry.string156.isToggled();
                        if (stringArray != null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = (Boolean)XCarry.string156.field427.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((int)MixinHelper.b("d", (int)25038, (long)(0x7DB4EFB0AEDCD418L ^ l))), (long)6822181745186929366L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void preStupidArrowKeyShitInScreens(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block5: {
            InventoryMove module_E99F29;
            block4: {
                long l = a ^ 0x3D2FEB08F85BL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        module_E99F29 = InventoryMove.invoke81;
                        if (stringArray != null) break block4;
                        if (!module_E99F29.isToggled()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_E99F29 = InventoryMove.invoke81;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            module_E99F29.method29(callbackInfoReturnable);
        }
    }

    public static void onScreenshot(class_1011 object, CallbackInfo callbackInfo) {
        long l = a ^ 0x5DEABEA1E562L;
        class_1011 class_10112 = object;
        object = new EventCancellableImpl6(class_10112);
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-835232057227205395L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onUnloadChunk(int n, int n2, CallbackInfo callbackInfo) {
        long l = a ^ 0x99AA2C2F5D5L;
        int n3 = n;
        n = n2;
        n2 = n3;
        RusherhackImpl49.invoke132.post(new EventChunk$Unload(new class_1923(n2, n)));
    }

    public static class_1297 getCurrentRenderEntity() {
        long l = a ^ 0x1CC110A6E670L;
        return field631;
    }

    public static void onEntityPushed(class_1297 class_12972, double d, double d2, double d3, CallbackInfo object) {
        long l = a ^ 0x46F49E29A501L;
        class_1297 class_12973 = class_12972;
        class_12972 = object;
        object = class_12973;
        try {
            if (!((class_1297)object).equals(Globals.mc.field_1724)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        EventCancellableImpl10 c_8FBDD2 = new EventCancellableImpl10(Game$8.ENTITY);
        try {
            RusherhackImpl49.invoke132.post(c_8FBDD2);
            if (c_8FBDD2.isCancelled()) {
                MixinHelper.c("\u00c1", (Object)class_12972, (long)-5473083282180774770L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void getDayTime(CallbackInfoReturnable<Long> callbackInfoReturnable) {
        block7: {
            ClientSideTime module_8B4286;
            long l;
            block6: {
                l = a ^ 0x6E2CBFBA9755L;
                String[] stringArray = MixinHelper.string5();
                try {
                    module_8B4286 = ClientSideTime.invoke41;
                    if (stringArray != null) break block6;
                    if (module_8B4286 != null) {
                    }
                    break block7;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                module_8B4286 = ClientSideTime.invoke41;
            }
            try {
                if (module_8B4286.isToggled()) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)ClientSideTime.invoke41.field435(), (long)-8739232905180503357L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onRender2D(class_332 class_3322, float f, int n) {
        long l = a ^ 0x6204CA91B07DL;
        int n2 = n;
        class_332 class_3323 = class_3322;
        Stage stage = Stage.getStage(n2);
        long unused0 = 0x6EE95744FEFC2A5EL ^ l;
        class_10209.method_64146().method_15396("rusherhack_render2d_" + stage.name());
        class_3323.method_51448().pushMatrix();
        EventRender2D eventRender2D = new EventRender2D(class_3323, f);
        RusherhackImpl49.invoke132.post((Event)eventRender2D, (Stage)((Object)((Event)((Object)stage))));
        class_3323.method_51448().popMatrix();
        class_10209.method_64146().method_15407();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean onRenderEntity(class_1297 object, class_10017 class_100172, double d, double d2, double d3, class_4587 class_45872, class_11659 class_116592, CallbackInfo callbackInfo, int n) {
        boolean bl;
        long l;
        block28: {
            block29: {
                Object object2;
                String[] stringArray;
                block27: {
                    int n2;
                    int n3;
                    block25: {
                        block26: {
                            float f;
                            float f2;
                            Object object3;
                            block31: {
                                block24: {
                                    class_10017 class_100173;
                                    block23: {
                                        float f3;
                                        block30: {
                                            block22: {
                                                class_10017 class_100174;
                                                block21: {
                                                    l = a ^ 0x3BAE2A9D7C8FL;
                                                    stringArray = MixinHelper.string5();
                                                    object3 = object;
                                                    try {
                                                        try {
                                                            class_100174 = class_100172;
                                                            if (stringArray != null) break block21;
                                                            if (!(class_100174 instanceof class_10042)) break block22;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw MixinHelper.a(matchException);
                                                        }
                                                        class_100174 = class_100172;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw MixinHelper.a(matchException);
                                                    }
                                                }
                                                class_10042 class_100422 = (class_10042)class_100174;
                                                f3 = class_100422.field_53447;
                                                break block30;
                                            }
                                            f3 = 0.0f;
                                        }
                                        f2 = f3;
                                        try {
                                            try {
                                                class_100173 = class_100172;
                                                if (stringArray != null) break block23;
                                                if (!(class_100173 instanceof ExtEntityRenderState)) break block24;
                                            }
                                            catch (MatchException matchException) {
                                                throw MixinHelper.a(matchException);
                                            }
                                            class_100173 = class_100172;
                                        }
                                        catch (MatchException matchException) {
                                            throw MixinHelper.a(matchException);
                                        }
                                    }
                                    object = (ExtEntityRenderState)((Object)class_100173);
                                    f = object.rusherhack$getPartialTick();
                                    break block31;
                                }
                                f = 0.0f;
                            }
                            float f4 = f;
                            object = new EventRenderEntity((class_1297)object3, class_100172, d, d2, d3, f2, f4, class_45872, class_116592, class_100172.field_61820);
                            try {
                                try {
                                    RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
                                    n3 = n;
                                    n2 = -1;
                                    if (stringArray != null) break block25;
                                    if (n3 != n2) break block26;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                object2 = object;
                                field631 = object3;
                                break block27;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                        }
                        n3 = n;
                        n2 = 2 ^ 3;
                    }
                    try {
                        if (n3 == n2) {
                            field631 = null;
                        }
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    object2 = object;
                }
                try {
                    try {
                        bl = ((EventCancellable)object2).isCancelled();
                        if (stringArray != null) break block28;
                        if (!bl) break block29;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    MixinHelper.c("\u00c1", (Object)callbackInfo, (long)7891941083255979264L, (long)l);
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl = ((EventRenderEntity)object).shouldRenderModel();
        }
        try {
            if (Setting.string87()) return bl;
            MixinHelper.c("s", (Object)new String[1], (long)7898488604911059765L, (long)l);
            return bl;
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onInteract(class_1657 object, class_1297 class_12972, class_3966 object2, class_1268 class_12682, CallbackInfoReturnable<class_1269> callbackInfoReturnable, int n) {
        block29: {
            CallbackInfoReturnable<class_1269> callbackInfoReturnable2;
            long l;
            block34: {
                class_1269 class_12692;
                CallbackInfoReturnable<class_1269> callbackInfoReturnable3;
                Object object3;
                EventInteract eventInteract;
                block30: {
                    block31: {
                        class_1269 class_12693;
                        CallbackInfoReturnable<class_1269> callbackInfoReturnable4;
                        block32: {
                            int n2;
                            int n3;
                            String[] stringArray;
                            block28: {
                                block26: {
                                    block27: {
                                        Object object4;
                                        EventInteract$Action eventInteract$Action;
                                        boolean bl;
                                        class_1268 class_12683;
                                        class_1297 class_12973;
                                        EventInteract eventInteract2;
                                        EventInteract eventInteract3;
                                        l = a ^ 0x2C6CDC05FFA9L;
                                        stringArray = MixinHelper.string5();
                                        class_1657 class_16572 = object;
                                        object = object2;
                                        object2 = class_16572;
                                        try {
                                            EventInteract eventInteract4;
                                            eventInteract3 = eventInteract4;
                                            eventInteract2 = eventInteract4;
                                            class_12973 = class_12972;
                                            class_12683 = class_12682;
                                            bl = ((class_1657)object2).method_21823();
                                            if (object == null) {
                                                eventInteract$Action = EventInteract$Action.INTERACT;
                                                object4 = object;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw MixinHelper.a(matchException);
                                        }
                                        eventInteract$Action = EventInteract$Action.INTERACT_AT;
                                        object4 = object;
                                        eventInteract3(class_12973, class_12683, bl, eventInteract$Action, (class_3966)object4);
                                        eventInteract = eventInteract2;
                                        try {
                                            try {
                                                RusherhackImpl49.invoke132.post((Event)eventInteract, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
                                                n3 = eventInteract.isCancelled();
                                                if (stringArray != null) break block26;
                                                if (n3 == 0) break block27;
                                            }
                                            catch (MatchException matchException) {
                                                throw MixinHelper.a(matchException);
                                            }
                                            CallbackInfoReturnable<class_1269> callbackInfoReturnable5 = callbackInfoReturnable;
                                            MixinHelper.c("\u00c1", callbackInfoReturnable5, (Object)class_1269.field_5814, (long)-1277821929080698305L, (long)l);
                                            MixinHelper.c("\u00c1", callbackInfoReturnable5, (long)-1271011301808707781L, (long)l);
                                            return;
                                        }
                                        catch (MatchException matchException) {
                                            throw MixinHelper.a(matchException);
                                        }
                                    }
                                    n3 = n;
                                }
                                try {
                                    try {
                                        n2 = -1;
                                        if (stringArray != null) break block28;
                                        if (n3 == n2) {
                                        }
                                        break block29;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.a(matchException);
                                    }
                                    n3 = eventInteract.isUsingSecondaryAction() ? 1 : 0;
                                    n2 = ((class_1657)object2).method_21823() ? 1 : 0;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            if (n3 == n2) break block29;
                                            object3 = object;
                                            if (stringArray != null) break block30;
                                        }
                                        catch (MatchException matchException) {
                                            throw MixinHelper.a(matchException);
                                        }
                                        if (object3 == null) {
                                        }
                                        break block31;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.a(matchException);
                                    }
                                    Globals.mc.field_1724.field_3944.method_52787(class_2824.method_34207(class_12972, eventInteract.isUsingSecondaryAction(), (class_1268)((Object)((class_1297)((Object)class_12682)))));
                                    callbackInfoReturnable4 = callbackInfoReturnable;
                                    if (Globals.mc.field_1761.method_2920() == class_1934.field_9219) {
                                    }
                                    break block32;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                class_12693 = class_1269.field_5811;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                        }
                        class_12693 = ((class_1657)object2).method_7287(class_12972, (class_1268)((Object)((class_1297)((Object)class_12682))));
                        MixinHelper.c("\u00c1", callbackInfoReturnable4, (Object)class_12693, (long)-1277821929080698305L, (long)l);
                        callbackInfoReturnable2 = callbackInfoReturnable;
                        break block34;
                    }
                    object3 = object;
                }
                object = ((class_239)object3).method_17784().method_1023(class_12972.method_23317(), class_12972.method_23318(), class_12972.method_23321());
                try {
                    Globals.mc.field_1724.field_3944.method_52787(class_2824.method_34208(class_12972, eventInteract.isUsingSecondaryAction(), class_12682, (class_243)((Object)((class_1297)((Object)((class_1268)((Object)((class_243)object))))))));
                    callbackInfoReturnable3 = callbackInfoReturnable;
                    if (Globals.mc.field_1761.method_2920() == class_1934.field_9219) {
                        class_12692 = class_1269.field_5811;
                    }
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                class_12692 = class_12972.method_5664((class_1657)object2, (class_243)object, (class_1268)((Object)((class_1657)((Object)((class_243)((Object)class_12682))))));
                MixinHelper.c("\u00c1", callbackInfoReturnable3, (Object)class_12692, (long)-1277821929080698305L, (long)l);
                callbackInfoReturnable2 = callbackInfoReturnable;
            }
            MixinHelper.c("\u00c1", callbackInfoReturnable2, (long)-1271011301808707781L, (long)l);
            return;
        }
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Vector4fc getGlintColorModulator(Vector4fc object, String string) {
        int n;
        block15: {
            block16: {
                Object object2;
                String[] stringArray;
                long l;
                block14: {
                    RainbowEnchant module_0FEF57;
                    block13: {
                        l = a ^ 0x1EBF6819BFC2L;
                        stringArray = MixinHelper.string5();
                        var0_1 = object2;
                        object2 = object;
                        try {
                            module_0FEF57 = RainbowEnchant.field79;
                            if (stringArray == null) {
                                if (module_0FEF57 == null) return object2;
                            }
                            break block13;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        module_0FEF57 = RainbowEnchant.field79;
                    }
                    try {
                        try {
                            if (!module_0FEF57.isToggled()) return object2;
                            v2 = var0_1;
                            if (stringArray != null) break block14;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (v2 == null) return object2;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    v2 = var0_1;
                }
                try {
                    try {
                        long unused0 = 0x7FD5CC72A006E737L ^ l;
                        n = v2.contains(BlockReference.$("<enc:ac94285>"));
                        if (stringArray != null) break block15;
                        if (n != 0) break block16;
                        return object2;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            n = RainbowEnchant.r.getValueRGB();
        }
        float[] fArray = ColorUtils.getRGBA(n);
        try {
            if (!((Boolean)RainbowEnchant.string56.getValue()).booleanValue()) return new Vector4f((1.0f + fArray[5 >> 3]) * 0.5f, (1.0f + fArray[5 >> 2]) * 0.5f, (1.0f + fArray[2]) * 0.5f, fArray[3]);
            return new Vector4f(0.35f + fArray[2 & 5] * 1.65f, 0.35f + fArray[4 ^ 5] * 1.65f, 0.35f + fArray[2] * 1.65f, fArray[3]);
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onRenderHotbarItem(class_332 class_3322, int n, int n2, float f, class_1799 class_17992, CallbackInfo callbackInfo, int n3) {
        long l = a ^ 0x69B40B85B41EL;
        int n4 = n;
        class_332 class_3323 = class_3322;
        Event$2 c_6180E0 = new Event$2(class_3323, n4, n2, f, class_17992);
        RusherhackImpl49.invoke132.post((Event)c_6180E0, (Stage)((Object)((Event)((Object)Stage.getStage(n3)))));
    }

    public static class_2561 onRenderEntityNametag(class_1297 object, class_2561 object2, class_4587 class_45872, class_11659 class_116592, int n, CallbackInfo callbackInfo, int n2) {
        Object object3;
        long l;
        block7: {
            block8: {
                l = a ^ 0x5546851DD742L;
                CallSite callSite = MixinHelper.c("s", (long)-4158332109074129949L, (long)l);
                class_1297 class_12972 = object;
                object = object2;
                object2 = class_12972;
                try {
                    if (object2 == null) {
                        return object;
                    }
                }
                catch (MatchException matchException) {
                    throw MixinHelper.c("s", (Object)matchException, (long)-4129659101279177236L, (long)l);
                }
                object = new EventRenderEntity$Nametag((class_1297)object2, (class_2561)object, class_45872, class_116592, n);
                try {
                    try {
                        MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)-4154113125035822650L, (long)l), (Object)object, (Object)MixinHelper.c("s", (int)n2, (long)-4110091434917093004L, (long)l), (long)-4139928185845104198L, (long)l);
                        object3 = object;
                        if (callSite != null) break block7;
                        if (MixinHelper.c("\u00c1", (Object)object3, (long)-4140179978408729350L, (long)l) == false) break block8;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.c("s", (Object)matchException, (long)-4129659101279177236L, (long)l);
                    }
                    MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-4158897841298204979L, (long)l);
                }
                catch (MatchException matchException) {
                    throw MixinHelper.c("s", (Object)matchException, (long)-4129659101279177236L, (long)l);
                }
            }
            object3 = object;
        }
        return MixinHelper.c("\u00c1", (Object)object3, (long)-4154964272301745582L, (long)l);
    }

    public static class_1297 getCameraEntityForPick(class_310 class_3102) {
        block12: {
            boolean bl;
            block13: {
                Freecam module_E42AA4;
                String[] stringArray;
                block11: {
                    long l = a ^ 0x22161A753E3DL;
                    stringArray = MixinHelper.string5();
                    try {
                        module_E42AA4 = Freecam.field626;
                        if (stringArray != null) break block11;
                        if (module_E42AA4 != null) {
                        }
                        break block12;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_E42AA4 = Freecam.field626;
                }
                try {
                    try {
                        bl = module_E42AA4.isToggled();
                        if (stringArray != null) break block13;
                        if (bl) {
                        }
                        break block12;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = Freecam.field626.invoke10();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    return class_3102.field_1724;
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        return class_3102.method_1560();
    }

    public static void loadWorld(boolean bl) {
        Stage stage;
        EventLoadWorld eventLoadWorld;
        EventBus eventBus;
        long l = a ^ 0x38C2836BF226L;
        try {
            eventBus = RusherhackImpl49.invoke132;
            eventLoadWorld = new EventLoadWorld();
            if (bl) {
                stage = Stage.PRE;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        stage = Stage.POST;
        eventBus.post((Event)eventLoadWorld, (Stage)((Object)((Event)((Object)stage))));
    }

    public static void getPlayerSkin(CallbackInfoReturnable<class_8685> object, class_742 callbackInfoReturnable, class_640 class_6402) {
        long l = a ^ 0x509301BC9394L;
        CallbackInfoReturnable<class_8685> callbackInfoReturnable2 = object;
        object = callbackInfoReturnable;
        callbackInfoReturnable = callbackInfoReturnable2;
        if (class_6402 != null) {
            object = new EventImpl4((class_8685)((Object)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-9052629498432140536L, (long)l)), (class_742)object, class_6402);
            try {
                RusherhackImpl49.invoke132.post((Event)object);
                if (((EventImpl4)object).field624()) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((EventImpl4)object).invoke99(), (long)-9045128806258858494L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onCompleteUsingItem(class_1309 object, class_1799 class_94732, int n) {
        long l = a ^ 0x3A810C6F7D01L;
        class_1309 class_13092 = object;
        object = class_94732;
        class_94732 = class_13092;
        object = new EventImpl12((class_1309)class_94732, (class_1799)object);
        MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)7789767035331877765L, (long)l), (Object)object, (Object)MixinHelper.c("s", (int)n, (long)7833284062500784951L, (long)l), (long)7840603090840579065L, (long)l);
    }

    /*
     * Exception decompiling
     */
    public static double getEntityReach(double var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 4[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static boolean shouldRenderString(class_338.class_12233 object, class_332 object2, class_327 class_3272, class_5481 class_54812, int n, int n2, int n3, class_303.class_7590 class_75902) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x1996B302E97L;
                class_338.class_12233 class_122332 = object;
                object = object2;
                object2 = class_122332;
                object = new EventCancellable$3((class_338.class_12233)object2, (class_332)object, class_54812, class_75902, n, n2, n3);
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        RusherhackImpl49.invoke132.post((Event)object);
                        bl = ((EventCancellable)object).isCancelled();
                        if (stringArray != null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static class_1297 getEntityRenderStateEntity(class_10017 object) {
        class_638 class_6384;
        block9: {
            Object object2;
            String[] stringArray;
            block8: {
                long l = a ^ 0x1F4AE3EF36FEL;
                stringArray = MixinHelper.string5();
                Object object3 = object;
                try {
                    try {
                        object2 = object3;
                        if (stringArray != null) break block8;
                        if (!(object2 instanceof ExtEntityRenderState)) return null;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    object2 = object3;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object = (ExtEntityRenderState)object2;
            try {
                try {
                    class_6384 = Globals.mc.field_1687;
                    if (stringArray != null) return class_6384.method_8469(object.rusherhack$getEntityId());
                    if (class_6384 != null) break block9;
                    return null;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        class_6384 = Globals.mc.field_1687;
        return class_6384.method_8469(object.rusherhack$getEntityId());
    }

    public static void shouldRenderBlockFace(class_2680 callbackInfoReturnable, CallbackInfoReturnable<Boolean> callbackInfoReturnable2) {
        block8: {
            Xray module_A93C6F;
            long l;
            block9: {
                l = a ^ 0x7BA34D19108BL;
                String[] stringArray = MixinHelper.string5();
                CallbackInfoReturnable<Boolean> callbackInfoReturnable3 = callbackInfoReturnable;
                callbackInfoReturnable = callbackInfoReturnable2;
                callbackInfoReturnable2 = callbackInfoReturnable3;
                try {
                    try {
                        if (!string151) break block8;
                        module_A93C6F = Xray.field171;
                        if (stringArray != null) break block9;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    if (module_A93C6F != null) {
                    }
                    break block8;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                module_A93C6F = Xray.field171;
            }
            try {
                if (module_A93C6F.isToggled()) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)Xray.field171.field198(callbackInfoReturnable2.method_26204()), (long)100790540176205085L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onApplyItemTransforms(class_4587 object, class_1306 object2, boolean bl, CallbackInfo callbackInfo) {
        long l = a ^ 0x35C6DD5971DBL;
        class_4587 class_45872 = object;
        object = object2;
        object2 = class_45872;
        object = new Event$3((class_4587)object2, (class_1306)object, bl);
        RusherhackImpl49.invoke132.post((Event)object);
    }

    public static void onRenderScreenBackground(class_437 object, class_332 object2, CallbackInfo callbackInfo) {
        long l = a ^ 0x281764CEECC5L;
        class_437 class_4372 = object;
        object = object2;
        object2 = class_4372;
        object = new EventRenderScreen$Background((class_437)object2, (class_332)object);
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-157664318037742262L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void setBoatInput(class_10255 object, boolean bl, boolean bl2, CallbackInfo object2) {
        block17: {
            int n;
            long l;
            block20: {
                String[] stringArray;
                block19: {
                    block18: {
                        l = a ^ 0x6D77F6D051D3L;
                        stringArray = MixinHelper.string5();
                        Object object3 = object;
                        object = object2;
                        object2 = object3;
                        try {
                            if (string118) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        try {
                            try {
                                try {
                                    if (Globals.mc.field_1724 == null) break block17;
                                    n = ((class_1297)object2).equals(Globals.mc.field_1724.method_49694());
                                    if (stringArray != null) break block18;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                if (n == 0) break block17;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            n = BoatFly.field235.isToggled();
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    try {
                        try {
                            if (stringArray != null) break block19;
                            if (n == 0) break block17;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        n = ((Boolean)BoatFly.field235.field494.getValue()).booleanValue() ? 1 : 0;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                try {
                    try {
                        if (stringArray != null) break block20;
                        if (n == 0) break block17;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    n = 3 >> 1;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            string118 = n;
            boolean bl3 = 3 >> 2;
            ((class_10255)object2).method_64487((3 ^ 3) != 0, bl3, bl, bl2);
            string118 = bl3;
            MixinHelper.c("\u00c1", (Object)object, (long)4672933505318359132L, (long)l);
        }
    }

    public static void getSwingSpeed(class_1309 callbackInfoReturnable, CallbackInfoReturnable<Integer> callbackInfoReturnable2) {
        block19: {
            CallbackInfoReturnable<Integer> callbackInfoReturnable3;
            long l;
            block22: {
                Object object;
                block21: {
                    boolean bl;
                    String[] stringArray;
                    block20: {
                        CallbackInfoReturnable<Integer> callbackInfoReturnable4;
                        block18: {
                            l = a ^ 0x49A2B761C4B6L;
                            stringArray = MixinHelper.string5();
                            CallbackInfoReturnable<Integer> callbackInfoReturnable5 = callbackInfoReturnable;
                            callbackInfoReturnable = callbackInfoReturnable2;
                            callbackInfoReturnable2 = callbackInfoReturnable5;
                            try {
                                callbackInfoReturnable4 = callbackInfoReturnable2;
                                if (stringArray != null) break block18;
                                if (callbackInfoReturnable4 == null) break block19;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            callbackInfoReturnable4 = callbackInfoReturnable2;
                        }
                        try {
                            try {
                                try {
                                    bl = callbackInfoReturnable4.equals((Object)Globals.mc.field_1724);
                                    if (stringArray != null) break block20;
                                    if (bl) {
                                    }
                                    break block19;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                object = Swing.field397;
                                if (stringArray == null) {
                                }
                                break block21;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            bl = ((ToggleableModule)object).isToggled();
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    try {
                        try {
                            if (!bl) break block19;
                            callbackInfoReturnable3 = callbackInfoReturnable;
                            if (stringArray != null) break block22;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        object = MixinHelper.c("\u00c1", callbackInfoReturnable3, (long)-3063432502478136278L, (long)l);
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                if (object == null) break block19;
                callbackInfoReturnable3 = callbackInfoReturnable;
            }
            MixinHelper.c("\u00c1", callbackInfoReturnable3, (Object)((int)((float)((Integer)((Object)MixinHelper.c("\u00c1", callbackInfoReturnable3, (long)-3063432502478136278L, (long)l))).intValue() / ((Float)Swing.field397.field212.getValue()).floatValue())), (long)-3072820025295048416L, (long)l);
        }
    }

    public static void onRenderPanorama(class_332 object, CallbackInfo callbackInfo) {
        long l = a ^ 0x2FF0DE43699EL;
        class_332 class_3322 = object;
        object = new EventCancellableImpl4(class_3322);
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)8688810120262887441L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void getPigInput(class_1452 object, CallbackInfoReturnable<class_243> callbackInfoReturnable) {
        block14: {
            boolean bl;
            long l;
            block13: {
                String[] stringArray;
                block11: {
                    block12: {
                        block10: {
                            l = a ^ 0x58B5461D91CFL;
                            stringArray = MixinHelper.string5();
                            class_1452 class_14522 = object;
                            try {
                                try {
                                    if (Globals.mc.field_1724 == null) break block10;
                                    bl = class_14522.equals(Globals.mc.field_1724.method_5854());
                                    if (stringArray != null) break block11;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                if (bl) break block12;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                        }
                        return;
                    }
                    bl = EntityControl.field351.isToggled();
                }
                try {
                    try {
                        if (stringArray != null) break block13;
                        if (bl) {
                        }
                        break block14;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = (Boolean)EntityControl.field351.field59.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            if (bl) {
                object = PlayerUtils.getInput();
                MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)new class_243(((PlayerInput)object).x(), 0.0, ((PlayerInput)object).y()), (long)-9213741000631475111L, (long)l);
            }
        }
    }

    public static void sendChatCommand(String object, CallbackInfo callbackInfo, class_634 object2) {
        long l = a ^ 0x16A113B446A0L;
        String string = object;
        object = object2;
        object2 = string;
        object = new EventChatCommand((String)object2);
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)6317111657216706351L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onMouseScroll(long l, double d, double d2, CallbackInfo callbackInfo) {
        long l2 = a ^ 0xDD2BCD0BCB0L;
        EventMouse$Scroll eventMouse$Scroll = new EventMouse$Scroll(d, d2);
        try {
            RusherhackImpl49.invoke132.post(eventMouse$Scroll);
            if (eventMouse$Scroll.isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-5928152290580660929L, (long)l2);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void getTabListPlayers(CallbackInfoReturnable<List<class_640>> object, Comparator<class_640> comparator) {
        long l = a ^ 0x45C43FAD5A77L;
        CallbackInfoReturnable<List<class_640>> callbackInfoReturnable = object;
        object = comparator;
        comparator = callbackInfoReturnable;
        try {
            if (ExtraTab.v.isToggled()) {
                MixinHelper.c("\u00c1", comparator, ExtraTab.v.string60(Globals.mc.field_1724.field_3944.method_45732().stream().sorted((Comparator)object).toList()), (long)5447712952387399649L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void addParticle(class_703 class_7032, double d, double d2, double d3, CallbackInfo object) {
        long l = a ^ 0x172594D2D82BL;
        class_703 class_7033 = class_7032;
        class_7032 = object;
        object = class_7033;
        Render$27 c_E4FEAC = new Render$27((class_703)object, d, d2, d3);
        try {
            RusherhackImpl49.invoke132.post(c_E4FEAC);
            if (c_E4FEAC.isCancelled()) {
                MixinHelper.c("\u00c1", (Object)class_7032, (long)-3953630432368059996L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void isKeyMappingDown(CallbackInfoReturnable<Boolean> object, class_304 callbackInfoReturnable) {
        long l = a ^ 0x17CC6F26DBECL;
        CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = object;
        object = callbackInfoReturnable;
        callbackInfoReturnable = callbackInfoReturnable2;
        object = new Game((class_304)object, (Boolean)((Object)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-3880169729312128144L, (long)l)));
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((Game)object).string113() != MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-3884606080951918534L, (long)l)) {
                MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((Game)object).string113(), (long)-3890696552325058950L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void getPigPassenger(class_1452 callbackInfoReturnable, CallbackInfoReturnable<class_1309> callbackInfoReturnable2) {
        block16: {
            boolean bl;
            long l;
            block15: {
                String[] stringArray;
                block13: {
                    block14: {
                        block12: {
                            l = a ^ 0x7040D28D8061L;
                            stringArray = MixinHelper.string5();
                            CallbackInfoReturnable<class_1309> callbackInfoReturnable3 = callbackInfoReturnable;
                            callbackInfoReturnable = callbackInfoReturnable2;
                            callbackInfoReturnable2 = callbackInfoReturnable3;
                            try {
                                try {
                                    if (Globals.mc.field_1724 == null) break block12;
                                    bl = callbackInfoReturnable2.equals((Object)Globals.mc.field_1724.method_5854());
                                    if (stringArray != null) break block13;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                if (bl) break block14;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                        }
                        return;
                    }
                    bl = EntityControl.field351.isToggled();
                }
                try {
                    try {
                        if (stringArray != null) break block15;
                        if (bl) {
                        }
                        break block16;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = (Boolean)EntityControl.field351.field59.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)Globals.mc.field_1724, (long)-7958951713296566793L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void mayInteractWithInventoryArmorSlot(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block9: {
            boolean bl;
            long l;
            block8: {
                l = a ^ 0x5B95E11847AAL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        bl = XCarry.string156.isToggled();
                        if (stringArray != null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = (Boolean)XCarry.string156.field427.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((3 & 5) != 0), (long)6216995264317452860L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void getFramerateLimit(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        block13: {
            boolean bl;
            long l;
            block15: {
                LagReducer module_8F57E9;
                String[] stringArray;
                block14: {
                    l = a ^ 0x54BEA23CB4C8L;
                    stringArray = MixinHelper.string5();
                    try {
                        try {
                            if (!string151) break block13;
                            module_8F57E9 = LagReducer.field254;
                            if (stringArray != null) break block14;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (module_8F57E9 != null) {
                        }
                        break block13;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_8F57E9 = LagReducer.field254;
                }
                try {
                    try {
                        bl = module_8F57E9.isToggled();
                        if (stringArray != null) break block15;
                        if (bl) {
                        }
                        break block13;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = Globals.mc.method_1569();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (!bl) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((Integer)LagReducer.method31.getValue()), (long)-6546761149465394850L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void getBlockShadeBrightness(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        block8: {
            Xray module_A93C6F;
            long l;
            block9: {
                l = a ^ 0x279B8E3A020BL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        if (!string151) break block8;
                        module_A93C6F = Xray.field171;
                        if (stringArray != null) break block9;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    if (module_A93C6F != null) {
                    }
                    break block8;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                module_A93C6F = Xray.field171;
            }
            try {
                if (module_A93C6F.isToggled()) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)Float.valueOf(1.0f), (long)1433913033705338781L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static boolean isUsingNoSlowItems() {
        long l = a ^ 0x46496CEA260CL;
        return NoSlow.invoke135.field172();
    }

    public static boolean onRenderScreen(class_437 object, class_332 object2, CallbackInfoReturnable<Integer> callbackInfoReturnable, CallbackInfoReturnable<Integer> callbackInfoReturnable2, float f, int n) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x14B97D691A4CL;
                class_437 class_4372 = object;
                object = object2;
                object2 = class_4372;
                object = new EventRenderScreen((class_437)object2, (class_332)object, (int)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)843727479595904146L, (long)l), (int)MixinHelper.c("\u00c1", callbackInfoReturnable2, (long)843727479595904146L, (long)l), f);
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
                        Object object3 = object;
                        MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((EventRenderScreen)object).getMouseX(), (long)838086711192596442L, (long)l);
                        MixinHelper.c("\u00c1", callbackInfoReturnable2, (Object)((EventRenderScreen)object3).getMouseY(), (long)838086711192596442L, (long)l);
                        bl = ((EventCancellable)object3).isCancelled();
                        if (stringArray != null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return 3 >> 1;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static void onRenderBlock(class_2680 class_26802, CallbackInfo object) {
        block13: {
            boolean bl;
            long l;
            block15: {
                Xray module_A93C6F;
                String[] stringArray;
                block14: {
                    l = a ^ 0x233E9B9C6FF7L;
                    stringArray = MixinHelper.string5();
                    class_2680 class_26803 = class_26802;
                    class_26802 = object;
                    object = class_26803;
                    try {
                        try {
                            if (!string151) break block13;
                            module_A93C6F = Xray.field171;
                            if (stringArray != null) break block14;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (module_A93C6F != null) {
                        }
                        break block13;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_A93C6F = Xray.field171;
                }
                try {
                    try {
                        bl = module_A93C6F.isToggled();
                        if (stringArray != null) break block15;
                        if (bl) {
                        }
                        break block13;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = Xray.field171.field198(((class_4970.class_4971)object).method_26204());
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (!bl) {
                    MixinHelper.c("\u00c1", (Object)class_26802, (long)9150705359122968184L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onTurn(class_1297 class_12972, double d, double d2, CallbackInfo object) {
        long l = a ^ 0x6015D74C9807L;
        class_1297 class_12973 = class_12972;
        class_12972 = object;
        object = class_12973;
        try {
            if (!((class_1297)object).equals(Globals.mc.field_1724)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        EventCancellableImpl18 c_EA0288 = new EventCancellableImpl18((class_1297)object, d, d2);
        try {
            RusherhackImpl49.invoke132.post(c_EA0288);
            if (c_EA0288.isCancelled()) {
                MixinHelper.c("\u00c1", (Object)class_12972, (long)-8571030542922196600L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void getItemTooltip(class_1799 object, CallbackInfoReturnable<List<class_2561>> callbackInfoReturnable) {
        long l = a ^ 0x169C492A3AB1L;
        Object object2 = object;
        object = new EventImpl6((class_1799)object2, new ArrayList<class_2561>((Collection)((Object)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)3133343570621915693L, (long)l))));
        RusherhackImpl49.invoke132.post((Event)object);
        MixinHelper.c("\u00c1", callbackInfoReturnable, ((EventImpl6)object).field208(), (long)3124505597334982439L, (long)l);
    }

    public static class_327 getChatFont(class_327 class_3272) {
        long l = a ^ 0x6942E3FFE649L;
        return ExtraChat.field63.decrypt4(class_3272);
    }

    public static void onUpdateLightmapTexture(Vector3f object) {
        long l = a ^ 0x6E27141940B9L;
        Vector3f vector3f = object;
        if (string51) {
            object = Environment.field552.field319.getValue();
            Vector3f vector3f2 = vector3f;
            Object object2 = object;
            vector3f.x = (float)((Color)object2).getRed() / 255.0f;
            vector3f2.y = (float)((Color)object2).getGreen() / 255.0f;
            vector3f2.z = (float)((Color)object).getBlue() / 255.0f;
        }
    }

    public static boolean shouldCancelItemFramePart(int n) {
        EventRenderEntity$ItemFrameParts$Part eventRenderEntity$ItemFrameParts$Part;
        long l = a ^ 0x3F0612522E29L;
        int n2 = n;
        try {
            if (n2 == 0) {
                eventRenderEntity$ItemFrameParts$Part = EventRenderEntity$ItemFrameParts$Part.ENTITY;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        eventRenderEntity$ItemFrameParts$Part = EventRenderEntity$ItemFrameParts$Part.ITEM;
        Object object = eventRenderEntity$ItemFrameParts$Part;
        object = new EventRenderEntity$ItemFrameParts((EventRenderEntity$ItemFrameParts$Part)((Object)object));
        RusherhackImpl49.invoke132.post((Event)object);
        return ((EventCancellable)object).isCancelled();
    }

    public static void postGameStart() {
        long l = a ^ 0x4E2B57D78024L;
        RusherhackImpl49.invoke97();
        string151 = 4 ^ 5;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void onBoatScale(class_4587 class_45872) {
        block5: {
            BoatFly module_7C0FA7;
            block4: {
                long l = a ^ 0x642E961A8254L;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        module_7C0FA7 = BoatFly.field235;
                        if (stringArray != null) break block4;
                        if (!module_7C0FA7.isToggled()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_7C0FA7 = BoatFly.field235;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            module_7C0FA7.field362(class_45872);
        }
    }

    public static void forcePlaceItemHook(class_746 object, class_1268 object2) {
        block14: {
            ForcePlace module_3A39C1;
            block15: {
                block13: {
                    boolean bl;
                    block12: {
                        long l = a ^ 0x7895DB24428DL;
                        String[] stringArray = MixinHelper.string5();
                        class_746 class_7462 = object;
                        object = object2;
                        object2 = class_7462;
                        try {
                            try {
                                try {
                                    bl = ((class_1297)object2).equals(Globals.mc.field_1724);
                                    if (stringArray != null) break block12;
                                    if (bl) {
                                    }
                                    break block13;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                module_3A39C1 = ForcePlace.field30;
                                if (stringArray == null) {
                                }
                                break block14;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            bl = module_3A39C1.isToggled();
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    if (bl) break block15;
                }
                return;
            }
            module_3A39C1 = ForcePlace.field30;
        }
        module_3A39C1.field403 = ((class_1309)object2).method_5998((class_1268)((Object)object)).method_7909();
    }

    public static void onEntityAdd(int n, class_1297 class_12972, CallbackInfo callbackInfo, int n2) {
        long l = a ^ 0x7DFC8CE994DDL;
        Object object = class_12972;
        int n3 = n;
        object = new EventEntity$Add((class_1297)object);
        try {
            RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n2)))));
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-8802416551115598510L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static void getBlockSpeedFactor(class_2248 object, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        long l = a ^ 0x72A71D6A101L;
        class_2248 class_22482 = object;
        object = new EventImpl(class_22482, ((Float)((Object)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-5707240682384459363L, (long)l))).floatValue());
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventImpl)object).A() != MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-5695914305619856744L, (long)l)) {
                MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)Float.valueOf(((EventImpl)object).A()), (long)-5698063982307076969L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static class_437 onSetScreen(class_437 object, CallbackInfo callbackInfo, int n) {
        Object object2;
        block4: {
            block5: {
                long l = a ^ 0x5B0DF98568B6L;
                class_437 class_4372 = object;
                object = new EventScreen$Change(Globals.mc.field_1755, class_4372);
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
                        object2 = object;
                        if (stringArray != null) break block4;
                        if (!((EventCancellable)object2).isCancelled()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    MixinHelper.c("\u00c1", (Object)callbackInfo, (long)8772077737349261625L, (long)l);
                    return null;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object2 = object;
        }
        return ((EventScreen$Change)object2).getTo();
    }

    public static void initOptions(class_315 class_3152) {
        long l = a ^ 0x7DFC541293C5L;
        long unused0 = 0x41B72F74BE77E5AFL ^ l;
        ((IMixinOptions)((Object)class_3152)).setFov(new class_7172<Integer>(RenderImpl4.invoke117("<enc:65cae15a>"), class_7172.method_42399(), (var0, var1_1) -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        }, new class_7172.class_7174((int)MixinHelper.b("d", (int)2748, (long)(0x6EA2AB56C9E863EEL ^ l)), (int)MixinHelper.b("d", (int)9619, (long)(0x5EB3789593E2CCC6L ^ l))), Codec.DOUBLE.xmap(d -> {
            long l = a ^ 0x33FCC6FE1C45L;
            return (int)(d * 40.0 + 70.0);
        }, n -> {
            long l = a ^ 0x52AB91A3C867L;
            return ((double)n.intValue() - 70.0) / 40.0;
        }), (int)MixinHelper.b("d", (int)25323, (long)(0xD61F42CFDA98BBAL ^ l)), n -> {
            long l = a ^ 0x46AE7ACF34C7L;
            class_310.method_1551().field_1769.method_3292();
        }));
    }

    public static void onMousePress(long l, int n, int n2, int n3, CallbackInfo callbackInfo, int n4) {
        long l2 = a ^ 0x6BBD2812D2CBL;
        int n5 = n;
        n = n4;
        n4 = n5;
        EventMouse$Key eventMouse$Key = new EventMouse$Key(n4, n2, n3);
        try {
            RusherhackImpl49.invoke132.post((Event)eventMouse$Key, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
            if (eventMouse$Key.isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-4341014254203759804L, (long)l2);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static class_11659 onRenderEntityMain(class_1297 object, class_10017 object2, class_4587 class_45872, class_11659 class_116592) {
        class_11659 class_116593;
        block17: {
            block18: {
                float f;
                Object object3;
                float f2;
                String[] stringArray;
                block20: {
                    block16: {
                        Object object4;
                        block15: {
                            float f3;
                            block19: {
                                block14: {
                                    Object object5;
                                    block13: {
                                        long l = a ^ 0x7F35EA18F834L;
                                        stringArray = MixinHelper.string5();
                                        class_1297 class_12972 = object;
                                        object = object2;
                                        object2 = class_12972;
                                        try {
                                            try {
                                                object5 = object;
                                                if (stringArray != null) break block13;
                                                if (!(object5 instanceof class_10042)) break block14;
                                            }
                                            catch (MatchException matchException) {
                                                throw MixinHelper.a(matchException);
                                            }
                                            object5 = object;
                                        }
                                        catch (MatchException matchException) {
                                            throw MixinHelper.a(matchException);
                                        }
                                    }
                                    class_10042 class_100422 = (class_10042)object5;
                                    f3 = class_100422.field_53447;
                                    break block19;
                                }
                                f3 = 0.0f;
                            }
                            f2 = f3;
                            try {
                                try {
                                    object4 = object;
                                    if (stringArray != null) break block15;
                                    if (!(object4 instanceof ExtEntityRenderState)) break block16;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                object4 = object;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                        }
                        object3 = (ExtEntityRenderState)object4;
                        f = object3.rusherhack$getPartialTick();
                        break block20;
                    }
                    f = 0.0f;
                }
                float f4 = f;
                Object object6 = object2;
                object3 = new EventRenderEntity((class_1297)object6, (class_10017)object, ((class_1297)object6).method_23317(), ((class_1297)object2).method_23318(), ((class_1297)object2).method_23321(), f2, f4, class_45872, class_116592, ((class_10017)object).field_61820);
                try {
                    try {
                        RusherhackImpl49.invoke132.post((Event)object3, (Stage)((Object)((Event)((Object)Stage.ON))));
                        class_116593 = ((EventRenderEntity)object3).getNodeCollector();
                        if (stringArray != null) break block17;
                        if (class_116593 != null) {
                        }
                        break block18;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return ((EventRenderEntity)object3).getNodeCollector();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            class_116593 = class_116592;
        }
        return class_116593;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void onRenderSignText(CallbackInfo callbackInfo) {
        block5: {
            NoRender module_6562B6;
            block4: {
                long l = a ^ 0xCB8B0D6F04BL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        module_6562B6 = NoRender.field166;
                        if (stringArray != null) break block4;
                        if (!module_6562B6.isToggled()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_6562B6 = NoRender.field166;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            module_6562B6.field397(callbackInfo);
        }
    }

    public static void isPlayerPushedByFluid(class_1657 object, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        long l = a ^ 0x7F640FE175B6L;
        class_1657 class_16572 = object;
        try {
            if (!class_16572.equals(Globals.mc.field_1724)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        object = new EventCancellableImpl10(Game$8.WATER);
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((3 ^ 3) != 0), (long)7231391979422367776L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float getLightmapBrightness(float f) {
        boolean bl;
        block8: {
            long l = a ^ 0x3A129C726FF6L;
            String[] stringArray = MixinHelper.string5();
            try {
                block9: {
                    try {
                        try {
                            try {
                                bl = FullBright.method48.isToggled();
                                if (stringArray != null) break block8;
                                if (!bl) break block9;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            bl = (Boolean)FullBright.method48.invoke138.getValue();
                            if (stringArray != null) break block8;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (!bl) return 1.0f;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                bl = Xray.field171.isToggled();
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        if (!bl) return f;
        return 1.0f;
    }

    public static void mayPlaceInShulkerSlot(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block7: {
            ToggleableModuleImpl2 module_A5BC58;
            long l;
            block6: {
                l = a ^ 0x413F2D253214L;
                String[] stringArray = MixinHelper.string5();
                try {
                    module_A5BC58 = ToggleableModuleImpl2.invoke122;
                    if (stringArray != null) break block6;
                    if (module_A5BC58 != null) {
                    }
                    break block7;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                module_A5BC58 = ToggleableModuleImpl2.invoke122;
            }
            try {
                if (module_A5BC58.isToggled()) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)(5 >> 2), (long)2592154644022036354L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onPushOutOfBlocks(class_746 object, CallbackInfo callbackInfo) {
        long l = a ^ 0x5AFDFA479F75L;
        class_746 class_7462 = object;
        try {
            if (!class_7462.equals(Globals.mc.field_1724)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        object = new EventCancellableImpl10(Game$8.BLOCK);
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-8178625117118374150L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void postChatEdited(class_342 class_3642) {
        class_364 class_3643;
        block9: {
            boolean bl;
            block8: {
                class_364 class_3644;
                long l = a ^ 0x42056D4FB595L;
                String[] stringArray = MixinHelper.string5();
                class_364 class_3645 = class_3642;
                class_437 class_4372 = Globals.mc.field_1755;
                try {
                    bl = class_4372 instanceof class_408;
                    if (stringArray == null) {
                        if (!bl) return;
                    }
                    break block8;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                class_3643 = class_3644 = class_4372.method_25399();
                try {
                    if (stringArray != null) break block9;
                    bl = class_3643 instanceof class_342;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            if (!bl) return;
            class_3643 = var0_3;
        }
        class_342 class_3422 = (class_342)class_3643;
        try {
            if (!class_3422.method_20315()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        RusherhackImpl49.field381.invoke11().field542().field531(class_3422);
    }

    public static void sendChatMessage(String object, CallbackInfo callbackInfo, class_634 class_6342) {
        block22: {
            CallSite callSite;
            String string;
            CallSite callSite2;
            long l;
            block17: {
                block18: {
                    block15: {
                        block16: {
                            l = a ^ 0x72F4C7D780F2L;
                            callSite2 = MixinHelper.c("s", (long)-7927877646421898157L, (long)l);
                            string = object;
                            try {
                                callSite = MixinHelper.c("Y", (long)-7991350249532792809L, (long)l);
                                if (callSite2 != null) break block15;
                                if (callSite == false) break block16;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.c("s", (Object)matchException, (long)-7998208911175720356L, (long)l);
                            }
                            return;
                        }
                        object = MixinHelper.c("\u00c1", (Object)MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)-7986883833825212652L, (long)l), (long)-7933043129969963071L, (long)l), (long)-7989059055318234410L, (long)l);
                        callSite = MixinHelper.c("\u00c1", string, (Object)object, (long)-7933772224063545273L, (long)l);
                    }
                    try {
                        try {
                            if (callSite2 != null) break block17;
                            if (callSite == false) break block18;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.c("s", (Object)matchException, (long)-7998208911175720356L, (long)l);
                        }
                        MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-7928437881079447171L, (long)l);
                        MixinHelper.c("\u00c1", (Object)MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)-7986883833825212652L, (long)l), (long)-7933043129969963071L, (long)l), (Object)MixinHelper.c("\u00c1", string, (int)MixinHelper.c("\u00c1", (Object)object, (long)-7980183135785477588L, (long)l), (long)-7993166510386776413L, (long)l), (4 ^ 5) != 0, (long)-7929282815790495198L, (long)l);
                        return;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.c("s", (Object)matchException, (long)-7998208911175720356L, (long)l);
                    }
                }
                callSite = MixinHelper.c("Y", (long)-7991350249532792809L, (long)l);
            }
            if (callSite == false) {
                Object object2;
                block21: {
                    block19: {
                        block20: {
                            object = new EventChatMessage(string);
                            try {
                                try {
                                    MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)-7932660091340593546L, (long)l), (Object)object, (long)-7930948129364910855L, (long)l);
                                    object2 = MixinHelper.c("\u00c1", (Object)object, (long)-7981777614391397558L, (long)l);
                                    if (callSite2 != null) break block19;
                                    if (object2 == false) break block20;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.c("s", (Object)matchException, (long)-7998208911175720356L, (long)l);
                                }
                                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-7928437881079447171L, (long)l);
                                return;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.c("s", (Object)matchException, (long)-7998208911175720356L, (long)l);
                            }
                        }
                        object2 = MixinHelper.c("\u00c1", (Object)MixinHelper.c("\u00c1", (Object)object, (long)-7928620071359794336L, (long)l), (Object)string, (long)-7997008328841929214L, (long)l);
                    }
                    try {
                        try {
                            if (callSite2 != null) break block21;
                            if (object2 != false) break block22;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.c("s", (Object)matchException, (long)-7998208911175720356L, (long)l);
                        }
                        object2 = 3 ^ 3;
                        MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-7928437881079447171L, (long)l);
                        MixinHelper.c("\u00a2", (2 ^ 3) != 0, (long)-7991350249532792809L, (long)l);
                        MixinHelper.c("\u00c1", (Object)class_6342, (Object)MixinHelper.c("\u00c1", (Object)object, (long)-7928620071359794336L, (long)l), (long)-7997214904023281096L, (long)l);
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.c("s", (Object)matchException, (long)-7998208911175720356L, (long)l);
                    }
                }
                MixinHelper.c("\u00a2", (boolean)object2, (long)-7991350249532792809L, (long)l);
            }
        }
    }

    public static int getBlockEntityViewDistance(int n) {
        int n2;
        block10: {
            block11: {
                long l = a ^ 0x16F886E03D25L;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        try {
                            try {
                                n2 = ESP.field183.isToggled();
                                if (stringArray != null) break block10;
                                if (n2 != 0) {
                                }
                                break block11;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            n2 = ((Boolean)ESP.field183.string27.getValue()).booleanValue() ? 1 : 0;
                            if (stringArray != null) break block10;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (n2 != 0) {
                        }
                        break block11;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return class_3532.method_15384((Double)ESP.field183.string6.getValue());
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            n2 = n;
        }
        return n2;
    }

    public static void updateMatrices(class_4184 object, Matrix4f matrix4f, Matrix4f matrix4f2, Matrix4f matrix4f3, class_4604 object2) {
        long l = a ^ 0x4F5F6A7C976DL;
        class_4184 class_41842 = object;
        object = object2;
        object2 = class_41842;
        Renderer3DImpl.invoke110.method51((class_4184)object2, matrix4f, matrix4f2, matrix4f3, (class_4604)((Object)((class_4184)((Matrix4f)((class_4604)object)))));
    }

    public static class_11659 onRenderHands(float f, class_4587 class_45872, class_11659 class_116592, class_746 class_7462, int n, CallbackInfo callbackInfo, int n2) {
        Object object;
        block4: {
            Object object2;
            block5: {
                long l = a ^ 0x778BAFCB7FE9L;
                object2 = class_45872;
                float f2 = f;
                object2 = new EventCancellableImpl((class_4587)object2, f2, class_116592);
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        RusherhackImpl49.invoke132.post((Event)object2, (Stage)((Object)((Event)((Object)Stage.getStage(n2)))));
                        object = object2;
                        if (stringArray != null) break block4;
                        if (!((EventCancellable)object).isCancelled()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    MixinHelper.c("\u00c1", (Object)callbackInfo, (long)7990373923195633254L, (long)l);
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object = object2;
        }
        return ((EventCancellableImpl)object).invoke4();
    }

    private static boolean o() {
        boolean bl;
        block15: {
            block14: {
                Environment module_15DF97;
                String[] stringArray;
                block13: {
                    long l = a ^ 0x21767A829CC4L;
                    stringArray = MixinHelper.string5();
                    try {
                        module_15DF97 = Environment.field552;
                        if (stringArray != null) break block13;
                        if (module_15DF97 != null) {
                        }
                        break block14;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_15DF97 = Environment.field552;
                }
                try {
                    try {
                        try {
                            try {
                                bl = module_15DF97.isToggled();
                                if (stringArray != null) break block15;
                                if (bl) {
                                }
                                break block14;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            bl = (Boolean)Environment.field552.decrypt7.getValue();
                            if (stringArray != null) break block15;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (bl) {
                        }
                        break block14;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return 3 >> 1;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void decorateName(class_640 callbackInfoReturnable, CallbackInfoReturnable<class_2561> callbackInfoReturnable2) {
        block9: {
            class_5250 class_52502;
            long l;
            block12: {
                block11: {
                    Object object;
                    block10: {
                        String[] stringArray;
                        block8: {
                            l = a ^ 0x58ACD474DD06L;
                            stringArray = MixinHelper.string5();
                            CallbackInfoReturnable<class_2561> callbackInfoReturnable3 = callbackInfoReturnable;
                            callbackInfoReturnable = callbackInfoReturnable2;
                            callbackInfoReturnable2 = callbackInfoReturnable3;
                            try {
                                try {
                                    object = ExtraTab.v;
                                    if (stringArray != null) break block8;
                                    if (!((ToggleableModule)object).isToggled()) break block9;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                object = MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-3689414218526587494L, (long)l);
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                        }
                        try {
                            try {
                                if (stringArray != null) break block10;
                                if (object == null) break block11;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            object = MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-3689414218526587494L, (long)l);
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    class_52502 = ((class_2561)object).method_27661();
                    break block12;
                }
                class_52502 = class_2561.method_43470(callbackInfoReturnable2.method_2966().name());
            }
            class_5250 class_52503 = class_52502;
            MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)ExtraTab.v.field492((class_640)callbackInfoReturnable2, (class_5250)((Object)((class_640)((Object)class_52503)))), (long)-3680787274150057840L, (long)l);
        }
    }

    public static void onClearChatMessages(CallbackInfo callbackInfo, boolean bl) {
        block14: {
            boolean bl2;
            CallbackInfo callbackInfo2;
            long l;
            block15: {
                String[] stringArray;
                block13: {
                    l = a ^ 0x1967D3291186L;
                    stringArray = MixinHelper.string5();
                    boolean bl3 = bl;
                    callbackInfo2 = callbackInfo;
                    try {
                        try {
                            bl2 = bl3;
                            if (stringArray != null) break block13;
                            if (bl2) {
                            }
                            break block14;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        bl2 = ExtraChat.field63.isToggled();
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                try {
                    try {
                        if (stringArray != null) break block15;
                        if (bl2) {
                        }
                        break block14;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl2 = (Boolean)ExtraChat.field63.field219.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl2) {
                    MixinHelper.c("\u00c1", (Object)callbackInfo2, (long)39666341967089673L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onReleaseKey(class_304 class_3042) {
        block19: {
            block20: {
                boolean bl;
                block23: {
                    String[] stringArray;
                    block22: {
                        InventoryMove module_E99F29;
                        block21: {
                            long l = a ^ 0x189D505BFDB5L;
                            stringArray = MixinHelper.string5();
                            try {
                                try {
                                    try {
                                        if (stringArray != null) break block19;
                                        if (string151) {
                                        }
                                        break block20;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.a(matchException);
                                    }
                                    module_E99F29 = InventoryMove.invoke81;
                                    if (stringArray != null) break block21;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                if (module_E99F29 != null) {
                                }
                                break block20;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            module_E99F29 = InventoryMove.invoke81;
                        }
                        try {
                            try {
                                bl = module_E99F29.isToggled();
                                if (stringArray != null) break block22;
                                if (bl) {
                                }
                                break block20;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            bl = InventoryMove.invoke81.field403((3 & 4) != 0);
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    try {
                        try {
                            if (stringArray != null) break block23;
                            if (bl) {
                            }
                            break block20;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        bl = InventoryMove.string39.contains(class_3042);
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                if (bl) {
                    return;
                }
            }
            ((IMixinKeyMapping)((Object)class_3042)).invokeReleaseKey();
        }
    }

    public static void getCameraDistance(class_4184 object, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        long l = a ^ 0x28DCE3A64DABL;
        class_4184 class_41842 = object;
        object = new Render$25(class_41842, (float)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)6655796781123018290L, (long)l));
        RusherhackImpl49.invoke132.post((Event)object);
        float f = ((Render$25)object).invoke71();
        try {
            if (f != MixinHelper.c("\u00c1", callbackInfoReturnable, (long)6655796781123018290L, (long)l)) {
                MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)Float.valueOf(f), (long)6649080008022390845L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void setBlockEntityRenderStateBlockEntity(class_11954 object, class_2586 class_25862, float f) {
        block8: {
            class_11954 class_119542;
            block7: {
                long l = a ^ 0x28BA91D1D27BL;
                String[] stringArray = MixinHelper.string5();
                class_11954 class_119543 = object;
                try {
                    try {
                        class_119542 = class_119543;
                        if (stringArray != null) break block7;
                        if (!(class_119542 instanceof ExtBlockEntityRenderState)) break block8;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    class_119542 = class_119543;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object = (ExtBlockEntityRenderState)((Object)class_119542);
            try {
                if (class_25862 != null) {
                    Object object2 = object;
                    object2.rusherhack$setBlockEntityPos(class_25862.method_11016());
                    object2.rusherhack$setPartialTick(f);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    /*
     * Exception decompiling
     */
    public static void field150(CallbackInfoReturnable<Integer> var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 7[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static class_243 onPlayerMove(class_746 object, class_243 object2, int n) {
        Object object3;
        block11: {
            block12: {
                long l = a ^ 0x410C04079602L;
                String[] stringArray = MixinHelper.string5();
                class_746 class_7462 = object;
                object = object2;
                object2 = class_7462;
                try {
                    if (!((class_1297)object2).equals(Globals.mc.field_1724)) {
                        return object;
                    }
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                try {
                    if (object == null) {
                        return null;
                    }
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                Stage stage = Stage.getStage(n);
                object = new EventMove((class_243)object);
                try {
                    try {
                        RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)stage))));
                        object3 = object;
                        if (stringArray != null) break block11;
                        if (((EventCancellable)object3).isCancelled()) {
                        }
                        break block12;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return class_243.field_1353;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object3 = object;
        }
        return ((EventMove)object3).getMotion();
    }

    public static void getBlockFriction(class_2248 object, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        long l = a ^ 0x52382E04B3C6L;
        class_2248 class_22482 = object;
        object = new EventImpl11(class_22482, ((Float)((Object)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-6769864872906527910L, (long)l))).floatValue());
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventImpl11)object).field336() != MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-6758960706174558113L, (long)l)) {
                MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)Float.valueOf(((EventImpl11)object).field336()), (long)-6761242326561880496L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onRenderTablistPingIcon(class_332 object, int n, int n2, class_640 object2, CallbackInfo callbackInfo) {
        CallSite callSite;
        CallSite callSite2;
        long l;
        block10: {
            block11: {
                CallSite callSite3;
                block8: {
                    block9: {
                        block6: {
                            block7: {
                                l = a ^ 0xA1AEBF2E3EEL;
                                callSite3 = MixinHelper.c("s", (long)-943788178548576433L, (long)l);
                                class_332 class_3322 = object;
                                object = object2;
                                object2 = class_3322;
                                try {
                                    callSite2 = MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)-940949583065634100L, (long)l), (long)-1001758545821806514L, (long)l);
                                    if (callSite3 != null) break block6;
                                    if (callSite2 != false) break block7;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.c("s", (Object)matchException, (long)-1000679065643613888L, (long)l);
                                }
                                return;
                            }
                            callSite2 = MixinHelper.c("\u00c1", (Object)((Object)((Rusherhack$190)((Object)MixinHelper.c("\u00c1", (Object)MixinHelper.c("O", (Object)MixinHelper.c("Y", (long)-940949583065634100L, (long)l), (long)-984059700736939117L, (long)l), (long)-1001280757845438999L, (long)l)))), (Object)MixinHelper.c("Y", (long)-996257445322386727L, (long)l), (long)-1002689994465242478L, (long)l);
                        }
                        try {
                            if (callSite3 != null) break block8;
                            if (callSite2 == false) break block9;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.c("s", (Object)matchException, (long)-1000679065643613888L, (long)l);
                        }
                        return;
                    }
                    MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-944349445206105503L, (long)l);
                    callSite2 = MixinHelper.c("\u00c1", (Object)((Object)((Rusherhack$190)((Object)MixinHelper.c("\u00c1", (Object)MixinHelper.c("O", (Object)MixinHelper.c("Y", (long)-940949583065634100L, (long)l), (long)-984059700736939117L, (long)l), (long)-1001280757845438999L, (long)l)))), (Object)MixinHelper.c("Y", (long)-954374465456605028L, (long)l), (long)-1002689994465242478L, (long)l);
                }
                try {
                    if (callSite3 != null) break block10;
                    if (callSite2 != false) break block11;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.c("s", (Object)matchException, (long)-1000679065643613888L, (long)l);
                }
                return;
            }
            callSite2 = MixinHelper.c("\u00c1", (Object)object, (long)-1008453813655356546L, (long)l);
        }
        CallSite callSite4 = callSite2;
        CallSite callSite5 = MixinHelper.c("s", (int)MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)-1008676919201790195L, (long)l), (long)-937122432542190013L, (long)l), (int)MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)-942312391555437303L, (long)l), (long)-937122432542190013L, (long)l), (double)((float)MixinHelper.c("s", (int)callSite4, (int)(2 & 5), (int)MixinHelper.b("d", (int)12150, (long)(0x1761DFEF827AB60DL ^ l)), (long)-1002914775417688113L, (long)l) / 200.0f), (long)-941257319291792270L, (long)l);
        CallSite callSite6 = callSite = MixinHelper.c("s", (int)callSite4, (long)-991355777593019652L, (long)l);
        MixinHelper.c("\u00c1", (Object)object2, (Object)MixinHelper.c("O", (Object)MixinHelper.c("Y", (long)-954203791530653405L, (long)l), (long)-993087957807373033L, (long)l), (Object)callSite6, (int)(n - MixinHelper.c("\u00c1", (Object)MixinHelper.c("O", (Object)MixinHelper.c("Y", (long)-954203791530653405L, (long)l), (long)-993087957807373033L, (long)l), (Object)callSite6, (long)-991318080950398327L, (long)l)), (int)n2, (int)callSite5, (long)-999496566955570226L, (long)l);
    }

    public static boolean shouldAddEatEffect() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x682C37897E5FL;
                Render$16 c_7CAB7A = new Render$16();
                String[] stringArray = MixinHelper.string5();
                RusherhackImpl49.invoke132.post(c_7CAB7A);
                String[] stringArray2 = stringArray;
                try {
                    try {
                        bl = c_7CAB7A.isCancelled();
                        if (stringArray2 != null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static boolean invoke109(class_1937 class_19372) {
        double d;
        block11: {
            block12: {
                boolean bl;
                block9: {
                    long l = a ^ 0x18EFF4557EF5L;
                    String[] stringArray = MixinHelper.string5();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl = class_19372.method_8419();
                                        if (stringArray != null) break block9;
                                        if (!bl) {
                                        }
                                        break block10;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.a(matchException);
                                    }
                                    double d2 = (double)((IMixinLevel)((Object)class_19372)).getRainLevel() - 0.2;
                                    d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                                    if (stringArray != null) break block11;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                if (d <= 0) break block12;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                        }
                        bl = true;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                return bl;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    public static void onReleaseUseItem(CallbackInfo object) {
        long l = a ^ 0x497EEBB5CB85L;
        CallbackInfo callbackInfo = object;
        object = new EventCancellableImpl8();
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-2697730622153029110L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static class_332 unwrapChatGraphics(class_338.class_12233 class_122332) {
        block14: {
            class_338.class_12233 class_122333;
            block13: {
                boolean bl;
                block11: {
                    String[] stringArray;
                    block12: {
                        long l = a ^ 0x3C4D9EF4CD9DL;
                        stringArray = MixinHelper.string5();
                        try {
                            try {
                                bl = class_122332 instanceof IMixinChatComponent$DrawingBackgroundGraphicsAccess;
                                if (stringArray != null) break block11;
                                if (bl) {
                                }
                                break block12;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            return ((IMixinChatComponent$DrawingBackgroundGraphicsAccess)((Object)class_122332)).rusherhack$getGraphics();
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    try {
                        class_122333 = class_122332;
                        if (stringArray != null) break block13;
                        bl = class_122333 instanceof IMixinChatComponent$DrawingFocusedGraphicsAccess;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                if (!bl) break block14;
                class_122333 = class_122332;
            }
            return ((IMixinChatComponent$DrawingFocusedGraphicsAccess)((Object)class_122333)).rusherhack$getGraphics();
        }
        return null;
    }

    public static void string24(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        block9: {
            boolean bl;
            long l;
            block8: {
                l = a ^ 0x3C7B28BB1BFAL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        bl = Environment.field552.isToggled();
                        if (stringArray != null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = (Boolean)Environment.field552.field449.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)(5 >> 3), (long)727141872477023852L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static EventRenderBlockEntity onRenderBlockEntity(class_2586 object, class_11954 object2, class_4587 class_45872, class_11659 class_116592, int n) {
        boolean bl;
        float f;
        long l;
        block9: {
            block8: {
                Object object3;
                block10: {
                    block7: {
                        Object object4;
                        block6: {
                            l = a ^ 0x972D2767C17L;
                            CallSite callSite = MixinHelper.c("s", (long)7863283638683742390L, (long)l);
                            Object object5 = object;
                            object = object2;
                            object2 = object5;
                            try {
                                try {
                                    object4 = object;
                                    if (callSite != null) break block6;
                                    if (!(object4 instanceof ExtBlockEntityRenderState)) break block7;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.c("s", (Object)matchException, (long)7918978345300139705L, (long)l);
                                }
                                object4 = object;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.c("s", (Object)matchException, (long)7918978345300139705L, (long)l);
                            }
                        }
                        ExtBlockEntityRenderState extBlockEntityRenderState = (ExtBlockEntityRenderState)object4;
                        object3 = MixinHelper.c("\u00c1", (Object)extBlockEntityRenderState, (long)7916659688079501404L, (long)l);
                        break block10;
                    }
                    object3 = 0.0f;
                }
                f = object3;
                try {
                    if (class_116592 != MixinHelper.c("\u00c1", (Object)MixinHelper.c("O", (Object)MixinHelper.c("Y", (long)7870321674354726618L, (long)l), (long)7924836620568186394L, (long)l), (long)7910013194132344889L, (long)l)) break block8;
                    bl = 2 ^ 3;
                    break block9;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.c("s", (Object)matchException, (long)7918978345300139705L, (long)l);
                }
            }
            bl = false;
        }
        boolean bl2 = bl;
        object = new EventRenderBlockEntity((class_2586)object2, (class_11954)object, f, class_45872, class_116592, (int)MixinHelper.c("O", (Object)object, (long)7854845500346344916L, (long)l), bl2);
        MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)7857932711973362323L, (long)l), (Object)object, (Object)MixinHelper.c("s", (int)n, (long)7900256757682768417L, (long)l), (long)7915455726417930991L, (long)l);
        return object;
    }

    public static void onDestroyBlock(class_2338 object, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        long l = a ^ 0x5DEC1924B456L;
        CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = object;
        object = callbackInfoReturnable;
        callbackInfoReturnable = callbackInfoReturnable2;
        object = new Game$4((class_2338)callbackInfoReturnable);
        RusherhackImpl49.invoke132.post((Event)object);
    }

    public static void isElytraFlying(class_1309 object, CallbackInfoReturnable<Boolean> callbackInfoReturnable, int n) {
        block19: {
            int n2;
            long l;
            block18: {
                String[] stringArray;
                block16: {
                    block17: {
                        l = a ^ 0x1F3189D3A95AL;
                        stringArray = MixinHelper.string5();
                        Object class_13092 = object;
                        try {
                            if (!((class_1297)class_13092).equals(Globals.mc.field_1724)) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        object = new EventCancellableImpl5((boolean)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-5142807703537806708L, (long)l));
                        try {
                            try {
                                RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
                                n2 = ((EventCancellable)object).isCancelled();
                                if (stringArray != null) break block16;
                                if (n2 != 0) {
                                }
                                break block17;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((3 ^ 3) != 0), (long)-5136512722969125684L, (long)l);
                            return;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    n2 = n;
                }
                try {
                    try {
                        if (stringArray != null) break block18;
                        if (n2 == 0) {
                        }
                        break block19;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    n2 = ((EventCancellableImpl5)object).m() ? 1 : 0;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (n2 != MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-5142807703537806708L, (long)l)) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((EventCancellableImpl5)object).m(), (long)-5136512722969125684L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onRenderArmorLayer(CallbackInfo object) {
        long l = a ^ 0x58FB24E4968L;
        CallbackInfo callbackInfo = object;
        object = new EventRenderEntity$Armor();
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)6368917511405799655L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    private static void string18(String string) {
        block4: {
            block5: {
                long l = a ^ 0x5FD006450B77L;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        if (stringArray != null) break block4;
                        if (!field190) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            field453.get(string).method_15442().run();
        }
    }

    public static float getTimerSpeed() {
        long l = a ^ 0x7239568AD2A0L;
        return Timer.invoke99;
    }

    public static boolean canStartSprintingWhileElytraFlying(boolean bl) {
        boolean bl2;
        block11: {
            block12: {
                boolean bl3;
                block9: {
                    long l = a ^ 0x78F32B8CA25EL;
                    String[] stringArray = MixinHelper.string5();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl3 = bl;
                                        if (stringArray != null) break block9;
                                        if (!bl3) {
                                        }
                                        break block10;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.a(matchException);
                                    }
                                    bl2 = ElytraFly.field539.isToggled();
                                    if (stringArray != null) break block11;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                if (!bl2) break block12;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                        }
                        bl3 = true;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                return bl3;
            }
            bl2 = false;
        }
        return bl2;
    }

    public static int getChatLineLimit(int n) {
        int n2;
        block10: {
            block11: {
                long l = a ^ 0x5B94BFD96A9FL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        try {
                            try {
                                n2 = string151;
                                if (stringArray != null) break block10;
                                if (n2 != 0) {
                                }
                                break block11;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            n2 = ExtraChat.field63.isToggled() ? 1 : 0;
                            if (stringArray != null) break block10;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (n2 != 0) {
                        }
                        break block11;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return (Integer)ExtraChat.field63.field205.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            n2 = n;
        }
        return n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void onPlayerTick(class_746 object, int n, CallbackInfo callbackInfo) {
        int n2;
        Object object2;
        block25: {
            Stage stage;
            block26: {
                String[] stringArray;
                block23: {
                    block24: {
                        long l;
                        block22: {
                            class_310 class_3102;
                            block21: {
                                l = a ^ 0x799DA1125027L;
                                object2 = object;
                                stage = Stage.getStage(n);
                                stringArray = MixinHelper.string5();
                                try {
                                    try {
                                        class_3102 = Globals.mc;
                                        if (stringArray != null) break block21;
                                        if (class_3102.field_1724 == null) return;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.a(matchException);
                                    }
                                    class_3102 = Globals.mc;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                            }
                            try {
                                if (class_3102.field_1687 != null) break block22;
                                return;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                        }
                        long unused0 = 0x7021D0326B4F2B1FL ^ l;
                        class_10209.method_64146().method_15396(RenderImpl4.invoke117("<enc:f5d20d8>"));
                        object = new EventPlayerUpdate((class_746)object2);
                        try {
                            try {
                                RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)stage))));
                                class_10209.method_64146().method_15407();
                                n2 = ((EventCancellable)object).isCancelled();
                                if (stringArray != null) break block23;
                                if (n2 == 0) break block24;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            MixinHelper.c("\u00c1", (Object)callbackInfo, (long)4696564646516593064L, (long)l);
                            return;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    n2 = stage.equals((Object)Stage.PRE);
                }
                try {
                    try {
                        if (stringArray != null) break block25;
                        if (n2 == 0) break block26;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    Object object3 = object2;
                    field581 = ((class_1297)object3).method_36454();
                    field229 = ((class_1297)object3).method_36455();
                    string82 = ((class_1297)object3).method_23317();
                    field442 = ((class_1297)object3).method_23318();
                    string129 = ((class_1297)object3).method_23321();
                    field114 = ((class_1297)object3).method_24828();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            n2 = Mixin.invoke98[stage.ordinal()];
        }
        switch (n2) {
            case 1: {
                try {
                    Object object4 = object2;
                    Object object5 = object;
                    ((class_1297)object2).method_36456(((EventPlayerUpdate)object5).getYaw());
                    ((class_1297)object4).method_36457(((EventPlayerUpdate)object5).getPitch());
                    ((class_1297)object4).method_5814(((EventPlayerUpdate)object).getX(), ((EventPlayerUpdate)object).getY(), ((EventPlayerUpdate)object).getZ());
                    ((IMixinEntity)object2).setOnGround(((EventPlayerUpdate)object).isOnGround());
                    return;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            case 2: {
                Object object6 = object2;
                ((class_1297)object6).method_36456(field581);
                ((class_1297)object6).method_36457(field229);
                ((class_1297)object6).method_5814(string82, field442, string129);
                ((IMixinEntity)object6).setOnGround(field114);
                return;
            }
        }
    }

    public static Object getCameraEntity(Object object) {
        Object object2;
        block15: {
            block16: {
                long l = a ^ 0x7DA58D49CB55L;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        object2 = Freecam.field626;
                                        if (stringArray != null) break block15;
                                        if (((ToggleableModule)object2).isToggled()) {
                                        }
                                        break block16;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.a(matchException);
                                    }
                                    object2 = Globals.mc.field_1724;
                                    if (stringArray != null) break block15;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                if (object2 != null) {
                                }
                                break block16;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            object2 = Globals.mc.field_1724;
                            if (stringArray == null) {
                            }
                            break block15;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (!((class_1297)object2).equals(object)) break block16;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return null;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object2 = object;
        }
        return object2;
    }

    public static void onHealthUpdate(float f) {
        long l = a ^ 0x5BF6D7428D8CL;
        try {
            if (f <= 0.0f) {
                RusherhackImpl49.invoke132.post(new EventImpl9());
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onDamageBlock(class_2338 object, class_2350 object2, CallbackInfoReturnable<Boolean> callbackInfoReturnable, int n) {
        block8: {
            Object object3;
            block7: {
                long l = a ^ 0x38C3248B356FL;
                class_2338 class_23382 = object;
                object = object2;
                object2 = class_23382;
                object = new Game$6((class_2338)object2, (class_2350)object);
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
                        object3 = ((EventCancellable)object).isCancelled();
                        if (stringArray != null) break block7;
                        if (!object3) break block8;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    object3 = MixinHelper.c("\u00c1", callbackInfoReturnable, (long)2625863536925867000L, (long)l);
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (object3) {
                    ((EventCancellable)object).setCancelled((2 ^ 3) != 0);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onDisconnect(int n, CallbackInfo callbackInfo) {
        block4: {
            CallbackInfo callbackInfo2;
            long l;
            block5: {
                l = a ^ 0x770BCA397C1AL;
                int n2 = n;
                Stage stage = Stage.getStage(n2);
                EventQuit eventQuit = new EventQuit(EventQuit$Reason.DISCONNECT);
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        RusherhackImpl49.invoke132.post((Event)eventQuit, (Stage)((Object)((Event)((Object)stage))));
                        if (!eventQuit.isCancelled()) break block4;
                        callbackInfo2 = callbackInfo;
                        if (stringArray != null) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    if (callbackInfo2 == null) break block4;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                callbackInfo2 = callbackInfo;
            }
            MixinHelper.c("\u00c1", (Object)callbackInfo2, (long)7858924561007164821L, (long)l);
        }
    }

    public static class_2561 onAddMessage(class_2561 object) {
        Object object2;
        block4: {
            block5: {
                long l = a ^ 0x2BD0FE28787FL;
                class_2561 class_25612 = object;
                String[] stringArray = MixinHelper.string5();
                object = new EventAddChat(class_25612);
                RusherhackImpl49.invoke132.post((Event)object);
                String[] stringArray2 = stringArray;
                try {
                    try {
                        object2 = object;
                        if (stringArray2 != null) break block4;
                        if (!((EventCancellable)object2).isCancelled()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return null;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object2 = object;
        }
        return ((EventAddChat)object2).getChatComponent();
    }

    public static void onLoadChunk(int n, int n2, class_2818 class_28182, CallbackInfoReturnable<class_2818> callbackInfoReturnable, int n3) {
        long l = a ^ 0x3D01D503677FL;
        int n4 = n;
        n = n2;
        n2 = n4;
        EventChunk$Load eventChunk$Load = new EventChunk$Load(new class_1923(n2, n), class_28182);
        RusherhackImpl49.invoke132.post((Event)eventChunk$Load, (Stage)((Object)((Event)((Object)Stage.getStage(n3)))));
    }

    public static void onRenderItemSlot(class_332 object, class_1735 object2, int n, CallbackInfo callbackInfo) {
        long l = a ^ 0x793D8FF137C1L;
        class_332 class_3322 = object;
        object = object2;
        object2 = class_3322;
        object = new EventCancellableImpl2((class_332)object2, (class_1735)object);
        try {
            RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)2795481966993274446L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public static void onRenderLevel(class_9779 class_97792, class_765 class_7653, Operation<Void> operation) {
        boolean bl;
        block9: {
            boolean bl2;
            class_9779 class_97793;
            long l;
            block10: {
                l = a ^ 0x17EC14DD9B37L;
                String[] stringArray = MixinHelper.string5();
                class_97793 = class_97792;
                bl = bl2 = MixinHelper.o();
                if (stringArray != null) break block9;
                try {
                    block11: {
                        if (!bl) break block10;
                        break block11;
                        try {} catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    ((IMixinLightTexture)((Object)class_7653)).setUpdateLightTexture((3 & 5) != 0);
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            string51 = bl2;
            try {
                Object[] objectArray = new Object[3 >> 1];
                objectArray[2 & 5] = class_97793;
                MixinHelper.c("\u00c1", operation, (Object)objectArray, (long)-8485825637402742901L, (long)l);
            }
            catch (Throwable throwable) {
                string51 = 5 >> 3;
                throw throwable;
            }
            string51 = 3 >> 2;
            bl = bl2;
        }
        try {
            if (bl) {
                ((IMixinLightTexture)((Object)class_7653)).setUpdateLightTexture(5 >> 2);
                class_7653.method_3313(1.0f);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void isPlayerControllingCamera(class_746 callbackInfoReturnable, CallbackInfoReturnable<Boolean> callbackInfoReturnable2) {
        block9: {
            boolean bl;
            long l;
            block8: {
                l = a ^ 0x4F030A85962L;
                String[] stringArray = MixinHelper.string5();
                CallbackInfoReturnable<Boolean> callbackInfoReturnable3 = callbackInfoReturnable;
                callbackInfoReturnable = callbackInfoReturnable2;
                callbackInfoReturnable2 = callbackInfoReturnable3;
                try {
                    try {
                        bl = callbackInfoReturnable2.equals((Object)Globals.mc.field_1724);
                        if (stringArray != null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = Freecam.field626.isToggled();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)(3 >> 1), (long)5228515499769162996L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void onReceivePacket(class_2596<?> class_25962, CallbackInfo callbackInfo, boolean bl) {
        Stage stage;
        boolean bl2;
        class_2596<?> class_25963;
        long l;
        block33: {
            boolean bl3;
            block34: {
                PingSpoof module_425F2B;
                String[] stringArray;
                block35: {
                    class_310 class_3102;
                    block32: {
                        l = a ^ 0x744E2DF1BDB3L;
                        stringArray = MixinHelper.string5();
                        bl3 = bl;
                        class_25963 = class_25962;
                        try {
                            try {
                                try {
                                    if (class_25963 == null) return;
                                    class_3102 = Globals.mc;
                                    if (stringArray == null) {
                                    }
                                    break block32;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                                if (class_3102.field_1724 == null) return;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            class_3102 = Globals.mc;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    try {
                        if (class_3102.field_1687 == null) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    try {
                        try {
                            try {
                                bl2 = bl3;
                                if (stringArray != null) break block33;
                                if (!bl2) {
                                }
                                break block34;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            module_425F2B = PingSpoof.field367;
                            if (stringArray != null) break block35;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (module_425F2B != null) {
                        }
                        break block34;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_425F2B = PingSpoof.field367;
                }
                try {
                    try {
                        try {
                            try {
                                bl2 = module_425F2B.isToggled();
                                if (stringArray != null) break block33;
                                if (bl2) {
                                }
                                break block34;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            bl2 = PingSpoof.field367.field67(class_25963);
                            if (stringArray != null) break block33;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (!bl2) break block34;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-6000622667229266884L, (long)l);
                    return;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl2 = bl3;
        }
        try {
            if (bl2) {
                stage = Stage.POST;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        stage = Stage.PRE;
        Stage stage2 = stage;
        EventPacket$Receive eventPacket$Receive = new EventPacket$Receive(class_25963);
        try {
            RusherhackImpl49.invoke132.post((Event)eventPacket$Receive, (Stage)((Object)((Event)((Object)stage2))));
            if (!eventPacket$Receive.isCancelled()) return;
            MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-6000622667229266884L, (long)l);
            return;
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onRenderChat(class_332 class_3322, int n, int n2, int n3, int n4, CallbackInfo callbackInfo) {
        long l = a ^ 0x4F3698528F90L;
        int n5 = n;
        class_332 class_3323 = class_3322;
        try {
            if (Globals.mc.field_1690.method_42539().method_41753() == class_1659.field_7536) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        Stage stage = Stage.getStage(n4);
        EventCancellableImpl3 c_482E1A = new EventCancellableImpl3(class_3323, n5, n2, n3);
        try {
            RusherhackImpl49.invoke132.post((Event)c_482E1A, (Stage)((Object)((Event)((Object)stage))));
            if (c_482E1A.isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-7018092548782076385L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void modifyTridentCollision(Args object, class_1309 class_13092) {
        boolean bl;
        long l;
        block5: {
            block6: {
                l = a ^ 0x354FF53A96E8L;
                String[] stringArray = MixinHelper.string5();
                Args args = object;
                object = class_13092;
                class_13092 = args;
                try {
                    bl = object instanceof class_746;
                    if (stringArray != null) break block5;
                    if (bl) break block6;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                return;
            }
            bl = TridentTweaks.field378.isToggled();
        }
        try {
            if (bl) {
                MixinHelper.c("\u00c1", (Object)class_13092, (int)(3 & 4), (Object)1.0, (long)-8715605417358959879L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void onBlockPlacePacket(class_1268 object, class_3965 class_39652, class_1269 object2) {
        block5: {
            AirPlace module_E4D625;
            Object object3;
            block4: {
                long l = a ^ 0x56CB9298A1B2L;
                String[] stringArray = MixinHelper.string5();
                var0_1 = var2_3;
                object3 = object;
                try {
                    try {
                        module_E4D625 = AirPlace.D;
                        if (stringArray != null) break block4;
                        if (!module_E4D625.isToggled()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_E4D625 = AirPlace.D;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            module_E4D625.field271((class_1268)((Object)object3), (class_3965)var1_2, (class_1269)((Object)((class_1268)((Object)((class_3965)((Object)((class_1269)var0_1)))))));
        }
    }

    public static void getEntityStepHeight(class_1297 object, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        block5: {
            class_1297 class_12972;
            long l;
            block4: {
                l = a ^ 0x6852BEE5DF31L;
                String[] stringArray = MixinHelper.string5();
                class_1297 class_12973 = object;
                try {
                    try {
                        class_12972 = class_12973;
                        if (stringArray != null) break block4;
                        if (!(class_12972 instanceof class_1309)) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    class_12972 = class_12973;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object = (class_1309)class_12972;
            object = new Game$2((class_1309)object, (float)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-3547601313346548568L, (long)l));
            RusherhackImpl49.invoke132.post((Event)object);
            MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)Float.valueOf(((EventImpl5)object).field208()), (long)-3540946927865501017L, (long)l);
        }
    }

    private static void string121(String string) {
        block4: {
            block5: {
                long l = a ^ 0x13558B7260C2L;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        if (stringArray != null) break block4;
                        if (!field190) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            field453.get(string).method_15441().run();
        }
    }

    public static void onHotbarScroll(double d, CallbackInfo callbackInfo) {
        long l = a ^ 0x4FCF15F2CB34L;
        EventCancellableImpl17 c_E8E57D = new EventCancellableImpl17(d);
        try {
            RusherhackImpl49.invoke132.post(c_E8E57D);
            if (c_E8E57D.isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-2720531537003607365L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void forcePlaceHook(class_1657 object, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        int n;
        class_1268[] class_1268Array;
        class_1268[] class_1268Array2;
        Object object2;
        String[] stringArray;
        long l;
        block21: {
            boolean bl;
            block20: {
                l = a ^ 0x4BCEE8658C65L;
                stringArray = MixinHelper.string5();
                object2 = object;
                try {
                    try {
                        bl = ((class_1297)object2).equals(Globals.mc.field_1724);
                        if (stringArray == null) {
                            if (!bl) return;
                        }
                        break block20;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = ForcePlace.field30.isToggled();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            if (!bl) return;
            class_1268Array = class_1268Array2 = Globals.mc.field_1765;
            try {
                try {
                    if (stringArray != null) break block21;
                    if (!(class_1268Array instanceof class_3965)) return;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                class_1268Array = class_1268Array2;
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        try {
            class_3965 unused0 = (class_3965)class_1268Array;
            if (stringArray != null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        class_1268Array2 = class_1268.values();
        int n2 = class_1268Array2.length;
        int n3 = n = 3 >> 2;
        while (n3 < n2) {
            block24: {
                block22: {
                    block23: {
                        object = class_1268Array2[n];
                        object = ((class_1309)object2).method_5998((class_1268)((Object)object));
                        try {
                            try {
                                n3 = ForcePlace.field30.field213(((class_1799)object).method_7909()) ? 1 : 0;
                                if (stringArray != null) break block22;
                                if (n3 != 0) {
                                }
                                break block23;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((2 ^ 3) != 0), (long)-7095381510469928461L, (long)l);
                            return;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    n3 = ((class_1799)object).method_7960() ? 1 : 0;
                }
                try {
                    if (stringArray != null) continue;
                    if (n3 != 0) break block24;
                    return;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            n3 = ++n;
        }
    }

    public static boolean onClickCommand(String string) {
        boolean bl;
        block4: {
            block5: {
                long l = a ^ 0x4DA4D9D56087L;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        long unused0 = 0x75348FB945BA4DA3L ^ l;
                        bl = string.startsWith(BlockReference.$("<enc:79948bcf>"));
                        if (stringArray != null) break block4;
                        if (!bl) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    long unused1 = 0xA931A9AED3635ABL ^ l;
                    ChatUtils.print(string.substring(RenderImpl4.invoke117("<enc:5c8ba2ed>").length()));
                    return (3 & 5) != 0;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static void getCameraFov(class_4184 callbackInfoReturnable, float f, boolean bl, CallbackInfoReturnable<Float> callbackInfoReturnable2) {
        block12: {
            boolean bl2;
            long l;
            block11: {
                String[] stringArray;
                block9: {
                    block10: {
                        l = a ^ 0x54EB4C89B0E6L;
                        stringArray = MixinHelper.string5();
                        CallbackInfoReturnable<Float> callbackInfoReturnable3 = callbackInfoReturnable;
                        callbackInfoReturnable = callbackInfoReturnable2;
                        callbackInfoReturnable2 = callbackInfoReturnable3;
                        try {
                            try {
                                bl2 = bl;
                                if (stringArray != null) break block9;
                                if (!bl2) break block10;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            CallbackInfoReturnable<Float> callbackInfoReturnable4 = callbackInfoReturnable;
                            MixinHelper.c("\u00c1", callbackInfoReturnable4, (Object)Float.valueOf(((Float)((Object)MixinHelper.c("\u00c1", callbackInfoReturnable4, (long)-6832913811116136326L, (long)l))).floatValue() / Zoom.string73.field514()), (long)-6842310069934324368L, (long)l);
                            return;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    bl2 = ViewModel.invoke22.isToggled();
                }
                try {
                    if (stringArray != null) break block11;
                    if (!bl2) break block12;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                bl2 = bl;
            }
            try {
                if (!bl2) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((Float)ViewModel.invoke22.field361.getValue()), (long)-6842310069934324368L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void isNoGravity(class_1297 callbackInfoReturnable, CallbackInfoReturnable<Boolean> callbackInfoReturnable2) {
        block11: {
            boolean bl;
            long l;
            block12: {
                CallbackInfoReturnable<Boolean> callbackInfoReturnable3;
                String[] stringArray;
                block10: {
                    l = a ^ 0x9CC2540DA60L;
                    stringArray = MixinHelper.string5();
                    CallbackInfoReturnable<Boolean> callbackInfoReturnable4 = callbackInfoReturnable;
                    callbackInfoReturnable = callbackInfoReturnable2;
                    callbackInfoReturnable2 = callbackInfoReturnable4;
                    try {
                        callbackInfoReturnable3 = Globals.mc.field_1724;
                        if (stringArray != null) break block10;
                        if (callbackInfoReturnable3 == null) break block11;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    callbackInfoReturnable3 = callbackInfoReturnable2;
                }
                try {
                    try {
                        bl = callbackInfoReturnable3.equals((Object)Globals.mc.field_1724.method_49694());
                        if (stringArray != null) break block12;
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = BoatFly.field235.isToggled();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((3 & 5) != 0), (long)-3779252253664874506L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onStopDestroyBlock(CallbackInfo callbackInfo) {
        long l = a ^ 0x3E0754D15F08L;
        try {
            if (BlockTweaks.field498.field98()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)5621278706585869959L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onRender3D(class_4587 class_45872, float f, int n) {
        long l = a ^ 0x55B5029050EBL;
        int n2 = n;
        class_4587 class_45873 = class_45872;
        Stage stage = Stage.getStage(n2);
        long unused0 = 0x3ABA0EC5984EB6A2L ^ l;
        class_10209.method_64146().method_15396("rusherhack_render3d_" + stage.name());
        class_4587 class_45874 = class_45873;
        class_45874.method_22903();
        EventRender3D eventRender3D = new EventRender3D(RusherHackAPI.getRenderer3D(), class_45873, f);
        RusherhackImpl49.invoke132.post((Event)eventRender3D, (Stage)((Object)((Event)((Object)stage))));
        class_45874.method_22909();
        class_10209.method_64146().method_15407();
    }

    public static boolean shouldUseStrongGlint() {
        boolean bl;
        block15: {
            block14: {
                RainbowEnchant module_0FEF57;
                String[] stringArray;
                block13: {
                    long l = a ^ 0x573DFA49893AL;
                    stringArray = MixinHelper.string5();
                    try {
                        module_0FEF57 = RainbowEnchant.field79;
                        if (stringArray != null) break block13;
                        if (module_0FEF57 != null) {
                        }
                        break block14;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    module_0FEF57 = RainbowEnchant.field79;
                }
                try {
                    try {
                        try {
                            try {
                                bl = module_0FEF57.isToggled();
                                if (stringArray != null) break block15;
                                if (bl) {
                                }
                                break block14;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            bl = (Boolean)RainbowEnchant.string56.getValue();
                            if (stringArray != null) break block15;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (bl) {
                        }
                        break block14;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return 3 >> 1;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static void onInputTick(class_744 object, int n) {
        block88: {
            Object class_7442;
            block77: {
                int n2;
                block86: {
                    int n3;
                    block87: {
                        String[] stringArray;
                        block84: {
                            int n4;
                            block85: {
                                block82: {
                                    int n5;
                                    block83: {
                                        block80: {
                                            int n6;
                                            block81: {
                                                block78: {
                                                    int n7;
                                                    block79: {
                                                        block76: {
                                                            int n8;
                                                            int n9;
                                                            block74: {
                                                                boolean bl;
                                                                block75: {
                                                                    int n10;
                                                                    PlayerInput playerInput;
                                                                    block72: {
                                                                        boolean bl2;
                                                                        block73: {
                                                                            int n11;
                                                                            block70: {
                                                                                boolean bl3;
                                                                                block71: {
                                                                                    int n12;
                                                                                    block68: {
                                                                                        boolean bl4;
                                                                                        block69: {
                                                                                            int n13;
                                                                                            block66: {
                                                                                                boolean bl5;
                                                                                                block67: {
                                                                                                    int n14;
                                                                                                    block64: {
                                                                                                        boolean bl6;
                                                                                                        block65: {
                                                                                                            block62: {
                                                                                                                block63: {
                                                                                                                    long l = a ^ 0x43C68C5CAB4DL;
                                                                                                                    class_7442 = object;
                                                                                                                    object = Stage.getStage(n);
                                                                                                                    stringArray = MixinHelper.string5();
                                                                                                                    try {
                                                                                                                        if (!class_7442.equals(Globals.mc.field_1724.field_3913)) {
                                                                                                                            return;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw MixinHelper.a(matchException);
                                                                                                                    }
                                                                                                                    Object object2 = new PlayerInput$Builder(((class_744)class_7442).field_54155);
                                                                                                                    try {
                                                                                                                        if (n <= 0) {
                                                                                                                            ((PlayerInput$Builder)object2).forward(Globals.mc.field_1690.field_1894.method_1434()).backwards(Globals.mc.field_1690.field_1881.method_1434()).left(Globals.mc.field_1690.field_1913.method_1434()).right(Globals.mc.field_1690.field_1849.method_1434()).jump(Globals.mc.field_1690.field_1903.method_1434()).sneak(Globals.mc.field_1690.field_1832.method_1434());
                                                                                                                        }
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw MixinHelper.a(matchException);
                                                                                                                    }
                                                                                                                    PlayerInput$Builder playerInput$Builder = object2;
                                                                                                                    playerInput = playerInput$Builder.build();
                                                                                                                    object2 = new EventInputTick((PlayerInput$Builder)object2);
                                                                                                                    RusherhackImpl49.invoke132.post((Event)object2, (Stage)((Object)((Event)((Object)((Stage)((Object)object))))));
                                                                                                                    object = playerInput$Builder.build();
                                                                                                                    try {
                                                                                                                        n14 = playerInput.equals(object);
                                                                                                                        if (stringArray != null) break block62;
                                                                                                                        if (n14 == 0) break block63;
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw MixinHelper.a(matchException);
                                                                                                                    }
                                                                                                                    return;
                                                                                                                }
                                                                                                                n14 = playerInput.forward();
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    bl6 = ((PlayerInput)object).forward();
                                                                                                                    if (stringArray != null) break block64;
                                                                                                                    if (n14 == bl6) break block65;
                                                                                                                }
                                                                                                                catch (MatchException matchException) {
                                                                                                                    throw MixinHelper.a(matchException);
                                                                                                                }
                                                                                                                n14 = 4 ^ 5;
                                                                                                                break block64;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw MixinHelper.a(matchException);
                                                                                                            }
                                                                                                        }
                                                                                                        n14 = 0;
                                                                                                        bl6 = true;
                                                                                                    }
                                                                                                    n9 = n14;
                                                                                                    try {
                                                                                                        try {
                                                                                                            n13 = playerInput.backwards();
                                                                                                            bl5 = ((PlayerInput)object).backwards();
                                                                                                            if (stringArray != null) break block66;
                                                                                                            if (n13 == bl5) break block67;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw MixinHelper.a(matchException);
                                                                                                        }
                                                                                                        n13 = 5 >> 2;
                                                                                                        break block66;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw MixinHelper.a(matchException);
                                                                                                    }
                                                                                                }
                                                                                                n13 = 0;
                                                                                                bl5 = true;
                                                                                            }
                                                                                            n7 = n13;
                                                                                            try {
                                                                                                try {
                                                                                                    n12 = playerInput.left();
                                                                                                    bl4 = ((PlayerInput)object).left();
                                                                                                    if (stringArray != null) break block68;
                                                                                                    if (n12 == bl4) break block69;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw MixinHelper.a(matchException);
                                                                                                }
                                                                                                n12 = 5 >> 2;
                                                                                                break block68;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw MixinHelper.a(matchException);
                                                                                            }
                                                                                        }
                                                                                        n12 = 0;
                                                                                        bl4 = true;
                                                                                    }
                                                                                    n6 = n12;
                                                                                    try {
                                                                                        try {
                                                                                            n11 = playerInput.right();
                                                                                            bl3 = ((PlayerInput)object).right();
                                                                                            if (stringArray != null) break block70;
                                                                                            if (n11 == bl3) break block71;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw MixinHelper.a(matchException);
                                                                                        }
                                                                                        n11 = 3 >> 1;
                                                                                        break block70;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw MixinHelper.a(matchException);
                                                                                    }
                                                                                }
                                                                                n11 = 0;
                                                                                bl3 = true;
                                                                            }
                                                                            n5 = n11;
                                                                            try {
                                                                                try {
                                                                                    n10 = playerInput.jumping();
                                                                                    bl2 = ((PlayerInput)object).jumping();
                                                                                    if (stringArray != null) break block72;
                                                                                    if (n10 == bl2) break block73;
                                                                                }
                                                                                catch (MatchException matchException) {
                                                                                    throw MixinHelper.a(matchException);
                                                                                }
                                                                                n10 = 4 ^ 5;
                                                                                break block72;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw MixinHelper.a(matchException);
                                                                            }
                                                                        }
                                                                        n10 = 0;
                                                                        bl2 = true;
                                                                    }
                                                                    n4 = n10;
                                                                    try {
                                                                        try {
                                                                            n8 = playerInput.sneaking();
                                                                            bl = ((PlayerInput)object).sneaking();
                                                                            if (stringArray != null) break block74;
                                                                            if (n8 == bl) break block75;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw MixinHelper.a(matchException);
                                                                        }
                                                                        n8 = 2 ^ 3;
                                                                        break block74;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw MixinHelper.a(matchException);
                                                                    }
                                                                }
                                                                n8 = 0;
                                                                bl = true;
                                                            }
                                                            n3 = n8;
                                                            try {
                                                                n2 = n;
                                                                if (stringArray != null) break block76;
                                                                if (n2 > 0) break block77;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw MixinHelper.a(matchException);
                                                            }
                                                            n2 = n9;
                                                        }
                                                        try {
                                                            try {
                                                                if (stringArray != null) break block78;
                                                                if (n2 != 0) {
                                                                }
                                                                break block79;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw MixinHelper.a(matchException);
                                                            }
                                                            Globals.mc.field_1690.field_1894.method_23481(((PlayerInput)object).forward());
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw MixinHelper.a(matchException);
                                                        }
                                                    }
                                                    n2 = n7;
                                                }
                                                try {
                                                    try {
                                                        if (stringArray != null) break block80;
                                                        if (n2 != 0) {
                                                        }
                                                        break block81;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw MixinHelper.a(matchException);
                                                    }
                                                    Globals.mc.field_1690.field_1881.method_23481(((PlayerInput)object).backwards());
                                                }
                                                catch (MatchException matchException) {
                                                    throw MixinHelper.a(matchException);
                                                }
                                            }
                                            n2 = n6;
                                        }
                                        try {
                                            try {
                                                if (stringArray != null) break block82;
                                                if (n2 != 0) {
                                                }
                                                break block83;
                                            }
                                            catch (MatchException matchException) {
                                                throw MixinHelper.a(matchException);
                                            }
                                            Globals.mc.field_1690.field_1913.method_23481(((PlayerInput)object).left());
                                        }
                                        catch (MatchException matchException) {
                                            throw MixinHelper.a(matchException);
                                        }
                                    }
                                    n2 = n5;
                                }
                                try {
                                    try {
                                        if (stringArray != null) break block84;
                                        if (n2 != 0) {
                                        }
                                        break block85;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.a(matchException);
                                    }
                                    Globals.mc.field_1690.field_1849.method_23481(((PlayerInput)object).right());
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                            }
                            n2 = n4;
                        }
                        try {
                            try {
                                if (stringArray != null) break block86;
                                if (n2 != 0) {
                                }
                                break block87;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            Globals.mc.field_1690.field_1903.method_23481(((PlayerInput)object).jumping());
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    n2 = n3;
                }
                try {
                    if (n2 != 0) {
                        Globals.mc.field_1690.field_1832.method_23481(((PlayerInput)object).sneaking());
                        return;
                    }
                    break block88;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            ((class_744)class_7442).field_54155 = new class_10185(((PlayerInput)object).forward(), ((PlayerInput)object).backwards(), ((PlayerInput)object).left(), ((PlayerInput)object).right(), ((PlayerInput)object).jumping(), ((PlayerInput)object).sneaking(), ((class_744)class_7442).field_54155.comp_3165());
            ((IMixinClientInput)class_7442).setMoveVector(((PlayerInput)object).horizontalVector());
        }
    }

    public static boolean stopFireworkBoost() {
        long l = a ^ 0x1C7CC72D64A9L;
        EventCancellableImpl13 c_B475E8 = new EventCancellableImpl13();
        RusherhackImpl49.invoke132.post(c_B475E8);
        return c_B475E8.isCancelled();
    }

    /*
     * Exception decompiling
     */
    public static boolean shouldUseCustomSky() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void shouldShowEntityNametag(class_1297 object, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        long l = a ^ 0x5760BC5CC8EBL;
        class_1297 class_12972 = object;
        object = new EventRenderEntity$Nametag$Check(class_12972, (boolean)MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-2805641459893275843L, (long)l));
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventRenderEntity$Nametag$Check)object).shouldShowName() != MixinHelper.c("\u00c1", callbackInfoReturnable, (long)-2805641459893275843L, (long)l)) {
                MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((EventRenderEntity$Nametag$Check)object).shouldShowName(), (long)-2808494964782531203L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static <Value> void getEnvironmentAttribute(class_12197<Value> class_121972, CallbackInfoReturnable<Value> object) {
        class_12197<Integer> class_121973;
        Object object2;
        block18: {
            block19: {
                String[] stringArray;
                block16: {
                    block17: {
                        long l = a ^ 0x22190C5561EL;
                        stringArray = MixinHelper.string5();
                        class_12197<Value> class_121974 = class_121972;
                        class_121972 = object;
                        object = class_121974;
                        try {
                            if (Environment.field552 == null) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        try {
                            try {
                                object2 = object;
                                class_121973 = class_12206.field_63746;
                                if (stringArray != null) break block16;
                                if (object2 == class_121973) {
                                }
                                break block17;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            MixinHelper.field150((CallbackInfoReturnable<Integer>)((CallbackInfoReturnable)class_121972));
                            return;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                    }
                    object2 = object;
                    class_121973 = class_12206.field_64126;
                }
                try {
                    try {
                        if (stringArray != null) break block18;
                        if (object2 == class_121973) {
                        }
                        break block19;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    MixinHelper.field471((CallbackInfoReturnable<Integer>)((CallbackInfoReturnable)class_121972));
                    return;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object2 = object;
            class_121973 = class_12206.field_64339;
        }
        try {
            if (object2 == class_121973) {
                MixinHelper.string24((CallbackInfoReturnable<Integer>)((CallbackInfoReturnable)class_121972));
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onConnectToServer(class_639 object, class_642 object2) {
        long l = a ^ 0x75E8D351442CL;
        class_639 class_6392 = object;
        object = object2;
        object2 = class_6392;
        RusherhackImpl49.invoke132.post(new EventImpl7((class_639)object2, (class_642)object));
    }

    /*
     * Exception decompiling
     */
    public static double getBlockReach(double var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 4[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static boolean shouldCancelElytraSpin() {
        long l = a ^ 0x40AF6D4E072L;
        return ResizeableHudElementImpl3.field212;
    }

    public static void onRenderEffect(CallbackInfo object, int n) {
        CallbackInfo callbackInfo;
        CallbackInfo callbackInfo2;
        long l;
        block8: {
            block9: {
                l = a ^ 0x5C5BC1CE4E66L;
                callbackInfo2 = object;
                object = null;
                String[] stringArray = MixinHelper.string5();
                switch (n) {
                    case 0: {
                        object = new Render$28();
                    }
                }
                try {
                    callbackInfo = object;
                    if (stringArray != null) break block8;
                    if (callbackInfo != null) break block9;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                return;
            }
            RusherhackImpl49.invoke132.post((Event)object);
            callbackInfo = object;
        }
        try {
            if (callbackInfo.isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo2, (long)6876057029532422121L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onRenderOverlay(CallbackInfo callbackInfo, int n) {
        long l = a ^ 0x3904E8776351L;
        int n2 = n;
        CallbackInfo callbackInfo2 = callbackInfo;
        Object object = Render$30.decode8(n2);
        object = new EventCancellableImpl14((Render$30)((Object)object));
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo2, (long)8240404453310767838L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onKeyPress(long l, int n, int n2, int n3, int n4, CallbackInfo callbackInfo, int n5) {
        long l2 = a ^ 0x31BDC721D616L;
        int n6 = n;
        n = n5;
        n5 = n6;
        Stage stage = Stage.getStage(n);
        EventKeyboard eventKeyboard = new EventKeyboard(n5, n2, n3, n4);
        try {
            RusherhackImpl49.invoke132.post((Event)eventKeyboard, (Stage)((Object)((Event)((Object)stage))));
            if (eventKeyboard.isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-4099185463922518119L, (long)l2);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onViewTransform(CallbackInfo object, int n) {
        Object object2;
        long l = a ^ 0x20A32EC442B8L;
        CallbackInfo callbackInfo = object;
        object = null;
        switch (n) {
            case 1: {
                object = new Render$15();
                object2 = object;
                break;
            }
            case 2: {
                object = new Render$14();
            }
            default: {
                object2 = object;
            }
        }
        if (object2 == null) {
            return;
        }
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)6031117695847596855L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onAttack(class_1657 object, class_1297 class_12972, CallbackInfo callbackInfo, int n) {
        block17: {
            block18: {
                long l;
                block19: {
                    Object object2;
                    Object object3;
                    CallSite callSite;
                    class_1657 class_16572;
                    block16: {
                        CallSite callSite2;
                        block14: {
                            block15: {
                                l = a ^ 0x25711210893EL;
                                class_16572 = object;
                                callSite2 = MixinHelper.c("\u00c1", (Object)class_16572, (long)-7432956655794382134L, (long)l);
                                object = new EventInteract(class_12972, (class_1268)((Object)MixinHelper.c("Y", (long)-7454499120426493511L, (long)l)), (boolean)callSite2, (EventInteract$Action)((Object)MixinHelper.c("Y", (long)-7431176434730886587L, (long)l)), null);
                                callSite = MixinHelper.c("s", (long)-7478558352964565601L, (long)l);
                                try {
                                    try {
                                        MixinHelper.c("\u00c1", (Object)MixinHelper.c("Y", (long)-7483346331856080966L, (long)l), (Object)object, (Object)MixinHelper.c("s", (int)n, (long)-7455016859408433400L, (long)l), (long)-7426307106835390522L, (long)l);
                                        object3 = MixinHelper.c("\u00c1", (Object)object, (long)-7424377459504694650L, (long)l);
                                        if (callSite != null) break block14;
                                        if (object3 == false) break block15;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.c("s", (Object)matchException, (long)-7436304061444985968L, (long)l);
                                    }
                                    MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-7479124085591160655L, (long)l);
                                    return;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.c("s", (Object)matchException, (long)-7436304061444985968L, (long)l);
                                }
                            }
                            object3 = n;
                        }
                        try {
                            try {
                                object2 = -1;
                                if (callSite != null) break block16;
                                if (object3 != object2) break block17;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.c("s", (Object)matchException, (long)-7436304061444985968L, (long)l);
                            }
                            object3 = MixinHelper.c("\u00c1", (Object)object, (long)-7429554480815905773L, (long)l);
                            object2 = callSite2;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.c("s", (Object)matchException, (long)-7436304061444985968L, (long)l);
                        }
                    }
                    try {
                        try {
                            try {
                                if (object3 == object2) break block17;
                                MixinHelper.c("\u00c1", (Object)MixinHelper.c("O", (Object)MixinHelper.c("O", (Object)MixinHelper.c("Y", (long)-7488971750816979981L, (long)l), (long)-7423797811847642583L, (long)l), (long)-7432838790855501934L, (long)l), (Object)MixinHelper.c("s", (Object)class_12972, (boolean)MixinHelper.c("\u00c1", (Object)object, (long)-7429554480815905773L, (long)l), (long)-7422083460907698582L, (long)l), (long)-7436118484642574868L, (long)l);
                                if (callSite != null) break block18;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.c("s", (Object)matchException, (long)-7436304061444985968L, (long)l);
                            }
                            if (MixinHelper.c("\u00c1", (Object)MixinHelper.c("O", (Object)MixinHelper.c("Y", (long)-7488971750816979981L, (long)l), (long)-7436451316383593396L, (long)l), (long)-7426040125815813779L, (long)l) == MixinHelper.c("Y", (long)-7423340924382785434L, (long)l)) break block19;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.c("s", (Object)matchException, (long)-7436304061444985968L, (long)l);
                        }
                        class_1657 class_16573 = class_16572;
                        MixinHelper.c("\u00c1", (Object)class_16573, (Object)class_12972, (long)-7425754205868459865L, (long)l);
                        MixinHelper.c("\u00c1", (Object)class_16573, (long)-7455627252060267964L, (long)l);
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.c("s", (Object)matchException, (long)-7436304061444985968L, (long)l);
                    }
                }
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)-7479124085591160655L, (long)l);
            }
            return;
        }
    }

    public static boolean onRenderChatInput(class_332 object, int n, class_342 object2) {
        long l = a ^ 0x529C9D900722L;
        class_332 class_3322 = object;
        object = object2;
        object2 = class_3322;
        Stage stage = Stage.getStage(n);
        object = new EventCancellable$4((class_332)object2, (class_342)object);
        RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)stage))));
        return ((EventCancellable)object).isCancelled();
    }

    public static void getLiquidBlockShape(class_2680 callbackInfoReturnable, class_1922 class_19222, class_2338 class_23382, class_3726 class_37262, CallbackInfoReturnable<class_265> callbackInfoReturnable2) {
        long l;
        block20: {
            block19: {
                boolean bl;
                block18: {
                    String[] stringArray;
                    block16: {
                        block17: {
                            block15: {
                                LiquidInteract module_973884;
                                block14: {
                                    l = a ^ 0x197A853A9F3FL;
                                    stringArray = MixinHelper.string5();
                                    CallbackInfoReturnable<class_265> callbackInfoReturnable3 = callbackInfoReturnable;
                                    callbackInfoReturnable = callbackInfoReturnable2;
                                    callbackInfoReturnable2 = callbackInfoReturnable3;
                                    try {
                                        module_973884 = LiquidInteract.field444;
                                        if (stringArray != null) break block14;
                                        if (module_973884 != null) {
                                        }
                                        break block15;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.a(matchException);
                                    }
                                    module_973884 = LiquidInteract.field444;
                                }
                                try {
                                    bl = module_973884.isToggled();
                                    if (stringArray != null) break block16;
                                    if (bl) break block17;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                            }
                            return;
                        }
                        bl = Globals.mc.field_1724.method_5777(class_3486.field_15517);
                    }
                    try {
                        try {
                            if (stringArray != null) break block18;
                            if (!bl) {
                            }
                            break block19;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        bl = Globals.mc.field_1724.method_5777(class_3486.field_15518);
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                if (!bl) break block20;
            }
            return;
        }
        MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)class_259.method_1077(), (long)-8155325478542005591L, (long)l);
    }

    public static void onEntityRemove(class_1297 object, class_1297.class_5529 object2, CallbackInfo callbackInfo, int n) {
        long l = a ^ 0x6D50D1FF6D16L;
        class_1297 class_12972 = object;
        object = object2;
        object2 = class_12972;
        object = new EventEntity$Remove((class_1297)object2, (class_1297.class_5529)((Object)object));
        try {
            RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)8943190519285722265L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onGameStop(CallbackInfo object) {
        block6: {
            CallbackInfo callbackInfo;
            long l;
            block5: {
                l = a ^ 0x79C051AA463BL;
                callbackInfo = object;
                object = new EventQuit(EventQuit$Reason.GAME_QUIT);
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.PRE))));
                        if (stringArray != null) break block5;
                        if (((EventCancellable)object).isCancelled()) {
                        }
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    GLFW.glfwSetWindowShouldClose((long)Globals.mc.method_22683().method_4490(), (boolean)(5 >> 3));
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            MixinHelper.c("\u00c1", (Object)callbackInfo, (long)6282957936587147188L, (long)l);
        }
    }

    public static void getWeatherLevel(CallbackInfoReturnable<Float> callbackInfoReturnable, int n) {
        Game$9 enum_E21A9E;
        long l = a ^ 0x72A9FA0A1ACCL;
        int n2 = n;
        CallbackInfoReturnable<Float> callbackInfoReturnable2 = callbackInfoReturnable;
        try {
            if (n2 == 0) {
                enum_E21A9E = Game$9.RAINSNOW;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        enum_E21A9E = Game$9.THUNDER;
        Object object = enum_E21A9E;
        object = new EventCancellableImpl16((Game$9)((Object)object));
        try {
            RusherhackImpl49.invoke132.post((Event)object);
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", callbackInfoReturnable2, (Object)Float.valueOf(0.0f), (long)801954630836629338L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void onBlockChange(class_2338 object, class_2680 object2, int n, CallbackInfoReturnable<Boolean> callbackInfoReturnable, int n2) {
        long l;
        block12: {
            l = a ^ 0x1227151E5852L;
            class_2338 class_23382 = object;
            object = object2;
            object2 = class_23382;
            try {
                block11: {
                    try {
                        try {
                            try {
                                if (!string151) break block11;
                                if (Globals.mc.field_1687 == null) break block11;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            if (object2 == null) break block11;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (object != null) break block12;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                return;
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        object = new Game$3((class_2338)object2, (class_2680)object, n);
        try {
            RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.getStage(n2)))));
            if (((EventCancellable)object).isCancelled()) {
                MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((2 & 5) != 0), (long)5314104563923119556L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static void setEntityRenderStateEntity(class_10017 object, class_1297 class_12972, float f) {
        block8: {
            class_10017 class_100172;
            block7: {
                long l = a ^ 0x66FF62862559L;
                String[] stringArray = MixinHelper.string5();
                class_10017 class_100173 = object;
                try {
                    try {
                        class_100172 = class_100173;
                        if (stringArray != null) break block7;
                        if (!(class_100172 instanceof ExtEntityRenderState)) break block8;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    class_100172 = class_100173;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object = (ExtEntityRenderState)((Object)class_100172);
            try {
                if (class_12972 != null) {
                    Object object2 = object;
                    object.rusherhack$setEntityId(class_12972.method_5628());
                    object2.rusherhack$setPartialTick(f);
                    object2.rusherhack$setShouldRenderModel((3 & 5) != 0);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onSocialManagerRemovePlayer(UUID object, String object2) {
        Object object3;
        Object object4;
        EventPlayerConnection$Action eventPlayerConnection$Action;
        EventPlayerConnection eventPlayerConnection;
        EventPlayerConnection eventPlayerConnection2;
        long l = a ^ 0x17E074B70078L;
        UUID uUID = object;
        object = object2;
        object2 = uUID;
        try {
            EventPlayerConnection eventPlayerConnection3;
            eventPlayerConnection2 = eventPlayerConnection3;
            eventPlayerConnection = eventPlayerConnection3;
            eventPlayerConnection$Action = EventPlayerConnection$Action.LEAVE;
            object4 = object2;
            if (object != null) {
                object3 = object;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        object3 = ((UUID)object2).toString();
        eventPlayerConnection2(eventPlayerConnection$Action, (UUID)object4, (String)object3, null);
        object = eventPlayerConnection;
        RusherhackImpl49.invoke132.post((Event)object);
    }

    public static int getTabListBackgroundColor(int n) {
        int n2;
        block10: {
            block11: {
                long l = a ^ 0xF4D3E0B64ECL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        try {
                            try {
                                n2 = ExtraTab.v.isToggled();
                                if (stringArray != null) break block10;
                                if (n2 != 0) {
                                }
                                break block11;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            n2 = ((Boolean)ExtraTab.v.field390.getValue()).booleanValue() ? 1 : 0;
                            if (stringArray != null) break block10;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (n2 != 0) {
                        }
                        break block11;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return ExtraTab.v.method49.getValueRGB();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            n2 = n;
        }
        return n2;
    }

    public static void onUpdateHitResult(float f) {
        float f2;
        block5: {
            long l = a ^ 0x710DA96E3A5EL;
            f2 = f;
            try {
                block4: {
                    try {
                        if (!string151) break block4;
                        if (Globals.mc.field_1724 != null) break block5;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                return;
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        EventImpl3 c_2A19AA = new EventImpl3(f2);
        RusherhackImpl49.invoke132.post(c_2A19AA);
    }

    public static void onMouseMove(long l, double d, double d2, CallbackInfo callbackInfo) {
        long l2 = a ^ 0xBC039991372L;
        EventMouse$Move eventMouse$Move = new EventMouse$Move(d, d2);
        try {
            RusherhackImpl49.invoke132.post(eventMouse$Move);
            if (eventMouse$Move.isCancelled()) {
                MixinHelper.c("\u00c1", (Object)callbackInfo, (long)178172509287142141L, (long)l2);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
    }

    public static int getTabListHeight(int n) {
        int n2;
        block5: {
            block6: {
                long l = a ^ 0x2D8747F3F3BL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        n2 = ExtraTab.v.isToggled();
                        if (stringArray != null) break block5;
                        if (n2 != 0) {
                        }
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return (Integer)ExtraTab.v.string8.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            n2 = n;
        }
        return n2;
    }

    public static void playerHasForwardImpulse(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block14: {
            boolean bl;
            long l;
            block15: {
                String[] stringArray;
                block13: {
                    l = a ^ 0x78DB02E1FB3L;
                    stringArray = MixinHelper.string5();
                    try {
                        try {
                            bl = Sprint.invoke6.isToggled();
                            if (stringArray != null) break block13;
                            if (bl) {
                            }
                            break block14;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        bl = (Boolean)Sprint.invoke6.string26.getValue();
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                try {
                    try {
                        if (stringArray != null) break block15;
                        if (bl) {
                        }
                        break block14;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = Sprint.invoke6.string148();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)(3 >> 1), (long)1035379694374693413L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static boolean isPlayerDestroyingBlock(class_636 class_6363) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x282E5FA86BFFL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        bl = BlockTweaks.field498.field98();
                        if (stringArray != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return (2 & 5) != 0;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl = class_6363.method_2923();
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void onSocialManagerAddPlayer(class_640 object) {
        class_310 class_3102;
        Object object2;
        long l;
        block14: {
            String[] stringArray;
            block13: {
                l = a ^ 0x2D9C39F9AD39L;
                stringArray = MixinHelper.string5();
                object2 = object;
                try {
                    try {
                        class_3102 = Globals.mc;
                        if (stringArray == null) {
                            if (class_3102.field_1724 == null) return;
                        }
                        break block13;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    class_3102 = Globals.mc;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                try {
                    if (stringArray == null) {
                        if (class_3102.field_1687 == null) return;
                    }
                    break block14;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                class_3102 = Globals.mc;
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        try {
            if (class_3102.field_1724.field_6012 < MixinHelper.b("d", (int)13952, (long)(0x3DAE86EB6843E128L ^ l))) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        object = ((class_640)object2).method_2966();
        object = new EventPlayerConnection(EventPlayerConnection$Action.JOIN, object.id(), object.name(), (class_640)object2);
        RusherhackImpl49.invoke132.post((Event)object);
    }

    public static void canOccludeBlock(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block8: {
            Xray module_A93C6F;
            long l;
            block9: {
                l = a ^ 0x45068D7A0CE5L;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        if (!string151) break block8;
                        module_A93C6F = Xray.field171;
                        if (stringArray != null) break block9;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    if (module_A93C6F != null) {
                    }
                    break block8;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                module_A93C6F = Xray.field171;
            }
            try {
                if (module_A93C6F.isToggled()) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)((3 & 4) != 0), (long)2091969115182807411L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void onPlaceBlock(class_1750 object, class_2680 object2, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        long l = a ^ 0x12E12AF289ABL;
        class_1750 class_17502 = object;
        object = object2;
        object2 = class_17502;
        object = new Game$5((class_1750)object2, (class_2680)object);
        RusherhackImpl49.invoke132.post((Event)object);
    }

    public static class_241 onPlayerTravel(class_241 class_2412, boolean bl, int n) {
        EventTravel$Action eventTravel$Action;
        class_241 class_2413;
        EventTravel eventTravel;
        EventTravel eventTravel2;
        long l = a ^ 0x5F000365B065L;
        boolean bl2 = bl;
        class_241 class_2414 = class_2412;
        try {
            EventTravel eventTravel3;
            eventTravel2 = eventTravel3;
            eventTravel = eventTravel3;
            class_2413 = class_2414;
            if (bl2) {
                eventTravel$Action = EventTravel$Action.JUMP;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        eventTravel$Action = EventTravel$Action.MOVE;
        eventTravel2(class_2413, eventTravel$Action);
        EventTravel eventTravel4 = eventTravel;
        RusherhackImpl49.invoke132.post((Event)eventTravel4, (Stage)((Object)((Event)((Object)Stage.getStage(n)))));
        return eventTravel4.getRotationVector();
    }

    public static void noSlowHook(int n, CallbackInfo callbackInfo) {
        block38: {
            CallbackInfo callbackInfo2;
            long l;
            block40: {
                int n2;
                CallbackInfo callbackInfo3;
                block39: {
                    String[] stringArray;
                    block37: {
                        block36: {
                            int n3;
                            int n4;
                            block34: {
                                block35: {
                                    block32: {
                                        block33: {
                                            block31: {
                                                block30: {
                                                    l = a ^ 0x5FE138315AABL;
                                                    stringArray = MixinHelper.string5();
                                                    callbackInfo3 = callbackInfo;
                                                    n4 = n;
                                                    try {
                                                        try {
                                                            n2 = NoSlow.invoke135.isToggled();
                                                            if (stringArray != null) break block30;
                                                            if (n2 != 0) {
                                                            }
                                                            break block31;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw MixinHelper.a(matchException);
                                                        }
                                                        n2 = NoSlow.invoke135.field197 ? 1 : 0;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw MixinHelper.a(matchException);
                                                    }
                                                }
                                                try {
                                                    if (stringArray != null) break block32;
                                                    if (n2 != 0) break block33;
                                                }
                                                catch (MatchException matchException) {
                                                    throw MixinHelper.a(matchException);
                                                }
                                            }
                                            return;
                                        }
                                        n2 = n4;
                                    }
                                    try {
                                        try {
                                            n3 = -1;
                                            if (stringArray != null) break block34;
                                            if (n2 == n3) {
                                            }
                                            break block35;
                                        }
                                        catch (MatchException matchException) {
                                            throw MixinHelper.a(matchException);
                                        }
                                        field218 = 3 >> 1;
                                        return;
                                    }
                                    catch (MatchException matchException) {
                                        throw MixinHelper.a(matchException);
                                    }
                                }
                                try {
                                    n2 = n4;
                                    if (stringArray != null) break block36;
                                    n3 = 5 >> 2;
                                }
                                catch (MatchException matchException) {
                                    throw MixinHelper.a(matchException);
                                }
                            }
                            try {
                                if (n2 == n3) {
                                    field218 = 5 >> 3;
                                    return;
                                }
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            n2 = n4;
                        }
                        try {
                            if (stringArray != null) break block37;
                            if (n2 == 0) {
                            }
                            break block38;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        n2 = field218 ? 1 : 0;
                    }
                    try {
                        try {
                            try {
                                if (stringArray != null) break block39;
                                if (n2 == 0) break block38;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            callbackInfo2 = callbackInfo3;
                            if (stringArray != null) break block40;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        n2 = callbackInfo2 instanceof CallbackInfoReturnable;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                }
                if (n2 == 0) break block38;
                callbackInfo2 = callbackInfo3;
            }
            MixinHelper.c("\u00c1", (Object)((CallbackInfoReturnable)callbackInfo2), (Object)((2 & 5) != 0), (long)5424075801694072637L, (long)l);
        }
    }

    public static void isMobSaddled(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block9: {
            boolean bl;
            long l;
            block8: {
                l = a ^ 0x767257CE195DL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        bl = EntityControl.field351.isToggled();
                        if (stringArray != null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = (Boolean)EntityControl.field351.field59.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)(3 >> 1), (long)626028554550455499L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static void field471(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        block9: {
            boolean bl;
            long l;
            block8: {
                l = a ^ 0x593C71C0B871L;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        bl = Environment.field552.isToggled();
                        if (stringArray != null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    bl = (Boolean)Environment.field552.field446.getValue();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                if (bl) {
                    MixinHelper.c("\u00c1", callbackInfoReturnable, (Object)Environment.field552.field281.getValueRGB(), (long)-6225040208778916377L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
    }

    public static Color getCurrentModelColor() {
        long l = a ^ 0x55769831BCF4L;
        return string96;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static class_2586 getBlockEntityRenderStateBlockEntity(class_11954 object) {
        class_638 class_6384;
        block9: {
            Object object2;
            String[] stringArray;
            block8: {
                long l = a ^ 0x4E8B6245ED93L;
                stringArray = MixinHelper.string5();
                Object object3 = object;
                try {
                    try {
                        object2 = object3;
                        if (stringArray != null) break block8;
                        if (!(object2 instanceof ExtBlockEntityRenderState)) return null;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    object2 = object3;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            object = (ExtBlockEntityRenderState)object2;
            try {
                try {
                    class_6384 = Globals.mc.field_1687;
                    if (stringArray != null) return class_6384.method_8321(object.rusherhack$getBlockEntityPos());
                    if (class_6384 != null) break block9;
                    return null;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        class_6384 = Globals.mc.field_1687;
        return class_6384.method_8321(object.rusherhack$getBlockEntityPos());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static class_243 onEntityMove(class_1297 object, class_243 object2) {
        Object object3;
        class_1297 class_12972;
        String[] stringArray;
        block19: {
            block18: {
                long l = a ^ 0x16968CA83C05L;
                stringArray = MixinHelper.string5();
                Object object4 = object;
                object = object2;
                object2 = object4;
                try {
                    try {
                        class_12972 = Globals.mc.field_1724;
                        if (stringArray == null) {
                            if (class_12972 == null) return object;
                        }
                        break block18;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    class_12972 = Globals.mc.field_1724.method_49694();
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            try {
                try {
                    if (stringArray == null) {
                        if (class_12972 == null) return object;
                    }
                    break block19;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
                class_12972 = Globals.mc.field_1724.method_49694();
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        try {
            if (!class_12972.equals(object2)) {
                return object;
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        object = new EventMove$Mount((class_1297)object2, (class_243)object);
        try {
            try {
                RusherhackImpl49.invoke132.post((Event)object, (Stage)((Object)((Event)((Object)Stage.PRE))));
                object3 = object;
                if (stringArray != null) return ((EventMove)object3).getMotion();
                if (((EventCancellable)object3).isCancelled()) {
                    return class_243.field_1353;
                }
            }
            catch (MatchException matchException) {
                throw MixinHelper.a(matchException);
            }
        }
        catch (MatchException matchException) {
            throw MixinHelper.a(matchException);
        }
        object3 = object;
        return ((EventMove)object3).getMotion();
    }

    public static boolean shouldInstantTrident() {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0x5B2D9BFECB0AL;
                String[] stringArray = MixinHelper.string5();
                try {
                    try {
                        try {
                            try {
                                bl = TridentTweaks.field378.isToggled();
                                if (stringArray != null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (MatchException matchException) {
                                throw MixinHelper.a(matchException);
                            }
                            bl = (Boolean)TridentTweaks.field378.string14.getValue();
                            if (stringArray != null) break block10;
                        }
                        catch (MatchException matchException) {
                            throw MixinHelper.a(matchException);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (MatchException matchException) {
                        throw MixinHelper.a(matchException);
                    }
                    return 3 >> 1;
                }
                catch (MatchException matchException) {
                    throw MixinHelper.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static void X(String[] stringArray) {
        string136 = stringArray;
    }

    public static String[] string5() {
        return string136;
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x77AC;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/mixin/MixinHelper", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            MixinHelper.c[n2] = MixinHelper.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = MixinHelper.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/mixin/MixinHelper" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6B1B;
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/mixin/MixinHelper", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MixinHelper.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = MixinHelper.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/mixin/MixinHelper" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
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
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        MixinHelper.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "b\u0015GUI|~\u000fE\tShn\f\u000e\u0016Rqd\t\u000e6Rqd\th\u001eWyh\u0015";
        objectArray[1] = "(4\u001dLd\u0011]\u0014\u0016Cu^ \f\u0005D|\u0017H";
        objectArray[2] = "0\u0013\bD\u0013$0\u0013\u001f\u0018\u001f+*X\u001f\u0006\u001f>-)O^L";
        objectArray[3] = Boolean.TYPE;
        MixinHelper.i[3] = "java/lang/Boolean";
        objectArray[4] = "y#\u0011\u0010:>e9\u0013L *u:X]$\"s?\u0002\u0010\u0417";
        objectArray[5] = "|z+kg7``)7}#pcb&y+vf8k|/cdb\u04bd";
        objectArray[6] = "`Cs]9\b|Yq\u0001#\u001clZ:\u0010'\u0014j_`]\"\u0010\u007f]:\u046e";
        objectArray[7] = "\u001b\u0017/w\u0013O\u001b\u00178+\u001f@\u0001\\85\u001fU\u0006-ojI";
        objectArray[8] = "\u001bI\u000f?4r\u001bI\u0018c8}\u0001\u0002\u0018}8h\u0006sH'm";
        objectArray[9] = "l\u0007|\u0010;\u000bg\bm_X\u0006r\u0005b4m\u0004c\u0016~\u0018z\t";
        objectArray[10] = "\\vODnB\\vX\u0018bMF=X\u0006bXAL\b[3";
        objectArray[11] = "(\u0012\u0002^\u0014\u00054\b\u0000\u0002\u000e\u0011$\u000bK\u0013\n\u0019\"\u000e\u0011^\u0007\u0000.N\"\u001c\t\u0012&\f\u0016";
        objectArray[12] = Void.TYPE;
        MixinHelper.i[12] = "java/lang/Void";
        objectArray[13] = "3e\u0011\n\u0019p/\u007f\u0013V\u0003d?|XG\u0004w99\u0013R\u000ek(93R\u000ek(U\u0003W";
        objectArray[14] = "bR\u0002P\\\f~H\u0000\fF\u0018nKK\u001dA\u000bh\u000e\u0000\bK\u0017y\u000e\u0011\u0007^\u001c#e\u0013\u001b@\r";
        objectArray[15] = "i\u001d<\fN u\u0007>PT4e\u0004uAP<c\u0001/\fU8v\u0003u\u012e";
        objectArray[16] = "\u0017!P\u001f?l\u0017=PT<s\u000f6ET(2\u0019 Z\u001f!u\u0000:Y\u001f%r\u00126TE%s\u0016}TP p\u001a2TZb_\u0019?[S-\u007f\u0013\u001aYW#";
        objectArray[17] = "D\u0000\u0001*X$X\u001a\u0003vB0H\u0019HgF8N\u001c\u0012*K!B\\\u0000aK%^\u0000\u0003*G>O\u0007\na\u0004\u0005D\u0015\u0001hO0I\u001e\u0003IE5^\u001e\u0003";
        objectArray[18] = "t\u000etS\n\u0013h\u0014v\u000f\u0010\u0007x\u0017=\u001e\u0017\u0014~Rv\u000b\u001d\boR`\t\u0019\u0001~R@\t\u0019\u0001~";
        objectArray[19] = "G\u0016~I|w[\f|\u0015fcK\u000f7\u0004bkM\nmIorAJ|\u0011kl\\\u00177\u0017bcQ\u0001kIKtM\nm*atM";
        objectArray[20] = "\u0016j{\r{w\u0016jlQwx\f!lOwm\u000bP=\u0017%";
        objectArray[21] = "&\f\u0010y4A&\f\u0007%8N<G\u0007;8[;6Sco";
        objectArray[22] = "#H>db\u007f#H)8np9\u0003)&ne>r{x6!";
        objectArray[23] = "n\b\u0006|\u001aEe\u0007\u00173{Kn\f\u0013i";
        objectArray[24] = "0\u000e*\u0010i*,\u0014(Ls><\u0017c]t-:R(H~1+R9Gk:q9;[u+\u001c\u001d#]~33\u001d/R~";
        objectArray[25] = "G\r\u0006=Dy[\u0017\u0004a^mK\u0014OpZeM\u0011\u0015=_aX\u0013O\u03fb";
        objectArray[26] = "t!O%68t!Xy:7njXg:\"i\u001b\t>bg";
        objectArray[27] = "K:\u0013`Q/K:\u0004<] Qq\u0004\"]5V\u0000Q}\u0004";
        objectArray[28] = "i\u00062gd.i\u0006%;h!sM%%h4t<u\u007f0r";
        objectArray[29] = "(2\u0004!\u001b=4(\u0006}\u0001)$+Ml\u0005!\".\u0017!\b8.n\u0005j\b<22\u0006!\n'*-\u0002a\rf&2\u0004!+$(#\b]\f.\"2\u0006a\n-";
        objectArray[30] = ",\u001csJMC'\u0013b\u00050[4\u0014kL";
        objectArray[31] = "R\u0006=20+R\u0006*n<$HM*p<1O<x,or\u0005";
        objectArray[32] = Integer.TYPE;
        MixinHelper.i[32] = "java/lang/Integer";
        objectArray[33] = "wqpd\u0000\"wqg8\f-m:g&\f8jK7\u007fY~";
        objectArray[34] = "M\u0019Aq?[S\u0011[>YOT\u0010zqa";
        objectArray[35] = "\u001f$s<gC\u0014+bs\u001bZ\u001b+d?%J";
        objectArray[36] = "/H\u0001r%a3R\u0003.?u#QH?;}%T\u0012r6d)\u0014\u0007?4q3I\t.$:2_\b82fns+5/}.v\u000f;?`\u0014_\u001e(\"f%";
        objectArray[37] = "$%T\u001dbQ&'X_oYpdTZvT)/AG|\\4dP]dX$>VA J5+I\\~X5+MZaSi\u0005IV|\\3#V]";
        objectArray[38] = "\u0014N-\t@jan&\u0006Q%\u0000`-\rU\u007ft";
        objectArray[39] = "O4\u001dw\u001b:O4\n+\u00175U\u007f\n5\u0017 R\u000e^oC";
        objectArray[40] = Float.TYPE;
        MixinHelper.i[40] = "java/lang/Float";
        objectArray[41] = "EO\u007f%\u000f`N@njecZLe!";
        objectArray[42] = Double.TYPE;
        MixinHelper.i[42] = "java/lang/Double";
        objectArray[43] = "\\Su9jG@IwepSPJ<tt[VOf9q_CM<\u0265";
        objectArray[44] = "*\u001cjl/\u001a*\u0000j',\u00052\u000b\u007f'8D$\u001d`l1\u0003=\u0007cl5\u0004/\u000bn65\u0005+@d,*\u0005.\u000b##.\rk/\u007f%/";
        objectArray[45] = "[L<kDz[P< GeC[) S$UM6kZcLW5k^d^[81^eZ\u00108$[fV_8.\u0019IUR7'Vi_w5#XXQJ.7YkVR>";
        objectArray[46] = "J,hL\rrV6j\u0010\u0017fF5!\u000f\u0016\u007fL0!\u0006\ndNpJ\u001a\u000bEI1l\t:iQ7{\u001b-bK:j\u0010,sD*j";
        objectArray[47] = "/J?KZ9/J(\u0017V65\u0001(\tV#2pzT\u000eeu";
        objectArray[48] = "m\u0005?\u0012%\u0011m\u0005(N)\u001ewN(P)\u000bp?|\t\u007f";
        objectArray[49] = "\\4V%C6\\4AyO9F\u007fAgO,A\u000e\u0013:\u0018i\u0003";
        objectArray[50] = "*\\=o\u0019C(Bt\f\u0012X7G\"r\u000b\u001e#}. \u0010G";
        objectArray[51] = "w4\n4)zw4\u001dh%um\u007f\u001dv%`j\u000eM)v";
        objectArray[52] = ".wA\u0006W\u00142mCZM\u0000\"n\bKI\b$kR\u0006D\u0011(+C^@\u000f5v\bZ@\u000f%`T\u0006`\u0017$kRz@\u000f%`TmK\u0015(q_";
        objectArray[53] = "\u0000?v:U>\u001c%tfO*\f&?wH9\ncbqS?\u0006#v:t.\u001b9xz@";
        objectArray[54] = "SNB|=\u0004OT@ '\u0010_W\u000b?&\tUR\u000b6:\u0012W\u0012`*;4RHL&6#YRA7=\"H]Q7";
        objectArray[55] = "q8ydv\bq8n8z\u0007ksn&z\u0012l\u0002<z+U-";
        objectArray[56] = "\u000e\u001aT\u000ew?{:_\u0001fp\u0006\"L\u0006o9n";
        objectArray[57] = "H\u0015-\u007fx8H\u0015:#t7R^:=t\"U/ha%`\u0011";
        objectArray[58] = "`toKAX`tx\u0017MWz?x\tMB}N)P\u0015\t";
        objectArray[59] = "L!\u001a/NMP;\u0018sTY@8SbPQF=\t/UUS?S\u0433";
        objectArray[60] = "\u0003^\u0015\u0006:)\u0003^\u0002Z6&\u0019\u0015\u0002D63\u001edX\u0019cu";
        objectArray[61] = "eqz#\u001fQykx\u007f\u0005Eih3n\u0001Momi#\u0004Izo3\u0398";
        objectArray[62] = "8{\u0003+(\t8{\u0014w$\u0006\"0\u0014i$\u0013%AA6s";
        objectArray[63] = "?KN\fV5#QLPL!3R\u0007AH)5W]\fM- U\u0007\u03c0";
        objectArray[64] = ".\u0019XIBr.\u0019O\u0015N}4RO\u000bNh3#\u001dS\u001a)";
        objectArray[65] = "\u001ev\u0004\u001bFf\u0015y\u0015T*e\u001b{\u0017\u001b\u0006";
        objectArray[66] = "G\bF\u000b\u0004W[\u0012DW\u001eCK\u0011\u000fF\u0019PMTR@\u0002VA\u0014F\u000b4MG\u0016DD\u0018qM\u000eUL\u0018E";
        objectArray[67] = "7dK_(\u0011+~I\u00032\u0005;}\u0002\u00126\r=xX_3\t(z\u0002\u04f1";
        objectArray[68] = "?UHwA]?U_+MR%\u001e_5MG\"o\rk\u001e\u0004g";
        objectArray[69] = "cQI=$qcQ^a(~y\u001a^\u007f(k~k\f!x!:";
        objectArray[70] = "0sq\f\u000b9,isP\u0011-<j8A\u0015%:ob\f\u0018<6/cV\u0010 ,/y@\u0013)<ue\f) >xsP0\"/tb";
        objectArray[71] = "Fm\u0018[KJFm\u000f\u0007GE\\&\u000f\u0019GP[W^A\u0017";
        objectArray[72] = "^\u0005Vc\u001e\u0002B\u001fT?\u0004\u0016R\u001c\u001f.\u0000\u001eT\u0019Ec\r\u0007XYD9\u0005\u001bBY^/\u0006\u0012R\u0003Bc<\u001bP\u000eT?%\u0019A\u0002Ei.\u0002X\u001bU(\u001e";
        objectArray[73] = "28`)3\u001228wu?\u001d(swk?\b/\u0002'6k";
        objectArray[74] = "\u0019m\u000bN\u0003\u001d\u0019m\u001c\u0012\u000f\u0012\u0003&\u001c\f\u000f\u0007\u0004WLPZ";
        objectArray[75] = "pP5)X\u001apP\"uT\u0015j\u001b\"kT\u0000mjv3\u0001";
        objectArray[76] = "i\u0003n7zhi\u0003ykvgsHyuvrt9+)&92";
        objectArray[77] = "y|03Z\u000bef2o@\u001fuey~D\u0017s`#3I\u000e\u007f 6~K\u001be}8o[Pub>xF\n8G\u001atP\u0017xM;tM\u0010bG9m]\n";
        objectArray[78] = "\u007f\u007f\u007f^3ece}\u0002)qsf6\u0013-yucl^(}`a6\u04a9";
        objectArray[79] = "\\wPC*\u0011WxA\fM\u0013BsAGv";
        objectArray[80] = "bno==$~tma'0nw&p#8hr|=.!d2}g&=~2gq%4nh{=\u000b8`yf`&>c";
        objectArray[81] = "?3<r}0#)>.g$3*u1f=9/u\u0168";
        objectArray[82] = "8w";
        objectArray[83] = "W,&&*\u001bK6$z0\u000f[5ok4\u0007]05&1\u0003H2om.\u000bV*2&?\u000fU;o\u02bb";
        objectArray[84] = " \u000b\"\u001cW\u0010 \u000b5@[\u001f:@5^[\n=1g\u0004\u000fN";
        objectArray[85] = ":\u0015}1\u0019w:\u0015jm\u0015x ^js\u0015m'/;)L.";
        objectArray[86] = "65ZN\fe65M\u0012\u0000j,~M\f\u0000\u007f+\u000f\u001cRU4";
        objectArray[87] = "\b>93p!\u0014$;oj5\u0004'p~n=\u0002\"*3k9\u0017 p\u007f";
        objectArray[88] = "Ag\u00008\u0011F]}\u0002d\u000bRM~Iu\u000fZK{\u00138\n^^yI\u0467";
        objectArray[89] = "Hh<@g\u0002Tr>\u001c}\u0016Dqu\rz\u0005B4(\u000ba\u0003Nt<@[\u0002Jx>\u001cF\u0012Sn2\u0000r";
        objectArray[90] = "2H)\u0015x\u0010.R+Ib\u0004>Q`Xf\f8T:\u0015c\b-V`\u0126";
        objectArray[91] = "\u000bB;]\u0003o\u000bB,\u0001\u000f`\u0011\t,\u001f\u000fu\u0016xy@Z";
        objectArray[92] = "A0x\u001fT}A0oCXr[{o]Xg\\\n>\t\u000b ";
        objectArray[93] = "\u000726o1'\u001b(43+3\u000b+\u007f\"/;\r.%o\"\"\u0001n47&<\u001c3\u007f1/3\u0011%#o\u0006$\r.%\b-&\r20\"7v)#%(,<";
        objectArray[94] = "L\u0012}5\u000bIL\u0012ji\u0007FVYjw\u0007SQ(8\"U\u0014";
        objectArray[95] = "D$!\u0011s%D$6M\u007f*^o6S\u007f?Y\u001ed\r(t";
        objectArray[96] = "\u0016N!s\u0011p\nT#/\u000bd\u001aWh>\u000fl\u001cR2s\u0002u\u0010\u0012#+\u0006k\rOh-\u000fd\u0000Y4s&s\u001cR2\u0014\rq\u001cN'>\u0017";
        objectArray[97] = ":HS\u001d\u0007[1GBRo[?HQ";
        objectArray[98] = "8E[\u0012:\t$_YN \u001d4\\\u0012_$\u00152YH\u0012!\u0011'[\u0012Y>\u00199CO\u0012/\u001d:R\u0012\u0192";
        objectArray[99] = "\r\u001ev-;~\u0011\u0004tq!j\u0001\u0007?`%b\u0007\u0002e- f\u0012\u0000?\u029f";
        objectArray[100] = "\u000fC\u000b\u001ave\u0006M\bS5y\t^\u000fUwc\u0016M\u0012]tdBO\tP~i\u001f\u00026Frg\u0005X\u000fB~I\u0003H\u0003W";
        objectArray[101] = "\u000br<tP:\u0015z&;\u0018:\u000fp>|\u0011!OU?{\u001d;\b|$";
        objectArray[102] = "K5Dz\t(B;G3J4M(@5\b.R;]=\u000b)\u0006\u0019F0\u0001$";
        objectArray[103] = "1}bX\u0017S-g`\u0004\rG=d+\u0015\tO;aqX\fK.c+\u0004\u0000H:jwX\u017c";
        objectArray[104] = "\u0019^4<\u0017J\u0005D6`\r^\u0015G}q\tV\u0013B'<\u0004O\u001f\u00022q\u0006Z\u0005_<`\u0016\u0011\u0015@:w\u000bKXe\u001e{\u001dV\u0018c#f\fP\u0018_";
        objectArray[105] = "oR\r\u001aKroR\u001aFG}u\u0019\u001aXGhrhN\u0005\u0011)";
        objectArray[106] = "\u0007\u0001\u0017:}\u001c\u0007\u0001\u0000fq\u0013\u001dJ\u0000xq\u0006\u001a;T%'GM\u0007\u000fuc\u00066SQ#'";
        objectArray[107] = "\u001f]1FIv\u0003G3\u001aSb\u0013Dx\u000bWj\u0015A\"FRn\u0000Cx\rMf\u001e[%F\\b\u001dJx\u001a^m\u0014J$F\u0578";
        objectArray[108] = "\u001ei2a\u001d`\u001ei%=\u0011o\u0004\"%#\u0011z\u0003Sw\u007fD8";
        objectArray[109] = Long.TYPE;
        MixinHelper.i[109] = "java/lang/Long";
        objectArray[110] = "KQLO\f\u0019WKN\u0013\u0016\rGH\u0005\u0002\u0012\u0005AM_O\u001f\u001cM\rN\u0017\u001b\u0002PP\u0005\u0002\u0012\u0005AM_O;\u001aAM_0\u000b\u0005P\u0007y\u0004\u001f\u001fKM";
        objectArray[111] = "_fc2\u0019rZsh2\u0012iVc*[9Cg";
        objectArray[112] = "b)QzO\u0017~3S&U\u0003n0\u00187Q\u000bh5Bz\\\u0012duE1I\u0016d5Qz~\ra4D\u0007X\u0016y2X3";
        objectArray[113] = "s\u000b%%{Ws\u000b2ywXi@2gwMn1c8%\u0006";
        objectArray[114] = "s\"k\u0014:]s\"|H6Rii|V6Gn\u0018-\u000fo\u0002";
        objectArray[115] = "\u0019\u0016}i\u0001\u0000\u0019\u0016j5\r\u000f\u0003]j+\r\u001a\u0004,8pUP";
        objectArray[116] = "%\u001e\u001a7Y\u000f9\u0004\u0018kC\u001b)\u0007SzG\u0013/\u0002\t7B\u0017:\u0000S\u00e8";
        objectArray[117] = "y&PQ%Yy&G\r)VcmG\u0013)Cd\u001c\u0015Hq\u0002";
        objectArray[118] = "b\u000e=sz$~\u0014?/`0n\u0017t>d8h\u0012.si!dR?+m?y\u000ft>d8h\u0012.s{2\u007f\u0019?3&\u0014{\u00194)[2\u007f\u0019?3,\u0012e\u001d4:m";
        objectArray[119] = "\u0019\u00147y\u0019_\u0004\u0001o[XR\u001c\u0007";
        objectArray[120] = "L,xY\u0002.P6z\u0005\u0018:@51\u0014\u001c2F0kY\u00196S21\u0012\u0006>M*lY\u0017:N;1\u0230";
        objectArray[121] = "\u0000\br2]c\t\u0006q{\u001em\u0016\u0013wpYnM ~qU\\\u0011\byu\\i";
        objectArray[122] = ".M~(&W0Edg]w\rh";
        objectArray[123] = "\u000f_}=tk\u0013E\u007fan\u007f\u0003F4pjw\u0005Cn=gn\t\u0003\u007fecp\u0014^4}cj\u0017Bhx([\u0016HtgVr\u0001T\u007faEq\u000eC\u007fprw\u000fC>Rej\tBt";
        objectArray[124] = "Ph\u007f-*6Phhq&9J#ho&,MR=7w";
        objectArray[125] = "k@i3\u0012\u0019wZko\b\rgY ~\f\u0005a\\z3\t\u0001t^ \u045b";
        objectArray[126] = "\u001d\u0005h!vs\u0001\u001fj}lg\u0011\u001c!lho\u0017\u0019{!ev\u001bYz{mj\u0001Y_ce\u007f\u0017\u0005Z{mj\u0001";
        objectArray[127] = "V)lq>\u0000J3n-$\u0014Z0%< \u001c\\5\u007fq%\u0018I7%\u02f5";
        objectArray[128] = "}\u0016k\u000b\u00178}\u0016|W\u001b7g]|I\u001b\"`,(\u0013K";
        objectArray[129] = "+5P0\u0002x7/Rl\u0018l',\u0019}\u001cd!)C0\u0019`4+\u0019\u045f";
        objectArray[130] = "}6yv\u001f\u0018}6n*\u0013\u0017g}n4\u0013\u0002`\f<iDD*";
        objectArray[131] = "D]#i\u0017eXG!5\rqHDj$\tyNA0i\f}[Cj\"\u0013uE[7i\u0002qFJj\u027c";
        objectArray[132] = "'5\u001c}fD;/\u001e!|P+,U0xX-)\u000f}}\\8+U\u01f7";
        objectArray[133] = "\u0005{M\t\u00165\u0005{ZU\u001a:\u001f0ZK\u001a/\u0018A\n\u0012Hn";
        objectArray[134] = "0=fJYd,'d\u0016Cp<$/\u0007Gx:!uJB|/#/\u01b5";
        objectArray[135] = "\u001e.i{\u007f\u000b\u00024k'e\u001f\u00127 6a\u0017\u00142z{d\u0013\u00010 \u03c3";
        objectArray[136] = "\u0003z\u0013\u0012wq\u0003z\u0004N{~\u00191\u0004P{k\u001e@V\n/!";
        objectArray[137] = "\u007f_q\tq1cEsUk%sF8Do-uCb\tj)`A8\u0283";
        objectArray[138] = "l\u0007i2\u0003Kp\u001dkn\u0019_`\u001e \u007f\u001eLf[}y\u0005Jj\u001bi24Pv\u0018]y\u0005Jj\u001bi";
        objectArray[139] = "\u0014\u0003nE\f\u0016\b\u0019l\u0019\u0016\u0002\u0018\u001a'\b\u0012\n\u001e\u001f}E\u0017\u000e\u000b\u001d'\u01e8";
        objectArray[140] = "zy";
        objectArray[141] = "z:\u0013v<=z:\u0004*02`q\u000440'g\u0000Smic";
        objectArray[142] = "!,%-W\u0013=6'qM\u0007-5l`I\u000f+06-L\u000b>2l\u03f2";
        objectArray[143] = "\u0018o\u001fD&I\u0018o\b\u0018*F\u0002$\b\u0006*S\u0005UZY{\u0019";
        objectArray[144] = "\u0015\r>\u0015\t+\t\u0017<I\u0013?\u0019\u0014wX\u00177\u001f\u0011-\u0015\u001a.\u0013Q<M\u001e0\u000e\fwI\u001e0\u001e\u001a+\u0015>(\u001f\u0011-i\u001e0\u001e\u001a+~\u0015*\u0013\u000b \u001f5?\u0017\u001a-Z\u001c";
        objectArray[145] = "D\u001eNkKgD\u001eY7Gh^UY)G}Y$\bp\u0010?";
        objectArray[146] = "Y$\u0013W$\u000fE>\u0011\u000b>\u001bU=Z\u001a:\u0013S8\u0000W?\u0017F:Z\u054b";
        objectArray[147] = "7/<\u0012sU7/+N\u007fZ-d+P\u007fO*\u0015{\u000e)";
        objectArray[148] = "s\u0017d\u0004i{o\rfXso\u007f\u000e-It|yKv^rboK@Ewan0wCw}";
        objectArray[149] = "M\u000eQ^\u0014\u0004Q\u0014S\u0002\u000e\u0010A\u0017\u0018\u0013\t\u0003GRC\u0004\u000f\u001dQR{\u0011\u0012\u0019w\b_\u001c\u0015";
        objectArray[150] = "r\u0018z\u0000k>n\u0002x\\q*~\u00013Mu\"x\u0004i\u0000p&m\u00063\u044f";
        objectArray[151] = "\u0016\u001eU6?S\u0016\u001eBj3\\\fUBt3I\u000b$\u0014*g\n";
        objectArray[152] = "{U\u0017 ocgO\u0015|uwwL^mq\u007fqI\u0004 |f}\t\u0015xxx`T^|xxpB\u0002 X`qI\u0004\\xxpB\u0002Ksb}S\t*TbqJ6||{qw\u0011|ie0w\u0011|i";
        objectArray[153] = "\u0000/\u001b\\`K\u001c5\u0019\u0000z_\f6R\u0011~W\n3\b\\sN\u0006s\u0019\u0004wP\u001b.R\u001b|J\n/\u0012\u0013~\u0010*+\u0019\u001cf}\u00000\u0011\u0013|Z";
        objectArray[154] = "hp\u0012=c\u0018tj\u0010ay\fdi[p}\u0004bl\u0001=p\u001dn,\u0010et\u0003sq[p}\u0004bl\u0001=r\u0005fv[Vg\biv6{p\u0019Jg\u0006`p\nb";
        objectArray[155] = "JzD*FTV`Fv\\@Fc\rgXH@fW*UQL&FrQOQ{\rvQOAmQ*qW@fWVQOAmQAZUL|Z z@HmWeS\u0005f`Fg_";
        objectArray[156] = "\u000e)eF@`\u00123g\u001aZt\u00020,\u000b^|\u00045vF[x\u00117,\rDp\u000f/qFUt\f>,\u001aW{\u0005>pF\u055f";
        objectArray[157] = "@9\u0006\u001bvfK6\u0017T\u001bbK*#\u001f)\u007fO6\u0013\u001f";
        objectArray[158] = "2T";
        objectArray[159] = "\t\u0007ha\u0000?\u0015\u001dj=\u001a+\u0005\u001e!,\u001e#\u0003\u001b{a\u001b'\u0016\u0019!\u053e";
        objectArray[160] = "\u0010\u0001qr\\A\f\u001bs.FU\u001c\u00188?B]\u001a\u001dbrGY\u000f\u001f89XQ\u0011\u0007erIU\u0012\u00168.KZ\u001b\u0016dr\u00e7";
        objectArray[161] = "y&F0H6e<DlR\"u?\u000f}V*s:U0S.f8\u000f{L&x R0]\"{1\u000f\u0294";
        objectArray[162] = "\"M-Tu[\"M:\byT8\u0006:\u0016yA?waL \u0007";
        objectArray[163] = "\\G*H\r_@](\u0014\u0017KP^c\u0005\u0013CV[9H\u0016GCYc\u0542";
        objectArray[164] = "}cG\fj\u001cayEPp\bqz\u000eAt\u0000w\u007fT\fy\u0019{?UVq\u0005a?cJy\u001dGeINk";
        objectArray[165] = "\u000f\u0005\u0013v\u0019f\u0013\u001f\u0011*\u0003r\u0003\u001cZ;\u0007z\u0005\u0019\u0000v\nc\tY\u0011.\u000e}\u0014\u0004Z;\u0007z\u0005\u0019\u0000v\b{\u0001\u0003Z\u001d\u001dv\u000e\u00035<\u000fP\b\u0016\u0000";
        objectArray[166] = "h\u00123@\fmt\b1\u001c\u0016yd\u000bz\r\u0012qb\u000e @\u0017uw\fz\u001c\u001bvc\u0005&@\u03b5";
        objectArray[167] = "3KaUk\u007f3Kv\tgp)\u0000v\u0017ge.q!J>\"";
        objectArray[168] = "<@V\u0005kQ>^\u001ff`J![I\u001fg";
        objectArray[169] = "r5)\u0013Lmr5>O@bh~>Q@wo\u000fi\u000b\u00110";
        objectArray[170] = "6/\rn\u0000\\*5\u000f2\u001aH:6D#\u001e@<3\u001en\u001bD)1D\u0465";
        objectArray[171] = "\u007f!v=Q$c;taK0s8?pO8u=e=J<`??vU4~'b=D0}6?\u0410";
        objectArray[172] = "JK-\u00076GVQ/[,SFRdJ([@W>\u0007-_UUd\u0159";
        objectArray[173] = "\u001b\u001e-vtx\u0007\u0004/*nl\u0017\u0007d;jd\u0011\u0002>vg}\u001dB+;eh\u0007\u001f%*u#\u0013\u0019#vO@\u001d\u0014#6Ee\u0015\u0018\t7k}\u001b\u0002/6r)0\u001e+/oc\u0013*%;s~\u0011\b\r*g}\u001c\u0005)+Gn\u0017\t9+";
        objectArray[174] = "s/e?]\u0006o5gcG\u0012\u007f6,rC\u001ay3v?N\u0003uscrL\u0016o.mc\\]{(k?f>u%k\u007fl\u001b})A~B\u0003s3g\u007f[WX/cfF\u001d{\u001fcrD\u0014n2w\u007fK4n<ryF\u0010o\u001carJ\u0000o";
        objectArray[175] = "lTP|\rIpNR \u0017]`M\u00191\u0013UfHC|\u0016QsJ\u00197\tYmRD|\u0018]nC\u0019\u0016";
        objectArray[176] = "4[\r@.m(A\u000f\u001c4y8BD\r0q>G\u001e@5u+ED\u0226";
        objectArray[177] = "ug'\u0019 2ug0E,=o,0[,(h]`\u000e{n";
        objectArray[178] = "[0`a\u001f\u0016[0w=\u0013\u0019A{w#\u0013\fF\n%}DF";
        objectArray[179] = "l\u0004xW\u0011EZ!xW\u0006\u0019V.b\u001c\u0006\u0007V;emTY\u0001p-";
        objectArray[180] = "\u0004y\u0019Z[\u000b\u0004y\u000e\u0006W\u0004\u001e2\u000e\u0018W\u0011\u0019C_G\u000f";
        objectArray[181] = "\\P\bo\u001e%@J\n3\u00041PIA\"\u00009VL\u001bo\u0005=CNA$\u001a5]V\u001co\u000b1^GA\u03fd";
        objectArray[182] = ":i.\u0001uq:i9]y~ \"9Cyk'Sh\u0019-";
        objectArray[183] = "-]\u0000$5:-]\u0017x957\u0016\u0017f9 0gF?a";
        objectArray[184] = "*\u0018D+aK6\u0002Fw{_&\u0001\rf\u007fW \u0004W+rN,Dqp`V \u0018kdpU\u0004:j";
        objectArray[185] = "\\b\u0012](\u000f@x\u0010\u00012\u001bP{[\u00106\u0013V~\u0001];\nZ>\u0007\u00164\u001eVb[:\b\u001f]t\u0010\u0001?\b\u0000T";
        objectArray[186] = "p$HE)\u0016l>J\u00193\u0002|=\u0001\b7\nz8[E:\u0013vxN\b8\u0006l%@\u0019(Mh9]\u0007?MV\u001bF\u00132\rS3Y\u000e7";
        objectArray[187] = "]j\b\u000bBB]j\u001fWNMG!\u001fINX@PM\u001c\u001c\u001c";
        objectArray[188] = "(\u0000n~\u0001'4\u001al\"\u001b3$\u0019'3\u001f;\"\u001c}~\u0012\".\\l&\u0016<3\u0001' \u001f3>\u0017{~6$\"\u001c}\u0004\u000131\u0017e";
        objectArray[189] = "=ah3FQ!{jo\\E1x!~XM7}{3UT;=jkQJ&`!mXE+v}3qR7}{IFE$vc9uG&z`s";
        objectArray[190] = "Du||\u0001~Z}f3\\\u007f\\qkp\u0001XZfo|B";
        objectArray[191] = "l&W1Tdr.M~9~k7@\"\u001bei5";
        objectArray[192] = "k\u0014\u001c,8lu\u001c\u0006cUvm\u0019\u000f.bpn\u001b";
        objectArray[193] = "J<c\bNLT4yG,PS)";
        objectArray[194] = "\u001em=\r;Y\u001em*Q7V\u0004&*O7C\u0003Wp\u0010e\u0004";
        objectArray[195] = "}O&\u0019\"\u007f}O1E.pg\u00041[.e`uk\u0004|'";
        objectArray[196] = "BEMxz/BEZ$v X\u000eZ:v5_\u007f\u0000e%u";
        objectArray[197] = "\u001b\noo\td\u0010\u0005~ tq\u0002\u001f|c";
        objectArray[198] = "[j9?X\"Gp;cB6WsprF>Qv*?C:Dtp\u057d";
        objectArray[199] = ".Mm\b-K2WoT7_\"T$E3W$Q~\b6S1S$\u0230";
        objectArray[200] = "'$\u0017U16;>\u0015\t+\"+=^\u0018/*-8\u0004U*.8:^\u001e5&&\"\u0003U$\"%3^\u040e";
        objectArray[201] = "JA8Up:V[:\tj.FXq\u0018n&@]+Uk\"U_q\u01d2";
        objectArray[202] = "\u001d'L_v<\u0001=N\u0003l(\u0011>\u0005\u0012h \u0017;__m$\u00029\u0005\u02dd";
        objectArray[203] = "\u0003w\u0006S<^\u0003w\u0011\u000f0Q\u0019<\u0011\u00110D\u001eMADg\u0001";
        objectArray[204] = "h\u0015\r\u0000\u0004Kh\u0015\u001a\\\bDr^\u001aB\bQu/H\u001c_\u001b\"\u0013\u0015O\u001aQYIA\u001b^";
        objectArray[205] = "v\b\u000bd!-v\b\u001c8-\"lC\u001c&-7k2Nxz}<\u000e\u0013+?7GTG\u007fu";
        objectArray[206] = "8*#dZ;$0!8@/43j)D'260dA#'4j/^+9,7dO/:=j8M 3=6d\u00e5";
        objectArray[207] = "\u0012%\u001fzy\u001b\u000e?\u001d&c\u000f\u001e<V7g\u0007\u00189\fzj\u001e\u0014y\u001d\"n\u0000\t$V$g\u000f\u00042\nzN\u0018\u00189\f\u0004g\u000f\u00042\n\u0001{\n\u001c#\u001d";
        objectArray[208] = "\u0013q;3%9\u000fk9o?-\u001fhr~;%\u0019m(36<\u0015-=~4)\u000fp3o$b\u0019m(t#5RJ\u0011t/%\u0012F2i>8\u0005";
        objectArray[209] = "`f";
        objectArray[210] = "mBo\u0010!]mBxL-Rw\txR-Gpx*\u000e~\u00016";
        objectArray[211] = "\u0019\u00033eK1\u0005\u001919Q%\u0015\u001az(U-\u0013\u001f eP)\u0006\u001dz\u0159";
        objectArray[212] = ",\u0005O\u0014\u0016D.\u001b\u0006l\u0019H7\u0018Z\t\u001a";
        objectArray[213] = "\u00005L;D\u0015\u001c/Ng^\u0001\f,\u0005vZ\t\n)_;_\r\u001f+\u0005\u026b";
        objectArray[214] = "\u0013Wg(#\u001d\u0018XvgA\u001e\u0017Q";
        objectArray[215] = "(s\u000f&\r34i\rz\u0017'$jFk\u0013/\"o\u001c&\u001e6./\r~\u001a(3rFz\u001a(#d\u001a&:0\"o\u001cZ\u001a(#d\u001a[\u001c4\"d\u0006";
        objectArray[216] = "\t<]a|A\u0015&_=fU\u0005%\u0014,b]\u0003 NaoD\u000f`[,mQ\u0015=U=}\u001a\u0005\"S*`@H\u0007w&v]\b\u0005_6CU\u0016>S!i";
        objectArray[217] = "]9\rTxBA#\u000f\bbVQ D\u0019f^W%\u001eTcZB'D\u001f|R\\?\u0019TmV_.D\boYV.\u0018T\u050d";
        objectArray[218] = "\\\u0011<\u0005\u0014^@\u000b>Y\u000eJP\buH\nBV\r/\u0005\u000fFC\u000fuN\u0010N]\u0017(\u0005\u0001J^\u0006u\u00c4";
        objectArray[219] = "\u001a#\u0001nIc\u001a#\u00162El\u0000h\u0016,Ey\u0007\u0019Ft\u001c<";
        objectArray[220] = "b[E\u0016?\u0003b[RJ3\fx\u0010RT3\u0019\u007fa\u0007\u0000dX";
        objectArray[221] = "H=\u0000W{cT'\u0002\u000bawD$I\u001ae\u007fB!\u0013W`{W#I\u0104";
        objectArray[222] = "G}\u001e\"\u0015Z\u00175L:\u00141\u023f\u0005\u0018;\fX\u00079C`\u0014_\u001b";
        objectArray[223] = "#\"LqW\u0006i\u007fI\"\u00169b3\n.CCx'\u001a-\u0002Vu2>4GAx/\u001a5.Ku!A\"\u0014V\u007f~\u0016N";
        objectArray[224] = "qb\u0010xE\u0002-n\u0016.\u001bl-j\b)\u001a\u0000\u001f8OtElxvK-\u0010\u0005,{\u00063}";
        objectArray[225] = "j\u0014{vK\f,PfwL~\u0012)@D}7\u00183\u001c0\\\u0019,\u0003nv\u0018\u0004-\u0004";
        objectArray[226] = "%{wc2U/t4s%-{t0a,AI t>p-%x/b1\\~%#o&-";
        objectArray[227] = "(X\u0013mdH+\u0006\u001co=%u\u0003\u001f7<HN\b\u0005=6^y&\f!_\u0015eZ\u0005=6Ah\u0017\u001bP";
        objectArray[228] = "\\YE?L\u001f\u0001PE\"\rd\tVH=\u001b3Z\u0007\u001c`w_\u0016ZO&\u0011\u001b\u000e\u0006G9";
        objectArray[229] = "1\u0011:?}rp\u0016+k%I\u0274+mx\u007f2iB8e%p|";
        objectArray[230] = "],.jGF\u0017,04Nv\u00a1\u001cq5E\u0019\u0000,;5[G\t";
        objectArray[231] = "\u001b\u0006N}M1H\u0002\t'.\u04e1']\u001a+^,K\u0005\u000f&_W\u0017\u0015K#C>C\u0018\u0006=.";
        objectArray[232] = "H\u001eo8+HE\nahMIN\u0007_}$IN{an,^X\u001f|ptZ#\u0010ajt@M\u001dud$&";
        objectArray[233] = "/!Y\u0013f0q1\u000bEk\nt0\u0000R;lyM_Pkdlp\u0015T*k\u0016";
        objectArray[234] = ",E\u00196\u000e\bgX\u001b(\u0012reP\u001c2nKdZH8\tHhI\u0015;nKdZH8\tHhI\u0015;nKg\u0005H)TBdO\u001e:n";
        objectArray[235] = "\u0002\u001fPZ\u001a\u001c\u0000\u0014W\u0007\"\u03abk\u0017QW[\u0015\u000f\u0013VR\u0018y[\fU\u000fO\u0010\u000f\u0001\u0018\u0011\"";
        objectArray[236] = "P?X\u0007m\t]+VW\u000b\u0000A6RXb\u0003;?\\_s\u001c_\"B\u0007wg";
        objectArray[237] = "vAEVjc'B\u000fM3\u0002&_\u001bCbc+C}P2o5\u0003\fR6k18GE:l7\u0005\rA{cM";
        objectArray[238] = "p0\\\u0011`Fog\u0018\t\u001f@rpC\u001aeZf`@[pWsAG\u0010tYBm_\u0016cKWlXw%\u0004rbRN{Gte@w";
        objectArray[239] = "\b\u0015}Ps#K\b/\u0001'Xq.\u00060JcUM{Q1 H\u001f*\u0005";
        objectArray[240] = "kZ-F(&4W-C~Z<G?\u001c/\ro\u0016jHCc.Yl\u0013?<#YiE";
        objectArray[241] = "\u0010-yFo\u0005N=+\u0010b?G&?\u0000:EEA\u007f\u0005bQS|5\u0001#^)";
        objectArray[242] = "r;c0\u001dD'-!'eK{747\u0005/s>:3\u001eKn b7e";
        objectArray[243] = "~ MCP\u0005|!V\u0015.Ad\"(\u0015_\u0004})AARIcD";
        objectArray[244] = "v V\u0003\u0011W|>\u0010\u001d\u001f4(6\u0013\u0007\u001aX\u001afPWF\u000eM`\u0015\u000e\u0007K2?\u000f\u0005\u0000\nMa\u0015V\u0013Np+\u0011\u0017\u001c4";
        objectArray[245] = "DJm\u0004[\u001b\u0007W?U\u000f`:k\rqb[\u0019\u0012k\u0005\u0019\u0018\u0004@:Q";
        objectArray[246] = "B%\\l:}\u0012'\u001e$jB\u001e.\u0010=`.,yRg?~{z\u000blz&\u0005{\u0014%a {";
        objectArray[247] = "\u000frz_[9P)~H\\@\u04a3\u0014!_\u001a;Q}tB@yD";
        objectArray[248] = "\u0006!8\u0004\u001cXT<!L\u00143S95Z\u0000d\u0000``\u0001Q3\u0006\"1D\u0013LY8:CR";
        objectArray[249] = " D?)\u0015;#\u001at)oa/Wd*\u0003S{\u00168uP\u0004rZ;)\u0002m&Wv7o";
        objectArray[250] = ">\u0007R$\\gz\u0006\t}D\u0004\u0176cPsLe;\u001bW$Znj";
        objectArray[251] = "6\u0007UR;+s\u0019EA0Nh\u001f[X='keRV:6t\u0001OHb2\u000f";
        objectArray[252] = ";\"lW\r.\u007f1i\u0017\b\u0017\u0534]4\u0011\\yz`~\u0015\u001dv\u0000";
        objectArray[253] = ":<LT\u001dH18FVR5Z\u001fcs{sG\t\"\u000fJ[ak_\u0004NQc$";
        objectArray[254] = "-gFt7m{x\u0006&o\fyhBG8jzhDp/7Z\u0005\u0005~/ijwGw/0&\u0005";
        objectArray[255] = "bj[_R\u0018=1_HUa\u0122\f\u0003@L\u0018$u\\\u001bH\u000f#";
        objectArray[256] = ".eJpoXs J'\f\u001cx#_L=\u0014r%R+0\u001da8#'i\u000f&>M*}\u0001vX\u0013=3\u0000r1G0~\u001e\u001f";
        objectArray[257] = "aI\u0019<\u001d~;\u0016\u0011\"\u0014\u00026G\u0019\"\tUe\u001aM{X\u0002aFD:\u001f| IL-\u000b";
        objectArray[258] = "e\u001c\u0017\u0002dleAUXb\u0000\u020by\u0017\u001e)n%D]\u001aha_";
        objectArray[259] = "w:\u001d\u000b`\re\"\u001eo\u0185ad7\u001e\u0010t\u0013p$B\u001f\u0004Qkc\u0018\u0002m\u0005f.\u0006o";
        objectArray[260] = "z#\u0016#\u0001\u0019. PqK%&qV \u001cI\u0014&\u001bzC%z`C|\u0004\u001f2vF|\u0000%";
        objectArray[261] = "\u0010T\\)1\"\r^\u0003~]}\u000fES~1OX\u0004\b!f\u0018XECf>d]IWua\u0018\u0006S\u000bb%sSEIu]}\rXKb9`\u0013\u0000O\u00198w\u0003AH}%i[E3|2y\u001aBWa,!\u001e9\u0003hb|\u000fPWe/bb";
        objectArray[262] = "zA?b^<y\u001ftb$fuRdaHT!\u0013?7\u001a\u0003|D<}\\h)R~j$3i\u0011`kMgd\\~\u0006";
        objectArray[263] = "gt\u0019i|%/cIl1F2w\u000f\u0012h> fsjbzd&I4r(2+s";
        objectArray[264] = "p7,#5:,;*ukT,?4rj8\u001ems(1T'/$}j)y\"x-\rd8m,\u007fd05 2\u0012";
        objectArray[265] = "y;o\u0019O4%+.\u0014US.02\u0002C\u0004~mf\\\u0011Sy:0\u0014I6{!f\u001cI";
        objectArray[266] = "\u0010\u0015v(2XUCa2o#ELu-\u0004NVwz43DUs{5\"GFc\u007f5$N*\u0012'o'AKOqi-A*\u0012ac1Y\u0017Xe\">#\u001aY$62JNTi(_";
        objectArray[267] = "\nPvx\t\u0001T@$.\u0004;S[0 G\\U@#%kVX@-;5\u0002_\\+3STCZv;5";
        objectArray[268] = "]Ed6TGX[fpM\"\u001aM|tIe\n$}fEZ\u001f@`x\u001d^d\u001dyu\u001bR\u0001\u0018gw]Kd";
        objectArray[269] = "2B@&op6\u001eU\"S\"lOK6\u0004u3\u0012\u0010Z1tpGHam%hO";
        objectArray[270] = "gjjK\u0006*&m{\u001f^\u0011\u026eP8OW/dkyHF{<";
        objectArray[271] = "\u001f\nJ1\u0000t\u0019\fT:\u0002\t\u01c22\u0002{Wg\\\u000fH\u007f\u0016h&\u0002I>\u0002dOVDs\u001c\t";
        objectArray[272] = "y\u0002\u0017OlI&\u0017U\u0017\u001cT{\u0000#BzD{\u0018\fFp/,\u0006YEf\u0012f\u0002\u0018J\u001c\u001fgC\fFuKj\u000e\u0012+";
        objectArray[273] = "C2Rwoy\u0019k\u0017sj\u000b\u00043kr~wxoV+lj\u0019>Uaw3x";
        objectArray[274] = "\u0016=\u0006K\u0019\u001b\u0002.ZDi\u0006\u0005*>Y\u0015\u0014\u00120:]\r\u0014\u0005V\u000b\r\u0004\u0011S'\t\t\u0000\u0015h";
        objectArray[275] = "\nx\u0010Op5\u0015/TW\u000f3\b8\u000fDu)\u001c(\f\u0005`$\t\u001b\u0006Ss(\u001c'3Hd*u8\u0006R~-\u0016z\u000f\u0012kI";
        objectArray[276] = "\"f``\f\u0006 mg=4\u0398K=k!U\\3:<7^\r";
        objectArray[277] = "~dlC\f\u0003$=)G\tq>ek[\u000b\u001dE9vG[I\u007fglJ\u0004\u0011E9wZ\u0002\u001b7c.\u001f\u0006\u001eE";
        objectArray[278] = "^}`\\F`Lec8\u039c\fO`hUDh\n}lV";
        objectArray[279] = "1-ahY?'9cx#:0)Ze_4:3\u001foM.,2eaQe6U";
        objectArray[280] = "2\"X<\u001b_q'K1\u001d3\u02e0]O>\u0007Bo>\r7GW\u000b";
        objectArray[281] = "`[v%n\u0019.\u0015 \"+`\u0475j'h>\u001ca\u0013i&h\u001b$";
        objectArray[282] = ">\b]\u001d]^d\u0014\r\u001b\u000f`\u045edV\r\\\u000e\u007fY\u001c\t\u001d\u0001\u0005";
        objectArray[283] = "k\u0005#\u001c<\u0019>\u0011.\u001fap+jv\u001c<\u000e;\u000f5\u001e:\u00116";
        objectArray[284] = "<R\u0012\u0004f~cGP\\\u0016y(g\u0004\u0006}u7H\u0000\f\u0016\")\u001d\u0003\u001a+h-\\\f`";
        objectArray[285] = "^\u0012|9/\u0002\u001d\u0006u+,\u007f\t\b`!m!\u000e\bz%\u0011\u0004\u000e\u0017v,rF\u0007WcH";
        objectArray[286] = "{kc\u0013!.0)b\u0000uB,1l\u0005|\u0015|i1[(B'?`\u0019k&:!8\u001d";
        objectArray[287] = "V[a\u001a\b?_Q3@s'CC\rR\u001f5RR\u0014K\u001c<Rc=Z\u000f!TRP\u0010\tm@EmZ\r,O?`[L8CV4V\u0001&.";
        objectArray[288] = ":m# \u000649>~r]Lx5 f[ Y8!wR6F2+v[L9/vuEqs+7z?";
        objectArray[289] = "\u001d\u001bD\u0003=eY\bAC8\\\u015fd\u001f\u000e-=\u0019\u001c\u0018Y;6H";
        objectArray[290] = "{&ny\u00109|mb\u007fPS5\u001dz+[\"#~8\"\u001b7";
        objectArray[291] = "6Sy\u0000+2kN?\u001a*J\u03a0/9\u0006&1iFl\u001b|s|";
        objectArray[292] = "z\\\u001b[/K~\u0000\u000e_\u0013\u0019$Q\u0010KDNz\u0006H'~\u0010&M\bNi\u00185\u0007";
        objectArray[293] = "zie=z>'5u#&A%gs\"\u007f-\u001732y(}@vt+u'$3i/vA%en:c%8{6>\u0018";
        objectArray[294] = "\u007fR\u001exOF{\t\u0007b4\u0014\u001cR\u0017 O@w\u0007\u0001bX8x\\EcLS-J\u0007t4";
        objectArray[295] = "@uf\u0013\\s\u0015c$\u0004$u]b7\f_YKy9\u0012ISMd3h@r\u001cd&\u0003\u0015d^s^R^)Jec\u0018ZhE\u001f";
        objectArray[296] = "\u0012a8\u000fb\u0010Hhj\u0002rsNcfS\u0003\u0017B2xFhBTpo>";
        objectArray[297] = "\u0006\u00132p,E\u0004[/}o'\u01c0jwe.\\X\u0003\"xt\u001eM";
        objectArray[298] = ".JQV//f\\TV+\u0015yWU\u000e<B&\f\u0001[P,k_\u0004\u0015jd}Z\u0004\u0011";
        objectArray[299] = "pL.})x+Z()Dg!B$#(Uv\u0003\u007fuu\u0002qD%>.z/G<+D";
        objectArray[300] = "\u0018\u001aL;a)\u001bI\u0011i:QNOTF?=LiOd<<J^OzXk@BBf48XDP{X";
        objectArray[301] = "\u0006@[\u0000cwZL]V=\u0019ZHCQ<uh\u001a\u0005\u0001d\u0019QXS^<d\u000fU\u000f\u000e[ CZ\u0001Z'\u007fNZ\u0004\f[\"QEY\n \u007fXEDK[";
        objectArray[302] = "Ds>@\u001bb\u0013rf@K\u0019\u0013y}BCc\u0011\u001e=G\u001bw\u0007#wCZx}'j\u0004W(\u0006pk\\Wx}";
        objectArray[303] = "~E{\u00106.l]xt\u0454B)I!\u0017,x}\u0018u\u0010?";
        objectArray[304] = "\u001cm:\b<\u001dIy7\u000bat\u0132\u0002oYmJ\u0018k:M`IE";
        objectArray[305] = "-\tLv+S-\u001c\u0019a8hz\u0006\u0018u9?-WD-UQz\u0007\u000f}%\n+\u0006\u0010~";
        objectArray[306] = "(.@UE\b(,\u000bS\\bkjK\fT\u0018q~[\u000f\u0015\u0019|k}\nE\u0003mfq\u00009\u0007~vH\u0017]\u001a`.Ll\t\u0013.s]\u0005]\u001ecm0";
        objectArray[307] = "\u000f\u0004BiD\u0014_\u0016Q6\u0006%s?q\u001cta5BW0\r\\\u0004\u0012E#R\u001e";
        objectArray[308] = "0$f\u0017\u0005Sr\u007ffWn\u0452\u000b),\u0014\n]b}!Y\u00140";
        objectArray[309] = "kS\u0011\\(\u0015;\rH\u001c\"h\r~/,\u0018hkS\u0011\\(\u0015;\rH\u001c\"";
        objectArray[310] = "2\tI\rlUk\u0002R\f`0\u056c2\u0017\u0007a^s\u000f]\u0003 Q\t";
        objectArray[311] = "QF\u001eY#\u001eQSKN0%\rE[^:I?\u0011\u0016\u0005a\u0019hMH_%^\fPV\u0007!%\rGFF&A\u0010Y\u001eB]";
        objectArray[312] = "jL\u000b\u0011\"H8O\nV /\u0412,A\t:L+]\u001aT6A<,";
        objectArray[313] = "9n{rHW~pj\"N5GO_\u0016n59n{rHW~pj\"N";
        objectArray[314] = "r1>fI\u0004o;a1%[m 11Ii=emj\u0015>rl)kLWm2 2%";
        objectArray[315] = "2~ ~C\u0012-)df<\u00140>?uF\u000e$.<4G\u00031\u000f;\u007fW\r\u0000##y@\u001f\u0015\"$\u0018\u0006P0,.!X\u00136+<\u0018\f\u001fr!2qX\u0012??_";
        objectArray[316] = "r\u001e\u0010fg>:]Vb2X.\bQy<4\u001c^\u0011#cfK\u000bPu4?6U])dXq\u001f\u001cw!e;\u001b]x[a0XR%=)s\u001eVp[";
        objectArray[317] = "UBd kO\u0014M.c\u0016\\GGcwQL._es{DJ\u001axwx\"UBd kO\u0014M.c\u0016";
        objectArray[318] = "\u0014\\[i6s\u0019HU9PE%t0;5vF_^6!x\u0016";
        objectArray[319] = "o\u0012XSk\u000bm\u001fC\u0012)f\u01eeu\u0004\u0005tW,\u0018\u0006\bo\u0016n";
        objectArray[320] = ";\u0016lo\u0010\"o\t{yOOo\tlLu3{\r}x\u0011vf\t~\u001e";
        objectArray[321] = "qp&-UE2r 2X $#d\rVD6#B\u001cu .!y+DD3?!/?";
        objectArray[322] = "d:6|\u0004\u001c3;n|Tg?*jy5]'fa{\b\u0017#'n\u0001\f\nd*>z[\u000b<*n\u0001";
        objectArray[323] = "I~LI~g[fO-\u0423\u000bBbDU&t\u001e)KG";
        objectArray[324] = "&,/~)U oq <4y=kx4XKj(&m\r\u001cjh\u007f>Wp4uh!F\u001c";
        objectArray[325] = "qN{|5\u001e-\rlurn(\u001au\u007fm\u0002\u001aI5#:QMMs.d\u0014p\u0007woknw\r8qpS=\ty~\nT7Fge7\u001e3\u0007h\u001f0\u0014|\u0019s\"z\u0010=\u0016\t/{Q)\u001a`{v\u001c7w";
        objectArray[326] = "d\u000f)\u0001wf5O7\u0007r\u0006\u00139\t+VW^E%\u0016a{>\u0014e\bg~";
        objectArray[327] = "$g\bASIt=^JU4\u01b5\r\n\tYU\"u\r^O^s";
        objectArray[328] = "_F\u0019N\u0000z[]_S\u000b\u0001\u04c4:\u001d_\u0000p\u0000Y_V@ed";
        objectArray[329] = "Q\n~M\u0004%\t\u001fsL\u007f,\u0005\u0018rZ\u0013\u001eR\\)\u0004BIR\u001e#S\u0005t\u0018\u001ab\\\u007f";
        objectArray[330] = "hBBi}\u00124\u0013Za\u001aLg\u0006_kv~:A\u00055\u001a\u00134\u0007V}#Mw\u0001Qo\u001a\u00135FNa'\u0012jJ\u0007c\u001a";
        objectArray[331] = "d\u0004\u0006@dD4LTXe/\u04c8|\u0000\u0001>Q7\u0019C\u00038N:";
        objectArray[332] = "r\b@\u0014(4,\u0018\u0012B%\u000e:d\u0007Do\u007f/\u0007EM/jK";
        objectArray[333] = "]K\u001f{6{V\u0002\nxOrUF\u000f\u007f#@\u0001\u0007S$v\u0017W\u0003\u0002`tfU\u0007\u0006dO";
        objectArray[334] = "_xh\t\u0004?\u000f\">\u0002\u0002B\u0447\u0012jA\u000e#Yjm\u0016\u0018(\b";
        objectArray[335] = "-\u00178%\u00161?\u000f;A\u03a8]z\u000bh/\b`0\u000f) ";
        objectArray[336] = "E\"2\u000f?<\u0015j`\u0017>W\u03a5Z7A+6C\"0\u0016==\u0012";
        objectArray[337] = "n\u0001pT\u0016 &B6PCF2\u00171KM*\u0000Aq\u0011\u0012yW\u00140GE!*J=\u001b\u0015Fm\u0000|EP{'\u0004=J*\u007f+\u0005s@V &\u0005v\u0016*\u007f,G2\u0017L7o\u00016B*";
        objectArray[338] = "zCk\u0005 \ryNk\u0005<t\"EW\u001b;\u0012,eg\u000b=\u0012/Wp\u0011\u0013\u001f?_m\u0006ZN9\u000fd\u001ag\u0004=Nk`";
        objectArray[339] = "'@\u00176B6e\u001b\u0017v)\u039d\u001cF\u00111\u0015>\u007f\u0004J1U";
        objectArray[340] = "RI\u001aEB]\\UQ_%I^J\u0005Xr\u001e\u0004\u001aZ4HIDV\u0006NFU\u000fL";
        objectArray[341] = "%*>\u001fm\t72={\u016der6n\u0015sX82/\u001a";
        objectArray[342] = "NC's^\bQ\u001d.*7\u0019[\u000b\u001a'K\u001b]\u0003_<\u0007\u0019\u0001\u001a6#Y\u0010Xs";
        objectArray[343] = "}}\nFI` `L\\H\u0018\u0118\u0001HE\u0000gvy\u0015XF}w";
        objectArray[344] = "8hq\u0006\u0011\u001dl9%\u0001\u0002'mo6?\u0002K\u0002g%\u0004\u0017\\fz;\\\u0013'";
        objectArray[345] = "\u0003W~vk S\u001f,njK\u044b/xdn0_I9{q(F/xvh&YC&k\u007f9H/xvh&YC&k\u007f9H/";
        objectArray[346] = "~i5.&_*v\"8y2$`\u000e9\fH\"f/3C\b?*'%~B;k(_";
        objectArray[347] = "H\u007fJL\u0011[Bp\t\\\u0006#\u0016p\rN\u000fO$$I\u0011W#H|\u0012M\u0012R\u0013!\u001e@\u0005#";
        objectArray[348] = "0\u0012\u0004Z\u0019\u0003'\u001a\u0017\u0010e\u000f0\t\u0007L\t=`JX\u0014eVlOV\u0017U\r<\u001f\u0019OeP'D\tQX\u001a#\u0005\u0006+";
        objectArray[349] = "yPx\u0012(x\u007f\u0014s\u001cl\u001d\u04f5o,@i`{\u0012i\u000b\"$'o,@(%<\u000bu\b;p!o,@(%<\u000bu\b;p!o,@(%<\u000bu\b;p!o,A0}3\u001djK?'0o'\u0001my/\u0006s\f gB";
        objectArray[350] = "NU\u0018\u0006&oJ\t\r\u0002\u001a=\u0010X\u0013\u0016MjN\nMz /\u0001J\u0014\u0006%#\u0015YK";
        objectArray[351] = "\u0013\u001dhU\"\u0005\u0001\u0005k1\u01b1iD\u00018_<T\u000e\u0005yP";
        objectArray[352] = "X>v'\fT\u0010}0#Y2\u0004(78W^6~wb\b\u0002a+64_U\u001cu;h\u000f2[?z6J\u000f\u0011;;90\u000b\u001d:u3LT\u0010:pe0_\u000f>:?JQ\u0013u X\tI\\:w>A\n\u001a>\"X";
        objectArray[353] = "/7l:r@{({,--{(l\u001a~R\u0014>y0fIw|pps-";
        objectArray[354] = "\u001f\u001fc7gJ\u0019[h9#/\u04fc 7jrM^E1.yC\u001a";
        objectArray[355] = "\u000f;m\u007fW{\bpay\u0017\u0011B\u0000y-\u001c`Wc;$\\u";
        objectArray[356] = "E`LODV\u000f`R\u0011Mf\u0182P\u0013\u0011L\u0014\u0006!N^\u001e\u001a\u000eP\u0013Z\u0012\b\u0005mY^S\u0007\u007f";
        objectArray[357] = "{\u00020\"sy|I<$3\u001379$p8b#Zfyxw";
        objectArray[358] = "_;}z4b\u0001`#:|\u0007\u041dX$:}{V1~y/\u007f\u0017";
        objectArray[359] = "$9\u0010[5Ia'\u0000H>,r6\u000et2Eq6\u001e0lN\u007f0\u0012U)Po#\u00190";
        objectArray[360] = "m\u001e\u0018M\u0014.2\u0013\u0018HBR*\u000b\u0003\u000e\u0012)TY\b\u0011G52\r\u000eH\u0002+T";
        objectArray[361] = "5fKt&2'~H\u0010%^bz\u001b~8c(~ZqB";
        objectArray[362] = "j\u0003\f,8)x\u001b\u000fH\u052eEi\u0018\u0001';87\u0015]w";
        objectArray[363] = "\rrRNay\t.GJ]+S\u007fY^\n|\r,\f2g*IjY\u000e/$\fsZ";
        objectArray[364] = "KS=\u007f\u00011@\\<zVH\u001f[\"N\b4\u0019J?s\t\u0016\u001d]\"s\u0015HIZ>u\u001d.\u001fF8(\u0015H";
        objectArray[365] = "y\u0017O\"G&*TU}\u000eE.\u0014WzS>C\u0002\u0013~O~2\u0000\u0017zKEy\u0017\u001b}Mx3\u0013Zr7";
        objectArray[366] = ";\u0014,\f8\thB8\f7ydI9]n\u0015V\u001bt\u00031y;^tSsDqZ5\\\t";
        objectArray[367] = "D?b^Z\\V'a:\u017b0W2aENBC!=J>\u0000XfgWWTU+y:";
        objectArray[368] = "W\u0015\u000fU\u001eJSP\u0016[O&\u041dlHBPH^\u0000L\u0007IF\u000f";
        objectArray[369] = "\fla\u001cST\th!\u000b\u00139\u0442\rbD\u0018X\tue\u0013\u000eSX";
        objectArray[370] = "\u0005l}B\r\b\u0005y(U\u001e3Yo8E\u0014_k>~\u0018H\u0002<8|X\u0017\tM3%\u001dN\u000e<";
        objectArray[371] = "\u0015\u000bP\u0019_[\u0002\u0003CS#W\u0015\u0010S\u000fOeA\\\fY\u00132\u0015\u0002H\u0019DH\u001b\u001e\u0003\u0003#";
        objectArray[372] = "\u0017@W\u0004l\u000e]ZR\u0016\u0000\u001cAZk\u0007m\u001dMV3\u0019jKW^XL|\t@&";
        objectArray[373] = "A\u0004\u0007|bVV\f\u00146\u001eZA\u001f\u0004jrh\u0011SY1\u001eQQ\u000f\u000bjc\u000f\\S[\r";
        objectArray[374] = "\u0005f_\b\u0012\u001ePp\u001d\u001fj\u000b\bh\u001a\u001e-\u001bai\b\u0012\u0012\u000e\u0005t\u0016J\u0016u\u0005f_\b\u0012\u001ePp\u001d\u001fj";
        objectArray[375] = "}FZx\u0011t$\u001d\u001b?N\u000b\u04c1x\u0019~\u000f3 \u0007@%Nt\u007f";
        objectArray[376] = "&zPe!bf.Mbb\fQ\u0017\u0004u3q`yD!.v#";
        objectArray[377] = "-z\n\nv1(v\u001e\u0019)Mrk\u0006\u0015r!@?EO*MslB\u000em&&z\u0000\u0019\u0015(xg\u0002\u000eq5f?\u0006u";
        objectArray[378] = "7`quRK2}\"j\u001c0i}3n\u0004\\[)p1S\f\f}!u\u0012Wvs=>\b0";
        objectArray[379] = "\u001d|\u0015S,F\u0010h\u001b\u0003JN\u001f|\u0013j.BNb\u0006\u0001{T\fu~";
        objectArray[380] = "\u0014N,\u0019K\u0003D\u0014z\u0012M~\u03eb$-^\u000f\u0000GAn\\\t\u001fJ";
        objectArray[381] = "G\u0010^\u0011/\u0018[\u0001\u0019RP\u0010Z\u0000\u0006\n<\"\bFWThuFB\u001fT6\u0004F\u001a\u0001\tP";
        objectArray[382] = ".\u001c[(\u000e\f<\u0004XL\u04db`?\u0001S!\f\u0004z\u001cW\"";
        objectArray[383] = "\u001f_mqgM\u001b\u0018<p\"'j*C\u0006\r~x\"ZK`\u001bNY;!d\\\u001fX~";
        objectArray[384] = "\u001f\rz]IpK\\.ZZJj=\fsqJ\u001f\rz]IpK\\.ZZ";
        objectArray[385] = "-*:3\u001b`)*vj\u0015\u000fq={l\u0017cCl:3K5\u0014k\u007flKml?wc\u00020\u0014";
        objectArray[386] = "|\u000b7F\"W\"\u0006k\u0016EO\u007f\n;N)}/Ha\u0019EO}\u0017#R!RcO')";
        objectArray[387] = "W\u0015ohU,\u000fE=d^\u0012\u0005D3}\\ER\u0018c \u000f\u0012W\u0014d(\f\"\fD4gT";
        objectArray[388] = "d*>(\u0007\u0018%5!0\u001e~;*#3\u0005\u0012\t}nnS~;(>+\u0019\u001a&6f/b";
        objectArray[389] = "]@c\u0002\u0016\u0004\u0001\u000bl\u0010*\u0014VF\n\u0015\u0013\u0016C\u0001{\u0017\u0017\u0012G:eCG\u0003\u0000KgGC\u0007;";
        objectArray[390] = "PP\u000e\u0001k\u0010\bKK\u0003fv\u0012\\J\"<\b\u0004o[\f'\u0011\u00131\u000f\u000b;\u0017\u001bWY\u0017=J\u00131\u0006\u0016d\u0012\u0004XR\u001b)\fi";
        objectArray[391] = "?\u0013\u0004#\tA?\u0011O%\u0010+|W\u000fz\u0018QfC\u001fyYDkV,s\u000fWgC\u0010F\u0014@e*\u000fs\u000eZbIMzNO\u0006";
        objectArray[392] = "G\u0004\u0010\u001c<]W\u0011E\u001a\u0001\u0391;\u0004\u0007L:\u0018C\u0014\u0012\u0019<";
        objectArray[393] = "]i(\u0007\u0016G\u0003yzQ\u001b}\t|iWN\u0006dj-SRF\u0015h)WV}^\u007f%PP@\u0014{d_*";
        objectArray[394] = "\"X(\u0007&+ S/Z\u001e\u02c6KDyTa>9Pj\bnN{K-Rs'/F`L\u001e";
        objectArray[395] = "):.o\\4}kzhO\u000e|=iCXc~6\u0015iMok+qtS7oP";
        objectArray[396] = "2lHg@r&\u007f\u0014h0{!{puL}6atqT}!\u0007E!]xwvG%Y|L7['Tm%cVjJ\u0000";
        objectArray[397] = "+\u0018M,;V&\fC|]U9\u0000Oq&8/DKmfI-@Oi]\u0002:LHo`H>\rG\u0015";
        objectArray[398] = "\u0018o\u0003Q\u001b9\u001dkCF[T\u0237\u000e\u0003Y\u001a=\u0019c\u0006]Z*Y";
        objectArray[399] = "+'/3r6/{:7Ndu*$#\u00193+x{O>f,;?\"\"wkx";
        objectArray[400] = "[P;^S\u0010\u000b\nmUUm\u0209::\u0019\u0017\u0013\b_y\u001b\u0011\f\u0005";
        objectArray[401] = "[j`\u001cUG^6j\u001dH!\u01c0\u000b<[\u0000H\u0003jmXJSZ";
        objectArray[402] = "\u001ev79;`@feo6ZW\u001api|+Cy2`<>'";
        objectArray[403] = "#\u0014\u0015Z\u0017\f}OK\u001a_iywL\u001a^\u0015*\u001e\u0016Y\f\u0011k";
        objectArray[404] = "V\u001d~AP!D\u0005}%\u0211M\u0001\u0001.KNpK\u0005oD";
        objectArray[405] = "_-)$+8\u000fw\u007f/-E\u02dfG+l!$Y?,;7/\b";
        objectArray[406] = "E$IUn\u001fR,Z\u001f\u0012\u0013E?JC~!\u0015s\u0013\u0018\u0012\nS*GBvON.D$n\rA.L@+\u0010E-*Xi\u001fE%N\u001dt\u001bFC\u001aU-\u0012E*NX`\f(";
        objectArray[407] = ".\u001dxuB^~U*mC5\u0266e~4\u0018K}\u0000=6\u001eTp";
        objectArray[408] = "\u0007\t\"W\u0018iC\by\u000e\u0000\n\u01ffm#UCl]\u000egT\u00185E";
        objectArray[409] = "-|D2\u001c1}4\u0016*\u001dZ\u0225\u0004C4@3ue\u00127\n(,\u0004C4@3ue\u00127\n(,\u0004";
        objectArray[410] = "aj\u0013r1\u007fa\u007fFe\"D6eGq#\u0013a4\u001a,O}6dPy?&geOz";
        objectArray[411] = "\u0012a^ejR\u0000y]\u0001\u0209>\u0004nDpj]Fg\u0004e";
        objectArray[412] = "8vG\n\r[kz\r\bNj\u01f7\u0014\r\u001d\u0005\u0015ah\b\u0011\u0011\u0006>\u0014\r\u001d\u0005\u0015ah\b\u0011\u0011\u0006>\u0014";
        objectArray[413] = "%&glE1m(\"uF\rz$`tFaHr&%\u001b\r/8#pLd{5nn!";
        objectArray[414] = "C(a9cl\u001cse.d\u0015\u0243N9&b|\u0000rb}z{\u001c";
        objectArray[415] = "EYI\u000er'GRNSJ\u0163,QH\u00033.HUO\u0006pB\u001cJL['+HG\u0001EJ";
        objectArray[416] = "\u0017WS;e\u0014N\f\u0012|:k\u011ai\u0013y0\u0005TTY}q\n.";
        objectArray[417] = "9Tb\u00149H9Dp\u001e\"\"\u0406+6Z3\u0013gA6J!\u0019|";
        objectArray[418] = "\\'yCxX\u0000+\u007f\u0015&6\u0000/a\u0012'Z2\u007f\"K}6_8,\u001c:\u000b\u0015<m\u0013@";
        objectArray[419] = "DA\u0003EpZ\u0006\u0018\u0004^rf\u001aIATw\n(\u0014\u0001\r!fE^\fZj[\u000fZMU\u0010";
        objectArray[420] = "7pb@\u0014\u0005 xq\nh\u0002;ze]?Wk+=1Q\u0016g(j^U\u0016+qd";
        objectArray[421] = "vj\":7\u0005ab1pK\tvq!,'; 3}vwl`d::/\u000f\"mz/K";
        objectArray[422] = "\u0016\\c\u001f2SCJ!\bJS\u0015P'\r+^\t6`\\7UK\f;Zu\u0004\u00146a\u001e{V\b\u000b+\u001a:Yr";
        objectArray[423] = "\u001f\u0013\u001fI\u0000nOIIB\u0006\u0013By\u001e\u000eDmL\u001c]\fBrA";
        objectArray[424] = "ix`uR\u00112y+h\f./s\u0000eJO5{[}Z\u0016(l0(LT?\u0014";
        objectArray[425] = "G#\u00053<~D\u007f\u001fn;O\u008d\u001cCgs.AdD0e%\u0010";
        objectArray[426] = "E~\u001f{\u001d`\u0015$Ip\u001b\u001d\u0459\u0014\u001d3\u0017|Cl\u001ad\u0001w\u0012";
        objectArray[427] = "\u0013\u0001BA\u000ehW\u0012G\u0001\u000bQ\u00fd~\u001b\u0002\fmHG_\u0011\t-M";
        objectArray[428] = "_\u0001%I];Y\u0005!\u0010\u0016I\u0478=%LY1\u0001\\x\u001a_;\u0001=";
        objectArray[429] = "VR>{U@P\u0011`%@!\tCz}HM;\u0012=!\u0010\u0018lJl%TY\u0007\u001fzgC!VQapLM\bLvo]!";
        objectArray[430] = "s}(3\u0002\u0003/q.e\\m/u0b]\u0001\u001d\"u2\u0000VJ\"63T\u0017wh2r[m";
        objectArray[431] = "\"#x!a\u000b 4e-8s\u04feQf$i\bc:32+\u001f\u001b5hv*\u000bp`~4=s";
        objectArray[432] = "l)e\\5Gvv$[L\u039f\f(}O&Bp2\"\u000e!";
        objectArray[433] = "a\u0002e8\u001f*5\u0001#jU\u0016=P%;\u0002z\u000f\u0007ha^\u0016bGh5\u001f+(C):e";
        objectArray[434] = "V\u0013\f\u0011\f\u007f\r]S\u0012U\u001d\u0002Z\u0016\u0004TfoLR\u0000H&\u001eNV\u0004L\u001dUYZ\u0003J \u001f]\u001b\f0";
        objectArray[435] = "L\u0019&=\u000e\u0010E\u001alk\u001d*9,KJ)guRfl\u0011J\u000f\u0019{n\u000fV";
        objectArray[436] = ")lp\u0015?\u0013;tsq\u0517\u007f~p \u001f!B4ta\u0010";
        objectArray[437] = "\u000b3\tQ&<Y~GS/\u0007\u0251\u000fAP67Pk\u0011VzmY\u000fH\u001ctc_f\u001c\u00119}2";
        objectArray[438] = "'\u00016\u0015Sc0Pf\f/x7\u001cV\n@b\"\u001b2\u0017^:&`9VB{a\u0011;RF\u007fZP'PKn3\u0004*\u001dU\u0003";
        objectArray[439] = "WLc0\r\u0001\u0012\fs<K\u007f\u0004\u001ae5\u001f\u0016\b#k5\u000f\u0012nGx`\u001c\u0005S\r|!\u0013\u007f";
        objectArray[440] = "!hS3\bw%o]bY\u0007\u03deR\b<Q\u007f`6\u0015\"\t{\u001bhWmP?klPc\u0001n\u001b";
        objectArray[441] = "S\u0002 5@QV\u0006`\"\u0000<\u03c7c $\t\u0006\u0013\u0005s9FV\u0013c*-DX\u0004\n~ \tFi";
        objectArray[442] = "O2K|eF\u001a$\tk\u001dVV2\b{gLM7sbrLS#\u0017\u007fl\u0014WX\u0017m%VS3B{gA+";
        objectArray[443] = "M\u0016\u0006y\u0013\u001b\u001c\u0012Y*\u0013i\u0511+^.\u0019\u0003\u001fY\u000f*FP\u001f";
        objectArray[444] = "@X~\u0015%2\u001eU\"EB*CYr\u001d.\u0018\u0014\u001e)C}OR^{\u0017$+\u0017C\u007f\u0014B";
        objectArray[445] = "5mFK\u0019\u0017s)[J\u001eeEJ}}>&\f/ZS\n\t~i\u001eN\u000b\u000e";
        objectArray[446] = "_w9\u0004XD_bl\u0013K\u007f\bxm\u0007J(_(8X&F\byz\u000fV\u001dYxe\f";
        objectArray[447] = "\\\u0005R\u000e\r\u0005K\rADq\t\\\u001eQ\u0018\u001d;\u000bY\nEHlM\u0019X\u0012\u0017\b\b\u0004\\\u0011q";
        objectArray[448] = "-Xn\u0002\u0010[q\u001by\u000bW+|\u0018a\bKP\u0011\u000e%\fW\u0010`\f!\bS++\u001b-\u000fU\u0016a\u001fl\u0000/";
        objectArray[449] = "T\\#`\u0013YP\u0019:nB5\u0519%d?STR]chE_\u0003";
        objectArray[450] = "\u00174\u001dI\u0016<C+\n_IQC+\u001d`\u0012-G&aC\u001a*]\"\u0002\u0001\u0013jHF";
        objectArray[451] = "t\u0007U*}],FV $!\u0535w\u0005`u\u001b,\u000b]!v\u0011u";
        objectArray[452] = "*hp5\b\u0010z$p(\u000ea~;l\u000f\u000e\bm\u001dw!\u0016\u0006w;v8n[mnv>\u000f].0(+n";
        objectArray[453] = ">\"N\u000f`g{b^\u0003&\u0019yzK\u0013r^i\u0013\u0015\u0014.w}._\u0010ox\u0007*\u001e\u000f~fyo^\u001fr \u0007";
        objectArray[454] = "\u0004'u1\u001dc\u0000p\"l\u0011\u0011[qc<J}i #m\u0015\u0011\u0004 \"$OpYv$.O\u0011";
        objectArray[455] = "cl*cQmtd9)-jof-~z??2r\u0012\u0014kcq1nN4ko8";
        objectArray[456] = "\u0011;C[X4G9J\u0007\u0017\tOR\t\u001f\u0016gPoC\u001bWh*";
        objectArray[457] = "y;/b~#::*?4\u001b\u04aa\u0005$6ec>a9(=gE";
        objectArray[458] = "\tF+noS]Y<x0>]Y+O\nBI]:yn\u0007TY9\u001f";
        objectArray[459] = "Z>8\u0001D-R:4X}xS&>^\u0011J\u0000fg\u0005C\u001d\\5e]\u0007\"_k.]}";
        objectArray[460] = "\u000bv%v\u0015\u0007\u000b+g,\u0013k\u01d9\u0013%jX\u0005K.on\u0019\n";
        objectArray[461] = ")\rx+ \u000bwSqx!h~Pq%&?)\b-}sh)\rx+ \u000bwSqx!";
        objectArray[462] = "4\u0014m\u000fvB?]x\f\u000fK<\u0019}\u000bcyhX!P5.>\\p\u00144_<Xt\u0010\u000f";
        objectArray[463] = "CB\u0001S\fX\u0017\u0011\u0012O\u0017f\u02f4z\u0004N\u0012\t\u001f\u0007ZCNYx";
        objectArray[464] = "<&\u000f.YEo&W$R+}sN\u0018DU\u0006$\n+G\u0011w/Sn\u001e\u0016\u0006.CiGFozN$Y+";
        objectArray[465] = "\u0001v\u00132;d_{Ob\\t\u0016v\u00169'\u0019\u00002\u0012%gh\u00026\u0016!\\#\u0015:\u0011'ai\u0011{\u001e]";
        objectArray[466] = "4ETJ-l5^MGb\u0006e_CFj\u0006kTK[ibvJ\u0013_\u0012caZRXv~\u007f\u0002V#wioCQGjw7G*F}gv@N[c?r;";
        objectArray[467] = "B\u001c1D\\\u001fU\u0014\"\u000e \u0013B\u00072RL!\u0016Km\u0004\u0011vB\u0015)DG\fL\tb^ F^D6XI\u0012S\t(5";
        objectArray[468] = "s\u001da)ldwAt-P=!\u0001n2<\u000fu@3lPg,\u0012rilcp\u0007vU";
        objectArray[469] = "BnZ74*V}\u00068D7Qyb%8%Fcf! %QW8r>iR\u007f\u00058:(]\u0005";
        objectArray[470] = ",PJgl\u000byDGd1b\u0239?\u001ch\"\u0003)G\u001b?4\bx";
        objectArray[471] = "\u0012JdT]dBXw\u000b\u001fUEOp\r@.(Y4\t\\nY[0\rXU\u0012L<\n^hXH}\u0005$";
        objectArray[472] = "$(R[\u0003\"%#\u000fZUO\u01e3AU\u001cY!e|\u001f\u0018\u0018.";
        objectArray[473] = "rdm!1\u001e&59&\"$'c*\b+Y%\u000e3-.\\3j.3vXH";
        objectArray[474] = "\u0005\u0003\b9\u001ckGM\u001bf\u001b\u0011\u0537}]$\brD\u0007\u001fj\u001b-C";
        objectArray[475] = "\u007fy. J\u001e<m'2Ic8n1,\u0019$(\u0007.8\u000f\u0012\"dl1O\u0007F>+*\u0005];}?#\u0017^F";
        objectArray[476] = "z.32\u0006Hz;f%\u0015s-!g1\u0014$zq3nxJ- p9\b\u0011|!o:";
        objectArray[477] = "`\u00104:DBk\u001cw<^>!\u0006w8TD;\u0012g;\u0015Q6\u0007C\"PF;\u001ag#9L6\u0014<4\u0003Q<KkX";
        objectArray[478] = "#{\u0002]h+`z\u0007\u0000\"\u0013\u041cE\t\tskd!\u0014\u0017+o\u001f";
        objectArray[479] = "wsu ;?c`)/K\"ddM270s~I6/0dY\u0017:$,qcs':tu\u0018";
        objectArray[480] = "[\u0000\n&0v_\u0000F\u007f>\u0019\u0007\u0017Ky<u5F\n&a(b\u001e]! a\tKKc7\u0019R\u000b\b}6p\u0006\u0006Ec[";
        objectArray[481] = "S\u0007L\u0016^SX^\tOY\"\fRM\u0012\u0003N>\u0003\bMY\u0019iP\b\u001f\u001c\u0019\u0018R\f\u001b\u0018\"";
        objectArray[482] = "O0$E(/Kl1A\u0014}\u0011=/UC*Nas9-}I75\u0002-h\u001c &";
        objectArray[483] = "\u0001k;\u0010\u00021T}y\u0007z7\u001c|j\u000f\u0001Z\n8n\u0013A+\b<j\u0017z`\u001f0m\u0011G*\u001bqbk";
        objectArray[484] = "`}fp\u000ej`\u007f-v\u0017\u0000#9m)\u001fz9-}*^{48N \b|8-r\u0015\u0013k:Dm \tq='/)IdYtgv\u0016m0 j;\b\u0000";
        objectArray[485] = "L:\u00058AyTxS:*e]\u0019[+E`K)<~P5H?\u00014TtGE";
        objectArray[486] = "y\rU,W\fi\u0018\u0000*j\u04eb\u0005H\u000fg\u000bK}OXq\u0000\u001a";
        objectArray[487] = "I\u00104d0A\b\u000f+|)'\u0016\u0010)\u007f2K$Gd!k'I\u0016n.4D\u0013\u001f<#$'";
        objectArray[488] = "^\"\u001eo*\u0014\u0007)\u0005n&q\u0415\u0019A#y\u0013\t&\u0019qjK^\u0019";
        objectArray[489] = "\b-Wb@\u001f_,\u000fb\u0010dK!\u0001\u007f\rd\u000b:_q\u000bYA>\u001e~q]\\y\u0013.\n\n]!\u0013~q";
        objectArray[490] = "W\u00175_\"=\u000b\u0007tR8Z\u0000\u001chD.\rPA>\u001bsZW\u0016jR$?U\r<Z$";
        objectArray[491] = "\u001eF]r% \u0018@Cy']H\u0013S\u001c*9Z\u0013/-z0_E^/~4[~";
        objectArray[492] = "\u0018\u007f\u000fX\u001b\u0017\flSWk\u000e\u000fr\u0006J\u000feVeRC\u0006\f\u0002h\u001f]k";
        objectArray[493] = "S\u0005_#\u0019\u000eG\u0016\u0003,i\u0013@\u0012g1\u0015\u0001W\bc5\r\u0001@ ='\u0000\u0007\\\n^e\tGIn";
        objectArray[494] = "p\rR\u0000CnoZ\u0016\u0018<hrMM\u000bFrf]NJG\u007fsnD\u001c@sfRq\u0007Wq\u000fMD\u001dMvl\u000fM]X\u0012?G\u0012\u0002Q{kJ_\u001c<";
        objectArray[495] = "0nT;;''fGqG+0uW-+\u0019f7\u000bwxN&`L;#-di\f.G~,6S'.*!{MJ";
        objectArray[496] = "\u0015$$hZu\u0011x1lf'K)/x1p\u0015zr\u0014_v\u0016'1(\u000buPu{";
        objectArray[497] = "Zy<S*\u000eHa?7\u0414bIt?H>\u0010]gcGNRF 9Z'\u0006Km'7";
        objectArray[498] = "\u0003U\u007f\u0014]\u000f\u0011M|pPcP\u0002.M\u0007\u001aWB.\f9]_\u0003#N@Z\u001f\u0003bp";
        objectArray[499] = "K~tpB\u0015\nq>3?\u0014Wbd.R&Y{s'?\u0004Kvc,[AVr`J";
        objectArray[500] = "  \u001dYJ\fc!\u0018\u0004\u00004\u0402\u001e\u0016\rQLgz\u000b\u0013\tH\u001c";
        objectArray[501] = "<V1,M\u007f<Wv:V\u001aiF5\u001fyPO+,*Wb}O14\u000ff\u0006\u0010p<[kzVt'\u000e'\u0006";
        objectArray[502] = "f\u0002]\u0005?Cf\u0017\b\u0012,x:\u0001\u0018\u0002&\u0014\bP]]qB_V\u0018Z'\u0002>P[\u0004y\u0017_\t\u000b\u00039\u0003;\u0014\u0015[=xe\u0010\\\u0004;\u0019cS\u0002Z.x";
        objectArray[503] = ",(@Mp\"((\f\u0014~Mp?\u0001\u0012|!BoGM+r\u00153\u0014\u000e*1|(CLrM%#B\u0016v$q.\u000f\b\u001b";
        objectArray[504] = "dnX1L\u001b8?@9+Ek*E3Gw6j\u001be+Ei7]/OXwoYTE]j9B)\u001bP6i%";
        objectArray[505] = "C-E+ODT%Va3HC6F=_z\u0012{\u0018k\u000f-@7J5TP\u001e:\u0016e3";
        objectArray[506] = "\u001d\u0018gga\u0011\u001b\u001eylcl\u03ff /-6\u0002^\u001de)w\r$";
        objectArray[507] = "h.!O[.e:/\u001f=\u0007EK!\u0013Vye%,\u0007X)";
        objectArray[508] = "\u001f\u0013+A|0\u001bF,\u0019*Z\u04e6yl\u001aokK\u0013hOh3\u001d";
        objectArray[509] = "\u001a\u0003nBAL\u0013\tr\u0004StMXg^P#\u001e\u00026\u0006\u0003tXPqKX\u0017\u001aY1^";
        objectArray[510] = "k\u001a%\u001f?j?\u00052\t`\u0007?\u0005%?Z{+\u00014\b>>6\u00057n";
        objectArray[511] = "{&b\u0005Q\u000el.qO-\tw,e\u0018zY.x;tH\bw9z\u0010U\u0016/=";
        objectArray[512] = "wbv\u000f}\u007fh<\u007fV\u0014nx)nw}j\u007f3~2f&}og[yxt6\u000e";
        objectArray[513] = "w\u00070S*\"mXqTS\u0153\u0017\u0007 Eb\"~\u001cw\u0007:^-\u001cxW)cg\u00189XS";
        objectArray[514] = "t&\nW\u007fA*6X\u0001r{6,[\u0007 \u001a+%6T9J#0\u000b\u001e=\u000b,J";
        objectArray[515] = "i\u00158\byYl\u000b:N`<1\u00128i`X-\u0019DRf](\u000f Ox\u0005,t";
        objectArray[516] = "`\u0015Hg0\u0004r\rK\u0003\u03c9hc\u000eEl3\u0015=\u0003\u0019<";
        objectArray[517] = " \u0004bDC\u0010\"\ty\u0005\u0001}\u01f0c>\u0012\b\u0000}\u001d?\rA\u001b{c=\u000f\b\u0013c^w\u000bI\u001c\u0019";
        objectArray[518] = "IQMKhrM\rXOT+\u001bMBP8\u0019O\f\u001c\u000fT \u000b]MP)~\u0006\u0001\u001d7";
        objectArray[519] = "#!BxT+zm\u00028\u0003\u0016pq\u0007G_kdq*\u0002]y~d\u0000f@g&`{";
        objectArray[520] = "\b,\u000ekZe\u0003(\u0004i\u0015\u0018n\u0006=L+UhFZ`\ty\u000f;Qd\u0003{@";
        objectArray[521] = "{1NWMH+k\u0018\\K5\u0496[LD\fL8&\u001c\u001eZG>";
        objectArray[522] = "\u0006\u001cBXpuXBK\u000bq\u0016QAKVvA\u0006\u0019\u0017\u000e \u0016\u0006\u001cBXpuXBK\u000bq";
        objectArray[523] = "G\u001dicZk\u0000\bu8D\u000f\u0013\u000bo\u0006Oh\u0004\u000bi\"D\u000f\u0018\f+%MdM\u001ai25k\u0016^h&^>\u0000\u001c\u007f^QeD\u001dk5\u0004s\u0006\n\u0013";
        objectArray[524] = "UK>\u001c\u0001W\u0002Jf\u001cQ,\bKi\u001d0\u0016\u0016\u0017i\u001b\r\\\u0012Vfa\tAU[6\u001a^@\r[fa";
        objectArray[525] = "Roo\u0012S\u0010\u0001c%\u0010\u0010!\u0161\r%\u001b[J\u0010<v\u0017\u0011HS";
        objectArray[526] = "\u001c\u00119n`*\u000b\u0019*$\u001c&\u001c\n:xp\u0014KMa&,C\r\r3rz'H\u00107q\u001c";
        objectArray[527] = "&\u0005ec`wv_3hf\n\u0432og+jk \u0017`||`q";
        objectArray[528] = "1<\u0001yxA#$\u0002\u001d\u051b-'3\u001blxNe:[y";
        objectArray[529] = ",:F\b\u0012z|d\u001fH\u0018\u0007_\u001ac~;\u0007,:F\b\u0012z|d\u001fH\u0018";
        objectArray[530] = "\u000b]Due\u000e\u000fZA6\t\u0001\b\u0000\u0013amjQ\u0017Ghd\u0003\u0005\u001a\nv\t";
        objectArray[531] = "~n\u0014U>3if\u0007\u001fB?~u\u0017C.\r)5G\u001erZ)sFJ8gcw\u0007EB";
        objectArray[532] = ">^7'a\u0015x\u00031o\u001f\u001c.\u0002?\u0016f\f\"\u001f2tu\u0018!\u0016[y&\u001a?]*{\"\u001e;f";
        objectArray[533] = "+t\u0001x\u0011Si/\u00018zY\u0010yK{\u001e]y-F6\u00000";
        objectArray[534] = "Rhgn\r\t\u0018hy0\u00049\u0383X80\u0005K\u0011)e\u007fWE\u0019";
        objectArray[535] = "\u0014\u001f\u0003\u000f\u000f\u0007\u0014\u001dX\u000f\u000bwHr_\u001bT\u000e\u0013\u0002_\u0019\u000f\u000e\u0017";
        objectArray[536] = "1e\u0015%:x:<P|=\tn0\u0014!ge\\aRz18\u000bgQ#c7`-\u0018}0d\u000b";
        objectArray[537] = "\tTb .y\u001bLaD\u0116\u0015^H2*0(\u0014Ls%";
        objectArray[538] = "_\u0001#dwtM\u0019 \u0000\u00d7\u0018\u000b\\\"ong\u000e\u0002(yv\u0018";
        objectArray[539] = "U4\u001bjD9\rdIfO\u0007\u0007eG\u007fMPP9\u0017\"\u0011\u0007U5\u0010*\u001d7\u000ee@eE";
        objectArray[540] = "s7\u0002D%i ;HFfX\u0241UK\u001e-9v-LI;2'";
        objectArray[541] = "\u0011#JV;-R\"O\u000bq\u0015\u03fd\u001dA\u0002 mVy\\\u001cxi-";
        objectArray[542] = "\u0010'|N3N\u0000uf\u001dSO\u00075b\u0018?}Qr;DSQ\u00032s\u001b0\u0013\nrf\u007fc[U-o\u00167V\u00183\u0002";
        objectArray[543] = "J:/\u0016*p\u001b)oA=\u0010\u001f>j%+\u0010L!|@!j\u00177z\u0014L";
        objectArray[544] = "\r\u0004jXkp\u001a\fy\u0012\u0017|\r\u001fiN{N[]5\u0014)\u0019\u001b\nrXszY\u00032M\u0017)\u0011\\mD~}\u001c\u0011s)";
        objectArray[545] = "\u000f~<-SU\u001df?I\u04209\u001ec4$Q][~0'";
        objectArray[546] = "bK\u0001Ll[<F]\u001c\u000bCaJ\rDgq6\rV\u00192&pM\u0004NmB5P\u0000M\u000b";
        objectArray[547] = "/FE\u001f\u000e^\"RKOhh\u0003xr&\u0003U/\u001aHH\u000eA!J";
        objectArray[548] = "]+u<[uJ#fv'y]0v*KK\nw-t\u0018\u001cL7\u007f Ax\t*{#'";
        objectArray[549] = "Pbav,1P`*p5[\u0013&j/=!\t2z,| \u0004'J/7&\r7K\"67\u0004!T(<6\r[+5a5\u0013fa1 :ik`p46\u0000?m=*[";
        objectArray[550] = "Ii\u001f3sJ\u0003s\u001a!\u001f\u018brk\u0011rdO\u0019>\u00070s7HuJ$e\n\u0002q\u000b+\u001f\r\u0003i\u0004u.N\u0003s\u0012:\u001f";
        objectArray[551] = "H=\u0010\u001aj\u0012H?[\u001csx\u000by\u001bC{\u0002\u0011m\u000b@:\u0017\u001cx-Ej\u0019\ru!O\u0016\u001d\u001ee\u0018Xr\u0000\u0000=\u001c#";
        objectArray[552] = "\u0007zq&'\u007f\u0002&{':\u0019\u0268\u001bhs(fNi|`ti>+g'.tW\u007fjj0\u0019";
        objectArray[553] = "\u001bE\u007f}mQ\fMl7\u0011U\u000f_uhj8\u0019\u001bqt*I\u001b\u001fup\u0011\u0002\f\u0013rv,H\bR}\f";
        objectArray[554] = "\u0003k\u0016:^MGjMcF.\u00e1\u000f\u0014%\u0003U]fA8Y\u0017H";
        objectArray[555] = "WHHR\u0014*Q\u000b\u0016\f\u0001K\bY\fT\t':\bK\bQsmP\u001a\f\u00153\u0006\u0005\fN\u0002KWK\u0017Y\r'\tV\u0000F\u001cK";
        objectArray[556] = "A%R `B\u0010eL&e\":\tc\u000e\u001d\u0018\u000b)E6}IK7C3";
        objectArray[557] = "^2Ys{Y\rdMst)\u0001oL\"-E3?\u000fyw\u0012d9K{.E\u00073U=0Kd";
        objectArray[558] = "2d):n8om)'/Cgk$89\u00144:p`Uxyxs;1{h0\"m";
        objectArray[559] = "\u00143h[\bv\u00170y\u000b@\u0019A/h.\\bU+{\u00061}Dzo\u0013Z(R8xk";
        objectArray[560] = "#}\u007f{\u0006\u007f&!uz\u001b\u0019\u03ff\u001c!$\f'wz$x\u0006&j";
        objectArray[561] = "?n_CCRk?\u000bDPh_I( \u0007\u0002>g\u001a\u001aSSj`\t";
        objectArray[562] = "D\u001fpl\u0010\f\u0018\u0013v:Nb\u0018\u0017h=O\u000e*G%l\u0018bD\u0006kcC\u001e\u001b\u000bkf\u0015bGJ}l\u0019\u0012\u0014\u001cil\u0016b";
        objectArray[563] = "\bf^\u000e}c\f:K\nA:ZzQ\u0015-\b\u000e;\tNA1Jj^\u0015<oG6\u000erq.\bb\\\u001b%#E|1";
        objectArray[564] = "\u0019n\u001f2/h\u00193]h)\u0004\u057d\u000b\u001f1ib_g\u001fl+8Y";
        objectArray[565] = "\bb>\b`x[\u007fqX`\u001eWw0R}re v\u0003\"%2*=\r~s[~0@`\u001e";
        objectArray[566] = "(2\n\u0001\u0004\u0010r;X\f\u0014ss51\n\tH~;\u000eQ\b\u0003ce1";
        objectArray[567] = "W7%\u0003/M\u0007ms\b)0\u04a2]'K%QQ% \u001c3Z\u0000";
        objectArray[568] = "d\n\u0012K\u0000E5\u000eM\u0018\u00007\u04517H\u0010\u0019V`OOG\u000f]1";
        objectArray[569] = "1m@ZD\u0004t8\u001a\u0002\\oed^aT\u000elMOEP\u000b\nrK@L\u000bi0B\u0000Yo";
        objectArray[570] = "ZQsX?>\rP+XoE\tA+AbEZPv\u001c2\u007f\u0004@$J?E";
        objectArray[571] = "H\u0015,,Dp\u0002\u000f)>(\u04cbsO*o\u0012n\u0015\u001c.(H\r";
        objectArray[572] = "cH+\u0016BLb\u0017'_@q<\u001ak\u0007H\u001d\u000eN._\u0016OYM)\u001aF\u0000`\u0013j\u001cA\u0012Y";
        objectArray[573] = "aeWq\"m?h\u000b!Eubd[y)G2&\u0005\"E)j|\n&+ufz\\xE}acJy?s}(P\u001e|lp&Pb#ap#\u0006\u001e~~o~\u0000e#wocA\u001e";
        objectArray[574] = "u\u0019\u0005cc;u\u0018Bux^.\u0002\u0001gb&(\u0000\u0014vu\u0015(\u0000\u001ap\u0018; \u0005\u0005q|&>]\u0001\n}1.\u001c\u0006n`/v\u0018}vc7\"\u0002\u00193~3!d\u0018ey&4\u0000\u0005{!\"O";
        objectArray[575] = "\u000b\u0006|',\u0007X\u001b3w,aT\u0013r}1\rfD4,nP1N\u007f\"2\fX\u001aro,a";
        objectArray[576] = ")x\u0018\u0010u4+s\u001fMM\u01fd@s@\u001b|i%qK\u001c!";
        objectArray[577] = ";Lgj#8b\u0000'*t\u0005h\u001c\"U(x|\u001c\u000e\u0010*jf\t%t7t>\r^";
        objectArray[578] = "9R\u0017kBF<\u000e\u001dj_ \u03eb3J/\u001eNz\u000e\u0000+_A\u0000\t\ndAZ=C\u000e%N ";
        objectArray[579] = "p'Q\u0001>T+vP\u001e=$,$M\u001b5H\u001es\nGb\u001dIsKJ<^t9O\u000b3$y8\u000e\u001f?M-5C\u0001R";
        objectArray[580] = "e~\u001d&eL(!Qvb\"'+\u000520e7B[s`Z;#\u0006%fP;B]s!Ka,\u0010,m\u001bfB";
        objectArray[581] = "X\u0000\u0002.\u007fm\bHP6~\u0006\u001fx\u0007)'y\u0005\u0013Waua\u0004";
        objectArray[582] = "\u000eYB\tu\u0012\u001aJ\u001e\u0006\u0005\u0001\u000byI\u0010n\r\u0014VI\u001ca\rp\bZGk\u001aMB^\u0006d`";
        objectArray[583] = "u\u0003\u0019\fP\b5\u000eLV\u000ek\u0093q\u001c\\V\u0001(\u001dODP\u00135q";
        objectArray[584] = "/a\t~nXi%\u0014\u007fi*W\\2LXc]F9H^*/a\t~nXi%\u0014\u007fi";
        objectArray[585] = "1\u000bI\u001b{\u0019r\tO\u0004v|dX\u000b;x\u0018vXw_{GhKM\u000b*\u0013oXw";
        objectArray[586] = "K%_GD'HyE\u001aC\u0016\u03ef\u001a\u0019\u001d\u0004sM+\u001aA\u001e.J";
        objectArray[587] = "(\u001a@Zr\u001cv\n\u0012\f\u007f&u\u001b\u0012\u001fN\u001ckG\u0012\u0019sVo\u0006\u001dc";
        objectArray[588] = "A\u001d:\u001a\u00135A\bo\r\u0000\u000e\u001d\u001e\u007f\u001d\nb/O:B]5xI\u007fE\u000bt\u0019O<\u001bUaxI\u007fE\u000bt\u0019O<\u001bUaxI\u007fE\u000bt\u0019O<\u001bUax";
        objectArray[589] = "K\u0015\u0005\tj6\u000bA\u0018\u000e)X\u022cxS\bhf\u001b\u0004\f\u0005hcMxQ\u0019gd\u000f\b\tH(#\rxQ\u001aw>K\u0003\f\u0013w#\nxZ\u0005(<\u001d\u0011\u000e\be\"p";
        objectArray[590] = "j&^\u0016cF7c^A\u0000\u0002<`K*1\n6fFM<\u0003%{7\u001aqE?v^N|\b!\u001b";
        objectArray[591] = "E\u0005\"Kc\u000bAY7O_R\u0017\u0019-P3`CXs\u0006_\r\u0000T#MbG\u0004\u0015,7";
        objectArray[592] = "Y\u0018iime\u001bCi)\u0006\u00f2b\u001e41\u007fj\u001fT.4m\u0006";
        objectArray[593] = "Y>I<2!]%\u000f!9Z\u028bB\r86\"\u00199\t#p?\u0012";
        objectArray[594] = "u\u001d4j\u0006L!\u0015;#[45\u0019.<\rQN^2,\u0000^<\u0004ki\u0004[N";
        objectArray[595] = "\u0000\u0002\u00063s\u0013^YXs;v\u05b7a_s:\n\t\b\u00050h\u000eH";
        objectArray[596] = "I\u00039T\u0017w\u001bNwV\u001eL\u0577?qU\u0007|\u0012[!SK&\u001b?x\u0019E(\u001dV,\u0014\b6p";
        objectArray[597] = ";Lh\u0005[Bk\u00121EQ?OnVymn\u0002\u0011nZ\fU\u007fA0\u0003L_";
        objectArray[598] = "U\u0006T\u001a,\u0000\u0017]TZG\u0525n\nRO{\u0000RW\u0017O,";
        objectArray[599] = "\r\u0016E1\b~IQAu[\u0011JCW\bS^KIV)Y\u0011\u000bT\u001a!O,AP[.5!@\u0011O\"\\uM\\QO";
        objectArray[600] = "\u001eye\u0013\r;\u001a%p\u00171i@tn\u0003f>\u001e'7o\ng\u001d\"6\u000fShD`2";
        objectArray[601] = "\b\u001aIMWXXR\u001bUV3\u00d8bLK\u000eHU\u000b\u0019VT\n@";
        objectArray[602] = "m2yol\u001a5sze5f\u00a6B*/<\b.\u007f`+}\u0007T";
        objectArray[603] = "\u0002oB\u001f\u0018{EqSO\u001e\u0019zDncs#Tn\u0015N\u0011dJ\u007fEH";
        objectArray[604] = "Hl\u001em\u0000,\u00186Hf\u0006Q\u02d8\u0006\u001f*D/\u001bc\\(B0\u0016";
        objectArray[605] = "\u0002II||-BT^zwM\u01de4\fb*$XU]a`?\u00014";
        objectArray[606] = "_]t>\u0014/\u0004\fu!\u0017_\u0003^h$\u001f31\n(\u007fD_\\I%*\u0002b\u0016Md%x";
        objectArray[607] = "N\t12'\u001e\\\u00112V\u043br\u0019\u0015a89OS\u0011 7";
        objectArray[608] = "US:\\4*\n\b>K3S\u027c5a\\u(\u000b\\4A/j\u001e";
        objectArray[609] = "x\u000f\u0016A[[{\r\u001dOU'\u01a30\u0004D\\V SFM\u001cCD";
        objectArray[610] = "3\b{z\\?m\u0018),Q\u0005p\u0005(#\u001c\u00050\u001ev-\u001a8z\u001a7\"`";
        objectArray[611] = "\rv\u001f\u0015]}\u000f>\u0002\u0018\u001e\u001f\u03e5\u000fY\u0000\u001es\bm[H\u0003~K";
        objectArray[612] = "#M(-\u000ba'\u0011=)78qQ'6[\n&\u0017ya\f]&\u0016-<\u0007/\"Aza\u000b]";
        objectArray[613] = ":6#P[@4*hJ<_:$8FPmn`b\u001a<F,15GX\u0003156!@A>5>E\u0005\\:6X]GS:><\u0018ZW9X5OGK0\";S\fQW";
        objectArray[614] = "9ft+1ylp6<Ii!e6,2M<p,P-xew4;xn'`Lj3#3vq 7b<\f";
        objectArray[615] = "U(\u007f\u001778E=*\u0011\n\u0153)m%\\k\u007fQjrJ`.";
        objectArray[616] = "|&gf\u0007_?'b;Mg\u01ed\u0018l2\u001c\u001f;|q,D\u001b@";
        objectArray[617] = "\u000fH0\u001dU\u0006\u0018@#W)\n\u000fS3\u000bE8_\u001eb\\)V\u001ePm\u0007U\t\u0013PhQ)URFb]Y\u0006\u0004RbR)";
        objectArray[618] = "-\u0012t\u0012g\u0019+\u000bw\\x\u007fx\u0005z!{\u0004o\fo\u001c\\\u0016r\u0005\u0006WfGq\u0012gQ%\u0019/\u0007\u0006";
        objectArray[619] = "P\"Jrq~\bf\u0000i,\u0003\u041b\u0018Kxhr\u000f{\tq(g";
        objectArray[620] = "P$a#ZJ\f(gu\u0004$\u00048x{\u0006_i.<\u007f\u001a\u001f\u0018,8{\u001e$S;4|\u0018\u0019\u0019?usb";
        objectArray[621] = "tA*<q-2B*.\u0000#jT?!Ws1\u0007ds\u0000(dX#6d5z\u0000'";
        objectArray[622] = "Q\u0007NAT\u000e\u000f\u0017\u001c\u0017Y4\u0002\u0002\u0019\u001b\u0017]\u0012\u0007\txRNY\u0005\bE\u0018J\u0018\nr";
        objectArray[623] = "y6&tyW&rwvx-9nym-A\u0019nyo\u000fD'c\u001e*3\u001c,t#`7]#\u000e";
        objectArray[624] = "\u0006*\u001bU\u0006\u001f\u00142\u00181\u0191sQ6K_\u0018N\u001b2\nP";
        objectArray[625] = "#b5NTt1z6*`\u0018w?4EMgra>SU\u0018~ukN]q*x&P0";
        objectArray[626] = "A$\u0011 b\u0018A1D7q#\u0016+E#ptAz\u0014v\u001c\u001a\u0016*R+lAG+M(";
        objectArray[627] = "\u0004Vq\b\u0001B\u0016Nrl\u01bb.SJ!\u0002\u001f\u0013\u0019N`\r";
        objectArray[628] = "\u000e+F\u00059\u001dR;\u0007\b#zY \u001b\u001e5-\tzIFgz\u000e*\u0019\b?\u001f\f1O\u0000?";
        objectArray[629] = "JZ\u0002bg\u000eN\u0006\u0017f[\\\u0014W\tr\f\u000bJ\u0007P\u001eg@\u001f\u0003\u0000d<V\u0019W";
        objectArray[630] = "==Qn%\u000bnkEn*{b`D?s\u0017P2\tg%{=<W-m\n`s\u0005#e{";
        objectArray[631] = "C[$S|zE\u0000m\u0002m\u0016\u0017_9\u0007nAF\u0003o]\u0002,\u001cNd\u001dn*G\u00075\f";
        objectArray[632] = "t(%b\u0015Ap\u007f4f\u0015>)58a\tW*O1o\u000eF5+,qVBN";
        objectArray[633] = "\u000fuH\u0011\u0010/W<@\u0006F\u001e\u034fNX\u001e[oP-\u001a\u0017\u001bz4";
        objectArray[634] = "h\u0014]I\u00060;\u0018\u0017KE\u0001\u01b0v\u0014[Cz6\u001fAF\u00198#";
        objectArray[635] = "_N\\L1\u0010\u000b\u001f\bK\"*\nI\u001bu\u0000`eA\bN7Q\u0001\\\u0016\u00163*";
        objectArray[636] = "\u001d\u000eKvO\u0015\n\u0006X<3\u0019\u001d\u0015H`_+KW\u0014:\u000e|\u000b\u0000SvW\u001fI\t\u0013c3";
        objectArray[637] = "n`,\u0000:\u0000n=nZ<l\u01ee\u0005,\u001cw\u0002.8f\u00186\rT";
        objectArray[638] = "\u000e\u000eY*ll^T\u000f!j\u0011\u018adXm(o]\u0001\u001bo.pP";
        objectArray[639] = "\u0001%1tz;\u0007!5-1I\u0226\u00197qyp\u0004k1u})O";
        objectArray[640] = "\u0019;G\u0016\u001boG6\u001bF|w\u001a:K\u001e\u0010EM}\u0010@L\u0012\u000b=B\u0014\u001avN F\u0017|";
        objectArray[641] = "f{irX%1z1r\b^5\u007f;l\u00167%z+\u000fS$nx*2\u0019 /wP6\u0004g\"'+a\u0005?\"wP";
        objectArray[642] = "GZnO\u0011RB^gKW>48$E\u0013O\u0019[fLSZ}";
        objectArray[643] = "g6k!\"1g#>61\n09?\"0]ghi|\\308(*,ha97)";
        objectArray[644] = "9cL;/|iq_dmMEB`A\u001b\u0017\u0003%Ybf42uKq9v";
        objectArray[645] = ";y\u0014jLln(FfF\u0013x=\u001co\u000b\u0013d-Er\u000fx1;\u0007ew#qx\u0019d\u001ew|5\u0007\t";
        objectArray[646] = "kg,W?^4uz\u0000_I?\u0019}X0Ph%y\u0004%T";
        objectArray[647] = "`qN\u0004iXd6\u001f\u0005,2\u0016\f~u\u0013t\u001c\u0000nbT\bf&\u001f\u0003>\f!w\u001eF";
        objectArray[648] = ":)BXILm(\u001aX\u00197x\"\u0016L\u001b79>JK\u0002\ns:\u000bDx\u000en}\u0006\u0014\u0003Yo%\u0006Dx";
        Object[] objectArray2 = objectArray;
        objectArray[649] = "\u0013as\u001a\u0004\fRn{\r\u0010rAf&\u001e)I\u0013?~fD\b\u001bo9[\u000e\fZ`C";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = MixinHelper.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                MixinHelper.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = MixinHelper.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = MixinHelper.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = MixinHelper.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = MixinHelper.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MixinHelper.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MixinHelper.c(clazz3, string2, clazz2)) != null) {
                    MixinHelper.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MixinHelper.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MixinHelper.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MixinHelper.f(1628932173623381L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = MixinHelper.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = MixinHelper.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = MixinHelper.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = MixinHelper.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = MixinHelper.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MixinHelper.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        MixinHelper.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MixinHelper.f(1628932173623381L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MixinHelper.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MixinHelper.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MixinHelper.f(1628932173623381L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'O' || c == '\u00c7' || c == 'Y' || c == '\u00a2') {
                field = MixinHelper.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Y' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = MixinHelper.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MixinHelper.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/mixin/MixinHelper" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(MixinHelper.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(MixinHelper.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(MixinHelper.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

