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
import net.minecraft.class_10583;
import net.minecraft.class_10599;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1420;
import net.minecraft.class_1429;
import net.minecraft.class_1480;
import net.minecraft.class_1493;
import net.minecraft.class_1501;
import net.minecraft.class_151;
import net.minecraft.class_1569;
import net.minecraft.class_1628;
import net.minecraft.class_1676;
import net.minecraft.class_1688;
import net.minecraft.class_1690;
import net.minecraft.class_3988;
import net.minecraft.class_4836;
import net.minecraft.class_4838;
import net.minecraft.class_5354;
import net.minecraft.class_7298;
import net.minecraft.class_8143;
import net.minecraft.class_9866;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$254;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Entities
extends Module
implements Entities {
    public final BooleanSetting string43;
    private final BooleanSetting field20;
    private final BooleanSetting string16;
    private final BooleanSetting field416;
    private final BooleanSetting method22;
    private final BooleanSetting string87;
    private final BooleanSetting field187;
    private final BooleanSetting field156;
    private final BooleanSetting invoke137;
    private final BooleanSetting field513;
    private final BooleanSetting invoke31;
    private final BooleanSetting field186;
    public static Entities string129;
    private final BooleanSetting field60;
    private final BooleanSetting invoke63;
    private final BooleanSetting string112;
    private final BooleanSetting field636;
    private final BooleanSetting field511;
    private final BooleanSetting c;
    private final BooleanSetting field214;
    private final BooleanSetting string28;
    private final BooleanSetting field417;
    private final BooleanSetting string144;
    private final BooleanSetting field509;
    public final NumberSetting<Float> string113;
    private final BooleanSetting field110;
    private final BooleanSetting field452;
    private final BooleanSetting field310;
    private final BooleanSetting invoke38;
    private final BooleanSetting field432;
    private final BooleanSetting invoke108;
    private final BooleanSetting field422;
    private final BooleanSetting string64;
    private final BooleanSetting field352;
    private final BooleanSetting decode6;
    private final BooleanSetting field78;
    private final BooleanSetting method46;
    private final BooleanSetting field172;
    private final BooleanSetting field216;
    private final BooleanSetting method33;
    private final BooleanSetting field460;
    public final NumberSetting<Float> field113;
    private final BooleanSetting decode9;
    private final BooleanSetting J;
    private final BooleanSetting field146;
    private final BooleanSetting field66;
    private final BooleanSetting field347;
    private final BooleanSetting field631;
    private final BooleanSetting field284;
    private final BooleanSetting field485;
    private final BooleanSetting string91;
    private final BooleanSetting field220;
    private final BooleanSetting field147;
    private final BooleanSetting i;
    public final NullSetting field438;
    private final BooleanSetting field559;
    private final BooleanSetting decrypt;
    private final BooleanSetting field342;
    public final EnumSetting<Rusherhack$254> string106;
    private final BooleanSetting field384;
    private final BooleanSetting method37;
    private final NullSetting string158;
    private final BooleanSetting field305;
    private final BooleanSetting invoke23;
    private final BooleanSetting method55;
    private final BooleanSetting invoke13;
    private static final long a;
    private static final String[] b;
    private static final String[] e;
    private static final Map f;
    private static final long g;
    private static final Object[] j;
    private static final String[] k;

    @Override
    public boolean isNeutralMob(class_1297 object) {
        boolean bl;
        block28: {
            block29: {
                boolean bl2;
                block26: {
                    Setting[] settingArray;
                    block24: {
                        block25: {
                            block22: {
                                block23: {
                                    long l = a ^ 0x73696063A55EL;
                                    settingArray = Rusherhack$6.invoke63();
                                    Entities module_78B2C1 = object2;
                                    Object object2 = object;
                                    object = module_78B2C1;
                                    try {
                                        try {
                                            bl2 = ((Entities)object).isHostileMob((class_1297)object2);
                                            if (settingArray == null) break block22;
                                            if (bl2) {
                                            }
                                            break block23;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Entities.a(class_1512);
                                        }
                                        return (3 ^ 3) != 0;
                                    }
                                    catch (class_151 class_1513) {
                                        throw Entities.a(class_1513);
                                    }
                                }
                                bl2 = object2 instanceof class_1501;
                            }
                            try {
                                try {
                                    if (settingArray == null) break block24;
                                    if (bl2) {
                                    }
                                    break block25;
                                }
                                catch (class_151 class_1514) {
                                    throw Entities.a(class_1514);
                                }
                                return (5 >> 2) != 0;
                            }
                            catch (class_151 class_1515) {
                                throw Entities.a(class_1515);
                            }
                        }
                        bl2 = object2 instanceof class_5354;
                    }
                    try {
                        block27: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (settingArray == null) break block26;
                                                if (bl2) break block27;
                                            }
                                            catch (class_151 class_1516) {
                                                throw Entities.a(class_1516);
                                            }
                                            bl2 = object2 instanceof class_1628;
                                            if (settingArray == null) break block26;
                                        }
                                        catch (class_151 class_1517) {
                                            throw Entities.a(class_1517);
                                        }
                                        if (bl2) break block27;
                                    }
                                    catch (class_151 class_1518) {
                                        throw Entities.a(class_1518);
                                    }
                                    bl = object2 instanceof class_4836;
                                    if (settingArray == null) break block28;
                                }
                                catch (class_151 class_1519) {
                                    throw Entities.a(class_1519);
                                }
                                if (!bl) break block29;
                            }
                            catch (class_151 class_15110) {
                                throw Entities.a(class_15110);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_15111) {
                        throw Entities.a(class_15111);
                    }
                }
                return bl2;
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
    @Subscribe
    private void method11(EventPacket$Receive object) {
        Object object2;
        block29: {
            Setting[] settingArray;
            block27: {
                block28: {
                    Object object3;
                    block26: {
                        Object object4;
                        Object object5;
                        block25: {
                            Object object6;
                            block24: {
                                Object object7;
                                block23: {
                                    long l = a ^ 0x14B9FED62D7EL;
                                    settingArray = Rusherhack$6.invoke63();
                                    Entities module_78B2C1 = object8;
                                    Object object8 = object;
                                    object = module_78B2C1;
                                    object7 = object5 = ((EventPacket)object8).getPacket();
                                    try {
                                        try {
                                            if (settingArray == null) break block23;
                                            if (!(object7 instanceof class_8143)) return;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Entities.a(class_1512);
                                        }
                                        object7 = object5;
                                    }
                                    catch (class_151 class_1513) {
                                        throw Entities.a(class_1513);
                                    }
                                }
                                object6 = object8 = (class_8143)object7;
                                try {
                                    try {
                                        if (settingArray == null) break block24;
                                        if (((class_8143)object6).comp_1267() != Globals.mc.field_1724.method_5628()) return;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Entities.a(class_1514);
                                    }
                                    object6 = object8;
                                }
                                catch (class_151 class_1515) {
                                    throw Entities.a(class_1515);
                                }
                            }
                            object4 = object5 = ((class_8143)object6).method_49071(Globals.mc.field_1687);
                            try {
                                if (settingArray == null) break block25;
                                if (object4 == null) {
                                    return;
                                }
                            }
                            catch (class_151 class_1516) {
                                throw Entities.a(class_1516);
                            }
                            object4 = object5;
                        }
                        object3 = object5 = ((class_1282)object4).method_5529();
                        try {
                            try {
                                if (settingArray == null) break block26;
                                if (!(object3 instanceof class_5354)) return;
                            }
                            catch (class_151 class_1517) {
                                throw Entities.a(class_1517);
                            }
                            object3 = object5;
                        }
                        catch (class_151 class_1518) {
                            throw Entities.a(class_1518);
                        }
                    }
                    object2 = object8 = (class_5354)object3;
                    try {
                        try {
                            if (settingArray == null) break block27;
                            if (object2.method_29511()) break block28;
                        }
                        catch (class_151 class_1519) {
                            throw Entities.a(class_1519);
                        }
                        object8.method_75131(g);
                    }
                    catch (class_151 class_15110) {
                        throw Entities.a(class_15110);
                    }
                }
                object2 = object8;
            }
            try {
                try {
                    if (settingArray == null) break block29;
                    if (object2.method_29508() != null) return;
                }
                catch (class_151 class_15111) {
                    throw Entities.a(class_15111);
                }
                object2 = object8;
            }
            catch (class_151 class_15112) {
                throw Entities.a(class_15112);
            }
        }
        object2.method_29513(class_10583.method_73299((class_10599)Globals.mc.field_1724));
    }

    @Override
    public boolean isProjectileEntity(class_1297 object) {
        Entities module_78B2C1 = object2;
        Object object2 = object;
        object = module_78B2C1;
        return object2 instanceof class_1676;
    }

    @Override
    public boolean isVehicleEntity(class_1297 object) {
        boolean bl;
        block10: {
            block11: {
                boolean bl2;
                block8: {
                    long l = a ^ 0x2871E941CC09L;
                    Setting[] settingArray = Rusherhack$6.invoke63();
                    Entities module_78B2C1 = object2;
                    Object object2 = object;
                    object = module_78B2C1;
                    try {
                        block9: {
                            try {
                                try {
                                    try {
                                        bl2 = object2 instanceof class_1688;
                                        if (settingArray == null) break block8;
                                        if (bl2) break block9;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Entities.a(class_1512);
                                    }
                                    bl = object2 instanceof class_1690;
                                    if (settingArray == null) break block10;
                                }
                                catch (class_151 class_1513) {
                                    throw Entities.a(class_1513);
                                }
                                if (!bl) break block11;
                            }
                            catch (class_151 class_1514) {
                                throw Entities.a(class_1514);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1515) {
                        throw Entities.a(class_1515);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isPassiveMob(class_1297 object) {
        boolean bl;
        block40: {
            block41: {
                boolean bl2;
                block38: {
                    Setting[] settingArray;
                    block36: {
                        block37: {
                            block34: {
                                block35: {
                                    long l = a ^ 0x18E6CCBE9B27L;
                                    settingArray = Rusherhack$6.invoke63();
                                    Entities module_78B2C1 = object2;
                                    Object object2 = object;
                                    object = module_78B2C1;
                                    try {
                                        try {
                                            bl2 = ((Entities)object).isHostileMob((class_1297)object2);
                                            if (settingArray == null) break block34;
                                            if (bl2) {
                                            }
                                            break block35;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Entities.a(class_1512);
                                        }
                                        return (2 & 5) != 0;
                                    }
                                    catch (class_151 class_1513) {
                                        throw Entities.a(class_1513);
                                    }
                                }
                                bl2 = object2 instanceof class_1501;
                            }
                            try {
                                try {
                                    if (settingArray == null) break block36;
                                    if (bl2) {
                                    }
                                    break block37;
                                }
                                catch (class_151 class_1514) {
                                    throw Entities.a(class_1514);
                                }
                                return (3 ^ 3) != 0;
                            }
                            catch (class_151 class_1515) {
                                throw Entities.a(class_1515);
                            }
                        }
                        bl2 = object2 instanceof class_1429;
                    }
                    try {
                        block39: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (settingArray == null) break block38;
                                                                        if (bl2) break block39;
                                                                    }
                                                                    catch (class_151 class_1516) {
                                                                        throw Entities.a(class_1516);
                                                                    }
                                                                    bl2 = object2 instanceof class_1480;
                                                                    if (settingArray == null) break block38;
                                                                }
                                                                catch (class_151 class_1517) {
                                                                    throw Entities.a(class_1517);
                                                                }
                                                                if (bl2) break block39;
                                                            }
                                                            catch (class_151 class_1518) {
                                                                throw Entities.a(class_1518);
                                                            }
                                                            bl2 = object2 instanceof class_9866;
                                                            if (settingArray == null) break block38;
                                                        }
                                                        catch (class_151 class_1519) {
                                                            throw Entities.a(class_1519);
                                                        }
                                                        if (bl2) break block39;
                                                    }
                                                    catch (class_151 class_15110) {
                                                        throw Entities.a(class_15110);
                                                    }
                                                    bl2 = object2 instanceof class_3988;
                                                    if (settingArray == null) break block38;
                                                }
                                                catch (class_151 class_15111) {
                                                    throw Entities.a(class_15111);
                                                }
                                                if (bl2) break block39;
                                            }
                                            catch (class_151 class_15112) {
                                                throw Entities.a(class_15112);
                                            }
                                            bl2 = object2 instanceof class_7298;
                                            if (settingArray == null) break block38;
                                        }
                                        catch (class_151 class_15113) {
                                            throw Entities.a(class_15113);
                                        }
                                        if (bl2) break block39;
                                    }
                                    catch (class_151 class_15114) {
                                        throw Entities.a(class_15114);
                                    }
                                    bl = object2 instanceof class_1420;
                                    if (settingArray == null) break block40;
                                }
                                catch (class_151 class_15115) {
                                    throw Entities.a(class_15115);
                                }
                                if (!bl) break block41;
                            }
                            catch (class_151 class_15116) {
                                throw Entities.a(class_15116);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_15117) {
                        throw Entities.a(class_15117);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isHostileMob(class_1297 object) {
        int n;
        block62: {
            Object object2;
            Setting[] settingArray;
            block55: {
                block56: {
                    Object object3;
                    block60: {
                        block61: {
                            Object object4;
                            block59: {
                                boolean bl;
                                block57: {
                                    block53: {
                                        block54: {
                                            block51: {
                                                block52: {
                                                    long l = a ^ 0x3D6D80A6A1C7L;
                                                    settingArray = Rusherhack$6.invoke63();
                                                    Entities module_78B2C1 = object5;
                                                    Object object5 = object;
                                                    object = module_78B2C1;
                                                    try {
                                                        n = object5 instanceof class_1628;
                                                        if (settingArray == null) break block51;
                                                        if (n == 0) break block52;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw Entities.a(class_1512);
                                                    }
                                                    object2 = (class_1628)object5;
                                                    try {
                                                        try {
                                                            float f = ((class_1297)object2).method_5718() - 0.5f;
                                                            n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                                                            if (settingArray == null) break block51;
                                                            if (n < 0) {
                                                                return 5 >> 2 != 0;
                                                            }
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw Entities.a(class_1513);
                                                        }
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw Entities.a(class_1514);
                                                    }
                                                }
                                                n = object5 instanceof class_4836;
                                            }
                                            try {
                                                if (settingArray == null) break block53;
                                                if (n == 0) break block54;
                                            }
                                            catch (class_151 class_1515) {
                                                throw Entities.a(class_1515);
                                            }
                                            object2 = (class_4836)object5;
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            n = ((class_4836)object2).method_6109() ? 1 : 0;
                                                            if (settingArray == null) break block53;
                                                            if (n == 0) {
                                                            }
                                                            break block54;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw Entities.a(class_1516);
                                                        }
                                                        n = class_4838.method_63665(Globals.mc.field_1724) ? 1 : 0;
                                                        if (settingArray == null) break block53;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw Entities.a(class_1517);
                                                    }
                                                    if (n == 0) {
                                                        return (2 ^ 3) != 0;
                                                    }
                                                }
                                                catch (class_151 class_1518) {
                                                    throw Entities.a(class_1518);
                                                }
                                            }
                                            catch (class_151 class_1519) {
                                                throw Entities.a(class_1519);
                                            }
                                        }
                                        n = object5 instanceof class_5354;
                                    }
                                    try {
                                        if (settingArray == null) break block55;
                                        if (n == 0) break block56;
                                    }
                                    catch (class_151 class_15110) {
                                        throw Entities.a(class_15110);
                                    }
                                    object2 = (class_5354)object5;
                                    try {
                                        try {
                                            bl = Globals.mc.field_1724.method_33190();
                                            if (settingArray == null) break block57;
                                            if (!bl) {
                                                return (3 & 4) != 0;
                                            }
                                        }
                                        catch (class_151 class_15111) {
                                            throw Entities.a(class_15111);
                                        }
                                    }
                                    catch (class_151 class_15112) {
                                        throw Entities.a(class_15112);
                                    }
                                    try {
                                        object4 = object5;
                                        if (settingArray == null) break block59;
                                        bl = object4 instanceof class_1493;
                                    }
                                    catch (class_151 class_15113) {
                                        throw Entities.a(class_15113);
                                    }
                                }
                                if (!bl) break block61;
                                object4 = object5;
                            }
                            class_1493 class_14932 = (class_1493)object4;
                            object3 = class_14932;
                            try {
                                try {
                                    try {
                                        try {
                                            if (settingArray == null) break block60;
                                            if (!((class_1321)object3).method_6171(Globals.mc.field_1724)) break block61;
                                        }
                                        catch (class_151 class_15114) {
                                            throw Entities.a(class_15114);
                                        }
                                        object3 = class_14932;
                                        if (settingArray != null) {
                                        }
                                        break block60;
                                    }
                                    catch (class_151 class_15115) {
                                        throw Entities.a(class_15115);
                                    }
                                    if (((class_1321)object3).method_6181()) {
                                        return (2 & 5) != 0;
                                    }
                                }
                                catch (class_151 class_15116) {
                                    throw Entities.a(class_15116);
                                }
                            }
                            catch (class_151 class_15117) {
                                throw Entities.a(class_15117);
                            }
                        }
                        object3 = object2;
                    }
                    try {
                        class_10583<class_1309> class_105832;
                        try {
                            class_105832 = object3.method_29508();
                            if (settingArray == null) return class_105832.method_66256((class_1309)((class_10599)Globals.mc.field_1724));
                            if (class_105832 != null) {
                            }
                            break block56;
                        }
                        catch (class_151 class_15118) {
                            throw Entities.a(class_15118);
                        }
                        class_105832 = object2.method_29508();
                        return class_105832.method_66256((class_1309)((class_10599)Globals.mc.field_1724));
                    }
                    catch (class_151 class_15119) {
                        throw Entities.a(class_15119);
                    }
                }
                n = object5 instanceof class_1308;
            }
            try {
                if (settingArray == null) return n != 0;
                if (n == 0) break block62;
            }
            catch (class_151 class_15120) {
                throw Entities.a(class_15120);
            }
            object2 = (class_1308)object5;
            try {
                try {
                    n = ((class_1308)object2).method_6510() ? 1 : 0;
                    if (settingArray == null) return n != 0;
                    if (n != 0) {
                        return 3 >> 1 != 0;
                    }
                }
                catch (class_151 class_15121) {
                    throw Entities.a(class_15121);
                }
            }
            catch (class_151 class_15122) {
                throw Entities.a(class_15122);
            }
        }
        n = object5 instanceof class_1569;
        return n != 0;
    }

    public Entities() {
        super("Entities", "Control entity preferences", ModuleCategory.CLIENT);
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x75DEC9079E92L;
                    long unused0 = 0x459FFF15D34AE119L ^ l;
                    long unused1 = 0x769CC07EC984625CL ^ l;
                    Entities module_78B2C1 = this;
                    long unused2 = 0x18BAC1D21A41C6F6L ^ l;
                    this.field417 = new BooleanSetting("Passives", (3 & 5) != 0);
                    Entities module_78B2C12 = this;
                    long unused3 = 0x6916A3685C3D433BL ^ l;
                    module_78B2C1.method33 = new BooleanSetting("Allays", 5 >> 2);
                    Entities module_78B2C13 = this;
                    long unused4 = 0x28DA6527E6B6E53DL ^ l;
                    this.string91 = new BooleanSetting("Axolotls", 5 >> 2);
                    Entities module_78B2C14 = this;
                    long unused5 = 0x3F46228DE27CCC62L ^ l;
                    this.field416 = new BooleanSetting("Bats", (3 & 5) != 0);
                    Entities module_78B2C15 = this;
                    long unused6 = 0x7907D77FFD549DB9L ^ l;
                    this.field384 = new BooleanSetting("Camels", 3 >> 1);
                    Entities module_78B2C16 = this;
                    long unused7 = 0x53C3A9C19DD30155L ^ l;
                    this.field146 = new BooleanSetting("Chickens", 5 >> 2);
                    Entities module_78B2C17 = this;
                    long unused8 = 0x31C66E032C6F6A10L ^ l;
                    this.field156 = new BooleanSetting("Cows", (2 ^ 3) != 0);
                    Entities module_78B2C18 = this;
                    long unused9 = 0xD15C40827F466DEL ^ l;
                    this.invoke38 = new BooleanSetting("z!D+O", (4 ^ 5) != 0);
                    Entities module_78B2C19 = this;
                    long unused10 = 0x6BD7B21F148281EBL ^ l;
                    this.field636 = new BooleanSetting("n.D!N9R", 3 >> 1);
                    Entities module_78B2C110 = this;
                    long unused11 = 0x8ED8C23CB76437L ^ l;
                    this.method55 = new BooleanSetting("Pandas", 3 >> 1);
                    Entities module_78B2C111 = this;
                    long unused12 = 0x7AEDB981BB801173L ^ l;
                    this.field347 = new BooleanSetting("Pigs", 5 >> 2);
                    Entities module_78B2C112 = this;
                    long unused13 = 0x4B2FC7841236AD63L ^ l;
                    this.field20 = new BooleanSetting("n/^,U:O", (3 & 5) != 0);
                    Entities module_78B2C113 = this;
                    long unused14 = 0x46500DEA06440596L ^ l;
                    this.field310 = new BooleanSetting("r%D(Q", (2 ^ 3) != 0);
                    Entities module_78B2C114 = this;
                    long unused15 = 0x2F5725FF3B612DFAL ^ l;
                    this.field432 = new BooleanSetting("h;N:P+O", (3 & 5) != 0);
                    Entities module_78B2C115 = this;
                    long unused16 = 0x240373CF9343C0F1L ^ l;
                    this.decode6 = new BooleanSetting("w$M!@*D?R", (2 ^ 3) != 0);
                    Entities module_78B2C116 = this;
                    long unused17 = 0x695453C0721B3706L ^ l;
                    this.field422 = new BooleanSetting("Horses", (2 ^ 3) != 0);
                    Entities module_78B2C117 = this;
                    long unused18 = 0x1D1383D99B5A0BD6L ^ l;
                    this.method37 = new BooleanSetting("e\"O&D4R", (2 ^ 3) != 0);
                    Entities module_78B2C118 = this;
                    long unused19 = 0x3796FB2F52AD3946L ^ l;
                    this.method22 = new BooleanSetting("q;P+O", 5 >> 2);
                    Entities module_78B2C119 = this;
                    long unused20 = 0x12C7888E085D4F7CL ^ l;
                    this.field216 = new BooleanSetting("Llamas", (3 & 5) != 0);
                    Entities module_78B2C120 = this;
                    long unused21 = 0x5F344275817FD739L ^ l;
                    this.invoke108 = new BooleanSetting("l/N<S:O", (4 ^ 5) != 0);
                    Entities module_78B2C121 = this;
                    long unused22 = 0x63AB2EB4AD8F7AEL ^ l;
                    this.field60 = new BooleanSetting("n.D,O$B", (2 ^ 3) != 0);
                    Entities module_78B2C122 = this;
                    long unused23 = 0x6449AB5F6111830BL ^ l;
                    this.J = new BooleanSetting("Squids", (3 & 5) != 0);
                    Entities module_78B2C123 = this;
                    long unused24 = 0x48DB90A26ECDD9CFL ^ l;
                    this.field78 = new BooleanSetting("Neutrals", (2 ^ 3) != 0);
                    Entities module_78B2C124 = this;
                    long unused25 = 0x4A42F821DF2923E4L ^ l;
                    this.field509 = new BooleanSetting("Bees", (4 ^ 5) != 0);
                    Entities module_78B2C125 = this;
                    long unused26 = 0xA125AF344D5C149L ^ l;
                    this.field342 = new BooleanSetting("Wolves", 3 >> 1);
                    Entities module_78B2C126 = this;
                    long unused27 = 0x1551CCF446239A6DL ^ l;
                    this.field631 = new BooleanSetting("IronGolems", 3 >> 1);
                    Entities module_78B2C127 = this;
                    long unused28 = 0x517243F135A07DBFL ^ l;
                    this.field305 = new BooleanSetting("Endermen", (4 ^ 5) != 0);
                    Entities module_78B2C128 = this;
                    long unused29 = 0x16C410BF324B27ADL ^ l;
                    this.string112 = new BooleanSetting("ZombiePigmen", (4 ^ 5) != 0);
                    Entities module_78B2C129 = this;
                    long unused30 = 0x532F7792C05DA284L ^ l;
                    this.c = new BooleanSetting("PolarBears", (2 ^ 3) != 0);
                    Entities module_78B2C130 = this;
                    long unused31 = 0x3138E4CD741BB33FL ^ l;
                    this.field284 = new BooleanSetting("Hostiles", (3 & 5) != 0);
                    Entities module_78B2C131 = this;
                    long unused32 = 0x69C4013D524AD047L ^ l;
                    this.string16 = new BooleanSetting("{\"L/H(R", (3 & 5) != 0);
                    Entities module_78B2C132 = this;
                    long unused33 = 0x6C628E8B03ADDB55L ^ l;
                    this.decrypt = new BooleanSetting("Creepers", (3 & 5) != 0);
                    Entities module_78B2C133 = this;
                    long unused34 = 0x29D1C3CED653C3B8L ^ l;
                    this.invoke31 = new BooleanSetting("Creepers", (4 ^ 5) != 0);
                    Entities module_78B2C134 = this;
                    long unused35 = 0x434EA6EC4F2D76AEL ^ l;
                    this.method46 = new BooleanSetting("o>U*Y<O", 3 >> 1);
                    Entities module_78B2C135 = this;
                    long unused36 = 0x3D3E8B4683AF7EBFL ^ l;
                    this.invoke63 = new BooleanSetting("v$U%D?r&D!D9N#R", 3 >> 1);
                    Entities module_78B2C136 = this;
                    long unused37 = 0xCA10A8E60F6E254L ^ l;
                    this.string87 = new BooleanSetting("Blazes", (3 & 5) != 0);
                    Entities module_78B2C137 = this;
                    long unused38 = 0x381249BA50ABBAF9L ^ l;
                    this.invoke13 = new BooleanSetting("Illagers", 5 >> 2);
                    Entities module_78B2C138 = this;
                    long unused39 = 0x703EB11116DEE7D0L ^ l;
                    this.field147 = new BooleanSetting("j+D+O", (3 & 5) != 0);
                    Entities module_78B2C139 = this;
                    long unused40 = 0x3462D962ABD5EC45L ^ l;
                    this.invoke23 = new BooleanSetting("v$U.I(R", 5 >> 2);
                    Entities module_78B2C140 = this;
                    long unused41 = 0x62984EAA4A0B8C5AL ^ l;
                    this.field352 = new BooleanSetting("Slimes", (2 ^ 3) != 0);
                    Entities module_78B2C141 = this;
                    long unused42 = 0x63F77D048FB3200BL ^ l;
                    this.field110 = new BooleanSetting("Silverfish", (4 ^ 5) != 0);
                    Entities module_78B2C142 = this;
                    long unused43 = 0xE752C40AFE86AD5L ^ l;
                    this.field460 = new BooleanSetting("{;]<X'] O", (2 ^ 3) != 0);
                    Entities module_78B2C143 = this;
                    long unused44 = 0x2DB511F105671238L ^ l;
                    this.decode9 = new BooleanSetting("Foxes", (2 ^ 3) != 0);
                    Entities module_78B2C144 = this;
                    long unused45 = 0x50A820C54E797DC7L ^ l;
                    this.field513 = new BooleanSetting("Ocelots", 5 >> 2);
                    Entities module_78B2C145 = this;
                    long unused46 = 0x341B5D0DCB29FB48L ^ l;
                    this.string144 = new BooleanSetting("Rabbits", (4 ^ 5) != 0);
                    Entities module_78B2C146 = this;
                    long unused47 = 0x181B7E1B2BF6A58AL ^ l;
                    this.string64 = new BooleanSetting("Sheep", (2 ^ 3) != 0);
                    Entities module_78B2C147 = this;
                    long unused48 = 0x423214458CD07252L ^ l;
                    this.string158 = new NullSetting("Turtles");
                    Entities module_78B2C148 = this;
                    long unused49 = 0x18AFE76D5611449CL ^ l;
                    this.invoke137 = new BooleanSetting("Villagers", (4 ^ 5) != 0);
                    Entities module_78B2C149 = this;
                    long unused50 = 0x390D04816A3CD157L ^ l;
                    this.field187 = new BooleanSetting("Donkeys", (2 ^ 3) != 0);
                    Entities module_78B2C150 = this;
                    long unused51 = 0x2C1911D8D4A577B3L ^ l;
                    this.field186 = new BooleanSetting("Mules", (2 ^ 3) != 0);
                    Entities module_78B2C151 = this;
                    long unused52 = 0x6DEA2B19A94EC654L ^ l;
                    this.i = new BooleanSetting("Parrots", (2 ^ 3) != 0);
                    Entities module_78B2C152 = this;
                    long unused53 = 0x12BC3800A210A0F8L ^ l;
                    this.string28 = new BooleanSetting("Oceanic", (2 ^ 3) != 0);
                    Entities module_78B2C153 = this;
                    Entities module_78B2C154 = this;
                    long unused54 = 0x5DAB27D69A84BA80L ^ l;
                    module_78B2C154.field214 = new BooleanSetting("Zombies", 3 >> 1);
                    Entities module_78B2C155 = this;
                    long unused55 = 0x3DCEA5A31C05D9BEL ^ l;
                    module_78B2C153.field485 = new BooleanSetting("Spiders", (2 ^ 3) != 0);
                    Entities module_78B2C156 = this;
                    long unused56 = 0xEF1BE0033ABDD76L ^ l;
                    module_78B2C155.field511 = new BooleanSetting("WitherSkeletons", 3 >> 1);
                    Entities module_78B2C157 = this;
                    long unused57 = 0x1398FA99DE20699DL ^ l;
                    module_78B2C153.field66 = new BooleanSetting("Vexes", (3 & 5) != 0);
                    Entities module_78B2C158 = this;
                    long unused58 = 0x23D1CE2010978254L ^ l;
                    module_78B2C153.field559 = new BooleanSetting("Witches", (2 ^ 3) != 0);
                    Entities module_78B2C159 = this;
                    long unused59 = 0x45580AB2F1FA2441L ^ l;
                    module_78B2C153.field172 = new BooleanSetting("Guardians", (2 ^ 3) != 0);
                    Entities module_78B2C160 = this;
                    long unused60 = 0x162EF9502FEFB12BL ^ l;
                    module_78B2C153.field220 = new BooleanSetting("Endermite", 3 >> 1);
                    Entities module_78B2C161 = this;
                    long unused61 = 0x5DBBF8A8A5F540F8L ^ l;
                    module_78B2C153.field452 = new BooleanSetting("Withers", 5 >> 2);
                    Entities module_78B2C162 = this;
                    long unused62 = 0x4FAE5FC761A0A180L ^ l;
                    module_78B2C153.field438 = new NullSetting("Projectiles");
                    Entities module_78B2C163 = this;
                    long unused63 = 0x1A8158A2FF82702CL ^ l;
                    module_78B2C153.string43 = new BooleanSetting("Fireballs", 5 >> 2);
                    Entities module_78B2C164 = this;
                    long unused64 = 0x24EAFDE4A828B8DDL ^ l;
                    module_78B2C153.string106 = new EnumSetting<Rusherhack$254>("Minecarts", Rusherhack$254.OFF);
                    Entities module_78B2C165 = this;
                    long unused65 = 0x9C0A9E9582A96C7L ^ l;
                    module_78B2C153.field113 = new NumberSetting<Float>("FakePlayers", Float.valueOf(5.0f), Float.valueOf(0.1f), Float.valueOf(10.0f)).setVisibility(() -> {
                        long l = a ^ 0x6C99310297BCL;
                        try {
                            if (this.string106.getValue() == Rusherhack$254.CIRCLE) {
                                return (4 ^ 5) != 0;
                            }
                        }
                        catch (class_151 class_1512) {
                            throw Entities.a(class_1512);
                        }
                        return false;
                    });
                    Setting[] settingArray = Rusherhack$6.invoke63();
                    try {
                        try {
                            Entities module_78B2C166 = this;
                            long unused66 = 0x4A18661A665BEE94L ^ l;
                            this.string113 = new NumberSetting<Float>("Speed", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f)).setVisibility(() -> {
                                long l = a ^ 0x10CB83EF7467L;
                                try {
                                    if (this.string106.getValue() != Rusherhack$254.OFF) {
                                        return (3 & 5) != 0;
                                    }
                                }
                                catch (class_151 class_1512) {
                                    throw Entities.a(class_1512);
                                }
                                return false;
                            });
                            string129 = this;
                            Setting[] settingArray2 = new Setting[4];
                            settingArray2[3 & 4] = this.string43;
                            settingArray2[4 ^ 5] = this.string106;
                            settingArray2[2] = this.field113;
                            settingArray2[3] = this.string113;
                            Entities.string129.field438.addSubSettings(settingArray2);
                            Setting[] settingArray3 = new Setting[2 ^ 3];
                            settingArray3[3 >> 2] = this.field438;
                            this.registerSettings(settingArray3);
                            if (settingArray != null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw Entities.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw Entities.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x204F;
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
                throw new RuntimeException("org/rusherhack/client/impl/Entities", exception);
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
            Entities.e[n2] = Entities.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Entities.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Entities" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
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
            case 0 -> 34;
            case 1 -> 1;
            case 2 -> 43;
            case 3 -> 3;
            case 4 -> 17;
            case 5 -> 38;
            case 6 -> 18;
            case 7 -> 19;
            case 8 -> 62;
            case 9 -> 60;
            case 10 -> 9;
            case 11 -> 37;
            case 12 -> 63;
            case 13 -> 13;
            case 14 -> 12;
            case 15 -> 20;
            case 16 -> 40;
            case 17 -> 31;
            case 18 -> 24;
            case 19 -> 50;
            case 20 -> 33;
            case 21 -> 42;
            case 22 -> 30;
            case 23 -> 54;
            case 24 -> 25;
            case 25 -> 45;
            case 26 -> 22;
            case 27 -> 36;
            case 28 -> 2;
            case 29 -> 46;
            case 30 -> 41;
            case 31 -> 4;
            case 32 -> 55;
            case 33 -> 57;
            case 34 -> 14;
            case 35 -> 15;
            case 36 -> 39;
            case 37 -> 59;
            case 38 -> 61;
            case 39 -> 5;
            case 40 -> 16;
            case 41 -> 35;
            case 42 -> 58;
            case 43 -> 11;
            case 44 -> 52;
            case 45 -> 49;
            case 46 -> 47;
            case 47 -> 53;
            case 48 -> 51;
            case 49 -> 10;
            case 50 -> 26;
            case 51 -> 0;
            case 52 -> 23;
            case 53 -> 32;
            case 54 -> 29;
            case 55 -> 21;
            case 56 -> 8;
            case 57 -> 56;
            case 58 -> 6;
            case 59 -> 44;
            case 60 -> 7;
            case 61 -> 48;
            case 62 -> 27;
            default -> 28;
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
        Entities.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "S\u0016\r\n6IS\u0016\u001aV:FI]\u001aH:SN,L\u0017n\u0014";
        objectArray[1] = "}\u0017',:[}\u00170p6Tg\\0n6A`-b2b\n ";
        objectArray[2] = "`\u001e=yoo`\u001e*%c`zU*;cu}$}o1>";
        objectArray[3] = "\u0010kgkt\n\u0010kp7x\u0005\n p)x\u0010\rQ\"v)Z";
        objectArray[4] = Boolean.TYPE;
        Entities.k[4] = "java/lang/Boolean";
        objectArray[5] = "IF=\u001e{EIF*BwJS\r*\\w_T|z\u0001&";
        objectArray[6] = "P( NLNP(7\u0012@AJc7\f@TM\u0012cT\u0017";
        objectArray[7] = "\u001c\u0013h\u0012v$\u001c\u0013\u007fNz+\u0006X\u007fPz>\u0001)-\f.tK";
        objectArray[8] = "1Fx)P\u00171Fou\\\u0018+\rok\\\r,|=1\u000fF";
        objectArray[9] = Float.TYPE;
        Entities.k[9] = "java/lang/Float";
        objectArray[10] = "`BTu\bt|XV)\u0012`l[\u001d8\u0016hj^Gu\u0013l\u007f\\\u001d\u0202";
        objectArray[11] = "<{J#VK\u0015BV9T\u0017\u000fVF:\u001f\u0006\bE@\u007fB\u0000\u0013CL?VK4RQ%X\u000b\u0000\f";
        objectArray[12] = "\nT\u001e1N\u0015\u0016N\u001cmT\u0001\u0006MW|P\t\u0000H\r1U\r\u0015JW\u0438";
        objectArray[13] = "%\n=hV\u0015%\n*4Z\u001a?A**Z\u000f80xs\n";
        objectArray[14] = "\u0012\u0005\u0015y;2\u0012\u0005\u0002%7=\bN\u0002;7(\u000f?Pcoh";
        objectArray[15] = "CuA\u001a#DCuVF/KY>VX/^^O\u0004\u0007~\u0015";
        objectArray[16] = "\b\fmgSS\u0014\u0016o;IG\u0004\u0015$*MO\u0002\u0010~g@V\u000ePM%ND\u0006\u0012y";
        objectArray[17] = "8RP\u000bI78RGWE8\"\u0019GIE-%h\u0010\u001d\u0017h";
        objectArray[18] = Integer.TYPE;
        Entities.k[18] = "java/lang/Integer";
        objectArray[19] = Void.TYPE;
        Entities.k[19] = "java/lang/Void";
        objectArray[20] = "'i8gWt'i/;[{=\"/%[n:Stx\u000e.";
        objectArray[21] = "-uTI+4-uC\u0015';7>C\u000b'.0O\u0011^uj";
        objectArray[22] = "\u0000\u001a\fKWK\u0000\u001a\u001b\u0017[D\u001aQ\u001b\t[Q\u001d IW\u0002\u0010";
        objectArray[23] = ")\u000f\u00168)o)\u000f\u0001d%`3D\u0001z%u45S$}1";
        objectArray[24] = "\r\u0016\u0019(bR\u0011\f\u001btxF\u0001\u000fPe|N\u0007\n\n(qW\u000bJ\u001bpuI\u0016\u0017PhuS\u0015\u000b\fm>b\u0014\u0001\u0010r@F\u0001\u000f\u001br";
        objectArray[25] = "\u0005E`;\"\"\u0005Ewg.-\u001f\u000ewy.8\u0018\u007f& v}";
        objectArray[26] = Long.TYPE;
        Entities.k[26] = "java/lang/Long";
        objectArray[27] = "TE\u0014\u0016\u0016-TE\u0003J\u001a\"N\u000e\u0003T\u001a7I\u007fV\u000bC";
        objectArray[28] = "~zJK\u0014\u0011b`H\u0017\u000e\u0005rc\u0003\u0006\t\u0016t&^\u0000\u0012\u0010xfJK5\u0001e|D\u000b\u0001";
        objectArray[29] = "\u0016\u0004G\u0002\u001eZ\u001d\u000bVM\u007fT\u0016\u0000R\u0017";
        objectArray[30] = "k\u0006\u001f\u000f~*w\u001c\u001dSd>g\u001fVBc-aZ\u000bDx+m\u001a\u001f\u000fI1q\u0019+Dx+m\u001a\u001f";
        objectArray[31] = "\u001cI@U+2\u0000SB\t1&\u0010P\t\u00185.\u0016USU0*\u0003W\t\u0450";
        objectArray[32] = "\u0003e\u0003ga}\u001f\u007f\u0001;{i\u000f|J*\u007fa\ty\u0010grx\u00059\u0002,r|\u0019e\u0001g~g\bb\b,=E\u0003s\u0011%vK\rc\u0001.|z\u0015";
        objectArray[33] = "\u0017\u0017PId\u0001\u001c\u0018A\u0006\f\u0001\u0012\u0017R";
        objectArray[34] = "J?k%\u0000cV%iy\u001awF&\"h\u001dd@c\u007fn\u0006bL#k%<cH/iy!sQ9ee\u0015";
        objectArray[35] = ";=c7fZ\u0012\u0004\u007f-d\u0006\b\u0010o./\u0017\u000f\u0003ikr\u0011\u0014\u0005e+fZ3\u0014x1h\u001a\u0007J";
        objectArray[36] = "\r:r6)/\u0011 pj3;\u0001#;{4(\u0007ff}/.\u000b&r6\u00195\r$py5\t\u0007<aq5=";
        objectArray[37] = "\u007fe\r1\"*c\u007f\u000fm8>s|D|?-u9\u0019z$+yy\r1\u001e*|{9z$+yy\r";
        objectArray[38] = "Q\u0000\u001f )\u0012Z\u000f\u000eoE\u0011T\r\f i";
        objectArray[39] = "-JeE3f1Pg\u0019)r!S,\b.a'\u0016a\u0004,~#VfE\u0002|/Uc\u0005%F6Qn\u0018";
        objectArray[40] = "\"6'Rhs)96\u001d\u0015k:>?T";
        objectArray[41] = "\u0011\u0017m]N`\r\ro\u0001Tt\u001d\u000e$\u0010P|\u001b\u000b~]]e\u0017Kl\u0016]a\u000b\u0017o]Qz\u001a\u0010f\u0016\u0012X\u0011\u0001\u007f\u001fY";
        objectArray[42] = "/Y=RFN\u0006`!HD\u0012\u001ct1K\u000f\u0003\u001bg7\u000eR\u0005\u0000a;NFN'p&TH\u000e\u0013.";
        objectArray[43] = "\nR\t\u000e:.\u0014Z\u0013Ar.\u000eP\u000b\u0006{5Nq\u0010\u0000x>\u0001],\u001ad+\fZ\u001a\u001d";
        objectArray[44] = "4\u007faP\u000e\"(ec\f\u001468f(\u001d\u0010>>crP\u001d'2#s\n\u0015;(#i\u001c\u001628yuP/4)bj\u0012\u001e6)";
        objectArray[45] = "<\u0019\u0010~>$c\u000eR+\u0003xm\tM!oJ=K\u0017v\u0003q:\u000bG(o'eLMF";
        objectArray[46] = "xqNwaryi\u001bm\u0007\u0159Hu\u0002y}31q\u0013,u";
        objectArray[47] = "\u0016!0;oML?vw\u0000\u0018\u0018\"Tvj*\u00192sjf\u001e\u000fNsi{\u001e\u001d(\u007fe~\u001ct\"14`\u001d\r5ridq";
        objectArray[48] = "5>\u0017\u0000]cp\u007f\u0013=_1pc\tQmf=>V\r:e7y^B\\.rzQ=";
        objectArray[49] = "ihy\u0014\\\u001ahp,\u000e:\u04dbY:*NQ\f);2\u001bK";
        objectArray[50] = "6\u0014F#\u0007}7\f\u00139a\u01b8\u0006\u000e\u0015,\u0000hz\b\u0006!\u001f";
        objectArray[51] = "\fKV1\u0010oH\nW<,oXI]?@]\u000b\u000e\u0003f\u0011\n\u000fV]&Pa\t_Q2,1^V\f\"Ag\u000b\f\u0001X";
        objectArray[52] = "]\u001f\u001eS2RY\u001aK^^S\u0007\u0010F@\t\u0004YG\u001e,bQ[E\u001f\u0015=F\u0019\u0010";
        objectArray[53] = "|vF\u0005ws(\u007f\u0005\\\u0007&vsG2>w/)?\t=3{xS_btq\u0016";
        objectArray[54] = ".\"i\u0014l&t</X\u0003u!1\bMgg!M5H:pqs0\u0019~qL";
        objectArray[55] = "Q$9\u001f5\u001c\u001aa:\u0010J\u001f\u0005c#H&-V!y\u0012tzU%&C0@\u000f/*\u0012JA\u0003|rU'\u0017V&\u007f/";
        objectArray[56] = "Q\")dli\u0005+j=\u001c2Q>0cp\u0000\u0000sh;%WQ: mp5C8.?\u001c9]$m\u007fl2Sx6\u0004";
        objectArray[57] = "fS7ZDZgKb@\"\u0439VI\u007fP\\F.Vd\u0000\u0019";
        objectArray[58] = "N\\I0!@ER\u0015kZUMAOj6g\u001d\u0000\u0015<Z_\u001a\u0005\u0013o*\u0000NAT\r";
        objectArray[59] = "W_(v7+\t\u001336U\u0292iQ4w:x\u000f]8r8\u0011";
        objectArray[60] = "vyF\u0013\u0005Xc`\\\u0018;\nt~}\u0010P\u0006t~%\u0019@\u0015w\u007fW\u0004I\u000bk\u0002";
        objectArray[61] = "\u0012;uW|{Y~vX\u0003xF|o\u0000oJ\u0014;5V2\u001d\u0016:j\u000by'L0fZ\u0003$\u0010z?\u0018eoUy0g";
        objectArray[62] = "\u000e/S\f\u00114KnW1\u0013fKrM]!1\u0006/\u0013\bv0\\q\u001bK\u001bf\t+\u00161";
        objectArray[63] = "ed;#D?aan.(>?kc0\u007fi`68\\I- :b&\u0015-&y";
        objectArray[64] = "\u0001u\u000bN8I\u00073\u0016QJe%\u00161g\u0007.\u0001u\u000bN8I\u00073\u0016Q";
        objectArray[65] = "\u001c,r}]0\b32ee#\n!bl\u00194\u001d\u0015nk\u00198\u0001!x\u0017\u0019;\u001c!jq\u00157\u0019#\u0003{[f\u0007\"zl\u0018;\u0003N";
        objectArray[66] = "H9y*2~\u0012'?f]\u01a6*m-yl8G;x#aBFhyz1;Q+$~]";
        objectArray[67] = "4_v#\u001ez H.2o&0O(6\u0003\u0014c\nxhox6Py+\u0002.c\ntQ";
        objectArray[68] = "\u0004w#{\r5\u00021>d\u007f\u0015/\u0000RsF#\f<5u\u0000>\u0013";
        objectArray[69] = "\u0003=u\u0010[\u000e\u0003wn\u00166\b\u0005{i\u001aZ:V>1L6V\u0003d8\u0007[\u0000V>5}";
        objectArray[70] = "T[5h `UC`rF\u044bd_yf<!\u001d[h34";
        objectArray[71] = "@>\bmi|\\(\\m\u0007k=8Q-j8Y.\u0011s`GFsQpx#P3\u000fz\u0007";
        objectArray[72] = "U3\u0006!{i\u000f-@m\u0014\u05547gRr%/Z1\u0007((U";
        objectArray[73] = ",M?5{,w\t-%\u0018\u0000\r2\u001e\u001eDK,M?5{,w\t-%";
        objectArray[74] = "r0@<-xd\"Sb\u0012b}:P4Ur\u0014`@$|!j:Q;+\u001cr0@<-xd\"Sb\u0012";
        objectArray[75] = "qv{9\u0005 47\u007f\u0004\u0007r4+eh5%yv;?b&s12{\u0004m62=\u0004\u000e!w+n}\u0019b*/\u0002";
        objectArray[76] = "D;\bd\u000baE#]~mp\u000f\u0019^t\u0011p\u00104|h\u0007\u0011\u001bc\u00013\u000faD7Etm*\u001f:\bu\u0000|J`\u0005\u000f";
        objectArray[77] = "5[I2\u0006\u000e=\u0002\u0012ddM%[\u000f4#]L\u0004\u0019:UI!RL`X35[I2\u0006\u000e=\u0002\u0012dd";
        objectArray[78] = "HK\u000ehRYL\b\u000e,0B\u001b\r\u000bv\\pKNR!0\u0019\u001b\f\u0005,NC\n\u0013R\u0011";
        objectArray[79] = "\u001fh\u001b\u0002-\u001fX-\u0018Q\u001dRe-B^p\u0001\u0001;\u0002\u0000z~\u001efB\u0003b\u001a\b&\u001c\t\u001d";
        objectArray[80] = ")d:Hc\u0006l%>uaTl9$\u0019S\u0006-`xL\u0004X|0,IjSi&*uh\u0007/9/\f\u007fDr=C";
        objectArray[81] = "SXr\u007fY\u0001\fO0*d]\u0002H/ \boT\u000fvv\\8T_,v\u001eU\u0002\nv{d";
        objectArray[82] = "LQ{\u0011,\rMI.\u000bJ\u0014|\u0002*C'\u001e\u0000O*C7}MSs\u0017)\u0001\u0000Ss\u0007J";
        objectArray[83] = "b~i2&\u0018cf<(@\u0450R\u007f$`}\u00018r#=1";
        objectArray[84] = "<\u0017'i\u000bT(\u0000\u007fxz\b8\u0007y|\u0016:kB&\"zW6\u001bgg\u0011Q?\u0017s\u001bA\u00066Jcv\u0017SlG\u0019";
        objectArray[85] = ";\u0001k\u0005p\u00053\u0005k\u0000\u000b\t?\u0005u\u0002g;lD,]\u000bW9\u001a$\u001ff\u0001l@)e";
        objectArray[86] = "YM/:B\u0018\u000b\u001e,3|CX#t)@Y_Lp,\u0015T";
        Object[] objectArray2 = objectArray;
        objectArray[87] = "\u007f\u0004]\u0016SA{\u0015\b\u001ebCt\u0005f\r\u0019Ys\u0018\\\r\u001eI\u0019\u0004\u0006\u0013\u0018\u0001`\u0013Z\t\b8\u007f\u0004]\u0016SA{\u0015\b\u001eb";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Entities.i(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Entities.j[n] = clazz = Class.forName(k[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = Entities.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Entities.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = Entities.i(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Entities.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Entities.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Entities.e(clazz3, string2, clazz2)) != null) {
                    Entities.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Entities.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Entities.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Entities.j(2067976184424276L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Entities.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Entities.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = Entities.i(l, l2);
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
                clazz3 = Entities.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Entities.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Entities.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        Entities.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Entities.j(2067976184424276L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Entities.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Entities.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Entities.j(2067976184424276L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'F' || c == '\u00d3' || c == 'g' || c == '\u00a4') {
                field = Entities.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Entities.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Entities.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Entities" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Entities.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Entities.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T b(Object... args) {
        return null;
    }
    private static <T> T c(Object... args) {
        return null;
    }
    private static <T> T e(Object... args) {
        return null;
    }
    private static <T> T f(Object... args) {
        return null;
    }
    private static <T> T i(Object... args) {
        return null;
    }
    private static <T> T j(Object... args) {
        return null;
    }
    private static <T> T k(Object... args) {
        return null;
    }
    private static <T> T l(Object... args) {
        return null;
    }
}

