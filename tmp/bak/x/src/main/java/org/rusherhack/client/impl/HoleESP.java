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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_2680;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$302;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.render.Renderer3DImpl;
import org.rusherhack.client.impl.render.invoke78;
import org.rusherhack.client.impl.field137;
import org.rusherhack.client.impl.field337;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class HoleESP
extends ToggleableModule {
    private final BooleanSetting invoke70;
    private final NumberSetting<Float> field453;
    private final BooleanSetting field370;
    private final ColorSetting string13;
    private final BooleanSetting field125;
    private final NumberSetting<Float> field182;
    private final ColorSetting invoke111;
    private final List<class_2338> field217;
    private final NumberSetting<Float> field287;
    private final EnumSetting<Rusherhack$302> field525;
    private final NumberSetting<Float> string77;
    private final List<class_2338> string138;
    private final NumberSetting<Float> string22;
    private final ColorSetting method30;
    private final List<class_2338> field24;
    private final ColorSetting method23;
    private final BooleanSetting field502;
    private final NumberSetting<Float> field342;
    private final ColorSetting field511;
    private final List<class_2338> field540;
    private final BooleanSetting field471;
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
    private void field27(EventUpdate object2) {
        Object object3;
        Iterator iterator;
        String string;
        HoleESP module_25BD62;
        long l;
        block23: {
            l = a ^ 0x23CEC913597AL;
            module_25BD62 = iterator;
            HoleESP.e("g", (Object)module_25BD62, (long)6945221097483682875L, (long)l).removeIf(object -> {
                boolean bl;
                block11: {
                    block12: {
                        float f;
                        block9: {
                            long l = a ^ 0x4AE6DF6FB088L;
                            String string = Search.field608();
                            HoleESP module_25BD62 = object2;
                            Object object2 = object;
                            object = module_25BD62;
                            try {
                                block10: {
                                    try {
                                        try {
                                            try {
                                                float f2 = GlobalsImpl12.T((class_2382)object2) - ((Float)((HoleESP)object).field182.getValue()).floatValue();
                                                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                                                if (string == null) break block9;
                                                if (f <= 0) {
                                                }
                                                break block10;
                                            }
                                            catch (class_151 class_1512) {
                                                throw HoleESP.a(class_1512);
                                            }
                                            bl = HoleESP.method11((class_2338)object2);
                                            if (string == null) break block11;
                                        }
                                        catch (class_151 class_1513) {
                                            throw HoleESP.a(class_1513);
                                        }
                                        if (bl) break block12;
                                    }
                                    catch (class_151 class_1514) {
                                        throw HoleESP.a(class_1514);
                                    }
                                }
                                f = 1.0f;
                            }
                            catch (class_151 class_1515) {
                                throw HoleESP.a(class_1515);
                            }
                        }
                        return (boolean)f;
                    }
                    bl = false;
                }
                return bl;
            });
            String string2 = field337.field608();
            HoleESP.e("g", (Object)module_25BD62, (long)6948415933791950831L, (long)l).removeIf(object -> {
                boolean bl;
                block16: {
                    block17: {
                        int n;
                        block14: {
                            long l = a ^ 0x71715088C9A8L;
                            String string = Search.field608();
                            HoleESP module_25BD62 = object2;
                            Object object2 = object;
                            object = module_25BD62;
                            try {
                                block15: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        n = ((Boolean)((HoleESP)object).invoke70.getValue()).booleanValue();
                                                        if (string == null) break block14;
                                                        if (n != 0) {
                                                        }
                                                        break block15;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw HoleESP.a(class_1512);
                                                    }
                                                    float f = GlobalsImpl12.T((class_2382)object2) - ((Float)((HoleESP)object).field182.getValue()).floatValue();
                                                    n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                                                    if (string == null) break block14;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw HoleESP.a(class_1513);
                                                }
                                                if (n <= 0) {
                                                }
                                                break block15;
                                            }
                                            catch (class_151 class_1514) {
                                                throw HoleESP.a(class_1514);
                                            }
                                            bl = HoleESP.field543((class_2338)object2);
                                            if (string == null) break block16;
                                        }
                                        catch (class_151 class_1515) {
                                            throw HoleESP.a(class_1515);
                                        }
                                        if (bl) break block17;
                                    }
                                    catch (class_151 class_1516) {
                                        throw HoleESP.a(class_1516);
                                    }
                                }
                                n = 1;
                            }
                            catch (class_151 class_1517) {
                                throw HoleESP.a(class_1517);
                            }
                        }
                        return n != 0;
                    }
                    bl = false;
                }
                return bl;
            });
            object2 = WorldUtils.getSphere((class_2382)((Object)HoleESP.e("\u00f9", (Object)HoleESP.e("g", (Object)Globals.mc, (long)6940857935942879458L, (long)l), (long)6941649391532588609L, (long)l)), (float)((class_2382)((Float)((Setting)((Object)HoleESP.e("g", (Object)module_25BD62, (long)6944145797742102495L, (long)l))).getValue()).floatValue())).iterator();
            string = string2;
            while (object2.hasNext()) {
                block28: {
                    Object object4;
                    block27: {
                        block26: {
                            block24: {
                                block25: {
                                    iterator = object2.next();
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        object3 = HoleESP.e("v", (Object)iterator, (long)6940662959478137526L, (long)l);
                                                        if (string == null) break block23;
                                                        if (string == null) break block24;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw HoleESP.e("v", (Object)class_1512, (long)6945789536304578308L, (long)l);
                                                    }
                                                    if (!object3) break block25;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw HoleESP.e("v", (Object)class_1513, (long)6945789536304578308L, (long)l);
                                                }
                                                object4 = HoleESP.e("g", (Object)module_25BD62, (long)6945221097483682875L, (long)l).contains(iterator);
                                                if (string == null) break block24;
                                            }
                                            catch (class_151 class_1514) {
                                                throw HoleESP.e("v", (Object)class_1514, (long)6945789536304578308L, (long)l);
                                            }
                                            if (object4 != false) break block25;
                                        }
                                        catch (class_151 class_1515) {
                                            throw HoleESP.e("v", (Object)class_1515, (long)6945789536304578308L, (long)l);
                                        }
                                        HoleESP.e("g", (Object)module_25BD62, (long)6945221097483682875L, (long)l).add(iterator);
                                        if (string != null) continue;
                                    }
                                    catch (class_151 class_1516) {
                                        throw HoleESP.e("v", (Object)class_1516, (long)6945789536304578308L, (long)l);
                                    }
                                }
                                object4 = (Boolean)((Setting)((Object)HoleESP.e("g", (Object)module_25BD62, (long)6940595414145777607L, (long)l))).getValue();
                            }
                            try {
                                if (string == null) break block26;
                                if (object4 == false) continue;
                            }
                            catch (class_151 class_1517) {
                                throw HoleESP.e("v", (Object)class_1517, (long)6945789536304578308L, (long)l);
                            }
                            object4 = HoleESP.e("v", (Object)iterator, (long)6942670663543218906L, (long)l);
                        }
                        try {
                            if (string == null) break block27;
                            if (object4 == false) continue;
                        }
                        catch (class_151 class_1518) {
                            throw HoleESP.e("v", (Object)class_1518, (long)6945789536304578308L, (long)l);
                        }
                        object4 = HoleESP.e("g", (Object)module_25BD62, (long)6948415933791950831L, (long)l).contains(iterator);
                    }
                    try {
                        if (string == null) break block28;
                        if (object4 != false) continue;
                    }
                    catch (class_151 class_1519) {
                        throw HoleESP.e("v", (Object)class_1519, (long)6945789536304578308L, (long)l);
                    }
                    object4 = HoleESP.e("g", (Object)module_25BD62, (long)6948415933791950831L, (long)l).add(iterator);
                }
                if (string != null) continue;
                break;
            }
            object3 = (Boolean)((Setting)((Object)HoleESP.e("g", (Object)module_25BD62, (long)6941174432678952915L, (long)l))).getValue();
        }
        if (object3) {
            object2 = HoleESP.e("v", (Object)HoleESP.e("\u00f9", (Object)HoleESP.e("g", (Object)Globals.mc, (long)6940857935942879458L, (long)l), (long)6941649391532588609L, (long)l), (float)((Float)((Setting)((Object)HoleESP.e("g", (Object)module_25BD62, (long)6944518900996945710L, (long)l))).getValue()).floatValue(), (long)6941723779759588817L, (long)l);
            HoleESP.e("g", (Object)module_25BD62, (long)6948237691462998706L, (long)l).removeIf(arg_0 -> HoleESP.lambda$onUpdate$2((List)object2, arg_0));
            iterator = object2.iterator();
            while (iterator.hasNext()) {
                block30: {
                    Object object5;
                    block29: {
                        object2 = (class_2338)iterator.next();
                        try {
                            object5 = HoleESP.e("v", (Object)((class_2338)object2).method_25503(), (long)6941821581301123729L, (long)l);
                            if (string == null) break block29;
                            if (object5 == -1) continue;
                        }
                        catch (class_151 class_15110) {
                            throw HoleESP.e("v", (Object)class_15110, (long)6945789536304578308L, (long)l);
                        }
                        object5 = HoleESP.e("g", (Object)module_25BD62, (long)6948237691462998706L, (long)l).contains(object2);
                    }
                    try {
                        if (string == null) break block30;
                        if (object5 != false) continue;
                    }
                    catch (class_151 class_15111) {
                        throw HoleESP.e("v", (Object)class_15111, (long)6945789536304578308L, (long)l);
                    }
                    object5 = HoleESP.e("g", (Object)module_25BD62, (long)6948237691462998706L, (long)l).add(object2);
                }
                if (string != null) continue;
            }
        }
    }

    public static int field414(class_2338.class_2339 class_23392) {
        int n;
        block18: {
            int n2;
            long l = a ^ 0x62348696C962L;
            String string = Search.field608();
            class_2338.class_2339 class_23393 = class_23392;
            n = n2 = WorldUtils.getMinY();
            while (true) {
                block19: {
                    int n3;
                    block20: {
                        block21: {
                            if (n >= 5) break;
                            class_23393.method_33098(n2);
                            class_2680 class_26802 = Globals.mc.field_1687.method_8320(class_23393);
                            class_2248 class_22482 = class_26802.method_26204();
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        n = class_26802.method_26215() ? 1 : 0;
                                                        if (string == null) break block18;
                                                        if (string == null) continue;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw HoleESP.a(class_1512);
                                                    }
                                                    if (n != 0) break block19;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw HoleESP.a(class_1513);
                                                }
                                                n3 = n2;
                                                if (string != null) {
                                                }
                                                break block20;
                                            }
                                            catch (class_151 class_1514) {
                                                throw HoleESP.a(class_1514);
                                            }
                                            if (n3 == WorldUtils.getMinY()) {
                                            }
                                            break block21;
                                        }
                                        catch (class_151 class_1515) {
                                            throw HoleESP.a(class_1515);
                                        }
                                        n3 = class_22482.equals(class_2246.field_9987) ? 1 : 0;
                                        if (string == null) break block20;
                                    }
                                    catch (class_151 class_1516) {
                                        throw HoleESP.a(class_1516);
                                    }
                                    if (n3 != 0) {
                                    }
                                    break block21;
                                }
                                catch (class_151 class_1517) {
                                    throw HoleESP.a(class_1517);
                                }
                                return -1;
                            }
                            catch (class_151 class_1518) {
                                throw HoleESP.a(class_1518);
                            }
                        }
                        n3 = n2;
                    }
                    return n3;
                }
                n = ++n2;
            }
            n = 5;
        }
        return n;
    }

    public static boolean field623(class_2338 object) {
        boolean bl;
        block40: {
            block41: {
                long l = a ^ 0x17075309A1B9L;
                class_2338 class_23382 = object;
                class_2248 class_22482 = Globals.mc.field_1687.method_8320(class_23382.method_10074()).method_26204();
                class_2248 class_22483 = Globals.mc.field_1687.method_8320(class_23382.method_10069(3 ^ 3, 3 & 5, -1)).method_26204();
                int n = 3 & 5;
                class_2248 class_22484 = Globals.mc.field_1687.method_8320(class_23382.method_10069(n, n, 3 ^ 3)).method_26204();
                int n2 = 5 >> 2;
                class_2248 class_22485 = Globals.mc.field_1687.method_8320(class_23382.method_10069(3 >> 2, n2, n2)).method_26204();
                object = Globals.mc.field_1687.method_8320(class_23382.method_10069(-1, 3 >> 1, 3 >> 2)).method_26204();
                String string = Search.field608();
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
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                bl = Globals.mc.field_1687.method_22347(class_23382);
                                                                                if (string == null) break block40;
                                                                                if (bl) {
                                                                                }
                                                                                break block41;
                                                                            }
                                                                            catch (class_151 class_1512) {
                                                                                throw HoleESP.a(class_1512);
                                                                            }
                                                                            bl = Globals.mc.field_1687.method_22347(class_23382.method_10084());
                                                                            if (string == null) break block40;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw HoleESP.a(class_1513);
                                                                        }
                                                                        if (bl) {
                                                                        }
                                                                        break block41;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw HoleESP.a(class_1514);
                                                                    }
                                                                    bl = Globals.mc.field_1687.method_22347(class_23382.method_10084().method_10084());
                                                                    if (string == null) break block40;
                                                                }
                                                                catch (class_151 class_1515) {
                                                                    throw HoleESP.a(class_1515);
                                                                }
                                                                if (bl) {
                                                                }
                                                                break block41;
                                                            }
                                                            catch (class_151 class_1516) {
                                                                throw HoleESP.a(class_1516);
                                                            }
                                                            bl = HoleESP.method25(class_22482);
                                                            if (string == null) break block40;
                                                        }
                                                        catch (class_151 class_1517) {
                                                            throw HoleESP.a(class_1517);
                                                        }
                                                        if (bl) {
                                                        }
                                                        break block41;
                                                    }
                                                    catch (class_151 class_1518) {
                                                        throw HoleESP.a(class_1518);
                                                    }
                                                    bl = HoleESP.method25(class_22483);
                                                    if (string == null) break block40;
                                                }
                                                catch (class_151 class_1519) {
                                                    throw HoleESP.a(class_1519);
                                                }
                                                if (bl) {
                                                }
                                                break block41;
                                            }
                                            catch (class_151 class_15110) {
                                                throw HoleESP.a(class_15110);
                                            }
                                            bl = HoleESP.method25(class_22484);
                                            if (string == null) break block40;
                                        }
                                        catch (class_151 class_15111) {
                                            throw HoleESP.a(class_15111);
                                        }
                                        if (bl) {
                                        }
                                        break block41;
                                    }
                                    catch (class_151 class_15112) {
                                        throw HoleESP.a(class_15112);
                                    }
                                    bl = HoleESP.method25(class_22485);
                                    if (string == null) break block40;
                                }
                                catch (class_151 class_15113) {
                                    throw HoleESP.a(class_15113);
                                }
                                if (bl) {
                                }
                                break block41;
                            }
                            catch (class_151 class_15114) {
                                throw HoleESP.a(class_15114);
                            }
                            bl = HoleESP.method25((class_2248)object);
                            if (string == null) break block40;
                        }
                        catch (class_151 class_15115) {
                            throw HoleESP.a(class_15115);
                        }
                        if (bl) {
                        }
                        break block41;
                    }
                    catch (class_151 class_15116) {
                        throw HoleESP.a(class_15116);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_15117) {
                    throw HoleESP.a(class_15117);
                }
            }
            bl = false;
        }
        return bl;
    }

    private static /* synthetic */ boolean lambda$onUpdate$2(List object, class_2338 object2) {
        boolean bl;
        block11: {
            boolean bl2;
            block12: {
                boolean bl3;
                block9: {
                    long l = a ^ 0x44B836E41580L;
                    String string = Search.field608();
                    Object object3 = object;
                    object = object2;
                    object2 = object3;
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl3 = object2.contains(object);
                                        if (string == null) break block9;
                                        if (bl3) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw HoleESP.a(class_1512);
                                    }
                                    boolean bl2 = HoleESP.field414(((class_2338)object).method_25503());
                                    bl2 = -1 != 0;
                                    if (string == null) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw HoleESP.a(class_1513);
                                }
                                if (bl != bl2) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw HoleESP.a(class_1514);
                            }
                        }
                        bl3 = true;
                    }
                    catch (class_151 class_1515) {
                        throw HoleESP.a(class_1515);
                    }
                }
                return bl3;
            }
            boolean bl2 = false;
            bl2 = true;
        }
        return bl;
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x24FF3D8A1967L;
        long unused0 = 0x168B04EA01E7AB62L ^ l;
        Object[] objectArray = new Object[3 & 5];
        objectArray[3 ^ 3] = this.field24.size();
        return HoleESP.e("v", "Holes: %s", (Object)objectArray, (long)2341489187165360565L, (long)l);
    }

    public HoleESP() {
        super("HoleESP", "ESP for crystal-safe holes", ModuleCategory.RENDER);
        long l = a ^ 0xC93C8E1F7BAL;
        long unused0 = 0x41320A9C206D5BD7L ^ l;
        long unused1 = 0x653CFBFAD8C234D1L ^ l;
        HoleESP module_25BD62 = this;
        long unused2 = 0x6492189C8F45D322L ^ l;
        this.field182 = new NumberSetting<Float>("Range", Float.valueOf(6.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        HoleESP module_25BD622 = this;
        long unused3 = 0x463557521BBA0F47L ^ l;
        module_25BD62.field342 = new NumberSetting<Float>(ItemUtils.$("Height"), Float.valueOf(0.01f), Float.valueOf(0.01f), Float.valueOf(1.0f));
        HoleESP module_25BD623 = this;
        long unused4 = 0x4B8926E4C2D083ADL ^ l;
        this.field471 = new BooleanSetting("Outline", 5 >> 2);
        HoleESP module_25BD624 = this;
        long unused5 = 0x4DA55F8E90D86A24L ^ l;
        this.string77 = new NumberSetting<Float>(ItemUtils.$("Thickness"), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(5.0f));
        HoleESP module_25BD625 = this;
        long unused6 = 0x7187B97BAEC85DBDL ^ l;
        this.field370 = new BooleanSetting(Notification.$("Glow"), (3 ^ 3) != 0);
        HoleESP module_25BD626 = this;
        long unused7 = 0x3534AE4562BA427L ^ l;
        this.field525 = new EnumSetting<field137>(ItemUtils.$("Mode"), field137.BOTTOM);
        HoleESP module_25BD627 = this;
        long unused8 = 0x142610F722E2D61BL ^ l;
        this.field453 = new NumberSetting<Float>(Notification.$("Height"), Float.valueOf(1.0f), Float.valueOf(0.01f), Float.valueOf(2.0f));
        HoleESP module_25BD628 = this;
        long unused9 = 0x461FF15D5FB46CCEL ^ l;
        this.invoke70 = new BooleanSetting(ItemUtils.$("Doubles"), 3 >> 2);
        HoleESP module_25BD629 = this;
        long unused10 = 0x1AEA921C53465218L ^ l;
        this.method30 = new ColorSetting("ObsidianColor", ColorUtils.transparency(Color.RED, (int)((Color)((Object)35))));
        HoleESP module_25BD6210 = this;
        long unused11 = 0x2529CCA9EDD43D85L ^ l;
        this.invoke111 = new ColorSetting(ItemUtils.$("BedrockColor"), ColorUtils.transparency(Color.GREEN, (int)((Color)((Object)35))));
        HoleESP module_25BD6211 = this;
        long unused12 = 0x263014AB48ED8D1AL ^ l;
        ColorSetting colorSetting = new ColorSetting("DoubleColor", ColorUtils.transparency(Color.YELLOW, (int)((Color)((Object)35))));
        CallSite callSite = HoleESP.e("g", (Object)this, (long)-3561822165568351993L, (long)l);
        Objects.requireNonNull(callSite);
        this.string13 = colorSetting.setVisibility(((BooleanSetting)((Object)callSite))::getValue);
        HoleESP module_25BD6212 = this;
        long unused13 = 0x1EB9823B27C7BE59L ^ l;
        module_25BD6212.field125 = new BooleanSetting(ItemUtils.$("CityESP"), (3 & 4) != 0);
        HoleESP module_25BD6213 = this;
        long unused14 = 0x676D929F804A8E7CL ^ l;
        this.field287 = new NumberSetting<Float>("Range", Float.valueOf(6.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        HoleESP module_25BD6214 = this;
        long unused15 = 0x1A114B2946E5308FL ^ l;
        module_25BD6213.field511 = new ColorSetting(ItemUtils.$("Color"), ColorUtils.transparency(Color.CYAN, (int)((Color)((Object)100))));
        HoleESP module_25BD6215 = this;
        long unused16 = 0x6E82CD35A7CBD028L ^ l;
        this.field502 = new BooleanSetting(Notification.$("VoidESP"), (2 & 5) != 0);
        HoleESP module_25BD6216 = this;
        long unused17 = 0x67640B5AADDD737FL ^ l;
        this.string22 = new NumberSetting<Float>(ItemUtils.$("Range"), Float.valueOf(6.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        HoleESP module_25BD6217 = this;
        long unused18 = 0x8C03BD485D73BC2L ^ l;
        this.method23 = new ColorSetting("Color", ColorUtils.transparency(Color.MAGENTA, (int)((Color)((Object)100))));
        HoleESP module_25BD6218 = this;
        this.field24 = new ArrayList<class_2338>();
        HoleESP module_25BD6219 = this;
        this.field540 = new ArrayList<class_2338>();
        HoleESP module_25BD6220 = this;
        this.string138 = new ArrayList<class_2338>();
        HoleESP module_25BD6221 = this;
        this.field217 = new ArrayList<class_2338>();
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[2 & 5] = HoleESP.e("g", (Object)this, (long)-3562244128363145450L, (long)l);
        HoleESP.e("\u00f9", (Object)HoleESP.e("g", (Object)this, (long)-3554525222525945532L, (long)l), (Object)settingArray, (long)-3556264813347551487L, (long)l);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 >> 2] = HoleESP.e("g", (Object)this, (long)-3555798093137435354L, (long)l);
        settingArray2[2 ^ 3] = HoleESP.e("g", (Object)this, (long)-3555050017355789836L, (long)l);
        HoleESP.e("\u00f9", (Object)HoleESP.e("g", (Object)this, (long)-3561606559931014918L, (long)l), (Object)settingArray2, (long)-3556264813347551487L, (long)l);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 >> 2] = HoleESP.e("g", (Object)this, (long)-3562281097433033879L, (long)l);
        settingArray3[3 >> 1] = HoleESP.e("g", (Object)this, (long)-3553381398227482965L, (long)l);
        HoleESP.e("\u00f9", (Object)HoleESP.e("g", (Object)this, (long)-3554363395892971076L, (long)l), (Object)settingArray3, (long)-3556264813347551487L, (long)l);
        Setting[] settingArray4 = new Setting[2];
        settingArray4[3 & 4] = HoleESP.e("g", (Object)this, (long)-3557900362346522130L, (long)l);
        settingArray4[2 ^ 3] = HoleESP.e("g", (Object)this, (long)-3554881863388283707L, (long)l);
        HoleESP.e("\u00f9", (Object)HoleESP.e("g", (Object)this, (long)-3561170811196239597L, (long)l), (Object)settingArray4, (long)-3556264813347551487L, (long)l);
        Setting[] settingArray5 = new Setting[10];
        settingArray5[3 & 4] = HoleESP.e("g", (Object)this, (long)-3558230103580071649L, (long)l);
        settingArray5[2 ^ 3] = HoleESP.e("g", (Object)this, (long)-3556773750326323622L, (long)l);
        settingArray5[2] = HoleESP.e("g", (Object)this, (long)-3554525222525945532L, (long)l);
        settingArray5[3] = HoleESP.e("g", (Object)this, (long)-3561606559931014918L, (long)l);
        settingArray5[4] = HoleESP.e("g", (Object)this, (long)-3561822165568351993L, (long)l);
        settingArray5[5] = HoleESP.e("g", (Object)this, (long)-3558449429695730135L, (long)l);
        settingArray5[6] = HoleESP.e("g", (Object)this, (long)-3558846043489663889L, (long)l);
        settingArray5[7] = HoleESP.e("g", (Object)this, (long)-3556096685531463810L, (long)l);
        settingArray5[8] = HoleESP.e("g", (Object)this, (long)-3554363395892971076L, (long)l);
        settingArray5[9] = HoleESP.e("g", (Object)this, (long)-3561170811196239597L, (long)l);
        HoleESP.e("\u00f9", (Object)this, (Object)settingArray5, (long)-3554450193672210228L, (long)l);
    }

    public static boolean method11(class_2338 object) {
        boolean bl;
        block40: {
            block41: {
                long l = a ^ 0x7C0E18218D4L;
                class_2338 class_23382 = object;
                class_2248 class_22482 = Globals.mc.field_1687.method_8320(class_23382.method_10074()).method_26204();
                String string = Search.field608();
                class_2248 class_22483 = Globals.mc.field_1687.method_8320(class_23382.method_10069(5 >> 3, 3 ^ 3, -1)).method_26204();
                class_2248 class_22484 = Globals.mc.field_1687.method_8320(class_23382.method_10069(3 & 5, 3 ^ 3, 3 & 4)).method_26204();
                class_2248 class_22485 = Globals.mc.field_1687.method_8320(class_23382.method_10069(3 >> 2, 3 & 4, 2 ^ 3)).method_26204();
                object = Globals.mc.field_1687.method_8320(class_23382.method_10069(-1, 2 & 5, 3 >> 2)).method_26204();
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
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                bl = Globals.mc.field_1687.method_22347(class_23382);
                                                                                if (string == null) break block40;
                                                                                if (bl) {
                                                                                }
                                                                                break block41;
                                                                            }
                                                                            catch (class_151 class_1512) {
                                                                                throw HoleESP.a(class_1512);
                                                                            }
                                                                            bl = Globals.mc.field_1687.method_22347(class_23382.method_10084());
                                                                            if (string == null) break block40;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw HoleESP.a(class_1513);
                                                                        }
                                                                        if (bl) {
                                                                        }
                                                                        break block41;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw HoleESP.a(class_1514);
                                                                    }
                                                                    bl = Globals.mc.field_1687.method_22347(class_23382.method_10084().method_10084());
                                                                    if (string == null) break block40;
                                                                }
                                                                catch (class_151 class_1515) {
                                                                    throw HoleESP.a(class_1515);
                                                                }
                                                                if (bl) {
                                                                }
                                                                break block41;
                                                            }
                                                            catch (class_151 class_1516) {
                                                                throw HoleESP.a(class_1516);
                                                            }
                                                            bl = HoleESP.method25(class_22482);
                                                            if (string == null) break block40;
                                                        }
                                                        catch (class_151 class_1517) {
                                                            throw HoleESP.a(class_1517);
                                                        }
                                                        if (bl) {
                                                        }
                                                        break block41;
                                                    }
                                                    catch (class_151 class_1518) {
                                                        throw HoleESP.a(class_1518);
                                                    }
                                                    bl = HoleESP.method25(class_22483);
                                                    if (string == null) break block40;
                                                }
                                                catch (class_151 class_1519) {
                                                    throw HoleESP.a(class_1519);
                                                }
                                                if (bl) {
                                                }
                                                break block41;
                                            }
                                            catch (class_151 class_15110) {
                                                throw HoleESP.a(class_15110);
                                            }
                                            bl = HoleESP.method25(class_22484);
                                            if (string == null) break block40;
                                        }
                                        catch (class_151 class_15111) {
                                            throw HoleESP.a(class_15111);
                                        }
                                        if (bl) {
                                        }
                                        break block41;
                                    }
                                    catch (class_151 class_15112) {
                                        throw HoleESP.a(class_15112);
                                    }
                                    bl = HoleESP.method25(class_22485);
                                    if (string == null) break block40;
                                }
                                catch (class_151 class_15113) {
                                    throw HoleESP.a(class_15113);
                                }
                                if (bl) {
                                }
                                break block41;
                            }
                            catch (class_151 class_15114) {
                                throw HoleESP.a(class_15114);
                            }
                            bl = HoleESP.method25((class_2248)object);
                            if (string == null) break block40;
                        }
                        catch (class_151 class_15115) {
                            throw HoleESP.a(class_15115);
                        }
                        if (bl) {
                        }
                        break block41;
                    }
                    catch (class_151 class_15116) {
                        throw HoleESP.a(class_15116);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_15117) {
                    throw HoleESP.a(class_15117);
                }
            }
            bl = false;
        }
        return bl;
    }

    private static boolean method25(class_2248 class_22482) {
        boolean bl;
        block11: {
            block12: {
                boolean bl2;
                block9: {
                    long l = a ^ 0x15B53FD720ABL;
                    String string = Search.field608();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl2 = class_22482.equals(class_2246.field_10540);
                                        if (string == null) break block9;
                                        if (!bl2) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw HoleESP.a(class_1512);
                                    }
                                    bl = class_22482.equals(class_2246.field_9987);
                                    if (string == null) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw HoleESP.a(class_1513);
                                }
                                if (!bl) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw HoleESP.a(class_1514);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1515) {
                        throw HoleESP.a(class_1515);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public static boolean field543(class_2338 class_23382) {
        long l = a ^ 0x613BBBC11022L;
        try {
            if (HoleESP.field592(class_23382) != null) {
                return 3 >> 1;
            }
        }
        catch (class_151 class_1512) {
            throw HoleESP.a(class_1512);
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field395(EventRender3D var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.AssignmentSimple
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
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

    private void field267(double d, double d2, double d3, double d4, double d5, double d6, int n) {
        int n2;
        int n3;
        int n4;
        invoke78 invoke782;
        block13: {
            int n5;
            block11: {
                block12: {
                    int n6;
                    String string;
                    block9: {
                        block10: {
                            long l = a ^ 0x1205708E6867L;
                            HoleESP module_25BD62 = this;
                            invoke782 = invoke78.invoke110;
                            string = Search.field608();
                            n6 = n4 = ((Rusherhack$302)((Object)module_25BD62.field525.getValue())).equals((Object)Rusherhack$302.BOTTOM);
                            try {
                                try {
                                    if (string == null) break block9;
                                    if (n6 != 0) {
                                    }
                                    break block10;
                                }
                                catch (class_151 class_1512) {
                                    throw HoleESP.a(class_1512);
                                }
                                n6 = ColorUtils.transparency(n, 3 & 4);
                                break block9;
                            }
                            catch (class_151 class_1513) {
                                throw HoleESP.a(class_1513);
                            }
                        }
                        n6 = n;
                    }
                    n3 = n6;
                    try {
                        try {
                            n5 = n4;
                            if (string == null) break block11;
                            if (n5 == 0) break block12;
                        }
                        catch (class_151 class_1514) {
                            throw HoleESP.a(class_1514);
                        }
                        n2 = n;
                        break block13;
                    }
                    catch (class_151 class_1515) {
                        throw HoleESP.a(class_1515);
                    }
                }
                n5 = n;
            }
            n2 = ColorUtils.transparency(n5, 2 & 5);
        }
        n4 = n2;
        d4 = d + d4;
        d5 = d2 + d5;
        d6 = d3 + d6;
        invoke78 invoke783 = invoke782;
        invoke78 invoke784 = invoke782;
        double d7 = d;
        ((Renderer3DImpl)((Object)invoke782)).drawQuad(d, d2, d3, n4, d4, d2, d3, n4, d4, d2, d6, n4, d, d2, d6, n4);
        ((Renderer3DImpl)((Object)invoke782)).drawQuad(d7, d5, d3, n3, d4, d5, d3, n3, d4, d5, d6, n3, d, d5, d6, n3);
        ((Renderer3DImpl)((Object)invoke784)).drawQuad(d7, d2, d3, n4, d4, d2, d3, n4, d4, d5, d3, n3, d, d5, d3, n3);
        ((Renderer3DImpl)((Object)invoke784)).drawQuad(d4, d2, d3, n4, d4, d2, d6, n4, d4, d5, d6, n3, d4, d5, d3, n3);
        ((Renderer3DImpl)((Object)invoke783)).drawQuad(d, d2, d6, n4, d4, d2, d6, n4, d4, d5, d6, n3, d, d5, d6, n3);
        ((Renderer3DImpl)((Object)invoke783)).drawQuad(d, d2, d3, n4, d, d2, d6, n4, d, d5, d6, n3, d, d5, d3, n3);
    }

    public static class_2338 field592(class_2338 class_23382) {
        block77: {
            int n;
            block87: {
                String string;
                class_2248 class_22482;
                block86: {
                    class_2338 class_23383;
                    class_2338 class_23384;
                    block84: {
                        int n2;
                        block85: {
                            block82: {
                                class_2248 class_22483;
                                block83: {
                                    block80: {
                                        class_2248 class_22484;
                                        block81: {
                                            int n3;
                                            class_2248 class_22485;
                                            class_2248 class_22486;
                                            block79: {
                                                block78: {
                                                    block76: {
                                                        block74: {
                                                            block75: {
                                                                block72: {
                                                                    block73: {
                                                                        block70: {
                                                                            block71: {
                                                                                block68: {
                                                                                    block69: {
                                                                                        block66: {
                                                                                            block67: {
                                                                                                block64: {
                                                                                                    block65: {
                                                                                                        block62: {
                                                                                                            block63: {
                                                                                                                block60: {
                                                                                                                    block61: {
                                                                                                                        long l = a ^ 0x47B7C7111A4EL;
                                                                                                                        class_23384 = class_23382;
                                                                                                                        int n4 = 3 ^ 3;
                                                                                                                        class_22482 = Globals.mc.field_1687.method_8320(class_23384.method_10069(n4, -1, n4)).method_26204();
                                                                                                                        class_22486 = Globals.mc.field_1687.method_8320(class_23384.method_10069(2 & 5, 3 ^ 3, -1)).method_26204();
                                                                                                                        class_22485 = Globals.mc.field_1687.method_8320(class_23384.method_10069(3 >> 1, 3 >> 2, 3 ^ 3)).method_26204();
                                                                                                                        class_22484 = Globals.mc.field_1687.method_8320(class_23384.method_10069(3 ^ 3, 3 >> 2, 5 >> 2)).method_26204();
                                                                                                                        class_22483 = Globals.mc.field_1687.method_8320(class_23384.method_10069(-1, 5 >> 3, 3 & 4)).method_26204();
                                                                                                                        n2 = 3 & 4;
                                                                                                                        class_23382 = null;
                                                                                                                        string = Search.field608();
                                                                                                                        if (!HoleESP.method25(class_22486)) {
                                                                                                                            int n5 = 5 >> 2;
                                                                                                                            ++n2;
                                                                                                                            class_23382 = class_23384.method_10069(5 >> 3, 2 & 5, -1);
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            n3 = HoleESP.method25(class_22485);
                                                                                                                            if (string == null) break block60;
                                                                                                                            if (n3 != 0) break block61;
                                                                                                                        }
                                                                                                                        catch (class_151 class_1512) {
                                                                                                                            throw HoleESP.a(class_1512);
                                                                                                                        }
                                                                                                                        int n6 = 2 ^ 3;
                                                                                                                        ++n2;
                                                                                                                        class_23382 = class_23384.method_10069(4 ^ 5, 2 & 5, 3 ^ 3);
                                                                                                                    }
                                                                                                                    n3 = HoleESP.method25(class_22484);
                                                                                                                }
                                                                                                                try {
                                                                                                                    if (string == null) break block62;
                                                                                                                    if (n3 != 0) break block63;
                                                                                                                }
                                                                                                                catch (class_151 class_1513) {
                                                                                                                    throw HoleESP.a(class_1513);
                                                                                                                }
                                                                                                                int n7 = 2 ^ 3;
                                                                                                                ++n2;
                                                                                                                class_23382 = class_23384.method_10069(5 >> 3, 3 >> 2, 5 >> 2);
                                                                                                            }
                                                                                                            n3 = HoleESP.method25(class_22483) ? 1 : 0;
                                                                                                        }
                                                                                                        try {
                                                                                                            if (string == null) break block64;
                                                                                                            if (n3 != 0) break block65;
                                                                                                        }
                                                                                                        catch (class_151 class_1514) {
                                                                                                            throw HoleESP.a(class_1514);
                                                                                                        }
                                                                                                        int n8 = 4 ^ 5;
                                                                                                        class_23382 = class_23384.method_10069(-1, 2 & 5, 5 >> 3);
                                                                                                    }
                                                                                                    n3 = ++n2;
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        if (string == null) break block66;
                                                                                                        if (n3 == (3 & 5)) break block67;
                                                                                                    }
                                                                                                    catch (class_151 class_1515) {
                                                                                                        throw HoleESP.a(class_1515);
                                                                                                    }
                                                                                                    return null;
                                                                                                }
                                                                                                catch (class_151 class_1516) {
                                                                                                    throw HoleESP.a(class_1516);
                                                                                                }
                                                                                            }
                                                                                            n3 = HoleESP.method25(class_22482) ? 1 : 0;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (string == null) break block68;
                                                                                                if (n3 != 0) break block69;
                                                                                            }
                                                                                            catch (class_151 class_1517) {
                                                                                                throw HoleESP.a(class_1517);
                                                                                            }
                                                                                            return null;
                                                                                        }
                                                                                        catch (class_151 class_1518) {
                                                                                            throw HoleESP.a(class_1518);
                                                                                        }
                                                                                    }
                                                                                    n3 = Globals.mc.field_1687.method_22347(class_23384) ? 1 : 0;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (string == null) break block70;
                                                                                        if (n3 != 0) break block71;
                                                                                    }
                                                                                    catch (class_151 class_1519) {
                                                                                        throw HoleESP.a(class_1519);
                                                                                    }
                                                                                    return null;
                                                                                }
                                                                                catch (class_151 class_15110) {
                                                                                    throw HoleESP.a(class_15110);
                                                                                }
                                                                            }
                                                                            int n3 = 3 ^ 3;
                                                                            n3 = Globals.mc.field_1687.method_22347(class_23384.method_10069(n3, 5 >> 2, n3)) ? 1 : 0;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (string == null) break block72;
                                                                                if (n3 != 0) break block73;
                                                                            }
                                                                            catch (class_151 class_15111) {
                                                                                throw HoleESP.a(class_15111);
                                                                            }
                                                                            return null;
                                                                        }
                                                                        catch (class_151 class_15112) {
                                                                            throw HoleESP.a(class_15112);
                                                                        }
                                                                    }
                                                                    int n3 = 3 ^ 3;
                                                                    n3 = Globals.mc.field_1687.method_22347(class_23384.method_10069(n3, 2, n3)) ? 1 : 0;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (string == null) break block74;
                                                                        if (n3 != 0) break block75;
                                                                    }
                                                                    catch (class_151 class_15113) {
                                                                        throw HoleESP.a(class_15113);
                                                                    }
                                                                    return null;
                                                                }
                                                                catch (class_151 class_15114) {
                                                                    throw HoleESP.a(class_15114);
                                                                }
                                                            }
                                                            n3 = Globals.mc.field_1687.method_22347(class_23382) ? 1 : 0;
                                                        }
                                                        try {
                                                            try {
                                                                if (string == null) break block76;
                                                                if (n3 != 0) {
                                                                }
                                                                break block77;
                                                            }
                                                            catch (class_151 class_15115) {
                                                                throw HoleESP.a(class_15115);
                                                            }
                                                            int n3 = 2 & 5;
                                                            n3 = Globals.mc.field_1687.method_22347(class_23382.method_10069(n3, 4 ^ 5, n3)) ? 1 : 0;
                                                        }
                                                        catch (class_151 class_15116) {
                                                            throw HoleESP.a(class_15116);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (string == null) break block78;
                                                            if (n3 != 0) {
                                                            }
                                                            break block77;
                                                        }
                                                        catch (class_151 class_15117) {
                                                            throw HoleESP.a(class_15117);
                                                        }
                                                        int n3 = 3 & 4;
                                                        n3 = Globals.mc.field_1687.method_22347(class_23382.method_10069(n3, 2, n3)) ? 1 : 0;
                                                    }
                                                    catch (class_151 class_15118) {
                                                        throw HoleESP.a(class_15118);
                                                    }
                                                }
                                                try {
                                                    if (string == null) break block79;
                                                    if (n3 != 0) {
                                                    }
                                                    break block77;
                                                }
                                                catch (class_151 class_15119) {
                                                    throw HoleESP.a(class_15119);
                                                }
                                                int n13 = 3 >> 2;
                                                class_22482 = Globals.mc.field_1687.method_8320(class_23382.method_10069(n13, -1, n13)).method_26204();
                                                class_22486 = Globals.mc.field_1687.method_8320(class_23382.method_10069(3 ^ 3, 3 ^ 3, -1)).method_26204();
                                                class_22485 = Globals.mc.field_1687.method_8320(class_23382.method_10069(5 >> 2, 3 >> 2, 2 & 5)).method_26204();
                                                class_22484 = Globals.mc.field_1687.method_8320(class_23382.method_10069(3 ^ 3, 3 & 4, 3 & 5)).method_26204();
                                                class_22483 = Globals.mc.field_1687.method_8320(class_23382.method_10069(-1, 2 & 5, 3 ^ 3)).method_26204();
                                                n3 = 3 >> 2;
                                            }
                                            n2 = n3;
                                            class_23383 = null;
                                            if (!HoleESP.method25(class_22486)) {
                                                int n14 = 3 & 5;
                                                ++n2;
                                                class_23383 = class_23382.method_10069(2 & 5, 3 ^ 3, -1);
                                            }
                                            try {
                                                n = HoleESP.method25(class_22485);
                                                if (string == null) break block80;
                                                if (n != 0) break block81;
                                            }
                                            catch (class_151 class_15120) {
                                                throw HoleESP.a(class_15120);
                                            }
                                            int n15 = 5 >> 2;
                                            ++n2;
                                            class_23383 = class_23382.method_10069(2 ^ 3, 3 >> 2, 3 >> 2);
                                        }
                                        n = HoleESP.method25(class_22484);
                                    }
                                    try {
                                        if (string == null) break block82;
                                        if (n != 0) break block83;
                                    }
                                    catch (class_151 class_15121) {
                                        throw HoleESP.a(class_15121);
                                    }
                                    int n16 = 5 >> 2;
                                    ++n2;
                                    class_23383 = class_23382.method_10069(3 & 4, 5 >> 3, 3 & 5);
                                }
                                n = HoleESP.method25(class_22483) ? 1 : 0;
                            }
                            try {
                                if (string == null) break block84;
                                if (n != 0) break block85;
                            }
                            catch (class_151 class_15122) {
                                throw HoleESP.a(class_15122);
                            }
                            int n17 = 2 ^ 3;
                            class_23383 = class_23382.method_10069(-1, 2 & 5, 3 >> 2);
                        }
                        n = ++n2;
                    }
                    try {
                        try {
                            if (string == null) break block86;
                            if (n == (2 ^ 3)) {
                            }
                            break block77;
                        }
                        catch (class_151 class_15123) {
                            throw HoleESP.a(class_15123);
                        }
                        n = class_23384.equals(class_23383) ? 1 : 0;
                    }
                    catch (class_151 class_15124) {
                        throw HoleESP.a(class_15124);
                    }
                }
                try {
                    try {
                        if (string == null) break block87;
                        if (n != 0) {
                        }
                        break block77;
                    }
                    catch (class_151 class_15125) {
                        throw HoleESP.a(class_15125);
                    }
                    n = HoleESP.method25(class_22482) ? 1 : 0;
                }
                catch (class_151 class_15126) {
                    throw HoleESP.a(class_15126);
                }
            }
            try {
                if (n != 0) {
                    return class_23382;
                }
            }
            catch (class_151 class_15127) {
                throw HoleESP.a(class_15127);
            }
        }
        return null;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x51C2;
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
                throw new RuntimeException("org/rusherhack/client/impl/HoleESP", exception);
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
            HoleESP.c[n2] = HoleESP.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HoleESP.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/HoleESP" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x27C9;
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
                throw new RuntimeException("org/rusherhack/client/impl/HoleESP", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            HoleESP.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = HoleESP.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/HoleESP" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 36;
            case 1 -> 24;
            case 2 -> 56;
            case 3 -> 7;
            case 4 -> 58;
            case 5 -> 8;
            case 6 -> 41;
            case 7 -> 4;
            case 8 -> 34;
            case 9 -> 43;
            case 10 -> 12;
            case 11 -> 62;
            case 12 -> 9;
            case 13 -> 19;
            case 14 -> 39;
            case 15 -> 54;
            case 16 -> 20;
            case 17 -> 50;
            case 18 -> 10;
            case 19 -> 18;
            case 20 -> 32;
            case 21 -> 47;
            case 22 -> 30;
            case 23 -> 38;
            case 24 -> 15;
            case 25 -> 0;
            case 26 -> 33;
            case 27 -> 42;
            case 28 -> 37;
            case 29 -> 44;
            case 30 -> 46;
            case 31 -> 13;
            case 32 -> 23;
            case 33 -> 22;
            case 34 -> 6;
            case 35 -> 3;
            case 36 -> 55;
            case 37 -> 26;
            case 38 -> 21;
            case 39 -> 16;
            case 40 -> 45;
            case 41 -> 52;
            case 42 -> 57;
            case 43 -> 31;
            case 44 -> 17;
            case 45 -> 28;
            case 46 -> 40;
            case 47 -> 53;
            case 48 -> 51;
            case 49 -> 11;
            case 50 -> 27;
            case 51 -> 61;
            case 52 -> 59;
            case 53 -> 29;
            case 54 -> 25;
            case 55 -> 14;
            case 56 -> 60;
            case 57 -> 48;
            case 58 -> 49;
            case 59 -> 63;
            case 60 -> 5;
            case 61 -> 2;
            case 62 -> 35;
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
        HoleESP.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "$~]s}\u0013$~J/q\u001c>5J1q\t9D\u001ei&";
        objectArray[1] = "-\u0000L0%\f-\u0000[l)\u00037K[r)\u00160:\n-{]";
        objectArray[2] = "\u0011\b\u001dXln\r\u0012\u001f\u0004vz\u001d\u0011T\u0015rr\u001b\u0014\u000eX\u03ad";
        objectArray[3] = Float.TYPE;
        HoleESP.k[3] = "java/lang/Float";
        objectArray[4] = "kh\u00142g\u001au`\u000e}\u0005\u0006r}";
        objectArray[5] = "(\u0001\u0010H\":4\u001b\u0012\u00148.$\u0018Y\u0005<&\"\u001d\u0003H9\"7\u001fY'";
        objectArray[6] = "i\u001f1V(\u0015u\u00053\n2\u0001e\u0006x\u001b5\u0012cC%\u001d.\u0014o\u00031V\u0018\u000fi\u00013\u001943c\u0019\"\u00114\u0007";
        objectArray[7] = "!3\u0011K&M!3\u0006\u0017*B;x\u0006\t*W<\tWVx\u001ck5\t\u00048W\u0010dVVr";
        objectArray[8] = Boolean.TYPE;
        HoleESP.k[8] = "java/lang/Boolean";
        objectArray[9] = "{S<^\u0003j{S+\u0002\u000fea\u0018+\u001c\u000fpfi{A^";
        objectArray[10] = "(V\u001444L4L\u0016h.X$O]y)K\"\n\u0000\u007f2M.J\u00144\u0015\\3P\u001at!";
        objectArray[11] = "5^Yx;Z>QH7ZT5ZLm";
        objectArray[12] = "9lIN!\r9l^\u0012-\u0002#'^\f-\u0017$V\fU}";
        objectArray[13] = "\r\u0015'T\u001cM\u0013\u001d=\u001b{L\u0002\u00060A]J";
        objectArray[14] = Integer.TYPE;
        HoleESP.k[14] = "java/lang/Integer";
        objectArray[15] = ";J\n:p30E\u001bu\u001c0>G\u0019:0";
        objectArray[16] = "VG\\{D\u0000HOF4\f\u0000RE^s\u0005\u001b\u0012vX\u007f\u000e\u001c_G^\u007f";
        objectArray[17] = "kk\u00015\\1wq\u0003iF%grHxA6a7\u0015~Z0mw\u00015`1i{\u0003i}!pm\u000fuI";
        objectArray[18] = "2\u001cQ;(,.\u0006Sg28>\u0005\u0018v608\u0000B;34-\u0002\u0018\u0365";
        objectArray[19] = "!ex?uJ*jip\bR9m`9";
        objectArray[20] = "yi\u001e_G\nes\u001c\u0003]\u001eupW\u0012Y\u0016su\r_T\u000f\u007f5\f\u0005\\\u0013e5.\u001eG\u0013rN\r\u0018Y\f";
        objectArray[21] = "6\n\"\"[\u001b6\n5~W\u0014,A5`W\u0001+0d?\u000e@";
        objectArray[22] = "\u001d|h7S~\u0016syx;~\u0018|j";
        objectArray[23] = "!sKT\u0005Y=iI\b\u001fM-j\u0002\u0019\u001bE+oXT\u0016\\'/k\u0016\u0018N/m_";
        objectArray[24] = "c^Nc\u001a'~K\u0016A[*fM";
        objectArray[25] = "i\u001b.x{&u\u0001,$a2e\u0002g5e:c\u0007=x`>v\u0005g\u0122";
        objectArray[26] = "5Y\u0004U\u0004r\u001c`\u0018O\u0006.\u0006t\bLM?\u0001g\u000e\t\u00109\u001aa\u0002I\u0004r=p\u001fS\n2\t.";
        objectArray[27] = Void.TYPE;
        HoleESP.k[27] = "java/lang/Void";
        objectArray[28] = "\ts1\u0006an\u0017{+I\u0000y\tw$\u0013<";
        objectArray[29] = "K6\u000b\u001aB/W,\tFX;G/BW\\3A*\u0018\u001aQ*Mj\u0019@Y6Wj%@U7q0\u0005XC";
        objectArray[30] = "\f\u001a\u0001(8;\u0010\u0000\u0003t\"/\u0000\u0003He&'\u0006\u0006\u0012(+>\nF\u0015c>:\n\u0006\u0001(\t!\u000f\u0007\u0014U/:\u0017\u0001\ba";
        objectArray[31] = "*\u001cU%4\u00144\u0014Oj|\u0014.\u001eW-u\u000fn?L+v\u0004!\u0013p1j\u0011,\u0014F6";
        objectArray[32] = "Zk)R.\u001eFq+\u000e4\nVr`\u001f3\u0019P7=\u0019(\u001f\\w)R\u0019\u0005@t\u001d\u0019(\u001f\\w)";
        objectArray[33] = "hcb(v\u0011ty`tl\u0005dz+eh\rb\u007fq(e\u0014n?cce\u0010rc`(i\u000bcdic*)hupja";
        objectArray[34] = "{\rp~\t\u0000R4ld\u000b\\H |g@MO3z\"\u001dKT5vb\t\u0000s$kx\u0007@Gz";
        objectArray[35] = "R_\f\u0015P\u0015NE\u000eIJ\u0001^FEXN\tXC\u001f\u0015C\u0010T\u0003\r^C\u0014H_\u000e\u0015O\u000fYX\u0007^\f-RI\u001eWG#\\Y\u000e\\M\u0012D";
        objectArray[36] = "\r>-\nM=\u0011$/VW)\u0001'dGP:\u0007b$KK!\u0004%)EK!\r\"dPF8\u0007b\u0004KK!\u0004%)EK!\r\"";
        objectArray[37] = "^6m?MtB,ocW`R/$rPsTj\u007feVmBjI~SnC\u0011~xSr";
        objectArray[38] = "VK&Tp6VK1\b|9L\u00001\u0016|,KqdI%";
        objectArray[39] = "]\u0018?]K1]\u0018(\u0001G>GS(\u001fG+@\"yE\u001eh";
        objectArray[40] = "}Q\u0014`3U}Q\u0003<?Zg\u001a\u0003\"?O`kR|j\u0004";
        objectArray[41] = "\u000f\n&a\u0007j\u0013\u0010$=\u001d~\u0003\u0013o,\u0019v\u0005\u00165a7";
        objectArray[42] = "+\u0012Pr\"X7\bR.8L'\u000b\u0019?<D!\u000eCr1]-NE9>I!\u0012\u0019\u0015\u0002H*\u0004R.5_w$";
        objectArray[43] = "a^\"W\n\u0007a^5\u000b\u0006\b{\u00155\u0015\u0006\u001d|ddJR^+X:\u0018\u0014\u001dP\teLV";
        objectArray[44] = "\r]cQ\tf\r]t\r\u0005i\u0017\u0016t\u0013\u0005|\u0010g#IT;";
        objectArray[45] = "\nkA#A0\nkV\u007fM?\u0010 VaM*\u0017Q\u0007>\u0014";
        objectArray[46] = "2n;/uc2n,syl(%,myy/T}7-";
        objectArray[47] = Double.TYPE;
        HoleESP.k[47] = "java/lang/Double";
        objectArray[48] = ".:A>Pz2 CbJn\"#\bsNf$&R>\u051c";
        objectArray[49] = "W7V\u000b_1a\u0012V\u000bHmm\u001dL@Hsm\bK1\u0019,?C\u0003";
        objectArray[50] = "\u0006Wb\u001ce\u001e\u001aM`@\u007f\n\nN+Q{\u0002\fKq\u001cv\u001b\u0000\u000b`Dr\u0005\u001dV+@r\u0005\r@w\u001cR\u001d\fKq`r\u0005\r@w\u0001S";
        objectArray[51] = "35w;\u0005N35`g\tA)~`y\tT.\u000f2#]\u0010";
        objectArray[52] = "\u0012yz\u0004OP\u0012ymXC_\b2mFCJ\u000fC<\u001e\u0011";
        objectArray[53] = "[<Z<3&[<M`?)AwM~?<F\u0006\u001a'fx";
        objectArray[54] = "(M1\u001b|K(M&GpD2\u0006&YpQ5ww\u0000(";
        objectArray[55] = "a?\u0011eIP}%\u00139SDm&X(WLk#\u0002eRH~!X\u0006";
        objectArray[56] = "@ny`k<@nn<g3Z%n\"g&]T?{0d";
        objectArray[57] = "Va1,$\u0010J{3p>\u0004Zxxa:\f\\}\",?\bI\u007fxp3\u000b]v$,\u039d";
        objectArray[58] = "\u0017\u0003iE0D\u0017\u0003~\u0019<K\rH~\u0007<^\n9/Yi\u001b";
        objectArray[59] = ")SfT5d5Id\b/p%J/\u0019+x#OuT&a/\u000fS\u000f4y#SI\u001b$z\u0007qH";
        objectArray[60] = "Rv7(\u001d2Nl5t\u0007&^o~e\u0003.Xj$(\u000e7T*#\u007f\u001c3Xi~O=\"Qe$o\u0000)pe>g\b\"O";
        objectArray[61] = "P\b3xZlP\b$$VcJC$:VvM2vd\u000e2";
        objectArray[62] = "\u0007\u0011j3l\u0002\f\u001e{|\u000b\u0000\u0019\u0015{70";
        objectArray[63] = "!|Jnp\u001cT\\AaaS5RJje\tA";
        objectArray[64] = "S]OkNOW\n\u0013c\u0013!\u0006\u001b\u001fr'\\\u0003\rv}EYQ^\u0004p\u0002\u001a\u0010a\u00066\u0006\u001aU\u0013\u000bqE[j\u0011MuE\u001e\u0018\u001c\n6\u0004![\u0018La\u001c\u001b[\u000bIu~QQ\u0019M2\f\\\u0016Z\f\r\u000e\u001a\u0012ZI\u007f\u0003]Q\u001bv}EYQ^\u0004p\u0002\u001a\u0010aGtDM\b[GgAYj\u0011MuE\u001e\u0018\u001c\n6\u0004!\u001aZ\u000e6AS\u0017\u001dMw~QQ\u0019M2\f\\\u0016Z\f\rOXP\r\u00147OKU\u0019v}EYQ^\u0004p\u0002\u001a\u0010a\u00066\u0006\u001aU\u0013\u000bqE[j\u0011MuE\u001e\u0018\u001c\n6\u0004![\u0018La\u001c\u001b[\u000bIu~C\u0000\u0007\u00133\u0011F\u0004YH\r";
        objectArray[65] = "9oAt(uxlJeRCBp\nm#m)b\u00163\"\u001fx-\u0015v*x} \u0010qR";
        objectArray[66] = "\u000f\u001axpn\u001f^\u0016blT\u001c\\\u001cIp>.]\fnl2\u001aKpu0oEH\rm09O0\u0012xk1K_\u0017|5ju";
        objectArray[67] = "oO3\bj\u000e{\b>K\u000e\u0007s\u001d;\u0019YP+HbL\u000e\u0014-\u001c\"\u0011i\u0000j\u0011a";
        objectArray[68] = "\u0002\\FtGG\u0019@Q~}K\u0012YCs\u0011yE\u001e\u001b%F.\u0001\\Su\u0013\u0016\u0005LS-}\u0013\u0001\u001aRq\rO\u0002\u001c^\u0014";
        objectArray[69] = ":NZ\u0017X3~M\u0012\u001d\"<\u0006EZ\u001bLo=J[\u0003OU6\u0004U\u000b\u0018n9\u0005M\b\"";
        objectArray[70] = "\u0012J)\"\u0018|\u0006\r$a|u\u000e\u0018!3+\"VMyo|fP\u00198;\u001br\u0017\u0014{";
        objectArray[71] = "o\u0011#W\u0019,rPb\u001d$#a\u0011\u0001\u0004@1a7\u0010'$}uW3\u000f\u001e}fR'm";
        objectArray[72] = "Jq\u0005\t{\u000b\u000erM\u0003\u0001\u0235v:O\u0003:R\u00047\b@{m\u0006q\f@>\u001f\u000b6O\u0001\u0001\u001dM2ODs\u0010\nq\u000e{qV\u000eqK\t|\u0011M0t\u000b:\u0015Mu\u0006\u0006}V\fJ\u0004@yVI8\t\u0007:\u0017v{\rAm\u000fL{\u001eDym\u0014 \u0012\u001e?\u0002\u0011$LE\u0001";
        objectArray[73] = "9r\u001b?7o}qS5M\u04b7\u0005,\r7pc8(\r#!";
        objectArray[74] = "7\u0014m\u0015\u000e\u0017.\n\u007f\u00046\u0214GU}\u0000_A+\b-\n[-z\u0012.\u001bS]&\u0011(\u00176\\~\tq\u000eWN>\u0017ij";
        objectArray[75] = "/dUFh':s\u0007\u0017\u0001s!x\u000eEh\u007f\u0018v\u000eUl\u0019{aUYdi'bSU\u0001";
        objectArray[76] = "b6\bx_{&5@r%\u0100^n\u0005v\u001f >sD7U";
        objectArray[77] = "I*\\*`vZ3\u001e.YmK3\n7!xK7\n'(\u0011\u0000#V ;+\u00000S4Y H`\u0000.c [e\u0014Lhh\u000b6\u000evh{\u000e\"l";
        objectArray[78] = "\u000e)w >\u0015\u0019-b=W\u000f\u00112|\";=Fr!|jjE\"v,;\u0006\u0018r|(W";
        objectArray[79] = "u\u0017'E\u0010\u0014<\u0007.F/\u0002#\u001b$GB9 ~)CQ\u001f)\u0018\"\t\u0016GNC=\u0006^\u001d>\u001f>\u0000Rx";
        objectArray[80] = "\bfe~X(N2%3XQT3%bC=fde3\u0019j13)`U#Z!5>TQ\bfe~X(N2%3XQ";
        objectArray[81] = "\fTR0\f\bQ\u0004X4`\u0001XDX>\f3\f\u0000\u0002g[d\u0004A\u00025\u0002^\u0004R\u0007!`";
        objectArray[82] = "jF\u0012Au2#\u001b\u001b\u001d\u001b'u\u00034Og2y\u000f*Zr#{\u007fH\u001f \"}\u0015\u0012\\|7e\u007f";
        objectArray[83] = "Q\u00196`o\rD\u000ed1\u0006MQ\u0006tcA]8_w1wVH\u0003t7{3Q\u00196`o\rD\u000ed1\u0006";
        objectArray[84] = "]Le\u0014\rg]\\\u007f\u000b<:[^z$[&!G>\u0016\u0007iSJyUFVQ\f}U\u0003$\\K>\u0014<&\u001aO>QN+]\f\u007fnLmY\f:\u001cA*\u001aM\u0005\u001e\u0007.\u001a\bw\u0013@m[7uUDm\u001eEx\u0012\u0007,!\n{QM3QVxWAV\u001cI:\u001fY&@J<\u0013<gX\ri\f\u0006gK\b}n^<GR;\u0001[8\u0019\t\u0005";
        objectArray[85] = "w$bUw!>4kVH&++z@)+7M6\u0017\"})$~\u0017t'Lpx\u00169(<,{\u00105M";
        objectArray[86] = "?bC}4\u0001gbTr1;c6FmlWQb\u00022;;x\"Jle\u0003|2J4\u000bEw0D|y_6a]\r";
        objectArray[87] = "JV\u001d9K'\u0012\b[7v(\u001aJ\u0001.\u001a\u001aL\rYxFMFO[%\u0014wF\\^1vp\u0017J\u0011t\u001c(I\f\u001fI";
        objectArray[88] = "V*O[>0[4\u0013\u001aQ\u000ep\u001fcm\r\u00029?TJ!$B2J\u0016`";
        objectArray[89] = "\u0017\u0007y\b5z\u0016B{Q5\u0019d=|\u0003 pBQ!S*t.\u0004\u007fS-fM\u0005:Qtf.";
        objectArray[90] = "cc\u0002\u0014\u007f77r\u0018SE!hx\u0007\u00049Occ\u0002\u0014\u007f77r\u0018SEv0r[\r<sub\u0012\u001cE#nb\u001bW=w\u007fx\\m";
        objectArray[91] = "\u001c%>\fT\nX&v\u0006.\u03e2 us\u0007_\n^ (\u000fD";
        objectArray[92] = "*p?1\u0001]w 55mT~`5?\u0001f*$mgQ1*p?1\u0001]w 55m";
        objectArray[93] = "$Ml0dr`N$:\u001e\u00d9\u0018Mt&b+t\u0004d/a";
        objectArray[94] = "XLDavu\u000bO\u000fqJyX\u000b0m6wI\u0016\u0010pJ-\\\u0013\u00014&dL\u001a\u0002\u000b";
        objectArray[95] = "u,7\n\u0001-c(9\tmwbl)\u0000\u0001E5.s_Q\u0012ul2\f\\+`()\bm";
        objectArray[96] = ".!U~M\u007fj\"\u001dt7\u01ed\u0012!MhK&~h]aH";
        objectArray[97] = "pg6\tsL<{w_N[,opb~\u0003+/i\u000b6\u0003}u\f";
        objectArray[98] = "0\u0017T\"-dt\u0014\u001c(W\u04c6\f\u0017L4+=`^\\=(";
        objectArray[99] = "0i2\u001f+pm98\u001bGydy8\u0011+K0=`F{\u001c0i2\u001f+pm98\u001bG";
        objectArray[100] = "*u^\u0010.\u0015>!K\u0018\\\u0013!![\t \u00046\u0015W\u000e \b*!Ar;Tw~B\u000f#T!t:\u00106\u000f)pU\u00152QrN";
        objectArray[101] = "?\u000f[KM4{\f\u0013A7\u0139\u0003\bL\bXn~LREM";
        objectArray[102] = "\u0001_l\rA\u0016MC-[|\u0007Y\\\u0010\u000b\f\u001b0\u001a(Y\r\u0002@F+_\u0001g";
        objectArray[103] = "x?\bT)z1/\u0001W\u0016}';\u0005R\u0016t)0\t\u0016yq-nR(";
        objectArray[104] = "U:vt\u001f\u0005U*lk.XS(iDID)xzdGXE%*nC4\u0014?)\u007fKDH</s.\tW~gk^UTxk\u000e\u001fM\u0013-t4\u001f^\u00169\u0016lDRL\u007fyi@\f\u0017A";
        objectArray[105] = "r\f\"aYar\u001c8~h<t\u001e=@\b9v\u001aBe\u0019;p\u00060\u007fXjiw2 \u0010k1\u0005?gS*\u000e\u0007ycSo|\n> \u0012P~L: W\"s\u000byahmpH3~\u00181sN?\u001bU.1\u0006'k\t-7\nB*\u0011jb\u0015x*\u0002ovw q\u000e50\u0018%uPn\u000e";
        objectArray[106] = ">U).G73Kuo(\u0016\u001ccH1R-!@3<Lq`";
        objectArray[107] = "\u0017-_d'\rS.\u0017n]\u04c6+uRjgVKh\u0013+-";
        objectArray[108] = ")b\u001eQ@*maV[:\u025f\u0015#\u0013XQ},6WCUL('PR_<t$V^:";
        objectArray[109] = "~ T}RB:#\u001cw(\u0509B\"IeAH.\u007f\u0019oE${wOfDH&'Eb(";
        objectArray[110] = "\u0012T)t\u0018.\u0016\u0003u|E@\u04f3h).\u0011&\u001b\u0006-yM.F";
        objectArray[111] = "lo&\t\u001e>h}'\bw<x}?\u000f\u001b\u000e%:ePw`yk6\u0004\u001b=)a2h\rekl3W\u001baeo_";
        objectArray[112] = "\u0019\u0015t\u0015 \u0006DE~\u0011L\u000fM\u0005~\u001b =\u0019A&B}j\u0011\u0000$\u0010.P\u0011\u0013!\u0004L[YCr\u001ev[JFf|}\u0013\u001a\u0015|F}\u0000\u001f\u0001\u001eE \u0000I\u0015r\u0018p\nMy";
        objectArray[113] = "(\u0013\u0003lwq:\u0004\rgHs/\r\u001d`\u000fcFSPb1u!V]g6\r(\u0013\u0003lwq:\u0004\rgH";
        objectArray[114] = "\u0001\u0003\u0002\u0003R;\u001bBS\u001a#,\u0012\u000e\t\u001aO\u001eFKQ@#4@\u001e\u0014\u0019D \u0007\u0013W}Sr\u0007IV\u000f^5D\bi";
        objectArray[115] = "o'w1,\u007f+$?;V\u0420Sw::'\u007f-\"a2<";
        objectArray[116] = "\n\u001e0\u0002Lt\n\u000e*\u001d}/\u001b\n1\u001e}|O^:\u001d\u0017&\f\u0002/\u0005}'\u001c\u00035F\u0012\"\u0018]nx";
        objectArray[117] = "b\u001d.]\u0005V+\r'^:S5\u0018J\u0011\u0004Pi\u0011#Y\u0004\u00063tw_\u0005K<\u0004+\\\u0003GY";
        objectArray[118] = "Kk>\f})J.<U}J8\u001cN1E\u00011Q;Q>-\r2:\u0014<t\r";
        objectArray[119] = "\u001c(9F\u0016\u0012Jd6II)JxzyFMLigDMlLsoLFS%,;[\u0015\u0011I%{B\u001aS%";
        objectArray[120] = "T]c2\u0011LBYm1}\u0016C\u001d}8\u0011$\u0014_'f@s\u0013\u001f\".\u0018\u0003O\u001c$\"}";
        objectArray[121] = "D1\u0013l\u0017r@#\u0012m~pP#\nj\u0012B\u0007eQ1A\u0015\u00043\u0000d\u0012yYc\n`~(C`\u001bh\u000et@f\u0017\r";
        objectArray[122] = "\u0004\u0001JoB\u0007W\u0002\u0001\u007f~\u000b\u0004F(}\u001e\t\u0013Wsh\u000e\u0006\u0018H\u0018z\u0012X\u0019:I5\u0011\u001d\u0011]L8\u0014\u001ai\u0001\u001aa\u0002[\u0005H\nh\u0001d";
        objectArray[123] = "\u0015o\u000fhNPQlGb4\u046c)h\u0018+[\nT,\u0006fN";
        objectArray[124] = "%z\u0002\u001dV*bgX\u001a't]r\u0005\u0017^b%&\u0014\r\u0019X1\u007f\u0004\u000e\u001d en\u001eI'";
        objectArray[125] = "))e\u0013\t\u0015:0'\u00170\u000e+03\u000eH\u001b+43\u001eAr>#4\u0005_\t3=hD0C(c9\u0017\nC;f-u_\b0):\u000eR\u0016lhU";
        objectArray[126] = "\u0011\t>\u0002\u0013\u0003U\nv\bi\u026e-Q3\fSXMLrM\u0019";
        objectArray[127] = "\u0013#Wj0BNs]n\\KG3]d0y\u0013w\u0007=`.\u001b6\u0007o>\u0014\u001b%\u0002{\\";
        objectArray[128] = "z\u001a\u00053\u001ezw\u0004YrqJD)\"C\u001e{t\u0010\u000b8\u0013e(Q";
        objectArray[129] = "\u001d,r\u007f\"\r\u0000m35\u001f\u0002\u0013,P,{\u0010\u0013Pa?~\u001d\u0011+l!\"\\~";
        objectArray[130] = "P>3XP+^2p?O\u007fC8nS}(\u0003e0\u0002*+S2`SFv\u00038d?";
        objectArray[131] = "\u0018^8M&\u0001B\u0007+A\u0018(!\u0000%Uq\rM]u_ua\u001b\t&F`\u0006\u001e\u0004#A\u0018ZH]5\u0000t\u0013XT6?";
        objectArray[132] = "\u0011|\u0007Pf\u0015U\u007fOZ\u001c\u04e8-{\u0010\u0013sOP?\u000e^f";
        objectArray[133] = ")\u0005#-swtU))\u001f~}\u0015)#sL*Tt|$\u001b-\t54\"quWs:\u001f";
        objectArray[134] = "3.<\u0013\u0013zn~6\u0017\u007f{s??\u001e\u0004\u0016:|<J\u001a\u007fr|j\u0010\u007f+t}'\u001f\u000fww{+z";
        objectArray[135] = ":U \u001b(^:E:\u0004\u0019\u0002 B@\u0003s\t#\u0010/\u0006wWx.";
        objectArray[136] = "V\fR\t\u0012W\nZ\u000eE\u000fm\u0011Z\u000bJ\u001a*\u00013^NM\u0001\r\t^]H\u0015o\nP\nI\bUV\u0006V\u0005\u0015o";
        objectArray[137] = "5/r\u00034bl}\u007f\u0005\n(V~a\u000es>.*p\u00144\u0004:s`\u00170|nbzP\n";
        objectArray[138] = "\u007f:\u0018\\]n.6\u0002@gk-,,H\u0003y-PB\u001f\r4%9\n\u001f[n@";
        objectArray[139] = "2\bW\u001bB\u0006(I\u0006\u00023\u0011!\u0005\\\u0002_#uA\r[3\u0004w\u0001\u0007ZA\t0BFeCO4B\u0003\u0017N\bw\u0003<\u0015\b\fwFN\u0018OO6yB\u0014X\n=\u000bXU\t\u0013L";
        objectArray[140] = "i\bh\u0005g\u0004 \u0018a\u0006X\u00133\u0013ayi\u0011h\rnCi\u0002m\u0019\f";
        objectArray[141] = "\u0010+3FF-T({L<\u03b2,-\"HLvFu|\u000eBK\u001dixX^q\u001dz}L<";
        objectArray[142] = "<+\b<seh![,\fwc\"\u0001)[ <\u007fZEuw{.\f\"qez/";
        objectArray[143] = "\f<\u0007\u0015pfE,\u000e\u0016OkK8\u0019\u00003mMUR\u0011ua\n$\u001e\r477";
        objectArray[144] = "N2k$\u0006OHv7);@W5d&@-\u001evgr^DVv1(;\u0010Pw|'KLSqpB";
        objectArray[145] = "\u007f?\u0004z5\u007fr!X;ZKJ\b(LZkj$\u0015e!ftxT";
        objectArray[146] = "S\u001a\u0004uF\u0018\u001aG\r)(\rL_=\u007fN\u000eLY\nh(\u001eZC\u001d#\u0019\u001eJY\u0002\u0012";
        objectArray[147] = "2BeVP{vA-\\*\u02a2\u000eEr\u0015E!s\u0001lXP";
        objectArray[148] = "7\u0012\u00191Z's\u0011Q; \u0227\u000bBT:Q'u\u0017\u000f2J";
        objectArray[149] = "ON\u007fxv\u001a\u000bM7r\f\u03e8s\u001e2s}\u001a\rKi{f";
        objectArray[150] = "J\ndG}gN\u001ad\u001f\u0013:Y\u000ftA\u007f\b\u000fK,\u001a#_\rK(Zo&K\u001fh\u0017o_DHl\u001d,-I\u000f/\\\u0013/\u000f\u000b/\u0019a\"HHn&cdLH+Tn#\u000f\t\u0014Xj/U\u001d,\\z/\rs";
        objectArray[151] = "\u0013]}j\u00014\u0001Jsa>&\u0019@ww`!\u0019Zs\u000b\u0004x\u0012^fl\u0001u\u0017Y\u001e";
        objectArray[152] = "xP9ef\f \u000e?,t2.\u0007;\u000fpH \f(T`S!\u0013},4B;TG";
        objectArray[153] = "V\u001c|ARl\u0012\u001f4K(\u04ffj\u001cdWT5\u0006Ut^W";
        objectArray[154] = "x\u0002Fud)~F\u001axY\u0001_$|T\u001cKx\u0002Fud)~F\u001ax";
        objectArray[155] = "G\u0005\u0010_J\u000bY\f\u0019\u0003{\u0011H\u0007\bX\u0001\u0006c\u0019\u0013\u007f\u0006\u000fA~E\u0007\u0011[@\u0017\r\u0007G\u0001%NKSK\u000eL\u0006K\u0005\u0011k";
        objectArray[156] = "A?M`\u000fU\u0005<\u0005ju\u0170}=Px\u001c_\u0011`\u0000r\u00183@z\u0003c\u0010C\u001cy\u0005ou";
        objectArray[157] = "\u000e{<^\n+S+6Zf\"Zk6P\n\u0010\u000e/l\t^G\u0006nl[\u0004}\u0006}iOf";
        objectArray[158] = "YxB7Qx\u001d{\n=+\u03b9e\u007fUtD\"\u0018;K9Q";
        objectArray[159] = "v=O\u00191x\"7\u001c\tNj)4F\f\u0019=wc\u001e`!br>XY/n1";
        objectArray[160] = "o;|\u0018korz=RVta;^C-nf&dC*~\f#~\u00120ou cNg\u000fo;|\u0018korz=RV";
        objectArray[161] = "\rQh7\u0000n\u001aU}*i|\u0006Kj6\u0012\u0011O\bib\fx\u0007\b?8i,\u0001\tr7\u0019p\u0002\u000f~R";
        objectArray[162] = "Q5)T\u001eQ\u00026bD\"]QrU_Dc<?i\u0004NP\u0006?z\u0001Z2";
        objectArray[163] = "L<\u0012et\u000f\b?Zo\u000e\u0209pd\u001fk4T\u0010y^*~";
        objectArray[164] = "o51,_\u001ax1$16\u0000p.:.Z2 nev6\\',k#\b\u0004y*\"16";
        objectArray[165] = "Z\u001aL%\u0015B\u001e\u0019\u0004/o\u04fafBA+U\u0019\u0006_\u0000j\u001f";
        objectArray[166] = "Z<\u001c\rkcW\"@L\u0004Ix\u00029:[\u0018Z<\u001c\rkcW\"@L";
        objectArray[167] = "X'[XkE\\p\u0007P6+\u01a3\u001b\u001fG>K[r\u0004[)Aa";
        objectArray[168] = "xCv.gm8\u0006+1m\u0003/\u001ew(zTxG'p.\u0003;\u0003a'':.Gz#";
        objectArray[169] = "\u001c&\u001aTQ\u001f\u0003rD\u0015=z6\n9gg \u001c&\u001aTQ\u001f\u0003rD\u0015";
        objectArray[170] = ",{J\u0015Uo(kJM;2?~Z\u0013W\u0000c3\u0003tE.\"cTLA>\";:\nB'3l\u0002\u000eR'k\u0002";
        objectArray[171] = " p\u0014nQ>ds\\d+\u016d\u001c YeZ>bu\u0002mA";
        objectArray[172] = "U\f4>/\u000eX\u0012h\u007f@\u001aW\n\u000f\u0001\nu\u000b\u000fo\"\"O\u000b\u001cj6@";
        objectArray[173] = "\u001ab\u000e-[0\t;\u001av$\u054eqo\u0002&];\t;\u0013<\u001a\u0001";
        objectArray[174] = "}\u0000^<d\u001f9\u0003\u00166\u001e\u01b8AP\u00137o\u001f?\u0005H?t";
        objectArray[175] = "\u000erv+Yb\u0000~5LF6\u001dt+ tf^/}L\u001ae\u001dtr#D4\u001aj!L\u0019k\u000em4+\u001cf\u000bjL";
        objectArray[176] = "v?}x\u0016e6z g\u001c\u000b!b|~\u000b\\~2!%gq3xz+^dwc~";
        objectArray[177] = "&\u0004*x+mb\u0007brQ\u04d2\u001a\u00067`8gv[gj<\u000b'Ad{4{{BbwQ";
        objectArray[178] = "q!\u000f\u0000\u0018dq1\u0015\u001f).`&+\u001bO8R;\u0003\u0006IU7j\u0000\u0003Q22g\u0005\u0004)7g<\nDF2cbQz";
        objectArray[179] = "5AXp'`9\u0012E{\u001781\"\u0019mz$%^Mg)4";
        Object[] objectArray2 = objectArray;
        objectArray[180] = "M\u00194>MkDY-1\u000f\u0007\u0015_\u0002z\u0014j\u0012HLl\u0014g\r\u001e48\u0005}J$q~Jv\u0011T-}Lzt";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = HoleESP.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                HoleESP.j[n] = clazz = Class.forName(k[n]);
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
        Field field = HoleESP.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = HoleESP.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = HoleESP.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = HoleESP.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HoleESP.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HoleESP.o(clazz3, string2, clazz2)) != null) {
                    HoleESP.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HoleESP.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HoleESP.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HoleESP.D(830287081082171L, 0L);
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
        Method method = HoleESP.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = HoleESP.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = HoleESP.C(l, l2);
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
                clazz3 = HoleESP.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HoleESP.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HoleESP.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        HoleESP.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HoleESP.D(830287081082171L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HoleESP.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HoleESP.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HoleESP.D(830287081082171L, 0L);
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
            if (c == 'g' || c == '\u00a4' || c == '\u00ce' || c == '\u00b5') {
                field = HoleESP.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = HoleESP.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = HoleESP.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/HoleESP" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(HoleESP.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HoleESP.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(HoleESP.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

