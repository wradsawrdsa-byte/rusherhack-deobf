/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.pathing.goals.GoalBlock
 *  baritone.api.utils.BetterBlockPos
 */
package org.rusherhack.client.impl;

import baritone.api.pathing.goals.GoalBlock;
import baritone.api.utils.BetterBlockPos;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.EventImpl9;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AutoHole
extends ToggleableModule {
    private final BooleanSetting field493;
    private final BooleanSetting field317;
    private final BooleanSetting field541;
    private final NumberSetting<Float> method49;
    private static int field222;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    @Subscribe
    private void field554(EventQuit object) {
        long l = a ^ 0x6BDF108455A0L;
        AutoHole module_420DCF = object2;
        Object object2 = object;
        object = module_420DCF;
        AutoHole.d("\u00c6", (Object)object, (long)5356629661384466426L, (long)l);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onDisable() {
        Object object;
        long l;
        block11: {
            block12: {
                l = a ^ 0x6552F78AD9A3L;
                CallSite callSite = AutoHole.d("\u00f3", (long)-4158361468679561553L, (long)l);
                super.onDisable();
                CallSite callSite2 = callSite;
                try {
                    try {
                        try {
                            try {
                                object = AutoHole.d("\u00c6", (Object)AutoHole.d("\u00a5", (long)-4154724855604316847L, (long)l), (long)-4157157566347973012L, (long)l);
                                if (callSite2 == false) break block11;
                                if (object == false) break block12;
                            }
                            catch (class_151 class_1512) {
                                throw AutoHole.d("\u00f3", (Object)class_1512, (long)-4155383322911799166L, (long)l);
                            }
                            AutoHole.d("\u00c6", (Object)AutoHole.d("\u00a5", (long)-4154724855604316847L, (long)l), (long)-4155242706841709575L, (long)l);
                            object = AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00f3", (long)-4158695047998739219L, (long)l), (long)-4157334197826015662L, (long)l), (long)-4158852258006918371L, (long)l), (long)-4156916676855320927L, (long)l);
                            if (callSite2 == false) break block11;
                        }
                        catch (class_151 class_1513) {
                            throw AutoHole.d("\u00f3", (Object)class_1513, (long)-4155383322911799166L, (long)l);
                        }
                        if (object == false) break block12;
                    }
                    catch (class_151 class_1514) {
                        throw AutoHole.d("\u00f3", (Object)class_1514, (long)-4155383322911799166L, (long)l);
                    }
                    AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00f3", (long)-4158695047998739219L, (long)l), (long)-4157334197826015662L, (long)l), (long)-4158852258006918371L, (long)l), null, (long)-4156701796799566517L, (long)l);
                }
                catch (class_151 class_1515) {
                    throw AutoHole.d("\u00f3", (Object)class_1515, (long)-4155383322911799166L, (long)l);
                }
            }
            object = false;
        }
        try {
            AutoHole.d("\u00d5", (boolean)object, (long)-4155511791906674006L, (long)l);
            if (AutoHole.d("\u00f3", (long)-4154674529514183381L, (long)l) != false) {
                AutoHole.d("\u00f3", (int)(++var3_3), (long)-4157014519326340824L, (long)l);
            }
        }
        catch (class_151 class_1516) {
            throw AutoHole.d("\u00f3", (Object)class_1516, (long)-4155383322911799166L, (long)l);
        }
    }

    @Subscribe
    private void string55(EventImpl9 object) {
        long l = a ^ 0x42DCE513C4F6L;
        AutoHole module_420DCF = object2;
        Object object2 = object;
        object = module_420DCF;
        AutoHole.d("\u00c6", (Object)object, (long)-2665925061127188820L, (long)l);
    }

    @Subscribe
    private void field569(EventUpdate object) {
        Object object2;
        long l;
        block26: {
            block25: {
                Object object3;
                block24: {
                    Object object4;
                    block23: {
                        CallSite callSite;
                        block21: {
                            block22: {
                                l = a ^ 0x7DD8F6B79A6EL;
                                AutoHole module_420DCF = object3;
                                object3 = object;
                                object = module_420DCF;
                                CallSite callSite2 = AutoHole.d("\u00f3", (long)-8819259521645614080L, (long)l);
                                AutoHole.d("\u00a3", (Object)AutoHole.d("\u00c3", (Object)AutoHole.d("\u00f3", (long)-8818741860516716195L, (long)l), (long)-8825078065496975891L, (long)l), (Object)AutoHole.d("\u00f3", (2 & 5) != 0, (long)-8819900238361272828L, (long)l), (long)-8825739152584395523L, (long)l);
                                callSite = callSite2;
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        object4 = AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00f3", (long)-8825858549085720800L, (long)l), (long)-8826151364439413345L, (long)l), (long)-8825417624770324272L, (long)l), (long)-8826295762626712212L, (long)l);
                                                        if (callSite != false) break block21;
                                                        if (object4 != false) break block22;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw AutoHole.d("\u00f3", (Object)class_1512, (long)-8820295024181785777L, (long)l);
                                                    }
                                                    object4 = AutoHole.d("\u00c6", (Object)((Boolean)((Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c3", (Object)object, (long)-8826027037642948602L, (long)l), (long)-8819009753275939552L, (long)l))), (long)-8818943503389893312L, (long)l);
                                                    if (callSite != false) break block21;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw AutoHole.d("\u00f3", (Object)class_1513, (long)-8820295024181785777L, (long)l);
                                                }
                                                if (object4 == false) break block22;
                                            }
                                            catch (class_151 class_1514) {
                                                throw AutoHole.d("\u00f3", (Object)class_1514, (long)-8820295024181785777L, (long)l);
                                            }
                                            AutoHole.d("\u00c6", (Object)AutoHole.d("\u00a5", (long)-8819618947515369828L, (long)l), (long)-8820154408150527948L, (long)l);
                                            object4 = AutoHole.d("\u00c6", (Object)AutoHole.d("\u00a5", (long)-8819618947515369828L, (long)l), (long)-8825973684947833439L, (long)l);
                                            if (callSite != false) break block21;
                                        }
                                        catch (class_151 class_1515) {
                                            throw AutoHole.d("\u00f3", (Object)class_1515, (long)-8820295024181785777L, (long)l);
                                        }
                                        if (object4 != false) break block22;
                                    }
                                    catch (class_151 class_1516) {
                                        throw AutoHole.d("\u00f3", (Object)class_1516, (long)-8820295024181785777L, (long)l);
                                    }
                                    AutoHole.d("\u00c6", (Object)object, (long)-8820154408150527948L, (long)l);
                                    return;
                                }
                                catch (class_151 class_1517) {
                                    throw AutoHole.d("\u00f3", (Object)class_1517, (long)-8820295024181785777L, (long)l);
                                }
                            }
                            object4 = AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00f3", (long)-8825858549085720800L, (long)l), (long)-8826151364439413345L, (long)l), (long)-8825417624770324272L, (long)l), (long)-8826295762626712212L, (long)l);
                        }
                        try {
                            try {
                                if (callSite != false) break block23;
                                if (object4 == false) break block24;
                            }
                            catch (class_151 class_1518) {
                                throw AutoHole.d("\u00f3", (Object)class_1518, (long)-8820295024181785777L, (long)l);
                            }
                            object4 = 5 >> 2;
                        }
                        catch (class_151 class_1519) {
                            throw AutoHole.d("\u00f3", (Object)class_1519, (long)-8820295024181785777L, (long)l);
                        }
                    }
                    AutoHole.d("\u00d5", (boolean)object4, (long)-8819824328099370649L, (long)l);
                    return;
                }
                object3 = AutoHole.d("\u00c6", (Object)object, (long)-8826101467197072477L, (long)l);
                try {
                    if (object3 == null) break block25;
                    AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00f3", (long)-8825858549085720800L, (long)l), (long)-8826151364439413345L, (long)l), (long)-8825417624770324272L, (long)l), (Object)new GoalBlock((class_2338)object3), (long)-8825145607051759054L, (long)l);
                    object2 = object;
                    break block26;
                }
                catch (class_151 class_15110) {
                    throw AutoHole.d("\u00f3", (Object)class_15110, (long)-8820295024181785777L, (long)l);
                }
            }
            Object object5 = object;
            object2 = object5;
            AutoHole.d("\u00c6", (Object)object5, (Object)AutoHole.d("\u00a5", (long)-8819459452264116100L, (long)l), (Object)AutoHole.d("\u00f3", (Object)AutoHole.c("q", (int)21788, (long)(0x37BAEF1E221BD530L ^ l)), (long)-8824869251804529450L, (long)l), (long)-8819796964104522040L, (long)l);
        }
        try {
            if (AutoHole.d("\u00c6", (Object)((Boolean)((Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c3", (Object)object2, (long)-8826027037642948602L, (long)l), (long)-8819009753275939552L, (long)l))), (long)-8818943503389893312L, (long)l) == false) {
                AutoHole.d("\u00c6", (Object)object, (long)-8820154408150527948L, (long)l);
            }
        }
        catch (class_151 class_15111) {
            throw AutoHole.d("\u00f3", (Object)class_15111, (long)-8820295024181785777L, (long)l);
        }
    }

    private BetterBlockPos field218() {
        class_2338 class_23382;
        long l = a ^ 0x6A60F4871F5L;
        AutoHole module_420DCF = class_23382;
        Object object = 9999999.0;
        BetterBlockPos betterBlockPos = null;
        CallSite callSite = AutoHole.d("\u00c6", (Object)AutoHole.d("\u00f3", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c3", (Object)AutoHole.d("\u00a5", (long)7933739125384425118L, (long)l), (long)7934709459241475328L, (long)l), (long)7928158882499609460L, (long)l), (float)AutoHole.d("\u00c6", (Object)((Float)((Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c3", (Object)module_420DCF, (long)7933558940922435409L, (long)l), (long)7928567508346842811L, (long)l))), (long)7927384307277561726L, (long)l), (long)7933492600838423236L, (long)l), (long)7926419903325618897L, (long)l);
        CallSite callSite2 = AutoHole.d("\u00f3", (long)7934475794522076921L, (long)l);
        block18: while (true) {
            CallSite callSite3 = callSite;
            while (AutoHole.d("\u00c6", (Object)callSite3, (long)7935041572024197820L, (long)l) != false) {
                CallSite callSite4;
                block26: {
                    reference v1;
                    block25: {
                        block23: {
                            block24: {
                                block22: {
                                    block21: {
                                        class_23382 = (class_2338)((Object)AutoHole.d("\u00c6", (Object)callSite, (long)7934874114622073183L, (long)l));
                                        callSite4 = AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c3", (Object)AutoHole.d("\u00a5", (long)7933739125384425118L, (long)l), (long)7934709459241475328L, (long)l), (long)7926480178611009025L, (long)l), (Object)AutoHole.d("\u00c6", (Object)class_23382, (long)7926756907943330992L, (long)l), (long)7934245338388744892L, (long)l);
                                        try {
                                            v1 = AutoHole.d("\u00f3", (Object)class_23382, (long)7934607607895126082L, (long)l);
                                            if (callSite2 == false) break block21;
                                            if (v1 == false) continue block18;
                                        }
                                        catch (class_151 class_1512) {
                                            throw AutoHole.d("\u00f3", (Object)class_1512, (long)7927319504596508884L, (long)l);
                                        }
                                        v1 = callSite4 == object ? 0 : (callSite4 < object ? -1 : 1);
                                    }
                                    try {
                                        if (callSite2 == false) break block22;
                                        if (v1 >= 0) continue block18;
                                    }
                                    catch (class_151 class_1513) {
                                        throw AutoHole.d("\u00f3", (Object)class_1513, (long)7927319504596508884L, (long)l);
                                    }
                                    v1 = AutoHole.d("\u00c6", (Object)((Boolean)((Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c3", (Object)module_420DCF, (long)7928400840929212114L, (long)l), (long)7928567508346842811L, (long)l))), (long)7928493570536453851L, (long)l);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (callSite2 == false) break block23;
                                                if (v1 == false) break block24;
                                            }
                                            catch (class_151 class_1514) {
                                                throw AutoHole.d("\u00f3", (Object)class_1514, (long)7927319504596508884L, (long)l);
                                            }
                                            reference v1 = AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c3", (Object)AutoHole.d("\u00a5", (long)7933739125384425118L, (long)l), (long)7934709459241475328L, (long)l), (long)7926480178611009025L, (long)l), (Object)AutoHole.d("\u00c6", (Object)class_23382, (long)7926756907943330992L, (long)l), (long)7928323706862958816L, (long)l) - 1.0;
                                            v1 = v1 == 0 ? 0 : (v1 < 0 ? -1 : 1);
                                            if (callSite2 == false) break block23;
                                        }
                                        catch (class_151 class_1515) {
                                            throw AutoHole.d("\u00f3", (Object)class_1515, (long)7927319504596508884L, (long)l);
                                        }
                                        if (v1 > 0) break block24;
                                    }
                                    catch (class_151 class_1516) {
                                        throw AutoHole.d("\u00f3", (Object)class_1516, (long)7927319504596508884L, (long)l);
                                    }
                                    callSite3 = callSite;
                                    continue;
                                }
                                catch (class_151 class_1517) {
                                    throw AutoHole.d("\u00f3", (Object)class_1517, (long)7927319504596508884L, (long)l);
                                }
                            }
                            v1 = AutoHole.d("\u00c6", (Object)((Boolean)((Object)AutoHole.d("\u00c6", (Object)AutoHole.d("\u00c3", (Object)module_420DCF, (long)7927222151623388881L, (long)l), (long)7928567508346842811L, (long)l))), (long)7928493570536453851L, (long)l);
                        }
                        try {
                            try {
                                if (callSite2 == false) break block25;
                                if (v1 == false) break block26;
                            }
                            catch (class_151 class_1518) {
                                throw AutoHole.d("\u00f3", (Object)class_1518, (long)7927319504596508884L, (long)l);
                            }
                            v1 = AutoHole.d("\u00f3", (Object)class_23382, (long)7935195607240953094L, (long)l);
                        }
                        catch (class_151 class_1519) {
                            throw AutoHole.d("\u00f3", (Object)class_1519, (long)7927319504596508884L, (long)l);
                        }
                    }
                    try {
                        if (v1 != false) {
                            callSite3 = callSite;
                            continue;
                        }
                    }
                    catch (class_151 class_15110) {
                        throw AutoHole.d("\u00f3", (Object)class_15110, (long)7927319504596508884L, (long)l);
                    }
                }
                object = callSite4;
                betterBlockPos = new BetterBlockPos(class_23382);
                if (callSite2 == false) break block18;
                continue block18;
            }
            break;
        }
        return betterBlockPos;
    }

    public AutoHole() {
        super("AutoHole", "Automatically move to holes with baritone", (ModuleCategory)((Object)AutoHole.d("\u00a5", (long)-1587008805678198268L, (long)l)));
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = a ^ 0x74E93EE3F60AL;
                    CallSite callSite = AutoHole.d("\u00f3", (long)-1585342931680591772L, (long)l);
                    AutoHole module_420DCF = this;
                    AutoHole module_420DCF2 = this;
                    this.method49 = new NumberSetting<CallSite>((String)((Object)AutoHole.d("\u00f3", (Object)AutoHole.c("q", (int)8612, (long)(0xE4BD725B75B4DEEL ^ l)), (long)-1593204330654592846L, (long)l)), AutoHole.d("\u00f3", (float)10.0f, (long)-1594009076158418686L, (long)l), AutoHole.d("\u00f3", (float)1.0f, (long)-1594009076158418686L, (long)l), AutoHole.d("\u00f3", (float)30.0f, (long)-1594009076158418686L, (long)l));
                    AutoHole module_420DCF3 = this;
                    module_420DCF2.field493 = new BooleanSetting((String)((Object)AutoHole.d("\u00f3", (Object)AutoHole.c("q", (int)17768, (long)(0x11E33D11D6EA921L ^ l)), (long)-1593204330654592846L, (long)l)), (Boolean)((Object)AutoHole.d("\u00f3", (boolean)(5 >> 2), (long)-1586003435570613664L, (long)l)));
                    AutoHole module_420DCF4 = this;
                    this.field317 = new BooleanSetting((String)((Object)AutoHole.d("\u00f3", (Object)AutoHole.c("q", (int)6520, (long)(0x3571986CF2D77537L ^ l)), (long)-1593204330654592846L, (long)l)), (Boolean)((Object)AutoHole.d("\u00f3", (3 & 5) != 0, (long)-1586003435570613664L, (long)l)));
                    AutoHole module_420DCF5 = this;
                    this.field541 = new BooleanSetting((String)((Object)AutoHole.d("\u00f3", (Object)AutoHole.c("q", (int)7020, (long)(0x7278DDD8BEEBF721L ^ l)), (long)-1593204330654592846L, (long)l)), (Boolean)((Object)AutoHole.d("\u00f3", (2 ^ 3) != 0, (long)-1586003435570613664L, (long)l)));
                    AutoHole.d("\u00c6", (Object)module_420DCF, (boolean)(3 >> 2), (long)-1593583852225528114L, (long)l);
                    Setting[] settingArray = new Setting[4];
                    settingArray[3 >> 2] = AutoHole.d("\u00c3", (Object)this, (long)-1592343948189904722L, (long)l);
                    settingArray[3 & 5] = AutoHole.d("\u00c3", (Object)this, (long)-1592112515970962334L, (long)l);
                    settingArray[2] = AutoHole.d("\u00c3", (Object)this, (long)-1587478454048788179L, (long)l);
                    settingArray[3] = AutoHole.d("\u00c3", (Object)this, (long)-1586299764684281554L, (long)l);
                    AutoHole.d("\u00c6", (Object)module_420DCF, (Object)settingArray, (long)-1593886973038829737L, (long)l);
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            if (callSite2 == false) break block4;
                            if (AutoHole.d("\u00f3", (long)-1586094271927787673L, (long)l) == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw AutoHole.d("\u00f3", (Object)class_1512, (long)-1586378290603776213L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw AutoHole.d("\u00f3", (Object)class_1513, (long)-1586378290603776213L, (long)l);
                    }
                }
                bl = true;
            }
            AutoHole.d("\u00f3", (boolean)bl, (long)-1585436062750010827L, (long)l);
        }
    }

    public static void field478(int n) {
        field222 = n;
    }

    public static int method15() {
        return field222;
    }

    public static int field371() {
        int n = AutoHole.method15();
        try {
            if (n == 0) {
                return 116;
            }
        }
        catch (class_151 class_1512) {
            throw AutoHole.a(class_1512);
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5BA;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoHole", exception);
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
            AutoHole.c[n2] = AutoHole.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoHole.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoHole" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 32;
            case 1 -> 44;
            case 2 -> 6;
            case 3 -> 28;
            case 4 -> 60;
            case 5 -> 34;
            case 6 -> 53;
            case 7 -> 30;
            case 8 -> 57;
            case 9 -> 35;
            case 10 -> 62;
            case 11 -> 29;
            case 12 -> 37;
            case 13 -> 2;
            case 14 -> 7;
            case 15 -> 18;
            case 16 -> 20;
            case 17 -> 27;
            case 18 -> 38;
            case 19 -> 48;
            case 20 -> 51;
            case 21 -> 36;
            case 22 -> 22;
            case 23 -> 1;
            case 24 -> 41;
            case 25 -> 19;
            case 26 -> 15;
            case 27 -> 5;
            case 28 -> 16;
            case 29 -> 3;
            case 30 -> 13;
            case 31 -> 55;
            case 32 -> 12;
            case 33 -> 49;
            case 34 -> 52;
            case 35 -> 26;
            case 36 -> 17;
            case 37 -> 4;
            case 38 -> 61;
            case 39 -> 40;
            case 40 -> 11;
            case 41 -> 58;
            case 42 -> 14;
            case 43 -> 59;
            case 44 -> 33;
            case 45 -> 54;
            case 46 -> 50;
            case 47 -> 63;
            case 48 -> 0;
            case 49 -> 10;
            case 50 -> 9;
            case 51 -> 21;
            case 52 -> 24;
            case 53 -> 47;
            case 54 -> 46;
            case 55 -> 31;
            case 56 -> 25;
            case 57 -> 23;
            case 58 -> 56;
            case 59 -> 45;
            case 60 -> 42;
            case 61 -> 39;
            case 62 -> 43;
            default -> 8;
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
        AutoHole.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u001faxi!M\u0003{z5;Y\u0013x1$?Q\u0015}ki2H\u0019=y\"2L\u0005azi>W\u0014fs\"}l\u001ftx+6Y\u0012\u007fz\n<\\\u0005\u007fz";
        objectArray[1] = Void.TYPE;
        AutoHole.g[1] = "java/lang/Void";
        objectArray[2] = "r\u0018\u000b^*\\n\u0002\t\u00020H~\u0001B\u00134@x\u0004\u0018^1Dm\u0006B\u03e2";
        objectArray[3] = Integer.TYPE;
        AutoHole.g[3] = "java/lang/Integer";
        objectArray[4] = ";D\b=Ui'^\naO}7]ApHn1\u0018\u001cvSh=X\b=ty B\u0006}@";
        objectArray[5] = Boolean.TYPE;
        AutoHole.g[5] = "java/lang/Boolean";
        objectArray[6] = "%%!0AV)!}8EPi\u00062+\\M(*6\u0018ep";
        objectArray[7] = "OB-M~SCFqEzU\u0003j\u001dExUYL1AZNBU6@oN";
        objectArray[8] = "\u00167OGxf\u001a3\u0013O|`Z\u001f\u007fO~`\u00009SK";
        objectArray[9] = "\u001e=GW!s\u00129\u001b_%uR,GQ6y\u000f/\u001bw\u0016i\u000f(ZS\u0012s\u001d0eL:\u007f\u0019/F";
        objectArray[10] = "|\u0005\u0011X[9p\u0001MP_?0\u0014\u0002EG?p\u0003MV@7r\u0017Mv@7r";
        objectArray[11] = "a&\u0011S\\N}<\u0013\u000fFZm?X\u001eBRk:\u0002SGV~8X\u02e2";
        objectArray[12] = "`\u001ecOSK`\u001et\u0013_DzUt\r_Q}$&T\u000f";
        objectArray[13] = "@;*T]\t\\!(\bG\u001dL\"c\u0019C\u0015J'9TF\u0011_%c\u0519";
        objectArray[14] = "|\u0000\t6V\"`\u001a\u000bjL6p\u0019@{K%v\\\u0000wP>u\u001b\ryP>|\u001c@VK#z\u0014\u0007{E#z\u001d\u0000L]'v";
        objectArray[15] = "!gc;\\N-c?3XHmUt&\\H-abv{D7rx<O";
        objectArray[16] = "W+\b|1=\\$\u00193P3W/\u001di";
        objectArray[17] = "F(ii\u0010\u001fZ2k5\n\u000bJ1 $\u000e\u0003L4zi\u0003\u001a@t|\"\f\u000eL( \u0015\u0007\u0004M?|\u0004\r\u0004]?v3";
        objectArray[18] = "MF\u001b^iAFI\n\u0011\u0014YUN\u0003X";
        objectArray[19] = "x6<_m\bt2`Wi\u000e4\u0004+Bm\u000et0=";
        objectArray[20] = "#@\u0015k\bh/DIc\fnoT\u0013k\u0010toc\u0002v\bb3c\u000bm\u001fl\u0011N\u0014";
        objectArray[21] = "/)\u0014\u000f\u0016\u0018$&\u0005@z\u001b*$\u0007\u000fV";
        objectArray[22] = "<G-3,; ]/o6/0^d~2'6[>3?>:\u001b,x?:&G/33!7@&xp\u0003<Q?q;";
        objectArray[23] = "\u000fE6Oy8\u0013_4\u0013c,\u0003\\\u007f\u0002d?\u0005\u0019\"\u0004\u007f9\tY6OI\"\u000f[4\u0000e\u001e\u0005C%\be*";
        objectArray[24] = "?%\u0010vE\r4*\u00019-\r:%\u0012";
        objectArray[25] = Float.TYPE;
        AutoHole.g[25] = "java/lang/Float";
        objectArray[26] = "l1\u000e\u001a\bNp+\fF\u0012Z`(GW\u0016Rf-\u001d\u001a\u001bKjm\u000fQ\u001bOv1\f\u001a\u0017Tg6\u0005QTvl'\u001cX\u001fxb7\fS\u0015Iz";
        objectArray[27] = "\u0016M\rB|\u001d?t\u0011X~A%`\u0001[5P\"s\u0007\u001ehV9u\u000b^|\u001d\u001ed\u0016Dr]*:";
        objectArray[28] = ",4\u00196\u001cf0.\u001bj\u0006r -P{\u0001a&h\r}\u001ag*(\u00196 f.$\u001bj=v72\u0017v\t";
        objectArray[29] = "O~U}\u00195O~B!\u0015:U5B?\u0015/RD\u0016gB";
        objectArray[30] = "0+SB\u0007\u001b0+D\u001e\u000b\u0014*`D\u0000\u000b\u0001-\u0011\u0015_YJ";
        objectArray[31] = "-\u0006Q\u007fl{1\u001cS#vo!\u001f\u00182rg'\u001aB\u007fwc2\u0018\u0018\u0010";
        objectArray[32] = "H3;5)hH3,i%gRx,w%rU\t}/w";
        objectArray[33] = Double.TYPE;
        AutoHole.g[33] = "java/lang/Double";
        objectArray[34] = "LM@]!\u0003LMW\u0001-\fV\u0006W\u001f-\u0019Qw\u0007B|";
        objectArray[35] = "<\u000e\u001bR\nf\"\u0006\u0001\u001dmg3\u001d\fGKa";
        objectArray[36] = "x_k?wZfWqp\u0015FaJ";
        objectArray[37] = "\u0003c\b\u000b\u000e \u001fy\nW\u00144\u000fzAF\u0010<\t\u007f\u001b\u000b\u001d%\u0005?\u001aQ\u00159\u001f?8J\u000e9\bD\u001bL\u0010&";
        objectArray[38] = "rUz,\u001bArUmp\u0017Nh\u001emn\u0017[oo<1N\u001a";
        objectArray[39] = "A-\u000b).r]7\tu4fM4Bd0nK1\u0018)=wGq+k3eO3\u001f";
        objectArray[40] = "VX\u001d\u0007J0M\t\u0019^47X\u0015D\tX\u0005\u000fU\u0019W\tRQ\u0002X\u000fW0SSB\u00054";
        objectArray[41] = "x4Zwv09bMrOq+xm-&nF;K$vx |\\z/\n9jO.3a'k\u0012J";
        objectArray[42] = "c\rRB(rb\u0002\fYM!2\u001f3E12>\u0005\u0007SM\"9\u0013\u0019\u00181 9\u0019\u000f(";
        objectArray[43] = "\u001aWz\u0000#>\u0007TsZA\n<.[q\u001dA\u001aWz\u0000#>\u0007TsZ";
        objectArray[44] = "\u0011<\u001059\f\u0016(\u0000:\u0004\u02a6(#F4zQC.\u0012/4";
        objectArray[45] = "x\u0002;wR\u0002{\u0013cq\"\u0004p\u0003jlN6$G01\"\u0004`Nv{A\u0007q\u0016p\u000bD\u0003|Czh[\u0011&\u0001\n";
        objectArray[46] = "/ \u0012\u000b=t)}\u001f\u0017Edye|\u0012!vy\u0019H\u0003?`l|D\u001b=7\u0014";
        objectArray[47] = "V0H'fpR8\u0004t\u0014 \\/\\%},e!\\5yJ\u0000*Zv/0C-Zw\u0014";
        objectArray[48] = ":X\u0005kl(}T\u000ew\u0013v>^\u0019gop83\u0004knq0]X?uhB";
        objectArray[49] = "7$s{\u0017A1y~go\u01da\f&!iQ\u0005ve&iP>ss.o\u0013Umrs\u000b";
        objectArray[50] = "3FHt-i4RX{\u0010\u03ed\n\f[q!7f\u000fFloT";
        objectArray[51] = "'8+%o\u001c<i/|\u0011\u001b)ur+}){2+| ~!t#0a\u001d\"e{6\u0011";
        objectArray[52] = "(7\f\u0005Km*f\u0016\u000f(j! \u0010\u0003DXpbMY\u0018\u000f)!A\u0018Xl*0\u0019\u001e(";
        objectArray[53] = "6a:K\tf6gbNk\u04bc\u0007i8\u001a\u0001bai>B\u0004";
        objectArray[54] = "\u0013OH\u0003|@\u0015\u0012E\u001f\u0004\u053e(M\u001a\u0011:\u0004R\u000e\u001d\u0011;?";
        objectArray[55] = "n6o3g5f9*6\u001a\u0017\u0005\u0012V\u0017\u001ak!6o0uc.sj";
        objectArray[56] = "@\u00050!H(FX==0\u038c{\u0007b3\u000el\u0001De3\u000fW";
        objectArray[57] = "w\u000ey1N\"s\u00065b<fs\u0012t3{v\u001aMk<\u0002#`\u000el<\u0003\u0018w\u000ey1N\"s\u00065b<";
        objectArray[58] = "\b\u0012\\\u0013.\rT\u001a[\u001f\u0016\u02288\u0019A\f(\u0006BZF\f)";
        objectArray[59] = "NK\u0016S\u0003JD\u001fXR?CMIDuXDAAIXVDAHN3\u000eF^QU\\\u0006I\u001bT(XDF\u0010]\u0019\u000b@\u0005P/W]R\\\\DI\\\u000f8";
        objectArray[60] = "p@i*]\u0016wTy%`BI\u0000\u007f*\u0004Sq\u000f}t_+yMd(\u0018\u0013vO:s`";
        objectArray[61] = "\u0000]\f\u0001X|\u0007I\u001c\u000ee\u04849BZ\u0000\u001b!RO\u000e\u001bU";
        objectArray[62] = "PUJq\u0005\u0010P\u0006A\u0013\u001a\tR\u000bK~f\u0011S\tKo\r\u000fRT/";
        objectArray[63] = "]y\u0015MdjB1\u001aY\u000b5Y$\u0013OU2Y>\u00173k\"Fy\nK38R~z";
        objectArray[64] = "\u001aSVPS1\u0018S\\Fc$\u0012QA^)7\u001b\\E!\n2\u0011\nM\u0019\b&\u0012L";
        objectArray[65] = "M*0\u0003j\u0012N;h\u0005\u001a\u0014E+a\u0018v&\u0011o;B\u001a\u0014Uf}\u000fy\u0017D>{\u007f|\u0013Ikq\u001cc\u0001\u0013)\u0001";
        objectArray[66] = "ypE@\"n~dUO\u001f\u01c1@:VE.0,9KX`S";
        objectArray[67] = "3\u0010Gg,fa\u001bDqL7XKV\u007f|ii\u0018R<<\u001b3[S1>*`_\u0010qL";
        objectArray[68] = "W$39sIBf'8\u0018\u01692y1|yIP{`fs*\t\u007f8>#PJx8?\u0018";
        objectArray[69] = "k{w;/Pa/9:\u0013Yhc\u000f<oCknI`q@;$3#v@:\u001f65~Fyt(4#\"";
        objectArray[70] = "6@}A\u001a6lTb]$41P}Wsco\u0007%;GkiTgY\\:m\r";
        objectArray[71] = "\u0004\u001f\u0011\u0010qDEI\u0006\u0015H\u0005WS&J!\u001asI\u0005u!\u0002Z/VD&GHI\u0011Sx\u001e:P\u0007@,\u0002QN\u0006\u001dH";
        objectArray[72] = "j&n\u0004\u0013H6ru\u001da@`3ob\u000b^w(k\u0007\u0007Fu\u007f\u0013";
        objectArray[73] = "1x\u0010U^[;,^TbS2sON\u001eD%GCI\u001eH9sU5\u0000\u00189$IQ\u0007V0`.J\fD;`ET\r\u0019_";
        objectArray[74] = "Gu!\u0015\u001f\u001a\u001b!:\fm\u0014Ik\u001a\u001e\u001d\b +>\u0011SOZh9\u0011Rt";
        objectArray[75] = "tM20K\u0005(\u00134.-U$VD1VF.O@+D^\u0011Ph'@A2*1|U\u0007p\u0010p*B\u0002I";
        objectArray[76] = ",\u001d\u001e3K\u00079_\n2 \u0500I@\u001cvA\u0007+BMlKdrF\u00154\u001b\u001e1A\u00155 ";
        objectArray[77] = "A\u001fXy9\u0002@\u0010\u0006b\\Q\u0010\r:i;@\u001c\u001d\u000fi\\\u0003\u0017\u001f\u0007r\"_M\u0018\t\u0013";
        objectArray[78] = "[9U\u001e\"yY-VXI?[\"OLI+J<YY,'R>\u000e";
        objectArray[79] = "\fP.\u0006}c\u0013\u0018!\u0012\u0012,\u0005\u000e<\u0015U<l\n8\u0003(\"\u0014R\"\u0017/R\fP.\u0006}c\u0013\u0018!\u0012\u0012";
        objectArray[80] = "ODR<{<\u0013\u001eU2\u001a-\u001fRd#{'\u001bTM\u0013s8\u0013R[?wBOI\u0001%|}\u0013\u0017\u0007;\u001a";
        objectArray[81] = "lo}\u00190Hk{m\u0016\r\u0182Ur,\u00194\u001blb\u007fO6u";
        objectArray[82] = "]]?lljZI/cQ\u0425dBim/7\u000fO=va";
        objectArray[83] = "ayM\u0003,[a*Fa.^P/G\u000e+H`H\u0013\u0003-\u001b72P\u0004-\u001a\f";
        objectArray[84] = "E1\r$1+\u0005*[=[%P2?;;'G#d:!;G\u007fT1f$TN\u0004: pM6\\ 4w=6\u000f%>5\u0002q\u0003.\"J";
        objectArray[85] = "-I\u0011_O{*]\u0001Pr\u0413\u0014\u0003\u0002ZC%x\u0000\u001fG\rFkW\u0017]\u000e-uVJ9";
        objectArray[86] = "^^y\u001d'r\u001f\bn\u0018\u001e)\u001b'j\\\u007f6\rn:B|v[\u0014yE|w`";
        objectArray[87] = "(o7Eh}/{'JU\u04d5\u0011}!\u001b+.)mb\u00135";
        Object[] objectArray2 = objectArray;
        objectArray[88] = "\u0016\u0015\u001ac{\"\u0000D\u001azK9\u0007~\u001an/&R\u0012@z0:";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoHole.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoHole.f[n] = clazz = Class.forName(g[n]);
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
        Field field = AutoHole.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoHole.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoHole.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoHole.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoHole.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoHole.o(clazz3, string2, clazz2)) != null) {
                    AutoHole.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoHole.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoHole.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoHole.D(1189830774559576L, 0L);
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
        Method method = AutoHole.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoHole.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoHole.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = AutoHole.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoHole.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoHole.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoHole.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoHole.D(1189830774559576L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoHole.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoHole.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoHole.D(1189830774559576L, 0L);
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
            if (c == '\u00c3' || c == '\u00a3' || c == '\u00a5' || c == '\u00d5') {
                field = AutoHole.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoHole.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoHole.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoHole" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoHole.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoHole.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

