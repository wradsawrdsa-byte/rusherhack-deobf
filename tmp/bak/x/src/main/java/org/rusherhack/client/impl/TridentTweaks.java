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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2846;
import net.minecraft.class_2886;
import net.minecraft.class_7202;
import org.rusherhack.client.GlobalsImpl14;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinMinecraft;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.accessors.world.IMixinClientLevel;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.RusherhackImpl44;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.field134;
import org.rusherhack.client.impl.field255;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class TridentTweaks
extends ToggleableModule {
    private final Timer invoke37;
    private final NumberSetting<Integer> invoke106;
    private final BooleanSetting field594;
    public static TridentTweaks field378;
    public final BooleanSetting field503;
    private final NumberSetting<Float> field55;
    private final BooleanSetting field178;
    public final BooleanSetting string14;
    private final BooleanSetting field283;
    private final BooleanSetting method18;
    private final BooleanSetting w;
    private final NumberSetting<Integer> field595;
    private final BooleanSetting string48;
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
    @Subscribe
    private void field424(EventUpdate object) {
        Object object2;
        block83: {
            int n;
            block78: {
                Setting[] settingArray;
                block79: {
                    Object object3;
                    block82: {
                        boolean bl;
                        float f;
                        block80: {
                            block81: {
                                block77: {
                                    block75: {
                                        block76: {
                                            block73: {
                                                Object object4;
                                                block69: {
                                                    Object object5;
                                                    block72: {
                                                        boolean bl2;
                                                        block71: {
                                                            block70: {
                                                                block68: {
                                                                    block66: {
                                                                        block67: {
                                                                            long l = a ^ 0x5C44B2F4F8B3L;
                                                                            settingArray = ElytraFly.field22();
                                                                            TridentTweaks module_474312 = object4;
                                                                            object4 = object;
                                                                            object = module_474312;
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        bl2 = (Boolean)((TridentTweaks)object).field503.getValue();
                                                                                        if (settingArray == null) break block66;
                                                                                        if (bl2) break block67;
                                                                                    }
                                                                                    catch (class_151 class_1512) {
                                                                                        throw TridentTweaks.a(class_1512);
                                                                                    }
                                                                                    bl2 = Globals.mc.field_1724.method_5721();
                                                                                    if (settingArray == null) break block66;
                                                                                }
                                                                                catch (class_151 class_1513) {
                                                                                    throw TridentTweaks.a(class_1513);
                                                                                }
                                                                                if (!bl2) {
                                                                                    return;
                                                                                }
                                                                            }
                                                                            catch (class_151 class_1514) {
                                                                                throw TridentTweaks.a(class_1514);
                                                                            }
                                                                        }
                                                                        bl2 = (Boolean)((TridentTweaks)object).string48.getValue();
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (settingArray == null) break block68;
                                                                            if (!bl2) break block69;
                                                                        }
                                                                        catch (class_151 class_1515) {
                                                                            throw TridentTweaks.a(class_1515);
                                                                        }
                                                                        bl2 = Globals.mc.field_1724.method_6115();
                                                                    }
                                                                    catch (class_151 class_1516) {
                                                                        throw TridentTweaks.a(class_1516);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        if (settingArray == null) break block70;
                                                                        if (!bl2) break block69;
                                                                    }
                                                                    catch (class_151 class_1517) {
                                                                        throw TridentTweaks.a(class_1517);
                                                                    }
                                                                    bl2 = ItemUtils.isTrident(Globals.mc.field_1724.method_6030());
                                                                }
                                                                catch (class_151 class_1518) {
                                                                    throw TridentTweaks.a(class_1518);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (settingArray == null) break block71;
                                                                        if (!bl2) break block69;
                                                                    }
                                                                    catch (class_151 class_1519) {
                                                                        throw TridentTweaks.a(class_1519);
                                                                    }
                                                                    object5 = object;
                                                                    if (settingArray == null) break block72;
                                                                }
                                                                catch (class_151 class_15110) {
                                                                    throw TridentTweaks.a(class_15110);
                                                                }
                                                                bl2 = ((TridentTweaks)object5).invoke37.ticksPassed((Integer)((TridentTweaks)object5).field595.getValue());
                                                            }
                                                            catch (class_151 class_15111) {
                                                                throw TridentTweaks.a(class_15111);
                                                            }
                                                        }
                                                        try {
                                                            if (!bl2) break block69;
                                                            Globals.mc.field_1761.method_2897(Globals.mc.field_1724);
                                                            ((IMixinMinecraft)((Object)Globals.mc)).setRightClickDelay(3 >> 2);
                                                            object5 = object;
                                                        }
                                                        catch (class_151 class_15112) {
                                                            throw TridentTweaks.a(class_15112);
                                                        }
                                                    }
                                                    ((TridentTweaks)object5).invoke37.reset();
                                                }
                                                object4 = PlayerUtils.getInput();
                                                try {
                                                    block74: {
                                                        try {
                                                            try {
                                                                try {
                                                                    n = Globals.mc.field_1724.method_6115();
                                                                    if (settingArray == null) break block73;
                                                                    if (n == 0) break block74;
                                                                }
                                                                catch (class_151 class_15113) {
                                                                    throw TridentTweaks.a(class_15113);
                                                                }
                                                                n = ItemUtils.isTrident(Globals.mc.field_1724.method_6030());
                                                                if (settingArray == null) break block73;
                                                            }
                                                            catch (class_151 class_15114) {
                                                                throw TridentTweaks.a(class_15114);
                                                            }
                                                            if (n == 0) return;
                                                        }
                                                        catch (class_151 class_15115) {
                                                            throw TridentTweaks.a(class_15115);
                                                        }
                                                    }
                                                    n = Globals.mc.field_1724.method_24828();
                                                }
                                                catch (class_151 class_15116) {
                                                    throw TridentTweaks.a(class_15116);
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (settingArray == null) break block75;
                                                                if (n == 0) break block76;
                                                            }
                                                            catch (class_151 class_15117) {
                                                                throw TridentTweaks.a(class_15117);
                                                            }
                                                            n = ((PlayerInput)object4).hasHorizontalInput();
                                                            if (settingArray == null) break block75;
                                                        }
                                                        catch (class_151 class_15118) {
                                                            throw TridentTweaks.a(class_15118);
                                                        }
                                                        if (n != 0) break block76;
                                                    }
                                                    catch (class_151 class_15119) {
                                                        throw TridentTweaks.a(class_15119);
                                                    }
                                                    double d = Globals.mc.field_1724.method_18798().field_1351 - 0.0;
                                                    n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                                    if (settingArray == null) break block75;
                                                }
                                                catch (class_151 class_15120) {
                                                    throw TridentTweaks.a(class_15120);
                                                }
                                                if (n < 0) {
                                                    return;
                                                }
                                            }
                                            catch (class_151 class_15121) {
                                                throw TridentTweaks.a(class_15121);
                                            }
                                        }
                                        n = RusherhackImpl44.string72.method35();
                                    }
                                    try {
                                        if (settingArray == null) break block77;
                                        if (n != 0) {
                                            return;
                                        }
                                    }
                                    catch (class_151 class_15122) {
                                        throw TridentTweaks.a(class_15122);
                                    }
                                    n = ((Boolean)((TridentTweaks)object).method18.getValue()).booleanValue();
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (settingArray == null) break block78;
                                                    if (n == 0) break block79;
                                                }
                                                catch (class_151 class_15123) {
                                                    throw TridentTweaks.a(class_15123);
                                                }
                                                n = ((PlayerInput)object4).forward();
                                                if (settingArray == null) break block78;
                                            }
                                            catch (class_151 class_15124) {
                                                throw TridentTweaks.a(class_15124);
                                            }
                                            if (n == 0) break block79;
                                        }
                                        catch (class_151 class_15125) {
                                            throw TridentTweaks.a(class_15125);
                                        }
                                        Object object6 = object;
                                        n = ((TridentTweaks)object6).invoke37.ticksPassed((Integer)((TridentTweaks)object6).invoke106.getValue()) ? 1 : 0;
                                        if (settingArray == null) break block78;
                                    }
                                    catch (class_151 class_15126) {
                                        throw TridentTweaks.a(class_15126);
                                    }
                                    if (n == 0) break block79;
                                }
                                catch (class_151 class_15127) {
                                    throw TridentTweaks.a(class_15127);
                                }
                                f = Globals.mc.field_1724.method_36455();
                                try {
                                    try {
                                        bl = (Boolean)((TridentTweaks)object).field283.getValue();
                                        if (settingArray == null) break block80;
                                        if (!bl) break block81;
                                    }
                                    catch (class_151 class_15128) {
                                        throw TridentTweaks.a(class_15128);
                                    }
                                    Globals.mc.field_1724.method_36457(((Float)((TridentTweaks)object).field55.getValue()).floatValue());
                                }
                                catch (class_151 class_15129) {
                                    throw TridentTweaks.a(class_15129);
                                }
                            }
                            try {
                                Object object3 = object;
                                object3 = object3;
                                ((TridentTweaks)object7).field205(3 >> 1);
                                if (settingArray == null) break block82;
                                bl = (Boolean)((TridentTweaks)object3).field283.getValue();
                            }
                            catch (class_151 class_15130) {
                                throw TridentTweaks.a(class_15130);
                            }
                        }
                        try {
                            if (bl) {
                                Globals.mc.field_1724.method_36457(f);
                            }
                        }
                        catch (class_151 class_15131) {
                            throw TridentTweaks.a(class_15131);
                        }
                        object3 = object;
                    }
                    ((TridentTweaks)object3).invoke37.reset();
                    return;
                }
                try {
                    object2 = object;
                    if (settingArray == null) break block83;
                    n = ((Boolean)((TridentTweaks)object2).w.getValue()).booleanValue();
                }
                catch (class_151 class_15132) {
                    throw TridentTweaks.a(class_15132);
                }
            }
            if (n == 0) return;
            object2 = object;
        }
        ((TridentTweaks)object2).field205(5 >> 3);
    }

    public TridentTweaks() {
        super("TridentTweaks", "Tweak the way that Tridents work", ModuleCategory.MOVEMENT);
        long l = a ^ 0x777EA5AC7A59L;
        TridentTweaks module_474312 = this;
        long unused0 = 0x33987FDE4CB5654L ^ l;
        long unused1 = 0x71FE04FBF23FFC51L ^ l;
        TridentTweaks module_4743122 = this;
        long unused2 = 0x30BE72CFAA94895L ^ l;
        long unused3 = 0x2ED2C38509DFDB1L ^ l;
        module_474312.field503 = new BooleanSetting("Anywhere", "Allows you to use tridents out of water", (2 ^ 3) != 0);
        TridentTweaks module_4743123 = this;
        long unused4 = 0x621995C8EFBFA27DL ^ l;
        long unused5 = 0x4B58E332A0137B0EL ^ l;
        module_4743122.string14 = new BooleanSetting("Instant", "Allows you to instantly use tridents", (4 ^ 5) != 0);
        TridentTweaks module_4743124 = this;
        long unused6 = 0x522A6C2A60766B45L ^ l;
        long unused7 = 0x3FE373D12B8834F6L ^ l;
        module_474312.string48 = new BooleanSetting("Spam", "Automatically use a trident while right clicking", 5 >> 3);
        TridentTweaks module_4743125 = this;
        long unused8 = 0x39982DA5215F59A8L ^ l;
        module_474312.field595 = new NumberSetting<Integer>("Delay", 3, 3 >> 1, (int)20);
        TridentTweaks module_4743126 = this;
        long unused9 = 0x672596A1540E9DA8L ^ l;
        long unused10 = 0x3A52862FCD22D9F1L ^ l;
        module_474312.method18 = new BooleanSetting("h=]'k'F;]", "Automatically use trident boost while moving", (2 & 5) != 0);
        TridentTweaks module_4743127 = this;
        long unused11 = 0x5A79EF6E228CB08BL ^ l;
        module_474312.invoke106 = new NumberSetting<Integer>("Delay", 3, 2 ^ 3, (int)20);
        TridentTweaks module_4743128 = this;
        long unused12 = 0x1B978DC6313BF94DL ^ l;
        module_474312.field283 = new BooleanSetting("PitchSpoof", (3 ^ 3) != 0);
        TridentTweaks module_4743129 = this;
        long unused13 = 0x2D90CAE1BA61BD09L ^ l;
        module_474312.field55 = new NumberSetting<Float>("y!]+A", Float.valueOf(0.0f), Float.valueOf(-90.0f), Float.valueOf(90.0f));
        TridentTweaks module_47431210 = this;
        long unused14 = 0x17B52ACBEAD9D5BDL ^ l;
        long unused15 = 0x41E3E4532210F9ECL ^ l;
        module_474312.w = new BooleanSetting("GrimDisabler", "Bypass grim movement checks when a trident is in your inventory", (4 ^ 5) != 0);
        TridentTweaks module_47431211 = this;
        long unused16 = 0x52BB2A66CB2B7CE9L ^ l;
        module_474312.field594 = new BooleanSetting("Inventory", (3 & 5) != 0);
        TridentTweaks module_47431212 = this;
        long unused17 = 0x479F42F41EE619EAL ^ l;
        module_474312.field178 = new BooleanSetting("Test", 5 >> 2).setHidden((3 & 5) != 0);
        TridentTweaks module_47431213 = this;
        module_474312.invoke37 = new Timer();
        field378 = module_474312;
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[5 >> 3] = this.field595;
        TridentTweaks.e("\u00c5", (Object)module_474312.string48, (Object)settingArray, (long)-5861563015840091088L, (long)l);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = this.invoke106;
        settingArray2[2 ^ 3] = this.field283;
        TridentTweaks.e("\u00c5", (Object)this.method18, (Object)settingArray2, (long)-5861563015840091088L, (long)l);
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[2 & 5] = this.field55;
        TridentTweaks.e("\u00c5", (Object)this.field283, (Object)settingArray3, (long)-5861563015840091088L, (long)l);
        Setting[] settingArray4 = new Setting[2];
        settingArray4[3 >> 2] = this.field594;
        settingArray4[4 ^ 5] = this.field178;
        TridentTweaks.e("\u00c5", (Object)this.w, (Object)settingArray4, (long)-5861563015840091088L, (long)l);
        Setting[] settingArray5 = new Setting[5];
        settingArray5[3 >> 2] = this.field503;
        settingArray5[5 >> 2] = this.string14;
        settingArray5[2] = this.string48;
        settingArray5[3] = this.method18;
        settingArray5[4] = this.w;
        TridentTweaks.e("\u00c5", (Object)this, (Object)settingArray5, (long)-5858468963122427047L, (long)l);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void field205(boolean n) {
        int n2;
        long l;
        block39: {
            int n3;
            TridentTweaks module_474312;
            block40: {
                int n4;
                Setting[] settingArray;
                block37: {
                    block38: {
                        class_1268 class_12682;
                        block35: {
                            block36: {
                                class_1268 class_12683;
                                block34: {
                                    block33: {
                                        Object object;
                                        block41: {
                                            Object object2;
                                            block27: {
                                                block28: {
                                                    Object object3;
                                                    block31: {
                                                        CallSite callSite;
                                                        block32: {
                                                            Object object4;
                                                            block30: {
                                                                block29: {
                                                                    l = a ^ 0x16B53C85448EL;
                                                                    settingArray = field134.field22();
                                                                    module_474312 = this;
                                                                    boolean bl = 4 ^ 5;
                                                                    object = n4 = InventoryUtils.findItem(class_17992 -> {
                                                                        boolean bl;
                                                                        block15: {
                                                                            block16: {
                                                                                long l = a ^ 0x3F31CCB77E3FL;
                                                                                Setting[] settingArray = ElytraFly.field22();
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        bl = ItemUtils.isTrident(class_17992);
                                                                                                        if (settingArray == null) break block15;
                                                                                                        if (bl) {
                                                                                                        }
                                                                                                        break block16;
                                                                                                    }
                                                                                                    catch (class_151 class_1512) {
                                                                                                        throw TridentTweaks.a(class_1512);
                                                                                                    }
                                                                                                    bl = class_17992.method_7942();
                                                                                                    if (settingArray == null) break block15;
                                                                                                }
                                                                                                catch (class_151 class_1513) {
                                                                                                    throw TridentTweaks.a(class_1513);
                                                                                                }
                                                                                                if (bl) {
                                                                                                }
                                                                                                break block16;
                                                                                            }
                                                                                            catch (class_151 class_1514) {
                                                                                                throw TridentTweaks.a(class_1514);
                                                                                            }
                                                                                            bl = GlobalsImpl14.string81(class_17992);
                                                                                            if (settingArray == null) break block15;
                                                                                        }
                                                                                        catch (class_151 class_1515) {
                                                                                            throw TridentTweaks.a(class_1515);
                                                                                        }
                                                                                        if (bl) {
                                                                                        }
                                                                                        break block16;
                                                                                    }
                                                                                    catch (class_151 class_1516) {
                                                                                        throw TridentTweaks.a(class_1516);
                                                                                    }
                                                                                    return 3 >> 1;
                                                                                }
                                                                                catch (class_151 class_1517) {
                                                                                    throw TridentTweaks.a(class_1517);
                                                                                }
                                                                            }
                                                                            bl = false;
                                                                        }
                                                                        return bl;
                                                                    }, bl, (boolean)((Predicate)bl));
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                object2 = 36;
                                                                                if (settingArray == null) break block27;
                                                                                if (object >= object2) break block28;
                                                                            }
                                                                            catch (class_151 class_1512) {
                                                                                throw TridentTweaks.e("\u00c6", (Object)class_1512, (long)-8039543386053773281L, (long)l);
                                                                            }
                                                                            object = (Boolean)((Setting)((Object)TridentTweaks.e("\u00eb", (Object)module_474312, (long)-8043140058988481867L, (long)l))).getValue();
                                                                            if (settingArray == null) break block29;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw TridentTweaks.e("\u00c6", (Object)class_1513, (long)-8039543386053773281L, (long)l);
                                                                        }
                                                                        if (object == 0) return;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw TridentTweaks.e("\u00c6", (Object)class_1514, (long)-8039543386053773281L, (long)l);
                                                                    }
                                                                    object = n4;
                                                                }
                                                                try {
                                                                    object4 = -1;
                                                                    if (settingArray == null) break block30;
                                                                    if (object == object4) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (class_151 class_1515) {
                                                                    throw TridentTweaks.e("\u00c6", (Object)class_1515, (long)-8039543386053773281L, (long)l);
                                                                }
                                                                CallSite callSite2 = TridentTweaks.e("\u00c6", (Object)TridentTweaks.e("P", (long)-8042275362752796136L, (long)l), (long)-8042134446037236709L, (long)l);
                                                                Object object = callSite2;
                                                                object = callSite2;
                                                            }
                                                            int n5 = object4;
                                                            try {
                                                                object3 = -1;
                                                                if (settingArray == null) break block31;
                                                                if (object != object3) break block32;
                                                            }
                                                            catch (class_151 class_1516) {
                                                                throw TridentTweaks.e("\u00c6", (Object)class_1516, (long)-8039543386053773281L, (long)l);
                                                            }
                                                            callSite = 8;
                                                        }
                                                        InventoryUtils.swapSlots(n4, (int)callSite);
                                                        Object v11 = callSite + 36;

                                                        Object object = v11;
                                                        object = v11;
                                                    }
                                                    Object object5 = object3;
                                                    break block41;
                                                }
                                                int n6 = n4;
                                                Object object = n6;
                                                object = n6;
                                            }
                                            CallSite callSite = object2;
                                        }
                                        try {
                                            if (object >= 45) break block33;
                                            class_12683 = class_1268.field_5808;
                                            break block34;
                                        }
                                        catch (class_151 class_1517) {
                                            throw TridentTweaks.e("\u00c6", (Object)class_1517, (long)-8039543386053773281L, (long)l);
                                        }
                                    }
                                    class_12683 = class_1268.field_5810;
                                }
                                class_12682 = class_12683;
                                n3 = InventoryUtils.getSelectedHotbarSlot();
                                try {
                                    try {
                                        if (settingArray == null) break block35;
                                        if (class_12682 != class_1268.field_5808) break block36;
                                    }
                                    catch (class_151 class_1518) {
                                        throw TridentTweaks.e("\u00c6", (Object)class_1518, (long)-8039543386053773281L, (long)l);
                                    }
                                    InventoryUtils.setHotbarSlot((int)(var6_11 - 36));
                                    ((IMixinMultiPlayerGameMode)((Object)Globals.mc.field_1761)).invokeEnsureHasSentCarriedItem();
                                }
                                catch (class_151 class_1519) {
                                    throw TridentTweaks.e("\u00c6", (Object)class_1519, (long)-8039543386053773281L, (long)l);
                                }
                            }
                            class_7202 class_72022 = ((IMixinClientLevel)((Object)TridentTweaks.e("\u00eb", (Object)Globals.mc, (long)-8039089044735225729L, (long)l))).invokeGetBlockStatePredictionHandler();
                            int n7 = class_72022.method_41937().method_41942();
                            class_72022.close();
                            TridentTweaks.e("\u00c5", (Object)TridentTweaks.e("\u00eb", (Object)TridentTweaks.e("\u00eb", (Object)Globals.mc, (long)-8042218438588892763L, (long)l), (long)-8043073228333116197L, (long)l), (Object)new class_2886(class_12682, n7, (float)TridentTweaks.e("\u00c5", (Object)field255.field482, (long)-8042636640772371669L, (long)l), (float)TridentTweaks.e("\u00c5", (Object)field255.field482, (long)-8040898867557506534L, (long)l)), (long)-8039694636377412204L, (long)l);
                            TridentTweaks.e("\u00c5", (Object)TridentTweaks.e("\u00eb", (Object)TridentTweaks.e("\u00eb", (Object)Globals.mc, (long)-8042218438588892763L, (long)l), (long)-8043073228333116197L, (long)l), (Object)new class_2846(class_2846.class_2847.field_12974, class_2338.field_10980, class_2350.field_11033), (long)-8039694636377412204L, (long)l);
                        }
                        try {
                            try {
                                n2 = var1_4;
                                if (settingArray == null) break block37;
                                if (n2 == false) break block38;
                            }
                            catch (class_151 class_15110) {
                                throw TridentTweaks.e("\u00c6", (Object)class_15110, (long)-8039543386053773281L, (long)l);
                            }
                            TridentTweaks.e("\u00c5", (Object)TridentTweaks.e("\u00c5", (Object)TridentTweaks.e("\u00eb", (Object)Globals.mc, (long)-8042218438588892763L, (long)l), (Object)((Object)class_12682), (long)-8041409768508515085L, (long)l), (Object)TridentTweaks.e("\u00eb", (Object)Globals.mc, (long)-8039089044735225729L, (long)l), (Object)TridentTweaks.e("\u00eb", (Object)Globals.mc, (long)-8042218438588892763L, (long)l), (int)(3 >> 2), (long)-8039810574466968546L, (long)l);
                        }
                        catch (class_151 class_15111) {
                            throw TridentTweaks.e("\u00c6", (Object)class_15111, (long)-8039543386053773281L, (long)l);
                        }
                    }
                    n2 = n4;
                }
                try {
                    try {
                        if (settingArray == null) break block39;
                        if (n2 >= 36) break block40;
                    }
                    catch (class_151 class_15112) {
                        throw TridentTweaks.e("\u00c6", (Object)class_15112, (long)-8039543386053773281L, (long)l);
                    }
                    InventoryUtils.swapSlots(n4, InventoryUtils.getSelectedHotbarSlot());
                }
                catch (class_151 class_15113) {
                    throw TridentTweaks.e("\u00c6", (Object)class_15113, (long)-8039543386053773281L, (long)l);
                }
            }
            InventoryUtils.setHotbarSlot(n3);
            n2 = ((Boolean)((Setting)((Object)TridentTweaks.e("\u00eb", (Object)module_474312, (long)-8039341702081352991L, (long)l))).getValue()).booleanValue() ? 1 : 0;
        }
        try {
            if (n2 == 0) return;
            ((IMixinMultiPlayerGameMode)((Object)Globals.mc.field_1761)).invokeEnsureHasSentCarriedItem();
            return;
        }
        catch (class_151 class_15114) {
            throw TridentTweaks.e("\u00c6", (Object)class_15114, (long)-8039543386053773281L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x168E;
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
                throw new RuntimeException("org/rusherhack/client/impl/TridentTweaks", exception);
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
            TridentTweaks.c[n2] = TridentTweaks.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TridentTweaks.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TridentTweaks" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x68DE;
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
                throw new RuntimeException("org/rusherhack/client/impl/TridentTweaks", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            TridentTweaks.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = TridentTweaks.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TridentTweaks" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 13;
            case 1 -> 56;
            case 2 -> 43;
            case 3 -> 38;
            case 4 -> 34;
            case 5 -> 39;
            case 6 -> 42;
            case 7 -> 58;
            case 8 -> 17;
            case 9 -> 33;
            case 10 -> 48;
            case 11 -> 52;
            case 12 -> 27;
            case 13 -> 16;
            case 14 -> 10;
            case 15 -> 14;
            case 16 -> 49;
            case 17 -> 29;
            case 18 -> 4;
            case 19 -> 6;
            case 20 -> 26;
            case 21 -> 1;
            case 22 -> 45;
            case 23 -> 60;
            case 24 -> 36;
            case 25 -> 41;
            case 26 -> 12;
            case 27 -> 46;
            case 28 -> 19;
            case 29 -> 5;
            case 30 -> 59;
            case 31 -> 55;
            case 32 -> 20;
            case 33 -> 62;
            case 34 -> 32;
            case 35 -> 63;
            case 36 -> 57;
            case 37 -> 35;
            case 38 -> 51;
            case 39 -> 61;
            case 40 -> 21;
            case 41 -> 24;
            case 42 -> 9;
            case 43 -> 47;
            case 44 -> 23;
            case 45 -> 54;
            case 46 -> 0;
            case 47 -> 44;
            case 48 -> 8;
            case 49 -> 22;
            case 50 -> 15;
            case 51 -> 3;
            case 52 -> 30;
            case 53 -> 18;
            case 54 -> 25;
            case 55 -> 50;
            case 56 -> 31;
            case 57 -> 53;
            case 58 -> 28;
            case 59 -> 40;
            case 60 -> 7;
            case 61 -> 2;
            case 62 -> 11;
            default -> 37;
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
        TridentTweaks.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "d\\9\u0018``d\\.Dlo~\u0017.Zlzyfz\u0002;";
        objectArray[1] = "\n\u001b\u0016\u007fcJ\n\u001b\u0001#oE\u0010P\u0001=oP\u0017!Pe=";
        objectArray[2] = "&03X\u0015\r:*1\u0004\u000f\u0019*)z\u0015\u000b\u0011,, X\u0006\b l!\u0002\u000e\u0014:l\u001d\u0002\u0002\u0015\u001c6=\u001a\u0014";
        objectArray[3] = "#@;`[\u001a#@,<W\u00159\u000b,\"W\u0000>z~y\u000fJ";
        objectArray[4] = Boolean.TYPE;
        TridentTweaks.k[4] = "java/lang/Boolean";
        objectArray[5] = "31\u0003`\u0018731\u0014<\u00148)z\u0014\"\u0014-.\u000bA}C";
        objectArray[6] = "\u001dw\u001d7S.\u001dw\nk_!\u0007<\nu_4\u0000MX/\u000bp";
        objectArray[7] = Void.TYPE;
        TridentTweaks.k[7] = "java/lang/Void";
        objectArray[8] = "t\u001e\u0015_2\u0002h\u0004\u0017\u0003(\u0016x\u0007\\\u0012,\u001e~\u0002\u0006_)\u001ak\u0000\\\u0203";
        objectArray[9] = "'_\u001a:\u001dY;E\u0018f\u0007M+FSw\u0000^-\u0003\u000eq\u001bX!C\u001a:-C'A\u0018u\u0001\u007f-Y\t}\u0001K";
        objectArray[10] = "K_nz|[K_y&pTQ\u0014y8pAVe)e!";
        objectArray[11] = "{\fo|M,g\u0016m W8w\u0015&1P+qP{7K-}\u0010o|l<`\na<X";
        objectArray[12] = "dl\u00032\u0002$oc\u0012}c*dh\u0016'";
        objectArray[13] = Float.TYPE;
        TridentTweaks.k[13] = "java/lang/Float";
        objectArray[14] = "PLh\f,hLVjP6|\\U!A1oZ\u0010|G*iVPh\f\u0010hR\\jP\rxKJfL9";
        objectArray[15] = "\u0015w%\f;Q\u001ex4C\\S\u000bs4\bg";
        objectArray[16] = Integer.TYPE;
        TridentTweaks.k[16] = "java/lang/Integer";
        objectArray[17] = "\u0019\u00179\u0016'\u0016\u0012\u0018(YK\u0015\u001c\u001a*\u0016g";
        objectArray[18] = Double.TYPE;
        TridentTweaks.k[18] = "java/lang/Double";
        objectArray[19] = "T\r\u00049y=H\u0017\u0006ec)X\u0014Mtd:^Q\u0016cb$HQ7~f-I";
        objectArray[20] = "\u0015m%x\u00001\tw'$\u001a%\u0019tl5\u001e-\u001fq6x\u001b)\nsl\u0393";
        objectArray[21] = "'5\u0001zoP;/\u0003&uD+,H7qL-)\u0012ztH8+H\u01a7";
        objectArray[22] = "/%QiX{/%F5Tt5nF+Ta2\u001f\u0014r\u0004";
        objectArray[23] = "fb;k\u001cvzx97\u0006bj{r&\u0002jl~(k\u000fs`>)1\u0007oz>3'\u0004fjd/k>ohi97'mye(";
        objectArray[24] = "&2s\u0013>d:(qO$p*+:^ x,.`\u0013%|9,:\u014d";
        objectArray[25] = "\u001e$u\u001c\u001c\f7\u001di\u0006\u001eP-\ty\u0005UA*\u001a\u007f@\bG1\u001cs\u0000\u001c\f\u0016\rn\u001a\u0012L\"S";
        objectArray[26] = "c7Zu\u001cg\u007f-X)\u0006so.\u00138\u0002{i+Iu\u000fbekH/\u0007~\u007fkm7\u000fki7h/\u0007~\u007f";
        objectArray[27] = ":yP,I\u00001vAc!\u0000?yR";
        objectArray[28] = "j7i\u00047Wv-kX-Cf. I)K`+z\u0004$RlkIF*@d)}";
        objectArray[29] = "\fR\u001fD\u0006+\u0010H\u001d\u0018\u001c?\u0000KV\t\u00187\u0006N\fD\u0015.\n\u000e\u0019\t\u0017;\u0010S\u0017\u0018\u0007p\u0000L\u0011\u000f\u001a*Mi5\u0003\f7\rm\u0011\u0004\u0011=\u0011A\u001e\u001e";
        objectArray[30] = "1qu0^E1qblRJ+:brR_,K3&\u0007\u001a{wm\u007f@_\u0000&9*\u0004";
        objectArray[31] = "=]\u001amY@!G\u00181CT1DS G\\7A\tmJE;\u0001\b7BY!\u00014-]P<[\u00121R`&F\u00110";
        objectArray[32] = "gYf\u001dt\u0002gYqAx\r}\u0012q_x\u0018zc#\u0001/S";
        objectArray[33] = "i\u00130d\u000bMu\t28\u0011Ye\ny)\u0015Qc\u000f#d\u0018HoO6)\u001a]u\u001288\n\u0016q\u000e%&\u001d\u0016O,>2\u0010VE\r>/\u0017LJ\u0004!/\u0015";
        objectArray[34] = "\u000ftmS\u0007\u0011\u000ftz\u000f\u000b\u001e\u0015?z\u0011\u000b\u000b\u0012N.OZJ";
        objectArray[35] = ",Aa(\u007fo,Avts`6\nvjsu1{$>\"4";
        objectArray[36] = "\u0014'dG]D\u0014's\u001bQK\u000els\u0005Q^\t\u001d!^\t\u001f";
        objectArray[37] = "Zt\u0017Q0\u0016Zt\u0000\r<\u0019@?\u0000\u0013<\fGNULe";
        objectArray[38] = "U\u0012``\u001f\u0005I\bb<\u0005\u0011Y\u000b)-\u0001\u0019_\u000es`\u0004\u001dJ\f)\u0271";
        objectArray[39] = "l\u000f]zw\u0012l\u000fJ&{\u001dvDJ8{\bq5\u0018m)L";
        objectArray[40] = "7\bTr<77\bC.08-CC00-*2\u0011oag";
        objectArray[41] = "~7\u007fI`\u0016~7h\u0015l\u0019d|h\u000bl\fc\r=T9";
        objectArray[42] = "\u0004-S8\u001bz\u0004-Dd\u0017u\u001efDz\u0017`\u0019\u0017\u0015#O%";
        objectArray[43] = "hc\t\u001ejNhc\u001eBfAr(\u001e\\fTuYO\u00032\u0017";
        objectArray[44] = "xjp0_JdprlE^ts9}AVrvc0LO~6v}NZdkxl^\u0011tt~{CK9QZwUVyUbrYVGtvgHMPyz{`Ps}";
        objectArray[45] = "gV\u0000\u0018Q8gV\u0017D]7}\u001d\u0017Z]\"zlF\u0005\u000fi";
        objectArray[46] = "]- dfsC%:+.sY/\"l'h\u0019\u001c$`,oT-\"`";
        objectArray[47] = "\u0013A<~3d\u000f[>\")p\u001fXu3-x\u0019]/~\u0137";
        objectArray[48] = "^},d$DBg.8>PRde)9CT!>>?]B!\u001b+?C";
        objectArray[49] = "\b\u001bY}\u0010\u0001\u0003\u0014H2m\u0019\u0010\u0013A{";
        objectArray[50] = "kr\u0001ti\u0011BK\u001dnkMX_\rm \\_L\u000b(}ZDJ\u0007hi\u0011c[\u001argQW\u0005";
        objectArray[51] = "rlFWeBnvD\u000b\u007fV~u\u000f\u001a{^xpUWvGt0G\u001cvChlDWzXykM\u001c9zrzT\u0015rt|jD\u001exEd";
        objectArray[52] = "@L`N1}\\Vb\u0012+iLU)\u0003/aJPsN\"xF\u0010a\u0005\"|ZLbN.gKKk\u0005mE@Zr\f&";
        objectArray[53] = "\u00195Bld\u00070\f^vf[*\u0018Nu-J-\u000bH0pL6\rDpd\u0007\u0011\u001cYjjG%B";
        objectArray[54] = "E\u00127a\u0016AY\b5=\fUI\u000b~,\b]O\u000e$a\u0005DCN%;\rXYN?-\u000eQI\u0014#a7WX\u000f<#\u0006UX";
        objectArray[55] = "J\u0003\u0010\u001f$*\u0000DI\u0001C\u03e6:\u0002D\u001f#8CV\u0013\u0019y[\u0000J\u0013\u001az4\u000bHDFC";
        objectArray[56] = "n\u0017u?\u0005B0\t'\u0002\u001cV(\u001b}n.\u0002dD+2yG>\u0007`~\u001cB0\u0019\u001a";
        objectArray[57] = "c/S~~9crT}N#x\"H\u001e*?{00/!a7$V%/5wKZ*whh-P$#(\u0007v^?1bd;R7/X";
        objectArray[58] = "^2VV\u001f+[.M\f\u007f:\r#k\u0013\u0015\b\f3L\u000f\u0019<\u001aO\tV\u0005=Xt@^\u000f.\u0000O\r\u0000\u0005,[,@\f\r2a";
        objectArray[59] = "9\u000f\u001e\u0005BwmX\u0018_!kn\u001c\u001b\u0002MY<QG_!4qX\u001b\\N?s\u000fGe";
        objectArray[60] = ".\u0016\u001c)\t>8\rH08\u001a\u001b9?\u001cu\u0019\u0000g\u0000(V/m\u0006\u00163\u00026";
        objectArray[61] = "\u0007%8\u000f\u0013U\u00164\"C|U\u0007?>R;En1,\u0006LD\b;\"R\f+\u0007%8\u000f\u0013U\u00164\"C|";
        objectArray[62] = "\u001a@\u00027.\t\u001f\\\u0019mN\u001eHA:f*\fH=Tir\u001b^[T\u007f-\u0000%";
        objectArray[63] = "\u001crYr&\u0001\u001c/^q\u0016\u001b\u0015jz.j\n\u0011la-q\u001cx|Up&\u000f\u001ev[$f`Ex@6,\u0003\btH(\u0016";
        objectArray[64] = "\u0007ar\u007fK[Y\u007f BROAmz.`\u0018\u0001='r7\u0018O5}{X\u0013Mb!B";
        objectArray[65] = "\u000bOf1e_UQ4\f|KMCn`N\u001d\u000f\u001f43\u0019\u0017^\u001b7~zT\u0001\u001ae\f$HK\\3oiDCB\t";
        objectArray[66] = "U\u000e\u0005\bQ,\u0014\u0011UC!:\n\u0012]\u0015vmTA\u0000y\u001a1\u000f\u000fKGP-\u0012\u0004";
        objectArray[67] = "\t\u0003\re=kTC\u0006=Q\u01bf7\u0002\t?16\u000f^\u0013>i";
        objectArray[68] = "lKgI09-T7\u0002@/3W?T\u0017xl\nd89(iY$B/0mG";
        objectArray[69] = "\u0001<4F,e\\|?\u001e@\u04ad?2)\u000f8k\u000em7\u0003p";
        objectArray[70] = "p\rvD+\u0004-M}\u001cG\u001bN\fr\u001e'YvPh\u001f\u007f";
        objectArray[71] = "(#]Tb$.!BX\u001e{#&[\u000erIrc\nU$\u001e$5\u0002Yqx.;V\u0019\u001e";
        objectArray[72] = "O#\u0016xL9D \u001ba|/B5\u001co\u0015#{;\u001c\u007f\u0011E\u001f @bE*\u0014\"\u0017>|";
        objectArray[73] = "1iG\u0013\u0016`4gYi\u0004d gW>S>p:;\u0002\u00124}~B\u0011Tx0";
        objectArray[74] = "E\u007f\u001d.9[\u0011(\u001btZG\u0012l\u0018)6u@!CvZX\u0010jI>:^\u0011a\u0006N!I\u0004|\u001f~9HOwx$5\u001bO\u007f\u001e.;O\u000f\u0010E  ]Es\b,(C\u007f";
        objectArray[75] = "1Y#|\u001ejl\u0019($r\u01fc\u000f\n|$Ow1\u00177x\u001f";
        objectArray[76] = "8E\u001a[{J;ED@CW.KEL/e~\r\u001a\u001b|2?\t[Q;V H@QC\u000f-MZ\u0011 B!ED+";
        objectArray[77] = "8\u000b\u000b\u001f\u0006^%@WO{\u001c5P\bY#\t/@\u0006N{\n;\u0002[M\u001d\u00005V\u001b\"A\u0012l[RMJ\u0010;\u0007k";
        objectArray[78] = "\u000eh:N_$S(1\u00163-09:\u0016I$\\%8\u0006\fD^85\fS(B:%I3";
        objectArray[79] = "],\u0001%\u001fTQb\r3bXY\u007f\n85\u000b\b+VT\u0007\bWc\u00136\u000bF[u";
        objectArray[80] = "\u0012 h9Y\u0019\to0h8\u001e\u000f?=hoIWjb?8\f\u001ccdeQ\u0017S;5";
        objectArray[81] = "_{}XF\u0012Iue\u0006}HDw~\u000b\u0010dDrd\u0012\u0010iKrB\u0005\u001bUi`c\u0012\u001cDNHe\u0005\u0018)\u001fgc\u0017GJRkk\t}";
        objectArray[82] = "BOU\t\u007f!\u001cQ\u00074f5\u0004C]XTf@\u0018\u0002497\u001dCYMm`\u001b\u0019:";
        objectArray[83] = "?v\fO\u0018\u00154u\u0001V(\u0017<c\u001fXo\u0007U=\u0010\rHP:6\u0012Z\u0014i?v\fO\u0018\u00154u\u0001V(";
        objectArray[84] = "q\u0014f#L1>\u0006|,03n\u0016b!gd7J6u0#`\u001bh1\\lr\u0001g";
        objectArray[85] = "vk\u00181o\npi\u0007=\u0013[tu\u0005a\u0013\r~h\u00016p@r`\u001f\f";
        objectArray[86] = "_S)W=\u0000\u0002\u0013\"\u000fQ\u03d4aRy\u0000i\f\u0001\u000f9\u000b1";
        objectArray[87] = "\u0011QF\u001e2s\u001d\u001fJ\bO\u007f\u0015\u0002M\u0003\u0018,DW\u0019o*/\u001b\u001eT\r&a\u0017\b";
        objectArray[88] = "\u0015\u0005\u0003(*q\u0007\u0005QxE \u001dN\u0017(?\"z\u000e\u001ay%w\u0015\u0005\u0018.yN";
        objectArray[89] = " \u0002el{[}Bn4\u0017\u01db\u001e\u0003a6w\u0006&_{7/";
        objectArray[90] = "k?-\u000fNN#?=\u0014#L\u007f!\u0015\u0014JR\u007f'\u0015\u0011_Hr]|\u001f\u001b\u001d`>?@\u001aO\u0012";
        objectArray[91] = "{Rm2Mx&\u0012fj!\u01d6ESihA%}\u000fsi\u0019";
        objectArray[92] = "n\u0016u3^\tn@-,a[hJ\u007f4?\\hP{HPZ4\u0013d+\u0013\u00055A\u0016";
        objectArray[93] = "!*Qa%x}0P9\u0018;r=s`t,r'3;jx\u007fx\\0h/#A\rjz \"yQp{x\u001f";
        objectArray[94] = "X-=3;p\u0005m6kW\u0103f,9i7-^p#ho";
        objectArray[95] = ".(\u0017\n\u00169<(EZyf(b<\u0004\u0003g3~\u001a\u001f\u0010b\u0000\u007f\u0004\u001e\u0005\u0006{kD\u0003@ipi\u0013_y";
        objectArray[96] = "g\u00162B\u0018ygK5A(vb\u0014=8Tufr.\u0010Eb2C \u0007Bi\u0003H#AH!lC!\u0016\u0014\u00189\u0000i\u0019\u0011w2\u0002>E(rlKa\u0016Nxb\u001f!y";
        objectArray[97] = "pw8R\u00138ao9P+p\u0000o>V\u0012f?~|SV\\q!z\u0014\u0011c`c\u007fP+";
        objectArray[98] = "\u0000~\u0003C~\u001b\u0005v\u001d]\u001b\u0001BC\u001f^w\r_ce\u0005t\u0005Y|\u001cQ#\u0003\u0003\u001f_M#\u0000\u0000pTOt\\9";
        objectArray[99] = "Uh\u00027A\u001d\u001ft\u001f<3F\u0003q\u0006 _tT=Wx3\u001f\u0002tW?U\u001b\u0011w\u001bG\u000eM\u0014r\\$CA\u001clf";
        objectArray[100] = "\u001f\r!K:d\u0005N)\u0013\u0002:\u001d\u001du\u0016UmFA.F\u00027\u0001@ B2-BHx";
        objectArray[101] = "yW\u0010\u0006\u001c-'IB;\u00059?[\u0018W7ir\nO;\u0005j,J\u0002Y\t$ \\\u007f\u0001\u000f1#X\u0006UX7y;";
        objectArray[102] = "$#WTu\fyc\\\f\u0019\u0202\u001a\"S\u000eyQ\"~I\u000f!";
        objectArray[103] = "\fu1TK5\u000blzVq8\fk,[\u001c\u0016\u0007i\u0001\\\u00162\tN7Q\r42o&T\u00102\u0016t,^10\fy/U\u000bY\fl-\u0005\rc\nn2\tq";
        objectArray[104] = "h?vu::) &>J,7#.h\u001d{itv\u0004p.9s6}.0k";
        objectArray[105] = " \u001f'd\u001c\u0016?\u0007z7g\u0007&\b#20Y~[}^\u001f\u00067\u0014$'\u0017T:]";
        objectArray[106] = "JtN7\"1\u00174EoN\u01b3tqS7.h\u001bzQ`rQI%[pt2\u0004)SnN";
        objectArray[107] = "5xP\u001d\u001e\n5%W\u001e.\u00050z_gR\u00064\\TZD\u0002+\u001cKI^\u001a2eC\u001bSSQv\\\u001f\u001e\u00047|RK^k";
        objectArray[108] = "}>t\u0014\b\u001cl/nXg\u0003r<QM\u0003\u001fy@eK^R{&oE\n\u0012\u0014";
        objectArray[109] = "\u001cp)SG\u0003Tp9H*\u0405ek+LU\u0003\b#+\\N";
        objectArray[110] = "\u000bS9\u001ayFV\u0015p\u000ed:H\u0006f\u0012~F_\u0011R\u001eyFS\rf\b\u0005\u0003\n\u0011gJ>J\u0002\u001bt\u0012\u0005\u0007\\\u0011vIfJP\u0019hs";
        objectArray[111] = "\u001aJO\u000e|%\u001cHP\u0002\u0000z\u0011OITlH@\n\u0018\b?\u001f\u001aJO\u000e|%\u001cHP\u0002\u0000";
        objectArray[112] = "xQo\u0016}\u0019&O=+d\r>]gGV^{\u0004=+;\u0012z]9D0\u0010-\u0001\u0000";
        objectArray[113] = "\u000e\u0007;n`\u000eSG06\f\u05550\t&'t\u0000\u0001V8+<";
        objectArray[114] = "Fe\u0000boL\u000ee\u0010y\u0002NR{8ykPR}1t}!\u000ehX#pBM7Yq\u0002";
        objectArray[115] = "n?0/>c0!b\u0012'w(38~\u0015'kif\u0012xhl3f}sj;o_";
        objectArray[116] = "sg\u0012:4_.'\u0019bX\u00c3Mi\u000fs Q|6\u0011\u007fh";
        objectArray[117] = "5nQ\u0000\u001bR(%\rPf\u00164%\\AfQ7$N\u0007\u0005\u001c;,P=";
        objectArray[118] = "3<(\u001evY$\"8EJ\u02a1_ i^!\u0013530\u00141";
        objectArray[119] = "g_mpQKc\u0014>x\u000fzre$\"\u0015CdZ5`\u0010\u0007^\u0014jfW@a\u0005(c\u0013z";
        objectArray[120] = "B\u0011TH\f*BG\fW3hINJ^tx \u001bX\u000b\rdCX\u0007\n_\u0016B\u0011TH\f*BG\fW3";
        objectArray[121] = "\u001f\u0001\u001e\b\u0018\t\fXT\u0018c\u02cdq\u000b\u0016[\u0003Z\u001e\u0000\u0014\f_c";
        objectArray[122] = "Pnj\u001a8B\u000ep8'!V\u0016bbK\u0013\u0000T>8\u001aD\n\u0005:;U'IZ;i'";
        objectArray[123] = "Y<Et2+YaBw\u0002%P$}\"f'V$K#B-A2O5Y.Z$&%ms\r7@/c'MX";
        objectArray[124] = "\u007fSp[!\u0000!M\"f3\u0018([s1fHy\u0003\u001f\u001d/F5\u0007g\u001e/\u0018.";
        objectArray[125] = ",Ul\u001d]Wq\u0015gE1\u050d\u0012ThGQ\n*\brF\t";
        objectArray[126] = "Yc3RE4Uv0\u0019\u007f\u00c26 5S\u00110\ri=Y\u0002h6";
        objectArray[127] = "_\u0014:DZHD\b\u007f\u00118\u0016S\u0006CM@\u0004Bzm\u001aS\u0010QE\u007f\u001a\u0001@>";
        objectArray[128] = "U^\rGZ\f\b\u001e\u0006\u001f6\u04f3k_\t\u001dVQS\u0003\u0013\u001c\u000e";
        objectArray[129] = "R\u000fE<y?L\bE(A'[m\u001e6}3@\u0015_)-x";
        Object[] objectArray2 = objectArray;
        objectArray[130] = "\n\u0010G8[#P\u0001G;:9\u0004\u0007q U\"\u00150O Q!%\u0016O(KB\u0003\u0014\u0012qU$\t\u001aF1:\u007f\u0007\u0001T{Y2\u000b\tJA";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TridentTweaks.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                TridentTweaks.j[n] = clazz = Class.forName(k[n]);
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
        Field field = TridentTweaks.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TridentTweaks.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = TridentTweaks.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = TridentTweaks.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TridentTweaks.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TridentTweaks.o(clazz3, string2, clazz2)) != null) {
                    TridentTweaks.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TridentTweaks.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TridentTweaks.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TridentTweaks.D(877704314581762L, 0L);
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
        Method method = TridentTweaks.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TridentTweaks.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = TridentTweaks.C(l, l2);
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
                clazz3 = TridentTweaks.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TridentTweaks.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TridentTweaks.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        TridentTweaks.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TridentTweaks.D(877704314581762L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TridentTweaks.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TridentTweaks.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TridentTweaks.D(877704314581762L, 0L);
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
            if (c == '\u00eb' || c == '\u00a3' || c == 'P' || c == 'k') {
                field = TridentTweaks.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TridentTweaks.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TridentTweaks.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TridentTweaks" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TridentTweaks.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TridentTweaks.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(TridentTweaks.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

