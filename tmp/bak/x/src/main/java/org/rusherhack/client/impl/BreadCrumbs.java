/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.io.File;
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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_2828;
import net.minecraft.class_2833;
import net.minecraft.class_5321;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.Rusherhack$84;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ModuleCommand$9;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BreadCrumbs
extends ToggleableModule {
    private final BooleanSetting field24;
    private static final File field275;
    private final ColorSetting field633;
    private final NumberSetting<Integer> field304;
    private final NumberSetting<Float> field400;
    private final List<Rusherhack$84> field345;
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
    private void string80(EventUpdate object) {
        block9: {
            CallSite callSite;
            CallSite callSite2;
            long l;
            block7: {
                CallSite callSite3;
                block8: {
                    l = a ^ 0x7E99484920B4L;
                    callSite3 = BreadCrumbs.e("\u00ba", (long)4953198559770029071L, (long)l);
                    BreadCrumbs module_C25ED6 = object2;
                    Object object2 = object;
                    object = module_C25ED6;
                    try {
                        callSite2 = BreadCrumbs.e("a", (Object)((Integer)((Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)4953659955416201857L, (long)l), (long)4944966884062274420L, (long)l))), (long)4952086976183903484L, (long)l);
                        if (callSite3 == null) break block7;
                        if (callSite2 != false) break block8;
                    }
                    catch (class_151 class_1512) {
                        throw BreadCrumbs.e("\u00ba", (Object)class_1512, (long)4947066373261928045L, (long)l);
                    }
                    return;
                }
                try {
                    callSite = BreadCrumbs.e("H", (Object)object, (long)4953121841128055435L, (long)l);
                    if (callSite3 == null) break block9;
                    callSite2 = BreadCrumbs.e("a", (Object)callSite, (long)4945159529653637041L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw BreadCrumbs.e("\u00ba", (Object)class_1513, (long)4947066373261928045L, (long)l);
                }
            }
            try {
                if (callSite2 > BreadCrumbs.e("a", (Object)((Integer)((Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)4953659955416201857L, (long)l), (long)4944966884062274420L, (long)l))), (long)4952086976183903484L, (long)l)) {
                    callSite = BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)4953121841128055435L, (long)l), (int)(3 >> 2), (long)4946736107054042045L, (long)l);
                }
            }
            catch (class_151 class_1514) {
                throw BreadCrumbs.e("\u00ba", (Object)class_1514, (long)4947066373261928045L, (long)l);
            }
        }
    }

    @Subscribe
    private void string147(EventRender3D object) {
        block20: {
            int n;
            long l = a ^ 0x256644CE9137L;
            BreadCrumbs module_C25ED6 = object2;
            Object object2 = object;
            object = module_C25ED6;
            CallSite callSite = BreadCrumbs.e("a", (Object)object2, (long)-781967923298994225L, (long)l);
            CallSite callSite2 = BreadCrumbs.e("\u00ba", (long)-775164322453774964L, (long)l);
            CallSite callSite3 = callSite;
            BreadCrumbs.e("a", (Object)callSite3, (Object)BreadCrumbs.e("a", (Object)object2, (long)-781639556785274268L, (long)l), (long)-775610671407779907L, (long)l);
            BreadCrumbs.e("a", (Object)callSite3, (float)BreadCrumbs.e("a", (Object)((Float)((Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)-775236599830616037L, (long)l), (long)-782686452535422217L, (long)l))), (long)-776691355781112989L, (long)l), (long)-774775059552648483L, (long)l);
            CallSite callSite4 = callSite2;
            int n2 = n = 2 & 5;
            while (true) {
                block22: {
                    CallSite callSite5;
                    block24: {
                        CallSite callSite6;
                        block23: {
                            try {
                                try {
                                    try {
                                        try {
                                            block21: {
                                                try {
                                                    try {
                                                        try {
                                                            if (n2 >= BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)-775078812010605816L, (long)l), (long)-782527256015454670L, (long)l) - (3 & 5)) break;
                                                            if (callSite4 == null) break block20;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw BreadCrumbs.e("\u00ba", (Object)class_1512, (long)-782261459281700882L, (long)l);
                                                        }
                                                        if (n < BreadCrumbs.e("a", (Object)((Integer)((Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)-775265078316414206L, (long)l), (long)-782686452535422217L, (long)l))), (long)-776304545151052417L, (long)l)) break block21;
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw BreadCrumbs.e("\u00ba", (Object)class_1513, (long)-782261459281700882L, (long)l);
                                                    }
                                                    if (callSite4 != null) break block22;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw BreadCrumbs.e("\u00ba", (Object)class_1514, (long)-782261459281700882L, (long)l);
                                                }
                                            }
                                            callSite5 = BreadCrumbs.e("H", (Object)((Rusherhack$84)((Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)-775078812010605816L, (long)l), (int)n, (long)-776846453247597128L, (long)l))), (long)-774892129148843800L, (long)l);
                                            callSite6 = BreadCrumbs.e("a", (Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)BreadCrumbs.e("g", (long)-774724871238607476L, (long)l), (long)-776339945181666372L, (long)l), (long)-775453435158664857L, (long)l), (long)-776624384522841568L, (long)l);
                                            if (callSite4 == null) break block23;
                                        }
                                        catch (class_151 class_1515) {
                                            throw BreadCrumbs.e("\u00ba", (Object)class_1515, (long)-782261459281700882L, (long)l);
                                        }
                                        if (callSite5 == callSite6) {
                                        }
                                        break block22;
                                    }
                                    catch (class_151 class_1516) {
                                        throw BreadCrumbs.e("\u00ba", (Object)class_1516, (long)-782261459281700882L, (long)l);
                                    }
                                    callSite5 = BreadCrumbs.e("H", (Object)((Rusherhack$84)((Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)-775078812010605816L, (long)l), (int)(n + (5 >> 2)), (long)-776846453247597128L, (long)l))), (long)-774892129148843800L, (long)l);
                                    if (callSite4 == null) break block24;
                                }
                                catch (class_151 class_1517) {
                                    throw BreadCrumbs.e("\u00ba", (Object)class_1517, (long)-782261459281700882L, (long)l);
                                }
                                callSite6 = BreadCrumbs.e("a", (Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)BreadCrumbs.e("g", (long)-774724871238607476L, (long)l), (long)-776339945181666372L, (long)l), (long)-775453435158664857L, (long)l), (long)-776624384522841568L, (long)l);
                            }
                            catch (class_151 class_1518) {
                                throw BreadCrumbs.e("\u00ba", (Object)class_1518, (long)-782261459281700882L, (long)l);
                            }
                        }
                        try {
                            try {
                                if (callSite5 != callSite6 && callSite4 != null) break block22;
                            }
                            catch (class_151 class_1519) {
                                throw BreadCrumbs.e("\u00ba", (Object)class_1519, (long)-782261459281700882L, (long)l);
                            }
                            callSite5 = BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)-775078812010605816L, (long)l), (int)n, (long)-776846453247597128L, (long)l);
                        }
                        catch (class_151 class_15110) {
                            throw BreadCrumbs.e("\u00ba", (Object)class_15110, (long)-782261459281700882L, (long)l);
                        }
                    }
                    CallSite callSite7 = BreadCrumbs.e("H", (Object)((Rusherhack$84)((Object)callSite5)), (long)-776121098315765481L, (long)l);
                    CallSite callSite8 = BreadCrumbs.e("H", (Object)((Rusherhack$84)((Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)-775078812010605816L, (long)l), (int)(n + (2 ^ 3)), (long)-776846453247597128L, (long)l))), (long)-776121098315765481L, (long)l);
                    BreadCrumbs.e("a", (Object)callSite, (Object)callSite7, (Object)callSite8, (int)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)-775380076207226081L, (long)l), (long)-782322339539029297L, (long)l), (long)-782432703557744593L, (long)l);
                }
                n2 = ++n;
            }
            BreadCrumbs.e("a", (Object)callSite, (long)-782844432316626655L, (long)l);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void string45(EventPacket$Send eventPacket$Send) {
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        Object object;
        BreadCrumbs module_C25ED6;
        CallSite callSite4;
        long l;
        block20: {
            CallSite callSite5;
            block19: {
                Object object2;
                CallSite callSite6;
                block17: {
                    block18: {
                        l = a ^ 0x456AF6AB5B51L;
                        callSite4 = BreadCrumbs.e("\u00ba", (long)4564521554204153834L, (long)l);
                        module_C25ED6 = object;
                        try {
                            if (BreadCrumbs.e("a", (Object)((Boolean)((Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)module_C25ED6, (long)4564574920479748555L, (long)l), (long)4559110523961497745L, (long)l))), (long)4558542552836836612L, (long)l) == false) {
                                return;
                            }
                        }
                        catch (class_151 class_1512) {
                            throw BreadCrumbs.e("\u00ba", (Object)class_1512, (long)4558409544831393160L, (long)l);
                        }
                        callSite6 = BreadCrumbs.e("a", (Object)eventPacket$Send, (long)4558219867230651899L, (long)l);
                        try {
                            object2 = callSite6 instanceof class_2828;
                            if (callSite4 == null) break block17;
                            if (!object2) break block18;
                        }
                        catch (class_151 class_1513) {
                            throw BreadCrumbs.e("\u00ba", (Object)class_1513, (long)4558409544831393160L, (long)l);
                        }
                        object = (class_2828)((Object)callSite6);
                        try {
                            object2 = BreadCrumbs.e("a", (Object)object, (long)4564879928278776471L, (long)l);
                            if (callSite4 == null) break block17;
                            if (!object2) break block18;
                        }
                        catch (class_151 class_1514) {
                            throw BreadCrumbs.e("\u00ba", (Object)class_1514, (long)4558409544831393160L, (long)l);
                        }
                        Object object3 = object;
                        callSite3 = BreadCrumbs.e("a", (Object)object3, (double)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)BreadCrumbs.e("g", (long)4564961005348345834L, (long)l), (long)4566512456178199002L, (long)l), (long)4566618243287070171L, (long)l), (long)4566112669160364761L, (long)l);
                        callSite2 = BreadCrumbs.e("a", (Object)object3, (double)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)BreadCrumbs.e("g", (long)4564961005348345834L, (long)l), (long)4566512456178199002L, (long)l), (long)4564655147128050564L, (long)l), (long)4557701685982239195L, (long)l);
                        callSite = BreadCrumbs.e("a", (Object)object3, (double)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)BreadCrumbs.e("g", (long)4564961005348345834L, (long)l), (long)4566512456178199002L, (long)l), (long)4557737324766654650L, (long)l), (long)4557798357642601086L, (long)l);
                        if (callSite4 != null) break block20;
                    }
                    callSite5 = callSite6 = BreadCrumbs.e("a", (Object)eventPacket$Send, (long)4558219867230651899L, (long)l);
                    try {
                        if (callSite4 == null) break block19;
                        object2 = callSite5 instanceof class_2833;
                    }
                    catch (class_151 class_1515) {
                        throw BreadCrumbs.e("\u00ba", (Object)class_1515, (long)4558409544831393160L, (long)l);
                    }
                }
                if (!object2) return;
                callSite5 = callSite6;
            }
            class_2833 class_28332 = (class_2833)((Object)callSite5);
            callSite3 = BreadCrumbs.e("H", (Object)BreadCrumbs.e("a", (Object)class_28332, (long)4565923274234351751L, (long)l), (long)4557880185838972849L, (long)l);
            callSite2 = BreadCrumbs.e("H", (Object)BreadCrumbs.e("a", (Object)class_28332, (long)4565923274234351751L, (long)l), (long)4558763431191011530L, (long)l);
            callSite = BreadCrumbs.e("H", (Object)BreadCrumbs.e("a", (Object)class_28332, (long)4565923274234351751L, (long)l), (long)4565824386905710287L, (long)l);
            try {
                if (callSite4 == null) {
                    return;
                }
            }
            catch (class_151 class_1516) {
                throw BreadCrumbs.e("\u00ba", (Object)class_1516, (long)4558409544831393160L, (long)l);
            }
        }
        object = new Rusherhack$84((class_5321<class_1937>)((Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)BreadCrumbs.e("g", (long)4564961005348345834L, (long)l), (long)4566512456178199002L, (long)l), (long)4565358341406532353L, (long)l), (long)4566228016366737478L, (long)l)), new class_243((double)callSite3, (double)callSite2, (double)callSite));
        try {
            CallSite callSite7;
            try {
                callSite7 = BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)module_C25ED6, (long)4564466262730135918L, (long)l), (Object)object, (long)4558113913639268167L, (long)l);
                if (callSite4 == null || callSite7 != false) return;
            }
            catch (class_151 class_1517) {
                throw BreadCrumbs.e("\u00ba", (Object)class_1517, (long)4558409544831393160L, (long)l);
            }
            callSite7 = BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)module_C25ED6, (long)4564466262730135918L, (long)l), (Object)object, (long)4565198564094905851L, (long)l);
            return;
        }
        catch (class_151 class_1518) {
            throw BreadCrumbs.e("\u00ba", (Object)class_1518, (long)4558409544831393160L, (long)l);
        }
    }

    public ModuleCommand field178() {
        BreadCrumbs module_C25ED6 = this;
        return new ModuleCommand$9(module_C25ED6, module_C25ED6);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public void onDisable() {
        long l = a ^ 0x21C5C06DA245L;
        BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)this, (long)-4157850160844627846L, (long)l), (long)-4158798495820555992L, (long)l);
    }

    @Subscribe
    private void field441(EventQuit object) {
        long l = a ^ 0x240733BC2C97L;
        BreadCrumbs module_C25ED6 = object2;
        Object object2 = object;
        object = module_C25ED6;
        BreadCrumbs.e("a", (Object)BreadCrumbs.e("H", (Object)object, (long)5232721574060076712L, (long)l), (long)5231774359583873018L, (long)l);
    }

    public BreadCrumbs() {
        super(string, "Draws a line behind you", (ModuleCategory)((Object)BreadCrumbs.e("g", (long)4296953076778883203L, (long)l)));
        long l = a ^ 0xA2AFAE35FADL;
        String string = RusherhackImpl15.string74((String)((Object)"_GxTyvo@pWn"));
        BreadCrumbs.c("t", (int)13959, (long)(0x7E4A2BD8F79A22DCL ^ l));
        BreadCrumbs module_C25ED6 = this;
        this.field24 = new BooleanSetting((String)((Object)BreadCrumbs.e("\u00ba", (Object)BreadCrumbs.c("t", (int)27465, (long)(0x4F23286B2D5C7F16L ^ l)), (long)4297323885298087350L, (long)l)), (Boolean)((Object)BreadCrumbs.e("\u00ba", (3 & 5) != 0, (long)4304697064888804466L, (long)l)));
        BreadCrumbs module_C25ED62 = this;
        module_C25ED6.field400 = new NumberSetting<CallSite>((String)((Object)BreadCrumbs.e("\u00ba", (Object)BreadCrumbs.c("t", (int)26399, (long)(0x4DD275888EB07347L ^ l)), (long)4297402066061294311L, (long)l)), BreadCrumbs.e("\u00ba", (float)1.0f, (long)4298141771572717401L, (long)l), BreadCrumbs.e("\u00ba", (float)0.1f, (long)4298141771572717401L, (long)l), BreadCrumbs.e("\u00ba", (float)5.0f, (long)4298141771572717401L, (long)l));
        BreadCrumbs module_C25ED63 = this;
        this.field304 = new NumberSetting<CallSite>((String)((Object)BreadCrumbs.e("\u00ba", (Object)BreadCrumbs.c("t", (int)19049, (long)(0x7CA22CD82B225E33L ^ l)), (long)4297323885298087350L, (long)l)), BreadCrumbs.e("\u00ba", (int)500, (long)4303472751080275164L, (long)l), BreadCrumbs.e("\u00ba", (int)(3 >> 2), (long)4303472751080275164L, (long)l), BreadCrumbs.e("\u00ba", (int)5000, (long)4303472751080275164L, (long)l));
        BreadCrumbs module_C25ED64 = this;
        this.field633 = new ColorSetting((String)((Object)BreadCrumbs.e("\u00ba", (Object)BreadCrumbs.c("t", (int)3357, (long)(0x3BB79488E6B1940L ^ l)), (long)4297402066061294311L, (long)l)), (Color)((Object)BreadCrumbs.e("g", (long)4303368832216447521L, (long)l)));
        BreadCrumbs module_C25ED65 = this;
        this.field345 = new ArrayList<Rusherhack$84>();
        Setting[] settingArray = new Setting[4];
        settingArray[5 >> 3] = BreadCrumbs.e("H", (Object)this, (long)4297823778648503607L, (long)l);
        settingArray[3 & 5] = BreadCrumbs.e("H", (Object)this, (long)4298651930258515585L, (long)l);
        settingArray[2] = BreadCrumbs.e("H", (Object)this, (long)4298575654489851288L, (long)l);
        settingArray[3] = BreadCrumbs.e("H", (Object)this, (long)4298515014046518661L, (long)l);
        BreadCrumbs.e("a", (Object)this, (Object)settingArray, (long)4296571032770820026L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2FEC;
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
                throw new RuntimeException("org/rusherhack/client/impl/BreadCrumbs", exception);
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
            BreadCrumbs.c[n2] = BreadCrumbs.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BreadCrumbs.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BreadCrumbs" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x44D6;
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
                throw new RuntimeException("org/rusherhack/client/impl/BreadCrumbs", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BreadCrumbs.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BreadCrumbs.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BreadCrumbs" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 33;
            case 1 -> 10;
            case 2 -> 50;
            case 3 -> 0;
            case 4 -> 41;
            case 5 -> 5;
            case 6 -> 9;
            case 7 -> 24;
            case 8 -> 37;
            case 9 -> 1;
            case 10 -> 39;
            case 11 -> 20;
            case 12 -> 54;
            case 13 -> 45;
            case 14 -> 22;
            case 15 -> 26;
            case 16 -> 63;
            case 17 -> 61;
            case 18 -> 14;
            case 19 -> 15;
            case 20 -> 56;
            case 21 -> 18;
            case 22 -> 47;
            case 23 -> 25;
            case 24 -> 3;
            case 25 -> 19;
            case 26 -> 35;
            case 27 -> 60;
            case 28 -> 23;
            case 29 -> 58;
            case 30 -> 40;
            case 31 -> 46;
            case 32 -> 8;
            case 33 -> 16;
            case 34 -> 48;
            case 35 -> 43;
            case 36 -> 12;
            case 37 -> 52;
            case 38 -> 62;
            case 39 -> 34;
            case 40 -> 57;
            case 41 -> 7;
            case 42 -> 17;
            case 43 -> 28;
            case 44 -> 21;
            case 45 -> 31;
            case 46 -> 6;
            case 47 -> 29;
            case 48 -> 30;
            case 49 -> 4;
            case 50 -> 59;
            case 51 -> 27;
            case 52 -> 2;
            case 53 -> 13;
            case 54 -> 51;
            case 55 -> 55;
            case 56 -> 53;
            case 57 -> 44;
            case 58 -> 32;
            case 59 -> 36;
            case 60 -> 11;
            case 61 -> 42;
            case 62 -> 49;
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
        BreadCrumbs.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\u0000\u0013bq?\u000f\u001c\t`-%\u001b\f\n+<!\u0013\n\u000fqq$\u0017\u001f\r+)";
        objectArray[1] = "\u00182IDU\u0018\u0006:S\u000b7\u0004\u0001'";
        objectArray[2] = Void.TYPE;
        BreadCrumbs.k[2] = "java/lang/Void";
        objectArray[3] = "\u0002[mVew\u001fN5t$z\u0007H";
        objectArray[4] = "Y_O\n[lEEMVAxUF\u0006GEpSC\\\nHi_\u0003NAHmC_M\nDvRXDA\u0007TYI]HLZWYMCFkO";
        objectArray[5] = "1\u00123\u001a6Q:\u001d\"U^Q4\u00121";
        objectArray[6] = Float.TYPE;
        BreadCrumbs.k[6] = "java/lang/Float";
        objectArray[7] = "#9eZ&@(6t\u0015AB==t^z";
        objectArray[8] = Integer.TYPE;
        BreadCrumbs.k[8] = "java/lang/Integer";
        objectArray[9] = "NwE'OGExTh#DKzV'\u000f";
        objectArray[10] = Boolean.TYPE;
        BreadCrumbs.k[10] = "java/lang/Boolean";
        objectArray[11] = "AC\f\u0017h4]Y\u000eKr MZEZv(K_\u001f\u0017{1G\u001f\u0018\\n5G_\f\u0017Y.B^\u0019j\u007f5ZX\u0005^";
        objectArray[12] = "55M-*t)/Oq0`9,\u0004`7s?iYf,u3)M-\u0016t7%Oq\u000bd.3Cm?";
        objectArray[13] = "\u001dI7NIy\u0001S5\u0012Sm\u0011P~\u0003T~\u0017\u0015#\u0005Ox\u001bU7Nyc\u001dW5\u0001U_\u0017O$\tUk";
        objectArray[14] = "wP_Q|)kJ]\rf={I\u0016\u001cb5}LLQo,q\f^\u001ao(mP]Qc3|WT\u001a \u0011wFM\u0013k";
        objectArray[15] = "i1\u0017X\u0010j@\b\u000bB\u00126Z\u001c\u001bAY']\u000f\u001d\u0004\u0004!F\t\u0011D\u0010ja\u0018\f^\u001e*UF";
        objectArray[16] = "l\u0016\u0012K]\"p\f\u0010\u0017G6`\u000f[\u0006C>f\n\u0001K\u03eb";
        objectArray[17] = "esd%!\fn|uj\\\u0014}{|#";
        objectArray[18] = "q@\u0015\u000b\u007f\u000emZ\u0017We\u001a}Y\\Fb\t{\u001c\u0007Qd\u0017m\u001c&L`\u001el";
        objectArray[19] = "QTbU\u000b:MN`\t\u0011.]M+\u0018\u0015&[HqU\u0018?W\bf\u0014\u0017)WA+8\u0016!XOb\u000e\u000b.JOj\u0015";
        objectArray[20] = "(\u001c+9vq+\u0012s>1s'S\r9,w";
        objectArray[21] = "\u0013P&e\n7\u0016\u001f\u0016mH;";
        objectArray[22] = "vh^\u00004\u001cvhI\\8\u0013l#IB8\u0006kR\u001d\u001ao";
        objectArray[23] = Double.TYPE;
        BreadCrumbs.k[23] = "java/lang/Double";
        objectArray[24] = "}P8V96}P/\n59g\u001b/\u00145,`j~@fg";
        objectArray[25] = "a\u000eQ\r5\u000ea\u000eFQ9\u0001{EFO9\u0014|4\u0017\u0017k";
        objectArray[26] = ")\u0016K8\u0015\f\"\u0019Zwt\u0002)\u0012^-";
        objectArray[27] = "Rx+hp0Rx<4|?H3<*|*OBlw-";
        objectArray[28] = "e\u0002\u001f\u001b\bZy\u0018\u001dG\u0012Ni\u001bVV\u0015]o^\u000bP\u000e[c\u001e\u001f\u001b)J~\u0004\u0011[\u001d";
        objectArray[29] = "\u001c-Dz\u0011=\u001c-S&\u001d2\u0006fS8\u001d'\u0001\u0017\u0001mOc";
        objectArray[30] = "\u000fMt/k#\u0013Wvsq7\u0003T=bu?\u0005Qg/p;\u0010S=\u0371";
        objectArray[31] = "\u0012\u001cLbs\u0014\u000e\u0006N>i\u0000\u001e\u0005\u0005/m\b\u0018\u0000_b`\u0011\u0014@N:d\u000f\t\u001d\u0005\"d\u0015\n\u0001Y'/$\u000b\u000bE8Q\u0000\u001e\u0005N8";
        objectArray[32] = "\r\u001b8)l\u001b\r\u001b/u`\u0014\u0017P/k`\u0001\u0010!~28D";
        objectArray[33] = "dtD\nS&dtSV_)~?SH_<yN\u0001\u0011\u000f";
        objectArray[34] = ")d\u00137w\u001b)d\u0004k{\u00143/\u0004u{\u00014^U!)A";
        objectArray[35] = "?9[\u001d1\u0010##YA+\u00043 \u0012P/\f5%H\u001d\"\u00159e{_,\u00071'O";
        objectArray[36] = "Z\u0011fcZEZ\u0011q?VJ@Zq!V_G+'~\u0005\u001d";
        objectArray[37] = "C\"\u001f(\u0002\u0006_8\u001dt\u0018\u0012O;Ve\u001c\u001aI>\f(\u0011\u0003E~\nc\u001e\u0017I\"VO\"\u0016B4\u001dt\u0015\u0001\u001f\u0014";
        objectArray[38] = "l*\r\t\u001f0l*\u001aU\u0013?va\u001aK\u0013*q\u0010M\u0012Jn";
        objectArray[39] = "\u0015o\u0018`Y^\tu\u001a<CJ\u0019vQ-GB\u001fs\u000b`J[\u00133\u001a8NE\u000enQ<NE\u001ex\r`n]\u001fs\u000b\u001cNE\u001ex\r}o";
        objectArray[40] = "h\u0016e=w\nt\fgam\u001ed\u000f,pi\u0016b\nv=l\u0012w\b,\u0591";
        objectArray[41] = "T^J%l]HDHyvIXG\u0003hrA^BY%\u007fXR\u0002Kn\u007f\\N^H%}GVALez\u0006vCI~rMxC@f\u007fF_";
        objectArray[42] = "zN\u001byi\u000b0I@xP+\u0011a7\u0003j\u0006*RHh \u0001qS";
        objectArray[43] = "gk\u001f\u0001\u00036t/\u000b\u0012|`x>gJ\u00000}8YB\u0001ubR";
        objectArray[44] = ":\u0007+\u0007\r0jIh\u001er,o\u0013m\u00185<\u0006Jh\u0016\n+{GjH\bR:\u0007+\u0007\r0jIh\u001er";
        objectArray[45] = "x&q\u0002M$\"<g\u00045*w @\u0016Q8w\\\u007f\u001f\b.'b`\u0002V|\u001a";
        objectArray[46] = "\u000f'\u0004\u0007F!X,\u0001\u001aw\"\u0005\u0003\u001c\u001f\u001a^\u000f1\u001aCOa\u0001!\u0004\u001fw";
        objectArray[47] = "\u0016j24\u001e[\u0013|3O\u0019\u0007\u001b|Ur\u001a\u0005\u0011h(\u007f\u0018[\u0013\u0011";
        objectArray[48] = "B\u0006<@\u0017^QB(Sh\tAV;v\t\u0003V?$M\u0012]TS*V\u0013\u0015;_;HP\nWQ I\u0018e\u0006G'J\u0011\u0018\u000bEyHh\\G\u0002'XVTFG82";
        objectArray[49] = "E\u0015K!\bJ\\\u0006\u0006)1\u001eL\u0013,pZ\u0012L\u0013t|OJ]P\u0012uKMJo";
        objectArray[50] = "0(VpgX0qC,^Imnxt:[mHiW^\u001bxq^d#\u0016z/\\\u001d";
        objectArray[51] = "\u001b{![&r\u0013(' s\u001bL)l\u001c\u007frH<%A\u001a}GuaEsyR<< ";
        objectArray[52] = ">\u000e'*j#;\u0018&Qls$\u0012><\u0016#9\u00168(k.;H:Qw~|\u001e}ohc\"L@";
        objectArray[53] = "HW\u000eM_+FZQ\u000f$p\u0011VU\u001bM|(XU\u000bI\u001aI\bQ\u001b\u0019jH\tS\u001f$";
        objectArray[54] = "4pF#f\":kGk\t 5bXw^wo2\u0005\u001bf+1uAwi.ka";
        objectArray[55] = ":R\u001d1i_pRJ Q\\-@.#7_-F\u00194QJyD\u00061jY=P\u0015N";
        objectArray[56] = "r\u0001\n1F,r\u0017\n,z*q\u0013\u0004/\u0016\u0018&T_rCOs\n\u00012\u0007#|\u000f[&z";
        objectArray[57] = "[x1Q]gSt\"\u00003nYb8[_\\\r$b\u0002\u0003\u000b[{=FNgT~gR3dQ{\"A_kT!6<";
        objectArray[58] = "\fg\u0015]e\u0004\u0002|\u0014\u0015\n\u0006\ru\u000b\t]QW%Uee\r\tb\u0012\tj\bSv";
        objectArray[59] = "J$_<phB(Lm\u001eaH>V6rS\u001cx\fn\"\u0004J'S+chE\"\t?\u001ek@'L,rdE}XQ";
        objectArray[60] = "Ry\u0002&^(\u0018yU7f+Ek.0\u001a>Ig0%\u000f/K\u0017\u0012%\n>TwVa\u00038(";
        objectArray[61] = "\u000e+\u00161v?\u0000&Is\rpY)TgJ`0r\u0010j`3@s\u0011hd\u000e\u000e+\u00161v?\u0000&Is\r";
        objectArray[62] = "VZ+#r\u000b\u0001Q.>C\u000eVK5;=\u0019;Z)-1\u0015\u0003O\"g-tVZ+#r\u000b\u0001Q.>C";
        objectArray[63] = "!\u0017\u0000\u001fq[$\u0001\u0001df\u00018\u0010\u000e\u0005k\u001d^\r\u0007Yf[`\u0012\u001a\u00074faU\u0007\t0\u0016`T\u0005\r\r";
        objectArray[64] = "FC#/h>CU\"T{nE8y,w{@Et.)y9Y$i\u007f>\u0007F97-\u0003";
        objectArray[65] = ":bM\u001cw92n^M\u001908xD\u0016u\u0002l>\u001eO(U:aA\u000bd95d\u001b\u001f\u0019:0a^\fu55;Jq";
        objectArray[66] = "h}'&\u001bt,h\"$+t7~rgus7dv\u001b\u0017p.$*b[h:c\u001b";
        objectArray[67] = "/gShq6|r\tj\u0011>!r\u000f5}\fv1^b*[4`\u001d-vd.n\u0003)\u0011";
        objectArray[68] = "V%;\u0010k\u0017N\"b^\u001a\u029e<-\u007f]h\u0013\u00048t\u0017trV<v]{JC7<A\u001a";
        objectArray[69] = "bbgG\u000bX{{wTa\u0018\tpgX\u0013U1el\u0012\u000f4canX\u0000\fvj$Da";
        objectArray[70] = "rJ*W9fr\\*J\u0005`qX$IiR&\u001f\u007f\u0017:\u0005sA!Txi|D{@\u0005";
        objectArray[71] = "\u0004P$<\u000f2\u0007\u00154>p9\u0007\u0002;.'nYUcB\u001e9\b\u0016c!\u001e/\b\u000b";
        objectArray[72] = "MG\u000e$h\\\u001d\tM=\u0017_\u0017Kk?sC\u001c7\b.tF\bJ\u0005,*Dq";
        objectArray[73] = "tgbY\u0018):teUh\"(t<E\u00145?@0B\u00149#t&>\u0001:?`eE\u0010:{}]\u0007\u0014e&qc\u000f\u0015 9\u001b";
        objectArray[74] = "C`\u001a*DO]8\t|/\u04598:\u001fm\u0017IT4\u0004l_";
        objectArray[75] = "z\n9Uly\u007f\u001c8.{ h\u0018$.)88\u00124\u0010!9}\r^";
        objectArray[76] = "\u0003WTR\u001c\u007f\u001aM\u0005\u0019%t\u0002HFt\u001e$X\u0015>CZe]BRMAd\u0015-";
        objectArray[77] = ".7 \u0013K\u000e ,![$\f/%>Gs[uub+K\u0007+2'GD\u0002q&";
        objectArray[78] = "q\u0001q\u0011W\u0000yRwj\u01dfi;@c\bQ\bp\\r\u0010k";
        objectArray[79] = "_\u0011Uewi^NM<\u0014U)gx\u0016N\u000f_\u0011Uewi^NM<";
        objectArray[80] = "+\u0003A+'7o\u0016D)\u0017'y\u0003\u0000{P7\u0010[\u0017k*hi\u0017\u000f\u007fmY+\u0003A+'7o\u0016D)\u0017";
        objectArray[81] = "a:U\u001fz^r~A\f\u0005\u000fulL\u000b\u0005\u001cdoW\u0011eX fQm<\u0019%`GS4\u0018`\u007f-";
        objectArray[82] = "\u0014oS:2#\u0011yRA'r\u0007\u0014U!suV*J<-'k+\r!##\u001b*\f#'\u001e";
        objectArray[83] = "<S\u0007il\"=\u0013\u0019d\u000e\u0007\u0017h+EA\u001b\u001co?IE\u0010\u0017t4\u0004c&)RT{4-,O";
        objectArray[84] = "@\u0010$32v@\u0006$.\u000epC\u0002*-bB\u0011Esz5\u0015M\u0017vpnx\u001e\u0002,r\u000e";
        objectArray[85] = "L(L\u001djHD{Jf\u0520!M-@\u000bo_MtUW";
        objectArray[86] = "v*.Pij~y(+\u02d1\u0003wk5S'f9+iZ";
        objectArray[87] = "!\u001czz+y)O|\u0001\u03c1\u0010 ]ayeun\u001d=p";
        objectArray[88] = "=\u0000\fI\u001aM+Z\\\b \u053cY\u0001\u0018\u0004R\u0012a\u0014\u0013NNs";
        objectArray[89] = "\u0013<,A\u0007f\u001bo*:\u03bf\u000f]x7AG2Xn6";
        objectArray[90] = "|3H.\u001dq|%H3!w\u007f!F0ME(f\u001dn\u0011\u0012}8C-\\~r=\u00199!";
        objectArray[91] = "rd\u0013\u0011K\u0006z7\u0015j\u00baor6QV\u0019T2?_\u0014";
        objectArray[92] = "\r!v)\u0012W\u0013ye\u007fytvcbf\u0006YIylx\u0002";
        objectArray[93] = "Pj%=/mC.1.P-D/\u0019.6;v2130V\u00159 ra/Y!45PoUn>%ngT+!O";
        objectArray[94] = "\riTAJe\fpT_'o\u0001\u000eU\u0000\\t\u0015kVELv";
        Object[] objectArray2 = objectArray;
        objectArray[95] = "H\u0019%w\u0018(@\u00156&v!J\u0003,}\u001a\u0013\u001cAu%OD\u0018F,wK4\u0019G.sv";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BreadCrumbs.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                BreadCrumbs.j[n] = clazz = Class.forName(k[n]);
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
        Field field = BreadCrumbs.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BreadCrumbs.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = BreadCrumbs.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = BreadCrumbs.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BreadCrumbs.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BreadCrumbs.o(clazz3, string2, clazz2)) != null) {
                    BreadCrumbs.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BreadCrumbs.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BreadCrumbs.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BreadCrumbs.D(1876456344561265L, 0L);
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
        Method method = BreadCrumbs.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BreadCrumbs.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = BreadCrumbs.C(l, l2);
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
                clazz3 = BreadCrumbs.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BreadCrumbs.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BreadCrumbs.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        BreadCrumbs.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BreadCrumbs.D(1876456344561265L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BreadCrumbs.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BreadCrumbs.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BreadCrumbs.D(1876456344561265L, 0L);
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
            if (c == 'H' || c == '\u00c2' || c == 'g' || c == 'V') {
                field = BreadCrumbs.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BreadCrumbs.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'a' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BreadCrumbs.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BreadCrumbs" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BreadCrumbs.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BreadCrumbs.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BreadCrumbs.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

