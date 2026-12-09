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
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2480;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_364;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_471;
import net.minecraft.class_479;
import net.minecraft.class_481;
import net.minecraft.class_491;
import net.minecraft.class_518;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.gui.IMixinAbstractContainerScreen;
import org.rusherhack.client.api.accessors.gui.IMixinScreen;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl5;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.Rusherhack$114;
import org.rusherhack.client.impl.Rusherhack$141;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$144;
import org.rusherhack.client.impl.Rusherhack$160;
import org.rusherhack.client.impl.Rusherhack$214;
import org.rusherhack.client.impl.Rusherhack$261;
import org.rusherhack.client.impl.events.game.EventCancellableImpl20;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl2;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ExtraChest
extends ToggleableModule {
    private final BooleanSetting field64;
    private final ListSetting<class_1792> string52;
    private final BooleanSetting string153;
    private final EnumSetting<Rusherhack$214> field410;
    private final NumberSetting<Integer> string159;
    private final EnumSetting<Rusherhack$214> field218;
    private Rusherhack$261 field339;
    private final ListSetting<class_1792> field296;
    private final ListSetting<class_1792> invoke38;
    private final BooleanSetting field346;
    private final EnumSetting<Rusherhack$261> field25;
    private final Rusherhack$144 field46;
    private final NumberSetting<Integer> string82;
    private final EnumSetting<Rusherhack$214> method47;
    private class_4185 field462;
    private final Rusherhack$141 decode2;
    private final BooleanSetting field162;
    private final Rusherhack$114 field590;
    private final ListSetting<class_1792> invoke23;
    private final BooleanSetting field437;
    private class_4185 string156;
    private final NumberSetting<Integer> decode11;
    private final ListSetting<class_1792> L;
    private class_342 field164;
    private final ListSetting<class_1792> method18;
    private final ColorSetting field84;
    private final ColorSetting field88;
    private final BooleanSetting field480;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

// [decompilation] body replaced: obfuscated control flow
    private boolean field521(class_1799 var1_2) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    private boolean field386(class_437 object) {
        boolean bl;
        int n;
        block27: {
            block25: {
                block26: {
                    Object object2;
                    block24: {
                        long l = a ^ 0x68F5599BE346L;
                        n = RusherhackImpl33.field192();
                        ExtraChest module_8EDE0D = object3;
                        Object object3 = object;
                        object = module_8EDE0D;
                        try {
                            object2 = object3;
                            if (n != 0) break block24;
                            if (object2 == null) return false;
                        }
                        catch (class_151 class_1512) {
                            throw ExtraChest.a(class_1512);
                        }
                        object2 = object3;
                    }
                    try {
                        try {
                            try {
                                try {
                                    boolean bl2;
                                    try {
                                        try {
                                            bl2 = object2 instanceof class_518;
                                            if (n != 0) return bl2;
                                            if (bl2) return false;
                                        }
                                        catch (class_151 class_1513) {
                                            throw ExtraChest.a(class_1513);
                                        }
                                        bl2 = object3 instanceof class_481;
                                        if (n != 0) return bl2;
                                    }
                                    catch (class_151 class_1514) {
                                        throw ExtraChest.a(class_1514);
                                    }
                                    if (bl2) return false;
                                }
                                catch (class_151 class_1515) {
                                    throw ExtraChest.a(class_1515);
                                }
                                bl = object3 instanceof class_491;
                                if (n != 0) break block25;
                            }
                            catch (class_151 class_1516) {
                                throw ExtraChest.a(class_1516);
                            }
                            if (!bl) break block26;
                            return false;
                        }
                        catch (class_151 class_1517) {
                            throw ExtraChest.a(class_1517);
                        }
                    }
                    catch (class_151 class_1518) {
                        throw ExtraChest.a(class_1518);
                    }
                }
                bl = object3 instanceof class_479;
            }
            try {
                try {
                    if (n != 0) break block27;
                    if (bl) {
                        return 5 >> 3 != 0;
                    }
                }
                catch (class_151 class_1519) {
                    throw ExtraChest.a(class_1519);
                }
            }
            catch (class_151 class_15110) {
                throw ExtraChest.a(class_15110);
            }
            bl = object3 instanceof class_471;
        }
        try {
            try {
                if (n != 0) return bl;
                if (bl) {
                    return (2 & 5) != 0;
                }
            }
            catch (class_151 class_15111) {
                throw ExtraChest.a(class_15111);
            }
        }
        catch (class_151 class_15112) {
            throw ExtraChest.a(class_15112);
        }
        bl = object3 instanceof class_465;
        return bl;
    }

    @Subscribe(stage=Stage.PRE)
    private void field357(EventCancellableImpl2 object) {
        block36: {
            boolean bl;
            ExtraChest module_8EDE0D;
            long l;
            block35: {
                boolean bl2;
                int n;
                block32: {
                    class_342 class_3422;
                    block34: {
                        block33: {
                            l = a ^ 0x2D94213F0329L;
                            n = RusherhackImpl33.field535();
                            module_8EDE0D = class_17352;
                            class_1735 class_17352 = ((EventCancellableImpl2)object).field95();
                            try {
                                if (!class_17352.method_7681()) {
                                    return;
                                }
                            }
                            catch (class_151 class_1512) {
                                throw ExtraChest.a(class_1512);
                            }
                            object = ((EventCancellableImpl2)object).field385();
                            class_1799 class_17992 = class_17352.method_7677();
                            bl2 = class_2248.method_9503(class_17992.method_7909()) instanceof class_2480;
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
                                                                    bl = (Boolean)module_8EDE0D.field480.getValue();
                                                                    if (n == 0) break block32;
                                                                    if (bl) {
                                                                    }
                                                                    break block33;
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw ExtraChest.a(class_1513);
                                                                }
                                                                class_3422 = module_8EDE0D.field164;
                                                                if (n == 0) break block34;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw ExtraChest.a(class_1514);
                                                            }
                                                            if (class_3422 != null) {
                                                            }
                                                            break block33;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw ExtraChest.a(class_1515);
                                                        }
                                                        bl = Globals.mc.field_1755 instanceof class_465;
                                                        if (n == 0) break block32;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw ExtraChest.a(class_1516);
                                                    }
                                                    if (bl) {
                                                    }
                                                    break block33;
                                                }
                                                catch (class_151 class_1517) {
                                                    throw ExtraChest.a(class_1517);
                                                }
                                                bl = module_8EDE0D.field164.method_1882().isBlank();
                                                if (n == 0) break block32;
                                            }
                                            catch (class_151 class_1518) {
                                                throw ExtraChest.a(class_1518);
                                            }
                                            if (!bl) {
                                            }
                                            break block33;
                                        }
                                        catch (class_151 class_1519) {
                                            throw ExtraChest.a(class_1519);
                                        }
                                        bl = module_8EDE0D.field521(class_17992);
                                        if (n == 0) break block32;
                                    }
                                    catch (class_151 class_15110) {
                                        throw ExtraChest.a(class_15110);
                                    }
                                    if (!bl) break block33;
                                }
                                catch (class_151 class_15111) {
                                    throw ExtraChest.a(class_15111);
                                }
                                class_1735 class_17353 = class_17352;
                                ((class_332)object).method_25294(class_17353.field_7873, class_17353.field_7872, class_17352.field_7873 + 16, class_17352.field_7872 + 16, module_8EDE0D.field84.getValueRGB());
                                return;
                            }
                            catch (class_151 class_15112) {
                                throw ExtraChest.a(class_15112);
                            }
                        }
                        class_3422 = module_8EDE0D.string153.getValue();
                    }
                    bl = (Boolean)((Object)class_3422);
                }
                try {
                    if (n == 0) break block35;
                    if (!bl) break block36;
                }
                catch (class_151 class_15113) {
                    throw ExtraChest.a(class_15113);
                }
                bl = bl2;
            }
            try {
                if (bl) {
                    class_1735 class_17354 = class_17352;
                    ((class_332)object).method_25294(class_17354.field_7873, class_17354.field_7872, class_17352.field_7873 + 16, class_17352.field_7872 + 16, module_8EDE0D.field88.getValueRGB());
                }
            }
            catch (class_151 class_15114) {
                throw ExtraChest.a(class_15114);
            }
        }
    }

    public ExtraChest() {
        super("ExtraChest", RenderImpl3.field201("Automatically steal/fill items from containers"), ModuleCategory.MISC);
        block56: {
            boolean bl;
            block58: {
                block57: {
                    int n;
                    block55: {
                        Rusherhack$160 c_F7B658;
                        Iterator iterator;
                        Iterator iterator2;
                        ExtraChest module_8EDE0D;
                        long l;
                        block45: {
                            RusherhackImpl5 c_238D57;
                            block54: {
                                boolean bl2;
                                RusherhackImpl5 c_238D572;
                                block52: {
                                    block53: {
                                        RusherhackImpl5 c_238D573;
                                        block50: {
                                            block51: {
                                                RusherhackImpl5 c_238D574;
                                                block48: {
                                                    block49: {
                                                        RusherhackImpl5 c_238D575;
                                                        block46: {
                                                            block47: {
                                                                RusherhackImpl5 c_238D576;
                                                                block43: {
                                                                    block44: {
                                                                        l = a ^ 0x229E902F10D2L;
                                                                        module_8EDE0D = iterator2;
                                                                        long unused0 = 0xA5B7BB4E8FB3EB5L ^ l;
                                                                        long unused1 = 0x2B73210F16E6ACF0L ^ l;
                                                                        ExtraChest module_8EDE0D2 = module_8EDE0D;
                                                                        long unused2 = 0x690E4AF86112A178L ^ l;
                                                                        long unused3 = 0x76F4ACFA71D07E81L ^ l;
                                                                        module_8EDE0D.field64 = new BooleanSetting("Buttons", RenderImpl3.field201("<enc:688d3e2a>"), (2 ^ 3) != 0);
                                                                        ExtraChest module_8EDE0D3 = module_8EDE0D;
                                                                        long unused4 = 0x3A5500012BE069CL ^ l;
                                                                        long unused5 = 0x5FA38B4793A8217EL ^ l;
                                                                        module_8EDE0D2.field162 = new BooleanSetting("UseConfigs", RenderImpl3.field201("<enc:6845895c>"), 5 >> 3);
                                                                        ExtraChest module_8EDE0D4 = module_8EDE0D;
                                                                        long unused6 = 0x577BBEAC0F1452A2L ^ l;
                                                                        module_8EDE0D.field25 = new EnumSetting<Rusherhack$261>("Mode", Rusherhack$261.OFF);
                                                                        ExtraChest module_8EDE0D5 = module_8EDE0D;
                                                                        long unused7 = 0x7AF70C509EE474BCL ^ l;
                                                                        module_8EDE0D.field410 = new EnumSetting<Rusherhack$214>(RenderImpl3.field201("<enc:70a8c0b9>"), Rusherhack$214.ALL);
                                                                        ExtraChest module_8EDE0D6 = module_8EDE0D;
                                                                        long unused8 = 0x5F70D4CF49C250EEL ^ l;
                                                                        module_8EDE0D.field218 = new EnumSetting<Rusherhack$214>("FillMode", Rusherhack$214.WHITELIST);
                                                                        ExtraChest module_8EDE0D7 = module_8EDE0D;
                                                                        long unused9 = 0x54EB02564E9421C9L ^ l;
                                                                        module_8EDE0D.method47 = new EnumSetting<Rusherhack$214>(RenderImpl3.field201("<enc:7155dce8>"), Rusherhack$214.ALL);
                                                                        ExtraChest module_8EDE0D8 = module_8EDE0D;
                                                                        long unused10 = 0x1C321A95EB01B39DL ^ l;
                                                                        module_8EDE0D.method18 = new ItemListSetting("Steal Whitelist", new class_1792[2 & 5]).setVisibility(() -> {
                                                                            boolean bl;
                                                                            block10: {
                                                                                block11: {
                                                                                    long l = a ^ 0x49CFA9CB449FL;
                                                                                    int n = RusherhackImpl33.field535();
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    bl = ((Rusherhack$261)((Object)((Object)this.field25.getValue()))).equals((Object)Rusherhack$261.STEAL);
                                                                                                    if (n == 0) break block10;
                                                                                                    if (bl) {
                                                                                                    }
                                                                                                    break block11;
                                                                                                }
                                                                                                catch (class_151 class_1512) {
                                                                                                    throw ExtraChest.a(class_1512);
                                                                                                }
                                                                                                bl = ((Rusherhack$214)((Object)((Object)this.field410.getValue()))).equals((Object)Rusherhack$214.WHITELIST);
                                                                                                if (n == 0) break block10;
                                                                                            }
                                                                                            catch (class_151 class_1513) {
                                                                                                throw ExtraChest.a(class_1513);
                                                                                            }
                                                                                            if (bl) {
                                                                                            }
                                                                                            break block11;
                                                                                        }
                                                                                        catch (class_151 class_1514) {
                                                                                            throw ExtraChest.a(class_1514);
                                                                                        }
                                                                                        return (4 ^ 5) != 0;
                                                                                    }
                                                                                    catch (class_151 class_1515) {
                                                                                        throw ExtraChest.a(class_1515);
                                                                                    }
                                                                                }
                                                                                bl = false;
                                                                            }
                                                                            return bl;
                                                                        });
                                                                        ExtraChest module_8EDE0D9 = module_8EDE0D;
                                                                        long unused11 = 0x6AE6E832CEFA1EFFL ^ l;
                                                                        module_8EDE0D9.invoke38 = new ItemListSetting(RenderImpl3.field201("f,P9Yxw4T;^4\\+A"), new class_1792[2 & 5]).setVisibility(() -> {
                                                                            boolean bl;
                                                                            block10: {
                                                                                block11: {
                                                                                    long l = a ^ 0x391CBAB3FECCL;
                                                                                    int n = RusherhackImpl33.field192();
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    bl = ((Rusherhack$261)((Object)((Object)this.field25.getValue()))).equals((Object)Rusherhack$261.STEAL);
                                                                                                    if (n != 0) break block10;
                                                                                                    if (bl) {
                                                                                                    }
                                                                                                    break block11;
                                                                                                }
                                                                                                catch (class_151 class_1512) {
                                                                                                    throw ExtraChest.a(class_1512);
                                                                                                }
                                                                                                bl = ((Rusherhack$214)((Object)((Object)this.field410.getValue()))).equals((Object)Rusherhack$214.BLACKLIST);
                                                                                                if (n != 0) break block10;
                                                                                            }
                                                                                            catch (class_151 class_1513) {
                                                                                                throw ExtraChest.a(class_1513);
                                                                                            }
                                                                                            if (bl) {
                                                                                            }
                                                                                            break block11;
                                                                                        }
                                                                                        catch (class_151 class_1514) {
                                                                                            throw ExtraChest.a(class_1514);
                                                                                        }
                                                                                        return 3 >> 1;
                                                                                    }
                                                                                    catch (class_151 class_1515) {
                                                                                        throw ExtraChest.a(class_1515);
                                                                                    }
                                                                                }
                                                                                bl = false;
                                                                            }
                                                                            return bl;
                                                                        });
                                                                        ExtraChest module_8EDE0D10 = module_8EDE0D;
                                                                        long unused12 = 0xE25680B82B6C778L ^ l;
                                                                        module_8EDE0D10.L = new ItemListSetting("Fill Whitelist", new class_1792[5 >> 3]).setVisibility(() -> {
                                                                            boolean bl;
                                                                            block10: {
                                                                                block11: {
                                                                                    long l = a ^ 0x310798816805L;
                                                                                    int n = RusherhackImpl33.field192();
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    bl = ((Rusherhack$261)((Object)((Object)this.field25.getValue()))).equals((Object)Rusherhack$261.FILL);
                                                                                                    if (n != 0) break block10;
                                                                                                    if (bl) {
                                                                                                    }
                                                                                                    break block11;
                                                                                                }
                                                                                                catch (class_151 class_1512) {
                                                                                                    throw ExtraChest.a(class_1512);
                                                                                                }
                                                                                                bl = ((Rusherhack$214)((Object)((Object)this.field410.getValue()))).equals((Object)Rusherhack$214.WHITELIST);
                                                                                                if (n != 0) break block10;
                                                                                            }
                                                                                            catch (class_151 class_1513) {
                                                                                                throw ExtraChest.a(class_1513);
                                                                                            }
                                                                                            if (bl) {
                                                                                            }
                                                                                            break block11;
                                                                                        }
                                                                                        catch (class_151 class_1514) {
                                                                                            throw ExtraChest.a(class_1514);
                                                                                        }
                                                                                        return (4 ^ 5) != 0;
                                                                                    }
                                                                                    catch (class_151 class_1515) {
                                                                                        throw ExtraChest.a(class_1515);
                                                                                    }
                                                                                }
                                                                                bl = false;
                                                                            }
                                                                            return bl;
                                                                        });
                                                                        ExtraChest module_8EDE0D11 = module_8EDE0D;
                                                                        long unused13 = 0x4337F94A1BD17342L ^ l;
                                                                        module_8EDE0D11.string52 = new ItemListSetting(RenderImpl3.field201("extrachest"), new class_1792[3 & 4]).setVisibility(() -> {
                                                                            boolean bl;
                                                                            block10: {
                                                                                block11: {
                                                                                    long l = a ^ 0x5E5B7016DF62L;
                                                                                    int n = RusherhackImpl33.field192();
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    bl = ((Rusherhack$261)((Object)((Object)this.field25.getValue()))).equals((Object)Rusherhack$261.FILL);
                                                                                                    if (n != 0) break block10;
                                                                                                    if (bl) {
                                                                                                    }
                                                                                                    break block11;
                                                                                                }
                                                                                                catch (class_151 class_1512) {
                                                                                                    throw ExtraChest.a(class_1512);
                                                                                                }
                                                                                                bl = ((Rusherhack$214)((Object)((Object)this.field410.getValue()))).equals((Object)Rusherhack$214.BLACKLIST);
                                                                                                if (n != 0) break block10;
                                                                                            }
                                                                                            catch (class_151 class_1513) {
                                                                                                throw ExtraChest.a(class_1513);
                                                                                            }
                                                                                            if (bl) {
                                                                                            }
                                                                                            break block11;
                                                                                        }
                                                                                        catch (class_151 class_1514) {
                                                                                            throw ExtraChest.a(class_1514);
                                                                                        }
                                                                                        return (3 & 5) != 0;
                                                                                    }
                                                                                    catch (class_151 class_1515) {
                                                                                        throw ExtraChest.a(class_1515);
                                                                                    }
                                                                                }
                                                                                bl = false;
                                                                            }
                                                                            return bl;
                                                                        });
                                                                        ExtraChest module_8EDE0D12 = module_8EDE0D;
                                                                        long unused14 = 0x2A2B0C560F02D8EFL ^ l;
                                                                        module_8EDE0D12.field296 = new ItemListSetting("Drop Whitelist", new class_1792[3 >> 2]).setVisibility(() -> {
                                                                            boolean bl;
                                                                            block10: {
                                                                                block11: {
                                                                                    long l = a ^ 0x77390FB13E6EL;
                                                                                    int n = RusherhackImpl33.field535();
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    bl = ((Rusherhack$261)((Object)((Object)this.field25.getValue()))).equals((Object)Rusherhack$261.DROP);
                                                                                                    if (n == 0) break block10;
                                                                                                    if (bl) {
                                                                                                    }
                                                                                                    break block11;
                                                                                                }
                                                                                                catch (class_151 class_1512) {
                                                                                                    throw ExtraChest.a(class_1512);
                                                                                                }
                                                                                                bl = ((Rusherhack$214)((Object)((Object)this.field410.getValue()))).equals((Object)Rusherhack$214.WHITELIST);
                                                                                                if (n == 0) break block10;
                                                                                            }
                                                                                            catch (class_151 class_1513) {
                                                                                                throw ExtraChest.a(class_1513);
                                                                                            }
                                                                                            if (bl) {
                                                                                            }
                                                                                            break block11;
                                                                                        }
                                                                                        catch (class_151 class_1514) {
                                                                                            throw ExtraChest.a(class_1514);
                                                                                        }
                                                                                        return (2 ^ 3) != 0;
                                                                                    }
                                                                                    catch (class_151 class_1515) {
                                                                                        throw ExtraChest.a(class_1515);
                                                                                    }
                                                                                }
                                                                                bl = false;
                                                                            }
                                                                            return bl;
                                                                        });
                                                                        ExtraChest module_8EDE0D13 = module_8EDE0D;
                                                                        long unused15 = 0xF71AECDD3029321L ^ l;
                                                                        module_8EDE0D13.invoke23 = new ItemListSetting(RenderImpl3.field201("<enc:1313d0b3>"), new class_1792[3 ^ 3]).setVisibility(() -> {
                                                                            boolean bl;
                                                                            block10: {
                                                                                block11: {
                                                                                    long l = a ^ 0x37DAFB61434DL;
                                                                                    int n = RusherhackImpl33.field535();
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    bl = ((Rusherhack$261)((Object)((Object)this.field25.getValue()))).equals((Object)Rusherhack$261.DROP);
                                                                                                    if (n == 0) break block10;
                                                                                                    if (bl) {
                                                                                                    }
                                                                                                    break block11;
                                                                                                }
                                                                                                catch (class_151 class_1512) {
                                                                                                    throw ExtraChest.a(class_1512);
                                                                                                }
                                                                                                bl = ((Rusherhack$214)((Object)((Object)this.field410.getValue()))).equals((Object)Rusherhack$214.BLACKLIST);
                                                                                                if (n == 0) break block10;
                                                                                            }
                                                                                            catch (class_151 class_1513) {
                                                                                                throw ExtraChest.a(class_1513);
                                                                                            }
                                                                                            if (bl) {
                                                                                            }
                                                                                            break block11;
                                                                                        }
                                                                                        catch (class_151 class_1514) {
                                                                                            throw ExtraChest.a(class_1514);
                                                                                        }
                                                                                        return (3 & 5) != 0;
                                                                                    }
                                                                                    catch (class_151 class_1515) {
                                                                                        throw ExtraChest.a(class_1515);
                                                                                    }
                                                                                }
                                                                                bl = false;
                                                                            }
                                                                            return bl;
                                                                        });
                                                                        n = RusherhackImpl33.field535();
                                                                        ExtraChest module_8EDE0D14 = module_8EDE0D;
                                                                        long unused16 = 0x425AAA0E51E2B467L ^ l;
                                                                        module_8EDE0D.string82 = new NumberSetting<Integer>("StealDelay", 4 ^ 5, 2 & 5, (int)20).setVisibility(() -> {
                                                                            long l = a ^ 0x6DD2DF49449L;
                                                                            return ((Rusherhack$261)((Object)((Object)this.field25.getValue()))).equals((Object)Rusherhack$261.STEAL);
                                                                        });
                                                                        ExtraChest module_8EDE0D15 = module_8EDE0D;
                                                                        long unused17 = 0x40270B4902E4C2E4L ^ l;
                                                                        module_8EDE0D.string159 = new NumberSetting<Integer>(RenderImpl3.field201("s1Y4q=Y9L"), 3 >> 1, 2 & 5, (int)20).setVisibility(() -> {
                                                                            long l = a ^ 0x3D1628695E78L;
                                                                            return ((Rusherhack$261)((Object)((Object)this.field25.getValue()))).equals((Object)Rusherhack$261.FILL);
                                                                        });
                                                                        ExtraChest module_8EDE0D16 = module_8EDE0D;
                                                                        long unused18 = 0x6DFBEE2DD877C11FL ^ l;
                                                                        module_8EDE0D.decode11 = new NumberSetting<Integer>("DropDelay", 3 >> 1, 2 & 5, (int)20).setVisibility(() -> {
                                                                            long l = a ^ 0x7BDBBE12292L;
                                                                            return ((Rusherhack$261)((Object)((Object)this.field25.getValue()))).equals((Object)Rusherhack$261.DROP);
                                                                        });
                                                                        ExtraChest module_8EDE0D17 = module_8EDE0D;
                                                                        ExtraChest module_8EDE0D18 = module_8EDE0D;
                                                                        ExtraChest module_8EDE0D19 = module_8EDE0D;
                                                                        ExtraChest module_8EDE0D20 = module_8EDE0D;
                                                                        long unused19 = 0x517F758A3A85199L ^ l;
                                                                        long unused20 = 0x1D173CC150DB7BB5L ^ l;
                                                                        module_8EDE0D20.field480 = new BooleanSetting(RenderImpl3.field201("<enc:2d752f29>"), "Adds a search bar to highlight specific items", (3 & 5) != 0);
                                                                        ExtraChest module_8EDE0D21 = module_8EDE0D;
                                                                        long unused21 = 0x511D9F4B286246F6L ^ l;
                                                                        long unused22 = 0x72A42342D1E3FE41L ^ l;
                                                                        module_8EDE0D19.field437 = new BooleanSetting(RenderImpl3.field201("<enc:d5aea9a>"), "Saves the text in the search prompt", (2 ^ 3) != 0);
                                                                        ExtraChest module_8EDE0D22 = module_8EDE0D;
                                                                        long unused23 = 0x776012DD545C1DB2L ^ l;
                                                                        long unused24 = 0x406028C1593150AFL ^ l;
                                                                        module_8EDE0D21.field346 = new BooleanSetting(RenderImpl3.field201("<enc:6980c50b>"), "Filter the items for the steal and fill buttons", (2 & 5) != 0);
                                                                        ExtraChest module_8EDE0D23 = module_8EDE0D;
                                                                        long unused25 = 0x506871DC0CA49716L ^ l;
                                                                        module_8EDE0D19.field84 = new ColorSetting(RenderImpl3.field201("v7Y7G"), Color.CYAN);
                                                                        ExtraChest module_8EDE0D24 = module_8EDE0D;
                                                                        long unused26 = 0x2974BFE93AAFC67DL ^ l;
                                                                        module_8EDE0D19.string153 = new BooleanSetting("ShulkerHighlight", (3 ^ 3) != 0);
                                                                        ExtraChest module_8EDE0D25 = module_8EDE0D;
                                                                        long unused27 = 0x5BB351339004C582L ^ l;
                                                                        module_8EDE0D19.field88 = new ColorSetting(RenderImpl3.field201("v7Y7G"), Color.RED);
                                                                        ExtraChest module_8EDE0D26 = module_8EDE0D;
                                                                        module_8EDE0D19.field46 = new Rusherhack$144(module_8EDE0D);
                                                                        ExtraChest module_8EDE0D27 = module_8EDE0D;
                                                                        module_8EDE0D18.decode2 = new Rusherhack$141(module_8EDE0D);
                                                                        ExtraChest module_8EDE0D28 = module_8EDE0D;
                                                                        module_8EDE0D18.field590 = new Rusherhack$114(module_8EDE0D);
                                                                        module_8EDE0D18.string156 = null;
                                                                        module_8EDE0D17.field462 = null;
                                                                        module_8EDE0D.field164 = null;
                                                                        module_8EDE0D17.field339 = Rusherhack$261.OFF;
                                                                        Setting[] settingArray = new Setting[4 ^ 5];
                                                                        settingArray[3 >> 2] = module_8EDE0D.field162;
                                                                        ExtraChest.e("\u00df", (Object)module_8EDE0D.field64, (Object)settingArray, (long)-6169256452744289844L, (long)l);
                                                                        Setting[] settingArray2 = new Setting[3];
                                                                        settingArray2[5 >> 3] = module_8EDE0D.field437;
                                                                        settingArray2[5 >> 2] = module_8EDE0D.field346;
                                                                        settingArray2[2] = module_8EDE0D.field84;
                                                                        ExtraChest.e("\u00df", (Object)module_8EDE0D.field480, (Object)settingArray2, (long)-6169256452744289844L, (long)l);
                                                                        Setting[] settingArray3 = new Setting[3 & 5];
                                                                        settingArray3[2 & 5] = module_8EDE0D.field88;
                                                                        ExtraChest.e("\u00df", (Object)module_8EDE0D.string153, (Object)settingArray3, (long)-6169256452744289844L, (long)l);
                                                                        Setting[] settingArray4 = new Setting[16];
                                                                        settingArray4[3 >> 2] = module_8EDE0D.field64;
                                                                        settingArray4[5 >> 2] = module_8EDE0D.field25;
                                                                        settingArray4[2] = module_8EDE0D.field410;
                                                                        settingArray4[3] = module_8EDE0D.field218;
                                                                        settingArray4[4] = module_8EDE0D.method47;
                                                                        settingArray4[5] = module_8EDE0D.method18;
                                                                        settingArray4[6] = module_8EDE0D.invoke38;
                                                                        settingArray4[7] = module_8EDE0D.L;
                                                                        settingArray4[8] = module_8EDE0D.string52;
                                                                        settingArray4[9] = module_8EDE0D.field296;
                                                                        settingArray4[10] = module_8EDE0D.invoke23;
                                                                        settingArray4[11] = module_8EDE0D.string82;
                                                                        settingArray4[12] = module_8EDE0D.string159;
                                                                        settingArray4[13] = module_8EDE0D.decode11;
                                                                        settingArray4[14] = module_8EDE0D.field480;
                                                                        settingArray4[15] = module_8EDE0D.string153;
                                                                        ExtraChest.e("\u00df", (Object)module_8EDE0D, (Object)settingArray4, (long)-6167178014103046072L, (long)l);
                                                                        field479.invoke132.subscribe(module_8EDE0D.field46);
                                                                        field479.invoke132.subscribe(module_8EDE0D.decode2);
                                                                        field479.invoke132.subscribe(module_8EDE0D.field590);
                                                                        long unused28 = 0xF51A0EEF980DA63L ^ l;
                                                                        long unused29 = 0x47D7D9FB93444D71L ^ l;
                                                                        RusherhackImpl5 c_238D577 = new RusherhackImpl5("extrachest", RenderImpl3.field201("<enc:4cf1ba4e>"));
                                                                        long unused30 = 0x41E252A2BD36F37EL ^ l;
                                                                        long unused31 = 0x7770110621032244L ^ l;
                                                                        c_238D576 = new RusherhackImpl5("extrachest", RenderImpl3.field201("<enc:23368646>"));
                                                                        long unused32 = 0x41E252A2BD36F37EL ^ l;
                                                                        long unused33 = 0x77586947BB879137L ^ l;
                                                                        c_238D575 = new RusherhackImpl5("extrachest", RenderImpl3.field201("<enc:4dc80b7a>"));
                                                                        long unused34 = 0x41E252A2BD36F37EL ^ l;
                                                                        long unused35 = 0x3D447D737909B0E8L ^ l;
                                                                        c_238D574 = new RusherhackImpl5("extrachest", RenderImpl3.field201("<enc:5882ff51>"));
                                                                        long unused36 = 0x41E252A2BD36F37EL ^ l;
                                                                        long unused37 = 0x4C30A6D32D72ECA3L ^ l;
                                                                        c_238D573 = new RusherhackImpl5("extrachest", RenderImpl3.field201("<enc:19601dc5>"));
                                                                        long unused38 = 0x41E252A2BD36F37EL ^ l;
                                                                        long unused39 = 0x2E53DB04075D3546L ^ l;
                                                                        c_238D572 = new RusherhackImpl5("extrachest", RenderImpl3.field201("<enc:ef3bc19>"));
                                                                        try {
                                                                            bl2 = ((File)((Object)ExtraChest.e("\u00df", (Object)c_238D577, (long)-6171739360851801054L, (long)l))).exists();
                                                                            if (n == 0) break block43;
                                                                            if (!bl2) break block44;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw ExtraChest.a(class_1512);
                                                                        }
                                                                        RusherhackImpl5 c_238D578 = c_238D577;
                                                                        ExtraChest.e("\u00df", (Object)c_238D578, (Object)c_238D578, (long)-6174128251574929764L, (long)l);
                                                                        iterator2 = ExtraChest.e("\u00df", (Object)c_238D578, (long)-6171930420666896823L, (long)l).iterator();
                                                                        iterator = iterator2;
                                                                        while (true) {
                                                                            if (!iterator.hasNext()) break;
                                                                            c_F7B658 = (Rusherhack$160)iterator2.next();
                                                                            try {
                                                                                iterator = iterator2;
                                                                                module_8EDE0D.L.add((class_1792)((Object)ExtraChest.e("\u00df", (Object)c_F7B658, (long)-6167277871721564115L, (long)l)));
                                                                                if (n != 0) {
                                                                                    continue;
                                                                                }
                                                                                break block45;
                                                                            }
                                                                            catch (class_151 class_1513) {
                                                                                throw ExtraChest.a(class_1513);
                                                                            }
                                                                        }
                                                                        ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)field479.field381, (long)-6166957733119851007L, (long)l), (long)-6173521552104354404L, (long)l), module_8EDE0D.L, (long)-6165506021516257091L, (long)l);
                                                                    }
                                                                    bl2 = ((File)((Object)ExtraChest.e("\u00df", (Object)c_238D576, (long)-6171739360851801054L, (long)l))).exists();
                                                                }
                                                                try {
                                                                    if (n == 0) break block46;
                                                                    if (!bl2) break block47;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw ExtraChest.a(class_1514);
                                                                }
                                                                RusherhackImpl5 c_238D579 = c_238D576;
                                                                ExtraChest.e("\u00df", (Object)c_238D579, (Object)c_238D579, (long)-6174128251574929764L, (long)l);
                                                                Iterator iterator3 = iterator2 = ExtraChest.e("\u00df", (Object)c_238D579, (long)-6171930420666896823L, (long)l).iterator();
                                                                while (true) {
                                                                    if (!iterator3.hasNext()) break;
                                                                    c_F7B658 = (Rusherhack$160)iterator2.next();
                                                                    try {
                                                                        iterator = iterator2;
                                                                        module_8EDE0D.string52.add((class_1792)((Object)ExtraChest.e("\u00df", (Object)c_F7B658, (long)-6167277871721564115L, (long)l)));
                                                                        if (n != 0) {
                                                                            continue;
                                                                        }
                                                                        break block45;
                                                                    }
                                                                    catch (class_151 class_1515) {
                                                                        throw ExtraChest.a(class_1515);
                                                                    }
                                                                }
                                                                ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)field479.field381, (long)-6166957733119851007L, (long)l), (long)-6173521552104354404L, (long)l), module_8EDE0D.string52, (long)-6165506021516257091L, (long)l);
                                                            }
                                                            bl2 = ((File)((Object)ExtraChest.e("\u00df", (Object)c_238D575, (long)-6171739360851801054L, (long)l))).exists();
                                                        }
                                                        try {
                                                            if (n == 0) break block48;
                                                            if (!bl2) break block49;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw ExtraChest.a(class_1516);
                                                        }
                                                        RusherhackImpl5 c_238D5710 = c_238D575;
                                                        ExtraChest.e("\u00df", (Object)c_238D5710, (Object)c_238D5710, (long)-6174128251574929764L, (long)l);
                                                        iterator2 = ExtraChest.e("\u00df", (Object)c_238D5710, (long)-6171930420666896823L, (long)l).iterator();
                                                        Iterator iterator4 = iterator2;
                                                        while (true) {
                                                            if (!iterator4.hasNext()) break;
                                                            c_F7B658 = (Rusherhack$160)iterator2.next();
                                                            try {
                                                                iterator = iterator2;
                                                                module_8EDE0D.method18.add((class_1792)((Object)ExtraChest.e("\u00df", (Object)c_F7B658, (long)-6167277871721564115L, (long)l)));
                                                                if (n != 0) {
                                                                    continue;
                                                                }
                                                                break block45;
                                                            }
                                                            catch (class_151 class_1517) {
                                                                throw ExtraChest.a(class_1517);
                                                            }
                                                        }
                                                        ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)field479.field381, (long)-6166957733119851007L, (long)l), (long)-6173521552104354404L, (long)l), module_8EDE0D.method18, (long)-6165506021516257091L, (long)l);
                                                    }
                                                    bl2 = ((File)((Object)ExtraChest.e("\u00df", (Object)c_238D574, (long)-6171739360851801054L, (long)l))).exists();
                                                }
                                                try {
                                                    if (n == 0) break block50;
                                                    if (!bl2) break block51;
                                                }
                                                catch (class_151 class_1518) {
                                                    throw ExtraChest.a(class_1518);
                                                }
                                                RusherhackImpl5 c_238D5711 = c_238D574;
                                                ExtraChest.e("\u00df", (Object)c_238D5711, (Object)c_238D5711, (long)-6174128251574929764L, (long)l);
                                                iterator2 = ExtraChest.e("\u00df", (Object)c_238D5711, (long)-6171930420666896823L, (long)l).iterator();
                                                Iterator iterator5 = iterator2;
                                                while (true) {
                                                    if (!iterator5.hasNext()) break;
                                                    c_F7B658 = (Rusherhack$160)iterator2.next();
                                                    try {
                                                        iterator = iterator2;
                                                        module_8EDE0D.invoke38.add((class_1792)((Object)ExtraChest.e("\u00df", (Object)c_F7B658, (long)-6167277871721564115L, (long)l)));
                                                        if (n != 0) {
                                                            continue;
                                                        }
                                                        break block45;
                                                    }
                                                    catch (class_151 class_1519) {
                                                        throw ExtraChest.a(class_1519);
                                                    }
                                                }
                                                ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)field479.field381, (long)-6166957733119851007L, (long)l), (long)-6173521552104354404L, (long)l), module_8EDE0D.invoke38, (long)-6165506021516257091L, (long)l);
                                            }
                                            bl2 = ((File)((Object)ExtraChest.e("\u00df", (Object)c_238D573, (long)-6171739360851801054L, (long)l))).exists();
                                        }
                                        try {
                                            if (n == 0) break block52;
                                            if (!bl2) break block53;
                                        }
                                        catch (class_151 class_15110) {
                                            throw ExtraChest.a(class_15110);
                                        }
                                        RusherhackImpl5 c_238D5712 = c_238D573;
                                        ExtraChest.e("\u00df", (Object)c_238D5712, (Object)c_238D5712, (long)-6174128251574929764L, (long)l);
                                        iterator2 = ExtraChest.e("\u00df", (Object)c_238D5712, (long)-6171930420666896823L, (long)l).iterator();
                                        Iterator iterator6 = iterator2;
                                        while (true) {
                                            if (!iterator6.hasNext()) break;
                                            c_F7B658 = (Rusherhack$160)iterator2.next();
                                            try {
                                                iterator = iterator2;
                                                module_8EDE0D.field296.add((class_1792)((Object)ExtraChest.e("\u00df", (Object)c_F7B658, (long)-6167277871721564115L, (long)l)));
                                                if (n != 0) {
                                                    continue;
                                                }
                                                break block45;
                                            }
                                            catch (class_151 class_15111) {
                                                throw ExtraChest.a(class_15111);
                                            }
                                        }
                                        ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)field479.field381, (long)-6166957733119851007L, (long)l), (long)-6173521552104354404L, (long)l), module_8EDE0D.field296, (long)-6165506021516257091L, (long)l);
                                    }
                                    try {
                                        c_238D57 = c_238D572;
                                        if (n == 0) break block54;
                                        bl2 = ((File)((Object)ExtraChest.e("\u00df", (Object)c_238D57, (long)-6171739360851801054L, (long)l))).exists();
                                    }
                                    catch (class_151 class_15112) {
                                        throw ExtraChest.a(class_15112);
                                    }
                                }
                                try {
                                    if (bl2) {
                                        RusherhackImpl5 c_238D5713 = c_238D572;
                                        c_238D57 = c_238D5713;
                                        ExtraChest.e("\u00df", (Object)c_238D5713, (Object)c_238D5713, (long)-6174128251574929764L, (long)l);
                                    }
                                    break block55;
                                }
                                catch (class_151 class_15113) {
                                    throw ExtraChest.a(class_15113);
                                }
                            }
                            iterator = ExtraChest.e("\u00df", (Object)c_238D57, (long)-6171930420666896823L, (long)l).iterator();
                        }
                        iterator2 = iterator;
                        Iterator iterator7 = iterator2;
                        while (true) {
                            if (!iterator7.hasNext()) break;
                            c_F7B658 = (Rusherhack$160)iterator2.next();
                            try {
                                if (n != 0) {
                                    iterator7 = iterator2;
                                    module_8EDE0D.invoke23.add((class_1792)((Object)ExtraChest.e("\u00df", (Object)c_F7B658, (long)-6167277871721564115L, (long)l)));
                                    continue;
                                }
                                break block55;
                            }
                            catch (class_151 class_15114) {
                                throw ExtraChest.a(class_15114);
                            }
                        }
                        ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)ExtraChest.e("\u00df", (Object)field479.field381, (long)-6166957733119851007L, (long)l), (long)-6173521552104354404L, (long)l), module_8EDE0D.invoke23, (long)-6165506021516257091L, (long)l);
                    }
                    try {
                        try {
                            if (n != 0) break block56;
                            if (!Setting.string87()) break block57;
                        }
                        catch (class_151 class_15115) {
                            throw ExtraChest.a(class_15115);
                        }
                        bl = false;
                        break block58;
                    }
                    catch (class_151 class_15116) {
                        throw ExtraChest.a(class_15116);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void field388(EventMouse$Key eventMouse$Key) {
        class_4185 class_41852;
        block37: {
            ExtraChest module_8EDE0D;
            int n;
            block36: {
                block34: {
                    block35: {
                        ExtraChest module_8EDE0D2;
                        block32: {
                            block33: {
                                int n2;
                                block31: {
                                    long l = a ^ 0x4D4EF7DFCF5DL;
                                    n = RusherhackImpl33.field535();
                                    module_8EDE0D = class_4372;
                                    class_437 class_4372 = Globals.mc.field_1755;
                                    try {
                                        try {
                                            n2 = class_4372 instanceof class_465;
                                            if (n == 0) break block31;
                                            if (n2 == 0) return;
                                        }
                                        catch (class_151 class_1512) {
                                            throw ExtraChest.a(class_1512);
                                        }
                                        class_465 unused0 = (class_465)class_4372;
                                        n2 = eventMouse$Key.getAction();
                                    }
                                    catch (class_151 class_1513) {
                                        throw ExtraChest.a(class_1513);
                                    }
                                }
                                try {
                                    if (n2 != (2 ^ 3)) {
                                        return;
                                    }
                                }
                                catch (class_151 class_1514) {
                                    throw ExtraChest.a(class_1514);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                module_8EDE0D2 = module_8EDE0D;
                                                if (n == 0) break block32;
                                                if (module_8EDE0D2.field164 == null) break block33;
                                            }
                                            catch (class_151 class_1515) {
                                                throw ExtraChest.a(class_1515);
                                            }
                                            module_8EDE0D2 = module_8EDE0D;
                                            if (n == 0) break block32;
                                        }
                                        catch (class_151 class_1516) {
                                            throw ExtraChest.a(class_1516);
                                        }
                                        if (module_8EDE0D2.field164.method_49606()) break block33;
                                    }
                                    catch (class_151 class_1517) {
                                        throw ExtraChest.a(class_1517);
                                    }
                                    module_8EDE0D.field164.method_25365(5 >> 3);
                                }
                                catch (class_151 class_1518) {
                                    throw ExtraChest.a(class_1518);
                                }
                            }
                            module_8EDE0D2 = module_8EDE0D;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        class_41852 = module_8EDE0D2.field462;
                                        if (n == 0) break block34;
                                        if (class_41852 == null) break block35;
                                    }
                                    catch (class_151 class_1519) {
                                        throw ExtraChest.a(class_1519);
                                    }
                                    class_41852 = module_8EDE0D.field462;
                                    if (n == 0) break block34;
                                }
                                catch (class_151 class_15110) {
                                    throw ExtraChest.a(class_15110);
                                }
                                if (class_41852.method_49606()) break block35;
                            }
                            catch (class_151 class_15111) {
                                throw ExtraChest.a(class_15111);
                            }
                            module_8EDE0D.field462.method_25365((2 & 5) != 0);
                        }
                        catch (class_151 class_15112) {
                            throw ExtraChest.a(class_15112);
                        }
                    }
                    class_41852 = module_8EDE0D.string156;
                }
                try {
                    try {
                        if (n == 0) break block36;
                        if (class_41852 == null) return;
                    }
                    catch (class_151 class_15113) {
                        throw ExtraChest.a(class_15113);
                    }
                    class_41852 = module_8EDE0D.string156;
                }
                catch (class_151 class_15114) {
                    throw ExtraChest.a(class_15114);
                }
            }
            try {
                try {
                    if (n == 0) break block37;
                    if (class_41852.method_49606()) return;
                }
                catch (class_151 class_15115) {
                    throw ExtraChest.a(class_15115);
                }
                class_41852 = module_8EDE0D.string156;
            }
            catch (class_151 class_15116) {
                throw ExtraChest.a(class_15116);
            }
        }
        class_41852.method_25365((3 & 4) != 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void invoke122(EventScreen$BuildButtons object2) {
        boolean bl;
        Object object3;
        long l;
        block32: {
            int n;
            block26: {
                block27: {
                    block31: {
                        Object object4;
                        String string;
                        block30: {
                            String string2;
                            block33: {
                                block29: {
                                    class_342 class_3422;
                                    block28: {
                                        Object object5;
                                        Object object6;
                                        block25: {
                                            l = a ^ 0x3418CE3B48F8L;
                                            n = RusherhackImpl33.field192();
                                            ExtraChest module_8EDE0D = object6;
                                            object6 = object2;
                                            object2 = module_8EDE0D;
                                            object5 = object3 = ((EventScreen)object6).getScreen();
                                            try {
                                                try {
                                                    if (n != 0) break block25;
                                                    if (!(object5 instanceof class_465)) return;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw ExtraChest.a(class_1512);
                                                }
                                                object5 = object3;
                                            }
                                            catch (class_151 class_1513) {
                                                throw ExtraChest.a(class_1513);
                                            }
                                        }
                                        object6 = (class_465)object5;
                                        try {
                                            if (object6 instanceof class_481) {
                                                return;
                                            }
                                        }
                                        catch (class_151 class_1514) {
                                            throw ExtraChest.a(class_1514);
                                        }
                                        object3 = (IMixinAbstractContainerScreen)object6;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        bl = (Boolean)((ExtraChest)object2).field480.getValue();
                                                        if (n != 0) break block26;
                                                        if (!bl) break block27;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw ExtraChest.a(class_1515);
                                                    }
                                                    class_3422 = ((ExtraChest)object2).field164;
                                                    if (n != 0) break block28;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw ExtraChest.a(class_1516);
                                                }
                                                if (class_3422 == null) break block29;
                                            }
                                            catch (class_151 class_1517) {
                                                throw ExtraChest.a(class_1517);
                                            }
                                            class_3422 = ((ExtraChest)object2).field164;
                                        }
                                        catch (class_151 class_1518) {
                                            throw ExtraChest.a(class_1518);
                                        }
                                    }
                                    string2 = class_3422.method_1882();
                                    break block33;
                                }
                                string2 = "";
                            }
                            string = string2;
                            int n2 = object3.getImageWidth();
                            int n3 = 3 >> 2;
                            try {
                                try {
                                    object4 = object2;
                                    long unused0 = 0x323DC1B75259920BL ^ l;
                                    ((ExtraChest)object2).field164 = new class_342(Globals.mc.field_1772, ((class_437)object6).field_22789 / 2 - n2 / 2, ((class_437)object6).field_22790 / 2 - object3.getImageHeight() / 2 - 14 + n3, n2, (int)12, class_2561.method_43470("Search"));
                                    if (n != 0) break block30;
                                    if (!((Boolean)((ExtraChest)object4).field437.getValue()).booleanValue()) break block31;
                                }
                                catch (class_151 class_1519) {
                                    throw ExtraChest.a(class_1519);
                                }
                                object4 = object2;
                            }
                            catch (class_151 class_15110) {
                                throw ExtraChest.a(class_15110);
                            }
                        }
                        ((ExtraChest)object4).field164.method_1852(string);
                    }
                    ((IMixinScreen)object6).invokeAddRenderableWidget((class_364)((ExtraChest)object2).field164);
                }
                bl = (Boolean)((ExtraChest)object2).field64.getValue();
            }
            try {
                try {
                    if (n != 0) break block32;
                    if (!bl) return;
                }
                catch (class_151 class_15111) {
                    throw ExtraChest.a(class_15111);
                }
                bl = ((ExtraChest)object2).field386((class_437)object6);
            }
            catch (class_151 class_15112) {
                throw ExtraChest.a(class_15112);
            }
        }
        try {
            if (!bl) return;
            long unused1 = 0x45B6879828FCF0A0L ^ l;
            class_4185.class_7840 class_78402 = class_4185.method_46430(class_2561.method_43470(RenderImpl3.field201("f,P9Y")), (class_4185.class_4241)((Object)((class_2561)((Object)((class_4185.class_4241)object -> {
                long l = a ^ 0x43ACA4528E2BL;
                ExtraChest module_8EDE0D = object2;
                Object object2 = object;
                object = module_8EDE0D;
                ((ExtraChest)object).field339 = Rusherhack$261.STEAL;
            })))));
            CallSite callSite = 35;
            int n = 2 ^ 3;
            Objects.requireNonNull(Globals.mc.field_1772);
            ((ExtraChest)object2).string156 = class_78402.method_46437((int)callSite, (int)(9 + 6)).method_46433(((class_437)object6).field_22789 / 2 + object3.getImageWidth() / 2, ((class_437)object6).field_22790 / 2 - object3.getImageHeight() / 2).method_46431();
            long unused2 = 0x2F7A2A7B575878C2L ^ l;
            class_4185.class_7840 class_78403 = class_4185.method_46430(class_2561.method_43470("\r'_!\u000bvRwP$PpU|"), (class_4185.class_4241)((Object)((class_2561)((Object)((class_4185.class_4241)object -> {
                long l = a ^ 0x3B362A7931EFL;
                ExtraChest module_8EDE0D = object2;
                Object object2 = object;
                object = module_8EDE0D;
                ((ExtraChest)object).field339 = Rusherhack$261.FILL;
            })))));
            CallSite callSite2 = 35;
            int n4 = 3 & 5;
            Objects.requireNonNull(Globals.mc.field_1772);
            class_4185.class_7840 class_78404 = class_78403.method_46437((int)callSite2, (int)(9 + 6));
            int n5 = ((class_437)object6).field_22789 / 2 + object3.getImageWidth() / 2;
            int n6 = ((class_437)object6).field_22790 / 2 - object3.getImageHeight() / 2;
            Objects.requireNonNull(Globals.mc.field_1772);
            ((ExtraChest)object2).field462 = class_78404.method_46433(n5, n6 + 9 + 7).method_46431();
            ((IMixinScreen)object6).invokeAddRenderableWidget((class_364)((ExtraChest)object2).string156);
            ((IMixinScreen)object6).invokeAddRenderableWidget((class_364)((ExtraChest)object2).field462);
            return;
        }
        catch (class_151 class_15113) {
            throw ExtraChest.a(class_15113);
        }
    }

    @Subscribe
    private void field67(EventCancellableImpl20 c_FE5CEA) {
        block23: {
            class_342 class_3422;
            block22: {
                ExtraChest module_8EDE0D;
                ExtraChest module_8EDE0D2;
                int n;
                block21: {
                    block24: {
                        block20: {
                            boolean bl;
                            block19: {
                                long l = a ^ 0x7F096999DFB7L;
                                n = RusherhackImpl33.field535();
                                module_8EDE0D2 = class_4372;
                                class_437 class_4372 = Globals.mc.field_1755;
                                try {
                                    try {
                                        try {
                                            bl = class_4372 instanceof class_465;
                                            if (n == 0) break block19;
                                            if (!bl) break block20;
                                        }
                                        catch (class_151 class_1512) {
                                            throw ExtraChest.a(class_1512);
                                        }
                                        class_465 unused0 = (class_465)class_4372;
                                        module_8EDE0D = module_8EDE0D2;
                                        if (n != 0) {
                                        }
                                        break block21;
                                    }
                                    catch (class_151 class_1513) {
                                        throw ExtraChest.a(class_1513);
                                    }
                                    bl = (Boolean)module_8EDE0D.field480.getValue();
                                }
                                catch (class_151 class_1514) {
                                    throw ExtraChest.a(class_1514);
                                }
                            }
                            if (bl) break block24;
                        }
                        return;
                    }
                    module_8EDE0D = module_8EDE0D2;
                }
                try {
                    try {
                        class_3422 = module_8EDE0D.field164;
                        if (n == 0) break block22;
                        if (class_3422 != null) {
                        }
                        break block23;
                    }
                    catch (class_151 class_1515) {
                        throw ExtraChest.a(class_1515);
                    }
                    class_3422 = module_8EDE0D2.field164;
                }
                catch (class_151 class_1516) {
                    throw ExtraChest.a(class_1516);
                }
            }
            try {
                if (class_3422.method_25370()) {
                    c_FE5CEA.setCancelled((3 & 5) != 0);
                }
            }
            catch (class_151 class_1517) {
                throw ExtraChest.a(class_1517);
            }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7231;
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
                throw new RuntimeException("org/rusherhack/client/impl/ExtraChest", exception);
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
            ExtraChest.c[n2] = ExtraChest.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ExtraChest.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ExtraChest" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1BF4;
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
                throw new RuntimeException("org/rusherhack/client/impl/ExtraChest", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ExtraChest.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ExtraChest.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ExtraChest" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 25;
            case 1 -> 34;
            case 2 -> 31;
            case 3 -> 33;
            case 4 -> 36;
            case 5 -> 55;
            case 6 -> 44;
            case 7 -> 49;
            case 8 -> 28;
            case 9 -> 1;
            case 10 -> 17;
            case 11 -> 16;
            case 12 -> 24;
            case 13 -> 20;
            case 14 -> 63;
            case 15 -> 7;
            case 16 -> 8;
            case 17 -> 23;
            case 18 -> 10;
            case 19 -> 39;
            case 20 -> 62;
            case 21 -> 38;
            case 22 -> 29;
            case 23 -> 53;
            case 24 -> 46;
            case 25 -> 41;
            case 26 -> 52;
            case 27 -> 61;
            case 28 -> 40;
            case 29 -> 58;
            case 30 -> 56;
            case 31 -> 6;
            case 32 -> 11;
            case 33 -> 47;
            case 34 -> 0;
            case 35 -> 2;
            case 36 -> 59;
            case 37 -> 51;
            case 38 -> 30;
            case 39 -> 4;
            case 40 -> 37;
            case 41 -> 57;
            case 42 -> 12;
            case 43 -> 21;
            case 44 -> 15;
            case 45 -> 42;
            case 46 -> 22;
            case 47 -> 60;
            case 48 -> 5;
            case 49 -> 35;
            case 50 -> 54;
            case 51 -> 32;
            case 52 -> 19;
            case 53 -> 14;
            case 54 -> 9;
            case 55 -> 45;
            case 56 -> 43;
            case 57 -> 13;
            case 58 -> 50;
            case 59 -> 26;
            case 60 -> 3;
            case 61 -> 18;
            case 62 -> 27;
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
        ExtraChest.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\u0014<*>1Q\b&(b+E\u0018%cs/M\u001e 9>*I\u000b\"c\u0491";
        objectArray[1] = "I\u000ey%L*I\u000eny@%SEng@0T49:\u0019v";
        objectArray[2] = "K6y}L9W,{!V-G/00R%A*j}_<Mj{%[\"P700R%A*j}W\"T1j}{:A*j\u001eQ9W!:\u0018[5";
        objectArray[3] = Integer.TYPE;
        ExtraChest.k[3] = "java/lang/Integer";
        objectArray[4] = "ke'\u0007|\u0013w\u007f%[f\u0007g|nJb\u000fay4\u0007g\u000bt{n\u0355";
        objectArray[5] = "VG\u0011h\u001fPVG\u00064\u0013_L\f\u0006*\u0013JK}TsC";
        objectArray[6] = "i:>HI\u001ai:)\u0014E\u0015sq)\nE\u0000t\u0000yR\u0016";
        objectArray[7] = Boolean.TYPE;
        ExtraChest.k[7] = "java/lang/Boolean";
        objectArray[8] = Void.TYPE;
        ExtraChest.k[8] = "java/lang/Void";
        objectArray[9] = "/\u007f#\u0012\u0010@/\u007f4N\u001cO544P\u001cZ2Ed\rM";
        objectArray[10] = "W\u0007\u007f5W3W\u0007hi[<MLhw[)J=?(\r";
        objectArray[11] = "\u001d\u0013C?UV\u0001\tAcOB\u0011\n\nrKJ\u0017\u000fP?FS\u001bOc}HA\u0013\rW";
        objectArray[12] = ";M}L,\u0010'W\u007f\u00106\u00047T4\u00011\u00171\u0011i\u0007*\u0011=Q}L\r\u0000 Ks\f9";
        objectArray[13] = "$V9iV\u001b/Y(&7\u0015$R,|";
        objectArray[14] = "Xb\u001bs]cDx\u0019/GwT{R>@dR>\u000f8[b^~\u001bsjxB}/8[b^~\u001b";
        objectArray[15] = " tVXkf<nT\u0004qr,m\u001f\u0015uz*hEXp~?j\u001f\u025a";
        objectArray[16] = "}f'$\u000fHa|%x\u0015\\q\u007fni\u0011Twz4$\u0014Pbxn\u00da";
        objectArray[17] = "4IiY^\u0012*As\u0016?\u00054M|L\u0003";
        objectArray[18] = "Y&O&NnR)^i3vA.W ";
        objectArray[19] = "Lu'\u0012NzLu0NBuV>0PB`QOa\t\u0015\"";
        objectArray[20] = "_\u007f$/f<_\u007f3sj3E43mj&BEd03`\u0015y<`x&n.b5:";
        objectArray[21] = "5oBW225oU\u000b>=/$U\u0015>((U\u0002Hgn\u007fiZ\u0018,(\u0004=\u000eMo";
        objectArray[22] = ",T qc\u000e,T7-o\u00016\u001f73o\u00141n`i;";
        objectArray[23] = "\f;9i\u007fK\u0010!;5e_\u0000\"p$bL\u0006g-\"yJ\n'9iOQ\f%;&cm\u0006=*.cY";
        objectArray[24] = "fv\u000b<\u0014Azl\t`\u000eUjoBq\n]lj\u0018<\u000fYyhB`\u0003Zma\u001e<\u0547";
        objectArray[25] = "g63,&\u0003g6$p*\f}}$n*\u0019z\fr0~Z";
        objectArray[26] = "\u007fJoz6$cPm&,0sS&7(8uV|z%!y\u0016i7'4cKg&7\u007fwMaz\r\u001cy@a:\u00053cLz5'%SWf %8~]z\u0007'#u]f";
        objectArray[27] = ",6nMj<'9\u007f\u0002\u0006?);}M*";
        objectArray[28] = "\n2jA\u001a_\n2}\u001d\u0016P\u0010y}\u0003\u0016E\u0017\b-]@";
        objectArray[29] = "\u0005\u0012e\u0010RB\u0019\bgLHV\t\u000b,]L^\u000f\u000ev\u0010AG\u0003Nd[AC\u001f\u0012g\u0010CX\u0007\rcPD\u0019\u000b\u0012e\u0010eY\t\bcPTe\u000f\u0006gLEY\t\u0005";
        objectArray[30] = "\u001cl\u00130#\u001a\u0000v\u0011l9\u000e\u0010uZ}=\u0006\u0016p\u000000\u001f\u001a0\u0011h4\u0001\u0007mZ}=\u0006\u0016p\u00000\"\f\u0001{\u0011p\u007f*\u0005{\u001aj\u0002\f\u0001{\u0011p";
        objectArray[31] = "#`u \u0017{?zw|\ro/y<m\tg)|f \u0004~%<sm\u0006k?a}|\u0016 +g{ ,C%j{`6m>ww`";
        objectArray[32] = "\u0015ohT=\u0001\u0015o\u007f\b1\u000e\u000f$\u007f\u00161\u001b\bU/Ld";
        objectArray[33] = "$D\"^\rYQd)Q\u001c\u0016,|:V\u0015_D";
        objectArray[34] = "oP5A!GqX/\u000eFF`C\"T`@";
        objectArray[35] = "\u0001Y\u0018\u0005>\t\u0001Y\u000fY2\u0006\u001b\u0012\u000fG2\u0013\u001cc^\u0019gX";
        objectArray[36] = ")K\u0019n/L)K\u000e2#C3\u0000\u000e,#V4q\\w{\u0017";
        objectArray[37] = "Ac1`\\\u001b_k+/>\u0007Xv";
        objectArray[38] = "\r\u0002x\u0004lx\u0011\u0018zXvl\u0001\u001b1Ird\u0007\u001ek\u0004\u007f}\u000b^j^wa\u0011^V^{`7\u0004vFm";
        objectArray[39] = "b\u0014\u0011itqb\u0014\u00065x~x_\u0006+xk\u007f.Tp !";
        objectArray[40] = "*E$\t'5!J5FJ1!V\u0001\rx,%J1\r";
        objectArray[41] = "\u0012\u0019\r\u0017\u0019\u001d\u000e\u0003\u000fK\u0003\t\u001e\u0000DZ\u0004\u001a\u0018E\u000fO\u000e\u0006\tE\u001e@\u001b\rS.\u001c\\\u0005\u001c>\n\u0004Z\u000e\u0004\u0011\n\bU\u000e";
        objectArray[42] = "rZRh9;n@P4#/~C\u001b%''xFAh\"#mD\u001b#=+s\\Fh,/pM\u001b4. yMGh\u055b";
        objectArray[43] = "\u0015nr_Hr\u0015ne\u0003D}\u000f%e\u001dDh\bT7F\u0016.";
        objectArray[44] = "{!*3\u000bhg;(o\u0011|w8c~\u0015tq=93\u0018m}}>x\ri}=*3:rx<?N\u001ci`:#z";
        objectArray[45] = "?$&3 \u000f?$1o,\u0000%o1q,\u0015\"\u001ea.\u007f";
        objectArray[46] = "\u0004\r~\u0007}(\u0019\u0018&%<%\u0001\u001e";
        objectArray[47] = "zd),v\u0004S]56tXII%5?INZ#pbOU\\/0v\u0004rM2*xDF\u0013";
        objectArray[48] = ":d;OT\u001a&~9\u0013N\u000e6}r\u0002I\u001d089\u0017C\u0001!8\u0019\u0017C\u0001!T)\u0012";
        objectArray[49] = "ie\fI\rtbj\u001d\u0006jvwa\u001dMQ";
        objectArray[50] = "8,\u0002z69$6\u0000&,-45K7(%20\u0011z-!'2K\u00af";
        objectArray[51] = "\u0003\u001a\"pE]\u001f\u0000 ,_I\u000f\u0003k=[A\t\u00061p^E\u001c\u0004k\u0202";
        objectArray[52] = "'\u0007BvN^;\u001d@*TJ+\u001e\u000b;PB-\u001bQv][![C=]_=\u0007@vQD,\u0000I=\u0012f'\u0011P4Yh)\u0001@?SY1";
        objectArray[53] = "15\u0005 2\u0007-/\u0007|(\u0013=,Lm,\u001b;)\u0016 )\u001f.+L\u01f3";
        objectArray[54] = "'zj\u001dgU;`hA}A+c#PzR-&~VaT!fj\u001d[U%jhAFE<|d]r";
        objectArray[55] = "/x}Gb!3b\u007f\u001bx5#a4\n|=%dnGq$)$y\u0006~2)m4#c;.Iu\u0007v='\u007fh\bd=/d";
        objectArray[56] = "r}M\u0001a\u0019ngO]{\r~d\u0004L|\u001ex!YJa\u0005|cCUvBT\\O]z\rqfPNq\u0000x";
        objectArray[57] = "7eA~AK+\u007fC\"[_;|\b3\\L=9U5GJ1yA~\u007fW+cu5GJ1yA";
        objectArray[58] = ")\r\u0007\nxC5\u0017\u0005VbW%\u0014NGf_#\u0011\u0014\n\u0455";
        objectArray[59] = ")H?\u0006B\",\u0007\u000f\u000e\u0000.";
        objectArray[60] = "ex2\tF>{p(F\u000e>az0\u0001\u0007%![+\u0007\u0004.nw\u0017\u001d\u0018;cp!\u001a";
        objectArray[61] = "D^*2u\u0000XD(no\u0014HGc\u007fk\u001cNB92n\u0018[@c\u0182";
        objectArray[62] = "uFpl\u001a\u001bi\\r0\u0000\u000fy_9!\u0004\u0007\u007fZcl\t\u001es\u001aq'\t\u001aoFrl\u0005\u0001~A{'F#uPb.\r";
        objectArray[63] = "\u0010Q\u0014@$F9h\bZ&\u001a#|\u0018Ym\u000b$o\u001e\u001c0\r?i\u0012\\$F\u0018x\u000fF*\u0006,&";
        objectArray[64] = "\u00064T\u0005\u0012\u007f\u001a.VY\bk\n-\u001dH\fc\f(G\u0005\tg\u0019*\u001d\u0158";
        objectArray[65] = "\u0002n\u001e7\u000e\u000f\u001et\u001ck\u0014\u001b\u000ewWz\u0010\u0013\br\r7\u0015\u0017\u001dpW\u00f6";
        objectArray[66] = "G\u0014G)Me[\u000eEuWqK\r\u000edPbMHIiKuZ\u0000AdZc\u0006/rbYuZ\u0003NdZqJ\nE";
        objectArray[67] = "\u0004~+#W?\u0018d)\u007fM+\bgbnI#\u000eb8#D:\u0002\"/bK,\u0002kbNJ$\re+xW+\u001fe#c";
        objectArray[68] = "udv\u0019{:i~tEa.y}?Te&\u007fxe\u0019`\"jz?\u02b7";
        objectArray[69] = "]@_\t\u0014}RTW\u0001jk\u0001Gb\r\u0000Y\u0000WE\u0011\fm\u0016+\u0000@PaUBE\u0014\u0004\u007f\u0001+\u0004\u0017P=\u0011\u0015@\u0014\u0003km";
        objectArray[70] = ".#\u0014l5!+a\u0002m\n)z`\u001eaf\u001b+\"B=2L{g\u001f<j>.b\fg\n!'u\u0015|77e~\u001a\u0006g1g|\u001f\u007f5-'s~";
        objectArray[71] = "\u001d\u0006p~R\\\u001aYsyjO\u0012\u000etn=\u001bI\\ 3j\u001bN\u0002w9\u000f\u001d\u0019\n+";
        objectArray[72] = "\u000f#\fH\u0015M[<\u001ap\u040dv\u000f3\u001d\u001f\u000bF]|\u001b\b";
        objectArray[73] = "|)@W44wp\u0015\u001a[\u01b7\u001c+\tQk9\u007f|A\r7[w9IX98 q\u0015\u0004[";
        objectArray[74] = ";5nC\u0019\fo*x{\u00007n,e\u0007RV0*k\u0016i\f.&h@\bR((y{";
        objectArray[75] = "\f\u0016!+&[X\t7\u0013\u015c`\f\u00060|8P^I6k";
        objectArray[76] = "Y\u001b8+>{H\u0005-q^.I\u0000\t|:<I&\u0018_^{\u0019\u001d0.;}N\u0015l\u0015";
        objectArray[77] = "w>oA.}#!yy\u04aeF f/\u0014o!p`z\b=";
        objectArray[78] = "Hv4\u000b\fWTz&B<ANc+\u0016UMwm+\u0006Q+\u0015tu\u001eB\u0016\u0015b-\u000b<";
        objectArray[79] = "F\u0017N\u001ew\u0005\u0014\u000b\u000e\u0011\u0016\u0019F\u0016^\u0019z+\u0017T\u0002E-|\u0011W_\u0019-\u0019\u0017\u0000WE\u0016F\u0016\u000bYEs@A\u0003\u0005~{\u0001[\n_\u0007)\u001d\u001b\u0005>";
        objectArray[80] = "\u0003R'T\u0011\u0006\r\u0004 J!r-+\u0001xey2>JQ\u0011U\u0006Rt_GR\u0018";
        objectArray[81] = "_xD\u000b\u0006\u001c\u000fr\u0019\u001em\u001dOe\u0016\u0013\u0016p\u0007{\u0019K\u0004@Wx\u001e\u000fmLF\"\u001a\tPLPz\u000fw";
        objectArray[82] = "\u0005\u001aQ_\u0013\u007fQ\u0005Gg\u0263DRCP\u0019]x\t\u0002VZ\u001d";
        objectArray[83] = "ZA-a\t\u0004W\u001d:f2E9H>=\u0002\u000bZ\u001fva^iRZ~4P\n\u0005\u0012\"h2";
        objectArray[84] = ".b\u001b.l\u001bz}\r\u0016\u0218 y;\u001ah\"\u001c\"z\u001c+b";
        objectArray[85] = ",g\b\u0015:\u0003xx\u001e-\u050a8,w\u0019B$\b~8\u001fU";
        objectArray[86] = "=t2^rOik$f\u0412t=d#\tlDo+%\u001e";
        objectArray[87] = "j\u0013\u0017\u0013){v\u001f\u0005Z\u0019yb\u0005\u0011\u000e^i\u000b]\u001cY|y6]\n\u0001i\u0007j\u0013\u0017\u0013){v\u001f\u0005Z\u0019";
        objectArray[88] = "Wd\u0007p\u001a\u0002\u0000,[,x\u001d[YY?\u0015\u001bwtE-x\nE$\u000e\"\u001b]\rxR@";
        objectArray[89] = "/'\u0014BiS*e\u0002CV[{d\u001eO:i,%E\u0016k>*hDM(\u0003*~\u001cXV\u0003q\"AThGrq\u0017(";
        objectArray[90] = "~V'\u001dlp*I1%\u03ffK!OeCzzqNb]";
        objectArray[91] = "\u0013r\b\tBI\u0019\u007fX\u0014|\u001d\u001fg&\u0003\u0015\u001d\u001fD\u0006\n\u0000\u0012r!Z\u0007\u001bI\u0017'\r\u000fGr";
        objectArray[92] = "t,1ng7$*dr5P6{w]7+,|jg7,<\u00162=m,u&j<9:+\u001629l=|qb?9!.\u0016";
        objectArray[93] = "\u0017Eu!$~BAp0 C\u03e6y,w|)\u0016Dysy8\u0012";
        objectArray[94] = "eO7R*&2\u0007k\u000eH$u|j\u000b.&\u000e\n~X-;3\nh\u00008E";
        objectArray[95] = "JP}\u0000/\t\u001eOk8\u01002\u001d\t|Fa\u000eFHz\u0005!";
        objectArray[96] = "V}K/_.\u0002b]\u0017\u01bb\u0015VmZxA%\u0004\"\\o";
        objectArray[97] = "\bqkzBRB;ug?W_7LoCYU-\u0005>\u0002YUp`8UQ\tK";
        objectArray[98] = "{ptE\u0017)/ob}\u00a9\u0012$i6\u001b\u0001#th1\u0005";
        objectArray[99] = "=\n\u007f9gnk\u001ai>\u0000\u01d9\u0006[)eg2c]~m;\t";
        objectArray[100] = "3\u0000oc?`%KquFy8\u0002m\u001cw|3Nx,'\u007f4\n\u0011";
        objectArray[101] = "b\rv^D_c\u001e+\u0007\"\u0004r\u001ev_N6 \\&\u0001\"]oXsF\u001f]y\u0000f8";
        objectArray[102] = "\u001a2\t`|SO6\fqxn\u0287\u000e\u001bc/\u0001Y~\u0006`4\u0003#";
        objectArray[103] = "0\u0001\u0003\u0001f9e\u0004\u0010Z\u0006.1\u0006\u0002\\j\u001c`A^\u0004>K7\u0003[\u000bd(`K\u0007W\u0006+%J\u001bVy&1\u0003\b;";
        objectArray[104] = "_izgq&\u001df}d\u0012:L|b;~\b\u001b=8m._\u001b=c;):\u001djkg\u0012e\u001caegwcKi9\\(b@g99.5H;\u0002f/>F;g`x6\u001a\u00008as8\u001ae>6{d!=ef-#\u001fyf5{_";
        objectArray[105] = "U{D4\u0017S\u0015|^l\u00070\u0233EXb\u000f^\u0007{G8\u000eLl";
        objectArray[106] = "\u000f/\u007f\tj3\u0017!sI\u0001i\u0018?nTm[Jr3\u000f\u0001`\u000e\"4Ss5\u000b1o3";
        objectArray[107] = "\u0018.-{\u0011OAn~sL0[|{kRLLkOgUL@w{q)\t\u0011+w2@LE\u007fif)\rF++v\u0017IEx}\n";
        objectArray[108] = "{\u007f\b2\u0005,m4\u0016$|3tv0 \f/\u001d1\u0006w\u0019- 1\u0010/\fS";
        objectArray[109] = "K\u0011kaea\u001f\u000e}Y\u053eZ\u001cBtb.+[\u0010r5j";
        objectArray[110] = "74PLB#3qB\u0011-/h\"T@zx6p\n,O9m&ZBB.w%";
        objectArray[111] = "1\u0007s#D\u00065\u0013dby#\u0003%\u0002\"\u0017\b0T}&\u0003\u001fq";
        objectArray[112] = "\u000f(p(.!\u000e;-qHq\u0013*t\"\u001f Bx*Nr\"\u0013 ++tu\u001b|";
        objectArray[113] = "0:K\u001e3Pk{M]sl`m\\`<\u000fo=YPl\fhy0\\}Vl\u007f\r\\k\u000ey\u0001";
        objectArray[114] = "UU\u00043nt@B\u0016sR\u0442'\tJ0l,]\u000f\u00062+!'\f\u000bx75\u001a\f\u001d \"K";
        objectArray[115] = " \\\u0017W\u0003'tC\u0001o\u050c\u001cw\u0004W\u0002B{'\u0002\u0002\u001e\u0010";
        objectArray[116] = "6\u00177JnU5\u0018g\u0015\u0010Lg\u00057\u0012|~0DlJ()6\tm\u0010n\u00146\u001f5\u0005\u0010";
        objectArray[117] = "9\u001e\r\u001a8}m\u0001\u001b\"\u0162F*\u001b\u0018\u001c(|;\u0005\rF";
        objectArray[118] = "\u001eO\u0000<\u0005\"NE])n\u0015+br\u0004n'\u0017\u0014G+\u0002w\u001dIR";
        objectArray[119] = "\u0006\u00113:o\u0010\u0019K2(\u0004K\u0013]*3hyA\u0011uj\u0004E\u0007\u0018z6g\u0012OD&T";
        objectArray[120] = "\f-=M\u001f<X2+u+\u0007[t<\u000bQ;\u00005:H\u0011";
        objectArray[121] = "ME7\u0016/6NJgIQ/\u001cW7N=\u001dH\u001bg\u0013Q!\b\u0012gK2v@N;)";
        objectArray[122] = "%\u0016NgH+q\tX_\u0482\u00101\u0018EeS/)\u0016I%8,;NQ!\u0005,-\u0016D_";
        objectArray[123] = "{A\u001c\b\u0010Y/^\n0\u042db,\u001c\fZ_\u000f)^\u001a[";
        objectArray[124] = "1}R'\u007fqf5\u000e{\u001di\"`\nk\u001dy#=[u~.ka\u0007\u0017xlj:Rjds48k";
        objectArray[125] = "dB\\Gy\r`VK\u0006D9Jek9;\u001cjR\u0010F?\b}\u0013";
        objectArray[126] = "c\u0015dOm;q\u0011a_\\~n\u0019\"N&dy\u001eY\u0014?c/\u001aiD<dksdBf:oM A5l\u0013";
        objectArray[127] = "tm\u0002\u007fTI5cEw0Rlm\u0006\u007fwB\u00053FsW\u0017`5\u0011{\u000b,tm\u0002\u007fTI5cEw0";
        objectArray[128] = "':@O_5:9[M%\u0265U!N_Tyj4YM\u0014E";
        objectArray[129] = "\u0002\u0012Ii]H\r\u0006Aa#X_\u0005qyGJ_y\u001esE\u000b[INpBO2";
        objectArray[130] = "9n6j\u0002Q>15m:B6f2zm\u0016m4g.:\u0016jj1-_\u0010=bm";
        objectArray[131] = "\u0002]\u001dtnt\u000b[\u0017-~\u001d~$vZ\u0000$\u0003UH\u007fi-\u0005_\u0011o";
        objectArray[132] = "J\r^;X]\u001e\u0012H\u0003\u016ef\u001dV\u0014xYV\u0019\u000e\\;A";
        objectArray[133] = "\u0004\u001b\t )l\u0001Y\u001f!\u0016dPX\u0003-zV\u0001\u0015]r(\u0001\u0001TY/h<\u0001B\u0001:\u0016";
        objectArray[134] = "w$kV\u007f-'.6C\u0014\u000f_\u0000\u0014*}!%8;F-+x-";
        objectArray[135] = "H\u001cLTeC\u000f\u001bW\u001b\u0006\u03bd4\u0003]\\=\u0010MAR[>s";
        objectArray[136] = "\u0007{\ttJ/@y\u0012oYWD,\u0001f!n\u0005x\u000f0Hn\u0000(\u0013h!jY{Wv\u001f.Z(\u0001\n";
        objectArray[137] = "TP\u0001HBS\\\u0016\u001fX)\u0003PD\u001cNU\u0005V)\u0000UW\u001dUV\u0016\u001eI\u000b,";
        objectArray[138] = "-g+\"Sr\u007f{k-2n-f;%^\\|$gy\u000b\u000by%1(\rf|g')2";
        objectArray[139] = "93T!k5:<\u0004~\u0015,h!Tyy\u001e?`\u000f (I9-\u000e{kt9;Vn\u0015tbg\u000bb+0a4]\u001e";
        objectArray[140] = "~GE-Us\u007fT\u0018t3(nTE,_\u001a<\u0016\u001at37oY\u001f \f/aU_K";
        objectArray[141] = "\rJ\u0007xC\t\u0002^\u000fp=\u0192=\u001d\u0011;X\b\u0000\u001d\u0007cMv\u0000F[>AHDE\bh=";
        objectArray[142] = "\u001aN\"MP]NQ4u\u039efM\u0016b\u0018\u0011\u0001\u001d\u00107\u0004C";
        objectArray[143] = "h\u0007m\u0006\u00019|\u0012u\u0002{}~\u000b[\f\u001dm~\u0013t\b\u0017\u0006/\u0007*\u0000\u0005;/\u0011r\u0015{;tM/\u0019E\u007fw\u001eye";
        objectArray[144] = "1kD\\~8etRd\u01c0\u0003f2E\u001a0?=sCYp";
        objectArray[145] = "&*uAN^s.pPJc\u0559\u0016eMK\t.(wIN\u0019";
        objectArray[146] = "\u0018Zj&TJLE|\u001e\u0543qO\u0007zt\u001b\u001cJElu";
        objectArray[147] = "{?A&\u001f1<8Zi|\u0130\u0007#V6\u001ag9\"EkC\u0001";
        objectArray[148] = "d7e\u0014#kk#m\u001c]\u03cfT`sW8ji`e\u000f-\u0014";
        objectArray[149] = "\u0018TZ<O\u001fG\u0013K \u000bcL\u0019P?\u000f\u0018!UA~\u0016\u001d\u001cUW&\u0003c";
        objectArray[150] = "wBgpq-vQ:)\u0017}k@cz@,:\u0012<\u0016-.kJ<s+yc\u0016";
        objectArray[151] = "F|2\b\u00124EsbWl-\u0017n2P\u0000\u001fF#l\u000fRHFbhR\u0012uFt0Gl";
        objectArray[152] = "yUToS])_\tz8}Jr7\u0013QQ+I\u0004\u007f\u0001[v\\";
        objectArray[153] = "\u007f\u000f<@ql}\u0001j^Im}\u0010k[$Ew\u0002VU/`v\u0014eR-aD\u000f`W$p\u001b\u000bhH/k`\u001f7\tt\f~\n|^.wjU=\u0005I";
        objectArray[154] = "\u0002^yQLh\u0003^%A2u\u0016M\fVTf\u0012P!\\H[\u0007\\\"J|`\u001cT\u001cM[q\u00181=]C \u0010\u000e%SO`{I>V]qJAxHM\u001a";
        objectArray[155] = "go9\u000f\r)5sy\u0000l5gn)\b\u0000\u00076,uTSP0/(\bW56x Tlj7s.T\tl`{ro\u0001-zr(\u0016S1:}I";
        objectArray[156] = "(\nn\u001e(9|\u0015x&\u040b\u0002w\u0013,@>3'\u0012+^";
        objectArray[157] = "\u0007`tm$\"Reg6D?\u0006gN+>1\rt\u0015<=i[yvku5\u0007\u001b";
        objectArray[158] = "Zyw3\u0007.\u00018qpG\u0012\u0018/p\u0013Xi\u0002(m)Xn\u0012B5s\u0002n[rmrVx\u0005B5vBl]~n7D/\u001dB";
        objectArray[159] = "Jlf/K\u001c\u001esp\u0017\u01cc'\u0015u$q]\u0016Et#o";
        objectArray[160] = "!?\"wX\u0010,3x7&\u0014'-;g\\\u0003\f3 @[\n.Twe@R#d'fG\u0016Je%`\u001a\u0007z5&g^n";
        objectArray[161] = "u8ERgsv7\u0015\r\u0019j$*E\nuXpf\u0018W\u0019d0o\u0015\u000fz3x3Im$hsiYS`k ?%";
        objectArray[162] = "\u000f\u0017DAH2[\bRy\u0347\t\b\u0015\u0005\u0005SeX\u001fX\u0010";
        objectArray[163] = "\tE\f\u0019^P]Z\u001a!\u01b8k[I\u0016\u001eP\u0017XFFA";
        objectArray[164] = "g\u000f\u0016./Im\u0002F3\u0011\u001dk\u001a8$x\u001dk&\u0014 ~\u0012zfC|p\u0015=\u0003E+xI\u0006";
        objectArray[165] = "=r\u000bN\u000b<3$\fP;K\u0013\u0006fK\u000bo8rXE]h&";
        objectArray[166] = "sx\u00042]9'g\u0012\n\u00cf\u0002$*\u0002j\u0010p&`@jK";
        objectArray[167] = "b~|u#(f;n(L$=hxy\u001bsc8!\u0015s$>b,vp*-c";
        objectArray[168] = "&>ee5@r!s]\u0385{w2}:u\u0018t<n;EG8fz#xG.>o]";
        objectArray[169] = "_\r\u0015\u0002C\u000bG\u0003\u0019B(QH\u001d\u0004_Dc\u001aP\\\t(L\u0015\u0018\nS\u0016SO\u0019\u00188";
        objectArray[170] = "a\\Yi6r:ECp&M7XX_))55\u001d,#5dIBk2) 5";
        objectArray[171] = "qK\u0007)\nu'[\u0011.m\u04dfJ\u001aQu\n)/\u001c\u0006}V\u0012";
        objectArray[172] = "rw\u0013ge\u001c&h\u0005_\u0137'ar\u0006au\u001dpl\u0013;";
        objectArray[173] = "\u001d\u007f2\u001cUVI`$$\u03a3m\u001do#KK]O %\\";
        objectArray[174] = "\u0017\u001f\u0002\u0012ERC\u0000\u0014*\u0246i@F\u0003T\u000bU\u001b\u0007\u0005\u0017K";
        objectArray[175] = "_'9|7>[vex1\u0005\u0238M'e4j\r|/#*zf";
        objectArray[176] = "Up\u0017t^:Bt\r?:!_s\fhV\u0013\u00032T4:<\u0002v\u0002d\u0004#Xw\u0010\u000f];It\bqJ?S?l";
        objectArray[177] = "\f7rv8g\u000e$oo[4\u00024Ub!6\u0002.\u000e659\bxm5;*\tH";
        objectArray[178] = "\u007f|\\H\\9q*[Vljl1XC\u0017\u0007$/W\u001b\u00057t,P_l;evTYQ;s.A'";
        objectArray[179] = "@%9}\r\b\u0017me!o\u0000L:|$\u000e\rP\\{|\rPZ<bs\fR+`pw\n\u0015\u0016`f/\u001fk";
        objectArray[180] = ")-\u0018a<py'EtW[\u000e\u0003#t7'<&O$=z)";
        objectArray[181] = "xnt9\u00121v8s'\"PR\u001fE\u001bfNI\u0002\u0019<\u0012b}n'2Dec";
        Object[] objectArray2 = objectArray;
        objectArray[182] = ":`\u0006\u0013mzpd\u0000V\u001dra[_\u0010}we9[Uo*";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ExtraChest.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ExtraChest.j[n] = clazz = Class.forName(k[n]);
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
        Field field = ExtraChest.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ExtraChest.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ExtraChest.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ExtraChest.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ExtraChest.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ExtraChest.o(clazz3, string2, clazz2)) != null) {
                    ExtraChest.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ExtraChest.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ExtraChest.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ExtraChest.D(972273510029617L, 0L);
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
        Method method = ExtraChest.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ExtraChest.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ExtraChest.C(l, l2);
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
                clazz3 = ExtraChest.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ExtraChest.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ExtraChest.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ExtraChest.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ExtraChest.D(972273510029617L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ExtraChest.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ExtraChest.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ExtraChest.D(972273510029617L, 0L);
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
            if (c == 'R' || c == 'W' || c == '\u00dc' || c == 'L') {
                field = ExtraChest.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ExtraChest.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ExtraChest.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ExtraChest" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ExtraChest.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ExtraChest.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ExtraChest.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

