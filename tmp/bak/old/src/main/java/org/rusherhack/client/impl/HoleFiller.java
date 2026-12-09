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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import org.rusherhack.client.B;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$194;
import org.rusherhack.client.impl.Rusherhack$247;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.invoke34;
import org.rusherhack.client.impl.invoke43;
import org.rusherhack.client.impl.invoke64;
import org.rusherhack.client.impl.string81;
import org.rusherhack.client.decrypt8;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class HoleFiller
extends ToggleableModule {
    private final BooleanSetting field244;
    private final EnumSetting<Rusherhack$194> string6;
    private class_3965 method58;
    private final BooleanSetting M;
    private final BooleanSetting field286;
    private final NumberSetting<Integer> invoke93;
    private final BooleanSetting field516;
    private final ColorSetting field407;
    private final NumberSetting<Float> string144;
    private final BooleanSetting string50;
    private final NumberSetting<Float> string146;
    private final NumberSetting<Float> string67;
    private final BooleanSetting field478;
    private final Timer field210;
    private List<class_2338> field387;
    private final BooleanSetting field242;
    private class_2338 string113;
    private final NumberSetting<Float> method45;
    private final BooleanSetting X;
    private final BooleanSetting invoke47;
    private final EnumSetting<Rusherhack$247> g;
    private int field540;
    private final NumberSetting<Float> field61;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    public void field239(EventUpdate object) {
        Object object2;
        CallSite callSite;
        long l;
        block89: {
            Boolean bl;
            block87: {
                int[] nArray;
                block88: {
                    CallSite callSite2;
                    block82: {
                        block83: {
                            Object object3;
                            block86: {
                                Object object4;
                                block84: {
                                    block85: {
                                        Object object5;
                                        block81: {
                                            Object object6;
                                            block79: {
                                                Object object7;
                                                block78: {
                                                    block77: {
                                                        block76: {
                                                            block73: {
                                                                block74: {
                                                                    Object object8;
                                                                    block75: {
                                                                        block70: {
                                                                            block71: {
                                                                                Object object9;
                                                                                block72: {
                                                                                    l = a ^ 0x380BBE47272CL;
                                                                                    nArray = invoke34.field156();
                                                                                    HoleFiller module_2B0DD0 = object10;
                                                                                    Object object10 = object;
                                                                                    object = module_2B0DD0;
                                                                                    boolean bl2 = 2 ^ 3;
                                                                                    object7 = callSite = HoleFiller.e("\u00ef", (Object)HoleFiller.e("H", (long)-1354866647490748684L, (long)l), (boolean)bl2, (boolean)bl2, (long)-1351176468867872541L, (long)l);
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    if (nArray != null) break block70;
                                                                                                    if (object7 >= 36) break block71;
                                                                                                }
                                                                                                catch (class_151 class_1512) {
                                                                                                    throw HoleFiller.e("\u00ef", (Object)class_1512, (long)-1351430635925802883L, (long)l);
                                                                                                }
                                                                                                object9 = object;
                                                                                                if (nArray != null) break block72;
                                                                                            }
                                                                                            catch (class_151 class_1513) {
                                                                                                throw HoleFiller.e("\u00ef", (Object)class_1513, (long)-1351430635925802883L, (long)l);
                                                                                            }
                                                                                            if (((Setting)((Object)HoleFiller.e("X", (Object)object9, (long)-1353286051684489497L, (long)l))).getValue() != invoke64.MACRO) return;
                                                                                        }
                                                                                        catch (class_151 class_1514) {
                                                                                            throw HoleFiller.e("\u00ef", (Object)class_1514, (long)-1351430635925802883L, (long)l);
                                                                                        }
                                                                                        Object object9 = object;
                                                                                        object9 = object9;
                                                                                        long unused0 = 0x7725AFBD55242B5BL ^ l;
                                                                                        ((Module)object11).sendNotification(NotificationType.ERROR, (String)((Object)((NotificationType)((Object)decrypt8.string74("<enc:2558c3fb>")))));
                                                                                    }
                                                                                    catch (class_151 class_1515) {
                                                                                        throw HoleFiller.e("\u00ef", (Object)class_1515, (long)-1351430635925802883L, (long)l);
                                                                                    }
                                                                                }
                                                                                ((ToggleableModule)object9).toggle();
                                                                                return;
                                                                            }
                                                                            object7 = (Boolean)((Setting)((Object)HoleFiller.e("X", (Object)object, (long)-1366904733265385579L, (long)l))).getValue();
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        if (nArray != null) break block73;
                                                                                                        if (object7 != false) break block74;
                                                                                                    }
                                                                                                    catch (class_151 class_1516) {
                                                                                                        throw HoleFiller.e("\u00ef", (Object)class_1516, (long)-1351430635925802883L, (long)l);
                                                                                                    }
                                                                                                    object7 = callSite;
                                                                                                    if (nArray != null) break block73;
                                                                                                }
                                                                                                catch (class_151 class_1517) {
                                                                                                    throw HoleFiller.e("\u00ef", (Object)class_1517, (long)-1351430635925802883L, (long)l);
                                                                                                }
                                                                                                if (object7 == InventoryUtils.getSelectedHotbarSlot() + 36) break block74;
                                                                                            }
                                                                                            catch (class_151 class_1518) {
                                                                                                throw HoleFiller.e("\u00ef", (Object)class_1518, (long)-1351430635925802883L, (long)l);
                                                                                            }
                                                                                            object7 = callSite;
                                                                                            if (nArray != null) break block73;
                                                                                        }
                                                                                        catch (class_151 class_1519) {
                                                                                            throw HoleFiller.e("\u00ef", (Object)class_1519, (long)-1351430635925802883L, (long)l);
                                                                                        }
                                                                                        if (object7 == 45) break block74;
                                                                                    }
                                                                                    catch (class_151 class_15110) {
                                                                                        throw HoleFiller.e("\u00ef", (Object)class_15110, (long)-1351430635925802883L, (long)l);
                                                                                    }
                                                                                    object8 = object;
                                                                                    if (nArray != null) break block75;
                                                                                }
                                                                                catch (class_151 class_15111) {
                                                                                    throw HoleFiller.e("\u00ef", (Object)class_15111, (long)-1351430635925802883L, (long)l);
                                                                                }
                                                                                if (((Setting)((Object)HoleFiller.e("X", (Object)object8, (long)-1353286051684489497L, (long)l))).getValue() != invoke64.MACRO) return;
                                                                            }
                                                                            catch (class_151 class_15112) {
                                                                                throw HoleFiller.e("\u00ef", (Object)class_15112, (long)-1351430635925802883L, (long)l);
                                                                            }
                                                                            Object object8 = object;
                                                                            object8 = object8;
                                                                            long unused1 = 0xCB520A15B1FD62FL ^ l;
                                                                            ((Module)object12).sendNotification(NotificationType.ERROR, (String)((Object)((NotificationType)((Object)decrypt8.string74("<enc:1efb1a38>")))));
                                                                        }
                                                                        catch (class_151 class_15113) {
                                                                            throw HoleFiller.e("\u00ef", (Object)class_15113, (long)-1351430635925802883L, (long)l);
                                                                        }
                                                                    }
                                                                    ((ToggleableModule)object8).toggle();
                                                                    return;
                                                                }
                                                                Object object13 = object;
                                                                HoleFiller.e("\u00e3", (Object)object13, (List)((Object)HoleFiller.e("\u00fa", (Object)object13, (long)-1351740998605865510L, (long)l)), (long)-1351577865658903464L, (long)l);
                                                                HoleFiller.e("\u00e3", (Object)object, null, (long)-1351546783111358168L, (long)l);
                                                                object7 = HoleFiller.e("\u00fa", (Object)invoke34.field318, (long)-1353886085153438180L, (long)l);
                                                            }
                                                            try {
                                                                try {
                                                                    if (nArray != null) break block76;
                                                                    if (object7 != false) return;
                                                                }
                                                                catch (class_151 class_15114) {
                                                                    throw HoleFiller.e("\u00ef", (Object)class_15114, (long)-1351430635925802883L, (long)l);
                                                                }
                                                                object7 = HoleFiller.e("\u00fa", (Object)HoleFiller.e("H", (long)-1368891916020261168L, (long)l), (long)-1355300285432669910L, (long)l);
                                                            }
                                                            catch (class_151 class_15115) {
                                                                throw HoleFiller.e("\u00ef", (Object)class_15115, (long)-1351430635925802883L, (long)l);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (nArray != null) break block77;
                                                                if (object7 != false) return;
                                                            }
                                                            catch (class_151 class_15116) {
                                                                throw HoleFiller.e("\u00ef", (Object)class_15116, (long)-1351430635925802883L, (long)l);
                                                            }
                                                            object7 = HoleFiller.e("\u00fa", (Object)invoke43.field70, (long)-1367110653272192592L, (long)l);
                                                        }
                                                        catch (class_151 class_15117) {
                                                            throw HoleFiller.e("\u00ef", (Object)class_15117, (long)-1351430635925802883L, (long)l);
                                                        }
                                                    }
                                                    try {
                                                        if (nArray != null) break block78;
                                                        if (object7 != false) {
                                                            return;
                                                        }
                                                    }
                                                    catch (class_151 class_15118) {
                                                        throw HoleFiller.e("\u00ef", (Object)class_15118, (long)-1351430635925802883L, (long)l);
                                                    }
                                                    try {
                                                        object6 = object;
                                                        if (nArray != null) break block79;
                                                        object7 = (Boolean)((Setting)((Object)HoleFiller.e("X", (Object)object6, (long)-1367036910379295165L, (long)l))).getValue();
                                                    }
                                                    catch (class_151 class_15119) {
                                                        throw HoleFiller.e("\u00ef", (Object)class_15119, (long)-1351430635925802883L, (long)l);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (object7 != false) {
                                                            if (PlayerUtils.getInput().hasHorizontalInput()) {
                                                                return;
                                                            }
                                                        }
                                                    }
                                                    catch (class_151 class_15120) {
                                                        throw HoleFiller.e("\u00ef", (Object)class_15120, (long)-1351430635925802883L, (long)l);
                                                    }
                                                }
                                                catch (class_151 class_15121) {
                                                    throw HoleFiller.e("\u00ef", (Object)class_15121, (long)-1351430635925802883L, (long)l);
                                                }
                                                object6 = object;
                                            }
                                            Iterator iterator = HoleFiller.e("X", (Object)object6, (long)-1351577865658903464L, (long)l).iterator();
                                            while (iterator.hasNext()) {
                                                class_2338 class_23382 = (class_2338)iterator.next();
                                                Object object14 = object;
                                                HoleFiller.e("\u00e3", (Object)object14, (class_3965)((Object)HoleFiller.e("\u00ef", (Object)class_23382, (boolean)((Boolean)((Setting)((Object)HoleFiller.e("X", (Object)object14, (long)-1354051117947089210L, (long)l))).getValue()), (double)((Float)((Setting)((Object)HoleFiller.e("X", (Object)object, (long)-1368650912121677094L, (long)l))).getValue()).floatValue(), (double)((Float)((Setting)((Object)HoleFiller.e("X", (Object)object, (long)-1368443127911153209L, (long)l))).getValue()).floatValue(), (long)-1366701920529374207L, (long)l)), (long)-1351546783111358168L, (long)l);
                                                object5 = object;
                                                while (HoleFiller.e("X", (Object)object5, (long)-1351546783111358168L, (long)l) != null) {
                                                    Object object5 = object;
                                                    object5 = object5;
                                                    HoleFiller.e("\u00e3", (Object)object15, (class_2338)class_23382, (long)-1352027862920225697L, (long)l);
                                                    if (nArray != null) continue;
                                                    break block81;
                                                }
                                            }
                                            object5 = object;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                callSite2 = HoleFiller.e("X", (Object)object5, (long)-1351546783111358168L, (long)l);
                                                                if (nArray != null) break block82;
                                                                if (callSite2 != null) break block83;
                                                            }
                                                            catch (class_151 class_15122) {
                                                                throw HoleFiller.e("\u00ef", (Object)class_15122, (long)-1351430635925802883L, (long)l);
                                                            }
                                                            object4 = (Boolean)((Setting)((Object)HoleFiller.e("X", (Object)object, (long)-1352180970838908711L, (long)l))).getValue();
                                                            if (nArray != null) break block84;
                                                        }
                                                        catch (class_151 class_15123) {
                                                            throw HoleFiller.e("\u00ef", (Object)class_15123, (long)-1351430635925802883L, (long)l);
                                                        }
                                                        if (!((Boolean)object4).booleanValue()) break block85;
                                                    }
                                                    catch (class_151 class_15124) {
                                                        throw HoleFiller.e("\u00ef", (Object)class_15124, (long)-1351430635925802883L, (long)l);
                                                    }
                                                    object4 = object;
                                                    if (nArray != null) break block84;
                                                }
                                                catch (class_151 class_15125) {
                                                    throw HoleFiller.e("\u00ef", (Object)class_15125, (long)-1351430635925802883L, (long)l);
                                                }
                                                if (HoleFiller.e("X", (Object)object4, (long)-1368282378268996263L, (long)l) == -1) break block85;
                                            }
                                            catch (class_151 class_15126) {
                                                throw HoleFiller.e("\u00ef", (Object)class_15126, (long)-1351430635925802883L, (long)l);
                                            }
                                            Object object16 = object;
                                            InventoryUtils.setHotbarSlot((int)HoleFiller.e("X", (Object)object16, (long)-1368282378268996263L, (long)l));
                                            HoleFiller.e("\u00e3", (Object)object16, (int)-1, (long)-1368282378268996263L, (long)l);
                                        }
                                        catch (class_151 class_15127) {
                                            throw HoleFiller.e("\u00ef", (Object)class_15127, (long)-1351430635925802883L, (long)l);
                                        }
                                    }
                                    try {
                                        object3 = object;
                                        if (nArray != null) break block86;
                                        object4 = ((Setting)((Object)HoleFiller.e("X", (Object)object3, (long)-1353286051684489497L, (long)l))).getValue();
                                    }
                                    catch (class_151 class_15128) {
                                        throw HoleFiller.e("\u00ef", (Object)class_15128, (long)-1351430635925802883L, (long)l);
                                    }
                                }
                                try {
                                    if (object4 == invoke64.MACRO) {
                                        ((ToggleableModule)object).toggle();
                                    }
                                }
                                catch (class_151 class_15129) {
                                    throw HoleFiller.e("\u00ef", (Object)class_15129, (long)-1351430635925802883L, (long)l);
                                }
                                object3 = object;
                            }
                            HoleFiller.e("\u00e3", (Object)object3, null, (long)-1352027862920225697L, (long)l);
                            return;
                        }
                        callSite2 = ((Setting)((Object)HoleFiller.e("X", (Object)object, (long)-1369094138708410440L, (long)l))).getValue();
                    }
                    try {
                        try {
                            bl = (Boolean)((Object)callSite2);
                            if (nArray != null) break block87;
                            if (!bl.booleanValue()) break block88;
                        }
                        catch (class_151 class_15130) {
                            throw HoleFiller.e("\u00ef", (Object)class_15130, (long)-1351430635925802883L, (long)l);
                        }
                        Object object17 = object;
                        RusherHackAPI.getRotationManager().updateRotation((class_3965)((Object)HoleFiller.e("X", (Object)object17, (long)-1351546783111358168L, (long)l)), (float)((class_3965)((Float)((Setting)((Object)HoleFiller.e("X", (Object)object17, (long)-1368016245297240832L, (long)l))).getValue()).floatValue()));
                    }
                    catch (class_151 class_15131) {
                        throw HoleFiller.e("\u00ef", (Object)class_15131, (long)-1351430635925802883L, (long)l);
                    }
                }
                try {
                    object2 = object;
                    if (nArray != null) break block89;
                    bl = ((Setting)((Object)HoleFiller.e("X", (Object)object2, (long)-1366638573288174531L, (long)l))).getValue();
                }
                catch (class_151 class_15132) {
                    throw HoleFiller.e("\u00ef", (Object)class_15132, (long)-1351430635925802883L, (long)l);
                }
            }
            try {
                if (bl != string81.VANILLA) return;
                object2 = object;
            }
            catch (class_151 class_15133) {
                throw HoleFiller.e("\u00ef", (Object)class_15133, (long)-1351430635925802883L, (long)l);
            }
        }
        HoleFiller.e("\u00fa", (Object)object2, (Object)HoleFiller.e("X", (Object)object2, (long)-1351546783111358168L, (long)l), (int)callSite, (long)-1367203742635984985L, (long)l);
    }

    @Subscribe
    private void string82(EventRender3D object) {
        block7: {
            long l = a ^ 0x4D2C609E3E71L;
            int[] nArray = invoke34.field156();
            HoleFiller module_2B0DD0 = iterator;
            Iterator iterator = object;
            object = module_2B0DD0;
            try {
                if (!((Boolean)((Setting)((Object)HoleFiller.e("X", (Object)object, (long)-834734046621428264L, (long)l))).getValue()).booleanValue()) {
                    return;
                }
            }
            catch (class_151 class_1512) {
                throw HoleFiller.e("\u00ef", (Object)class_1512, (long)-836625162385823456L, (long)l);
            }
            IRenderer3D iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
            iRenderer3D.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
            Iterator iterator2 = iterator = HoleFiller.e("X", (Object)object, (long)-836739136457552635L, (long)l).iterator();
            while (true) {
                if (!iterator2.hasNext()) break;
                class_2338 class_23382 = (class_2338)iterator.next();
                try {
                    if (nArray == null) {
                        iterator2 = iterator;
                        class_2338 class_23383 = class_23382;
                        iRenderer3D.drawBox(class_23383, class_23383.equals(HoleFiller.e("X", (Object)object, (long)-837153904047389438L, (long)l)), 3 >> 1, (int)((class_2338)((ColorSetting)((Object)HoleFiller.e("X", (Object)object, (long)-839490921405337577L, (long)l))).getValueRGB()));
                        continue;
                    }
                    break block7;
                }
                catch (class_151 class_1513) {
                    throw HoleFiller.e("\u00ef", (Object)class_1513, (long)-836625162385823456L, (long)l);
                }
            }
            iRenderer3D.end();
        }
    }

    public HoleFiller() {
        super(RusherhackImpl15.string74("}rYxstYqPo"), RusherhackImpl15.string74("Automatically places blocks in holes"), ModuleCategory.COMBAT);
        long l = a ^ 0x1D7BBDC591E5L;
        long unused0 = 0x39C5BD76140957C6L ^ l;
        long unused1 = 0x38D6F7E5C91AB4F9L ^ l;
        HoleFiller module_2B0DD0 = this;
        long unused2 = 0x720123CABE0A4DA4L ^ l;
        this.string6 = new EnumSetting<invoke64>(decrypt8.string74("xrQx"), invoke64.ACTIVE);
        HoleFiller module_2B0DD02 = this;
        long unused3 = 0x77A57487AD11EDAFL ^ l;
        long unused4 = 0x56DF3750788E42E1L ^ l;
        module_2B0DD0.X = new BooleanSetting(decrypt8.string74("NX|Gi"), decrypt8.string74("<enc:3fa4702d>"), (2 & 5) != 0);
        HoleFiller module_2B0DD03 = this;
        long unused5 = 0x12E9050DA5D8B5F5L ^ l;
        this.method45 = new NumberSetting<Float>(decrypt8.string74("qtFiTsVx"), Float.valueOf(5.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        HoleFiller module_2B0DD04 = this;
        long unused6 = 0x7970926C28E10E33L ^ l;
        long unused7 = 0x304F7C312635B815L ^ l;
        this.field286 = new BooleanSetting(decrypt8.string74("J]tYx|yYx"), decrypt8.string74("<enc:15a806a2>"), (3 & 5) != 0);
        HoleFiller module_2B0DD05 = this;
        long unused8 = 0x1143541E27482118L ^ l;
        long unused9 = 0xFA48504FA364EADL ^ l;
        this.string50 = new BooleanSetting(decrypt8.string74("YZhWqPn"), decrypt8.string74("<enc:1eb9ab8f>"), (3 & 4) != 0);
        HoleFiller module_2B0DD06 = this;
        long unused10 = 0x63486A86DE06B383L ^ l;
        long unused11 = 0x79C6513F10AE2356L ^ l;
        this.string67 = new NumberSetting<Float>(decrypt8.string74("NT{POTsRx"), decrypt8.string74("<enc:3e755a96>"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(3.0f));
        HoleFiller module_2B0DD07 = this;
        long unused12 = 0x792FDC6FAE80BB9DL ^ l;
        this.string144 = new NumberSetting<Float>(decrypt8.string74("OTsRx"), Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        HoleFiller module_2B0DD08 = this;
        long unused13 = 0x2146DFD0F3D9C00CL ^ l;
        this.string146 = new NumberSetting<Float>(decrypt8.string74("JTqYOTsRx"), Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        HoleFiller module_2B0DD09 = this;
        long unused14 = 0x7DA16206623A8D6FL ^ l;
        this.invoke93 = new NumberSetting<Integer>(decrypt8.string74("YPqTd"), 5 >> 3, 5 >> 3, (int)20);
        HoleFiller module_2B0DD010 = this;
        long unused15 = 0x2BA30022C2B07B94L ^ l;
        this.field244 = new BooleanSetting(decrypt8.string74("NAo\\~AY\\o"), (2 ^ 3) != 0);
        HoleFiller module_2B0DD011 = this;
        long unused16 = 0x17034AEE727047F7L ^ l;
        this.field478 = new BooleanSetting(decrypt8.string74("grA|Ax"), (2 ^ 3) != 0);
        HoleFiller module_2B0DD012 = this;
        long unused17 = 0x5653B6558EC2D5ACL ^ l;
        this.field61 = new NumberSetting<Float>(decrypt8.string74("NExPy"), Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
        HoleFiller module_2B0DD013 = this;
        long unused18 = 0x6DD9B128C4B5190BL ^ l;
        long unused19 = 0x37DD53F1FFB41E87L ^ l;
        this.g = new EnumSetting<string81>(decrypt8.string74("atXt[z"), decrypt8.string74("<enc:22cc606d>"), string81.VANILLA);
        HoleFiller module_2B0DD014 = this;
        long unused20 = 0x2F074B17B90C180DL ^ l;
        long unused21 = 0x64C5BD9CACB55942L ^ l;
        this.M = new BooleanSetting(decrypt8.string74("fjTm"), decrypt8.string74("<enc:7784ff80>"), 5 >> 2);
        HoleFiller module_2B0DD015 = this;
        long unused22 = 0x2A80F89C47023DB7L ^ l;
        long unused23 = 0x45D2404E182D7FCL ^ l;
        this.field242 = new BooleanSetting(decrypt8.string74("ftYx[i"), decrypt8.string74("<enc:2432c72c>"), 5 >> 2);
        HoleFiller module_2B0DD016 = this;
        long unused24 = 0x404EA02CBA00B97FL ^ l;
        long unused25 = 0x42E85401DE72D8BBL ^ l;
        this.field516 = new BooleanSetting(decrypt8.string74("gxAhGs"), decrypt8.string74("<enc:300788d6>"), 3 >> 1).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x555F7699D675L;
                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            bl = (Boolean)this.field242.getValue();
                            if (nArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw HoleFiller.a(class_1512);
                        }
                        return 3 >> 1;
                    }
                    catch (class_151 class_1513) {
                        throw HoleFiller.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        HoleFiller module_2B0DD017 = this;
        HoleFiller module_2B0DD018 = this;
        long unused26 = 0xD1B357EC34435B7L ^ l;
        module_2B0DD018.invoke47 = new BooleanSetting(decrypt8.string74("gx[yPo"), (3 & 5) != 0);
        HoleFiller module_2B0DD019 = this;
        long unused27 = 0x2B7DE08E36976676L ^ l;
        module_2B0DD018.field407 = new ColorSetting(decrypt8.string74("^ZqZo"), ColorUtils.transparency(Color.CYAN, (int)((Color)((Object)50)))).setThemeSync((2 ^ 3) != 0);
        HoleFiller module_2B0DD020 = this;
        module_2B0DD019.field210 = new Timer();
        HoleFiller module_2B0DD021 = this;
        HoleFiller.e("\u00e3", (Object)module_2B0DD017, new ArrayList(), (long)6626798806922715793L, (long)l);
        HoleFiller.e("\u00e3", (Object)module_2B0DD017, (int)-1, (long)6614599405785529232L, (long)l);
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 ^ 3] = HoleFiller.e("X", (Object)this, (long)6628666638224752199L, (long)l);
        HoleFiller.e("\u00fa", (Object)HoleFiller.e("X", (Object)module_2B0DD017, (long)6628898069800226307L, (long)l), (Object)settingArray, (long)6627580293545938214L, (long)l);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 & 4] = HoleFiller.e("X", (Object)this, (long)6614364024100000713L, (long)l);
        settingArray2[4 ^ 5] = HoleFiller.e("X", (Object)this, (long)6611737274676509428L, (long)l);
        HoleFiller.e("\u00fa", (Object)HoleFiller.e("X", (Object)this, (long)6613858563862661489L, (long)l), (Object)settingArray2, (long)6627580293545938214L, (long)l);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 ^ 3] = HoleFiller.e("X", (Object)this, (long)6614268052802167533L, (long)l);
        settingArray3[3 & 5] = HoleFiller.e("X", (Object)this, (long)6626259473484224016L, (long)l);
        HoleFiller.e("\u00fa", (Object)HoleFiller.e("X", (Object)this, (long)6615473474429784412L, (long)l), (Object)settingArray3, (long)6627580293545938214L, (long)l);
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[3 >> 2] = HoleFiller.e("X", (Object)this, (long)6615179975956078467L, (long)l);
        HoleFiller.e("\u00fa", (Object)HoleFiller.e("X", (Object)this, (long)6628803430895794764L, (long)l), (Object)settingArray4, (long)6627580293545938214L, (long)l);
        Setting[] settingArray5 = new Setting[12];
        settingArray5[3 ^ 3] = HoleFiller.e("X", (Object)this, (long)6625090758386405422L, (long)l);
        settingArray5[2 ^ 3] = HoleFiller.e("X", (Object)this, (long)6628898069800226307L, (long)l);
        settingArray5[2] = HoleFiller.e("X", (Object)this, (long)6615341847138805898L, (long)l);
        settingArray5[3] = HoleFiller.e("X", (Object)this, (long)6614139016047418985L, (long)l);
        settingArray5[4] = HoleFiller.e("X", (Object)this, (long)6625708998942996331L, (long)l);
        settingArray5[5] = HoleFiller.e("X", (Object)this, (long)6613736504067599379L, (long)l);
        settingArray5[6] = HoleFiller.e("X", (Object)this, (long)6614534301793580806L, (long)l);
        settingArray5[7] = HoleFiller.e("X", (Object)this, (long)6614509437238032142L, (long)l);
        settingArray5[8] = HoleFiller.e("X", (Object)this, (long)6628266066869598223L, (long)l);
        settingArray5[9] = HoleFiller.e("X", (Object)this, (long)6613858563862661489L, (long)l);
        settingArray5[10] = HoleFiller.e("X", (Object)this, (long)6615473474429784412L, (long)l);
        settingArray5[11] = HoleFiller.e("X", (Object)this, (long)6628803430895794764L, (long)l);
        HoleFiller.e("\u00fa", (Object)this, (Object)settingArray5, (long)6625220487497702790L, (long)l);
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x4BD9546A0977L;
        HoleFiller module_2B0DD0 = this;
        this.field387.clear();
        module_2B0DD0.string113 = null;
        module_2B0DD0.field540 = -1;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void string27(class_3965 class_39652, int n) {
        int n2;
        HoleFiller module_2B0DD0;
        block42: {
            class_1268 class_12682;
            int[] nArray;
            block40: {
                class_1268 class_12683;
                class_3965 class_39653;
                long l;
                block41: {
                    block39: {
                        block37: {
                            class_1268 class_12684;
                            block36: {
                                block35: {
                                    boolean bl;
                                    block32: {
                                        block33: {
                                            class_3965 class_39654;
                                            block34: {
                                                class_3965 class_39655;
                                                block30: {
                                                    block31: {
                                                        l = a ^ 0xAE969503FB9L;
                                                        nArray = AutoTotem.field156();
                                                        module_2B0DD0 = this;
                                                        try {
                                                            HoleFiller module_2B0DD02 = module_2B0DD0;
                                                            if (!module_2B0DD02.field210.ticksPassed((Integer)module_2B0DD02.invoke93.getValue())) {
                                                                return;
                                                            }
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw HoleFiller.a(class_1512);
                                                        }
                                                        class_39654 = class_39655 = RusherHackAPI.getRotationManager().getLookRaycast(class_39653.method_17777());
                                                        try {
                                                            try {
                                                                try {
                                                                    if (nArray != null) break block30;
                                                                    if (class_39654.method_17783() != class_239.class_240.field_1333) break block31;
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw HoleFiller.a(class_1513);
                                                                }
                                                                bl = (Boolean)module_2B0DD0.field478.getValue();
                                                                if (nArray != null) break block32;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw HoleFiller.a(class_1514);
                                                            }
                                                            if (bl) {
                                                                return;
                                                            }
                                                            break block33;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw HoleFiller.a(class_1515);
                                                        }
                                                    }
                                                    class_39654 = class_39653;
                                                }
                                                try {
                                                    try {
                                                        if (nArray != null) break block34;
                                                        if (class_39654.method_17780() != class_39655.method_17780()) break block33;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw HoleFiller.a(class_1516);
                                                    }
                                                    class_39654 = class_39655;
                                                }
                                                catch (class_151 class_1517) {
                                                    throw HoleFiller.a(class_1517);
                                                }
                                            }
                                            class_39653 = class_39654;
                                        }
                                        bl = var2_4;
                                    }
                                    try {
                                        if (bl >= 45) break block35;
                                        class_12684 = class_1268.field_5808;
                                        break block36;
                                    }
                                    catch (class_151 class_1518) {
                                        throw HoleFiller.a(class_1518);
                                    }
                                }
                                class_12684 = class_1268.field_5810;
                            }
                            class_12683 = class_12684;
                            try {
                                HoleFiller module_2B0DD03;
                                block38: {
                                    try {
                                        try {
                                            try {
                                                module_2B0DD03 = module_2B0DD0;
                                                if (nArray != null) break block37;
                                                if (module_2B0DD03.field540 == -1) break block38;
                                            }
                                            catch (class_151 class_1519) {
                                                throw HoleFiller.a(class_1519);
                                            }
                                            module_2B0DD03 = module_2B0DD0;
                                            if (nArray != null) break block37;
                                        }
                                        catch (class_151 class_15110) {
                                            throw HoleFiller.a(class_15110);
                                        }
                                        if (!((Boolean)module_2B0DD03.field242.getValue()).booleanValue()) break block39;
                                    }
                                    catch (class_151 class_15111) {
                                        throw HoleFiller.a(class_15111);
                                    }
                                }
                                module_2B0DD03 = module_2B0DD0;
                            }
                            catch (class_151 class_15112) {
                                throw HoleFiller.a(class_15112);
                            }
                        }
                        module_2B0DD03.field540 = InventoryUtils.getSelectedHotbarSlot();
                    }
                    try {
                        try {
                            class_12682 = class_12683;
                            if (nArray != null) break block40;
                            if (class_12682 != class_1268.field_5808) break block41;
                        }
                        catch (class_151 class_15113) {
                            throw HoleFiller.a(class_15113);
                        }
                        InventoryUtils.setHotbarSlot((int)(var2_4 - 36));
                    }
                    catch (class_151 class_15114) {
                        throw HoleFiller.a(class_15114);
                    }
                }
                HoleFiller.e("\u00ef", (Object)class_39653, (Object)((Object)class_12683), (2 ^ 3) != 0, (long)-747111239421308342L, (long)l);
                module_2B0DD0.field210.reset();
                class_12682 = module_2B0DD0.field242.getValue();
            }
            try {
                n2 = ((Boolean)((Object)class_12682)).booleanValue();
                if (nArray != null) break block42;
                if (n2 == 0) return;
            }
            catch (class_151 class_15115) {
                throw HoleFiller.a(class_15115);
            }
            n2 = -1;
        }
        InventoryUtils.setHotbarSlot(module_2B0DD0.field540);
        module_2B0DD0.field540 = n2;
    }

    @Subscribe(stage=Stage.POST)
    private void field505(EventPlayerUpdate object) {
        block22: {
            Object object2;
            CallSite callSite;
            long l;
            block25: {
                block26: {
                    block24: {
                        Object object3;
                        CallSite callSite2;
                        block27: {
                            Object object4;
                            int[] nArray;
                            block23: {
                                Object object5;
                                block21: {
                                    Object object6;
                                    l = a ^ 0x7D08D88B71B8L;
                                    nArray = invoke34.field156();
                                    HoleFiller module_2B0DD0 = object6;
                                    object6 = object;
                                    object = module_2B0DD0;
                                    try {
                                        try {
                                            object5 = object;
                                            if (nArray != null) break block21;
                                            if (((Setting)((Object)HoleFiller.e("X", (Object)object5, (long)-4927786307708282199L, (long)l))).getValue() != string81.SEQUENTIAL) break block22;
                                        }
                                        catch (class_151 class_1512) {
                                            throw HoleFiller.e("\u00ef", (Object)class_1512, (long)-4923975923960404247L, (long)l);
                                        }
                                        object5 = object;
                                    }
                                    catch (class_151 class_1513) {
                                        throw HoleFiller.e("\u00ef", (Object)class_1513, (long)-4923975923960404247L, (long)l);
                                    }
                                }
                                if (HoleFiller.e("X", (Object)object5, (long)-4924103039425507396L, (long)l) == null) break block22;
                                boolean bl = 4 ^ 5;
                                object4 = callSite = HoleFiller.e("\u00ef", (Object)HoleFiller.e("H", (long)-4925021590811948960L, (long)l), (boolean)bl, (boolean)bl, (long)-4923581000965955977L, (long)l);
                                try {
                                    try {
                                        try {
                                            if (nArray != null) break block23;
                                            if (object4 < 36) break block24;
                                        }
                                        catch (class_151 class_1514) {
                                            throw HoleFiller.e("\u00ef", (Object)class_1514, (long)-4923975923960404247L, (long)l);
                                        }
                                        object2 = object;
                                        if (nArray == null) {
                                        }
                                        break block25;
                                    }
                                    catch (class_151 class_1515) {
                                        throw HoleFiller.e("\u00ef", (Object)class_1515, (long)-4923975923960404247L, (long)l);
                                    }
                                    object4 = (Boolean)((Setting)((Object)HoleFiller.e("X", (Object)object2, (long)-4930453817051909887L, (long)l))).getValue();
                                }
                                catch (class_151 class_1516) {
                                    throw HoleFiller.e("\u00ef", (Object)class_1516, (long)-4923975923960404247L, (long)l);
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (object4 != false) break block26;
                                        callSite2 = callSite;
                                        object3 = InventoryUtils.getSelectedHotbarSlot() + 36;
                                        if (nArray != null) break block27;
                                    }
                                    catch (class_151 class_1517) {
                                        throw HoleFiller.e("\u00ef", (Object)class_1517, (long)-4923975923960404247L, (long)l);
                                    }
                                    if (callSite2 == object3) break block26;
                                }
                                catch (class_151 class_1518) {
                                    throw HoleFiller.e("\u00ef", (Object)class_1518, (long)-4923975923960404247L, (long)l);
                                }
                                callSite2 = callSite;
                                object3 = 45;
                            }
                            catch (class_151 class_1519) {
                                throw HoleFiller.e("\u00ef", (Object)class_1519, (long)-4923975923960404247L, (long)l);
                            }
                        }
                        if (callSite2 == object3) break block26;
                    }
                    return;
                }
                object2 = object;
            }
            HoleFiller.e("\u00fa", (Object)object2, (Object)HoleFiller.e("X", (Object)object2, (long)-4924103039425507396L, (long)l), (int)callSite, (long)-4930612062015151821L, (long)l);
        }
    }

    private List<class_2338> field587() {
        ArrayList<class_2338> arrayList;
        block16: {
            HoleFiller module_2B0DD0;
            block14: {
                HoleFiller module_2B0DD02;
                block15: {
                    long l = a ^ 0x19420695F05DL;
                    module_2B0DD02 = class_16572;
                    arrayList = new ArrayList<class_2338>();
                    int[] nArray = AutoTotem.field156();
                    try {
                        module_2B0DD0 = module_2B0DD02;
                        if (nArray != null) break block14;
                        if (((Boolean)module_2B0DD0.X.getValue()).booleanValue()) {
                        }
                        break block15;
                    }
                    catch (class_151 class_1512) {
                        throw HoleFiller.a(class_1512);
                    }
                    Iterator<class_1297> iterator = WorldUtils.getEntitiesSorted(Globals.mc.field_1724).iterator();
                    block10: while (true) {
                        int n;
                        block19: {
                            Iterator<class_1297> iterator2 = iterator;
                            while (true) {
                                block18: {
                                    Object object;
                                    block17: {
                                        if (!iterator2.hasNext()) break block16;
                                        object = iterator.next();
                                        try {
                                            if (nArray != null) break block17;
                                            if (!(object instanceof class_1657)) continue block10;
                                        }
                                        catch (class_151 class_1513) {
                                            throw HoleFiller.a(class_1513);
                                        }
                                        object = class_16572;
                                    }
                                    class_1657 class_16572 = (class_1657)object;
                                    try {
                                        n = class_16572.equals(Globals.mc.field_1724);
                                        if (nArray == null) {
                                            if (n != 0) continue block10;
                                        }
                                        break block18;
                                    }
                                    catch (class_151 class_1514) {
                                        throw HoleFiller.a(class_1514);
                                    }
                                    n = RusherHackAPI.getRelationManager().isFriend(class_16572.method_5477().getString()) ? 1 : 0;
                                }
                                try {
                                    try {
                                        if (nArray != null) break block19;
                                        if (n == 0) break;
                                    }
                                    catch (class_151 class_1515) {
                                        throw HoleFiller.a(class_1515);
                                    }
                                    iterator2 = iterator;
                                }
                                catch (class_151 class_1516) {
                                    throw HoleFiller.a(class_1516);
                                }
                            }
                            float f = Globals.mc.field_1724.method_5739(class_16572) - ((Float)module_2B0DD02.method45.getValue()).floatValue();
                            n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                        }
                        if (n >= 0) continue;
                        module_2B0DD02.field490(class_16572, (List<class_2338>)((Object)((class_1657)((Object)arrayList))));
                    }
                }
                module_2B0DD0 = module_2B0DD02;
            }
            module_2B0DD0.field490(Globals.mc.field_1724, (List<class_2338>)((Object)((class_1657)((Object)arrayList))));
        }
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onDisable() {
        block13: {
            int n;
            block15: {
                int[] nArray;
                block14: {
                    class_746 class_7462;
                    block12: {
                        long l = a ^ 0x6475AA490C56L;
                        nArray = AutoTotem.field156();
                        try {
                            try {
                                class_7462 = Globals.mc.field_1724;
                                if (nArray != null) break block12;
                                if (class_7462 == null) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw HoleFiller.a(class_1512);
                            }
                            class_7462 = this.field516.getValue();
                        }
                        catch (class_151 class_1513) {
                            throw HoleFiller.a(class_1513);
                        }
                    }
                    try {
                        try {
                            n = ((Boolean)((Object)class_7462)).booleanValue();
                            if (nArray != null) break block14;
                            if (n == 0) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw HoleFiller.a(class_1514);
                        }
                        n = this.field540;
                    }
                    catch (class_151 class_1515) {
                        throw HoleFiller.a(class_1515);
                    }
                }
                try {
                    try {
                        if (nArray != null) break block15;
                        if (n == -1) break block13;
                    }
                    catch (class_151 class_1516) {
                        throw HoleFiller.a(class_1516);
                    }
                    n = this.field540;
                }
                catch (class_151 class_1517) {
                    throw HoleFiller.a(class_1517);
                }
            }
            InventoryUtils.setHotbarSlot(n);
        }
    }

    public void field490(class_1657 object, List<class_2338> list) {
        long l = a ^ 0x10CDDBEEE96EL;
        HoleFiller module_2B0DD0 = iterator;
        Iterator<class_2338> iterator = object;
        object = module_2B0DD0;
        iterator = WorldUtils.getSphere((class_2382)((Object)HoleFiller.e("\u00fa", (Object)iterator, (long)2553945090781324633L, (long)l)), (float)((class_2382)((Float)((Setting)((Object)HoleFiller.e("X", (Object)object, (long)2541081294311314584L, (long)l))).getValue()).floatValue())).iterator();
        int[] nArray = invoke34.field156();
        block16: while (true) {
            block23: {
                Object object2;
                class_2338 class_23382;
                block24: {
                    block25: {
                        block22: {
                            Iterator<class_2338> iterator2 = iterator;
                            while (true) {
                                block20: {
                                    block21: {
                                        if (!iterator2.hasNext()) break block16;
                                        class_23382 = iterator.next();
                                        try {
                                            try {
                                                object2 = HoleFiller.e("\u00ef", (Object)class_23382, (long)2555046013194065301L, (long)l);
                                                if (nArray != null) break block20;
                                                if (object2 != false) break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw HoleFiller.e("\u00ef", (Object)class_1512, (long)2557174021202787903L, (long)l);
                                            }
                                            iterator2 = iterator;
                                        }
                                        catch (class_151 class_1513) {
                                            throw HoleFiller.e("\u00ef", (Object)class_1513, (long)2557174021202787903L, (long)l);
                                        }
                                    }
                                    float f = B.T(class_23382) - ((Float)((Setting)((Object)HoleFiller.e("X", (Object)object, (long)2555848367644102624L, (long)l))).getValue()).floatValue();
                                    object2 = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                                }
                                try {
                                    try {
                                        if (nArray != null) break block22;
                                        if (object2 >= 0) break;
                                    }
                                    catch (class_151 class_1514) {
                                        throw HoleFiller.e("\u00ef", (Object)class_1514, (long)2557174021202787903L, (long)l);
                                    }
                                    iterator2 = iterator;
                                }
                                catch (class_151 class_1515) {
                                    throw HoleFiller.e("\u00ef", (Object)class_1515, (long)2557174021202787903L, (long)l);
                                }
                            }
                            object2 = HoleFiller.e("\u00ef", (Object)class_23382, (long)2541892386863581180L, (long)l);
                        }
                        try {
                            try {
                                try {
                                    if (nArray != null) break block23;
                                    if (object2 == false) {
                                    }
                                    break block24;
                                }
                                catch (class_151 class_1516) {
                                    throw HoleFiller.e("\u00ef", (Object)class_1516, (long)2557174021202787903L, (long)l);
                                }
                                object2 = (Boolean)((Setting)((Object)HoleFiller.e("X", (Object)object, (long)2540357647616812770L, (long)l))).getValue();
                                if (nArray != null) break block25;
                            }
                            catch (class_151 class_1517) {
                                throw HoleFiller.e("\u00ef", (Object)class_1517, (long)2557174021202787903L, (long)l);
                            }
                            if (object2 == false) continue;
                        }
                        catch (class_151 class_1518) {
                            throw HoleFiller.e("\u00ef", (Object)class_1518, (long)2557174021202787903L, (long)l);
                        }
                        object2 = HoleFiller.e("\u00ef", (Object)class_23382, (long)2543121874149220439L, (long)l);
                    }
                    try {
                        if (nArray == null) {
                            if (object2 == false) continue;
                        }
                        break block23;
                    }
                    catch (class_151 class_1519) {
                        throw HoleFiller.e("\u00ef", (Object)class_1519, (long)2557174021202787903L, (long)l);
                    }
                }
                object2 = list.add(class_23382);
            }
            if (nArray != null) break;
        }
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x43C9BF83EA64L;
        return this.string6.getDisplayValue();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7D96;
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
                throw new RuntimeException("org/rusherhack/client/impl/HoleFiller", exception);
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
            HoleFiller.c[n2] = HoleFiller.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HoleFiller.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/HoleFiller" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x392;
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/HoleFiller", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            HoleFiller.i[n2] = n3;
        }
        return i[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = HoleFiller.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/HoleFiller" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (HoleFiller.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 61;
            case 1 -> 23;
            case 2 -> 45;
            case 3 -> 38;
            case 4 -> 27;
            case 5 -> 8;
            case 6 -> 51;
            case 7 -> 16;
            case 8 -> 26;
            case 9 -> 5;
            case 10 -> 35;
            case 11 -> 53;
            case 12 -> 43;
            case 13 -> 21;
            case 14 -> 4;
            case 15 -> 29;
            case 16 -> 41;
            case 17 -> 22;
            case 18 -> 46;
            case 19 -> 28;
            case 20 -> 42;
            case 21 -> 44;
            case 22 -> 48;
            case 23 -> 50;
            case 24 -> 62;
            case 25 -> 30;
            case 26 -> 1;
            case 27 -> 10;
            case 28 -> 11;
            case 29 -> 40;
            case 30 -> 49;
            case 31 -> 31;
            case 32 -> 19;
            case 33 -> 3;
            case 34 -> 57;
            case 35 -> 55;
            case 36 -> 63;
            case 37 -> 18;
            case 38 -> 60;
            case 39 -> 47;
            case 40 -> 9;
            case 41 -> 36;
            case 42 -> 34;
            case 43 -> 33;
            case 44 -> 14;
            case 45 -> 2;
            case 46 -> 15;
            case 47 -> 58;
            case 48 -> 25;
            case 49 -> 32;
            case 50 -> 7;
            case 51 -> 59;
            case 52 -> 13;
            case 53 -> 24;
            case 54 -> 20;
            case 55 -> 17;
            case 56 -> 52;
            case 57 -> 12;
            case 58 -> 6;
            case 59 -> 54;
            case 60 -> 56;
            case 61 -> 39;
            case 62 -> 0;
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
        HoleFiller.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "m\u0007\u0015\u001d8qq\u001d\u0017A\"ea\u001e\\P&mg\u001b\u0006\u001d\u03f9";
        objectArray[1] = "\u000b\u000fXL|1\u000b\u000fO\u0010p>\u0011DO\u000ep+\u00165\u001eQ\"`";
        objectArray[2] = Boolean.TYPE;
        HoleFiller.l[2] = "java/lang/Boolean";
        objectArray[3] = "}G>_\u0013^a]<\u0003\tJq^w\u0012\rBw[-_\bFbYw\u0220";
        objectArray[4] = "^\u0004+=qx^\u0004<a}wDO<\u007f}bC>n&-";
        objectArray[5] = "]:sy\u0001FA q%\u001bRQ#:4\u001fZW&`y1";
        objectArray[6] = "{:\u0012,R\u0001{:\u0005p^\u000eaq\u0005n^\u001bf\u0000T1\u0007Z";
        objectArray[7] = Float.TYPE;
        HoleFiller.l[7] = "java/lang/Float";
        objectArray[8] = "@\u001fkD\nq\\\u0005i\u0018\u0010eL\u0006\"\t\u0014mJ\u0003xD\u0011i_\u0001\"+";
        objectArray[9] = "CFKdIT_\\I8S@O_\u0002)TSI\u001a_/OUEZKduTAVI8hDX@E$\\";
        objectArray[10] = "<#\u0005kKx\"+\u001f$)d%6";
        objectArray[11] = ">tVe_L5{G*>B>pCp";
        objectArray[12] = "F]\u001d\u0007m,ZG\u001f[w8JDTJp+L\u0001\tLk-@A\u001d\u0007L<][\u0013Gx";
        objectArray[13] = "zdr\u007fjqdlh0\rpuwej+v";
        objectArray[14] = "\u0003\u001bp`r\u0006\b\u0014a/\u001e\u0005\u0006\u0016c`2";
        objectArray[15] = "\u0000GukM\u001a\u001c]w7W\u000e\f^<&S\u0006\n[fk^\u001f\u0006\u001bg1V\u0003\u001c\u001bE*M\u0003\u000b`f,S\u001c";
        objectArray[16] = "A\f.+Hb]\u0016,wRvM\u0015gfV~K\u0010=+Sz^\u0012g\u01a8";
        objectArray[17] = "sO";
        objectArray[18] = "%[\u007fu8l9A})\"x)B68%k/\u0007k>>m#G\u007fu\bv%E}:$J/]l2$~";
        objectArray[19] = "&3.q\u0012 -<?>z #3,";
        objectArray[20] = "w0_K\u0003\u0005w0H\u0017\u000f\nm{H\t\u000f\u001fj\n\u001aS[[";
        objectArray[21] = "Hu2_uFTo0\u0003oRDl{\u0012hAB)&\u0014sGNi2_B]Rj\u0006\u0014sGNi2";
        objectArray[22] = "\tOlRoF\u0002@}\u001d\u0012^\u0011GtT";
        objectArray[23] = "f+\u001f9HMf+\beDB|`\b{DW{\u0011X&\u0015";
        objectArray[24] = "\b\u000efzxj\b\u000eq&te\u0012Eq8tp\u00154%`#";
        objectArray[25] = "2\rl*}\b.\u0017nvg\u001c>\u0014%gc\u00148\u0011\u007f*n\r4QYq|\u00158\rCel\u0016\u001c/B";
        objectArray[26] = "$\\@I\u0010\u001d8FB\u0015\n\t(E\t\u0004\u000e\u0001.@SI\u0003\u0018\"\u0000T\u001e\u0011\u001c.C\t.0\r'OS\u000e\r\u0006\u0006OI\u0006\u0005\r9";
        objectArray[27] = "7xcT\u0005\u00147xt\b\t\u001b-3t\u0016\t\u000e*B&HQJ";
        objectArray[28] = "W\u0010\u0007\u0005HUW\u0010\u0010YDZM[\u0010GDOJ*A\u001e\u0013\r";
        objectArray[29] = "<\u0017#@W6 \r!\u001cM\"0\u000ej\rI*6\u000b0@D3:K\u0003\u0002J!2\t7";
        objectArray[30] = Void.TYPE;
        HoleFiller.l[30] = "java/lang/Void";
        objectArray[31] = "QY\t\u0017$\u0012MC\u000bK>\u0006]@@Z:\u000e[E\u001a\u00177\u0017W\u0005\u001bM?\u000bM\u0005'W \u0002P_\u0001K/2JB\u0002J";
        objectArray[32] = "~].&\u001d<~]9z\u00113d\u00169d\u0011&cgk?Ig";
        objectArray[33] = Integer.TYPE;
        HoleFiller.l[33] = "java/lang/Integer";
        objectArray[34] = "Jkm?dQVqoc~EFr$rzM@w~?\u007fIUu$\u03a4";
        objectArray[35] = "\u001f!\u0003,<,\u001f!\u0014p0#\u0005j\u0014n06\u0002\u001bD;gp";
        objectArray[36] = "ErG\u0011@NErPMLA_9PSLTXH\u0002\u0007\u001d\u0015";
        objectArray[37] = "%\u0001\u00123t?9\u001b\u0010on+)\u0018[~j#/\u001d\u00013o':\u001f[\u0285";
        objectArray[38] = "U6c1\u00119H#;\u0013P4P%";
        objectArray[39] = "L\u000fJ\u0002\u0015JP\u0015H^\u000f^@\u0016\u0003O\u000bVF\u0013Y\u0002\u0006OJS^I\u0013KJ\u0013J\u0002$PO\u0012_\u007f\u0002KW\u0014CK";
        objectArray[40] = "P<\u0004m<=y\u0005\u0018w>ac\u0011\btupd\u0002\u000e1(v\u007f\u0004\u0002q<=X\u0015\u001fk2}lK";
        objectArray[41] = "\u0003\u0006R\t\u001f~\b\tCFx|\u001d\u0002C\rC";
        objectArray[42] = "4)r\u0013$\u000e(3pO>\u001a80;^:\u0012>5a\u00137\u000b2usX7\u000f.)p\u0013;\u0014?.yXx64?`Q38:/pZ9\t\"";
        objectArray[43] = "-\\\u001aC\u0013\u00063T\u0000\f[\u0006)^\u0018KR\u001di\u007f\u0003MQ\u0016&S?WM\u0003+T\tP";
        objectArray[44] = "Q:yz\bEM {&\u0012Q]#07\u0016Y[&jz\u001b@Wfx1\u001bDK:{z\u0017_Z=r1T}Q,k8\u001f";
        objectArray[45] = "\u0010y\f-409@\u001076l#T\u00004}}$G\u0006q {?A\n140\u0018P\u0017+:p,\u000e";
        objectArray[46] = Double.TYPE;
        HoleFiller.l[46] = "java/lang/Double";
        objectArray[47] = "M\u0017\u0005\u00015aQ\r\u0007]/uA\u000eLL(fGK\u0017[.xQK!@+{P0\u0016F+g";
        objectArray[48] = "\u000eoJ{S\u001e\u0012uH'I\n\u0002v\u00036M\u0002\u0004sY{\u03e5";
        objectArray[49] = "\u0004Jk\u001cf\u001c\u0018Pi@|\b\bS\"Qx\u0000\u000eVx\u001cu\u0019\u0002\u0016~Wz\r\u000eJ\"{F\f\u0005\\i@q\u001bX|";
        objectArray[50] = "yNL\b[jyN[TWec\u0005[JWpdt\f\u0013\u000e4";
        objectArray[51] = "\byJE['\u0014cH\u0019A3\u0004`\u0003\bE;\u0002eYEH\"\u000e%H\u001dL<\u0013x\u0003\u0019L<\u0003n_El$\u0002eY9L<\u0003n_Xm";
        objectArray[52] = " \"v\u0015Yk<8tIC\u007f,;?XGw*>e\u0015Bs?<?\u0209";
        objectArray[53] = "\u0012\f\u0010)<\u0015\u000e\u0016\u0012u&\u0001\u001e\u0015Yd\"\t\u0018\u0010\u0003)/\u0010\u0014P\u0004~=\u0014\u0018\u0013YN\u001c\u000f\t\u001f\u0003n!\u000e0\u001f\u0019f)\u0005\u000f";
        objectArray[54] = "k^\\-1WwD^q+CgG\u0015`/KaBO-*Ot@\u0015\u021b";
        objectArray[55] = "-#\u0017,my19\u0015pwm!:^ap~'\u007f\u001emke$8\u0013cke-?^Lpx+7\u0019a~x+>\u001eVf|'";
        objectArray[56] = "EQCD\u0011,YKA\u0018\u000b8IH\n\t\u000f0OMPD\u00a9";
        objectArray[57] = "(Z\u001axO\u00184@\u0018$U\f$CS5Q\u0004\"F\tx\\\u001d.\u0006\u001b3\\\u00192Z\u0018xP\u0002#]\u00113\u00139(O\u001a:X\f%D\u0018\u001bR\t2D\u0018";
        objectArray[58] = "4u/M \b(o-\u0011:\u001c8lf\u0000>\u0014>i<M3\r2)=\u0017;\u0011()\u0018\u000f3\u0004>u\u001d\u0017;\u0011(";
        objectArray[59] = "k\n-sPww\u0010//Jcg\u0013d>Nka\u0016>sCrmV?)KnwV%?Hgg\f9srne\u0001//klt\r>";
        objectArray[60] = "W;A^F\u0019K!C\u0002\\\r[\"\b\u0013[\u001e]gS\u0004]\u0000Kgr\u0019Y\tJ";
        objectArray[61] = " ]W:\f\u000f ]@f\u0000\u0000:\u0016@x\u0000\u0015=g\u0012&W^";
        objectArray[62] = "kfysB\u001dkfn/N\u0012q-n1N\u0007v\\?n\u0016Pfol.\\+77=";
        objectArray[63] = "\u007f$NiY{\u007f$Y5UteoY+Uab\u001e\bt\u0001\"";
        objectArray[64] = "h\u0016\u0019=`\u0000w\u0010E%\u000f)[08\u001cB`h\u0016\u0019=`\u0000w\u0010E%";
        objectArray[65] = "\u0010E'\u001dH\u000fV\u0018yR#h+\u001bu[\u001d\u0005\u0014_yS\u001f4\u0016\u0017#^\u001eOS]h\u0000#";
        objectArray[66] = "\n\u001259Hu^@#&yrV\u0011\u001f5\u0013@W\u00018)\u001ftA}:3D\"P\u0003?!I%:\u0019$t\u001f*\u0000\u0005</\u0013\u001b";
        objectArray[67] = "\u0002\u0011b.\u001d0\\Fc4d$\b\\?.\b\u0016\\\u001f`y_A\\\u001f3p\n}\u001aQ05XA";
        objectArray[68] = "{]Lz9O?T\u0011!Pk@ua\t\f {]Lz9O?T\u0011!";
        objectArray[69] = "\u0016k\b>W/_jA}PR\u03d8S\n&_+H+\u000f-Bc/";
        objectArray[70] = "_0$\u001f\u0011I\\5 \b/VH\"\u0017\u0013KDH\u0004\u00060/_J&%\u0014HIA76z";
        objectArray[71] = "zQv$\"\b}H\"#\u0013LsL\\#o]wJG tK\u001eVs<\u007fYy@x-l7zP \"\"\rfH{.\u0013";
        objectArray[72] = "Zg86DmQ\";+#iT;f8Jem5f(N\u0003\n:m,D{\u000f1pd#";
        objectArray[73] = "\u0002s\u000f\u001eU-\u0002r\u001dF*\u01c6ha\u0010KU Uo\u0017\u001e\u0015\\";
        objectArray[74] = "x'v\u001b\u0012\u0017%&'\u0010\"\u0456B%pP^O#0:UE(|92SL\u0019}86\r\"L\"t-[\u0018P:/!j";
        objectArray[75] = "~r,g/%=&.&R!g$.2\u0005\u007f<ys^7,f-)dkq{s";
        objectArray[76] = "\u0018\u0018lv\u0013B\rRimtF\u0018_6m\u0018tO\u001fk3I#\u0004@naNZE[j\n";
        objectArray[77] = "\u0011Xx._(AYn-\u0012Fe8Y\u000byF\u0011Xx._(AYn-\u0012";
        objectArray[78] = "D\u0001nADt\u000f\u0001nDAK\u0001^>\u0019B\u0013\u0014D.\u0017UK\u001bP-\u0016W,\r[<\u00059r\u001bP,\u001dAw\u0010Mdz";
        objectArray[79] = "D\t3\u0019wK\u001f\\r^it\u0012]\u007f!p\u0013\u001ejj\u0014|\u001d\u0006L\u0003\u0014tL\u0016\nzUoH}W2Xp\r\f\teYjt";
        objectArray[80] = "u\u0007(c>hk\u00026cLvj\u0017\u0017w0cf\u001b\tb%rdk #tawWie)r\u0007";
        objectArray[81] = "\u000ehl[Bz\u0005-oF%j\u000e7+Ubzgj0W\\s\u001fo;J\u0014\u0014\u000ehl[Bz\u0005-oF%";
        objectArray[82] = "\u0006z\u0000\u0007)C[{Q\f\u0019\u0436<+D\u001fk\u0012N+FLk";
        objectArray[83] = "R:\u0013ZzJ\u0000{WY#z\u012d\u0001K\u0004w\u001d\u0012p\u0015Sv\u0007k8\u0012I!\u000b\u000fbED0Gk8JZ3\u001d\u0013=AG{zRgCL-\u0002Wl^\u0004J";
        objectArray[84] = "\u001fx7=\u001ctByf6,\u0268%{13Br^-1rS";
        objectArray[85] = "h\u0006M&->2Q@7aZ?Y\\)0\rl\b\t}\\coDZ<898IKp";
        objectArray[86] = "^uS-DD^w\u0000-*W\u0006g@2O[\u0006pS;*IZe\u000b3Z\t\u0006l\u0000_\u0014O\t~T-\u0014MZ~:";
        objectArray[87] = "6\bJ\u0001rf)\u000e\u0016\u0019\u001dC\u00079p9\u001d~4\u0012U\u0011}a2NM";
        objectArray[88] = "o[T2`\u001dk\u001c\u0016:xo*\u0007C0b\u0002V\u0004Lc`^l\u0018T8lo";
        objectArray[89] = "\t[\u0001\\Ss\tZ\u0013\u0004,\u0284c\u001a\u0005\rUe\u001b\u001f\u000e\u0010\u001d\u0002";
        objectArray[90] = "k{#7j\b\"jp~\u001b\u0294\u001bxfgrFbtfcpxuixo%\u0001yi|m\u001b";
        objectArray[91] = "\u001f\u007f\u0018\u007f k\u001ax\u0017+wVF+\tR,,G0\u0015t7?B\u0003\u0014j6*&{\u0014}21^~\u001f`zV";
        objectArray[92] = "/b_*?5sjZ\u0010\u04d8\\8{\u0006{x%y`\u0002\u0010{:&aYh~1;)>";
        objectArray[93] = "}qL-\"K p\u001d&\u0012\u0250GrJ#|M<$Jbm";
        objectArray[94] = "kuq{eUis`b\nDh0^sqSa%cLcOx!\u0012|uJlrkpuNnL";
        objectArray[95] = ":Qk\u001eM\u0003gP:\u0015}l\u0000Rm\u0010\u0013\u0005{\u0004mQ\u0002";
        objectArray[96] = "\u001e*\f0-S_.Bi\u0012VB?\u000f\t\"\u0001\u001f%O`-BDws";
        objectArray[97] = "xB\u001dl4\u000b%CLg\u0004\u00ecBC\u0019~m[<A\u001fot";
        objectArray[98] = "EV+K\u007f_FS/\\ATRD\u001aN,JRc7H*/\u0006^)W&W\u0003U4\u001fAUQU#\u00101VTQ4.";
        objectArray[99] = "\u0007\u001ak%\u000e8\u0005\\3do8\u0014M0.\u0013/\u0003y<)\u0013#\u001fM*U\u00119D\u001b;+\u0014+I\u001cQ1\u000f~\u001f\u0013k-\u0017%\u0013\"";
        objectArray[100] = "\u0004\fB\u0019>?\u0006\u000b\u000f\u0003Lk\t\u001de\u001e0m\u0018\u0000X\u001f\tm\u0002\bP\u00146\u0004]X\u000f\u0005,;\u0006\rNB2\u0004";
        objectArray[101] = "xoa\fEb9k/Uza qXX\n}I3xZ\u0003f16sGK\u0001";
        objectArray[102] = "]-\u0018i#k\\,\u001c7M1\u00071\b*M>\u0003`\u0007aw\"\u001b;\u000bP";
        objectArray[103] = "SB\u001eg[\u000e@_\tj&\u0000XH\f]A\u001c\"P\u0010/MV[\u0011\u000b+&UDN\np^POSB\u0017\u001f\nMX\u0014o\u001a\u0001P\u0010sqI\u0014NO\u0014gB\u0005]!\u0017w\u001a\n\u0013\u001b\u000boA\u0006\"";
        objectArray[104] = "[{yz]#\u0010{y\u007fX\u001c\u0018(9,\\\u001c\u0006%~'\u0011&\u001a=%+ ";
        objectArray[105] = "1:e}\bnl;4v8\u02dc\u000bk!eJ?yk#6J";
        objectArray[106] = "{11C.t)+,WBa~4!A\u0005q\u0017ml\u0015\u007f\"l(&^!\u001f{11C.t)+,WB";
        objectArray[107] = "\u000f)au\u007fF\nhow;&\u0133\u0010; $J\u000ep>a*HJ";
        objectArray[108] = "0y\u00193\u0004'#d\u000e>y/,u\u0015%y7|\"\f3E~:\u007f\u001fC\u001d%}|Ey\u0001=&pt";
        objectArray[109] = ",\u0017\u0002ER!-\u0016\u0006\u001b<y~\n{L\r xZ\u0012CN{*fB\u001aSiu\u001eG\u0011N!\u0012";
        objectArray[110] = "lnG>#Kni\n$Q\u001fa\u007f`35\u0019pb]8\u0014\u0019jjU3+pm>\n#a\u000b6z\u0001<Q";
        objectArray[111] = "`dMo\u000eRg}\u0019h?\u0002iy|b[\u0000oyJc\u007f\nxoNud\tcy'iP\u0015hk@\u007f[\u0004{\u0005";
        objectArray[112] = "%& \bKC{q!\u00122W/k}\b^e{(\"_\n2{' \u000f\b\\.vz\u0000\u00022";
        objectArray[113] = ")\b,|Gjt\t}ww\u04f7\u0013\u000b*r\u0019lh]*3\b";
        objectArray[114] = "\u0014Us'6S\u0002L6#\ty?~\u0016\u0001O~3n\u000fLoPJLt=yI\u000fH";
        objectArray[115] = "mhIdZH0i\u0018oj\u042cWv\u0017-\u0001M.7\f)";
        objectArray[116] = "R\bS\u001cRo\u0007\u000b\u0012O;9V\u000e2U[;A\u001fi\u0011Tn\u0005CVUXf\u0007rT\u001d\u0002k\u0006\t\u0011WI5;L\u0018T\u00028\nM\u0019P\\V";
        objectArray[117] = "\u0005\u000b\u001a_s\u001aQ\u0006\u001cK5vSZ\u0005p*\u000eAKy\bq\u001cQ\\D\rv\u0013\u0005\u000by";
        objectArray[118] = "\rg\u0014}yB\u001f4\u001cgGE\u00070\u0016c?P\u00074\u0016s69\u0004:\u0016t5HB7\u0015iG_\u0012!\u001cv I\u00190\u000f\u0018>Z\u001b5\u0002ixW\u0018(p";
        objectArray[119] = "?q[fDbbp\nmt\u0549\u0005 \u0017nM34!\u0016j\u0013]";
        objectArray[120] = "Z]T\u0019zU\u0007\\\u0005\u0012J\u05e6`UXU-\u0013\u0011\u000b\u000fT7";
        objectArray[121] = "{t2\u000b\f\r&uc\u0000<\u03f0A%~\u0003\u0005\\p$\u007f\u0007[";
        objectArray[122] = "\fy|AF\u0016Qx-Jv@6-.\u000b\u0006DFq&L\u000f)\ryz@\u001bYQq=Iv";
        objectArray[123] = "$[X}/PbV[`]j\fqx\u0011$B;TL`bO8I";
        objectArray[124] = "H08\n/Y[-/\u0007RV_?U\u001e2\u0007_bo\u0002*\\SS";
        objectArray[125] = "C*t#`\u0014\u00021pH7\u0014O (3Z]\u0003y&t3R@\"tHc\u000b]0+0f\u0000@xL";
        objectArray[126] = "6`\u0016\u000bZM)g\u001d\u00023_$c\u0000\u0002tOMa\u0012\u0017_O*w\u0019\u0006L!6`\u0016\u000bZM)g\u001d\u00023";
        objectArray[127] = "Dh%e*<Cqqb\u001bmAo#DgnE\t*f{gC3v;f9 0)jbdX5\"w*\u0003\u0019o ||{\u001cd=4\u001beOq#k|sD`0\u0005";
        objectArray[128] = "w)\u001dRD[#{\u000bMuZ*:2J\u0011H*F\\\u0012E_{/SQ\u001e\rG";
        objectArray[129] = "\u00038)\u001eM_^9x\u0015}\u04359;/\u0010\u0013YBm/Q\u0002";
        objectArray[130] = "}u2\t\u0007C|t6Wi\u0013?i1Y\u0015\u00159\u0004zU\u0016K|g;QX\u0012C";
        objectArray[131] = "\u0001%O\u001c\\IH$\u0006_[4\u021d\u001dMZ\u0000J_`\u0004[I\tX";
        objectArray[132] = "\u000b[aPhU^X \u0003\u0001\u0003\u000f]\u0016\u0007}\r\u001e@6\u001aZ\u000b\u0018]6\r\u0001\r\u001fL=\u0019a\u0005\u0019\u001a0a?\u001d\u001b\u00185P>\u001c\u001fF[";
        objectArray[133] = "Bp\u001cR\t\u007f\\u\u0002R{a]`<B\u001db]f\u000bU{\u007fSq\u0016R\u0019lNf\u001b/";
        objectArray[134] = "~V7!\n\u0015$\u0001:0Fq)\t&.\u0017&zXrr{Hy\u0014 ;\u001f\u0012.\u00191w";
        objectArray[135] = "I3ZQPD\u00142\u000bZ`\u0553sb\u001eI\u0012\u0015\u0001b\u001c\u001a\u0012";
        objectArray[136] = "\u0007a1G\u0014\rZ``L$\u051d=0u_V\\O0w\fV";
        objectArray[137] = "X\u001dB86 Z[\u001ayW!KC\u0014\u000e0&GK\u0019#>&GB\u001eHn`]G\u0004&>aKDIH9%GLF15%CNx,7f@\u0014B0/=L%";
        objectArray[138] = "+\f)g\t]v\rxl9\u04a6\u0011\u0005{nU\fv\u0013p\u007fF";
        objectArray[139] = "\"G\u0017:\n\u007f\u007fFF1:\u0416\u0018\u0016S\"H.j\u0016QqH";
        objectArray[140] = "Zy\u0002OLQZx\u0010\u00173\u02880k\u0018\u0013\r_Ak\u0019\u0001U";
        objectArray[141] = "%Zp3cgx[!8S\u01a9\u001fYv==ad\u000fv|,";
        objectArray[142] = "\u0001e\u0013\ra^\\dB\u0006Q\u0097;4W\u0015#\u000fI4UF#";
        objectArray[143] = "U{#_^O\bzrTn\u025eox%Q\u0000I\u0014.%\u0010\u0011";
        objectArray[144] = "1uR\u0018u>coO\f\u0019;9sV\u000bG<9iRw$ed)\u0002\fa//w?";
        objectArray[145] = "6<C\u0002}8?=@]Bh9:g\u001b8f2)<\t=f=xE\u0005=b?F";
        objectArray[146] = "?\u0016\u000bT^\u007fb\u0017Z_n\u03af\u0005\u0003XH\u000b~u\u0000]L\u001c";
        objectArray[147] = "'fdQxY '1]\u001b\u0123\u001ai7\u000epZc(,\n\u001bY|w-Qc\\wje6";
        objectArray[148] = "0\u0000p8\u007fT6\u0006}\"\u000f]>\fv$X\n`[.H`H P\"paTa_";
        objectArray[149] = "r\u000bv3\u000e\u0017d\u00123718]?\u000f\u001cu/\u0014\u001f<`ZYe\t%%^";
        objectArray[150] = "r<^$\u000e[gv[?iWfz\r<\u0012:/6T2US u\u000f`i\u0003yh\u001d?\u0011\u0006ruUX";
        objectArray[151] = "M:9z>\fR=2sW\u0001P!\fw3\u001d[]4q/\fX:\"z>\u001f6";
        objectArray[152] = "\u0010hq\u0015KHFh0\u0004rH\u0011/P\u001a\tR\u00162j\u001a\u000eB|.1\u001e\u0013\f\u0019.n\u0012M3\u0010hq\u0015KHFh0\u0004r";
        objectArray[153] = ":l\u0019t;F|\"\u001a1izm2\u0018)9-:hNvUC<?L#i\u0005r<\tq";
        objectArray[154] = "$\u0004'\u0019\u0018`1N\"\u0002\u007fd$C}\u0002\u0013Vt\u0003\"Z\u007fc3@xZ@j2C'e";
        objectArray[155] = "g\f6\u000bGf:\rg\u0000w\u012b]\u0004:G\u0010 ,ZmF\nY;\fs\u0016\u0019>-\u0007b\u0005w==_mKM!%\u0004az";
        objectArray[156] = "J\u0003_Pfl\u0017\u0002\u000e[V\u0237p\u0000Y^8j\u000bVY\u001f)";
        objectArray[157] = "\u000bgr/-\f\u000e&|-il\u0569^(%z\u0015U&-.g]2";
        objectArray[158] = "h\f\u0006K^15\rW@nKR\u000f\u0000E\u00007)Y\u0000\u0004\u0011";
        objectArray[159] = "\u0004RmRH\u0015YS<Yx\u01d3>\u0004n\u0018CW\u0001On\u0018FR";
        objectArray[160] = "(\u0016\u0007#5$zWC l\u0014\u03dd-I/=\u007f+T\b49\u0014(KW5bl-@J}\u0005k+D\t u+wM\u0002Lz.x\u001cT<:rq\u00178+4)vTIuc(l-";
        objectArray[161] = "yVx5\u0000nxJ9:03{Qgc\\\u0001+\u0012<507k@a|P?m\u0016l\u0004\rf/\u0010:\u007fH,dN\u0007";
        objectArray[162] = "x\u001cX\u001a&M\u007f]\r\u0016E\u04adE\u0013\u000bE.N<R\u0010AEM#\r\u0011\u001a=H(\u0010Y}";
        objectArray[163] = "%.\"96^x/s2\u0006\u000e\u001f/&+o\u000ea- :v";
        objectArray[164] = "~\u0010\u001f)25 G\u001e3K!t]B)'\u0013 \u001e\u001dqtDhB\u001a%q=)Y\u001eN";
        objectArray[165] = "&\u0016,'^C}R'8nY<ef;\u0003^++r%\u000fQyR~%\u000bSG\u0012z5\u0017_?\u0017q(_8";
        objectArray[166] = "Gnm1t\bYov.\u000f\u000bOPb/m\u001eT7d)`\u0004";
        Object[] objectArray2 = objectArray;
        objectArray[167] = "Hr\u000e7S\u0001\u0013'OpM>\f3R\"OS+,B\"O_\u0016->,\u0002\u0003\u00162OrU\u0002\fK\u0003{\n\u0003L0F1A]q/^wU\u000fK3F,Y>";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = HoleFiller.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                HoleFiller.k[n] = clazz = Class.forName(HoleFiller.l[n]);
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
        Field field = HoleFiller.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = HoleFiller.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = HoleFiller.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = HoleFiller.l[n];
            int n2 = string.indexOf(8);
            Class clazz = HoleFiller.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HoleFiller.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HoleFiller.o(clazz3, string2, clazz2)) != null) {
                    HoleFiller.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HoleFiller.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HoleFiller.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HoleFiller.D(838520759466144L, 0L);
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
        Method method = HoleFiller.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = HoleFiller.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = HoleFiller.C(l, l2);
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
                String string2 = HoleFiller.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = HoleFiller.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HoleFiller.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HoleFiller.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        HoleFiller.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HoleFiller.D(838520759466144L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HoleFiller.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HoleFiller.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HoleFiller.D(838520759466144L, 0L);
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
            if (c == 'X' || c == '\u00e3' || c == 'H' || c == '\u00f5') {
                field = HoleFiller.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = HoleFiller.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = HoleFiller.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/HoleFiller" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(HoleFiller.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HoleFiller.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(HoleFiller.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

