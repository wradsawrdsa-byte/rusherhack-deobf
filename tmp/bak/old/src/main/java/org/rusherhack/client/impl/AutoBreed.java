/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2LongMap
 *  it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2LongMap;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1296;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1429;
import net.minecraft.class_1451;
import net.minecraft.class_151;
import net.minecraft.class_2663;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.packet.IMixinClientboundEntityEventPacket;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoBreed
extends ToggleableModule {
    private final BooleanSetting field158;
    private final BooleanSetting p;
    private final Timer field410;
    private final BooleanSetting field297;
    private final NumberSetting<Integer> q;
    private int field374;
    private class_1429 field456;
    private final BooleanSetting C;
    private final Int2LongMap string30;
    private final Int2LongMap field26;
    private final NumberSetting<Float> field539;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long[] j;
    private static final Long[] k;
    private static final Map l;
    private static final Object[] m;
    private static final String[] n;

    private boolean invoke84(class_1429 object) {
        boolean bl;
        block10: {
            block11: {
                long l;
                block12: {
                    block13: {
                        long l2 = a ^ 0x44081B7D4873L;
                        int n = AutoEat.invoke21();
                        AutoBreed module_880EB6 = object2;
                        Object object2 = object;
                        object = module_880EB6;
                        try {
                            try {
                                try {
                                    try {
                                        bl = ((AutoBreed)object).string30.containsKey(((class_1297)object2).method_5628());
                                        if (n != 0) break block10;
                                        if (bl) {
                                        }
                                        break block11;
                                    }
                                    catch (class_151 class_1512) {
                                        throw AutoBreed.a(class_1512);
                                    }
                                    long l3 = System.currentTimeMillis() - ((AutoBreed)object).string30.get(((class_1297)object2).method_5628()) - AutoBreed.e("i", (int)22214, (long)(0x2633D192F5122277L ^ l2));
                                    l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                                    if (n != 0) break block12;
                                }
                                catch (class_151 class_1513) {
                                    throw AutoBreed.a(class_1513);
                                }
                                if (l < 0) {
                                }
                                break block13;
                            }
                            catch (class_151 class_1514) {
                                throw AutoBreed.a(class_1514);
                            }
                            return 5 >> 2;
                        }
                        catch (class_151 class_1515) {
                            throw AutoBreed.a(class_1515);
                        }
                    }
                    l = 0;
                }
                return (boolean)l;
            }
            bl = ((class_1429)object2).method_6479();
        }
        return bl;
    }

    public AutoBreed() {
        super("AutoBreed", "Automatically breed nearby animals", ModuleCategory.PLAYER);
        long l = a ^ 0x6CFB6516BB03L;
        long unused0 = 0x5682BDBDC42D02B2L ^ l;
        long unused1 = 0x558C24C0B033B523L ^ l;
        AutoBreed module_880EB6 = this;
        long unused2 = 0x753B1B05F7C16E39L ^ l;
        long unused3 = 0x1CF30D7E3711066L ^ l;
        this.field297 = new BooleanSetting("AutoSwitch", "Automatically switches to breeding items", (3 & 5) != 0);
        AutoBreed module_880EB62 = this;
        long unused4 = 0x4EB11E9A6B67B518L ^ l;
        long unused5 = 0x14E3E1B290E82B41L ^ l;
        module_880EB6.p = new BooleanSetting("Silent", "Switch server side only", (3 ^ 3) != 0);
        AutoBreed module_880EB63 = this;
        long unused6 = 0x32660E65B9D42376L ^ l;
        long unused7 = 0x41B1937E9BE44D8AL ^ l;
        this.C = new BooleanSetting("Return", "Returns to the previous item you were holding", (4 ^ 5) != 0).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x99A0F7E1AFL;
                    int n = AutoEat.string85();
                    try {
                        try {
                            bl = (Boolean)this.p.getValue();
                            if (n == 0) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw AutoBreed.a(class_1512);
                        }
                        return (3 & 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw AutoBreed.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        AutoBreed module_880EB64 = this;
        long unused8 = 0x6B578C4B6667D97BL ^ l;
        module_880EB64.q = new NumberSetting<Integer>("Delay", 3 & 4, 2 & 5, (int)20);
        AutoBreed module_880EB65 = this;
        long unused9 = 0x3C66BB9310BEFBBFL ^ l;
        this.field539 = new NumberSetting<Float>("Range", Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        AutoBreed module_880EB66 = this;
        long unused10 = 0x2656F84BAF709434L ^ l;
        module_880EB65.field158 = new BooleanSetting("Rotate", (3 & 5) != 0);
        AutoBreed module_880EB67 = this;
        this.field410 = new Timer();
        AutoBreed module_880EB68 = this;
        this.string30 = new Int2LongOpenHashMap();
        AutoBreed module_880EB69 = this;
        this.field26 = new Int2LongOpenHashMap();
        Setting[] settingArray = new Setting[2];
        settingArray[5 >> 3] = this.p;
        settingArray[5 >> 2] = this.C;
        AutoBreed.m("\u00ff", (Object)this.field297, (Object)settingArray, (long)-4462075475205572453L, (long)l);
        Setting[] settingArray2 = new Setting[4];
        settingArray2[2 & 5] = this.field297;
        settingArray2[3 & 5] = this.q;
        settingArray2[2] = this.field539;
        settingArray2[3] = this.field158;
        AutoBreed.m("\u00ff", (Object)this, (Object)settingArray2, (long)-4465995185308694074L, (long)l);
    }

    @Subscribe
    private void field427(EventLoadWorld object) {
        long l = a ^ 0x519C927144DBL;
        AutoBreed module_880EB6 = object2;
        Object object2 = object;
        Object object3 = object = module_880EB6;
        ((AutoBreed)object3).string30.clear();
        ((AutoBreed)object3).field26.clear();
        ((AutoBreed)object3).field456 = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field52(EventUpdate object) {
        Object object2;
        long l;
        block74: {
            block73: {
                class_1268 class_12682;
                class_1268 class_12683;
                int n;
                block71: {
                    class_1268 class_12684;
                    block72: {
                        CallSite callSite;
                        block70: {
                            block69: {
                                class_1268 class_12685;
                                block68: {
                                    block67: {
                                        Object object3;
                                        block66: {
                                            block64: {
                                                block65: {
                                                    block62: {
                                                        block63: {
                                                            block61: {
                                                                Object object4;
                                                                block57: {
                                                                    block58: {
                                                                        int n2;
                                                                        block60: {
                                                                            block59: {
                                                                                l = a ^ 0x72E92DC60D7DL;
                                                                                n = AutoEat.invoke21();
                                                                                AutoBreed module_880EB6 = object5;
                                                                                Object object5 = object;
                                                                                object = module_880EB6;
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                Object object4 = object;
                                                                                                object4 = object4;
                                                                                                ((AutoBreed)object6).invoke46();
                                                                                                if (n != 0) break block57;
                                                                                                if (AutoBreed.m("l", (Object)object4, (long)8389602229395320639L, (long)l) != null) break block58;
                                                                                            }
                                                                                            catch (class_151 class_1512) {
                                                                                                throw AutoBreed.a(class_1512);
                                                                                            }
                                                                                            n2 = ((Boolean)((AutoBreed)object).C.getValue()).booleanValue();
                                                                                            if (n != 0) break block59;
                                                                                        }
                                                                                        catch (class_151 class_1513) {
                                                                                            throw AutoBreed.a(class_1513);
                                                                                        }
                                                                                        if (n2 == 0) return;
                                                                                    }
                                                                                    catch (class_151 class_1514) {
                                                                                        throw AutoBreed.a(class_1514);
                                                                                    }
                                                                                    n2 = ((AutoBreed)object).field374;
                                                                                }
                                                                                catch (class_151 class_1515) {
                                                                                    throw AutoBreed.a(class_1515);
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (n != 0) break block60;
                                                                                    if (n2 == -1) return;
                                                                                }
                                                                                catch (class_151 class_1516) {
                                                                                    throw AutoBreed.a(class_1516);
                                                                                }
                                                                                n2 = -1;
                                                                            }
                                                                            catch (class_151 class_1517) {
                                                                                throw AutoBreed.a(class_1517);
                                                                            }
                                                                        }
                                                                        InventoryUtils.setHotbarSlot(((AutoBreed)object).field374);
                                                                        ((AutoBreed)object).field374 = n2;
                                                                        return;
                                                                    }
                                                                    object4 = object;
                                                                }
                                                                object3 = callSite = AutoBreed.m("\u00ff", (Object)object4, (Object)AutoBreed.m("l", (Object)object4, (long)8389602229395320639L, (long)l), (long)8392234543949327107L, (long)l);
                                                                try {
                                                                    try {
                                                                        if (n != 0) break block61;
                                                                        if (object3 < 36) return;
                                                                    }
                                                                    catch (class_151 class_1518) {
                                                                        throw AutoBreed.a(class_1518);
                                                                    }
                                                                    object3 = (Boolean)((AutoBreed)object).field297.getValue();
                                                                }
                                                                catch (class_151 class_1519) {
                                                                    throw AutoBreed.a(class_1519);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (n != 0) break block62;
                                                                                    if (object3 != false) break block63;
                                                                                }
                                                                                catch (class_151 class_15110) {
                                                                                    throw AutoBreed.a(class_15110);
                                                                                }
                                                                                object3 = callSite;
                                                                                if (n != 0) break block62;
                                                                            }
                                                                            catch (class_151 class_15111) {
                                                                                throw AutoBreed.a(class_15111);
                                                                            }
                                                                            if (object3 == InventoryUtils.getSelectedHotbarSlot() + 36) break block63;
                                                                        }
                                                                        catch (class_151 class_15112) {
                                                                            throw AutoBreed.a(class_15112);
                                                                        }
                                                                        object3 = callSite;
                                                                        if (n != 0) break block62;
                                                                    }
                                                                    catch (class_151 class_15113) {
                                                                        throw AutoBreed.a(class_15113);
                                                                    }
                                                                    if (object3 != 45) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (class_151 class_15114) {
                                                                    throw AutoBreed.a(class_15114);
                                                                }
                                                            }
                                                            catch (class_151 class_15115) {
                                                                throw AutoBreed.a(class_15115);
                                                            }
                                                        }
                                                        object3 = (Boolean)((AutoBreed)object).field158.getValue();
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                if (n != 0) break block64;
                                                                if (object3 == false) break block65;
                                                            }
                                                            catch (class_151 class_15116) {
                                                                throw AutoBreed.a(class_15116);
                                                            }
                                                            AutoBreed.m("\u00ff", (Object)RusherHackAPI.getRotationManager(), (Object)AutoBreed.m("l", (Object)object, (long)8389602229395320639L, (long)l), (long)8392960162972983995L, (long)l);
                                                            object3 = AutoBreed.m("\u00ff", (Object)RusherHackAPI.getRotationManager(), (Object)AutoBreed.m("l", (Object)object, (long)8389602229395320639L, (long)l), (long)8391902894130815973L, (long)l);
                                                            if (n != 0) break block64;
                                                        }
                                                        catch (class_151 class_15117) {
                                                            throw AutoBreed.a(class_15117);
                                                        }
                                                        if (object3 == false) {
                                                            return;
                                                        }
                                                    }
                                                    catch (class_151 class_15118) {
                                                        throw AutoBreed.a(class_15118);
                                                    }
                                                }
                                                Object object3 = object;
                                                object3 = ((AutoBreed)object3).field410.ticksPassed((Integer)((AutoBreed)object3).q.getValue());
                                            }
                                            try {
                                                if (n != 0) break block66;
                                                if (object3 == false) {
                                                    return;
                                                }
                                            }
                                            catch (class_151 class_15119) {
                                                throw AutoBreed.a(class_15119);
                                            }
                                            ((AutoBreed)object).field410.reset();
                                            object3 = callSite;
                                        }
                                        try {
                                            if (object3 >= 45) break block67;
                                            class_12685 = class_1268.field_5808;
                                            break block68;
                                        }
                                        catch (class_151 class_15120) {
                                            throw AutoBreed.a(class_15120);
                                        }
                                    }
                                    class_12685 = class_1268.field_5810;
                                }
                                class_12684 = class_12685;
                                try {
                                    Object object8;
                                    try {
                                        object8 = object;
                                        if (n != 0) break block69;
                                        if (((AutoBreed)object8).field374 != -1) break block70;
                                    }
                                    catch (class_151 class_15121) {
                                        throw AutoBreed.a(class_15121);
                                    }
                                    object8 = object;
                                }
                                catch (class_151 class_15122) {
                                    throw AutoBreed.a(class_15122);
                                }
                            }
                            ((AutoBreed)object8).field374 = InventoryUtils.getSelectedHotbarSlot();
                        }
                        try {
                            try {
                                class_1268 class_12682 = class_12684;
                                class_12682 = class_1268.field_5808;
                                if (n != 0) break block71;
                                if (class_12683 != class_12682) break block72;
                            }
                            catch (class_151 class_15123) {
                                throw AutoBreed.a(class_15123);
                            }
                            InventoryUtils.setHotbarSlot((int)(callSite % 9));
                        }
                        catch (class_151 class_15124) {
                            throw AutoBreed.a(class_15124);
                        }
                    }
                    try {
                        AutoBreed.m("\u00d2", (Object)AutoBreed.m("l", (Object)object, (long)8389602229395320639L, (long)l), (Object)((Object)class_12684), (long)8391542506844314079L, (long)l);
                        if (n != 0) return;
                        class_1268 class_12682 = class_12684;
                        class_12682 = class_1268.field_5808;
                    }
                    catch (class_151 class_15125) {
                        throw AutoBreed.a(class_15125);
                    }
                }
                try {
                    try {
                        try {
                            if (class_12683 != class_12682) break block73;
                            object2 = object;
                            if (n != 0) break block74;
                        }
                        catch (class_151 class_15126) {
                            throw AutoBreed.a(class_15126);
                        }
                        if (!((Boolean)((AutoBreed)object2).p.getValue()).booleanValue()) break block73;
                    }
                    catch (class_151 class_15127) {
                        throw AutoBreed.a(class_15127);
                    }
                    InventoryUtils.setHotbarSlot(((AutoBreed)object).field374);
                }
                catch (class_151 class_15128) {
                    throw AutoBreed.a(class_15128);
                }
            }
            object2 = object;
        }
        ((AutoBreed)object2).field26.put((int)AutoBreed.m("\u00ff", (Object)AutoBreed.m("l", (Object)object2, (long)8389602229395320639L, (long)l), (long)8394385415467927430L, (long)l), System.currentTimeMillis());
        AutoBreed.m("P", (Object)object, null, (long)8389602229395320639L, (long)l);
    }

    @Subscribe
    private void field633(EventPacket$Receive object) {
        block10: {
            int n;
            AutoBreed module_880EB6;
            block11: {
                Object object2;
                int n2;
                long l;
                block9: {
                    l = a ^ 0x49E208D1E6B8L;
                    n2 = AutoEat.string85();
                    module_880EB6 = this;
                    object2 = this = ((EventPacket)object).getPacket();
                    try {
                        try {
                            if (n2 == 0) break block9;
                            if (!(object2 instanceof class_2663)) break block10;
                        }
                        catch (class_151 class_1512) {
                            throw AutoBreed.a(class_1512);
                        }
                        object2 = this;
                    }
                    catch (class_151 class_1513) {
                        throw AutoBreed.a(class_1513);
                    }
                }
                object = (class_2663)object2;
                try {
                    try {
                        n = ((class_2663)object).method_11470();
                        if (n2 == 0) break block11;
                        if (n == 18) {
                        }
                        break block10;
                    }
                    catch (class_151 class_1514) {
                        throw AutoBreed.a(class_1514);
                    }
                    n = ((IMixinClientboundEntityEventPacket)object).getEntityId();
                }
                catch (class_151 class_1515) {
                    throw AutoBreed.a(class_1515);
                }
            }
            int n3 = n;
            module_880EB6.string30.put(n3, System.currentTimeMillis());
            module_880EB6.field26.remove(n3);
        }
    }

    private static /* synthetic */ List lambda$updateTarget$2(class_1299 class_12992) {
        return new ArrayList();
    }

