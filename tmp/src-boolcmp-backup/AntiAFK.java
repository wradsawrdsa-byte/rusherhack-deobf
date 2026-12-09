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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_304;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$183;
import org.rusherhack.client.impl.events.game.Game;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AntiAFK
extends ToggleableModule {
    private final BooleanSetting field492;
    private final BooleanSetting field123;
    private final BooleanSetting field91;
    public static final List<class_304> invoke42;
    private final BooleanSetting string84;
    private final BooleanSetting string114;
    private final BooleanSetting string12;
    private final Timer method35;
    private final BooleanSetting field62;
    private final BooleanSetting field28;
    private final NumberSetting<Float> field471;
    private final Timer field366;
    private static final Timer field618;
    private final NumberSetting<Float> field480;
    private final BooleanSetting string77;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    @Override
    public String getMetadata() {
        long l = a ^ 0x198E71922876L;
        Object[] objectArray = new Object[3 & 5];
        objectArray[3 ^ 3] = AntiAFK.e("\u00ef", (long)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)this, (long)2334772618860250351L, (long)l), (long)2341280208638412384L, (long)l), (long)2338322964081629065L, (long)l);
        return AntiAFK.e("\u00ef", (Object)AntiAFK.e("\u00ef", (Object)AntiAFK.c("d", (int)24214, (long)(0x57AAF66BF32FAE7FL ^ l)), (long)2340537915782895027L, (long)l), (Object)objectArray, (long)2340132168224347897L, (long)l);
    }

    @Subscribe
    private void field443(Game object) {
        block43: {
            Object object2;
            long l;
            block41: {
                CallSite callSite;
                block39: {
                    block40: {
                        block38: {
                            block37: {
                                l = a ^ 0x7F7F4590A39FL;
                                callSite = AntiAFK.e("\u00ef", (long)-6082464452341190664L, (long)l);
                                AntiAFK module_646CB5 = object3;
                                Object object3 = object;
                                object = module_646CB5;
                                try {
                                    try {
                                        object2 = AntiAFK.e("\u00ea", (Object)((Boolean)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object, (long)-6084245854826753884L, (long)l), (long)-6086029821970580904L, (long)l))), (long)-6085261345567243484L, (long)l);
                                        if (callSite == false) break block37;
                                        if (object2 == false) break block38;
                                    }
                                    catch (class_151 class_1512) {
                                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1512, (long)-6083675073550200009L, (long)l);
                                    }
                                    object2 = AntiAFK.e("\u00f6", (long)-6084826576578438795L, (long)l).isToggled();
                                }
                                catch (class_151 class_1513) {
                                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1513, (long)-6083675073550200009L, (long)l);
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (callSite == false) break block39;
                                        if (object2 == false) break block40;
                                    }
                                    catch (class_151 class_1514) {
                                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1514, (long)-6083675073550200009L, (long)l);
                                    }
                                    object2 = AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00f6", (long)-6084826576578438795L, (long)l), (long)-6084580177109471103L, (long)l);
                                    if (callSite == false) break block39;
                                }
                                catch (class_151 class_1515) {
                                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1515, (long)-6083675073550200009L, (long)l);
                                }
                                if (object2 != false) break block40;
                            }
                            catch (class_151 class_1516) {
                                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1516, (long)-6083675073550200009L, (long)l);
                            }
                        }
                        return;
                    }
                    object2 = AntiAFK.e("\u00ea", (Object)object3, (long)-6082670753224870739L, (long)l).equals(AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00f6", (long)-6081282963191338348L, (long)l), (long)-6082044947273663179L, (long)l), (long)-6082189731167793702L, (long)l));
                }
                try {
                    block42: {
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
                                                                try {
                                                                    if (callSite == false) break block41;
                                                                    if (object2 != false) break block42;
                                                                }
                                                                catch (class_151 class_1517) {
                                                                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1517, (long)-6083675073550200009L, (long)l);
                                                                }
                                                                object2 = AntiAFK.e("\u00ea", (Object)object3, (long)-6082670753224870739L, (long)l).equals(AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00f6", (long)-6081282963191338348L, (long)l), (long)-6082044947273663179L, (long)l), (long)-6082385752229617635L, (long)l));
                                                                if (callSite == false) break block41;
                                                            }
                                                            catch (class_151 class_1518) {
                                                                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1518, (long)-6083675073550200009L, (long)l);
                                                            }
                                                            if (object2 != false) break block42;
                                                        }
                                                        catch (class_151 class_1519) {
                                                            throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1519, (long)-6083675073550200009L, (long)l);
                                                        }
                                                        object2 = AntiAFK.e("\u00ea", (Object)object3, (long)-6082670753224870739L, (long)l).equals(AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00f6", (long)-6081282963191338348L, (long)l), (long)-6082044947273663179L, (long)l), (long)-6082404603870993918L, (long)l));
                                                        if (callSite == false) break block41;
                                                    }
                                                    catch (class_151 class_15110) {
                                                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15110, (long)-6083675073550200009L, (long)l);
                                                    }
                                                    if (object2 != false) break block42;
                                                }
                                                catch (class_151 class_15111) {
                                                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15111, (long)-6083675073550200009L, (long)l);
                                                }
                                                object2 = AntiAFK.e("\u00ea", (Object)object3, (long)-6082670753224870739L, (long)l).equals(AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00f6", (long)-6081282963191338348L, (long)l), (long)-6082044947273663179L, (long)l), (long)-6083230407495739763L, (long)l));
                                                if (callSite == false) break block41;
                                            }
                                            catch (class_151 class_15112) {
                                                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15112, (long)-6083675073550200009L, (long)l);
                                            }
                                            if (object2 != false) break block42;
                                        }
                                        catch (class_151 class_15113) {
                                            throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15113, (long)-6083675073550200009L, (long)l);
                                        }
                                        object2 = AntiAFK.e("\u00ea", (Object)object3, (long)-6082670753224870739L, (long)l).equals(AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00f6", (long)-6081282963191338348L, (long)l), (long)-6082044947273663179L, (long)l), (long)-6084433440099152674L, (long)l));
                                        if (callSite == false) break block41;
                                    }
                                    catch (class_151 class_15114) {
                                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15114, (long)-6083675073550200009L, (long)l);
                                    }
                                    if (object2 != false) break block42;
                                }
                                catch (class_151 class_15115) {
                                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15115, (long)-6083675073550200009L, (long)l);
                                }
                                object2 = AntiAFK.e("\u00ea", (Object)object3, (long)-6082670753224870739L, (long)l).equals(AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00f6", (long)-6081282963191338348L, (long)l), (long)-6082044947273663179L, (long)l), (long)-6081064320903055673L, (long)l));
                                if (callSite == false) break block41;
                            }
                            catch (class_151 class_15116) {
                                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15116, (long)-6083675073550200009L, (long)l);
                            }
                            if (object2 == false) break block43;
                        }
                        catch (class_151 class_15117) {
                            throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15117, (long)-6083675073550200009L, (long)l);
                        }
                    }
                    object2 = AntiAFK.e("\u00ea", (Object)object3, (long)-6083917997472825342L, (long)l);
                }
                catch (class_151 class_15118) {
                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15118, (long)-6083675073550200009L, (long)l);
                }
            }
            try {
                if (object2 != false) {
                    Object object4 = object;
                    AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object4, (long)-6081165349356589446L, (long)l), (long)-6082159321948162186L, (long)l);
                    AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object4, (long)-6084466851872780538L, (long)l), (long)-6082159321948162186L, (long)l);
                }
            }
            catch (class_151 class_15119) {
                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15119, (long)-6083675073550200009L, (long)l);
            }
        }
    }

    private List<Rusherhack$183> invoke135() {
        block45: {
            CallSite callSite;
            CallSite callSite2;
            long l;
            block44: {
                AntiAFK module_646CB5;
                block42: {
                    block43: {
                        block40: {
                            block41: {
                                block38: {
                                    block39: {
                                        block36: {
                                            block37: {
                                                block34: {
                                                    block35: {
                                                        block32: {
                                                            block33: {
                                                                l = a ^ 0x6C05D2C1DAFEL;
                                                                module_646CB5 = arrayList;
                                                                ArrayList arrayList = new ArrayList();
                                                                callSite2 = AntiAFK.e("\u00ef", (long)-3245997693495469216L, (long)l);
                                                                try {
                                                                    try {
                                                                        callSite = AntiAFK.e("\u00ea", (Object)((Boolean)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)module_646CB5, (long)-3248038327003316484L, (long)l), (long)-3248494572248825031L, (long)l))), (long)-3247697354561815995L, (long)l);
                                                                        if (callSite2 != false) break block32;
                                                                        if (callSite == false) break block33;
                                                                    }
                                                                    catch (class_151 class_1512) {
                                                                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1512, (long)-3246142354067477930L, (long)l);
                                                                    }
                                                                    AntiAFK.e("\u00ea", (Object)arrayList, (Object)AntiAFK.e("\u00f6", (long)-3244792146713219551L, (long)l), (long)-3244706176674722834L, (long)l);
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1513, (long)-3246142354067477930L, (long)l);
                                                                }
                                                            }
                                                            callSite = AntiAFK.e("\u00ea", (Object)((Boolean)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)module_646CB5, (long)-3245878006827721327L, (long)l), (long)-3248494572248825031L, (long)l))), (long)-3247697354561815995L, (long)l);
                                                        }
                                                        try {
                                                            try {
                                                                if (callSite2 != false) break block34;
                                                                if (callSite == false) break block35;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1514, (long)-3246142354067477930L, (long)l);
                                                            }
                                                            AntiAFK.e("\u00ea", (Object)arrayList, (Object)AntiAFK.e("\u00f6", (long)-3245924305531760727L, (long)l), (long)-3244706176674722834L, (long)l);
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1515, (long)-3246142354067477930L, (long)l);
                                                        }
                                                    }
                                                    callSite = AntiAFK.e("\u00ea", (Object)((Boolean)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)module_646CB5, (long)-3246745495259517433L, (long)l), (long)-3248494572248825031L, (long)l))), (long)-3247697354561815995L, (long)l);
                                                }
                                                try {
                                                    try {
                                                        if (callSite2 != false) break block36;
                                                        if (callSite == false) break block37;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1516, (long)-3246142354067477930L, (long)l);
                                                    }
                                                    AntiAFK.e("\u00ea", (Object)arrayList, (Object)AntiAFK.e("\u00f6", (long)-3247203978655319382L, (long)l), (long)-3244706176674722834L, (long)l);
                                                }
                                                catch (class_151 class_1517) {
                                                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1517, (long)-3246142354067477930L, (long)l);
                                                }
                                            }
                                            callSite = AntiAFK.e("\u00ea", (Object)((Boolean)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)module_646CB5, (long)-3246387128787572416L, (long)l), (long)-3248494572248825031L, (long)l))), (long)-3247697354561815995L, (long)l);
                                        }
                                        try {
                                            try {
                                                if (callSite2 != false) break block38;
                                                if (callSite == false) break block39;
                                            }
                                            catch (class_151 class_1518) {
                                                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1518, (long)-3246142354067477930L, (long)l);
                                            }
                                            AntiAFK.e("\u00ea", (Object)arrayList, (Object)AntiAFK.e("\u00f6", (long)-3248246677919939546L, (long)l), (long)-3244706176674722834L, (long)l);
                                        }
                                        catch (class_151 class_1519) {
                                            throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1519, (long)-3246142354067477930L, (long)l);
                                        }
                                    }
                                    callSite = AntiAFK.e("\u00ea", (Object)((Boolean)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)module_646CB5, (long)-3244239500564863035L, (long)l), (long)-3248494572248825031L, (long)l))), (long)-3247697354561815995L, (long)l);
                                }
                                try {
                                    try {
                                        if (callSite2 != false) break block40;
                                        if (callSite == false) break block41;
                                    }
                                    catch (class_151 class_15110) {
                                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15110, (long)-3246142354067477930L, (long)l);
                                    }
                                    AntiAFK.e("\u00ea", (Object)arrayList, (Object)AntiAFK.e("\u00f6", (long)-3246855391550422986L, (long)l), (long)-3244706176674722834L, (long)l);
                                }
                                catch (class_151 class_15111) {
                                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15111, (long)-3246142354067477930L, (long)l);
                                }
                            }
                            callSite = AntiAFK.e("\u00ea", (Object)((Boolean)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)module_646CB5, (long)-3246255789696344559L, (long)l), (long)-3248494572248825031L, (long)l))), (long)-3247697354561815995L, (long)l);
                        }
                        try {
                            try {
                                if (callSite2 != false) break block42;
                                if (callSite == false) break block43;
                            }
                            catch (class_151 class_15112) {
                                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15112, (long)-3246142354067477930L, (long)l);
                            }
                            AntiAFK.e("\u00ea", (Object)arrayList, (Object)AntiAFK.e("\u00f6", (long)-3243495090822409551L, (long)l), (long)-3244706176674722834L, (long)l);
                        }
                        catch (class_151 class_15113) {
                            throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15113, (long)-3246142354067477930L, (long)l);
                        }
                    }
                    callSite = AntiAFK.e("\u00f6", (long)-3244407459459664154L, (long)l);
                }
                try {
                    try {
                        if (callSite2 != false) break block44;
                        if (callSite == false) break block45;
                    }
                    catch (class_151 class_15114) {
                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15114, (long)-3246142354067477930L, (long)l);
                    }
                    callSite = AntiAFK.e("\u00ea", (Object)((Boolean)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)module_646CB5, (long)-3245586372650435131L, (long)l), (long)-3248494572248825031L, (long)l))), (long)-3247697354561815995L, (long)l);
                }
                catch (class_151 class_15115) {
                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15115, (long)-3246142354067477930L, (long)l);
                }
            }
            try {
                try {
                    if (callSite2 != false || callSite == false) break block45;
                }
                catch (class_151 class_15116) {
                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15116, (long)-3246142354067477930L, (long)l);
                }
                callSite = AntiAFK.e("\u00ea", (Object)arrayList, (Object)AntiAFK.e("\u00f6", (long)-3244691040732415265L, (long)l), (long)-3244706176674722834L, (long)l);
            }
            catch (class_151 class_15117) {
                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15117, (long)-3246142354067477930L, (long)l);
            }
        }
        return arrayList;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public void onDisable() {
        block4: {
            long l = a ^ 0x3E326458CE44L;
            try {
                try {
                    if (AntiAFK.e("\u00f6", (long)-4160236794960518564L, (long)l) == false || AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00f6", (long)-4160850996579268785L, (long)l), (long)-4154733508039966254L, (long)l) == null) break block4;
                }
                catch (class_151 class_1512) {
                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1512, (long)-4158739394558411028L, (long)l);
                }
                AntiAFK.e("\u00ef", (long)-4160822545139455454L, (long)l);
            }
            catch (class_151 class_1513) {
                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1513, (long)-4158739394558411028L, (long)l);
            }
        }
    }

    @Override
    public void onEnable() {
        block4: {
            long l = a ^ 0x119E9A7BCB65L;
            try {
                try {
                    AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)this, (long)-4362352776134481924L, (long)l), (long)-4364627183271305332L, (long)l);
                    AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00f6", (long)-4366519044398453425L, (long)l), (long)-4364627183271305332L, (long)l);
                    if (AntiAFK.e("\u00f6", (long)-4367663698895083651L, (long)l) == false || AntiAFK.e("\u00db", (Object)AntiAFK.e("\u00f6", (long)-4368316005798968722L, (long)l), (long)-4362224079160310541L, (long)l) == null) break block4;
                }
                catch (class_151 class_1512) {
                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1512, (long)-4366205612010292275L, (long)l);
                }
                AntiAFK.e("\u00ef", (long)-4365488972158270756L, (long)l);
            }
            catch (class_151 class_1513) {
                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1513, (long)-4366205612010292275L, (long)l);
            }
        }
    }

    public AntiAFK() {
        super(string, "Do things to prevent afk kick", (ModuleCategory)((Object)ModuleCategory.MISC));
        block5: {
            Setting[] settingArray;
            AntiAFK module_646CB5;
            long l;
            block4: {
                l = a ^ 0x1B3118C61A15L;
                CallSite callSite = AntiAFK.e("\u00ef", (long)1303952068707408779L, (long)l);
                AntiAFK module_646CB52 = this;
                String string = RusherhackImpl38.U((String)((Object)AntiAFK.c("d", (int)23446, (long)(0x22AC31FCD6969910L ^ l))));
                AntiAFK.c("d", (int)17604, (long)(0x7A2D1AA8EB418649L ^ l));
                AntiAFK module_646CB53 = this;
                module_646CB52.field480 = new NumberSetting<CallSite>((String)((Object)RusherhackImpl38.U(AntiAFK.c("d", (int)8872, (long)(0x6A5BD11FF35E602FL ^ l)))), AntiAFK.e("\u00ef", (float)20.0f, (long)1304959725965255484L, (long)l), AntiAFK.e("\u00ef", (float)1.0f, (long)1304959725965255484L, (long)l), AntiAFK.e("\u00ef", (float)60.0f, (long)1304959725965255484L, (long)l));
                AntiAFK module_646CB54 = this;
                module_646CB53.field28 = new BooleanSetting((String)((Object)InputBuilder.$(AntiAFK.c("d", (int)31248, (long)(0x8BA17975ACBB898L ^ l)))), (Boolean)((Object)AntiAFK.e("\u00ef", (boolean)((3 >> 2)) != 0, (long)1298340147742727662L, (long)l)));
                AntiAFK module_646CB55 = this;
                module_646CB52.field62 = new BooleanSetting((String)((Object)RusherhackImpl38.U(AntiAFK.c("d", (int)18440, (long)(0xFF4D0AC71A58A86L ^ l)))), (Boolean)((Object)AntiAFK.e("\u00ef", (3 & 4) != 0, (long)1298340147742727662L, (long)l)));
                AntiAFK module_646CB56 = this;
                module_646CB52.field471 = new NumberSetting<CallSite>((String)((Object)InputBuilder.$(AntiAFK.c("d", (int)6001, (long)(0x29EEED6D747AD5FEL ^ l)))), AntiAFK.e("\u00ef", (float)10.0f, (long)1304959725965255484L, (long)l), AntiAFK.e("\u00ef", (float)1.0f, (long)1304959725965255484L, (long)l), AntiAFK.e("\u00ef", (float)60.0f, (long)1304959725965255484L, (long)l));
                AntiAFK module_646CB57 = this;
                module_646CB52.field91 = new BooleanSetting((String)((Object)RusherhackImpl38.U(AntiAFK.c("d", (int)17240, (long)(0x7DA70C96328081DCL ^ l)))), (Boolean)((Object)AntiAFK.e("\u00ef", (3 & 4) != 0, (long)1298340147742727662L, (long)l)));
                AntiAFK module_646CB58 = this;
                module_646CB52.string77 = new BooleanSetting((String)((Object)InputBuilder.$(AntiAFK.c("d", (int)299, (long)(0x5518C7437475C3A2L ^ l)))), (Boolean)((Object)AntiAFK.e("\u00ef", (boolean)((5 >> 2)) != 0, (long)1298340147742727662L, (long)l)));
                AntiAFK module_646CB59 = this;
                module_646CB52.string84 = new BooleanSetting((String)((Object)RusherhackImpl38.U(AntiAFK.c("d", (int)10388, (long)(0x3FAC3EE804DD6A16L ^ l)))), (Boolean)((Object)AntiAFK.e("\u00ef", (boolean)((5 >> 3)) != 0, (long)1298340147742727662L, (long)l)));
                AntiAFK module_646CB510 = this;
                module_646CB52.field123 = new BooleanSetting((String)((Object)InputBuilder.$(AntiAFK.c("d", (int)17482, (long)(0x1400E970440E06C9L ^ l)))), (Boolean)((Object)AntiAFK.e("\u00ef", (boolean)((5 >> 3)) != 0, (long)1298340147742727662L, (long)l)));
                AntiAFK module_646CB511 = this;
                module_646CB52.field492 = new BooleanSetting((String)((Object)RusherhackImpl38.U(AntiAFK.c("d", (int)3559, (long)(0x2D30BCD1D4E34F6CL ^ l)))), (Boolean)((Object)AntiAFK.e("\u00ef", (3 & 4) != 0, (long)1298340147742727662L, (long)l)));
                AntiAFK module_646CB512 = this;
                module_646CB52.string12 = new BooleanSetting((String)((Object)InputBuilder.$(AntiAFK.c("d", (int)28679, (long)(0x70598A3C589E3282L ^ l)))), (Boolean)((Object)AntiAFK.e("\u00ef", (boolean)((5 >> 3)) != 0, (long)1298340147742727662L, (long)l)));
                AntiAFK module_646CB513 = this;
                module_646CB52.string114 = new BooleanSetting((String)((Object)RusherhackImpl38.U(AntiAFK.c("d", (int)26200, (long)(0x2B38B6C48BF24D4L ^ l)))), (Boolean)((Object)AntiAFK.e("\u00ef", (boolean)((3 >> 2)) != 0, (long)1298340147742727662L, (long)l)));
                AntiAFK module_646CB514 = this;
                module_646CB52.method35 = new Timer();
                AntiAFK module_646CB515 = this;
                module_646CB52.field366 = new Timer();
                Setting[] settingArray2 = new Setting[3 & 5];
                settingArray2[2 & 5] = AntiAFK.e("\u00db", (Object)this, (long)1302151523684622830L, (long)l);
                AntiAFK.e("\u00db", (Object)module_646CB52, (long)1304371462370371886L, (long)l).addSubSettings(settingArray2);
                CallSite callSite2 = callSite;
                try {
                    try {
                        module_646CB5 = this;
                        Setting[] settingArray3 = new Setting[AntiAFK.d("u", (int)27049, (long)(0x178DA63DD10EF05EL ^ l))];
                        settingArray3[3 ^ 3] = AntiAFK.e("\u00db", (Object)this, (long)1298505251493545761L, (long)l);
                        settingArray3[2 ^ 3] = AntiAFK.e("\u00db", (Object)this, (long)1305974628001104775L, (long)l);
                        settingArray3[2] = AntiAFK.e("\u00db", (Object)this, (long)1304371462370371886L, (long)l);
                        settingArray3[3] = AntiAFK.e("\u00db", (Object)this, (long)1299237285683478039L, (long)l);
                        settingArray3[4] = AntiAFK.e("\u00db", (Object)this, (long)1305802079788342650L, (long)l);
                        settingArray3[5] = AntiAFK.e("\u00db", (Object)this, (long)1304435410662010604L, (long)l);
                        settingArray3[AntiAFK.d("u", (int)20178, (long)(0x3DA22BA6AD775724L ^ l))] = AntiAFK.e("\u00db", (Object)this, (long)1304340952624703915L, (long)l);
                        settingArray3[AntiAFK.d("u", (int)1617, (long)(0x583EAC73C3B61FA5L ^ l))] = AntiAFK.e("\u00db", (Object)this, (long)1301912374463014702L, (long)l);
                        settingArray = settingArray3;
                        settingArray3[AntiAFK.d("u", (int)28882, (long)(0x6ECC166C964AE927L ^ l))] = AntiAFK.e("\u00db", (Object)this, (long)1304228305362214650L, (long)l);
                        if (callSite2 != false) break block4;
                        module_646CB5.registerSettings(settingArray);
                        if (AntiAFK.e("\u00f6", (long)1302379967983695373L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1512, (long)1303815793992198845L, (long)l);
                    }
                    module_646CB5 = this;
                    Setting[] settingArray4 = new Setting[3 & 5];
                    settingArray = settingArray4;
                    settingArray4[3 ^ 3] = AntiAFK.e("\u00db", (Object)this, (long)1305528595054443822L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1513, (long)1303815793992198845L, (long)l);
                }
            }
            module_646CB5.registerSettings(settingArray);
        }
    }

    @Subscribe
    private void string18(EventUpdate object) {
        Object object2;
        Object object3;
        long l;
        block38: {
            block39: {
                Object object4;
                CallSite callSite;
                block35: {
                    block36: {
                        CallSite callSite2;
                        Object object5;
                        block33: {
                            block34: {
                                block30: {
                                    block31: {
                                        block29: {
                                            l = a ^ 0x13794D02AF1AL;
                                            callSite = AntiAFK.e("\u00ef", (long)-6406483482759631228L, (long)l);
                                            AntiAFK module_646CB5 = object5;
                                            object5 = object;
                                            object = module_646CB5;
                                            try {
                                                try {
                                                    Object object6 = object;
                                                    callSite2 = AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object6, (long)-6410085012684029053L, (long)l), (double)((double)(AntiAFK.e("\u00ea", (Object)((Float)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object6, (long)-6410240831738596818L, (long)l), (long)-6408771694721206563L, (long)l))), (long)-6406829563916821998L, (long)l) * 1000.0f)), (long)-6410554838332335379L, (long)l);
                                                    if (callSite != false) break block29;
                                                    if (callSite2 == false) break block30;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1512, (long)-6406619205168898126L, (long)l);
                                                }
                                                callSite2 = AntiAFK.e("\u00ea", (Object)((Boolean)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object, (long)-6408400952526014840L, (long)l), (long)-6408771694721206563L, (long)l))), (long)-6410413330894254175L, (long)l);
                                            }
                                            catch (class_151 class_1513) {
                                                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1513, (long)-6406619205168898126L, (long)l);
                                            }
                                        }
                                        try {
                                            block32: {
                                                try {
                                                    try {
                                                        try {
                                                            if (callSite != false) break block31;
                                                            if (callSite2 == false) break block32;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1514, (long)-6406619205168898126L, (long)l);
                                                        }
                                                        callSite2 = AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00f6", (long)-6404227128903440879L, (long)l), (long)-6408866265760778041L, (long)l);
                                                        if (callSite != false) break block31;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1515, (long)-6406619205168898126L, (long)l);
                                                    }
                                                    if (callSite2 != false) break block30;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1516, (long)-6406619205168898126L, (long)l);
                                                }
                                            }
                                            callSite2 = AntiAFK.e("\u00ea", (Object)((Boolean)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object, (long)-6407207578648273887L, (long)l), (long)-6408771694721206563L, (long)l))), (long)-6410413330894254175L, (long)l);
                                        }
                                        catch (class_151 class_1517) {
                                            throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1517, (long)-6406619205168898126L, (long)l);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                if (callSite != false) break block33;
                                                if (callSite2 == false) break block34;
                                            }
                                            catch (class_151 class_1518) {
                                                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1518, (long)-6406619205168898126L, (long)l);
                                            }
                                            Object object7 = object;
                                            callSite2 = AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object7, (long)-6404628484823604481L, (long)l), (double)((double)(AntiAFK.e("\u00ea", (Object)((Float)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object7, (long)-6404923919829035807L, (long)l), (long)-6408771694721206563L, (long)l))), (long)-6406829563916821998L, (long)l) * 1000.0f)), (long)-6410554838332335379L, (long)l);
                                            if (callSite != false) break block33;
                                        }
                                        catch (class_151 class_1519) {
                                            throw (Throwable)AntiAFK.e("\u00ef", (Object)class_1519, (long)-6406619205168898126L, (long)l);
                                        }
                                        if (callSite2 != false) break block34;
                                    }
                                    catch (class_151 class_15110) {
                                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15110, (long)-6406619205168898126L, (long)l);
                                    }
                                }
                                return;
                            }
                            try {
                                object4 = object;
                                if (callSite != false) break block35;
                                callSite2 = AntiAFK.e("\u00ea", (Object)((Boolean)((Object)AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object4, (long)-6404582524621090271L, (long)l), (long)-6408771694721206563L, (long)l))), (long)-6410413330894254175L, (long)l);
                            }
                            catch (class_151 class_15111) {
                                throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15111, (long)-6406619205168898126L, (long)l);
                            }
                        }
                        try {
                            if (callSite2 == false || AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00f6", (long)-6406369406747702992L, (long)l), (double)5000.0, (long)-6410554838332335379L, (long)l) == false) break block36;
                        }
                        catch (class_151 class_15112) {
                            throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15112, (long)-6406619205168898126L, (long)l);
                        }
                        object5 = AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00f6", (long)-6410860120495419289L, (long)l), (long)-6410311323657235345L, (long)l);
                        while (AntiAFK.e("\u00ea", (Object)object5, (long)-6407991472796423237L, (long)l) != false) {
                            Object object8;
                            block37: {
                                object8 = (class_304)((Object)AntiAFK.e("\u00ea", (Object)object5, (long)-6406427387775045862L, (long)l));
                                try {
                                    if (callSite != false) break block37;
                                    if (AntiAFK.e("\u00ea", (Object)object8, (long)-6409912038974215536L, (long)l) == false) continue;
                                }
                                catch (class_151 class_15113) {
                                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15113, (long)-6406619205168898126L, (long)l);
                                }
                                object8 = object3;
                            }
                            AntiAFK.e("\u00ea", (Object)object8, (3 ^ 3) != 0, (long)-6404396905166632424L, (long)l);
                            if (callSite == false) continue;
                        }
                    }
                    object4 = object;
                }
                object2 = object5 = AntiAFK.e("\u00ea", (Object)object4, (long)-6404769827161007337L, (long)l);
                try {
                    try {
                        if (callSite != false) break block38;
                        if (AntiAFK.e("\u00ea", (Object)object2, (long)-6408431985961306733L, (long)l) == false) break block39;
                    }
                    catch (class_151 class_15114) {
                        throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15114, (long)-6406619205168898126L, (long)l);
                    }
                    return;
                }
                catch (class_151 class_15115) {
                    throw (Throwable)AntiAFK.e("\u00ef", (Object)class_15115, (long)-6406619205168898126L, (long)l);
                }
            }
            object2 = AntiAFK.e("\u00ea", (Object)object5, (int)AntiAFK.e("\u00ea", (Object)new Random(), (int)AntiAFK.e("\u00ea", (Object)object5, (long)-6410736437592955112L, (long)l), (long)-6406279514587860843L, (long)l), (long)-6407429946302166411L, (long)l);
        }
        object3 = (Rusherhack$183)((Object)object2);
        AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object3, (long)-6410731696947091134L, (long)l), (long)-6406918767295611003L, (long)l);
        AntiAFK.e("\u00ea", (Object)AntiAFK.e("\u00db", (Object)object, (long)-6410085012684029053L, (long)l), (long)-6407856647613383693L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5085;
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
                throw new RuntimeException("org/rusherhack/client/impl/AntiAFK", exception);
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
            AntiAFK.c[n2] = AntiAFK.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AntiAFK.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AntiAFK" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xBFD;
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
                throw new RuntimeException("org/rusherhack/client/impl/AntiAFK", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AntiAFK.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AntiAFK.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AntiAFK" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 23;
            case 1 -> 44;
            case 2 -> 25;
            case 3 -> 50;
            case 4 -> 2;
            case 5 -> 33;
            case 6 -> 56;
            case 7 -> 38;
            case 8 -> 46;
            case 9 -> 41;
            case 10 -> 53;
            case 11 -> 40;
            case 12 -> 17;
            case 13 -> 51;
            case 14 -> 58;
            case 15 -> 48;
            case 16 -> 45;
            case 17 -> 52;
            case 18 -> 14;
            case 19 -> 10;
            case 20 -> 62;
            case 21 -> 31;
            case 22 -> 28;
            case 23 -> 47;
            case 24 -> 34;
            case 25 -> 63;
            case 26 -> 32;
            case 27 -> 1;
            case 28 -> 16;
            case 29 -> 61;
            case 30 -> 29;
            case 31 -> 60;
            case 32 -> 21;
            case 33 -> 6;
            case 34 -> 39;
            case 35 -> 27;
            case 36 -> 42;
            case 37 -> 22;
            case 38 -> 36;
            case 39 -> 19;
            case 40 -> 8;
            case 41 -> 20;
            case 42 -> 43;
            case 43 -> 30;
            case 44 -> 54;
            case 45 -> 49;
            case 46 -> 3;
            case 47 -> 57;
            case 48 -> 5;
            case 49 -> 13;
            case 50 -> 59;
            case 51 -> 0;
            case 52 -> 15;
            case 53 -> 37;
            case 54 -> 12;
            case 55 -> 7;
            case 56 -> 4;
            case 57 -> 24;
            case 58 -> 26;
            case 59 -> 11;
            case 60 -> 9;
            case 61 -> 55;
            case 62 -> 35;
            default -> 18;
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
        AntiAFK.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "lOs\f[9pUqPA-`V:AE%fS`\f@!sQ:\u01ae";
        objectArray[1] = "\u000e_\\|g5\u0012E^ }!\u0002F\u00151z2\u0004\u0003N&|,\u0012\u0003o;x%\u0013";
        objectArray[2] = "to]-+Lhu_q1Xxv\u0014`5P~sN-8Ir3Ow0Uh3sm)Lo_Oj5]~o";
        objectArray[3] = "{fw\u000bd$pifD\u0019<cno\r";
        objectArray[4] = Long.TYPE;
        AntiAFK.k[4] = "java/lang/Long";
        objectArray[5] = "~ I\"\r#\u000b\u0000B-\u001clj\u000eI&\u00186\u001e";
        objectArray[6] = "wP>J1\u0001|_/\u0005S\u0002sV";
        objectArray[7] = "jMYSS vW[\u000fI4fT\u0010\u001eN'`\u0011M\u0018U!lQYSc:jS[\u001cO\u0006`KJ\u0014O2";
        objectArray[8] = "h\u0010Ov_\u001dv\u0018U9=\u0001q\u0005";
        objectArray[9] = "\u001dJ\u0003\u0013CV\u0016E\u0012\\\"X\u001dN\u0016\u0006";
        objectArray[10] = Boolean.TYPE;
        AntiAFK.k[10] = "java/lang/Boolean";
        objectArray[11] = "8'v3LQ$=toVE4>?~QV2{bxJP>;v3mA#!xsY";
        objectArray[12] = "0N\u007f-u\u00100Nhqy\u001f*\u0005hoy\n-t:6)";
        objectArray[13] = "h!\u007f\u0007\u0007Ht;}[\u001d\\d86J\u0019Tb=l\u0007\u001cPw?6\u02e8";
        objectArray[14] = "d2\u0013P`kx(\u0011\fz\u007fh+Z\u001d~wn.\u0000P{s{,Z\u0302";
        objectArray[15] = Integer.TYPE;
        AntiAFK.k[15] = "java/lang/Integer";
        objectArray[16] = "C3\u0006m{\u0015H<\u0017\"\u0017\u0016F>\u0015m;";
        objectArray[17] = "a\u001e0:L$}\u00042fV0m\u0007ywR8k\u0002#:\u0461";
        objectArray[18] = "A-16[VA-&jWY[f&tWL\\\u0017v)\u0006";
        objectArray[19] = "\t\u001a\u0001+*\u001f\u0017\u0012\u001bdM\u001e\u0006\t\u0016>k\u0018";
        objectArray[20] = "fsk\u001d\u0014\u001cm|zRh\u0005b||\u001eV\u0015";
        objectArray[21] = Double.TYPE;
        AntiAFK.k[21] = "java/lang/Double";
        objectArray[22] = Void.TYPE;
        AntiAFK.k[22] = "java/lang/Void";
        objectArray[23] = "A~O\u000e\f7]dMR\u0016#Mg\u0006C\u00110K\"[E\n6GbO\u000e07CnMR-'ZxAN\u0019";
        objectArray[24] = "jB^VN&jBI\nB)p\tI\u0014B<wx\u0019H\u0017";
        objectArray[25] = "is\u0011EsLb|\u0000\n\u001bLls\u0013";
        objectArray[26] = Float.TYPE;
        AntiAFK.k[26] = "java/lang/Float";
        objectArray[27] = "RS-\u0015J~NI/IPj^JdXTbXO>\u0015Y{T\u000f\rWWi\\M9";
        objectArray[28] = "\u000b*2_\u0013B\u0015\"(\u0010oV\u000f/+S";
        objectArray[29] = "\f\u0013\u00191\u0012*\f\u0013\u000em\u001e%\u0016X\u000es\u001e0\u0011)[,G";
        objectArray[30] = "\u0017\u001dd'\u001ad\u000b\u0007f{\u0000p\u001b\u0004-j\u0004x\u001d\u0001w'\u0001|\b\u0003-\u016b";
        objectArray[31] = ";P\u0001+{*;P\u0016ww%!\u001b\u0016iw0&jF4#";
        objectArray[32] = "A9\u0010eb\u0014_1\n*\r\u0013Y9\u001fw";
        objectArray[33] = "(T\u001c9{\f]t\u00176jC<z\u001c=n\u0019H";
        objectArray[34] = "-um(\u0010\u0016\u0004Lq2\u0012J\u001eXa1Y[\u0019Kgt\u0004]\u0002Mk4\u0010\u0016%\\v.\u001eV\u0011\u0002";
        objectArray[35] = ":zN<Y\u0002&`L`C\u00166c\u0007qG\u001e0f]<J\u0007<&OwJ\u0003 zL<F\u00181}Ew\u0005::l\\~N44|LuD\u0005,";
        objectArray[36] = "d\u0010~x/Ix\n|$5]h\t751Un\fmx4Q{\u000e7\u03ff";
        objectArray[37] = "\u0014Yr(q_\bCptkK\u0018@;eoC\u001eEa(bZ\u0012\u0005scb^\u000eYp(nE\u001f^yc-g\u0014O`jf";
        objectArray[38] = "AP/\u000e<bhi3\u0014>>r}#\u0017u/un%R()nh)\u0012<bIy4\b2\"}'";
        objectArray[39] = "\u000f@hy\u0003\u0001\u0013Zj%\u0019\u0015\u0003Y!4\u001d\u001d\u0005\\{y\u0018\u0019\u0010^!\u02cb";
        objectArray[40] = "x`S\u0001J=dzQ]P)ty\u001aLT!r|@\u0001Q%g~\u001aJN-yfG\u0001_)zw\u001a\u05a9";
        objectArray[41] = "\u0007Qb!nI\u001bK`}t]\u000bH+lpU\rMq!uQ\u0018O+jjY\u0006Wv!{]\u0005F+K";
        objectArray[42] = "j\u001a6&NPv\u00004zTDf\u0003\u007fkPL`\u0006%&]UlF7m]Qp\u001a4&QJa\u001d=m\u0012qj\u000f6dYDg\u00044ESAp\u00044";
        objectArray[43] = ",\r'\u0014h}x\u0017=Q\nv\u007f\u0019\u0004\u0017`D~\t#\u000blphu&\u000ex&r\u00074\np|\u0013\u001b=\u000ez~r\u0007.Ux\u001f";
        objectArray[44] = "\u000bv\u0011\u000e\u0010B\u00006\u0010\u0019.G\rr\u0014\u000eBuY3JX.\u001d\naO\u001bS\u0019\u001cuJi";
        objectArray[45] = "5Amk\u000fqa[w.m|gEK|\tng9+%\u001dos\u0005/*\u0004}\n";
        objectArray[46] = "G \u0012[\u0001|\n/\u0017H|^0\r:b|4\u0016!\t\\\u0005y\u0019$\u001a";
        objectArray[47] = "n]IW \u001clCBK^dHan%9FeH[\u0018;XnT";
        objectArray[48] = "J?#8?\u0003U&qU\u02512\u00181copM\u001ahz,";
        objectArray[49] = "rz\u0002vT\np#\u001b5i\u000e.o\u0011L\u0000\n0dB7\u0016\u0011\u007f||";
        objectArray[50] = "xmz\u0003\u0004j5b\u007f\u0010yz\"qz\u001e\u001f\u0013$3v\u0014\u0012z,| \u0010";
        objectArray[51] = "9Af>5*&X4S\u017e\u001bk\u0014fc6+iR8?";
        objectArray[52] = "AI\u0014n\rd\u001a\u0010Kzj \u0011\u000e\r|\u0006X\u0015\u0011O)S&\n\u0018\f.jg\u0012\u001aMc\u0017c\u0004\u000eH\u0011";
        objectArray[53] = "v\u0007Wk8o}GV|\u0006a|\u0012V`Q6#O\r\feb,@_79b$\u0005";
        objectArray[54] = "\u0019Yy\tKL\u0019W{L\"\u001c\u0014\\`\\K\u0010-R`LOvLQk\nP\u000bHG\u007f\u000f\"";
        objectArray[55] = "!8#st1#a:0I/`2' 5)f_1%+?\u007f??+$.\u001c";
        objectArray[56] = "zi\u001c\fs0epNa\u0469\u0001zn@\u001bjfq}H\u0011";
        objectArray[57] = "'*\u007fn\u000f1-.c,r\u00be]xu\u007fI> |ckLL";
        objectArray[58] = "Q+\u0012)z0_!\u0011{@?T%N+\u0017h\u0004p\u0011G/+G.L%?iR8";
        objectArray[59] = "8{~@KV'b,-\u0297gn.\"R^[5w}F";
        objectArray[60] = "\u0015^,0J;\u001fZ0r7\u053eoI!.I;\u0012C%2\u000b";
        objectArray[61] = "\u0017\u0019%_\u0000\r\u0007[0If\n\u0015\u001f7^\n8A_l\u0005fP\u0012\flK\u001bT\u0004\u0018i9";
        objectArray[62] = "2O\u0007xkb2A\u0005=\u0002&1I\u0007-E6X\u0012\u0010/9*%\u0016\u0006;<X2O\u0007xkb2A\u0005=\u0002";
        objectArray[63] = "wx_,`~:wZ?\u001d]\u0001Dw\nP\u0007wx_,`~:wZ?";
        objectArray[64] = "\u0018#=\u0019\f'\u001az$Z17H8CJN'\\z8\\UhDD}\u0013A$\\xy\u001cX6%";
        objectArray[65] = "r#HX\b4,gK^51lX\u0011NIXrmAHH x \u0000S5epbJ\bJg){\t5";
        objectArray[66] = "idCM\u007fJ$kF^\u0002v\u001fZo73S9~_N~\\<m";
        objectArray[67] = "9m1[9L!kf\b@\u0427B66]{\u000e?2 I~|";
        objectArray[68] = "\b\u0005Z-4D\u0017\u001c\b@\u014euZPZp7EX\u0016\u0004,";
        objectArray[69] = ".;HA#~1\"\u001a,\u03e6O|nH\u001c \u007f~(\u0016@";
        objectArray[70] = "A\u001aP\u0019\u0005~\u001e\u0000\b\ff\u0412%\u001eQ\u0002\u0016{D\u0002BY\u0014\u001a";
        objectArray[71] = ")7N\u0013Ug-3VVlnt,ZF\u0010\u0000)7N\u0013Ug-3VVlebgBR\u0014o/&Y/Vabj\u0006HRez/?";
        objectArray[72] = "%/?\u001ek9-`i\u001a\u0000*5wR\u001db48p3\u0001qo:\u0011";
        objectArray[73] = "8\u0013{7O(a\tg(5?<\u0016i:k8<\fmFT?b@y/Oa3K\u0000";
        objectArray[74] = "XE\u0015<\u0001jG\\GQ\u0175[\n\u0010\u0015a\u0002k\bVK=";
        objectArray[75] = "G\u0016g^\u0012(X\u000f53\u0109\u0019\u0015Cg\u0003\u0011)\u0017\u00059_";
        objectArray[76] = "/\u0002iuD:0\u001b;\u0018_\u000bp\u0000-&Xo\u007f\u001b.\u007f6;+\u0011ivR40\u00120\u0018";
        objectArray[77] = "\u0014M\u000e\u0015!\r]\u0004\u0018IA\u001d-\u000e\u0014\t}\bJ\n\u0010\u001181\u0017U\u0004DxV\u0013Q\u001c\u0001A";
        objectArray[78] = "Nk\u001cok/\u001b2\u0006-U\u0192'2\u001bb,|\\$\u0000-4B";
        objectArray[79] = "HKWM\u0013nFEX\\phIWI<N>T[L\u0000J1MI5";
        objectArray[80] = "{He9\b|dQ7T\u03eeM)\u001ded\u000b}+[;8";
        objectArray[81] = "h5[E\u000b|%:^Vv^\u0006\u0014|pv494@B\u000fy61S";
        objectArray[82] = "i\u0010CO*fkIZ\f\u0017x/:X\rkhTHW\u001a,k)LA\u000e)\u0019";
        objectArray[83] = "\u0001\bV^e1\u001e\u0011\u00043\u00d4\u0000S]V\u0003f0Q\u001b\b_";
        objectArray[84] = "`\u0017T ?5\u007f\u000e\u0006M\u041d\u00042BT}<40\u0004\n!";
        objectArray[85] = "5Hd\u0015\u007f6;BgGE90F8\u0017\u0012na\u0017m{*-#M:\u0019:o6[";
        objectArray[86] = ",mCWs&;yRO\u0016:9dOVj-.PCQj!2dU-o$&2O_} .h.Ct$$jO_g\u007f&\u000b";
        objectArray[87] = "'>\b\u001ePO|gW\n7\u001cs~6\u0000R\u001e\u001e9Z\u000e]\u0014lg\u0004\u0002\bs";
        objectArray[88] = "0q?>\u0013v>\u007f0/pv5f\u001b\"\u0000j\\\"7 Kd!&!4N\u0016";
        objectArray[89] = "\u000ezk2X\u0006\u0000ph`b\t\u000bt705^Z)j\\\r\u001d\u0018\u007f5>\u001d_\ri";
        objectArray[90] = ".!H\u0018`yux\u0017\f\u0007?zfG\u001b\u0007+uyZ\u0006f7f\"Xg";
        objectArray[91] = "(Cx\u001a\b &I{H2/-M$\u0018ex|\u0011|t];>F&\u0016My+P";
        objectArray[92] = " o|;Dzyu`$>})iz'ym@lip\u000fz)w7!\u0004\u0003 o|;Dzyu`$>";
        objectArray[93] = "\u0001!E\u0002<\u001cEcV\b\u0002\u010ez~O\u0002d\u0016\u0018n\r\u0017rp";
        objectArray[94] = "B\u007f]8o$Lu^jU+Gq\u0001:\u0002|\u0017%^V:?Tz\u00034*}Al";
        objectArray[95] = "\u0016hvAS3C1l\u0003m\u0493\u007f1qL\u0014`\u0004'j\u0003\f^";
        objectArray[96] = "IP|NH.K\te\ru8\u0018[\u0002JE!\bN>NJ8\u001a7=\u001e\u001aj\u0006J9\b\u000eot";
        objectArray[97] = "g\u0018Jc)U*\u0017OpTn\u000b=s\u0019eL7\u0002V`(C2\u0011";
        objectArray[98] = "f#0g5Vls10N7\u001eyh-rSy}l57j$\"x`w\r &`%N";
        objectArray[99] = "J[%}<I\u0007T nAz2a\u0005[\u0006v6;ug J\u0006B8h%Y";
        objectArray[100] = "y.3$4uf7aI\u041cDy)o3-#r:g9";
        objectArray[101] = "H\u000b-\u000e&\u007fCK,\u0019\u0018qB\u001e,\u0005O&\u001dBpi||\u001b\u001dr\brv\u0018O";
        objectArray[102] = "RjTC\b4Ms\u0006.\u0524\u0005\u0000d\u0014\u0014Gz\u0002=\rWz";
        objectArray[103] = "Qg6\u0019\u000b\u0015Vd3\u001c4\u01c9;&=\u0019\u000f\u0000F\"+\r\n";
        objectArray[104] = "vjdQ)zis6<\u03f8K ?8C<w{fgW";
        objectArray[105] = "\u0010\r\u001bK ,\u000f\u0014I&\u0423\u001dBX\u001b\u0016#-@\u001eEJ";
        objectArray[106] = "r1\u0016}j=|z\u001deR>uV\u0000w=;cfg'805x\u001a#.$0\n";
        objectArray[107] = "^c\u000fS\u001a]Pi\f\u0001 R[mSQw\u0005\n;\r=OFHfQ__\u0004]p";
        objectArray[108] = "\u000f[q\u0005K\r\u001f\u0019d\u0013-\n\r]c\u0004A8Z\u001a?S\u0014o_KlX_\u0012[]x]-\u0001\u0002Es\u0002L\u001d\u0011\u001eqc";
        objectArray[109] = "V5m8IF\u0001ff:3[\u0003<+ltKjcfnYB\u0018=8b\f%V5m8IF\u0001ff:3";
        objectArray[110] = "^iX{`]Vs\u0017aY\tT\u0013Cr<\u000b\u0001sH2=\u001c";
        objectArray[111] = "8!J\u001e3\u0014g;\u0012\u000bP\u03bb\\%K\u0005 \u0011=9X^\"p";
        objectArray[112] = "O/:J]FP6h'\u0543w\u0019zfXHKB#9L";
        objectArray[113] = "\u001c{j\u000ec\u0007\u0015&sI\u001a\u001a\u00123u5|\u0000\u007f*v\u000bcB\u0004<mD{|\u0016<v\r$\u0007\u0000'9\u0015\u001a";
        Object[] objectArray2 = objectArray;
        objectArray[114] = "t,5h\u0018O9#0{em\u0019\u0005\bIe\u0007%-.o\u001cJ*(=";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AntiAFK.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AntiAFK.j[n] = clazz = Class.forName(k[n]);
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
        Field field = AntiAFK.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AntiAFK.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AntiAFK.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AntiAFK.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AntiAFK.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AntiAFK.o(clazz3, string2, clazz2)) != null) {
                    AntiAFK.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AntiAFK.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AntiAFK.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AntiAFK.D(634579342314855L, 0L);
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
        Method method = AntiAFK.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AntiAFK.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AntiAFK.C(l, l2);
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
                clazz3 = AntiAFK.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AntiAFK.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AntiAFK.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AntiAFK.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AntiAFK.D(634579342314855L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AntiAFK.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AntiAFK.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AntiAFK.D(634579342314855L, 0L);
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
            if (c == '\u00db' || c == 'h' || c == '\u00f6' || c == '\u00ec') {
                field = AntiAFK.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AntiAFK.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ea' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AntiAFK.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AntiAFK" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AntiAFK.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiAFK.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AntiAFK.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

