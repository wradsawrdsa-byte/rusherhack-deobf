/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_12195;
import net.minecraft.class_12197;
import net.minecraft.class_12206;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1452;
import net.minecraft.class_1495;
import net.minecraft.class_1496;
import net.minecraft.class_1500;
import net.minecraft.class_1501;
import net.minecraft.class_151;
import net.minecraft.class_1588;
import net.minecraft.class_1690;
import net.minecraft.class_1695;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_2383;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2587;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_7689;
import org.rusherhack.client.GlobalsImpl7;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoMount
extends ToggleableModule {
    private final BooleanSetting field160;
    private final BooleanSetting field247;
    private final BooleanSetting field107;
    private final BooleanSetting field569;
    private final BooleanSetting field463;
    private final BooleanSetting method9;
    private final BooleanSetting string51;
    private final BooleanSetting field468;
    private final NumberSetting<Integer> field23;
    private final NullSetting method33;
    private class_2587 field536;
    private final NumberSetting<Float> field179;
    private class_1297 field300;
    private final BooleanSetting b;
    private final Timer invoke24;
    private final BooleanSetting field576;
    private static final long a;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    private boolean decrypt8(class_2338 object) {
        double d;
        block15: {
            block16: {
                long l = a ^ 0x7896D35945ECL;
                AutoMount module_B1E881 = object2;
                Object object2 = object;
                object = module_B1E881;
                object2 = class_243.method_24955((class_2382)object2);
                int n = RusherhackImpl33.field535();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        double d2 = Math.abs(Globals.mc.field_1724.method_23317() - ((class_243)object2).method_10216()) - 3.0;
                                        d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                                        if (n == 0) break block15;
                                        if (d <= 0) {
                                        }
                                        break block16;
                                    }
                                    catch (class_151 class_1512) {
                                        throw AutoMount.a(class_1512);
                                    }
                                    double d3 = Math.abs(Globals.mc.field_1724.method_23318() - ((class_243)object2).method_10214()) - 2.0;
                                    d = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                                    if (n == 0) break block15;
                                }
                                catch (class_151 class_1513) {
                                    throw AutoMount.a(class_1513);
                                }
                                if (d <= 0) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1514) {
                                throw AutoMount.a(class_1514);
                            }
                            double d4 = Math.abs(Globals.mc.field_1724.method_23321() - ((class_243)object2).method_10215()) - 3.0;
                            d = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                            if (n == 0) break block15;
                        }
                        catch (class_151 class_1515) {
                            throw AutoMount.a(class_1515);
                        }
                        if (d <= 0) {
                        }
                        break block16;
                    }
                    catch (class_151 class_1516) {
                        throw AutoMount.a(class_1516);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1517) {
                    throw AutoMount.a(class_1517);
                }
            }
            d = 0.0;
        }
        return (boolean)d;
    }

