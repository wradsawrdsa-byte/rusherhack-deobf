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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1787;
import net.minecraft.class_1893;
import net.minecraft.class_2596;
import net.minecraft.class_2675;
import net.minecraft.class_2767;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinFishingHook;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$285;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoFish
extends ToggleableModule {
    private final Timer field143;
    private final BooleanSetting field452;
    private final EnumSetting<Rusherhack$285> invoke84;
    private final BooleanSetting method9;
    private final NumberSetting<Integer> field335;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    @Subscribe
    private void string69(EventPacket$Receive object) {
        block4: {
            block5: {
                long l = a ^ 0xA69EAEB39ABL;
                int n = AutoEat.invoke21();
                AutoFish module_10B7E8 = object2;
                Object object2 = object;
                object = module_10B7E8;
                try {
                    try {
                        if (n != 0) break block4;
                        if (AutoFish.e("\u00fb", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)-9127503335798802858L, (long)l), (long)-9129418775156557304L, (long)l) != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw AutoFish.a(class_1512);
                    }
                    return;
                }
                catch (class_151 class_1513) {
                    throw AutoFish.a(class_1513);
                }
            }
            RusherHackAPI.schedule(() -> ((AutoFish)object).lambda$onPacketReceive$0((EventPacket$Receive)object2));
        }
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x442575569880L;
        return String.valueOf(this.field335.getValue());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field492(EventUpdate eventUpdate) {
        class_1268 class_12682;
        AutoFish module_10B7E8;
        long l;
        block59: {
            Object object;
            int n;
            block58: {
                int n2;
                block53: {
                    block52: {
                        AutoFish module_10B7E82;
                        block57: {
                            boolean bl;
                            block56: {
                                CallSite callSite;
                                block54: {
                                    block55: {
                                        CallSite callSite2;
                                        block51: {
                                            class_1268 class_12683;
                                            block50: {
                                                block49: {
                                                    Object object2;
                                                    int n3;
                                                    block48: {
                                                        block46: {
                                                            block47: {
                                                                block45: {
                                                                    l = a ^ 0x714E8D40F841L;
                                                                    n2 = AutoEat.invoke21();
                                                                    module_10B7E8 = this;
                                                                    n3 = n = module_10B7E8.invoke60();
                                                                    try {
                                                                        try {
                                                                            if (n2 != 0) break block45;
                                                                            if (n3 < 36) return;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw AutoFish.a(class_1512);
                                                                        }
                                                                        n3 = ((Boolean)module_10B7E8.field452.getValue()).booleanValue() ? 1 : 0;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw AutoFish.a(class_1513);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (n2 != 0) break block46;
                                                                                    if (n3 != 0) break block47;
                                                                                }
                                                                                catch (class_151 class_1514) {
                                                                                    throw AutoFish.a(class_1514);
                                                                                }
                                                                                n3 = n;
                                                                                object2 = InventoryUtils.getSelectedHotbarSlot() + 36;
                                                                                if (n2 != 0) break block48;
                                                                            }
                                                                            catch (class_151 class_1515) {
                                                                                throw AutoFish.a(class_1515);
                                                                            }
                                                                            if (n3 == object2) break block47;
                                                                        }
                                                                        catch (class_151 class_1516) {
                                                                            throw AutoFish.a(class_1516);
                                                                        }
                                                                        n3 = n;
                                                                        object2 = 45;
                                                                        if (n2 != 0) break block48;
                                                                    }
                                                                    catch (class_151 class_1517) {
                                                                        throw AutoFish.a(class_1517);
                                                                    }
                                                                    if (n3 != object2) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (class_151 class_1518) {
                                                                    throw AutoFish.a(class_1518);
                                                                }
                                                            }
                                                            n3 = n;
                                                        }
                                                        object2 = 45;
                                                    }
                                                    try {
                                                        if (n3 >= object2) break block49;
                                                        class_12683 = class_1268.field_5808;
                                                        break block50;
                                                    }
                                                    catch (class_151 class_1519) {
                                                        throw AutoFish.a(class_1519);
                                                    }
                                                }
                                                class_12683 = class_1268.field_5810;
                                            }
                                            class_12682 = class_12683;
                                            try {
                                                try {
                                                    callSite2 = AutoFish.e("\u00fb", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)4665416077422835644L, (long)l), (long)4658888984660360162L, (long)l);
                                                    if (n2 != 0) break block51;
                                                    if (callSite2 == null) break block52;
                                                }
                                                catch (class_151 class_15110) {
                                                    throw AutoFish.a(class_15110);
                                                }
                                                callSite2 = AutoFish.e("\u00fb", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)4665416077422835644L, (long)l), (long)4658888984660360162L, (long)l);
                                            }
                                            catch (class_151 class_15111) {
                                                throw AutoFish.a(class_15111);
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        object = AutoFish.e("y", (Object)callSite2, (long)4664123305103005654L, (long)l);
                                                        if (n2 != 0) break block53;
                                                        if (object != false) break block52;
                                                    }
                                                    catch (class_151 class_15112) {
                                                        throw AutoFish.a(class_15112);
                                                    }
                                                    callSite = AutoFish.e("y", (Object)AutoFish.e("\u00fb", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)4665416077422835644L, (long)l), (long)4658888984660360162L, (long)l), (long)4662201214773042133L, (long)l);
                                                    if (n2 != 0) break block54;
                                                }
                                                catch (class_151 class_15113) {
                                                    throw AutoFish.a(class_15113);
                                                }
                                                if (callSite == null) break block55;
                                            }
                                            catch (class_151 class_15114) {
                                                throw AutoFish.a(class_15114);
                                            }
                                            AutoFish.e("y", (Object)Globals.mc.field_1761, (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)4665416077422835644L, (long)l), (Object)((Object)class_12682), (long)4663663808052821084L, (long)l);
                                            AutoFish.e("y", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)4665416077422835644L, (long)l), (Object)((Object)class_12682), (long)4664444881002553931L, (long)l);
                                            return;
                                        }
                                        catch (class_151 class_15115) {
                                            throw AutoFish.a(class_15115);
                                        }
                                    }
                                    callSite = module_10B7E8.invoke84.getValue();
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (callSite != Rusherhack$285.NORMAL) return;
                                                bl = ((IMixinFishingHook)((Object)AutoFish.e("\u00fb", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)4665416077422835644L, (long)l), (long)4658888984660360162L, (long)l))).isBiting();
                                                if (n2 != 0) break block56;
                                            }
                                            catch (class_151 class_15116) {
                                                throw AutoFish.a(class_15116);
                                            }
                                            if (!bl) return;
                                        }
                                        catch (class_151 class_15117) {
                                            throw AutoFish.a(class_15117);
                                        }
                                        module_10B7E82 = module_10B7E8;
                                        if (n2 != 0) break block57;
                                    }
                                    catch (class_151 class_15118) {
                                        throw AutoFish.a(class_15118);
                                    }
                                    bl = module_10B7E82.field143.ticksPassed(5);
                                }
                                catch (class_151 class_15119) {
                                    throw AutoFish.a(class_15119);
                                }
                            }
                            if (!bl) return;
                            module_10B7E82 = module_10B7E8;
                        }
                        module_10B7E82.string149(class_12682);
                        return;
                    }
                    AutoFish module_10B7E83 = module_10B7E8;
                    object = module_10B7E83.field143.ticksPassed((Integer)module_10B7E83.field335.getValue());
                }
                try {
                    try {
                        if (n2 != 0) break block58;
                        if (object == false) return;
                    }
                    catch (class_151 class_15120) {
                        throw AutoFish.a(class_15120);
                    }
                    object = AutoFish.e("y", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)4665416077422835644L, (long)l), (long)4662248119832222604L, (long)l);
                }
                catch (class_151 class_15121) {
                    throw AutoFish.a(class_15121);
                }
            }
            try {
                try {
                    if (object != false) return;
                    if (class_12682 != class_1268.field_5808) break block59;
                }
                catch (class_151 class_15122) {
                    throw AutoFish.a(class_15122);
                }
                InventoryUtils.setHotbarSlot(n - 36);
            }
            catch (class_151 class_15123) {
                throw AutoFish.a(class_15123);
            }
        }
        AutoFish.e("y", (Object)Globals.mc.field_1761, (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)4665416077422835644L, (long)l), (Object)((Object)class_12682), (long)4663663808052821084L, (long)l);
        AutoFish.e("y", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)4665416077422835644L, (long)l), (Object)((Object)class_12682), (long)4664444881002553931L, (long)l);
        module_10B7E8.field143.reset();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int invoke60() {
        reference v1;
        block17: {
            CallSite callSite;
            long l = a ^ 0x721A1B8B1E99L;
            AutoFish module_10B7E8 = callSite2;
            float f = -1.0f;
            int n = AutoEat.invoke21();
            int n2 = -1;
            Object object = callSite = 45;
            while (object >= 36) {
                block20: {
                    block21: {
                        block18: {
                            CallSite callSite2 = AutoFish.e("y", (Object)((class_1703)((Object)AutoFish.e("\u00fb", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)-6456226309933313692L, (long)l), (long)-6454257844450105160L, (long)l))).method_7611((int)var6_9), (long)-6457261265761190451L, (long)l);
                            try {
                                reference tmp0;
                                block19: {
                                    try {
                                        try {
                                            try {
                                                v1 = AutoFish.e("y", (Object)callSite2, (Object)AutoFish.e("\u00d3", (long)-6455446959192748371L, (long)l), (long)-6455642503590406102L, (long)l);
                                                if (n != 0) break block17;
                                                if (n != 0) break block18;
                                            }
                                            catch (class_151 class_1512) {
                                                throw AutoFish.a(class_1512);
                                            }
                                            if (v1 != false) break block19;
                                        }
                                        catch (class_151 class_1513) {
                                            throw AutoFish.a(class_1513);
                                        }
                                        if (n == 0) break block20;
                                    }
                                    catch (class_151 class_1514) {
                                        throw AutoFish.a(class_1514);
                                    }
                                }
                                v1 = (tmp0 = AutoFish.e("\u00b5", (Object)callSite2, (long)-6457009567268269056L, (long)l) * 100.0f - 1.0f) == 0 ? 0 : (tmp0 < 0 ? -1 : 1);
                            }
                            catch (class_151 class_1515) {
                                throw AutoFish.a(class_1515);
                            }
                        }
                        try {
                            block22: {
                                try {
                                    try {
                                        if (n != 0) break block21;
                                        if (v1 >= 0) break block22;
                                    }
                                    catch (class_151 class_1516) {
                                        throw AutoFish.a(class_1516);
                                    }
                                    if (n == 0) break block20;
                                }
                                catch (class_151 class_1517) {
                                    throw AutoFish.a(class_1517);
                                }
                            }
                            v1 = AutoFish.e("\u00b5", class_1893.field_9114, (Object)callSite2, (long)-6456146539317775614L, (long)l) + AutoFish.e("\u00b5", class_1893.field_9100, (Object)callSite2, (long)-6456146539317775614L, (long)l);
                        }
                        catch (class_151 class_1518) {
                            throw AutoFish.a(class_1518);
                        }
                    }
                    float f2 = (float)v1;
                    try {
                        object = f2 == f ? 0 : (f2 > f ? 1 : -1);
                        if (n != 0) continue;
                        if (object <= 0) break block20;
                    }
                    catch (class_151 class_1519) {
                        throw AutoFish.a(class_1519);
                    }
                    f = f2;
                    var5_7 = var6_9;
                }
                object = --var6_9;
            }
            v1 = var5_7;
        }
        return (int)v1;
    }

    public AutoFish() {
        super(RusherhackImpl26.field571("ttAnshFi"), "Automatically reels your fishing rod", ModuleCategory.PLAYER);
        long l = a ^ 0x2B9F0DC84A6BL;
        long unused0 = 0x7D96B202D99800E0L ^ l;
        long unused1 = 0x28CDAF8260E050ACL ^ l;
        AutoFish module_10B7E8 = this;
        long unused2 = 0x658F78435EE2E9E2L ^ l;
        this.method9 = new BooleanSetting(RusherhackImpl26.field571("<enc:d5f3118>"), (3 & 4) != 0);
        AutoFish module_10B7E82 = this;
        long unused3 = 0x5C030F3F2F28B1B7L ^ l;
        module_10B7E8.field452 = new BooleanSetting("AutoSwitch", (4 ^ 5) != 0);
        AutoFish module_10B7E83 = this;
        long unused4 = 0x1D2AE561750327D5L ^ l;
        this.field335 = new NumberSetting<Integer>(RusherhackImpl26.field571("<enc:50b03929>"), (int)20, 3 & 4, (int)30);
        AutoFish module_10B7E84 = this;
        long unused5 = 0x3AE6F142DF18D3D3L ^ l;
        this.invoke84 = new EnumSetting<Rusherhack$285>("Mode", Rusherhack$285.NORMAL);
        AutoFish module_10B7E85 = this;
        this.field143 = new Timer();
        Setting[] settingArray = new Setting[4];
        settingArray[3 & 4] = this.method9;
        settingArray[2 ^ 3] = this.field452;
        settingArray[2] = this.field335;
        settingArray[3] = this.invoke84;
        AutoFish.e("y", (Object)this, (Object)settingArray, (long)-965618429932250185L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ void lambda$onPacketReceive$0(EventPacket$Receive object) {
        int n;
        class_1268[] class_1268Array;
        int n2;
        AutoFish module_10B7E8;
        long l;
        block54: {
            double d;
            block52: {
                double d2;
                double d3;
                block51: {
                    Object object2;
                    double d4;
                    block49: {
                        block50: {
                            block48: {
                                class_2596<?> class_25962;
                                block47: {
                                    class_2596<?> class_25963;
                                    Rusherhack$285 enum_D2DF4B;
                                    Object object3;
                                    block41: {
                                        block43: {
                                            block42: {
                                                double d5;
                                                block46: {
                                                    class_1268[] class_1268Array2;
                                                    block44: {
                                                        block45: {
                                                            l = a ^ 0x63EBE259F3F4L;
                                                            module_10B7E8 = callSite;
                                                            CallSite callSite = AutoFish.e("\u00fb", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)5407681384124136457L, (long)l), (long)5409562558702039127L, (long)l);
                                                            n2 = AutoEat.invoke21();
                                                            try {
                                                                object3 = module_10B7E8.invoke84.getValue();
                                                                enum_D2DF4B = Rusherhack$285.SOUND;
                                                                if (n2 != 0) break block41;
                                                                if (object3 == enum_D2DF4B) {
                                                                }
                                                                break block42;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw AutoFish.a(class_1512);
                                                            }
                                                            class_25963 = ((EventPacket)object).getPacket();
                                                            object3 = class_25963;
                                                            try {
                                                                if (n2 != 0) break block43;
                                                                if (!(object3 instanceof class_2767)) break block42;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw AutoFish.a(class_1513);
                                                            }
                                                            class_1268Array2 = class_1268Array = (class_1268[])class_25963;
                                                            try {
                                                                try {
                                                                    if (n2 != 0) break block44;
                                                                    if (class_1268Array2.method_11894().comp_349() == AutoFish.e("\u00d3", (long)5404431579514593000L, (long)l)) break block45;
                                                                    return;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw AutoFish.a(class_1514);
                                                                }
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw AutoFish.a(class_1515);
                                                            }
                                                        }
                                                        class_1268Array2 = class_1268Array;
                                                    }
                                                    d3 = Math.abs(class_1268Array2.method_11890() - AutoFish.e("y", (Object)callSite, (long)5404651565405999860L, (long)l));
                                                    d4 = Math.abs(class_1268Array2.method_11889() - AutoFish.e("y", (Object)callSite, (long)5407049991832359761L, (long)l));
                                                    d2 = Math.abs(class_1268Array2.method_11893() - AutoFish.e("y", (Object)callSite, (long)5404910049058729806L, (long)l));
                                                    try {
                                                        try {
                                                            double d5 = d4 - 0.1;
                                                            d5 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                                            if (n2 != 0) break block46;
                                                            if (d5 > 0) return;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw AutoFish.a(class_1516);
                                                        }
                                                        double d5 = d3 + d2 - 5.0;
                                                        d5 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw AutoFish.a(class_1517);
                                                    }
                                                }
                                                if (d5 > 0) {
                                                    return;
                                                }
                                                break block54;
                                            }
                                            object3 = module_10B7E8.invoke84.getValue();
                                        }
                                        enum_D2DF4B = Rusherhack$285.PARTICLE;
                                    }
                                    if (object3 != enum_D2DF4B) return;
                                    class_25962 = class_25963 = ((EventPacket)object).getPacket();
                                    try {
                                        try {
                                            if (n2 != 0) break block47;
                                            if (!(class_25962 instanceof class_2675)) return;
                                        }
                                        catch (class_151 class_1518) {
                                            throw AutoFish.a(class_1518);
                                        }
                                        class_25962 = class_25963;
                                    }
                                    catch (class_151 class_1519) {
                                        throw AutoFish.a(class_1519);
                                    }
                                }
                                object2 = object = (class_2675)class_25962;
                                try {
                                    try {
                                        if (n2 != 0) break block48;
                                        if (((class_2675)object2).method_11551() != AutoFish.e("\u00d3", (long)5409855117048837407L, (long)l)) return;
                                    }
                                    catch (class_151 class_15110) {
                                        throw AutoFish.a(class_15110);
                                    }
                                    object2 = object;
                                }
                                catch (class_151 class_15111) {
                                    throw AutoFish.a(class_15111);
                                }
                            }
                            try {
                                try {
                                    if (n2 != 0) break block49;
                                    if ((double)((class_2675)object2).method_11549() == 0.0) break block50;
                                    return;
                                }
                                catch (class_151 class_15112) {
                                    throw AutoFish.a(class_15112);
                                }
                            }
                            catch (class_151 class_15113) {
                                throw AutoFish.a(class_15113);
                            }
                        }
                        object2 = object;
                    }
                    d3 = Math.abs(((class_2675)object2).method_11544() - AutoFish.e("y", (Object)callSite, (long)5404651565405999860L, (long)l));
                    d4 = Math.abs(((class_2675)object2).method_11547() - AutoFish.e("y", (Object)callSite, (long)5407049991832359761L, (long)l));
                    d2 = Math.abs(((class_2675)object2).method_11546() - AutoFish.e("y", (Object)callSite, (long)5404910049058729806L, (long)l));
                    try {
                        try {
                            double d = d4 - 0.6;
                            d = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                            if (n2 != 0) break block51;
                            if (d > 0) return;
                        }
                        catch (class_151 class_15114) {
                            throw AutoFish.a(class_15114);
                        }
                        double d = d4 - 0.4;
                        d = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                    }
                    catch (class_151 class_15115) {
                        throw AutoFish.a(class_15115);
                    }
                }
                try {
                    try {
                        if (n2 != 0) break block52;
                        if (d < 0) return;
                    }
                    catch (class_151 class_15116) {
                        throw AutoFish.a(class_15116);
                    }
                    double d = d3 + d2 - 5.0;
                    d = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                }
                catch (class_151 class_15117) {
                    throw AutoFish.a(class_15117);
                }
            }
            if (d > 0) {
                return;
            }
        }
        class_1268Array = class_1268.values();
        int n3 = class_1268Array.length;
        int n4 = n = 2 & 5;
        while (n4 < n3) {
            block53: {
                class_1268 class_12682 = class_1268Array[n];
                try {
                    try {
                        n4 = AutoFish.e("y", (Object)AutoFish.e("y", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)5407681384124136457L, (long)l), (Object)((Object)class_12682), (long)5407590775769761361L, (long)l), (long)5406473401481873508L, (long)l) instanceof class_1787;
                        if (n2 != 0) continue;
                        if (n4 != 0) {
                        }
                        break block53;
                    }
                    catch (class_151 class_15118) {
                        throw AutoFish.a(class_15118);
                    }
                    module_10B7E8.string149(class_12682);
                    return;
                }
                catch (class_151 class_15119) {
                    throw AutoFish.a(class_15119);
                }
            }
            n4 = ++n;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void string149(class_1268 object) {
        block5: {
            AutoFish module_10B7E8;
            block4: {
                AutoFish module_10B7E82;
                long l = a ^ 0x6A3F718F7A2BL;
                Object var0_1 = module_10B7E82;

                module_10B7E82 = this;
                int n = AutoEat.string85();
                AutoFish.e("y", (Object)Globals.mc.field_1761, (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)-4407625156749380138L, (long)l), (Object)var0_1, (long)-4408264307924861386L, (long)l);
                AutoFish.e("y", (Object)AutoFish.e("\u00fb", (Object)Globals.mc, (long)-4407625156749380138L, (long)l), (Object)var0_1, (long)-4408614372318617567L, (long)l);
                module_10B7E82.field143.reset();
                int n2 = n;
                try {
                    try {
                        module_10B7E8 = module_10B7E82;
                        if (n2 == 0) break block4;
                        if (!((Boolean)module_10B7E8.method9.getValue()).booleanValue()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw AutoFish.a(class_1512);
                    }
                    module_10B7E8 = module_10B7E82;
                }
                catch (class_151 class_1513) {
                    throw AutoFish.a(class_1513);
                }
            }
            module_10B7E8.toggle();
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2B47;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoFish", exception);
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
            AutoFish.c[n2] = AutoFish.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoFish.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoFish" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x9E;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoFish", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoFish.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoFish.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoFish" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 17;
            case 1 -> 30;
            case 2 -> 3;
            case 3 -> 11;
            case 4 -> 5;
            case 5 -> 27;
            case 6 -> 49;
            case 7 -> 52;
            case 8 -> 54;
            case 9 -> 20;
            case 10 -> 21;
            case 11 -> 46;
            case 12 -> 32;
            case 13 -> 34;
            case 14 -> 33;
            case 15 -> 45;
            case 16 -> 18;
            case 17 -> 61;
            case 18 -> 31;
            case 19 -> 26;
            case 20 -> 47;
            case 21 -> 51;
            case 22 -> 59;
            case 23 -> 43;
            case 24 -> 36;
            case 25 -> 4;
            case 26 -> 8;
            case 27 -> 28;
            case 28 -> 50;
            case 29 -> 37;
            case 30 -> 55;
            case 31 -> 2;
            case 32 -> 25;
            case 33 -> 24;
            case 34 -> 53;
            case 35 -> 19;
            case 36 -> 62;
            case 37 -> 63;
            case 38 -> 60;
            case 39 -> 48;
            case 40 -> 29;
            case 41 -> 35;
            case 42 -> 42;
            case 43 -> 40;
            case 44 -> 12;
            case 45 -> 9;
            case 46 -> 56;
            case 47 -> 13;
            case 48 -> 16;
            case 49 -> 22;
            case 50 -> 6;
            case 51 -> 23;
            case 52 -> 38;
            case 53 -> 58;
            case 54 -> 44;
            case 55 -> 39;
            case 56 -> 15;
            case 57 -> 10;
            case 58 -> 0;
            case 59 -> 57;
            case 60 -> 14;
            case 61 -> 7;
            case 62 -> 41;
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
        AutoFish.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\fnM:3\u000b\fnZf?\u0004\u0016%Zx?\u0011\u0011T\u000e h";
        objectArray[1] = "\u0018;[ARd\u0018;L\u001d^k\u0002pL\u0003^~\u0005\u0001\u001eZ\f;";
        objectArray[2] = "+q+\u0010pq+q<L|~1:<R|k6Kl\u000f-";
        objectArray[3] = "\u0007\u0007z7Cl\u001b\u001dxkYx\u000b\u001e3z^k\r[n|Em\u0001\u001bz7b|\u001c\u0001twV";
        objectArray[4] = "%|`>7w.sqqVy%xu+";
        objectArray[5] = "s\u0001\f\r8\"o\u001b\u000eQ\"6\u007f\u0018E@&>y\u001d\u001f\r+'u]\u001eW#;o]\"M<2r\u0007\u0004Q3\u0002h\u001a\u0007P";
        objectArray[6] = Integer.TYPE;
        AutoFish.k[6] = "java/lang/Integer";
        objectArray[7] = Void.TYPE;
        AutoFish.k[7] = "java/lang/Void";
        objectArray[8] = "b)\u0007B\u001do~3\u0005\u001e\u0007{n0N\u000f\u0003sh5\u0014B\u0006w}7N\u0274";
        objectArray[9] = "N\u0010h0\u0016KR\njl\f_B\t!}\bWD\f{0\rSQ\u000e!\u0257";
        objectArray[10] = "kJ$\u0015\u0013_wP&I\tKgSmX\u000eXa\u00160^\u0015^mV$\u0015$DqU\u0010^\u0015^mV$";
        objectArray[11] = " g*+&\u0006 g=w*\t:,=i*\u001c=]h6}";
        objectArray[12] = "lb\u001b5b\fgm\nz\u0005\u000erf\n1>";
        objectArray[13] = "\u0002L0({7\tC!g\u00174\u0007A#(;";
        objectArray[14] = Boolean.TYPE;
        AutoFish.k[14] = "java/lang/Boolean";
        objectArray[15] = "\u0010\rfa\u0005J\u0010\rq=\tE\nFq#\tP\r7#y]\u0014";
        objectArray[16] = "\u00118IR\b@\u00118^\u000e\u0004O\u000bs^\u0010\u0004Z\f\u0002\fNS\u0011";
        objectArray[17] = "gZ\u001ew~\u001dgZ\t+r\u0012}\u0011\t5r\u0007z`[k%M";
        objectArray[18] = "\u0004Fj=W\u001f\u0018\\haM\u000b\b_#pI\u0003\u000eZy=D\u001a\u0002\u001alpF\u000f\u0018GbaVD\u000eZyzQ\u0013E}@z]\u0003\u0005rd`M\u0003\u0005SE|J\u0001";
        objectArray[19] = "}y{@D\t}yl\u001cH\u0006g2l\u0002H\u0013`C>\\\u0010W";
        objectArray[20] = "KDF\\I\u001bKDQ\u0000E\u0014Q\u000fQ\u001eE\u0001V~\u0003G\u0015";
        objectArray[21] = "~\u0014\u001c,=Tb\u000e\u001ep'@r\rUa StH\u000ev&MbH/k\"Dc";
        objectArray[22] = ">2\u0004R\u0000P\"(\u0006\u000e\u001aD2+M\u001f\u001eL4.\u0017R\u001bH!,M\u0005";
        objectArray[23] = "PME\u0004^bLWGXDv\\T\fICeZ\u0011QOXcVQE\u0004bbR]GX\u007frKKKDK";
        objectArray[24] = "\rMml\u0019l\u0011Wo0\u0003x\u0001T$!\u0004k\u0007\u0011y'\u001fm\u000bQml)v\rSo#\u0005J\u0007K~+\u0005~";
        objectArray[25] = "<B\u001b\u0013j\u0002 X\u0019Op\u00160[R^t\u001e6^\b\u0013y\u0007:\u001e;Qw\u00152\\\u000f";
        objectArray[26] = "B\u0007\"AAsB\u00075\u001dM|XL5\u0003Mi_=gX\u001e)";
        objectArray[27] = "V8%~\u0016\u001eV82\"\u001a\u0011Ls2<\u001a\u0004K\u0002`gHB";
        objectArray[28] = "FT\u001b\u0004x~FT\fXtq\\\u001f\fFtd[n^\u0012%%";
        objectArray[29] = "3%\b@bv3%\u001f\u001cny)n\u001f\u0002nl.\u001fMY6-";
        objectArray[30] = "qxg3\b'qxpo\u0004(k3pq\u0004=lB\"%\\}";
        objectArray[31] = "\u001e\u007f)GE~\u001e\u007f>\u001bIq\u00044>\u0005Id\u0003EhZ\u001a&";
        objectArray[32] = "\"'\u0000\u0018\b?>=\u0002D\u0012+.>IU\u0016#(;\u0013\u0018\u001b:${\u0012B\u0013&>{.B\u001f'\u0018!\u000eZ\t";
        objectArray[33] = "uB\u0004`l8uB\u0013<`7o\t\u0013\"`\"hxAy8h";
        objectArray[34] = Float.TYPE;
        AutoFish.k[34] = "java/lang/Float";
        objectArray[35] = "(,4-S7466qI#$5}`M+\"0'-\u0157";
        objectArray[36] = "_\u000f\u0006\u0011OYT\u0000\u0017^2AG\u0007\u001e\u0017";
        objectArray[37] = "@\tX%.K\\\u0013Zy4_L\u0010\u0011h0WJ\u0015K%5S_\u0017\u0011\u00ca";
        objectArray[38] = "J\u001e\u0018\u00100fV\u0004\u001aL*rF\u0007Q].z@\u0002\u000b\u0010#cLB\u0019[#gP\u001e\u001a\u0010/|A\u0019\u0013[l^J\b\nR'";
        objectArray[39] = "92\u0006.\u0017-\u0010\u000b\u001a4\u0015q\n\u001f\n7^`\r\f\fr\u0003f\u0016\n\u00002\u0017-1\u001b\u001d(\u0019m\u0005E";
        objectArray[40] = "G'\nCPF[=\b\u001fJRK>C\u000eMAM{\u000e\u0002O^I;\tCGKK0\u001d\u0019K\\F&C.M^E4\u0003\tgKK0\u001d\u0019K\\F";
        objectArray[41] = "\u0003m2\u001e<i\u001fw0B&}\u000ft{S\"u\tq!\u001e/l\u000513U/h\u0019m0\u001e#s\bj9U`Q\u0003{ \\+_\rk0W!n\u0015";
        objectArray[42] = "3\f\u0011v:K3\f\u0006*6D)G\u000646Q.6S`o\u0012";
        objectArray[43] = "\u0018\u0006<\nkn\u0018\u0006+Vga\u0002M+Hgt\u0005<z\u001212";
        objectArray[44] = Double.TYPE;
        AutoFish.k[44] = "java/lang/Double";
        objectArray[45] = "xy\u0011\u00181Dxy\u0006D=Kb2\u0006Z=^eCW\u0005e\u0015";
        objectArray[46] = "\u001eD?j'W\u001eD(6+X\u0004\u000f((+M\u0003~ypz\u000e";
        objectArray[47] = "<*57\u001147%$xr9\"#";
        objectArray[48] = "\u0013dL\u0010\n\u0007\u0013d[L\u0006\b\t/[R\u0006\u001d\u000e^\n\tQY";
        objectArray[49] = "ua!\u0006J!i{#ZP5yxhKT=\u007f}2\u0006Y$s=#^]:n`hF] m|4C\u0016\u0011lv(\\h5yx#\\";
        objectArray[50] = "Z0;s\u0018dZ0,/\u0014k@{,1\u0014~G\n}hL;";
        objectArray[51] = "@3)\u0018~\u0000@3>Dr\u000fZx>Zr\u001a]\to\u0005*]";
        objectArray[52] = "`h>DiD`h)\u0018eKz#)\u0006e^}Ry^5\u001a";
        objectArray[53] = "\u000e VV\u0002k\u000e A\n\u000ed\u0014kA\u0014\u000eq\u0013\u001a\u0011L^6";
        objectArray[54] = ">6~84\"\b\u0013~8#~\u0004\u001cds#`\u0004\tc\u0002q>SB+";
        objectArray[55] = "?+6\u000f~U#14SdA32\u007fB`I57%\u000fmP9w7DmT%+4\u000faO4,=D\"t?>6MiA254lcD%54";
        objectArray[56] = ";k\u0001`D\u0002'q\u0003<^\u00167rH-Z\u001e1w\u0012`W\u0007=74;E\u001f1k./U\u001c\u0015I/";
        objectArray[57] = "0PF#*9;_WlV 4_Q h0";
        objectArray[58] = " ghe\"\u001b:0d\n5A-hg]d\u001dy7\u000b37[:mlnf[.";
        objectArray[59] = "f\u0013'/rf;N4+Bz?\u001a8<\u0005jVB81;z?N,))\u0004f\u0013'/rf;N4+B";
        objectArray[60] = "Y}E9\u0014C\u0006.Z9+\u0015\u000emk?O\u0007\u000e\u0011\u000eo\u0017\u0005_-[4M\u0005c";
        objectArray[61] = "\u0004\u0013ko\u0011mHGwk(z\u0014\u0002p4DH@G-o\u0016\u001f\u0004\u001dw7Rc\u001d\u0014/9(";
        objectArray[62] = "x\u007fB=>bj.G5\\=g#\u001f0\u000bj?tG`\\,l$\u0018eg7m)K";
        objectArray[63] = "z4GA#(p>\u0018T[|vx\u001dL7N$:D\u0012[%fd\u0004U2)r|\u0016+9pz\u007f\u0014\u0010`\"di}";
        objectArray[64] = "o\u0006\u000b\u0010J`$J\u0013\n!|9\u000b)\u000b]m=\r2\bF{TK\u0014\fXy=G\u0000\u0014J\u0007h\bW\u000eAd?\u0005\u000f\u0017!";
        objectArray[65] = ").Ie\b\u00125;\u0004z7\u00045?!p\\\b5?yhO\f4(\u001aaT[eC";
        objectArray[66] = ",0\u0005gr$l*\u000bc\u0010\u011e\u0011rI9i$x~]!{Z";
        objectArray[67] = "+H(.nkzDp%\u001f\u045a\u0015F+-`+h\u001fj2n";
        objectArray[68] = "@\u0017(\u00039\u0011\u0018\u0011dS\u0004B\u0018\u0019rVS\u0015FJ/:4\u001d\u001f\r'CvCC\u001b";
        objectArray[69] = "|\u0005A\fj\u0001p\u0005SW\f\r*\\^\u0000e\u0001\u0013R^\u0010ag$QST|\u001b5XV\u0001\f";
        objectArray[70] = "K~\u00166U\u0019\t J d\u0005\u00163\u0010(\b7A~I~d\t\u0016$Ls\u0016\u0004\u0012)\u0016O\u000e\u000fD3\u000b+\u001e\u001e\u001e)p$ZP\u00197\u0016=\u0016\u0012\u0000O";
        objectArray[71] = "\u001ab\u001cv2\u0016\u0001&ZsO\b\nVB2.\u000f\u001e\u001cJ$&P\u0001`[-#\u0005q";
        objectArray[72] = "N\u0017\u001b\u0001B\u001b\u0017E\u0005\u0017+EA\u0002\u001a\u001dGw\u0013@EE+F\u0016\u0017K\u000b\u0010\u001eL\u0017Jz";
        objectArray[73] = "}q{\u0010\u007f\u0018g&w\u007fcNaz\u007f\u0013Q\u001d$\"$\u007flL\"fc\u001b|]x|\u0018Cy\u001d\u007fz{\u0014tEf\u001a";
        objectArray[74] = "P\u001d>iS;\u0001\u0011fb\"inA3mZkUIybG\u0000\u0003\u001dfqI;\u000bWil\"";
        objectArray[75] = "\u0000\u0014z\u0018~CE\u00157Z\u001a*?#[+@r\u0000\u0014z\u0018~CE\u00157Z";
        objectArray[76] = "\u0005O\u000e\u0006HTTCV\r9\u0526;\u0014]YE\u0014_\u0004L\u0003_o\u0007\u0001\f\u0004Y\fP\fT\u001d9";
        objectArray[77] = "\u0003}\u001d\bj;^,\u001d\u001c\u000b9Wm\u0006\u0015g\u000b\u0001(ZB2\\S{\u000fK{ Br\n\u001e\u000b";
        objectArray[78] = "_kz`#u\n'ep\u00126P>x`J#J.vw\u0012vL5be{zX-p\u001b{ Xlkgj)]9\u001b";
        objectArray[79] = "\u007f>Pv|\u001ao/\nl\u0007\u0010t<\u000bfPC%hW\nm\u0011*-\u0014n}\u0000p7";
        objectArray[80] = "\u000f|\u000e\u0006\rZ^pV\r|\u02e91qO\u0006\u0005\u001fX}[\u001e\u0017a";
        objectArray[81] = "?\u000e\\,\u001e\u001b3\u000eNwx\u0003gTZ ?\u0013\u000eYM$A\rrHD!\u0014}?\u000e\\,\u001e\u001b3\u000eNwx";
        objectArray[82] = "j' ]%Fz6zG^La%{M\t\u001f0p/!4M?4dE$\\e.";
        objectArray[83] = "<tzx*mp f|\u0013z,ea#\u007fHx <x/\u001f<zf ic%s>.\u0013";
        objectArray[84] = "\"6T`lP<&\u00176Q\u0001*$)z+\u0007-9\u0001f-\u001fG>_n`\u001f|f\u0005nan!\"\\~.^{g\u00189Q";
        objectArray[85] = "@CoF\u0010>F\u0003t\u001d\u0017Q\u0005\u001e`K\u0019<yEp\u001a\u001f1\u001a\u0012}B\u0006Q";
        objectArray[86] = "4\u0017hQN+iFhE/)`\u0007sLC\u001b7@(\u0012\u001fLp\u0018tOU0i\u0011,A/";
        objectArray[87] = "u*E\typ|4V\f\u0015$h6I\u0013y\u0016<s\u0019E)Ay2\u0014\u0014dqd2\u0016\n\u0015";
        objectArray[88] = "u\u0019\u001bv\u001e$m\fDzu\u0156\u0012\u0014DkJup\f_)HNtJI&\u0004u,\u0010I'uro\u0010Yi\u001c~{\bK\u0017";
        objectArray[89] = "?\u000e\u0004W}Rn\u0002\\\\\f\u0171\u0001PB\u000f6WfXW\u000fw";
        objectArray[90] = "\u0012.9Z!\u0016^z%^\u0018\u0001\u0002?\"\u0001t3Vz\u007fZ'd\u0012 %\u0002b\u0018\u000b)}\f\u0018";
        objectArray[91] = "d[OE\u0013yy[M[b\"\u007fF\nrYu)#I\u001c^6$\u001f\u001cG\u00046\u0018";
        objectArray[92] = "\u0006M\u0000\u00146\u000e\f\u0014\u001d\bX\n\u0017\u0017\u0004\u001e\u001f\u001a~H@O'HB\u001d\u001b\u0015't\u0006M\u0000\u00146\u000e\f\u0014\u001d\bX";
        objectArray[93] = "38L=S\u0001\u007flP9j\u0016#)Wf\u0006$wl\n=[s(/\u000ex\u0015CrjJ?j";
        objectArray[94] = "-Qgx/\"7\u0006k\u00173t1Zc{\u0001$|\u000b4\u0017<vrF\u007fs,g(\\\u0004qlp|K?)6p}:";
        objectArray[95] = "~\u0006]\u0007R;&\u0000\u0011Woh&\b\u0007R8?x__>\u000fm$\n\u001a\u0005\u0015:(";
        objectArray[96] = "QzEV&\u0017\u0016mE^MODz.B.AJ{R['\u0019D\u0001S\\*BT}JUrL.";
        objectArray[97] = "PJ\u000bFh YT\u0018C\u0004tMV\u0007\\hF\u0019\u0013W\u000b5\u0011]I\u0000_~mD@XQ\u0004";
        objectArray[98] = "\u001a30\u0000$:A1/\u0016M6\u00199*\u0005\u001ahCk~i.>\u001e&#X#%\u0000+";
        objectArray[99] = "'9)m_`.':h34:%%w_\u0006n`u!\u000bQ*:\"tI-33zz3";
        objectArray[100] = "!$\r\\0\u0004|y\u001eX\u0000\u0007w51Kd\u001b|IS_`\u001fo _Kx\r\u0011";
        objectArray[101] = "R%N=tbGe\u000ff\fbWrQk[=\u000f'\r\u0007hhJ \u000eeps\b\"";
        objectArray[102] = ">\u0012\u001f\u0012FO9\u0007E\u0001\"\u0482F\u0011A\u0007E\u001a<\u001b\u0018\u001aYt>W\u0006\u0019L\u000e4\u000e\u001b\u0005\"";
        objectArray[103] = "IY\u0016K\u000bb\u0011\u0003\u0016Jz<B\u001f\u001f\u001d\u0016\u000e\u0014ZBEFYL\u0005\u0019\b\u0017hA\u001e\u0007\u0005z0E\nF\n\u0006!L\u000f\u0013z";
        objectArray[104] = ")@z\u0003w\u00144Re\u0000\u0014\f=D~Ch\u001b*prDh\u00176Dd8n\u00164J#Q+N?\u0010\u001f\u0004kH2K|Sf\u0010++";
        objectArray[105] = "\u0004-KS{7Y|KG\u001a5P=PNv\u0007\u0007\u007f\u0001\u0014%PQ\u007f[X nR{\rR\u001a";
        objectArray[106] = "m6;+\\/wa7D@yq=?(r*4deDL~dd(8]wa1X";
        objectArray[107] = "s< -v\u0012%l|-\r3Z\u000b\u0002\u001d\r\u0006w28*wP'n8";
        objectArray[108] = "U4:C\u0004\u0011\u0000x%S5TVq6D5\u0012D49XVEIl 8";
        objectArray[109] = "OVs'ys\u000fL}#\u001b\u03c7r\u0014?ybs\u001b\u0018+ap\r";
        objectArray[110] = "rS>\u0000\u0010h*\t>\u0001a6y\u00157V\r\u0004+Xo\u0000a0r\u000f%\\P=i\u0011(1";
        objectArray[111] = "I~@b\u0018\u0000\u001f.\u001cbc<`NaW'zI~@b\u0018\u0000\u001f.\u001cb";
        objectArray[112] = "@UuD\u000b&\f\u0001i@21PDn\u001f^\u0003\u0004\u00013E\u000bTOFm\u001e\\=^_p\u00022";
        objectArray[113] = "\u0005\u001ed\u001en!@[n\u00154XRGd\u0016c\u000f\u0005\u001a7L7X\u0005\u001f9\u0015n VCgBb";
        objectArray[114] = "|]\u0000uZVlLZo!L\u007fVBdZ2/\u000b^d\u0011Ui\\EtY2";
        objectArray[115] = "a\u001fvTfp{Hz;q*l\u0010yl w0D\u0015Z/qk\f$P%.~";
        objectArray[116] = "t\u0011;@w<)@;T\u0016> \u0001 ]z\fwF{\u0003)[0\u001e'^l')\u0017\u007fP\u0016";
        objectArray[117] = "=A\u0001\u0003\t4v\r\u0019\u0019b<kL8\u0012\u0006>mL\u000e\u0013\"4zZ\n\u000597aLcC\u001f3\u007fN\nO\u000b+m0";
        objectArray[118] = "!\u0003\u000eF~!wSRF\u0005\u0003\u000636{N\u001f\u0002i\u0004Pa'4\u0013R\u0000='";
        objectArray[119] = "TVjAB\r\b\u0010;\u0003Il\u0016\u0006e\u0017J\u0011\t\u0000\u0005C\u001d\u0014\u0017U5A[\u0007WU\u0005FYR\u000f\rf\u0011T\n\u0016m";
        objectArray[120] = " `\u001c\r}q}1\u001c\u0019\u001cstp\u0007\u0010pA#7\\M%\u0016do\u0000\u0013fj}fX\u001d\u001c";
        objectArray[121] = "Z}^\"d|\u000bq\u0006)\u0015\u0132d\"\\#nv[w\u0010<~";
        objectArray[122] = "TTx?@\u007f]Jk:,+IHt%@\u0019\u001d\r$s\u0017NYWs&V2@^+(,";
        objectArray[123] = "y%\u001a\u001a@!()B\u00111\u02f0G{\u0018\b_!{~M\u0011A";
        objectArray[124] = "Vq/m/$C1n6W$S&0;\u0000{\u000brhW3.Nto5+5\fv";
        objectArray[125] = "6\"BUd\u0007q4TD\u0000DM3\fEg\u000679UX{h5uK[n\u0012?,VG\u0000";
        objectArray[126] = "g\u001b9Nde6\u0017aE\u0015\u0479YE\u007f\u0016/`>Mj\u0016n";
        Object[] objectArray2 = objectArray;
        objectArray[127] = "\nf\u0003VG#\u0010g\u0000Uv=\u0001\rFNHaW0\u001eH\u00041";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoFish.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoFish.j[n] = clazz = Class.forName(k[n]);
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
        Field field = AutoFish.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoFish.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoFish.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoFish.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoFish.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoFish.o(clazz3, string2, clazz2)) != null) {
                    AutoFish.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoFish.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoFish.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoFish.D(307884342912332L, 0L);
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
        Method method = AutoFish.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoFish.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoFish.C(l, l2);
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
                clazz3 = AutoFish.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoFish.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoFish.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoFish.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoFish.D(307884342912332L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoFish.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoFish.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoFish.D(307884342912332L, 0L);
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
            if (c == '\u00fb' || c == 'B' || c == '\u00d3' || c == 'F') {
                field = AutoFish.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoFish.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00b5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoFish.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoFish" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoFish.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoFish.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoFish.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

