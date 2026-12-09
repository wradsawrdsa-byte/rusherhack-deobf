/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ModeSetting;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl29;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ModuleCommand$10;
import org.rusherhack.client.impl.render.RenderImpl5;
import org.rusherhack.client.impl.render.FontRendererImpl;
import org.rusherhack.client.impl.render.NamedImpl;
import org.rusherhack.client.impl.render.NamedImpl2;
import org.rusherhack.client.impl.render.FontRendererImpl2;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CustomFont
extends ToggleableModule
implements Fonts {
    public static final NumberSetting<Integer> field543;
    public final BooleanSetting invoke60;
    public final BooleanSetting field513;
    private final NumberSetting<Integer> field323;
    public static CustomFont field620;
    public final BooleanSetting field258;
    public final BooleanSetting M;
    public final BooleanSetting field124;
    private static final boolean invoke38;
    public static final NumberSetting<Float> field332;
    private final BooleanSetting string139;
    private final NullSetting field573;
    public final BooleanSetting field367;
    private final BooleanSetting field248;
    private final ModeSetting<NamedImpl2> field329;
    public static final NumberSetting<Integer> string118;
    public static final NumberSetting<Float> method40;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    private static boolean field391(String string) {
        boolean bl;
        long l = a ^ 0x557860BC0AB9L;
        try {
            Class.forName(RusherhackImpl29.a(string), (3 & 4) != 0, (ClassLoader)((Object)((String)((Object)CustomFont.class.getClassLoader()))));
            bl = true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            return (2 & 5) != 0;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public void onEnable() {
        block5: {
            CustomFont module_704912;
            long l;
            block4: {
                l = a ^ 0x54E2543D3BE5L;
                Setting[] settingArray = Rusherhack$6.invoke63();
                try {
                    try {
                        module_704912 = this;
                        if (settingArray == null) break block4;
                        super.onEnable();
                        if (!invoke38) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw CustomFont.a(illegalStateException);
                    }
                    module_704912 = this;
                }
                catch (IllegalStateException illegalStateException) {
                    throw CustomFont.a(illegalStateException);
                }
            }
            long unused0 = 0x265CD5E2B75A6DF4L ^ l;
            module_704912.sendNotification(NotificationType.WARNING, (String)((Object)((NotificationType)((Object)"CustomFont is disabled while Caxton is loaded"))));
        }
    }

    private boolean field267() {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0x187DD98C7E7CL;
                Setting[] settingArray = Rusherhack$6.invoke63();
                try {
                    try {
                        try {
                            try {
                                bl = this.isToggled();
                                if (settingArray == null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw CustomFont.a(illegalStateException);
                            }
                            bl = invoke38;
                            if (settingArray == null) break block10;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw CustomFont.a(illegalStateException);
                        }
                        if (!bl) {
                        }
                        break block11;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw CustomFont.a(illegalStateException);
                    }
                    return 5 >> 2;
                }
                catch (IllegalStateException illegalStateException) {
                    throw CustomFont.a(illegalStateException);
                }
            }
            bl = false;
        }
        return bl;
    }

    private void field185() {
        long l = a ^ 0x7F1855976E2FL;
        CustomFont module_704912 = this;
        try {
            CustomFont.e("\u00cb", (Object)module_704912, (boolean)(3 >> 1), (long)-7589381266973730822L, (long)l);
            CustomFont.e("\u00f8", (Object)CustomFont.e("\u00cb", (Object)CustomFont.e("\u00cb", (Object)CustomFont.e("\u00ff", (long)-7591707405981329193L, (long)l), (long)-7585181246699182003L, (long)l), (long)-7589824137336347648L, (long)l), (4 ^ 5) != 0, (long)-7590034400882252448L, (long)l);
            return;
        }
        catch (Exception exception) {
            CustomFont module_7049122 = module_704912;
            CustomFont.e("\u00cb", (Object)module_7049122, (Object)CustomFont.e("\u00ff", (long)-7592879746062239617L, (long)l), (Object)((String)((Object)"Failed to set font: ") + (String)((Object)CustomFont.e("\u00cb", (Object)CustomFont.e("\u00aa", (Object)module_7049122, (long)-7591758399654419256L, (long)l), (long)-7589262544385740797L, (long)l))), (int)CustomFont.e("\u00aa", (Object)module_704912, (long)-7591758399654419256L, (long)l).hashCode(), (long)-7589565830174951285L, (long)l);
            Object[] objectArray = new Object[2];
            objectArray[3 >> 2] = CustomFont.e("\u00cb", (Object)CustomFont.e("\u00aa", (Object)module_704912, (long)-7591758399654419256L, (long)l), (long)-7589262544385740797L, (long)l);
            objectArray[3 >> 1] = exception;
            CustomFont.e("\u00cb", (Object)CustomFont.e("\u00cb", (Object)module_704912, (long)-7584325038851550412L, (long)l), (Object)CustomFont.e("D", (Object)CustomFont.c("e", (int)2742, (long)(0x31779CD70ABB456FL ^ l)), (long)-7584914711903926004L, (long)l), (Object)objectArray, (long)-7590057842042412844L, (long)l);
            return;
        }
    }

    @Override
    public IFontRenderer getCustomFontRenderer() {
        long l = a ^ 0x336B42505859L;
        return FontRendererImpl.field339;
    }

    public NamedImpl string133() {
        NamedImpl c_89BE2A;
        NamedImpl c_89BE2A2;
        block45: {
            block44: {
                NamedImpl c_89BE2A3;
                block43: {
                    Setting[] settingArray;
                    block42: {
                        block41: {
                            boolean bl;
                            block38: {
                                NamedImpl c_89BE2A4;
                                block40: {
                                    CustomFont module_704912;
                                    block39: {
                                        block35: {
                                            Object object;
                                            block37: {
                                                block36: {
                                                    long l = a ^ 0x67E8D438B9E1L;
                                                    settingArray = Rusherhack$6.invoke63();
                                                    module_704912 = iNamed;
                                                    INamed iNamed = (NamedImpl2)module_704912.field329.getValue();
                                                    try {
                                                        if (iNamed == null) {
                                                            return null;
                                                        }
                                                    }
                                                    catch (IllegalStateException illegalStateException) {
                                                        throw CustomFont.a(illegalStateException);
                                                    }
                                                    c_89BE2A2 = null;
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        bl = (Boolean)module_704912.string139.getValue();
                                                                        if (settingArray == null) break block35;
                                                                        if (bl) {
                                                                        }
                                                                        break block36;
                                                                    }
                                                                    catch (IllegalStateException illegalStateException) {
                                                                        throw CustomFont.a(illegalStateException);
                                                                    }
                                                                    bl = (Boolean)module_704912.field248.getValue();
                                                                    if (settingArray == null) break block35;
                                                                }
                                                                catch (IllegalStateException illegalStateException) {
                                                                    throw CustomFont.a(illegalStateException);
                                                                }
                                                                if (bl) {
                                                                }
                                                                break block36;
                                                            }
                                                            catch (IllegalStateException illegalStateException) {
                                                                throw CustomFont.a(illegalStateException);
                                                            }
                                                            object = ((NamedImpl2)iNamed).field253();
                                                            if (settingArray == null) break block37;
                                                        }
                                                        catch (IllegalStateException illegalStateException) {
                                                            throw CustomFont.a(illegalStateException);
                                                        }
                                                        if (object != null) {
                                                        }
                                                        break block36;
                                                    }
                                                    catch (IllegalStateException illegalStateException) {
                                                        throw CustomFont.a(illegalStateException);
                                                    }
                                                    c_89BE2A = c_89BE2A2 = ((NamedImpl2)iNamed).field253();
                                                    break block45;
                                                }
                                                object = module_704912.string139.getValue();
                                            }
                                            bl = (Boolean)object;
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (settingArray == null) break block38;
                                                    if (bl) {
                                                    }
                                                    break block39;
                                                }
                                                catch (IllegalStateException illegalStateException) {
                                                    throw CustomFont.a(illegalStateException);
                                                }
                                                c_89BE2A4 = ((NamedImpl2)iNamed).field76();
                                                if (settingArray == null) break block40;
                                            }
                                            catch (IllegalStateException illegalStateException) {
                                                throw CustomFont.a(illegalStateException);
                                            }
                                            if (c_89BE2A4 != null) {
                                            }
                                            break block39;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw CustomFont.a(illegalStateException);
                                        }
                                        c_89BE2A = c_89BE2A2 = ((NamedImpl2)iNamed).field76();
                                        break block45;
                                    }
                                    c_89BE2A4 = module_704912.field248.getValue();
                                }
                                bl = (Boolean)((Object)c_89BE2A4);
                            }
                            try {
                                try {
                                    if (!bl) break block41;
                                    c_89BE2A3 = ((NamedImpl2)iNamed).string59();
                                    if (settingArray == null) break block42;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw CustomFont.a(illegalStateException);
                                }
                                if (c_89BE2A3 != null) {
                                }
                                break block41;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw CustomFont.a(illegalStateException);
                            }
                            c_89BE2A = c_89BE2A2 = ((NamedImpl2)iNamed).string59();
                            break block45;
                        }
                        c_89BE2A3 = ((NamedImpl2)iNamed).method20();
                    }
                    try {
                        try {
                            if (settingArray == null) break block43;
                            if (c_89BE2A3 != null) {
                            }
                            break block44;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw CustomFont.a(illegalStateException);
                        }
                        c_89BE2A3 = ((NamedImpl2)iNamed).method20();
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw CustomFont.a(illegalStateException);
                    }
                }
                c_89BE2A2 = c_89BE2A3;
            }
            c_89BE2A = c_89BE2A2;
        }
        if (c_89BE2A == null) {
            c_89BE2A2 = ((NamedImpl2)iNamed).field49();
        }
        return c_89BE2A2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public CustomFont() {
        super("CustomFont", "Change RusherHack's font settings", ModuleCategory.CLIENT);
        long l = a ^ 0x5D97689E12E6L;
        CustomFont module_704912 = this;
        long unused0 = 0x389307A814789098L ^ l;
        long unused1 = 0x6863133E69A9BCF0L ^ l;
        CustomFont module_7049122 = module_704912;
        long unused2 = 0x6FEB94E3211E566L ^ l;
        long unused3 = 0x2A3765E66C1D49A5L ^ l;
        module_7049122.field329 = new ModeSetting("Font", (INamed)RenderImpl5.string82("Verdana"), (INamed[])new NamedImpl2[5 >> 3]).onChange(module_704912::field185);
        Setting[] settingArray = Rusherhack$6.invoke63();
        CustomFont module_7049123 = module_704912;
        long unused4 = 0x3906F8FDC368F135L ^ l;
        module_704912.string139 = ((BooleanSetting)new BooleanSetting("Bold", 3 >> 2).setVisibility(() -> {
            block18: {
                boolean bl;
                block20: {
                    NamedImpl c_89BE2A;
                    Setting[] settingArray;
                    block19: {
                        Object t;
                        block17: {
                            long l = a ^ 0x2E84A160DA46L;
                            settingArray = Rusherhack$6.invoke63();
                            try {
                                try {
                                    t = this.field329.getValue();
                                    if (settingArray == null) break block17;
                                    if (t != null) {
                                    }
                                    break block18;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw CustomFont.a(illegalStateException);
                                }
                                t = this.field329.getValue();
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw CustomFont.a(illegalStateException);
                            }
                        }
                        try {
                            try {
                                c_89BE2A = ((NamedImpl2)t).field76();
                                if (settingArray == null) break block19;
                                if (c_89BE2A != null) {
                                }
                                break block18;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw CustomFont.a(illegalStateException);
                            }
                            c_89BE2A = this.field248.getValue();
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw CustomFont.a(illegalStateException);
                        }
                    }
                    try {
                        block21: {
                            try {
                                try {
                                    bl = (Boolean)((Object)c_89BE2A);
                                    if (settingArray == null) break block20;
                                    if (bl) {
                                    }
                                    break block21;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw CustomFont.a(illegalStateException);
                                }
                                if (((NamedImpl2)this.field329.getValue()).field253() == null) break block18;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw CustomFont.a(illegalStateException);
                            }
                        }
                        bl = true;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw CustomFont.a(illegalStateException);
                    }
                }
                return bl;
            }
            return false;
        })).onChange(module_704912::field185);
        CustomFont module_7049124 = module_704912;
        long unused5 = 0x4BE3D77F1008B984L ^ l;
        module_704912.field248 = ((BooleanSetting)new BooleanSetting("Italic", 3 >> 2).setVisibility(() -> {
            block18: {
                boolean bl;
                block20: {
                    NamedImpl c_89BE2A;
                    Setting[] settingArray;
                    block19: {
                        Object t;
                        block17: {
                            long l = a ^ 0x4DE354C2EF3EL;
                            settingArray = Rusherhack$6.invoke63();
                            try {
                                try {
                                    t = this.field329.getValue();
                                    if (settingArray == null) break block17;
                                    if (t != null) {
                                    }
                                    break block18;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw CustomFont.a(illegalStateException);
                                }
                                t = this.field329.getValue();
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw CustomFont.a(illegalStateException);
                            }
                        }
                        try {
                            try {
                                c_89BE2A = ((NamedImpl2)t).string59();
                                if (settingArray == null) break block19;
                                if (c_89BE2A != null) {
                                }
                                break block18;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw CustomFont.a(illegalStateException);
                            }
                            c_89BE2A = this.string139.getValue();
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw CustomFont.a(illegalStateException);
                        }
                    }
                    try {
                        block21: {
                            try {
                                try {
                                    bl = (Boolean)((Object)c_89BE2A);
                                    if (settingArray == null) break block20;
                                    if (bl) {
                                    }
                                    break block21;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw CustomFont.a(illegalStateException);
                                }
                                if (((NamedImpl2)this.field329.getValue()).field253() == null) break block18;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw CustomFont.a(illegalStateException);
                            }
                        }
                        bl = true;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw CustomFont.a(illegalStateException);
                    }
                }
                return bl;
            }
            return false;
        })).onChange(module_704912::field185);
        CustomFont module_7049125 = module_704912;
        long unused6 = 0x3ABC2764B09E430BL ^ l;
        module_704912.field323 = new NumberSetting<Integer>("Size", (int)18, 5 >> 2, (int)30).onChange(module_704912::field185);
        CustomFont module_7049126 = module_704912;
        CustomFont module_7049127 = module_704912;
        long unused7 = 0x54A82936B88C1B46L ^ l;
        module_7049127.field573 = new NullSetting("Shadow Settings");
        CustomFont module_7049128 = module_704912;
        long unused8 = 0x59723937696988FEL ^ l;
        module_7049126.field124 = new BooleanSetting("ClickGui", (2 ^ 3) != 0);
        CustomFont module_7049129 = module_704912;
        long unused9 = 0x3DD2C52FB9FC4E1DL ^ l;
        module_7049128.M = new BooleanSetting("Shadow", 3 >> 1);
        CustomFont module_70491210 = module_704912;
        long unused10 = 0x107202EB295E6FC1L ^ l;
        module_7049126.invoke60 = new BooleanSetting(">}2", (4 ^ 5) != 0);
        CustomFont module_70491211 = module_704912;
        long unused11 = 0x73E78BD972F7689DL ^ l;
        module_7049126.field258 = new BooleanSetting("Shadow", (4 ^ 5) != 0);
        CustomFont module_70491212 = module_704912;
        long unused12 = 0x249A80DE5EED2823L ^ l;
        module_704912.field513 = new BooleanSetting("Windows", (4 ^ 5) != 0);
        CustomFont module_70491213 = module_704912;
        long unused13 = 0x73E78BD972F7689DL ^ l;
        module_704912.field367 = new BooleanSetting("Shadow", (3 & 4) != 0);
        String[] stringArray = new String[3 >> 1];
        long unused14 = 0x3187201BBEA67C29L ^ l;
        stringArray[5 >> 3] = "Font";
        CustomFont.e("\u00cb", (Object)module_704912, (Object)stringArray, (long)-1556846288874536470L, (long)l);
        field620 = module_704912;
        Setting[] settingArray2 = settingArray;
        Object object = this = RenderImpl5.field66().iterator();
        while (true) {
            if (!object.hasNext()) break;
            NamedImpl2 c_A72508 = (NamedImpl2)this.next();
            try {
                if (settingArray2 == null) return;
                object = this;
                module_704912.field329.addOption(c_A72508);
            }
            catch (IOException iOException) {
                throw CustomFont.a(iOException);
            }
        }
        module_704912.field329.sort(Comparator.comparing(NamedImpl2::getName));
        Setting[] settingArray3 = new Setting[4];
        settingArray3[3 >> 2] = field332;
        settingArray3[4 ^ 5] = field543;
        settingArray3[2] = method40;
        settingArray3[3] = string118;
        CustomFont.e("\u00cb", (Object)module_704912.field573, (Object)settingArray3, (long)-1552412710128967464L, (long)l);
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[5 >> 3] = module_704912.M;
        CustomFont.e("\u00cb", (Object)module_704912.field124, (Object)settingArray4, (long)-1552412710128967464L, (long)l);
        Setting[] settingArray5 = new Setting[4 ^ 5];
        settingArray5[5 >> 3] = module_704912.field258;
        CustomFont.e("\u00cb", (Object)module_704912.invoke60, (Object)settingArray5, (long)-1552412710128967464L, (long)l);
        Setting[] settingArray6 = new Setting[3 & 5];
        settingArray6[5 >> 3] = module_704912.field367;
        CustomFont.e("\u00cb", (Object)module_704912.field513, (Object)settingArray6, (long)-1552412710128967464L, (long)l);
        Setting[] settingArray7 = new Setting[8];
        settingArray7[5 >> 3] = module_704912.field329;
        settingArray7[5 >> 2] = module_704912.string139;
        settingArray7[2] = module_704912.field248;
        settingArray7[3] = module_704912.field323;
        settingArray7[4] = module_704912.field573;
        settingArray7[5] = module_704912.field124;
        settingArray7[6] = module_704912.invoke60;
        settingArray7[7] = module_704912.field513;
        CustomFont.e("\u00cb", (Object)module_704912, (Object)settingArray7, (long)-1557995240679294199L, (long)l);
        try {
            module_704912.invoke30(3 >> 2);
            return;
        }
        catch (IOException iOException) {
            long unused15 = 0x3881784D186A0709L ^ l;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[3 & 4] = iOException;
            CustomFont.e("\u00cb", (Object)module_704912.getLogger(), (Object)"Failed to initialize custom font renderer", (Object)objectArray, (long)-1557242628529087459L, (long)l);
            return;
        }
    }

    @Override
    public IFontRenderer getClickGuiFontRenderer() {
        CustomFont module_704912;
        block10: {
            block11: {
                long l = a ^ 0x152E2D3B2143L;
                Setting[] settingArray = Rusherhack$6.invoke63();
                try {
                    try {
                        try {
                            try {
                                module_704912 = this;
                                if (settingArray == null) break block10;
                                if (!module_704912.field267()) break block11;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw CustomFont.a(illegalStateException);
                            }
                            module_704912 = this;
                            if (settingArray != null) {
                            }
                            break block10;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw CustomFont.a(illegalStateException);
                        }
                        if (((Boolean)module_704912.field124.getValue()).booleanValue()) {
                        }
                        break block11;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw CustomFont.a(illegalStateException);
                    }
                    return this.getCustomFontRenderer();
                }
                catch (IllegalStateException illegalStateException) {
                    throw CustomFont.a(illegalStateException);
                }
            }
            module_704912 = this;
        }
        return module_704912.getVanillaFontRenderer();
    }

    @Override
    public IFontRenderer getFontRenderer() {
        CustomFont module_704912;
        block5: {
            block6: {
                long l = a ^ 0x51D3E5A88FECL;
                Setting[] settingArray = Rusherhack$6.invoke63();
                try {
                    try {
                        module_704912 = this;
                        if (settingArray == null) break block5;
                        if (module_704912.field267()) {
                        }
                        break block6;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw CustomFont.a(illegalStateException);
                    }
                    return this.getCustomFontRenderer();
                }
                catch (IllegalStateException illegalStateException) {
                    throw CustomFont.a(illegalStateException);
                }
            }
            module_704912 = this;
        }
        return module_704912.getVanillaFontRenderer();
    }

    private void invoke30(boolean bl) {
        CustomFont module_704912;
        long l;
        block7: {
            block8: {
                l = a ^ 0x51805E09643BL;
                module_704912 = callSite;
                try {
                    if (CustomFont.e("\u00ff", (long)-7154551304548675012L, (long)l) != false) {
                        return;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw CustomFont.e("D", (Object)illegalStateException, (long)-7155859956546600107L, (long)l);
                }
                CallSite callSite = CustomFont.e("\u00cb", (Object)module_704912, (long)-7154374407894564627L, (long)l);
                try {
                    try {
                        if (callSite != null) break block7;
                        if (bl) break block8;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw CustomFont.e("D", (Object)illegalStateException, (long)-7155859956546600107L, (long)l);
                    }
                    return;
                }
                catch (IllegalStateException illegalStateException) {
                    throw CustomFont.e("D", (Object)illegalStateException, (long)-7155859956546600107L, (long)l);
                }
            }
            throw new IllegalStateException((String)((Object)CustomFont.e("D", (Object)CustomFont.c("e", (int)11301, (long)(0x69E9BEFEDDD3E9F3L ^ l)), (long)-7156212484248528717L, (long)l)));
        }
        CustomFont.e("\u00cb", (Object)CustomFont.e("\u00ff", (long)-7154606198214582306L, (long)l), (Object)callSite, (int)CustomFont.e("\u00cb", (Object)((Integer)((Object)CustomFont.e("\u00cb", (Object)CustomFont.e("\u00aa", (Object)module_704912, (long)-7155148198339985075L, (long)l), (long)-7158375912382878462L, (long)l))), (long)-7152433171018959730L, (long)l), (long)-7154796705678501773L, (long)l);
        CustomFont.e("\u00cb", (Object)CustomFont.e("\u00ff", (long)-7151881200754421224L, (long)l), (Object)callSite, (int)CustomFont.e("\u00cb", (Object)((Integer)((Object)CustomFont.e("\u00cb", (Object)CustomFont.e("\u00aa", (Object)module_704912, (long)-7155148198339985075L, (long)l), (long)-7158375912382878462L, (long)l))), (long)-7152433171018959730L, (long)l), (long)-7155180306678142579L, (long)l);
    }

    public ModuleCommand field607() {
        CustomFont module_704912 = this;
        return new ModuleCommand$10(module_704912, module_704912);
    }

    @Override
    public IFontRenderer getWindowFontRenderer() {
        CustomFont module_704912;
        block10: {
            block11: {
                long l = a ^ 0x30F21FB40AA1L;
                Setting[] settingArray = Rusherhack$6.invoke63();
                try {
                    try {
                        try {
                            try {
                                module_704912 = this;
                                if (settingArray == null) break block10;
                                if (!module_704912.field267()) break block11;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw CustomFont.a(illegalStateException);
                            }
                            module_704912 = this;
                            if (settingArray != null) {
                            }
                            break block10;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw CustomFont.a(illegalStateException);
                        }
                        if (((Boolean)module_704912.field513.getValue()).booleanValue()) {
                        }
                        break block11;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw CustomFont.a(illegalStateException);
                    }
                    return this.getCustomFontRenderer();
                }
                catch (IllegalStateException illegalStateException) {
                    throw CustomFont.a(illegalStateException);
                }
            }
            module_704912 = this;
        }
        return module_704912.getVanillaFontRenderer();
    }

    @Override
    public IFontRenderer getHudFontRenderer() {
        CustomFont module_704912;
        block10: {
            block11: {
                long l = a ^ 0x1267BD173267L;
                Setting[] settingArray = Rusherhack$6.invoke63();
                try {
                    try {
                        try {
                            try {
                                module_704912 = this;
                                if (settingArray == null) break block10;
                                if (!module_704912.field267()) break block11;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw CustomFont.a(illegalStateException);
                            }
                            module_704912 = this;
                            if (settingArray != null) {
                            }
                            break block10;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw CustomFont.a(illegalStateException);
                        }
                        if (((Boolean)module_704912.invoke60.getValue()).booleanValue()) {
                        }
                        break block11;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw CustomFont.a(illegalStateException);
                    }
                    return this.getCustomFontRenderer();
                }
                catch (IllegalStateException illegalStateException) {
                    throw CustomFont.a(illegalStateException);
                }
            }
            module_704912 = this;
        }
        return module_704912.getVanillaFontRenderer();
    }

    @Override
    public IFontRenderer getVanillaFontRenderer() {
        long l = a ^ 0x14DE475DEE88L;
        return FontRendererImpl2.string75;
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x597A;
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
                throw new RuntimeException("org/rusherhack/client/impl/CustomFont", exception);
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
            CustomFont.c[n2] = CustomFont.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CustomFont.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CustomFont" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6B05;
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
                throw new RuntimeException("org/rusherhack/client/impl/CustomFont", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            CustomFont.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CustomFont.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CustomFont" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 43;
            case 1 -> 42;
            case 2 -> 28;
            case 3 -> 26;
            case 4 -> 4;
            case 5 -> 20;
            case 6 -> 29;
            case 7 -> 46;
            case 8 -> 13;
            case 9 -> 39;
            case 10 -> 37;
            case 11 -> 2;
            case 12 -> 12;
            case 13 -> 45;
            case 14 -> 24;
            case 15 -> 3;
            case 16 -> 30;
            case 17 -> 34;
            case 18 -> 22;
            case 19 -> 63;
            case 20 -> 31;
            case 21 -> 44;
            case 22 -> 18;
            case 23 -> 38;
            case 24 -> 14;
            case 25 -> 11;
            case 26 -> 57;
            case 27 -> 52;
            case 28 -> 21;
            case 29 -> 10;
            case 30 -> 61;
            case 31 -> 53;
            case 32 -> 47;
            case 33 -> 8;
            case 34 -> 23;
            case 35 -> 27;
            case 36 -> 60;
            case 37 -> 55;
            case 38 -> 49;
            case 39 -> 58;
            case 40 -> 15;
            case 41 -> 16;
            case 42 -> 62;
            case 43 -> 56;
            case 44 -> 1;
            case 45 -> 40;
            case 46 -> 25;
            case 47 -> 33;
            case 48 -> 7;
            case 49 -> 0;
            case 50 -> 32;
            case 51 -> 41;
            case 52 -> 35;
            case 53 -> 54;
            case 54 -> 51;
            case 55 -> 17;
            case 56 -> 36;
            case 57 -> 50;
            case 58 -> 9;
            case 59 -> 59;
            case 60 -> 5;
            case 61 -> 19;
            case 62 -> 6;
            default -> 48;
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
        CustomFont.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\u0013\u0005\u0002\u00152\u000e\u000f\u001f\u0000I(\u001a\u001f\u001cKX/\t\u0019Y\u0016^4\u000f\u0015\u0019\u0002\u0015\u0013\u001e\b\u0003\fU'";
        objectArray[1] = "`zW2z\u001ekuF}\u001b\u0010`~B'";
        objectArray[2] = "a1AXRb}+C\u0004Hvm(\b\u0015L~k-RXIz~/\b\u008c";
        objectArray[3] = Boolean.TYPE;
        CustomFont.k[3] = "java/lang/Boolean";
        objectArray[4] = "\u0001KP\u001f&p\u001dQRC<d\rR\u0019R;w\u000b\u0017DT q\u0007WP\u001f\u0016j\u0001URP:V\u000bMCX:b";
        objectArray[5] = "Wa\u0004|T]K{\u0006 NI[xM1JA]}\u0017|OEH\u007fM\u020b";
        objectArray[6] = "\u000e3\u0018(\u001b|'\n\u00042\u0019 =\u001e\u00141R1:\r\u0012t\u000f7!\u000b\u001e4\u001b|\u0006\u001a\u0003.\u0015<2D";
        objectArray[7] = "QS[jP(MIY6J<]J\u0012'N4[OHjC-W\u000fN!L9[S\u0012\"M3J\u000fu\u0002M3JsY*F8LDN";
        objectArray[8] = "I\u0018/-\u0017LB\u0017>b|X@\u001c)8POM";
        objectArray[9] = "zF\u0012zu\u000eqI\u00035\u0019\r\u007fK\u0001z5";
        objectArray[10] = "@nE[3m\\tG\u0007)yLw\f\u0016-qJrV[(u_p\f\u0007$vKyP[\u0553";
        objectArray[11] = "\u007fc\u0003(\u001ddcy\u0001t\u0007pszJe\u0003xu\u007f\u0010(\u0006|`}Jt\n\u007ftt\u0016(\u017c";
        objectArray[12] = "\"\b5SfM>\u00127\u000f|Y.\u0011|\u001exQ(\u0014&SuH$T!\u0018`L$\u00145SYW)\u001f\u0001\u0018`L$\u00145";
        objectArray[13] = ">|C\u001b{\u0018\"fAGa\f2e\nVf\u001f4 JZ}\u00047gGT}\u0004>`\n{f\u00198hMVh\u00198aJap\u001d4";
        objectArray[14] = "<:xH$l  z\u0014>x0#1\u00059k6fs\t1~:&xH\u001fU</";
        objectArray[15] = "\u007fx\u001e*O/tw\u000fe27gp\u0006,";
        objectArray[16] = "\u000f0=\u0006\u0013wz\u00106\t\u00028\u001b\u001e=\u0002\u0006bo";
        objectArray[17] = Void.TYPE;
        CustomFont.k[17] = "java/lang/Void";
        objectArray[18] = "W'{Y\u0012\u0003K=y\u0005\b\u0017[>2\u0014\f\u001f];hY\u0001\u0006Q{i\u001eN\u001eM12?\u0015\u0012p4r\u0013\f\u0013J\u0017}\u0004\u0005";
        objectArray[19] = "\u0006hPY\u0000U\u001arR\u0005\u001aA\nq\u0019\u0014\u001eI\ftCY\u042d";
        objectArray[20] = "{N3K:(gT1\u0017 <wWz\u0006$4qR K!0dPz\u04c5";
        objectArray[21] = "LG\u001f6u}P]\u001djoi@^V{kaF[\f6fxJ\u001b\rlndP\u001b\u0017zmm@A\u000b6WdBL\u001djJmPF\u0019\u007fb";
        objectArray[22] = "!O+\u0001~}=U)]di-VbL`a+S8\u0001mx'\u0013*Jm|;O)\u0001ag*H J\"E!Y9Ci";
        objectArray[23] = "r`&6G\u007fnz$j]k~yo{Zxx<-wRmt|&6|Fru&}G";
        objectArray[24] = Integer.TYPE;
        CustomFont.k[24] = "java/lang/Integer";
        objectArray[25] = "\u001cyzY!:\u0000cx\u0005;.\u0010`3\u0014?&\u0016eiY:\"\u0003g3\u00056!\u0017noY\u0249";
        objectArray[26] = "F@o\u0019\u0015 ZZmE\u000f4JY&T\b'L\u001c{R\u0013!@\\o\u0019) DPmE40]FaY\u0000";
        objectArray[27] = "dq._\u0012Io~?\u0010uKzu?[N";
        objectArray[28] = "\u000buk6Rb\u0017oijHv\u0007l\"{L~\u0001ix6Ag\r)j}Ac\u0011ui6Cx\tjmvD9\u0005uk6ic\u0001j^}Fr\u0016bb{E";
        objectArray[29] = "VtbA\u0007\u0018Jn`\u001d\u001d\fZm+\f\u0019\u0004\\hqA\u001c\u0000Ij+\u001d\u0010\u0003]cwA\u0104";
        objectArray[30] = "Etjz+]Ynh&1IIm#75AOhyz8XC(k18\\_thz:GGkl:=\u0006gii!5Mii`98FN";
        objectArray[31] = "\u0013Y+?X\\\u0018V:p5\\\u0018K.";
        objectArray[32] = "DY{l,IOVj#AIOK~AmDJ]\u007f";
        objectArray[33] = "\u0001A$Z\u001aJ\nN5\u0015rJ\u0004A&";
        objectArray[34] = Float.TYPE;
        CustomFont.k[34] = "java/lang/Float";
        objectArray[35] = Double.TYPE;
        CustomFont.k[35] = "java/lang/Double";
        objectArray[36] = "A;9\u001b\u0004#h\u0002%\u0001\u0006\u007fr\u00165\u0002Mnu\u00053G\u0010hn\u0003?\u0007\u0004#I\u0012\"\u001d\nc}L";
        objectArray[37] = "+A\u001f<\u001aE5I\u0005s}D$R\b)[B";
        objectArray[38] = "S\u001f\u001f\\\u0001cO\u0005\u001d\u0000\u001bw_\u0006V\u0011\u001cdYC\u000b\u0017\u0007bU\u0003\u001f\\=cP\u0001+\u0017\u0007bU\u0003\u001f";
        objectArray[39] = "\u00067\u0017\u007f{Y\r8\u00060\u001cA\t$\u0000|9P";
        objectArray[40] = "1\u0010+\u0019~7-\n)Ed#=\tbT`+;\f8\u0019e/.\u000ebEi,:\u0007>\u0019\u01a0";
        objectArray[41] = "r fe\u000fJl(|*GJv\"dmNQ6\u0003\u007fkMZy/CqQOt(uv";
        objectArray[42] = "\u000e`B,Hn'Y^6J2=MN5\u0001#:^Hp\\%!XD0Hn\u0006IY*F.2\u0017";
        objectArray[43] = "\u001bW=\u001cM4\u0007M?@W \u0017NtQP3\u0011\u000b)WK5\u001dK=\u001cp1\u0000L5\\l$\u0000Q3\\X";
        objectArray[44] = "'_B\u007fg09WX0\n* NUl(1\"L";
        objectArray[45] = "/+^]\bd$$O\u0012t}+$I^Jm";
        objectArray[46] = "\u0002mf\u00149$\u001ewdH#0\u000et/Y'8\bqu\u0014*!\u00041g_*%\u0018md\u0014&>\tjm_e\u001c\u0002{tV.\u0012\fkd]$#\u0014";
        objectArray[47] = "-_\ft!\u001cX\u007f\u0007{0S%g\u0014|9\u001aM";
        objectArray[48] = "\u000f|/Y\u0010W\u0011t5\u0016XW\u000b~-QQLK[,V]V\fr7";
        objectArray[49] = "RRft^\rNHd(D\u0019^K/9@\u0011XNutM\bT\u000eg?M\fHRdtA\u0017YUm?\u0002,RGf6I\u0019_Ld\u0017C\u001cHLd";
        objectArray[50] = "J4\u0010K\t\u0015Ad\u001fr\u0005\u000b\u001d\u0002\u0010\u00187\n\r%\f\u0014\u0003\u001cq%\u000f\u001d\u0014\u0005M \u000bJ\u0001g\u001a4\u0006\n\u0012\\\u000f'\u0015\u0000l";
        objectArray[51] = "}R_@k\u0012gCQ^Z\u0014uK^R\u001d\u0004\u001cO\u001c\u00016\u0016w\u0010N]9j}R_@k\u0012gCQ^Z";
        objectArray[52] = "U\tp,1&P\u001c&0[\u05659\u0018w!*jY\u0016'8:Z";
        objectArray[53] = "&\b&\u000eK\u0010-X)7A\u000fa;2SS\u000f\u001d\u001fbSOX\"Z7X.";
        objectArray[54] = "hE\u001e\u0003qn#J\u000eT\u001b\u04a1Q\u0001^\nwk(B\u0000Ku";
        objectArray[55] = "\u0007WH\nNXTZSN1\u0013jX]JSF\u0011\u000eA\u001f\u0001?\u0003A\u0013\u0016HDU]FD1";
        objectArray[56] = "\u000b4t?>c\u0005-g~\u000ff\b.@)`f\b(\u0004 }lU<gppm\u0000R";
        objectArray[57] = "D)e*>\b\u000f&u}T\u0007\u0010*@s2\t\u00192wT3\u000e\u0001\fs|8\u0005\u0007;d\u001ai\u0005A-!j8TL+\u001e";
        objectArray[58] = "1fi\u0003}D x6\u0013E\u0179Jp2\u0005z\u001b1g?\u0011<u";
        objectArray[59] = "#\"$0\u0018:h-4gr\u0214\u001afd9\u001e?c%:x\u001c";
        objectArray[60] = "9KThtSuY\u000fu\u0015W`O\ng|[YA\nwx==\u0018\u000e6n\u0001fK\u0014r\u0015";
        objectArray[61] = "\u0000\\AVf*\n\u001d\u0007\r\u0016;\u0003\\:_s8dO\f\bt,\u001f\u0019\u0010]&U^\u0016\u001c\nmi\u0005E\u0006N\u00160\u001eE\f\n'5\rJ\u00016r/YF\fIxn\u001f\u001d|";
        objectArray[62] = "eW1\u001cz\u0017k\u00199_\n\u0002b ?\u000el\nik!\r4\u0018aZ=\nv\u0007\u0004\nc\tq\u0015v\u0004-\u00012e";
        objectArray[63] = "\u0005\u007fsw#BQ%hr\u0019\u00dd:qz~e\tJzspe8";
        objectArray[64] = "\u0006\u001chY\u0013:\u001b\u0015pUt\u056aeUdF\bp\u0015^mH\bA\u0005Z3H\b*Z\boGt*\b\u000euZO?\u001b\u001d\u007f$";
        objectArray[65] = "M\u000bu9Gn\u0006\u0004en-\u0476t\u00152gV~\u0006\u001b|o\u0015";
        objectArray[66] = "argP 7|{\u007f\\G\u043c\u0002h{H:+yurP6";
        objectArray[67] = "$1=Ytzo>-\u000e\u001e\u021a\u001dtv\t\"a!/%\u0013f";
        objectArray[68] = "QQM>_p\u001a^]i5\u03b4h\u0015\r7Yu\u0011VSv[";
        objectArray[69] = "K`jc\u0007;\u0000oz4m\u0482r~-=\u0016+\u0000pc5U";
        objectArray[70] = "\u00125\f\u0003\u0017qRt\u0006\u000e-SyT{2-/\u0018>WRBoY4Z";
        objectArray[71] = "\u001b0Zn??\n.\u0005~\u0007\u03b0`5\u0012)ew\u001bc\u000e|7\u000e_b\u0002|=t\u000b8\u0019y\u0007";
        objectArray[72] = "X\fU$\u001d\u0006\u0013\u0003Esw#aH\u0015-\u001b\u0003\u0018\u000bKl\u0019";
        objectArray[73] = "L/\u001d'bW\u0018u\u0006\"X\u01fes!\u0014.$\u001c\u0003*\u001d $-";
        objectArray[74] = "f\u0018tvDo-\u0017d!.\u0541_\u0003c%Sd.\u001a}(\u0012\u000f";
        objectArray[75] = "\u000fD?NxaDK/\u0019\u0012\u02596\u0001t\u001e.z\nZ'\u0004j\u0001";
        objectArray[76] = "3\u0016g0\u0012p\u007f\u0004<-s`d\u0011 ?4p\rOm2Oe1\u0014>(\u000b\u001e3\u0016g0\u0012p\u007f\u0004<-s";
        objectArray[77] = "NQE\u0006v\u001e@HVGG\u000fMQY1 \bAYT\u001c.\bAPSwvO\u0010\\\u000f\u00186\u000e\u001aQ5\u001e7JBNNH+\u001f\u00107^\u001a,\f^\fK\t?\u0006 ";
        objectArray[78] = "AZk5KQ\nU{b!\u04eax\u0015yg]\u0000\b\u001epi]1";
        objectArray[79] = ",\u0015`\u0006\u0015^g\u001apQ\u007f\u0283\u0015\u000b'X\u0004Ng\u0005iPG";
        objectArray[80] = "#\u0017\u0010RAph\u0018\u0000\u0005+\u051a\u001aSP[Guc\u0010\u000e\u001aE";
        objectArray[81] = "\u0010\u0010\u001b)d_[\u001f\u000b~\u000eV)QZepP\u0012\u0013Pui?\u0017U\u001cga\u0004U_\f~\u000e";
        objectArray[82] = "2?%Q\u0011c<q-\u0012ap5h1G\u0004|5\u007f\"Navb|*J^m#i7*\u0000-=x;X\u000ec5;K";
        objectArray[83] = "\u0001_-7<5\u0000\u0004=6];Ws2b;3\\8,ac!T\t0f!>1\b5ta=X\tnd`\\";
        objectArray[84] = "+c\u0007m\u0004E;b\fmkUIn\u00079\t\u000028\u001bl[y wIe\u0012\u0002vk\u001c7k";
        objectArray[85] = "?\u00160\u0000'\u001ft\u0019 WM\u03bb\u0006\bw^6\u000ft\u00069Vu";
        objectArray[86] = "?\u0014\"t6\u0001t\u001b2#\\\u02db\u0006[>;`\u0000oZe+a";
        objectArray[87] = "\u0010{zj\u0004D\u0015n,vn\u03f0|k= \u001fR\u0000n(v\u0003";
        objectArray[88] = "Kc-yE\n\u001f96|\u007f\u024ftm$p\u0003A\u0004f-~\u0003p";
        objectArray[89] = "\u0006!6~\u001e\u0015R{-{$\u01709/?wX^I$6yXo";
        objectArray[90] = "\f\u000fo&\u0000\u001a\f\u000ff 8\u022dl[>.DW\u001cP7 Df\fTi D\rS\u00065/8\r\u0001\u0000/2\u0003\u0018\u0012\u0013%L";
        objectArray[91] = "\rMwgu,FBg0\u001f\u02ec4S09d<F]~1'";
        objectArray[92] = "\nOL&\u000e\u0001A@\\qd\u05013\tHmT\u000bSBG}\u0003";
        objectArray[93] = "\u0001=+_\u001dV\\&2\u001d#\u02b3:1.O[R\u00064*\u0018N0";
        objectArray[94] = "LW\u0000+H\u007fI\u0018V2/xX\u0019\u001bBU'Q\b]}\u0010rZi";
        objectArray[95] = "o{ZWmO$tJ\u0000\u0007\u0523V}C\u0004:Fgm\u001d\u001cv";
        objectArray[96] = "g2\u001fc\rzp?\u000b%c`a<\u001a5\u001ffgQ\u0019b\u0004hz0\u001c-Rq\u001d";
        objectArray[97] = "A$~5\u0013u[5p+\"lF%\\#FpMYbu\u001ca\\2='@n ";
        objectArray[98] = "7YS=5\ft\u0007\u0012?P\u000ea\u001e40+\u0014f\u0003\u000e0,\u0004\f\u0019\u000e5)\u0005e\u0005\r2=u7YS=5\ft\u0007\u0012?P";
        objectArray[99] = "Z\u0014f?\"\bT\ru~\u0013\u0018Y\u001dw5o\u000fN){2o\u0003R\u001dmNo\u0000[\ntrj\u0004\f\u001f\u0016%~\tL\f-0m\u001aFr";
        objectArray[100] = "^^[PJ^\u0015QK\u0007 \u02b6g\u001a\u001bYL[\u001eYE\u0018N";
        objectArray[101] = "h95Wk4#6%\u0000\u0001\u0269Q}u^m1(>+\u001fo";
        objectArray[102] = "S\\D3$6V\u0013\u0012*C7C\u0019e73+*X\u0013:\u007f,\u0016\u0003@ ;W";
        objectArray[103] = "\u0018g6\u0010\u0011b\r\";T!d\u0003c;(\\m\u0001i>\u0012Lm\u0000kGCLt\u001cg|V_g\u0016\u0019";
        objectArray[104] = "\u001c\u0014`\u0005BdW\u001bpR(kH\u0017PHSxB\u000eURNx\u007f\u0006}YE~H\u0011\u001b\bE8^TkY\u00145Xk";
        objectArray[105] = "\u0003gbZKo\u0003gk\\s\u036ccc>\b\u0019+\u001fc>\u0001\u001f";
        objectArray[106] = "\u0018\u0014^1eA\u0016DG!UN\u0018Tb=9a\u001cNN$8[uD\u001a-e[\u0018S\u001d?j!";
        objectArray[107] = "\u001bx3)qP\u0006q+%\u0016\u0352xb/1kL\u0003\u007f&)g";
        objectArray[108] = "~\u0019O.&\u0001sGCwJ0EioV\u0016{~\u0019O.&\u0001sGCw";
        objectArray[109] = "dV\u00139/IgZ\u000b#DFk^\u0013,\u0003V\u0002\\\u0013q|I?\\\u0002<\u007f8dV\u00139/IgZ\u000b#D";
        objectArray[110] = "\u000ba92\u0004\u0014@!6'c\u0001@cn6c\u0005J'k5\u0018SVr9L\t\u0007\u0007e5+\u0011\f@t\t'\u000e\u0007Bg22\u001d\u0014H\u0019";
        objectArray[111] = "yGwB\u00154n@eMo\"u\u0018g\u0016\u0003\u0003x\u0004}\b\u0013\u001dt\u0004f\toc%\u001f&\tS8v\u0005b";
        objectArray[112] = "p\u0018_\b\u0007F;\u0017O_m\u01b5I]\u0014XQ]u\u0006GB\u0015&\"\nO@\u0013\u001d7\u0019\\Jm";
        objectArray[113] = "\u0013\u001a5^)'X\u0015%\tC\u039d*\f>P!>QZ\"\u0005sG\u0010U.R8{K\u00064\u0016C";
        objectArray[114] = "f\u00059H(PmU6q\"O!.-\u0014 \"4\u0018z\u00134Yb\u0004/AM";
        objectArray[115] = "\u000b1\t#\u001d=\u0005(\u001ab,>\t;06M>\u001e:\u0002R\\gZ;\u0019/\\2\u001e+y9A<\u001d)B,R/\u0017W";
        objectArray[116] = "\\PLZI\u0011\b\nW_s\u025fc^ES\u000fZ\u0013UL]\u000fk";
        objectArray[117] = "kV\t^~GeO\u001a\u001fOVhV\u0015i(Qd^\u0018D&QdW\u001f/~\u00165[C@>W?VyF?\u0013gI\u0002\u0010#F50\u0019\u0010qAy[FB-N\u0005[\u0014D7S>N\u0007W=-";
        objectArray[118] = "[n%Bl^Q/c\u0019\u001cNRhSFuZDP\u007fKpLE\u0014}X\u007fQ\u0003%xKp\\?";
        objectArray[119] = "\u001f\u0019\t\u000es\u000e\\GH\f\u0016\u0010BiP\u000bp\u0018I\"N\b(\nA\u0013R\u000fj\u0015$\u0019\u000b[z\u0012]ZU\u001axw";
        objectArray[120] = "mHP\u0010\u001e5&\u0004@I`hff\\\u0018\u000fmpV;MPi!A\u0007\u0016\u0003se:";
        objectArray[121] = "p&oM7`0ge@\rP\bG\u0019gK@A,d\u0016f5.l%\u001ck";
        objectArray[122] = "85F\b+((5G\nRy\"\"[\u0011(s#(#\b4rz%G\u0019i\u007f5G^\n7b<}N\n6`E";
        objectArray[123] = "6\u0011\b\u007f\u007f~#T\u0005;Oj&\u0003>?3b-\ty=vg+UFx#lJ\u0013\u00076w37\u0006B;3\u0003";
        Object[] objectArray2 = objectArray;
        objectArray[124] = "7HI\t\"9|GY^H\u0133\u000e\f\t\u0000$<wOWA&";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CustomFont.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                CustomFont.j[n] = clazz = Class.forName(k[n]);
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
        Field field = CustomFont.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CustomFont.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = CustomFont.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = CustomFont.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CustomFont.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CustomFont.o(clazz3, string2, clazz2)) != null) {
                    CustomFont.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CustomFont.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CustomFont.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CustomFont.D(76295136181012L, 0L);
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
        Method method = CustomFont.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CustomFont.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = CustomFont.C(l, l2);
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
                clazz3 = CustomFont.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CustomFont.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CustomFont.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        CustomFont.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CustomFont.D(76295136181012L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CustomFont.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CustomFont.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CustomFont.D(76295136181012L, 0L);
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
            if (c == '\u00aa' || c == '\u00f8' || c == '\u00ff' || c == '\u00da') {
                field = CustomFont.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ff' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CustomFont.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'D' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CustomFont.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CustomFont" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CustomFont.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CustomFont.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CustomFont.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

