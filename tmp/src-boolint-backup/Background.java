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
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_442;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.InputUtils;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl3;
import org.rusherhack.client.impl.Rusherhack$19;
import org.rusherhack.client.impl.Rusherhack$31;
import org.rusherhack.client.impl.Rusherhack$32;
import org.rusherhack.client.impl.RusherhackImpl39;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl54;
import org.rusherhack.client.impl.ModuleCommand$11;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Background
extends ToggleableModule {
    private final BooleanSetting field598;
    private final BooleanSetting field239;
    private final BooleanSetting method43;
    private final BooleanSetting field545;
    private final BooleanSetting invoke107;
    private final Rusherhack$32 field398;
    private final BooleanSetting method21;
    private final NullSetting field41;
    private final Rusherhack$31 field417;
    private final BooleanSetting field458;
    private final Rusherhack$19 field283;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    public ModuleCommand invoke127() {
        Background module_84B487 = this;
        return new ModuleCommand$11(module_84B487, module_84B487);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=1000)
    private void string133(EventRender2D eventRender2D) {
        block36: {
            int n;
            Background module_84B487;
            block37: {
                Setting[] settingArray;
                block35: {
                    block31: {
                        block32: {
                            Background module_84B4872;
                            block33: {
                                block34: {
                                    block29: {
                                        block30: {
                                            long l = a ^ 0x2420130090CFL;
                                            settingArray = Rusherhack$6.invoke63();
                                            module_84B487 = iRenderer2D;
                                            try {
                                                if (Globals.mc.field_1687 == null) {
                                                    return;
                                                }
                                            }
                                            catch (class_151 class_1512) {
                                                throw Background.a(class_1512);
                                            }
                                            IRenderer2D iRenderer2D = RusherHackAPI.getRenderer2D();
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            n = (((Boolean)module_84B487.field283.getValue()).booleanValue()) ? 1 : 0;
                                                            if (settingArray == null) break block29;
                                                            if (n == 0) break block30;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw Background.a(class_1513);
                                                        }
                                                        n = (module_84B487.field538(Globals.mc.field_1755)) ? 1 : 0;
                                                        if (settingArray == null) break block29;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw Background.a(class_1514);
                                                    }
                                                    if (n == 0) break block30;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw Background.a(class_1515);
                                                }
                                                module_84B487.field283.invoke72(3 ^ 3, 3 >> 2, eventRender2D.getRenderContext(), (IRenderer2D)((Object)((RenderContext)((Object)iRenderer2D))));
                                            }
                                            catch (class_151 class_1516) {
                                                throw Background.a(class_1516);
                                            }
                                        }
                                        n = (((Boolean)module_84B487.field417.getValue()).booleanValue()) ? 1 : 0;
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (settingArray == null) break block31;
                                                        if (n == 0) break block32;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw Background.a(class_1517);
                                                    }
                                                    module_84B4872 = module_84B487;
                                                    if (settingArray == null) break block33;
                                                }
                                                catch (class_151 class_1518) {
                                                    throw Background.a(class_1518);
                                                }
                                                if (((Boolean)module_84B4872.field239.getValue()).booleanValue()) break block34;
                                            }
                                            catch (class_151 class_1519) {
                                                throw Background.a(class_1519);
                                            }
                                            n = module_84B487.field538(Globals.mc.field_1755) ? 1 : 0;
                                            if (settingArray == null) break block31;
                                        }
                                        catch (class_151 class_15110) {
                                            throw Background.a(class_15110);
                                        }
                                        if (n == 0) break block32;
                                    }
                                    catch (class_151 class_15111) {
                                        throw Background.a(class_15111);
                                    }
                                }
                                module_84B4872 = module_84B487;
                            }
                            module_84B4872.field417.invoke72(3 ^ 3, 3 >> 2, eventRender2D.getRenderContext(), (IRenderer2D)((Object)((RenderContext)((Object)iRenderer2D))));
                        }
                        n = (((Boolean)module_84B487.field398.getValue()).booleanValue()) ? 1 : 0;
                    }
                    try {
                        try {
                            if (settingArray == null) break block35;
                            if (n == 0) break block36;
                        }
                        catch (class_151 class_15112) {
                            throw Background.a(class_15112);
                        }
                        n = (module_84B487.field538(Globals.mc.field_1755)) ? 1 : 0;
                    }
                    catch (class_151 class_15113) {
                        throw Background.a(class_15113);
                    }
                }
                try {
                    try {
                        if (settingArray == null) break block37;
                        if (n == 0) break block36;
                    }
                    catch (class_151 class_15114) {
                        throw Background.a(class_15114);
                    }
                    Globals.mc.method_22683();
                    n = (int)InputUtils.getMouseX();
                }
                catch (class_151 class_15115) {
                    throw Background.a(class_15115);
                }
            }
            int n2 = n;
            int n3 = (int)InputUtils.getMouseY();
            module_84B487.field398.invoke72(n2, n3, eventRender2D.getRenderContext(), (IRenderer2D)((Object)((RenderContext)((Object)iRenderer2D))));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.ON)
    private void string92(EventRenderScreen object) {
        block32: {
            Rusherhack$32 c_374F11;
            RenderContext renderContext;
            IRenderer2D iRenderer2D;
            block31: {
                boolean bl;
                block29: {
                    Setting[] settingArray;
                    block30: {
                        block27: {
                            block28: {
                                block33: {
                                    block25: {
                                        boolean bl2;
                                        block26: {
                                            class_310 class_3102;
                                            block24: {
                                                long l = a ^ 0x57DDA093EBAAL;
                                                settingArray = Rusherhack$6.invoke63();
                                                Background module_84B487 = object2;
                                                Object object2 = object;
                                                object = module_84B487;
                                                try {
                                                    try {
                                                        class_3102 = Globals.mc;
                                                        if (settingArray == null) break block24;
                                                        if (class_3102.field_1687 != null) break block25;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw Background.a(class_1512);
                                                    }
                                                    class_3102 = Globals.mc;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw Background.a(class_1513);
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        if (class_3102.field_1755 == null) break block25;
                                                        bl2 = ((Background)object).field538(((EventRenderScreen)object2).getScreen());
                                                        if (settingArray == null) break block26;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw Background.a(class_1514);
                                                    }
                                                    if (!bl2) break block25;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw Background.a(class_1515);
                                                }
                                                bl2 = Globals.mc.field_1755.equals(((EventRenderScreen)object2).getScreen());
                                            }
                                            catch (class_151 class_1516) {
                                                throw Background.a(class_1516);
                                            }
                                        }
                                        if (bl2) break block33;
                                    }
                                    return;
                                }
                                iRenderer2D = RusherHackAPI.getRenderer2D();
                                renderContext = new RenderContext(((EventRenderScreen)object2).getGraphics(), ((EventRenderScreen)object2).getPartialTick());
                                try {
                                    try {
                                        bl = (Boolean)((Background)object).field283.getValue();
                                        if (settingArray == null) break block27;
                                        if (!bl) break block28;
                                    }
                                    catch (class_151 class_1517) {
                                        throw Background.a(class_1517);
                                    }
                                    ((Background)object).field283.invoke72(2 & 5, 5 >> 3, renderContext, (IRenderer2D)((Object)((RenderContext)((Object)iRenderer2D))));
                                }
                                catch (class_151 class_1518) {
                                    throw Background.a(class_1518);
                                }
                            }
                            bl = (Boolean)((Background)object).field417.getValue();
                        }
                        try {
                            try {
                                if (settingArray == null) break block29;
                                if (!bl) break block30;
                            }
                            catch (class_151 class_1519) {
                                throw Background.a(class_1519);
                            }
                            ((Background)object).field417.invoke72(3 >> 2, 3 & 4, renderContext, (IRenderer2D)((Object)((RenderContext)((Object)iRenderer2D))));
                        }
                        catch (class_151 class_15110) {
                            throw Background.a(class_15110);
                        }
                    }
                    try {
                        c_374F11 = ((Background)object).field398;
                        if (settingArray == null) break block31;
                        bl = (Boolean)c_374F11.getValue();
                    }
                    catch (class_151 class_15111) {
                        throw Background.a(class_15111);
                    }
                }
                try {
                    if (!bl) break block32;
                    c_374F11 = ((Background)object).field398;
                }
                catch (class_151 class_15112) {
                    throw Background.a(class_15112);
                }
            }
            c_374F11.invoke72(((EventRenderScreen)object2).getMouseX(), ((EventRenderScreen)object2).getMouseY(), renderContext, (IRenderer2D)((Object)((RenderContext)((Object)iRenderer2D))));
        }
    }

    public Background() {
        super("Background", "Cool additions to the background of GUIs", ModuleCategory.CLIENT);
        long l = a ^ 0x1821831F7FB9L;
        Background module_84B487 = this;
        long unused0 = 0x247F7ECCEBD4BEF5L ^ l;
        long unused1 = 0x44AA8A92697C792AL ^ l;
        Background module_84B4872 = this;
        module_84B487.field398 = new Rusherhack$32();
        Background module_84B4873 = this;
        module_84B4872.field417 = new Rusherhack$31();
        Background module_84B4874 = this;
        long unused2 = 0x30F6479A38DD296FL ^ l;
        module_84B487.field239 = new BooleanSetting("AlwaysOn", (3 ^ 3) != 0);
        Background module_84B4875 = this;
        module_84B487.field283 = new Rusherhack$19();
        Background module_84B4876 = this;
        long unused3 = 0x4F758BB3625208F5L ^ l;
        module_84B487.field41 = new NullSetting("Visibility");
        Background module_84B4877 = this;
        long unused4 = 0x47DC7E5F597FC6B3L ^ l;
        module_84B487.method43 = new BooleanSetting("ClickGui", 5 >> 2);
        Background module_84B4878 = this;
        long unused5 = 0x4B45BC0304BE0591L ^ l;
        module_84B487.field545 = new BooleanSetting("HudEditor", 3 >> 1);
        Background module_84B4879 = this;
        long unused6 = 0x632B6F0000656489L ^ l;
        module_84B487.field458 = new BooleanSetting("Windows", (4 ^ 5) != 0);
        Background module_84B48710 = this;
        long unused7 = 0x5F9BE7E9B9A0A5CAL ^ l;
        module_84B487.field598 = new BooleanSetting("Chat", (4 ^ 5) != 0);
        Background module_84B48711 = this;
        long unused8 = 0x5898B580A9FB280DL ^ l;
        module_84B487.method21 = new BooleanSetting("MainMenu", 3 >> 1);
        Background module_84B48712 = this;
        long unused9 = 0x518A3AE718339CB8L ^ l;
        module_84B487.invoke107 = new BooleanSetting("Others", (4 ^ 5) != 0);
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[5 >> 3] = this.field239;
        module_84B487.field417.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[(int)f];
        settingArray2[3 ^ 3] = this.method43;
        settingArray2[2 ^ 3] = this.field545;
        settingArray2[2] = this.field458;
        settingArray2[3] = this.field598;
        settingArray2[4] = this.method21;
        settingArray2[5] = this.invoke107;
        this.field41.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[4];
        settingArray3[3 ^ 3] = this.field398;
        settingArray3[5 >> 2] = this.field417;
        settingArray3[2] = this.field283;
        settingArray3[3] = this.field41;
        this.registerSettings(settingArray3);
    }

    private boolean field538(class_437 object) {
        boolean bl;
        block40: {
            block41: {
                Setting[] settingArray;
                block38: {
                    block39: {
                        block36: {
                            block37: {
                                block34: {
                                    block35: {
                                        block32: {
                                            block33: {
                                                Object object2;
                                                block30: {
                                                    block31: {
                                                        long l = a ^ 0x577D83138FBBL;
                                                        settingArray = Rusherhack$6.invoke63();
                                                        Background module_84B487 = object3;
                                                        Object object3 = object;
                                                        object = module_84B487;
                                                        try {
                                                            try {
                                                                object2 = object3;
                                                                if (settingArray == null) break block30;
                                                                if (object2 == null) {
                                                                }
                                                                break block31;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw Background.a(class_1512);
                                                            }
                                                            return (2 & 5) != 0;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw Background.a(class_1513);
                                                        }
                                                    }
                                                    object2 = object3;
                                                }
                                                try {
                                                    try {
                                                        bl = object2 instanceof RusherhackImpl39;
                                                        if (settingArray == null) break block32;
                                                        if (bl) {
                                                        }
                                                        break block33;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw Background.a(class_1514);
                                                    }
                                                    return (Boolean)((Background)object).method43.getValue();
                                                }
                                                catch (class_151 class_1515) {
                                                    throw Background.a(class_1515);
                                                }
                                            }
                                            bl = object3 instanceof RusherhackImpl54;
                                        }
                                        try {
                                            try {
                                                if (settingArray == null) break block34;
                                                if (bl) {
                                                }
                                                break block35;
                                            }
                                            catch (class_151 class_1516) {
                                                throw Background.a(class_1516);
                                            }
                                            return (Boolean)((Background)object).field545.getValue();
                                        }
                                        catch (class_151 class_1517) {
                                            throw Background.a(class_1517);
                                        }
                                    }
                                    bl = object3 instanceof RusherhackImpl3;
                                }
                                try {
                                    try {
                                        if (settingArray == null) break block36;
                                        if (bl) {
                                        }
                                        break block37;
                                    }
                                    catch (class_151 class_1518) {
                                        throw Background.a(class_1518);
                                    }
                                    return (Boolean)((Background)object).field458.getValue();
                                }
                                catch (class_151 class_1519) {
                                    throw Background.a(class_1519);
                                }
                            }
                            bl = object3 instanceof class_408;
                        }
                        try {
                            try {
                                if (settingArray == null) break block38;
                                if (bl) {
                                }
                                break block39;
                            }
                            catch (class_151 class_15110) {
                                throw Background.a(class_15110);
                            }
                            return (Boolean)((Background)object).field598.getValue();
                        }
                        catch (class_151 class_15111) {
                            throw Background.a(class_15111);
                        }
                    }
                    bl = object3 instanceof class_442;
                }
                try {
                    try {
                        if (settingArray == null) break block40;
                        if (bl) {
                        }
                        break block41;
                    }
                    catch (class_151 class_15112) {
                        throw Background.a(class_15112);
                    }
                    return (Boolean)((Background)object).method21.getValue();
                }
                catch (class_151 class_15113) {
                    throw Background.a(class_15113);
                }
            }
            bl = (Boolean)((Background)object).invoke107.getValue();
        }
        return bl;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xF1D;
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
                throw new RuntimeException("org/rusherhack/client/impl/Background", exception);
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
            Background.c[n2] = Background.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Background.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Background" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 1;
            case 1 -> 21;
            case 2 -> 48;
            case 3 -> 8;
            case 4 -> 3;
            case 5 -> 15;
            case 6 -> 59;
            case 7 -> 25;
            case 8 -> 32;
            case 9 -> 57;
            case 10 -> 4;
            case 11 -> 44;
            case 12 -> 27;
            case 13 -> 60;
            case 14 -> 16;
            case 15 -> 47;
            case 16 -> 6;
            case 17 -> 29;
            case 18 -> 26;
            case 19 -> 24;
            case 20 -> 31;
            case 21 -> 42;
            case 22 -> 18;
            case 23 -> 28;
            case 24 -> 36;
            case 25 -> 13;
            case 26 -> 2;
            case 27 -> 49;
            case 28 -> 46;
            case 29 -> 33;
            case 30 -> 17;
            case 31 -> 40;
            case 32 -> 63;
            case 33 -> 56;
            case 34 -> 19;
            case 35 -> 10;
            case 36 -> 30;
            case 37 -> 12;
            case 38 -> 53;
            case 39 -> 0;
            case 40 -> 51;
            case 41 -> 14;
            case 42 -> 23;
            case 43 -> 9;
            case 44 -> 11;
            case 45 -> 55;
            case 46 -> 54;
            case 47 -> 61;
            case 48 -> 52;
            case 49 -> 62;
            case 50 -> 50;
            case 51 -> 45;
            case 52 -> 5;
            case 53 -> 7;
            case 54 -> 58;
            case 55 -> 38;
            case 56 -> 43;
            case 57 -> 39;
            case 58 -> 35;
            case 59 -> 41;
            case 60 -> 22;
            case 61 -> 34;
            case 62 -> 20;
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
        Background.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "Bn7()6^t5t3\"Nw~e7*Hr$(:3D26c:7Xn5(6,Ii<cu\u000eBx%j>\u0000Lh5a41T";
        objectArray[1] = "\u001f\u0005T~K\u001f\u0003\u001fV\"Q\u000b\u0013\u001c\u001d3U\u0003\u0015\u0019G~P\u0007\u0000\u001b\u001d\u013e";
        objectArray[2] = "\u0004}%/Kn\u0018g'sQz\bdlbVi\u000e!1dMo\u0002a%/{t\u0004c'`WH\u000e{6hW|";
        objectArray[3] = "n>\u001d\u001c#:r$\u001f@9.b'TQ>=db\tW%;h\"\u001d\u001c\u0002*u8\u0013\\6";
        objectArray[4] = "h]/U]\u0012Ad3O_N[p#L\u0014_\\c%\tIYGe)I]\u0012`t4SSRT*";
        objectArray[5] = Void.TYPE;
        Background.i[5] = "java/lang/Void";
        objectArray[6] = "\u007fu8t-oco:(7{slq93sui+t6w`kq\u044a";
        objectArray[7] = "GH\u000et:\u0003LG\u001f;V\u0000BE\u001dtz";
        objectArray[8] = Boolean.TYPE;
        Background.i[8] = "java/lang/Boolean";
        objectArray[9] = "0Ca\u001cF\b,Yc@\\\u001c<Z(QX\u0014:_r\u001cU\r6\u001fs[\u001a\n6_b]CS\bXhV[\n\tXcE|\u001c1UjWF?>Bc";
        objectArray[10] = "dUrh|ioZc'\u0001q|]jn";
        objectArray[11] = "\u0004+=\u0003J\u001d\u00181?_P\t\b2tNT\u0001\u000e7.\u0003Q\u0005\u001b5t\u00e7";
        objectArray[12] = "E }B\u0017yY:\u007f\u001e\rmI94\u000f\teO<nB\faZ>4\u03f4";
        objectArray[13] = " 4Q\u0000T\u001a<.S\\N\u000e,-\u0018MJ\u0006*(B\u0000G\u001f&hPKG\u001b:4S\u0000K\u0000+3ZK\b\" \"CBC";
        objectArray[14] = "9Z7*\u000fc\u0010c+0\r?\nw;3F.\rd=v\u001b(\u0016b16\u000fc1s,,\u0001#\u0005-";
        objectArray[15] = "c[\tD@A\u007fA\u000b\u0018ZUoB@\t]Fi\u0007\u001d\u000fF@eG\tD|A`E=\u000fF@eG\t";
        objectArray[16] = "?{$\u0003fZ#a&_|N3bmNxF5g7\u0003u_9'6D:j<l.Hz[\u0012h0H";
        objectArray[17] = "+\u0013R12? \u001cC~S1+\u0017G$";
        objectArray[18] = "u5@\u0003$Vi/B_>By,\tN:J\u007f)S\u0003?Nj+\t\u0274";
        objectArray[19] = "\u000b%\u001e\u0006l\t\"\u001c\u0002\u001cnU8\b\u0012\u001f%D?\u001b\u0014ZxB$\u001d\u0018\u001al\t\u0003\f\u0005\u0000bI7R";
        objectArray[20] = "\u000b\u007f,dUC\u000b\u007f;8YL\u00114;&YY\u0016Ei\u007f\t";
        objectArray[21] = "W\u000eR#{jK\u0014P\u007fa~[\u0017\u001bnev]\u0012A#hoQRP{lqL\u000f\u001b\u007flq\\\u0019G#Li]\u0012A_lq\\\u0019G^jm]\u0019[";
        objectArray[22] = Float.TYPE;
        Background.i[22] = "java/lang/Float";
        objectArray[23] = "mal[Kpma{\u0007G\u007fw*{\u0019Gjp[,F\u0011";
        objectArray[24] = Integer.TYPE;
        Background.i[24] = "java/lang/Integer";
        objectArray[25] = "3qT4p5/kVhj!?h\u001dyn)9mG4c05-A\u007fl$9q\u001dHg.8fAYm.(fKn";
        objectArray[26] = "\u0010A&::D\f[$f P\u001cXow$X\u001a]5:)A\u0016\u001d3q&U\u001aAo]\u001aT\u0011W$f-CMw";
        objectArray[27] = "Y %A6FY 2\u001d:ICk2\u0003:\\D\u001ab^k";
        objectArray[28] = "iM$f\u0015,iM3:\u0019#s\u00063$\u00196twf{@";
        objectArray[29] = "f\u001dF\u0010\r/z\u0007DL\u0017;j\u0004\u000f]\u00133l\u0001U\u0010\u001e*`AsK\f2l\u001di_\u001c1H?h";
        objectArray[30] = "Z\r\u001d(QWZ\r\nt]X@F\nj]MG7Z5\u000e";
        objectArray[31] = "\u0019S\u0011B`D\u0005I\u0013\u001ezP\u0015JX\u000f~X\u0013O\u0002BsA\u001f\u000f1\u0000}S\u0017M\u0005";
        objectArray[32] = "F&Ki=\u0006Z<I5'\u0012J?\u0002$#\u001aL:Xi.\u0003@zI1*\u001d]'\u00025*\u001dM1^i\n\u0005L:X\u0015*\u001dM1^u\u000b";
        objectArray[33] = "@7w#w\u0012\\-u\u007fm\u0006L.>ni\u000eJ+d#d\u0017Fkeyl\u000b\\kYcu\u0012[\u0010ddi\u0014";
        objectArray[34] = Double.TYPE;
        Background.i[34] = "java/lang/Double";
        objectArray[35] = "\u001bolE=\u007f\u001bo{\u00191p\u0001${\u00071e\u0006U)[d'";
        objectArray[36] = "F\u0013#\u00106FZ\t!L,RJ\nj](ZL\u000f0\u0010%C@O\"[%G\\\u0013!\u0010'\\D\f%P \u001dd\u000e K(Vj\u000e)S%]M";
        objectArray[37] = "'2\u0001\u001a\u0012]38\u001d&\u0244!g+\u0010\u0016\u0017Y>+\u0005A";
        objectArray[38] = "q\u000e\t\u0006t\"r\u0006\u000fKD{'\u0006.\u0007.I&\u0016\t\u001b\"}0j\u0019G6{4Q\u000b\u00179)KQ\u000f\u001c>`7SH\b&\u0012";
        objectArray[39] = "\u001f3\u0006v&W\u001en\b9Y\u0003\u0017/,+?\u0000\u0017)=!?\u0010\u0017#\nF9\n\u000b.\u000799\\\u0005(v";
        objectArray[40] = "ID*KalWN{\u000b\u001f3J\u0002BRe F\u0017~g~7D~tCo<N\u0012~\u0005d>'";
        objectArray[41] = "s\u0001rJ%um\u000b#\n[*pG\u0019Q!(p]BU:+tW<\u0001 x\";";
        objectArray[42] = "\u0011if\u001f9\u0004\u0012a`R\t[FqD\nmIF\rp\u0018y\rP6}\u0003f\u0005+";
        objectArray[43] = "~\u000b\u000e\u0019\rJj\u0001\u0012%\u05416>\u0012\u001f\u0015\bNg\u0012\nB";
        objectArray[44] = "V0/1uaB:3\r\u04ae\u001d\u0016)>=peO)+j";
        objectArray[45] = "I6x*`G\u0012631\u0007\rwd1>xHG?336!I(><n\u0011\u0012*3r\u0007";
        objectArray[46] = "\u001eqtv4z\u000bhia\u000b\u029eu`$bbbNrtm0\u001d";
        objectArray[47] = "fT\u001cn<1}K\u001f:Q#nZdl,7nv!m)%~_Ju.<j&";
        objectArray[48] = "\bAy^|\u001d\u0014\bv\u0002G\n\u000b\u0015\u007f\u0002\u0010]TH$n$^\n@{P)\u000e\u0015D";
        objectArray[49] = "s1%d9\u001b%p$(\t\u000e)n-y`\u0002\u0010`-iddp5 ,g\u0016vo*n\t";
        objectArray[50] = "\"\u007fS::46uO\u0006\u0228HkwOjw(ad\u001ca";
        objectArray[51] = "B]j\u0018\u0006(\bS4Nol\u001e_6\u000e\u0013{\tk:\t\u0013w\u0015_,u\u0003+\u0001Y(N\u0011{\u000e\u000bWN\u0015p\tB+LRd\u00110";
        objectArray[52] = "z\u001bi\u001fXWfRfCc@yOoC4\u0017'\u001f6/\fOvKgQXU%\u001d";
        objectArray[53] = "0W\u000bY[[$]\u0017e\u0411'pN\u001aU^_)N\u000f\u0002";
        objectArray[54] = "\u001a\t\b;~\b\u000e\u0003\u0014\u0007\u00eet\n\u0015\u001fviI\u0018UKm";
        objectArray[55] = "H\u0005\u0014\u000e]2\u001e\u001d\u001aTg\u0388w\u0014\f\u0006\u001aqO\u001fJ\u000f\u0003\t\u0018\u0000\u001a\u0016\u001f1\u0013F\u0013\u000fgi\u0011\n\n\u001a\u0018iG\u0004\fk\u00064\u001d\u0001\fZ\u0019rJDwP\u001do\r\t\u000bRZ{\u0015{";
        objectArray[56] = "\u0012mgP1E\fg6\u0010O\u001a\u0011+\u0012G2\u000e\u0011\u0006WO4\u0018\u0001/oDr\u0011\u0018W";
        objectArray[57] = "j1jJoQq.i\u001e\u0002Cb?\u0012H\u007fWb\u0012WIzEr:<Q}\\fC";
        objectArray[58] = "\u0019m,:\u000f3\u0012?\"E$\r<B\u001a\u0019o-\u001f\u007f#%\u0015&Mq";
        objectArray[59] = "bo\tH\u0000@ve\u0015t\u01aa<\"v\u0018D\u0005D{v\r\u0013";
        objectArray[60] = "t\u0001\u0007\u0013\u0017z`\u000b\u001b/\u04aa\u0006b\u0006\u0017F\u0007x6\u001cD\u0010k81\u000eAA\u0019>k\u0004\u0003/";
        objectArray[61] = "\u007f)Vs\u001c}k#JO\u039c\u0001:&N)\u0005xw.L ";
        objectArray[62] = "\u0005`\u0001a#yS!\u0000-\u0013xQ<\u0010|Th8fQx+hJ`\u000bri\u0006\u0005`\u0001a#yS!\u0000-\u0013";
        objectArray[63] = "\u0003szVME\u0017yfjX9\u0017t8\u000e\u0000[\u001c~9T1T\u001b)`[S_\u0011(:j";
        objectArray[64] = "f\u0001wi8.l\u0012$b\t\u03cfV\u0000nht6n\u000b(amN9\u0014xxqv2Rqa\t.0\u001ehtv.f\u0010n\u0005hs<\u0015n4w5kP\u0015>s(,\u001di<4<4o";
        objectArray[65] = "|+P#@Eh!L\u001f\u05269}\"\u0013z_\u0007xrIq<";
        objectArray[66] = "R8\u0019\u0001\u0018s\t;\t\bfc\\+/\u001c\u0000`\\-\u0018\u000b\\@16H\u001b\u001cw\u0000)\u000eLY\f";
        objectArray[67] = "\f;\u0014\u001eQ'\u00181\b\"\u03fe[J#\tG\u0017`\u001c;\u0007\u001d";
        objectArray[68] = "\u0000\u0019,\u0002%~\u001e\u0013}B[!\u0003_S\b26\u000eBw\t[-\u001cAx\u001d+7\u0013N r";
        objectArray[69] = "r:m ^!l0<` ~q|\u00187]jqP]?[|axe4\u001dux\u0000";
        objectArray[70] = "B6\u0016orI^\u007f\u00193IUMs\u00148%g\u001a5Jor0GlE\",Q\u001e\u007f\u0004oI";
        objectArray[71] = "RU0kTMF_,W\u041d1\u0012L!gQIKL40";
        objectArray[72] = "a\u001b\n~!Lu\u0011\u0016B\u04810!\u0002\u001br$Hx\u0002\u000e%";
        objectArray[73] = "Y`:\u001f\u000bZ\u0001|:\u001fvNV\u0011#O\u0014\u001b\u0006h?\u0006\u001bG";
        objectArray[74] = "0r&>-vbi|%_fZ*5& #jq7+nJdf:$6z?d7j_";
        Object[] objectArray2 = objectArray;
        objectArray[75] = "y5lm>e4=nd[\u039dE3qf&d}87o?\u001c*'gv#$!ano[|#-wz$|u#q\u000b:!/&q:%gxc\n0!z?.v2fn'\\";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Background.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                Background.g[n] = clazz = Class.forName(i[n]);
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
        Field field = Background.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Background.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Background.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Background.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Background.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Background.o(clazz3, string2, clazz2)) != null) {
                    Background.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Background.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Background.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Background.D(1198740494192985L, 0L);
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
        Method method = Background.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Background.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Background.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = Background.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Background.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Background.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Background.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Background.D(1198740494192985L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Background.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Background.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Background.D(1198740494192985L, 0L);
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
            if (c == '\u00f9' || c == '\u00e2' || c == '\u00cb' || c == '\u00ec') {
                field = Background.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Background.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Background.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Background" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Background.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Background.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

