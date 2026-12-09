/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2LongMap
 *  it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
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
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.B;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.impl.Rusherhack$14;
import org.rusherhack.client.impl.FieldRegistryImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$191;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.field337;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class LogoutSpots
extends ToggleableModule {
    private final EnumSetting<Rusherhack$191> field502;
    private final Map<String, Rusherhack$14> field506;
    private final Object2LongMap<class_1657> u;
    private final ColorSetting K;
    private final BooleanSetting invoke27;
    private final NumberSetting<Integer> field58;
    private final BooleanSetting field314;
    private final NumberSetting<Float> method20;
    private final BooleanSetting method37;
    private final BooleanSetting string60;
    private final BooleanSetting field41;
    private final ColorSetting field234;
    private final NumberSetting<Float> field464;
    private final BooleanSetting string59;
    private final BooleanSetting field612;
    private final BooleanSetting field526;
    public static LogoutSpots method15;
    private final BooleanSetting invoke138;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long j;
    private static final Object[] k;
    private static final String[] l;

    @Override
    public void onDisable() {
        long l = a ^ 0x4E54E609B7F9L;
        this.field506.clear();
    }

    @Subscribe
    private void field39(EventRender3D object) {
        IRenderer3D iRenderer3D;
        Iterator<Rusherhack$14> iterator;
        String string;
        block21: {
            block18: {
                boolean bl;
                block17: {
                    long l = a ^ 0x57608896535DL;
                    string = Search.field608();
                    LogoutSpots module_A94185 = iterator;
                    iterator = object;
                    object = module_A94185;
                    try {
                        try {
                            bl = (Boolean)((LogoutSpots)object).invoke138.getValue();
                            if (string == null) break block17;
                            if (bl) {
                            }
                            break block18;
                        }
                        catch (class_151 class_1512) {
                            throw LogoutSpots.a(class_1512);
                        }
                        bl = (Boolean)((LogoutSpots)object).field41.getValue();
                    }
                    catch (class_151 class_1513) {
                        throw LogoutSpots.a(class_1513);
                    }
                }
                if (bl) break block21;
            }
            return;
        }
        IRenderer3D iRenderer3D2 = iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
        iRenderer3D2.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
        iRenderer3D2.setLineWidth(((Float)((LogoutSpots)object).method20.getValue()).floatValue());
        iterator = ((LogoutSpots)object).field506.values().iterator();
        block10: while (true) {
            float f;
            Rusherhack$14 c_135045;
            block20: {
                Iterator<Rusherhack$14> iterator2 = iterator;
                while (true) {
                    Rusherhack$14 c_1350452;
                    block19: {
                        if (!iterator2.hasNext()) break block10;
                        c_1350452 = iterator.next();
                        try {
                            if (string == null) break block19;
                            if (c_1350452.method41.method_73183().method_27983() != Globals.mc.field_1687.method_27983()) continue block10;
                        }
                        catch (class_151 class_1514) {
                            throw LogoutSpots.a(class_1514);
                        }
                        c_1350452 = c_135045;
                    }
                    try {
                        try {
                            float f2 = GlobalsImpl12.string78(c_1350452.string92) - 200.0f;
                            f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                            if (string == null) break block20;
                            if (f <= 0) break;
                        }
                        catch (class_151 class_1515) {
                            throw LogoutSpots.a(class_1515);
                        }
                        iterator2 = iterator;
                    }
                    catch (class_151 class_1516) {
                        throw LogoutSpots.a(class_1516);
                    }
                }
                f = (float)((Boolean)((LogoutSpots)object).field41.getValue()).booleanValue();
            }
            if (f == false) continue;
            iRenderer3D.drawBox(c_135045.string92.field_1352 - 0.3, c_135045.string92.field_1351, c_135045.string92.field_1350 - 0.3, 0.6, 2.0, 0.6, 5 >> 3, (4 ^ 5) != 0, ((LogoutSpots)object).K.getValueRGB());
            if (string == null) break;
        }
        iRenderer3D.end();
    }

    @Subscribe
    private void field120(EventQuit object) {
        long l = a ^ 0x176047B64B35L;
        LogoutSpots module_A94185 = object2;
        Object object2 = object;
        object = module_A94185;
        ((LogoutSpots)object).field506.clear();
    }

    public Map<String, Rusherhack$14> field580() {
        long l = a ^ 0x23B196962D53L;
        return this.field506;
    }

    public LogoutSpots() {
        super("LogoutSpots", "Highlights where players have logged out", ModuleCategory.RENDER);
        long l = a ^ 0xE3830AAA89AL;
        LogoutSpots module_A94185 = this;
        long unused0 = 0xCB118838D695A84L ^ l;
        long unused1 = 0x6CA60FBA5385988CL ^ l;
        LogoutSpots module_A941852 = this;
        long unused2 = 0x621978DA106EB08EL ^ l;
        module_A94185.field502 = new EnumSetting<Rusherhack$191>("Mode", Rusherhack$191.COORDS);
        LogoutSpots module_A941853 = this;
        long unused3 = 0x7D5411E2D987A885L ^ l;
        module_A941852.string60 = new BooleanSetting("Message", 3 >> 1);
        LogoutSpots module_A941854 = this;
        long unused4 = 0x30DDA6DA73279E2DL ^ l;
        module_A94185.invoke138 = new BooleanSetting("Render", 3 >> 1);
        LogoutSpots module_A941855 = this;
        long unused5 = 0x6D987CBB3AB933E3L ^ l;
        module_A94185.invoke27 = new BooleanSetting("Ghost", 5 >> 3);
        LogoutSpots module_A941856 = this;
        long unused6 = 0x539A98A8C63CEC0EL ^ l;
        module_A94185.field58 = new NumberSetting<Integer>("Opacity", (int)20, 2 & 5, (int)100);
        LogoutSpots module_A941857 = this;
        long unused7 = 0x7EAF1EF00959CEA1L ^ l;
        module_A94185.field41 = new BooleanSetting("Box", (4 ^ 5) != 0);
        LogoutSpots module_A941858 = this;
        long unused8 = 0x74C555F4023ECC2FL ^ l;
        module_A94185.K = new ColorSetting("Color", Color.RED).setThemeSync(3 >> 1);
        LogoutSpots module_A941859 = this;
        long unused9 = 0x42206064E94A956L ^ l;
        module_A94185.method20 = new NumberSetting<Float>("LineWidth", Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(5.0f));
        LogoutSpots module_A9418510 = this;
        long unused10 = 0x56AA80D658F26BBL ^ l;
        module_A94185.field314 = new BooleanSetting("Text", 3 >> 1);
        LogoutSpots module_A9418511 = this;
        long unused11 = 0x6922AAAEBFCC6B7FL ^ l;
        module_A94185.field464 = new NumberSetting<Float>("Scale", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f));
        LogoutSpots module_A9418512 = this;
        long unused12 = 0x5DD40C9AE2B3E0C4L ^ l;
        module_A94185.string59 = new BooleanSetting("Health", (2 ^ 3) != 0);
        LogoutSpots module_A9418513 = this;
        long unused13 = 0x597947FC8BAA7427L ^ l;
        module_A94185.field612 = new BooleanSetting("Time", 5 >> 2);
        LogoutSpots module_A9418514 = this;
        long unused14 = 0xA98F8B514CFF62DL ^ l;
        module_A94185.field526 = new BooleanSetting("CustomFont", 5 >> 2);
        LogoutSpots module_A9418515 = this;
        long unused15 = 0x661BBC8F710369D9L ^ l;
        module_A94185.field234 = new ColorSetting("Color", Color.WHITE).setAlphaAllowed((3 ^ 3) != 0);
        LogoutSpots module_A9418516 = this;
        long unused16 = 0x2E244850F600342DL ^ l;
        module_A94185.method37 = new BooleanSetting("Delete", (2 ^ 3) != 0);
        LogoutSpots module_A9418517 = this;
        module_A94185.field506 = new ConcurrentHashMap<String, Rusherhack$14>();
        LogoutSpots module_A9418518 = this;
        module_A94185.u = new Object2LongOpenHashMap();
        method15 = module_A94185;
        long unused17 = 0xF6C63B950282030L ^ l;
        LogoutSpots module_A9418519 = this;
        ((FieldRegistryImpl)((Object)LogoutSpots.e("\u00ca", (Object)field479.field381, (long)-2801788705225491310L, (long)l))).registerField(module_A9418519, "spots", (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)() -> {
            long l = a ^ 0x2EFAB7251943L;
            LogoutSpots module_A94185 = hashMap;
            HashMap hashMap = new HashMap();
            module_A94185.field506.forEach((string, object2) -> {
                long l = a ^ 0x1FF76AE01B6AL;
                HashMap hashMap = hashMap;
                hashMap = object2;
                object2 = hashMap;
                ((HashMap)object2).put(string, ((Rusherhack$14)object).string92);
            });
            return hashMap;
        })))));
        Setting[] settingArray = new Setting[3];
        settingArray[2 & 5] = this.field41;
        settingArray[5 >> 2] = this.field314;
        settingArray[2] = this.method37;
        LogoutSpots.e("\u00ca", (Object)this.invoke138, (Object)settingArray, (long)-2797542036041371252L, (long)l);
        Setting[] settingArray2 = new Setting[2 ^ 3];
        settingArray2[3 & 4] = this.field58;
        LogoutSpots.e("\u00ca", (Object)this.invoke27, (Object)settingArray2, (long)-2797542036041371252L, (long)l);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[2 & 5] = this.K;
        settingArray3[4 ^ 5] = this.method20;
        LogoutSpots.e("\u00ca", (Object)this.field41, (Object)settingArray3, (long)-2797542036041371252L, (long)l);
        Setting[] settingArray4 = new Setting[5];
        settingArray4[2 & 5] = this.field464;
        settingArray4[2 ^ 3] = this.string59;
        settingArray4[2] = this.field612;
        settingArray4[3] = this.field526;
        settingArray4[4] = this.field234;
        LogoutSpots.e("\u00ca", (Object)this.field314, (Object)settingArray4, (long)-2797542036041371252L, (long)l);
        Setting[] settingArray5 = new Setting[3];
        settingArray5[3 & 4] = this.field502;
        settingArray5[5 >> 2] = this.string60;
        settingArray5[2] = this.invoke138;
        LogoutSpots.e("\u00ca", (Object)this, (Object)settingArray5, (long)-2799461141137891758L, (long)l);
    }

    @Subscribe
    private void field239(EventUpdate object) {
        long l = a ^ 0x525ECAA34080L;
        LogoutSpots module_A94185 = object2;
        Object object2 = object;
        object = module_A94185;
        ((LogoutSpots)object).u.object2LongEntrySet().removeIf(entry -> {
            long l;
            block5: {
                block6: {
                    long l2 = a ^ 0x55D164082B88L;
                    String string = Search.field608();
                    try {
                        try {
                            long l3 = System.currentTimeMillis() - entry.getLongValue() - j;
                            l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                            if (string == null) break block5;
                            if (l > 0) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw LogoutSpots.a(class_1512);
                        }
                        return 3 >> 1;
                    }
                    catch (class_151 class_1513) {
                        throw LogoutSpots.a(class_1513);
                    }
                }
                l = 0;
            }
            return (boolean)l;
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field528(EventRender2D iterator) {
        IFontRenderer iFontRenderer;
        IRenderer2D iRenderer2D;
        Matrix3x2fStack matrix3x2fStack;
        LogoutSpots module_A94185;
        String string;
        long l;
        block24: {
            block23: {
                l = a ^ 0x18AFF0D7BE07L;
                string = field337.field608();
                module_A94185 = object2;
                try {
                    if (!((Boolean)((Setting)((Object)LogoutSpots.e("\u00c9", (Object)module_A94185, (long)-3477796500522721195L, (long)l))).getValue()).booleanValue()) {
                        return;
                    }
                }
                catch (class_151 class_1512) {
                    throw LogoutSpots.e("b", (Object)class_1512, (long)-3480347257160397415L, (long)l);
                }
                matrix3x2fStack = ((EventRender2D)((Object)iterator)).getMatrixStack();
                iRenderer2D = RusherHackAPI.getRenderer2D();
                try {
                    if (!((Boolean)((Setting)((Object)LogoutSpots.e("\u00c9", (Object)module_A94185, (long)-3493762019692509690L, (long)l))).getValue()).booleanValue()) break block23;
                    iFontRenderer = RusherHackAPI.fonts().getCustomFontRenderer();
                    break block24;
                }
                catch (class_151 class_1513) {
                    throw LogoutSpots.e("b", (Object)class_1513, (long)-3480347257160397415L, (long)l);
                }
            }
            iFontRenderer = RusherHackAPI.fonts().getVanillaFontRenderer();
        }
        IFontRenderer iFontRenderer2 = iFontRenderer;
        iRenderer2D.begin(((EventRender2D)((Object)iterator)).getGraphics(), (IFontRenderer)((Object)((class_332)((Object)iFontRenderer2))));
        iterator = LogoutSpots.e("\u00c9", (Object)module_A94185, (long)-3494011061356724675L, (long)l).values().iterator();
        block16: while (true) {
            Iterator iterator2 = iterator;
            while (true) {
                IFontRenderer iFontRenderer3;
                Object object;
                Object object2;
                Rusherhack$14 c_135045;
                block27: {
                    block28: {
                        block25: {
                            block26: {
                                int n = iterator2.hasNext();
                                do {
                                    if (n == 0) {
                                        iRenderer2D.end();
                                        return;
                                    }
                                    c_135045 = (Rusherhack$14)iterator.next();
                                    if (LogoutSpots.e("\u00ca", (Object)LogoutSpots.e("\u00ca", (Object)LogoutSpots.e("\u00c9", (Object)c_135045, (long)-3479016499640868115L, (long)l), (long)-3488549306412587822L, (long)l), (long)-3478863190971688350L, (long)l) != LogoutSpots.e("\u00ca", (Object)LogoutSpots.e("\u00c9", (Object)Globals.mc, (long)-3494133642266770012L, (long)l), (long)-3491102735364868211L, (long)l)) continue block16;
                                    float f = B.string78((class_243)((Object)LogoutSpots.e("\u00c9", (Object)c_135045, (long)-3492220128351452820L, (long)l))) - 200.0f;
                                    n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                                } while (string == null);
                                try {
                                    if (n > 0) {
                                        iterator2 = iterator;
                                        continue;
                                    }
                                }
                                catch (class_151 class_1514) {
                                    throw LogoutSpots.e("b", (Object)class_1514, (long)-3480347257160397415L, (long)l);
                                }
                                object2 = RusherHackAPI.getRenderer3D().projectToScreen(((class_243)((Object)LogoutSpots.e("\u00c9", (Object)c_135045, (long)-3492220128351452820L, (long)l))).method_1031(0.0, 2.3, 0.0));
                                try {
                                    if (object2 == null) {
                                        iterator2 = iterator;
                                        continue;
                                    }
                                }
                                catch (class_151 class_1515) {
                                    throw LogoutSpots.e("b", (Object)class_1515, (long)-3480347257160397415L, (long)l);
                                }
                                double d = Globals.mc.field_1773.method_19418().method_71156().method_1022((class_243)((Object)LogoutSpots.e("\u00c9", (Object)c_135045, (long)-3492220128351452820L, (long)l)));
                                d = Math.max((double)((Float)((Setting)((Object)LogoutSpots.e("\u00c9", (Object)module_A94185, (long)-3492568639930904854L, (long)l))).getValue()).floatValue() / 1.5, (double)((Float)((Setting)((Object)LogoutSpots.e("\u00c9", (Object)module_A94185, (long)-3492568639930904854L, (long)l))).getValue()).floatValue() / 1.5 * (8.0 / d));
                                matrix3x2fStack.pushMatrix();
                                Object object3 = object2;
                                matrix3x2fStack.translate(((class_241)object3).field_1343, ((class_241)object3).field_1342);
                                matrix3x2fStack.scale((float)d, (float)d);
                                object2 = LogoutSpots.e("\u00c9", (Object)c_135045, (long)-3478206187583813535L, (long)l).name();
                                try {
                                    object = (Boolean)((Setting)((Object)LogoutSpots.e("\u00c9", (Object)module_A94185, (long)-3477577465706908614L, (long)l))).getValue();
                                    if (string == null) break block25;
                                    if (!object) break block26;
                                }
                                catch (class_151 class_1516) {
                                    throw LogoutSpots.e("b", (Object)class_1516, (long)-3480347257160397415L, (long)l);
                                }
                                long unused1 = 0x71A8A0142D204D91L ^ l;
                                long unused2 = 0x1502FA83D7E0F49L ^ l;
                                object2 = (String)object2 + ", " + MathUtils.round((double)LogoutSpots.e("\u00ca", (Object)LogoutSpots.e("\u00c9", (Object)c_135045, (long)-3479016499640868115L, (long)l), (long)-3490593522955186094L, (long)l), 2 ^ 3) + "HP";
                            }
                            object = (Boolean)((Setting)((Object)LogoutSpots.e("\u00c9", (Object)module_A94185, (long)-3477927923287872666L, (long)l))).getValue();
                        }
                        try {
                            if (string == null) break block27;
                            if (!object) break block28;
                        }
                        catch (class_151 class_1517) {
                            throw LogoutSpots.e("b", (Object)class_1517, (long)-3480347257160397415L, (long)l);
                        }
                        long unused3 = 0x30A4C288F7D50C70L ^ l;
                        long unused4 = 0x1223C122974B860AL ^ l;
                        object2 = (String)object2 + ", " + TimeUnit.MILLISECONDS.toMinutes(System.currentTimeMillis() - LogoutSpots.e("\u00c9", (Object)c_135045, (long)-3492346396308359336L, (long)l)) + "m ago";
                    }
                    object = LogoutSpots.e("\u00ca", (Object)((Object)((Rusherhack$191)((Object)((Setting)((Object)LogoutSpots.e("\u00c9", (Object)module_A94185, (long)-3488886346893953153L, (long)l))).getValue()))), (long)-3477458406382609901L, (long)l);
                }
                switch (object) {
                    case 0: {
                        long unused5 = 0x1479D8E8260645E3L ^ l;
                        Object[] objectArray = new Object[4];
                        objectArray[5 >> 3] = class_124.field_1080;
                        objectArray[3 & 5] = ((class_243)((Object)LogoutSpots.e("\u00c9", (Object)c_135045, (long)-3492220128351452820L, (long)l))).field_1352;
                        objectArray[2] = ((class_243)((Object)LogoutSpots.e("\u00c9", (Object)c_135045, (long)-3492220128351452820L, (long)l))).field_1351;
                        objectArray[3] = ((class_243)((Object)LogoutSpots.e("\u00c9", (Object)c_135045, (long)-3492220128351452820L, (long)l))).field_1350;
                        object2 = (String)object2 + (String)((Object)LogoutSpots.e("b", " %s(%.1f, %.1f, %.1f)", (Object)objectArray, (long)-3478761828201756623L, (long)l));
                        iFontRenderer3 = iFontRenderer2;
                        break;
                    }
                    case 1: {
                        long unused6 = 0x29699DE9E9196464L ^ l;
                        Object[] objectArray = new Object[2];
                        objectArray[3 & 4] = class_124.field_1080;
                        objectArray[5 >> 2] = Float.valueOf(B.string78((class_243)((Object)LogoutSpots.e("\u00c9", (Object)c_135045, (long)-3492220128351452820L, (long)l))));
                        object2 = (String)object2 + (String)((Object)LogoutSpots.e("b", " %s(%.1f meters)", (Object)objectArray, (long)-3478761828201756623L, (long)l));
                    }
                    default: {
                        iFontRenderer3 = iFontRenderer2;
                    }
                }
                iFontRenderer3.drawString((String)object2, -(iFontRenderer2.getStringWidth((String)object2) / 2.0), 0.0, (int)((String)((ColorSetting)((Object)LogoutSpots.e("\u00c9", (Object)module_A94185, (long)-3477172036286225379L, (long)l))).getValueRGB()));
                matrix3x2fStack.popMatrix();
                iterator2 = iterator;
            }
            break;
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void d(EventPlayerConnection var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 11[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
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

    @Subscribe
    private void field128(EventEntity$Add object) {
        block6: {
            long l = a ^ 0x2A269A7C3961L;
            String string = Search.field608();
            LogoutSpots module_A94185 = object2;
            Object object2 = object;
            object = module_A94185;
            try {
                Object object3;
                try {
                    object3 = (Boolean)((LogoutSpots)object).method37.getValue();
                    if (string != null) {
                        if (((Boolean)object3).booleanValue()) {
                        }
                    }
                    break block6;
                }
                catch (class_151 class_1512) {
                    throw LogoutSpots.a(class_1512);
                }
                object3 = ((LogoutSpots)object).field506.remove(((EventEntity)object2).getEntity().method_5477().getString());
            }
            catch (class_151 class_1513) {
                throw LogoutSpots.a(class_1513);
            }
        }
    }

    @Subscribe
    private void field197(EventEntity$Remove object) {
        block5: {
            class_1297 class_12972;
            Object object2;
            block4: {
                class_1297 class_12973;
                long l = a ^ 0x1CAFEE090348L;
                String string = Search.field608();
                LogoutSpots module_A94185 = object2;
                object2 = object;
                object = module_A94185;
                class_12972 = class_12973 = ((EventEntity)object2).getEntity();
                try {
                    try {
                        if (string == null) break block4;
                        if (!(class_12972 instanceof class_1657)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw LogoutSpots.a(class_1512);
                    }
                    class_12972 = class_12973;
                }
                catch (class_151 class_1513) {
                    throw LogoutSpots.a(class_1513);
                }
            }
            object2 = (class_1657)class_12972;
            ((LogoutSpots)object).u.put(object2, System.currentTimeMillis());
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x19D2;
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
                throw new RuntimeException("org/rusherhack/client/impl/LogoutSpots", exception);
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
            LogoutSpots.c[n2] = LogoutSpots.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = LogoutSpots.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/LogoutSpots" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7625;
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
                throw new RuntimeException("org/rusherhack/client/impl/LogoutSpots", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LogoutSpots.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = LogoutSpots.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/LogoutSpots" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (LogoutSpots.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 16;
            case 2 -> 23;
            case 3 -> 43;
            case 4 -> 0;
            case 5 -> 4;
            case 6 -> 12;
            case 7 -> 57;
            case 8 -> 38;
            case 9 -> 11;
            case 10 -> 21;
            case 11 -> 55;
            case 12 -> 60;
            case 13 -> 25;
            case 14 -> 17;
            case 15 -> 6;
            case 16 -> 42;
            case 17 -> 5;
            case 18 -> 48;
            case 19 -> 37;
            case 20 -> 56;
            case 21 -> 59;
            case 22 -> 53;
            case 23 -> 10;
            case 24 -> 40;
            case 25 -> 47;
            case 26 -> 3;
            case 27 -> 28;
            case 28 -> 33;
            case 29 -> 51;
            case 30 -> 27;
            case 31 -> 49;
            case 32 -> 9;
            case 33 -> 35;
            case 34 -> 44;
            case 35 -> 14;
            case 36 -> 61;
            case 37 -> 45;
            case 38 -> 63;
            case 39 -> 20;
            case 40 -> 41;
            case 41 -> 58;
            case 42 -> 15;
            case 43 -> 32;
            case 44 -> 13;
            case 45 -> 22;
            case 46 -> 1;
            case 47 -> 50;
            case 48 -> 19;
            case 49 -> 31;
            case 50 -> 39;
            case 51 -> 54;
            case 52 -> 26;
            case 53 -> 34;
            case 54 -> 52;
            case 55 -> 7;
            case 56 -> 2;
            case 57 -> 46;
            case 58 -> 30;
            case 59 -> 18;
            case 60 -> 8;
            case 61 -> 29;
            case 62 -> 36;
            default -> 24;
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
        LogoutSpots.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "2.h\u0016t]9!yY\u001e^--r\u0012";
        objectArray[1] = Double.TYPE;
        LogoutSpots.l[1] = "java/lang/Double";
        objectArray[2] = "-=hH\u0011_-=\u007f\u0014\u001dP7v\u007f\n\u001dE0\u0007.RO";
        objectArray[3] = "H}bA\u00142Tg`\u001d\u000e&Dd+\f\n.BaqA\u00077N!w\n\b#B}+&4\"Ik`\u001d\u00035\u0015K";
        objectArray[4] = "$\t|6p$$\tkj|+>Bkt|>93;+/";
        objectArray[5] = "\u001dz9\u0019;\u0007\u0001`;E!\u0013\u0011cpT%\u001b\u0017f*\u0019(\u0002\u001b&,R'\u0016\u0017zpQ&\u001c\u0006&\u0017q&\u001c\u0006Z;Y-\u0017\u0000m,";
        objectArray[6] = Void.TYPE;
        LogoutSpots.l[6] = "java/lang/Void";
        objectArray[7] = "R!_P@7N;]\fZ#^8\u0016\u001d]0X}K\u001bF6T=_Pa'I'Q\u0010U";
        objectArray[8] = "\t`H\u000eOK\u0002oYA.E\td]\u001b";
        objectArray[9] = "\b\u0000\u0016\u0012\u0004?\u0003\u000f\u0007]y'\u0010\b\u000e\u0014";
        objectArray[10] = "Jd^x*sV~\\$0gF}\u001754o@xMx9vL8J3,rLx^x\u001biIyK\u0005=rQ\u007fW1";
        objectArray[11] = Integer.TYPE;
        LogoutSpots.l[11] = "java/lang/Integer";
        objectArray[12] = "1dDdbS1dS8n\\+/S&nI,^\u0001x;";
        objectArray[13] = "Q\u000be|\u0011;M\u0011g \u000b/]\u0012,1\u000f'[\u0017v|\n#N\u0015,\u04ca";
        objectArray[14] = "\"n\u0004\"\t\u0014\"n\u0013~\u0005\u001b8%\u0013`\u0005\u000e?TA9U";
        objectArray[15] = "(A-\u001cFD(A:@JK2\n:^J^5{j\u0003\u001b";
        objectArray[16] = "$}R!sA$}E}\u007fN>6Ec\u007f[9G\u0010<&";
        objectArray[17] = "\u0016;KdND\n!I8TP\u001a\"\u0002)PX\u001c'Xd~";
        objectArray[18] = Float.TYPE;
        LogoutSpots.l[18] = "java/lang/Float";
        objectArray[19] = "d|k^N\u0004osz\u0011\"\u0007aqx^\u000e";
        objectArray[20] = Boolean.TYPE;
        LogoutSpots.l[20] = "java/lang/Boolean";
        objectArray[21] = "\u00196!]@\u000e\u0007>;\u0012#\u001a\u0003";
        objectArray[22] = "P\u0017a\u0000\u0003IL\rc\\\u0019]\\\u000e(M\u001eNZKsZ\u0018PLKKO\u0005Tj\u0011oB\u0002";
        objectArray[23] = ">zPpJ\u001c\"`R,P\b2c\u0019=W\u001b4&D;L\u001d8fPpz\u0006>dR?V:4|C7V\u000e";
        objectArray[24] = "M\u0000[P/\u0016Q\u001aY\f5\u0002A\u0019\u0012\u001d1\nG\u001cHP<\u0013K\\I\u0017s\u0014K\u001cX\u0011*Mu\u001bR\u001a2\u0014a\u001dR\n8\rV:]\u00109\u000fG\u0000~\u001f.\u0006";
        objectArray[25] = "OM-\r@\u000bQE7B-\u0011I@>\u000f\u001a\u0017JB";
        objectArray[26] = "B3d\fJQ^)fPPEN*-ATMH/w\fYTDoqGV@H3-kjAC%fP]V\u001e\u0005";
        objectArray[27] = "\u001e(MI+\u0014\u001e(Z\u0015'\u001b\u0004cZ\u000b'\u000e\u0003\u0012\u000bSw";
        objectArray[28] = "k(\u000b;MEw2\tgWQg1BvSYa4\u0018;V]t6B\u04ab";
        objectArray[29] = "^\u00110\n\nb^\u0011'V\u0006mDZ'H\u0006xC+q\u0017U:";
        objectArray[30] = "6]y\tb\u001f(UcF/\u00052_z\u001a>\u000f2H!<%\u00079ia\u00018";
        objectArray[31] = "8\u001fZJu\u0005:\u0001\u0013)~\u001e%\u0004EWgX1>I\u0005|\u0001";
        objectArray[32] = "F\"'o)0D<n\f\"+[98r;mO";
        objectArray[33] = "\u001en\u0001\u001b\u0003t\u001en\u0016G\u000f{\u0004%\u0016Y\u000fn\u0003TD\u0003[*";
        objectArray[34] = "(O\u001a\u0012)-4U\u0018N39$VS_71\"S\t\u0012257QS\u0492";
        objectArray[35] = "A;moU>A;z3Y1[pz-Y$\\\u0001.t\u000f";
        objectArray[36] = "xoK >\u0013\rO@//\\lAK$+\u0006\u0018";
        objectArray[37] = "]r\u0004hw]V}\u0015'\u001f]Xr\u0006";
        objectArray[38] = "j;yn{Lj;n2wCppn,wVw\u0001<y%\u0012";
        objectArray[39] = "\bm\u0013SRV\bm\u0004\u000f^Y\u0012&\u0004\u0011^L\u0015WSL\u0007\u000b";
        objectArray[40] = Long.TYPE;
        LogoutSpots.l[40] = "java/lang/Long";
        objectArray[41] = "\u0016Ndp\u0018\\\nTf,\u0002H\u001aW-=\u0006@\u001cRwp\u000bY\u0010\u0012p'\u0019]\u001cQ-\u0018\u0005G\rO";
        objectArray[42] = "\b\u001a@W\u0004\u001a\u0016\u0012Z\u0018c\u001b\u0007\tWBE\u001d";
        objectArray[43] = "8\u0018\u0010\u0007ew1\u0016\u0013N&y.\u0003\u0015Eazu0\u001cDmH)\u0018\u001b@d}";
        objectArray[44] = "8h4:f)3g%u\u0005$&a";
        objectArray[45] = ")e\u0005c\u0003z5\u007f\u0007?\u0019n%|L.\u001df#y\u0016c\u0010\u007f/908\u0002g#e*,\u0012d\u0007G+";
        objectArray[46] = ":g\u0015TK\u0013&}\u0017\bQ\u00076~\\\u0019V\u00140;\u0001\u001fM\u0012<{\u0015T|\b x!\u001fM\u0012<{\u0015";
        objectArray[47] = "`0>nvAk?/!\u000bTy%-b";
        objectArray[48] = "(f\u001b\u000e6v4|\u0019R,b$\u007fRC(j\"z\b\u000e-n7xR\u0350";
        objectArray[49] = "O7\u0005l{VS-\u00070aBC.L!fQEk\u00176`OSk16{JN\"76`OS";
        objectArray[50] = "Pe8<4$L\u007f:`.0\\|qq*8Zy+<'!V9:d#?Kdq`#?[r-<\u0003'Zy+@#?[r- \u0002";
        objectArray[51] = "\u0005\u0003\\0S\u000b\u0019\u0019^lI\u001f\t\u001a\u0015}N\f\u000f_H{U\n\u0003\u001f\\0o\u000b\u0007\u0013^lr\u001b\u001e\u0005RpF";
        objectArray[52] = "\u0003\u0003k=\u0012x\u001f\u0019ia\bl\u000f\u001a\"p\fd\t\u001fx=\u0001}\u0005_K\u007f\u000fo\r\u001d\u007f";
        objectArray[53] = "\u0001\u0011?6r4\u0005\f?'o4F\u0003p0h(\u001c\f}ms?\u0002\u0000r7os'\u0007{&\u007f)Z)~-{\u0010\t\u00155\u0006r)\u001a\u001c";
        objectArray[54] = "+\r\u0002~E\u0016/\u0010\u0002oX\u0016l\u001fMx_\n6\u0010@%D\u001d(\u001cO\u007fXQ\r\u001bFnH\u000bp5CeL2#\t";
        objectArray[55] = "D6/}R\u0016D68!^\u0019^}8?^\fY\flg\t";
        objectArray[56] = "?_\t*P\u001c;B\t;M\u001cxMF,J\u0000\"BKqQ\u0017<ND+M[\u0019IM:]\u0001\u0005NS";
        objectArray[57] = "Kh}m;\u0002Ou}|&\u0002\fz2k!\u001eVu?6:\tHy0l&Em~9}6\u001fkh6j4\u001fMn";
        objectArray[58] = "xMk\u001c5PxM|@9_b\u0006|^9Jew-\u0007n\b";
        objectArray[59] = "P+M#h&L1O\u007fr2\\2\u0004nu!ZwDbn:Y0Iln:P7\u0004Cu'V?Cn{'V6DYc#Z";
        objectArray[60] = "\u001e\\n\r\u0003T\u0002FlQ\u0019@\u0012E'@\u001dH\u0014@}\r\u0018L\u0001B'\u026c";
        objectArray[61] = "Y@";
        objectArray[62] = "P\fqV0OL\u0016s\n*[\\\u00158\u001b.SZ\u0010bV#JVPs\u000e'TK\r8\u0016'NH\u0011d\u0013l\u007fI\u001bx\f\u0012V^\u0007s\n\u0001UQ\u0010s\u001b6SP\u0010";
        objectArray[63] = "\"\u001fK)\u007fk>\u0005Iue\u007f.\u0006\u0002daw(\u0003X)ln$CIqhp9\u001e\u0002ihj:\u0002^l#[;\bBs]r,\u0014IuNq#\u0003Idyw\"\u0003\bFnj$\u0002B";
        objectArray[64] = "!\u0007\nS\u000b\u0019=\u001d\b\u000f\u0011\r-\u001eC\u001e\u0015\u0005+\u001b\u0019S\u0018\u001c'[\u000b\u0018\u0018\u0018;\u0007\bS\u0014\u0003*\u0000\u0001\u0018W!!\u0011\u0018\u0011\u001c";
        objectArray[65] = "?G\u0013\u0005\u0005\u0003?G\u0004Y\t\f%\f\u0004G\t\u0019\"}V\u0019Q]";
        objectArray[66] = "\u0000CSu$\n\u001cYQ)>\u001e\fZ\u001a8:\u0016\n_@u7\u000f\u0006\u001fQ-3\u0011\u001bB\u001a,9\r\u0003U\u001a\u001e \u001a\u0001Eq5\"\u0016\u001bH";
        objectArray[67] = "wW\u0013\u0018UAi_\tW\u001dAsU\u0011\u0010\u0014Z3f\u0017\u001c\u001f]~W\u0011\u001c";
        objectArray[68] = "{|'gF\u0002RE;}D^HQ+~\u000fOOB-;RITD!{F\u0002sU<aHBG\u000b";
        objectArray[69] = "1\u000b!7\u0014r:\u00040xsp/\u000f03H";
        objectArray[70] = "+5\u000e0\u000fJ\u0002\f\u0012*\r\u0016\u0018\u0018\u0002)F\u0007\u001f\u000b\u0004l\u001b\u0001\u0004\r\b,\u000fJ#\u001c\u00156\u0001\n\u0017B";
        objectArray[71] = "r{\u0019\u007fg[onA]&Vwh";
        objectArray[72] = "-#\u0004E=o19\u0006\u0019'{!:M\b#s'?\u0017E\u0410";
        objectArray[73] = "8\"[\u0001\tQ$8Y]\u0013E4;\u0012L\u0017M2>H\u0001\u0012I'<\u0012\u0187";
        objectArray[74] = "\u001dqlV\u0018)\u0001kn\n\u0002=\u0011h%\u001b\u00065\u0017m\u007fV\u000b,\u001b-m\u001d\u000b(\u0007qnV\u00073\u0016vg\u001dD\u0011\u001dg~\u0014\u000f\u001f\u0013wn\u001f\u0005.\u000b";
        objectArray[75] = "3 \u001c7\u0015\u001e/:\u001ek\u000f\n?9Uz\u000b\u00029<\u000f7\u0006\u001b5|\b`\u0014\u001f9?UP!\u00029>\u001fK\u0002\f5!\u000fk\u001eO\u001d1\u0018|\u0014\u00183 ";
        objectArray[76] = "N\u0004'lAPP\f=#\tPJ\u0006%d\u0000K\n'8N\u0000KW\u0010<h\u001d";
        objectArray[77] = "\u0010myXb\u001e\fw{\u0004x\n\u001ct0\u0015|\u0002\u001aqjXq\u001b\u00161{\u0000u\u0005\u000bl0\u0004u\u0005\u001bzlXU\u001d\u001aqj$u\u0005\u001bzlET";
        objectArray[78] = "}?]H.w}?J\u0014\"xgtJ\n\"m`\u0005\u001dS{)";
        objectArray[79] = "=HH&e\u001f#@Ri\u0003\u000b$As&;";
        objectArray[80] = " G`\u001dM\u0006|A!H.U*Z\"DOX6\u007f3\\.\u0000}\u00039M\u0012BrXo-CT=W#JCP6E^";
        objectArray[81] = "Kp\u0016B\u001avOt\u001a\b*g\u001a\"&D@U\u001b2\u0001XLa\rNDRS1\u0018!\u0005^\u0010gGNA\bL~\r\"\u001e^F~v";
        objectArray[82] = "_~W(\u001dy\u0001b\u000fR\u001e.\u0007z\u0001\u0015\u000eGZ9UmY \u0012g\u000f;`{\u001a<\u0016/^%\u0006dl";
        objectArray[83] = "Md\\\tou\u0015>A\u0012\u001fsF)^\u001esA\u0014n\u0007I.\u0016\u00123\u000f\u001f'{Jn\u0007\t\u001f";
        objectArray[84] = "g#\u0001\u0007n#0!\u001e\u0011\u0012!Vt]\u001csgk)_\bo,";
        objectArray[85] = "nVEgS96\u000bMqk1:L\u0014f\u0007\u0003n\bN;km1\u0001\u00129\u00065l\t\u0004\u0001Rjn\u000fMf\u001a44Yt";
        objectArray[86] = "f\u001d\u001cw^R!\u0017ZfgZ1\u0012\u0002pg\u000bl\u001c\u0019k\u0017\f<L\u000e\u0016\\I>\u0002\u0002i^\u000e<\u000fc*VV,\u0006\u000fu\u0000\\,}";
        objectArray[87] = "\u0014U\u001c./\u0005GT[/MBF\u0015+%5YB \u0006%*FF\u0005b,'I@\u0014\u0005,#BRi]}3VIU\u000e|tW+";
        objectArray[88] = "|\u0004nY\u000bM~ClTj]*\u0001WZ\u0010S!\u0012SG\u0006N'}2L\u0000^&\u0001v\\\u0003\nGD2\u001fU\u000b \flE\u00032";
        objectArray[89] = "\r\u0005|\u0002TM\u0001\th\u0000(l(!^7s'\r\u0005|\u0002TM\u0001\th\u0000";
        objectArray[90] = "\f\u0007wRpP_\u00060S\u0012\u0003^GWTv\u0011^aFw\u0012SI\u0005h\u0006l\u0017L\u00033=";
        objectArray[91] = "\u0003+]\u0015W`U5\u0001_34R#[Idc\u000b~\u0007%\u0003?Q~[\u001fU!\r4";
        objectArray[92] = "\u0011o\u000bg2\bFm\u0014qN\u001e hU=tL\u001akQ:'wI:R;uMJ>UhN";
        objectArray[93] = "7F#\u001d!$o\u001b+\u000b\u0019,c\\r\u001cu\u001e7\u0018)B\u0019p0\u0019-B~8nC{{ w7\u001f+\u001ch)mI\u0012B'p1\u0019u\ny*g +\u001d(/6Ms@ 9\u000e";
        objectArray[94] = "ZbG\u0003uQJl@\f\u001eQQ5\u001a\u000fw]h;\u001a\u001fs;[8\u000e\tc\\[<\u0005\u001b\u001e";
        objectArray[95] = "x\t05eN T8#]M \u0002e?\n\u001azR8Sd\u001dxP84,C\"\u0006";
        objectArray[96] = "\u0010F\u000bUWBGD\u0014C+\u02ae!GTZ@CNB\nL\u0013";
        objectArray[97] = "p\fr\u0017\u001c\"rKp\u001a}11\u001co3\u0001'*\u0013\u007fhC7!\u0019q\u0014\u0007'\"M\u0010QCdtLw\u0019\u001d>\"u)VDbr\u0012a\b\u001e4KJjV\u001cf5\u000eoPG]rK)WD::\u0015s\u0001}";
        objectArray[98] = "XT$\"].\u0004Rew>xRUW{Uv5\u0016uuAhNO!,Nh5\u0013+tNmYL}~N\u0016";
        objectArray[99] = "\u001bx\u000b\u0011P\u0019\\rM\u0000i\u0016GttLX\u001dQc\u0018\u0013\u000e\u0017Q\u0018";
        objectArray[100] = "s[<*1\u001b+X$}ZG\u0013_)'6\no\u001b9$bk-\u000b)!;\u0017i\u001b*uZ";
        objectArray[101] = "^\u0007\u0006\u000b(t\t\u0005\u0019\u001dT\u0234o\u0006Y\u0004?u\u0000\u0003\u0007\u0012l";
        objectArray[102] = "_K\u007f}mM\u001c\u0016y|3,\tFcC9P\u001cJo],E\rH\u001f?1EXEc9l^\u0003\u0010\u001f";
        objectArray[103] = "<3J\"xz0?^ \u0004w$<S=mt^oHee+ +Mc>\u0010";
        objectArray[104] = "O%\u000f#J#_+\b,!7JqK/f'#x\\2J4DxX9XIO%\u000f#J#_+\b,!";
        objectArray[105] = "\u000eg~\u001az+Yea\f\u0006\u0187?{b\u001378\u00054~\u0018a";
        objectArray[106] = "&\u001e?quY'\u001d,mMW=K9D*KG\u001bx7r\u0002 S&m$;~\u001c\u007f1t\\6B%gM\u0002y\u001by7*J'A/\u000et\u0005~\u001d\u007fi<[$KF7s\u0002x\u001b!\u007f-X.\"\u007f0t\u0004~E7n.RGO,~&F O(u4;*H6e0\\*L=wM\u0004=\u001c'53@8\u001a|\u000eq\n!R=b.\\+RF";
        objectArray[107] = "mj>?De:h!)8\u0208\\;g'Wx`hf`V";
        objectArray[108] = "b\u0014n\u001b\f8i]7Lr\u0003Gh\u001ac)\u000bMk\u0018n)Fb\u0014n\u001b\f8i]7L";
        objectArray[109] = "g\u001f6\u001f\u0002Rd\u001cz\u001dF61L8:\u0012J?F\"s@\u0006c[!LC_1O's";
        objectArray[110] = "b$v\f\n\u0018?&b\u0010A%<wi\u0000ZYaYl\u000b^h=aq\u001cjH'\u001d2V\t\u0019\"$3UL];\u001d";
        objectArray[111] = "!/\u0007D(Yyu\u001a_X_*b\u0005S4mx%^\bXF;n]QfA\u007f\"\u001f4";
        objectArray[112] = "m\u0014\fdw\u0011,J\nfgw;A\u000b_i\u0011;r\u001e\u007fs\u001aTW\u001b*i\u0012?B\u001c kw";
        objectArray[113] = "q)[O$\tw(\u001a^X\u043e\u0016q\u0011L(Gu)KQ3";
        objectArray[114] = "\\f\u0019K</\u0018v\u001a\u001f]=\u0005v\u0016N!S\\f\u0019K</\u0018v\u001a\u001f]+\u0002q\u001eW:.\u000fvI'c9\b`\u0012[')\u000b4s";
        objectArray[115] = "fc\u0002j4'si\u0005/\frre\u0005p`@%&T'7\u0017|{\u0001*wqm\"\u0019~\f";
        objectArray[116] = "7J\tr(`3@Y\u007fn\u0003\u03c6'\u0000tahwD\u0004~1e1";
        objectArray[117] = "se\u0001\u0004\u0004\u0019tuW\n\b|2z\u0011z_Lu`\rF\u001dC.6mDQC-gQ\u0006^\u0018{\u0007SJ^\u001b*;\u0011E\u0005MJ";
        objectArray[118] = "Lqc\t\u001e(\u001bql\u0012\u0007Z\u0010-\u007f\u0018\u00106\"}?GHZL|d\u001a\u00135\u0004x9A\u0013Z";
        objectArray[119] = "X\u0018^<#+P_^cGmZZk1;o\\R.=}eYF\u00105:e\u0006\"";
        objectArray[120] = "x\u0018;\"/c;\u0018,vM}n\u0005\u001a26nd\u001c\u001f(+nY\u00147# hn\u0003Qt4p|\u0018.vsrqy";
        objectArray[121] = "& \u000e5(2f1JcM171J^sge&Vb1h>p6";
        objectArray[122] = "8if1)%>h' U\u0361_+a m~a,%l/";
        objectArray[123] = "^6pdf(\r77e\u0004o\fvRkiq\fQ\u007fmo\u0014\f`~`ys\fdur\u0004+]tai8x\\3`\u000b";
        objectArray[124] = "Gqaw3\u001e\u0003:zydo\u0004,twy\u0013\u0013;@{~\u0013\u001f'tm\u0002V\u00158$xm\u0017\u0019{r'\u0002SO'kmn\f\u0019-k\u0016";
        objectArray[125] = "yS\u001dQcO9BY\u0007\u0006JlIcWvV\u0005_OJmWb_KA\u007f*";
        objectArray[126] = "P!Wj<6\u0007#H|@\u0511a \be+7\u000e%Vsx";
        objectArray[127] = "bA\u0011hU\u000b5C\u000e~)7S\u0010HpF\u0016oCI7G";
        objectArray[128] = "~\u001f~K\u0016\u001b;\u001et\u0012iEm\u0006U\u001e\u000fFm\u0000b\tRf\u0000\u001b3\n\u0016\u0012b\u001a0\u0019\n*";
        objectArray[129] = "G;m>_-\u001ffe(g.\u001f0840yE`dX^~Gbe?\u0016 \u001d4";
        objectArray[130] = "_v.1y ^x.5$_<W\fP~3\b{~/\u007f=\b\u007f#";
        objectArray[131] = "+/W\u0005\u0005\u0015h/@Qg\u000b=2c\u0001\u0001\u00054*T&\u0000\u0002,\u0014P\u000e\u000b\t*#Gh\\\u001d21\\\u0017^Z0<=";
        objectArray[132] = "O\u001cK`pf]\fWk\u001f)^\u0005WfX97\nJh\u007f.\f\rUmaWO\u001cK`pf]\fWk\u001f";
        objectArray[133] = "@~T#D}K7\rt:\u007fC\u0003\u0005|G\u007fI=daV2C#\u000ftQ8AF\u001fv\u000bdA-\nq\u0001f$";
        objectArray[134] = "5\u0001d rR4\u0002w<JZ9R|9J\t5T#16\u000fhOxdJ\fe[m$&S3Qm_";
        objectArray[135] = "lo\u0019y\u0019%;m\u0006oe\u00aa]s\u0005pT6g<\u0019{\u0002";
        objectArray[136] = "ge\u0019E\u0017$:g\rY\\\u0019=1\u0015\u007fAe^e_\u001c\u0010`gd\\YTy^";
        objectArray[137] = "h+K\u0001(r-*AXW,{2`T1/{4WCm\u000f\u0016tZF6zt3P\u0000'C";
        objectArray[138] = "Xu8jm\u0019\u000fw'|\u0011\u0257itgez\u0018\u0006q9s)";
        objectArray[139] = "\b>UqZ(L.V%;9O)Vy@T\bd\u0000z[hJk[,;9\\$T`\\9X/F\u001d";
        objectArray[140] = "/)a[lU,p3Ojjqc0@o\u0003r\u0019c[7\u000b-g'^1P\u0016";
        objectArray[141] = ".\u0019wyTm:Ss+*,_\u001dvzFa#Yfy\u0012\u0000aIv|K|%Yu(*";
        objectArray[142] = "pL\u00110\u0018O'N\u000e&d\u047fAP\r9U\\{\u001f\u00112\u0003";
        objectArray[143] = "\b97Qq^L)4\u0005\u0010B_(=vwN[SbG.C\r-&B(\u00186";
        objectArray[144] = "'#O;=5b\"EbBj> BxB\u007f8,Sa3<8;\u0007\u0003";
        objectArray[145] = "M\u007fCEci\u001a}\\S\u001f\u016b|~\u001cJth\u0013{B\\'";
        objectArray[146] = "Fj\u0005H.[Gi\u0016T\u0016TA:|\u000b'_W-\u0010TqUWV";
        objectArray[147] = "*%U\u000b0@w'A\u0017{}iqM\ru\u0010W{N\u0005\u000bC##O\n7\u0001,x\u0019jp\u0011\"{M\u0001e\u0016(y(";
        objectArray[148] = ">\u0005d\u007f6Fh\u001fse+?y\u0006ra+xio)fx^<\u0011mc~\u0005\u0007V|n%O~\u0000fy?R\u0007";
        objectArray[149] = "*,OYmY.(C\u0013]NznzK9\\z\u0012\u001a\u0012bFw.X\u001d9\u0010\u0017";
        objectArray[150] = "j?Ui\rU69\u0014<n\u0017j!\f'\u0003m9tT>\u000eQ{{\u000fhnS7{\f9R\u00118 ZY";
        objectArray[151] = "i#30L45%re/g`5dz/05>}{Coc4}\u0000";
        objectArray[152] = "Z\u00164\u0001q\u001c]JhC\f\u0016R\u001d`U[A\r@;9f\u0012N\u001f9\b3\u001eH\u001b";
        objectArray[153] = "\u007f\u0012<\nsZi\u001c\u007f^L\u03f1\u0015Ug\u0006*^x\r:\u000e<f~\fbW5]y\u0013gIL";
        objectArray[154] = "\u0017s_\u0019B\u001b@q@\u000f>\u04f7&pAA\u000e\u0007\u001e,G\u0000[";
        objectArray[155] = "Ii\u0000\u001f+hK)\u0014\u0007T,@j\n\u0013To\u0019.SF3'Gt\u0005\u007fk,\u0019vW\u0001/)\u001f-lFjo\u0018.\u000b\u000e45N\u0017";
        objectArray[156] = "r\u0005\u000emH<%\u0007\u0011{4\u00afC\u0004Qb_=,\u0001\u000ft\f";
        objectArray[157] = "\u0006w\n\u0018j\u0010\u0002}Z\u0015,s\u01a3\u001a\u0003\u001eiH\u0007f^\u0002|\u0018G\u001a";
        objectArray[158] = ")ko2\u0006\u0000j6i3Xa\u007ffs\u0013V\u0007|fu$Aaq7v6\u0003\u0003p4e*;";
        objectArray[159] = "^p\u0019Q\u001b\t\tr\u0006Gg\u04c9oqF^\f\b\u0000t\u0018H_";
        objectArray[160] = ";V[}EcgP\u001a(&%?I\u0018 ][7\u0015\\pM?9K\u000b?&";
        objectArray[161] = "\tuF<'wQ(N*\u001ftQ~\u00136H#\u000b.MZ&$\t,N=nzSz";
        objectArray[162] = "*\b~,j\u007f+\u000bm0Re1Se>9a\u0017S\\8(p&R\u0007j4,-\fj2i$;4ej/\u007f.\n`k2bK";
        objectArray[163] = "(4=\u00072\u007f\u007f6\"\u0011N\u0192\u0019k6\u0004(|f<4\u001b>";
        objectArray[164] = "+Q\u0001% S|S\u001e3\\\u0352\u001aP^*7RuU\u0000<d";
        objectArray[165] = "\u001d\u00060k~=H\n6oCi\u001a\u0010-c/[MS|4x\f\u0014\u000e)98j\u0005W1mC";
        objectArray[166] = "Na>B{\u001d\u0019c!T\u0007\u0516\u007f`aMl\u001c\u0010e?[?";
        objectArray[167] = "\u0002&W\u000fK\u0007\naWP/B\fuC\u0006/R\u0007\u007fG\u0012\u0014U\u0018zYkDY\u0004|^PCF\u0001b'\u000eM_\\{\u001d\u0002CW\u001f\u001c";
        objectArray[168] = "n\u0019Cu\u0007 o\u001a\u00061\u001e\u0019-O\u001e.\u0000t\u0016L{p\u0017z'\u001c\u00024\u0012|8K{$\u0014i<_\u001c$\u0010b.\"";
        objectArray[169] = "Zv\u0017`u^R1\u0017?\u0011\u001cE%\u0001\u007fu\tC!goq\u0003_5\\hn\u0006AL\fdr\u0000Fw\u000b{w\u001e?)\u0005b*\u0007\u0005%\u000bji`";
        objectArray[170] = "Q5\u0001\u001aF\u001e\to\u001c\u00016\u0018Zx\u0003\rZ*\t<XP6\u0016Wg\u0003\u0013\r\u0011Hb\u001dj";
        objectArray[171] = "r)\u0018q8\bw(\u0005l]Xq}\u0001\u007f\n\u000f+,^\u00136Vsp\u001c(1Ivn";
        objectArray[172] = "\u000ex\bbfqSz\u001c~-LO<\t\u0003c|\b&\u0015?!sSpux1}P$\u001em6wRA\u000eol+R*\u001bhf)7";
        objectArray[173] = "\u00184QRdR\u001fh\r\u0010\u0019X\u0010?\u0005\u0006N\u000fNmZj~F\u0018>Q\u0015uJ\u000fi";
        objectArray[174] = "L[50dgD\u001c5o\u0000!T\u001a%\u0011i%S\u00005TecY\u0005!jm$YZE";
        objectArray[175] = "\u0018cG\u0011[$\ns[\u001a4{\u0004yO\u0006j|\u0004cKz_u\u0003~_AXj\u0006`&";
        objectArray[176] = "\u001c\u0006#l\u0012V\u0017\n4;\"L\u0016\n*gN~BGv9\u0012)\u0001L#8GK\u0005\f0e\"";
        objectArray[177] = "g\u0019\\a;xb\u0018A|^(dMEo\t\u007f>\u001c\u001b\u00035&f@X829c^";
        objectArray[178] = "TA\u0014F\fd\u001cEI\u001d\f\u000b\u0002\u0010\u000f\u007f\u0014q\f\u001b\u001c$Va\u0007\u0011\u0012X\u0012q\u0004Es";
        objectArray[179] = "v\u0006}^\u001bLp\u0007<Og\u03f3\u0011Cj\u000e\u0000\u0017zVm\u0004\u0002";
        objectArray[180] = "- Y-bNkx\u001e-r\"{|_\u0019{^umRT$\u0013t`J&s\u0013{{ST";
        objectArray[181] = "f&$\u000f\u001e#`'e\u001eb\u03ef\u0001!9_\u0004%lydW\u0012";
        objectArray[182] = "\u0002Uhp\u0000P\u0005\t42}Z\n^<$*\rT\tdHD\u000e\u0010\b;t\u001eN\u0010\f\"";
        objectArray[183] = "\u0005%\r\u001dD2\u0004&HY]\u000b]bX[Tw[d5\u0018\u00015\u0002cVAPo\u0006\"5";
        objectArray[184] = "zMiGk(}\t%\u0005\u000epoTt\u007f0|l]x\u0003tlo\t\u0019";
        objectArray[185] = "t^&\u001fHI,\u0004;\u00048Gk\u0012-\u000bC*,_{\bX\u0016nP ^8Gx\u001f/\u0012_G|\u0014=o";
        objectArray[186] = " \u0014Lh1[!\u0002\\i@]4\u0015 n~\u0001b\\G& [4e\u0019iy\u0007d\u0002Q7#Q]\\\u001en\u007f\u0001:\u0014@4)8";
        objectArray[187] = "Z2|\u0011\u0013gTl+^xbGg?E\u0004dA\n9M@h^oy\\\u0004>;";
        objectArray[188] = "\nF=>ujR\u001c %\u0005l\u0001\u000b?)i^QK`q\u00050P\u0010=*jxTMf*\u0005";
        objectArray[189] = "ToF(}kS?_qhW,\u0014kS\u001anP1\u0019s&i\u0000(@f";
        objectArray[190] = "]{];EnY;Nf iJ=TdL[\u0018x\r>\u001e\f\u001e'\u0005e\u0018aFz\rs ";
        objectArray[191] = "\u001e\u000f_\u0019\u0014fYX\fE\u0018\\},t40\u0006'X\\\u0015\u001c5\u001d\u001f\u000bF@9";
        objectArray[192] = "\u0017F|kzRJZi;:.TFi19RCQH1/JB+8`}IN\u0017zo&\u001f.\u0015l:.ORQ|9z.\u0017D?-sOJ\u0013o7+.\u0012\u001a` 9BMLj B";
        objectArray[193] = "iwWI:k5q\u0016\u001cY+ypiGilclU\u0005f75\fWIf4d0\u0015F=b\u00042YF>38pV\u001dhS";
        objectArray[194] = "'][v%Lp_D`Y\u04a8\u0016L_ygY(\f\u000f}'";
        objectArray[195] = "{<V+[\u0013|e\u0002+6Cy#BzPTX8]zsI`=Yl6Shh_r]Fob]\u0017";
        objectArray[196] = "40\u0001AA<0p\u001aX\u0015X\u0136\r@\u0019\u0014gm5@^\u0006$2";
        objectArray[197] = ")b\u000f@\u00134(l\u000fDNKON }`K)b\u000f@\u00134(l\u000fDN";
        objectArray[198] = "*q01eM?l,a\u0017\u053fZ??2{\u0011&{/1/p";
        objectArray[199] = "2M8\u0007rM1Nt\u00056)d\u001e6-`Lfst\u0001cEj\u000f0\u0011`\u0011\u000b";
        objectArray[200] = "\u0010'e\\z$Tl~R-URzyQ\r2Uvq\\ <Uvx[Kl\u0014t#ZwkDmzOKkC}s\\7/S~'=t/\u0017v$C0*\u0011-\u001f\u0001z3Yls^,9Y\u0017";
        objectArray[201] = "V)^\\].\u000esCG-(]d\\KA\u001a\u000f#\u0005\u001c\u0016MIb[Q\u0015}\\h\\\u0014-";
        objectArray[202] = "2\u0014Q}$}}VCt]b-Xtw!w!Tjb4f#$T$-i$\u001a\\c-6@";
        objectArray[203] = "V\u0015M\\grW\u0016^@_kZUpB9}hHX_?\u0010\\IWC&+[VR]_,\u0006ODX3sPED#";
        objectArray[204] = "H@hH^L\u0001\u001f>X_=\u0014\u0013\u0003O@\rI\u0005gH\u001cQ\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[205] = "l\u000e}m,*#LodU5sBRt<\"~_vuUa._gs%f~\u000fp\u000e";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = LogoutSpots.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                LogoutSpots.k[n] = clazz = Class.forName(LogoutSpots.l[n]);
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
        Field field = LogoutSpots.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = LogoutSpots.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = LogoutSpots.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = LogoutSpots.l[n];
            int n2 = string.indexOf(8);
            Class clazz = LogoutSpots.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LogoutSpots.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LogoutSpots.o(clazz3, string2, clazz2)) != null) {
                    LogoutSpots.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LogoutSpots.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LogoutSpots.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LogoutSpots.D(632530447201197L, 0L);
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
        Method method = LogoutSpots.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = LogoutSpots.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = LogoutSpots.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = LogoutSpots.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = LogoutSpots.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LogoutSpots.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LogoutSpots.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        LogoutSpots.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LogoutSpots.D(632530447201197L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LogoutSpots.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LogoutSpots.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LogoutSpots.D(632530447201197L, 0L);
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
            if (c == '\u00c9' || c == 'l' || c == 'p' || c == 'f') {
                field = LogoutSpots.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = LogoutSpots.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ca' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = LogoutSpots.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/LogoutSpots" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(LogoutSpots.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LogoutSpots.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(LogoutSpots.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