// [decompilation] body replaced: obfuscated control flow
    private void invoke73() {

    }
    private boolean method21(class_2338 object, class_2350 class_23502) {
        boolean bl;
        block11: {
            block12: {
                boolean bl2;
                block9: {
                    long l = a ^ 0x17C2294BE5FEL;
                    int n = RusherhackImpl33.field535();
                    AutoMount module_B1E881 = object2;
                    Object object2 = object;
                    object = module_B1E881;
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl2 = ((AutoMount)object).decrypt8((class_2338)object2);
                                        if (n == 0) break block9;
                                        if (!bl2) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw AutoMount.a(class_1512);
                                    }
                                    bl = ((AutoMount)object).decrypt8(((class_2338)object2).method_10093(class_23502.method_10153()));
                                    if (n == 0) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw AutoMount.a(class_1513);
                                }
                                if (!bl) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw AutoMount.a(class_1514);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1515) {
                        throw AutoMount.a(class_1515);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    private boolean invoke113(class_2680 class_26802, class_2338 object, class_2350 class_23502) {
        Object object2;
        block11: {
            block12: {
                Object object3;
                block9: {
                    long l = a ^ 0x6A279FD42ED4L;
                    AutoMount module_B1E881 = object4;
                    Object object4 = object;
                    object = module_B1E881;
                    object4 = ((class_2338)object4).method_10084();
                    int n = RusherhackImpl33.field192();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        object3 = AutoMount.e("B", (Object)object, (Object)class_26802, (Object)object4, (long)8464226088191478154L, (long)l);
                                        if (n != 0) break block9;
                                        if (object3 == null) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw AutoMount.a(class_1512);
                                    }
                                    object2 = AutoMount.e("B", (Object)object, (Object)class_26802, (Object)((class_2338)object4).method_10093(class_23502.method_10153()), (long)8464226088191478154L, (long)l);
                                    if (n != 0) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw AutoMount.a(class_1513);
                                }
                                if (object2 == null) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw AutoMount.a(class_1514);
                            }
                        }
                        object3 = true;
                    }
                    catch (class_151 class_1515) {
                        throw AutoMount.a(class_1515);
                    }
                }
                return (boolean)object3;
            }
            object2 = false;
        }
        return (boolean)object2;
    }

    private boolean field566(class_2587 object) {
        float f;
        block49: {
            block50: {
                Object object2;
                Object object3;
                int n;
                block47: {
                    block48: {
                        block45: {
                            class_2350 class_23502;
                            class_2680 class_26802;
                            block46: {
                                boolean bl;
                                block43: {
                                    block41: {
                                        block42: {
                                            block40: {
                                                boolean bl2;
                                                block38: {
                                                    Object object4;
                                                    block36: {
                                                        block37: {
                                                            long l = a ^ 0x55B9FD0CDE53L;
                                                            n = RusherhackImpl33.field535();
                                                            AutoMount module_B1E881 = object3;
                                                            object3 = object;
                                                            object = module_B1E881;
                                                            try {
                                                                try {
                                                                    object4 = object3;
                                                                    if (n == 0) break block36;
                                                                    if (object4 == null) {
                                                                    }
                                                                    break block37;
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw AutoMount.a(class_1512);
                                                                }
                                                                return (3 >> 2) != 0;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw AutoMount.a(class_1513);
                                                            }
                                                        }
                                                        object4 = Globals.mc.field_1687.method_75728().method_75697(class_12206.field_63756, (class_2338)((Object)((class_12197)((Object)((class_2586)object3).method_11016()))));
                                                    }
                                                    object2 = (class_12195)object4;
                                                    try {
                                                        block39: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        bl2 = ((class_12195)object2).comp_5138();
                                                                        if (n == 0) break block38;
                                                                        if (!bl2) {
                                                                        }
                                                                        break block39;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw AutoMount.a(class_1514);
                                                                    }
                                                                    bl2 = ((class_12195)object2).comp_5136().method_75646(Globals.mc.field_1687);
                                                                    if (n == 0) break block38;
                                                                }
                                                                catch (class_151 class_1515) {
                                                                    throw AutoMount.a(class_1515);
                                                                }
                                                                if (bl2) break block40;
                                                            }
                                                            catch (class_151 class_1516) {
                                                                throw AutoMount.a(class_1516);
                                                            }
                                                        }
                                                        bl2 = false;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw AutoMount.a(class_1517);
                                                    }
                                                }
                                                return bl2;
                                            }
                                            object2 = ((class_2586)object3).method_11016();
                                            class_26802 = Globals.mc.field_1687.method_8320((class_2338)object2);
                                            class_23502 = (class_2350)class_26802.method_11654(class_2383.field_11177);
                                            try {
                                                try {
                                                    bl = ((class_2586)object3).method_11015();
                                                    if (n == 0) break block41;
                                                    if (bl) {
                                                    }
                                                    break block42;
                                                }
                                                catch (class_151 class_1518) {
                                                    throw AutoMount.a(class_1518);
                                                }
                                                return (3 & 4) != 0;
                                            }
                                            catch (class_151 class_1519) {
                                                throw AutoMount.a(class_1519);
                                            }
                                        }
                                        bl = ((AutoMount)object).method21((class_2338)object2, (class_2350)((Object)((class_2338)((Object)class_23502))));
                                    }
                                    try {
                                        block44: {
                                            try {
                                                try {
                                                    try {
                                                        if (n == 0) break block43;
                                                        if (bl) {
                                                        }
                                                        break block44;
                                                    }
                                                    catch (class_151 class_15110) {
                                                        throw AutoMount.a(class_15110);
                                                    }
                                                    float f2 = GlobalsImpl12.field435((class_2382)object2) - ((Float)((AutoMount)object).field179.getValue()).floatValue();
                                                    f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                                                    if (n == 0) break block45;
                                                }
                                                catch (class_151 class_15111) {
                                                    throw AutoMount.a(class_15111);
                                                }
                                                if (f <= 0) break block46;
                                            }
                                            catch (class_151 class_15112) {
                                                throw AutoMount.a(class_15112);
                                            }
                                        }
                                        bl = false;
                                    }
                                    catch (class_151 class_15113) {
                                        throw AutoMount.a(class_15113);
                                    }
                                }
                                return bl;
                            }
                            f = (float)((AutoMount)object).invoke113(class_26802, (class_2338)object2, (class_2350)((Object)((class_2680)((Object)((class_2338)((Object)class_23502))))));
                        }
                        try {
                            try {
                                if (n == 0) break block47;
                                if (f != false) {
                                }
                                break block48;
                            }
                            catch (class_151 class_15114) {
                                throw AutoMount.a(class_15114);
                            }
                            return (3 >> 2) != 0;
                        }
                        catch (class_151 class_15115) {
                            throw AutoMount.a(class_15115);
                        }
                    }
                    f = (float)Globals.mc.field_1724.method_68878();
                }
                try {
                    if (n == 0) break block49;
                    if (f == false) {
                    }
                    break block50;
                }
                catch (class_151 class_15116) {
                    throw AutoMount.a(class_15116);
                }
                object3 = class_243.method_24955((class_2382)object2);
                return Globals.mc.field_1687.method_18467(class_1588.class, (class_238)((Object)((Class)((Object)new class_238(((class_243)object3).method_10216() - 8.0, ((class_243)object3).method_10214() - 5.0, ((class_243)object3).method_10215() - 8.0, ((class_243)object3).method_10216() + 8.0, ((class_243)object3).method_10214() + 5.0, ((class_243)object3).method_10215() + 8.0))))).isEmpty();
            }
            f = 1.0f;
        }
        return (boolean)f;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean method15(class_1297 object) {
        boolean bl;
        int n;
        block76: {
            block77: {
                block74: {
                    block62: {
                        block63: {
                            boolean bl2;
                            block71: {
                                block69: {
                                    block70: {
                                        boolean bl3;
                                        block66: {
                                            block64: {
                                                class_1496 class_14962;
                                                block65: {
                                                    block60: {
                                                        long l = a ^ 0x11554E21C5C4L;
                                                        n = RusherhackImpl33.field535();
                                                        AutoMount module_B1E881 = object2;
                                                        Object object2 = object;
                                                        object = module_B1E881;
                                                        try {
                                                            try {
                                                                bl = ((IMixinEntity)object2).invokeCanAddPassenger(Globals.mc.field_1724);
                                                                if (n == 0) break block60;
                                                                if (!bl) {
                                                                    return (2 & 5) != 0;
                                                                }
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw AutoMount.a(class_1512);
                                                            }
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw AutoMount.a(class_1513);
                                                        }
                                                        bl = object2 instanceof class_1496;
                                                    }
                                                    try {
                                                        if (n == 0) break block62;
                                                        if (!bl) break block63;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw AutoMount.a(class_1514);
                                                    }
                                                    class_14962 = (class_1496)object2;
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    bl3 = (Boolean)((AutoMount)object).field576.getValue();
                                                                    if (n == 0) break block64;
                                                                    if (!bl3) break block65;
                                                                }
                                                                catch (class_151 class_1515) {
                                                                    throw AutoMount.a(class_1515);
                                                                }
                                                                bl3 = class_14962.method_6727();
                                                                if (n == 0) break block64;
                                                            }
                                                            catch (class_151 class_1516) {
                                                                throw AutoMount.a(class_1516);
                                                            }
                                                            if (!bl3) {
                                                                return (3 & 4) != 0;
                                                            }
                                                        }
                                                        catch (class_151 class_1517) {
                                                            throw AutoMount.a(class_1517);
                                                        }
                                                    }
                                                    catch (class_151 class_1518) {
                                                        throw AutoMount.a(class_1518);
                                                    }
                                                }
                                                bl3 = class_14962.method_6109();
                                            }
                                            try {
                                                try {
                                                    if (n == 0) break block66;
                                                    if (bl3) {
                                                        return (3 & 4) != 0;
                                                    }
                                                }
                                                catch (class_151 class_1519) {
                                                    throw AutoMount.a(class_1519);
                                                }
                                            }
                                            catch (class_151 class_15110) {
                                                throw AutoMount.a(class_15110);
                                            }
                                            bl3 = object2 instanceof class_1495;
                                        }
                                        try {
                                            block68: {
                                                try {
                                                    try {
                                                        try {
                                                            if (n == 0) return bl3;
                                                            if (bl3) break block68;
                                                        }
                                                        catch (class_151 class_15111) {
                                                            throw AutoMount.a(class_15111);
                                                        }
                                                        bl2 = object2 instanceof class_1500;
                                                        if (n == 0) break block69;
                                                    }
                                                    catch (class_151 class_15112) {
                                                        throw AutoMount.a(class_15112);
                                                    }
                                                    if (!bl2) break block70;
                                                }
                                                catch (class_151 class_15113) {
                                                    throw AutoMount.a(class_15113);
                                                }
                                            }
                                            bl3 = (Boolean)((AutoMount)object).b.getValue();
                                            return bl3;
                                        }
                                        catch (class_151 class_15114) {
                                            throw AutoMount.a(class_15114);
                                        }
                                    }
                                    bl2 = object2 instanceof class_1501;
                                }
                                try {
                                    try {
                                        if (n == 0) break block71;
                                        if (bl2) {
                                            return (Boolean)((AutoMount)object).method9.getValue();
                                        }
                                    }
                                    catch (class_151 class_15115) {
                                        throw AutoMount.a(class_15115);
                                    }
                                }
                                catch (class_151 class_15116) {
                                    throw AutoMount.a(class_15116);
                                }
                                bl2 = object2 instanceof class_7689;
                            }
                            try {
                                try {
                                    if (n == 0) return bl2;
                                    if (bl2) {
                                        return (Boolean)((AutoMount)object).field468.getValue();
                                    }
                                }
                                catch (class_151 class_15117) {
                                    throw AutoMount.a(class_15117);
                                }
                            }
                            catch (class_151 class_15118) {
                                throw AutoMount.a(class_15118);
                            }
                            bl2 = (Boolean)((AutoMount)object).field569.getValue();
                            return bl2;
                        }
                        bl = object2 instanceof class_1690;
                    }
                    try {
                        try {
                            if (n == 0) break block74;
                            if (bl) {
                                return (Boolean)((AutoMount)object).field107.getValue();
                            }
                        }
                        catch (class_151 class_15119) {
                            throw AutoMount.a(class_15119);
                        }
                    }
                    catch (class_151 class_15120) {
                        throw AutoMount.a(class_15120);
                    }
                    bl = object2 instanceof class_1695;
                }
                try {
                    if (n == 0) break block76;
                    if (!bl) break block77;
                }
                catch (class_151 class_15121) {
                    throw AutoMount.a(class_15121);
                }
                class_1695 class_16952 = (class_1695)object2;
                try {
                    try {
                        boolean bl4;
                        try {
                            try {
                                bl4 = class_16952.method_64272();
                                if (n == 0) return bl4;
                                if (!bl4) return false;
                            }
                            catch (class_151 class_15122) {
                                throw AutoMount.a(class_15122);
                            }
                            bl4 = (Boolean)((AutoMount)object).field160.getValue();
                            if (n == 0) return bl4;
                        }
                        catch (class_151 class_15123) {
                            throw AutoMount.a(class_15123);
                        }
                        if (!bl4) return false;
                        return 5 >> 2 != 0;
                    }
                    catch (class_151 class_15124) {
                        throw AutoMount.a(class_15124);
                    }
                }
                catch (class_151 class_15125) {
                    throw AutoMount.a(class_15125);
                }
            }
            bl = object2 instanceof class_1452;
        }
        try {
            if (n == 0) return bl;
            if (!bl) return false;
        }
        catch (class_151 class_15126) {
            throw AutoMount.a(class_15126);
        }
        class_1452 class_14522 = (class_1452)object2;
        try {
            try {
                bl = class_14522.method_66672();
                if (n == 0) return bl;
                if (!bl) return false;
                return (Boolean)((AutoMount)object).field247.getValue();
            }
            catch (class_151 class_15127) {
                throw AutoMount.a(class_15127);
            }
        }
        catch (class_151 class_15128) {
            throw AutoMount.a(class_15128);
        }
    }

    public AutoMount() {
        super("AutoMount", RenderImpl7.field245("Qjdp}~dvs~|si?}peqd?uqdvdvul"), ModuleCategory.MISC);
        long l = a ^ 0x68E7E7F92D4DL;
        AutoMount module_B1E881 = this;
        long unused0 = 0x22A323157C83BE0L ^ l;
        long unused1 = 0x260E71ACD06059DEL ^ l;
        AutoMount module_B1E8812 = this;
        long unused2 = 0x787C6AF0F53F7937L ^ l;
        module_B1E881.method33 = new NullSetting("F[`]wNa");
        AutoMount module_B1E8813 = this;
        long unused3 = 0x47F6075DFC015651L ^ l;
        module_B1E8812.field569 = new BooleanSetting(RenderImpl7.field245("Xpblul"), 5 >> 2);
        AutoMount module_B1E8814 = this;
        long unused4 = 0x2A033E4637606FE1L ^ l;
        module_B1E881.b = new BooleanSetting("Donkeys", (3 & 5) != 0);
        AutoMount module_B1E8815 = this;
        long unused5 = 0x62B6E835C05BDE46L ^ l;
        module_B1E881.method9 = new BooleanSetting(RenderImpl7.field245("\\sqrql"), 5 >> 2);
        AutoMount module_B1E8816 = this;
        long unused6 = 0x4768F91A10CB50DCL ^ l;
        module_B1E881.field468 = new BooleanSetting("ysWwVa", (4 ^ 5) != 0);
        AutoMount module_B1E8817 = this;
        long unused7 = 0x3F1CB1599BF03EE1L ^ l;
        module_B1E881.field107 = new BooleanSetting(RenderImpl7.field245("<enc:458c58e3>"), (2 ^ 3) != 0);
        AutoMount module_B1E8818 = this;
        long unused8 = 0x44A5B7A3621D68F2L ^ l;
        module_B1E881.field160 = new BooleanSetting("_S|_q[`Na", 3 >> 1);
        AutoMount module_B1E8819 = this;
        long unused9 = 0x5379DEE8E2475871L ^ l;
        module_B1E881.field247 = new BooleanSetting(RenderImpl7.field245("@vwl"), 5 >> 2);
        AutoMount module_B1E88110 = this;
        long unused10 = 0x4447C411CF667140L ^ l;
        module_B1E881.string51 = new BooleanSetting("xw^a", (3 & 4) != 0);
        AutoMount module_B1E88111 = this;
        long unused11 = 0x3592D40454D9C2F2L ^ l;
        module_B1E881.field179 = new NumberSetting<Float>(RenderImpl7.field245("Mqqwz"), Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        AutoMount module_B1E88112 = this;
        long unused12 = 0x3C1A196D4AB8155L ^ l;
        module_B1E881.field23 = new NumberSetting<Integer>("V_~[k", 3 >> 2, 3 ^ 3, (int)20);
        AutoMount module_B1E88113 = this;
        long unused13 = 0x1D8D94D5307C75D2L ^ l;
        module_B1E881.field576 = new BooleanSetting(RenderImpl7.field245("Kqru{"), (3 & 5) != 0);
        AutoMount module_B1E88114 = this;
        long unused14 = 0x66B1A26CE291454FL ^ l;
        module_B1E881.field463 = new BooleanSetting("h}NsNw", (4 ^ 5) != 0);
        AutoMount module_B1E88115 = this;
        module_B1E881.invoke24 = new Timer();
        Setting[] settingArray = new Setting[7];
        settingArray[3 >> 2] = this.field569;
        settingArray[3 & 5] = this.b;
        settingArray[2] = this.method9;
        settingArray[3] = this.field107;
        settingArray[4] = this.field160;
        settingArray[5] = this.field247;
        settingArray[6] = this.string51;
        module_B1E881.method33.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5];
        settingArray2[3 ^ 3] = this.method33;
        settingArray2[5 >> 2] = this.field179;
        settingArray2[2] = this.field23;
        settingArray2[3] = this.field576;
        settingArray2[4] = this.field463;
        this.registerSettings(settingArray2);
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void string106(EventUpdate var1_1) {

    }
    private boolean field53() {
        int n;
        AutoMount module_B1E881;
        block45: {
            class_1297 class_12972;
            int n2;
            block43: {
                block44: {
                    AutoMount module_B1E8812;
                    block39: {
                        block40: {
                            block41: {
                                long l = a ^ 0x18A677B6D1CL;
                                n2 = RusherhackImpl33.field535();
                                module_B1E881 = object2;
                                try {
                                    AutoMount module_B1E8813;
                                    block42: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    class_12972 = module_B1E881.field300;
                                                                    if (n2 == 0) break block39;
                                                                    if (class_12972 == null) break block40;
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw AutoMount.a(class_1512);
                                                                }
                                                                module_B1E8813 = module_B1E881;
                                                                if (n2 == 0) break block41;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw AutoMount.a(class_1513);
                                                            }
                                                            if (module_B1E8813.field300.method_31481()) break block42;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw AutoMount.a(class_1514);
                                                        }
                                                        module_B1E8813 = module_B1E881;
                                                        if (n2 == 0) break block41;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw AutoMount.a(class_1515);
                                                    }
                                                    if (!module_B1E8813.field300.method_5805()) break block42;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw AutoMount.a(class_1516);
                                                }
                                                class_12972 = module_B1E881.field300;
                                                if (n2 == 0) break block39;
                                            }
                                            catch (class_151 class_1517) {
                                                throw AutoMount.a(class_1517);
                                            }
                                            if (!(GlobalsImpl11.string36(class_12972) > ((Float)module_B1E881.field179.getValue()).floatValue())) break block40;
                                        }
                                        catch (class_151 class_1518) {
                                            throw AutoMount.a(class_1518);
                                        }
                                    }
                                    module_B1E8813 = module_B1E881;
                                }
                                catch (class_151 class_1519) {
                                    throw AutoMount.a(class_1519);
                                }
                            }
                            module_B1E8813.field300 = null;
                        }
                        class_12972 = module_B1E881.field300;
                    }
                    try {
                        if (n2 == 0) break block43;
                        if (class_12972 != null) break block44;
                    }
                    catch (class_151 class_15110) {
                        throw AutoMount.a(class_15110);
                    }
                    Iterator<class_1297> iterator = WorldUtils.getEntitiesSorted(Globals.mc.field_1724).iterator();
                    block32: while (true) {
                        if (!iterator.hasNext()) {
                            module_B1E8812 = module_B1E881;
                            break;
                        }
                        Object object = iterator.next();
                        do {
                            Object object2 = object;
                            float f2 = GlobalsImpl11.string36((class_1297)object) - ((Float)module_B1E881.field179.getValue()).floatValue();
                            f2 = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                            if (n2 != 0) {
                                try {
                                    if (f2 > 0) {
                                        module_B1E8812 = module_B1E881;
                                        break block32;
                                    }
                                }
                                catch (class_151 class_15111) {
                                    throw AutoMount.a(class_15111);
                                }
                                f2 = (float)module_B1E881.method15((class_1297)object2);
                            }
                            if (f2 == false) continue block32;
                            object = module_B1E881;
                            module_B1E881.field300 = object2;
                        } while (n2 == 0);
                        break;
                    }
                    try {
                        try {
                            class_12972 = module_B1E8812.field300;
                            if (n2 == 0) break block43;
                            if (class_12972 == null) {
                                return (2 & 5) != 0;
                            }
                        }
                        catch (class_151 class_15112) {
                            throw AutoMount.a(class_15112);
                        }
                    }
                    catch (class_151 class_15113) {
                        throw AutoMount.a(class_15113);
                    }
                }
                class_12972 = module_B1E881.field463.getValue();
            }
            try {
                try {
                    try {
                        try {
                            n = (((Boolean)((Object)class_12972)).booleanValue()) ? 1 : 0;
                            if (n2 == 0) return n != 0;
                            if (n == 0) break block45;
                        }
                        catch (class_151 class_15114) {
                            throw AutoMount.a(class_15114);
                        }
                        RusherHackAPI.getRotationManager().updateRotation(module_B1E881.field300);
                        n = (RusherHackAPI.getRotationManager().isLookingAt(module_B1E881.field300)) ? 1 : 0;
                        if (n2 == 0) return n != 0;
                    }
                    catch (class_151 class_15115) {
                        throw AutoMount.a(class_15115);
                    }
                    if (n == 0) {
                        return (2 ^ 3) != 0;
                    }
                }
                catch (class_151 class_15116) {
                    throw AutoMount.a(class_15116);
                }
            }
            catch (class_151 class_15117) {
                throw AutoMount.a(class_15117);
            }
        }
        GlobalsImpl7.method47(module_B1E881.field300, (class_1268)((Object)((class_1297)((Object)class_1268.field_5808))));
        module_B1E881.invoke24.reset();
        module_B1E881.field300 = null;
        n = 5 >> 2;
        return n != 0;
    }

    private boolean method12(class_2680 class_26802, class_2338 object) {
        Object object2;
        block5: {
            block6: {
                long l = a ^ 0x63802C45E1ABL;
                int n = RusherhackImpl33.field535();
                AutoMount module_B1E881 = object3;
                Object object3 = object;
                object = module_B1E881;
                try {
                    try {
                        object2 = AutoMount.e("B", (Object)class_26802, (Object)AutoMount.e("t", (Object)Globals.mc, (long)-5028653484407418147L, (long)l), (Object)object3, (long)-5043749452717284737L, (long)l);
                        if (n == 0) break block5;
                        if (object2 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw AutoMount.a(class_1512);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1513) {
                    throw AutoMount.a(class_1513);
                }
            }
            object2 = false;
        }
        return (boolean)object2;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xA57;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AutoMount", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            AutoMount.e[n2] = AutoMount.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoMount.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoMount" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2748;
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AutoMount", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoMount.i[n2] = n3;
        }
        return i[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoMount.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoMount" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (AutoMount.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 60;
            case 1 -> 23;
            case 2 -> 62;
            case 3 -> 61;
            case 4 -> 25;
            case 5 -> 12;
            case 6 -> 39;
            case 7 -> 19;
            case 8 -> 63;
            case 9 -> 1;
            case 10 -> 4;
            case 11 -> 13;
            case 12 -> 11;
            case 13 -> 55;
            case 14 -> 18;
            case 15 -> 36;
            case 16 -> 50;
            case 17 -> 3;
            case 18 -> 32;
            case 19 -> 22;
            case 20 -> 7;
            case 21 -> 53;
            case 22 -> 49;
            case 23 -> 17;
            case 24 -> 26;
            case 25 -> 56;
            case 26 -> 29;
            case 27 -> 40;
            case 28 -> 45;
            case 29 -> 54;
            case 30 -> 34;
            case 31 -> 8;
            case 32 -> 48;
            case 33 -> 38;
            case 34 -> 46;
            case 35 -> 41;
            case 36 -> 30;
            case 37 -> 21;
            case 38 -> 37;
            case 39 -> 31;
            case 40 -> 52;
            case 41 -> 27;
            case 42 -> 15;
            case 43 -> 0;
            case 44 -> 20;
            case 45 -> 47;
            case 46 -> 28;
            case 47 -> 33;
            case 48 -> 10;
            case 49 -> 5;
            case 50 -> 51;
            case 51 -> 9;
            case 52 -> 24;
            case 53 -> 59;
            case 54 -> 2;
            case 55 -> 43;
            case 56 -> 57;
            case 57 -> 6;
            case 58 -> 35;
            case 59 -> 58;
            case 60 -> 42;
            case 61 -> 14;
            case 62 -> 16;
            default -> 44;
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
        AutoMount.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "}\u0015Z\bG\u0011}\u0015MTK\u001eg^MJK\u000b`/\u0019\u0012\u001c";
        objectArray[1] = Double.TYPE;
        AutoMount.l[1] = "java/lang/Double";
        objectArray[2] = "Q\f\u0007_h!M\u0016\u0005\u0003r5]\u0015N\u0012v=[\u0010\u0014_s9N\u0012N\u030d";
        objectArray[3] = Integer.TYPE;
        AutoMount.l[3] = "java/lang/Integer";
        objectArray[4] = "iu\u0014uqBuo\u0016)kVel]8o^ci\u0007ujZvk]\u04b5";
        objectArray[5] = "^k\u0013\u000e`7^k\u0004Rl8D \u0004Ll-CQV\u0015<";
        objectArray[6] = "|v2Z\u0018$|v%\u0006\u0014+f=%\u0018\u0014>aLuEE";
        objectArray[7] = "\u0010\"I$\nI\u001b-XkiD\u000e+";
        objectArray[8] = "[\u00104\u0014\u001eG[\u0010#H\u0012HA[#V\u0012]F*r\u000e@";
        objectArray[9] = "?-\u0004+sa?-\u0013w\u007fn%f\u0013i\u007f{\"\u0017B6&:";
        objectArray[10] = "}\u0019\\\u001a\u0007$a\u0003^F\u001d0q\u0000\u0015W\u00198w\u0005O\u001a\u0014!{E|X\u001a3s\u0007H";
        objectArray[11] = "\u001eI=`\u0012\n\u0002S?<\b\u001e\u0012Pt-\u000f\r\u0014\u0015)+\u0014\u000b\u0018U=`\"\u0010\u001eW?/\u000e,\u0014O.'\u000e\u0018";
        objectArray[12] = "N_\n&\u001f\u0012N_\u001dz\u0013\u001dT\u0014\u001dd\u0013\bSeO<GI";
        objectArray[13] = Boolean.TYPE;
        AutoMount.l[13] = "java/lang/Boolean";
        objectArray[14] = "Li\u0014EK-Ps\u0016\u0019Q9@p]\bU1Fu\u0007EX(J5\u0012\bZ=Ph\u001c\u0019JvFu\u0007\u0002M!\rR>\u0002A1M^\u001d\u001fP,Z";
        objectArray[15] = "\u001fqD'\u0019\u0003\u001fqS{\u0015\f\u0005:Se\u0015\u0019\u0002K\u0001;M]";
        objectArray[16] = "V\fm%\t\u0014J\u0016oy\u0013\u0000Z\u0015$h\u0014\u0013\\Pyn\u000f\u0015P\u0010m%(\u0004M\nce\u001c";
        objectArray[17] = "\u0006n\u0004=q\u0014\ra\u0015r\u0010\u001a\u0006j\u0011(";
        objectArray[18] = "\u0014\u001f\u001f\u0006P\u0012\u0014\u001f\bZ\\\u001d\u000eT\bD\\\b\t%Z\u001c\u0004M";
        objectArray[19] = "\u0006\u0011snrY\r\u001eb!\u001eZ\u0003\u001c`n2";
        objectArray[20] = "-j\u0017\u000b\u000bb-j\u0000W\u0007m7!\u0000I\u0007x0PR\u0013_>";
        objectArray[21] = "[lC\t\u000f\nGvAU\u0015\u001eWu\nD\u0012\rQ0QS\u0014\u0013G0pN\u0010\u001aF";
        objectArray[22] = "u-\u0003\u0011\u0011)u-\u0014M\u001d&of\u0014S\u001d3h\u0017E\nDw";
        objectArray[23] = "vk \u001b<\u001e}d1T[\u001cho1\u001f`";
        objectArray[24] = "l@/TmTpZ-\bw@`Yf\u0019pSf\u001c;\u001fkUj\\/TQTnP-\bLDwF!\u0014x";
        objectArray[25] = Void.TYPE;
        AutoMount.l[25] = "java/lang/Void";
        objectArray[26] = "~[[9\rR`SAvjSqHL,LU";
        objectArray[27] = "+\u0000\u0014\u00110]7\u001a\u0016M*I'\u0019]\\.A!\u001c\u0007\u0011#X-\\\u0000F1\\!\u001f]v\u0010G0\u0013\u0007V-F\t\u0013\u001d^%M6";
        objectArray[28] = "\n@zn2H\u0014H`!PT\u0013U";
        objectArray[29] = "uP\r\u001esQiJ\u000fBiEyIDSmM\u007fL\u001e\u001e`Ts\f8ErL\u007fP\"QbO[r#";
        objectArray[30] = "Y\t(\u0002ZWE\u0013*^@CU\u0010aODKS\u0015;\u0002IR_U:XANEU\u0018CZNR.;EDQ";
        objectArray[31] = "\r|RdQb\u0011fP8Kv\u0001e\u001b)O~\u0007`Ad\u00e9";
        objectArray[32] = "\u0001c16st\u0001c&j\u007f{\u001b(&t\u007fn\u001cYt*(%";
        objectArray[33] = "2\r\"\n3-.\u0017 V)9>\u0014kG-18\u00111\n\u0407";
        objectArray[34] = Float.TYPE;
        AutoMount.l[34] = "java/lang/Float";
        objectArray[35] = "VK},e\u0010]Dlc\r\u0010SK\u007f";
        objectArray[36] = "/5\u0001\u001cto3/\u0003@n{#,HQjs%)\u0012\u001cow0+H@ct$\"\u0014\u001c\u026b";
        objectArray[37] = "a@<x#9jO-7^!yH$~";
        objectArray[38] = "kH{\u0006\u001d\rBqg\u001c\u001fQXew\u001fT@_vqZ\tFDp}\u001a\u001d\rca`\u0000\u0013MW?";
        objectArray[39] = "\u001fPt\u0011u+\u0003JvMo?\u0013I=\\k7\u0015Lg\u0011f.\u0019\fuZf*\u0005Pv\u0011j1\u0014W\u007fZ)\u0013\u001fFfSb\u001d\u0011VvXh,\t";
        objectArray[40] = "D,\u000eZlmX6\f\u0006vyH5G\u0017rqN0\u001dZ\u007fhBp\u000f\u0011\u007fl^,\fZswO+\u0005\u00110UD:\u001c\u0018{";
        objectArray[41] = "oeb\u0006<,F\\~\u001c>p\\Hn\u001fua[[hZ(g@]d\u001a<,gLy\u00002lS\u0012";
        objectArray[42] = "@M\u0011wLB\\W\u0013+VVLTX:QEJ\u0011\u00156SZNQ\u0012w[OLZ\u0006-WXALX\u001aQZB^\u0018={OLZ\u0006-WXA";
        objectArray[43] = "D9sY\u0018iX#q\u0005\u0002}H :\u0014\u0005nNeg\u0012\u001ehB%sY$iG'G\u0012\u001ehB%s";
        objectArray[44] = "\u0011\n@>dv\u0011\nWbhy\u000bAW|hl\f0\u0006#:'";
        objectArray[45] = "Na|$=\u0010Nakx1\u001fT*kf1\nS[:9eI";
        objectArray[46] = "\u0013W,9\u001d\u001c\u0013W;e\u0011\u0013\t\u001c;{\u0011\u0006\u000emj!HE";
        objectArray[47] = "(\u0013b5+#(\u0013ui',2Xuw'95)')tzp";
        objectArray[48] = "M\u0006\u0015\u001aB\u0014M\u0006\u0002FN\u001bWM\u0002XN\u000eP<P\u0006\u001eD\u0014";
        objectArray[49] = "\u0015#G\u0006},\u0015#PZq#\u000fhPDq6\b\u0019\u0002\u001a!|NbPDq6\b\u0019\u0002\u001a!|M";
        objectArray[50] = "@\u000bo\r5B@\u000bxQ9MZ@xO9X]1*\u001ak\u001c";
        objectArray[51] = "b)1akQb)&=g^xb&#gK\u007f\u0013t}4\b9";
        objectArray[52] = "5FeIg\u00045Fr\u0015k\u000b/\rr\u000bk\u001e(|#P<T";
        objectArray[53] = "\u0012@5\nEw\u0019O$E(t\u0015Q\"\u0019\ny\u0014D";
        objectArray[54] = "uj\"uqMuj5)}Bo!57}WhPgi-\u001d.";
        objectArray[55] = "h3$H\u000e\u001dh33\u0014\u0002\u0012rx3\n\u0002\u0007u\tfU[";
        objectArray[56] = "5YMK\u0015\u0018>V\\\u0004x\u0018>KH";
        objectArray[57] = "\u0000\bU5}t\u0000\bBiq{\u001aCBwqn\u001d2\u0013((";
        objectArray[58] = "5q$)1\u00105q3u=\u001f/:3k=\n(Kb4dJ";
        objectArray[59] = "$[\u000b=na$[\u001cabn>\u0010\u001c\u007fb{9aM$6<";
        objectArray[60] = "r'\u001bdi#n=\u00198s7~>R)w?x;\bdY";
        objectArray[61] = "e\u0016Tv>Ce\u0016C*2L\u007f]C42Yx,\u0013ae\u001f";
        objectArray[62] = " BS\u0007O\u0001 BD[C\u000e:\tDEC\u001b=x\u0015\u001a\u001bL-KFZQ7|\u0013\u0017";
        objectArray[63] = "\r-\u0010\u0007x8\r-\u0007[t7\u0017f\u0007Et\"\u0010\u0017R\u001a#";
        objectArray[64] = "sUAC\fIsUV\u001f\u0000Fi\u001eV\u0001\u0000Sno\u0004_W\u0019";
        objectArray[65] = "O(E\u0006\u0018BO(RZ\u0014MUcRD\u0014XR\u0012\u0003\u001dM\u001d";
        objectArray[66] = "iv\u0017aZ\u000biv\u0000=V\u0004s=\u0000#V\u0011tLRv\u0005P";
        objectArray[67] = "\u0007\u0014t\u001d%!\u0004\u0014+\u0018\u001dx\u0001\u0002J\twJ\u0000\u0012m\u0015{~\u0016nj\n,j\u0014V\u007fK~om\u000ev\u0018gp\u0010Po\n,\u0011";
        objectArray[68] = "t\u001cn6p4!An0\u0017\u04a3OY~pf >Yy(jJ2Cl/g%&Xf2\u001742M !(7 Y%M&!q\u001ca2zvtD\u001c";
        objectArray[69] = "\u001a\t \u00166CSQz\u00131sFZ6\u001f.\u001ft\u000eu@yH#\u000eu\u0019y\u0002YY(\u0014-\u0017#";
        objectArray[70] = "/\u001dA\u0017,| J@r$+7C\u0018\u001e\u0016x{\u0013@BAw \u001dE\u000f>+w\u0018\u001dr";
        objectArray[71] = "RN\u0019\u0018&\u007f\u0007\u0013\u0019\u001eAhiHS\u0000+0\u0000L\u0015\u000e3\u0001UL\b\tphQ\n\u0006\u0011A";
        objectArray[72] = "va}`d\u0010\")q2\u0003\u001a&exno(q%)4>\u007fuwd23\u001d6pq6\u0003B3|qnl\u0016{p#\t";
        objectArray[73] = "T\n'K\u0002\u0013S\u001f&\bl\u0015W\n7P\u0000'\u0003Oo\u000eRpG\u0013'U\u001c\u001fS\b-Hl";
        objectArray[74] = "j=s\u000fJey?-\t(ma&&\u0000AaX(&\u0010E\u00077*|WUxk}y\u000f(";
        objectArray[75] = "\u0005P\u000b\\\u0005\u0004\n\u0007\n9\rS\u001d\u000eRU?\u0000XV\t9\rP\u001d\u000b\u000fB\tEZ\t5Y\u000fR\u001b\u000fH\u0007\u0016@Pn";
        objectArray[76] = "#=\u0004p^lv`\u0004v9\u0266\u0018{\n;P/y|\u0014yP";
        objectArray[77] = "!c\r\n\u001bk/b[\u0000p~|`\u000b\u0016\u001cL/\"UNJ\u001b wUK\rd| P\u0013p";
        objectArray[78] = "\u0000D$*_V\u0013V0 n\u0202xWh&^\u0018\u0005\u0012f%\u0017'\u0001\u0010<|QZD\u001e?5n";
        objectArray[79] = "v1-cF\u001fyf,\u0006NHnotj|\u001f)4)?+\\)5,cUKxw\u0013";
        objectArray[80] = "&k=#):'fc|D**r`e\u001c?0bnrDl.(ow?nscf\u001eu=u#~a)jp{\u0003";
        objectArray[81] = "0]w*;..Ipi\u0003>?JY6d2\b_l:j*.6`4s3\"Yt/y.R\u000f#;j.bF{ao)R";
        objectArray[82] = "a)oLjf5ac\u001e\rl1-jBa^fm;\u00186\tb?v\u001e=k!8c\u001a\r4$4cBb`l81%";
        objectArray[83] = "!\u001f&\u001c5&9\u0011xC\u0004\u044cE\u0015n\u0001yx4\u001e|\n>\u001f \u0012`\u0016>d$\u0007'\u0014\u0004..B&\u000e{ryG~s";
        objectArray[84] = "\u007fJ|\u0006\u001e4}\u00116\u000bJJ(\u0017!\bH\u001d\u007fOuS\u001bJ\u007fJ=SMr<I=\\H";
        objectArray[85] = "\u0014\u001d\u0011w?\u0014\u0007\u001fOq]\b\u0011\u0005]x\u001a\u0018xPK+g\u000b\u0007\f\u001c.?v\u0014\u001d\u0011w?\u0014\u0007\u001fOq]";
        objectArray[86] = "EIa}v\u001b\u0013O!)5{\u0467t&~7@L\u0016ey\"D|\u0012~v'\u0016\u001c\b!s1{";
        objectArray[87] = "#\n/\u0006\f\u001e,].c\u0004I;Tv\u000f6\u0019x\n,cPOy\u000el\u001c\f\u0018|V\u0011";
        objectArray[88] = "9H6\u001f\u0013i=]q\u001d)|=K.\u0016~/l\u001ezzL| Cp\u0001HigA";
        objectArray[89] = "\u0002(sA7l\t:x\u0006Px\u0006&a[<JVj9\u0001P,\u0000d;A/pWac<";
        objectArray[90] = "bzNY\u001a\u000f7'N_}\u0437Y\u007fDSFNb{\u0000[\u0014";
        objectArray[91] = "\u007fHM\u001b))p\u001fL~!~g\u0016\u0014\u0012\u0013) MJADj LL\u001b:}q\u000es";
        objectArray[92] = "\u001e]\rX\u0010T\u001dO\u0019]|\u000e\r\\\u0006\u0003\u0010<Y\u0018_YGk\u001e]\rX\u0010T\u001dO\u0019]|";
        objectArray[93] = "2K\bB\u001e}g\u0016\bDy\u014c\tN\u0002HB<2JF@\u0010";
        objectArray[94] = "k_Zu\u0012\u0011~]\u001a(#\u0005wA\u0006)O7%\u0000Xr\u001d`kE\u001c-F\\&\u0007_\"#Qq\u0003\\3\\\r&\u0006\u0004N";
        objectArray[95] = "elg|1\u001301gzV\u0423^imvmRem)~?";
        objectArray[96] = "\u0005\u0015\u00015z\u0000\u0005\u0012Y9\u0010\u0014\u0017\u000b\\#|&CN\u0002y,qCO\\8q\u001dJ\nM>-qCOL?j\u0003\nJRziq";
        objectArray[97] = "\u0012\u007f<oe\u007f\u0012$8s\u0015}\u001b<\u001cwry\u0015\r0otn\u0017--\u0013$yHz+lx.M\"Vqk\"\u001b|9vjb\n@";
        objectArray[98] = "\u000fdk@AZZ9kF&\u04eb40eKZJW7pJ\u0019";
        objectArray[99] = "\u0000&\u0010n\u0001OXgZsd\u01f19d\u00058\bHBfXs\u0001!";
        objectArray[100] = "1N]Z\u000214@X\u00049o=ZD>Sw:\u0014RAB1/M8";
        objectArray[101] = "A\b2\u0011j8\u001fSr\u0002o\u0007\u0013Un\u0006S:A\t;~5lF\bv\u0001i;CP\u000b";
        objectArray[102] = "TUF\u0004ScJAAGkaNRE\u0003\u0006FQBE\u0003\n{P>E\r\u0019aQON\u001f\u0012&6^K\u0013\u0011}K\u0000R\u0001Z\u001c";
        objectArray[103] = "K\u00074:*8_\u001c>'Z2[\u001e$?6\u0000\u000fZ|hfWK\u00074:*8_\u001c>'Z";
        objectArray[104] = "noI\\r\u0013;2IZ\u0015\u01bbU(^Ww\u001d:<E]jm+(P\u001byR(:D\u001e\u0015\\>k\u0001Zj\u0000inY'";
        objectArray[105] = "?\u0019+\u007f3\u001f?O0f\t\u0007)\u001d |u\u0010>),{u\u001c\"\u001d:\u0007r\u0003u\t8?gB'\fAgn\u0011>\u0013<9w\u0003ur";
        objectArray[106] = "nK^7&\rlU\u0006wJ\u000e`Xdm6\bqEYl\u000f\bkMQg0aoOTqr\u001eq[S2J";
        objectArray[107] = "\u000b\u00151\u0017[\b\u000e\u001b4I`P\u0003\n\u0012\u001e\u0010Lj@?MZM\u0015\u001chH\u00020";
        objectArray[108] = ".s\u0002:\"i/~\\eO\u007f.zQ{Oe$mFf2;=\u007f\r\u0007";
        objectArray[109] = "%BW!>r1Y]<Nx5[G$\"Ja\u001f\u001fru\u001d&ZL\u007f\"\"%HXzN`=WE3!t&]XC";
        objectArray[110] = "=\u0012(@.t:\u0017$\u001cp\u001daE4\u001dsqS\u0018sG,\u001dyM8\u001fdrmV2\u0002\u0014bf\u00159\u0017ebaM5}";
        objectArray[111] = "b G.\u0019s:cYtdml<A\u007f#}\u0005>Zt\b~e$\u0005q\u001e\u0013b G.\u0019s:cYtd";
        objectArray[112] = "\t\u007f 0\tc\\\" 6n\u01712( uSp^)-+\f";
        objectArray[113] = "\u001e*&$q\u001eKw&\"\u0016\u01f0%/,.-_\u001e+h&\u007f";
        objectArray[114] = "[\t^XU}\u000fAR\n2w\u000b\r[V^E_I\u0001\b\f\u0012\u001fJ\u0001\u000eWl\b\u001bC1";
        objectArray[115] = ",\u0001\u0010SY@'\u0013\u001b\u0014>T(\u000f\u0002IRf~J^\u001e\u00071t\u0018\\\u0014CN(OYL>";
        objectArray[116] = "8ur\r;H{|6\u000733d)0\n,_V}uRr\r\u00019)\u001a)Cn-2\u001043";
        objectArray[117] = "H\u0010:52\u001a\u001dM:3U\u03a8sW->7\u0014\u001cC64*dBAvt(\u001b\u001e\u0016s,U";
        objectArray[118] = "\u001flP!\r\u0007J1P'j\u0161$iZ+QF\u001fm\u001e#\u0003";
        objectArray[119] = "Ot\u0003\u0019|}\u001b<\u000fK\u001bw\u001fp\u0006\u0017wEK4\\I'\u0012\u000b7\\O~l\u001cf\u001ep";
        objectArray[120] = "\u0011\u00002~\u0003z\u0010\u000fh fi\u0017\u0005/}!y~[7!\n~\u0005Yjj\u0003\u0017\u0011\u00002~\u0003z\u0010\u000fh f";
        objectArray[121] = "\u0010 +*iN\u001b|lb\rK\u001fbts`a\u0010zZ|ar\u0010gh}kE\u0014f\u0013y\u007fX\u0004{brmSC\u001c\"{3\u0010\u0004c~,6Hy";
        objectArray[122] = "X?R\u0016_o[?\r\u0013g0_9i\u0016\u0003\"_E]\u0001\raX:LG\u001882";
        objectArray[123] = "\u0015\u001e||-\u0017AVp.J\u001dE\u001ayr&/\u0011^#,wxQ]#*/\u0006F\fa\u0015";
        objectArray[124] = "lq8=\u001eT\u007f&wpf)WEB@\u001c\u0003'cqx\u000fTh.";
        objectArray[125] = "\u001233q\u0013\u0016\u0017/:1k\u0003O=ga<T\u0011n:\rRRP4r<\bV@ad";
        objectArray[126] = "mstz[=ho}:#(0} jt\u007fo {\u0006\u001a|1-~o\u001dy=q ";
        objectArray[127] = "\r- 8rM\n,`)NC\u0013>j<2E\u0015Sq1+FTkt?.\u0018o";
        objectArray[128] = "R8ur(n\u0007eutO\u00dcib8l7-Xxkp0";
        objectArray[129] = ">hAh\u0018kk5An\u007f\u0515\u0005mKbD*>i\u000fj\u0016";
        objectArray[130] = " ]vcU\r \u0006r\u007f%\u000f)\u001eQyY\u00018\u0003qd~\u0007>\u001eqs%\t6\u0010axT\u0002$\u001b&\u001fG\u001et\u000f p@\u001f4\u001e\u001c";
        objectArray[131] = "SfXNQW\u0006;XH6\u017fh#H\bGC\u0019#OPK)\u00159ZWFF\u0001\"PJ6\u0018\u0003b\u0010HIDTgH5";
        objectArray[132] = "v<%k?d#a%mX\u0294Mo%b%}<d7ib";
        objectArray[133] = "K+A39'\u0011/Qf/\u0016\u0017yC7/z%.\u000ffv\u0016\u0016*\u00012%,\u0019}\u0000W-x\u000eq\u0005,)mIs?nv|\u001bk\u000f'.&\u001el?nxy\u0017s\u0006%(,\fe?";
        objectArray[134] = "\ngD;5%\rbHgkLV0Xfh db\u001995|3/K>s6N9U~0L";
        objectArray[135] = "\t\u000f{-\u001c{\\R{+{\u01f62\nq'@:\t\u000e5/\u0012";
        objectArray[136] = "\u0015\t-\u0017N\u0017@T-\u0011)\u0251.\f'\u001d\u0012V\u0015\bc\u0015@";
        objectArray[137] = "\u000fAt>\\cQ\u001a4-Y\\]\u001c()ea\u000f@sQC>\n@| V<J\u001dM";
        objectArray[138] = "\u0006i`Y\u000f&W`}\u0007v\u007f\u0000sa]\u001aMS69\u000bv+\u00061;G\twQ4c:";
        objectArray[139] = "qY\n~7YoM\r=\u000fGhv\u0007blGu])y\u000fOa@\u001db~DsKZ\u0005>M-\b\u001dzb\u001a(P`";
        objectArray[140] = "\u0000}\u001e\u0016VR\u001ei\u0019UnP\u001az\u001d\u0011\u0003w\u0005j\u001d\u0011\u000fJ\u0004\u0016\t\b\u001eO\u0012y\u001d\u0013\u0014Rbv\u0013\u0001\u0014L\u001f(\n\u0013_-";
        objectArray[141] = ";\u0000fn\u00014cCx4|:8\u001ft.\"=8\u0005pR\u001a2:\u0014p2\u0000m?\u0002\u001d";
        objectArray[142] = "dF=R\u0007m1\u001b=T`\u00e9_M$\u0017Zn \u0011s\u0012\u0002\u0013";
        objectArray[143] = "J!$\u000e\u0018\u001f\\4&\u000bi\u001dT7}\u001f>M\u000ee$Mi\u0003\\5uCP\u001aL;y";
        objectArray[144] = "\u0014%naW\u0016\u00130o\"9\u0010\u0017%~zU\"C`&$\u0004uK2 'D\n\u0017e%\u007f9";
        objectArray[145] = ";g\u000e\u001c3\u0018>{\u0007\\K\rfiZ\f\u001cZ8>\u0002`/]9aSZ \n8";
        objectArray[146] = "]`\u0007W%\r\u0011?P\u000b\u001e\u0006\n =\u0015%U_>C\u0002t\u0017`\"\u0006V!\n\u001e5W\u0014\u001e";
        objectArray[147] = "\"e\u0017]JV4{W\u001e0N=vOF\\|o7\u0011\u0010\u000f+ c@M\u0000\u00129sNA0V5zMQ_B.pP!ZU:4E^K\u0013/m/";
        objectArray[148] = "CnG`_xBa\u001d>:tJsyg^hA\u000f\u001dk\u000byEt\u001f6@p,";
        objectArray[149] = "8\u0013\u001f\u000esm?\u0012_\u001fOc! J\u001b3sZ\\D]u\u007f%\u0000\u0013X-\u0002";
        objectArray[150] = "\u001db\u0016U*#J?\u001b\u0001?YJ<\u001d\u00017\u000e\u001dfK^[`\u001b;@\u0014!7F6\u0014\u0001";
        objectArray[151] = "y\u0003y<\u000f{vTxY\u0007,a] 55|\"\u0004zYS*#\u0007:&\u000f}&_G";
        objectArray[152] = ">0'.;zkm'(\\\u01b2\u0005jj0$94p9,#";
        objectArray[153] = "3\t\u0016\\p04\f\u001a\u0000.Yo^\n\u0001-5]\nF]tf\n\nMX;d3C\u001c\u001c&2\n\nM\u0011+7r\u000bH\u0000'(\nQ\bQ'eeV\t\u00116Y";
        objectArray[154] = "S?\u0002G45Q:\u0013IM:S!\u0003D!\b\u0000aY\u001cw_\u000f6]\u00190 SaXAM";
        objectArray[155] = "7\bCw\f\u0004bUCqk\u03e2\fRV`\u0011\u001bq\fOrZz";
        objectArray[156] = "N5`/]!\u001bh`):\u04a2uan$F1\u0016f{%\u0005_Dd,nG \u00183)6:";
        objectArray[157] = "yL\u001b&\u0018Ez^\u000f#t\u0014f\\\u0014v#C>\tK$t\u0004zZLvK\u0007hNI";
        objectArray[158] = "N \\,7G\u0016a\u00161R\u04e4wbIz>@\f`\u001417)";
        objectArray[159] = "c/>-I#6r>+.\u04afX*4'\u0015bc.p/G";
        objectArray[160] = "S\u001a)dM,S\u001dqh'8A\u0004trK\n\u0016F./\u0017]\u0015ImdI2F\u0007ov\u001d]Q\u001ddwW2E\u0006nj'lGF.hX0\u0010Cv\u0015";
        objectArray[161] = "\u000f]xE\u001edU@a\u0015!\u01b0iVp\b\\y\u0018]b\u0003\u001b\u001e\u000fYd\u0016L~\u0015\u0006a\u0000!";
        objectArray[162] = "\bO\u001d\u0010i\u0014\u0007\u0018\u001cuaC\u0010\u0011D\u0019S\u0014WJ\u001aE\u0004WWK\u001c\u0010z@\u0006\t#";
        objectArray[163] = "\u0012]sqz(CTn/\u0003q\u0014GruoCG\u0004(-\u0003%\u0012\u0005(o|yE\u0000p\u0012";
        objectArray[164] = ";I\u0007JmU4\u001e\u0006/e\u0002#\u0017^CWQfN\u0002/1\u0004aMDPmSd\u00159";
        objectArray[165] = "yx\u0005T=}a$\u0013VQa\u0005=@BarxxNA(M|z\u0014\u0018n09t\u0017QQ";
        objectArray[166] = "<\u0015\u0000\u0005\u0019h\u007f\u0007\u0003\u0019}gh~\u0004\u0005M~{\u0005\u0001\u0019D>";
        objectArray[167] = "jA]x*9?\u001c]~M-QDWrvxj@\u0013z$";
        Object[] objectArray2 = objectArray;
        objectArray[168] = "K6H*(\r\u001ekH,O\u01e1peH#2\u0014\u0001nZ(usAg\u0004k2\f\u001d0\u00013O";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoMount.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoMount.k[n] = clazz = Class.forName(AutoMount.l[n]);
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
        Field field = AutoMount.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoMount.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoMount.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = AutoMount.l[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoMount.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoMount.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoMount.o(clazz3, string2, clazz2)) != null) {
                    AutoMount.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoMount.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoMount.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoMount.D(1205489717165976L, 0L);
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
        Method method = AutoMount.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoMount.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoMount.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = AutoMount.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = AutoMount.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoMount.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoMount.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoMount.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoMount.D(1205489717165976L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoMount.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoMount.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoMount.D(1205489717165976L, 0L);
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
            if (c == 't' || c == 'L' || c == 'n' || c == '\u00e3') {
                field = AutoMount.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoMount.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoMount.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoMount" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoMount.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoMount.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoMount.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

