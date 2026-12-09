/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.Rusherhack$125;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ResizeableWindowImpl6;
import org.rusherhack.client.impl.Swing;
import org.rusherhack.client.impl.Aura;
import org.rusherhack.client.impl.Capes;
import org.rusherhack.client.impl.BowAimbot;
import org.rusherhack.client.impl.HitboxIgnore;
import org.rusherhack.client.impl.RainbowEnchant;
import org.rusherhack.client.impl.ExtraCraft;
import org.rusherhack.client.impl.AutoFish;
import org.rusherhack.client.impl.NoFall;
import org.rusherhack.client.impl.BaseFinder;
import org.rusherhack.client.impl.FastUse;
import org.rusherhack.client.impl.Environment;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.client.impl.PacketLogger;
import org.rusherhack.client.impl.ElytraTweaks;
import org.rusherhack.client.impl.Debug;
import org.rusherhack.client.impl.Sprint;
import org.rusherhack.client.impl.AutoDisconnect;
import org.rusherhack.client.impl.FancyChat;
import org.rusherhack.client.impl.TickShift;
import org.rusherhack.client.impl.HoleESP;
import org.rusherhack.client.impl.Speed;
import org.rusherhack.client.impl.AutoNametag;
import org.rusherhack.client.impl.AutoEXP;
import org.rusherhack.client.impl.Nametags;
import org.rusherhack.client.impl.HoleFiller;
import org.rusherhack.client.impl.AntiHunger;
import org.rusherhack.client.impl.AutoSorter;
import org.rusherhack.client.impl.HUD;
import org.rusherhack.client.impl.ExtraScreenshot;
import org.rusherhack.client.impl.ExtraSign;
import org.rusherhack.client.impl.ForcePlace;
import org.rusherhack.client.impl.Anchor;
import org.rusherhack.client.impl.AutoAccept;
import org.rusherhack.client.impl.PortalGui;
import org.rusherhack.client.impl.AntiLevitation;
import org.rusherhack.client.impl.AutoHole;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.ExtraTab;
import org.rusherhack.client.impl.Chams;
import org.rusherhack.client.impl.Translate;
import org.rusherhack.client.impl.TridentTweaks;
import org.rusherhack.client.impl.ESP;
import org.rusherhack.client.impl.AutoArmor;
import org.rusherhack.client.impl.TriggerBot;
import org.rusherhack.client.impl.GreenText;
import org.rusherhack.client.impl.ChorusControl;
import org.rusherhack.client.impl.AutoSurround;
import org.rusherhack.client.impl.AutoTunnel;
import org.rusherhack.client.impl.Blink;
import org.rusherhack.client.impl.AntiAFK;
import org.rusherhack.client.impl.ClickGUI;
import org.rusherhack.client.impl.NoRender;
import org.rusherhack.client.impl.AutoWeb;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.Tracers;
import org.rusherhack.client.impl.Colors;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.client.impl.AutoWither;
import org.rusherhack.client.impl.Scaffold;
import org.rusherhack.client.impl.Reach;
import org.rusherhack.client.impl.SourceRemover;
import org.rusherhack.client.impl.ChatAppend;
import org.rusherhack.client.impl.Entities;
import org.rusherhack.client.impl.AutoReconnect;
import org.rusherhack.client.impl.Hitmarkers;
import org.rusherhack.client.impl.NoGlitchBlocks;
import org.rusherhack.client.impl.Avoid;
import org.rusherhack.client.impl.BoatFly;
import org.rusherhack.client.impl.Rotations;
import org.rusherhack.client.impl.AutoRespawn;
import org.rusherhack.client.impl.Flight;
import org.rusherhack.client.impl.AntiSpam;
import org.rusherhack.client.impl.AutoTrap;
import org.rusherhack.client.impl.NoForceRotate;
import org.rusherhack.client.impl.GhostHand;
import org.rusherhack.client.impl.Background;
import org.rusherhack.client.impl.BlockTweaks;
import org.rusherhack.client.impl.AutoBreed;
import org.rusherhack.client.impl.RusherCrypt;
import org.rusherhack.client.impl.AutoMine;
import org.rusherhack.client.impl.ClientSideTime;
import org.rusherhack.client.impl.FastPlace;
import org.rusherhack.client.impl.Notifier;
import org.rusherhack.client.impl.BreakESP;
import org.rusherhack.client.impl.Velocity;
import org.rusherhack.client.impl.ExtraChest;
import org.rusherhack.client.impl.LagReducer;
import org.rusherhack.client.impl.AntiQuit;
import org.rusherhack.client.impl.AutoWalk;
import org.rusherhack.client.impl.Announcer;
import org.rusherhack.client.impl.LiquidInteract;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.Zoom;
import org.rusherhack.client.impl.AutoTool;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.MiddleClick;
import org.rusherhack.client.impl.Language;
import org.rusherhack.client.impl.MainMenu;
import org.rusherhack.client.impl.Borders;
import org.rusherhack.client.impl.IceSpeed;
import org.rusherhack.client.impl.Config;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.client.impl.Xray;
import org.rusherhack.client.impl.LogoutSpots;
import org.rusherhack.client.impl.RangeCircle;
import org.rusherhack.client.impl.LagDetector;
import org.rusherhack.client.impl.Phase;
import org.rusherhack.client.impl.AutoShear;
import org.rusherhack.client.impl.Timer;
import org.rusherhack.client.impl.ArmorAlert;
import org.rusherhack.client.impl.BlockOutline;
import org.rusherhack.client.impl.ViewModel;
import org.rusherhack.client.impl.AutoMount;
import org.rusherhack.client.impl.RotationLock;
import org.rusherhack.client.impl.Waypoints;
import org.rusherhack.client.impl.AntiPacket;
import org.rusherhack.client.impl.AntiAim;
import org.rusherhack.client.impl.SelfBlock;
import org.rusherhack.client.impl.EntitySpeed;
import org.rusherhack.client.impl.ViewClip;
import org.rusherhack.client.impl.Timestamps;
import org.rusherhack.client.impl.NoMineAnimation;
import org.rusherhack.client.impl.FreeLook;
import org.rusherhack.client.impl.PortalGodMode;
import org.rusherhack.client.impl.HotbarReplenish;
import org.rusherhack.client.impl.Quiver;
import org.rusherhack.client.impl.Gamemode;
import org.rusherhack.client.impl.BowSpam;
import org.rusherhack.client.impl.AutoTrader;
import org.rusherhack.client.impl.BreadCrumbs;
import org.rusherhack.client.impl.Nuker;
import org.rusherhack.client.impl.Theme;
import org.rusherhack.client.impl.Step;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.BossStack;
import org.rusherhack.client.impl.MultiTask;
import org.rusherhack.client.impl.NoSlow;
import org.rusherhack.client.impl.FullBright;
import org.rusherhack.client.impl.Windows;
import org.rusherhack.client.impl.AutoCrystal;
import org.rusherhack.client.impl.Criticals;
import org.rusherhack.client.impl.Baritone;
import org.rusherhack.client.impl.WaterSpeed;
import org.rusherhack.client.impl.ExtraChat;
import org.rusherhack.client.impl.Greeter;
import org.rusherhack.client.impl.Safewalk;
import org.rusherhack.client.impl.NoJumpDelay;
import org.rusherhack.client.impl.Freecam;
import org.rusherhack.client.impl.EntityControl;
import org.rusherhack.client.impl.AirPlace;
import org.rusherhack.client.impl.XCarry;
import org.rusherhack.client.impl.Ignite;
import org.rusherhack.client.impl.InventoryMove;
import org.rusherhack.client.impl.Trajectories;
import org.rusherhack.client.impl.Parkour;
import org.rusherhack.client.impl.ChatColors;
import org.rusherhack.client.impl.Jesus;
import org.rusherhack.client.impl.Crosshair;
import org.rusherhack.client.impl.InventoryCleaner;
import org.rusherhack.client.impl.SkinBlink;
import org.rusherhack.client.impl.NewChunks;
import org.rusherhack.client.impl.PvpInfo;
import org.rusherhack.client.impl.MobOwner;
import org.rusherhack.client.impl.AutoReply;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class FeatureManagerImpl
implements IFeatureManager<IModule>,
JsonSerializable {
    private final HashSet<IModule> field441;
    private boolean field612;
    private JsonConfiguration field256;
    private final List<IModule> field66;
    private static int field428;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public String field452() {
        long l = a ^ 0x84F292C7465L;
        long unused0 = 0xD10DF409A8A0A7BL ^ l;
        return this.field256.getFile().getName().replace("l[1^,", "");
    }

    private static /* synthetic */ void lambda$deserialize$0(JsonObject object, IModule iModule) {
        long l = a ^ 0x333638983687L;
        JsonObject jsonObject = object;
        object = iModule;
        iModule = jsonObject;
        object.deserialize(iModule);
    }

    public <T extends IFeature> T field265(Class<T> clazz) {
        block2: {
            IModule iModule;
            long l = a ^ 0x5D5BC4D6F30L;
            FeatureManagerImpl c_C0940A = iterator;
            Iterator<IModule> iterator = c_C0940A.field66.iterator();
            int n = FeatureManagerImpl.string156();
            block0: while (true) {
                if (!iterator.hasNext()) break block2;
                iModule = (IModule)iterator.next();
                do {
                    IModule iModule2;
                    if (iModule.getClass() != clazz) continue block0;
                    iModule = iModule2;
                } while (n == 0);
                break;
            }
            return (T)iModule;
        }
        return null;
    }

    @Override
    public Optional<IModule> getFeature(String string) {
        long l = a ^ 0x6C0B570B4C27L;
        FeatureManagerImpl c_C0940A = this;
        Iterator<IModule> iterator = c_C0940A.field66.iterator();
        int n = FeatureManagerImpl.string156();
        block6: while (true) {
            boolean bl = iterator.hasNext();
            block7: while (bl) {
                IModule iModule = iterator.next();
                String[] stringArray = iModule.getAliases();
                int n2 = stringArray.length;
                int n3 = 3 ^ 3;
                block8: while (true) {
                    int n4;
                    int n5 = n4 = n3;
                    while (true) {
                        block11: {
                            try {
                                if (n5 >= n2) continue block6;
                                n3 = stringArray[n4].equalsIgnoreCase(string) ? 1 : 0;
                                if (n == 0) continue block8;
                            }
                            catch (class_151 class_1512) {
                                throw FeatureManagerImpl.a(class_1512);
                            }
                            if (n == 0) continue block7;
                            try {
                                try {
                                    if (n == 0) continue;
                                    if (n3 != 0) {
                                    }
                                    break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw FeatureManagerImpl.a(class_1513);
                                }
                                return Optional.of(iModule);
                            }
                            catch (class_151 class_1514) {
                                throw FeatureManagerImpl.a(class_1514);
                            }
                        }
                        n5 = ++n4;
                    }
                    break;
                }
            }
            break;
        }
        return Optional.empty();
    }

    public FeatureManagerImpl(String object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x6383D537281BL;
                    FeatureManagerImpl c_C0940A = object2;
                    Object object2 = object;
                    object = c_C0940A;
                    long unused0 = 0x2ADAA8EC43DA5B8DL ^ l;
                    Object object3 = object;
                    object();
                    Object object4 = object;
                    ((FeatureManagerImpl)object).field66 = new ArrayList<IModule>();
                    ((FeatureManagerImpl)object).field612 = 2 & 5;
                    ((FeatureManagerImpl)object).field441 = new HashSet();
                    ((FeatureManagerImpl)object).field535();
                    ((FeatureManagerImpl)object3).field612 = 4 ^ 5;
                    ((FeatureManagerImpl)object3).field256 = JsonConfiguration.createConfiguration(WindowViewHandlerBase.$("OoFuNeQ"), (String)object2);
                    RusherhackImpl49.field381.invoke69().registerConfig(((FeatureManagerImpl)object).field256, (ISerializable<?>)((Object)((Configuration)((Object)((ISerializable)object)))));
                    int n = FeatureManagerImpl.string85();
                    RusherhackImpl49.invoke132.subscribe(object);
                    int n2 = n;
                    try {
                        try {
                            if (n2 == 0) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw FeatureManagerImpl.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw FeatureManagerImpl.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void string78(IModule jsonSerializable) {
        block4: {
            block5: {
                long l = a ^ 0x20E25480AC1CL;
                int n = FeatureManagerImpl.string85();
                var0_1 = var1_2;
                FeatureManagerImpl c_C0940A = this;
                try {
                    try {
                        if (n != 0) break block4;
                        FeatureManagerImpl c_C0940A2 = c_C0940A;
                        c_C0940A2.field66.add((IModule)var0_1);
                        RusherhackImpl49.invoke132.subscribe(var0_1);
                        if (!c_C0940A2.field612) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw FeatureManagerImpl.a(class_1512);
                    }
                    c_C0940A.field441.add((IModule)var0_1);
                }
                catch (class_151 class_1513) {
                    throw FeatureManagerImpl.a(class_1513);
                }
            }
            RusherhackImpl49.field381.invoke16().register((IReferenceable)var0_1);
        }
    }

    @Subscribe
    private void field462(EventRusherHack$PostInit object) {
        long l = a ^ 0xE3D650D77CEL;
        FeatureManagerImpl c_C0940A = this;
        object = c_C0940A.field530().iterator();
        int n = FeatureManagerImpl.string156();
        while (true) {
            JsonSerializable jsonSerializable;
            block3: {
                if (!object.hasNext()) break;
                jsonSerializable = (IModule)object.next();
                try {
                    if (n == 0) break block3;
                    if (!(jsonSerializable instanceof Module)) continue;
                }
                catch (class_151 class_1512) {
                    throw FeatureManagerImpl.a(class_1512);
                }
                jsonSerializable = this;
            }
            if ((this = ((Module)jsonSerializable).createCommand()) == null) continue;
            RusherhackImpl49.field381.invoke11().registerFeature((AbstractCommand)this);
            if (n == 0) break;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<File> field37() {
        int n;
        long l = a ^ 0x390327212FDL;
        FeatureManagerImpl c_C0940A = this;
        ArrayList<File> arrayList = new ArrayList<File>();
        File[] fileArray = Config.decode3.listFiles();
        int n2 = fileArray.length;
        int n3 = FeatureManagerImpl.string85();
        int n4 = n = 3 >> 2;
        while (true) {
            block12: {
                if (n4 >= n2) {
                    return arrayList;
                }
                File file = fileArray[n];
                try {
                    boolean bl;
                    block13: {
                        try {
                            try {
                                try {
                                    try {
                                        n4 = file.isDirectory() ? 1 : 0;
                                        if (n3 != 0) continue;
                                        if (n4 != 0) break block12;
                                    }
                                    catch (class_151 class_1512) {
                                        throw FeatureManagerImpl.a(class_1512);
                                    }
                                    long unused0 = 0x7458130820308BB3L ^ l;
                                    bl = file.getName().endsWith("l[1^,");
                                    if (n3 != 0) break block12;
                                }
                                catch (class_151 class_1513) {
                                    throw FeatureManagerImpl.a(class_1513);
                                }
                                if (bl) break block13;
                            }
                            catch (class_151 class_1514) {
                                throw FeatureManagerImpl.a(class_1514);
                            }
                            if (n3 == 0) break block12;
                        }
                        catch (class_151 class_1515) {
                            throw FeatureManagerImpl.a(class_1515);
                        }
                    }
                    bl = arrayList.add(file);
                }
                catch (class_151 class_1516) {
                    throw FeatureManagerImpl.a(class_1516);
                }
            }
            n4 = ++n;
        }
    }

    public void field214(String string, boolean bl) {
        int n;
        long l;
        block13: {
            Object object;
            FeatureManagerImpl c_C0940A;
            block14: {
                block11: {
                    block12: {
                        l = a ^ 0x127C2C0B5ACBL;
                        n = FeatureManagerImpl.string85();
                        c_C0940A = callSite;
                        long unused0 = 0x3D87854CF5C2419BL ^ l;
                        CallSite callSite = FeatureManagerImpl.b("\u00e7", "modules", (Object)string, (long)-8677579334403515480L, (long)l);
                        try {
                            try {
                                object = ((File)((Object)FeatureManagerImpl.b("\u00e2", (Object)callSite, (long)-8676484767231157593L, (long)l))).exists();
                                if (n != 0) break block11;
                                if (object) break block12;
                            }
                            catch (class_151 class_1512) {
                                throw FeatureManagerImpl.a(class_1512);
                            }
                            FeatureManagerImpl.b("\u00e2", (Object)callSite, (Object)c_C0940A, (long)-8682820905559115303L, (long)l);
                        }
                        catch (class_151 class_1513) {
                            throw FeatureManagerImpl.a(class_1513);
                        }
                    }
                    object = bl;
                }
                try {
                    try {
                        if (n != 0) break block13;
                        if (!object) break block14;
                    }
                    catch (class_151 class_1514) {
                        throw FeatureManagerImpl.a(class_1514);
                    }
                    FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("q", (long)-8675182488841437883L, (long)l), (long)-8676056597462825591L, (long)l), (Object)FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("q", (long)-8675182488841437883L, (long)l), (long)-8676056597462825591L, (long)l), (long)-8681999216147237914L, (long)l), (long)-8674297052044164082L, (long)l);
                }
                catch (class_151 class_1515) {
                    throw FeatureManagerImpl.a(class_1515);
                }
            }
            FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("q", (long)-8675182488841437883L, (long)l), (long)-8676056597462825591L, (long)l), (Object)FeatureManagerImpl.b("R", (Object)c_C0940A, (long)-8682291984376304981L, (long)l), (boolean)bl, (long)-8676251471176923631L, (long)l);
            FeatureManagerImpl.b("i", (Object)c_C0940A, (JsonConfiguration)((Object)callSite), (long)-8682291984376304981L, (long)l);
            FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("q", (long)-8675182488841437883L, (long)l), (long)-8676056597462825591L, (long)l), (Object)FeatureManagerImpl.b("R", (Object)c_C0940A, (long)-8682291984376304981L, (long)l), (Object)c_C0940A, (long)-8677764139050909567L, (long)l);
            object = FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("q", (long)-8675182488841437883L, (long)l), (long)-8676056597462825591L, (long)l), (Object)FeatureManagerImpl.b("R", (Object)c_C0940A, (long)-8682291984376304981L, (long)l), (long)-8674698530561883836L, (long)l);
        }
        try {
            FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("q", (long)-8675182488841437883L, (long)l), (long)-8676056597462825591L, (long)l), (Object)FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("q", (long)-8675182488841437883L, (long)l), (long)-8676056597462825591L, (long)l), (long)-8681999216147237914L, (long)l), (long)-8674698530561883836L, (long)l);
            ((Rusherhack$125)((Object)FeatureManagerImpl.b("\u00e2", (Object)FeatureManagerImpl.b("q", (long)-8675182488841437883L, (long)l), (long)-8681624719650391487L, (long)l))).field99(string);
            RusherHackAPI.schedule(() -> {
                long l = a ^ 0x18A80199ACD1L;
                ResizeableWindowImpl6.invoke92.field472();
            });
            if (!Setting.string87()) {
                FeatureManagerImpl.field276(++n);
            }
        }
        catch (class_151 class_1516) {
            throw FeatureManagerImpl.a(class_1516);
        }
    }

    public boolean field441(IModule jsonSerializable) {
        long l = a ^ 0x7DA3E1D6BA74L;
        FeatureManagerImpl c_C0940A = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = c_C0940A;
        return ((FeatureManagerImpl)jsonSerializable).field441.contains(jsonSerializable2);
    }

    public JsonElement field393() {
        JsonArray jsonArray;
        block4: {
            long l = a ^ 0x2D7058ABF133L;
            FeatureManagerImpl c_C0940A = this;
            JsonArray jsonArray2 = new JsonArray();
            int n = FeatureManagerImpl.string156();
            Object object = this = c_C0940A.field66.iterator();
            while (true) {
                if (!object.hasNext()) break;
                IModule iModule = (IModule)this.next();
                try {
                    jsonArray = jsonArray2;
                    if (n != 0) {
                        jsonArray.add((JsonElement)iModule.serialize());
                        object = this;
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw FeatureManagerImpl.a(class_1512);
                }
            }
            jsonArray = jsonArray2;
        }
        return jsonArray;
    }

    public List<IModule> field530() {
        long l = a ^ 0x45AA2609A8E0L;
        return this.field66;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void field535() {
        block23: {
            boolean bl;
            block21: {
                int n;
                block22: {
                    block19: {
                        block20: {
                            block17: {
                                block18: {
                                    long l = a ^ 0x59E79586753L;
                                    n = FeatureManagerImpl.string85();
                                    try {
                                        try {
                                            bl = RusherhackImpl49.field625;
                                            if (n != 0) break block17;
                                            if (!bl) break block18;
                                        }
                                        catch (class_151 class_1512) {
                                            throw FeatureManagerImpl.a(class_1512);
                                        }
                                        this.string78(new BaseFinder());
                                    }
                                    catch (class_151 class_1513) {
                                        throw FeatureManagerImpl.a(class_1513);
                                    }
                                }
                                bl = RusherhackImpl49.field173;
                            }
                            try {
                                try {
                                    if (n != 0) break block19;
                                    if (!bl) break block20;
                                }
                                catch (class_151 class_1514) {
                                    throw FeatureManagerImpl.a(class_1514);
                                }
                                this.string78(new Baritone());
                            }
                            catch (class_151 class_1515) {
                                throw FeatureManagerImpl.a(class_1515);
                            }
                        }
                        FeatureManagerImpl c_C0940A = this;
                        c_C0940A.string78(new Config());
                        c_C0940A.string78(new Background());
                        FeatureManagerImpl c_C0940A2 = this;
                        this.string78(new Capes());
                        FeatureManagerImpl c_C0940A3 = this;
                        c_C0940A.string78(new ClickGUI());
                        FeatureManagerImpl c_C0940A4 = this;
                        c_C0940A.string78(new Colors());
                        FeatureManagerImpl c_C0940A5 = this;
                        c_C0940A.string78(new Entities());
                        FeatureManagerImpl c_C0940A6 = this;
                        c_C0940A.string78(new CustomFont());
                        FeatureManagerImpl c_C0940A7 = this;
                        c_C0940A.string78(new HUD());
                        FeatureManagerImpl c_C0940A8 = this;
                        c_C0940A.string78(new Language());
                        FeatureManagerImpl c_C0940A9 = this;
                        c_C0940A.string78(new MainMenu());
                        FeatureManagerImpl c_C0940A10 = this;
                        c_C0940A.string78(new Rotations());
                        FeatureManagerImpl c_C0940A11 = this;
                        c_C0940A.string78(new Theme());
                        FeatureManagerImpl c_C0940A12 = this;
                        c_C0940A.string78(new Windows());
                        FeatureManagerImpl c_C0940A13 = this;
                        c_C0940A.string78(new Announcer());
                        FeatureManagerImpl c_C0940A14 = this;
                        c_C0940A.string78(new AntiSpam());
                        FeatureManagerImpl c_C0940A15 = this;
                        c_C0940A.string78(new ArmorAlert());
                        FeatureManagerImpl c_C0940A16 = this;
                        c_C0940A.string78(new AutoReply());
                        FeatureManagerImpl c_C0940A17 = this;
                        c_C0940A.string78(new ChatAppend());
                        FeatureManagerImpl c_C0940A18 = this;
                        c_C0940A.string78(new ChatColors());
                        FeatureManagerImpl c_C0940A19 = this;
                        c_C0940A.string78(new ExtraChat());
                        FeatureManagerImpl c_C0940A20 = this;
                        c_C0940A.string78(new FancyChat());
                        FeatureManagerImpl c_C0940A21 = this;
                        c_C0940A.string78(new GreenText());
                        FeatureManagerImpl c_C0940A22 = this;
                        c_C0940A.string78(new Greeter());
                        FeatureManagerImpl c_C0940A23 = this;
                        c_C0940A.string78(new LagDetector());
                        FeatureManagerImpl c_C0940A24 = this;
                        c_C0940A.string78(new RusherCrypt());
                        FeatureManagerImpl c_C0940A25 = this;
                        c_C0940A.string78(new Spammer());
                        FeatureManagerImpl c_C0940A26 = this;
                        c_C0940A.string78(new Timestamps());
                        FeatureManagerImpl c_C0940A27 = this;
                        c_C0940A.string78(new Translate());
                        FeatureManagerImpl c_C0940A28 = this;
                        c_C0940A.string78(new Anchor());
                        FeatureManagerImpl c_C0940A29 = this;
                        c_C0940A.string78(new Aura());
                        FeatureManagerImpl c_C0940A30 = this;
                        c_C0940A.string78(new AutoArmor());
                        FeatureManagerImpl c_C0940A31 = this;
                        c_C0940A.string78(new AutoCrystal());
                        FeatureManagerImpl c_C0940A32 = this;
                        c_C0940A.string78(new AutoDisconnect());
                        FeatureManagerImpl c_C0940A33 = this;
                        c_C0940A.string78(new AutoEXP());
                        FeatureManagerImpl c_C0940A34 = this;
                        c_C0940A.string78(new AutoSurround());
                        FeatureManagerImpl c_C0940A35 = this;
                        c_C0940A.string78(new AutoTotem());
                        FeatureManagerImpl c_C0940A36 = this;
                        c_C0940A.string78(new AutoTrap());
                        FeatureManagerImpl c_C0940A37 = this;
                        c_C0940A.string78(new AutoWeb());
                        FeatureManagerImpl c_C0940A38 = this;
                        c_C0940A.string78(new BowAimbot());
                        FeatureManagerImpl c_C0940A39 = this;
                        c_C0940A.string78(new BowSpam());
                        FeatureManagerImpl c_C0940A40 = this;
                        c_C0940A.string78(new Criticals());
                        FeatureManagerImpl c_C0940A41 = this;
                        c_C0940A.string78(new HoleFiller());
                        FeatureManagerImpl c_C0940A42 = this;
                        c_C0940A.string78(new HotbarReplenish());
                        FeatureManagerImpl c_C0940A43 = this;
                        c_C0940A.string78(new Ignite());
                        FeatureManagerImpl c_C0940A44 = this;
                        c_C0940A.string78(new PvpInfo());
                        FeatureManagerImpl c_C0940A45 = this;
                        c_C0940A.string78(new Quiver());
                        FeatureManagerImpl c_C0940A46 = this;
                        c_C0940A.string78(new TriggerBot());
                        bl = RusherhackImpl49.field173;
                    }
                    try {
                        try {
                            if (n != 0) break block21;
                            if (!bl) break block22;
                        }
                        catch (class_151 class_1516) {
                            throw FeatureManagerImpl.a(class_1516);
                        }
                        this.string78(new AutoHole());
                    }
                    catch (class_151 class_1517) {
                        throw FeatureManagerImpl.a(class_1517);
                    }
                }
                try {
                    FeatureManagerImpl c_C0940A = this;
                    c_C0940A.string78(new AntiAFK());
                    c_C0940A.string78(new AntiAim());
                    FeatureManagerImpl c_C0940A47 = this;
                    this.string78(new AntiHunger());
                    FeatureManagerImpl c_C0940A48 = this;
                    c_C0940A.string78(new AntiPacket());
                    FeatureManagerImpl c_C0940A49 = this;
                    c_C0940A.string78(new AntiQuit());
                    FeatureManagerImpl c_C0940A50 = this;
                    c_C0940A.string78(new AutoAccept());
                    FeatureManagerImpl c_C0940A51 = this;
                    c_C0940A.string78(new AutoMount());
                    FeatureManagerImpl c_C0940A52 = this;
                    c_C0940A.string78(new AutoNametag());
                    FeatureManagerImpl c_C0940A53 = this;
                    c_C0940A.string78(new AutoReconnect());
                    FeatureManagerImpl c_C0940A54 = this;
                    c_C0940A.string78(new AutoRespawn());
                    FeatureManagerImpl c_C0940A55 = this;
                    c_C0940A.string78(new AutoShear());
                    FeatureManagerImpl c_C0940A56 = this;
                    c_C0940A.string78(new AutoTrader());
                    if (n != 0) break block23;
                    bl = RusherhackImpl49.field173;
                }
                catch (class_151 class_1518) {
                    throw FeatureManagerImpl.a(class_1518);
                }
            }
            try {
                if (bl) {
                    this.string78(new AutoSorter());
                }
            }
            catch (class_151 class_1519) {
                throw FeatureManagerImpl.a(class_1519);
            }
            FeatureManagerImpl c_C0940A = this;
            c_C0940A.string78(new ExtraChest());
            c_C0940A.string78(new ExtraCraft());
            FeatureManagerImpl c_C0940A57 = this;
            this.string78(new ExtraScreenshot());
            FeatureManagerImpl c_C0940A58 = this;
            c_C0940A.string78(new ExtraSign());
            FeatureManagerImpl c_C0940A59 = this;
            c_C0940A.string78(new ExtraTab());
            FeatureManagerImpl c_C0940A60 = this;
            c_C0940A.string78(new ExtraTooltips());
            FeatureManagerImpl c_C0940A61 = this;
            c_C0940A.string78(new Gamemode());
            FeatureManagerImpl c_C0940A62 = this;
            c_C0940A.string78(new HitboxIgnore());
            FeatureManagerImpl c_C0940A63 = this;
            c_C0940A.string78(new LagReducer());
            FeatureManagerImpl c_C0940A64 = this;
            c_C0940A.string78(new NoForceRotate());
            FeatureManagerImpl c_C0940A65 = this;
            c_C0940A.string78(new Notifier());
            FeatureManagerImpl c_C0940A66 = this;
            c_C0940A.string78(new PingSpoof());
            FeatureManagerImpl c_C0940A67 = this;
            c_C0940A.string78(new PortalGui());
            FeatureManagerImpl c_C0940A68 = this;
            c_C0940A.string78(new RichPresence());
            FeatureManagerImpl c_C0940A69 = this;
            c_C0940A.string78(new SkinBlink());
            FeatureManagerImpl c_C0940A70 = this;
            c_C0940A.string78(new AutoWalk());
            FeatureManagerImpl c_C0940A71 = this;
            c_C0940A.string78(new BoatFly());
            FeatureManagerImpl c_C0940A72 = this;
            c_C0940A.string78(new ElytraFly());
            FeatureManagerImpl c_C0940A73 = this;
            c_C0940A.string78(new ElytraTweaks());
            FeatureManagerImpl c_C0940A74 = this;
            c_C0940A.string78(new EntityControl());
            FeatureManagerImpl c_C0940A75 = this;
            c_C0940A.string78(new EntitySpeed());
            FeatureManagerImpl c_C0940A76 = this;
            c_C0940A.string78(new Flight());
            FeatureManagerImpl c_C0940A77 = this;
            c_C0940A.string78(new IceSpeed());
            FeatureManagerImpl c_C0940A78 = this;
            c_C0940A.string78(new InventoryMove());
            FeatureManagerImpl c_C0940A79 = this;
            c_C0940A.string78(new Jesus());
            FeatureManagerImpl c_C0940A80 = this;
            c_C0940A.string78(new NoFall());
            FeatureManagerImpl c_C0940A81 = this;
            c_C0940A.string78(new NoJumpDelay());
            FeatureManagerImpl c_C0940A82 = this;
            c_C0940A.string78(new NoSlow());
            FeatureManagerImpl c_C0940A83 = this;
            c_C0940A.string78(new Parkour());
            FeatureManagerImpl c_C0940A84 = this;
            c_C0940A.string78(new Safewalk());
            FeatureManagerImpl c_C0940A85 = this;
            c_C0940A.string78(new Speed());
            FeatureManagerImpl c_C0940A86 = this;
            c_C0940A.string78(new Sprint());
            FeatureManagerImpl c_C0940A87 = this;
            c_C0940A.string78(new Step());
            FeatureManagerImpl c_C0940A88 = this;
            c_C0940A.string78(new TridentTweaks());
            FeatureManagerImpl c_C0940A89 = this;
            c_C0940A.string78(new Velocity());
            FeatureManagerImpl c_C0940A90 = this;
            c_C0940A.string78(new WaterSpeed());
            FeatureManagerImpl c_C0940A91 = this;
            c_C0940A.string78(new AntiLevitation());
            FeatureManagerImpl c_C0940A92 = this;
            c_C0940A.string78(new AutoBreed());
            FeatureManagerImpl c_C0940A93 = this;
            c_C0940A.string78(new AutoEat());
            FeatureManagerImpl c_C0940A94 = this;
            c_C0940A.string78(new AutoFish());
            FeatureManagerImpl c_C0940A95 = this;
            c_C0940A.string78(new AutoMine());
            FeatureManagerImpl c_C0940A96 = this;
            c_C0940A.string78(new AutoTool());
            FeatureManagerImpl c_C0940A97 = this;
            c_C0940A.string78(new AutoWither());
            FeatureManagerImpl c_C0940A98 = this;
            c_C0940A.string78(new Blink());
            FeatureManagerImpl c_C0940A99 = this;
            c_C0940A.string78(new ChorusControl());
            FeatureManagerImpl c_C0940A100 = this;
            c_C0940A.string78(new FastUse());
            FeatureManagerImpl c_C0940A101 = this;
            c_C0940A.string78(new GhostHand());
            FeatureManagerImpl c_C0940A102 = this;
            c_C0940A.string78(new InventoryCleaner());
            FeatureManagerImpl c_C0940A103 = this;
            c_C0940A.string78(new MiddleClick());
            FeatureManagerImpl c_C0940A104 = this;
            c_C0940A.string78(new MultiTask());
            FeatureManagerImpl c_C0940A105 = this;
            c_C0940A.string78(new PacketLogger());
            FeatureManagerImpl c_C0940A106 = this;
            c_C0940A.string78(new Phase());
            FeatureManagerImpl c_C0940A107 = this;
            c_C0940A.string78(new PortalGodMode());
            FeatureManagerImpl c_C0940A108 = this;
            c_C0940A.string78(new Reach());
            FeatureManagerImpl c_C0940A109 = this;
            c_C0940A.string78(new RotationLock());
            FeatureManagerImpl c_C0940A110 = this;
            c_C0940A.string78(new Swing());
            FeatureManagerImpl c_C0940A111 = this;
            c_C0940A.string78(new TickShift());
            FeatureManagerImpl c_C0940A112 = this;
            c_C0940A.string78(new XCarry());
            FeatureManagerImpl c_C0940A113 = this;
            c_C0940A.string78(new BlockOutline());
            FeatureManagerImpl c_C0940A114 = this;
            c_C0940A.string78(new Borders());
            FeatureManagerImpl c_C0940A115 = this;
            c_C0940A.string78(new BossStack());
            FeatureManagerImpl c_C0940A116 = this;
            c_C0940A.string78(new BreadCrumbs());
            FeatureManagerImpl c_C0940A117 = this;
            c_C0940A.string78(new BreakESP());
            FeatureManagerImpl c_C0940A118 = this;
            c_C0940A.string78(new Chams());
            FeatureManagerImpl c_C0940A119 = this;
            c_C0940A.string78(new Crosshair());
            FeatureManagerImpl c_C0940A120 = this;
            c_C0940A.string78(new ESP());
            FeatureManagerImpl c_C0940A121 = this;
            c_C0940A.string78(new Freecam());
            FeatureManagerImpl c_C0940A122 = this;
            c_C0940A.string78(new FreeLook());
            FeatureManagerImpl c_C0940A123 = this;
            c_C0940A.string78(new FullBright());
            FeatureManagerImpl c_C0940A124 = this;
            c_C0940A.string78(new Hitmarkers());
            FeatureManagerImpl c_C0940A125 = this;
            c_C0940A.string78(new HoleESP());
            FeatureManagerImpl c_C0940A126 = this;
            c_C0940A.string78(new LogoutSpots());
            FeatureManagerImpl c_C0940A127 = this;
            c_C0940A.string78(new Nametags());
            FeatureManagerImpl c_C0940A128 = this;
            c_C0940A.string78(new NoRender());
            FeatureManagerImpl c_C0940A129 = this;
            c_C0940A.string78(new RainbowEnchant());
            FeatureManagerImpl c_C0940A130 = this;
            c_C0940A.string78(new RangeCircle());
            FeatureManagerImpl c_C0940A131 = this;
            c_C0940A.string78(new Search());
            FeatureManagerImpl c_C0940A132 = this;
            c_C0940A.string78(new Tracers());
            FeatureManagerImpl c_C0940A133 = this;
            c_C0940A.string78(new Trajectories());
            FeatureManagerImpl c_C0940A134 = this;
            c_C0940A.string78(new ViewClip());
            FeatureManagerImpl c_C0940A135 = this;
            c_C0940A.string78(new ViewModel());
            FeatureManagerImpl c_C0940A136 = this;
            c_C0940A.string78(new Xray());
            FeatureManagerImpl c_C0940A137 = this;
            c_C0940A.string78(new Zoom());
            FeatureManagerImpl c_C0940A138 = this;
            c_C0940A.string78(new AirPlace());
            FeatureManagerImpl c_C0940A139 = this;
            c_C0940A.string78(new AutoTunnel());
            FeatureManagerImpl c_C0940A140 = this;
            c_C0940A.string78(new Avoid());
            FeatureManagerImpl c_C0940A141 = this;
            c_C0940A.string78(new Debug());
            FeatureManagerImpl c_C0940A142 = this;
            c_C0940A.string78(new BlockTweaks());
            FeatureManagerImpl c_C0940A143 = this;
            c_C0940A.string78(new ClientSideTime());
            FeatureManagerImpl c_C0940A144 = this;
            c_C0940A.string78(new Environment());
            FeatureManagerImpl c_C0940A145 = this;
            c_C0940A.string78(new FastBreak());
            FeatureManagerImpl c_C0940A146 = this;
            c_C0940A.string78(new FastPlace());
            FeatureManagerImpl c_C0940A147 = this;
            c_C0940A.string78(new ForcePlace());
            FeatureManagerImpl c_C0940A148 = this;
            c_C0940A.string78(new LiquidInteract());
            FeatureManagerImpl c_C0940A149 = this;
            c_C0940A.string78(new MobOwner());
            FeatureManagerImpl c_C0940A150 = this;
            c_C0940A.string78(new NewChunks());
            FeatureManagerImpl c_C0940A151 = this;
            c_C0940A.string78(new NoGlitchBlocks());
            FeatureManagerImpl c_C0940A152 = this;
            c_C0940A.string78(new NoMineAnimation());
            FeatureManagerImpl c_C0940A153 = this;
            this.string78(new Nuker());
            c_C0940A153.string78(new Scaffold());
            FeatureManagerImpl c_C0940A154 = this;
            this.string78(new SelfBlock());
            FeatureManagerImpl c_C0940A155 = this;
            c_C0940A153.string78(new SourceRemover());
            FeatureManagerImpl c_C0940A156 = this;
            c_C0940A153.string78(new Timer());
            FeatureManagerImpl c_C0940A157 = this;
            c_C0940A153.string78(new Waypoints());
            c_C0940A153.field66.sort(Comparator.comparing(INamed::getName));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean field267(JsonElement object) {
        long l = a ^ 0x679F211704ABL;
        FeatureManagerImpl c_C0940A = c_C0940A2;
        object = object.getAsJsonArray().iterator();
        int n = FeatureManagerImpl.string85();
        while (object.hasNext()) {
            FeatureManagerImpl c_C0940A2 = (JsonElement)object.next();
            try {
                c_C0940A2 = c_C0940A2.getAsJsonObject();
                long unused0 = 0xE07630675D531EAL ^ l;
                String string = c_C0940A2.get("_#\\'").getAsString();
                c_C0940A.getFeature(string).ifPresent(arg_0 -> FeatureManagerImpl.lambda$deserialize$0((JsonObject)c_C0940A2, arg_0));
                continue;
            }
            catch (Throwable throwable) {
                long unused1 = 0x6B0EBF9EACF825E0L ^ l;
                Object[] objectArray = new Object[2 ^ 3];
                objectArray[3 ^ 3] = throwable;
                FeatureManagerImpl.b("\u00e2", (Object)RusherhackImpl49.field591, (Object)"Failed to deserialize module", (Object)objectArray, (long)-2740724030873204068L, (long)l);
                if (n == 0) continue;
            }
            return true;
        }
        return true;
    }

    public static void field276(int n) {
        field428 = n;
    }

    public static int string85() {
        return field428;
    }

    public static int string156() {
        int n = FeatureManagerImpl.string85();
        try {
            if (n == 0) {
                return 41;
            }
        }
        catch (class_151 class_1512) {
            throw FeatureManagerImpl.a(class_1512);
        }
        return 0;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x334E;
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
                throw new RuntimeException("org/rusherhack/client/impl/FeatureManagerImpl", exception);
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
            FeatureManagerImpl.c[n2] = FeatureManagerImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FeatureManagerImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/FeatureManagerImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 35;
            case 1 -> 58;
            case 2 -> 14;
            case 3 -> 4;
            case 4 -> 46;
            case 5 -> 47;
            case 6 -> 1;
            case 7 -> 40;
            case 8 -> 51;
            case 9 -> 26;
            case 10 -> 25;
            case 11 -> 17;
            case 12 -> 11;
            case 13 -> 18;
            case 14 -> 7;
            case 15 -> 8;
            case 16 -> 62;
            case 17 -> 52;
            case 18 -> 60;
            case 19 -> 5;
            case 20 -> 41;
            case 21 -> 50;
            case 22 -> 10;
            case 23 -> 0;
            case 24 -> 59;
            case 25 -> 13;
            case 26 -> 57;
            case 27 -> 20;
            case 28 -> 39;
            case 29 -> 31;
            case 30 -> 2;
            case 31 -> 16;
            case 32 -> 45;
            case 33 -> 38;
            case 34 -> 53;
            case 35 -> 56;
            case 36 -> 42;
            case 37 -> 23;
            case 38 -> 63;
            case 39 -> 24;
            case 40 -> 49;
            case 41 -> 33;
            case 42 -> 9;
            case 43 -> 6;
            case 44 -> 27;
            case 45 -> 21;
            case 46 -> 32;
            case 47 -> 12;
            case 48 -> 54;
            case 49 -> 48;
            case 50 -> 43;
            case 51 -> 30;
            case 52 -> 55;
            case 53 -> 15;
            case 54 -> 44;
            case 55 -> 28;
            case 56 -> 37;
            case 57 -> 36;
            case 58 -> 29;
            case 59 -> 19;
            case 60 -> 34;
            case 61 -> 3;
            case 62 -> 22;
            default -> 61;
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
        FeatureManagerImpl.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "L\u0019m\u0011u\u001bP\u0003oMo\u000f@\u0000$\\k\u0007F\u0005~\u0011f\u001eJEiPi\bJ\f$|h\u0000E\u0002mJu\u000fW\u0002eQ";
        objectArray[1] = "\r\u000eF\u0016W\r\bAv\u001e\u0015\u0001";
        objectArray[2] = "c\u000e\u0015Tsr\u007f\u0014\u0017\bifo\u0017\\\u0019mni\u0012\u0006Thj|\u0010\\\u0081";
        objectArray[3] = Boolean.TYPE;
        FeatureManagerImpl.f[3] = "java/lang/Boolean";
        objectArray[4] = "W\f\u0007]\u0010KK\u0016\u0005\u0001\n_[\u0015N\u0010\u000eW]\u0010\u0014]\u043d";
        objectArray[5] = "7)*fN<+3(:T(;0c+P =59f\u02d8";
        objectArray[6] = "\u0019\u00054}\"_\u0005\u001f6!8K\u0015\u001c}0<C\u0013\u0019'}9G\u0006\u001b}\u020f";
        objectArray[7] = "\u0001ex\u0000L\u0019\u001d\u007fz\\V\r\r|1MQ\u001e\u000b9lKJ\u0018\u0007yx\u0000m\t\u001acv@Y";
        objectArray[8] = "\u0007o_zS8\u001bu]&I,\u000bv\u00167M$\rsLzH \u0018q\u0016\u02d5";
        objectArray[9] = "F\fw3W\u0004Z\u0016uoM\u0010J\u0015>~I\u0018L\u0010d3D\u0001@PsrK\u0017@\u0019>WV\u001eG=\u007fsC\u0018N\u000bb|Q\u0018F\u0010";
        objectArray[10] = "\u0013s(dpO\u0013s?8|@\t8?&|U\u000eIm\u007f,";
        objectArray[11] = "\u001e\u0016\\T8^\u0002\f^\b\"J\u0012\u000f\u0015\u0019&B\u0014\nOT+[\u0018JN\u0013d\\\u0018\n_\u0015=\u0005&\rU\u001e%\\'\r^\r\u0002J\u001f\u0000W\u001f8i\u0010\u0017^";
        objectArray[12] = "84\u001d4^r3;\f{#j <\u00052";
        objectArray[13] = "msw7p\u001dqiukj\taj>zn\u0001god7c\u0018k/Blq\u0000gsXxa\u0003CQY";
        objectArray[14] = "VH\u001b\u0011Hx]G\n^4aRG\f\u0012\nq";
        objectArray[15] = Void.TYPE;
        FeatureManagerImpl.f[15] = "java/lang/Void";
        objectArray[16] = "\u001f2_m^y\u0003(]1Dm\u0013+\u0016 C~\u0015nK&^e\u0011,Q9I\"9\u0013]1Em\u001c)B\"N`\u0015";
        objectArray[17] = Integer.TYPE;
        FeatureManagerImpl.f[17] = "java/lang/Integer";
        objectArray[18] = "/d\u0018\\[P3~\u001a\u0000AD#}Q\u0011EL%x\u000b\\@H0zQ\u048a";
        objectArray[19] = "!2\u001d9\u0012E?:\u0007vpY8'";
        objectArray[20] = "0L\u0003n>/.D\u0019!Y.?_\u0014{\u007f(";
        objectArray[21] = "tkK\u0019\u0000\\\u007fdZVaRto^\f";
        objectArray[22] = "]vG`7&AlE<-2Qo\u000e-):WjT`$#[*F+$'GvE`(<VqL+k\u001e]`U\" ";
        objectArray[23] = "\r\u001bvS7K\u0011\u0001t\u000f-_\u0001\u0002?\u001e*L\u0007Gr\u0012(S\u0003\u0007uS\u0004\\\u0011\u001dc\u001c&J!\u0006|\u0010$P\u0006";
        objectArray[24] = "7 Oi@?;(N\"\t7' Lim#;!g+B=1!V";
        objectArray[25] = "\b;<\u001aQF\u0014!>FKR\u0004\"uWLA\u0002g2ZWV\u0015/:WF@I\u0000\u0015UNV\u0003";
        objectArray[26] = "g\fnJuK\u0012,eEd\u0004o4vBmM\u0007";
        objectArray[27] = "\u0015vy\u0016c|\u000b~cY\u0002y\u000b~`\u0019,e";
        objectArray[28] = "K\u0012Q2\"->7T}\u0012%|;\u0000";
        objectArray[29] = "@1\u0017[\u0013'\\+\u0015\u0007\t3L(^\u0016\r;J-\u0004[\b?_/^\u0494";
        objectArray[30] = "$Y_\u001a)28C]F3&(@\u0016W7..EL\u001a:7\"\u0005^Q:3>Y]\u001a8(&FYZ?i*Y_\u001a\u001e)(CYZ/\u0015.M]F>)(N";
        objectArray[31] = "XRBD\u001b/DH@\u0018\u0001;TK\u000b\t\u0006(R\u000eI\u0005\u000e=^NBD \u0016XG";
        objectArray[32] = "\u000bb>Tz\u001a~B5[kU\u001fL>Po\u000fk";
        objectArray[33] = "q%\u0003Jl\u001f}-\u0002\u0001%\u0017a%\u0000JA\u0003}$/\u0016y\u0011k";
        objectArray[34] = "\u0001\u0011/:Wg\r\u0019.q\u001eo\u0011\u0011,:z{\r\u0010\rvZm\u0001\n";
        objectArray[35] = ">\u0006WODt\"\u001cU\u0013^`2\u001f\u001e\u0002Ys4Z\\\u000eQf8\u001aWOzn6\u0013U\u0013";
        objectArray[36] = "'$H\u0005\u0014p9,RJ\\p#&J\rUkc\u0006Q\nIp  L";
        objectArray[37] = ">XN5?\u001c5W_zR\u00185Kk1`\u00051W[1";
        objectArray[38] = "&8\u0002_\u0007\u0017:\"\u0000\u0003\u001d\u0003*!K\u0012\u0019\u000b,$\u0011_\u0014\u0012 d\u0003\u0014\u0014\u0016<8\u0000_\u0018\r-?\t\u0014[+\u0004%\u0001\u0004\u0019\u0007";
        objectArray[39] = "\u0000p3sT8\u001ex)<9\"\u0007a$`\u001b9\u0005c";
        objectArray[40] = "DE#yqQZM969Q@G!q0J\u0000b v<PGK;";
        objectArray[41] = "*neN\\D6tg\u0012FP&w,\u0003BX rvNG\\5p,\u0425";
        objectArray[42] = "wfe\u0013\n\u0019k|gO\u0010\r{\u007f,^\u0017\u001e}:gK\u001d\u0002l:GK\u001d\u0002lVwN";
        objectArray[43] = "[?tm?\\E7n\"YHB6Qie";
        objectArray[44] = "Yz\u000fn{|E`\r2ahUcF#e`Sf\u001cn`dFdF\u025c";
        objectArray[45] = "&\u0010\tv\u0017z:\n\u000b*\rn*\t@;\n},L\u00076\u0011j;\u0004\u000f;\u0000|g+<=\u0003j;\u0007\u0000;\u0000n+\u000e\u000b";
        objectArray[46] = "o\t',\t\u0003h\u0000,7y\u0016n\u00019$\u0003\fy\u0006B\"\u0007V}\u001b((\u0015Wtk+4\u0007]aW~5\u0015W\u0013";
        objectArray[47] = "\u001f;o\u001d\\r\u001dggQ6\u0121$=w]IeIcm\u0007T\u0019";
        objectArray[48] = "i]$nTB,\fn1&\u0207SY{1TC7[e8^'";
        objectArray[49] = "kG9x+jc\u0002)&F8?\u0002\u0002)#:RN 8|(<\f<zyW";
        objectArray[50] = "&!)6TL%+o4.@,-\u0016-\u0015J'&+#JO<A\u007f6P\u00192}*7B\u0013@";
        objectArray[51] = "-\u0007\u000b^8:/[\u0003\u0012R\u00a5\u0016Q\u0018]7:p\\\fF Q";
        objectArray[52] = "\u0010JNPU\u000f]J\t\u0010:\u023c-\u0013\u0013\u0011YE@\u0016J\u001eS";
        objectArray[53] = "{B\u0004\u0011-L)\u0000G\u0014]\u0006KBZ\tgU%\u0000FKb*{\u0016FK\"D9\n\u0004N]";
        objectArray[54] = "?GY#hJ}[\u001b&\u0017IiOZFvXo#\u0011}o\u001epMSa-\u001b\u000f\u0019Gg(\u001avQQ|q$";
        objectArray[55] = "I$VcgSG{Sx\u0000\u0001Dc|\u007fB\u0015Nyrnb\u0003Bc5bxTXn\rtn\u0003N\u001f";
        objectArray[56] = "\u0018\u000b\u007f\u0005H5\u0010[h@(%\u001fJuSL?\u0000]\u0014WVe\u001c@~]Dd\u00150";
        objectArray[57] = "\u001e\u0019\u0015Ssm\u001cE\u001d\u001f\u0019\u0560%\u001e\u0011\\&8\\V\u0007G\u007f";
        objectArray[58] = "F\u00115_%\u0006EO:AXXV\u0018%S$^Pu2W$UE\t=]d]*";
        objectArray[59] = "\u0001ZNu\u001b(\rWOu+\u007f\u0006\u0013H\u007f+pR\u0011O>\u0011|_\u0010O\u000e";
        objectArray[60] = "Q\u0018-aM+TA\"k|9\u0015\u001foo|,T\u0015,b\u0017$\u0004\u0002i\u0002\u0015=\u0011Na>@<\u0003D\u0013";
        objectArray[61] = "\u0016\u0002\u0012NR\u000f\u001eG\u0002\u0010?VN@\u00138^VB@o\u0015\u0005\tPB^\u0017\u0005P\u001f;";
        objectArray[62] = "TqJ\bBZ\u001b<]\u0000x\u0183i{RNGY\u00103DU\u001eg\u0000:J\u0000\n[U;X\nx";
        objectArray[63] = "sD\u00172Hz>DPr'\u010dNOH'B|qL\u0016(\\";
        objectArray[64] = "\t6\u000f\u0013\u0000\\\u0005;\u000e\u00130\u0001\u0005\u0007\u0018\u0016\u000b\b\u001bm\u0012\u0004\n\u0001keD\u0012KVQiI\u0013Kf";
        objectArray[65] = "\u000b&FF\u0010iF&\u0001\u0006\u007f}[=3T\u0016nK;\u00109OvN{\u0002W\rj\f~}[NhMqGWCiMA";
        objectArray[66] = "\u00075D|ek\u001e?\u001a`\u0001\u0445|-\u00164xf\u00154\u001cjd";
        objectArray[67] = "Py._i\u000eR%&\u0013\u0003\u0523k8.K`\u0015\u0005?'@{";
        objectArray[68] = "l@hO\u000f\u0007~[yL`D\u000f\u000ebOZ\u0017aL~\r_h?Z~\r\u001f\u0006}F<\b`";
        objectArray[69] = "LSZ\t\u0005Q\u0003\u001eM\u0001?\u056dqYBO\u0000R\b\u0011TTYl";
        objectArray[70] = "Q]\u0010:\u001fmHZ\u00187v<@Qy'\bnBM\u0013-\u001aoK=C,\bj\u0012D\u000b:\u00133,";
        objectArray[71] = "d\r-]\u00190!\\g\u0002k.7Kq/\f30Tsd\u0006/ [p\u0014\u000b0!5&\u0002\u0015j`Ln\u0014\u000e3^";
        objectArray[72] = "ZZ)\u0014$q\u001f\u000bcKVn\r\u0006\u007fD:_\u0007\u0004vL9\u0014\r\u0018fC:d\u0000\u0007g-lr\u001e]&T$d\u0005\u0004\u0018";
        objectArray[73] = "r`PV Akj\u000eJD\u0474\tj\u001aQtZ5?\u001bC~(";
        objectArray[74] = "}i4.=\f2$#&\u0007\u03ea@c,h8\u000f9+:sa1";
        objectArray[75] = "d\u0006Tx\t&)\u0006\u00138f\u053aY\nVa\f!%\u0011\u0012kW]";
        objectArray[76] = "h\u0004no3``A~1^0!\\h+%]k[mh`$#Mv1^";
        objectArray[77] = "%\u0018nB/[h\u0018)\u0002@I\u0018@j_yYa\u0006h\u0001} '@7\u00049YaBi\u0000@";
        objectArray[78] = "x-*\u0004\u001b-vr/\u001f|\u007fuj\u0000\u0018>k\u007fp\u0000\u0019\u0006yi\u0016/\u0003Ckbs,\t\u0005i\u0018";
        objectArray[79] = "\u0016}\u0007O0vF?C\nQ$\u0002l\u0011\r<\u0004\u001fd\u001d\u00187#xn\u001aN5pDn\t\r=O";
        objectArray[80] = "caUK*_0=J\u0013Q\u016c\u0000h\u000bUiY=`NE7";
        objectArray[81] = ",co30^ac(s_\u057d\u0011>22`\u001bhv$)9";
        objectArray[82] = "7xGi\u0017^;uFi'\u0005;\u0011G\u007f\\\t35=jB\t>tR-Y\u001alITiYT'u\u0001hK^U";
        objectArray[83] = "CND%;MA\u0012LiQ\u03eexH\u001b6 L\u0013JG>l";
        objectArray[84] = "b/.\u0016:9o;5\u0001Q%d1=\b-2s\u00101\u001a-\"s3\\\u001c3`ma`\u001c #e^5\b/o{b`\t=e\t";
        objectArray[85] = "\u0018\u001c6v\u001b\rF\u0006lkg\u0157#Vcq]\u001fM\u0014\u007f3X`J\u001dy9\u0015\\\u001f\u001ck3g";
        objectArray[86] = "m\u001bd\u0000\u0005< \u001b#@j\u038dP\u0017f\u0019\u0000;,\f\"\u0013[G";
        objectArray[87] = "m\u0004 >\u0002\u0001c[%%eS`C\n\">@w^%6e\fiGy&\u000bNu\u0005|Y";
        objectArray[88] = "Re.\u0012\r\tP9&^g\u014ei%)\u001c\u0004\u000f\u0011(0\u001d\u0017b";
        objectArray[89] = "jo=({\u0017(s\u007f-\u0004\u0014#v,v\u007f85m\"hi23p(\u00124\u001d\"1:|v\u0001`4E(b\u0007e5<`t\u001c<\u000b";
        objectArray[90] = " \u0018\u0005z?(/\u0012ErP2 \u0005\u0005\u0016=*v\u001b\t|78w\u0012y";
        objectArray[91] = "BT(\u0007VJA^n\u0005,NXYm\u0015PH^4z\u0011PCKHu\u001b\u0010K$";
        objectArray[92] = "a<1\u001c\b\u000fc`9Pb\u02c0Z;k\\[\u0016?~:\u0016\u0004d";
        objectArray[93] = "]z\u001d`n$\u0010zZ \u0001\u0449``Fvq6XyA~|";
        objectArray[94] = " p0T@5\",8\u0018*\u0572\u001b*5EJ`*+8UJ";
        objectArray[95] = "|#&w%\u0018q:'dH\u001al)8o4\r{F'm*\n?7;h)\u001d\u0001/\"jx\u0012=z#xr`";
        objectArray[96] = "%\u001aW*,$-_GtAxgoKh,r`DPcA#z]\u0015,8klFL\u0012";
        objectArray[97] = "\u0006IWVyMDU\u0015S\u0006Y[UK\u0005mN6UIQ6\u0013SKT\u0010\u007f#NK\u0012\\6FPVS\u0015\u0006\u0013RU\u0015\u0013hQN\u0017\u0010l";
        objectArray[98] = "S\u001afa#\u0019\u0016K,>Q\u026biO-&?\u0010\u0019B2'QF\u000f\\hf(\u000e\u0019G1X8\u0007\u0017\u0012%dm\u0006\u0005\u0018W";
        objectArray[99] = "9\\\u0018yY\b6VXq6\u0014=J\"xF\bT\u000b\u0002k\tJ-C\u0014pPt";
        objectArray[100] = "2Vq'OD\u007fV6g \u0267\u000fQq;GX2_.>\\?5W4g\u001eF}A/> ";
        objectArray[101] = "Y|\u001b8l2@{\u00135\u0005aCz\u000e!dl_\u001c\u001f6>dTv\u0015$?m$&\u00146:4]n\u0002-c\n";
        objectArray[102] = "\u0010\u00127MJd\u001d\r6#Iy\u0001&(GK\u0014DQ4\u001bK)L\u0014$E&";
        objectArray[103] = "\u001fXHY\t#J\u0016PZr\"\u0001PE\u0019r\u007f\u001fR\u0018\u001c\u001c=\u0003\u0010\u001dc\u0017!\u0019M_\u0000\u001frE\u0010\"\n\t1KX\u001e_\b#A*";
        objectArray[104] = "-B=\u00034\u0003`BzC[\u03ef\u0010\\`\r>\u001e+\u001fgF:xy^xL)D,_jF[";
        objectArray[105] = "\f~cQn8\u000f lO\u0013n\fv\tYm<\u000ejcS\u007f=\u0007\u001a3Rm8^c{Dva`";
        objectArray[106] = "O0a8d?\u00020&x\u000b\u04f1r;>-n9M8`\"pD";
        objectArray[107] = "]~WW\u0005\u001cU.@\u0012e\u001bZ>Q\u0012\u0004\u001eS$N\u0005e\u001aI~R\u0018\u000f\u0010[\u007f[h_\u0011Iz\u0002\u0011\u0017\u0007R#<";
        objectArray[108] = "\u001fu/,p1Kpj;M4E\u007f},0+C\u001fyp? \u001ex+?7=.vk>}=\u0012#j,wO";
        objectArray[109] = "\u0016\u0014P\u001f3\u000b\u0000\u0002\u0007\tB\\\u001d\u0010j^&KJ\u0013\u0004\u001c:\tOl\nU!T\u0017Q\u0004\n$Op";
        objectArray[110] = ">V\\\u001dz\u0011oD\u0003Q\u0004\u00003WuHe\u0006%FG,eRgEAGn\u0000?M<";
        objectArray[111] = "\b~O#V.\n\"Go<\u01fe3yK,\u0003{J1]7Z";
        objectArray[112] = "9_!\u001b\u0005Ht_f[j\u0261\u0004S#\u0002\u0000OxHg\b[3mCdT\u0018\u000f8Bv^j";
        objectArray[113] = "18IY\u0017x4aFS&~u3\u001eFK^h8\u0019[Ihu7\u000b[As\u000fn\u0013B\u001cja,\u000f\u0000\u0019\u0015?:\u000f\u0000Y{}&M\u0005&+i`\u0014\u000bK.0o\u001e:";
        objectArray[114] = "\u0002 G2^\u0017\u0013z]l;\u0013\u001f'_fA\u0019\u001e-'t\u0000\u0015\u001e#Ct\u000b\t\u0016B]m[E\u001d-L7A\u001bx";
        objectArray[115] = "90\u0007YL*t0@\u0019#\u049c\u0004>GX\u0013#8kFJ\u0019Q";
        objectArray[116] = "3(@\u0015ynvy\nJ\u000bqd\u007f\u0010Wwfs[\u0016Jejf\u0010\u001cVuee`\u0011It\u000bc+\u001a\u0013k`k{\rV\u000bbrnA^77s|K,";
        objectArray[117] = "\u0012i,\nV-_ikJ9\u038b/n,\u0016^1\u0012`s\u0013EV";
        Object[] objectArray2 = objectArray;
        objectArray[118] = "uM`$ 3v\u0013o:]w~SvA'ny\u0014o.64cJ\n(&r)[6}'`#)";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FeatureManagerImpl.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                FeatureManagerImpl.e[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = FeatureManagerImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FeatureManagerImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = FeatureManagerImpl.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = FeatureManagerImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FeatureManagerImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FeatureManagerImpl.a(clazz3, string2, clazz2)) != null) {
                    FeatureManagerImpl.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FeatureManagerImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FeatureManagerImpl.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FeatureManagerImpl.b(1509563559712560L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = FeatureManagerImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FeatureManagerImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = FeatureManagerImpl.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = FeatureManagerImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FeatureManagerImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FeatureManagerImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        FeatureManagerImpl.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FeatureManagerImpl.b(1509563559712560L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FeatureManagerImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FeatureManagerImpl.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FeatureManagerImpl.b(1509563559712560L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'R' || c == 'i' || c == 'q' || c == 'b') {
                field = FeatureManagerImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FeatureManagerImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FeatureManagerImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/FeatureManagerImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FeatureManagerImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FeatureManagerImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

