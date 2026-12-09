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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2708;
import net.minecraft.class_2767;
import net.minecraft.class_2777;
import net.minecraft.class_2793;
import net.minecraft.class_2828;
import net.minecraft.class_3417;
import net.minecraft.class_746;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.invoke43;
import org.rusherhack.client.impl.field503;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ChorusControl
extends ToggleableModule {
    private final BooleanSetting field89;
    private final BooleanSetting field417;
    private class_2338 field119;
    private class_2708 field73;
    private final BooleanSetting field200;
    private boolean field274;
    private final ColorSetting field169;
    private final BindSetting V;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    @Subscribe(stage=Stage.ALL)
    private void string41(EventUpdate object) {
        block32: {
            block27: {
                class_2708 class_27082;
                block31: {
                    Object object2;
                    int n;
                    block30: {
                        int n2;
                        block28: {
                            block29: {
                                Object object3;
                                long l = a ^ 0x781741FE82F8L;
                                n = AutoEat.string85();
                                ChorusControl module_5A0BAB = object3;
                                object3 = object;
                                object = module_5A0BAB;
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (((EventUpdate)object3).getStage() != Stage.ON) break block27;
                                                    n2 = Globals.mc.field_1724.method_6030().method_31574(class_1802.field_8233);
                                                    if (n == 0) break block28;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw ChorusControl.a(class_1512);
                                                }
                                                if (n2 != 0) {
                                                }
                                                break block29;
                                            }
                                            catch (class_151 class_1513) {
                                                throw ChorusControl.a(class_1513);
                                            }
                                            n2 = Globals.mc.field_1724.method_6048();
                                            if (n != 0) {
                                            }
                                            break block28;
                                        }
                                        catch (class_151 class_1514) {
                                            throw ChorusControl.a(class_1514);
                                        }
                                        if (n2 > 15) {
                                        }
                                        break block29;
                                    }
                                    catch (class_151 class_1515) {
                                        throw ChorusControl.a(class_1515);
                                    }
                                    ((ChorusControl)object).field274 = 5 >> 2;
                                }
                                catch (class_151 class_1516) {
                                    throw ChorusControl.a(class_1516);
                                }
                            }
                            try {
                                object2 = object;
                                if (n == 0) break block30;
                                n2 = ((ChorusControl)object2).field274;
                            }
                            catch (class_151 class_1517) {
                                throw ChorusControl.a(class_1517);
                            }
                        }
                        if (n2 == 0) break block32;
                        object2 = object;
                    }
                    try {
                        try {
                            class_27082 = ((ChorusControl)object2).field73;
                            if (n == 0) break block31;
                            if (class_27082 != null) {
                            }
                            break block32;
                        }
                        catch (class_151 class_1518) {
                            throw ChorusControl.a(class_1518);
                        }
                        class_27082 = ((ChorusControl)object).V.getValue();
                    }
                    catch (class_151 class_1519) {
                        throw ChorusControl.a(class_1519);
                    }
                }
                try {
                    if (((IKey)((Object)class_27082)).isKeyDown()) {
                        Globals.mc.field_1724.field_3944.method_11157(((ChorusControl)object).field73);
                        Object object3 = object;
                        ((ChorusControl)object3).field274 = (2 & 5) != 0;
                        ((ChorusControl)object3).field73 = null;
                        return;
                    }
                    break block32;
                }
                catch (class_151 class_15110) {
                    throw ChorusControl.a(class_15110);
                }
            }
            try {
                if (Globals.mc.field_1687 == null) {
                    Object object4 = object;
                    ((ChorusControl)object).field274 = 5 >> 3;
                    ((ChorusControl)object4).field73 = null;
                    ((ChorusControl)object4).field119 = null;
                }
            }
            catch (class_151 class_15111) {
                throw ChorusControl.a(class_15111);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onDisable() {
        block18: {
            ChorusControl module_5A0BAB;
            block19: {
                block20: {
                    ChorusControl module_5A0BAB2;
                    block21: {
                        class_746 class_7462;
                        block22: {
                            int n;
                            block16: {
                                long l = a ^ 0x36EDBE0AD180L;
                                n = AutoEat.invoke21();
                                try {
                                    block17: {
                                        try {
                                            try {
                                                try {
                                                    module_5A0BAB2 = this;
                                                    if (n != 0) break block16;
                                                    if (module_5A0BAB2.field274) break block17;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw ChorusControl.a(class_1512);
                                                }
                                                module_5A0BAB = this;
                                                if (n != 0) break block18;
                                            }
                                            catch (class_151 class_1513) {
                                                throw ChorusControl.a(class_1513);
                                            }
                                            if (module_5A0BAB.field73 == null) break block19;
                                        }
                                        catch (class_151 class_1514) {
                                            throw ChorusControl.a(class_1514);
                                        }
                                    }
                                    module_5A0BAB2 = this;
                                }
                                catch (class_151 class_1515) {
                                    throw ChorusControl.a(class_1515);
                                }
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            if (n != 0) break block20;
                                            if (module_5A0BAB2.field73 == null) break block21;
                                        }
                                        catch (class_151 class_1516) {
                                            throw ChorusControl.a(class_1516);
                                        }
                                        class_7462 = Globals.mc.field_1724;
                                        if (n != 0) break block22;
                                    }
                                    catch (class_151 class_1517) {
                                        throw ChorusControl.a(class_1517);
                                    }
                                    if (class_7462 == null) break block21;
                                }
                                catch (class_151 class_1518) {
                                    throw ChorusControl.a(class_1518);
                                }
                                class_7462 = Globals.mc.field_1724;
                            }
                            catch (class_151 class_1519) {
                                throw ChorusControl.a(class_1519);
                            }
                        }
                        class_7462.field_3944.method_11157(this.field73);
                    }
                    module_5A0BAB2 = this;
                }
                this.field274 = (3 ^ 3) != 0;
                module_5A0BAB2.field73 = null;
            }
            module_5A0BAB = this;
        }
        module_5A0BAB.field119 = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void invoke12(EventPacket$Send object) {
        block13: {
            Object object2;
            block14: {
                boolean bl;
                int n;
                block12: {
                    long l = a ^ 0x6929FAC59F56L;
                    n = AutoEat.string85();
                    ChorusControl module_5A0BAB = object3;
                    Object object3 = object;
                    object = module_5A0BAB;
                    try {
                        try {
                            try {
                                bl = ((ChorusControl)object).field274;
                                if (n == 0) break block12;
                                if (!bl) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw ChorusControl.a(class_1512);
                            }
                            object2 = object3;
                            if (n == 0) break block14;
                        }
                        catch (class_151 class_1513) {
                            throw ChorusControl.a(class_1513);
                        }
                        bl = ((EventPacket)object2).getPacket() instanceof class_2793;
                    }
                    catch (class_151 class_1514) {
                        throw ChorusControl.a(class_1514);
                    }
                }
                try {
                    block15: {
                        try {
                            try {
                                if (bl) break block15;
                                object2 = object3;
                                if (n == 0) break block14;
                            }
                            catch (class_151 class_1515) {
                                throw ChorusControl.a(class_1515);
                            }
                            if (!(((EventPacket)object2).getPacket() instanceof class_2828)) break block13;
                        }
                        catch (class_151 class_1516) {
                            throw ChorusControl.a(class_1516);
                        }
                    }
                    object2 = object3;
                }
                catch (class_151 class_1517) {
                    throw ChorusControl.a(class_1517);
                }
            }
            ((EventCancellable)object2).setCancelled((3 & 5) != 0);
        }
    }

    public ChorusControl() {
        super("ChorusControl", "Know where chorus fruit will teleport you", ModuleCategory.PLAYER);
        long l = a ^ 0x1AB103CBB88DL;
        long unused0 = 0x687F8D01DC9FEEDEL ^ l;
        long unused1 = 0x21EBBFB7FBA1D64DL ^ l;
        ChorusControl module_5A0BAB = this;
        long unused2 = 0x56CEDF25EF076418L ^ l;
        this.V = new BindSetting("Accept", new KeyboardKey((int)257));
        ChorusControl module_5A0BAB2 = this;
        long unused3 = 0x2AD4F8994F16D20DL ^ l;
        module_5A0BAB.field89 = new BooleanSetting("Others", (3 ^ 3) != 0);
        ChorusControl module_5A0BAB3 = this;
        long unused4 = 0x73FB8E2DB7B85F92L ^ l;
        this.field417 = new BooleanSetting("k[Q", (3 & 5) != 0);
        ChorusControl module_5A0BAB4 = this;
        long unused5 = 0x2CE767BBDBE59D28L ^ l;
        this.field200 = new BooleanSetting("Tracer", (3 & 4) != 0);
        ChorusControl module_5A0BAB5 = this;
        long unused6 = 0x7A2D3B16B7BB4A61L ^ l;
        this.field169 = new ColorSetting("j[E[[", Color.GREEN);
        Setting[] settingArray = new Setting[5];
        settingArray[5 >> 3] = this.V;
        settingArray[2 ^ 3] = this.field89;
        settingArray[2] = this.field417;
        settingArray[3] = this.field200;
        settingArray[4] = this.field169;
        this.registerSettings(settingArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field142(EventRender3D eventRender3D) {
        block22: {
            boolean bl;
            class_243 class_2432;
            int n;
            long l;
            block23: {
                ChorusControl module_5A0BAB;
                block24: {
                    ChorusControl module_5A0BAB2;
                    int n2;
                    block21: {
                        block19: {
                            block20: {
                                l = a ^ 0x6AEF0C7744BAL;
                                module_5A0BAB = iRenderer3D;
                                IRenderer3D iRenderer3D = eventRender3D.getRenderer();
                                n2 = invoke43.string85();
                                module_5A0BAB2 = module_5A0BAB;                                module_5A0BAB2 = module_5A0BAB2;
                                iRenderer3D.begin(eventRender3D.getMatrixStack());
                                n = ColorUtils.transparency(((ColorSetting)((Object)ChorusControl.e("E", (Object)module_5A0BAB3, (long)6014040298102221504L, (long)l))).getValueRGB(), (int)64);
                                try {
                                    try {
                                        try {
                                            try {
                                                if (n2 == 0) break block19;
                                                if (!((Boolean)((Setting)((Object)ChorusControl.e("E", (Object)module_5A0BAB2, (long)6015762393764323315L, (long)l))).getValue()).booleanValue()) break block20;
                                            }
                                            catch (class_151 class_1512) {
                                                throw (Throwable)ChorusControl.e("\u00ea", (Object)class_1512, (long)6013103743701903182L, (long)l);
                                            }
                                            module_5A0BAB2 = module_5A0BAB;
                                            if (n2 == 0) break block19;
                                        }
                                        catch (class_151 class_1513) {
                                            throw (Throwable)ChorusControl.e("\u00ea", (Object)class_1513, (long)6013103743701903182L, (long)l);
                                        }
                                        if (ChorusControl.e("E", (Object)module_5A0BAB2, (long)6013169492958021085L, (long)l) == null) break block20;
                                    }
                                    catch (class_151 class_1514) {
                                        throw (Throwable)ChorusControl.e("\u00ea", (Object)class_1514, (long)6013103743701903182L, (long)l);
                                    }
                                    boolean bl2 = (5 >> 2) != 0;
                                    iRenderer3D.drawBox((class_2338)((Object)ChorusControl.e("E", (Object)module_5A0BAB, (long)6013169492958021085L, (long)l)), bl2, bl2, (int)((class_2338)n));
                                }
                                catch (class_151 class_1515) {
                                    throw (Throwable)ChorusControl.e("\u00ea", (Object)class_1515, (long)6013103743701903182L, (long)l);
                                }
                            }
                            module_5A0BAB2 = module_5A0BAB;
                        }
                        try {
                            try {
                                if (n2 == 0) break block21;
                                if (ChorusControl.e("E", (Object)module_5A0BAB2, (long)6014117586058376437L, (long)l) == null) break block22;
                            }
                            catch (class_151 class_1516) {
                                throw (Throwable)ChorusControl.e("\u00ea", (Object)class_1516, (long)6013103743701903182L, (long)l);
                            }
                            module_5A0BAB2 = module_5A0BAB;
                        }
                        catch (class_151 class_1517) {
                            throw (Throwable)ChorusControl.e("\u00ea", (Object)class_1517, (long)6013103743701903182L, (long)l);
                        }
                    }
                    class_2432 = ((class_2708)((Object)ChorusControl.e("E", (Object)module_5A0BAB2, (long)6014117586058376437L, (long)l))).comp_3228().comp_3148();
                    try {
                        try {
                            bl = (Boolean)((Setting)((Object)ChorusControl.e("E", (Object)module_5A0BAB2, (long)6012338957887427869L, (long)l))).getValue();
                            if (n2 == 0) break block23;
                            if (!bl) break block24;
                        }
                        catch (class_151 class_1518) {
                            throw (Throwable)ChorusControl.e("\u00ea", (Object)class_1518, (long)6013103743701903182L, (long)l);
                        }
                        boolean bl3 = (3 >> 1) != 0;
                        iRenderer3D.drawBox(class_2432.field_1352, class_2432.field_1351, class_2432.field_1350, 1.0, 2.0, 1.0, bl3, bl3, n);
                    }
                    catch (class_151 class_1519) {
                        throw (Throwable)ChorusControl.e("\u00ea", (Object)class_1519, (long)6013103743701903182L, (long)l);
                    }
                }
                bl = (Boolean)((Setting)((Object)ChorusControl.e("E", (Object)module_5A0BAB, (long)6016070427168641671L, (long)l))).getValue();
            }
            try {
                if (bl) {
                    iRenderer3D.setLineWidth(((Float)field503.field307.invoke105.getValue()).floatValue());
                    iRenderer3D.drawLine(field503.string157(), class_2432.method_1031(0.5, 1.0, 0.5), (int)((class_243)n));
                }
            }
            catch (class_151 class_15110) {
                throw (Throwable)ChorusControl.e("\u00ea", (Object)class_15110, (long)6013103743701903182L, (long)l);
            }
        }
        iRenderer3D.end();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string7(EventPacket$Receive object) {
        Object object2;
        ChorusControl module_5A0BAB;
        block31: {
            ChorusControl module_5A0BAB2;
            int n;
            block30: {
                Object object3;
                block29: {
                    boolean bl;
                    block27: {
                        block28: {
                            Object object4;
                            block25: {
                                block26: {
                                    long l = a ^ 0x56D991B1DC2DL;
                                    n = AutoEat.invoke21();
                                    module_5A0BAB = object4;
                                    object4 = ((EventPacket)object).getPacket();
                                    try {
                                        bl = object4 instanceof class_2708;
                                        if (n != 0) break block25;
                                        if (!bl) break block26;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ChorusControl.a(class_1512);
                                    }
                                    class_2708 class_27082 = (class_2708)object4;
                                    try {
                                        try {
                                            if (n != 0) return;
                                            if (!module_5A0BAB.field274) return;
                                        }
                                        catch (class_151 class_1513) {
                                            throw ChorusControl.a(class_1513);
                                        }
                                        module_5A0BAB.field73 = class_27082;
                                        ((EventCancellable)object).setCancelled((5 >> 2) != 0);
                                        return;
                                    }
                                    catch (class_151 class_1514) {
                                        throw ChorusControl.a(class_1514);
                                    }
                                }
                                object4 = ((EventPacket)object).getPacket();
                                bl = object4 instanceof class_2767;
                            }
                            try {
                                if (n != 0) break block27;
                                if (!bl) break block28;
                            }
                            catch (class_151 class_1515) {
                                throw ChorusControl.a(class_1515);
                            }
                            class_2767 class_27672 = (class_2767)object4;
                            try {
                                try {
                                    bl = (Boolean)module_5A0BAB.field89.getValue();
                                    if (n != 0) break block27;
                                    if (!bl) break block28;
                                }
                                catch (class_151 class_1516) {
                                    throw ChorusControl.a(class_1516);
                                }
                                if (class_27672.method_11894().comp_349() != class_3417.field_14890) return;
                            }
                            catch (class_151 class_1517) {
                                throw ChorusControl.a(class_1517);
                            }
                            object4 = new class_2338((int)class_27672.method_11890(), (int)class_27672.method_11889(), (int)class_27672.method_11893());
                            try {
                                class_2338 class_23382;
                                if (GlobalsImpl12.T(class_23382) <= 1.0f) {
                                    return;
                                }
                            }
                            catch (class_151 class_1518) {
                                throw ChorusControl.a(class_1518);
                            }
                            module_5A0BAB.field119 = object4;
                            return;
                        }
                        object3 = object4 = ((EventPacket)object).getPacket();
                        try {
                            if (n != 0) break block29;
                            bl = object3 instanceof class_2777;
                        }
                        catch (class_151 class_1519) {
                            throw ChorusControl.a(class_1519);
                        }
                    }
                    if (!bl) return;
                    object3 = object4;
                }
                object = (class_2777)object3;
                try {
                    try {
                        module_5A0BAB2 = module_5A0BAB;
                        if (n != 0) break block30;
                        if ((Boolean)module_5A0BAB2.field89.getValue() == false) return;
                    }
                    catch (class_151 class_15110) {
                        throw ChorusControl.a(class_15110);
                    }
                    module_5A0BAB2 = module_5A0BAB;
                }
                catch (class_151 class_15111) {
                    throw ChorusControl.a(class_15111);
                }
            }
            if (module_5A0BAB2.field119 == null) return;
            object2 = object4 = Globals.mc.field_1687.method_8469(((class_2777)object).comp_3237());
            try {
                if (n != 0) break block31;
                if (object2 == null) return;
            }
            catch (class_151 class_15112) {
                throw ChorusControl.a(class_15112);
            }
            object2 = object4;
        }
        try {
            if (!(Math.sqrt(((class_1297)object2).method_5649(module_5A0BAB.field119.method_10263(), module_5A0BAB.field119.method_10264(), module_5A0BAB.field119.method_10260())) <= 1.0)) return;
            module_5A0BAB.field119 = null;
            return;
        }
        catch (class_151 class_15113) {
            throw ChorusControl.a(class_15113);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3E04;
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
                throw new RuntimeException("org/rusherhack/client/impl/ChorusControl", exception);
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
            ChorusControl.c[n2] = ChorusControl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ChorusControl.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ChorusControl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x24BE;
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
                throw new RuntimeException("org/rusherhack/client/impl/ChorusControl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ChorusControl.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ChorusControl.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ChorusControl" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 40;
            case 1 -> 46;
            case 2 -> 10;
            case 3 -> 5;
            case 4 -> 59;
            case 5 -> 54;
            case 6 -> 25;
            case 7 -> 36;
            case 8 -> 32;
            case 9 -> 57;
            case 10 -> 17;
            case 11 -> 43;
            case 12 -> 30;
            case 13 -> 15;
            case 14 -> 45;
            case 15 -> 34;
            case 16 -> 12;
            case 17 -> 38;
            case 18 -> 47;
            case 19 -> 18;
            case 20 -> 51;
            case 21 -> 33;
            case 22 -> 20;
            case 23 -> 28;
            case 24 -> 3;
            case 25 -> 6;
            case 26 -> 21;
            case 27 -> 22;
            case 28 -> 35;
            case 29 -> 27;
            case 30 -> 2;
            case 31 -> 29;
            case 32 -> 48;
            case 33 -> 55;
            case 34 -> 8;
            case 35 -> 50;
            case 36 -> 11;
            case 37 -> 39;
            case 38 -> 31;
            case 39 -> 14;
            case 40 -> 13;
            case 41 -> 53;
            case 42 -> 24;
            case 43 -> 19;
            case 44 -> 60;
            case 45 -> 56;
            case 46 -> 26;
            case 47 -> 58;
            case 48 -> 44;
            case 49 -> 42;
            case 50 -> 41;
            case 51 -> 7;
            case 52 -> 61;
            case 53 -> 1;
            case 54 -> 16;
            case 55 -> 49;
            case 56 -> 9;
            case 57 -> 0;
            case 58 -> 52;
            case 59 -> 62;
            case 60 -> 37;
            case 61 -> 4;
            case 62 -> 23;
            default -> 63;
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
        ChorusControl.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "xoJL'WduH\u0010=Ctv\u0003\u00019KrsYL<Ogq\u0003\u025e";
        objectArray[1] = "5_B\u0003Qj5_U_]e/\u0014UA]p(e\u0004\u001e\u000f;";
        objectArray[2] = "9A\b*B}9A\u001fvNr#\n\u001fhNg${O5\u001f";
        objectArray[3] = "\u0000y\n93\u001d\u0000y\u001de?\u0012\u001a2\u001d{?\u0007\u001dCI#h";
        objectArray[4] = "?3;\\\u0017$#)9\u0000\r03*r\u0011\t85/(\\\f< -r\u026a";
        objectArray[5] = Integer.TYPE;
        ChorusControl.k[5] = "java/lang/Integer";
        objectArray[6] = ":Gqh\fP:Gf4\u0000_ \ff*\u0000J'}3uU";
        objectArray[7] = "`Zo_ty`Zx\u0003xvz\u0011x\u001dxc}`)F)(";
        objectArray[8] = Void.TYPE;
        ChorusControl.k[8] = "java/lang/Void";
        objectArray[9] = Boolean.TYPE;
        ChorusControl.k[9] = "java/lang/Boolean";
        objectArray[10] = "\u00018KM\u0018\u0015\u001d\"I\u0011\u0002\u0001\r!\u0002\u0000\u0006\t\u000b$XM\u000b\u0010\u0007dk\u000f\u0005\u0002\u000f&_";
        objectArray[11] = "W\u001a\u001d\u0017kYW\u001a\nKgVMQ\nUgCJ X\f7";
        objectArray[12] = "+\u0000/Co\n+\u00008\u001fc\u00051K8\u0001c\u00106:mU:S";
        objectArray[13] = "p?\u0010y~\n{0\u00016\u001f\u0004p;\u0005l";
        objectArray[14] = "V:\u0002UR\fJ \u0000\tH\u0018Z#K\u0018L\u0010\\&\u0011Ub";
        objectArray[15] = "<z'\u0012NC<z0NBL&10PBY!@a\u000f\u001b\u0018";
        objectArray[16] = Float.TYPE;
        ChorusControl.k[16] = "java/lang/Float";
        objectArray[17] = "G\u0004Eb2mG\u0004R>>b]OR >wZ>\u0003{h3";
        objectArray[18] = "I*yG_nU0{\u001bEzE30\nBiCvm\fYoO6yG~~R,w\u0007J";
        objectArray[19] = "GDv@1nGDa\u001c=a]\u000fa\u0002=tZ~0Yj0";
        objectArray[20] = Double.TYPE;
        ChorusControl.k[20] = "java/lang/Double";
        objectArray[21] = "bF$Y\f\u001d~\\&\u0005\u0016\tn_m\u0014\u0012\u0001hZ7Y\u001f\u0018d\u001a&\u0001\u001b\u0006yGm\u0019\u001b\u001cz[1\u001cP-{Q-\u0003.\tn_&\u0003";
        objectArray[22] = "\u001dT0pP$\u001dT',\\+\u0007\u001f'2\\>\u0000nvk\u0004{";
        objectArray[23] = "\u001b1'6e]\u001b10jiR\u0001z0tiG\u0006\u000be+0";
        objectArray[24] = ".I]~na%FL1\u0002b+DN~.";
        objectArray[25] = "\u000b[\u007faF7\u0017A}=\\#\u0007B6,[0\u0001\u0007}9Q,\u0010\u0007l6D'Jln*Z6'Hv,Q.\bHz#Q";
        objectArray[26] = " cIw*$ c^+&+:(^5&>=Y\u000emvz";
        objectArray[27] = "\u0017\u0019\u00033\u0018f\u0017\u0019\u0014o\u0014i\rR\u0014q\u0014|\n#D)D;";
        objectArray[28] = "+z R4<+z7\u000e83117\u00108&6@eN`b";
        objectArray[29] = "0R\u0011\u007f\u0010e,H\u0013#\nq<KX2\rb:\u000e\u00054\u0016d6N\u0011\u007f \u007f0L\u00130\fC:T\u00028\fw";
        objectArray[30] = "\u0011W1w\u007f\u000e\u001aX 8\u001c\u0003\u000f^";
        objectArray[31] = "v\u0000a\u0019\u0015Fj\u001acE\u000fRz\u0019(T\u000bZ|\u001cr\u0019\u0006Cp\\tR\tW|\u0000(~5Vw\u0016cE\u0002A*6";
        objectArray[32] = "\\;;@ah@!9\u001c{|P\"r\r\u007ftV'(@zpC%r\u04f9";
        objectArray[33] = "OYSI\u000e{OYD\u0015\u0002tU\u0012D\u000b\u0002aRc\u0015SP";
        objectArray[34] = "\u0010oz\u000e1\u000f\fuxR+\u001b\u001cv3C/\u0013\u001asi\u000e\"\n\u00163nE7\u000e\u0016sz\u000e\u0000\u0015\u0013ros&\u000e\u000btsG";
        objectArray[35] = "\u0006M@:DZ\u001aWBf^N\nT\twY]\f\u0011R`_C\u001a\u0011d{Z@\u001bjS}Z\\";
        objectArray[36] = "|s/g8\u001f`i-;\"\u000bpjf*&\u0003vo<g+\u001az/-?/\u0004grf;/\u0004wd:g\u000f\u001cvo<\u001b/\u0004wd:z\u000e";
        objectArray[37] = "|\u000fjAh;|\u000f}\u001dd4fD}\u0003d!a5/_4j ";
        objectArray[38] = "~n\r\\\u001d0~n\u001a\u0000\u0011?d%\u001a\u001e\u0011*cTMGHn";
        objectArray[39] = "\tCW\rE\u001b\u0015YUQ_\u000f\u0005Z\u001e@X\u001c\u0003\u001fCFC\u001a\u000f_W\ry\u001b\u000bSUQd\u000b\u0012EYMP";
        objectArray[40] = "O;2@\u000f5D4#\u000fg5J;0";
        objectArray[41] = "\u001bi\u000ew\r\u0003\u0007s\f+\u0017\u0017\u0017pG:\u0013\u001f\u0011u\u001dw\u001e\u0006\u001d5\u001c-\u0016\u001a\u00075 7\u000f\u0003\u0000Y\u001c0\u0013\u0012\u0011i";
        objectArray[42] = " \\P#\u001a\u001f+SAlg\u00078TH%";
        objectArray[43] = "\u0004Qsa\u0018{\u0018Kq=\u0002o\bH:,\u0006g\u000eM`a\u000b~\u0002\rg*\u001ez\u0002Msa(g\u0005GG*\u001ez\u0002Ms";
        objectArray[44] = "5\u0006\u001dd\tA)\u001c\u001f8\u0013U9\u001fT)\u0017]?\u001a\u000ed\u001aD3Z\u001c/\u001a@/\u0006\u001fd\u0016[>\u0001\u0016/Uy5\u0010\u000f&\u001e";
        objectArray[45] = "cD ]\b]J}<G\n\u0001Pi,DA\u0010Wz*\u0001\u001c\u0016L|&A\b]km;[\u0006\u001d_3";
        objectArray[46] = "!\b\u0005\u0016NS<\u001d]4\u000f^$\u001b";
        objectArray[47] = "ueYU;Bi\u007f[\t!Vy|\u0010\u0018%^\u007fyJU(Gs9K\u0012grvrS\u001e'CXvM\u001e";
        objectArray[48] = "\u0011\u000ew2Fc\r\u0014un\\w\u001d\u0017>\u007fX\u007f\u001b\u0012d2Uf\u0017RvyUb\u000b\u000eu2Yy\u001a\t|y\u001a[\u0011\u0018epQU\u001f\bu{[d\u0007";
        objectArray[49] = "\u0013vk6\\E\u000flijFQ\u001fo\"{AB\u0019*nq@TRoia\u0000y7au";
        objectArray[50] = "\u0018yN!9]\u0018yY}5R\u00022Yc5G\u0005C\u000b7d\u0006";
        objectArray[51] = "T \u000f\u0015a\u0013T \u0018Im\u001cNk\u0018Wm\tI\u001aJ\f5H";
        objectArray[52] = "L\u0007kK#%L\u0007|\u0017/*VL|\t/?Q=.Rwu";
        objectArray[53] = "%}c#\"(9ga\u007f8<)d*n?//!a{53>!wy1:/!Wy1:/";
        objectArray[54] = ".\u000fIT<\u00192\u0015K\b&\r\"\u0016\u0000\u0019\"\u0005$\u0013ZT/\u001c(SK\f+\u00025\u000e\u0000\u0019\"\u0005$\u0013ZT\u000b\u001a$\u0013Z/>\b \tK";
        objectArray[55] = "\"\u00034\u00136\u000e'P9A\u000fiKV>\u00075VwBl\u000355!Z?\u0002u\u000e9R4\u0001\u000f";
        objectArray[56] = "v\u0013\\k\u0013\u0002cCFou\rz\u001cCVN\\&F;=N\u0018~\u0003R{LVfy";
        objectArray[57] = "\u000b\u0015y\u00143h\u0000\u001dtH\n2\u00012d\u0004F4\u0005\u0017\tKk:J\u00129\f29\u0019q";
        objectArray[58] = "-S\u001bm\u0001\u001e*GFsmK/Gw2RYqEMr\u0010Zv+";
        objectArray[59] = "t\u0003pbe*y\rm5\u0015\"r\u000eS5q0rr<8+3|\u0016m?*p\u001f";
        objectArray[60] = "2\u0019\u000b\u0001\u000e\u001bm\u0004\u0000Ua\u02e7W\u0019\u000b\n\u000f\u00103F\u0016\u0001[";
        objectArray[61] = "d&j\u0005%-c27\u001bIyz7y (sm^`_0e8n=\tu.\u00008=\u001d9-0ekXr\u0015<ex\u00073|zg6\u001fI+?!>\nsk}\"9d";
        objectArray[62] = "Z3xh`uT5#a\u0010&YsCz{*Ys\u001b}\u007f+^4!mb.\u0004\u000f";
        objectArray[63] = "\u0015\u000b{0\\5\u001dKl-#9\u001e\fN8G+\u001e*_\u001b#jH\u000es+J,J@kQ";
        objectArray[64] = "\u000f\u0007SjY \bYWke\u010d4T\u000b.\u00063]\u0012\t`\u001eI";
        objectArray[65] = "n=*a^%8o{Z\u0392_j:b\"\u00160dew?";
        objectArray[66] = "Wx!Ih=Pde\u0012\u000b?\u0006h{\u0012g\rR-\"H4ZVuk\b;$\u000b{v\u0013\u000bdTk#\u001b1$\u0016h$u";
        objectArray[67] = "\u001c+Sw\u0003?C-\u0017~y(D;J\".\u007f\u001bf\u0011N\u0016xU$G\u007f\u0015>_.";
        objectArray[68] = "Z<\t\n+\u0011\u0007jLA\u0013DQ{\u0010\u001d\u007fv\u0005?KC\u0013L\u0004>\u0012G-\u001fL7\rz~\u0019\u0005eMD-Q\fzp\u0017+\u0018^:NDc\u0011A\u0007\u0016AjQ\u00047K\u0017/\u001a<";
        objectArray[69] = "xgS+NOxbA?7\u0014\u007f>U4^\u0018F0U$Z~&8XiTNaa[:7";
        objectArray[70] = "\u007f)\"\u0013L: *!H3*b=!\fK?b9!\u001cBV$o9\u0014I?bmw\f3j#*$\rZ,!d<w\u000fmf7=\u001eIo(/G";
        objectArray[71] = " \f\u0012=\u0003=}ZWv;c'Z\u000f!l4}\nRMV5\u007fUVs\u0005}vJ";
        objectArray[72] = "\u0000\u0011\u0018&k\u0006\u001a\u001aY}\u0010G\r\u0014#wvW\r\f\fs|<^\t\u0001.s\f\u0019P\u0002}\u0010\u0002_\u0017Pp*B\u001d\u0014W\u001e";
        objectArray[73] = "\\\u007fF(X\u001dXp^>\"my^s\b\"]OkX4\u001dY@sN";
        objectArray[74] = "LS%1\u000e\u000e\u001a\u0001t\nWt\u001bY!i\u0004\u0012\u0014\u0014/l>D\u001aV|0XKWXy\n";
        objectArray[75] = "h=YD\u0018A(n\\VvJ}xmX\u0010I}~ZOvAhhVYNF|5H5";
        objectArray[76] = "\n@;HN?@F9C+\u001d>dRlqE\n@;HN?@F9C";
        objectArray[77] = "K\u0015 sF|\u001dGqH\u0125\u0006Q_wxHiG\u0014v";
        objectArray[78] = "\u0014kiKC\u007f\u00171aN,v\u000bhx|\u0017$P=\u0000M\u0017d\u001c50\u0010A!W\r";
        objectArray[79] = "%\"\r\u001d'-&d\u0007\u0017Ny'`\u001d\b\"Kz C^N qb\u001e\u0015'fs,\u0006o,{:wF\u001e*vq}}";
        objectArray[80] = "*}LODaw+\t\u0004|?-+QS+hw{\u000f?\u0011iu$\b\u0001B!|;";
        objectArray[81] = "A+#b]TW`\"R\u0006V@:)>4\u0002\u0004`pic\u0007\u0007$-(\nA\u0005j5R";
        objectArray[82] = "ZwmN8\u001d\u001a$h\\V\u0016O2FV*\u0003C>XC?\u0012ANz\\<\u0002^u3@m\u001a\"";
        objectArray[83] = "_+\u00144B\r_.\u0006 ;BVq\u000b+|R?+\u0017/\u000b_\u000flN,X<_+\u00144B\r_.\u0006 ;";
        objectArray[84] = "Xv1QkY^t=V\u0001G\u000fi0Hmu\\-k\u0017\u0001\u001bZ%>Q9_S/,M\u0001";
        objectArray[85] = " \u0005Q\u0016.,}\u000bL\r\u001e9z\u0001Y<%h'T!\u0013x;}\u000bC\u0010\"3xd";
        objectArray[86] = "\"[W\u0014\u0002z%O\n\nn.<JD?\t2FN\u0003L\f\u007fx\u001dKE\u0013B+\u001b\u0002\u0017S|xS\u000b\bn/~\u001aYHP|6\u0013Fu\u0003z\u007fA\u0006KP2v^;\u0018V{$\u001e\u0005K\u001er;#VMW {\u001d\u0005\u0005^?F\u001dZ\u001c^!vZ\u0003\u001f\rBxBRE\rr?\u001bQ\u0016n~}]X\u000f\u00078\u007f\u0013@uP}9\u001bUO\u0010?:\u001c;";
        objectArray[87] = "ID\u00007O\u0010\u0002\u0001\u0004:\u0001+7:}j\u0005V\u0014\u000eF!@R\u0019@";
        objectArray[88] = "8)~\u0000\u0006vn{/;\u012d\fbs4F\u0006r?})]";
        objectArray[89] = "_k\u0013Bh\u000f\t9By\u01fbu^+B\u0018'\u0016VkU\u0005";
        objectArray[90] = ")L\u007f7\u0004Z\u007f\u001e.\f\u0264 p\u0016,<W\u00107O/o";
        objectArray[91] = "O2(JCwEg*\t#~Ry14N=\u0012ap\n\u001du\u001b~MY\u001b<I>s\nS5V\u0003";
        objectArray[92] = "*E\u001c\u0002\u0011w\u007f\u001c^Epu+PE\u001a\u001cG\u007f\u0015\u0015LL\u0010vO@\u0014\u0010ty\\\u001fDp";
        objectArray[93] = "2.TW/\u0005(2LTW\u0014,;C\u0016\t\u0013,!Gj=\u001f'!PQ%\u0017,\"*";
        objectArray[94] = "\u00069=oQa\u001b6?:+vy:y0P8A<xz\u001aZ\u0005<9qIb\u0003=s;+";
        objectArray[95] = "[^aef2TM>5\u0006=\fX|[=jZ=5h8(\bYdo9kk";
        objectArray[96] = "c%\u0015V\u0019hun\u0014fBjb4\u001f\np>&nF^';%*\u001b\u001cN}'d\u0003f";
        objectArray[97] = ">_YZ\u007fXaY\u001dS\u0005OfO@\u000fR\u00188\u0018\u0018c?Bf\\N\u00189@j[";
        objectArray[98] = "\fzu \u0013\u000eY#7gr\f\ro,8\u001e>Y*|oCi\r+u=OW^c|\"r";
        objectArray[99] = "-6\u0003w$q4n\u0001l\u001b2V/\u00000`|n)\u0001z*\u001e*)@qy&,(\n;\u001b";
        objectArray[100] = "Y\u0006\r>hN_\u0004\u00019\u0002P\u000e\u0019\f'nb]]Pp\u0002\tX\u001b\u000f:kOZU\u0017@";
        objectArray[101] = "Tu\u0011h<7\u0002'@SRMN$K3v T7P!";
        objectArray[102] = "xPjH,J-\t(\u000fMHyE3P!z-\u0000c\u0006u-y\u0001jUp\u0013*IcJM";
        objectArray[103] = "\t\u001b\u000fBQU\u0001_\bDH8_O\r|WQ_Oq\u001e\u0013ETPJUVAY\u001eq";
        objectArray[104] = "-xCQ$\u0010,}\u0003[J\u0004>,\u0018F6\u0013)\u0018\u0014A6\u001f5,\u0002=4\u001b!8\u0014\\1\u0013=(y\u0003u\u0001k-CC7\u0002lC";
        objectArray[105] = "m?gl%m)6m~9U1j+b<9\u0003<n?diTu'?8ief<l*Ujf>28e-?=a[";
        objectArray[106] = "`SE\u001dI\u001a=\u0005\u0000VqDg\u0005X\u0001&\u0013=U\u0004m\u001c\u0012?\n\u0001SOZ6\u0015";
        objectArray[107] = ")H\u000fd(s.\\RzD'7Y\u001cO#;MM\u0012htu\"[YiDu,YSft2uZ\u0000\u0005z*$\u0000\u00005=s'Sc9\u007f5.J\n\u007f}{60]:;s#\n\u001dx8tM";
        objectArray[108] = ";]sp\u0003\u0005=\u00174\"lP;\u0001mv;\u0007f\\8\"l\\b\u0013ovR\u00075\u00019";
        objectArray[109] = "%7\"!6\u0011\"i& \n\u03b2\u001edzei\u0002w\"x+qx";
        objectArray[110] = "!p9MzH'}rGA\\.k)A-n~)u\u0017AT{.+\u001b\u007f\u00073'4&,\u0001zut\u0018\u007fIsjIKy\u0000!*w\u00181\t>\u0017$\u001ex[~)wVqDC";
        objectArray[111] = "NR\ny -\u0000P\u000e/\u001d ]\u0001\u000f$J~\u0006WPHo>\u0001\u000fWy|%R\u001d";
        objectArray[112] = "@u\u0018\u0014f*\u0016'I/\u0170PDrPW.?J-EJ";
        objectArray[113] = "j7Vdt\u0005m#\u000bz\u0018Wc [c\u0018Dm%Ay#\rqtY\u0005&\u0002qwT?f@rp:";
        objectArray[114] = "@\u0006Q^\u0006(F\u0004]Yl=\u001b\bTL;hKY\f P?@YSGW#\u0004\u0002";
        objectArray[115] = "\u000b\r\u007fF.\u0001T\u0010t\u0012A\u051cn\u000e!Q1]^Sw\u0014ze";
        objectArray[116] = "-!\u001banH{sJZ\u01b52)&S\"&]'yF?";
        objectArray[117] = "Z\\'kSw\u0005A,?<\u048d?C'i\u0000u\u000eFsb\u0006";
        objectArray[118] = "NAG1\r.\u001b\u0018\u0005vl,OT\u001e)\u0000\u001e\u001b\u0011N\u007fWIO\u0010G,Qw\u001cXN3l";
        objectArray[119] = "&-\u001d>\u0006-!9@ jn/)5>\fx\u001d4\u001d#\n\u0015(0\u001e\"\u0010.08\u0015!j+}*I1Pk?)N_";
        objectArray[120] = "( \u0013CD-p%A[.v|BFWS*m;\u0019Q\u0017#";
        Object[] objectArray2 = objectArray;
        objectArray[121] = "NQho4\fX\u001ai_o\u000eO@b3]Z\u000b\u001a;c\n_\b^f%c\u0019\n\u0010~_";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ChorusControl.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ChorusControl.j[n] = clazz = Class.forName(k[n]);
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
        Field field = ChorusControl.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ChorusControl.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ChorusControl.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ChorusControl.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ChorusControl.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ChorusControl.o(clazz3, string2, clazz2)) != null) {
                    ChorusControl.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ChorusControl.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ChorusControl.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ChorusControl.D(973821828724097L, 0L);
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
        Method method = ChorusControl.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ChorusControl.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ChorusControl.C(l, l2);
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
                clazz3 = ChorusControl.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ChorusControl.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ChorusControl.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ChorusControl.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ChorusControl.D(973821828724097L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ChorusControl.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ChorusControl.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ChorusControl.D(973821828724097L, 0L);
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
            if (c == 'E' || c == 'p' || c == 'X' || c == '\u00cd') {
                field = ChorusControl.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ChorusControl.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ChorusControl.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ChorusControl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ChorusControl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ChorusControl.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ChorusControl.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