// [decompilation] body replaced: obfuscated control flow
    private void invoke46() {

    }
    @Subscribe
    private void field221(EventEntity$Remove object) {
        long l = a ^ 0x4426D3526316L;
        AutoBreed module_880EB6 = object2;
        Object object2 = object;
        object = module_880EB6;
        int n = ((EventEntity)object2).getEntity().method_5628();
        ((AutoBreed)object).string30.remove(n);
        ((AutoBreed)object).field26.remove(n);
    }

    private boolean field308(class_1429 object) {
        int n;
        block49: {
            Object object2;
            block50: {
                int n2;
                long l;
                block47: {
                    Object object3;
                    block48: {
                        block45: {
                            block46: {
                                block43: {
                                    block44: {
                                        block41: {
                                            block42: {
                                                boolean bl;
                                                block39: {
                                                    l = a ^ 0x10F07DFEA651L;
                                                    n2 = AutoEat.string85();
                                                    AutoBreed module_880EB6 = object3;
                                                    object3 = object;
                                                    object = module_880EB6;
                                                    try {
                                                        block40: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        bl = ((class_1429)object3).method_6482();
                                                                        if (n2 == 0) break block39;
                                                                        if (bl) {
                                                                        }
                                                                        break block40;
                                                                    }
                                                                    catch (class_151 class_1512) {
                                                                        throw AutoBreed.a(class_1512);
                                                                    }
                                                                    n = ((class_1296)object3).method_6109();
                                                                    if (n2 == 0) break block41;
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw AutoBreed.a(class_1513);
                                                                }
                                                                if (n == 0) break block42;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw AutoBreed.a(class_1514);
                                                            }
                                                        }
                                                        bl = false;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw AutoBreed.a(class_1515);
                                                    }
                                                }
                                                return bl;
                                            }
                                            n = object3 instanceof class_1451;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (n2 == 0) break block43;
                                                        if (n != 0) {
                                                        }
                                                        break block44;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw AutoBreed.a(class_1516);
                                                    }
                                                    n = ((class_1451)object3).method_6181();
                                                    if (n2 == 0) break block43;
                                                }
                                                catch (class_151 class_1517) {
                                                    throw AutoBreed.a(class_1517);
                                                }
                                                if (n == 0) {
                                                }
                                                break block44;
                                            }
                                            catch (class_151 class_1518) {
                                                throw AutoBreed.a(class_1518);
                                            }
                                            return (3 ^ 3) != 0;
                                        }
                                        catch (class_151 class_1519) {
                                            throw AutoBreed.a(class_1519);
                                        }
                                    }
                                    n = ((AutoBreed)object).invoke84((class_1429)object3);
                                }
                                try {
                                    try {
                                        if (n2 == 0) break block45;
                                        if (n != 0) {
                                        }
                                        break block46;
                                    }
                                    catch (class_151 class_15110) {
                                        throw AutoBreed.a(class_15110);
                                    }
                                    return (2 & 5) != 0;
                                }
                                catch (class_151 class_15111) {
                                    throw AutoBreed.a(class_15111);
                                }
                            }
                            n = ((AutoBreed)object).field26.containsKey(((class_1297)object3).method_5628()) ? 1 : 0;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (n2 == 0) break block47;
                                        if (n != 0) {
                                        }
                                        break block48;
                                    }
                                    catch (class_151 class_15112) {
                                        throw AutoBreed.a(class_15112);
                                    }
                                    long l2 = System.currentTimeMillis() - ((AutoBreed)object).field26.get(((class_1297)object3).method_5628()) - AutoBreed.e("i", (int)3483, (long)(0x7CF0965537E3970BL ^ l));
                                    n = l2 == 0L ? 0 : (l2 < 0L ? -1 : 1);
                                    if (n2 == 0) break block47;
                                }
                                catch (class_151 class_15113) {
                                    throw AutoBreed.a(class_15113);
                                }
                                if (n < 0) {
                                }
                                break block48;
                            }
                            catch (class_151 class_15114) {
                                throw AutoBreed.a(class_15114);
                            }
                            return (2 & 5) != 0;
                        }
                        catch (class_151 class_15115) {
                            throw AutoBreed.a(class_15115);
                        }
                    }
                    n = ((AutoBreed)object).field342((class_1429)object3);
                }
                try {
                    try {
                        object2 = 36;
                        if (n2 == 0) break block49;
                        if (n >= object2) {
                        }
                        break block50;
                    }
                    catch (class_151 class_15116) {
                        throw AutoBreed.a(class_15116);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_15117) {
                    throw AutoBreed.a(class_15117);
                }
            }
            n = 0;
            object2 = true;
        }
        return n != 0;
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x428E5A7CBA66L;
        this.string30.int2LongEntrySet().removeIf(entry -> {
            long l;
            block5: {
                block6: {
                    long l2 = a ^ 0x3B1BAEE4266CL;
                    int n = AutoEat.string85();
                    try {
                        try {
                            long l3 = System.currentTimeMillis() - entry.getLongValue() - AutoBreed.e("i", (int)23593, (long)(0x86ECAB4BF68C685L ^ l2));
                            l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                            if (n == 0) break block5;
                            if (l > 0) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw AutoBreed.a(class_1512);
                        }
                        return (4 ^ 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw AutoBreed.a(class_1513);
                    }
                }
                l = 0;
            }
            return (boolean)l;
        });
        AutoBreed module_880EB6 = this;
        this.field26.clear();
        module_880EB6.field456 = null;
        module_880EB6.field374 = -1;
    }

    private int field342(class_1429 object) {
        Object object2;
        long l = a ^ 0x4D2C6F4DA926L;
        AutoBreed module_880EB6 = object2;
        object2 = object;
        object = module_880EB6;
        Object object3 = object2;
        Objects.requireNonNull(object3);
        boolean bl = 2 ^ 3;
        return InventoryUtils.findItem(((class_1429)object3)::method_6481, bl, (boolean)((Predicate)bl));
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x24D;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoBreed", exception);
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
            AutoBreed.c[n2] = AutoBreed.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoBreed.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoBreed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x194A;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoBreed", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoBreed.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoBreed.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoBreed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x45DD;
        if (k[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])AutoBreed.l.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    AutoBreed.l.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AutoBreed", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            AutoBreed.k[n2] = l4;
        }
        return k[n2];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = AutoBreed.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoBreed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (AutoBreed.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 56;
            case 1 -> 24;
            case 2 -> 6;
            case 3 -> 49;
            case 4 -> 55;
            case 5 -> 26;
            case 6 -> 23;
            case 7 -> 50;
            case 8 -> 28;
            case 9 -> 1;
            case 10 -> 31;
            case 11 -> 12;
            case 12 -> 34;
            case 13 -> 61;
            case 14 -> 14;
            case 15 -> 60;
            case 16 -> 20;
            case 17 -> 5;
            case 18 -> 4;
            case 19 -> 30;
            case 20 -> 0;
            case 21 -> 57;
            case 22 -> 36;
            case 23 -> 47;
            case 24 -> 43;
            case 25 -> 42;
            case 26 -> 38;
            case 27 -> 15;
            case 28 -> 33;
            case 29 -> 53;
            case 30 -> 17;
            case 31 -> 18;
            case 32 -> 58;
            case 33 -> 62;
            case 34 -> 59;
            case 35 -> 16;
            case 36 -> 21;
            case 37 -> 13;
            case 38 -> 44;
            case 39 -> 27;
            case 40 -> 63;
            case 41 -> 22;
            case 42 -> 8;
            case 43 -> 54;
            case 44 -> 29;
            case 45 -> 19;
            case 46 -> 32;
            case 47 -> 41;
            case 48 -> 9;
            case 49 -> 39;
            case 50 -> 7;
            case 51 -> 45;
            case 52 -> 2;
            case 53 -> 37;
            case 54 -> 35;
            case 55 -> 11;
            case 56 -> 10;
            case 57 -> 3;
            case 58 -> 48;
            case 59 -> 51;
            case 60 -> 46;
            case 61 -> 52;
            case 62 -> 25;
            default -> 40;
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
        AutoBreed.n[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = m;
        m[0] = "\u0002=6\u0011Yj\u001e'4MC~\u000e$\u007f\\Dm\ba\"Z_k\u0004!6\u0011xz\u0019;8QL";
        objectArray[1] = "\u001eThT\u000fL\u0015[y\u001bnB\u001eP}A";
        objectArray[2] = "Do\u0015\u0005]\u007fXu\u0017YGkHv\\HCcNs\u0006\u0005Fg[q\\\u0175";
        objectArray[3] = "\u0018\u001b(\u0016\u0005f\u0004\u0001*J\u001fr\u0014\u0002a[\u0018a\u0012G<]\u0003g\u001e\u0007(\u00165|\u0018\u0005*Y\u0019@\u0012\u001d;Q\u0019t";
        objectArray[4] = "5@4\u0016w|5@#J{s/\u000b#T{f(zq\r+";
        objectArray[5] = "8/tmsM3 e\"\u001fN=\"gm3";
        objectArray[6] = Boolean.TYPE;
        AutoBreed.n[6] = "java/lang/Boolean";
        objectArray[7] = "!6\u000b$i8=,\txs,-/Biw$+*\u0018$r >(B\u0212";
        objectArray[8] = Integer.TYPE;
        AutoBreed.n[8] = "java/lang/Integer";
        objectArray[9] = "\u0013d\u00009Q~\u0018k\u0011v9~\u0016d\u0002";
        objectArray[10] = Float.TYPE;
        AutoBreed.n[10] = "java/lang/Float";
        objectArray[11] = "\u0011~\u0005>Xg\rd\u0007bBs\u001dgLsE`\u001b\"\u0011u^f\u0017b\u0005>dg\u0013n\u0007byw\nx\u000b~M";
        objectArray[12] = ",\u001f|M98\u0005&`W;d\u001f2pTpu\u0018!v\u0011-s\u0003'zQ98$6gK7x\u0010h";
        objectArray[13] = Void.TYPE;
        AutoBreed.n[13] = "java/lang/Void";
        objectArray[14] = "\ry]\\\u0016\u0005\u0006vL\u0013q\u0007\u0013}LXJ";
        objectArray[15] = "k1;QAvw+9\r[bg(r\u001c_ja-(QRsmm)\u000bZowm3\u001dYfg7/Qcoe:9\rzmt6(";
        objectArray[16] = "L\u00044\u0015TUG\u000b%Z)MT\f,\u0013";
        objectArray[17] = "D\u0004Uo\u001c^Z\fO T^@\u0006Wg]E\u0000'La^NO\u000bp{B[B\fF|";
        objectArray[18] = "5dk$a\u0004)~ix{\u00109}\"i\u007f\u0018?xx$r\u000138jor\u0005/di$~\u001e>c`o=<5ryfv";
        objectArray[19] = "kVZXx\u0014BoFBzHX{VA1Y_hP\u0004l_Dn\\Dx\u0014c\u007fA^vTW!";
        objectArray[20] = "19#yn\b-#!%t\u001c= j4p\u0014;%0y}\r7e\"2}\t+9!yq\u0012:>(2201/1;y>??!0s\u000f'";
        objectArray[21] = "(\u001f3\u000bC^(\u001f$WOQ2T$IOD5%v\u0011\u001c\u000e";
        objectArray[22] = "\u0014T\u001a7*\u001a\u0010I\u001a&7\u001aSFU10\u0006\tIXl-\u001d\tS\u001a\u000b*\u0007Ol[,#>\u001cP";
        objectArray[23] = "`zJD\u0001>dgJU\u001c>'h\u0005B\u001b\"}g\b\u001f\u00005ck\u0007E\u001cyFl\u000eT\f#Zk\u0010";
        objectArray[24] = "\u0004\u0004|\u0015f\u001e\u001a\ffZ.\u001e\u0000\u0006~\u001d'\u0005@5x\u0011,\u0002\r\u0004~\u0011";
        objectArray[25] = "Mim\u0016h\u0014MizJd\u001bW\"zTd\u000ePS(\f0L";
        objectArray[26] = "E:\">D\u001bN53q9\u000e\\/12";
        objectArray[27] = Long.TYPE;
        AutoBreed.n[27] = "java/lang/Long";
        objectArray[28] = "\u0002#{myA\u001e9y1cU\u000e:2 g]\b?hmjD\u0004\u007f} hQ\u001e\"s1x\u001a\u001d0\u007f(n@C\u0018Q*s]\u0003\u0012p*nZ\u00193s6eP(?h*\u007fM('y-\u007fd\f2w&\u007f";
        objectArray[29] = "\u000b^82R\u0006\u0017D:nH\u0012\u0007Gq\u007fL\u001a\u0001B+2A\u0003\r\u0002:jE\u001d\u0010_qrE\u0007\u0013C-w\u000e6\u0012I1hp\u0012\u0007G:h";
        objectArray[30] = "\u007fH1\u007f\u0005k\u007fH&#\tde\u0003&=\tqbrwdQ4";
        objectArray[31] = "fQNY\u0003jfQY\u0005\u000fe|\u001aY\u001b\u000fp{k\bAX0";
        objectArray[32] = Byte.TYPE;
        AutoBreed.n[32] = "java/lang/Byte";
        objectArray[33] = "u{\fCw*ks\u0016\f\u0014>o";
        objectArray[34] = "\u00173D#s&\t;^l\u001e<\u0011>W!):\u0012<";
        objectArray[35] = "\u0002@](cU\u001cHGg\u0001I\u001bU";
        objectArray[36] = "k|\u0003\u0010=^k|\u0014L1Qq7\u0014R1DvFD\u000f`";
        objectArray[37] = "dQ\u000f\\3MdQ\u0018\u0000?B~\u001a\u0018\u001e?WykLFh";
        objectArray[38] = "\u0017RQmD$\tZK\"\f$\u0013PSe\u0005?SuRb\t%\u0014\\I";
        objectArray[39] = "\u000b+:UCG\u0015# \u001a$F\u00048-@\u0002@";
        objectArray[40] = "PB\u0003la\u0019LX\u00010{\r\\[J!\u007f\u0005Z^\u0010l\u0455";
        objectArray[41] = ".a\u0014NS:.a\u0003\u0012_54*\u0003\f_ 3[QR\u0007d";
        objectArray[42] = "Nn)\bzSNn>Tv\\T%>JvISTl\u0014.\u0003";
        objectArray[43] = "\u0004\u000fy+\u0000x\u0018\u0015{w\u001al\b\u00160f\u001ed\u000e\u0013j+\u0013}\u0002Skq\u001ba\u0018SIj\u0000a\u000f(jl\u001e~";
        objectArray[44] = "Fw?dJ@Zm=8PTJnv)T\\Lk,dYE@+\u001f&WWHi+";
        objectArray[45] = "63xj8o*)z6\"{:*1'&s</kj+j0oz2/t-213%h5%1\u0001<\u007f75Z*>s-8";
        objectArray[46] = "@s|jQ?\\i~6K+Lj5'L8J/n0J&\\/O-N/]";
        objectArray[47] = "=8S2w6!\"Qnm\"1!\u001a\u007fi*7$@2d3;dAhl/!d}rs&<>[n|\u0016&#Xo";
        objectArray[48] = "\u0007uE\u0019\u000f\u001b\u001boGE\u0015\u000f\u000bl\fT\u0011\u0007\riV\u0019\u001c\u001e\u0001)QN\u000e\u001a\rj\f~/\u0001\u001cfV^\u0012\u0000%fLV\u001a\u000b\u001a";
        objectArray[49] = "\u0017^5\rO\u0004\u000bD7QU\u0010\u001bG|@Q\u0018\u001dB&\r\\\u0001\u0011\u0002\u0000VN\u0019\u001d^\u001aB^\u001a9|\u001b";
        objectArray[50] = "\u00195`\u0006\u0019^\u00195wZ\u0015Q\u0003~wD\u0015D\u0004\u000f%\u001aB\u000f";
        objectArray[51] = "i8dz/Tu\"f&5@e!-71Hc$wz\u0097";
        objectArray[52] = "{i|]|u\u007ft|Lau<{3[fift>\u0006{rfn|a|h Q=FuQsmvm|h`d";
        objectArray[53] = "\u000e\u007frKpo\u0010wh\u0004\u0011x\u000e{g^-";
        objectArray[54] = "]\u0007c.Z}E\u001dp\u0017Z/P9g}h.@\u001e{q\\8<\u000eys\u000b;\f[tsKC\r\u0000&~\n!BY!(3";
        objectArray[55] = "s\u0004eT\u001954\u0010gN%\u046dJ\u0011%T\u001e`4\u001e&T\u0018";
        objectArray[56] = ".\u000e=Q<\u0003#\u0004,K\u0007\u0003.\u00031A@\u0013GYrG7\u0013,\u0015\"Oi}.\u000e=Q<\u0003#\u0004,K\u0007";
        objectArray[57] = "\u001d\u0001\u007frc\u0001\u0005\u001blKeR\u0000:o/wR|]:6uM\u001a\u0000|:g?";
        objectArray[58] = "\u0000)=\u000e\u0014P\r)h\u001d{Ci82\u0006\u0015\u001f\u000e(mF\u001do\u0003lv\u0012\u000b\b\u001336\u001a{";
        objectArray[59] = "~t*Q6\u00189`(K\n\u000bG5mHq\u0013<>nIk";
        objectArray[60] = ",$kw\u0004\u001c+&!!}\\*->\u001bC\u0019 o=p\u000fI(1S";
        objectArray[61] = "?B\u001e9\u0001q<D\f9ld1W:6\u0007h1Wb<\u0011vm\u001a\u0002;\fy`+";
        objectArray[62] = "LH=\u0002Fk\b]2N%u^P\u0012\u0019YdZV\t\u001aBr3\u0012l\u0015\u0015`X^<\u001dK\u000e\u0002Nn\u0017\u001clM\u0017iA%";
        objectArray[63] = "/?\u0003\u0016Pj <\u0003\u0010nq,{\u001aJ\u0002C\u007f>B\u001cn($f@H\u0004,;~J-";
        objectArray[64] = "a\u0015\u000b>ga0\u0014\n#\u0016\u0149\\AO'&c7\r\u001f/x\r";
        objectArray[65] = "#/bsLO57|,|\u0019 )\u0019\"B\u001d};rn\u0012\u0015#U{v\u0007\r7$\u007fl\u0011\u0013M";
        objectArray[66] = "Ag\u001a\u001dx+\u0003 \u000eX\t{\u001a8\u0003L`w#6\u0003\\d\u0011A:\u0006\u001bl{E%\u001e\u0011\t";
        objectArray[67] = "dEu([}#Qw2g\u03aa]\u00003:Wx6Lc2\t";
        objectArray[68] = "CA\u001aTMcUY\u0004\u000b}1IV\bA}kO\u0007\b\u0002\u001f$\u0016\u0000^;";
        objectArray[69] = "D$m\t-'C&'_T}_2/\f({Y_/\tmpGb)\u00148-#";
        objectArray[70] = "\u001fJO\u0012U&XT@\b;;\u000eF`\u000fG5\u001f[@\u0012`3\u0019F@\u0005;/\u001d[R\u0011]?SA\u001ci\\/[VTR[-\u0011\u0000-";
        objectArray[71] = "\u001cA{S\u0010e[UyI,\u022c%\u000ba\u0016E7GD8\u0011\u0013\u000e";
        objectArray[72] = "v\u0019B\u0003\\ y\u001aB\u0005b;u][_\u000e\t&\u001d\u000b\u0002bb}@\u0001]\bfbX\u000b8";
        objectArray[73] = "\u001aU/\u0006\u0011S\u001aVv\u001ac23 B99j\u001aU/\u0006\u0011S\u001aVv\u001a";
        objectArray[74] = "\u001d(]kG9\rfG%?:\u000b*\\sS\b[h\u0006$?aX=\fzT-\b5R\u0014";
        objectArray[75] = "7S!I1\u00140[wQN\u00178M\u0003W2\u0019)@\u000f]NFkZ~_%\n;R 1";
        objectArray[76] = "b\n\bP\u0010\u0012 \u0007\u0010T\u007fW}\u0013\u0017O'Bg\u0003\u0019X\u007f\u0015\"\u0013DZ\u0014Yr\u001b\u001a4CN}B\u0011^GQeHt";
        objectArray[77] = "$F1N\u001c=cR3T \u045c\u001dSqN\u001bhc\\rN\u001dV!X(\rE<%G0\u0007 ";
        objectArray[78] = "1\u001d[\u0002Teh\u001d\u0005\u001c7y>\u0019D\u001eL\u00071\u0001HNIl+\r\u0005\r7";
        objectArray[79] = "D\r}_\u0006n\tR\u007f\u001eirWYuK>!\u0006\r)'\u001b%ZL~UVzX\r";
        objectArray[80] = "\u0013=A\b]\u0000\u0005%_WmA\u0000;:YSRM)Q\u0015\u0003Z\u0013GX\r\u0016B\u00076\\\u0017\u0000\\}%P\u001c\u0016C\f!J\n\b9";
        objectArray[81] = "}+x 4sk3f\u007f\u00040~4d1iJ-oh\u007fj!a?`!\u0004(y*x5u,c<fO";
        objectArray[82] = "\u001d[rQs\u001d\u0012\u001e=\u001cM\u0472oY=M2Y\tIsW|!\u001d\u001b/T\"SPD-\u0015M\u001d\nCyI'\u0019\u0015[s,";
        objectArray[83] = "d;\u0012b:9&|\u0006'K}1g\u00123\fmX?\n?qf2;\u0015'{\u0003d;\u0012b:9&|\u0006'K";
        objectArray[84] = "/\n\u0017_I6h\u001e\u0015Eu$\u0016A\u0006\u0016\u0019lx\u0013\u0011GO";
        objectArray[85] = "\"\\\\lXpo\u0003^-7l1\bTx`?`]\u0000\u0014E;<\u001d_f\bd>\\";
        objectArray[86] = "gf953\u0017he93\r\fd\" ia>4n~2\r\u0015go&>k\fj& \u000e";
        objectArray[87] = "=8Nh*S8*\u0011:WY?3M):b<VE0>C3hPk%ERjO6mF8nP.g#";
        objectArray[88] = ":-4\u001f\u001ba6 #\u001bu:1\u000e!A\u0016:,%\u000fZu 4+9^\u00130z1w&I>+p#LM!3zF";
        objectArray[89] = "R\u0002K\u0007p\u001b\u0015\u0016I\u001dL\u02e9k\u0017\u000b\u0007wN\u0015\u0018\b\u0007qpW\u001cRD)\u001aS\u0003JNL";
        objectArray[90] = "XnTqD;\u001aqNa?1\u0002lLfa6\u0002vH\u001a\u0000d\u000bn\u001d\u007fN<\u001af%";
        objectArray[91] = "Ty\ft{<\u001f/\u0001g:\f\u0002,\u001e[%j\u0002\u001f\u000b{?am#\bd9v\u001c'\u0012r'\f";
        objectArray[92] = "M>\u0013*\u00064\n*\u00110:\u03d1t+S*\u0001a\n$P*\u0007_J{\u0000cT4\u0006+\b=:";
        objectArray[93] = "}*f'vx9?ik\u0015sc(e\u001aipgNf<|}cpsgg{\u0002rl:/xhvs\"%\u001d>+hapw:4pk\u0015#<%95~ol-g[";
        objectArray[94] = "\u0012\u0014\u001dF\t#U\u0000\u001f\\5\u048a+_\f\u000fYyE\r\u001b^\u000f";
        objectArray[95] = "1%I-_y>&I+ab2aPq\rPa!\u000f'a;:|\ns\u000b?%d\u0000\u0016";
        objectArray[96] = ">\t\u000fXc8jP\u0006EqY}\\\u0006J}#jw\u0018QZ$cU\u007f\u000e $xC\u0019Sf(j1F\u000ba&uW\u001bMm4\u0007";
        objectArray[97] = ":d\u0012b\u0002M9g\u0007w<K)x4`@E8uy}BE;|\u001fm\f_u\u0004";
        objectArray[98] = "[*N4L\u0002\u001c>L.p\u038ab/D1\u0014\u0006[mI)\u0010";
        objectArray[99] = "0\u0019\u00029$~1\u0019XuX})MVi\u000f*w\u001a\u000e\u0005 oyR]=bh9[";
        objectArray[100] = "h$'LVD1$yR5Mi!=@IKO*\fWNKh8E\u0004\t[q6#YOWcD<E\u000fE|9~M\bM\u000e}y@JTh ?LX&";
        objectArray[101] = ")2n7\r\u0014//;jiO>.+[P\u0015.!%=\rS\"3W";
        objectArray[102] = "wZA\u0000R)aB__b{~FF\u0006\u0003vbcW\u001eb.'K\n\u0001\tbwCTo^ux\u001a_\u0005Zj`\u0010:";
        objectArray[103] = "pR5+Mk|_\"/#,xY.nN\u000bgI.nB6f5<lB.xS,\"X`\u0000\u0004%.JhbK|)\u001cQ";
        objectArray[104] = "I\b\\8xEN\n\u0016n\u0001\u001fU>\u0001,}\u000f.O\u00015;\u001bDK\u001e-1~";
        objectArray[105] = "Sr!.\u0007&^x04<9\\g\u000e:X%W\u001bnmWhTp\"=_6:";
        objectArray[106] = "Wnk!\u001cU\u0010zi; \u0248n/,8[^\u0015$/9A";
        objectArray[107] = "4]azl\u0012>Ur0\u0006\u0016=Qc-j$i\u0014?u>s5Fa)t\u001c?Pzq\u0006";
        objectArray[108] = "X\u001fR=IKS\u001cS')K\u000f\\l'RQ\bAV'UAbK\u000e}\u0016K\u0003E];X0X\u001fR=IKS\u001cS')";
        objectArray[109] = "YF8rf(CJu1\u0018\"CW3&d$E:3#!/[\u00075>tr?";
        objectArray[110] = "6&R6\f\f=g\u0006htO00]w\bX'\u0004Qp\bT;0G\f\u0018V9gD<M[9'<=\u0016\t4f^rO\u000eb_";
        objectArray[111] = ";XS\u0006Rc)XQ\r-`'I6QQf6T\u000bPhf,\\\u0003[W\u000f:R\u001e\u000fC56_\t\u000b-";
        objectArray[112] = "# #g1{d4!}\r\u0190\u001a5!eb ##9{=";
        objectArray[113] = "#Qo\u000b\u001f]%L:V{\u00000F\u0010\n\u000b\u001cY\u00013\u0006A\u00053\u0005,\u001eK`";
        objectArray[114] = "c\u0000\u001e\u0014\u0002\u00152\u0001\u001f\ts\u03b3^TZ\rC\u00175\u0018\n\u0005\u001dy";
        objectArray[115] = "\u0003>QgB\u0007A3Ic-D\u00107@\u007f-\u000f\u001fpD:O@Fw\u0012\u0003";
        objectArray[116] = "d\u000b^`\f &\u0014Dpw:3\nRf0*ZQ\u0014f\u0012|?\u001fLw\u001aDd\u000b^`\f &\u0014Dpw";
        objectArray[117] = "dfsm[oti#4?ii|rcS[:9\"=?0aa(aU4~y\"\u0004";
        objectArray[118] = "wTN)\f$0@L30\u008eNAL+_\u007fwWT5\u0000";
        objectArray[119] = "\u0019\u001fHM)Y\u0014HOFU^\u0005\\NK3I$GQK\u0010T\u001cBU]UW\u0012]O\\$S\bKQ&";
        objectArray[120] = "\u000eWn-\u0015q\tU${l#\u0005@VxP7\u0016^0%\u0016;\u0004,j$\rp\fFn;\u0015zi";
        objectArray[121] = "}\u0016\r.K%:\u0002\u000f4w\u01d3DWJ7\f.?\\I6\u0016";
        objectArray[122] = "\u0015I\u0016oW\u0015Q\\\u0019#4\u001f\u0007Q\"~P\u001d\u0001Q\u0014\u007ft\u0017\u0016G\u0010io\u0014\rQy-\n\u001bZC\u0012aZ\u0013\u0004-";
        objectArray[123] = "OK\u001a\u0011h+@H\u001a\u0017V0L\u000f\u0003M:\u0002\u001cMY\u001aVk\u001f\u0018SD='O\u0010\r*";
        objectArray[124] = "'a}l \r`u\u007fv\u001c\u000f\u001e!kz!\tcjnz|f%tj(s\u001bnqju\u001c";
        objectArray[125] = "\rf\u001e>=-\ndThDy\u0007ah3>m\u0016\u001d\u001fn9i\u0018{B(5{j";
        objectArray[126] = "vi\u007f\u0012\u001dFul#\u0015r\u01d8\ry`\u0011\r\u000eki.\u000bCv29s\u0015J\u0013|ab\u001dr";
        objectArray[127] = "YQIm+ OIW2\u001bxQW\bF|\u007fXfT~ahlFN\u0002twS\u0014Orqe\fF2";
        objectArray[128] = "\u0013d\u0002\u001d\n\\Tp\u0000\u00076|*%E\u0004MWQ.F\u0005W";
        Object[] objectArray2 = objectArray;
        objectArray[129] = "\u001cB\u0010\u001b^\u0019ZFF\u00159\u0000\n;T^\tY\u001dVU^S\u0015";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoBreed.C(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoBreed.m[n] = clazz = Class.forName(AutoBreed.n[n]);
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
        Field field = AutoBreed.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoBreed.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoBreed.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = AutoBreed.n[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoBreed.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoBreed.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoBreed.o(clazz3, string2, clazz2)) != null) {
                    AutoBreed.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoBreed.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoBreed.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoBreed.D(115267134219206L, 0L);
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
        Method method = AutoBreed.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoBreed.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoBreed.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = AutoBreed.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = AutoBreed.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoBreed.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoBreed.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoBreed.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoBreed.D(115267134219206L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoBreed.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoBreed.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoBreed.D(115267134219206L, 0L);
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
            if (c == 'l' || c == 'P' || c == 'c' || c == 'w') {
                field = AutoBreed.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoBreed.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoBreed.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite m(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoBreed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoBreed.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoBreed.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoBreed.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle3() {
        try {
            return MethodHandles.lookup().findStatic(AutoBreed.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

