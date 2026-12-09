/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_247;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_7202;
import net.minecraft.class_746;
import org.rusherhack.client.B;
import org.rusherhack.client.GlobalsImpl6;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.accessors.world.IMixinClientLevel;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$204;
import org.rusherhack.client.impl.Rusherhack$272;
import org.rusherhack.client.impl.Rusherhack$282;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.events.game.Game$3;
import org.rusherhack.client.impl.events.game.EventCancellableImpl19;
import org.rusherhack.client.impl.m;
import org.rusherhack.client.impl.invoke;
import org.rusherhack.client.impl.invoke34;
import org.rusherhack.client.impl.field312;
import org.rusherhack.client.impl.field511;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoSurround
extends ToggleableModule {
    private final EnumSetting<Rusherhack$204> field145;
    private final ColorSetting decrypt;
    private final BooleanSetting field214;
    private final BooleanSetting field316;
    private class_243 field165;
    private final BooleanSetting field243;
    private int field221;
    private final BooleanSetting field90;
    private int invoke78;
    private final BooleanSetting string118;
    private class_3965 field467;
    private final NumberSetting<Float> field413;
    private final NumberSetting<Integer> string124;
    private final BooleanSetting field557;
    private final BooleanSetting field460;
    private final Timer field160;
    private final BooleanSetting string32;
    private final Timer string123;
    private final BooleanSetting field256;
    private final BooleanSetting field489;
    private class_2338 field226;
    private final BooleanSetting method48;
    private final NumberSetting<Integer> field586;
    private SortedSet<class_2338> field511;
    public static AutoSurround field245;
    private final BooleanSetting field374;
    private final NumberSetting<Float> field608;
    private final BooleanSetting field102;
    private final BooleanSetting field134;
    private final BooleanSetting field449;
    private final EnumSetting<Rusherhack$272> field30;
    private final BooleanSetting field131;
    private final EnumSetting<Rusherhack$282> field464;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=-4)
    private void field368(EventUpdate object) {
        Object object2;
        CallSite callSite;
        long l;
        block160: {
            Boolean bl;
            block159: {
                boolean bl2;
                int[] nArray;
                block158: {
                    CallSite callSite2;
                    block154: {
                        block155: {
                            Object object3;
                            block156: {
                                block157: {
                                    block147: {
                                        Object object4;
                                        Iterator iterator;
                                        Object object5;
                                        block143: {
                                            block144: {
                                                Object object6;
                                                block141: {
                                                    block142: {
                                                        block140: {
                                                            block137: {
                                                                block138: {
                                                                    Object object7;
                                                                    block139: {
                                                                        block134: {
                                                                            block135: {
                                                                                Object object8;
                                                                                block136: {
                                                                                    Object object9;
                                                                                    block132: {
                                                                                        block133: {
                                                                                            Object object10;
                                                                                            block130: {
                                                                                                block131: {
                                                                                                    block129: {
                                                                                                        m m2;
                                                                                                        Object object11;
                                                                                                        block124: {
                                                                                                            block128: {
                                                                                                                block125: {
                                                                                                                    boolean bl3;
                                                                                                                    block126: {
                                                                                                                        block127: {
                                                                                                                            class_310 class_3102;
                                                                                                                            Object object12;
                                                                                                                            block123: {
                                                                                                                                block122: {
                                                                                                                                    int n;
                                                                                                                                    block121: {
                                                                                                                                        l = a ^ 0x73E953B2643AL;
                                                                                                                                        nArray = invoke34.field156();
                                                                                                                                        AutoSurround module_5F62B0 = object12;
                                                                                                                                        object12 = object;
                                                                                                                                        object = module_5F62B0;
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    n = (((Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)object, (long)4191890220281493397L, (long)l))).getValue()).booleanValue()) ? 1 : 0;
                                                                                                                                                    if (nArray != null) break block121;
                                                                                                                                                    if (n == 0) break block122;
                                                                                                                                                }
                                                                                                                                                catch (class_151 class_1512) {
                                                                                                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1512, (long)4196803979427288931L, (long)l);
                                                                                                                                                }
                                                                                                                                                class_3102 = Globals.mc;
                                                                                                                                                if (nArray != null) break block123;
                                                                                                                                            }
                                                                                                                                            catch (class_151 class_1513) {
                                                                                                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1513, (long)4196803979427288931L, (long)l);
                                                                                                                                            }
                                                                                                                                            double d = (double)AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)class_3102, (long)4188472716984004631L, (long)l), (long)4195459486904005375L, (long)l) - 0.0;
                                                                                                                                            n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                                                                                                                        }
                                                                                                                                        catch (class_151 class_1514) {
                                                                                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1514, (long)4196803979427288931L, (long)l);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        if (n <= 0) {
                                                                                                                                            ((ToggleableModule)object).toggle();
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    catch (class_151 class_1515) {
                                                                                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1515, (long)4196803979427288931L, (long)l);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                class_3102 = Globals.mc;
                                                                                                                            }
                                                                                                                            object12 = ((IMixinClientLevel)((Object)AutoSurround.e("\u00df", (Object)class_3102, (long)4190307783128316908L, (long)l))).invokeGetBlockStatePredictionHandler();
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            Object object13 = object;
                                                                                                                                            AutoSurround.e("\u00a2", (Object)object13, (int)((class_7202)object12).method_41937().method_41942(), (long)4192920643342296804L, (long)l);
                                                                                                                                            ((class_7202)object12).close();
                                                                                                                                            object11 = ((Setting)((Object)AutoSurround.e("\u00df", (Object)object13, (long)4190571800574965379L, (long)l))).getValue();
                                                                                                                                            m2 = m.ACTIVE;
                                                                                                                                            if (nArray != null) break block124;
                                                                                                                                            if (object11 != m2) break block125;
                                                                                                                                        }
                                                                                                                                        catch (class_151 class_1516) {
                                                                                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1516, (long)4196803979427288931L, (long)l);
                                                                                                                                        }
                                                                                                                                        bl3 = PlayerUtils.getInput().hasHorizontalInput();
                                                                                                                                        if (nArray != null) break block126;
                                                                                                                                    }
                                                                                                                                    catch (class_151 class_1517) {
                                                                                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1517, (long)4196803979427288931L, (long)l);
                                                                                                                                    }
                                                                                                                                    if (!bl3) break block127;
                                                                                                                                }
                                                                                                                                catch (class_151 class_1518) {
                                                                                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1518, (long)4196803979427288931L, (long)l);
                                                                                                                                }
                                                                                                                                ((Timer)((Object)AutoSurround.e("\u00df", (Object)object, (long)4200776809917452565L, (long)l))).reset();
                                                                                                                            }
                                                                                                                            catch (class_151 class_1519) {
                                                                                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1519, (long)4196803979427288931L, (long)l);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            object11 = object;
                                                                                                                            if (nArray != null) break block128;
                                                                                                                            bl3 = ((Timer)((Object)AutoSurround.e("\u00df", object11, (long)4200776809917452565L, (long)l))).ticksPassed((Integer)((Setting)((Object)AutoSurround.e("\u00df", object11, (long)4190672250506626908L, (long)l))).getValue());
                                                                                                                        }
                                                                                                                        catch (class_151 class_15110) {
                                                                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15110, (long)4196803979427288931L, (long)l);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        if (!bl3) {
                                                                                                                            AutoSurround.e("\u00df", (Object)object, (long)4200482077363975260L, (long)l).clear();
                                                                                                                            return;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    catch (class_151 class_15111) {
                                                                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15111, (long)4196803979427288931L, (long)l);
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    object10 = object;
                                                                                                                    if (nArray != null) break block129;
                                                                                                                    object11 = ((Setting)((Object)AutoSurround.e("\u00df", (Object)object10, (long)4190571800574965379L, (long)l))).getValue();
                                                                                                                }
                                                                                                                catch (class_151 class_15112) {
                                                                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15112, (long)4196803979427288931L, (long)l);
                                                                                                                }
                                                                                                            }
                                                                                                            m2 = m.UNTIL_MOVE;
                                                                                                        }
                                                                                                        if (object11 != m2) break block133;
                                                                                                        object10 = object;
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (nArray != null) break block130;
                                                                                                                if ((double)B.string78((class_243)((Object)AutoSurround.e("\u00df", (Object)object10, (long)4191046267486673084L, (long)l))) > 0.9) break block131;
                                                                                                            }
                                                                                                            catch (class_151 class_15113) {
                                                                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15113, (long)4196803979427288931L, (long)l);
                                                                                                            }
                                                                                                            double d = ((class_243)((Object)AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)4188472716984004631L, (long)l), (long)4193245418597156091L, (long)l))).field_1351 - 0.0;
                                                                                                            object9 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                                                                                            if (nArray != null) break block132;
                                                                                                        }
                                                                                                        catch (class_151 class_15114) {
                                                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15114, (long)4196803979427288931L, (long)l);
                                                                                                        }
                                                                                                        if (object9 <= 0) break block133;
                                                                                                    }
                                                                                                    catch (class_151 class_15115) {
                                                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15115, (long)4196803979427288931L, (long)l);
                                                                                                    }
                                                                                                }
                                                                                                object10 = object;
                                                                                            }
                                                                                            ((ToggleableModule)object10).toggle();
                                                                                            return;
                                                                                        }
                                                                                        boolean bl4 = (3 & 5) != 0;
                                                                                        object9 = AutoSurround.e("\u00fb", (Object)AutoSurround.e("\u00dc", (long)4184785772331997392L, (long)l), (boolean)bl4, (boolean)bl4, (long)4201408492902983739L, (long)l);
                                                                                    }
                                                                                    object6 = callSite = object9;
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    if (nArray != null) break block134;
                                                                                                    if (object6 >= 36) break block135;
                                                                                                }
                                                                                                catch (class_151 class_15116) {
                                                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15116, (long)4196803979427288931L, (long)l);
                                                                                                }
                                                                                                object8 = object;
                                                                                                if (nArray != null) break block136;
                                                                                            }
                                                                                            catch (class_151 class_15117) {
                                                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15117, (long)4196803979427288931L, (long)l);
                                                                                            }
                                                                                            if (((Setting)((Object)AutoSurround.e("\u00df", (Object)object8, (long)4190571800574965379L, (long)l))).getValue() != m.MACRO) return;
                                                                                        }
                                                                                        catch (class_151 class_15118) {
                                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15118, (long)4196803979427288931L, (long)l);
                                                                                        }
                                                                                        Object object14 = object;
                                                                                        object8 = object14;
                                                                                        long unused2 = 0x6430271D65C20C99L ^ l;
                                                                                        ((Module)object14).sendNotification(NotificationType.ERROR, (String)((Object)((NotificationType)((Object)"You have no obsidian in your hotbar!"))));
                                                                                    }
                                                                                    catch (class_151 class_15119) {
                                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15119, (long)4196803979427288931L, (long)l);
                                                                                    }
                                                                                }
                                                                                ((ToggleableModule)object8).toggle();
                                                                                return;
                                                                            }
                                                                            object6 = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)object, (long)4185059650556941348L, (long)l))).getValue();
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        if (nArray != null) break block137;
                                                                                                        if (object6 == null) break block138;
                                                                                                    }
                                                                                                    catch (class_151 class_15120) {
                                                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15120, (long)4196803979427288931L, (long)l);
                                                                                                    }
                                                                                                    object6 = callSite;
                                                                                                    if (nArray != null) break block137;
                                                                                                }
                                                                                                catch (class_151 class_15121) {
                                                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15121, (long)4196803979427288931L, (long)l);
                                                                                                }
                                                                                                if (object6 == InventoryUtils.getSelectedHotbarSlot() + 36) break block138;
                                                                                            }
                                                                                            catch (class_151 class_15122) {
                                                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15122, (long)4196803979427288931L, (long)l);
                                                                                            }
                                                                                            object6 = callSite;
                                                                                            if (nArray != null) break block137;
                                                                                        }
                                                                                        catch (class_151 class_15123) {
                                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15123, (long)4196803979427288931L, (long)l);
                                                                                        }
                                                                                        if (object6 == 45) break block138;
                                                                                    }
                                                                                    catch (class_151 class_15124) {
                                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15124, (long)4196803979427288931L, (long)l);
                                                                                    }
                                                                                    object7 = object;
                                                                                    if (nArray != null) break block139;
                                                                                }
                                                                                catch (class_151 class_15125) {
                                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15125, (long)4196803979427288931L, (long)l);
                                                                                }
                                                                                if (((Setting)((Object)AutoSurround.e("\u00df", (Object)object7, (long)4190571800574965379L, (long)l))).getValue() != m.MACRO) return;
                                                                            }
                                                                            catch (class_151 class_15126) {
                                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15126, (long)4196803979427288931L, (long)l);
                                                                            }
                                                                            Object object15 = object;
                                                                            object7 = object15;
                                                                            long unused3 = 0x68FEB1BB4ACA3426L ^ l;
                                                                            ((Module)object15).sendNotification(NotificationType.ERROR, (String)((Object)((NotificationType)((Object)invoke.field571("<enc:69c4bbfe>")))));
                                                                        }
                                                                        catch (class_151 class_15127) {
                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15127, (long)4196803979427288931L, (long)l);
                                                                        }
                                                                    }
                                                                    ((ToggleableModule)object7).toggle();
                                                                    return;
                                                                }
                                                                Object object16 = object;
                                                                AutoSurround.e("\u00a2", (Object)object16, (SortedSet)((Object)AutoSurround.e("\u00e6", (Object)object16, (long)4199354854905295293L, (long)l)), (long)4200482077363975260L, (long)l);
                                                                AutoSurround.e("\u00a2", (Object)object16, null, (long)4190321497906520728L, (long)l);
                                                                AutoSurround.e("\u00a2", (Object)object, null, (long)4192980395692120401L, (long)l);
                                                                object6 = AutoSurround.e("\u00e6", (Object)invoke34.field318, (long)4184197735562683936L, (long)l);
                                                            }
                                                            try {
                                                                if (nArray != null) break block140;
                                                                if (object6 == null) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (class_151 class_15128) {
                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15128, (long)4196803979427288931L, (long)l);
                                                            }
                                                            object6 = AutoSurround.e("\u00e6", (Object)object, (long)4192806858369030709L, (long)l);
                                                        }
                                                        try {
                                                            try {
                                                                if (nArray != null) break block141;
                                                                if (object6 != null) break block142;
                                                            }
                                                            catch (class_151 class_15129) {
                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15129, (long)4196803979427288931L, (long)l);
                                                            }
                                                            AutoSurround.e("\u00e6", (Object)object, (long)4197188426009473336L, (long)l);
                                                            return;
                                                        }
                                                        catch (class_151 class_15130) {
                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15130, (long)4196803979427288931L, (long)l);
                                                        }
                                                    }
                                                    try {
                                                        object5 = object;
                                                        if (nArray != null) break block143;
                                                        object6 = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)object5, (long)4189628970918154158L, (long)l))).getValue();
                                                    }
                                                    catch (class_151 class_15131) {
                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15131, (long)4196803979427288931L, (long)l);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (object6 != null) break block144;
                                                        object5 = object;
                                                        if (nArray != null) break block143;
                                                    }
                                                    catch (class_151 class_15132) {
                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15132, (long)4196803979427288931L, (long)l);
                                                    }
                                                    if (AutoSurround.e("\u00e6", (Object)object5, (long)4195904742576295204L, (long)l) != null) break block144;
                                                }
                                                catch (class_151 class_15133) {
                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15133, (long)4196803979427288931L, (long)l);
                                                }
                                                double d = (double)AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)4188472716984004631L, (long)l), (long)4196073987104589198L, (long)l) + 0.5;
                                                double d2 = (double)AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)4188472716984004631L, (long)l), (long)4190194276504364237L, (long)l) + 0.5;
                                                reference var9_9 = AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)4188472716984004631L, (long)l), (long)4195077830245176727L, (long)l) - d;
                                                Object object17 = AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)4188472716984004631L, (long)l), (long)4184888635013970341L, (long)l) - d2;
                                                reference v49 = var9_9;
                                                while (true) {
                                                    double d3;
                                                    Object object18;
                                                    block146: {
                                                        block145: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (Math.abs((double)v49) >= 0.2) break block145;
                                                                        object18 = Math.abs((double)object17);
                                                                        d3 = 0.2;
                                                                        if (nArray != null) break block146;
                                                                    }
                                                                    catch (class_151 class_15134) {
                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15134, (long)4196803979427288931L, (long)l);
                                                                    }
                                                                    if (nArray != null) break block146;
                                                                }
                                                                catch (class_151 class_15135) {
                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15135, (long)4196803979427288931L, (long)l);
                                                                }
                                                                if (!(object18 >= d3)) break;
                                                            }
                                                            catch (class_151 class_15136) {
                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15136, (long)4196803979427288931L, (long)l);
                                                            }
                                                        }
                                                        AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)4188472716984004631L, (long)l), (double)(AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)4188472716984004631L, (long)l), (long)4195077830245176727L, (long)l) + MathUtils.clamp((double)(-var9_9), -0.1, 0.1)), (double)AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)4188472716984004631L, (long)l), (long)4197329151712459100L, (long)l), (double)(AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)4188472716984004631L, (long)l), (long)4184888635013970341L, (long)l) + MathUtils.clamp((double)(-object17), -0.1, 0.1)), (long)4198588365863499495L, (long)l);
                                                        var9_9 = AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)4188472716984004631L, (long)l), (long)4195077830245176727L, (long)l) - d;
                                                        object18 = AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)4188472716984004631L, (long)l), (long)4184888635013970341L, (long)l);
                                                        d3 = d2;
                                                    }
                                                    object17 = object18 - d3;
                                                    v49 = var9_9;
                                                }
                                            }
                                            object5 = object;
                                        }
                                        Iterator iterator2 = iterator = AutoSurround.e("\u00df", (Object)object5, (long)4200482077363975260L, (long)l).iterator();
                                        while (true) {
                                            Object object19;
                                            block153: {
                                                boolean bl5;
                                                block151: {
                                                    block152: {
                                                        CallSite callSite3;
                                                        CallSite callSite4;
                                                        class_2338 class_23382;
                                                        block149: {
                                                            block148: {
                                                                int n;
                                                                int n2;
                                                                class_2350[] class_2350Array;
                                                                if (iterator2.hasNext()) {
                                                                    class_23382 = (class_2338)iterator.next();
                                                                    callSite2 = AutoSurround.e("\u00e6", (Object)object, (Object)class_23382, (long)4192074204620302039L, (long)l);
                                                                    try {
                                                                        try {
                                                                            if (nArray != null) break block147;
                                                                            if (callSite2 != null) break block148;
                                                                        }
                                                                        catch (class_151 class_15137) {
                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15137, (long)4196803979427288931L, (long)l);
                                                                        }
                                                                        if (AutoSurround.e("\u00fb", (Object)class_23382, (long)4200338452729603958L, (long)l) == null) break block148;
                                                                    }
                                                                    catch (class_151 class_15138) {
                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15138, (long)4196803979427288931L, (long)l);
                                                                    }
                                                                    class_2350Array = class_2350.values();
                                                                    n2 = class_2350Array.length;
                                                                    n = 3 ^ 3;
                                                                } else {
                                                                    object4 = object;
                                                                    break;
                                                                }
                                                                while (n < n2) {
                                                                    int n3;
                                                                    block150: {
                                                                        class_2350 class_23502 = class_2350Array[n3];
                                                                        class_2338 class_23383 = class_23382.method_10093(class_23502);
                                                                        if (nArray == null) {
                                                                            callSite4 = AutoSurround.e("\u00e6", (Object)object, (Object)class_23383, (long)4192074204620302039L, (long)l);
                                                                            try {
                                                                                try {
                                                                                    if (nArray != null) break block149;
                                                                                    if (callSite4 == null) break block150;
                                                                                }
                                                                                catch (class_151 class_15139) {
                                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15139, (long)4196803979427288931L, (long)l);
                                                                                }
                                                                                callSite4 = callSite3;
                                                                                break block149;
                                                                            }
                                                                            catch (class_151 class_15140) {
                                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15140, (long)4196803979427288931L, (long)l);
                                                                            }
                                                                        }
                                                                    }
                                                                    n = ++n3;
                                                                }
                                                            }
                                                            callSite4 = callSite3;
                                                        }
                                                        try {
                                                            if (callSite4 == null) {
                                                                iterator2 = iterator;
                                                                continue;
                                                            }
                                                        }
                                                        catch (class_151 class_15141) {
                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15141, (long)4196803979427288931L, (long)l);
                                                        }
                                                        try {
                                                            try {
                                                                Object object20 = object;
                                                                AutoSurround.e("\u00a2", (Object)object20, (class_2338)class_23382, (long)4190321497906520728L, (long)l);
                                                                AutoSurround.e("\u00a2", (Object)object20, (class_3965)((Object)callSite3), (long)4192980395692120401L, (long)l);
                                                                bl5 = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)object, (long)4191814027777165088L, (long)l))).getValue();
                                                                if (nArray != null) break block151;
                                                                if (bl5) break block152;
                                                            }
                                                            catch (class_151 class_15142) {
                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15142, (long)4196803979427288931L, (long)l);
                                                            }
                                                            object4 = object;
                                                            break;
                                                        }
                                                        catch (class_151 class_15143) {
                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15143, (long)4196803979427288931L, (long)l);
                                                        }
                                                    }
                                                    try {
                                                        object19 = object;
                                                        if (nArray != null) break block153;
                                                        bl5 = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)object19, (long)4195204077564209546L, (long)l))).getValue();
                                                    }
                                                    catch (class_151 class_15144) {
                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15144, (long)4196803979427288931L, (long)l);
                                                    }
                                                }
                                                try {
                                                    if (bl5) {
                                                        Object object21 = object;
                                                        AutoSurround.e("\u00e6", (Object)object21, (Object)AutoSurround.e("\u00df", (Object)object21, (long)4192980395692120401L, (long)l), (int)callSite, (long)4184557994664773619L, (long)l);
                                                    }
                                                }
                                                catch (class_151 class_15145) {
                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15145, (long)4196803979427288931L, (long)l);
                                                }
                                                object19 = object;
                                            }
                                            AutoSurround.e("\u00e6", (Object)object19, (Object)AutoSurround.e("\u00df", (Object)object19, (long)4192980395692120401L, (long)l), (int)callSite, (long)4199239672183551303L, (long)l);
                                            iterator2 = iterator;
                                        }
                                        callSite2 = AutoSurround.e("\u00df", (Object)object4, (long)4192980395692120401L, (long)l);
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (nArray != null) break block154;
                                                    if (callSite2 != null) break block155;
                                                }
                                                catch (class_151 class_15146) {
                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15146, (long)4196803979427288931L, (long)l);
                                                }
                                                object3 = object;
                                                if (nArray != null) break block156;
                                            }
                                            catch (class_151 class_15147) {
                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15147, (long)4196803979427288931L, (long)l);
                                            }
                                            if (((Setting)((Object)AutoSurround.e("\u00df", (Object)object3, (long)4190571800574965379L, (long)l))).getValue() != m.MACRO) break block157;
                                        }
                                        catch (class_151 class_15148) {
                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15148, (long)4196803979427288931L, (long)l);
                                        }
                                        ((ToggleableModule)object).toggle();
                                    }
                                    catch (class_151 class_15149) {
                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15149, (long)4196803979427288931L, (long)l);
                                    }
                                }
                                object3 = object;
                            }
                            AutoSurround.e("\u00e6", (Object)object3, (long)4197188426009473336L, (long)l);
                            return;
                        }
                        callSite2 = ((Setting)((Object)AutoSurround.e("\u00df", (Object)object, (long)4191814027777165088L, (long)l))).getValue();
                    }
                    try {
                        bl2 = (Boolean)((Object)callSite2);
                        if (nArray != null) break block158;
                        if (bl2) {
                            return;
                        }
                    }
                    catch (class_151 class_15150) {
                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15150, (long)4196803979427288931L, (long)l);
                    }
                    try {
                        bl = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)object, (long)4195204077564209546L, (long)l))).getValue();
                        if (nArray != null) break block159;
                        bl2 = bl;
                    }
                    catch (class_151 class_15151) {
                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15151, (long)4196803979427288931L, (long)l);
                    }
                }
                try {
                    if (bl2) {
                        Object object22 = object;
                        AutoSurround.e("\u00e6", (Object)object22, (Object)AutoSurround.e("\u00df", (Object)object22, (long)4192980395692120401L, (long)l), (int)callSite, (long)4184557994664773619L, (long)l);
                    }
                }
                catch (class_151 class_15152) {
                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15152, (long)4196803979427288931L, (long)l);
                }
                try {
                    object2 = object;
                    if (nArray != null) break block160;
                    bl = ((Setting)((Object)AutoSurround.e("\u00df", (Object)object2, (long)4193121371971070198L, (long)l))).getValue();
                }
                catch (class_151 class_15153) {
                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15153, (long)4196803979427288931L, (long)l);
                }
            }
            try {
                if (bl != org.rusherhack.client.impl.field511.VANILLA) return;
                object2 = object;
            }
            catch (class_151 class_15154) {
                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15154, (long)4196803979427288931L, (long)l);
            }
        }
        AutoSurround.e("\u00e6", (Object)object2, (Object)AutoSurround.e("\u00df", (Object)object2, (long)4192980395692120401L, (long)l), (int)callSite, (long)4199239672183551303L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean field233() {
        long l = a ^ 0x20F2CB4B44B0L;
        AutoSurround module_5F62B0 = iterator;
        Iterator iterator = module_5F62B0.field511.iterator();
        int[] nArray = AutoTotem.field156();
        block6: while (true) {
            Iterator iterator2 = iterator;
            while (true) {
                boolean bl = iterator2.hasNext();
                do {
                    if (!bl) return true;
                    class_2338 class_23382 = (class_2338)iterator.next();
                    try {
                        boolean bl2 = GlobalsImpl6.string11(class_23382);
                        if (nArray != null) return bl2;
                        if (bl2) continue block6;
                    }
                    catch (class_151 class_1512) {
                        throw AutoSurround.a(class_1512);
                    }
                    bl = GlobalsImpl6.field501(class_23382);
                } while (nArray != null);
                try {
                    try {
                        if (nArray != null) { boolean bl3; }
                        return bl3;
                        if (bl) return false;
                    }
                    catch (class_151 class_1513) {
                        throw AutoSurround.a(class_1513);
                    }
                    iterator2 = iterator;
                }
                catch (class_151 class_1514) {
                    throw AutoSurround.a(class_1514);
                }
            }
            break;
        }
    }

    private void method35(class_2338 class_23382) {
        AutoSurround module_5F62B0;
        CallSite callSite;
        long l;
        block31: {
            CallSite callSite2;
            AutoSurround module_5F62B02;
            block29: {
                CallSite callSite3;
                int[] nArray;
                block30: {
                    AutoSurround module_5F62B03;
                    block26: {
                        block27: {
                            block25: {
                                Object object;
                                CallSite callSite4;
                                block28: {
                                    Object object2;
                                    block24: {
                                        l = a ^ 0x418251C53C38L;
                                        nArray = invoke34.field156();
                                        module_5F62B02 = this;
                                        boolean bl = (3 >> 1) != 0;
                                        object2 = callSite = AutoSurround.e("\u00fb", (Object)AutoSurround.e("\u00dc", (long)7066545941339324626L, (long)l), (boolean)bl, (boolean)bl, (long)7083129397258874937L, (long)l);
                                        try {
                                            try {
                                                try {
                                                    if (nArray != null) break block24;
                                                    if (object2 < 36) break block25;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1512, (long)7078594908998782817L, (long)l);
                                                }
                                                module_5F62B03 = module_5F62B02;
                                                if (nArray == null) {
                                                }
                                                break block26;
                                            }
                                            catch (class_151 class_1513) {
                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1513, (long)7078594908998782817L, (long)l);
                                            }
                                            object2 = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B03, (long)7067946612763593766L, (long)l))).getValue();
                                        }
                                        catch (class_151 class_1514) {
                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1514, (long)7078594908998782817L, (long)l);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                if (object2 == null) break block27;
                                                callSite4 = callSite;
                                                object = InventoryUtils.getSelectedHotbarSlot() + 36;
                                                if (nArray != null) break block28;
                                            }
                                            catch (class_151 class_1515) {
                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1515, (long)7078594908998782817L, (long)l);
                                            }
                                            if (callSite4 == object) break block27;
                                        }
                                        catch (class_151 class_1516) {
                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1516, (long)7078594908998782817L, (long)l);
                                        }
                                        callSite4 = callSite;
                                        object = 45;
                                    }
                                    catch (class_151 class_1517) {
                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1517, (long)7078594908998782817L, (long)l);
                                    }
                                }
                                if (callSite4 == object) break block27;
                            }
                            return;
                        }
                        module_5F62B03 = module_5F62B02;
                    }
                    callSite2 = callSite3 = AutoSurround.e("\u00e6", (Object)module_5F62B03, (Object)class_23382, (long)7074890222551432917L, (long)l);
                    try {
                        if (nArray != null) break block29;
                        if (callSite2 != null) break block30;
                    }
                    catch (class_151 class_1518) {
                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1518, (long)7078594908998782817L, (long)l);
                    }
                    return;
                }
                try {
                    AutoSurround module_5F62B04 = module_5F62B02;
                    module_5F62B04 = module_5F62B02;
                    AutoSurround.e("\u00a2", (Object)module_5F62B04, (class_2338)class_23382, (long)7072113045946890906L, (long)l);
                    AutoSurround.e("\u00a2", (Object)module_5F62B04, (class_3965)((Object)callSite3), (long)7075796164516282707L, (long)l);
                    if (nArray != null) break block31;
                    callSite2 = ((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B0, (long)7078085808494440840L, (long)l))).getValue();
                }
                catch (class_151 class_1519) {
                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1519, (long)7078594908998782817L, (long)l);
                }
            }
            try {
                if (((Boolean)((Object)callSite2)).booleanValue()) {
                    AutoSurround module_5F62B05 = module_5F62B02;
                    AutoSurround.e("\u00e6", (Object)module_5F62B05, (Object)AutoSurround.e("\u00df", (Object)module_5F62B05, (long)7075796164516282707L, (long)l), (int)callSite, (long)7066353665819582449L, (long)l);
                }
            }
            catch (class_151 class_15110) {
                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15110, (long)7078594908998782817L, (long)l);
            }
            module_5F62B0 = module_5F62B02;
        }
        AutoSurround.e("\u00e6", (Object)module_5F62B0, (Object)AutoSurround.e("\u00df", (Object)module_5F62B0, (long)7075796164516282707L, (long)l), (int)callSite, (long)7080925598327844165L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private SortedSet<class_2338> field327() {
        int n;
        int n2;
        TreeSet<class_2338> treeSet;
        AutoSurround module_5F62B0;
        int[] nArray;
        long l;
        block42: {
            block43: {
                TreeSet<class_2338> treeSet2;
                block41: {
                    block40: {
                        l = a ^ 0x303D18DB3FC8L;
                        nArray = invoke34.field156();
                        module_5F62B0 = object;
                        CallSite callSite = AutoSurround.e("\u00fb", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)7048751801198603237L, (long)l), (long)7051546280956731220L, (long)l);
                        try {
                            if (callSite == null) break block40;
                            treeSet2 = new TreeSet<class_2338>(Comparator.comparingDouble(arg_0 -> AutoSurround.lambda$getSurroundPositions$10((class_1657)((Object)callSite), arg_0)));
                            break block41;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1512, (long)7047087985738435729L, (long)l);
                        }
                    }
                    treeSet2 = new TreeSet();
                }
                treeSet = treeSet2;
                try {
                    try {
                        try {
                            try {
                                n2 = (((Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B0, (long)7050049374686696540L, (long)l))).getValue()).booleanValue()) ? 1 : 0;
                                if (nArray != null) break block42;
                                if (n2 == false) break block43;
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1513, (long)7047087985738435729L, (long)l);
                            }
                            n2 = AutoSurround.e("\u00e6", (Object)module_5F62B0, (long)7046051996893861590L, (long)l);
                            if (nArray != null) break block42;
                        }
                        catch (class_151 class_1514) {
                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1514, (long)7047087985738435729L, (long)l);
                        }
                        if (n2 == false) break block43;
                    }
                    catch (class_151 class_1515) {
                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1515, (long)7047087985738435729L, (long)l);
                    }
                    n2 = 4 ^ 5;
                    break block42;
                }
                catch (class_151 class_1516) {
                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1516, (long)7047087985738435729L, (long)l);
                }
            }
            n2 = (false) ? 1 : 0;
        }
        boolean bl = (n2) != 0;
        Object object = AutoSurround.e("\u00df", (Object)Globals.mc, (long)7048751801198603237L, (long)l).accelerationMaxSpeed;
        if (Math.abs((double)(AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)7048751801198603237L, (long)l), (long)7047477507924107950L, (long)l) - Math.floor((double)AutoSurround.e("\u00e6", (Object)AutoSurround.e("\u00df", (Object)Globals.mc, (long)7048751801198603237L, (long)l), (long)7047477507924107950L, (long)l)))) > 0.2) {
            object = ((class_2338)object).method_10084();
        }
        object = AutoSurround.e("\u00fb", (Object)object, (3 & 4) != 0, (long)7054772755918964073L, (long)l);
        int n3 = ((CallSite)object).length;
        Object object2 = n = 3 ^ 3;
        block34: while (true) {
            block46: {
                Object object3;
                block47: {
                    block44: {
                        if (object2 >= n3) {
                            return treeSet;
                        }
                        object3 = object[n];
                        try {
                            block45: {
                                try {
                                    try {
                                        object2 = AutoSurround.e("\u00e6", (Object)module_5F62B0, (Object)object3, (boolean)bl, (long)7046309390483171412L, (long)l);
                                        if (nArray != null) break block44;
                                        if (object2 == 0) break block45;
                                    }
                                    catch (class_151 class_1517) {
                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1517, (long)7047087985738435729L, (long)l);
                                    }
                                    treeSet.add((class_2338)object3);
                                    if (nArray == null) break block46;
                                }
                                catch (class_151 class_1518) {
                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1518, (long)7047087985738435729L, (long)l);
                                }
                            }
                            object2 = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B0, (long)7047903052003728184L, (long)l))).getValue();
                        }
                        catch (class_151 class_1519) {
                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1519, (long)7047087985738435729L, (long)l);
                        }
                    }
                    try {
                        try {
                            try {
                                if (nArray != null) continue;
                                if (object2 == 0) break block46;
                            }
                            catch (class_151 class_15110) {
                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15110, (long)7047087985738435729L, (long)l);
                            }
                            if (!bl) break block47;
                        }
                        catch (class_151 class_15111) {
                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15111, (long)7047087985738435729L, (long)l);
                        }
                        if (nArray == null) break block46;
                    }
                    catch (class_151 class_15112) {
                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15112, (long)7047087985738435729L, (long)l);
                    }
                }
                object3 = AutoSurround.e("\u00fb", (Object)object3, (2 & 5) != 0, (long)7054772755918964073L, (long)l);
                int n4 = ((CallSite)object3).length;
                Object object4 = 5 >> 3;
                block35: while (object4 < n4) {
                    int n5;
                    block51: {
                        Object object5;
                        block49: {
                            block48: {
                                object5 = object3[n5];
                                try {
                                    try {
                                        try {
                                            object2 = AutoSurround.e("\u00e6", (Object)module_5F62B0, (Object)object5, (boolean)((3 >> 2)) != 0, (long)7046309390483171412L, (long)l);
                                            if (nArray != null) continue block34;
                                            if (nArray != null) break block48;
                                        }
                                        catch (class_151 class_15113) {
                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15113, (long)7047087985738435729L, (long)l);
                                        }
                                        if (object2 == 0) break block49;
                                    }
                                    catch (class_151 class_15114) {
                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15114, (long)7047087985738435729L, (long)l);
                                    }
                                    treeSet.add((class_2338)object5);
                                }
                                catch (class_151 class_15115) {
                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15115, (long)7047087985738435729L, (long)l);
                                }
                            }
                            if (nArray == null) break block51;
                        }
                        object5 = AutoSurround.e("\u00fb", (Object)object5, (3 ^ 3) != 0, (long)7054772755918964073L, (long)l);
                        int n6 = ((CallSite)object5).length;
                        int n7 = 3 & 4;
                        while (n7 < n6) {
                            int n8;
                            block50: {
                                Object object6 = object5[n8];
                                try {
                                    try {
                                        try {
                                            object4 = AutoSurround.e("\u00e6", (Object)module_5F62B0, (Object)object6, (2 & 5) != 0, (long)7046309390483171412L, (long)l);
                                            if (nArray != null) continue block35;
                                            if (nArray != null) continue;
                                        }
                                        catch (class_151 class_15116) {
                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15116, (long)7047087985738435729L, (long)l);
                                        }
                                        if (object4 == 0) break block50;
                                    }
                                    catch (class_151 class_15117) {
                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15117, (long)7047087985738435729L, (long)l);
                                    }
                                    treeSet.add((class_2338)object6);
                                }
                                catch (class_151 class_15118) {
                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15118, (long)7047087985738435729L, (long)l);
                                }
                            }
                            n7 = ++n8;
                        }
                    }
                    object4 = ++n5;
                }
            }
            object2 = ++n;
        }
    }

    private static /* synthetic */ double lambda$getSurroundPositions$10(class_1657 object, class_2338 object2) {
        long l = a ^ 0x3FB5AC25D8C2L;
        class_1657 class_16572 = object;
        object = object2;
        object2 = class_16572;
        return ((class_1297)object2).method_5707(class_243.method_24953((class_2382)object));
    }

    public boolean invoke83() {
        boolean bl;
        block8: {
            block9: {
                long l = a ^ 0x7209E890FD3CL;
                int[] nArray = AutoTotem.field156();
                try {
                    try {
                        try {
                            bl = this.isToggled();
                            if (nArray != null) break block8;
                            if (bl) {
                            }
                            break block9;
                        }
                        catch (class_151 class_1512) {
                            throw AutoSurround.a(class_1512);
                        }
                        if (this.field226 != null) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1513) {
                        throw AutoSurround.a(class_1513);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1514) {
                    throw AutoSurround.a(class_1514);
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
    @Override
    public void onDisable() {
        block13: {
            int n;
            block15: {
                int[] nArray;
                block14: {
                    class_746 class_7462;
                    block12: {
                        long l = a ^ 0x25D08F33986EL;
                        nArray = AutoTotem.field156();
                        try {
                            try {
                                class_7462 = Globals.mc.field_1724;
                                if (nArray != null) break block12;
                                if (class_7462 == null) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw AutoSurround.a(class_1512);
                            }
                            class_7462 = this.method48.getValue();
                        }
                        catch (class_151 class_1513) {
                            throw AutoSurround.a(class_1513);
                        }
                    }
                    try {
                        try {
                            n = (((Boolean)((Object)class_7462)).booleanValue()) ? 1 : 0;
                            if (nArray != null) break block14;
                            if (n == 0) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw AutoSurround.a(class_1514);
                        }
                        n = this.invoke78;
                    }
                    catch (class_151 class_1515) {
                        throw AutoSurround.a(class_1515);
                    }
                }
                try {
                    try {
                        if (nArray != null) break block15;
                        if (n == -1) break block13;
                    }
                    catch (class_151 class_1516) {
                        throw AutoSurround.a(class_1516);
                    }
                    n = this.invoke78;
                }
                catch (class_151 class_1517) {
                    throw AutoSurround.a(class_1517);
                }
            }
            InventoryUtils.setHotbarSlot(n);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private boolean method43(class_2338 var1_1, boolean var2_2) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Subscribe(stage=Stage.POST)
    private void string75(Game$3 object) {
        block16: {
            Object object2;
            block15: {
                Object object3;
                Object object4;
                int[] nArray;
                block14: {
                    block17: {
                        block13: {
                            boolean bl;
                            block12: {
                                long l = a ^ 0x341C55B34E10L;
                                nArray = AutoTotem.field156();
                                AutoSurround module_5F62B0 = object4;
                                object4 = object;
                                object = module_5F62B0;
                                try {
                                    try {
                                        try {
                                            bl = (Boolean)((AutoSurround)object).string32.getValue();
                                            if (nArray != null) break block12;
                                            if (!bl) break block13;
                                        }
                                        catch (class_151 class_1512) {
                                            throw AutoSurround.a(class_1512);
                                        }
                                        object3 = object4;
                                        if (nArray != null) break block14;
                                    }
                                    catch (class_151 class_1513) {
                                        throw AutoSurround.a(class_1513);
                                    }
                                    bl = ((Game$3)object3).decrypt3().method_26215();
                                }
                                catch (class_151 class_1514) {
                                    throw AutoSurround.a(class_1514);
                                }
                            }
                            if (bl) break block17;
                        }
                        return;
                    }
                    object3 = object4;
                }
                object4 = ((EventCancellableImpl19)object3).invoke71();
                try {
                    try {
                        object2 = object;
                        if (nArray != null) break block15;
                        if (!((AutoSurround)object2).field511.contains(object4)) break block16;
                    }
                    catch (class_151 class_1515) {
                        throw AutoSurround.a(class_1515);
                    }
                    object2 = object;
                }
                catch (class_151 class_1516) {
                    throw AutoSurround.a(class_1516);
                }
            }
            ((AutoSurround)object2).method35((class_2338)object4);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.POST)
    private void string55(EventPlayerUpdate object) {
        block55: {
            Object object2;
            block58: {
                Object object3;
                long l;
                block56: {
                    int[] nArray;
                    block57: {
                        Object object4;
                        block52: {
                            CallSite callSite;
                            block54: {
                                block44: {
                                    Object object5;
                                    block46: {
                                        block45: {
                                            Object object6;
                                            CallSite callSite2;
                                            block49: {
                                                block50: {
                                                    block48: {
                                                        Object object7;
                                                        CallSite callSite3;
                                                        block51: {
                                                            Object object8;
                                                            block47: {
                                                                l = a ^ 0x6E664C58A911L;
                                                                nArray = invoke34.field156();
                                                                AutoSurround module_5F62B0 = object9;
                                                                Object object9 = object;
                                                                object = module_5F62B0;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    object4 = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)object, (long)-646463182113437173L, (long)l))).getValue();
                                                                                    if (nArray != null) break block44;
                                                                                    if (object4) break block45;
                                                                                }
                                                                                catch (class_151 class_1512) {
                                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1512, (long)-642581581384426936L, (long)l);
                                                                                }
                                                                                object5 = object;
                                                                                if (nArray != null) break block46;
                                                                            }
                                                                            catch (class_151 class_1513) {
                                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1513, (long)-642581581384426936L, (long)l);
                                                                            }
                                                                            if (((Setting)((Object)AutoSurround.e("\u00df", (Object)object5, (long)-640663276702276131L, (long)l))).getValue() != org.rusherhack.client.impl.field511.SEQUENTIAL) break block45;
                                                                        }
                                                                        catch (class_151 class_1514) {
                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1514, (long)-642581581384426936L, (long)l);
                                                                        }
                                                                        object5 = object;
                                                                        if (nArray != null) break block46;
                                                                    }
                                                                    catch (class_151 class_1515) {
                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1515, (long)-642581581384426936L, (long)l);
                                                                    }
                                                                    if (AutoSurround.e("\u00df", (Object)object5, (long)-640803093573987206L, (long)l) == null) break block45;
                                                                }
                                                                catch (class_151 class_1516) {
                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1516, (long)-642581581384426936L, (long)l);
                                                                }
                                                                boolean bl = (4 ^ 5) != 0;
                                                                object8 = callSite2 = AutoSurround.e("\u00fb", (Object)AutoSurround.e("\u00dc", (long)-632678833587235333L, (long)l), (boolean)bl, (boolean)bl, (long)-619953804256713456L, (long)l);
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (nArray != null) break block47;
                                                                            if (object8 < 36) break block48;
                                                                        }
                                                                        catch (class_151 class_1517) {
                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1517, (long)-642581581384426936L, (long)l);
                                                                        }
                                                                        object6 = object;
                                                                        if (nArray != null) break block49;
                                                                    }
                                                                    catch (class_151 class_1518) {
                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1518, (long)-642581581384426936L, (long)l);
                                                                    }
                                                                    object8 = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)object6, (long)-630701743076894449L, (long)l))).getValue();
                                                                }
                                                                catch (class_151 class_1519) {
                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1519, (long)-642581581384426936L, (long)l);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (object8 == null) break block50;
                                                                        callSite3 = callSite2;
                                                                        object7 = InventoryUtils.getSelectedHotbarSlot() + 36;
                                                                        if (nArray != null) break block51;
                                                                    }
                                                                    catch (class_151 class_15110) {
                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15110, (long)-642581581384426936L, (long)l);
                                                                    }
                                                                    if (callSite3 == object7) break block50;
                                                                }
                                                                catch (class_151 class_15111) {
                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15111, (long)-642581581384426936L, (long)l);
                                                                }
                                                                callSite3 = callSite2;
                                                                object7 = 45;
                                                            }
                                                            catch (class_151 class_15112) {
                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15112, (long)-642581581384426936L, (long)l);
                                                            }
                                                        }
                                                        if (callSite3 == object7) break block50;
                                                    }
                                                    return;
                                                }
                                                object6 = object;
                                            }
                                            AutoSurround.e("\u00e6", (Object)object6, (Object)AutoSurround.e("\u00df", (Object)object6, (long)-640803093573987206L, (long)l), (int)callSite2, (long)-617644383485773716L, (long)l);
                                        }
                                        object5 = object;
                                    }
                                    object4 = AutoSurround.e("\u00e6", (Object)object5, (long)-647170273899800802L, (long)l);
                                }
                                try {
                                    block53: {
                                        try {
                                            try {
                                                try {
                                                    if (nArray != null) break block52;
                                                    if (object4) break block53;
                                                }
                                                catch (class_151 class_15113) {
                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15113, (long)-642581581384426936L, (long)l);
                                                }
                                                callSite = AutoSurround.e("\u00df", (Object)object, (long)-645106852097658957L, (long)l);
                                                if (nArray != null) break block54;
                                            }
                                            catch (class_151 class_15114) {
                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15114, (long)-642581581384426936L, (long)l);
                                            }
                                            if (callSite != null) break block55;
                                        }
                                        catch (class_151 class_15115) {
                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15115, (long)-642581581384426936L, (long)l);
                                        }
                                    }
                                    callSite = ((Setting)((Object)AutoSurround.e("\u00df", (Object)object, (long)-640120808943184880L, (long)l))).getValue();
                                }
                                catch (class_151 class_15116) {
                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15116, (long)-642581581384426936L, (long)l);
                                }
                            }
                            try {
                                object3 = (Boolean)((Object)callSite);
                                if (nArray != null) break block56;
                                object4 = (Boolean)object3;
                            }
                            catch (class_151 class_15117) {
                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15117, (long)-642581581384426936L, (long)l);
                            }
                        }
                        try {
                            try {
                                try {
                                    if (!object4) break block57;
                                    object3 = object;
                                    if (nArray != null) break block56;
                                }
                                catch (class_151 class_15118) {
                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15118, (long)-642581581384426936L, (long)l);
                                }
                                if (AutoSurround.e("\u00df", (Object)object3, (long)-643566840254475220L, (long)l) == -1) break block57;
                            }
                            catch (class_151 class_15119) {
                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15119, (long)-642581581384426936L, (long)l);
                            }
                            Object object10 = object;
                            InventoryUtils.setHotbarSlot((int)AutoSurround.e("\u00df", (Object)object10, (long)-643566840254475220L, (long)l));
                            AutoSurround.e("\u00a2", (Object)object10, (int)-1, (long)-643566840254475220L, (long)l);
                        }
                        catch (class_151 class_15120) {
                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15120, (long)-642581581384426936L, (long)l);
                        }
                    }
                    try {
                        object2 = object;
                        if (nArray != null) break block58;
                        object3 = ((Setting)((Object)AutoSurround.e("\u00df", (Object)object2, (long)-644864297605727320L, (long)l))).getValue();
                    }
                    catch (class_151 class_15121) {
                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15121, (long)-642581581384426936L, (long)l);
                    }
                }
                try {
                    if (object3 != m.MACRO) break block55;
                    object2 = object;
                }
                catch (class_151 class_15122) {
                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15122, (long)-642581581384426936L, (long)l);
                }
            }
            ((ToggleableModule)object2).toggle();
        }
    }

    /*
     * Exception decompiling
     */
    private void invoke93() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[TRYBLOCK]], but top level block is 25[SWITCH]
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

    @Override
    public void onEnable() {
        long l = a ^ 0xA7C71109D4FL;
        try {
            AutoSurround module_5F62B0 = this;
            this.field511.clear();
            this.field226 = null;
            module_5F62B0.field467 = null;
            module_5F62B0.invoke78 = -1;
            if (Globals.mc.field_1724 != null) {
                this.field165 = Globals.mc.field_1724.method_73189();
            }
        }
        catch (class_151 class_1512) {
            throw AutoSurround.a(class_1512);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.POST)
    private void string16(EventEntity$Remove object) {
        int n;
        AutoSurround module_5F62B0;
        int[] nArray;
        long l;
        block29: {
            AutoSurround module_5F62B02;
            block28: {
                CallSite callSite;
                block26: {
                    Object object2;
                    block25: {
                        l = a ^ 0x7B412247E420L;
                        nArray = AutoTotem.field156();
                        module_5F62B0 = object3;
                        try {
                            if (!((Boolean)module_5F62B0.string32.getValue()).booleanValue()) {
                                return;
                            }
                        }
                        catch (class_151 class_1512) {
                            throw AutoSurround.a(class_1512);
                        }
                        object2 = object3 = AutoSurround.e("\u00e6", (Object)object, (long)-5020620442562178467L, (long)l);
                        try {
                            try {
                                if (nArray != null) break block25;
                                if (!(object2 instanceof class_1511)) return;
                            }
                            catch (class_151 class_1513) {
                                throw AutoSurround.a(class_1513);
                            }
                            object2 = object3;
                        }
                        catch (class_151 class_1514) {
                            throw AutoSurround.a(class_1514);
                        }
                    }
                    object = (class_1511)object2;
                    try {
                        try {
                            callSite = AutoSurround.e("\u00e6", (Object)object, (long)-5020158773799765224L, (long)l);
                            if (nArray != null) break block26;
                            if (GlobalsImpl12.T((class_2382)((Object)callSite)) > 3.0f) {
                                return;
                            }
                        }
                        catch (class_151 class_1515) {
                            throw AutoSurround.a(class_1515);
                        }
                    }
                    catch (class_151 class_1516) {
                        throw AutoSurround.a(class_1516);
                    }
                    callSite = AutoSurround.e("\u00e6", (Object)object, (long)-5020158773799765224L, (long)l);
                }
                Object object3 = callSite;
                try {
                    try {
                        module_5F62B02 = module_5F62B0;
                        if (nArray != null) break block28;
                        if (!module_5F62B02.field511.contains(object3)) break block29;
                    }
                    catch (class_151 class_1517) {
                        throw AutoSurround.a(class_1517);
                    }
                    module_5F62B02 = module_5F62B0;
                }
                catch (class_151 class_1518) {
                    throw AutoSurround.a(class_1518);
                }
            }
            module_5F62B02.method35((class_2338)object3);
            return;
        }
        object = AutoSurround.e("\u00fb", (Object)object3, (4 ^ 5) != 0, (long)-5039566407193616767L, (long)l);
        int n2 = ((CallSite)object).length;
        int n3 = n = 5 >> 3;
        while (n3 < n2) {
            block30: {
                Object object4 = object[n];
                try {
                    try {
                        try {
                            try {
                                n3 = module_5F62B0.field511.contains(object4) ? 1 : 0;
                                if (nArray != null) continue;
                                if (n3 == 0) break block30;
                            }
                            catch (class_151 class_1519) {
                                throw AutoSurround.a(class_1519);
                            }
                            n3 = GlobalsImpl6.string11((class_2338)object4) ? 1 : 0;
                            if (nArray != null) continue;
                        }
                        catch (class_151 class_15110) {
                            throw AutoSurround.a(class_15110);
                        }
                        if (n3 != 0) break block30;
                    }
                    catch (class_151 class_15111) {
                        throw AutoSurround.a(class_15111);
                    }
                    module_5F62B0.method35((class_2338)object4);
                }
                catch (class_151 class_15112) {
                    throw AutoSurround.a(class_15112);
                }
            }
            n3 = ++n;
        }
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x26C9AF97E5CL;
        return this.field145.getDisplayValue();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void field617(class_3965 class_39652, int n) {
        int n2;
        AutoSurround module_5F62B0;
        long l;
        block62: {
            AutoSurround module_5F62B02;
            boolean bl;
            boolean bl2;
            class_1268 class_12682;
            int[] nArray;
            block63: {
                block60: {
                    block61: {
                        block58: {
                            class_1268 class_12683;
                            block56: {
                                AutoSurround module_5F62B03;
                                block57: {
                                    boolean bl3;
                                    block55: {
                                        class_1268 class_12684;
                                        block53: {
                                            block54: {
                                                block52: {
                                                    AutoSurround module_5F62B04;
                                                    block50: {
                                                        class_1268 class_12685;
                                                        block49: {
                                                            block48: {
                                                                boolean bl4;
                                                                block45: {
                                                                    block46: {
                                                                        block47: {
                                                                            l = a ^ 0x5346CD76377BL;
                                                                            nArray = invoke34.field156();
                                                                            module_5F62B0 = this;
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            bl4 = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B0, (long)7596851333436281953L, (long)l))).getValue();
                                                                                            if (nArray != null) break block45;
                                                                                            if (bl4) break block46;
                                                                                        }
                                                                                        catch (class_151 class_1512) {
                                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1512, (long)7601841237623161890L, (long)l);
                                                                                        }
                                                                                        bl4 = RusherHackAPI.getRotationManager().isLookingAt((class_3965)var1_2);
                                                                                        if (nArray != null) break block47;
                                                                                    }
                                                                                    catch (class_151 class_1513) {
                                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1513, (long)7601841237623161890L, (long)l);
                                                                                    }
                                                                                    if (!bl4) return;
                                                                                }
                                                                                catch (class_151 class_1514) {
                                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1514, (long)7601841237623161890L, (long)l);
                                                                                }
                                                                                AutoSurround module_5F62B05 = module_5F62B0;
                                                                                bl4 = ((Timer)((Object)AutoSurround.e("\u00df", (Object)module_5F62B05, (long)7595778621035895051L, (long)l))).ticksPassed((Integer)((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B05, (long)7600380020021393905L, (long)l))).getValue());
                                                                            }
                                                                            catch (class_151 class_1515) {
                                                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1515, (long)7601841237623161890L, (long)l);
                                                                            }
                                                                        }
                                                                        try {
                                                                            if (nArray != null) break block45;
                                                                            if (!bl4) {
                                                                                return;
                                                                            }
                                                                        }
                                                                        catch (class_151 class_1516) {
                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1516, (long)7601841237623161890L, (long)l);
                                                                        }
                                                                    }
                                                                    bl4 = var2_3;
                                                                }
                                                                try {
                                                                    if (bl4 >= 45) break block48;
                                                                    class_12685 = class_1268.field_5808;
                                                                    break block49;
                                                                }
                                                                catch (class_151 class_1517) {
                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1517, (long)7601841237623161890L, (long)l);
                                                                }
                                                            }
                                                            class_12685 = class_1268.field_5810;
                                                        }
                                                        class_12683 = class_12685;
                                                        try {
                                                            block51: {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            module_5F62B04 = module_5F62B0;
                                                                            if (nArray != null) break block50;
                                                                            if (AutoSurround.e("\u00df", (Object)module_5F62B04, (long)7600856257889028678L, (long)l) == -1) break block51;
                                                                        }
                                                                        catch (class_151 class_1518) {
                                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1518, (long)7601841237623161890L, (long)l);
                                                                        }
                                                                        module_5F62B04 = module_5F62B0;
                                                                        if (nArray != null) break block50;
                                                                    }
                                                                    catch (class_151 class_1519) {
                                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1519, (long)7601841237623161890L, (long)l);
                                                                    }
                                                                    if (!((Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B04, (long)7599242444225554269L, (long)l))).getValue()).booleanValue()) break block52;
                                                                }
                                                                catch (class_151 class_15110) {
                                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15110, (long)7601841237623161890L, (long)l);
                                                                }
                                                            }
                                                            module_5F62B04 = module_5F62B0;
                                                        }
                                                        catch (class_151 class_15111) {
                                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15111, (long)7601841237623161890L, (long)l);
                                                        }
                                                    }
                                                    AutoSurround.e("\u00a2", (Object)module_5F62B04, (int)InventoryUtils.getSelectedHotbarSlot(), (long)7600856257889028678L, (long)l);
                                                }
                                                try {
                                                    try {
                                                        class_12684 = class_12683;
                                                        if (nArray != null) break block53;
                                                        if (class_12684 != class_1268.field_5808) break block54;
                                                    }
                                                    catch (class_151 class_15112) {
                                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15112, (long)7601841237623161890L, (long)l);
                                                    }
                                                    InventoryUtils.setHotbarSlot((int)(var2_3 - 36));
                                                }
                                                catch (class_151 class_15113) {
                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15113, (long)7601841237623161890L, (long)l);
                                                }
                                            }
                                            class_12684 = ((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B0, (long)7600241422137588427L, (long)l))).getValue();
                                        }
                                        try {
                                            try {
                                                try {
                                                    bl3 = (Boolean)((Object)class_12684);
                                                    if (nArray != null) break block55;
                                                    if (!bl3) break block56;
                                                }
                                                catch (class_151 class_15114) {
                                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15114, (long)7601841237623161890L, (long)l);
                                                }
                                                module_5F62B03 = module_5F62B0;
                                                if (nArray != null) break block57;
                                            }
                                            catch (class_151 class_15115) {
                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15115, (long)7601841237623161890L, (long)l);
                                            }
                                            bl3 = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B03, (long)7596851333436281953L, (long)l))).getValue();
                                        }
                                        catch (class_151 class_15116) {
                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15116, (long)7601841237623161890L, (long)l);
                                        }
                                    }
                                    if (!bl3) break block56;
                                    module_5F62B03 = module_5F62B0;
                                }
                                AutoSurround.e("\u00e6", (Object)module_5F62B03, (Object)var1_2, (int)var2_3, (long)7589596700349011122L, (long)l);
                            }
                            try {
                                block59: {
                                    try {
                                        try {
                                            try {
                                                v22 = var1_2;
                                                class_12682 = class_12683;
                                                bl = (3 >> 1) != 0;                                                bl = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B0, (long)7596851333436281953L, (long)l))).getValue();
                                                if (nArray != null) break block58;
                                                if (!bl) break block59;
                                            }
                                            catch (class_151 class_15117) {
                                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15117, (long)7601841237623161890L, (long)l);
                                            }
                                            bl = (Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B0, (long)7597340932976517482L, (long)l))).getValue();
                                            if (nArray != null) break block60;
                                        }
                                        catch (class_151 class_15118) {
                                            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15118, (long)7601841237623161890L, (long)l);
                                        }
                                        if (!bl) break block61;
                                    }
                                    catch (class_151 class_15119) {
                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15119, (long)7601841237623161890L, (long)l);
                                    }
                                }
                                bl = true;
                            }
                            catch (class_151 class_15120) {
                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15120, (long)7601841237623161890L, (long)l);
                            }
                        }
                        module_5F62B02 = module_5F62B0;
                        break block63;
                    }
                    bl = false;
                }
                module_5F62B02 = module_5F62B0;
            }
            try {
                AutoSurround.e("\u00fb", (Object)v22, (Object)((Object)class_12682), (boolean)bl2, (boolean)bl, (int)AutoSurround.e("\u00df", (Object)module_5F62B02, (long)7597888903014888869L, (long)l), (long)7567957159711047861L, (long)l);
                ((Timer)((Object)AutoSurround.e("\u00df", (Object)module_5F62B0, (long)7595778621035895051L, (long)l))).reset();
                n2 = (((Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B0, (long)7599242444225554269L, (long)l))).getValue()).booleanValue()) ? 1 : 0;
                if (nArray != null) break block62;
                if (n2 == 0) return;
            }
            catch (class_151 class_15121) {
                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_15121, (long)7601841237623161890L, (long)l);
            }
            n2 = -1;
        }
        AutoSurround module_5F62B06 = module_5F62B0;
        InventoryUtils.setHotbarSlot((int)AutoSurround.e("\u00df", (Object)module_5F62B06, (long)7600856257889028678L, (long)l));
        AutoSurround.e("\u00a2", (Object)module_5F62B06, (int)n2, (long)7600856257889028678L, (long)l);
    }

    public AutoSurround() {
        super(RusherhackImpl26.field571("CXvBQXp_mXlI"), "Automatically surrounds your feet with obsidian", ModuleCategory.COMBAT);
        long l = a ^ 0x5B510B5AEB9DL;
        long unused0 = 0x5F3BF6FAAC6F313CL ^ l;
        long unused1 = 0x1883D645850180AEL ^ l;
        AutoSurround module_5F62B0 = this;
        long unused2 = 0x45619286A593F5CFL ^ l;
        this.field145 = new EnumSetting<m>(invoke.field571("<enc:7a8d001b>"), m.ACTIVE).onChange(object -> {
            l = a ^ 0x6A160441A257L;            module_5F62B0 = object2;            Object object2 = object;
            object = module_5F62B0;
            try {
                if (Globals.mc.field_1724 != null) {
                    ((AutoSurround)object).field165 = Globals.mc.field_1724.method_73189();
                }
            }
            catch (class_151 class_1512) {
                throw AutoSurround.a(class_1512);
            }
        });
        AutoSurround module_5F62B02 = this;
        long unused3 = 0x7E7700575BF1DACCL ^ l;
        this.field586 = new NumberSetting<Integer>(WindowContentHandlerBase.$("MoveDelay"), (int)10, 3 & 4, (int)20).setVisibility(() -> {
            l = a ^ 0x52AB764859E8L;            try {
                if (this.field145.getValue() == Rusherhack$204.ACTIVE) {
                    return (3 >> 1) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw AutoSurround.a(class_1512);
            }
            return false;
        });
        AutoSurround module_5F62B03 = this;
        long unused4 = 0x2A8677D16AE66E3BL ^ l;
        long unused5 = 0x5190E04A7CFFE2D2L ^ l;
        module_5F62B03.field460 = new BooleanSetting(invoke.field571("<enc:2f9f939>"), WindowContentHandlerBase.$("Centers the player"), 3 >> 2);
        AutoSurround module_5F62B04 = this;
        long unused6 = 0x4037560C73C51EF5L ^ l;
        module_5F62B03.field557 = new BooleanSetting(invoke.field571("<enc:32c3102>"), (3 & 5) != 0);
        AutoSurround module_5F62B05 = this;
        long unused7 = 0x72BBB1396E1A7413L ^ l;
        long unused8 = 0x604950F2DD391AAEL ^ l;
        module_5F62B04.field374 = new BooleanSetting(WindowContentHandlerBase.$("Dynamic"), invoke.field571("<enc:46262fc3>"), 3 >> 1).setVisibility(() -> {
            boolean bl;
            block11: {
                block12: {
                    boolean bl2;
                    block9: {
                        l = a ^ 0x48EB24D12EFCL;                        int[] nArray = AutoTotem.field156();
                        try {
                            block10: {
                                try {
                                    try {
                                        try {
                                            bl2 = (Boolean)this.field460.getValue();
                                            if (nArray != null) break block9;
                                            if (bl2) {
                                            }
                                            break block10;
                                        }
                                        catch (class_151 class_1512) {
                                            throw AutoSurround.a(class_1512);
                                        }
                                        bl = (Boolean)this.field557.getValue();
                                        if (nArray != null) break block11;
                                    }
                                    catch (class_151 class_1513) {
                                        throw AutoSurround.a(class_1513);
                                    }
                                    if (!bl) break block12;
                                }
                                catch (class_151 class_1514) {
                                    throw AutoSurround.a(class_1514);
                                }
                            }
                            bl2 = true;
                        }
                        catch (class_151 class_1515) {
                            throw AutoSurround.a(class_1515);
                        }
                    }
                    return bl2;
                }
                bl = false;
            }
            return bl;
        });
        AutoSurround module_5F62B06 = this;
        AutoSurround module_5F62B07 = this;
        long unused9 = 0x5043214839354A8BL ^ l;
        long unused10 = 0x3262110BFD417B11L ^ l;
        module_5F62B07.string32 = new BooleanSetting(WindowContentHandlerBase.$("Instant"), invoke.field571("<enc:2eeee108>"), 5 >> 3);
        AutoSurround module_5F62B08 = this;
        long unused11 = 0x965AC840E87E42EL ^ l;
        long unused12 = 0x265C3719A190E275L ^ l;
        module_5F62B06.field489 = new BooleanSetting(WindowContentHandlerBase.$("Grim"), invoke.field571("<enc:b359d2d>"), (3 & 4) != 0);
        AutoSurround module_5F62B09 = this;
        long unused13 = 0x126C0EC2873FD52EL ^ l;
        module_5F62B08.field134 = new BooleanSetting(WindowContentHandlerBase.$("Sync"), (3 ^ 3) != 0);
        AutoSurround module_5F62B010 = this;
        long unused14 = 0x3D2AB2FBD82B5AF7L ^ l;
        module_5F62B06.string124 = new NumberSetting<Integer>(invoke.field571("<enc:5d40034e>"), 2 & 5, 2 & 5, (int)20).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    l = a ^ 0x500CEDEE2125L;                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            bl = (Boolean)this.string32.getValue();
                            if (nArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw AutoSurround.a(class_1512);
                        }
                        return (3 & 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw AutoSurround.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        AutoSurround module_5F62B011 = this;
        AutoSurround module_5F62B012 = this;
        long unused15 = 0x79C3FD2A4C91E636L ^ l;
        module_5F62B012.field131 = new BooleanSetting(WindowContentHandlerBase.$("StrictDir"), (4 ^ 5) != 0);
        AutoSurround module_5F62B013 = this;
        long unused16 = 0x458305CD0AAB7B2AL ^ l;
        module_5F62B011.string118 = new BooleanSetting(invoke.field571("<enc:51e0629a>"), 5 >> 3);
        AutoSurround module_5F62B014 = this;
        long unused17 = 0x6D3180DDFD809F7BL ^ l;
        module_5F62B013.field90 = new BooleanSetting(WindowContentHandlerBase.$("Rotate"), (2 ^ 3) != 0);
        AutoSurround module_5F62B015 = this;
        long unused18 = 0x67F8A061A6970CC6L ^ l;
        module_5F62B011.field608 = new NumberSetting<Float>(invoke.field571("<enc:72c50c9f>"), Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    l = a ^ 0x9A1CE7DC3FEL;                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            bl = (Boolean)this.string32.getValue();
                            if (nArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw AutoSurround.a(class_1512);
                        }
                        return (4 ^ 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw AutoSurround.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        AutoSurround module_5F62B016 = this;
        long unused19 = 0x5DDC6D7AD0037A0FL ^ l;
        long unused20 = 0x182109CA9CCB72A5L ^ l;
        this.field30 = new EnumSetting<field511>(WindowContentHandlerBase.$("Timing"), invoke.field571("<enc:cf825e8>"), org.rusherhack.client.impl.field511.VANILLA).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    l = a ^ 0x7DA00CF75B1DL;                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            bl = (Boolean)this.string32.getValue();
                            if (nArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw AutoSurround.a(class_1512);
                        }
                        return (4 ^ 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw AutoSurround.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        AutoSurround module_5F62B017 = this;
        long unused21 = 0x68490D138D589AEL ^ l;
        long unused22 = 0x306B53EEB6BA05F1L ^ l;
        module_5F62B017.field243 = new BooleanSetting(WindowContentHandlerBase.$("Swap"), invoke.field571("<enc:687dc7e6>"), 5 >> 2);
        AutoSurround module_5F62B018 = this;
        long unused23 = 0x757C8FB753471485L ^ l;
        long unused24 = 0x29E369B05555A6F7L ^ l;
        module_5F62B017.field102 = new BooleanSetting(WindowContentHandlerBase.$("Silent"), invoke.field571("<enc:8d44ee6>"), (3 & 5) != 0);
        AutoSurround module_5F62B019 = this;
        long unused25 = 0xBF00B40BC323665L ^ l;
        long unused26 = 0x5A80A978808535B2L ^ l;
        module_5F62B018.method48 = new BooleanSetting(WindowContentHandlerBase.$("Return"), invoke.field571("<enc:8b62702>"), 3 >> 1).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    l = a ^ 0x3D2DF50790D3L;                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            bl = (Boolean)this.field102.getValue();
                            if (nArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw AutoSurround.a(class_1512);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw AutoSurround.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        AutoSurround module_5F62B020 = this;
        long unused27 = 0x683EE4EB1EF3DC9DL ^ l;
        this.field464 = new EnumSetting<field312>(WindowContentHandlerBase.$("AntiCity"), field312.OFF).setVisibility(() -> {
            l = a ^ 0x6F9C49A29D8L;            try {
                if (this.field145.getValue() != Rusherhack$204.MACRO) {
                    return (4 ^ 5) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw AutoSurround.a(class_1512);
            }
            return false;
        });
        AutoSurround module_5F62B021 = this;
        long unused28 = 0x60610332DA1BDA46L ^ l;
        this.field316 = new BooleanSetting(invoke.field571("<enc:10e57077>"), (2 & 5) != 0).setVisibility(() -> {
            block9: {
                Object t;
                block8: {
                    l = a ^ 0x27DFAAC2955DL;                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            t = this.field145.getValue();
                            if (nArray != null) break block8;
                            if (t != Rusherhack$204.MACRO) {
                            }
                            break block9;
                        }
                        catch (class_151 class_1512) {
                            throw AutoSurround.a(class_1512);
                        }
                        t = this.field464.getValue();
                    }
                    catch (class_151 class_1513) {
                        throw AutoSurround.a(class_1513);
                    }
                }
                try {
                    if (t != Rusherhack$282.OFF) {
                        return (5 >> 2) != 0;
                    }
                }
                catch (class_151 class_1514) {
                    throw AutoSurround.a(class_1514);
                }
            }
            return false;
        });
        AutoSurround module_5F62B022 = this;
        AutoSurround module_5F62B023 = this;
        AutoSurround module_5F62B024 = this;
        AutoSurround module_5F62B025 = this;
        long unused29 = 0x134A45A5863B4E27L ^ l;
        module_5F62B025.field214 = new BooleanSetting(WindowContentHandlerBase.$("DisableOnDeath"), (3 & 5) != 0);
        AutoSurround module_5F62B026 = this;
        long unused30 = 0x708FE8E287A434CAL ^ l;
        module_5F62B024.field449 = new BooleanSetting(invoke.field571("<enc:33a4cdba>"), (4 ^ 5) != 0);
        AutoSurround module_5F62B027 = this;
        long unused31 = 0xB2510E579D1ACBBL ^ l;
        module_5F62B026.decrypt = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, (int)((Color)((Object)50)))).setThemeSync((4 ^ 5) != 0);
        AutoSurround module_5F62B028 = this;
        long unused32 = 0x1D00143A9B4170B7L ^ l;
        long unused33 = 0x619A28E39BC38F60L ^ l;
        module_5F62B024.field413 = new NumberSetting<Float>(invoke.field571("<enc:571f6b61>"), WindowContentHandlerBase.$("Width of outline"), Float.valueOf(2.0f), Float.valueOf(0.1f), Float.valueOf(3.0f));
        AutoSurround module_5F62B029 = this;
        long unused34 = 0x6B6E3B2E6F30A8A2L ^ l;
        long unused35 = 0x7BB2EE1812B2470L ^ l;
        module_5F62B024.field256 = new BooleanSetting(invoke.field571("<enc:53ef0db3>"), WindowContentHandlerBase.$("Hide hidden sides"), 3 >> 2);
        AutoSurround module_5F62B030 = this;
        module_5F62B024.string123 = new Timer();
        AutoSurround module_5F62B031 = this;
        module_5F62B024.field160 = new Timer();
        AutoSurround module_5F62B032 = this;
        IOUtils.writeToFile(module_5F62B023, new TreeSet());
        AutoSurround.e("\u00a2", (Object)module_5F62B022, (int)-1, (long)-5359949409135421792L, (long)l);
        module_5F62B023.begin((class_243)class_243.field_1353);
        AutoSurround.e("\u00c4", (AutoSurround)module_5F62B022, (long)-5338046215519581713L, (long)l);
        long unused36 = 0x555DB7F069E01F68L ^ l;
        AutoSurround module_5F62B033 = this;
        AutoSurround.e("\u00e6", (Object)field479.field381, (long)-5367349786324531589L, (long)l).registerField(module_5F62B033, invoke.field571("<enc:57d5dd0>"), module_5F62B033::invoke83);
        AutoSurround module_5F62B034 = this;
        ((BooleanSetting)((Object)AutoSurround.e("\u00df", (Object)this, (long)-5367263942413680631L, (long)l))).setHidden((3 & 5) != 0);
        ((BooleanSetting)((Object)AutoSurround.e("\u00df", (Object)module_5F62B034, (long)-5360896471114510483L, (long)l))).setHidden((3 & 5) != 0);
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[3 ^ 3] = AutoSurround.e("\u00df", (Object)this, (long)-5365292254732515401L, (long)l);
        AutoSurround.e("\u00df", (Object)module_5F62B034, (long)-5367263942413680631L, (long)l).addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 & 4] = AutoSurround.e("\u00df", (Object)this, (long)-5337732476501189966L, (long)l);
        settingArray2[2 ^ 3] = AutoSurround.e("\u00df", (Object)this, (long)-5365716503864443508L, (long)l);
        AutoSurround.e("\u00df", (Object)this, (long)-5365062458912225145L, (long)l).addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 >> 2] = AutoSurround.e("\u00df", (Object)this, (long)-5367575022809836220L, (long)l);
        settingArray3[2 ^ 3] = AutoSurround.e("\u00df", (Object)this, (long)-5361573754792597679L, (long)l);
        AutoSurround.e("\u00df", (Object)this, (long)-5359438201237494227L, (long)l).addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[2];
        settingArray4[2 & 5] = AutoSurround.e("\u00df", (Object)this, (long)-5362689112039064645L, (long)l);
        settingArray4[4 ^ 5] = AutoSurround.e("\u00df", (Object)this, (long)-5363258620499110244L, (long)l);
        AutoSurround.e("\u00df", (Object)this, (long)-5353802300187157629L, (long)l).addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[3];
        settingArray5[3 ^ 3] = AutoSurround.e("\u00df", (Object)this, (long)-5340744687191161879L, (long)l);
        settingArray5[3 >> 1] = AutoSurround.e("\u00df", (Object)this, (long)-5341142323465594940L, (long)l);
        settingArray5[2] = AutoSurround.e("\u00df", (Object)this, (long)-5338215291123620954L, (long)l);
        AutoSurround.e("\u00df", (Object)this, (long)-5337619030108519874L, (long)l).addSubSettings(settingArray5);
        Setting[] settingArray6 = new Setting[14];
        settingArray6[3 & 4] = AutoSurround.e("\u00df", (Object)this, (long)-5368063836532066012L, (long)l);
        settingArray6[4 ^ 5] = AutoSurround.e("\u00df", (Object)this, (long)-5363951476456535813L, (long)l);
        settingArray6[2] = AutoSurround.e("\u00df", (Object)this, (long)-5367263942413680631L, (long)l);
        settingArray6[3] = AutoSurround.e("\u00df", (Object)this, (long)-5360896471114510483L, (long)l);
        settingArray6[4] = AutoSurround.e("\u00df", (Object)this, (long)-5365062458912225145L, (long)l);
        settingArray6[5] = AutoSurround.e("\u00df", (Object)this, (long)-5359299723541535465L, (long)l);
        settingArray6[6] = AutoSurround.e("\u00df", (Object)this, (long)-5367869435989714314L, (long)l);
        settingArray6[7] = AutoSurround.e("\u00df", (Object)this, (long)-5362316202008608262L, (long)l);
        settingArray6[8] = AutoSurround.e("\u00df", (Object)this, (long)-5359438201237494227L, (long)l);
        settingArray6[9] = AutoSurround.e("\u00df", (Object)this, (long)-5353802300187157629L, (long)l);
        settingArray6[10] = AutoSurround.e("\u00df", (Object)this, (long)-5364776810791411262L, (long)l);
        settingArray6[11] = AutoSurround.e("\u00df", (Object)this, (long)-5338558214146912717L, (long)l);
        settingArray6[12] = AutoSurround.e("\u00df", (Object)this, (long)-5364986404387981262L, (long)l);
        settingArray6[13] = AutoSurround.e("\u00df", (Object)this, (long)-5337619030108519874L, (long)l);
        this.registerSettings(settingArray6);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string87(EventRender3D object) {
        IRenderer3D iRenderer3D;
        long l = a ^ 0x5D06D7793240L;
        int[] nArray = invoke34.field156();
        AutoSurround module_5F62B0 = iterator;
        Iterator iterator = object;
        object = module_5F62B0;
        try {
            if (!((Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)object, (long)7796278041338420195L, (long)l))).getValue()).booleanValue()) {
                return;
            }
        }
        catch (class_151 class_1512) {
            throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1512, (long)7801400124264857881L, (long)l);
        }
        IRenderer3D iRenderer3D2 = iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
        iRenderer3D2.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
        iRenderer3D2.setLineWidth(((Float)((Setting)((Object)AutoSurround.e("\u00df", (Object)object, (long)7799518829027298841L, (long)l))).getValue()).floatValue());
        iRenderer3D.setDepthTest((Boolean)((Setting)((Object)AutoSurround.e("\u00df", (Object)object, (long)7797946668781369979L, (long)l))).getValue());
        Iterator iterator2 = iterator = AutoSurround.e("\u00df", (Object)object, (long)7796068360066163238L, (long)l).iterator();
        while (true) {
            class_2338 class_23382;
            block18: {
                Object object2;
                block16: {
                    if (!iterator2.hasNext()) {
                        iRenderer3D.end();
                        return;
                    }
                    class_23382 = (class_2338)iterator.next();
                    try {
                        block17: {
                            try {
                                try {
                                    try {
                                        object2 = AutoSurround.e("\u00fb", (Object)class_23382, (long)7795932706899489036L, (long)l);
                                        if (nArray != null) break block16;
                                        if (object2 == null) break block17;
                                    }
                                    catch (class_151 class_1513) {
                                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1513, (long)7801400124264857881L, (long)l);
                                    }
                                    object2 = AutoSurround.e("\u00fb", (Object)class_23382, (long)7812600185087515700L, (long)l);
                                    if (nArray != null) break block16;
                                }
                                catch (class_151 class_1514) {
                                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1514, (long)7801400124264857881L, (long)l);
                                }
                                if (object2 == null) break block18;
                            }
                            catch (class_151 class_1515) {
                                throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1515, (long)7801400124264857881L, (long)l);
                            }
                        }
                        object2 = class_23382.equals(AutoSurround.e("\u00df", (Object)object, (long)7808447756102399202L, (long)l));
                    }
                    catch (class_151 class_1516) {
                        throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1516, (long)7801400124264857881L, (long)l);
                    }
                }
                try {
                    if (object2 != null) {
                        iterator2 = iterator;
                        continue;
                    }
                }
                catch (class_151 class_1517) {
                    throw (Throwable)AutoSurround.e("\u00fb", (Object)class_1517, (long)7801400124264857881L, (long)l);
                }
            }
            class_2338 class_23383 = class_23382;
            iRenderer3D.drawBox(class_23383, class_23383.equals(AutoSurround.e("\u00df", (Object)object, (long)7808447756102399202L, (long)l)), 5 >> 2, (int)((class_2338)((ColorSetting)((Object)AutoSurround.e("\u00df", (Object)object, (long)7799349822477654580L, (long)l))).getValueRGB()));
            iterator2 = iterator;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private void field395(class_3965 var1_1, int var2_2) {

    }
    private boolean field582() {
        boolean bl;
        block11: {
            block12: {
                boolean bl2;
                block9: {
                    long l = a ^ 0x4859A1501558L;
                    int[] nArray = AutoTotem.field156();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl2 = (Boolean)this.field557.getValue();
                                        if (nArray != null) break block9;
                                        if (bl2) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw AutoSurround.a(class_1512);
                                    }
                                    bl = PlayerUtils.isStuck();
                                    if (nArray != null) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw AutoSurround.a(class_1513);
                                }
                                if (bl) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw AutoSurround.a(class_1514);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1515) {
                        throw AutoSurround.a(class_1515);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    private static /* synthetic */ boolean lambda$doAntiCity$9(class_1297 class_12972) {
        return class_12972 instanceof class_1511;
    }

    private class_3965 field459(class_2338 object) {
        long l = a ^ 0x3038648E2589L;
        AutoSurround module_5F62B0 = object2;
        Object object2 = object;
        object = module_5F62B0;
        return AutoSurround.e("\u00fb", (Object)object2, (boolean)((Boolean)((AutoSurround)object).field131.getValue()), (boolean)((Boolean)((AutoSurround)object).string118.getValue()), (double)PlayerUtils.getBlockReach(), (long)8908557458031020088L, (long)l);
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x414B;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AutoSurround", exception);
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
            AutoSurround.c[n2] = AutoSurround.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoSurround.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoSurround" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4EC5;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AutoSurround", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoSurround.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoSurround.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoSurround" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 8;
            case 1 -> 51;
            case 2 -> 0;
            case 3 -> 29;
            case 4 -> 22;
            case 5 -> 34;
            case 6 -> 25;
            case 7 -> 61;
            case 8 -> 23;
            case 9 -> 37;
            case 10 -> 14;
            case 11 -> 45;
            case 12 -> 60;
            case 13 -> 13;
            case 14 -> 58;
            case 15 -> 62;
            case 16 -> 6;
            case 17 -> 55;
            case 18 -> 24;
            case 19 -> 42;
            case 20 -> 39;
            case 21 -> 18;
            case 22 -> 12;
            case 23 -> 17;
            case 24 -> 3;
            case 25 -> 49;
            case 26 -> 47;
            case 27 -> 59;
            case 28 -> 4;
            case 29 -> 27;
            case 30 -> 11;
            case 31 -> 2;
            case 32 -> 57;
            case 33 -> 43;
            case 34 -> 53;
            case 35 -> 46;
            case 36 -> 16;
            case 37 -> 48;
            case 38 -> 33;
            case 39 -> 38;
            case 40 -> 7;
            case 41 -> 50;
            case 42 -> 40;
            case 43 -> 5;
            case 44 -> 31;
            case 45 -> 30;
            case 46 -> 36;
            case 47 -> 63;
            case 48 -> 10;
            case 49 -> 54;
            case 50 -> 20;
            case 51 -> 15;
            case 52 -> 52;
            case 53 -> 19;
            case 54 -> 44;
            case 55 -> 9;
            case 56 -> 35;
            case 57 -> 32;
            case 58 -> 21;
            case 59 -> 41;
            case 60 -> 56;
            case 61 -> 26;
            case 62 -> 28;
            default -> 1;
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
        AutoSurround.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "jBe\u0013HFjBrODIp\trQD\\wx&\t\u0013";
        objectArray[1] = "\b|\u0006\ra&\b|\u0011Qm)\u00127\u0011Om<\u0015F@\u0017?";
        objectArray[2] = "?$wBg2#>u\u001e}&3=>\u000fy.58dB|* :>\u025e";
        objectArray[3] = ">V8#\u001ex\"L:\u007f\u0004l2Oqn\u0003\u007f4\n,h\u0018y8J8#.b>H:l\u0002^4P+d\u0002j";
        objectArray[4] = "\u0011-={\\W\r7?'FC\u001d4t6BK\u001b1.{OR\u0017q/!GN\rq\u0013;XG\u0010+5'Ww\n66&";
        objectArray[5] = "\u001dZ($\u000fS\u001dZ?x\u0003\\\u0007\u0011?f\u0003I\u0000`m=[\b";
        objectArray[6] = Boolean.TYPE;
        AutoSurround.k[6] = "java/lang/Boolean";
        objectArray[7] = Integer.TYPE;
        AutoSurround.k[7] = "java/lang/Integer";
        objectArray[8] = "J\fO/QyV\u0016MsKmF\u0015\u0006bL~@P[dWxL\u0010O/piQ\nAoD";
        objectArray[9] = "\u001fr\u0000cq\"\u0014}\u0011,\u0010,\u001fv\u0015v";
        objectArray[10] = "q\u0016P\u0005\u001a?o\u001eJJg%i\u0003C\u0000g/o";
        objectArray[11] = Void.TYPE;
        AutoSurround.k[11] = "java/lang/Void";
        objectArray[12] = "\u0018E\u0016w^\u0000\u0018E\u0001+R\u000f\u0002\u000e\u00015R\u001a\u0005\u007fQh\u0003";
        objectArray[13] = "\u0016*qSJO\u0016*f\u000fF@\faf\u0011FU\u000b\u00103N\u001f";
        objectArray[14] = "\"n\u0001\u0013b\u000f>t\u0003Ox\u001b.wH^|\u0013(r\u0012\u0013R";
        objectArray[15] = Float.TYPE;
        AutoSurround.k[15] = "java/lang/Float";
        objectArray[16] = "Uv?>pfUv(b|iO=(|||HL|\"-=";
        objectArray[17] = "aSm\u0006,ij\\|I@jd^~\u0006l";
        objectArray[18] = Double.TYPE;
        AutoSurround.k[18] = "java/lang/Double";
        objectArray[19] = "9{\r^j+%a\u000f\u0002p?5bD\u0013t73g\u001e^q3&eD\u01dd";
        objectArray[20] = "\u0005?";
        objectArray[21] = ",\u0012R0^\u00010\bPlD\u0015 \u000b\u001b}C\u0006&N@jE\u00180NawA\u00111";
        objectArray[22] = "WP\b[\u0000\u001aWP\u001f\u0007\f\u0015M\u001b\u001f\u0019\f\u0000JjOL[F";
        objectArray[23] = "I3qC\u0004WI3f\u001f\bXSxf\u0001\bMT\t7^Z\u0006";
        objectArray[24] = "?\u0006V\"4$#\u001cT~.03\u001f\u001fo*85\u001aE\"'!9ZDeh&9\u001aUc1\u007f\u0007\u001d_h)&\u0013\u001b_x#?$<Pb\"=5\u0006sm54";
        objectArray[25] = "m`\u000fs[\u0010fo\u001e<&\buh\u0017u";
        objectArray[26] = "X\u0010z*UzD\nxvOnT\t3gH}RLnaS{^\fz*baB\u000fNaS{^\fz";
        objectArray[27] = "\u000fA#L\u0013W\u000fA4\u0010\u001fX\u0015\n4\u000e\u001fM\u0012{fZN\f";
        objectArray[28] = "\u0010e=D]y\f\u007f?\u0018Gm\u001c|t\t@~\u001a94\u0005[e\u0019~9\u000b[e\u0010yt$@x\u0016q3\tNx\u0016x4>V|\u001a";
        objectArray[29] = "\u0000]a(.\f\u001cGct4\u0018\fD(e0\u0010\nAr(=\t\u0006\u0001`c=\r\u001a]c(1\u0016\u000bZjcr4\u0000Ksj9";
        objectArray[30] = ":{$r?U&a&.%A6bm?!I0g7r,P<'%9,T {&r O1|/9ct:n$0(A7e&\u0011\"D e&";
        objectArray[31] = "F[d1\u0014bZAfm\u000evJB-|\n~LGw1\u03d5";
        objectArray[32] = "\u0000[q/LS\u001cAssVG\fB8bRO\nGb/WK\u001fE8\u04a4";
        objectArray[33] = "k\u0003r\u00028.w\u0019p^\":g\u001a;O&2a\u001fa\u0002#6t\u001d;A";
        objectArray[34] = "QWRc\u001f\nMMP?\u0005\u001e]N\u001b.\u0001\u0016[KAc\f\u000fW\u000b@9\u0004\u0013M\u000bZ/\u0007\u001a]QFc=\u0013_\\P?$\u0011NPA";
        objectArray[35] = "i;=aLdi;*=@ksp*#@~t\u0001{|\u0014=";
        objectArray[36] = "44\u0000/N|\u0002\u0011\u0000/Y \u000e\u001e\u001adY>\u000e\u000b\u001d\u0015\baZHU";
        objectArray[37] = "0-/Y\u001f\u0013,7-\u0005\u0005\u0007<4f\u0014\u0001\u000f:1<Y\f\u00166q)\u0014\u000e\u0003,,'\u0005\u001eH(0:\u001b\tH\u0016\u0012!\u000f\u0004\b\u001c3!\u0012\u0003\u0012\u0013:>\u0012\u0001";
        objectArray[38] = "$lY1\u0019\u0012/cH~z\u001f:e";
        objectArray[39] = "+3`\u0011(\u000b7)bM2\u001f'*)\\5\f!orK3\u00127oJ^.\u0016\u00115nS)";
        objectArray[40] = "~:_Tuz`2E\u001b\u0012{q)HA4}";
        objectArray[41] = "I'>\u000f=JB(/@ZHW#/\u000ba";
        objectArray[42] = "{?\fx}.g%\u000e$g:w&E5c2q#\u001fxf6d!E\u0097";
        objectArray[43] = "So};\u0016\u000fSojg\u001a\u0000I$jy\u001a\u0015NU8 J";
        objectArray[44] = "1ekhU]-\u007fi4OI=|\"%KA;yxhFX79y2ND-9\\*FQ;eY2ND-";
        objectArray[45] = "\u000f\u00013\n\n3\u0013\u001b1V\u0010'\u0003\u0018zG\u0014/\u0005\u001d \n\u00196\t]\u0013H\u0017$\u0001\u001f'";
        objectArray[46] = "\\O@\u000f`;@UBSz/PV\tB}<V\u0013TDf:ZS@\u000f\\;^_BSA+GINOu";
        objectArray[47] = "iD@=;^iDWa7Qs\u000fW\u007f7Dt~\u0005!o\u0000";
        objectArray[48] = "\u0015g:S3w\u0015g-\u000f?x\u000f,-\u0011?m\b]\u007fKk)";
        objectArray[49] = "q\u00127\u000fj\u001fo\u001a-@\u0007\u0005v\u0003 \u001c%\u001et\u0001";
        objectArray[50] = ";j1\u0010\u001a\u0001%b+_R\u0001?h3\u0018[\u001a\u007f_(5[\u00013g\"7A\u001a2\u007f.\u001eZ";
        objectArray[51] = "kU)Z?UwO+\u0006%AgL`\u0017!IaI:Z\u0573";
        objectArray[52] = "i;2\n\n@_\u001e2\n\u001d\u001cS\u0011(A\u001d\u0002S\u0004/0L]\u0001Og";
        objectArray[53] = "r\u001cUt|nn\u0006W(fz~\u0005\u001c9brx\u0000Ft\u00c4";
        objectArray[54] = "j<f\u0001Hyv&d]Rmf%/LVe` u\u0001Sau\"/JLik:r\u0001]mh+/\u055b";
        objectArray[55] = ",p\b6(V,p\u001fj$Y6;\u001ft$L1JN.}\u000f";
        objectArray[56] = "DI`$]wXSbxGcHP)iCkNUs$Fo[W)oYgEOt$HcF^)\u00e6";
        objectArray[57] = "{|>#\u007f+{|)\u007fs$a7)as1fFx>*p";
        objectArray[58] = "R~d\\\u0005iNdf\u0000\u001f}^g-\u0011\u001buXbw\\\u0016lT\"p\u000b\u0004hXa-;%sImw\u001b\u0018rpmm\u0013\u0010yO";
        objectArray[59] = "T\u001a =\u001b\u0018H\u0000\"a\u0001\fX\u0003ip\u0005\u0004^\u00063=\b\u001dRF4j\u001a\u0019^\u0005iZ:\bI\u001e\"a:\u0019Z\u001c\"";
        objectArray[60] = "A9\u001b~\u0013^A9\f\"\u001fQ[r\f<\u001fD\\\u0003YcH";
        objectArray[61] = "\"\u0002HC\"\u0001>\u0018J\u001f8\u0015.\u001b\u0001\u000e<\u001d(\u001e[C1\u0004$^}\u0018#\u001c(\u0002g\f3\u001f\f f";
        objectArray[62] = "\u001f-S-?:\u001f-Dq35\u0005fDo3 \u0002\u0017\u00110f";
        objectArray[63] = ")!7s:b)! /6m3j 16x4\u001bqhn=";
        objectArray[64] = "\"i\u0011[V\u0010\"i\u0006\u0007Z\u001f8\"\u0006\u0019Z\n?STG\rA";
        objectArray[65] = "W(n*\t2K2lv\u0013&[1'g\u0017.]4}*\u001a7Qthg\u0018\"K)fv\bi[6`a\u00153\u0016\u0013Dm\u0003.V\u0017|h\u000f.h6h}\u001e5\u007f;da6(\\?";
        objectArray[66] = "j\f\u0004VEIv\u0016\u0006\n_]f\u0015M\u001b[U`\u0010\u0017VVLlP\u0016\f^PvP1\u0017C]q\u0017\f\u0016bHl\u0012\u0010";
        objectArray[67] = "%*";
        objectArray[68] = "C\u0017\u0001\u0003?\u0016H\u0018\u0010LW\u0016F\u0017\u0003";
        objectArray[69] = ",bX\"A00xZ~[$ {\u0011o_,&~K\"Z(3|\u0011\u029a";
        objectArray[70] = "z\u0007\u001bkT\u0002z\u0007\f7X\r`L\f)X\u0018g=]s\f";
        objectArray[71] = "\f?\u000e\u0001^6\f?\u0019]R9\u0016t\u0019CR,\u0011\u0005H\u001a\n";
        objectArray[72] = "Ox\u0011hErOx\u00064I}U3\u0006*IhRBWu\u0010";
        objectArray[73] = "\u0013L\u0012]tS\rD\b\u0012\u0016O\nY";
        objectArray[74] = ":R{Afu:Rl\u001djz \u0019l\u0003jo'h=[<";
        objectArray[75] = "\u0003\r$\u0000Re\u001f\u0017&\\Hq\u000f\u0014mMLy\t\u00117\u0000A`\u0005Q\"MCu\u001f\f,\\S>\t\u00117GTiB6\u000eGXy\u0002:-ZId\u0015";
        objectArray[76] = "S \u001c\u0000\u001bWS \u000b\\\u0017XIk\u000bB\u0017MN\u001a\\\u001eB\u0006";
        objectArray[77] = "\u0017{8(Y%\u0017{/tU*\r0/jU?\nA}3\u0005}";
        objectArray[78] = "c h'\u0015{c \u007f{\u0019tyk\u007fe\u0019a~\u001a-;A&";
        objectArray[79] = "O\u000fW\u000582O\u000f@Y4=UD@G4(R5\u0015\u0013mk";
        objectArray[80] = "MMO33JMMXo?EW\u0006Xq?PPw\n/g\u0010";
        objectArray[81] = "C\u0013C$ny_\tAxtmO\n\nipeI\u000fP$}|EOQ~u`_Om~yay\u0015Mfo";
        objectArray[82] = ",tU\u0001 \u001b,tB],\u00146?BC,\u00011N\u0010\u0018tK";
        objectArray[83] = "\u001e\u000b\u0011\u0013\u0000L\u0002\u0011\u0013O\u001aX\u0012\u0012X^\u001eP\u0014\u0017\u0002\u0013\u0013I\u0018W\u0003I\u001bU\u0002W!R\u0000U\u0015,\u0002T\u001eJ";
        objectArray[84] = "9\u001a5x\u001dp'\u0012/7Up=\u00187p\\k}+1|Wl0\u001a7|";
        objectArray[85] = "o$;4\u000b1q,!{d6w$4&";
        objectArray[86] = "\u001fXFR\r[jxM]\u001c\u0014\u000bvFV\u0018N\u007f";
        objectArray[87] = "}xX\u001781abZK\"%qa\u0011Z&-wdK\u0017\u040c";
        objectArray[88] = "\u0016yo\u000e\u0012*\ncmR\b>\u001a`&C\f6\u001ce|\u000e\u0001/\u0010%mV\u00051\rx&W\u000f-\u0015o&e\u0016:\u0017\u007fMN\u00146\rr";
        objectArray[89] = " \u001d }Z\\<\u0007\"!@H,\u0004i0D@*\u00013}IY&A56FM*\u001di\u001azL!\u000b\"!M[|+";
        objectArray[90] = "\u0011[\u0013M'E\rA\u0011\u0011=Q\u001dBZ\u00009Y\u001bG\u0000M4@\u0017\u0007\u0007\u0006!D\u0017G\u0013M\u0016_\u0012F\u000600D\n@\u001a\u0004";
        objectArray[91] = "`\u0005\u0001?b\u000f|\u001f\u0003cx\u001bl\u001cHr|\u0013j\u0019\u0012?q\nfY\u0003gu\u0014{\u0004Hcu\u0014k\u0012\u0014?U\fj\u0019\u0012Cu\u0014k\u0012\u0014\"T";
        objectArray[92] = "\u0007=U=$-\u0007=Ba(\"\u001dvB\u007f(7\u001a\u0007\u0015&qs";
        objectArray[93] = "\u0016\u0010\u000f.~E\u000b\u0005W\f?H\u0013\u0003";
        objectArray[94] = "*d1\u00064{\u0003]-\u001c6'\u0019I=\u001f}6\u001eZ;Z 0\u0005\\7\u001a4{\"M*\u0000:;\u0016\u0013";
        objectArray[95] = "CQA#\u0006-_KC\u007f\u001c9OH\bn\u00181IMR#\u0015(E\r@h\u0015,YQC#\u00197HVJhZ\u0015CGSa\u0011\u001bMWCj\u001b*U";
        objectArray[96] = "d. Tg/z&:\u001b//`,\"\\&4 \r9Z%?o!\u0005@9*b&3G";
        objectArray[97] = "\u0003d#%\u0017\u0006\u001f~!y\r\u0012\u000f}jh\t\u001a\tx0%\u043a";
        objectArray[98] = "\u0014H$U\u001b\u0005\bR&\t\u0001\u0011\u0018Qm\u0018\u0005\u0019\u001eT7U\u0000\u001d\u000bVm\u01d3";
        objectArray[99] = "%B]+\u0006E;JGdNE!@_#G^a`D$[E\"FY";
        objectArray[100] = "3O\t#kC\u001av\u00159i\u001f\u0000b\u0005:\"\u000e\u0007q\u0003\u007f\u007f\b\u001cw\u000f?kC;f\u0012%e\u0003\u000f8";
        objectArray[101] = "\u0017XBI`]\u000bB@\u0015zI\u001bA\u000b\u0004~A\u001dDQIsX\u0011\u0004V\u001ea\\\u001dG\u000b.TA\u001dFA5wO\u0011YQ\u0015k\f9IF\u0002a[\u0017X";
        objectArray[102] = ".)\u0012Nf\u000f23\u0010\u0012|\u001b\"0[\u0003{\b$u\u0000\u0014}\u00162u6\u000fx\u00153\u000e\u0001\tx\t";
        objectArray[103] = "\u001d3-.K7\fh|;/\u0017t;!qIuD}}6_3tko$C.\u0017},:CK";
        objectArray[104] = "%?o$gZ!<in\\\u020b\u001f<73:Ks96;m";
        objectArray[105] = "3UU#pIuT\u0003zl*Ao \rFv\n\u0011\u0018wkUiW\u0019!2I";
        objectArray[106] = "xH7\rvFk@h\u0006\u000b\u0013nB!\u001fq\u0019oH\u0015\u0011v\u0012mJY\u0007r\u0014oM$\u0014wGu'(\u0019e\u0003t\u0019;\u0011:\b\t";
        objectArray[107] = "s\u0019xR \u00188Oj\u000ePEnZe\u000e<w8\u001f9Vo >\u001abP Y8Tf\u000fP";
        objectArray[108] = "\u0010Fo\u0016QOK\u001afFNr\u0352|qJ\u000b\u0011DLy\u0004\u0005I)";
        objectArray[109] = "\u0011\u000b\u0007\u007f,A\u0003\u000b\n1FJ\u0016\u001b\u0007)*xG^Vr|/F[\u0000w6V@\u0015\u0004(F";
        objectArray[110] = "\u00144\u0005Wr\u0003\u0007<]R\u0016\u025bf9\r\u0016u\u000fV1C\u0018-bZ+S\u0015+Y^?\u0002\u0014\u0016[^j@\u0013w\u0000\u0018m[T\u0016";
        objectArray[111] = "!P<'\f\u0013=\u000e%#0X-\u0015\u001d)KB*\b')LR@P>9R\u001a\"\u000b)w@@@\bz7_\u001fp\u0014$.[#";
        objectArray[112] = "a\u007f \u000bX-`8\u007fGi,m$#\u001a\u0000 T*#\n\u0004F6>(KT}2*yJi";
        objectArray[113] = "6K]$O\u0003o@V{vRn\u0016Hq!\u00054F\u0015\u001d\u001dN?\u001a\u0015-\u0010\u00022\u001b";
        objectArray[114] = "y2D*p12oE\"-W\u0209\nUxv4-:]6xl@6G&uj{2SwtW|wUutlxc\u0004tI<2:[py1~7ZI'4=4G$'>%z:";
        objectArray[115] = "i\u0005)6|)m\u0006/|G\u0386SRv:y$>R|\"7Yn\u0000r~7 hNv!GimV*\u007fz:,F*G";
        objectArray[116] = "Kk-A,jKk*KM8K\u007f2D\u001af\u0010\"o(v+OnlI<9L+";
        objectArray[117] = "m=\t|\u001f\\6e\u0002(!|U\u0005u\u0019!Smd\r}L\b5oY";
        objectArray[118] = "\u001b\u00004\u0006'&\u000fF:\u0013C4\u0014U3\u001a\u001b!\u000eE=\rCuIYi\u0011:s\u0007]6a\u007f5\u001a\u0002mZ{!K\u0003P";
        objectArray[119] = "/(<y\u000efz*l\u0012\nn84b~89\u007fo?+oh6dd+_ezie\u0012";
        objectArray[120] = "!)\u0007't\"i0\u001e$6Yw>\u001e\u0007o%b2\u0012\u0019z0s0b{|\"`)\u0005'i0thb";
        objectArray[121] = "SUy\"4NR\u0012&n\u0005[Q\rc3BK8Uc19\u0018\u0003Qw`8%SUy\"4NR\u0012&n\u0005";
        objectArray[122] = "e\u0016\ng\r\u0012&\u001a\u0002t\u000b#2G\u0003a\\ta\u0016V50\u001alB\f8\u0001Y`J\u001f>";
        objectArray[123] = "\u001eZ \u001f\u001c4\u0000\f(Nv)\u001d[*A\u001bUJ\n/\u001aNh\u0019K?\u001av";
        objectArray[124] = "f8fz\u001btzf!d*\u0296\nagm\u0016-1es<\u0017\u0010";
        objectArray[125] = "}q(\ts?b %\u000f\u0019b`m'TuP0.\u007f\f\u0019>=`~\n&g6k!3ru=p~\u0003\u007f90qG";
        objectArray[126] = "B\u0015N\u0000d\u0000LI\u0018\u0006X\u04a2'@\u0014U;U\u0017HZ[c8\u001bRJVe\u0003\u001fF\u001bWX";
        objectArray[127] = "_plSDw\u0001r=V)0Qv)\u0002RN@p-\u001e\u0010<^yn\t)";
        objectArray[128] = "f:qRT;hf'Th\u052c\u0003p%ESs;;sW\u000f\u0003s`u\u0002\u0002;l1x\u0004h";
        objectArray[129] = "386\u000bLl7;0Aw\u0164\t;n\u001c\u0011}e>o\u0014F";
        objectArray[130] = ":V\u0007/ R&\b\u001e+\u001c\r6\u00134!g\u001a?\u0006\t\u001eu\u0006&\u0002x p\u001d!\u0010\u001c}~\t9o";
        objectArray[131] = "\u0000\u0002\f\u000fxy\u001b\u0017\u001cTH^#.#u\u001fF\",/1-s\u000bLRK6f\u001b\u0017";
        objectArray[132] = "\u001a@ 1*)Q\u00162mZ|\u0013\u00024n!\u0011T\u000f7wdnWF\"2Z-\u0017\u0010a7a)\u0003A`\n";
        objectArray[133] = "\u0018P\ba{E\u001e\u0010VkG\u0018\u000e\u0011\u001a\u0001y\u000e\t\u001cX~zG\u001cYf";
        objectArray[134] = "\u00010\u0007S&h\u00053\u0001\u0019\u001d\u0209;5FM!%\u00001R\u001c \u0018";
        objectArray[135] = "Q\bpp\u001aT\n\u0003m.\u0006.\u0013\u001cvN\u0007C\r\u001cQc\u0001EhMw}[\u0013SIc,Z.Q\bpp\u001aT\n\u0003m.\u0006.";
        objectArray[136] = "\u0003\u001fT4A^\u0007\u001cR~z\u01aa9\u001c\f#\u001cOU\u0019\r+K";
        objectArray[137] = ">9t\u0014\u000ew8i}\u0000\u0018Ghjl+\u0003;n{q\u0016\u0002\u0002nay\u001e\t=\u0007>,\b\u0007.;8a\tT-\u0007";
        objectArray[138] = "\u001d2:_6@\u001brdU\n\u001b\u000fx\u0012Rz\u0007f?)P6F];=\u00017{";
        objectArray[139] = "o\u000e)lV\u001dk\r/&m\u0193U\rq{\u000b\f9\bps\\";
        objectArray[140] = "V5[}\u0018VBsUh|BUpRf|\b\u0006a\u0000\"A[Gq\u0000\u001a";
        objectArray[141] = "xT;\"Mf|W=hv\u0421B\u00026l\u0015{r\nxbM\u0016,\u000ezm\u000b{,\u0004b#v";
        objectArray[142] = "jR{D\u0014>bR=S\u001c\u0007-Q#C\b@=8.L\nk6[8\u000f\u0014kS\u0001-\u0002\u001fvj\t-D\b~S";
        objectArray[143] = "b\u0004E6hmf\u0007C|S\u04f6X\u0007\u001d!5|4\u0002\u001c)b";
        objectArray[144] = "\u0012$5\"\u0018d\u0018dy}hnE$\u001e-\flC$(,(fT2,:3eO$E}Tf\u0011(<{\u001abNX";
        objectArray[145] = "bZODX\u000b>\u0007LK\u001a{>\rVOA\u0017\fZ\u0014\u0015\u001fF[\\W@\u001aF`XC\u0011\u001b{";
        objectArray[146] = "8\u0000:>>v8X0-n\u0010d\u000e|18|V^=no\u0010<_gh/i:\u0011c7_";
        objectArray[147] = "\u0016I\"kL:\u0017\\0c\u001d^@M7C\u0017\"F\\*~\u0016%/\u0019{hIg\u0010@pc\u0016^\u0016I2)\u001dg\u0017\u001dv(H^";
        objectArray[148] = "\rY~>\u0013\u001b\tZxt(\u04247\u0001{0GW\u0007\u001d%)C";
        objectArray[149] = "XVKr\u0006`\u001c@W;a5HQpl\u0019'Y-Wz\f7FFL4\u001d;%";
        objectArray[150] = "cGUCwy}\u0011]\u0012\u001dy|uW\u0016r|jE0E`w;\u0014\u000bAt&:)";
        objectArray[151] = "@q@+tdEwEt \u000e\u001cs[(yb.%\u001fr%7yuUx\u007f7Ix\u0019u~\u000e\u0012l\u0017)'>\u001f \u001a(\u001ee\u000b.Fq.hG#GH'c\u0016d[3$cG|\\H";
        objectArray[152] = "g]\u000b8WDc^\rrl\u0527]\u001b\\uQ\u000bl\u0002MqR";
        objectArray[153] = "\f\u0019Ewp\f\u0004WK/\u001dY\u000eT\u001asqkZ\u0010@*!<^\u0014\u001d-mEXZ\u0019r\u001d";
        objectArray[154] = "o\u0016BJE>0\u0013\u0000\u000b[W\u001d<rp;n-\u0014GHR1(V\u0006V";
        objectArray[155] = "36\u00157\u001fh75\u0013}$\u0481\ta\u0017\"C|guQ,V";
        objectArray[156] = "w{fk\u0013mh1d\"rpee~~5`\f<?tK~u:qp\u0014\u000ew{fk\u0013mh1d\"r";
        objectArray[157] = "={\\tby:yW6\u0013)mydfw;m\u0005\u0004\u007fy;>z\u00076l~\u0000";
        objectArray[158] = "n6]P\u0016ck<^Wuu5:YFu.o=\u000f\u0004H}.-\u000f<";
        objectArray[159] = "\u0019/\rS<\u0004\u001d,\u000b\u0019\u0007\u01dc#/\u0001S>M\u001cv\nXa";
        objectArray[160] = "\u001b\u0011@:\u001fT\u001f\u0012Fp$\u0140!\u0012\u0018-BEM\u0017\u0019%\u0015";
        objectArray[161] = "\u001fe/G\u001b<I68\u0001q=Nd&\u0012&j\u00107{~HnV9.C\t4H8-";
        objectArray[162] = "pZi\u001c3W&\t~ZYV![`I\u000e\u0001~\u0006;%h\u0001<\u000b~\\5Y=U";
        objectArray[163] = "Z]t5]W\u000f_$^Y_MA*2k\t\b\u001dro<\u000f\rFt.E\tCB+^";
        objectArray[164] = "7\u001d\fKu%|\u001aL\u0018kHk\u001b\u000b\u0012c$YONJ;H7\u001b\u0018\bx34\u001bI\u0010\u007fH";
        objectArray[165] = "\u0016\r\u007f>9\u0017\u0012\u000eyt\u0002\u0265,[rpa\n\u001cS<~9";
        objectArray[166] = "j\u001ewGH\u0017n\u001dq\rs\u01edPFrI\u001c[`Z,P\u0018";
        objectArray[167] = "V|*}J-\u001ee3~\bV\u0000k3BU0\u0003k5uBVV\u007fvwA&\u0005ltzWV";
        objectArray[168] = "'zygO_||sbL-\u0182\u0004:|\bPg93lX\\.\u0004";
        objectArray[169] = "!\u007f,\u001c/Xb2,\\+c}-0G+\u000fO}v\u0018|\\\u0018ysYs[r+-\u001a6\u0011\u0018prMs[%#3]sc";
        objectArray[170] = ";`\u0013\u0010\n\u0006nbC{\u000e\u000e,|M\u0017<]i%\u0010{R\u0001< \u0015E\u0005\u001da}T{R\u0000jsK\u001dRX``\u001b{";
        objectArray[171] = "OsF\u0016QoKp@\\j\u0456up\u001e\u0001\f~\u0019u\u001f\t[";
        objectArray[172] = "p\u000046#H \u000e7>'\"(W'3)O\u0004W\")0O\tX\"\u000f'D5z0.0C$]\u0018('GI\u0001g>u\u001atR&.u\"";
        objectArray[173] = "78Niz;?r\\f\u0011\u007f9o\\Kvx5gQfxx5nV\rsfo6\u000e`(>db0m}{.vT0so6\t\u00003{;l4Srk;T";
        objectArray[174] = "PWE<W\u0010BWHr=\u0015^\\^`=N\u0004Q\u001a5\u0000\u001dEA\u001a\r";
        objectArray[175] = "\u001eQ\u0013C:M\u001aR\u0015\t\u0001\u0572$\u0017D\u000e<\u0002\u0015\u000eU\n?";
        objectArray[176] = "~#g3d]| i{2/(!{\u000f4J**|\"2I<L>,2L-&;*7\u0013yL";
        objectArray[177] = "\u0010Pq\u001c\u007f2\u0011Z~\u0010D\u00078rNm\u0002\u00004bW !'\u0017\u0017(N -\u0018\u001b";
        objectArray[178] = ".\u0011vq\"wj\u0007j8E\">\u0016Fm\"&00a`.-S\u0001~9$tc\f24%M";
        objectArray[179] = "O$f8>VIigk=j\u0017c[<0\t\u0017~p\u0012+j\u0006'b`'RMqp<WV\u000bw#flR\u001f&\"[";
        objectArray[180] = "D,J b&E&E,Y\u0016h\u0011iX\u001d\u0001!2S~esO3Yqi";
        objectArray[181] = "\n\t\u0005a\u0017\u0010\u0002\tCv\u001f)]\u0007^r\u001awZ\u0007Dvf@A\fU~\u0005V\u0002\u0012U\u001b";
        objectArray[182] = "C1R>G\u0005E|SmD9\u001bvo:IZ\u001bkD\u0014R9\u0014nVcST\u0014dN-.\u0005\u0007b\u0017`\u0015\u0001\u00133\u0016]";
        objectArray[183] = "_;B%d\u0013\n9\u0012Nk\u0017Y#\u0017\u00198G\u000by{rx\u0019\bz@vlH\t";
        objectArray[184] = ";BL@\u001fem\u0011[\u0006udjCE\u0015\"34\u0014\u001dy\u001ev2E@\u001cKtb";
        objectArray[185] = "},L4/-6z^h_{l~Uc\b/6#\t0_)p|\r2d-d-\f";
        objectArray[186] = "da~r[\tdkf<&\u0001g~c+J33=<|\u001ad32ru\u001f[j9y*&";
        objectArray[187] = "\u0015b\u001ek@\u0005\n(\u001c\"!\u0007\bd%zE\u001b\u0003\u0018F/F_\u001ea@aB\u0000n";
        objectArray[188] = "Ts\u0001!t6Qy\u0002&\u0017 \ft\u0010$v-\u0010\u0012R=}6UmQthsk.\u0011\"+vP*\u0005s*K";
        objectArray[189] = "\u0004KX\u0007\u0017\u007f\u0001JPPvhSS`\u0000\rrTNZ\u0000\nb>\u0016C\u0010\u0014*\\MT^\u0006p>\u0015Z\u0007\u0010rR\u0010[\u000fG\u0013";
        objectArray[190] = "g\u0012\u0013H'7|\u0007\u0003\u0013\u0017\bK)'1\u0017(r\fCFm3g\u001c\u0018";
        objectArray[191] = "k\u0005A\u001cft*\u0018\u0003\u00142\u001e<\u0005\u0013@fIoUG\u001c\n'0\bB\u001b4p,U\u001fZ";
        objectArray[192] = "p\\\u0012<[\u001bv\u0000\u000e:\u0003y\u02eb;\u000edFB9\u0003E2T\u001eI\u0007\u00034\u0007Dr\u0003\u0017e\u0006yp\u000b\u000fb\u0002F)\u0000\u0004=;";
        objectArray[193] = "Tl\u001co}\u0019Po\u001a%F\u0000n)_y#V\f/Ky?i\u0012*G{y\u000b\u0014>GgF";
        objectArray[194] = "r\fF\u0018d\u0010{\u000f\u0005\u00073*.\rA\u0003iF\u001cY\u0005\\2*r\u000bFZ\u007fG9\f\u0006\ta*r\u000bFZ\u007fG9\f\u0006\ta*r\u000eD\u0013u\u0010'\u0007S\u00002*w\u001dR_3\u0011s\t\u0003^\u000e";
        objectArray[195] = "z[P^|FsK\u0000R5{9I\u0005B~\u0007.^$Bh\u001f/$TSo\u0006}[W\u001azCCD\u0006\\\u007f\u0004'\u0019\bHg{zU\u0006J8C-J\u0014\u001dw{s\u001a\u0000\u001c=F [\u0010\u001c\u0005";
        objectArray[196] = "M\u000f^to\u0004I\fX>T\u0422w\u0006\\okLJU\u001d\u007fkt";
        objectArray[197] = "\u001a/NW3mGwO\tIqFjR\r%C\u001b-\tWId\u0014k\t\u001aq/ByUjpyDlN\u0011sy\u0015tIjpyNxK\u00131qGl]j";
        objectArray[198] = "vD]j\u000bC#F\r\u0001\u000fKaX\u0003m=\u001c&\u0003]1jMo\b\u00058Z@#\u0005\u0004\u0001";
        objectArray[199] = "BTtSf\u0010\t\u0002f\u000f\u0016M_\u0017i\u000fz\u007f\u000f[3Y\u0016\u0011_\u0004s\u0014m\u0012_Uk\u0013\u0016";
        objectArray[200] = "}\rq(\u001dA(\u000f!C\u0019Ij\u0011//+\u001a.MwCE@z@3'\u001aA(\u00140C";
        objectArray[201] = "Q6\u007f\u0013!!\u0002%}\u001e7Q\u0013\":897\u0005\u0010'\u0010$1h&4\u001344\u000b0w\r4QXq,C`l\u000b0<CX";
        objectArray[202] = "'JZ2\u0003y!\u0007[a\u0000Ec\u000eO8\u0016(D\u0011_8\u0016$y\u0010#?\t8 \u000bN?\u0003 nvJ#\u0005){\u0015\\`\u001b)\u001eF\u001d;U}#\u0015\\+UE";
        objectArray[203] = "M`\u00075q \u0019w\u000f${G3E$T9,\u0019j\u001b3m;\u0011{\u0011";
        objectArray[204] = "h#\u0000%\u0004~l \u0006o?\u03b2R X2Yo>%Y:\u000e";
        objectArray[205] = "\u0004xBH\u001cP\u0003zI\nm\u0006Uj\u007fN\u00074TzXR\u000b\u0000B\u0006\u001dC\u001cPEx\u001bY\u0006SC\u0006\u0014\r\u0007P\u0001;GL\u0017P9";
        objectArray[206] = "*\u001b!\u00036\u001c [m\\F\u0002}\u001b\u0011\u0006:\u0013y\u001d\n\u0005!\u0005\u0010Zm\u0006\u007f\ti\\#\u0002 y Y;^~Ds\u0018+^F";
        objectArray[207] = "\f{\u001eHn2Mf\\@:X[{L\u0014n\u000f\b+\u0018I\u0002aWv\u001dO<6K+@\u000e";
        objectArray[208] = "\u0013\u0002|Ie}H\ta\u0017y\u0007E\u0016zuqcW\u0016\\dR\u0007\u0017Ga\u0012h~\u0011\teM\u0018";
        objectArray[209] = "#fG8!yvd\u0017S%q4z\u0019?\u0017&t*Dc@ 5uBn{$!$CS";
        objectArray[210] = "f$\u0013:\n\rb'\u0015p1\u0565\\!R$\r@g%Fu\f}";
        objectArray[211] = "y%U7)%}&S}\u0012\u0396C!U!+%:'\u001b%t";
        objectArray[212] = "Vdt=\u0001\u0004\u0003f$V\u0005\fAx*:7Z\u0004$ri`\\\u0001\u007ft&\u0019ZO{+V";
        objectArray[213] = "]\u0010\u000e~RMANI`c\u01b31\u0018Hg\u001fBUI\u001eh\t)";
        objectArray[214] = "t}/\u0006P\u0000p~)Lk\u0446N+\"H\b\u001d~#lFPpr9|KVKv--JkL3+/JPH'z.w";
        objectArray[215] = "to+-p7!m{Ft?csu*Fl&+.F(b{q/wknsb)F!lu,*{r-e,\u0012";
        objectArray[216] = "c\u007f\u0016}\u0014|g|\u00107/\u012bY|NjIm5yOb\u001e";
        objectArray[217] = "D$7\u0006d\u001bN`<\u0000\u0014M$y1\u001an\u001e@$?\u000evaDu\"\u001fk\u0005\u0019{6\u0007\u0014";
        objectArray[218] = "l\u0006\u00144_qh\u0005\u0012~d\u0493V@CyY>gYR}Z";
        objectArray[219] = "dx]\u007f+J b\\dls<`~c0\t1\u001b\u001cx;B&\u007fCyi\u0016%\u001b\u0019a8O` \u001duiN]";
        objectArray[220] = "e\u00029g\u0006\"0\u0000i\f\u0002*r\u001eg`0y6E:\f\u000e5a\u0012eo\u0018v\u007f\u0012\u0000";
        objectArray[221] = "A&{# k\u0018-p|\u00191\u0015jj}u\u0003B*;'\"TA*0|'d\u0007vwjaTA&{# k\u0018-p|\u0019";
        objectArray[222] = "?l\u00122nM7\"\u001cj\u0003\u0018=!M6o*ie\u0017o8}maJhs\u0004k/N7\u0003";
        objectArray[223] = "\u001eJ-QG\u0004\u0017InN\u0010>BK*JJRp\u001fn\u0015\u001d>\u001eK9PQE\u001dKhHV>\u001eM-\u0013\\SUJm@B>";
        objectArray[224] = "D\t*m5x]\u0018.n\n(]\tl=o$]\u001e\u007f4\n\"IRwi:/\u0005_vPu\"\u0007_)al3\u0003\\\u0016";
        objectArray[225] = "S\u0004 \u007fF'\u0006\r7l\u0001\u001d\u0004\u000b4kQJSTi>\u0003\u001dS\u0004 \u007fF'\u0006\r7l\u0001";
        objectArray[226] = "9u]k\u0016l=v[!-\u046f\u0003v\u0005|K}os\u0004t\u001c";
        objectArray[227] = "85.{X>!$*xgt*\"L'\u001cn-?v'\u001b~Ggo7\u00056%<xy\u0017lG!yzZ0v8h~Y\u000f";
        objectArray[228] = "yy\u000f\u001f\u001en\"\u007f\u0005\u001a\u001d\u001c\u0388\u0007L\u0005\u0019x=u\u0017\u0003\u0013}>";
        objectArray[229] = "\u001aQG=)5CZLb\u0010dB\fRhG3\u0018\\\r\u0004):RX\u000f;p1Y\u0007";
        objectArray[230] = "\u000b\nK.R\u0018^\b\u001bEV\u0010\u001c\u0016\u0015)dG[MKz3\u0016\u0012F\u0013|\u0003\u001b^K\u0012E";
        objectArray[231] = "\u000eMr\u0014dE\u0015\u0003c\u0018\u0007N\u0001F_\u001e}O\u001aZy\u0005nJ)[g\u0004{.T@pE:\u0015PT!D\u0007";
        objectArray[232] = " >\rv\rx(p\u0003.`-\"sRr\f\u001fv7\n*\\H >\rv\rx(p\u0003.`";
        objectArray[233] = "wd'\u0019Ql59$Z)rh&,\u0000D\\c$\u0001\u0007Nxm\u00037\nU~V\"&\u000fHxr9,\u0005izh4/\u000eS\u0013d4+RC}v4&\u001c)";
        objectArray[234] = "{\u007f\f0E\u0014\u007f|\nz~\u012eA|T'\u0018\u0005-yU/O";
        objectArray[235] = "|%\u001ea~Iu&]~)s $\u0019zs\u001f\u0012p]%+s|\"\u001e#e\u001e7%^p{s";
        objectArray[236] = "\u0000S\u0004c\u0006\f\b\u001d\n;kY\u0002\u001e[g\u0007kVZ\u00030W<\u0000S\u0004c\u0006\f\b\u001d\n;k";
        objectArray[237] = "SM?\\8z\u0017\u00123\u0002\u0006\u04f0/J2D|yK\u0017<Pd\u0006OF!Ayb\u0012H5Y\u0006";
        objectArray[238] = "_!3\u001cU=Wk!\u0013>xQ\u007f,\u0003BoFK \u0004BcZ\u007f6x\u0007rM/1\u0006\u0001hW,7x\u000e<V/uE]}F/M";
        objectArray[239] = "ts\u0002a\u001ea'`\u0000l\b\u0011!pRq-v=\nT?Xr :\\qV*M6Fa[,v2R0Z\u0011qwT2Z*uc\u00053g,qm\u0002~\u001e*?i]\u000eW/'5\u00033\u0004n75;";
        objectArray[240] = "Z~Ns9\u000fR0@+TZX3\u0011w8h\fwI!o?R-I,9\u0006\f/\u0018)TP\u0004p\u0012}dXJ~J\u0010";
        objectArray[241] = "Hm\u007f\u0007Q5LnyMj\u043drn'\u0010\f$\u001ek&\u0018[";
        objectArray[242] = "N\u0016\u0010\u001a\u0002s\u001d\u0005\u0012\u0017\u0014\u0003\u001d\u0002F\u0014\u001d\u0003N\u0015R\r\u0001d\u0012\u0000@\u0019@\u0003GQCJC>\u0014\u0010SJ{";
        objectArray[243] = "g\u0018A\u0018\u0017:&\u0010H\f\u0001C7\u0019HvP34\b\u001a\tSz!M$J\u0013,bH\u001fN\u0007}cu";
        objectArray[244] = "/x\u0001k$r*r\u0002lGf|ul97em'\u0013:~p(\u0019Pz(3-\"Tny2\u0010";
        objectArray[245] = "Q\u0000\u000bee=\u000bX\u0019}c\u0001\u01d19\\'fj\u0016I\u0000zeeT9";
        objectArray[246] = "vZ\u0006GyJ=\f\u0014\u001b\t\u0017k\u0019\u001b\u001be%=\\GL0r:\u0018\u0014@4I>\fEA\t";
        objectArray[247] = "nI\u0005b5pjJ\u0003(\u000e\u02aeT\u001f\b,mmd\u0017F\"5\u0000dNS,6=7\u000fC,\u000e";
        objectArray[248] = "l]\t?\u0012Bh^\u000fu)\u0477V\nV3\u0017O;\n\\+Y";
        objectArray[249] = "!j(\u0001MW%i.Kv\u022d\u001bn(\u0017OWbhf\u0013\u0010";
        objectArray[250] = "T\b\\o@>P\u000bZ%{\u0088nPYa\u0014r^L\u0007x\u0010";
        objectArray[251] = "\u001bv\b<8,\\;Jk|^^~Qg{&K~Ugk/\"=Cx| KbF:=>\"9\u0004f9.[?Jbf^\u001b\u007fA}~7Dz\u0003<`^";
        objectArray[252] = "6\u000f\t:\u0019\u0005c\rYQ\u001d\r!\u0013W=/YmL\u0001axYm\u0002\thG\u0000f\tVQ";
        objectArray[253] = "\"\r\u0011o59w\u000fA\u0004115\u0011Oh\u0003fuL\u00119T3xNKid;6@\u0013\u0004";
        objectArray[254] = "v\u007faZAT~1o\u0002,\t`37]Wd'>4D\u0012\u001b$w!\u0001,Xd!b\u0004\u0017\\ppc9";
        objectArray[255] = "QYL6sV\u0002JN;e&\u0005F\u0019Y:\u0018\u0002\u001fMdiY\u0012\u001fu";
        objectArray[256] = "Z\u0015\u0002;oEPUNd\u001fN\u0001\u000f\u001e\u0018cM\u0005iI$z\\Z\b\u00036y\u0019`U\u000f6#\u001d[Q\u001bg\" \\\u0014\u001de\"\u001bX\u0000Ld\u001f\u001d\\\u000eK)f\u001b\u0012\n\u0014Y";
        objectArray[257] = "N8\u001d\u0012\\i\u0005?]AB\u0004\u0012>\u001aKJh j^\u001a\u0013\u0004\u001c!VJ\u00144\u0011m[K-o\u0005c\u0007\u0012\u001dbIn\u0006+FvG2_\u001bK:J3f\u0012F\u007fN\"\u000bYA?\u001d<f";
        objectArray[258] = "8g\u001e\u007f)49c\u0018&,_dj\u0001{\"3V=A&|b\u0001hL$&21`\u0002*~_";
        objectArray[259] = "n!~ex\u0016j\"x/C\u02f0T\"&r%\u00078''zr";
        objectArray[260] = "\u0010 ]\u0018nS[vOD\u001e\u000e\rc@Dr<[&\u001c\u001c/k]#G\u001an\u0012[mCE\u001e";
        objectArray[261] = "\u007f[{n\u00161;Mg'qjy{}k\u001ah\u0002\u001c|yM69\u0018h(L\u000b";
        objectArray[262] = "~\tabK>oR0w/\u03d5\u0017\u0001av\u0016{(Xj}IB~J>kJ!h\t k/";
        objectArray[263] = "\ni9lf\bKa0xpqRx1xv\rT~\\y.\u001fS8g\u007fnAY\u0004";
        objectArray[264] = "o\u001c\u0000vK>k\u001f\u0006<p\u026bU\u001f\u0005;\u0001u%\u001b\u0006=K";
        objectArray[265] = "(y\b`xh,z\u000e*C\u0188\u0012.\nu$||:L{1";
        objectArray[266] = "%=g\u0012dWp?7y`_2!9\u0015R\ruxnH\u0005\u000b~0g@:Ru;8y";
        objectArray[267] = "\u000f\u0010~\b\u0018\u0018\t]\u007f[\u001b$KTk\u0002\rIlK{\u0002\rEQJ\u0007\u001bNY\r\\?P\u0018KQ,n\u0019\u001eHSOxZ\u0000H6\u001c9\u0001N\u001c\u000bOx\u0011N$";
        objectArray[268] = "\u0013\u0015\\\u000f$XG\u0002T\u001e.?M\u0004]\u000f3VN~\fR2\u0006Z\u0007\n\u001c6Y*";
        objectArray[269] = "\u0018=X\u0014=M\u00021[\u0001DB\u0005?\\\u0001DG\u0013hZBtJ_e[{/^Q9\u0002K\"\u0012\\8;";
        objectArray[270] = "<w3D\u0016p8t5\u000e-\u0248\u0006tkSKajqj[\u001c";
        objectArray[271] = "4^W|\f[j\u0019I:\u0015&b\u000eE_\u0001O|\u000eCWeM\u007fSX>U@3^Y\u0007";
        objectArray[272] = "L\u001d[;\u0017\u0011\u000f\u0011S(\u0011 \u001bLR=FwH\u001d\u0006a*\u0019EI]d\u001bZIANb";
        objectArray[273] = "\u007fo.09[?pk=u?)f-\u001eoC'w0>r?\u007fna?i\u0006?fm)0?\u007ff4=pF>n=)f?";
        objectArray[274] = "Me\u000f\u0002\u001e\u0018\u0016c\f\u0007\rs\u001d{9\u0004\u0019\u000ft9\u001b\u0002X\u0012\u0014~\u0016\\X\u001ft9\u0010\u0000\f\n\rx\u0018\t\u0018\u001ct";
        objectArray[275] = "f\nl\u0010\u0012ThV:\u0016.\u016d\u0003_6EM\u00013WxK\u0015l?MhF\u0013W;Y9G.";
        objectArray[276] = "N[ UiJR\u0005gKX\u0286\"R9Q \u001fFNg\u0016>";
        objectArray[277] = "3\u0014veAP7\u0017p/z\u048d\t\u0012+y\u0016Ct\u0017!z\u0011";
        objectArray[278] = "&l\u0004`r\u0011\"o\u0002*I\u0440\u001co\\w/\u0000pj]\u007fx";
        objectArray[279] = "!&\u001d\u0016z~%%\u001b\\A\u0472\u001b%E\u0001'ow D\tp";
        objectArray[280] = "\u001f.'Wl\t\u001a//\u0000\r\u001eH6\u0001Pa\tH,A\rp\n\u0019wz\td[\u0018J{Uk\u0003D&~TcT%";
        objectArray[281] = "q\u007f[R[,jjK\tk\u001f_St2&Vq\u007f[R[,jjK\t";
        objectArray[282] = "2,dPP\u001fsvzQS\"n|a\u0000[N\\+,Y\f\"{qrZV\u001ad \u007f\\<R4l&\u0010\u0004\u0019b~z`\f\u001ca.%]_]q.\u001d";
        objectArray[283] = "\u0001Iv;c%\u001d\u0017o?_r\u0006;i=9z\rp0+:t\t\u0001k=a$\u0005phm z\\@t39~`";
        objectArray[284] = "U2Yj|f\u0006![gj\u0016\u0017&\u001cIhn\u0010+<h~jlw\u001dj9+Ws\t;8\u0016\\u\n:=+\u000f4\u001a:\u0005";
        objectArray[285] = "'S\u0010uF\u0019\"MPsS&qFW][Z\u007fWZ\u0010M\u0019c\u0010[(\u0006OqL+";
        objectArray[286] = "\u001221\u000b0N\u001a|?S]\u001b\u0010\u007fn\u000f1)D;4Ve~@?iQ-\u0007Fqm\u000e]";
        objectArray[287] = "\u0004{gpN&\u001ewde7.\u0017e\u0004tEw\u001c'4y\tz\u001d\u001eom\u0007&D.b!\n'}";
        objectArray[288] = "\n.#/GeKv9~~r\u0014'&9~r\u0002~\"xN\u007fNs#A\u0015k@/zq\u0018'M.C*\f)\u0011ws'@$\u0010N(3NxI~%\u007fCyp";
        objectArray[289] = "R66\n\u0019X\fq(L\u0000%\u0004f$)\u0014L\u001af\"#pN\u0019;9H@CU68q";
        objectArray[290] = "Z\u001c\u001b3\tv^\u001f\u001dy2\u00f1`\u001c^8P{\u001aGU%\u000eg";
        objectArray[291] = "u}\t\u0003H^q~\u000fIs\u0545O*V\u000fMS\"*\\\u0017\u0003.rxRK\u0003Wt6V\u0014s\u001eq.\nJNM0>\nr";
        objectArray[292] = "cO\u00122w\u0015gL\u0014xL\u0382Y\tE\u007fqZh\u0010T{r";
        objectArray[293] = "hAvaLclBp+w\u02b4RG+}\u001bp/B!~\u001c\u0013";
        objectArray[294] = "33Zl\u001e8xn[dC^\u01d9\u000bJlZ`wfJfB.\n2\u0014kEc;q\u0018cVe\n7Y`\u001bc13M1\u001a^6vK3\u001ae2b\u001a2'c6l\u001d\u007f^exhB\u000f\u001b#e7\u00194\u001f746$";
        objectArray[295] = "\u00012@H|Q\u00132M\u0006\u0016Z\u0006\"@\u001ezhWg\u0011B)?\u00012@H|Q\u00132M\u0006\u0016";
        objectArray[296] = "9\u0006\u0007U4@l\u0004W>0H.\u001aYR\u0002\u0018bC\u0002>>Wb\u001b\u0007\u000e3\u001bo\u001a>U'\u00153C\u000eXk\u00182zULeDkJX\u0000hERJ\u0000Tj\u001do\u0019ADj%";
        objectArray[297] = "A\u001a7\u0005m3D\u00104\u0002\u000e/\u0002\u0016 \u0000r)\u0004{!X`.B@'\u0018>$~";
        objectArray[298] = "\n_UOwh_]\u0005$xl\fG\u0000s-<]\u001fl\u001d)mZ@W^dm\u001aD";
        objectArray[299] = "q|HU4\u001c:*Z\tDAl?U\t(s;x\u000eWt$j1\u0005\u000f}\u0014g}\b\u000eD";
        objectArray[300] = "]j6p0\u0018Cq1)\n\u001cH\n;,g@Iem\u007fp\u0006";
        Object[] objectArray2 = objectArray;
        objectArray[301] = "\tw\u00168\u001c0\u000f'\u001f,\n\u0000_$\u000e\u0006\u001bzN$\b\u0006\niL$rdKnK \u000f:\fp\r9r";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoSurround.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoSurround.j[n] = clazz = Class.forName(k[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = AutoSurround.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoSurround.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoSurround.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoSurround.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoSurround.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoSurround.o(clazz3, string2, clazz2)) != null) {
                    AutoSurround.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoSurround.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoSurround.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoSurround.D(703384093012176L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = AutoSurround.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoSurround.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoSurround.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = AutoSurround.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoSurround.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoSurround.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoSurround.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoSurround.D(703384093012176L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoSurround.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoSurround.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoSurround.D(703384093012176L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00df' || c == '\u00a2' || c == '\u00dc' || c == '\u00c4') {
                field = AutoSurround.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00df' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoSurround.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoSurround.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoSurround" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoSurround.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoSurround.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoSurround.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

