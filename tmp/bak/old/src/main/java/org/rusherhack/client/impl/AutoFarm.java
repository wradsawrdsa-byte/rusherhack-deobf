/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_1723;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2211;
import net.minecraft.class_2248;
import net.minecraft.class_2256;
import net.minecraft.class_2266;
import net.minecraft.class_2302;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_2445;
import net.minecraft.class_2523;
import net.minecraft.class_3965;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoFarm
extends ToggleableModule {
    private final BooleanSetting V;
    private final BooleanSetting string146;
    private final NumberSetting<Float> field387;
    private final BooleanSetting field381;
    private final Map<class_2338, class_2248> method47;
    private final ColorSetting field411;
    private final NumberSetting<Integer> invoke97;
    private class_2338 invoke46;
    private class_2248 field636;
    private final BooleanSetting field471;
    private final Timer invoke128;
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
    private void field562(EventRender3D eventRender3D) {
        CallSite callSite;
        AutoFarm module_E3B138;
        class_2338 class_23382;
        CallSite callSite2;
        long l;
        block31: {
            block37: {
                block30: {
                    CallSite callSite3;
                    block29: {
                        l = a ^ 0x7394BE32FDF6L;
                        callSite2 = AutoFarm.e("\u00cf", (long)30229237491639626L, (long)l);
                        module_E3B138 = class_23382;
                        try {
                            try {
                                try {
                                    callSite3 = AutoFarm.e("V", (Object)((Boolean)((Object)AutoFarm.e("V", (Object)AutoFarm.e("\u00fa", (Object)module_E3B138, (long)29707770107318879L, (long)l), (long)27603615453944223L, (long)l))), (long)24042111607044264L, (long)l);
                                    if (callSite2 == false) break block29;
                                    if (callSite3 == false) break block30;
                                }
                                catch (class_151 class_1512) {
                                    throw AutoFarm.e("\u00cf", (Object)class_1512, (long)29861834662601547L, (long)l);
                                }
                                callSite = AutoFarm.e("\u00fa", (Object)module_E3B138, (long)29220739179621435L, (long)l);
                                if (callSite2 == false) break block31;
                            }
                            catch (class_151 class_1513) {
                                throw AutoFarm.e("\u00cf", (Object)class_1513, (long)29861834662601547L, (long)l);
                            }
                            callSite3 = AutoFarm.e("V", (Object)callSite, (long)25016460435153243L, (long)l);
                        }
                        catch (class_151 class_1514) {
                            throw AutoFarm.e("\u00cf", (Object)class_1514, (long)29861834662601547L, (long)l);
                        }
                    }
                    if (callSite3 == false) break block37;
                }
                return;
            }
            EventRender3D eventRender3D2 = eventRender3D;
            AutoFarm.e("V", (Object)AutoFarm.e("V", (Object)eventRender3D2, (long)24231560084657024L, (long)l), (long)26746050500218571L, (long)l);
            AutoFarm.e("V", (Object)AutoFarm.e("V", (Object)eventRender3D2, (long)28336965408394036L, (long)l), (Object)AutoFarm.e("V", (Object)eventRender3D, (long)24231560084657024L, (long)l), (long)26960621283112602L, (long)l);
            AutoFarm.e("V", (Object)AutoFarm.e("V", (Object)eventRender3D2, (long)28336965408394036L, (long)l), (float)2.0f, (long)30930323952547273L, (long)l);
            callSite = AutoFarm.e("\u00fa", (Object)module_E3B138, (long)29220739179621435L, (long)l);
        }
        CallSite callSite4 = AutoFarm.e("V", (Object)AutoFarm.e("V", (Object)callSite, (long)23288922397714536L, (long)l), (long)26327456037173908L, (long)l);
        block24: while (true) {
            block32: {
                CallSite callSite5 = callSite4;
                block25: while (true) {
                    Object object = AutoFarm.e("V", (Object)callSite5, (long)26280724855142681L, (long)l);
                    while (object != false) {
                        CallSite callSite6;
                        CallSite callSite7;
                        CallSite callSite8;
                        CallSite callSite9;
                        Object object2;
                        block35: {
                            block36: {
                                CallSite callSite10;
                                block33: {
                                    block34: {
                                        object2 = (Map.Entry)((Object)AutoFarm.e("V", (Object)callSite4, (long)25768014509563449L, (long)l));
                                        class_23382 = (class_2338)((Object)AutoFarm.e("V", (Object)object2, (long)29476945228271910L, (long)l));
                                        object2 = (class_2248)((Object)AutoFarm.e("V", (Object)object2, (long)24939709920162313L, (long)l));
                                        try {
                                            try {
                                                try {
                                                    if (callSite2 == false) break block32;
                                                    reference tmp0 = AutoFarm.e("\u00cf", (Object)class_23382, (long)22795100258244739L, (long)l) - AutoFarm.e("V", (Object)((Float)((Object)AutoFarm.e("V", (Object)AutoFarm.e("\u00fa", (Object)module_E3B138, (long)24074689759054443L, (long)l), (long)27603615453944223L, (long)l))), (long)29174202435163673L, (long)l) * 2.0f;
                                                    callSite10 = tmp0 == 0 ? 0 : (tmp0 > 0 ? 1 : -1);
                                                    if (callSite2 == false) break block33;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw AutoFarm.e("\u00cf", (Object)class_1515, (long)29861834662601547L, (long)l);
                                                }
                                                if (callSite10 <= 0) break block34;
                                            }
                                            catch (class_151 class_1516) {
                                                throw AutoFarm.e("\u00cf", (Object)class_1516, (long)29861834662601547L, (long)l);
                                            }
                                            callSite5 = callSite4;
                                            continue block25;
                                        }
                                        catch (class_151 class_1517) {
                                            throw AutoFarm.e("\u00cf", (Object)class_1517, (long)29861834662601547L, (long)l);
                                        }
                                    }
                                    callSite10 = AutoFarm.e("V", (Object)AutoFarm.e("\u00fa", (Object)AutoFarm.e("\u00fd", (long)30457348306729634L, (long)l), (long)28548208601605422L, (long)l), (Object)class_23382, (long)26683051979140818L, (long)l);
                                }
                                callSite8 = callSite9 = callSite10;
                                try {
                                    try {
                                        if (callSite2 == false) break block35;
                                        if (callSite8 == false) break block36;
                                    }
                                    catch (class_151 class_1518) {
                                        throw AutoFarm.e("\u00cf", (Object)class_1518, (long)29861834662601547L, (long)l);
                                    }
                                    if (AutoFarm.e("V", (Object)((Boolean)((Object)AutoFarm.e("V", (Object)AutoFarm.e("\u00fa", (Object)module_E3B138, (long)30726675914015804L, (long)l), (long)27603615453944223L, (long)l))), (long)24042111607044264L, (long)l) == false) continue block24;
                                }
                                catch (class_151 class_1519) {
                                    throw AutoFarm.e("\u00cf", (Object)class_1519, (long)29861834662601547L, (long)l);
                                }
                                object = object2 instanceof class_2302;
                                if (callSite2 == false) continue;
                                try {
                                    try {
                                        if (callSite2 == false) break block35;
                                        if (object != false) break block36;
                                    }
                                    catch (class_151 class_15110) {
                                        throw AutoFarm.e("\u00cf", (Object)class_15110, (long)29861834662601547L, (long)l);
                                    }
                                    callSite5 = callSite4;
                                    continue block25;
                                }
                                catch (class_151 class_15111) {
                                    throw AutoFarm.e("\u00cf", (Object)class_15111, (long)29861834662601547L, (long)l);
                                }
                            }
                            callSite8 = callSite9;
                        }
                        try {
                            callSite7 = callSite8 != false ? AutoFarm.e("\u00cf", (long)25867143799267947L, (long)l) : AutoFarm.e("V", (Object)AutoFarm.e("V", (Object)AutoFarm.e("\u00fa", (Object)AutoFarm.e("\u00fd", (long)30457348306729634L, (long)l), (long)28548208601605422L, (long)l), (Object)class_23382, (long)26840127718521110L, (long)l), (Object)AutoFarm.e("\u00fa", (Object)AutoFarm.e("\u00fd", (long)30457348306729634L, (long)l), (long)28548208601605422L, (long)l), (Object)class_23382, (long)27423105584061475L, (long)l);
                        }
                        catch (class_151 class_15112) {
                            throw AutoFarm.e("\u00cf", (Object)class_15112, (long)29861834662601547L, (long)l);
                        }
                        object2 = callSite7;
                        try {
                            callSite6 = callSite9 != false ? AutoFarm.e("\u00fd", (long)28226356697470632L, (long)l) : AutoFarm.e("\u00fd", (long)25986677268060561L, (long)l);
                        }
                        catch (class_151 class_15113) {
                            throw AutoFarm.e("\u00cf", (Object)class_15113, (long)29861834662601547L, (long)l);
                        }
                        callSite9 = AutoFarm.e("V", (Object)AutoFarm.e("\u00cf", (Object)callSite6, (int)50, (long)27444558467436015L, (long)l), (long)30103557486577784L, (long)l);
                        callSite5 = callSite4;
                        boolean bl = 2 ^ 3;
                        AutoFarm.e("V", (Object)AutoFarm.e("V", (Object)eventRender3D, (long)28336965408394036L, (long)l), (Object)object2, (double)((double)AutoFarm.e("V", (Object)class_23382, (long)24764518311365739L, (long)l)), (double)((double)AutoFarm.e("V", (Object)class_23382, (long)27189060758550117L, (long)l)), (double)((double)AutoFarm.e("V", (Object)class_23382, (long)28871309884924053L, (long)l)), (boolean)bl, (boolean)bl, (int)callSite9, (long)26392492317204922L, (long)l);
                        continue block25;
                    }
                    break;
                }
                EventRender3D eventRender3D3 = eventRender3D;
                AutoFarm.e("V", (Object)AutoFarm.e("V", (Object)eventRender3D3, (long)28336965408394036L, (long)l), (long)28000653000071838L, (long)l);
                AutoFarm.e("V", (Object)AutoFarm.e("V", (Object)eventRender3D3, (long)24231560084657024L, (long)l), (long)27368949573374552L, (long)l);
            }
            return;
        }
    }

    @Subscribe
    private void string118(EventLoadWorld object) {
        long l = a ^ 0x1C67E56135EBL;
        AutoFarm module_E3B138 = object2;
        Object object2 = object;
        object = module_E3B138;
        ((AutoFarm)object).invoke46 = null;
        ((AutoFarm)object).field636 = null;
        ((AutoFarm)object).method47.clear();
    }

// [decompilation] body replaced: obfuscated control flow
    private void method41() {

    }
    @Subscribe
    private void field460(EventUpdate object) {
        Object object2;
        block19: {
            boolean bl;
            block17: {
                int n;
                block18: {
                    block14: {
                        Object object3;
                        block16: {
                            block15: {
                                long l = a ^ 0x24EBCE6B6288L;
                                n = AutoEat.string85();
                                AutoFarm module_E3B138 = object4;
                                Object object4 = object;
                                object = module_E3B138;
                                try {
                                    try {
                                        try {
                                            try {
                                                Object object5 = object;
                                                bl = ((AutoFarm)object5).invoke128.ticksPassed((Integer)((AutoFarm)object5).invoke97.getValue());
                                                if (n == 0) break block14;
                                                if (bl) break block15;
                                            }
                                            catch (class_151 class_1512) {
                                                throw AutoFarm.a(class_1512);
                                            }
                                            object3 = object;
                                            if (n != 0) {
                                            }
                                            break block16;
                                        }
                                        catch (class_151 class_1513) {
                                            throw AutoFarm.a(class_1513);
                                        }
                                        if (((AutoFarm)object3).invoke46 == null) break block15;
                                    }
                                    catch (class_151 class_1514) {
                                        throw AutoFarm.a(class_1514);
                                    }
                                    return;
                                }
                                catch (class_151 class_1515) {
                                    throw AutoFarm.a(class_1515);
                                }
                            }
                            object3 = object;
                        }
                        bl = ((AutoFarm)object3).field501();
                    }
                    try {
                        if (n == 0) break block17;
                        if (!bl) break block18;
                    }
                    catch (class_151 class_1516) {
                        throw AutoFarm.a(class_1516);
                    }
                    return;
                }
                try {
                    object2 = object;
                    if (n == 0) break block19;
                    bl = ((AutoFarm)object2).field535();
                }
                catch (class_151 class_1517) {
                    throw AutoFarm.a(class_1517);
                }
            }
            if (bl) {
                return;
            }
            object2 = object;
        }
        ((AutoFarm)object2).method41();
    }

    private static /* synthetic */ boolean lambda$bonemealCrops$2(class_1799 class_17992) {
        long l = a ^ 0x7CDEC360CA82L;
        return class_17992.method_31574(class_1802.field_8324);
    }

    public AutoFarm() {
        super("AutoFarm", "Farms animals and crops around you", (ModuleCategory)((Object)AutoFarm.e("\u00fd", (long)6326864631368279768L, (long)l)));
        long l = a ^ 0x62F1EF1CAA6FL;
        AutoFarm module_E3B138 = this;
        AutoFarm module_E3B1382 = this;
        module_E3B138.V = new BooleanSetting((String)((Object)AutoFarm.e("\u00cf", (Object)"X z)k+~", (long)6340863147212962046L, (long)l)), (Boolean)((Object)AutoFarm.e("\u00cf", (4 ^ 5) != 0, (long)6327375119701306859L, (long)l)));
        AutoFarm module_E3B1383 = this;
        module_E3B1382.field471 = new BooleanSetting((String)((Object)AutoFarm.e("\u00cf", (Object)AutoFarm.c("g", (int)2825, (long)(0x25DB8C359A78C090L ^ l)), (long)6323172135095808823L, (long)l)), (Boolean)((Object)AutoFarm.e("\u00cf", (boolean)(3 >> 1), (long)6327375119701306859L, (long)l)));
        AutoFarm module_E3B1384 = this;
        module_E3B138.field411 = AutoFarm.e("V", (Object)new ColorSetting((String)((Object)AutoFarm.e("\u00cf", (Object)AutoFarm.c("g", (int)31469, (long)(0x3CA7C7DDA1A83172L ^ l)), (long)6340863147212962046L, (long)l)), (Color)((Object)AutoFarm.e("\u00cf", (Object)AutoFarm.e("\u00fd", (long)6339375253036354652L, (long)l), (int)50, (long)6338976778322074230L, (long)l))), (3 & 5) != 0, (long)6324021379687213957L, (long)l);
        AutoFarm module_E3B1385 = this;
        module_E3B138.invoke97 = new NumberSetting<CallSite>((String)((Object)AutoFarm.e("\u00cf", (Object)AutoFarm.c("g", (int)25141, (long)(0x3463CC2FEECAA9A1L ^ l)), (long)6323172135095808823L, (long)l)), AutoFarm.e("\u00cf", (int)(3 ^ 3), (long)6339592325158419905L, (long)l), AutoFarm.e("\u00cf", (int)(2 & 5), (long)6339592325158419905L, (long)l), AutoFarm.e("\u00cf", (int)20, (long)6339592325158419905L, (long)l));
        AutoFarm module_E3B1386 = this;
        module_E3B138.field381 = new BooleanSetting((String)((Object)AutoFarm.e("\u00cf", (Object)AutoFarm.c("g", (int)25147, (long)(0x5B2FBE5D0CF729A5L ^ l)), (long)6340863147212962046L, (long)l)), (Boolean)((Object)AutoFarm.e("\u00cf", (boolean)(5 >> 2), (long)6327375119701306859L, (long)l)));
        AutoFarm module_E3B1387 = this;
        module_E3B138.field387 = new NumberSetting<CallSite>((String)((Object)AutoFarm.e("\u00cf", (Object)AutoFarm.c("g", (int)7822, (long)(0x4639A9FBC760D514L ^ l)), (long)6323172135095808823L, (long)l)), AutoFarm.e("\u00cf", (float)3.0f, (long)6324890611863384785L, (long)l), AutoFarm.e("\u00cf", (float)1.0f, (long)6324890611863384785L, (long)l), AutoFarm.e("\u00cf", (float)6.0f, (long)6324890611863384785L, (long)l));
        AutoFarm module_E3B1388 = this;
        module_E3B138.string146 = new BooleanSetting((String)((Object)AutoFarm.e("\u00cf", (Object)AutoFarm.c("g", (int)29716, (long)(0x60ECA581B754BF8FL ^ l)), (long)6340863147212962046L, (long)l)), (Boolean)((Object)AutoFarm.e("\u00cf", (3 & 5) != 0, (long)6327375119701306859L, (long)l)));
        AutoFarm module_E3B1389 = this;
        module_E3B138.invoke128 = new Timer();
        AutoFarm module_E3B13810 = this;
        module_E3B138.method47 = new HashMap<class_2338, class_2248>();
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 ^ 3] = AutoFarm.e("\u00fa", (Object)this, (long)6324730603648116327L, (long)l);
        AutoFarm.e("V", (Object)AutoFarm.e("\u00fa", (Object)module_E3B138, (long)6336734457604507078L, (long)l), (Object)settingArray, (long)6326129226223988001L, (long)l);
        Setting[] settingArray2 = new Setting[6];
        settingArray2[3 >> 2] = AutoFarm.e("\u00fa", (Object)this, (long)6337753088527799205L, (long)l);
        settingArray2[2 ^ 3] = AutoFarm.e("\u00fa", (Object)this, (long)6336734457604507078L, (long)l);
        settingArray2[2] = AutoFarm.e("\u00fa", (Object)this, (long)6337397948052327504L, (long)l);
        settingArray2[3] = AutoFarm.e("\u00fa", (Object)this, (long)6326378687580654813L, (long)l);
        settingArray2[4] = AutoFarm.e("\u00fa", (Object)this, (long)6326597228370910706L, (long)l);
        settingArray2[5] = AutoFarm.e("\u00fa", (Object)this, (long)6323056307786455980L, (long)l);
        AutoFarm.e("V", (Object)this, (Object)settingArray2, (long)6324109025445272953L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int field428(int n, boolean bl) {
        int n2;
        block18: {
            int n3;
            int n4;
            int n5;
            block19: {
                int n6;
                block16: {
                    block17: {
                        int n7;
                        int n8;
                        block14: {
                            block15: {
                                int n9;
                                block12: {
                                    block13: {
                                        long l = a ^ 0x15CFCA9F2851L;
                                        AutoFarm module_E3B138 = this;
                                        n5 = -1;
                                        n8 = AutoEat.invoke21();
                                        try {
                                            try {
                                                n9 = class_1723.method_36211(n);
                                                if (n8 != 0) break block12;
                                                if (n9 == 0) break block13;
                                            }
                                            catch (class_151 class_1512) {
                                                throw AutoFarm.a(class_1512);
                                            }
                                            InventoryUtils.setHotbarSlot(n % 9);
                                            return n5;
                                        }
                                        catch (class_151 class_1513) {
                                            throw AutoFarm.a(class_1513);
                                        }
                                    }
                                    n9 = n;
                                }
                                n4 = n9;
                                try {
                                    n7 = Globals.mc.field_1724.method_45015();
                                    if (n8 != 0) break block14;
                                    if (n7 == 0) break block15;
                                }
                                catch (class_151 class_1514) {
                                    throw AutoFarm.a(class_1514);
                                }
                                n4 -= 9;
                                n4 += ContainerUtils.getMenuSize(Globals.mc.field_1724.field_7512);
                            }
                            n7 = InventoryUtils.findItemHotbar(class_1802.field_8162);
                        }
                        n6 = n3 = n7;
                        try {
                            try {
                                try {
                                    if (n8 != 0) break block16;
                                    if (n6 == -1) break block17;
                                }
                                catch (class_151 class_1515) {
                                    throw AutoFarm.a(class_1515);
                                }
                                n2 = bl;
                                if (n8 != 0) break block18;
                            }
                            catch (class_151 class_1516) {
                                throw AutoFarm.a(class_1516);
                            }
                            if (n2 == 0) break block19;
                        }
                        catch (class_151 class_1517) {
                            throw AutoFarm.a(class_1517);
                        }
                    }
                    n3 = InventoryUtils.getSelectedHotbarSlot();
                    n6 = n;
                }
                n5 = n6;
            }
            InventoryUtils.swapSlots(n4, n3);
            InventoryUtils.setHotbarSlot(n3);
            n2 = n5;
        }
        return n2;
    }

    private /* synthetic */ boolean lambda$breakCrops$0(class_2338 object) {
        int n;
        block10: {
            block11: {
                long l = a ^ 0x15F932197765L;
                int n2 = AutoEat.string85();
                AutoFarm module_E3B138 = object2;
                Object object2 = object;
                object = module_E3B138;
                try {
                    try {
                        try {
                            try {
                                n = Globals.mc.field_1687.method_22347((class_2338)object2);
                                if (n2 == 0) break block10;
                                if (n == 0) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw AutoFarm.a(class_1512);
                            }
                            float f = GlobalsImpl11.string77((class_2338)object2) - ((Float)((AutoFarm)object).field387.getValue()).floatValue();
                            n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                            if (n2 == 0) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw AutoFarm.a(class_1513);
                        }
                        if (n <= 0) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw AutoFarm.a(class_1514);
                    }
                    return 5 >> 2;
                }
                catch (class_151 class_1515) {
                    throw AutoFarm.a(class_1515);
                }
            }
            n = 0;
        }
        return n != 0;
    }

// [decompilation] body replaced: obfuscated control flow
    private boolean field535() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Override
    public void onEnable() {
        long l = a ^ 0x7EE79B7F3ECCL;
        this.invoke46 = null;
        this.field636 = null;
        this.method47.clear();
    }

    private /* synthetic */ boolean lambda$bonemealCrops$3(class_2338 object) {
        int n;
        block10: {
            block11: {
                long l = a ^ 0x3E06BE9F9105L;
                int n2 = AutoEat.string85();
                AutoFarm module_E3B138 = object2;
                Object object2 = object;
                object = module_E3B138;
                try {
                    try {
                        try {
                            try {
                                n = Globals.mc.field_1687.method_22347((class_2338)object2);
                                if (n2 == 0) break block10;
                                if (n == 0) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw AutoFarm.a(class_1512);
                            }
                            float f = GlobalsImpl11.string77((class_2338)object2) - ((Float)((AutoFarm)object).field387.getValue()).floatValue();
                            n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                            if (n2 == 0) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw AutoFarm.a(class_1513);
                        }
                        if (n <= 0) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw AutoFarm.a(class_1514);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw AutoFarm.a(class_1515);
                }
            }
            n = 0;
        }
        return n != 0;
    }

    /*
     * Exception decompiling
     */
    private boolean field501() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [42[UNCONDITIONALDOLOOP]], but top level block is 43[WHILELOOP]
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1C44;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoFarm", exception);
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
            AutoFarm.c[n2] = AutoFarm.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoFarm.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoFarm" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2003;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoFarm", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoFarm.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoFarm.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoFarm" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 51;
            case 1 -> 47;
            case 2 -> 34;
            case 3 -> 7;
            case 4 -> 29;
            case 5 -> 55;
            case 6 -> 28;
            case 7 -> 38;
            case 8 -> 18;
            case 9 -> 61;
            case 10 -> 26;
            case 11 -> 25;
            case 12 -> 49;
            case 13 -> 56;
            case 14 -> 13;
            case 15 -> 36;
            case 16 -> 5;
            case 17 -> 57;
            case 18 -> 60;
            case 19 -> 40;
            case 20 -> 53;
            case 21 -> 44;
            case 22 -> 23;
            case 23 -> 48;
            case 24 -> 50;
            case 25 -> 0;
            case 26 -> 37;
            case 27 -> 42;
            case 28 -> 1;
            case 29 -> 33;
            case 30 -> 58;
            case 31 -> 4;
            case 32 -> 39;
            case 33 -> 6;
            case 34 -> 45;
            case 35 -> 21;
            case 36 -> 19;
            case 37 -> 9;
            case 38 -> 54;
            case 39 -> 27;
            case 40 -> 24;
            case 41 -> 15;
            case 42 -> 52;
            case 43 -> 3;
            case 44 -> 12;
            case 45 -> 35;
            case 46 -> 8;
            case 47 -> 17;
            case 48 -> 16;
            case 49 -> 2;
            case 50 -> 10;
            case 51 -> 46;
            case 52 -> 63;
            case 53 -> 14;
            case 54 -> 30;
            case 55 -> 59;
            case 56 -> 62;
            case 57 -> 31;
            case 58 -> 41;
            case 59 -> 22;
            case 60 -> 43;
            case 61 -> 11;
            case 62 -> 32;
            default -> 20;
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
        AutoFarm.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "$,P;1>$,Gg=1>gGy=$9\u0016\u0016&ig";
        objectArray[1] = "\u0010\u001cGoCl\f\u0006E3Yx\u001c\u0005\u000e\"]p\u001a\u0000To\u0477";
        objectArray[2] = "2\u001dRgts2\u001dE;x|(VE%xi/'\u0014z*\"";
        objectArray[3] = Float.TYPE;
        AutoFarm.k[3] = "java/lang/Float";
        objectArray[4] = "^h@GQk^hW\u001b]dD#W\u0005]qCR\u0007P\n7";
        objectArray[5] = "]Z1\u0019\fc]Z&E\u0000lG\u0011&[\u0000y@`w\u0004X.PS$D\u0012U\u0001\u000bu";
        objectArray[6] = "\u0015i\u0005r_\u0002\u0015i\u0012.S\r\u000f\"\u00120S\u0018\bSFh\u0004";
        objectArray[7] = "5\u0007sp(o5\u0007d,$`/Ld2$u(=4ou";
        objectArray[8] = "t|!wm{hf#+woxeh:p|~ 5<kzr`!wLkoz/7x";
        objectArray[9] = "%<zU\\b.3k\u001a=l%8o@";
        objectArray[10] = "b\fj\u001f\u0017*b\f}C\u001b%xG}]\u001b0\u007f6,\u0007Bs";
        objectArray[11] = "6\u001a\u000eW2L6\u001a\u0019\u000b>C,Q\u0019\u0015>V+ HKk\u001d";
        objectArray[12] = "p\u0019 (,hl\u0003\"t6||\u0000ie2tz\u00053(7po\u0007i\u012f";
        objectArray[13] = "3c\u0005oS!/y\u00073I5?zL\"N&9?\u00175H8/?6(L1.";
        objectArray[14] = "v\u001dZbm\u001fh\u0015@-\n\u001ey\u000eMw,\u0018";
        objectArray[15] = "x\u001d4\u0014\u0014\u0013d\u00076H\u000e\u0007t\u0004}Y\n\u000fr\u0001'\u0014\u000f\u000bg\u0003}\u0222";
        objectArray[16] = Integer.TYPE;
        AutoFarm.k[16] = "java/lang/Integer";
        objectArray[17] = "\u001d56Cl`\u001d5!\u001f`o\u0007~!\u0001`z\u0000\u000ft^7";
        objectArray[18] = "/:Mg#I/:Z;/F5qZ%/S2\u0000\u000fzv";
        objectArray[19] = "\\\f\u007f|S[W\u0003n3?XY\u0001l|\u0013";
        objectArray[20] = Boolean.TYPE;
        AutoFarm.k[20] = "java/lang/Boolean";
        objectArray[21] = "\u0013 \u000bE5}\r(\u0011\nWa\n5";
        objectArray[22] = "0<!V:<,&#\n (<%h\u001b';:`5\u001d<=6 !V\u0006<2,#\n\u001b,+:/\u0016/";
        objectArray[23] = "Bf|'}c^|~{gwN\u007f5jc\u007fHzo'nfD:I||~HfShl}lDR";
        objectArray[24] = "\u00039/;\u0005t\u001f#-g\u001f`\u000f fv\u001bh\t%<;\u0016q\u0005e;l\u0004u\t&f\\%n\u0018*<|\u0018o!*&t\u0010d\u001e";
        objectArray[25] = "G%!mNoG%61B`]n6/BuZ\u001fdq\u0015>";
        objectArray[26] = Void.TYPE;
        AutoFarm.k[26] = "java/lang/Void";
        objectArray[27] = "rq9=y\trq.au\u0006h:.\u007fu\u0013oK\u007f''";
        objectArray[28] = "\u007f2q \u0001\u0003\u007f2f|\r\feyfb\r\u0019b\b4;]";
        objectArray[29] = "Y\u001f\u0011Js\fG\u0017\u000b\u0005\u0010\u0018C";
        objectArray[30] = ";D95\u0019\u000e'^;i\u0003\u001a7]px\u0007\u00121X*5\u0002\u0016$Zp\u018b";
        objectArray[31] = "\u0018a)-T^\u0004{+qNJ\u0014x``JB\u0012}:-G[\u001e=;wOG\u0004=\u001eoGR\u0012a\u001bwOG\u0004";
        objectArray[32] = "\u001a\u007f]&Uf\u001a\u007fJzYi\u00004JdY|\u0007E\u001b:\f9";
        objectArray[33] = "}\u001fz\u0002:-a\u0005x^ 9q\u00063O'*wCnI<,{\u0003z\u0002\n7}\u0001xM&\u000bw\u0019iE&?";
        objectArray[34] = "\tVlJ\u000f3\u0002Y}\u0005g3\fVn";
        objectArray[35] = "B(\u0007/\u0011]^2\u0005s\u000bIN1Nb\u000fAH4\u0014/\u0002XDt\u0015u\nD^t7n\u0011DI\u000f\u0014h\u000f[";
        objectArray[36] = "Ob\u0006\\$)Ob\u0011\u0000(&U)\u0011\u001e(3RX@Aqr";
        objectArray[37] = "b\u0016M\"S0|\u001eWm\u001b0f\u0014O*\u0012+&'I&\u0019,k\u0016O&";
        objectArray[38] = "5\u0002\u001c\u001bjm)\u0018\u001eGpy9\u001bUVtq?\u001e\u000f\u001byh3^<Ywz;\u001c\b";
        objectArray[39] = "(\u007f\u000fY\u0017c(\u007f\u0018\u0005\u001bl24\u0018\u001b\u001by5EIDJ8";
        objectArray[40] = "$13<G^:9)s$J>t\u00003\u001dY7";
        objectArray[41] = "Y\u001c}\u007fWCG\u0014g0*SG";
        objectArray[42] = "\u0007`p\u007f2\u0014\u001bzr#(\u0000\u000by92,\b\r|c\u007f!\u0011\u0001<b%)\r\u001b<^?6\u0004\u0006fx#94\u001c{{\"";
        objectArray[43] = "$P\u0001A\u0012e8J\u0003\u001d\bq(IH\f\fy.L\u0012A\u00aa";
        objectArray[44] = Double.TYPE;
        AutoFarm.k[44] = "java/lang/Double";
        objectArray[45] = "`7\f\b~@`7\u001bTrOz|\u001bJrZ}\rI\u0011#\u001a";
        objectArray[46] = "it\u001enqXit\t2}Ws?\t,}BtN[w.\u0002";
        objectArray[47] = "\u00173s-\u0012n\u000b)qq\bz\u001b*:`\fr\u001d/`-\u0001k\u0011oaw\tw\u000boWl\u000eo\u0019(zf\u0012N\f(xp";
        objectArray[48] = "*d<wWP*d++[_0/+5[J7^ya\n\u000b";
        objectArray[49] = "6ue\f\u0010u6urP\u001cz,>rN\u001co+O \u0015D.";
        objectArray[50] = "LX[E1:PBY\u0019+.@A\u0012\b/&FDHE\u0001";
        objectArray[51] = "\u0000)h}]U\u001c3j!GA\f0!0CI\n5{}NP\u0006u}6AD\n)!\u001a}E\u0001?j!JR\\\u001f";
        objectArray[52] = "\r]\u0004\u0013\"<\r]\u0013O.3\u0017\u0016\u0013Q.&\u0010gB\bv";
        objectArray[53] = "\u0004\u0000C03=\u0004\u0000Tl?2\u001eKTr?'\u0019:\u0005(k";
        objectArray[54] = "\\\u0000T&N4A\u0015\f\u0004\u000f9Y\u0013";
        objectArray[55] = "60U\u0004[\b**WXA\u001c:)\u001cIE\u0014<,F\u0004H\r0lW\\L\u0013-1\u001cXL\u0013='@\u0004l\u000b<,FxL\u0013='@\u0019m";
        objectArray[56] = "Aom&\u0002\"Aozz\u000e-[$zd\u000e8\\U-=W|";
        objectArray[57] = "\u0017M|&\u001d9\u0017Mkz\u00116\r\u0006kd\u0011#\nw91Bb";
        objectArray[58] = ";eHzf\u0018'\u007fJ&|\f7|\u00017{\u001f19Z }\u0001'9l;x\u0002&B[=x\u001e";
        objectArray[59] = "c^Sh\u0003dc^D4\u000fky\u0015D*\u000f~~d\u0016qW4";
        objectArray[60] = "%L\u0013K\u001ea%L\u0004\u0017\u0012n?\u0007\u0004\t\u0012{8vSP@0";
        objectArray[61] = "\fu\u001atk^%L\u0006ni\u0002?X\u0016m\"\u00138K\u0010(\u007f\u0015#M\u001chk^\u0004\\\u0001re\u001e0\u0002";
        objectArray[62] = "qh1B$^mr3\u001e>J}qx\u000f:B{t\"B7[w4$\t8O{hx>3Ez\u007f$/9Ej\u007f.\u0018";
        objectArray[63] = "g\u000e\u000bK_Kl\u0001\u001a\u0004\"S\u007f\u0006\u0013M";
        objectArray[64] = "{j,`T\\pe=/3^en=d\b";
        objectArray[65] = "\t}w>\u007fz\u0015guben\u0005d>saf\u0003ad>l\u007f\u000f!cuy{\u000faw>N`\n`bCh{\u0012f~w";
        objectArray[66] = "H\u0015%\u0004P=T\u000f'XJ)D\flIN!B\t6\u0004C8NI$OC<R\u0015'\u0004O'C\u0012.O\f\u0005H\u00037FG";
        objectArray[67] = "\u001a'0\u0018\u000b(3\u001e,\u0002\tt)\n<\u0001Be.\u0019:D\u001fc5\u001f6\u0004\u000b(\u0012\u000e+\u001e\u0005h&P";
        objectArray[68] = "KEAN#7W_C\u00129#G\\\b\u0003=+AYRN02M\u0019@\u000506QECN2-IZG\u000e5lEEAN\u00186AZt\u00057'VRH\u00034";
        objectArray[69] = "`(\nV\u0007V|2\b\n\u001dBl1C\u001b\u0019Jj4\u0019V\u0014Sft\u000b\u001d\u0014Wz(\bV\u0018Lk/\u0001\u001d[n`>\u0018\u0014\u0010`n.\b\u001f\u001aQv";
        objectArray[70] = "\u0006\\.D\"\u000f\u0006\\9\u0018.\u0000\u001c\u00179\u0006.\u0015\u001bfhXzP";
        objectArray[71] = "i\u007f?Vj\u0011vrt_\u001bp\u001b$5\\iCj96Ne,!|%\u0014~Lq<5\u0011\u001b";
        objectArray[72] = "7\u00071\u0003c4kXgOZ;j[d\u0013\rj6\u000f:\u007f$euDa\u001dd<m\b";
        objectArray[73] = "M\u0011Hp\u0012\tJQ^tb\u0015^\u0013Z/\u000e'\bQ\u0000q[pY\u0006Jy\u0001\u001cK\u0004\u0000#b\u001cA_\u0006x\u0000\u001fU\u0014\u0005H";
        objectArray[74] = "'I?.xRgFai\u0017D$E|IsX'W\u0004x~OjOhj|\u00050,n{g\u000e8@|y-T[M;hwBeWhn,?";
        objectArray[75] = ")\u000fy\u0017>+i^nY_:{^\\V5\bzN{J9<l2>B\"=~Qm\u0012:!o2f\u0014%3j\f|G#h\u0017";
        objectArray[76] = "@y[}lF\u00031\u0011/RR\u0016?\u0001!>`B|^vi7@$Q-0Z\u001f\"\u0002(R";
        objectArray[77] = "\u000fJ\u0016lQvS\u0015@ hr^\u0007Gw\u0004@\u000eD\u001c-hz\u000fD\u0017tVoKC'";
        objectArray[78] = "4Du\f)\u0006&@.\u0004\u0012\u00161Vo\u0019I\u0016+*n\r-A/Qi\u001a,\tW";
        objectArray[79] = "yk\u001f\u001bbR/z\tC\u001e\u03a5Ir\u0014A.]te\t\u0007~";
        objectArray[80] = "Z\u00064Eo\u001e\u001a\tj\u0002\u0000\bK\u001fO\u001e|\u0019O\u0019T\u001dg\u000f&\tf\t1\u0010J\u001bdCksG\\u\u0019}M]\u000fsB\u0000";
        objectArray[81] = "(-\rv\u007f&&:\u0005jA##&\rv(/\u001a(\rf,I(3Y'q++'\u0012$A";
        objectArray[82] = "\b#i#\b%^2\u007f{t\u03d882j%\n{Gcr2\b";
        objectArray[83] = "Z(\"6?]\f94nC\u0240jn8h1\u0005\u0018m+.z";
        objectArray[84] = "~(E)_\u00193>\f>b\u0234\u0002n@x\u0010\u001apmS>[}n%\f{R\u001fm1Gxb\u0011pg\u0000w\u0000\u0012d,\u0003G\u001f\u0004:hX;]L|'<|XG9iM?\u0010\rkW";
        objectArray[85] = "K^S\u000b\u0017\u000e\u0017\u0001\u0005G.\n\u001a\u0013\u0002\u0010B8IVZK.\u000f\u000fQ\u0000\u000bB\u0001\u0019WRwOP\r\u000f\u001fIU\u0003\u000bTb";
        objectArray[86] = "$uXr8['$Pg#gEZ(F\u0014=\u001d'\n.<\u0006!$[&)\u001d";
        objectArray[87] = "Vf/j\u001f\n\u000e;}v`\u0004\u0006nwa8\u0011\u001c~yv`\u0012\u000eu%y\f\u0000\f?\u007f\u001a\f\nW9$x\u000f\u001e\u001c:\u0014";
        objectArray[88] = "E9\r\u0019(\t\u00118K\u0014\u0014\bG52\u0011s\u0004p \u0007\u001d}\u001cVIO\n+\u0015M;L\u0019m^*rLL/Y[1\u0004\u0006}g";
        objectArray[89] = "|qp~mMht#o\\\u001ct5Qw19}.we\u0004\u0014bI%zc\u0001~;&i%J\u0019";
        objectArray[90] = "\u0016w3\u0013W\u001d\t?tO9\u0485rw4IK\u0002\u0000t'\u000f\u0000e\u001e<xJ\t\u0007\u001d(3I9";
        objectArray[91] = "-\u0010\u0011\u00112\u0015.\u0003WZU\u0002y\u0010N\u000490-T\u0014]ng~\u0005^R6\u000bl\u0007\u0014\bU";
        objectArray[92] = "|LO5\u0010r(\nJ>\u001d\u0018*\u001bZ\u001e\u0017d?\u0017V\u0000\u0002q.\u0015&bEv(\u0016Gd\u001bw4\u0019&";
        objectArray[93] = "Kw\u001em|nE`\u0016qB\u007fN\u007f\u0007m\u0005o'w\b0~1Et\u001c{}\u0001Kw\u001em|nE`\u0016qB";
        objectArray[94] = "(>+a<Ae(bv\u0001\u0163Tzh5:\u001b%9 \u007fh%49lm}I:/j?\u0001I&qn?cJ2:m\u000fmWd}bmnC/~R";
        objectArray[95] = "XYVhbtVOP:\u001evYL\ffI%\b\u0019X\n~`\u0006C\u0014fpv\u0000\u0011";
        objectArray[96] = "\u001b>:^\u0014\u000bM/,\u0006h\u051b+'1\u0004X\u0004\u00160,B\b";
        objectArray[97] = "\r1k\u0011a\nR;cZa7\u0018[>\u0014i\b\u00056xS(\rT[>\u0014i\b\u00056xS(\rT[";
        objectArray[98] = "PH R\u001db[A0[bbG\r=M\u000eP\u001bAg\u0017b8\u001a\r:S\u0004y\u0017L$*\u000eu\u001aMmH\raQN]";
        objectArray[99] = "8$\"\u00173|x+|P\\\u007f%'uj |!AaT:{~-\"S'jD-k\u001b`!&.\u007fPc\u0011(3)\u0017ls+'b\u0014\\{-1(H0i/{r+";
        objectArray[100] = "29-jbi1*k!\u0005~f9r\u007fiL2}*'9\u001b29-jbi1*k!\u0005";
        objectArray[101] = "iIx'aY|\r\u007f\u0017`\nx\u0015 {R^<Lz,\u0005\n8Jws;\u001f|MG";
        objectArray[102] = "=]T2;V!]\u00177[P*Zwd?B*&\u0017n)\u0000=E\u001312XG";
        objectArray[103] = "R=N#sm@9\u0015+HqJ\u001eK?4a1?\\wt S<H<w\u0010";
        objectArray[104] = "\u0015!Hv\u0017\u0016T,\thn\u0015GmTv\u0002'\u0010/\u000e)Rp\u0015i\r \u0015\nT.\u000f{n";
        objectArray[105] = "#+4\u0010t}/|#\u001aIs2*6\u0004\u001e-jyhh8|j{#U$`1'";
        objectArray[106] = "&\nIZQ\rvOY\u001d1\u001b\"GN`\u000f\u001e=\bH\u0003\u000bA&P2";
        objectArray[107] = "P\u000f5[E*\u001b\\(_P\u0012\fZ.Y[~>\u000ej\u0006\u0003\u0012P\u000emTZ*\u0012H#G\u0006\u0012";
        objectArray[108] = "\u000bla3M-Kc?t\".\u0016o6N^-\u0012I=sH)\r\t+n\u001b|\u000647r@ wc3\u007f\u0013#\u001bq15I@";
        objectArray[109] = "}t\u001f7\u0002/x#\u000e<\u0006N?(\u0003Q\t#!($|\u000f%D)\r=U~&*\u0019vVN}t\u001f7\u0002/x#\u000e<\u0006N";
        objectArray[110] = "\r\u0003w$\n\u001d\u0004\f $\u000b|N\u0007) \u001b\u0000Y\u0010\u001d,\u001c\u0000U\f):`E]\u0017((\u0003\u0016\r\u000f49`\u001d\u000b\u0010&<^\u0007X\u0016}A";
        objectArray[111] = "h\u00052\u0018Z\"|\u0000,_\"=j@\b\u0004^;{]5\u0005g;aU=\u000eXRhL)\f\u001e<<Mo\u0001\"";
        objectArray[112] = "L\u001c2\u001f#i\r\u0011s\u0001Zj\u001eP.\u001f6XI\u0013~E`\u000fLTwI!u\r\u0013u\u0012Zc\u0001\u001crH8`\u0015Wqx";
        objectArray[113] = "[.\u0000\u0004Pf\u000bk\u0010C0v[h=S@j2\u007f\t\u000e\f&P|\u001dE\u000f\u0016";
        objectArray[114] = "R4\t@\u0002!U#\b\bz;U<L\u0013\u0006=SQ_G\u0001`I!\u000f\u0002\u0011')";
        objectArray[115] = "V8B\u000bO6\u001dkA\u0003,8^=Z3L=\\9%Q\u0015kI2\u001d\u0013S%Zn%\u0015Ul\u001b0YW\u001d*TTX\u0011\u0014k@(\u001aYR$$)\\P\u00130Xk\u0014\u0016\\TH&\u0015T\u001c6K2^W,8Vd\u0019XN;B/\u001ahF=TeF\u0004T?\u001e?%\t\u0013.D)\u001b\u0013@(\u001fT";
        objectArray[116] = "/>\u001aLc\u0017$7\nE\u001c\u00178{\u0007Sp%d:X\b\u001cKha\u0000\nv\u0017l;\u0017V\u001cK)8\u0015SnH:~^4#B)`\u001eRbOh~gXnBi7\u0005[z\tj\u0007^\t!\u0011k~^Y\u007fH'\u0007";
        objectArray[117] = "t\u0005\u000fNaX$^\nI$'\u0017rxq#\u001dv\u0000O\u000esFs\u0007\n";
        objectArray[118] = "\"\u007fI\u0003}\u0002z\"\u001b\u001f\u0002\n~g\u001f\u000f\u0002\u0011,f\u0012\u000e<\u000b\u007f`Is";
        objectArray[119] = "J\u0010b\u001b'\u0018\u001c\u0001tC[\u03c3zV5\u001aaL\u001bSb\u000bjH";
        objectArray[120] = ":WKhc\u0011<\tJtlpf\u0001Yed\u001cTV\u001f4;K\u0003\r\u001a\u007fc\r=\u0017Iy8p";
        objectArray[121] = "\b\n\u0001s\u001d2]\u0005H2f>\u000e\u0007Y.\n\fS@\u0003qfb\u001fDK.\u0014a\f\u0002\u0000IYk\u001f\u001c@/\u0018f^\u00029";
        objectArray[122] = "//;\u001d\u0006\f(!:H6\u000b :|Oq\u001bId>C\f\u0010)4~S\tu//;\u001d\u0006\f(!:H6";
        objectArray[123] = "pf3^</;50V_'oe5[_t9d9]>rge%R_,=p4@a6nvo=";
        objectArray[124] = "AV^DSw\u0001RFA\f\u0010\u001dPX_\u0004|/\f\u001a\u0002Z\u0010A\u0000BX]z\u001d\u0004\u0018O\u0001\u0010AA\u001bM\u0004bBR]\u0006c/HACF\u0005nE\u0000]?\u000fbH\u0001\u0014]\fv\u0003\u0002$";
        objectArray[125] = "\u0013\u001d\u000f;M$S\u0012Q|\"&\u0002\u0004ojF$\u0004\u0004Ykb.\u0013\u0012]}y-\b\u00044mK9^\u001bX\u007fIs\u0004x";
        objectArray[126] = "E\u000f+\u0004\\\u0019\u0006GaVb\r\u0013IqX\u000e?G\n.\u000fZh\u0013\t.\u000f\u0006V\u0006M)?";
        objectArray[127] = "jt\u001a&G\u000b?{Sg<\u0007lyB{P5;?\u0019 \u0003b8y\u001dn[\u0010;j[%<\u000es5\u001e,^\rg~\u001d\u001c";
        objectArray[128] = "\u0017Co>\u0016\u001a\u0011\u001dn\"\u0019{K\u0015}3\u0011\u0017yB;bNJ.\u0019>)\u0016\u0006\u0010\u0003m/M{";
        objectArray[129] = "o}!\u001c\rH.p`\u0002tK=1=\u001c\u0018yjsgBD.iv'\u0010\u001eB-17\t\u001e.i1b\t\u0013\\j\"$Bt\u0017ir0\u001dLU/<#At";
        objectArray[130] = "$|L)<m 2I~4\u0017a:Gw\u007fot:Cwof\u001dy\u0014*;lb)O/<)\u001d*Ga5tq8E+o\u0017$z\u0015.\u007fht!\u0010):\u0017";
        objectArray[131] = "*\u000f?mdmw\u001f#eXc \u001e\u0018|8a7\u000fCc)~?\r2~*l3by;96(\u0002){)3M\u001a<b26!Y;\u007f#\f \u001d?a8p<\u0010{mX";
        objectArray[132] = "h 3(UDhpmq\u0019=4pr+\fQ\u0006\"?{W=h 3(UDhpmq\u0019=h 3(UDhpmq\u0019==o>w[_>{utk";
        objectArray[133] = "#\u001eCzXMu\u000fU\"$\u04bf\u0013\rW+\u0018Bq\u000eC`\u001br";
        objectArray[134] = "\u0016?$54i\u0015,b~S~B?{ ?L\u0016{!yo\u001bE*kv0wW(!,S";
        objectArray[135] = " -\u001fY^\rpv\u001a^\u001brRFm %K#,\u001b\u001dZ\u001bx)\u001cX";
        objectArray[136] = "[6~\u001blTP<'\u0006\u001c_Fq[\nzMpll\n\u001cN\u001bsl\u0006~\u000eBk gvY[<}\u000bd[\u0011f\u001e";
        objectArray[137] = "5\u0000%\"nE~S&*\rJ!\u0000B 2]'\u0011|:a[|l";
        objectArray[138] = "gW$\u001fv\u001c7\u00119\n\t\u03b3^Q>\\{@,R-\u001a0'dW#YlG4\u00173\\\t";
        objectArray[139] = "/U\u0000\u0001;gn\u0006\u001d\u001f9\u0006h\f\u001a\u0003,Axe\u0014\u001717u\t\u0006\u0015{m\u0016\\N\u0000>|w\u001d\u001d\u001d ~\u0016";
        objectArray[140] = "U!E,\u0012V\u0015pRbsA\u0006`ey\u0017S\u0006\u001c\u0005s\u0001\u0011\u0011\u007f\u0001,\u001aIk";
        objectArray[141] = "5F%NN(>@s\u0003w\u0105\\I!CF\"0[#\t\u001cA";
        objectArray[142] = "D\u001a\u0010->dV\u001eK%\u0005rC\u0019\u00193\u0005x\u0018\u000e\u00104;bK\bKI";
        objectArray[143] = "P4z\u0006\u0015q\\cm\f(\u007fA5x\u0012\u007f!\u001bb ~Yp\u0019dmCElB8";
        objectArray[144] = "Gu9'\f$\u0019zt&t8\u001af-p#oD5p\u001c\u001fm\u0017s4|\u0010'Ak";
        objectArray[145] = "7\u001a\u007f\u000f~Ii\u00152\u000e\u0006Uj\tkXQ\u00025T04mJ3^t]8Ez\u001f";
        objectArray[146] = "\\UihN\u0003\nD\u007f02\u04a6lF}9\u000e\f\u000eEir\r<";
        objectArray[147] = "(]9\u0003l,~L/[\u0010\u059a\u0018\u001d'[!hb\\`Yz";
        objectArray[148] = "FQ\u001er\u0003OZ\\Z~cRWC\u0018~\u001fTQ.\u000b*\u0018\tK^[o\bN+";
        objectArray[149] = "%4\u0001+\b@uo\u0004,M?STwY5?%4\u0001+\b@uo\u0004,M";
        objectArray[150] = "?Oc%\u000f*k\tf.\u0002@i\u0018v\u0011\f&j\u0018p&\u001b@t\u0019m(\u0002\"?Jn a";
        objectArray[151] = "\r/J| l\u00039L.\\n\f:\u0010r\u000b=]nL\u001e<xS5\br2nUg";
        objectArray[152] = "0 Aw\u001b\b8!N{~\u000741[})Ukf\u000f*~V-e\u000ej\u0004\u0017jgU";
        objectArray[153] = "a\u0016*>@$5\u0017l3|7v\n8-\u0011\u0010i\u001a8-\u001d-hfh-C8i\u0014k>\u0005s\u000e\u0007n+\u001c70\u001d=-GJ";
        objectArray[154] = "\u000fsK\u0013=@\b}JF\rW\re\u0018PSP\r\u007f\u001c,7\u0006\b8\u0014LgF\u0018=q";
        objectArray[155] = "\u001fvhT9XIg~\fE\u0434/j`U!\\Rxd\u000e)";
        objectArray[156] = "\u001b^IOj\u001bO_\u000fBV\u0014\u000fjUG5\u0014\u0012A{\\VNN\u0014\t\u001e'\r\u0006^[ :\u0007D\u0012\u0002B9\u0013\u000f\u00112";
        objectArray[157] = "\u001e)%m6J\u0016&fj*-\u000b\u0016&0-\u0012\u0016{`wl\u0017G\u0016&0-\u0012\u0016{`wl\u0017G\u0016";
        objectArray[158] = "d?\u0011OqKg,W\u0004\u0016\\0?NZznd{\u0014\u0003.97*^\fuU%(\u0014V\u0016";
        objectArray[159] = "a\u000fa$\"\n?\u0000,%Z\u0016<\u001cus\rAbK-\u001ffIl\r(~:\u0016:A";
        objectArray[160] = "pZ81\u000b\u0016&K.iw\u0535@\u0014=k\u0007V2L`9\u001b";
        objectArray[161] = "\u0010 _^c+F1I\u0006\u001f\u041d >\u0006E\u007fi\u001e$UC$\u0014";
        objectArray[162] = "u3\u000faU,#\"\u00199)\u0449E*\u0004;\u0019#x=\u0019}I";
        objectArray[163] = "\u001dXB/K\u0003\\\u000b_1IbE\u000e@\u000eX\u0006Y\u0005<:X\u0012\u0015\u000bP(ZXOh";
        objectArray[164] = "a5\u001d})e7$\u000b%U\u045aQ \u0012ld9=2\u0010&>Z=8K e8>,\u0000#U08:J\u007f9\":p\u0010\u001c";
        objectArray[165] = "\u0017B#\u001cILK\u001duPpHF\u000fr\u0007\u001cz\u0017N*YM-G\u0001\"\\@OD\u0015i_p";
        objectArray[166] = "\bh\u0007vo-\u0014hDs\u000f+\u001fo9$~DLp\bvu'H/\u0013.\u000f";
        objectArray[167] = "\u0004&\f\u000eY>\u0004vRW\u0015GXvM\r\u0000+j \bPX{=jPT[6\u0000vL\u000f\u0007GQi\u0001QW%R}JRg";
        objectArray[168] = "c\njA?\u0004<\f9D]\u00079\u0000>F\nPcVa*f\u000eh\u00068G9\b;\u0003";
        objectArray[169] = "w\u0019h\"tg|\u001f>oM\u03c4\u001e\u0016l/|mr\u0004ne&\u000e";
        objectArray[170] = "bcHB=E2%UWB\u04c9[eR\u00010\u0019)fAG{~6`\u0011\u000e&@#$\u0016>#\u0001'#\u0010\u0004/\u001e6:.";
        objectArray[171] = ".3~CSOx\"h\u001b/\u0412\u001e\"}EQ\u0011aseRS";
        objectArray[172] = "\u001bR\"OanMC4\u0017\u001d8+O;\u0015v;\u0014P!QoQIR\u007fEwnVH;\\\u001d";
        objectArray[173] = "eK\nK\u0003dwOQC8a{Yj\u0011[k9_\t\u0015\u0004pa%TLJ&|FP\u0013Q~\u0006\u001b\t]\u0007ce\u001fVF_\u0019";
        objectArray[174] = "\u0016)i'bV\ta.{\f\u01d3rt+9i@\nkc~5";
        objectArray[175] = "rbt3q\\\"9q44#$53VEiK2&|;@' $6a#";
        objectArray[176] = "G?$IuA\u0011.2\u0011\t w&/\u00139NJ12Ui";
        objectArray[177] = "\u007f-ItYNpg\u001fl$KyjEkHy.'\u001d6$\u0017h)WkV\u0014{o\u001c\fI\u0012+&A2\\V,\u0016I~\u0014\u0012$tJj_\u0011\u0014";
        objectArray[178] = ")\u0005|5h!*\u0016:~\u000f6}\u0005# c\u0004)A{w0Sz\u00103vl?h\u0012y,\u000fjlF1 }i\u007f\u0000zG";
        objectArray[179] = "\u0017!8K\u0002l\\r;Cau\b1\u001bI\u0007c:,3T\u0001\u000e_r>\u0012\u0004n\u000f2.\u0017aoZ7?U_u\t1d(";
        objectArray[180] = "z\"@~;ql=\u001d/P+h_An u{-\u001famt";
        Object[] objectArray2 = objectArray;
        objectArray[181] = "J\t()\u0018|\u001e\bn$$o]\u0015::IHB\u0005::EuCyh|\u001e)\u001b\b+4T{%Cl'\u001ewE\u0013,7\u001b\u0012DF)&Y,^\u0015/}$";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoFarm.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoFarm.j[n] = clazz = Class.forName(k[n]);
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
        Field field = AutoFarm.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoFarm.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoFarm.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoFarm.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoFarm.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoFarm.o(clazz3, string2, clazz2)) != null) {
                    AutoFarm.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoFarm.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoFarm.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoFarm.D(668541587657280L, 0L);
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
        Method method = AutoFarm.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoFarm.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoFarm.C(l, l2);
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
                clazz3 = AutoFarm.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoFarm.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoFarm.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoFarm.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoFarm.D(668541587657280L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoFarm.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoFarm.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoFarm.D(668541587657280L, 0L);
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
            if (c == '\u00fa' || c == 'c' || c == '\u00fd' || c == '\u00e2') {
                field = AutoFarm.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoFarm.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoFarm.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoFarm" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoFarm.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoFarm.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoFarm.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

