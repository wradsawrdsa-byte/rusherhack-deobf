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
import java.util.Map;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1690;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2402;
import net.minecraft.class_2404;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2692;
import net.minecraft.class_2828;
import net.minecraft.class_2833;
import net.minecraft.class_3532;
import net.minecraft.class_4970;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMoveVehiclePacket;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.RusherhackImpl44;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$177;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.events.game.EventCancellableImpl9;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Jesus
extends ToggleableModule {
    private int decode7;
    private boolean field100;
    private final EnumSetting<Rusherhack$177> string106;
    private static final long a = RusherhackImpl47.a(7544622754435610035L, -2284971055755905076L, MethodHandles.lookup().lookupClass()).a(262084379708004L);
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public static boolean string158(class_1297 class_12972) {
        long l = a ^ 0x1DCAAF7960D0L;
        return (boolean)class_12972u0583.d("\u00de", (Object)class_12972, (boolean)((5 >> 3)) != 0, (long)6764663239402557987L, (long)l);
    }

    public static class_2680 field344(class_1297 object, double d) {
        Object object2;
        block16: {
            block17: {
                class_1297 class_12972;
                Setting[] settingArray;
                block14: {
                    class_1297 class_12973;
                    block15: {
                        long l = a ^ 0x766857D8FDDCL;
                        settingArray = ElytraFly.field22();
                        class_12973 = object;
                        try {
                            try {
                                class_12972 = class_12973;
                                if (settingArray == null) break block14;
                                if (class_12972 != null) break block15;
                            }
                            catch (class_151 class_1512) {
                                throw Jesus.a(class_1512);
                            }
                            return null;
                        }
                        catch (class_151 class_1513) {
                            throw Jesus.a(class_1513);
                        }
                    }
                    class_12972 = class_12973;
                }
                object = class_12972.method_73189();
                class_2338 class_23382 = class_12972.method_24515();
                d = ((class_243)object).field_1351 + d;
                object = new class_2338(class_23382.method_10263(), class_3532.method_15357(d), class_23382.method_10260());
                object2 = object = Globals.mc.field_1687.method_8320((class_2338)object);
                try {
                    try {
                        try {
                            try {
                                if (settingArray == null) break block16;
                                if (!(((class_4970.class_4971)object2).method_26204() instanceof class_2402)) break block17;
                            }
                            catch (class_151 class_1514) {
                                throw Jesus.a(class_1514);
                            }
                            object2 = object;
                            if (settingArray != null) {
                            }
                            break block16;
                        }
                        catch (class_151 class_1515) {
                            throw Jesus.a(class_1515);
                        }
                        if (!((class_4970.class_4971)object2).method_51367()) {
                        }
                        break block17;
                    }
                    catch (class_151 class_1516) {
                        throw Jesus.a(class_1516);
                    }
                    return ((class_4970.class_4971)object).method_26204().method_9545((class_2680)object).method_15759();
                }
                catch (class_151 class_1517) {
                    throw Jesus.a(class_1517);
                }
            }
            object2 = object;
        }
        return object2;
    }

    @Subscribe
    private void field515(EventUpdate object) {
        block16: {
            Object object2;
            block18: {
                boolean bl;
                block17: {
                    Object object3;
                    Setting[] settingArray;
                    block15: {
                        long l = a ^ 0x106016F1D22FL;
                        settingArray = ElytraFly.field22();
                        Jesus module_F4BD25 = object4;
                        Object object4 = object;
                        object = module_F4BD25;
                        try {
                            if (((Jesus)object).string106.getValue() == Rusherhack$177.DOLPHIN) {
                                return;
                            }
                        }
                        catch (class_151 class_1512) {
                            throw Jesus.a(class_1512);
                        }
                        object3 = object4 = Globals.mc.field_1724.method_49694();
                        try {
                            if (settingArray == null) break block15;
                            if (object3 == null) break block16;
                        }
                        catch (class_151 class_1513) {
                            throw Jesus.a(class_1513);
                        }
                        object3 = object4;
                    }
                    try {
                        try {
                            try {
                                bl = Jesus.field155((class_1297)object3);
                                if (settingArray == null) break block17;
                                if (!bl) break block16;
                            }
                            catch (class_151 class_1514) {
                                throw Jesus.a(class_1514);
                            }
                            object2 = object4;
                            if (settingArray == null) break block18;
                        }
                        catch (class_151 class_1515) {
                            throw Jesus.a(class_1515);
                        }
                        bl = object2 instanceof class_1690;
                    }
                    catch (class_151 class_1516) {
                        throw Jesus.a(class_1516);
                    }
                }
                if (bl) break block16;
                object2 = object4;
            }
            ((class_1297)object2).method_18800(((class_1297)object2).method_18798().field_1352, 0.1, ((class_1297)object4).method_18798().field_1350);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string76(EventCancellableImpl9 c_8ADD44) {
        EventCancellableImpl9 c_8ADD442;
        class_265 class_2652;
        block71: {
            block69: {
                block70: {
                    boolean bl;
                    long l;
                    block67: {
                        Jesus module_F4BD25;
                        Setting[] settingArray;
                        block66: {
                            Object object;
                            CallSite callSite;
                            block64: {
                                block65: {
                                    Object object2;
                                    block61: {
                                        block63: {
                                            Object object3;
                                            block60: {
                                                block59: {
                                                    block58: {
                                                        block57: {
                                                            block56: {
                                                                l = a ^ 0x513D68BFE61L;
                                                                settingArray = ElytraFly.field22();
                                                                module_F4BD25 = this;
                                                                try {
                                                                    if (module_F4BD25.string106.getValue() == Rusherhack$177.DOLPHIN) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw Jesus.a(class_1512);
                                                                }
                                                                try {
                                                                    object3 = Jesus.d("V", (Object)Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-4373730365049273001L, (long)l), (Object)c_8ADD44.field443(), (long)-4371372715671488397L, (long)l), (Object)Jesus.d("\u00df", (long)-4370332738116690386L, (long)l), (long)-4369915721447035041L, (long)l);
                                                                    if (settingArray == null) break block56;
                                                                    if (object3 != false) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw Jesus.a(class_1513);
                                                                }
                                                                object3 = Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-4371716853134994379L, (long)l), (long)-4371444559483761229L, (long)l);
                                                            }
                                                            try {
                                                                try {
                                                                    if (settingArray == null) break block57;
                                                                    if (object3 != false) return;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw Jesus.a(class_1514);
                                                                }
                                                                object3 = Jesus.d("s", (Object)Globals.mc, (long)-4371716853134994379L, (long)l).snapPoint;
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw Jesus.a(class_1515);
                                                            }
                                                        }
                                                        try {
                                                            if (settingArray == null) break block58;
                                                            if (object3 != false) {
                                                                return;
                                                            }
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw Jesus.a(class_1516);
                                                        }
                                                        object3 = Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-4371716853134994379L, (long)l), (long)-4370397291512307864L, (long)l);
                                                    }
                                                    try {
                                                        try {
                                                            if (settingArray == null) break block59;
                                                            if (object3 != false) return;
                                                        }
                                                        catch (class_151 class_1517) {
                                                            throw Jesus.a(class_1517);
                                                        }
                                                        float f = PlayerUtils.getFallDistance() - 3.0f;
                                                        object3 = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                                                    }
                                                    catch (class_151 class_1518) {
                                                        throw Jesus.a(class_1518);
                                                    }
                                                }
                                                try {
                                                    if (settingArray == null) break block60;
                                                    if (object3 > 0) {
                                                        return;
                                                    }
                                                }
                                                catch (class_151 class_1519) {
                                                    throw Jesus.a(class_1519);
                                                }
                                                object3 = Jesus.d("s", (Object)Globals.mc, (long)-4371716853134994379L, (long)l).members;
                                            }
                                            callSite = object3;
                                            try {
                                                block62: {
                                                    try {
                                                        try {
                                                            try {
                                                                object2 = Jesus.d("s", (Object)Globals.mc, (long)-4371716853134994379L, (long)l).u0583.d("\u00de", (Object)\u0583.d("s", (Object)\u0583.d("\u00df", (long)-4369329007044716645L, (long)l), (long)-4371716853134994379L, (long)l), (2 & 5) != 0, (long)-4372447984847614830L, (long)l);
                                                                if (settingArray == null) break block61;
                                                                if (object2 != false) break block62;
                                                            }
                                                            catch (class_151 class_15110) {
                                                                throw Jesus.a(class_15110);
                                                            }
                                                            object2 = Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-4371716853134994379L, (long)l), (long)-4372578660930318964L, (long)l).u0583.d("\u00de", (Object)\u0583.d("V", (Object)\u0583.d("s", (Object)\u0583.d("\u00df", (long)-4369329007044716645L, (long)l), (long)-4371716853134994379L, (long)l), (long)-4372578660930318964L, (long)l), (3 ^ 3) != 0, (long)-4372447984847614830L, (long)l);
                                                            if (settingArray == null) break block61;
                                                        }
                                                        catch (class_151 class_15111) {
                                                            throw Jesus.a(class_15111);
                                                        }
                                                        if (object2 == false) break block63;
                                                    }
                                                    catch (class_151 class_15112) {
                                                        throw Jesus.a(class_15112);
                                                    }
                                                }
                                                object2 = true;
                                                break block61;
                                            }
                                            catch (class_151 class_15113) {
                                                throw Jesus.a(class_15113);
                                            }
                                        }
                                        object2 = false;
                                    }
                                    CallSite callSite2 = object2;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            object = callSite;
                                                            if (settingArray == null) break block64;
                                                            if (object != false) break block65;
                                                        }
                                                        catch (class_151 class_15114) {
                                                            throw Jesus.a(class_15114);
                                                        }
                                                        object = callSite2;
                                                        if (settingArray == null) break block64;
                                                    }
                                                    catch (class_151 class_15115) {
                                                        throw Jesus.a(class_15115);
                                                    }
                                                    if (object == false) break block65;
                                                }
                                                catch (class_151 class_15116) {
                                                    throw Jesus.a(class_15116);
                                                }
                                                double d = ((class_243)((Object)Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-4371716853134994379L, (long)l), (long)-4372137568624241626L, (long)l))).field_1351 - (double)c_8ADD44.field443().method_10264();
                                                object = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                                if (settingArray == null) break block64;
                                            }
                                            catch (class_151 class_15117) {
                                                throw Jesus.a(class_15117);
                                            }
                                            if (object < 0) break block65;
                                        }
                                        catch (class_151 class_15118) {
                                            throw Jesus.a(class_15118);
                                        }
                                        object = 5 >> 2;
                                        break block64;
                                    }
                                    catch (class_151 class_15119) {
                                        throw Jesus.a(class_15119);
                                    }
                                }
                                object = false;
                            }
                            callSite = object;
                            try {
                                if (callSite == false) {
                                    return;
                                }
                            }
                            catch (class_151 class_15120) {
                                throw Jesus.a(class_15120);
                            }
                            class_2652 = c_8ADD44.string111();
                            try {
                                bl = class_2652.method_1110();
                                if (settingArray == null) break block66;
                                if (!bl) {
                                    return;
                                }
                            }
                            catch (class_151 class_15121) {
                                throw Jesus.a(class_15121);
                            }
                            bl = ((Rusherhack$177)((Object)module_F4BD25.string106.getValue())).equals((Object)Rusherhack$177.SOLID);
                        }
                        try {
                            block68: {
                                try {
                                    try {
                                        try {
                                            if (settingArray == null) break block67;
                                            if (bl) break block68;
                                        }
                                        catch (class_151 class_15122) {
                                            throw Jesus.a(class_15122);
                                        }
                                        bl = ((Rusherhack$177)((Object)module_F4BD25.string106.getValue())).equals((Object)Rusherhack$177.STRICT);
                                        if (settingArray == null) break block67;
                                    }
                                    catch (class_151 class_15123) {
                                        throw Jesus.a(class_15123);
                                    }
                                    if (!bl) break block69;
                                }
                                catch (class_151 class_15124) {
                                    throw Jesus.a(class_15124);
                                }
                            }
                            bl = ((Rusherhack$177)((Object)module_F4BD25.string106.getValue())).equals((Object)Rusherhack$177.STRICT);
                        }
                        catch (class_151 class_15125) {
                            throw Jesus.a(class_15125);
                        }
                    }
                    try {
                        if (!bl) break block70;
                        if (Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-4371716853134994379L, (long)l), (long)-4372578660930318964L, (long)l) == null) break block70;
                    }
                    catch (class_151 class_15126) {
                        throw Jesus.a(class_15126);
                    }
                    class_2652 = class_259.method_1077();
                    c_8ADD442 = c_8ADD44;
                    break block71;
                }
                class_2652 = class_259.method_1078(new class_238(0.0, 0.0, 0.0, 1.0, 0.99, 1.0));
                c_8ADD442 = c_8ADD44;
                break block71;
            }
            class_2652 = class_259.method_1078(new class_238(0.0, 0.0, 0.0, 1.0, 0.9, 1.0));
            c_8ADD442 = c_8ADD44;
        }
        c_8ADD442.invoke7(class_2652);
    }

    @Override
    public void setToggled(boolean bl) {
        long l = a ^ 0x124E96CA62FAL;
        boolean bl2 = bl;
        Jesus module_F4BD25 = this;
        super.setToggled(bl2);
        RusherhackImpl44.string72.field160(bl2);
    }

    @Subscribe
    private void decode7(EventPlayerUpdate object) {
        block15: {
            class_746 class_7462;
            block16: {
                boolean bl;
                block14: {
                    long l = a ^ 0x63D0692BC55DL;
                    Setting[] settingArray = ElytraFly.field22();
                    Jesus module_F4BD25 = object2;
                    Object object2 = object;
                    object = module_F4BD25;
                    try {
                        if (((Jesus)object).string106.getValue() == Rusherhack$177.DOLPHIN) {
                            return;
                        }
                    }
                    catch (class_151 class_1512) {
                        throw Jesus.a(class_1512);
                    }
                    try {
                        try {
                            try {
                                bl = Jesus.field155(Globals.mc.field_1724);
                                if (settingArray == null) break block14;
                                if (bl) {
                                }
                                break block15;
                            }
                            catch (class_151 class_1513) {
                                throw Jesus.a(class_1513);
                            }
                            class_7462 = Globals.mc.field_1724;
                            if (settingArray != null) {
                            }
                            break block16;
                        }
                        catch (class_151 class_1514) {
                            throw Jesus.a(class_1514);
                        }
                        bl = class_7462.method_5715();
                    }
                    catch (class_151 class_1515) {
                        throw Jesus.a(class_1515);
                    }
                }
                try {
                    if (!bl) {
                        class_7462 = Globals.mc.field_1724;
                    }
                    break block15;
                }
                catch (class_151 class_1516) {
                    throw Jesus.a(class_1516);
                }
            }
            class_7462.method_18800(Globals.mc.field_1724.method_18798().field_1352, 0.1, Globals.mc.field_1724.method_18798().field_1350);
        }
    }

    public Jesus() {
        super("Jesus", "Allows you to walk on water", ModuleCategory.MOVEMENT);
        long l = a ^ 0x5A69A7CE6B7L;
        long unused0 = 0x236A2C24EAC5CAD5L ^ l;
        long unused1 = 0x148D60AE47609AACL ^ l;
        Jesus module_F4BD25 = this;
        long unused2 = 0x71F9A2C7A0A2DEF7L ^ l;
        module_F4BD25.string106 = new EnumSetting<Rusherhack$177>("Mode", Rusherhack$177.SOLID);
        this.decode7 = 2 & 5;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 >> 2] = this.string106;
        this.registerSettings(settingArray);
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x15B15BD11D4AL;
        return this.string106.getDisplayValue();
    }

    public static boolean invoke126(class_1297 object, boolean bl, double d) {
        CallSite callSite;
        block34: {
            int n;
            int n2;
            double d2;
            long l;
            block35: {
                Setting[] settingArray;
                block32: {
                    int n3;
                    block33: {
                        block30: {
                            int n4;
                            block31: {
                                class_1297 class_12972;
                                class_1297 class_12973;
                                block26: {
                                    block27: {
                                        l = a ^ 0x61E5D276F6AEL;
                                        settingArray = ElytraFly.field22();
                                        class_12973 = object;
                                        try {
                                            try {
                                                class_12972 = class_12973;
                                                if (settingArray == null) break block26;
                                                if (class_12972 == null) {
                                                }
                                                break block27;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Jesus.a(class_1512);
                                            }
                                            return (5 >> 3) != 0;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Jesus.a(class_1513);
                                        }
                                    }
                                    class_12972 = class_12973;
                                }
                                d2 = ((class_243)((Object)Jesus.d("V", (Object)class_12972, (long)-3782858129532835745L, (long)l))).field_1351 - d;
                                if (!bl) {
                                    CallSite callSite2;
                                    block28: {
                                        CallSite callSite3;
                                        block29: {
                                            callSite2 = callSite3 = Jesus.d("\u00de", (Object)class_12973, (double)(-d), (long)-3774954306027648273L, (long)l);
                                            try {
                                                try {
                                                    if (settingArray == null) break block28;
                                                    if (callSite2 == null) {
                                                    }
                                                    break block29;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw Jesus.a(class_1514);
                                                }
                                                return (3 & 4) != 0;
                                            }
                                            catch (class_151 class_1515) {
                                                throw Jesus.a(class_1515);
                                            }
                                        }
                                        callSite2 = callSite3;
                                    }
                                    return (boolean)callSite2.H;
                                }
                                CallSite callSite4 = Jesus.d("V", (Object)class_12973, (long)-3778370403742673511L, (long)l);
                                n3 = class_3532.method_15357(((class_238)((Object)callSite4)).field_1323);
                                n2 = class_3532.method_15384(((class_238)((Object)callSite4)).field_1320);
                                n4 = class_3532.method_15357(((class_238)((Object)callSite4)).field_1321);
                                n = class_3532.method_15384(((class_238)((Object)callSite4)).field_1324);
                                object = new class_2338(n3, class_3532.method_15357(d2), n4);
                                try {
                                    try {
                                        callSite = Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-3782452413741724264L, (long)l), (Object)object, (long)-3776297980213816198L, (long)l).H;
                                        if (settingArray == null) break block30;
                                        if (callSite != false) {
                                        }
                                        break block31;
                                    }
                                    catch (class_151 class_1516) {
                                        throw Jesus.a(class_1516);
                                    }
                                    return (3 & 5) != 0;
                                }
                                catch (class_151 class_1517) {
                                    throw Jesus.a(class_1517);
                                }
                            }
                            object = new class_2338(n2, class_3532.method_15357(d2), n4);
                            callSite = Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-3782452413741724264L, (long)l), (Object)object, (long)-3776297980213816198L, (long)l).H;
                        }
                        try {
                            try {
                                if (settingArray == null) break block32;
                                if (callSite != false) {
                                }
                                break block33;
                            }
                            catch (class_151 class_1518) {
                                throw Jesus.a(class_1518);
                            }
                            return (3 & 5) != 0;
                        }
                        catch (class_151 class_1519) {
                            throw Jesus.a(class_1519);
                        }
                    }
                    object = new class_2338(n3, class_3532.method_15357(d2), n);
                    callSite = Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-3782452413741724264L, (long)l), (Object)object, (long)-3776297980213816198L, (long)l).H;
                }
                try {
                    try {
                        if (settingArray == null) break block34;
                        if (callSite != false) {
                        }
                        break block35;
                    }
                    catch (class_151 class_15110) {
                        throw Jesus.a(class_15110);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_15111) {
                    throw Jesus.a(class_15111);
                }
            }
            object = new class_2338(n2, class_3532.method_15357(d2), n);
            callSite = Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-3782452413741724264L, (long)l), (Object)object, (long)-3776297980213816198L, (long)l).H;
        }
        return (boolean)callSite;
    }

    @Subscribe
    private void invoke73(EventPacket$Receive object) {
        block12: {
            Object object2;
            block13: {
                boolean bl;
                block11: {
                    long l = a ^ 0x274E16A0841DL;
                    Setting[] settingArray = ElytraFly.field22();
                    Jesus module_F4BD25 = object3;
                    Object object3 = object;
                    object = module_F4BD25;
                    try {
                        try {
                            try {
                                bl = ((Rusherhack$177)((Object)((Jesus)object).string106.getValue())).equals((Object)Rusherhack$177.SOLID);
                                if (settingArray == null) break block11;
                                if (!bl) break block12;
                            }
                            catch (class_151 class_1512) {
                                throw Jesus.a(class_1512);
                            }
                            object2 = object3;
                            if (settingArray != null) {
                            }
                            break block13;
                        }
                        catch (class_151 class_1513) {
                            throw Jesus.a(class_1513);
                        }
                        bl = ((EventPacket)object2).getPacket() instanceof class_2692;
                    }
                    catch (class_151 class_1514) {
                        throw Jesus.a(class_1514);
                    }
                }
                if (!bl) break block12;
                object2 = object3;
            }
            ((EventCancellable)object2).setCancelled((4 ^ 5) != 0);
        }
    }

    public static boolean field155(class_1297 object) {
        Object object2;
        long l;
        block12: {
            block13: {
                class_1297 class_12972;
                Setting[] settingArray;
                block10: {
                    class_1297 class_12973;
                    block11: {
                        l = a ^ 0x34C5EBB549EBL;
                        settingArray = ElytraFly.field22();
                        class_12973 = object;
                        try {
                            try {
                                class_12972 = class_12973;
                                if (settingArray == null) break block10;
                                if (class_12972.o != false) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw Jesus.a(class_1512);
                            }
                            return (2 & 5) != 0;
                        }
                        catch (class_151 class_1513) {
                            throw Jesus.a(class_1513);
                        }
                    }
                    class_12972 = class_12973;
                }
                object2 = object = Jesus.d("\u00de", (Object)class_12972, (double)0.01, (long)8420040456433808810L, (long)l);
                try {
                    try {
                        if (settingArray == null) break block12;
                        if (object2 == null) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw Jesus.a(class_1514);
                    }
                    return (3 ^ 3) != 0;
                }
                catch (class_151 class_1515) {
                    throw Jesus.a(class_1515);
                }
            }
            object2 = object;
        }
        return Jesus.d("V", (Object)object2, (long)8421402433739680835L, (long)l) instanceof class_2404;
    }

    public static boolean field419(class_1297 class_12972, boolean bl) {
        CallSite callSite;
        long l;
        block11: {
            CallSite callSite2;
            block12: {
                double d;
                class_1297 class_12973;
                Setting[] settingArray;
                block10: {
                    block9: {
                        l = a ^ 0x5D3E0E426EDCL;
                        settingArray = ElytraFly.field22();
                        boolean bl2 = bl;
                        class_12973 = class_12972;
                        try {
                            if (!bl2) break block9;
                            d = 0.03;
                            break block10;
                        }
                        catch (class_151 class_1512) {
                            throw Jesus.a(class_1512);
                        }
                    }
                    try {
                        d = class_12973 == Jesus.d("s", (Object)Globals.mc, (long)6046595434510894216L, (long)l) ? 0.2 : 0.5;
                    }
                    catch (class_151 class_1513) {
                        throw Jesus.a(class_1513);
                    }
                }
                double d2 = -d;
                callSite = callSite2 = Jesus.d("\u00de", (Object)class_12973, (double)d2, (long)6047938290518102685L, (long)l);
                try {
                    try {
                        if (settingArray == null) break block11;
                        if (callSite == null) {
                        }
                        break block12;
                    }
                    catch (class_151 class_1514) {
                        throw Jesus.a(class_1514);
                    }
                    return (3 >> 2) != 0;
                }
                catch (class_151 class_1515) {
                    throw Jesus.a(class_1515);
                }
            }
            callSite = callSite2;
        }
        return Jesus.d("V", (Object)callSite, (long)6046571915435232116L, (long)l) instanceof class_2404;
    }

    @Subscribe
    private void field196(EventInputTick object) {
        block6: {
            long l = a ^ 0x7BB74097F558L;
            Jesus module_F4BD25 = object2;
            Object object2 = object;
            object = module_F4BD25;
            try {
                try {
                    if (((Jesus)object).string106.getValue() == Rusherhack$177.DOLPHIN) {
                        if (Jesus.field155(Globals.mc.field_1724)) {
                        }
                    }
                    break block6;
                }
                catch (class_151 class_1512) {
                    throw Jesus.a(class_1512);
                }
                ((EventInputTick)object2).getInput().jump((2 ^ 3) != 0);
            }
            catch (class_151 class_1513) {
                throw Jesus.a(class_1513);
            }
        }
    }

    @Subscribe
    private void g(EventPacket$Send object) {
        block86: {
            Object object2;
            class_2833 class_28332;
            Object object5;
            Setting[] settingArray;
            long l;
            block91: {
                Object object3;
                Jesus module_F4BD25;
                block90: {
                    Object object4;
                    block89: {
                        block75: {
                            Object object6;
                            class_2828 class_28282;
                            block88: {
                                block87: {
                                    block85: {
                                        block76: {
                                            block77: {
                                                block79: {
                                                    Object object7;
                                                    block84: {
                                                        block83: {
                                                            reference v6;
                                                            block82: {
                                                                block81: {
                                                                    block80: {
                                                                        block78: {
                                                                            Object object8;
                                                                            block74: {
                                                                                l = a ^ 0xB53B26FDA80L;
                                                                                settingArray = ElytraFly.field22();
                                                                                module_F4BD25 = object5;
                                                                                try {
                                                                                    if (module_F4BD25.string106.getValue() == Rusherhack$177.DOLPHIN) {
                                                                                        return;
                                                                                    }
                                                                                }
                                                                                catch (class_151 class_1512) {
                                                                                    throw Jesus.a(class_1512);
                                                                                }
                                                                                object8 = object5 = ((EventPacket)object).getPacket();
                                                                                try {
                                                                                    try {
                                                                                        if (settingArray == null) break block74;
                                                                                        if (!(object8 instanceof class_2828)) break block75;
                                                                                    }
                                                                                    catch (class_151 class_1513) {
                                                                                        throw Jesus.a(class_1513);
                                                                                    }
                                                                                    object8 = object5;
                                                                                }
                                                                                catch (class_151 class_1514) {
                                                                                    throw Jesus.a(class_1514);
                                                                                }
                                                                            }
                                                                            class_28282 = (class_2828)object8;
                                                                            object5 = (IMixinServerboundMovePlayerPacket)((Object)class_28282);
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            object6 = ((Rusherhack$177)((Object)module_F4BD25.string106.getValue())).equals((Object)Rusherhack$177.STRICT);
                                                                                            if (settingArray == null) break block76;
                                                                                            if (object6) {
                                                                                            }
                                                                                            break block77;
                                                                                        }
                                                                                        catch (class_151 class_1515) {
                                                                                            throw Jesus.a(class_1515);
                                                                                        }
                                                                                        v6 = Jesus.d("\u00de", (Object)Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l), (4 ^ 5) != 0, (double)0.01, (long)-1748673403497432083L, (long)l);
                                                                                        if (settingArray == null) break block78;
                                                                                    }
                                                                                    catch (class_151 class_1516) {
                                                                                        throw Jesus.a(class_1516);
                                                                                    }
                                                                                    if (v6 == false) {
                                                                                    }
                                                                                    break block79;
                                                                                }
                                                                                catch (class_151 class_1517) {
                                                                                    throw Jesus.a(class_1517);
                                                                                }
                                                                                v6 = Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l).members;
                                                                            }
                                                                            catch (class_151 class_1518) {
                                                                                throw Jesus.a(class_1518);
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (settingArray == null) break block80;
                                                                                if (v6 == false) {
                                                                                }
                                                                                break block79;
                                                                            }
                                                                            catch (class_151 class_1519) {
                                                                                throw Jesus.a(class_1519);
                                                                            }
                                                                            v6 = Jesus.d("s", (Object)Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l), (long)-1750392497081216083L, (long)l);
                                                                        }
                                                                        catch (class_151 class_15110) {
                                                                            throw Jesus.a(class_15110);
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (settingArray == null) break block81;
                                                                            if (v6 == false) {
                                                                            }
                                                                            break block79;
                                                                        }
                                                                        catch (class_151 class_15111) {
                                                                            throw Jesus.a(class_15111);
                                                                        }
                                                                        v6 = Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l).u0583.d("\u00de", (Object)\u0583.d("s", (Object)\u0583.d("\u00df", (long)-1748513576417610886L, (long)l), (long)-1750346716744716076L, (long)l), (boolean)((3 >> 2)) != 0, (long)-1751618809117202317L, (long)l);
                                                                    }
                                                                    catch (class_151 class_15112) {
                                                                        throw Jesus.a(class_15112);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        if (settingArray == null) break block82;
                                                                        if (v6 != false) {
                                                                        }
                                                                        break block79;
                                                                    }
                                                                    catch (class_151 class_15113) {
                                                                        throw Jesus.a(class_15113);
                                                                    }
                                                                    v6 = Jesus.d("s", (Object)Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l), (long)-1750182636487399459L, (long)l) % 2;
                                                                }
                                                                catch (class_151 class_15114) {
                                                                    throw Jesus.a(class_15114);
                                                                }
                                                            }
                                                            reference var5_6 = v6;
                                                            try {
                                                                if (v6 != false) break block83;
                                                                Object object7 = object5;
                                                                object7 = object7;
                                                                object9.setY(class_28282.method_12268((double)Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l), (long)-1747780465113173104L, (long)l)) - 0.1);
                                                                break block84;
                                                            }
                                                            catch (class_151 class_15115) {
                                                                throw Jesus.a(class_15115);
                                                            }
                                                        }
                                                        Object object7 = object5;
                                                        object7 = object7;
                                                        object10.setY(class_28282.method_12268((double)Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l), (long)-1747780465113173104L, (long)l)) - 0.11);
                                                    }
                                                    object7.setOnGround(false);
                                                    return;
                                                }
                                                module_F4BD25.decode7 = 5 >> 3;
                                                return;
                                            }
                                            module_F4BD25.decode7 = 3 & 4;
                                            object6 = Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l).u0583.d("\u00de", (Object)\u0583.d("s", (Object)\u0583.d("\u00df", (long)-1748513576417610886L, (long)l), (long)-1750346716744716076L, (long)l), (boolean)((5 >> 2)) != 0, (long)-1751618809117202317L, (long)l);
                                        }
                                        try {
                                            try {
                                                if (settingArray == null) break block85;
                                                if (object6) {
                                                }
                                                break block86;
                                            }
                                            catch (class_151 class_15116) {
                                                throw Jesus.a(class_15116);
                                            }
                                            object6 = Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l).members;
                                        }
                                        catch (class_151 class_15117) {
                                            throw Jesus.a(class_15117);
                                        }
                                    }
                                    try {
                                        try {
                                            if (settingArray == null) break block87;
                                            if (!object6) {
                                            }
                                            break block86;
                                        }
                                        catch (class_151 class_15118) {
                                            throw Jesus.a(class_15118);
                                        }
                                        object6 = Jesus.d("\u00de", (Object)Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l), (3 & 4) != 0, (double)0.01, (long)-1748673403497432083L, (long)l);
                                    }
                                    catch (class_151 class_15119) {
                                        throw Jesus.a(class_15119);
                                    }
                                }
                                try {
                                    try {
                                        if (settingArray == null) break block88;
                                        if (!object6) {
                                        }
                                        break block86;
                                    }
                                    catch (class_151 class_15120) {
                                        throw Jesus.a(class_15120);
                                    }
                                    object6 = Jesus.d("s", (Object)Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l), (long)-1750182636487399459L, (long)l) % 2;
                                }
                                catch (class_151 class_15121) {
                                    throw Jesus.a(class_15121);
                                }
                            }
                            boolean bl = object6;
                            try {
                                if (!object6) {
                                    object5.setY(class_28282.method_12268((double)Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l), (long)-1747780465113173104L, (long)l)) + 0.02);
                                    return;
                                }
                                break block86;
                            }
                            catch (class_151 class_15122) {
                                throw Jesus.a(class_15122);
                            }
                        }
                        object5 = Jesus.d("V", (Object)Jesus.d("s", (Object)Globals.mc, (long)-1750346716744716076L, (long)l), (long)-1751772026278794899L, (long)l);
                        object4 = object = ((EventPacket)object).getPacket();
                        try {
                            try {
                                if (settingArray == null) break block89;
                                if (!(object4 instanceof class_2833)) break block86;
                            }
                            catch (class_151 class_15123) {
                                throw Jesus.a(class_15123);
                            }
                            object4 = object;
                        }
                        catch (class_151 class_15124) {
                            throw Jesus.a(class_15124);
                        }
                    }
                    class_28332 = (class_2833)object4;
                    try {
                        object3 = object5;
                        if (settingArray == null) break block90;
                        if (object3 == null) break block86;
                    }
                    catch (class_151 class_15125) {
                        throw Jesus.a(class_15125);
                    }
                    object3 = object5;
                }
                try {
                    try {
                        object2 = Jesus.d("\u00de", (Object)object3, (boolean)((5 >> 2)) != 0, (double)0.01, (long)-1748673403497432083L, (long)l);
                        if (settingArray == null) break block91;
                        if (object2 == false) {
                        }
                        break block86;
                    }
                    catch (class_151 class_15126) {
                        throw Jesus.a(class_15126);
                    }
                    object2 = ((Rusherhack$177)((Object)module_F4BD25.string106.getValue())).equals((Object)Rusherhack$177.STRICT);
                }
                catch (class_151 class_15127) {
                    throw Jesus.a(class_15127);
                }
            }
            if (object2 != false) {
                CallSite callSite;
                block93: {
                    block92: {
                        object = (IMixinServerboundMoveVehiclePacket)((Object)class_28332);
                        try {
                            try {
                                callSite = object5u0583.d("\u00de", (Object)object3, (4 ^ 5) != 0, (long)-1751618809117202317L, (long)l);
                                if (settingArray == null) break block92;
                                if (callSite == false) break block86;
                            }
                            catch (class_151 class_15128) {
                                throw Jesus.a(class_15128);
                            }
                            callSite = object5.members;
                        }
                        catch (class_151 class_15129) {
                            throw Jesus.a(class_15129);
                        }
                    }
                    try {
                        try {
                            if (settingArray == null) break block93;
                            if (callSite == false) {
                            }
                            break block86;
                        }
                        catch (class_151 class_15130) {
                            throw Jesus.a(class_15130);
                        }
                        callSite = Jesus.d("\u00de", (Object)object5, (2 ^ 3) != 0, (double)0.01, (long)-1748673403497432083L, (long)l);
                    }
                    catch (class_151 class_15131) {
                        throw Jesus.a(class_15131);
                    }
                }
                if (callSite == false) {
                    double d = 0.2 + new Random().nextDouble() / 3.0;
                    object.setPosition(class_28332.comp_3350().method_1023(0.0, d, 0.0));
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        f = new Object[124];
        g = new String[124];
        Jesus.b();
        e = new HashMap(13);
        long l = a ^ 0x69357D527766L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "A\u00e9\u00db\u00bf}\u00d6w\u0081\u00cf\u00cd\u00c5e?q\r\t\u0010E\tu\u00bf[:\f\u00eeH\u00ff\u0012\u00b0\u00d1!\u00cc\u00878+\u0097\u00e4\u00d8b\u00e31\u0092\u00d5\u00a9u\u00ed\u00b8\u000e\u00c04\u00ff\u009a?\u00e5e\u0099\u0089\u00d6\u008e\u00d9\u00c82\u0080\u0082e\\i{\u00e37Wt\u00fd\u009e\u00913#\u001f\u00a8.\u00f4t \u00db\u00c3\u00b7\u0001[\u0096\u00b9";
        int n2 = "A\u00e9\u00db\u00bf}\u00d6w\u0081\u00cf\u00cd\u00c5e?q\r\t\u0010E\tu\u00bf[:\f\u00eeH\u00ff\u0012\u00b0\u00d1!\u00cc\u00878+\u0097\u00e4\u00d8b\u00e31\u0092\u00d5\u00a9u\u00ed\u00b8\u000e\u00c04\u00ff\u009a?\u00e5e\u0099\u0089\u00d6\u008e\u00d9\u00c82\u0080\u0082e\\i{\u00e37Wt\u00fd\u009e\u00913#\u001f\u00a8.\u00f4t \u00db\u00c3\u00b7\u0001[\u0096\u00b9".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Jesus.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x255;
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
                throw new RuntimeException("org/rusherhack/client/impl/Jesus", exception);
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
            Jesus.c[n2] = Jesus.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Jesus.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Jesus" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 31;
            case 1 -> 24;
            case 2 -> 27;
            case 3 -> 63;
            case 4 -> 62;
            case 5 -> 54;
            case 6 -> 43;
            case 7 -> 55;
            case 8 -> 14;
            case 9 -> 36;
            case 10 -> 19;
            case 11 -> 34;
            case 12 -> 2;
            case 13 -> 45;
            case 14 -> 50;
            case 15 -> 39;
            case 16 -> 8;
            case 17 -> 59;
            case 18 -> 9;
            case 19 -> 42;
            case 20 -> 17;
            case 21 -> 56;
            case 22 -> 60;
            case 23 -> 10;
            case 24 -> 0;
            case 25 -> 52;
            case 26 -> 20;
            case 27 -> 12;
            case 28 -> 49;
            case 29 -> 25;
            case 30 -> 40;
            case 31 -> 23;
            case 32 -> 35;
            case 33 -> 53;
            case 34 -> 57;
            case 35 -> 1;
            case 36 -> 33;
            case 37 -> 51;
            case 38 -> 21;
            case 39 -> 16;
            case 40 -> 13;
            case 41 -> 58;
            case 42 -> 37;
            case 43 -> 48;
            case 44 -> 11;
            case 45 -> 41;
            case 46 -> 38;
            case 47 -> 44;
            case 48 -> 47;
            case 49 -> 3;
            case 50 -> 15;
            case 51 -> 32;
            case 52 -> 7;
            case 53 -> 22;
            case 54 -> 61;
            case 55 -> 4;
            case 56 -> 29;
            case 57 -> 28;
            case 58 -> 5;
            case 59 -> 46;
            case 60 -> 18;
            case 61 -> 6;
            case 62 -> 30;
            default -> 26;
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
        Jesus.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = ">hI|\u0013m\"rK \ty2q\u00001\rq4tZ|\bu!v\u0000\u05d1";
        objectArray[1] = "\\\u0016\u0013tY\u0018\\\u0016\u0004(U\u0017F]\u00046U\u0002A,Vh\rF";
        objectArray[2] = Double.TYPE;
        Jesus.g[2] = "java/lang/Double";
        objectArray[3] = "__kX}7__|\u0004q8E\u0014|\u001aq-Be-@(n";
        objectArray[4] = "CHkm}\nCH|1q\u0005Y\u0003|/q\u0010^r,r ";
        objectArray[5] = "F(\u000b\u0015^\u0000F(\u001cIR\u000f\\c\u001cWR\u001a[\u0012H\u000f\u0005";
        objectArray[6] = "g3*X9\u0004g3=\u00045\u000b}x=\u001a5\u001ez\tlD`U";
        objectArray[7] = "22M\u0014\u0001l.(OH\u001bx>+\u0004Y\u001fp8.^\u0014\u001at-,\u0004\u014a";
        objectArray[8] = "5Wl\"&(\u001cnp8$t\u0006z`;oe\u0001if~2c\u001aoj>&(=~w$(h\t ";
        objectArray[9] = "S`4,:\u0010S`#p6\u001fI+#n6\nNZq7f";
        objectArray[10] = "\"-+&GO>7)z][.4bkYS(18&TJ$q\u000bdZX,3?";
        objectArray[11] = "G^C`;0G^T<7?]\u0015T\"7*Zd\u0001}n";
        objectArray[12] = "\u001e\u0001\u001d2+P\u001e\u0001\nn'_\u0004J\np'J\u0003;[/u\u0001";
        objectArray[13] = "\u0018\u000f\u0001\u000f!\\\u0018\u000f\u0016S-S\u0002D\u0016M-F\u00055F\u0014\u007f\u0007";
        objectArray[14] = Integer.TYPE;
        Jesus.g[14] = "java/lang/Integer";
        objectArray[15] = "f0.9\u001a\u0007f09e\u0016\b|{9{\u0016\u001d{\nh#D";
        objectArray[16] = Boolean.TYPE;
        Jesus.g[16] = "java/lang/Boolean";
        objectArray[17] = "l\u0005_p\u0011\u0016l\u0005H,\u001d\u0019vNH2\u001d\fq?\u0018hMO";
        objectArray[18] = "2_8Fg\u001c.E:\u001a}\b>Fq\u000by\u00008C+Ft\u00194\u00039\rt\u001d(_:Fx\u00069X3\r;$2I*\u0004p*<Y:\u000fz\u001b$";
        objectArray[19] = "D\u0001wJ<GX\u001bu\u0016&SH\u0018>\u0007\"[N\u001ddJ'_[\u001f>\u01db";
        objectArray[20] = "\u0006?ayM3\u001a%c%W'\n&(4P4\fcu2K2\u0000#ayz(\u001c U2K2\u0000#a";
        objectArray[21] = "\u000e?,JB\u0013\u0012%.\u0016X\u0007\u0002&e\u0007\\\u000f\u0004#?JQ\u0016\bc-\u0001Q\u0012\u0014?.J]\t\u00058'\u0001\u001e+\u000e)>\bU";
        objectArray[22] = "\fd\u001a.\u0005\u0006%]\u00064\u0007Z?I\u00167LK8Z\u0010r\u0011M#\\\u001c2\u0005\u0006\u0004M\u0001(\u000bF0\u0013";
        objectArray[23] = Void.TYPE;
        Jesus.g[23] = "java/lang/Void";
        objectArray[24] = "\u0004dZ\u001d/\r\u0018~XA5\u0019\b}\u0013P2\n\u000e8XE8\u0016\u001f8NF?\u000b\bdTQ8V8c_@>\n\u0002tXA\u001f\u0019\u0018s";
        objectArray[25] = "([Y}\u0000~#TH2}f0SA{";
        objectArray[26] = "{$vT[Fg>t\bARw=?\u0019FAqxb\u001f]G}8vTzV`\"x\u0014N";
        objectArray[27] = "\u001d$o;x]\u0016+~t\u0019S\u001d z.";
        objectArray[28] = "W\u0011h^\noK\u000bj\u0002\u0010{[\b!\u0013\u0014s]\r{^\u0019jQMj\u0006\u001dtL\u0010!\u001e\u001dnO\f}\u001bV_N\u0006a\u0004({[\bj\u0004";
        objectArray[29] = "\u0018+SAw@\u0018+D\u001d{O\u0002`D\u0003{Z\u0005\u0011\u0015Z#\u001f";
        objectArray[30] = "\u0006P`hE7\u001aJb4_#\nI)%X0\f\fb0R,\u001d\fs?G'Ggq#Y6*Ci%R.\u0005Ce*R";
        objectArray[31] = "uH\n)+*iR\bu1>yQCd56\u007fT\u0019)8/s\u0014\fd::iI\u0002u*qj[\u000el<+4s n!6ti\bu/:hX\u0002r7;WU\u001bb\t3{C\bu\t>yQ\bs";
        objectArray[32] = "^P\u0012\u0010\u0002\u0000BJ\u0010L\u0018\u0014RI[]\u001c\u001cTL\u0001\u0010\u0011\u0005X\f\u0014]\u0013\u0010BQ\u001aL\u0003[AC\u0016U\u0015\u0001\u001fk8W\b\u001c_q\u0010L\u0006\u0010C@\u001aK\u001e\u0011|M\u0003[&\u0010YK\u0016R\u0015%PA\u001e[\u0004";
        objectArray[33] = "\b\u001c,<\u0003\u0014\b\u001c;`\u000f\u001b\u0012W;~\u000f\u000e\u0015&j*]N";
        objectArray[34] = "Jw_\u0018\u0011\u0006T\u007fEWm\u0012NrF\u0014";
        objectArray[35] = "Z-S`O%Z-D<C*@fD\"C?G\u0017\u0015v\u0010t";
        objectArray[36] = "C'qt0\u0003_=s(*\u0017O>89.\u001fI;bt+\u001b\\98?4\u0013B!et%\u0017A08\u03e6";
        objectArray[37] = "S'\u0017L\u0006?S'\u0000\u0010\n0Il\u0000\u000e\n%N\u001dQWR";
        objectArray[38] = "oyZ\f2NoyMP>Au2MN>TrC\u001c\u0014j";
        objectArray[39] = "0+\u0019ZG\u00130+\u000e\u0006K\u001c*`\u000e\u0018K\t-\u0011^B\u001bK";
        objectArray[40] = "<{9<\u001fq<{.`\u0013~&0.~\u0013k!A~$C*";
        objectArray[41] = "S8\u0012`4fO\"\u0010<.r_![-*zY$\u0001`'cUd\u0000:/\u007fOd%\"'jY8 :/\u007fO";
        objectArray[42] = Float.TYPE;
        Jesus.g[42] = "java/lang/Float";
        objectArray[43] = "|'\rc\u0016\u000e|'\u001a?\u001a\u0001fl\u001a!\u001a\u0014a\u001dK~C";
        objectArray[44] = "ac!=\u000b\t}y#a\u0011\u001dmzhp\u0015\u0015k\u007f2=\u0010\u0011~}h\u01e0";
        objectArray[45] = "\u00048\u0001eEm\u0018\"\u00039_y\b!H([q\u000e$\u0012e^u\u001b&H\u038e";
        objectArray[46] = "hDRW\u001b\u001dt^P\u000b\u0001\td]\u001b\u001a\u0005\u0001bXAW\b\u0018n\u0018@\r\u0000\u0004t\u0018Z\u001b\u0003\rdBFW9\u0004fOP\u000b \u0006wCA]+\u001dnZQ\u001c\u001b";
        objectArray[47] = "~U)8cXbO+dyLrL`u}DtI:8p]x\t+`tCeT`u}DtI:8xCaR:8T[tI:_\u007f]dS\u001a\u007frF";
        objectArray[48] = "\u001d`omr\rK<k7\u0002\u0003K|e4n1\u001f0:b2fOx:!\u007f\u0006\u001e?l*\u0002";
        objectArray[49] = "Szg\u0001uO@m;\u0019\u000f\u01ae.`;\u0004k^Vz~\u001c}>Ak9\\i\u0004Ta?\u0003\u000f";
        objectArray[50] = "L:%[y{\u0017t3\r\u0007R`\u001a\u0002&JQ{D$\u001dm/Y(\u007fS{y";
        objectArray[51] = "'Zqz+\\a]7{\u0010IsJ.c|{!\rw4!,wNqvmL&\t'}\u0010";
        objectArray[52] = "Y \u001dq\fORq@}vBU=\"v\u0012PUA\u001euGSC.\u0011&\u001cW8";
        objectArray[53] = "\u000e$i/GoYebp+k\t(8wGY]ig-\u001a\u000e^,=sVo\u00020?{+";
        objectArray[54] = "bP\u0011\bqBe\u0006\u0012\n\u001eU~R\u0014[I\u0002$\u0005L7'C/\\\u0012\t&D X";
        objectArray[55] = "\u001b\u0000V@Y\u0016F\u001bX\u0018 \u0007\u0014\u0000mOK\u000b\u0014\u00005E\u001c\u0017\u0001CXVF\u0017@|";
        objectArray[56] = "p`5&\b\u0011eyh(6\u0012yf\u0003K\u000f\u0011$y0u\u000e\u0016+}R$WV+|h1]Pt\u001a";
        objectArray[57] = "g('vCmau2vse=(9~$2bub\u0012C2m.1.\t{6=";
        objectArray[58] = "aKA\u001f\u007f\u0010p\f\n[\u0019\u0012c\u0015I%sMy\u0014Q]i\ba\u00021Z\"\u0000$\u0016QKeK`p";
        objectArray[59] = "tA\u0019\u0006K\u000f{\u001c\u0006f\u01abm,OT\u0018\t\u001djH\u0012\u00192\u0007(D\u000f\u0006J\u001dm\\\u0019f";
        objectArray[60] = "H\u0019\u007f?1\u001d\u0019^)4L\u0013@\f$!\u001bD\u001a\\yMu\u0005\u0011\u0002\"st\u0002\u001e\u0006";
        objectArray[61] = "\u0004\u000b\nHnY\u001e\u001dZJ\u0016X\f\u000bbOmB\u001d\u0016]N\u0016J\u0019HHUv\u001b^\u001eC(yB^H\\\u0012lHX\u0017:";
        objectArray[62] = "|\"iC\"9~m9@X<un\u0018S>,uv7W4Gr/4^8?hj,HX(y-l\\b=s+3:";
        objectArray[63] = "-]^.ud\"\u0000ANe\u0006rAN1o}*V\u001c>\f82]S-w`%\u000f\\N";
        objectArray[64] = "R\u001d\b.\u007f]\u0004A\ft\u000fS\u0004\u0001\u0002wcaVF[ >6\u0000\u0005]brVQB\u000bi\u000f";
        objectArray[65] = "'_G\u001b%vaX\u0001\u001a\u001ecsO\u0018\u0002rQ$\u000fE\\#\u0006.\\\u001b\u001clz`P\u001cY\u001e";
        objectArray[66] = "z\u00075\u001bRw<\u0000s\u001aib.\u0017j\u0002\u0005Pz[5TY\u0007*\u00135\u0017\u0014g{Tc\u001ci";
        objectArray[67] = "5r-U\u0019#:/25\u03e2Am|`K[1+{&J`x, <W^y+/85Z91s\"T\u0006%3{_";
        objectArray[68] = "[\\o\u0010JL\u001d[)\u0011qY\u000fL0\t\u001dk]\u000bjSqV_W4\u000e\tL\u001aO\"n";
        objectArray[69] = "3kqo|H9a>x\u001eB8c0SyY?w!\u001f'\\ep.!&[jtL";
        objectArray[70] = "y2*O\\n :pJ `s-/NLR'ku\u0017\u0010\u0005')\u007fJB;&.pN <fa,K\u001e=an()";
        objectArray[71] = "JRticO\fU2hXZ\u001eB+p4hJ\u000e{/`?JF{t:\u0001KAtpX\u0006\u000b\u000e(uf\u0007\f\u0001,\u0017aGC]))`@LYKx9\u0000LXqm3\u0006\u0013>";
        objectArray[72] = "c]=[)f2\u001akPThkHfE\u0003?1\u00188)m~:F`\u0017ly5B";
        objectArray[73] = "z>d\"l%,b`x\u001c+,\"n{p\u0019}o0- Nx21b'>>5wc\u001c";
        objectArray[74] = "S\u000f\u007fb/\n\u001d\u0003x']\u0013\u000e\u001c||1!ZX&%fv\n]e+,\u000b\u000e\r\"\"]";
        objectArray[75] = "flV\u0000\u0001Hi1I`\u0387*>b\u001b\u001eCZxe]\u001fx@:i@\u0000\u0000Z\u007fqV`\u0012\u0017`jD\u0018\bRx|$";
        objectArray[76] = "Z~.A \u0014](-CO\u0003F|+\u0012\u0018T\u001c+w~v\u0015\u0017r-@w\u0012\u0018v";
        objectArray[77] = "XwN/|jMn\u0013!BiQqn$\rh[pO.Bx\u0001jM\":bDr[B-s\u00032Ox8y\u0005m)";
        objectArray[78] = "\u000b>>jxY\u0000z;z\t\f\u001fy>|e>K=a+\t\u0014\u001ddatp\u0013Kgc\u001bp\u0015\u0016w, 4\u0003\u001eg^";
        objectArray[79] = "WbQoh\\\u0006kP`\u0012\u0000B\u007fVaimYh\u000e{i\u0002V;U\u007f\u0012\u0007\u0006e[ej\u001dC}M\u0005";
        objectArray[80] = "S\tX\u001b$8\u0005U\\AT=\t\u0004VI\u0003mPP\b%=n\u0011YCX9>VP";
        objectArray[81] = "6~~\u0007\u0004crhv\u0017v=\"~z\u0012\u001a\u000fv;#Mv2re~\u0015\u000e(7}hu";
        objectArray[82] = "p\u0007\u000b-MF!@]&0Ct\u0003T8\\q G\u000ed0\u001faOW=\u000e\u001ef@S_\t^)\u001cVa\bY&\u00184fH\u0016z\u001d\ngO\u0019~\u007f]'\u000fTd\u001f\f`Y_\u0019";
        objectArray[83] = "?S>\u0005S\u0000i\u000f:_#\u000eiO4\\O<=\u0003d\u0003\u001bk=KdXAU<Lk\\#R|\u00037Y\u001dS{\f3;\u001a\u00134P6\u0005\u001b\u0014;TTTBT;UnAHRd3";
        objectArray[84] = "\u0003`\u001dW\u001da\u00046\u001eUrv\u001fb\u0018\u0004%!E5GhK`Nl\u001eVJgAh";
        objectArray[85] = "F4B8_,W/R):j),A+X\"V!Z\"@FI2G1^9D)N):";
        objectArray[86] = "510(NDd81'49\u001e\u0015\u0006\u0002u3Y=>,^\u000fhl7-Q";
        objectArray[87] = "S\u0019\u00111\u0014vPN\u00066p~A\u0003.l\blP\u007f\u00101\u0000+J\u001f\u0001vKo,";
        objectArray[88] = "\u001fi+Z \u001e\u0002~/\u001c\u0018\u0453g4/\u0007a\t\u001bz#\u0000${";
        objectArray[89] = "]aY5\rA\u00128P&d\u0015\u0001xV1\b'U9\rk[pU|\u00065\u0006NT{\t1d\u0019Q}\u0006'\u0019\u001d\u0001:\u000fV";
        objectArray[90] = "\u000b\u0005S>j\u0006]YWd\u001a\b]\u0019Ygv:\rZ\b1\u001a\u0007\r\u0002]`b\u001dH\u001aK\u0000";
        objectArray[91] = "Rl\u001a=\u0000*\u0018%A.ls\u000f)K1\u0000ARn\u0012hl&\r6R$\u0010h\u00011\u0017V\u0006fSjG7Q'X5+";
        objectArray[92] = "*~E)@\u0006drBl2\u001fwmF7^-#)\u001cn\nzs,_`C\u0007w|\u0018i2";
        objectArray[93] = "GF\u001f}L8\u0011\u001a\u001b'<=\u001dK\u0011/knM\u0019KCVn\u001bB\u0015;L+\u0003T";
        objectArray[94] = "\u0005Hw60>\u0003\u0015b6\u00006_Hi>Wa\u0001\u001f1R;8T\u001b}9mdPA";
        objectArray[95] = "+\fj3n\u001dw\u0010h;\u0013\u0019|\bo7\u007f++J5h/|-\u0010s6xM,\u0016s=\u0013";
        objectArray[96] = "\u001a\u0015\u0002\u0012H\u0001\u001cN\u0001\u0012v\b\u001aXt\u0016\r\u001f\u0013MI)\u001f\u0003\nI8\u0017\b\u001f\u0015@G\u001a\u0013\u0016\r$";
        objectArray[97] = "[+7o\u000eP\u0014r>|g\u0004\u000728k\u000b6Ssc<[aS6ho\u0005_R1gkg\bW7h}\u001a\f\u0007pa\f";
        objectArray[98] = "W9p}[\u001aXdo\u001d\u041ax[j8x\u001c\u001e]1;x";
        objectArray[99] = "\u0018]F2BR\u0013\u0019C\"3\u0007\f\u001aF$_5X^\u0019|3\u001b\u001d\u0002T1\b_\u000b\nDC";
        objectArray[100] = "B6\u001cpuY\u0014j\u0018*\u0005W\u0014*\u0016)ieDiIw\u0005XD1\u0012.}B\u0001)\u0004N";
        objectArray[101] = "f\u0005) ^,iX6@\u053eN>\u000bd>\u001c>x\f\"?'$:\u0000? _>\u007f\u0018)@\u001e67\u00049~\u001f18\u0000[*\u001a)c\u0007#0_1ug";
        objectArray[102] = ":s\r<\\d4r\u000bkcq:l\fy\u001ff-X\u0000~\u001fj1l\u0016\u0002\r`mr\u0003e\u000e38smm\u00024heWx\b27\u0003";
        objectArray[103] = "\u00036i?M\u0004Twb`!\u0000\u0004:8gM2Rwc>\u0019e\u0013y`}S\u000b\u0005vba!\u000fT!<`Y\u0015\u00119*\u0000";
        objectArray[104] = "\u000bv\\qes]*X+\u0015}]jV(yO\r)\u000fr\u0015r\rqR/mhHiDO";
        objectArray[105] = "\r|}\u000f\u001aX\ru|\u000ewT\u0017{|\u0007 \u0003K' Uw@I.e\u0019\u0019VF,y";
        objectArray[106] = "\fj[VO4]-\r]2:\u0004\u007f\u0000Hem^/\\$\u000b,Uq\u0006\u001a\n+Zu";
        objectArray[107] = "\\wX>\u001e|B~\u0018jx|]r\u001dQC,\u0007/eo\u0000(Hj\u0005>G~C\u0017";
        objectArray[108] = "\u001f@n6JAZKk!/H\tZ_6KC(Gj#FA\u000fK\u0011#L\u001d\u001a\u001ci4][T&";
        objectArray[109] = "B\b+{G\u001cW\rha:\u02ee<\ra{X]M\u001ev'@";
        objectArray[110] = "E. iP_\u000fg{z<\u0006\u0018kqeP4E,+:<S\u001athp@\u001d\u0016s-\u0002\u0006\u001b\u0010tlcZ\u0007\u0012|\u0011";
        objectArray[111] = "\u000e-\u000eA_8_$\u000fN%R%\t!g%e\u0002#\nQ\u00144\u000b\"\u0005";
        objectArray[112] = "R]\u0018O9R\u000eA\u001aGDV\u0005Y\u001dK(dU\u001cF\u0012{3\u0002\u0018\u001aH$K\u0018]\u0002^D";
        objectArray[113] = "&zY-Ma!,Z/\"v:x\\~u!`/\u0001\u0012\u001b`kvZ,\u001agdr";
        objectArray[114] = "?\u000b\u0010:`AiW\u0014`\u0010Oi\u0017\u001ac|}>PA= *=\u0013Jgr\u0014<\u0014Ec\u0010";
        objectArray[115] = ">\u000eu\u000b\u000bix\t3\n0|j\u001e*\u0012\\N:RpD0dh\u0003u\u001aIc>\u0000wu";
        objectArray[116] = "\u0012\u0011`l81\u000f\u0006d*\u0000\u0417j\u0005w6r&QAa>bT";
        objectArray[117] = "Rr\u0010_|e\u0001o\u0006S\u0006\u0096nl\u0010Uw3\toC\u0000v]";
        objectArray[118] = "I!4 \u001a>F|+@\u03fd\\A~?p\u0012!E.xy";
        objectArray[119] = "=\u0007}c!)l\u000e|l[C\r=RB\u0007\u0018=\u0007}c!)l\u000e|l";
        objectArray[120] = "!\u0018>\u001dL[}\f6\u0018tFtj=\u000b\u000eG/\f;V\u001bG";
        objectArray[121] = "\\ '>\u001c\u0002A7#x$\u008f$40dV\u0015\u001fp&lFgK,s?B]^&u`$";
        objectArray[122] = ":\u007f\u0003\u0011\u001d};y\u0003\u001av)kg\u001f\u0010\u001a\u001b7&CJvv~~\u001c\n\u0017*b|\u0014w\u001c<7$\u0013\u0016K}<{\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[123] = "\u0013?\u0003Jw\u0003]3\u0004\u000f\u0005\u001aN,\u0000Ti(\u001ahZ\r9\u007fJm\u0019\u0003t\u0002N=^\n\u0005";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Jesus.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Jesus.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Jesus.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Jesus.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Jesus.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Jesus.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Jesus.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Jesus.o(clazz3, string2, clazz2)) != null) {
                    Jesus.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Jesus.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Jesus.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Jesus.D(1961445863992887L, 0L);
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
        Method method = Jesus.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Jesus.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Jesus.C(l, l2);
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
                clazz3 = Jesus.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Jesus.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Jesus.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Jesus.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Jesus.D(1961445863992887L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Jesus.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Jesus.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Jesus.D(1961445863992887L, 0L);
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
            if (c == 's' || c == 'E' || c == '\u00df' || c == '\u00f2') {
                field = Jesus.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'E' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Jesus.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Jesus.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Jesus" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Jesus.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Jesus.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

