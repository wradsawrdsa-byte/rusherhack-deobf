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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2708;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$270;
import org.rusherhack.client.impl.TickShift;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.field134;
import org.rusherhack.client.impl.field317;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Speed
extends ToggleableModule {
    private int field122;
    private double field66;
    public static Speed field107;
    private final BooleanSetting field165;
    public static boolean field235;
    private final BooleanSetting field266;
    public final EnumSetting<Rusherhack$270> field259;
    private final BooleanSetting string73;
    private final BooleanSetting invoke31;
    private int field509;
    private float field570;
    private final NumberSetting<Float> invoke75;
    private double field54;
    private final BooleanSetting field272;
    private boolean C;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    public double b() {
        double d;
        block11: {
            int n;
            block12: {
                class_746 class_7462;
                Setting[] settingArray;
                block10: {
                    long l = a ^ 0x73D401FF83L;
                    Speed module_271E7A = this;
                    d = 0.2873;
                    settingArray = ElytraFly.field22();
                    try {
                        try {
                            class_7462 = Globals.mc.field_1724;
                            if (settingArray == null) break block10;
                            if (class_7462 != null) {
                            }
                            break block11;
                        }
                        catch (class_151 class_1512) {
                            throw Speed.a(class_1512);
                        }
                        class_7462 = Globals.mc.field_1724;
                    }
                    catch (class_151 class_1513) {
                        throw Speed.a(class_1513);
                    }
                }
                try {
                    try {
                        n = class_7462.method_6059(class_1294.field_5904);
                        if (settingArray == null) break block12;
                        if (n != 0) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw Speed.a(class_1514);
                    }
                    n = Globals.mc.field_1724.method_6112(class_1294.field_5904).method_5578();
                }
                catch (class_151 class_1515) {
                    throw Speed.a(class_1515);
                }
            }
            int n2 = n;
            d *= 1.0 + 0.2 * (double)(n2 + (4 ^ 5));
        }
        return d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void string155(EventPlayerUpdate object) {
        int n;
        Object object2;
        block15: {
            TickShift module_249EE9;
            Setting[] settingArray;
            block14: {
                long l = a ^ 0x15D6D8E9F7FCL;
                settingArray = ElytraFly.field22();
                Speed module_271E7A = object2;
                object2 = object;
                object = module_271E7A;
                try {
                    if (field235) {
                        return;
                    }
                }
                catch (class_151 class_1512) {
                    throw Speed.a(class_1512);
                }
                double d = Globals.mc.field_1724.method_23317() - Globals.mc.field_1724.field_6038;
                double d2 = Globals.mc.field_1724.method_23321() - Globals.mc.field_1724.field_5989;
                try {
                    try {
                        double d4 = d;
                        d4 = d2;
                        ((Speed)object).field66 = Math.sqrt(d3 * d3 + d4 * d4);
                        module_249EE9 = TickShift.field189;
                        if (settingArray == null) break block14;
                        if (module_249EE9.field521) return;
                    }
                    catch (class_151 class_1513) {
                        throw Speed.a(class_1513);
                    }
                    module_249EE9 = ((Speed)object).field259.getValue();
                }
                catch (class_151 class_1514) {
                    throw Speed.a(class_1514);
                }
            }
            try {
                if (module_249EE9 != Rusherhack$270.ENTITY) {
                    return;
                }
            }
            catch (class_151 class_1515) {
                throw Speed.a(class_1515);
            }
            object2 = Globals.mc.field_1687.method_8333(Globals.mc.field_1724, Globals.mc.field_1724.method_5829().method_1014(class_3532.method_33723(1.5)), (Predicate<? super class_1297>)((Object)((class_1297)((Object)((class_238)((Object)((Predicate<class_1297>)class_12972 -> {
                int n;
                block10: {
                    block11: {
                        long l = a ^ 0x6812C837D39FL;
                        Setting[] settingArray = ElytraFly.field22();
                        try {
                            try {
                                try {
                                    try {
                                        n = class_12972.method_5810();
                                        if (settingArray == null) break block10;
                                        if (n != 0) {
                                        }
                                        break block11;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Speed.a(class_1512);
                                    }
                                    double d = (double)Globals.mc.field_1724.method_5739((class_1297)class_12972) - 1.5;
                                    n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                    if (settingArray == null) break block10;
                                }
                                catch (class_151 class_1513) {
                                    throw Speed.a(class_1513);
                                }
                                if (n < 0) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1514) {
                                throw Speed.a(class_1514);
                            }
                            return (3 >> 1) != 0;
                        }
                        catch (class_151 class_1515) {
                            throw Speed.a(class_1515);
                        }
                    }
                    n = 0;
                }
                return n != 0;
            })))))));
            try {
                try {
                    n = object2.isEmpty();
                    if (settingArray == null) break block15;
                    if (n != 0) return;
                }
                catch (class_151 class_1516) {
                    throw Speed.a(class_1516);
                }
                n = object2.size();
            }
            catch (class_151 class_1517) {
                throw Speed.a(class_1517);
            }
        }
        object2 = PlayerUtils.getDirectionalSpeed((double)n * 0.08);
        Globals.mc.field_1724.method_45319(new class_243((double)object2[3 >> 2], 0.0, (double)object2[4 ^ 5]));
    }

    @Subscribe
    private void field300(EventPacket$Send object) {
        block19: {
            double d;
            double d2;
            IMixinServerboundMovePlayerPacket iMixinServerboundMovePlayerPacket;
            block23: {
                block22: {
                    int n;
                    block21: {
                        Setting[] settingArray;
                        block20: {
                            class_2596<?> class_25962;
                            Object object2;
                            block18: {
                                class_2596<?> class_25963;
                                long l = a ^ 0x46BC0942D8EEL;
                                settingArray = ElytraFly.field22();
                                Speed module_271E7A = object2;
                                object2 = object;
                                object = module_271E7A;
                                class_25962 = class_25963 = ((EventPacket)object2).getPacket();
                                try {
                                    try {
                                        if (settingArray == null) break block18;
                                        if (!(class_25962 instanceof class_2828)) break block19;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Speed.a(class_1512);
                                    }
                                    class_25962 = class_25963;
                                }
                                catch (class_151 class_1513) {
                                    throw Speed.a(class_1513);
                                }
                            }
                            object2 = (class_2828)class_25962;
                            try {
                                try {
                                    n = field235;
                                    if (settingArray == null) break block20;
                                    if (n == 0) {
                                    }
                                    break block19;
                                }
                                catch (class_151 class_1514) {
                                    throw Speed.a(class_1514);
                                }
                                n = ((Rusherhack$270)((Object)((Speed)object).field259.getValue())).equals((Object)Rusherhack$270.ON_GROUND) ? 1 : 0;
                            }
                            catch (class_151 class_1515) {
                                throw Speed.a(class_1515);
                            }
                        }
                        try {
                            try {
                                if (settingArray == null) break block21;
                                if (n != 0) {
                                }
                                break block19;
                            }
                            catch (class_151 class_1516) {
                                throw Speed.a(class_1516);
                            }
                            n = ((Speed)object).field509;
                        }
                        catch (class_151 class_1517) {
                            throw Speed.a(class_1517);
                        }
                    }
                    try {
                        try {
                            if (n != 3) break block19;
                            iMixinServerboundMovePlayerPacket = (IMixinServerboundMovePlayerPacket)object2;
                            d2 = ((class_2828)object2).method_12268(Globals.mc.field_1724.method_23318());
                            if (!((Speed)object).field120(Globals.mc.field_1724)) break block22;
                        }
                        catch (class_151 class_1518) {
                            throw Speed.a(class_1518);
                        }
                        d = 0.2;
                        break block23;
                    }
                    catch (class_151 class_1519) {
                        throw Speed.a(class_1519);
                    }
                }
                d = 0.4;
            }
            iMixinServerboundMovePlayerPacket.setY(d2 + d);
        }
    }

    public void field457(PlayerInput object, EventMove eventMove, double d) {
        float f;
        float f2;
        float f3;
        float f4;
        block53: {
            block40: {
                float f5;
                block51: {
                    float f6;
                    block49: {
                        Setting[] settingArray;
                        block50: {
                            float f7;
                            block52: {
                                block46: {
                                    float f8;
                                    float f9;
                                    block47: {
                                        block48: {
                                            block45: {
                                                float f10;
                                                block41: {
                                                    block42: {
                                                        float f11;
                                                        float f12;
                                                        block43: {
                                                            block44: {
                                                                block39: {
                                                                    block37: {
                                                                        float f13;
                                                                        block38: {
                                                                            long l = a ^ 0x34ADFC3BB2BL;
                                                                            Speed module_271E7A = object2;
                                                                            Object object2 = object;
                                                                            object = module_271E7A;
                                                                            Object object3 = object2;
                                                                            f4 = ((PlayerInput)object3).y();
                                                                            f3 = ((PlayerInput)object3).x();
                                                                            f2 = Globals.mc.field_1724.method_36454();
                                                                            settingArray = ElytraFly.field22();
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            float f14 = f4 - 0.0f;
                                                                                            f10 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
                                                                                            if (settingArray == null) break block37;
                                                                                            if (f10 != false) break block38;
                                                                                        }
                                                                                        catch (class_151 class_1512) {
                                                                                            throw Speed.a(class_1512);
                                                                                        }
                                                                                        float f15 = f3 - 0.0f;
                                                                                        f10 = f15 == 0.0f ? 0 : (f15 > 0.0f ? 1 : -1);
                                                                                        if (settingArray == null) break block37;
                                                                                    }
                                                                                    catch (class_151 class_1513) {
                                                                                        throw Speed.a(class_1513);
                                                                                    }
                                                                                    if (f10 == false) {
                                                                                    }
                                                                                    break block38;
                                                                                }
                                                                                catch (class_151 class_1514) {
                                                                                    throw Speed.a(class_1514);
                                                                                }
                                                                                eventMove.setMotion(new class_243(0.0, eventMove.getMotion().method_10214(), 0.0));
                                                                                return;
                                                                            }
                                                                            catch (class_151 class_1515) {
                                                                                throw Speed.a(class_1515);
                                                                            }
                                                                        }
                                                                        f10 = (f13 = f4 - 0.0f) == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (settingArray == null) break block39;
                                                                            if (f10 == false) break block40;
                                                                        }
                                                                        catch (class_151 class_1516) {
                                                                            throw Speed.a(class_1516);
                                                                        }
                                                                        float f16 = f3 - 1.0f;
                                                                        f10 = f16 == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1);
                                                                    }
                                                                    catch (class_151 class_1517) {
                                                                        throw Speed.a(class_1517);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (settingArray == null) break block41;
                                                                                if (f10 < 0) break block42;
                                                                            }
                                                                            catch (class_151 class_1518) {
                                                                                throw Speed.a(class_1518);
                                                                            }
                                                                            f12 = f2;
                                                                            f11 = f4;
                                                                            if (settingArray == null) break block43;
                                                                        }
                                                                        catch (class_151 class_1519) {
                                                                            throw Speed.a(class_1519);
                                                                        }
                                                                        if (!(f11 > 0.0f)) break block44;
                                                                    }
                                                                    catch (class_151 class_15110) {
                                                                        throw Speed.a(class_15110);
                                                                    }
                                                                    f11 = -45.0f;
                                                                    break block43;
                                                                }
                                                                catch (class_151 class_15111) {
                                                                    throw Speed.a(class_15111);
                                                                }
                                                            }
                                                            f11 = 45.0f;
                                                        }
                                                        f2 = f12 + f11;
                                                        f3 = 0.0f;
                                                        f7 = f4;
                                                        break block52;
                                                    }
                                                    try {
                                                        f9 = f3;
                                                        f8 = -1.0f;
                                                        if (settingArray == null) break block45;
                                                        float f17 = f9 - f8;
                                                        f10 = f17 == 0.0f ? 0 : (f17 < 0.0f ? -1 : 1);
                                                    }
                                                    catch (class_151 class_15112) {
                                                        throw Speed.a(class_15112);
                                                    }
                                                }
                                                try {
                                                    if (f10 > 0) break block46;
                                                    f9 = f2;
                                                    f8 = f4;
                                                }
                                                catch (class_151 class_15113) {
                                                    throw Speed.a(class_15113);
                                                }
                                            }
                                            try {
                                                try {
                                                    if (settingArray == null) break block47;
                                                    if (!(f8 > 0.0f)) break block48;
                                                }
                                                catch (class_151 class_15114) {
                                                    throw Speed.a(class_15114);
                                                }
                                                f8 = 45.0f;
                                                break block47;
                                            }
                                            catch (class_151 class_15115) {
                                                throw Speed.a(class_15115);
                                            }
                                        }
                                        f8 = -45.0f;
                                    }
                                    f2 = f9 + f8;
                                    f3 = 0.0f;
                                }
                                f7 = f4;
                            }
                            try {
                                float f18 = f7 - 0.0f;
                                f6 = f18 == 0.0f ? 0 : (f18 > 0.0f ? 1 : -1);
                                if (settingArray == null) break block49;
                                if (f6 <= 0) break block50;
                            }
                            catch (class_151 class_15116) {
                                throw Speed.a(class_15116);
                            }
                            f4 = 1.0f;
                            f = f2;
                            break block53;
                        }
                        try {
                            f5 = f4;
                            if (settingArray == null) break block51;
                            float f19 = f5 - 0.0f;
                            f6 = f19 == 0.0f ? 0 : (f19 < 0.0f ? -1 : 1);
                        }
                        catch (class_151 class_15117) {
                            throw Speed.a(class_15117);
                        }
                    }
                    if (f6 >= 0) break block40;
                    f5 = -1.0f;
                }
                f4 = f5;
            }
            f = f2;
        }
        double d2 = Math.cos(Math.toRadians(f + 90.0f));
        double d3 = Math.sin(Math.toRadians(f2 + 90.0f));
        double d4 = (double)f4 * d * d2 + (double)f3 * d * d3;
        d = (double)f4 * d * d3 - (double)f3 * d * d2;
        eventMove.setMotion(new class_243(d4, eventMove.getMotion().method_10214(), d));
    }

    @Subscribe
    private void string70(EventPacket$Receive object) {
        block20: {
            block25: {
                block23: {
                    Object object2;
                    block24: {
                        boolean bl;
                        block21: {
                            Setting[] settingArray;
                            long l;
                            block19: {
                                l = a ^ 0x2F35537084ECL;
                                settingArray = ElytraFly.field22();
                                Speed module_271E7A = object3;
                                Object object3 = object;
                                object = module_271E7A;
                                try {
                                    try {
                                        bl = ((EventPacket)object3).getPacket() instanceof class_2708;
                                        if (settingArray == null) break block19;
                                        if (bl) {
                                        }
                                        break block20;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Speed.a(class_1512);
                                    }
                                    bl = ((Rusherhack$270)((Object)((Speed)object).field259.getValue())).equals((Object)Rusherhack$270.ON_GROUND);
                                }
                                catch (class_151 class_1513) {
                                    throw Speed.a(class_1513);
                                }
                            }
                            try {
                                try {
                                    block22: {
                                        try {
                                            try {
                                                try {
                                                    if (settingArray == null) break block21;
                                                    if (!bl) {
                                                    }
                                                    break block22;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw Speed.a(class_1514);
                                                }
                                                bl = ((Rusherhack$270)((Object)((Speed)object).field259.getValue())).equals((Object)Rusherhack$270.STRAFE);
                                                if (settingArray == null) break block21;
                                            }
                                            catch (class_151 class_1515) {
                                                throw Speed.a(class_1515);
                                            }
                                            if (!bl) break block20;
                                        }
                                        catch (class_151 class_1516) {
                                            throw Speed.a(class_1516);
                                        }
                                    }
                                    object2 = object;
                                    ((Speed)object).field122 = (int)6;
                                    if (settingArray != null) {
                                    }
                                    break block23;
                                }
                                catch (class_151 class_1517) {
                                    throw Speed.a(class_1517);
                                }
                                bl = ((Rusherhack$270)((Object)((Speed)object2).field259.getValue())).equals((Object)Rusherhack$270.ON_GROUND);
                            }
                            catch (class_151 class_1518) {
                                throw Speed.a(class_1518);
                            }
                        }
                        try {
                            if (!bl) break block24;
                            object2 = object;
                            ((Speed)object).field509 = 2;
                            break block25;
                        }
                        catch (class_151 class_1519) {
                            throw Speed.a(class_1519);
                        }
                    }
                    object2 = object;
                }
                Object object4 = object;
                ((Speed)object4).field509 = 3 & 5;
                ((Speed)object4).C = (5 >> 3) != 0;
            }
            ((Speed)object2).field66 = 0.0;
            ((Speed)object).field54 = ((Speed)object).b();
        }
    }

    @Override
    public void onDisable() {
        block9: {
            class_746 class_7462;
            block8: {
                long l = a ^ 0x745DAE1A9066L;
                Setting[] settingArray = ElytraFly.field22();
                try {
                    try {
                        this.field570 = 1.0f;
                        field235 = (3 ^ 3) != 0;
                        class_7462 = Globals.mc.field_1724;
                        if (settingArray == null) break block8;
                        if (class_7462 != null) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw Speed.a(class_1512);
                    }
                    class_7462 = this.string73.getValue();
                }
                catch (class_151 class_1513) {
                    throw Speed.a(class_1513);
                }
            }
            try {
                if (((Boolean)((Object)class_7462)).booleanValue()) {
                    Globals.mc.field_1724.method_5728((3 >> 2) != 0);
                }
            }
            catch (class_151 class_1514) {
                throw Speed.a(class_1514);
            }
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void invoke57(EventMove var1_1) {

    }
    public Speed() {
        super("Speed", "Speeds up the player", ModuleCategory.MOVEMENT);
        long l = a ^ 0x1FD01A36BDB8L;
        long unused0 = 0x3D6B0BEAE721B9DBL ^ l;
        long unused1 = 0x37383FA51216C4DBL ^ l;
        Speed module_271E7A = this;
        long unused2 = 0x617B60FA6C6FD1F1L ^ l;
        this.field259 = new EnumSetting<Rusherhack$270>("Mode", Rusherhack$270.STRAFE);
        Speed module_271E7A2 = this;
        long unused3 = 0x78326E7508554C89L ^ l;
        module_271E7A.field272 = new BooleanSetting("Strict", (3 ^ 3) != 0).setVisibility(() -> {
            long l = a ^ 0x541282AE791DL;
            return ((Rusherhack$270)((Object)((Object)this.field259.getValue()))).equals((Object)Rusherhack$270.STRAFE);
        });
        Speed module_271E7A3 = this;
        long unused4 = 0x52A49A50B033C2CCL ^ l;
        this.field165 = new BooleanSetting("OnGroundStrict", (3 & 4) != 0).setVisibility(() -> {
            long l = a ^ 0x1AA853FD06FEL;
            return ((Rusherhack$270)((Object)((Object)this.field259.getValue()))).equals((Object)Rusherhack$270.ON_GROUND);
        });
        Speed module_271E7A4 = this;
        long unused5 = 0x65DC6E597CC4C26L ^ l;
        this.invoke75 = new NumberSetting<Float>("Speed", Float.valueOf(5.0f), Float.valueOf(0.0f), Float.valueOf(10.0f)).setVisibility(() -> {
            long l = a ^ 0x4D61EA2EFD65L;
            return ((Rusherhack$270)((Object)((Object)this.field259.getValue()))).equals((Object)Rusherhack$270.VANILLA);
        });
        Speed module_271E7A5 = this;
        long unused6 = 0x60712EE6569DF35AL ^ l;
        this.field266 = new BooleanSetting("Timer", (2 ^ 3) != 0).setVisibility(() -> {
            boolean bl;
            block10: {
                block11: {
                    long l = a ^ 0x6DBD06677DF9L;
                    Setting[] settingArray = ElytraFly.field22();
                    try {
                        try {
                            try {
                                try {
                                    bl = ((Rusherhack$270)((Object)((Object)this.field259.getValue()))).equals((Object)Rusherhack$270.VANILLA);
                                    if (settingArray == null) break block10;
                                    if (!bl) {
                                    }
                                    break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw Speed.a(class_1512);
                                }
                                bl = ((Rusherhack$270)((Object)((Object)this.field259.getValue()))).equals((Object)Rusherhack$270.ENTITY);
                                if (settingArray == null) break block10;
                            }
                            catch (class_151 class_1513) {
                                throw Speed.a(class_1513);
                            }
                            if (!bl) {
                            }
                            break block11;
                        }
                        catch (class_151 class_1514) {
                            throw Speed.a(class_1514);
                        }
                        return (5 >> 2) != 0;
                    }
                    catch (class_151 class_1515) {
                        throw Speed.a(class_1515);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Speed module_271E7A6 = this;
        long unused7 = 0x21845AC17111C226L ^ l;
        module_271E7A6.string73 = new BooleanSetting("AutoSprint", (3 & 4) != 0);
        Speed module_271E7A7 = this;
        long unused8 = 0x2F50EC6E76604274L ^ l;
        module_271E7A6.invoke31 = new BooleanSetting("Water", 3 >> 2).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x7694ECBEE9A9L;
                    Setting[] settingArray = ElytraFly.field22();
                    try {
                        try {
                            bl = ((Rusherhack$270)((Object)((Object)this.field259.getValue()))).equals((Object)Rusherhack$270.ENTITY);
                            if (settingArray == null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Speed.a(class_1512);
                        }
                        return (3 & 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw Speed.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Speed module_271E7A8 = this;
        Speed module_271E7A9 = this;
        module_271E7A9.field122 = 3 & 4;
        module_271E7A9.C = (3 & 4) != 0;
        module_271E7A8.field570 = 1.0f;
        field107 = module_271E7A8;
        Setting[] settingArray = new Setting[7];
        settingArray[3 & 4] = this.field259;
        settingArray[3 & 5] = this.field272;
        settingArray[2] = this.field165;
        settingArray[3] = this.invoke75;
        settingArray[4] = this.field266;
        settingArray[5] = this.string73;
        settingArray[6] = this.invoke31;
        module_271E7A8.registerSettings(settingArray);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Subscribe
    private void field457(EventTimerSpeed object) {
        long l = a ^ 0x55343B68DAFCL;
        Speed module_271E7A = object2;
        Object object2 = object;
        object = module_271E7A;
        try {
            if (((Boolean)((Speed)object).field266.getValue()).booleanValue()) {
                ((EventTimerSpeed)object2).setSpeed(((Speed)object).field570);
            }
        }
        catch (class_151 class_1512) {
            throw Speed.a(class_1512);
        }
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x5BF150399547L;
        Speed module_271E7A = this;
        this.field509 = 2;
        field235 = (3 & 4) != 0;
        module_271E7A.field66 = 0.0;
        module_271E7A.field54 = this.b();
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x53E1BBD07654L;
        return this.field259.getDisplayValue();
    }

    private boolean field120(class_746 object) {
        Object object2;
        Object object3;
        long l;
        block5: {
            block6: {
                l = a ^ 0xDB0787D0A85L;
                Setting[] settingArray = ElytraFly.field22();
                Speed module_271E7A = object3;
                object3 = object;
                object = module_271E7A;
                try {
                    try {
                        object2 = object3;
                        if (settingArray == null) break block5;
                        if (object2 == null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Speed.a(class_1512);
                    }
                    return (5 >> 3) != 0;
                }
                catch (class_151 class_1513) {
                    throw Speed.a(class_1513);
                }
            }
            object2 = object3;
        }
        object3 = ((class_2338)((Object)Speed.e("\u00d1", (Object)object2, (long)6675531153288329857L, (long)l))).method_10086(2);
        return (boolean)Speed.e("\u00d1", (Object)Speed.e("\u00d1", (Object)Speed.e("\u00f9", (Object)Globals.mc, (long)6676057900510959216L, (long)l), (Object)object3, (long)6674781864807909255L, (long)l), (Object)Speed.e("\u00f9", (Object)Globals.mc, (long)6676057900510959216L, (long)l), (Object)object3, (Object)class_2350.field_11033, (long)6677604437153941753L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xC1E;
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
                throw new RuntimeException("org/rusherhack/client/impl/Speed", exception);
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
            Speed.c[n2] = Speed.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Speed.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Speed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7196;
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
                throw new RuntimeException("org/rusherhack/client/impl/Speed", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Speed.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Speed.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Speed" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 15;
            case 1 -> 20;
            case 2 -> 41;
            case 3 -> 28;
            case 4 -> 51;
            case 5 -> 45;
            case 6 -> 37;
            case 7 -> 8;
            case 8 -> 29;
            case 9 -> 26;
            case 10 -> 59;
            case 11 -> 33;
            case 12 -> 49;
            case 13 -> 56;
            case 14 -> 0;
            case 15 -> 12;
            case 16 -> 44;
            case 17 -> 34;
            case 18 -> 10;
            case 19 -> 36;
            case 20 -> 14;
            case 21 -> 24;
            case 22 -> 54;
            case 23 -> 63;
            case 24 -> 42;
            case 25 -> 18;
            case 26 -> 5;
            case 27 -> 53;
            case 28 -> 61;
            case 29 -> 47;
            case 30 -> 57;
            case 31 -> 46;
            case 32 -> 43;
            case 33 -> 6;
            case 34 -> 55;
            case 35 -> 35;
            case 36 -> 17;
            case 37 -> 60;
            case 38 -> 31;
            case 39 -> 3;
            case 40 -> 25;
            case 41 -> 16;
            case 42 -> 52;
            case 43 -> 30;
            case 44 -> 23;
            case 45 -> 39;
            case 46 -> 9;
            case 47 -> 22;
            case 48 -> 1;
            case 49 -> 27;
            case 50 -> 21;
            case 51 -> 58;
            case 52 -> 13;
            case 53 -> 7;
            case 54 -> 19;
            case 55 -> 4;
            case 56 -> 2;
            case 57 -> 62;
            case 58 -> 32;
            case 59 -> 40;
            case 60 -> 48;
            case 61 -> 50;
            case 62 -> 11;
            default -> 38;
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
        Speed.k[n3] = new String(cArray);
        return n3;
    }

    private static void i() {
        Object[] objectArray = j;
        j[0] = "NN&}aMNN1!mBT\u00051?mWSteg:";
        objectArray[1] = "a0\u0015B|\u0000a0\u0002\u001ep\u000f{{\u0002\u0000p\u001a|\nWT)Y";
        objectArray[2] = "G\u000b\bX\u0018:G\u000b\u001f\u0004\u00145]@\u001f\u001a\u0014 Z1MDL`";
        objectArray[3] = "v>\t/\u001b+j$\u000bs\u0001?z'@b\u00057|\"\u001a/\u00003i @\u029e";
        objectArray[4] = "=\u0010l%\u0002\u001d=\u0010{y\u000e\u0012'[{g\u000e\u0007 *)>^";
        objectArray[5] = "9f#7ty9f4kxv#-4uxc$\\f+ $";
        objectArray[6] = "cv`I Mcvw\u0015,By=w\u000b,W~L'V}";
        objectArray[7] = Integer.TYPE;
        Speed.k[7] = "java/lang/Integer";
        objectArray[8] = "nUSi \brOQ5:\u001cbL\u001a$>\u0014dI@i;\u0010qK\u001a\u0137";
        objectArray[9] = "?\u0002VI[b\u0016;JSY>\f/ZP\u0012/\u000b<\\\u0015O)\u0010:PU[b7+MOU\"\u0003u";
        objectArray[10] = "t\u0019|?z'h\u0003~c`3x\u00005rd;~\u0005o?i\"rE\\}g0z\u0007h";
        objectArray[11] = Boolean.TYPE;
        Speed.k[11] = "java/lang/Boolean";
        objectArray[12] = "-c5E:\u0000&l$\nY\r3j";
        objectArray[13] = Double.TYPE;
        Speed.k[13] = "java/lang/Double";
        objectArray[14] = "AG\u0014:\u0019\u0015]]\u0016f\u0003\u0001M^]w\u0007\tK[\u0007:\n\u0010G\u001b\u0016b\u000e\u000eZF]d\u0007\u0001WP\u0001:.\u0016K[\u0007Y\u0004\u0016K";
        objectArray[15] = "f7\u001d%n4f7\nyb;||\ngb.{\r[?0";
        objectArray[16] = "ny(\u0004~krc*Xd\u007fb`aI`wde;\u0004mnh%:^err% Hf{b\u007f<\u0004\\r`r*XEpq~;";
        objectArray[17] = Float.TYPE;
        Speed.k[17] = "java/lang/Float";
        objectArray[18] = Void.TYPE;
        Speed.k[18] = "java/lang/Void";
        objectArray[19] = "%\u0003\u000b1\u0005\u001a9\u0019\tm\u001f\u000e)\u001aB|\u0018\u001d/_\u001fz\u0003\u001b#\u001f\u000b1$\n>\u0005\u0005q\u0010";
        objectArray[20] = "+w8\u0005Z\u007f x)J;q+s-\u0010";
        objectArray[21] = "*sx\u007f\u0003s6iz#\u0019g&j12\u001do ok\u007f\u0010v,/z'\u0014h1r12\u001do ok\u007f4p ok\u0005\u0018k sL!\u0014c!";
        objectArray[22] = "\u001c\u001e\u00040e\"\u0017\u0011\u0015\u007f\t!\u0019\u0013\u00170%";
        objectArray[23] = "iG\\\u0015,\u0005u]^I6\u0011e^\u0015X1\u0002c\u001bH^*\u0004o[\\\u0015\u001c\u001fiY^Z0#cAOR0\u0017";
        objectArray[24] = "\ri>'JS\u0011s<{PG\u0001pwjWT\u00075*lLR\u000bu>'}H\u0017v\nlLR\u000bu>";
        objectArray[25] = "/HB\u0006hw$GSI\u0015o7@Z\u0000";
        objectArray[26] = "ElSm\u000f+YvQ1\u0015?Iu\u001a \u00117Op@m\u00143Zr\u001a\u0269";
        objectArray[27] = "(gh;\bU(g\u007fg\u0004Z2,\u007fy\u0004O5]*&]";
        objectArray[28] = "\u0012\u0017v\nWD\u000e\rtVMP\u001e\u000e?GJC\u0018KdPL]\u000eK\\EQY(\u0011xHV";
        objectArray[29] = "\r^=\u0001-.\u0011D?]7:\u0001GtL32\u0007B.\u000166\u0012@t\u0436";
        objectArray[30] = "+zx([9+zotW611ojW#6@=4\u000fg";
        objectArray[31] = "INj\u001bH~IN}GDqS\u0005}YDdTt,\u0006\u001d";
        objectArray[32] = "fcg %+mlvoB3ipp#g\"";
        objectArray[33] = ";3Rz#\\%;H5_H?6Kv";
        objectArray[34] = "tG\u001f2\u000e@\u007fH\u000e}f@qG\u001d";
        objectArray[35] = "'D\u0000w@\n9L\u001a8'\u000b(W\u0017b\u0001\r";
        objectArray[36] = "R+>B`\bN1<\u001ez\u001c^2w\u000f~\u0014X7-Bs\rTw,\u0018{\u0011Nw\t\u0000s\u0004X+\f\u0018{\u0011N";
        objectArray[37] = "M_";
        objectArray[38] = "\t\u001ejm\u000ez\u0015\u0004h1\u0014n\u0005\u0007# \u0013}\u0003B~&\b{\u000f\u0002jm2z\u000b\u000eh1/j\u0012\u0018d-\u001b";
        objectArray[39] = "\u001a{pnM{\u0006ar2Wo\u0016b9#Sg\u0010gcnVc\u0005e9\u04f5";
        objectArray[40] = "x[K3\u0004IdAIo\u001e]tB\u0002~\u001aUrGX3\u0017L~\u0007Jx\u0017Hb[I3\u001bSs\\@xXhxNKq\u0013]uEIP\u0019XbEI";
        objectArray[41] = "\n~>tW\u0017\u0016d<(M\u0003\u0006gw9I\u000b\u0000b-tD\u0012\f\"89F\u0007\u0016\u007f6(VL\u0000b-3Q\u001bKE\u00143]\u000b\u000b@69D\u000e5`8#@\u0010";
        objectArray[42] = "Lv]x9uLvJ$5zV=J:5oQL\u001bnf$";
        objectArray[43] = ".G\u0010;\u0019Y2]\u0012g\u0003M\"^Yv\u0007E$[\u0003;\n\\(\u001b\u0012c\u000eB5FY{\u000eX6Z\u0005~Ei7P\u0019a;M\"^\u0012a";
        objectArray[44] = "\u000f\u000b\u0017n`\u001b\u000f\u000b\u00002l\u0014\u0015@\u0000,l\u0001\u00121Qu4D";
        objectArray[45] = "#`}PQ1?z\u007f\fK%/y4\u001dO-)|nPB4%<{\u001d@!?au\fPj<sy\u0015F0b[W\u0017[-\"A\u007f\fU!>pu\u000bM \u0001}l\u001bs(-k\u007f\fs%/y\u007f\n";
        objectArray[46] = "\u001bB\u0017\u0015A8\u0005J\rZ#$\u0002W";
        objectArray[47] = "\u007f=A6\u0006.\u007f=Vj\n!evVt\n4b\u0007\u0006-Xu";
        objectArray[48] = "4C-\u001atZ*K7U<Z0A/\u00125Apr)\u001e>F=C/\u001e";
        objectArray[49] = "\u001e\u000b";
        objectArray[50] = ",L\u0005c(\u007f0V\u0007?2k UL.6c&P\u0016c;z*\u0010\u0004(;~6L\u0007c7e'K\u000e(tG,Z\u0017!?I\"J\u0007*5x:";
        objectArray[51] = "!70PV@=-2\fLT-.y\u001dH\\++#PEE'k\"\nMY=k\u001e\u0010T@:\u0007\"\u0017HQ+7";
        objectArray[52] = "sf\u001f/\u000fkmn\u0005`Gkwd\u001d'Np7E\u0006!M{xi:;Qnun\f<";
        objectArray[53] = "<Y{2Er Cyn_f0@2\u007f[n6Eh2Vw:\u0005zyVs&Yy2Zh7^py\u0019J<OipR";
        objectArray[54] = "\u0014\u0015A\u007f\u000b\u0001=,]e\t]'8MfBL +K#\u001fJ;-Gc\u000b\u0001\u001c<Zy\u0005A(b";
        objectArray[55] = "\u001b:-dG\f\u0007 /8]\u0018\u0017#d)Y\u0010\u0011&>dT\t\u001df?>\\\u0015\u0007f%(_\u001c\u0017<9df\u001a\u0006'&&W\u0018\u0006";
        objectArray[56] = "4\u0018HhD[4\u0018_4HT.S_*HA)\"\u000eu\u001a\n";
        objectArray[57] = "1D=h.11D*4\">+\u000f**\"+,~{p{h";
        objectArray[58] = "v\u0018Z%dwv\u0018MyhxlSMghmk\"\u001c8<.";
        objectArray[59] = "(?F4Ft(?QhJ{2tQvJn5\u0005\u0003#\u0019/";
        objectArray[60] = "UQ?3\u000bY\u001e\rk${\u0267oYn&CYV\\w7\u0006";
        objectArray[61] = "\u001bLr\u001dS`P\u0010&\n#\u0157!D2\u0001H2JNq\u0003#<G\u00148\u0004L<\u0018\u0016qa";
        objectArray[62] = "P`\u0006{+FZ#\u0004\u0010\u007f@Cx\u0001|M\u0017\u0003(\\ \u001a\u0012Y'\u0014uu\u0012\u0006%]\u0010";
        objectArray[63] = "!~\"d,l|xo{\u0011\f\u001cDZX\\W!~\"d,l|xo{";
        objectArray[64] = "T{gWl+\u0002qyN\u0003>]v\u007fDj2dx\u007fTnT\u0005w$[f;\u0005(&\u0012\u0003";
        objectArray[65] = "jm6~\u007fLj.c3\u0006Sa:i`Q\u0004;j4\f7Vk607j\u0006z&";
        objectArray[66] = "3q:9mkcv2&9\u0001o'v!2m]s2ye?\nw0#9ns/g %\u00013q:9mkcv2&9\u0001";
        objectArray[67] = "u5}{:Un'm3Z\u047f\u0016i`4(Kyi?6a";
        objectArray[68] = "V\u0013,eX?\u000b\u0015azeZ~5\\S!M7\u0012}&\u00179\fO{k\b";
        objectArray[69] = "d\\f\u001c\rqn\u001fdwYwwDa\u001bk'4\u001e6w\u0003|4Vc\u0018\u0003#6\u001f\u0006\u001cLewH;\u0012\u0007+;$";
        objectArray[70] = "J5k\u0014G\bQ,pS:\u0011F;{JV#\u0011\u007f+\u0014\u0000tH:`\u001c[EA>iD:\u0010[?c\\B\u0006\u0014? -_\u0019L:q\u0016V\u000eS\u007f\u001b";
        objectArray[71] = "\\\u0016$\u001du\u0003VU&v!\u0005O\u000e#\u001a\u0013R\bU~ODYX\u0005%K\u007f\u0004\b\u00145v";
        objectArray[72] = "a+n]8\u0011tj$VV\u001ap/|U:($i&\ff\u007f,8wSkDqhfCVNv8}\u000fm\u0013&)m2";
        objectArray[73] = "E\\\n|RxR\b\u0014;ni/R^$\u0013eR\u0006Z*^\u0018";
        objectArray[74] = "3Gs%\u0000QeMm<oP4Ir6(@]\u0012id\u001dK2\u00126fT.3Gs%\u0000QeMm<o";
        objectArray[75] = "[\u0017AQIK\u0004QT\u0010\u00116\u0007AA\u000bIZ5\u0016\u0003Q\u0016\bb\u0015\u0000\u0006\u0013H\u0018G\u0007\u0002OJb\u0015\u0006[V\u000e\bE\u0001SIZb\u0015\u0001[HR\u0018P\u0007\u0007\u0014]b\u0013[T\\S\r\u0013\u0004V\u00156";
        objectArray[76] = "]Y:\u001fT\u0004\u0000_w\u0000iXFUj\u000b\u0000[<\u00041\u000f\u0005PE\\f\f\u0019?";
        objectArray[77] = "/j|\u0014\u0001\u001c%)~\u007fU\u001a<r{\u0013gNp\"$G0F+y}B\u000b\u001b{hm\u007f\u0001\u001c+s!D\\L:c\u001cN[\u001c!/'\u0013\u000b\r1\u0012w\u000fO\u000b,/yD\u0001G@";
        objectArray[78] = "~F\"=p\u001a;O# \r_jX\u001e.vEmE$.qU\u0007\u001dxvn\u001fy\u0018/-vH\u0007]\"-\u007fY9\u0018+,b$";
        objectArray[79] = "t\u001fj\u0011\tE~\\hz]Cg\u0007m\u0016o\u0010#Z;z\u0001\u001fj\u001dp\u0015\u0007NtW\nE^\u0011i\u0002eE\u0001\u0013 g";
        objectArray[80] = " Q\u001f4_\u0015}WR+bc\u0007mo\u001a3. Q\u001f4_\u0015}WR+";
        objectArray[81] = "OpM9#bX$S~\u001fbLnccecWrExvfds[yc\u0002\u001as\u001cvzm\u001a,\u001e?\u001f";
        objectArray[82] = "Z(;K\u00071Pk9 S7I0<La`\u000ekb\u001f6k^;:\u001d\r6\u000e** ";
        objectArray[83] = "$7+\u0006WYok\u007f\u0011'\u04c9\u001e;)\u001fZGco-\u0011\u0017";
        objectArray[84] = "\u0016\u007f?|#\u001a]#kkS\u0175,)lk2D\u0017t<z\"";
        objectArray[85] = "cR\u0007NK'jV\u000e\u0016*smS\u001c\u0018FA=\u001fEG*)f\u0010\u000e\u001aE)9\u0012G\u007f";
        objectArray[86] = "\u007f?Dllsu|F\u00073y}#HPc +w$66sqz\u001fkfba";
        objectArray[87] = "\u0001W9>A-\u0017\u00189}00\b[!!\\\u0002\\\u001fxz0d\u000eL {\u000b9^]0FT%\u001d_0>Bj\u001d\u001cA";
        objectArray[88] = "[(kBn?CueCQ.Vk\u0017G*9_~*x8%Fz[F 0_/6K!'\u000b\u0017";
        objectArray[89] = "hbhK[\n#><\\+\u01c1Rj9^\u0013\nko OV";
        objectArray[90] = "v~jr\u0015V=\">ee\u02dcLv;g]Vus\"v\u0018";
        objectArray[91] = "`[\u0002\u000fe\\iL\u001dJ\u000f\u0006y[\u001f\u001bs\u0000\u007f6\u0002\f\u007f\be\u000e\u0004\u000bq\n\u0005";
        objectArray[92] = "q\u001bk\u000e1E:G?\u0019AmKC5M3C$CjOz";
        objectArray[93] = "q^qCW\u0016.\u001dkMT.2\u000bc\u0013KR%\u001cW\u001fLR)\u0000c\t0\u0017q\u0003`\u001eJ\u001evZ3N0E8\u0019p\u001e\rKsW<r";
        objectArray[94] = "h6\u000eo>_bu\f\u0004jY{.\thX\r7q_5\u000f^=u\u001c}~^~ Q\u0004dDx2\u00029j\u000f6~n";
        objectArray[95] = "dZFAI7b]HC)oj_pCYs\u0003\u001bP\u0011[jl\u001b\u000f\u0013\u0012\u000f";
        objectArray[96] = "\b[F=\u001e2\b\u0018\u0013pg-\u0003\f\u0019#0zY\\EOV(\t\u0000@t\u000bx\u0018\u0010";
        objectArray[97] = "v\u000bnW\u00162bHmHv0cJCZ\u0012;BWvO\u001f9e[\rXL:sKp\fH4>6";
        objectArray[98] = "<Dvv>v6\u0007t\u001da|>XzJ2,c\r\u0016,dv2\u0001-q4g\"";
        objectArray[99] = "\tS^]cj\u0012JE\u001a\u001es\u0005]N\u0003rAX\u001a\u0014\\\u001e/S\u0011V\\t\u007fT\u0019I\b\u001e/S]\u0014\u0003cp\u0015HU[\u001e";
        objectArray[100] = "\b@\bL\u0012]C\u001c\\[bT2\u0016[[\u0003\u0003\tK\u000bJ\u0013>";
        objectArray[101] = "\"\u0017Y\u007f\u0003 ?\u001aZ9lo-\u000e\u001ak+\u007fD\u0001]c\u0011l9UYm\\\u0011\"\u0017Y\u007f\u0003 ?\u001aZ9l";
        objectArray[102] = "\n(e\u00129:At1\u0005I\u03e806?\f;$\u000es6\r&";
        objectArray[103] = "H8\u000e.y\u0011\u0003dZ9\t\u001breGi4C\b0W6krH.\ro8\b\u001d>R0\t";
        objectArray[104] = "[E);5ZQBq M\u0481!\u0013t{?^N\u0013+yv";
        objectArray[105] = "z_K\"~=$IW2F>#V;;|>7[Fox0z&Pj#&7[\u0004n-kJM\u00015;&7\u0019\u0005;v[";
        objectArray[106] = "8p\n)\u0000\r2wR2x\u01b7BcXm\u0007\u0014#i_5\u001c";
        objectArray[107] = "\u0014e0|\u0016\u001f\u0011 2;,@@cmd@r\u0010\"23,\u0018\u0017}alU@@~}\u0003";
        objectArray[108] = "9dKcSSe;P}#\u00a0\u0004?\u000bwO\u0007~6\f.\u001cW\u0004";
        objectArray[109] = "_7\u0012\"00Jt\u0000\u007fS(^\u0019\bp<-H)o 5vW \u0000 jt\u001eE";
        objectArray[110] = "A2n@+\u000fUqm_K\rTsLB3\u001fE\u000fgA%_\u0005op\u0015;\u00189";
        objectArray[111] = "/]\u001f\r.\r9\u0012\u001fN_\u0010&Q\u0007\u00123\"r\u0015^O_D F\u0006Hd\u0019pW\u0016un\u001e LZN3N1\\gD4\u001e*\u0010\\\u0019d\u000f:-\u0003\u0005'\r:U\u0015J'NK";
        objectArray[112] = "\u0002JFgWHI\u0016\u0012p'\u041f8G\u001bu\u001a\u0017XPOk]+Q\u0013F&CEI]A+'\u001aSF\u001f&\u001cG\u0003W\u000f\u001bL[GQ\u0012&B\u0010\t\u001d~";
        objectArray[113] = "6 xd_b6c-)&v1f#qJDe\"y/\u001a\u0013mq(w\u001b(0!9g&";
        objectArray[114] = "\u001c^x\u0019\"A\f\u0018)F\u0018\u0018\u0001Zt\u0019u2\u000eBH\u0006q\u0003\u001b\u007fk\u0000y\u001f\u001bEu\u0015\u0018F\u0001\u001ba\u001fwF^\u0019(z";
        objectArray[115] = "\u000fz@Q<j\u00059B:hl\u001cbGVZ8P=\u0011\n\rkZ9RC|k\u0019l\u001f:";
        objectArray[116] = "\"*$-yO(i&F-I12#*\u001f\u001eqo}{H\u001dvb<~\"Mqj#*H";
        objectArray[117] = "~X\u001e\tk*r\u0002\u001aJS\u001dK6*>\u001e\u001ePh\u0015K**4\u001a\u0019\u0011.i";
        objectArray[118] = "[xV]\u0002,\u0010$\u0002Jr\u00b4a.\u0005J\u0013rZsU[\u0003";
        objectArray[119] = "/\u0018.\u0018%\u0010%[,sq\u0016<\u0000)\u001fCEyZ~s+\u001d\u007f\u0012+\u001c+B}[N";
        objectArray[120] = "\"}$=?)(&$ Oy#a\u0001++k#\u001d3<2s/d-~swN";
        objectArray[121] = "\u0011\u0019]1C]L\u001f\u0010.~!6.#\u00199;65l\"\u001eW\u0002DW\u007f\u0018\u001a\u001d";
        objectArray[122] = "o(;-s\u0019nx;(L\u0010qf'KqQrx%2)\u0006qdJ";
        objectArray[123] = "\u001f*\u007f\u001e\u001aP\u00048n]\u007f\u000f\u000e*K\t\u0014\u0003\u000e*\u0013\u001d\u0006\u0011^1}\t\u0002\u0019\rV";
        objectArray[124] = "=VPLL)\"WE\u0018r;.Tj}C+(I\u0006F\u001e{9Y;\u0016\u0002??D\u0006\u0018Iqs(";
        objectArray[125] = " i>\"\u0003{fmq>cy}ok*4.\"20F\u0002el;r:\u0019|w|";
        objectArray[126] = "^\u0006\u0005\n\u001d\u0010R\n\u0001Oa\t[\u000b\u0004\u0019aBW\u001d\u0003HZ\u001f\u0007\f\u0013u\\I^\u001a\r\f\u0004\u001e]\u0006bD\n\u0018]KY\u0019Z\tMv";
        objectArray[127] = "\u001bsM'FVP/\u001906\u017a!.\u0012cJEBeN7]";
        objectArray[128] = "H\u001c;a8hPR<l\\}L^F; gFD\u00036f=S[r6%h\u001e\"h,#zM\u001ffgm6!";
        objectArray[129] = "\u001aD3?\u0000LQ\u0018g(p\u01b8 Lb*HL\u0019I{;\r";
        objectArray[130] = "3$\r5?X9g\u000f^k^ <\n2Y\reeW^7\u0002-&\u001711S3lmgt\u000e#fWb1\fd\\";
        objectArray[131] = "b\u0010\u0005[I_<\u0006\u0019KqB3\u000fu\u0018\u001aR3TNEJC#iDB\u001aXoR\u0019\u0012\u000bHR";
        objectArray[132] = "\u0015kbY7\u001d\u0002k3\u0013^\u0003\u001e%.e:\u0002\u001a)R@d\u0000\u000e(/\u0014`\u000eCU";
        objectArray[133] = "J~t+(}R0s&L|N<\tq0rD&L|v(Q9=|5}\u001c@";
        objectArray[134] = "<L\t\u000fgC<\u000f\\B\u001e\\7\u001bV\u0011I\u000bmK\b}/Y=\u0017\u000fFr\t,\u0007";
        objectArray[135] = "\u0006Sdv\u0019OCU8*\u00165Q\u000e9t\u0011b\u0006Vl+F5\u0006Sdv\u0019OCU8*\u0016";
        objectArray[136] = "$\u0004\u0018\u00188~q\u0002\b@Do~\u000b\u0006I\u0013<.^^%}0n\u001c\u0018J{apV";
        objectArray[137] = "\u0005t\u0016XF\u0011Xr[G{G\u001diNN\u0000*\bjZO\u001aS\u0016(\u001bK{\u0015\u0002+UO\u0014\u0015])\u001c*";
        objectArray[138] = "a:\u001bWWi*fO@'\u021f[bE\u0014Uo4b\u001a\u0016\u001c";
        objectArray[139] = "#*\u0007_\u0010k.*\u0011\u0011|{#.&W\u0011m\"R\u0016\u0015\u0019}3/B\u0011\u00170N9\rP\u0000ls7F\u001eL\u0000";
        objectArray[140] = "\u001f\u0012e\u0014c6\u0015Qg\u007f<<\u001d\u000ei(leIP\u0005Bh?\u001c\u0005|\u001a?<\u0000";
        objectArray[141] = "Y\\n9hb\u0007Jr)P\u007f\u0010_bKao\u0002D#p<?\u0013T\u001ez;o\b\u0018%'k~\u0018%";
        objectArray[142] = "\u001162guZ\u0005u1x\u0015X\u0004w\u001dboZ\u0002w0ds^\rP)nx[i::ht\nRgjyd7\u0018mhj-\u0006R6`\u007f\u0015";
        objectArray[143] = "e\u0018*l&}x\u0015)*I\"g\u0002}i\u0017%g\u0018y\u0015\"vf\u0018ihvrhU\u0014";
        objectArray[144] = "\u000f<\u001b8QPD`O/!\u04985f\u0019&M\\L>N%Q";
        objectArray[145] = "X+\u0004K\u0013{Rh\u0006 G}K3\u0003Lu-\bbU \u001dv\b!\u0001O\u001d)\nhd";
        objectArray[146] = "itx`S%~ f'o>e|\u007f>\u000e#l\u0011);P7f~)dR~\u0003";
        objectArray[147] = "\u0001&f3jB\u000bedX5H\u0003:j\u000ff\u0018Q`\u0006g=\u0016\u001c;igb\u0014U";
        objectArray[148] = "\">\u0004B8Ed:K^XG\u007f8QJ\u000f\u0010!o\t&7Q~>\u0004M=\u0012|";
        objectArray[149] = "\u000b\u001e[nQp\u001cJE)m`a\u0010\u000f6\u0010m\u001cD\u000b8]\u0010";
        objectArray[150] = ":)2;A\u001e7)s/,^H%x'HJ%(y0\u001cr(4x2\u0014\u001f%5of,";
        objectArray[151] = "]cEP\u0013h\u0003uY@+e\na5\u0013@e\f'\u000eN\u0010t\u001c\u001a\u0004I@oP!Y\u0019Q\u007fm";
        objectArray[152] = "\u0004|0\u0000W9Zj,\u0010o:]u@C\u00044U8{\u001eT%E\u0005q\u0019\u0004>\t>,I\u0015.44+\u0019\u000eb\u000fi{\b\u001e_";
        objectArray[153] = "Ug\u0005V\u000eU_$\u0007=ZSF\u007f\u0002Qh\u0002\u0007$\\\f?T\u0000$\u0017DNTCqZ=TNEc\t\u0000Z\u0005\u000b/e";
        objectArray[154] = "q6/#!r{u-Hutb.($G$!qvH/\u007f!<*'/ #uO";
        objectArray[155] = "J\u0010m%\t2K@m 6!Nay;J15\u0013z|D%Z\u0013%~\r@";
        objectArray[156] = "\u0002\u001630\ty\u001cW3>n#\u0010\u0013\"2\u0002\u0011FT}oUFL\u0004)4S}\u0011T8$nw\u0016\u0004#hU*F\u00153U";
        objectArray[157] = "M`I\u0012v\u0002HyXW\u0015@Ou~KnZHhDKiJ\"0\u0018\u0013v\u0000\\5OHnW\"fIC-X\u001bcPRh;";
        objectArray[158] = "F[*`\t>\r\u0007~wy\u021a|S{uA>EVbd\u0004";
        objectArray[159] = "5pHg\" s*Tae\u001b JRsj\u007f4'_r}+\f*Cs\u007f#a'Bd+\u001b";
        objectArray[160] = "O+(=(^[h+\"H\\Zj\u000782^\\j*>.ZSM34%_7}q<5NJ)u2x3\u0006} 8u\b[-1(HBQ/\"ay\b\n'7Y";
        objectArray[161] = "=K\u001b@IP&Y\u000b\b)\u00ce^G\tY\u0011HgB\u0010HT";
        objectArray[162] = "[Lsok5\u0005Zo\u007fS/\fojq2:\rN\u0003,88\n\b8qh)\u001a52v82V\u000eo&)\"k";
        objectArray[163] = "]Kn\u0001/QW\blj{WNSi\u0006I\u0000\t\b7Z\u001e\u000bYXoW%V\tI\u007fj";
        objectArray[164] = "qZ_\\\u001bY:\u0006\u000bKk\u0275K]X\u0010\u000f\u00055E\u0005\u001e\u000e";
        objectArray[165] = "o\fpV7(eOr=c.|\u0014wQQ~0N!=b3x\faEt|xO\u0010";
        objectArray[166] = "mkO'K9vrT`6 ae_yZ\u0012<\"\u0004%6&qb\u000e\u007f\u0007/ukV\u001eR5taNfDzt\"?n]$2v\u0007dF(c\u0019@\"G#3kArG&\f";
        objectArray[167] = "tu6t\t\u0011~64\u001f]\u0017gm1soA%1k#8\u0011!h+bEE%ff\u001f";
        objectArray[168] = "P{u\u0003\u0003WZ8whWQCcr\u0004e\u0001\u00008$hQAD2tYXEMj\u0015\u0003\bYB~hW\fW\u000f\u0003";
        objectArray[169] = "J\u001b_PyJ\u0001G\u000bG\t\u017epA]NeF\t\u0019\nMy";
        objectArray[170] = "Y]E\u000bK\u001eBOUC+\u001c:]]\u0000[\u0005AFO\u0010\u0013";
        objectArray[171] = "'T\u0011|U\f\u007f\b\u0017%lRsmN.]Sx\u0001\b*\u0012O";
        Object[] objectArray2 = objectArray;
        objectArray[172] = "DhMYBUN+O2\u001d_FtAeN\u000f\u001a*-\r\u0015\u0001YuB\rJ\u0003\u0010";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Speed.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Speed.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Speed.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Speed.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Speed.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Speed.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Speed.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Speed.o(clazz3, string2, clazz2)) != null) {
                    Speed.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Speed.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Speed.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Speed.D(1410133791654306L, 0L);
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
        Method method = Speed.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Speed.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Speed.C(l, l2);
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
                clazz3 = Speed.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Speed.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Speed.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Speed.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Speed.D(1410133791654306L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Speed.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Speed.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Speed.D(1410133791654306L, 0L);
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
            if (c == '\u00f9' || c == '\u00c8' || c == '\u00eb' || c == '\u00e6') {
                field = Speed.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00eb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Speed.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Speed.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Speed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Speed.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Speed.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Speed.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

