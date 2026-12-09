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
import java.util.HashSet;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_151;
import net.minecraft.class_1747;
import net.minecraft.class_1779;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import net.minecraft.class_239;
import net.minecraft.class_7923;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinMinecraft;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.RusherhackImpl5;
import org.rusherhack.client.impl.JsonConfigurationImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$160;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class FastUse
extends ToggleableModule {
    private final Timer decrypt2;
    private final BooleanSetting invoke65;
    private final NumberSetting<Integer> r;
    private final BooleanSetting field255;
    public static final HashSet<class_2248> method25;
    private final ItemListSetting field427;
    private boolean decrypt5;
    private final BindSetting string58;
    private final BooleanSetting field344;
    private int field343;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    @Override
    public String getMetadata() {
        FastUse module_150758;
        block5: {
            block6: {
                long l = a ^ 0x3D025F74477FL;
                int n = AutoEat.string85();
                try {
                    try {
                        module_150758 = this;
                        if (n == 0) break block5;
                        if (((Boolean)module_150758.field255.getValue()).booleanValue()) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw FastUse.a(class_1512);
                    }
                    return String.valueOf((int)FastUse.d("\u00e3", (Object)FastUse.d("Q", (long)2341854621013072796L, (long)l), (boolean)(3 >> 1), (3 ^ 3) != 0, (long)2340352805758098331L, (long)l));
                }
                catch (class_151 class_1513) {
                    throw FastUse.a(class_1513);
                }
            }
            module_150758 = this;
        }
        return super.getMetadata();
    }

    @Subscribe
    private void method9(EventUpdate object) {
        block15: {
            IMixinMinecraft iMixinMinecraft;
            block16: {
                int n;
                block14: {
                    Object object2;
                    long l = a ^ 0x6DDBB11846C0L;
                    int n2 = AutoEat.invoke21();
                    FastUse module_150758 = object2;
                    object2 = object;
                    object = module_150758;
                    try {
                        if (Globals.mc.field_1724 == null) {
                            return;
                        }
                    }
                    catch (class_151 class_1512) {
                        throw FastUse.a(class_1512);
                    }
                    try {
                        try {
                            try {
                                n = ((FastUse)object).field551();
                                if (n2 != 0) break block14;
                                if (n != 0) {
                                }
                                break block15;
                            }
                            catch (class_151 class_1513) {
                                throw FastUse.a(class_1513);
                            }
                            iMixinMinecraft = (IMixinMinecraft)((Object)Globals.mc);
                            if (n2 == 0) {
                            }
                            break block16;
                        }
                        catch (class_151 class_1514) {
                            throw FastUse.a(class_1514);
                        }
                        n = iMixinMinecraft.getRightClickDelay();
                    }
                    catch (class_151 class_1515) {
                        throw FastUse.a(class_1515);
                    }
                }
                try {
                    if (n > (Integer)((FastUse)object).r.getValue()) {
                        iMixinMinecraft = (IMixinMinecraft)((Object)Globals.mc);
                    }
                    break block15;
                }
                catch (class_151 class_1516) {
                    throw FastUse.a(class_1516);
                }
            }
            iMixinMinecraft.setRightClickDelay((Integer)((FastUse)object).r.getValue());
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private boolean field551() {
        int n;
        block40: {
            int n2;
            class_1268[] class_1268Array;
            FastUse module_150758;
            Object object;
            int n3;
            block37: {
                int n4;
                block39: {
                    class_239 class_2392;
                    block38: {
                        block36: {
                            long l = a ^ 0xB25CAC8B391L;
                            n3 = AutoEat.string85();
                            module_150758 = object;
                            try {
                                try {
                                    class_2392 = Globals.mc.field_1765;
                                    if (n3 == 0) break block36;
                                    if (class_2392 != null) {
                                    }
                                    break block37;
                                }
                                catch (class_151 class_1512) {
                                    throw FastUse.a(class_1512);
                                }
                                class_2392 = Globals.mc.field_1765;
                            }
                            catch (class_151 class_1513) {
                                throw FastUse.a(class_1513);
                            }
                        }
                        try {
                            try {
                                if (n3 == 0) break block38;
                                if (class_2392.method_17783() == class_239.class_240.field_1332) {
                                }
                                break block37;
                            }
                            catch (class_151 class_1514) {
                                throw FastUse.a(class_1514);
                            }
                            class_2392 = Globals.mc.field_1765;
                        }
                        catch (class_151 class_1515) {
                            throw FastUse.a(class_1515);
                        }
                    }
                    class_1268Array = (class_1268[])class_2392;
                    try {
                        try {
                            n4 = method25.contains(Globals.mc.field_1687.method_8320(class_1268Array.method_17777()).method_26204());
                            if (n3 == 0) break block39;
                            if (n4 == 0) break block37;
                        }
                        catch (class_151 class_1516) {
                            throw FastUse.a(class_1516);
                        }
                        n4 = 3 >> 2;
                    }
                    catch (class_151 class_1517) {
                        throw FastUse.a(class_1517);
                    }
                }
                return n4 != 0;
            }
            class_1268Array = class_1268.values();
            int n5 = class_1268Array.length;
            n = n2 = 5 >> 3;
            while (n < n5) {
                block43: {
                    block41: {
                        block42: {
                            object = class_1268Array[n2];
                            object = Globals.mc.field_1724.method_5998((class_1268)((Object)object)).method_7909();
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                n = ((Boolean)module_150758.field255.getValue()).booleanValue();
                                                if (n3 == 0) break block40;
                                                if (n3 == 0) break block41;
                                            }
                                            catch (class_151 class_1518) {
                                                throw FastUse.a(class_1518);
                                            }
                                            if (n == 0) break block42;
                                        }
                                        catch (class_151 class_1519) {
                                            throw FastUse.a(class_1519);
                                        }
                                        n = object instanceof class_1779;
                                        if (n3 == 0) break block41;
                                    }
                                    catch (class_151 class_15110) {
                                        throw FastUse.a(class_15110);
                                    }
                                    if (n != 0) {
                                    }
                                    break block42;
                                }
                                catch (class_151 class_15111) {
                                    throw FastUse.a(class_15111);
                                }
                                return (4 ^ 5) != 0;
                            }
                            catch (class_151 class_15112) {
                                throw FastUse.a(class_15112);
                            }
                        }
                        n = object instanceof class_1747;
                    }
                    try {
                        try {
                            try {
                                try {
                                    if (n3 == 0) continue;
                                    if (n == 0) {
                                    }
                                    break block43;
                                }
                                catch (class_151 class_15113) {
                                    throw FastUse.a(class_15113);
                                }
                                n = module_150758.field427.contains(object) ? 1 : 0;
                                if (n3 == 0) continue;
                            }
                            catch (class_151 class_15114) {
                                throw FastUse.a(class_15114);
                            }
                            if (n != 0) {
                            }
                            break block43;
                        }
                        catch (class_151 class_15115) {
                            throw FastUse.a(class_15115);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (class_151 class_15116) {
                        throw FastUse.a(class_15116);
                    }
                }
                n = ++n2;
            }
            n = 0;
        }
        return n != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field215(EventPlayerUpdate eventPlayerUpdate) {
        int n;
        FastUse module_150758;
        block112: {
            int n2;
            block110: {
                block106: {
                    int n3;
                    block107: {
                        long l;
                        block108: {
                            int n4;
                            block102: {
                                block103: {
                                    block104: {
                                        int n5;
                                        block105: {
                                            block98: {
                                                block99: {
                                                    int n6;
                                                    block100: {
                                                        int n7;
                                                        block101: {
                                                            int n8;
                                                            block95: {
                                                                block97: {
                                                                    int n9;
                                                                    block93: {
                                                                        block94: {
                                                                            block88: {
                                                                                block89: {
                                                                                    int n10;
                                                                                    block92: {
                                                                                        block90: {
                                                                                            Object object;
                                                                                            block87: {
                                                                                                l = a ^ 0x67D017534006L;
                                                                                                n2 = AutoEat.string85();
                                                                                                module_150758 = this;
                                                                                                try {
                                                                                                    object = ((Boolean)module_150758.field255.getValue()).booleanValue();
                                                                                                    if (n2 == 0) break block87;
                                                                                                    if (object == 0) {
                                                                                                        return;
                                                                                                    }
                                                                                                }
                                                                                                catch (class_151 class_1512) {
                                                                                                    throw FastUse.a(class_1512);
                                                                                                }
                                                                                                object = FastUse.d("\u00e3", (Object)FastUse.d("Q", (long)2812122537913244901L, (long)l), (long)2813369195798450218L, (long)l);
                                                                                            }
                                                                                            n9 = n7 = object;
                                                                                            try {
                                                                                                block91: {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (n2 == 0) break block88;
                                                                                                                        if (n9 != -1) break block89;
                                                                                                                    }
                                                                                                                    catch (class_151 class_1513) {
                                                                                                                        throw FastUse.a(class_1513);
                                                                                                                    }
                                                                                                                    n10 = ((IKey)module_150758.string58.getValue()).isKeyDown();
                                                                                                                    if (n2 == 0) break block90;
                                                                                                                }
                                                                                                                catch (class_151 class_1514) {
                                                                                                                    throw FastUse.a(class_1514);
                                                                                                                }
                                                                                                                if (n10 == 0) break block91;
                                                                                                            }
                                                                                                            catch (class_151 class_1515) {
                                                                                                                throw FastUse.a(class_1515);
                                                                                                            }
                                                                                                            n10 = ((Boolean)module_150758.field344.getValue()).booleanValue() ? 1 : 0;
                                                                                                            if (n2 == 0) break block90;
                                                                                                        }
                                                                                                        catch (class_151 class_1516) {
                                                                                                            throw FastUse.a(class_1516);
                                                                                                        }
                                                                                                        if (n10 == 0) return;
                                                                                                    }
                                                                                                    catch (class_151 class_1517) {
                                                                                                        throw FastUse.a(class_1517);
                                                                                                    }
                                                                                                }
                                                                                                n10 = module_150758.decrypt5;
                                                                                            }
                                                                                            catch (class_151 class_1518) {
                                                                                                throw FastUse.a(class_1518);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (n2 == 0) break block92;
                                                                                                if (n10 == 0) return;
                                                                                            }
                                                                                            catch (class_151 class_1519) {
                                                                                                throw FastUse.a(class_1519);
                                                                                            }
                                                                                            n10 = 5 >> 3;
                                                                                        }
                                                                                        catch (class_151 class_15110) {
                                                                                            throw FastUse.a(class_15110);
                                                                                        }
                                                                                    }
                                                                                    InventoryUtils.setHotbarSlot(module_150758.field343);
                                                                                    module_150758.decrypt5 = n10;
                                                                                    return;
                                                                                }
                                                                                n9 = ((IKey)module_150758.string58.getValue()).isKeyDown() ? 1 : 0;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (n2 == 0) break block93;
                                                                                        if (n9 == 0) break block94;
                                                                                    }
                                                                                    catch (class_151 class_15111) {
                                                                                        throw FastUse.a(class_15111);
                                                                                    }
                                                                                    if (Globals.mc.field_1755 != null) break block94;
                                                                                }
                                                                                catch (class_151 class_15112) {
                                                                                    throw FastUse.a(class_15112);
                                                                                }
                                                                                n9 = 3 & 5;
                                                                                break block93;
                                                                            }
                                                                            catch (class_151 class_15113) {
                                                                                throw FastUse.a(class_15113);
                                                                            }
                                                                        }
                                                                        n9 = 0;
                                                                    }
                                                                    n3 = n9;
                                                                    n4 = FastUse.d("k", (Object)FastUse.d("k", (Object)FastUse.d("E", (Object)Globals.mc, (long)2812633279493804096L, (long)l), (long)2824095038126131894L, (long)l), (long)2813683908609342141L, (long)l) instanceof class_1779;
                                                                    try {
                                                                        block96: {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        n8 = Globals.mc.field_1690.field_1904.method_1434();
                                                                                        if (n2 == 0) break block95;
                                                                                        if (n8 != 0) break block96;
                                                                                    }
                                                                                    catch (class_151 class_15114) {
                                                                                        throw FastUse.a(class_15114);
                                                                                    }
                                                                                    n8 = n3;
                                                                                    if (n2 == 0) break block95;
                                                                                }
                                                                                catch (class_151 class_15115) {
                                                                                    throw FastUse.a(class_15115);
                                                                                }
                                                                                if (n8 == 0) break block97;
                                                                            }
                                                                            catch (class_151 class_15116) {
                                                                                throw FastUse.a(class_15116);
                                                                            }
                                                                        }
                                                                        n8 = 1;
                                                                        break block95;
                                                                    }
                                                                    catch (class_151 class_15117) {
                                                                        throw FastUse.a(class_15117);
                                                                    }
                                                                }
                                                                n8 = 0;
                                                            }
                                                            n5 = n8;
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    n = n3;
                                                                                    if (n2 == 0) break block98;
                                                                                    if (n == 0) break block99;
                                                                                }
                                                                                catch (class_151 class_15118) {
                                                                                    throw FastUse.a(class_15118);
                                                                                }
                                                                                n = n4;
                                                                                if (n2 == 0) break block98;
                                                                            }
                                                                            catch (class_151 class_15119) {
                                                                                throw FastUse.a(class_15119);
                                                                            }
                                                                            if (n != 0) break block99;
                                                                        }
                                                                        catch (class_151 class_15120) {
                                                                            throw FastUse.a(class_15120);
                                                                        }
                                                                        n6 = module_150758.decrypt5;
                                                                        if (n2 == 0) break block100;
                                                                    }
                                                                    catch (class_151 class_15121) {
                                                                        throw FastUse.a(class_15121);
                                                                    }
                                                                    if (n6 != 0) break block101;
                                                                }
                                                                catch (class_151 class_15122) {
                                                                    throw FastUse.a(class_15122);
                                                                }
                                                                module_150758.field343 = InventoryUtils.getSelectedHotbarSlot();
                                                            }
                                                            catch (class_151 class_15123) {
                                                                throw FastUse.a(class_15123);
                                                            }
                                                        }
                                                        n6 = n7;
                                                    }
                                                    InventoryUtils.setHotbarSlot(n6);
                                                    module_150758.decrypt5 = 4 ^ 5;
                                                }
                                                n = ((Boolean)module_150758.invoke65.getValue()).booleanValue() ? 1 : 0;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (n2 == 0) break block102;
                                                                if (n == 0) break block103;
                                                            }
                                                            catch (class_151 class_15124) {
                                                                throw FastUse.a(class_15124);
                                                            }
                                                            n = n4;
                                                            if (n2 == 0) break block104;
                                                        }
                                                        catch (class_151 class_15125) {
                                                            throw FastUse.a(class_15125);
                                                        }
                                                        if (n != 0) break block105;
                                                    }
                                                    catch (class_151 class_15126) {
                                                        throw FastUse.a(class_15126);
                                                    }
                                                    n = ((Boolean)module_150758.field344.getValue()).booleanValue() ? 1 : 0;
                                                    if (n2 == 0) break block102;
                                                }
                                                catch (class_151 class_15127) {
                                                    throw FastUse.a(class_15127);
                                                }
                                                if (n == 0) break block103;
                                            }
                                            catch (class_151 class_15128) {
                                                throw FastUse.a(class_15128);
                                            }
                                        }
                                        n = n5;
                                    }
                                    try {
                                        try {
                                            if (n2 == 0) break block102;
                                            if (n == 0) break block103;
                                        }
                                        catch (class_151 class_15129) {
                                            throw FastUse.a(class_15129);
                                        }
                                        eventPlayerUpdate.setPitch(90.0f);
                                    }
                                    catch (class_151 class_15130) {
                                        throw FastUse.a(class_15130);
                                    }
                                }
                                n = n3;
                            }
                            try {
                                block109: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (n2 == 0) break block106;
                                                        if (n == 0) break block107;
                                                    }
                                                    catch (class_151 class_15131) {
                                                        throw FastUse.a(class_15131);
                                                    }
                                                    n = n4;
                                                    if (n2 == 0) break block108;
                                                }
                                                catch (class_151 class_15132) {
                                                    throw FastUse.a(class_15132);
                                                }
                                                if (n != 0) break block109;
                                            }
                                            catch (class_151 class_15133) {
                                                throw FastUse.a(class_15133);
                                            }
                                            n = ((Boolean)module_150758.field344.getValue()).booleanValue() ? 1 : 0;
                                            if (n2 == 0) break block106;
                                        }
                                        catch (class_151 class_15134) {
                                            throw FastUse.a(class_15134);
                                        }
                                        if (n == 0) break block107;
                                    }
                                    catch (class_151 class_15135) {
                                        throw FastUse.a(class_15135);
                                    }
                                }
                                FastUse module_1507582 = module_150758;
                                n = module_1507582.decrypt2.ticksPassed((Integer)module_1507582.r.getValue()) ? 1 : 0;
                            }
                            catch (class_151 class_15136) {
                                throw FastUse.a(class_15136);
                            }
                        }
                        try {
                            try {
                                if (n2 == 0) break block106;
                                if (n == 0) break block107;
                            }
                            catch (class_151 class_15137) {
                                throw FastUse.a(class_15137);
                            }
                            FastUse.d("k", (Object)Globals.mc.field_1761, (Object)FastUse.d("E", (Object)Globals.mc, (long)2812633279493804096L, (long)l), (Object)((Object)class_1268.field_5808), (long)2811815476818769284L, (long)l);
                            module_150758.decrypt2.reset();
                        }
                        catch (class_151 class_15138) {
                            throw FastUse.a(class_15138);
                        }
                    }
                    n = n3;
                }
                try {
                    block111: {
                        try {
                            try {
                                try {
                                    if (n2 == 0) break block110;
                                    if (n == 0) break block111;
                                }
                                catch (class_151 class_15139) {
                                    throw FastUse.a(class_15139);
                                }
                                n = ((Boolean)module_150758.field344.getValue()).booleanValue() ? 1 : 0;
                                if (n2 == 0) break block110;
                            }
                            catch (class_151 class_15140) {
                                throw FastUse.a(class_15140);
                            }
                            if (n == 0) return;
                        }
                        catch (class_151 class_15141) {
                            throw FastUse.a(class_15141);
                        }
                    }
                    n = module_150758.decrypt5 ? 1 : 0;
                }
                catch (class_151 class_15142) {
                    throw FastUse.a(class_15142);
                }
            }
            try {
                try {
                    if (n2 == 0) break block112;
                    if (n == 0) return;
                }
                catch (class_151 class_15143) {
                    throw FastUse.a(class_15143);
                }
                n = 3 & 4;
            }
            catch (class_151 class_15144) {
                throw FastUse.a(class_15144);
            }
        }
        InventoryUtils.setHotbarSlot(module_150758.field343);
        module_150758.decrypt5 = n;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public FastUse() {
        super("FastUse", RenderImpl3.field201("usE ItEmS FaStEr"), ModuleCategory.PLAYER);
        block6: {
            Object object;
            FastUse module_150758;
            block5: {
                long l = a ^ 0x3DFFA77C2186L;
                module_150758 = this;
                long unused0 = 0x187377D97C26C287L ^ l;
                long unused1 = 0x241B6C6EC9593762L ^ l;
                FastUse module_1507582 = module_150758;
                long unused2 = 0x7A2317AC04941811L ^ l;
                module_150758.r = new NumberSetting<Integer>("Delay", 3 ^ 3, 3 & 4, 3);
                FastUse module_1507583 = module_150758;
                long unused3 = 0x30BB8BCF106FCBD7L ^ l;
                module_1507582.field427 = new ItemListSetting(RenderImpl3.field201("b0\\,P4\\+A"), new class_1792[5 >> 3]);
                FastUse module_1507584 = module_150758;
                FastUse module_1507585 = module_150758;
                long unused4 = 0x7C5F42A22697F350L ^ l;
                module_1507585.field255 = new BooleanSetting("EXP", (4 ^ 5) != 0);
                FastUse module_1507586 = module_150758;
                long unused5 = 0x4716A2D59A1325A8L ^ l;
                module_1507584.invoke65 = new BooleanSetting(RenderImpl3.field201("e1A;]"), (2 & 5) != 0);
                FastUse module_1507587 = module_150758;
                long unused6 = 0x33CED14CE4E97761L ^ l;
                module_1507586.string58 = new BindSetting("Throw", NullKey.INSTANCE);
                FastUse module_1507588 = module_150758;
                long unused7 = 0x159E585E27BCFB52L ^ l;
                module_1507584.field344 = new BooleanSetting(RenderImpl3.field201("f1Y=[,a0G7B"), (2 & 5) != 0).setVisibility(() -> {
                    long l = a ^ 0x6703D6D58A57L;
                    try {
                        if (this.string58.getValue() != NullKey.INSTANCE) {
                            return (4 ^ 5) != 0;
                        }
                    }
                    catch (class_151 class_1512) {
                        throw FastUse.a(class_1512);
                    }
                    return false;
                });
                int n = AutoEat.invoke21();
                FastUse module_1507589 = module_150758;
                module_1507589.decrypt2 = new Timer();
                method25.clear();
                class_7923.field_41175.forEach(class_22482 -> {
                    block12: {
                        int n;
                        int n2;
                        class_2248 class_22483;
                        block10: {
                            int n3;
                            block11: {
                                long l = a ^ 0x1D76033A3FF5L;
                                class_22483 = class_22482;
                                n3 = 5 >> 2;
                                n2 = AutoEat.string85();
                                try {
                                    try {
                                        n = FastUse.d("k", (Object)class_22483, null, null, null, null, null, (long)6410742998575123052L, (long)l).equals(class_1269.field_5811) ? 1 : 0;
                                        if (n2 == 0) break block10;
                                        if (n != 0) {
                                        }
                                        break block11;
                                    }
                                    catch (Throwable throwable) {
                                        throw FastUse.a(throwable);
                                    }
                                    n3 = 3 ^ 3;
                                }
                                catch (Throwable throwable) {}
                            }
                            n = n3;
                        }
                        try {
                            try {
                                if (n2 != 0 && n != 0) {
                                }
                                break block12;
                            }
                            catch (Throwable throwable) {
                                throw FastUse.a(throwable);
                            }
                            n = method25.add(class_22483) ? 1 : 0;
                        }
                        catch (Throwable throwable) {
                            throw FastUse.a(throwable);
                        }
                    }
                });
                Setting[] settingArray = new Setting[3];
                settingArray[5 >> 3] = module_150758.invoke65;
                settingArray[3 >> 1] = module_150758.string58;
                settingArray[2] = module_150758.field344;
                FastUse.d("k", (Object)module_150758.field255, (Object)settingArray, (long)5080546408371662503L, (long)l);
                Setting[] settingArray2 = new Setting[3];
                settingArray2[3 ^ 3] = module_150758.r;
                settingArray2[4 ^ 5] = module_150758.field427;
                settingArray2[2] = module_150758.field255;
                FastUse.d("k", (Object)module_150758, (Object)settingArray2, (long)5083059421646532504L, (long)l);
                long unused8 = 0x70F55242F2ADEC2FL ^ l;
                long unused9 = 0x111E6650CADEA7CCL ^ l;
                object = this = new RusherhackImpl5("fastuse", RenderImpl3.field201("\\,P5F"));
                try {
                    try {
                        if (n != 0) break block5;
                        if (!((Configuration)object).getFile().exists()) break block6;
                    }
                    catch (class_151 class_1512) {
                        throw FastUse.a(class_1512);
                    }
                    Object object2 = this;
                    object = object2;
                    ((JsonConfiguration)object2).read((ISerializable)object2);
                }
                catch (class_151 class_1513) {
                    throw FastUse.a(class_1513);
                }
            }
            Object object3 = this = ((JsonConfigurationImpl)object).field273().iterator();
            while (object3.hasNext()) {
                Rusherhack$160 c_F7B658 = (Rusherhack$160)this.next();
                object3 = this;
                module_150758.field427.add(c_F7B658.method28());
            }
        }
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x791;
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
                throw new RuntimeException("org/rusherhack/client/impl/FastUse", exception);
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
            FastUse.c[n2] = FastUse.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FastUse.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/FastUse" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 11;
            case 1 -> 60;
            case 2 -> 30;
            case 3 -> 6;
            case 4 -> 26;
            case 5 -> 36;
            case 6 -> 53;
            case 7 -> 0;
            case 8 -> 32;
            case 9 -> 10;
            case 10 -> 47;
            case 11 -> 62;
            case 12 -> 14;
            case 13 -> 34;
            case 14 -> 15;
            case 15 -> 51;
            case 16 -> 33;
            case 17 -> 8;
            case 18 -> 18;
            case 19 -> 3;
            case 20 -> 13;
            case 21 -> 5;
            case 22 -> 50;
            case 23 -> 59;
            case 24 -> 31;
            case 25 -> 63;
            case 26 -> 9;
            case 27 -> 12;
            case 28 -> 7;
            case 29 -> 46;
            case 30 -> 35;
            case 31 -> 41;
            case 32 -> 21;
            case 33 -> 2;
            case 34 -> 58;
            case 35 -> 61;
            case 36 -> 56;
            case 37 -> 44;
            case 38 -> 49;
            case 39 -> 45;
            case 40 -> 43;
            case 41 -> 42;
            case 42 -> 17;
            case 43 -> 54;
            case 44 -> 22;
            case 45 -> 29;
            case 46 -> 48;
            case 47 -> 23;
            case 48 -> 38;
            case 49 -> 1;
            case 50 -> 19;
            case 51 -> 28;
            case 52 -> 55;
            case 53 -> 57;
            case 54 -> 40;
            case 55 -> 25;
            case 56 -> 24;
            case 57 -> 4;
            case 58 -> 39;
            case 59 -> 37;
            case 60 -> 52;
            case 61 -> 20;
            case 62 -> 16;
            default -> 27;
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
        FastUse.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "<\\B|\u0015b<\\U \u0019m&\u0017U>\u0019x!f\u0005cH";
        objectArray[1] = "cCZ\u0019\fXcCME\u0000Wy\bM[\u0000B~y\u0019\u0003W";
        objectArray[2] = "s\u001fnQ(To\u0005l\r2@\u007f\u0006'\u001c5SyCz\u001a.Uu\u0003nQ\tDh\u0019`\u0011=";
        objectArray[3] = "POrb\u0014a[@c-uoPKgw";
        objectArray[4] = "jBli\u0018\tvXn5\u0002\u001df[%$\u0006\u0015`^\u007fi\u0003\u0011u\\%\u0081";
        objectArray[5] = "/&q\u0006&\u0010$)`I\\\u00147(p\u0006j\u0010 ";
        objectArray[6] = "+KjEpt7Qh\u0019j`'R#\bnh!WyEcq-\u0017l\bad7Jb\u0019q/'Ud\u000elujp@\u0002zh*td\u0005gb6Xk\u001f";
        objectArray[7] = Integer.TYPE;
        FastUse.g[7] = "java/lang/Integer";
        objectArray[8] = "po\u001a;yXlu\u0018gcL|vSvgDzs\t;b@oqS\u020d";
        objectArray[9] = "4\u000f\u0012k\u00195?\u0000\u0003$~7*\u000b\u0003oE";
        objectArray[10] = "tB\u0011KM=hX\u0013\u0017W)x[X\u0006S!~^\u0002K^8r\u001e1\tP*z\\\u0005";
        objectArray[11] = Boolean.TYPE;
        FastUse.g[11] = "java/lang/Boolean";
        objectArray[12] = "\u001a\u00114r\u001a@\u0006\u000b6.\u0000T\u0016\b}?\u0007G\u0010M 9\u001cA\u001c\r4r&@\u0018\u00016.;P\u0001\u0017:2\u000f";
        objectArray[13] = Void.TYPE;
        FastUse.g[13] = "java/lang/Void";
        objectArray[14] = "*\n>\u0000N\f\u00033\"\u001aLP\u0019'2\u0019\u0007A\u001e44\\ZG\u000528\u001cN\f\"#%\u0006@L\u0016}";
        objectArray[15] = "*\u0006K#\u000fw6\u001cI\u007f\u0015c&\u001f\u0002n\u0012p Z_h\tv,\u001aK#?m*\u0018Il\u0013Q \u0000Xd\u0013e";
        objectArray[16] = "*\u000ebcI\u001f6\u0014`?S\u000b&\u0017+.W\u0003 \u0012qcR\u00075\u0010+?^\u0004!\u0019wc\u051a";
        objectArray[17] = "<`\u0019+ 87o\bd] $h\u0001-";
        objectArray[18] = ":\u0005\t\u0000x\f&\u001f\u000b\\b\u00186\u001c@Mf\u00100\u0019\u001a\u0000k\t<Y\u001dK~\r<\u0019\t\u0000C\r0\u001a\"Gy\r\u0006\u0012\u001aZc\u00172";
        objectArray[19] = "\\\u00183{wHB\u0010)4\u0010IS\u000b$n6O";
        objectArray[20] = "5B|A@[)X~\u001dZO9[5\f^G?^oAS^3\u001ex\u0000\\H3W5%AA4st\u0001TG=Ei\u000eFG5^";
        objectArray[21] = "]g\\-&\u000fA}^q<\u001bQ~\u0015`;\bW;Hf&\u0013SyRy1T{F^q=\u001b^|Ab6\u0016W";
        objectArray[22] = "9\u001b\t\u0019bX%\u0001\u000bExL5\u0002@T|D3\u0007\u001a\u0019q]?G\u001dRdY?\u0007\t\u0019RD8\r=RdY?\u0007\t";
        objectArray[23] = "p\u001c\nP\u001d6l\u0006\b\f\u0007\"|\u0005C\u001d\u0003*z\u0000\u0019P\u0006.o\u0002C\u01e0";
        objectArray[24] = "\u001f'z\u0007\"0\u001f'm[.?\u0005lmE.*\u0002\u001d?\u001evk";
        objectArray[25] = "\u001frn{@;\u0001zt4\"'\u0006g";
        objectArray[26] = "JUELD'T]_\u0003\f'NWGD\u0005<\u000ev\\B\u00067AZ`X\u001a\"L]V_";
        objectArray[27] = "8aWUQw${U\tKc4x\u001e\u0018Ok2}DUBr>=V\u001eBv\"aUUNm3f\\\u001e\rO8wE\u0017F";
        objectArray[28] = "\u0014\n/<}X=33&\u007f\u0004''#%4\u0015 4%`i\u0013;2) }X\u001c#4:s\u0018(}";
        objectArray[29] = "{9x]Kgg#z\u0001Qsw 1\u0010U{q%k]Xb}ey\u0016Xfa9z]T}p>s\u0016\u0017_{/j\u001f\\Qu?z\u0014V`m";
        objectArray[30] = "\u007f!\u001e?\u0017Zc;\u001cc\rNs8Wr\n]u}\nt\u0011[y=\u001e?)Fc'*t\u0011[y=\u001e";
        objectArray[31] = "4g=\f\u001a\\(}?P\u0000H8~tA\u0004@>{.\f\tY2;9M\u0006O2rta\u0007G=|=W\u001aH/|5L";
        objectArray[32] = ":08YW ?\u007f\bQ\u0015,";
        objectArray[33] = "96<Gmb29-\b\u0001a<;/G-";
        objectArray[34] = "b.\rkJPb.\u001a7F_xe\u001a)FJ\u007f\u0014N|\u0015\n";
        objectArray[35] = "vpzS_,vpm\u000fS#l;m\u0011S6kJ9D\u0000w";
        objectArray[36] = "RKwUxDNQu\tbP^R>\u0018fXXWdUc\\MU>\u02fb";
        objectArray[37] = "\u000eZ%\u000f\u001a\u0005\u0010R?@|\u0011\u0017S\u0000\u000b@";
        objectArray[38] = "mp[A\u0015\fqjY\u001d\u000f\u0018ai\u0012\f\b\u000bg,I\u001b\u000e\u0015q,o\u001b\u0015\u0010lei\u001b\u000e\u0015q";
        objectArray[39] = "\u001c'(\u0002\u000f3\u0000=*^\u0015'\u0010>aO\u00124\u0016{-E\u0013\"]>*US\b\u00069#g\u0018?";
        objectArray[40] = "KZV\t\u000bJURLFCJOXT\u0001JQ\u000fxO\u0006VJL^R";
        objectArray[41] = "3Z\u001dDOP/@\u001f\u0018UD?CT\tQL9F\u000eD\\U5\u0006\u000f\u001eTI/\u00063\u0004K@2\\\u0015\u0018Dp(A\u0016\u0019";
        objectArray[42] = "aP }\u001e3aP7!\u0012<{\u001b7?\u0012)|jekCh";
        objectArray[43] = "\u0014}\":\u0018d\bg f\u0002p\u0018dkw\u0005c\u001e!'}\u0004uUd mDX0j<";
        objectArray[44] = "\\3yXRl@){\u0004HxP*0\u0015OkVok\u0002Iu@oJ\u001fM|A";
        objectArray[45] = "v\u0011f-FPv\u0011qqJ_lZqoJJk+$0\u001d";
        objectArray[46] = "O%!\"(-O%6~$\"Un6`$7R\u001fd:ps";
        objectArray[47] = "I}?tT{I}((XtS6(6XaTGzh\u000f*";
        objectArray[48] = "R01X0\u0013R0&\u0004<\u001cH{&\u001a<\tO\ntDkC";
        objectArray[49] = "-\u001fUC\"4-\u001fB\u001f.;7TB\u0001..0%\u0015^x";
        objectArray[50] = "\b\u001e@5$b\b\u001eWi(m\u0012UWw(x\u0015$\u0005,p2";
        objectArray[51] = "sMx!{jsMo}wei\u0006ocwpnw??\"";
        objectArray[52] = "9!u\u000bf{%;wW|o58<Fxg3=f\u000bu~?}wSq`\" <Uxo/6`\u000bQx3=fuxo/6`pdj7'w";
        objectArray[53] = Float.TYPE;
        FastUse.g[53] = "java/lang/Float";
        objectArray[54] = "\u001dP0=Dg\u001dP'aHh\u0007\u001b'\u007fH}\u0000jw\"\u001c";
        objectArray[55] = "]\u001e\u001c0V0]\u001e\u000blZ?GU\u000brZ*@$^-\u0003";
        objectArray[56] = "d/\u0005s>ud/\u0012/2z~d\u001212oy\u0015Cn`$";
        objectArray[57] = "\u001f_~ev\u0003\u001f_i9z\f\u0005\u0014i'z\u0019\u0002e8}#Z";
        objectArray[58] = "Hd\u0001Y#CHd\u0016\u0005/LR/\u0016\u001b/YU^GDw";
        objectArray[59] = "sB\\,\b9sBKp\u00046i\tKn\u0004#nx\u001a1\\t~KIq\u0016\u000f/\u0013\u0018";
        objectArray[60] = "F\u0006\u001fr\u001amp#\u001fr\r1|,\u00059\r/|9\u0002H_q+rJ";
        objectArray[61] = "\u0019gA\u0012\u001b=\u0019gVN\u00172\u0003,VP\u0017'\u0004]\u0007\u000eBl";
        objectArray[62] = "F*]\b\u0006WF*JT\nX\\aJJ\nM[\u0010\u001a\u001f]\u000b";
        objectArray[63] = "\u001d\b)*S)\u001d\b>v_&\u0007C>h_3\u00002l6\byW\u000e1eM3,Te1\u0007";
        objectArray[64] = "[*D!\u0004H[*S}\bGAaSc\bRF\u0010\u00016Z\u0016";
        objectArray[65] = "X3\u0001qp`No\r-I<^@Qe\u0005:Ze<+5e\u0019`]/5g\u001a\u0003";
        objectArray[66] = "#-.))he .y\u0017dv%H9}Vw5o%qbaIq f4a#t9'b\u001axu:mc'4a9o\r";
        objectArray[67] = "\u0017S5\u001aOBO\u00050G,P@Xq\u0014k@)\u0001`CEK\u0013\u0002f\u0002\u0010.\u0017S5\u001aOBO\u00050G,";
        objectArray[68] = "\u0013\u0014uh@\u0010G\f{<y\u0014\u0010\u000ffk>\u0004yVw<\u0010\u000fCUq}Ej\u0013\u0014uh@\u0010G\f{<y";
        objectArray[69] = "+WUZD=m\u0017WW+\u02c7\u0010\u0007T\f\u0010=n\u000fG\u000f\u0015";
        objectArray[70] = "\u0015\u0018kwK~S\u0015k'utA\u0000\bs\u0011fA|l`Dr\u0010D,\"\u0019x,";
        objectArray[71] = " I\u000fuc~f\t\rx\f|\u001bK\u000fcupa\u001e\u001e(f\u0015 \r\taiou\u001cBr\f";
        objectArray[72] = "*\u0018X@P\nlXZM?\u0112\u0011\\Y\u0017\u0001]/@_\u0013_";
        objectArray[73] = "1X{7i\u0005)I2s\u000f\u0182[JueaW!\u001emk5n1_de6\u0014eGj1\u000f";
        objectArray[74] = "Q\u0012FC>6E\u000b[CO$G\u000ehO\".a\u0015TU3KE\u0000B\t1sJ\u0010@COtVJ\u0015P.pVH\u00163p7\u0012NJRt7\u0010M)\u000e#qC\u0017\u0013\r%0\u0016r";
        objectArray[75] = "2\tQT8{&\u0010LTI}$\u0015~C5l \u0013e@.zITR\u001e csWT_u\u0006x\u000f@^';4\u001bC\\I";
        objectArray[76] = "DL>\n\u007f\u000bK\u001c H\u001f\u0171zK.\fvP@H(M#5";
        objectArray[77] = "esWKe];-Kv7\rn/Z!`S=r6\b$\n>wZF)\u0011z";
        objectArray[78] = "\u0019@ tY\b\u001bE5!7K\u0019\u00115NZTOA<0IWI\u0005Y\u007fQO\u000e\u0016d3EL\fx";
        objectArray[79] = "0\u001ej#*\u0007n@v\u001exW;BgI/\bf\u0019\u000b',ZnDuquH*K";
        objectArray[80] = "r7\u007f6O{4w}; \u0259I1~c\u001cs(5~a\u001f";
        objectArray[81] = "CF5\u0015BDC\u00125\u0017y\u0010B\u0010i\u0016\u0010\u001c{\u001ei\u0006\u0014z\u001a\u000b5G\u001a\u001b\u001e\u000b7Dy";
        objectArray[82] = "X\u001a'+\u000f\u001d\u0007\tf{u\u0015D\u0014#-\t\u0013By5&\u001e\f\u0000H6y\u0015\u00048";
        objectArray[83] = "~DV3J\n0IMwv\u0003mEPi\u001a1:\b\t?v\u0019a\tYb\u0010\u0006rF\f\u000e\u0006X}\\\f\u007f\u001f\u0014cH0~\u0015\u0017:X\tb\t\u0004m9";
        objectArray[84] = "XW2:K'DK!m*pIY'l}#\u0018\rz\u0000\u0013.\u0016Q=:\u0012/\u0014Fs";
        objectArray[85] = "e\u007fHpo%ckT*\u0006rakZ)g\u007f}\r\u001c:7p:5\\xjz\u00062Zx:zg6Zz9\u0019";
        objectArray[86] = "a\u001bqOS9!@.JR\\=HlQ\u00040\u000f\u0018-\u000e]bX\u001c+K[#)[o\t\ncX\u001c ]]=8\u0014bNXdX\u001c+\n\u001d\"<N{\u0000\\3XZq\u0001\n0>EbN_\\a\u001a/ZY>dU{\u000f\u0002\\(Fa\u000b\u0002e4Zr\\c";
        objectArray[87] = "'<_RD=ybCo\u0016m,`R8A3\u007f9>VDb#=^UEj9u";
        objectArray[88] = "H\u007fp\t\u001b\u0001\u0014/m\u0013q2oYN:+jH\u007fp\t\u001b\u0001\u0014/m\u0013";
        objectArray[89] = "Bq\"^e\u0015[,iV\u001cBW#R\u0006f\u001aRsjF$GXOm@$\u0017X.i@&\u0014;";
        objectArray[90] = "Zb}\u0001g-Fdy_[oFu$D\u0003z\\e*S[.K$.Za-Me{?do\u001f\"$^`o\u001d!G";
        objectArray[91] = "oG#jM;y\u001aje4<pVz}X\u000e$\u0016!&4fa\u0012&yUba\u0010%\u001a";
        objectArray[92] = "Pq_-L\"P%_/wb_$\u001a.0r6\u007f\u001b{K\u007fW{\u001byH\u001cPq_-L\"P%_/w";
        objectArray[93] = "\u001dvK(xrC5V#8HJ+T o\u001f\u001dq\u0002~\u0003q\u00188U?9/[%^\u007f";
        objectArray[94] = "i/$4{2ns7?\u00013|\"&%z^3?eeb?7?gf\u0001";
        objectArray[95] = "+J0$qN'Gp{H[6H(*\u001f\u0005m\u0015sF'G<\u001f2~(W>U";
        objectArray[96] = "\u0016\u001c(MG<\u000fP6Y{#\u0007O1D,pV\u001ae(\u000bs\u001bGiY\u0012?\u0005S";
        objectArray[97] = "~\u0011GzrF;J\u0017\u007fJ6B+*\r\f<Ip\f%{I<AI~+L";
        objectArray[98] = "\u0000\u0017Q*\n)OVQN\u00169\u0003\u0006S\"$iNW\u0004N\u0003j\u0002\u0003\b?\u001a&\u001c\u00174<\u0018oN\u0003O#\u00013\u001ef";
        objectArray[99] = "Y\u0001\u0011l\nz\u001fA\u0013ae\u0393bQ\u0010:^z\u001cY\u00039[";
        objectArray[100] = "t&MjW\u007f*xQW\u0005/\u007fz@\u0000Rq(\",(\u001a+vgQg[+";
        objectArray[101] = "r\u0012\u001aX645VX\tvE.D\u001c\u0000.)\u001c\u0013^ZqyK\u0010^\u00017u.P\u0005^2tK";
        objectArray[102] = "M2%P`RMp)\u001b\u000b\u0002\u001c6\u001f\bd\r\r\u0001!\b`\u000e='!\u0000zmL&\u007f\u0000nWO >U\u000b";
        objectArray[103] = "!j\u000b\u0010N-g*\t\u001d!\u0448\u001a8\u000f\u0010S)`8\u0015\u001d\u001f";
        objectArray[104] = "5L\u0014f\u001a56\u0013\u001fn\"b4^\u0003\u001e\u0018~hGC&X<5M\u007f";
        objectArray[105] = "_`x\u00046iKye\u0004GzEf{5;yA@p\b-}^\u0000x\u0006,.Z8w\u0016.d$={N.q\u001e>}\u000f{\u0014";
        objectArray[106] = "R]C0 N\n\u000bFmCC\nN$:'_\u00012G?yK\t\bD98\u001el";
        objectArray[107] = "=\u0019yDK3{Y{I$\u0263\u0006NyGI>=FbQA";
        objectArray[108] = "1\u000bK}\"\r5B\u001clK\u0228_\u0016_hq\tg\u0019Oj;w";
        objectArray[109] = "<\t,mR\u001e4\u001a/h9\u001b8\tI7B\u0001?\u0014s7E\u0011U\u0014|;\u0006\u000be\t|;\u0006`<\t,mR\u001e4\u001a/h9";
        objectArray[110] = "\u0005)4^g2\u0017ht\u000eXu\n\u007f/N$b\u001dK#I$n\u0001\u007f55:k\u0016)5_?rW\u007fN\u0004>q\u001d~sH*r\u001f\u0010";
        objectArray[111] = "\u0003:yedQ\u0000erm\\\u0000\u0006#Tp,\u001cogn%`\u0003\u000ecn'c`";
        objectArray[112] = "!y\u001b\u007f}b\u007f'\u0007B/2*%\u0016\u0015xlz|z3.8#*G&.#z";
        objectArray[113] = "UB\u000fP?\u007fL\u001fDXF*K\u001a\u0003[''W|EHw(\u0010D\u0005\n*\",C\u0003\nz\"MG\u0003\byA";
        objectArray[114] = "\u0001\u000bS+7s\u000e[MiW\u0387?\fC->(\u0005\u000fElkM";
        objectArray[115] = "\u001au1PZJ\u0006s5\u000ef\u000e\nrf\u0012fE\u0001wq\u0000[\t\u0015tsn";
        objectArray[116] = "UdcxP{Sp\u007f\"9.Zz\rrCv_*52\u0001+U\u001624\u0001{Uw64\u0003x6";
        objectArray[117] = "k{QkUZtb\r;0Dtl\n=\\v&!Rk0Nk{P$\bA{y\u001aZ";
        objectArray[118] = "\u0004&e9V[Bfg49\u0207?vdo\u0002[A~wl\u0007";
        objectArray[119] = "-,\u0001Ac>{u\u0013\u0005l@q{\u0011\u0019f,C&VC9@--V\u0007\u007f$\u007f}\\Fn@--\u0017A~1jiU\u0010>@";
        objectArray[120] = "pIoyy.p\u0016cl\u001d$x\r\u001cuy&\u0015\u0014>mp1y\u0013b~{K";
        objectArray[121] = ";=V7\f\b}}T:c\u03e3\u00009G`\n\u0006::A!_";
        objectArray[122] = "m\u001aE\u0006b*n\u001bM\u001c*J1KW\u0004<&\u0003\u001f\u0014[kqT\u001f\u0017\u001671nAT\u000b<qT";
        objectArray[123] = ">CaV\u001e)>B<D\u0013X|\u0016p|\u001b$l\u001b\f\u001dCb:\u0006lK\u0002:uD\f\u0015\u001c&}\u00151Y\b%\u007f{";
        objectArray[124] = " \u00121e=I9^/q\u0001F9H1mz8i\u0012rrbF>K-b?8";
        objectArray[125] = "ED b|.Q]=b\r<SX\u0014\u007fi>UX\"~M4BN&hV7YXO/aiWAu,g(\u0002$";
        objectArray[126] = "^[%&@z\u0002\u00019%=/X\b'%j}\u0000\\|t=&VU/*O{\u0006\b ";
        objectArray[127] = "\u001e{\nK\u0013S\u00151F\u0001z\u0234yj\u0014O\u0015\u0010\u00105\u0007\u000eEj";
        objectArray[128] = "ct(yD-z)cq=x~'1a=\"|4\"u\u0000nh7 \u001b";
        objectArray[129] = "aP\u001a\u00148`.\u0011\u001ap$pbA\u0018\u001c\u0016#&\u001d@p3v%\u0010\u001a\u000b,oy@\u007f";
        objectArray[130] = "G7:L\u0016Q\u0019i&qD\u0001Lk7&\u0013^\u00107[H\u0013\u001aZp:\n\u0011\u0002Gc";
        objectArray[131] = "y@Hp>k;BPm-\n.\u0018_o-]yH\n7Ax-@Br#np\tM";
        objectArray[132] = "m;\r\u00043Np%\u001bN\u000b\u001a\u0014-\nRe\u000fny\u0012\\16~8\u001bR2L* \u0015\u0006\u000b";
        objectArray[133] = "W'2B\u0007H\u0011g0Oh\u0230lgq_\nZR~,\u0014\u0002";
        objectArray[134] = "\\\u0002l L]YM8u\u0017?\u0000P/+\u0011S2\u0004ltI\u0000e\u0004hp\bA\u0001V8zIPe";
        objectArray[135] = "l\u0007W[rG1W\nT\u0011[l\u0012*^zU\u000b\u0013Y]pZk\u0016^Vt5:\u000e\u0019M\u007f\bv\u001a\u001aO\u0011";
        objectArray[136] = "5<]}.dui\u0017g\u0011jaUA=p26d\u001fcl";
        objectArray[137] = "R6%: \u001e\u0014v'7O\u04a6i0$os\u0016\b4$mpu";
        objectArray[138] = "\\\u0016\u0019J{=\u001aV\u001bG\u0014,g\u001f\bGxh\u000bR\u001aUp";
        Object[] objectArray2 = objectArray;
        objectArray[139] = "G\u0005R\u0015l\u001dGG^^\u0007Y\u0016\u0001hMhB\u00076VMlA7\u0010VEv\"F\u0011\bEb\u0018E\u0017I\u0010\u0007\u0013\u001d\u0003HB:_\t\u0000J,";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FastUse.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                FastUse.f[n] = clazz = Class.forName(g[n]);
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
        Field field = FastUse.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FastUse.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = FastUse.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = FastUse.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FastUse.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FastUse.o(clazz3, string2, clazz2)) != null) {
                    FastUse.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FastUse.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FastUse.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FastUse.D(280017169263272L, 0L);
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
        Method method = FastUse.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FastUse.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = FastUse.C(l, l2);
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
                clazz3 = FastUse.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FastUse.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FastUse.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        FastUse.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FastUse.D(280017169263272L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FastUse.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FastUse.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FastUse.D(280017169263272L, 0L);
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
            if (c == 'E' || c == 'e' || c == 'Q' || c == '\u00c7') {
                field = FastUse.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FastUse.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = FastUse.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/FastUse" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FastUse.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FastUse.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

