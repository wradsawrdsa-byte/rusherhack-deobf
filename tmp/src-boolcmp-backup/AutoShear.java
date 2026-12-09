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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1438;
import net.minecraft.class_1472;
import net.minecraft.class_1473;
import net.minecraft.class_151;
import net.minecraft.class_5147;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.method38;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class AutoShear
extends ToggleableModule {
    private final NullSetting field533;
    private final BooleanSetting decode11;
    private final NumberSetting<Double> field30;
    private final BooleanSetting string142;
    private List<class_1297> field56;
    private int field268;
    private class_1297 decrypt10;
    private final BooleanSetting invoke77;
    private final BooleanSetting field169;
    private final BooleanSetting field624;
    private final BooleanSetting invoke24;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field471(EventUpdate list) {
        int n;
        int n2;
        block53: {
            AutoShear module_ADB0EF;
            int n3;
            block52: {
                class_1268 class_12682;
                class_1297 class_12972;
                long l;
                block51: {
                    block50: {
                        CallSite callSite;
                        block48: {
                            Object object;
                            block49: {
                                CallSite callSite2;
                                block47: {
                                    Object object2;
                                    block45: {
                                        block46: {
                                            Object object3;
                                            block43: {
                                                block44: {
                                                    block41: {
                                                        l = a ^ 0x3CE48C214CCL;
                                                        n3 = RusherhackImpl33.field535();
                                                        module_ADB0EF = class_12974;
                                                        module_ADB0EF.field56 = module_ADB0EF.string58();
                                                        list = module_ADB0EF.field56;
                                                        try {
                                                            if (module_ADB0EF.field56.isEmpty()) {
                                                                return;
                                                            }
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw AutoShear.a(class_1512);
                                                        }
                                                        class_1297 class_12973 = list.get(3 & 4);
                                                        module_ADB0EF.registerSettings((class_1297)class_12973);
                                                        class_1297 class_12974 = class_12973;
                                                        if (class_12973 == null) {
                                                            return;
                                                        }
                                                        boolean bl = (5 >> 2) != 0;
                                                        object3 = callSite2 = AutoShear.d("\u00e4", (Object)AutoShear.d("\u00de", (long)-5095864265342972414L, (long)l), (boolean)bl, (boolean)bl, (long)-5096940440068361193L, (long)l);
                                                        try {
                                                            try {
                                                                if (n3 == 0) break block41;
                                                                if (object3 == -1) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw AutoShear.a(class_1513);
                                                            }
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw AutoShear.a(class_1514);
                                                        }
                                                        object3 = (Boolean)module_ADB0EF.invoke24.getValue();
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                if (n3 == 0) break block43;
                                                                if (object3 == false) break block44;
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw AutoShear.a(class_1515);
                                                            }
                                                            RusherHackAPI.getRotationManager().setDescription(class_12974);
                                                            object3 = AutoShear.d("\u00da", (Object)RusherHackAPI.getRotationManager(), (Object)class_12974, (long)-5090348136086680917L, (long)l);
                                                            if (n3 == 0) break block43;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw AutoShear.a(class_1516);
                                                        }
                                                        if (object3 == false) {
                                                            return;
                                                        }
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw AutoShear.a(class_1517);
                                                    }
                                                }
                                                object3 = AutoShear.d("\u00da", (Object)AutoShear.d("\u00da", (Object)AutoShear.d("\u00c8", (Object)Globals.mc, (long)-5089707895208386661L, (long)l), (long)-5096682453697701622L, (long)l), (Object)AutoShear.d("\u00de", (long)-5095864265342972414L, (long)l), (long)-5089291672898453502L, (long)l);
                                            }
                                            object2 = callSite = object3;
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (n3 == 0) break block45;
                                                            if (object2 != false) break block46;
                                                        }
                                                        catch (class_151 class_1518) {
                                                            throw AutoShear.a(class_1518);
                                                        }
                                                        object2 = AutoShear.d("\u00da", (Object)AutoShear.d("\u00da", (Object)AutoShear.d("\u00c8", (Object)Globals.mc, (long)-5089707895208386661L, (long)l), (long)-5093479639250855034L, (long)l), (Object)AutoShear.d("\u00de", (long)-5095864265342972414L, (long)l), (long)-5089291672898453502L, (long)l);
                                                        if (n3 == 0) break block45;
                                                    }
                                                    catch (class_151 class_1519) {
                                                        throw AutoShear.a(class_1519);
                                                    }
                                                    if (object2 != false) break block46;
                                                }
                                                catch (class_151 class_15110) {
                                                    throw AutoShear.a(class_15110);
                                                }
                                                object2 = 3 >> 1;
                                                break block45;
                                            }
                                            catch (class_151 class_15111) {
                                                throw AutoShear.a(class_15111);
                                            }
                                        }
                                        object2 = false;
                                    }
                                    Object object4 = object2;
                                    try {
                                        try {
                                            object = object4;
                                            if (n3 == 0) break block47;
                                            if (object == false) break block48;
                                        }
                                        catch (class_151 class_15112) {
                                            throw AutoShear.a(class_15112);
                                        }
                                        object = (Boolean)module_ADB0EF.decode11.getValue();
                                    }
                                    catch (class_151 class_15113) {
                                        throw AutoShear.a(class_15113);
                                    }
                                }
                                try {
                                    if (n3 == 0) break block49;
                                    if (object == false) {
                                        return;
                                    }
                                }
                                catch (class_151 class_15114) {
                                    throw AutoShear.a(class_15114);
                                }
                                module_ADB0EF.field268 = (int)callSite2;
                                object = callSite2;
                            }
                            InventoryUtils.swapSlots((int)object, InventoryUtils.getSelectedHotbarSlot());
                        }
                        try {
                            class_12972 = class_12974;
                            if (callSite == false) break block50;
                            class_12682 = class_1268.field_5810;
                            break block51;
                        }
                        catch (class_151 class_15115) {
                            throw AutoShear.a(class_15115);
                        }
                    }
                    class_12682 = class_1268.field_5808;
                }
                try {
                    try {
                        AutoShear.d("\u00e4", (Object)class_12972, (Object)((Object)class_12682), (long)-5090832881291780738L, (long)l);
                        list.remove(class_12974);
                        module_ADB0EF.registerSettings(null);
                        n2 = list.isEmpty();
                        if (n3 == 0) break block52;
                        if (n2 == 0) return;
                    }
                    catch (class_151 class_15116) {
                        throw AutoShear.a(class_15116);
                    }
                    n2 = module_ADB0EF.field268;
                }
                catch (class_151 class_15117) {
                    throw AutoShear.a(class_15117);
                }
            }
            try {
                try {
                    n = -1;
                    if (n3 == 0) break block53;
                    if (n2 == n) return;
                }
                catch (class_151 class_15118) {
                    throw AutoShear.a(class_15118);
                }
                n = module_ADB0EF.field268;                n = InventoryUtils.getSelectedHotbarSlot();
            }
            catch (class_151 class_15119) {
                throw AutoShear.a(class_15119);
            }
        }
        InventoryUtils.swapSlots(n2, n);
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x7268A796EFEL;
        this.field268 = -1;
    }

    private List<class_1297> string58() {
        long l = a ^ 0x42686EB93B3FL;
        return WorldUtils.getEntitiesSorted(Globals.mc.field_1724, (Predicate<class_1297>)((Object)((class_1297)((Object)((Predicate<class_1297>)object -> {
            boolean bl;
            block38: {
                block39: {
                    int n;
                    block36: {
                        block37: {
                            block34: {
                                block35: {
                                    block32: {
                                        block33: {
                                            double d;
                                            block30: {
                                                block28: {
                                                    block29: {
                                                        l = a ^ 0x3571D0E2B044L;                                                        n = RusherhackImpl33.field535();
                                                        AutoShear module_ADB0EF = object2;
                                                        Object object2 = object;
                                                        object = module_ADB0EF;
                                                        try {
                                                            try {
                                                                double d2 = (double)GlobalsImpl11.string36((class_1297)object2) - (Double)((AutoShear)object).field30.getValue();
                                                                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                                                                if (n == 0) break block28;
                                                                if (d > 0) {
                                                                }
                                                                break block29;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw AutoShear.a(class_1512);
                                                            }
                                                            return (5 >> 3) != 0;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw AutoShear.a(class_1513);
                                                        }
                                                    }
                                                    d = (double)(object2 instanceof class_5147);
                                                }
                                                try {
                                                    if (n == 0) break block30;
                                                    if (d != false) {
                                                    }
                                                }
                                                catch (class_151 class_1514) {
                                                    throw AutoShear.a(class_1514);
                                                }
                                                d = 0.0;
                                            }
                                            return (boolean)d;
                                            class_5147 class_51472 = (class_5147)object2;
                                            try {
                                                try {
                                                    bl = class_51472.method_27072();
                                                    if (n == 0) break block32;
                                                    if (!bl) {
                                                    }
                                                    break block33;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw AutoShear.a(class_1515);
                                                }
                                                return (3 >> 2) != 0;
                                            }
                                            catch (class_151 class_1516) {
                                                throw AutoShear.a(class_1516);
                                            }
                                        }
                                        bl = object2 instanceof class_1472;
                                    }
                                    try {
                                        try {
                                            if (n == 0) break block34;
                                            if (bl) {
                                            }
                                            break block35;
                                        }
                                        catch (class_151 class_1517) {
                                            throw AutoShear.a(class_1517);
                                        }
                                        return (Boolean)((AutoShear)object).string142.getValue();
                                    }
                                    catch (class_151 class_1518) {
                                        throw AutoShear.a(class_1518);
                                    }
                                }
                                bl = object2 instanceof class_1473;
                            }
                            try {
                                try {
                                    if (n == 0) break block36;
                                    if (bl) {
                                    }
                                    break block37;
                                }
                                catch (class_151 class_1519) {
                                    throw AutoShear.a(class_1519);
                                }
                                return (Boolean)((AutoShear)object).field624.getValue();
                            }
                            catch (class_151 class_15110) {
                                throw AutoShear.a(class_15110);
                            }
                        }
                        bl = object2 instanceof class_1438;
                    }
                    try {
                        try {
                            if (n == 0) break block38;
                            if (bl) {
                            }
                            break block39;
                        }
                        catch (class_151 class_15111) {
                            throw AutoShear.a(class_15111);
                        }
                        return (Boolean)((AutoShear)object).invoke77.getValue();
                    }
                    catch (class_151 class_15112) {
                        throw AutoShear.a(class_15112);
                    }
                }
                bl = false;
            }
            return bl;
        })))));
    }

    public AutoShear() {
        super("AutoShear", "Automatically shears mobs", ModuleCategory.MISC);
        long l = a ^ 0x3974D8E2F475L;
        long unused0 = 0x77C81B25DF27EACL ^ l;
        long unused1 = 0x368CDEF84AC6B228L ^ l;
        AutoShear module_ADB0EF = this;
        long unused2 = 0x21CFC4BD2307DFFDL ^ l;
        this.field30 = new NumberSetting<Double>("Range", 3.0, 0.0, 6.0);
        AutoShear module_ADB0EF2 = this;
        long unused3 = 0x73A3A69D38CA18ABL ^ l;
        long unused4 = 0x4B6FDADCE91B808L ^ l;
        module_ADB0EF.decode11 = new BooleanSetting("AutoSwap", "Automatically switch the selected hotbar item to shears", 5 >> 2);
        AutoShear module_ADB0EF3 = this;
        long unused5 = 0xBA0F48E21E2B70CL ^ l;
        this.invoke24 = new BooleanSetting("Rotate", (2 ^ 3) != 0);
        AutoShear module_ADB0EF4 = this;
        long unused6 = 0x44A27B3D58967F3CL ^ l;
        long unused7 = 0x555F2F5C797F827AL ^ l;
        this.field169 = new BooleanSetting("Render", "Highlight shearable entities", 3 >> 1);
        AutoShear module_ADB0EF5 = this;
        long unused8 = 0x302829BAD5E4DCBCL ^ l;
        this.field533 = new NullSetting("Targets");
        AutoShear module_ADB0EF6 = this;
        long unused9 = 0x1A752C3D77E98B59L ^ l;
        this.string142 = new BooleanSetting("Sheep", (4 ^ 5) != 0);
        AutoShear module_ADB0EF7 = this;
        long unused10 = 0x5E226091DF86356BL ^ l;
        this.invoke77 = new BooleanSetting("MushroomCows", 5 >> 3);
        AutoShear module_ADB0EF8 = this;
        long unused11 = 0x155E22B79EB44B8EL ^ l;
        this.field624 = new BooleanSetting("SnowGolems", (2 & 5) != 0);
        this.field268 = -1;
        this.decrypt10 = null;
        Setting[] settingArray = new Setting[3];
        settingArray[3 >> 2] = this.string142;
        settingArray[5 >> 2] = this.invoke77;
        settingArray[2] = this.field624;
        this.field533.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5];
        settingArray2[2 & 5] = this.field30;
        settingArray2[3 >> 1] = this.decode11;
        settingArray2[2] = this.invoke24;
        settingArray2[3] = this.field169;
        settingArray2[4] = this.field533;
        this.registerSettings(settingArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void string63(EventRender3D eventRender3D) {
        IRenderer3D iRenderer3D;
        block18: {
            Iterator iterator;
            CallSite callSite;
            AutoShear module_ADB0EF;
            int n;
            long l;
            block17: {
                AutoShear module_ADB0EF2;
                block16: {
                    l = a ^ 0x43618920E322L;
                    n = method38.field535();
                    module_ADB0EF = iRenderer3D2;
                    try {
                        try {
                            module_ADB0EF2 = module_ADB0EF;
                            if (n == 0) break block16;
                            if (!((Boolean)((Setting)((Object)AutoShear.d("\u00c8", (Object)module_ADB0EF2, (long)5673739023504976825L, (long)l))).getValue()).booleanValue()) return;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)AutoShear.d("\u00e4", (Object)class_1512, (long)5670067622937912275L, (long)l);
                        }
                        module_ADB0EF2 = module_ADB0EF;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)AutoShear.d("\u00e4", (Object)class_1513, (long)5670067622937912275L, (long)l);
                    }
                }
                try {
                    try {
                        callSite = AutoShear.d("\u00c8", (Object)module_ADB0EF2, (long)5671234556463932137L, (long)l);
                        if (n == 0) break block17;
                        if (callSite == null) return;
                    }
                    catch (class_151 class_1514) {
                        throw (Throwable)AutoShear.d("\u00e4", (Object)class_1514, (long)5670067622937912275L, (long)l);
                    }
                    callSite = AutoShear.d("\u00c8", (Object)module_ADB0EF, (long)5671234556463932137L, (long)l);
                }
                catch (class_151 class_1515) {
                    throw (Throwable)AutoShear.d("\u00e4", (Object)class_1515, (long)5670067622937912275L, (long)l);
                }
            }
            try {
                if (callSite.isEmpty()) {
                    return;
                }
            }
            catch (class_151 class_1516) {
                throw (Throwable)AutoShear.d("\u00e4", (Object)class_1516, (long)5670067622937912275L, (long)l);
            }
            IRenderer3D iRenderer3D2 = eventRender3D.getRenderer();
            iRenderer3D2.begin(eventRender3D.getMatrixStack());
            Iterator iterator2 = iterator = AutoShear.d("\u00c8", (Object)module_ADB0EF, (long)5671234556463932137L, (long)l).iterator();
            while (true) {
                boolean bl;
                class_1297 class_12972;
                float f;
                class_1297 class_12973;
                block20: {
                    block19: {
                        if (!iterator2.hasNext()) break;
                        class_12973 = (class_1297)iterator.next();
                        try {
                            try {
                                iRenderer3D = iRenderer3D2;
                                if (n == 0) break block18;
                                class_1297 class_12974 = class_12973;
                                f = eventRender3D.getPartialTicks();
                                class_12972 = class_12974;
                                if (module_ADB0EF.snapPoint != class_12974) break block19;
                            }
                            catch (class_151 class_1517) {
                                throw (Throwable)AutoShear.d("\u00e4", (Object)class_1517, (long)5670067622937912275L, (long)l);
                            }
                            bl = (2 ^ 3) != 0;
                            break block20;
                        }
                        catch (class_151 class_1518) {
                            throw (Throwable)AutoShear.d("\u00e4", (Object)class_1518, (long)5670067622937912275L, (long)l);
                        }
                    }
                    bl = false;
                }
                AutoShear.d("\u00da", (Object)iRenderer3D, (Object)class_12972, (float)f, (boolean)bl, (boolean)true, (int)ColorUtils.transparency((Color)((Object)AutoShear.d("\u00da", (Object)AutoShear.d("\u00de", (long)5670897816650401848L, (long)l), (Object)class_12973, (Object)((Object)Colors$ColorMode.STATIC), (long)5671355261546875290L, (long)l)), (float)((Color)0.2f)).getRGB(), (long)5670504516155810682L, (long)l);
                iterator2 = iterator;
            }
            iRenderer3D = iRenderer3D2;
        }
        iRenderer3D.end();
    }

    @Subscribe
    private void field191(EventQuit object) {
        long l = a ^ 0x39A781D236C5L;
        AutoShear module_ADB0EF = object2;
        Object object2 = object;
        Object object3 = object = module_ADB0EF;
        ((AutoShear)object3).field268 = -1;
        ((AutoShear)object3).field56 = null;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x44DF;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoShear", exception);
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
            AutoShear.c[n2] = AutoShear.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoShear.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoShear" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 17;
            case 1 -> 37;
            case 2 -> 42;
            case 3 -> 55;
            case 4 -> 47;
            case 5 -> 0;
            case 6 -> 26;
            case 7 -> 11;
            case 8 -> 21;
            case 9 -> 36;
            case 10 -> 13;
            case 11 -> 38;
            case 12 -> 12;
            case 13 -> 52;
            case 14 -> 9;
            case 15 -> 60;
            case 16 -> 6;
            case 17 -> 43;
            case 18 -> 50;
            case 19 -> 51;
            case 20 -> 46;
            case 21 -> 7;
            case 22 -> 59;
            case 23 -> 56;
            case 24 -> 18;
            case 25 -> 4;
            case 26 -> 54;
            case 27 -> 1;
            case 28 -> 28;
            case 29 -> 48;
            case 30 -> 15;
            case 31 -> 62;
            case 32 -> 34;
            case 33 -> 61;
            case 34 -> 14;
            case 35 -> 57;
            case 36 -> 45;
            case 37 -> 53;
            case 38 -> 25;
            case 39 -> 63;
            case 40 -> 8;
            case 41 -> 5;
            case 42 -> 10;
            case 43 -> 49;
            case 44 -> 32;
            case 45 -> 41;
            case 46 -> 31;
            case 47 -> 27;
            case 48 -> 33;
            case 49 -> 44;
            case 50 -> 19;
            case 51 -> 16;
            case 52 -> 2;
            case 53 -> 24;
            case 54 -> 20;
            case 55 -> 23;
            case 56 -> 39;
            case 57 -> 22;
            case 58 -> 30;
            case 59 -> 3;
            case 60 -> 40;
            case 61 -> 35;
            case 62 -> 29;
            default -> 58;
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
        AutoShear.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "N\u0016#\u007f\"\u0014R\f!#8\u0000B\u000fj2<\bD\n0\u007f9\fQ\bj\u008f";
        objectArray[1] = "\u0013\br\u0016 \"\u000f\u0012pJ:6\u001f\u0011;[=%\u0019Tf]&#\u0015\u0014r\u0016\u00108\u0013\u0016pY<\u0004\u0019\u000eaQ<0";
        objectArray[2] = "\u001a;p[ck\u0006!r\u0007y\u007f\u0016\"9\u0016}w\u0010'c[xs\u0005%9\u0309";
        objectArray[3] = Integer.TYPE;
        AutoShear.g[3] = "java/lang/Integer";
        objectArray[4] = "\u0011$Y'#G\r>[{9S\u001d=\u0010j>@\u001bxMl%F\u00178Y'\u0002W\n\"Wg6";
        objectArray[5] = ";2M=0#0=\\rQ-;6X(";
        objectArray[6] = "3bW\u00009!/xU\\#5?{\u001eM'=9~D\u0000\u040d";
        objectArray[7] = "a\u0003DV;\u0016a\u0003S\n7\u0019{HS\u00147\f|9\u0001JoH";
        objectArray[8] = Float.TYPE;
        AutoShear.g[8] = "java/lang/Float";
        objectArray[9] = "qm\u0015kVxqm\u00027Zwk&\u0002)ZblWTt\u000f&";
        objectArray[10] = Boolean.TYPE;
        AutoShear.g[10] = "java/lang/Boolean";
        objectArray[11] = "EP82\u0017_N_)}{\\@]+2W";
        objectArray[12] = "\u0014z6_\b:\b`4\u0003\u0012.\u0018c\u007f\u0012\u0015=\u001e&\"\u0014\u000e;\u0012f6_4:\u0016j4\u0003)*\u000f|8\u001f\u001d";
        objectArray[13] = "qi,fLYzf=)&Znj6b";
        objectArray[14] = Double.TYPE;
        AutoShear.g[14] = "java/lang/Double";
        objectArray[15] = "p!kE\u007f\u0001p!|\u0019s\u000ejj|\u0007s\u001bm\u001b.^#";
        objectArray[16] = "rJ^\"\u000b$lBDmi8k_";
        objectArray[17] = "Q99k\u00032Q9.7\u000f=Kr.)\u000f(L\u0003~t^";
        objectArray[18] = "\\\f.S\"\u001f\\\f9\u000f.\u0010FG9\u0011.\u0005A6mIy";
        objectArray[19] = "k\u000e;^cJw\u00149\u0002y^g\u0017r\u0013}Va\u0012(^pOmR)\u0004xSwR\u000b\u001fcS`)(\u0019}L";
        objectArray[20] = "\u000b?\u001cEI\u001a\u00157\u0006\n\u0001\u001a\u000f=\u001eM\b\u0001O\u000e\u0018A\u0003\u0006\u0002?\u001eA";
        objectArray[21] = "7s+rnS+i).tG;jb?pO=o8r}V1/\u000b0sD9m?";
        objectArray[22] = "]6@)\u0007`A,Bu\u001dtQ/\td\u0019|W*S)\u0014e[jRs\u001cyAjni\u0003p\\0Hu\f@F-Kt";
        objectArray[23] = Void.TYPE;
        AutoShear.g[23] = "java/lang/Void";
        objectArray[24] = "O:/\u000fQ.O:8S]!Uq8M]4R\u0000j\u0016\u0005u";
        objectArray[25] = "c\n\u0001@.Nc\n\u0016\u001c\"AyA\u0016\u0002\"T~0DYz\u001e";
        objectArray[26] = "s\u001c\t{\u0007\u0007o\u0006\u000b'\u001d\u0013\u007f\u0005@6\u0019\u001by\u0000\u001a{\u0014\u0002u@\u001d,\u0006\u0006y\u0003@\u001c'\u001dh\u000f\u001a<\u001a\u001cQ\u000f\u00004\u0012\u0017n";
        objectArray[27] = "w\u000b\u001cmO.w\u000b\u000b1C!m@\u000b/C4j1Y{\u0012u";
        objectArray[28] = "{L\"yu@gV %oTwUk4k\\qP1yfE}\u0010\u0017\"t]qL\r6d^Un\f";
        objectArray[29] = "j\u001c\b-!\u0005j\u001c\u001fq-\npW\u001fo-\u001fw&M1zT";
        objectArray[30] = "*\u0010\u0019puG6\n\u001b,oS&\tP=k[ \f\np\u00cd";
        objectArray[31] = "\u0003D^T\u0005\u0000*}BN\u0007\\0iRMLM7zT\b\u0011K,|XH\u0005\u0000\u000bmER\u000b@?3";
        objectArray[32] = "Z\b)\u0014]\nF\u0012+HG\u001eV\u0011`YC\u0016P\u0014:\u0014N\u000f\\T;NF\u0013FT\u0007NJ\u0012`\u000e'V\\";
        objectArray[33] = "\u000fec\u001f\u0019I\u0004jrPdQ\u0017m{\u0019";
        objectArray[34] = "\fZH\u0005%a\u0010@JY?u\u0000C\u0001H;}\u0006F[\u00056d\n\u0006IN6`\u0016ZJ\u0005:{\u0007]CNyY\fLZG2W\u0002\\JL8f\u001a";
        objectArray[35] = "i^DX\r\u0014uDF\u0004\u0017\u0000eG\r\u0015\u0013\bcBWX\u001e\u0011o\u0002E\u0013\u001e\u0015s^FX\u0012\u000ebYO\u0013Q,iHV\u001a\u001a";
        objectArray[36] = "\u0017_M\u0002/%>fQ\u0018-y$rA\u001bfh#aG^;n8gK\u001e/%\u001fvV\u0004!e+(";
        objectArray[37] = "&+\\y\u001e-:1^%\u00049*2\u00154\u00001,7Oy\r( w]2\r,<+^y\u000f7$4Z9\bv(+\\y%,,4i2\n=;<U4\t";
        objectArray[38] = "6\b[[\u0019\u0016*\u0012Y\u0007\u0003\u0002:\u0011\u0012\u0016\u0004\u0011<TO\u0010\u001f\u00170\u0014[[%\u00165\u0016o\u0010\u001f\u00170\u0014[";
        objectArray[39] = "O%&f\u001a\u000eS?$:\u0000\u001aC<o+\u0004\u0012E95f\t\u000bIy$>\r\u0015T$o:\r\u0015D23f-\rE95\u001a\r\u0015D23";
        objectArray[40] = "]\u0001u|oZA\u001bw uNQ\u0018<1qFW\u001df||_[]`7sKW\u0001<\u001bOJ\\\u0017w x]\u00017";
        objectArray[41] = "U\u0001zyi+I\u001bx%s?Y\u001834w7_\u001diyr3J\u001f3\u0131";
        objectArray[42] = "l\u001a\ti;)l\u001a\u001e57&vQ\u001e+73q Irnw";
        objectArray[43] = "&I1 gh:S3|}|*Pxmyt,U\" tm \u00153xps=Hx|ps-^$ Pk,U\"\\ps-^$=Q";
        objectArray[44] = "|\u0011^x5ca\u0004\u0006Ztny\u0002";
        objectArray[45] = "q\u0011C6y\u0013o\u0019Yy\u001e\u0012~\u0002T#8\u0014";
        objectArray[46] = "\\` \u000e\u000fl@z\"R\u0015xPyiC\u0012kV<2T\u0014u@<\u0004O\u0011vAG3I\u0011j";
        objectArray[47] = "j\t~R('v\u0013|\u000e23f\u00107\u001f6;`\u0015mR;\"lUj\u0005)&`\u00167?5>j\tjX\u0019=i\u0014k156`";
        objectArray[48] = "3\"n~xPm$37\u001bW\"6+\u0015\u007fK!$StcC8e8\"pC-_i6tIg4?%t\\]0op~^;##4g,";
        objectArray[49] = "M?z'Z\u0019\b~!$;\f\u001aj\u001dcQ>\u001bz:\u007f]\n\r\u0006> \\\u0014\u0015>/\"\nZviz ^\u0017\u0010z6dGe";
        objectArray[50] = "\u0007\u00162\u0019\u0014C\u0000\u001fnU.S\u001aB\n\u0007\u0012\u0000\u0019\\l\u0014^D\u0000.";
        objectArray[51] = "`\u0000\fG\u0007\u000emRU\fg\u00178\u000fN\u0011 \u0007Q\u0002\nE\u0018\u00003\u0002\fC\u0006i`\u0000\fG\u0007\u000emRU\fg";
        objectArray[52] = "\fFxDf%R@%\r\u00057\u0003])5y4\u0007;%Kti\u0007Ry\u001f8fb\u0004&Ij6X\\+\u0014{Y]Xx\u001bjc\u0005U%\n\u0005c\u001aT Nn5\tT5t";
        objectArray[53] = "B&\u001bb.R@u\u0005{L\u0011'p^$p]ZkZ`/=A.Z$,@Z*\u001e{L";
        objectArray[54] = "A;l?fx\u0004z7<\u0007k\u0017~\u000eocy\u0017\u0002kbh<@3l8?uz";
        objectArray[55] = "W%P\u001c_\u0018C'\u0004\f!AQ+[\u0011Ms\u0002o\u0004G!DV*\u0003\u001cX\u0018_l\u0002v";
        objectArray[56] = "Ox#\u0002|fX{d^\u001fOhFQcyo\u0010|y\u000fnlW ";
        objectArray[57] = "z6\u0000YeC%!HL\u0005K\"/]SlG\u001b!]Ch!z+\u0004Qj\u001b\"&Y@\u0005";
        objectArray[58] = "nRG\\\u0013kxXBDvdxU\u0003I\nb~8\u0007\u0010\ba}HDF\b8\u0004";
        objectArray[59] = "@mo\f~\u001a^#.\\CN@pu\u000b\u0014\u0010\u0011#!g#\u001fP-t\u000e\u007fK\u001c\"";
        objectArray[60] = "{\u0002\u001eG\u0003$vPG\fc/-\u0014K\u0018\u000e\u001d#\r\\\u0011c*sP^\u0015\u0001*uV@|";
        objectArray[61] = "[?&i#,Pr}\u0014\u053aJ\u000e3f,3)\u000e}!v";
        objectArray[62] = "P\u0004]{NKN\u0007_1,RU\u0001@;TGU\u0005@+].R\u0012I\"OSWYD?,\u0013_TD9\u0011\u0015^\u0014V@QT@\nE=T\u001fM\u0017&";
        objectArray[63] = "ZFBv\u0007UN\u0007P\u007fm\u0006J\u000bvt\u000b\u0005J\rAcm\u0012\u001fO]#\u0010\u0015\u0016\u0013\u0011\u0019";
        objectArray[64] = "&V\nRE\u000f-\u001bQ/\u0526isZJ\u0017U\ns\u0014\rM";
        objectArray[65] = "\u0017`%/<,\u000eet0\u0003\u007f\u00156!1T,Db}]`*\u0014)z`y/E6";
        objectArray[66] = "{\f\u0003]uecK^U\u001b\u0459\u001f\t\u0015P&zvV\r\r}\n|\u000e\u0007E$7e\u000bVZ\u001b5|\b\bX!mqU\u00197";
        objectArray[67] = "\u007f2\u0001\u001cRyks\u0013\u00158*o\u007f*\u001aD?cs4\u000fQ.a\u0003\u0013O\u0002\"m>\u0017\u001eE,\u0002";
        objectArray[68] = "GZ~R\u000e\u001b\u0018M6Gn\u0007\u0011@:X)\u0017x\u001b$\b\u0001\u0016BC)U\u0010yGZ~R\u000e\u001b\u0018M6Gn";
        objectArray[69] = "n\u0016v ?\u007fx\u001dt+\u0001*o\f\u0005,}$~\u0011%1Z\"x\f%&\u0001yp\u0017u:h&hJ.Jm7\u007f\u001c530<3JH k{~\u0015&6a~fp";
        objectArray[70] = "^%\u0005\bEQH/\u0000\u0010 PY3;NXPQuP\u0018KPDO\u0000\u0010O\u0007\u000e~\u0007J\u0018N4";
        objectArray[71] = "\u0002kv%GoC5w&(:Q'gzD\b\u0006d?\"\u0012_\u00038:rGe[5gc(";
        objectArray[72] = "oY\n}T!v\\[bkrm\u000f\u000ec<!<ZZ\u000f\b'l\u0010U2\u0011\"=\u000f";
        objectArray[73] = "Y(`uZP\u0001,c6'CC\u000eu(DC^%[3'\u001eJ-/?NARptO\u0018A\u0005%}u@LX4\u0012";
        objectArray[74] = "jONGg3j\u0011M]\u000e!\u0013\u0015O\u00042mn\u000eK@m\ruKK\u0004npnO\u000f[\u000e";
        objectArray[75] = "^qf\fd0U<=q\u03d9V\u000b}&It5\u000b3a\u0013";
        objectArray[76] = "E_N<?/N\u0012\u0015A\u00beIC\bJ=&'U\u0002O%";
        objectArray[77] = "^K!|)|J\\*(\u0017U}y\u001c\u0004\\\u000e^K!|)|J\\*(";
        objectArray[78] = "%ZtO\u0005-3PqW`9\"U-M\rCtT%\u000bZrs\u000erB`|,\r%\\Z$!P43";
        objectArray[79] = ";@Vw\u0004Sz\u0000Dy\u007fA*\u0005vs\u0003O;\bpr\u001bI=y\u0007g\u0018\u00137\u0010X\u007fEHG\u0006@tF\u00105\u0012W\u007f\u0012.:\u0003Tw\u001cS?HYj\u007f";
        objectArray[80] = "2\u007f\u001b\\S\b',\u0017M+\u0003%`.^Q\u0010)u\u0012kJ\u0007+gv\n[P*eK\fZ\u00108\u001c";
        objectArray[81] = "]Nf@<\u0014\u001c\u000etNG\u009d!\u000b2O%\u0012\\Jr]+";
        objectArray[82] = "bUj~jks\u0001h)\u0010{h\t|\"G,6^$N{gb\u000efroe6\u001e";
        objectArray[83] = "rDB\u0016cQy\t\u0019k\u01737'H\u0002SsT'\u0006E\t";
        objectArray[84] = "Z\"6\ro\u001f\u0019t6T\u0016\tIb4i-\u000bK*rX*Q\u001ccH";
        objectArray[85] = "\u0007\u0001I\u000f!\u0017\fL\u0012r\u0266q\u0001VM\u000e8\u001f\u0017\\H\u0016]";
        objectArray[86] = "U2x<X)\r6{\u007f%&L<czH\u0001S,czD<RP6tBfD9il\u001f=4?68@)R,z|Y[";
        objectArray[87] = "+XRM7\n=RWUR\u0005:\u007f\tI.\u0015A\r\u000f\f=\u000b{U\u0002Q,d";
        objectArray[88] = "\u0002\u0012F':@^\u001b\u0000&P\\\u000f\u0004[x<nYA\u0006 l9\u0002GJ/5P^\u0013\u0006 P\u0006\u0001ETpj^\f\u0018E\u001f";
        objectArray[89] = "JL>\u0018wF@\u000b;KH\u0003@[eR4\u0014WoiU4\u0018K[\u007f)0GJEg\u0011!E\u001c\u000b\u0004FtGHFbU8\u0003Q4";
        objectArray[90] = "m(%\u0017\u0013\u001e41\"R}\u0017b7G\r\u0001\u0011s*z\f8\u0011i\"r\u0007\u0007xn)oP\u0000\n6-l\u0013}";
        objectArray[91] = "\u007fbR]\bIxk\u000e\u00112X~3\u0015fUD\u0004f\u0018K\u000fDm9\u0000\u0016T49*VNK\t?+\u0016\\2\u000bgg\u0005C\bSj:\u0014,\rW95\u0005\u0016UZd$j\u0016J[a`\u0001@Y[tZ\u0005\u0010\fQv<\u0016\\HH\u0004";
        objectArray[92] = "\bA#\u000be\u0007K\u0017#R\u001c\u0017\u001f\n\u001b\u0002l\u000bvN>Rs\u0018L\u00163\u000fbw";
        objectArray[93] = "\u0002WZpS/\t\u001a\u0001\rFI\u0007\u0010\u00003\u0010 \u0003\u0001\u000fc/ \u0014\n^2F$\u0005\u0005\u000e\r";
        objectArray[94] = "h\u0014!c,:cYz\u001e\u04a0\\=\u0018a&<?=V&|";
        objectArray[95] = "x\t.7`\u0016;\u0012!u\u0010\u04aaAP4!u]*\u0006'!`g";
        objectArray[96] = "Qf\f')?VoPk\u0013(G1U0\u0013>\u0016dS9.:G#]V|~\u0014;F0o2P\"4";
        objectArray[97] = "MO?WbH\u0013Ib\u001e\u0001[NNY\neYHNo\u000bAS_Xk\u001dZPDN\u0002]y[F\bi\u000bj[S2";
        objectArray[98] = "\u0006kV(Qn\u0003 [52|\u0016mc\u0005x\u0013AiV/\bx\u0017zV:2";
        objectArray[99] = "P*AJ2\u0003Rp\u0013\u0007O\u019dl)\f\u001drC\u0005v\u0014@)3QeB\u00186\u000eWd\u0002\nO";
        objectArray[100] = "\tV}QiR\u0002\u001b&,\u04a64Y\u0019 \u0011e]\u0006\u0001}J";
        objectArray[101] = "O * q%[\"~0\u000f|I.!-cN\u001aj}u\u000fyN/y v%GixJ";
        objectArray[102] = "\u0000\u007f8-86\u000b2cP\u0082P\\.3!\"/\b 97";
        objectArray[103] = "\u001fEW\u000b\u00158I\u0003\n_pd\u001az\\\u0001\u00021\u000b\u0004MU\u0000f";
        objectArray[104] = "\u000e\u007f'q<7\u00052|\f\u0489Q\u001b##1&i\u0010~\"o";
        objectArray[105] = "^:[gk\u001dUw\u0000\u001a\u01b4{\u000b6\u001b\"{\u0018\u000bx\\x";
        Object[] objectArray2 = objectArray;
        objectArray[106] = "\t\rx\u000fP\u0011\u0002@#r\u0275w_H-\u0017\u0016\u001c\t[-\u0002";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoShear.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoShear.f[n] = clazz = Class.forName(g[n]);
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
        Field field = AutoShear.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoShear.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoShear.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoShear.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoShear.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoShear.o(clazz3, string2, clazz2)) != null) {
                    AutoShear.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoShear.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoShear.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoShear.D(365177140930690L, 0L);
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
        Method method = AutoShear.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoShear.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoShear.C(l, l2);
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
                clazz3 = AutoShear.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoShear.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoShear.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoShear.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoShear.D(365177140930690L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoShear.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoShear.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoShear.D(365177140930690L, 0L);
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
            if (c == '\u00c8' || c == 'y' || c == '\u00de' || c == '\u00fd') {
                field = AutoShear.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoShear.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoShear.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoShear" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoShear.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoShear.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T get(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

