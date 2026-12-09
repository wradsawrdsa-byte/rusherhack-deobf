/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.theme.ThemeBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.ScaledElementBaseImpl;
import org.rusherhack.client.impl.HudHandlerBaseImpl;
import org.rusherhack.client.impl.WindowHandlerBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl32;
import org.rusherhack.client.impl.GlobalsImpl8;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$168;
import org.rusherhack.client.impl.Rusherhack$277;
import org.rusherhack.client.impl.Rusherhack$312;
import org.rusherhack.client.impl.ClickGUI;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ThemeBaseImpl
extends ThemeBase {
    private final NumberSetting<Float> string44;
    private final NumberSetting<Float> field421;
    public static final BooleanSetting string149;
    private final EnumSetting<Rusherhack$277> field89;
    public static final BooleanSetting string145;
    public static final BooleanSetting invoke115;
    public static final BooleanSetting field513;
    private Object field616;
    private final BooleanSetting string34;
    public static final NumberSetting<Integer> invoke27;
    public static final boolean field633;
    private final NullSetting field417;
    public static ThemeBaseImpl field614;
    public static final BooleanSetting field247;
    private Object field130;
    private final WindowHandlerBaseImpl method20;
    private final BooleanSetting field485;
    public static final NumberSetting<Float> field148;
    private final Timer field52;
    public static final BooleanSetting string161;
    private static final NullSetting invoke90;
    public static final EnumSetting<Rusherhack$168> field617;
    public static final BooleanSetting field561;
    public static final NumberSetting<Integer> method47;
    private final NumberSetting<Integer> string14;
    private final BooleanSetting field119;
    private final BooleanSetting field566;
    private static final NullSetting invoke86;
    private static boolean field559;
    private final HudHandlerBaseImpl invoke44;
    private final RusherhackImpl32 string103;
    private static final long c;
    private static final String[] h;
    private static final String[] i;
    private static final Map j;
    private static final long[] n;
    private static final Integer[] o;
    private static final Map p;
    private static final Object[] u;
    private static final String[] v;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe(stage=Stage.POST)
    private void field335(EventRender2D eventRender2D) {
        Object object;
        Object object2;
        ThemeBaseImpl c_632E92;
        long l;
        block65: {
            Object object3;
            block66: {
                Object object4;
                Object object5;
                CallSite callSite;
                block64: {
                    block63: {
                        Object object6;
                        Object object7;
                        block62: {
                            CallSite callSite2;
                            ThemeBaseImpl c_632E922;
                            block60: {
                                block61: {
                                    Object object8;
                                    block57: {
                                        block58: {
                                            block59: {
                                                CallSite callSite3;
                                                block55: {
                                                    block56: {
                                                        ThemeBaseImpl c_632E923;
                                                        ThemeBaseImpl c_632E924;
                                                        block52: {
                                                            block53: {
                                                                block54: {
                                                                    Object object9;
                                                                    block50: {
                                                                        block51: {
                                                                            l = c ^ 0x21E49CF4148FL;
                                                                            callSite = ThemeBaseImpl.g("\u00df", (long)4863539059253963468L, (long)l);
                                                                            c_632E92 = object7;
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            object9 = ThemeBaseImpl.g("\u00d4", (long)4850328808444867548L, (long)l);
                                                                                            if (callSite != null) break block50;
                                                                                            if (object9 == false) break block51;
                                                                                        }
                                                                                        catch (class_151 class_1512) {
                                                                                            throw ThemeBaseImpl.g("\u00df", (Object)class_1512, (long)4859392432633852887L, (long)l);
                                                                                        }
                                                                                        object9 = ThemeBaseImpl.g("\u00c2", (Object)ThemeBaseImpl.g("\u00d4", (long)4851294545301416270L, (long)l), (long)4850183949176097135L, (long)l) instanceof GlobalsImpl8;
                                                                                        if (callSite != null) break block50;
                                                                                    }
                                                                                    catch (class_151 class_1513) {
                                                                                        throw ThemeBaseImpl.g("\u00df", (Object)class_1513, (long)4859392432633852887L, (long)l);
                                                                                    }
                                                                                    if (object9 == false) break block51;
                                                                                }
                                                                                catch (class_151 class_1514) {
                                                                                    throw ThemeBaseImpl.g("\u00df", (Object)class_1514, (long)4859392432633852887L, (long)l);
                                                                                }
                                                                                object9 = 3 & 5;
                                                                                break block50;
                                                                            }
                                                                            catch (class_151 class_1515) {
                                                                                throw ThemeBaseImpl.g("\u00df", (Object)class_1515, (long)4859392432633852887L, (long)l);
                                                                            }
                                                                        }
                                                                        object9 = false;
                                                                    }
                                                                    object3 = object9;
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                ThemeBaseImpl c_632E923 = c_632E92;
                                                                                c_632E923 = c_632E923;
                                                                                c_632E923 = c_632E925;
                                                                                if (callSite != null) break block52;
                                                                                if (ThemeBaseImpl.g("\u00c2", (Object)c_632E924, (long)4848603756438493040L, (long)l) == ThemeBaseImpl.g("\u00c2", (Object)c_632E923, (long)4845993128064552923L, (long)l)) break block53;
                                                                            }
                                                                            catch (class_151 class_1516) {
                                                                                throw ThemeBaseImpl.g("\u00df", (Object)class_1516, (long)4859392432633852887L, (long)l);
                                                                            }
                                                                            if (object3 == false) break block54;
                                                                        }
                                                                        catch (class_151 class_1517) {
                                                                            throw ThemeBaseImpl.g("\u00df", (Object)class_1517, (long)4859392432633852887L, (long)l);
                                                                        }
                                                                        long unused1 = 0x4AC86A5970908CF2L ^ l;
                                                                        unused1 = 0x3CAC77A9F74F61D5L ^ l;
                                                                        Object[] objectArray = new Object[4 ^ 5];
                                                                        objectArray[3 >> 2] = new Exception();
                                                                        ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00d4", (long)4863808835983107491L, (long)l), (Object)((long)ThemeBaseImpl.g("\u00df", (long)4849877116154066785L, (long)l) + " TOOLTIP DEBUG 1: " + (String)((Object)ThemeBaseImpl.g("\u00df", (Object)ThemeBaseImpl.g("\u00c2", (Object)c_632E92, (long)4848603756438493040L, (long)l), (long)4862060313108054914L, (long)l)) + " <- " + (String)((Object)ThemeBaseImpl.g("\u00df", (Object)ThemeBaseImpl.g("\u00c2", (Object)c_632E92, (long)4845993128064552923L, (long)l), (long)4862060313108054914L, (long)l))), (Object)objectArray, (long)4846301083324629865L, (long)l);
                                                                    }
                                                                    catch (class_151 class_1518) {
                                                                        throw ThemeBaseImpl.g("\u00df", (Object)class_1518, (long)4859392432633852887L, (long)l);
                                                                    }
                                                                }
                                                                ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00c2", (Object)c_632E92, (long)4861284618605957752L, (long)l), (long)4863503869147981672L, (long)l);
                                                            }
                                                            ThemeBaseImpl c_632E923 = c_632E92;
                                                            c_632E923 = c_632E923;
                                                            c_632E923 = c_632E926;
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    ThemeBaseImpl.g("L", (Object)c_632E923, (Object)ThemeBaseImpl.g("\u00c2", (Object)c_632E924, (long)4848603756438493040L, (long)l), (long)4845993128064552923L, (long)l);
                                                                    callSite3 = ThemeBaseImpl.g("\u00c2", (Object)c_632E924, (long)4848603756438493040L, (long)l);
                                                                    if (callSite != null) break block55;
                                                                    if (callSite3 != null) break block56;
                                                                }
                                                                catch (class_151 class_1519) {
                                                                    throw ThemeBaseImpl.g("\u00df", (Object)class_1519, (long)4859392432633852887L, (long)l);
                                                                }
                                                                if (object3 == false) return;
                                                            }
                                                            catch (class_151 class_15110) {
                                                                throw ThemeBaseImpl.g("\u00df", (Object)class_15110, (long)4859392432633852887L, (long)l);
                                                            }
                                                            long unused2 = 0x158CAC183E99356CL ^ l;
                                                            ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00d4", (long)4863808835983107491L, (long)l), (Object)((long)ThemeBaseImpl.g("\u00df", (long)4849877116154066785L, (long)l) + " TOOLTIP DEBUG 2:"), (long)4861886980410093955L, (long)l);
                                                            return;
                                                        }
                                                        catch (class_151 class_15111) {
                                                            throw ThemeBaseImpl.g("\u00df", (Object)class_15111, (long)4859392432633852887L, (long)l);
                                                        }
                                                    }
                                                    callSite3 = ThemeBaseImpl.g("\u00c2", (Object)c_632E92, (long)4848603756438493040L, (long)l);
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                object8 = callSite3 instanceof Setting;
                                                                if (callSite != null) break block57;
                                                                if (!object8) break block58;
                                                            }
                                                            catch (class_151 class_15112) {
                                                                throw ThemeBaseImpl.g("\u00df", (Object)class_15112, (long)4859392432633852887L, (long)l);
                                                            }
                                                            object8 = ThemeBaseImpl.g("l", (Object)((Boolean)((Object)ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00c2", (Object)c_632E92, (long)4848344808680148375L, (long)l), (long)4846157543730851207L, (long)l))), (long)4860839457536431172L, (long)l);
                                                            if (callSite != null) break block59;
                                                        }
                                                        catch (class_151 class_15113) {
                                                            throw ThemeBaseImpl.g("\u00df", (Object)class_15113, (long)4859392432633852887L, (long)l);
                                                        }
                                                        if (!object8) return;
                                                    }
                                                    catch (class_151 class_15114) {
                                                        throw ThemeBaseImpl.g("\u00df", (Object)class_15114, (long)4859392432633852887L, (long)l);
                                                    }
                                                    ThemeBaseImpl c_632E927 = c_632E92;
                                                    object8 = ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00c2", (Object)c_632E927, (long)4861284618605957752L, (long)l), (double)((double)(ThemeBaseImpl.g("l", (Object)((Float)((Object)ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00c2", (Object)c_632E927, (long)4862485317624503940L, (long)l), (long)4846157543730851207L, (long)l))), (long)4849188499882022254L, (long)l) * 1000.0f)), (long)4861160901554383654L, (long)l);
                                                }
                                                catch (class_151 class_15115) {
                                                    throw ThemeBaseImpl.g("\u00df", (Object)class_15115, (long)4859392432633852887L, (long)l);
                                                }
                                            }
                                            try {
                                                if (callSite != null) break block57;
                                                if (object8) break block58;
                                                return;
                                            }
                                            catch (class_151 class_15116) {
                                                throw ThemeBaseImpl.g("\u00df", (Object)class_15116, (long)4859392432633852887L, (long)l);
                                            }
                                        }
                                        try {
                                            ThemeBaseImpl c_632E922 = c_632E92;
                                            c_632E922 = c_632E922;
                                            callSite2 = ThemeBaseImpl.g("\u00c2", (Object)c_632E928, (long)4861284618605957752L, (long)l);
                                            if (callSite != null) break block60;
                                            object8 = ThemeBaseImpl.g("l", (Object)callSite2, (double)((double)(ThemeBaseImpl.g("l", (Object)((Float)((Object)ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00c2", (Object)c_632E922, (long)4861798376617287557L, (long)l), (long)4846157543730851207L, (long)l))), (long)4849188499882022254L, (long)l) * 1000.0f)), (long)4861160901554383654L, (long)l);
                                        }
                                        catch (class_151 class_15117) {
                                            throw ThemeBaseImpl.g("\u00df", (Object)class_15117, (long)4859392432633852887L, (long)l);
                                        }
                                    }
                                    try {
                                        try {
                                            if (object8) break block61;
                                            if (object3 == false) return;
                                        }
                                        catch (class_151 class_15118) {
                                            throw ThemeBaseImpl.g("\u00df", (Object)class_15118, (long)4859392432633852887L, (long)l);
                                        }
                                        long unused3 = 0x283E4B597719AB14L ^ l;
                                        ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00d4", (long)4863808835983107491L, (long)l), (Object)((long)ThemeBaseImpl.g("\u00df", (long)4849877116154066785L, (long)l) + " TOOLTIP DEBUG 4:"), (long)4861886980410093955L, (long)l);
                                        return;
                                    }
                                    catch (class_151 class_15119) {
                                        throw ThemeBaseImpl.g("\u00df", (Object)class_15119, (long)4859392432633852887L, (long)l);
                                    }
                                }
                                ThemeBaseImpl c_632E922 = c_632E92;
                                c_632E922 = c_632E922;
                                callSite2 = ThemeBaseImpl.g("\u00c2", (Object)c_632E929, (long)4848603756438493040L, (long)l);
                            }
                            object7 = callSite2.toString();
                            object6 = object5 = ThemeBaseImpl.g("\u00c2", (Object)c_632E922, (long)4848603756438493040L, (long)l);
                            try {
                                try {
                                    if (callSite != null) break block62;
                                    if (!(object6 instanceof IFeature)) break block63;
                                }
                                catch (class_151 class_15120) {
                                    throw ThemeBaseImpl.g("\u00df", (Object)class_15120, (long)4859392432633852887L, (long)l);
                                }
                                object6 = object5;
                            }
                            catch (class_151 class_15121) {
                                throw ThemeBaseImpl.g("\u00df", (Object)class_15121, (long)4859392432633852887L, (long)l);
                            }
                        }
                        IFeature iFeature = (IFeature)object6;
                        object7 = ThemeBaseImpl.g("l", (Object)iFeature, (long)4846508832090227925L, (long)l);
                    }
                    try {
                        object4 = object7;
                        if (callSite != null) break block64;
                        if (object4 == null) return;
                    }
                    catch (class_151 class_15122) {
                        throw ThemeBaseImpl.g("\u00df", (Object)class_15122, (long)4859392432633852887L, (long)l);
                    }
                    object4 = object7;
                }
                try {
                    if (ThemeBaseImpl.g("l", (Object)object4, (long)4861991233403058750L, (long)l) != false) {
                        return;
                    }
                }
                catch (class_151 class_15123) {
                    throw ThemeBaseImpl.g("\u00df", (Object)class_15123, (long)4859392432633852887L, (long)l);
                }
                object2 = 1.0f;
                CallSite callSite4 = ThemeBaseImpl.g("\u00c2", (Object)ThemeBaseImpl.g("\u00d4", (long)4851294545301416270L, (long)l), (long)4850183949176097135L, (long)l);
                try {
                    object = callSite4 instanceof GlobalsImpl8;
                    if (callSite != null) break block65;
                    if (!object) break block66;
                }
                catch (class_151 class_15124) {
                    throw ThemeBaseImpl.g("\u00df", (Object)class_15124, (long)4859392432633852887L, (long)l);
                }
                object5 = (GlobalsImpl8)((Object)callSite4);
                object2 = ThemeBaseImpl.g("l", (Object)object5, (long)4861933254982792506L, (long)l);
            }
            object = object3;
        }
        try {
            if (object) {
                long unused4 = 0xEF400E0CB43F398L ^ l;
                ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00d4", (long)4863808835983107491L, (long)l), (Object)((long)ThemeBaseImpl.g("\u00df", (long)4849877116154066785L, (long)l) + " TOOLTIP DEBUG 5: " + (String)object7 + " " + object2), (long)4861886980410093955L, (long)l);
            }
        }
        catch (class_151 class_15125) {
            throw ThemeBaseImpl.g("\u00df", (Object)class_15125, (long)4859392432633852887L, (long)l);
        }
        ThemeBaseImpl.g("l", (Object)c_632E92, (Object)ThemeBaseImpl.g("l", (Object)eventRender2D, (long)4851278021944338792L, (long)l), (Object)object7, (double)ThemeBaseImpl.g("\u00df", (long)4863857603169704617L, (long)l), (double)ThemeBaseImpl.g("\u00df", (long)4860665225286887506L, (long)l), (float)object2, (long)4863325719984507289L, (long)l);
        ThemeBaseImpl.g("L", (Object)c_632E92, null, (long)4848603756438493040L, (long)l);
    }

    private static /* synthetic */ void lambda$static$0(Boolean bl) {
        long l = c ^ 0x5CADB11A1BE0L;
        field559 = 3 & 5;
    }

    private void X(class_332 object, String string, double d, double d2, float f) {
        block18: {
            CallSite callSite;
            CallSite callSite2;
            CallSite callSite3;
            CallSite callSite4;
            long l;
            block15: {
                double d3;
                Object object2;
                ThemeBaseImpl c_632E92;
                block17: {
                    double d4;
                    double d5;
                    block16: {
                        CallSite callSite5;
                        CallSite callSite6;
                        l = c ^ 0x6C4A55B89A9L;
                        callSite4 = ThemeBaseImpl.g("\u00df", (long)-2424937566206789654L, (long)l);
                        c_632E92 = callSite7;
                        try {
                            if (ThemeBaseImpl.g("l", (Object)((Boolean)((Object)ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00c2", (Object)c_632E92, (long)-2422472632403537171L, (long)l), (long)-2420924784800452447L, (long)l))), (long)-2426581911661524638L, (long)l) == false) {
                                return;
                            }
                        }
                        catch (class_151 class_1512) {
                            throw ThemeBaseImpl.g("\u00df", (Object)class_1512, (long)-2425715564112302351L, (long)l);
                        }
                        callSite3 = ThemeBaseImpl.g("l", (Object)object, (long)-2420097292910426185L, (long)l);
                        callSite2 = ThemeBaseImpl.g("\u00df", (long)-2421502546949541231L, (long)l);
                        CallSite callSite7 = ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00df", (long)-2421750448571096828L, (long)l), (long)-2420238934106758983L, (long)l);
                        double d6 = (double)ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00d4", (long)-2416913957192944536L, (long)l), (long)-2422189247421784220L, (long)l), (long)-2420745724238749635L, (long)l);
                        try {
                            callSite6 = ThemeBaseImpl.g("l", (Object)((Boolean)((Object)ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00c2", (Object)c_632E92, (long)-2422055972441959552L, (long)l), (long)-2420924784800452447L, (long)l))), (long)-2426581911661524638L, (long)l) != false ? ThemeBaseImpl.g("l", (Object)callSite7, (Object)string, (double)(d6 / (double)f / 4.0), (long)-2422270514001845214L, (long)l) : ThemeBaseImpl.g("\u00df", string, (long)-2421290124063139618L, (long)l);
                        }
                        catch (class_151 class_1513) {
                            throw ThemeBaseImpl.g("\u00df", (Object)class_1513, (long)-2425715564112302351L, (long)l);
                        }
                        callSite = callSite6;
                        object2 = 0.0;
                        d3 = 4.0;
                        CallSite callSite8 = callSite5 = ThemeBaseImpl.g("l", (Object)callSite, (long)-2421045507804995944L, (long)l);
                        while (ThemeBaseImpl.g("l", (Object)callSite8, (long)-2425099558311070248L, (long)l) != false) {
                            String string2 = (String)((Object)ThemeBaseImpl.g("l", (Object)callSite5, (long)-2424771528540671290L, (long)l));
                            object2 = ThemeBaseImpl.g("\u00df", (double)object2, (double)(ThemeBaseImpl.g("l", (Object)callSite7, (Object)string2, (long)-2427027373231811710L, (long)l) + 10.0), (long)-2418464867128137984L, (long)l);
                            d3 += ThemeBaseImpl.g("l", (Object)callSite7, (long)-2419936106223821115L, (long)l) + 1.0;
                            try {
                                if (callSite4 == null) {
                                    callSite8 = callSite5;
                                    continue;
                                }
                                break block15;
                            }
                            catch (class_151 class_1514) {
                                throw ThemeBaseImpl.g("\u00df", (Object)class_1514, (long)-2425715564112302351L, (long)l);
                            }
                        }
                        try {
                            try {
                                d5 = d + object2 * (double)f;
                                d4 = d6;
                                if (callSite4 != null) break block16;
                                if (!(d5 > d4)) break block17;
                            }
                            catch (class_151 class_1515) {
                                throw ThemeBaseImpl.g("\u00df", (Object)class_1515, (long)-2425715564112302351L, (long)l);
                            }
                            double d7 = d;
                            d5 = d7;
                            d4 = d7 + object2 * (double)f - d6;
                        }
                        catch (class_151 class_1516) {
                            throw ThemeBaseImpl.g("\u00df", (Object)class_1516, (long)-2425715564112302351L, (long)l);
                        }
                    }
                    d = d5 - d4;
                }
                ThemeBaseImpl.g("l", (Object)callSite3, (long)-2419263811285572933L, (long)l);
                ThemeBaseImpl.g("l", (Object)callSite3, (float)((float)d), (float)((float)d2), (long)-2419140054789788148L, (long)l);
                float f2 = f;
                ThemeBaseImpl.g("l", (Object)callSite3, (float)f2, (float)f2, (long)-2422155537060102872L, (long)l);
                ThemeBaseImpl.g("l", (Object)callSite3, (float)0.0f, (float)6.0f, (long)-2419140054789788148L, (long)l);
                ThemeBaseImpl.g("l", (Object)callSite2, (Object)object, (Object)callSite7, (long)-2425528963362273473L, (long)l);
                ThemeBaseImpl.g("l", (Object)callSite7, (boolean)ThemeBaseImpl.g("l", (Object)((Boolean)((Object)ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00c2", (Object)ThemeBaseImpl.g("\u00d4", (long)-2423451114432637701L, (long)l), (long)-2422839523865583256L, (long)l), (long)-2420924784800452447L, (long)l))), (long)-2426581911661524638L, (long)l), (long)-2425594598089868169L, (long)l);
                ThemeBaseImpl.g("l", (Object)callSite2, (double)0.0, (double)0.0, (double)object2, (double)d3, (float)1.0f, (int)ThemeBaseImpl.g("\u00df", (int)ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00d4", (long)-2421882374861450205L, (long)l), (long)-2420498260842294729L, (long)l), (int)ThemeBaseImpl.g("l", (Object)((Integer)((Object)ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("\u00c2", (Object)c_632E92, (long)-2424572897492010400L, (long)l), (long)-2420924784800452447L, (long)l))), (long)-2418953568876465671L, (long)l), (long)-2426396868235287026L, (long)l), (int)ThemeBaseImpl.g("l", (Object)ThemeBaseImpl.g("l", (Object)c_632E92, (long)-2418821452100830991L, (long)l), (long)-2420498260842294729L, (long)l), (long)-2423817244402213879L, (long)l);
            }
            ThemeBaseImpl.g("l", (Object)callSite3, (float)6.0f, (float)3.0f, (long)-2419140054789788148L, (long)l);
            double d8 = 0.0;
            object = ThemeBaseImpl.g("l", (Object)callSite, (long)-2421045507804995944L, (long)l);
            Object object3 = object;
            while (ThemeBaseImpl.g("l", (Object)object3, (long)-2425099558311070248L, (long)l) != false) {
                string = (String)((Object)ThemeBaseImpl.g("l", (Object)object, (long)-2424771528540671290L, (long)l));
                if (callSite4 == null) {
                    object3 = object;
                    ThemeBaseImpl.g("l", (Object)callSite7, (Object)string, (double)0.0, (double)d8, (int)-1, (long)-2426874804203132783L, (long)l);
                    d8 += ThemeBaseImpl.g("l", (Object)callSite7, (long)-2419936106223821115L, (long)l) + 1.0;
                    continue;
                }
                break block18;
            }
            ThemeBaseImpl.g("l", (Object)callSite2, (long)-2426605883755429050L, (long)l);
            ThemeBaseImpl.g("l", (Object)callSite3, (long)-2423396318596469491L, (long)l);
        }
    }

    public RusherhackImpl32 field70() {
        long l = c ^ 0x17B5B040011BL;
        return this.string103;
    }

    @Subscribe
    private void field142(EventRusherHack$PostInit object) {
        block9: {
            boolean bl;
            block8: {
                Object object2;
                long l = c ^ 0x718936D6EEE9L;
                String[] stringArray = Rusherhack$168.field85();
                ThemeBaseImpl c_632E92 = object2;
                object2 = object;
                object = c_632E92;
                try {
                    try {
                        bl = field559;
                        if (stringArray != null) break block8;
                        if (!bl) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw ThemeBaseImpl.a(class_1512);
                    }
                    float f = ((Float)ClickGUI.field95.getValue()).floatValue() - 1.0f;
                    bl = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                }
                catch (class_151 class_1513) {
                    throw ThemeBaseImpl.a(class_1513);
                }
            }
            try {
                if (bl) {
                    field513.setValue((2 & 5) != 0);
                }
            }
            catch (class_151 class_1514) {
                throw ThemeBaseImpl.a(class_1514);
            }
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public WindowHandlerBase getWindowHandler() {
        long l = c ^ 0xB7483E40565L;
        return this.method20;
    }

    public ThemeBaseImpl() {
        super(Animation.$("<enc:71c9e0a4>"), Pair.$("<enc:5e5d9244>"), new Color(3 & 4, (int)100, (int)255, (int)200));
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = c ^ 0x5B936CE516A6L;
                    String[] stringArray = Rusherhack$168.field85();
                    long unused0 = 0xFCFACA02EBC0529L ^ l;
                    long unused1 = 0x279403C3BB1C2A67L ^ l;
                    ThemeBaseImpl c_632E92 = this;
                    this.string103 = new RusherhackImpl32(this);
                    ThemeBaseImpl c_632E922 = this;
                    c_632E92.invoke44 = new HudHandlerBaseImpl(this);
                    ThemeBaseImpl c_632E923 = this;
                    this.method20 = new WindowHandlerBaseImpl(this);
                    ThemeBaseImpl c_632E924 = this;
                    long unused2 = 0x714BE12D5F6BE444L ^ l;
                    this.string34 = new BooleanSetting(Animation.$("<enc:20f8bc45>"), (2 ^ 3) != 0);
                    ThemeBaseImpl c_632E925 = this;
                    long unused3 = 0x3FCA6E30A6FA1305L ^ l;
                    this.string44 = new NumberSetting<Float>(Pair.$("m-E)P"), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f)).incremental(0.1f);
                    ThemeBaseImpl c_632E926 = this;
                    long unused4 = 0x21EBFD92FBFBDF6FL ^ l;
                    this.field485 = new BooleanSetting(Animation.$("<enc:268f0cd1>"), 3 >> 1);
                    ThemeBaseImpl c_632E927 = this;
                    long unused5 = 0x76820BF586A552F1L ^ l;
                    this.field421 = new NumberSetting<Float>(Pair.$("m-E)P"), Float.valueOf(0.5f), Float.valueOf(0.0f), Float.valueOf(1.0f)).incremental(0.1f);
                    ThemeBaseImpl c_632E928 = this;
                    long unused6 = 0x6E46ED6CF0FEB229L ^ l;
                    this.field566 = new BooleanSetting(Animation.$("<enc:18fd1464>"), (3 & 5) != 0);
                    ThemeBaseImpl c_632E929 = this;
                    long unused7 = 0x3EF4C2F3804560F2L ^ l;
                    this.string14 = new NumberSetting<Integer>(Pair.$("f8H+@<P"), (int)200, 5 >> 3, (int)255);
                    ThemeBaseImpl c_632E9210 = this;
                    long unused8 = 0x273086EF40266C4AL ^ l;
                    this.field119 = new BooleanSetting(Animation.$("<enc:2a806a8d>"), (2 ^ 3) != 0);
                    ThemeBaseImpl c_632E9211 = this;
                    long unused9 = 0x4395C4228568292BL ^ l;
                    this.field417 = new NullSetting(Pair.$("~!G,F?Z"));
                    ThemeBaseImpl c_632E9212 = this;
                    long unused10 = 0x336259A3F2D07B41L ^ l;
                    this.field89 = new EnumSetting<Rusherhack$277>(Animation.$("<enc:4ffff10c>"), Rusherhack$277.BOTTOM).onChange(object -> {
                        block9: {
                            Object object2;
                            Object object3;
                            String[] stringArray;
                            block8: {
                                long l = c ^ 0x2593646FA179L;
                                stringArray = Rusherhack$168.field85();
                                object3 = object;
                                object = RusherhackImpl49.field381.invoke15().getWindowHandler();
                                object2 = object;
                                try {
                                    try {
                                        if (stringArray != null) break block8;
                                        if (!(object2 instanceof WindowHandlerBaseImpl)) return;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ThemeBaseImpl.a(class_1512);
                                    }
                                    object2 = object;
                                }
                                catch (class_151 class_1513) {
                                    throw ThemeBaseImpl.a(class_1513);
                                }
                            }
                            object = ((WindowHandlerBaseImpl)object2).field309();
                            try {
                                try {
                                    if (stringArray != null) return;
                                    if (object3 != Rusherhack$277.TOP) break block9;
                                }
                                catch (class_151 class_1514) {
                                    throw ThemeBaseImpl.a(class_1514);
                                }
                                ((ScaledElementBaseImpl)object).field398(Rusherhack$312.TOP);
                                return;
                            }
                            catch (class_151 class_1515) {
                                throw ThemeBaseImpl.a(class_1515);
                            }
                        }
                        ((ScaledElementBaseImpl)object).field398(Rusherhack$312.BOTTOM);
                    });
                    String[] stringArray2 = stringArray;
                    try {
                        try {
                            ThemeBaseImpl c_632E9213 = this;
                            c_632E9213.field52 = new Timer();
                            this.field616 = null;
                            this.field130 = null;
                            field614 = this;
                            Setting[] settingArray = new Setting[3 & 5];
                            settingArray[5 >> 3] = this.field421;
                            ThemeBaseImpl.g("l", (Object)this.field485, (Object)settingArray, (long)4708651308923022796L, (long)l);
                            Setting[] settingArray2 = new Setting[5];
                            settingArray2[3 >> 2] = this.string44;
                            settingArray2[2 ^ 3] = this.field485;
                            settingArray2[2] = this.field566;
                            settingArray2[3] = this.string14;
                            settingArray2[4] = this.field119;
                            ThemeBaseImpl.g("l", (Object)this.string34, (Object)settingArray2, (long)4708651308923022796L, (long)l);
                            Setting[] settingArray3 = new Setting[3 & 5];
                            settingArray3[3 >> 2] = this.field89;
                            ThemeBaseImpl.g("l", (Object)this.field417, (Object)settingArray3, (long)4708651308923022796L, (long)l);
                            Setting[] settingArray4 = new Setting[7];
                            settingArray4[5 >> 3] = field513;
                            settingArray4[4 ^ 5] = this.string34;
                            settingArray4[2] = invoke86;
                            settingArray4[3] = invoke90;
                            settingArray4[4] = this.field417;
                            settingArray4[5] = invoke115;
                            settingArray4[6] = field561;
                            ThemeBaseImpl.g("l", (Object)this, (Object)settingArray4, (long)4709811631963565962L, (long)l);
                            RusherhackImpl49.invoke132.subscribe(this);
                            if (stringArray2 == null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw ThemeBaseImpl.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw ThemeBaseImpl.a(class_1513);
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
     */
    public void invoke114(Object object) {
        block6: {
            block7: {
                long l = c ^ 0x2B9E56848D53L;
                String[] stringArray = Rusherhack$168.field85();
                ThemeBaseImpl c_632E92 = object2;
                Object object2 = object;
                object = c_632E92;
                try {
                    try {
                        try {
                            if (stringArray != null) break block6;
                            if (!field633) break block7;
                        }
                        catch (class_151 class_1512) {
                            throw ThemeBaseImpl.a(class_1512);
                        }
                        if (!(Globals.mc.field_1755 instanceof GlobalsImpl8)) break block7;
                    }
                    catch (class_151 class_1513) {
                        throw ThemeBaseImpl.a(class_1513);
                    }
                    long unused0 = 0x4FB808C3FB8A3831L ^ l;
                    RusherhackImpl49.field591.info(System.currentTimeMillis() + " REQUESTED TOOLTIP: " + String.valueOf(object2));
                }
                catch (class_151 class_1514) {
                    throw ThemeBaseImpl.a(class_1514);
                }
            }
            ((ThemeBaseImpl)object).field616 = object2;
        }
    }

    @Override
    public HudHandlerBase getHudHandler() {
        long l = c ^ 0x1C02C0DE985FL;
        return this.invoke44;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        boolean bl;
        long l;
        block18: {
            boolean bl2;
            block19: {
                String[] stringArray;
                block20: {
                    block21: {
                        l = c ^ 0x6F6603E2B0DEL;
                        stringArray = Rusherhack$168.field85();
                        ThemeBaseImpl c_632E92 = c_632E922;
                        ThemeBaseImpl c_632E922 = object;
                        object = c_632E92;
                        bl = bl2 = super.deserialize((JsonElement)c_632E922);
                        try {
                            if (stringArray != null) break block18;
                            if (bl) {
                            }
                            break block19;
                        }
                        catch (class_151 class_1512) {
                            throw ThemeBaseImpl.a(class_1512);
                        }
                        c_632E922 = c_632E922.getAsJsonObject();
                        try {
                            long unused0 = 0x38D23089DBD721C0L ^ l;
                            bl = c_632E922.has(Pair.$("8H&L$Z"));
                            if (stringArray != null) break block18;
                            if (!bl) break block19;
                        }
                        catch (class_151 class_1513) {
                            throw ThemeBaseImpl.a(class_1513);
                        }
                        long unused1 = 0x32F73DA0229A1C8FL ^ l;
                        c_632E922 = c_632E922.getAsJsonObject(Animation.$("<enc:11c885a6>"));
                        try {
                            try {
                                long unused2 = 0x2B527C4180A4B45AL ^ l;
                                bl = c_632E922.has(Pair.$("+E!J#N=@"));
                                if (stringArray != null) break block20;
                                if (bl) {
                                }
                                break block21;
                            }
                            catch (class_151 class_1514) {
                                throw ThemeBaseImpl.a(class_1514);
                            }
                            long unused3 = 0x5891BFCA1995A61DL ^ l;
                            ((ThemeBaseImpl)object).field70().deserialize((JsonElement)c_632E922.getAsJsonArray(Animation.$("<enc:6166edcf>")));
                        }
                        catch (class_151 class_1515) {
                            throw ThemeBaseImpl.a(class_1515);
                        }
                    }
                    long unused4 = 0x7FF9F7E5E61BF74DL ^ l;
                    bl = c_632E922.has(Pair.$("A=M"));
                }
                try {
                    try {
                        if (stringArray != null) break block18;
                        if (bl) {
                        }
                        break block19;
                    }
                    catch (class_151 class_1516) {
                        throw ThemeBaseImpl.a(class_1516);
                    }
                    long unused5 = 0x64AA432B6C9BA064L ^ l;
                    ((ThemeBaseImpl)object).getHudHandler().getHudManagerPanel().deserialize((JsonElement)c_632E922.getAsJsonArray(Animation.$("<enc:481b276c>")));
                }
                catch (class_151 class_1517) {
                    throw ThemeBaseImpl.a(class_1517);
                }
            }
            bl = bl2;
        }
        try {
            if (Setting.string140()) {
                ThemeBaseImpl.g("\u00df", (Object)new String[4], (long)-1789015400079101405L, (long)l);
            }
        }
        catch (class_151 class_1518) {
            throw ThemeBaseImpl.a(class_1518);
        }
        return bl;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String d(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2027;
        if (i[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ThemeBaseImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = h[n2].getBytes("ISO-8859-1");
            ThemeBaseImpl.i[n2] = ThemeBaseImpl.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ThemeBaseImpl.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ThemeBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3743;
        if (o[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = ThemeBaseImpl.n[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])p.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ThemeBaseImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ThemeBaseImpl.o[n2] = n3;
        }
        return o[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ThemeBaseImpl.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ThemeBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (v[n3] != null) {
            return n3;
        }
        Object object = u[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 7;
            case 1 -> 40;
            case 2 -> 1;
            case 3 -> 16;
            case 4 -> 50;
            case 5 -> 44;
            case 6 -> 41;
            case 7 -> 4;
            case 8 -> 22;
            case 9 -> 26;
            case 10 -> 33;
            case 11 -> 30;
            case 12 -> 42;
            case 13 -> 31;
            case 14 -> 62;
            case 15 -> 13;
            case 16 -> 63;
            case 17 -> 24;
            case 18 -> 14;
            case 19 -> 6;
            case 20 -> 27;
            case 21 -> 32;
            case 22 -> 9;
            case 23 -> 28;
            case 24 -> 34;
            case 25 -> 12;
            case 26 -> 15;
            case 27 -> 46;
            case 28 -> 3;
            case 29 -> 11;
            case 30 -> 47;
            case 31 -> 55;
            case 32 -> 57;
            case 33 -> 48;
            case 34 -> 54;
            case 35 -> 20;
            case 36 -> 19;
            case 37 -> 56;
            case 38 -> 53;
            case 39 -> 58;
            case 40 -> 52;
            case 41 -> 39;
            case 42 -> 21;
            case 43 -> 59;
            case 44 -> 49;
            case 45 -> 10;
            case 46 -> 17;
            case 47 -> 2;
            case 48 -> 60;
            case 49 -> 0;
            case 50 -> 29;
            case 51 -> 23;
            case 52 -> 43;
            case 53 -> 35;
            case 54 -> 18;
            case 55 -> 5;
            case 56 -> 61;
            case 57 -> 51;
            case 58 -> 37;
            case 59 -> 25;
            case 60 -> 8;
            case 61 -> 38;
            case 62 -> 36;
            default -> 45;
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
        ThemeBaseImpl.v[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = u;
        u[0] = ":|@m\u001a-&fB1\u000096e\t \u000410`Sm\u00015%b\t\u0507";
        objectArray[1] = "\u0011R\f<{*\rH\u000e`a>\u001dKEqe6\u001bN\u001f<`2\u000eLE\u00dc";
        objectArray[2] = "<n\fy\u001b\u000b t\u000e%\u0001\u001f0wE4\u0006\f62\u001e#\u0000\u0012 2;6\u0000\f";
        objectArray[3] = ",\b\u0019K#L'\u0007\b\u0004^T4\u0000\u0001M";
        objectArray[4] = "\u0002B@\u0018\u0004@\u001eXBD\u001eT\u000e[\tU\u0019G\b\u001eTS\u0002A\u0004^@\u00183[\u0018]tS\u0002A\u0004^@";
        objectArray[5] = "\fc]'//\u0012kGhg/\ba_/n4HAD(r/\u000bgY";
        objectArray[6] = "Eez3@oY\u007fxoZ{I|3~]hO9nxFnCyz3a\u007f^ctsU";
        objectArray[7] = "J77'$\nc\u000e+=&Vy\u001a;>mG~\t={0Ae\u000f1;$\nB\u001e,!*Jv@";
        objectArray[8] = Void.TYPE;
        ThemeBaseImpl.v[8] = "java/lang/Void";
        objectArray[9] = "\b\u0003X&\u0003j\u0014\u0019Zz\u0019~\u0004\u001a\u0011k\u001em\u0002_Lm\u0005k\u000e\u001fX&3p\b\u001dZi\u001fL\u0002\u0005Ka\u001fx";
        objectArray[10] = "\u0017'}caf\u000b=\u007f?{r\u001b>4.|a\u001d{\u007f;v}\f{_;v}\f\u0017o>";
        objectArray[11] = "xJn3V\u0016sE\u007f|7\u0018xN{&";
        objectArray[12] = "Zv\u0003sonQy\u0012<\blDr\u0012w3";
        objectArray[13] = Integer.TYPE;
        ThemeBaseImpl.v[13] = "java/lang/Integer";
        objectArray[14] = "0aq4,)0afh &**fv 3-[4/p";
        objectArray[15] = "EB\u0015NvHYX\u0017\u0012l\\I[\\\u0003kOO\u001e\u0001\u0005pIC^\u0015NJHGR\u0017\u0012WX^D\u001b\u000ec";
        objectArray[16] = "i@\u0002\u001d\u001diuZ\u0000A\u0007}eYKP\u0000nc\u001c\u0016V\u001bho\\\u0002\u001d!ij^6V\u001bho\\\u0002";
        objectArray[17] = Boolean.TYPE;
        ThemeBaseImpl.v[17] = "java/lang/Boolean";
        objectArray[18] = "D>E>\u0000NX$Gb\u001aZH'\fs\u001dINbDu\u0013O^>G>;}N-Ve\u0000^h#Lv\u001b\\^>Cr\u001e^";
        objectArray[19] = "f\fn:P7O5r RkU!b#\u0019zR2dfD|I4h&P7n%u<^wZ{";
        objectArray[20] = "a\u0010\u0019\u0002Rh}\n\u001b^H|m\tPOLtk\f\n\u0002\u047f";
        objectArray[21] = "\t\u000eK0({\u0015\u0014Il2o\u0005\u0017\u0002}6g\u0003\u0012X03c\u0016\u0010\u0002\u03d0";
        objectArray[22] = "R\nL:O\u0003'*G5^LZ2T2W\u00052";
        objectArray[23] = "\u001fX7-\rC\u0014W&beC\u001aX5";
        objectArray[24] = Float.TYPE;
        ThemeBaseImpl.v[24] = "java/lang/Float";
        objectArray[25] = "IlCT\u0010\u0012UvA\b\n\u0006Eu\n\u0019\r\u0015C0E\u0014\u000b\nGjM\u0015\fIgpM\u0017\u0003\u0013OqJ";
        objectArray[26] = "Tr\u0011d\u0007a_}\u0000+kbQ\u007f\u0002dG";
        objectArray[27] = ".{=8+J2a?d1^\"btu5V$g.80R1et\u017d";
        objectArray[28] = Double.TYPE;
        ThemeBaseImpl.v[28] = "java/lang/Double";
        objectArray[29] = "\f]Tu`\u0006\u0010GV)z\u0012\u0000D\u001d8~\u001a\u0006AGu{\u001e\u0013C\u001d\u0513";
        objectArray[30] = "\u001cEy]\u0014!\u001e[0>\u001f:\u0001^f@\u0006|\u0015dj\u0012\u001d%";
        objectArray[31] = "\u00028m\u0015Y\u0010\u001e\"oIC\u0004\u000e!$XG\f\b$~\u0015J\u0015\u0004dx^E\u0001\b8$ry\u0000\u0003.oIN\u0017_\u000e";
        objectArray[32] = "\u000bas)\u0007\u0011\u000badu\u000b\u001e\u0011*dk\u000b\u000b\u0016[44X";
        objectArray[33] = "k1\u001e\u001ak\"w+\u001cFq6g(WWu>a-\r\u001ax'mm\u000bQw3a1WRv9pm0rv9p\u0011\u001cZ}2v&\u000b";
        objectArray[34] = ")'\u00193I\b)'\u000eoE\u00073l\u000eqE\u00124\u001d\\-\u0010P";
        objectArray[35] = "KM\u00143\u0017\fWW\u0016o\r\u0018GT]~\t\u0010AQ\u00073\f\u0014TS]\u00e7";
        objectArray[36] = "\u007fq\t\u0005:%ay\u0013J]$pb\u001e\u0010{\"";
        objectArray[37] = "G\u00113\u0001\u0003\u0013L\u001e\"N`\u001eY\u0018";
        objectArray[38] = "3bBnG\u0014-jX!%\b*w";
        objectArray[39] = "\u0001`z\u000eL\u0006\u001dzxRV\u0012\ry3CQ\u0001\u000b<hTW\u001f\u001d<^OR\u001c\u001cGiIR\u0000";
        objectArray[40] = "\u0003#{\u0006!e\u001f9yZ;q\u000f:2K?y\t?h\u00062`\u0005\u007fiA}d\u00044qM}D\u00044qM\u0011q\u001f4";
        objectArray[41] = "\u007f*2\u0012afb?j0 kz9";
        objectArray[42] = ">g^o ?\"}\\3:+2~\u0017\">#4{Mo3:8;J8!>4x\u0017\u0007=$%f";
        objectArray[43] = "?ss\u001ak\u0013#iqFq\u00073j:Wu\u000f5o`\u001ax\u00169/FAj\u000e5s\\Uz\r\u0011Q]";
        objectArray[44] = "BeB\u0017'b@{\u000bt,y_~]\n5?K";
        objectArray[45] = "-rcQ^>-rt\rR179t\u0013R$0H$N\u0003";
        objectArray[46] = "x:l7\u00046d nk\u001e\"t#%z\u001a*r&\u007f7\u00173~fLu\u0019!v$x";
        objectArray[47] = "Y9ZfBQE#X:XEU \u0013+\\MS%IfQT_eH!\u001eaZ.P-^P~*S,\\AD\t\\;U";
        objectArray[48] = "\u0006\u0003g$\u0003q\n\u000bfoJy\u0016\u0003d$.m\n\u0002Of\u0001s\u0000\u0002~";
        objectArray[49] = "J\u000e\tV-JF\u0006\b\u001ddBZ\u000e\nV\u0000VF\u000f+\u001a @J\u0015";
        objectArray[50] = "W>1\rU\u001dK$3QO\t['x@K\u0001]\"\"\rF\u0018Qb#J\t\u0000M(xkR\fp-8GK\rJ\u000e7PB";
        objectArray[51] = "DME\u001b$\u0005XWGG>\u0011HT\fV:\u0019NQV\u001b7\u0000B\u0011W\\x\u0000JQGYx JQGY\u001e\u0011E[NP$2JLG";
        objectArray[52] = "&T)Y*\u0004*\\(\u0012c\f6T*Y\u0007\u0018*U\u0005\u0005?\n<";
        objectArray[53] = ";ICe\u001b\u0018NiHj\nW3q[m\u0003\u001e[";
        objectArray[54] = "\u0010?sh=<\u001b0b'@)\t*`d";
        objectArray[55] = Long.TYPE;
        ThemeBaseImpl.v[55] = "java/lang/Long";
        objectArray[56] = "UEOV^/I_M\nD;Y\\\u0006\u001bC(_\u0019D\u0017K=SYOV`5]PM\n";
        objectArray[57] = "\u0014d\u001e\u0006\u001aC\u0014d\tZ\u0016L\u000e/\tD\u0016Y\t^^\u001b@";
        objectArray[58] = "\u0006\u0013\u0017/)\u000f\u001a\t\u0015s3\u001b\n\n^b7\u0013\f\u000f\u0004/2\u0017\u0019\r^\u0181";
        objectArray[59] = "l\u0012\u001cZH\u0012p\b\u001e\u0006R\u0006`\u000bU\u0017V\u000ef\u000e\u000fZS\ns\fU\u0486";
        objectArray[60] = "\u0013\u0016\u001fg\u0007(\u000f\f\u001d;\u001d<\u001f\u000fV*\u00194\u0019\n\fg\u001c0\f\bV\u0268";
        objectArray[61] = "\nCa\u000e\u0004?\u0016YcR\u001e+\u0006Z(C\u001a#\u0000_r\u000e\u001f'\u0015](\u00ff";
        objectArray[62] = "\u007fdc<xhc~a`b|s}*qftuxp<cp`z*\u01e3";
        objectArray[63] = "ykb\f\u000ebeq`P\u0014vur+A\u0010~swq\f\u001dg\u007f7pKR`\u007fwaM\u000b9ApkF\u0013`^xkF\u0010rd[dQ\u0019";
        objectArray[64] = "y75C?Xe-7\u001f%Lu.|\u000e\"_sk>\u0002*J\u007f+5C\u0004ay\"";
        objectArray[65] = "F9\rrw\b3\u0019\u0006}fGR\u0017\rvb\u001d&";
        objectArray[66] = "(\u001bcF%r4\u0001a\u001a?f$\u0002*\u000b;n\"\u0007pF6w.Gq\u001c>k4GM\u0006'r3<p\u0001;t";
        objectArray[67] = "P3/]Y&L)-\u0001C2\\*f\u0010D!Zo=\u0007B?Lo\u001c\u001aF6M";
        objectArray[68] = "*PwV*Q6Ju\n0E&I>\u001b7V \fv\u001d9P0PuV\u0011b Cd\r*A";
        objectArray[69] = "eE/o;$y_-3!0i\\f\"%8oY<o(!c\u0019-7,?~Df3,?nR:o\f'oY<\u0013,?nR:s\r";
        objectArray[70] = "\u001cRTu_\u007f\u0000HV)Ek\u0010K\u001d8Ac\u0016NGuDg\u0003L\u001d\u0148";
        objectArray[71] = "\u001844jl.\u0004.66v:\u0014-}'r2\u0012('jw6\u0007*}\u0462";
        objectArray[72] = "<\u001aLr/\u001e&\u0004W\u001b\u056d#f\u0005Hc Zb\u001b\u0019f";
        objectArray[73] = "t^s8%J.\u000bm6F\u001a$YNz,(%Iif \u001c35yk(\f0Dlj*\u001cH\bkh&M3\u0004nvvs";
        objectArray[74] = "\u0012\u0010O0v\u001e\b\u000eTY\u04fe#H\u000fK!yZL\u0011\u001a$";
        objectArray[75] = "Px\u0003ntZJf\u0018\u0007\u0574g\u000em\u0018|&WJp\u0007\u007f";
        objectArray[76] = ";\f&b.\u001d?O5))a^v\u0006Sq\\z\u00008/u\u001fiK?";
        objectArray[77] = ">une5\u001c$ku\f7!3*e2/\u001cfrgi^Hb|5}c\u001d:~n\f";
        objectArray[78] = "&m#M\u00133)79\np\"/b8\u0010p-&w(\u000b\u001073\u007fgv\u0016$2q(\b\ru#7YK\u000e'\"3\"G\u000b9r\r";
        objectArray[79] = "bnJYKVy?[\u001f:Si~vHTAyfF~ZAheE~FAxo:NQSx|FG_Wm\u0002\u0007[UH:y\u000b^K\u0018\u0004";
        objectArray[80] = "b9mP|Gyh|\u0016\rVi)FPwXb:BMaEdU'\u0011<\u0002moeRjV\u00047cLb_:-o\u0016a9";
        objectArray[81] = "gX\u0018\u000f\b\u0001`\u000b]@Qa1\nYnW\u00072\u0000Zq_\u00072\u0003HK6XnZ\u001b[\u000eP4Z]J6";
        objectArray[82] = " %IRzf:;R;\u0137[~0R@(k:-MC";
        objectArray[83] = "Y\"7\u0000jW\r\"k\u0005U\u01264uoGk\tTr<\u0002$P4";
        objectArray[84] = "%J@0_XsFO2\\'dJT2_K\u001cAQ)]A\"[]s^'wHT5L[~FP 2";
        objectArray[85] = "$\bk,IU+Hi+0@9\u0005\u0018*rT3\u001f\u0016;RB?\u0005Q!BN=\u0015`2T\u0013hy";
        objectArray[86] = "fmn\u001d\u0012_|sut\u0080b;cd\r\u0014\u001dmok\u000f\u0017";
        objectArray[87] = "o\u0013$\u0000o\u001bu\r?i\u058b&5\f \u0011`_1\u0012q\u0014";
        objectArray[88] = "G{u(6b]enA\u04f2_\u001ddq99&\u0019z <";
        objectArray[89] = "?}m(O)&kk'-|9wd*Dp\u0000yd:@\u00165{{;Sj<u\u007f.-";
        objectArray[90] = "Z*:!F|\b\"=)-z\\$d1QmK\u0010h6QaW$~JAl_4};Tm]$\u0005wSoQu~{Vq\u0001K";
        objectArray[91] = "aV'\r^`*@tT;zaQq\u0011CoaUq\u0001J\u0006*^}\u001bKvk@r\u0005;7}Rf\u001aKvc]xj\n`qIg\u001aK~~W\u0017";
        objectArray[92] = "{B_vI6\u007f\\\u000es-(#q^gK (:\u0005k\\15EQgW~E\u0004FoU+<\u0000X>PO";
        objectArray[93] = "\u0005\u000bhV4B\u001eZy\u0010EP\u0019\u000egq9F\u0002\u0001w*\u007f\u0001R\\q\u0010=B\u0004\b\u0018H;\\\f\u0001&R7\u0006\u000fgzT%S\u0005Y`X\u007fPcV~@4L\u0013\u0017`O*<\u0001\u0019xE#\u0002\u001b\u0015\"FE";
        objectArray[94] = "\r,\u0018&m<\u0002v\u0002a\u000e*\u000f b p(\tr\u0019,u6YL";
        objectArray[95] = "b\u0013f<Z1&\u001e#=O\f4OeCFq OH\u0006Cr;M\u007f8Y~aN\u0019";
        objectArray[96] = ".\u0000bF\u001aBtU|Hy\u057a\u0012\u0000o\u0002\u0005\u0005n\ta\u0006\u0010{";
        objectArray[97] = "]^XYSiG@C0\u03cbTPF\u0001R_/\u0002\u0001\u0005U";
        objectArray[98] = "Rp0}\u0000LHn+\u0014\u0449qHw0p\u0002\u0015\u000e',";
        objectArray[99] = "^\u007f,\u0014KsGi*\u001b)2Vv<\u0016n\"?y*\u0000U2Cp$\u0004@L^\u007f,\u0014KsGi*\u001b)";
        objectArray[100] = "/\u0013\n]sL<\u0005W\b\u001f\u00122\u001d\"O]\u00068\u0007\"Ne\u0014.aQ\t.F6[\u0013Jx\u0012_XSLp\u001f0\u001d\u0010Of\u0012_";
        objectArray[101] = "\\H_\u001f\\t\u000e\u000f[\u0018;nS\\\u0019\u0010^bSK\n\u0019;mKW\f\u001b\u0005wG\r\u000f}Rp\tU\u0004\u0006\u00007\rRc";
        objectArray[102] = "\u001bW*x%e\u0014\r0?Fr\u0005^/\u0019+u\u0003^6,\"s\u007fU.#)xAO\"y*\u001e\u001dI0,  \u0007Ej/F|\u0001W?%xf\r\r<C$`\u001fX6}>lE[P,>oD\\>:*c\u001e7a%,o\u000fG ;#q\u007f\u00066)7n\u000fG(&)\u001eBI?#xeNL!sF";
        objectArray[103] = "-@\u0011|%iy@My\u001a\u03c1@C\u0018a`6 \u0017\u0018=e";
        objectArray[104] = "$\u0006\u0013-)\u0001fEEy@ZeqF\u007f&X\u001ePIm<EbYGi);";
        objectArray[105] = "s00J]I;:5QV*\u01aa[;UL\u0011!5-A@KJ";
        objectArray[106] = "$vJ!\u001f5 e_?`x\u001d1\u000e`[='sM6\u000fT'6\u0002j\tneuT>`";
        objectArray[107] = "Q'\u001f\u0014\u0018k\u0013dI@q/\u0002~SB6?k*\u0014I\u0018!\u000bwQ\u0017\u000fQQ'\u001f\u0014\u0018k\u0013dI@q";
        objectArray[108] = "\u0004[`tR!\u001e\u001fp5m7\u0000]Ud\u00115\u0006U\u0010n\u0013?\u001e\u001a~tW/_%";
        objectArray[109] = "qrU_\u0003`p{F\u000en\u0567\u0016uM\u001dTjqtD\u000e\u0005";
        objectArray[110] = "_Csn@@VA3iD \u0007\u001e!h%\u001a[Itf\u001fX\u0018\u001f \u000f\u0018^\t\u0018qt\u0014[\u0017HO";
        objectArray[111] = "z\u007f@\u0001\u001f\u001c`a[h\u01b1!wg\u0019\n\u0013Z% \u001d\r";
        objectArray[112] = "z PuZ\np4C|3\u000bo9]\u0005\u0003Wd Qe^\u0012:7!";
        objectArray[113] = "Y\u001d-5[F\u000fD,5c&zz\u000e\u0014(1s <h\u001c\u0018\u000f\u001ej1\u001d\u0018";
        objectArray[114] = "6_c\n\b'rR&\u000b\u001d\u001a`\u0003`u\u0014gt\u0003L0\u0011do\u0001z\u000e\u000bh5\u0002\u001c";
        objectArray[115] = "cO7_\u0007K7OkZ8\u0507\u000e\u0018k\u0019YNn\u0011iY^J";
        objectArray[116] = "]LWFN\u001aWXDO'\u001dL^`[W\u0001%NMM[\u0003YGCIN}";
        objectArray[117] = "X\u0010sUqBB\u000eh<J\u007fY\u0013lMg\u001fC\u0006d\u0002\u001aE\u0001F-U \u0007B\u0010y<x\u0001\\\u0018p\u0002b\r\u0006\u001b\u0016^d\u001fS\u0011(DhEPwyDkDW\u0019oPg\u001e<JhSzAGFmM*\u007f";
        objectArray[118] = "qe$a\u0012H'<%a*\u015b\u001fac|JN!92hJM\u001f";
        objectArray[119] = ",\u0010,Qx\u0017z\u001c#S{ho\u00148Eih(\u0007,H+\u0013$\u00022\u0018\u0015";
        objectArray[120] = "e\u000es\u0018\u0016;3Wr\u0018.\u03c2\u000b\n4\u0005N=5Re\u0011N>\u000b\u000er\u0017N;p\u0002w\t\u001e\u0005";
        objectArray[121] = "<qMn6\u000fc.\u0006/[\u0016:(Kx\u001c\u0006S#Nd`\u0003=5Zh:h<qMn6\u000fc.\u0006/[";
        objectArray[122] = "MOH\fuAWQSe\u0422|CKJ\u0014 MY\u0017V\u001c";
        objectArray[123] = "\"9AP6\u001c1/\u001c\u0005ZB?7iB\u0018V5-gS8@97 \u0003g\u001ci\"\u001aA$J=KPK;D>zC]f\u0011R";
        objectArray[124] = "(\\}\u00070rr\tc\tS0yKEQ76y7+\u00025\"dWvGk5\u0014\neW3uo\u0006`IcK";
        objectArray[125] = "j\u001e\u00028zCp\u0000\u0019Q\u0102~g\u0006[3v\u00055A_4";
        objectArray[126] = "Tyng!BNgu\u000e\u0503\u007f\u000efjv.\u0006\nx;s";
        objectArray[127] = "=_\u0005&M}'A\u001eOI-%x\u001d#f)?T\u0004\"\\@+\u0003\u00181E!i\u0005P#&";
        objectArray[128] = "{~$!Arv{~(~\u02d1\u0018$q+\u001c3qd~)\u0011s\u0018";
        objectArray[129] = "JQ6M6\"SO7Q[)[SWQ=*[U`Fa\n6KmF`%MD7\\'F";
        objectArray[130] = "?@\nR\u001ej(]\u0004\u0010qh(8EU\u0017f6X\u0018\u0010IqFA\r\u0010L`#V\u0010\u001e\u000e\u000f";
        objectArray[131] = "A?RVhN[!I?\u041fsO;PN=BUgLF";
        objectArray[132] = "pi\u0003YUn.h\b\u0001\u0004\u0004&n\u001aw\u0000\u007f\"y\u0007C\u0011e.ef\u0001P5rj\\C\u0013c&\u0003";
        objectArray[133] = "\u0007K\u001aO9s\u001eU\u001bSTy\u001cS]ETk\u0018Z_G6y\u001c_C>";
        objectArray[134] = "b>\u0002\u0012(Oe%ENIS 4\u0000\u00183I73{CsN4.\u001b\u001e6\u0010#^F\r&Hc%J\b8\u0018]";
        objectArray[135] = "\u001a\u001a1B\f|Q\u0013kEb>C\u0019*O%.*L1H\u00130Z\r/G\r@\u001a\u001a1B\f|Q\u0013kEb";
        objectArray[136] = ",dP\u0000\u001bRr%^]Lo\u03c6Y\u000b[S^s%\u000f\u0018@\u0015tY\u000f\u0018D\u000f+\"\u0003\u001dZ_\u0015";
        objectArray[137] = "L4\bm1P\u0016a\u0016cR\u0006\u001d#0;6\u0014\u001d_^h4\u0000\u0000?\u0003-j\u0017p";
        objectArray[138] = "JMV(/\\HS\f/JSAO\u000e6&a\u0010\u000f^oJ\u0007JY\u001f!:FTV\u0001Q";
        objectArray[139] = "VSlR/\u0005\u0016\u001cmK/l\u000e\u0005ySRVRR,]h\u0014\u0011\u0004x4k]\u0001\u001d(X7\u0016\u0006\t&4o\u0012\u0000\u0003)Oc\u0017\u001eS\u0017";
        objectArray[140] = "jI\u000f\u0006v\u0001pW\u0014o\u017e<>\u0014\f\u0006m\\cQR\u0011";
        objectArray[141] = "^\u0019U2XdD\u0007N[\u0569Y^\u0019U2XdD\u0007N";
        objectArray[142] = "jL_FHvpRD/\u04cdK0S[WG24M\nR";
        objectArray[143] = "\u0004-|X#M\u00130r\u001aLI\u00018y\f0O\u0007U{\f=X\u00142q\u0018.Q}";
        objectArray[144] = "zb~4m\u0012`|e]\u03fa/tf|,8\u001en:`$";
        objectArray[145] = "<\t\u000f~\u001b=f\\\u0011px\u01e0\u0000\t\u0002:\u0004z|\u0000\f>\u0011\u0004=\u001c\u0006!F\u007f1\u0019\u0018qx";
        objectArray[146] = "O\u0007ApB\u000e\u001b\u0007\u001du}\u0528\"VFs\u001c\u000fEQ]4@";
        objectArray[147] = "\u0007\u0010\u0017Gr\u0015\u001d\u000e\f.\u0186(]\u000f\u0013V}QY\u0011BS";
        objectArray[148] = "Z@x=\u000br[IklfP=\u001exf\u001eqD\u001af7\u001b";
        objectArray[149] = "+;\u0010{U7'!R89'K|V7\u0002bq>\u0015aV\u000bq{Z=P138\fi9";
        objectArray[150] = "}&\u0018]Y\u0016g8\u00034^Fb,\u0007U[Ox3\u00104BZ#<\u0004NM\u001a!;}_YPe?\u0001VWTpA";
        objectArray[151] = "CdXV[+LrG\\*LeN%YXmLg\u001eVNrF";
        objectArray[152] = "\u0011C\u000e)X8K\u0016\u0010';\u03da-C\u0003mG\u007fQJ\riR\u0001";
        objectArray[153] = "*&\"@s\u000f089)\u04e52p9&Q|Kt'wT";
        objectArray[154] = "<?G\u0002oe&!\\k\u018aX1'\u001e\tc#c`\u001a\u000e";
        objectArray[155] = "\u0003%<4Y3B/0vg\u0003<\u0003\u000bOg2\u00176x2\u001ds\u001d::";
        objectArray[156] = "\u001a-\u0018%\n\u0010\u0001|\tc{\u0015\u0004%\t% \u0012\u0006 \u000e6{TApS0A\u0016\u0002&\u0007Y\u0019\u0010\u001c.\u000eg\u0003\u001cF-h \u0003\u0011A.\r7\u001e\u001f\u0003A";
        objectArray[157] = "{>3V\u0019}t(,\\h\f]\u0010\u0012\u007f-F{>3V\u0019}t(,\\";
        objectArray[158] = "\u001f*d\"\u0004<\u0005ntc;)\u0017=p6;=\u0004%/0U+\u0010)u[T*\ro\u007f5B>\u00015\u0014&^\"\u000emzfZb\u0000T";
        objectArray[159] = "DB< B+\u0002C$/rtW\u0000<9\u001eF\u0000FbnI\u0011\\\u0002d'\u0017{^\u001c> r";
        objectArray[160] = "[5b\u0002\bNAqrC7\\B\"t\u0000SID&\u0012\u0014OQ\u0003 |\u0002[]YK}\u0003F\u001bS%k\u0017JA86w\u000bE\u0019VvsKK ";
        objectArray[161] = "\\\u000eZ]G\u0013FJJ\u001cx\u0005B\u000bJa\u0011\u0001E\u0011Z$\u001b\u0003O\t\u0015J\u0001G_H*";
        objectArray[162] = "\"m>\u0006Gl}2uG*e)7,\u0001tb)-(}Es<k.\u0013Sg01E";
        objectArray[163] = "S\u000f\u0002P50W\u0011SUQ2\u0000\u000b#I=%\u0000\u0011cC:2\u0011\t\u001fJ46\u0004w]P01\t\u000eYNa4m";
        objectArray[164] = "CT/NO\u0019\u0007I0MvN\u001fm1\\\u0010F\u0014&jP\u0007W\tY>\\\f\u0018y\u001c#K\r\u0010IX>T\u000e)";
        objectArray[165] = "E\u0018O2jsF\u0002AiW$W\u001dP.6!^\u0007O9W8K\\@--7\u000b^GT<#A\u001aC(5-E\u000f=";
        objectArray[166] = "\u001f\u0002L<\"J\u0005\u001cWU\u025ewB\tK;'\u0018\u001c\u001dN)\"";
        objectArray[167] = "Y/_D\u0001zC1D-\u01b9G^+QIU~S.\u000b@";
        objectArray[168] = "y\u0006k,\u0015j;\u0000#>vdfAS/\u001aNb[z=\u001bqSTu?\u0012\u000byX#;If;]\u007f/v";
        objectArray[169] = "\u007fr\u0017Oph=1A\u001b\u0019?<2O\u0010b\u0013*)A\u000et\u0019,4Kt#ottONa,\" &\u001fr)91Z\u0016|-,O";
        objectArray[170] = "Sg\u001f\u0000\u0000NU3K\u0006`VC,/\u001d\u001eSE:\u0011\u0007\u0012\tF\\M\u0001\u0000\\LbW\rZ_*>Q\u001f\u000fU\u0014$]E\f3";
        objectArray[171] = "e}\u001cP\u000fb\u007fc\u00079\u050d_1 \u001fP\u0014?leAG";
        objectArray[172] = "h(x\u0014\r\\>rc\nSl\u0160\u0014s\b\n\u000e6o!O\u000e\t";
        objectArray[173] = "\"pEg:\riy\u001f`TPtk}n0L\u007f\u0017\u0012a>@bgS\u007f1^\u0012";
        objectArray[174] = "'Z\u001c\u001fp_=D\u0007v\u047eb}E\u0018\u000e\u007f\u001by[I\u000b";
        objectArray[175] = "\u000ewm\u0018[u\u001a/l\u00008p\u00184\r\u0013Yz\u001c2$\"_{\u00122U\u0012WcMv/S]o\u000fH";
        objectArray[176] = "S+mTFD\u0015*u[v\u0010LxiF!G\u0012(0*OEPqt\u0015HG_sr";
        objectArray[177] = "0jg?Bv*t|V\u012cK*mg2@/l={V";
        objectArray[178] = "\u0010x+kY-\nf0\u0002\u0544\u0010\u001ft5~Ll\u0016z1k";
        objectArray[179] = "4\u0006%u0*&\u0002 iI'%\u0019\u0004l/4\u0012\b,g$2%\u001fJm%84\u00144vt)re";
        objectArray[180] = "Mh\fU:\u0010Wv\u0017<\u0269-\u0017w\bD5T\u0013iYA";
        objectArray[181] = ":\u0012w4kD~Qm6m|hVq#?\u001a\u007fwj<?9bOo8)|:\u0011n#0L;Br6?|";
        objectArray[182] = "\u0003\u0018*\u0007cWG[0\u0005eoUL*2 \bBL,\u0016+o\u0000\u001cgQ3UB_1\u0005ZU\u0007\u0010m\u0003`\u0017DF9j`R\u000b\u001a?P\"\u0011]NV";
        objectArray[183] = "8P\u0000q]7yZ\f3c\".C&\u0006)MrY\u00168\u0013=3G\u0019&c";
        objectArray[184] = "P\u00171d\u001dVJ\t*\r\u010bk]\u000fho\u0011\u0010\u000fHlh";
        objectArray[185] = "O[\\\u0012p)UEG{\u0148\u0014\u0015DX\u0003\u007fm\u0011Z\t\u0006";
        objectArray[186] = "cXsB\f9yFh+\u0434\u0004n@*I\u0000\u007f<\u0007.N";
        objectArray[187] = "u.\u0013$i-o0\bM\u04e3\u0010z\"\r1|ls,\t$";
        objectArray[188] = "\u0000SqD\u001cu\u0004\u0010b\u000f\u001b\ts)U)=L9W4\rKoESw\u001e\u0000h";
        objectArray[189] = "*o\u001b;\u0001[0z\u0013t|^\"w\u0001-\u0010lr2]vL;,u\u00113CU61\u0001r|";
        objectArray[190] = "U0q8\u001fdF&,ms5L9\u0010kNd\u001e+*)\r2JB{:\b)[>r4\f<%";
        objectArray[191] = "J.]V-%Q\u007fL\u0010\\4A>cM:'l/LE<', SJ3=\u0012:_\u00100[";
        objectArray[192] = "$^\u0004_O4k[\u001a\f\"n0>\u0003QBuk\u0004EPZz";
        Object[] objectArray2 = objectArray;
        objectArray[193] = "/=EM%z'.\u0005]&Dy:F`g-n7[DfDs3@^`$i&H\u0011\u001d";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ThemeBaseImpl.i(l, l2);
            object = u[n];
            try {
                if (!(object instanceof String)) break block2;
                ThemeBaseImpl.u[n] = clazz = Class.forName(v[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = ThemeBaseImpl.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ThemeBaseImpl.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ThemeBaseImpl.i(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            String string = v[n];
            int n2 = string.indexOf(8);
            Class clazz = ThemeBaseImpl.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ThemeBaseImpl.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ThemeBaseImpl.e(clazz3, string2, clazz2)) != null) {
                    ThemeBaseImpl.u[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ThemeBaseImpl.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ThemeBaseImpl.u[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ThemeBaseImpl.j(819948041391775L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ThemeBaseImpl.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ThemeBaseImpl.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ThemeBaseImpl.i(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = v[n];
                int n3 = string2.indexOf(8);
                clazz3 = ThemeBaseImpl.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ThemeBaseImpl.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ThemeBaseImpl.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ThemeBaseImpl.u[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ThemeBaseImpl.j(819948041391775L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ThemeBaseImpl.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ThemeBaseImpl.u[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ThemeBaseImpl.j(819948041391775L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c2' || c == 'L' || c == '\u00d4' || c == '$') {
                field = ThemeBaseImpl.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ThemeBaseImpl.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'l' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00df' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ThemeBaseImpl.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ThemeBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ThemeBaseImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ThemeBaseImpl.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ThemeBaseImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

