/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.utils.Rotation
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
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1263;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_1707;
import net.minecraft.class_1723;
import net.minecraft.class_1733;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2371;
import net.minecraft.class_2885;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_465;
import net.minecraft.class_476;
import net.minecraft.class_495;
import net.minecraft.class_746;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinShulkerBoxMenu;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.screen.EventScreen$Change;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.Rusherhack$44;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$158;
import org.rusherhack.client.impl.Rusherhack$275;
import org.rusherhack.client.impl.Rusherhack$292;
import org.rusherhack.client.impl.Rusherhack$303;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoSorter
extends ToggleableModule {
    private final BooleanSetting field292;
    private int L;
    private final NumberSetting<Integer> field598;
    private class_2338 field631;
    private Rusherhack$44 field195;
    private int field101;
    private long field288;
    private final BooleanSetting field618;
    private final HashSet<Rusherhack$44> field43;
    private final NumberSetting<Integer> field54;
    private final HashSet<Rusherhack$158> invoke131;
    private final EnumSetting<Rusherhack$275> field36;
    private Rusherhack$292 invoke46;
    private class_2338 invoke94;
    private long field33;
    private final NumberSetting<Integer> invoke117;
    private final Timer field165;
    private Rusherhack$44 string110;
    private final BooleanSetting field22;
    private final BooleanSetting field286;
    private final EnumSetting<Rusherhack$303> field594;
    private long field156;
    private static String field243;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long[] j;
    private static final Long[] k;
    private static final Map l;
    private static final Object[] m;
    private static final String[] n;

    private Rusherhack$292 field453() {
        Object object;
        AutoSorter module_2EA83D;
        AutoSorter module_2EA83D2;
        long l;
        block9: {
            block8: {
                l = a ^ 0x13AE55F6CB0L;
                String string = AutoSorter.field187();
                module_2EA83D2 = object;
                try {
                    if (InventoryUtils.isInventoryFull()) break block8;
                    module_2EA83D = module_2EA83D2;
                    if (string != null) break block9;
                }
                catch (class_151 class_1512) {
                    throw AutoSorter.a(class_1512);
                }
                object = AutoSorter.m("R", (Object)module_2EA83D, (long)-6222505335440723589L, (long)l);
                try {
                    if (object != null) {
                        AutoSorter.m("\u00c0", (Object)module_2EA83D2, (Rusherhack$44)object, (long)-6218943083350980381L, (long)l);
                        return Rusherhack$292.PULLING;
                    }
                }
                catch (class_151 class_1513) {
                    throw AutoSorter.a(class_1513);
                }
            }
            module_2EA83D = module_2EA83D2;
        }
        object = AutoSorter.m("R", (Object)module_2EA83D, (long)-6217366247244035840L, (long)l);
        try {
            if (object != null) {
                AutoSorter.m("\u00c0", (Object)module_2EA83D2, (Rusherhack$44)object, (long)-6218943083350980381L, (long)l);
                return Rusherhack$292.PUTTING;
            }
        }
        catch (class_151 class_1514) {
            throw AutoSorter.a(class_1514);
        }
        long unused0 = 0x4E96E9928263A3F7L ^ l;
        AutoSorter.m("R", (Object)AutoSorter.m("p", (long)-6223593033799917885L, (long)l), (long)-6223069797746861967L, (long)l).send(NotificationType.INFO, (String)((Object)((NotificationType)((Object)Notification.$("AutoSorter finished")))));
        module_2EA83D2.field292.setValue((2 & 5) != 0);
        return Rusherhack$292.IDLING;
    }

    @Subscribe
    private void string39(EventRender3D object) {
        block22: {
            Iterator<Rusherhack$44> iterator;
            Rusherhack$44 c_4784AA;
            Iterator<Rusherhack$44> iterator2;
            String string;
            block21: {
                Iterator<Rusherhack$44> iterator3;
                AutoSorter module_2EA83D;
                block20: {
                    Iterator<Rusherhack$44> iterator4;
                    IRenderer3D iRenderer3D;
                    block19: {
                        long l = a ^ 0x78394101BC5L;
                        string = AutoSorter.field187();
                        module_2EA83D = iterator2;
                        try {
                            if (!((Boolean)module_2EA83D.field22.getValue()).booleanValue()) {
                                return;
                            }
                        }
                        catch (class_151 class_1512) {
                            throw AutoSorter.a(class_1512);
                        }
                        EventRender3D eventRender3D = object;
                        object = eventRender3D.getMatrixStack();
                        iRenderer3D = eventRender3D.getRenderer();
                        iRenderer3D.begin((class_4587)object);
                        iterator2 = module_2EA83D.field43.iterator();
                        iterator4 = iterator2;
                        while (true) {
                            if (!iterator4.hasNext()) break;
                            c_4784AA = (Rusherhack$44)iterator2.next();
                            try {
                                iterator4 = iterator2;
                                c_4784AA.string19(iRenderer3D);
                                if (string == null) {
                                    continue;
                                }
                                break block19;
                            }
                            catch (class_151 class_1513) {
                                throw AutoSorter.a(class_1513);
                            }
                        }
                        iterator4 = module_2EA83D.invoke131.iterator();
                    }
                    iterator2 = iterator4;
                    iterator3 = iterator2;
                    while (true) {
                        if (!iterator3.hasNext()) break;
                        c_4784AA = iterator2.next();
                        try {
                            iterator3 = iterator2;
                            ((Rusherhack$158)c_4784AA).string19(iRenderer3D);
                            if (string == null) {
                                continue;
                            }
                            break block20;
                        }
                        catch (class_151 class_1514) {
                            throw AutoSorter.a(class_1514);
                        }
                    }
                    iRenderer3D.end();
                    iterator3 = module_2EA83D.field43.iterator();
                }
                iterator2 = iterator3;
                iterator = iterator2;
                while (true) {
                    if (!iterator.hasNext()) break;
                    c_4784AA = iterator2.next();
                    try {
                        iterator = iterator2;
                        c_4784AA.field439((class_4587)object);
                        if (string == null) {
                            continue;
                        }
                        break block21;
                    }
                    catch (class_151 class_1515) {
                        throw AutoSorter.a(class_1515);
                    }
                }
                iterator = module_2EA83D.invoke131.iterator();
            }
            iterator2 = iterator;
            Iterator<Rusherhack$44> iterator5 = iterator2;
            while (true) {
                if (!iterator5.hasNext()) break;
                c_4784AA = (Rusherhack$158)iterator2.next();
                try {
                    if (string == null) {
                        iterator5 = iterator2;
                        ((Rusherhack$158)c_4784AA).field439((class_4587)object);
                        continue;
                    }
                    break block22;
                }
                catch (class_151 class_1516) {
                    throw AutoSorter.a(class_1516);
                }
            }
            Rusherhack$44.string47();
        }
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x69C422DD064AL;
        AutoSorter module_2EA83D = this;
        module_2EA83D.field43.clear();
        module_2EA83D.invoke131.clear();
    }

    private Rusherhack$44 invoke96(class_2338 class_23382) {
        block2: {
            Rusherhack$44 c_4784AA;
            long l = a ^ 0x62AABB6A1F60L;
            AutoSorter module_2EA83D = iterator;
            Iterator<Rusherhack$158> iterator = module_2EA83D.invoke131.iterator();
            String string = AutoSorter.field187();
            block0: while (true) {
                if (!iterator.hasNext()) break block2;
                c_4784AA = (Rusherhack$44)iterator.next();
                do {
                    Rusherhack$44 c_4784AA2;
                    if (!c_4784AA.field199(class_23382)) continue block0;
                    c_4784AA = c_4784AA2;
                } while (string != null);
                break;
            }
            return c_4784AA;
        }
        return null;
    }

    @Subscribe(stage=Stage.PRE)
    private void string158(EventPlayerUpdate object) {
        block36: {
            Object object2;
            IRotationManager iRotationManager;
            Object object3;
            block35: {
                boolean bl;
                block33: {
                    Rotation rotation;
                    String string;
                    long l;
                    block34: {
                        block32: {
                            Object object4;
                            block31: {
                                int n;
                                Object object5;
                                Object object6;
                                block29: {
                                    int n2;
                                    block27: {
                                        block28: {
                                            l = a ^ 0x1FFF56F86B94L;
                                            string = AutoSorter.field187();
                                            AutoSorter module_2EA83D = object6;
                                            object6 = object;
                                            object = module_2EA83D;
                                            try {
                                                n2 = (((Boolean)((AutoSorter)object).field292.getValue()).booleanValue()) ? 1 : 0;
                                                if (string != null) break block27;
                                                if (n2 != 0) break block28;
                                            }
                                            catch (class_151 class_1512) {
                                                throw AutoSorter.a(class_1512);
                                            }
                                            return;
                                        }
                                        try {
                                            object5 = object;
                                            if (string != null) break block29;
                                            n2 = ((AutoSorter)object5).L;
                                        }
                                        catch (class_151 class_1513) {
                                            throw AutoSorter.a(class_1513);
                                        }
                                    }
                                    try {
                                        if (n2 > 0) {
                                            ((AutoSorter)object).L -= 4 ^ 5;
                                            return;
                                        }
                                    }
                                    catch (class_151 class_1514) {
                                        throw AutoSorter.a(class_1514);
                                    }
                                    object5 = object;
                                }
                                try {
                                    if (((AutoSorter)object5).string110 == null) {
                                        return;
                                    }
                                }
                                catch (class_151 class_1515) {
                                    throw AutoSorter.a(class_1515);
                                }
                                object6 = null;
                                rotation = null;
                                object3 = ((AutoSorter)object).string110.field571();
                                int n3 = ((class_2338[])object3).length;
                                int n4 = n = 3 & 4;
                                while (n4 < n3) {
                                    block30: {
                                        class_2338 class_23382 = object3[n];
                                        CallSite callSite = AutoSorter.m("\u00aa", (Object)AutoSorter.m("R", (Object)AutoSorter.m("\u00aa", (long)-5872003613277576138L, (long)l), (long)-5864218626212215190L, (long)l).sortMode, (Object)class_23382, (long)-5870263324987121007L, (long)l);
                                        try {
                                            n4 = ((Optional)((Object)callSite)).isPresent() ? 1 : 0;
                                            if (string != null) continue;
                                            if (n4 == 0) break block30;
                                        }
                                        catch (class_151 class_1516) {
                                            throw AutoSorter.a(class_1516);
                                        }
                                        object6 = class_23382;
                                        rotation = (Rotation)((Optional)((Object)callSite)).get();
                                        object4 = object6;
                                        break block31;
                                    }
                                    n4 = ++n;
                                }
                                object4 = object6;
                            }
                            try {
                                try {
                                    if (object4 != null && rotation != null) break block32;
                                }
                                catch (class_151 class_1517) {
                                    throw AutoSorter.a(class_1517);
                                }
                                return;
                            }
                            catch (class_151 class_1518) {
                                throw AutoSorter.a(class_1518);
                            }
                        }
                        try {
                            try {
                                bl = Globals.mc.field_1724.field_7512 instanceof class_1723;
                                if (string != null) break block33;
                                if (!bl) {
                                }
                                break block34;
                            }
                            catch (class_151 class_1519) {
                                throw AutoSorter.a(class_1519);
                            }
                            ((AutoSorter)object).L = 3 >> 2;
                            return;
                        }
                        catch (class_151 class_15110) {
                            throw AutoSorter.a(class_15110);
                        }
                    }
                    try {
                        Globals.mc.field_1724.method_36456((float)AutoSorter.m("R", (Object)rotation, (long)-5869365556184783295L, (long)l));
                        Globals.mc.field_1724.method_36457((float)AutoSorter.m("R", (Object)rotation, (long)-5868156179475001255L, (long)l));
                        iRotationManager = RusherHackAPI.getRotationManager();
                        object2 = object6;
                        if (string != null) break block35;
                        bl = iRotationManager.isLookingAt((class_2338)object2);
                    }
                    catch (class_151 class_15111) {
                        throw AutoSorter.a(class_15111);
                    }
                }
                try {
                    if (bl) {
                        iRotationManager = RusherHackAPI.getRotationManager();
                        object2 = object6;
                    }
                    break block36;
                }
                catch (class_151 class_15112) {
                    throw AutoSorter.a(class_15112);
                }
            }
            object3 = iRotationManager.getLookRaycast((class_2338)object2);
            Globals.mc.field_1761.method_2896(Globals.mc.field_1724, class_1268.field_5808, (class_3965)((Object)((class_746)((Object)((class_1268)((Object)((class_3965)object3)))))));
            Globals.mc.field_1724.method_6104(class_1268.field_5808);
            ((AutoSorter)object).L = (Integer)((AutoSorter)object).invoke117.getValue();
        }
    }

    private Rusherhack$44 field76(class_2338 class_23382) {
        block2: {
            Rusherhack$44 c_4784AA;
            long l = a ^ 0x4BD215A6CA79L;
            AutoSorter module_2EA83D = iterator;
            Iterator<Rusherhack$44> iterator = module_2EA83D.field43.iterator();
            String string = AutoSorter.field187();
            block0: while (true) {
                if (!iterator.hasNext()) break block2;
                c_4784AA = (Rusherhack$44)iterator.next();
                do {
                    Rusherhack$44 c_4784AA2;
                    if (!c_4784AA.field199(class_23382)) continue block0;
                    c_4784AA = c_4784AA2;
                } while (string != null);
                break;
            }
            return c_4784AA;
        }
        return null;
    }

    public static /* synthetic */ ILogger field173(AutoSorter module_2EA83D) {
        long l = a ^ 0x7BAF666C5771L;
        return module_2EA83D.logger;
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void string99(EventScreen$Change var1_3) {

    }
    private Rusherhack$158 field582() {
        Rusherhack$158 c_ED1992;
        block13: {
            CallSite callSite;
            long l = a ^ 0x2FA0F398E43CL;
            AutoSorter module_2EA83D = c_ED19922;
            c_ED1992 = null;
            CallSite callSite2 = AutoSorter.m("\u00aa", (long)2384643822982370661L, (long)l);
            Object object = Double.MAX_VALUE;
            AutoSorter.m("R", (Object)AutoSorter.m("\u00aa", (long)2390625636255164728L, (long)l), (Object)AutoSorter.m("\u00aa", (Object)AutoSorter.c("a", (int)1058, (long)(0x45AE0A59C77304B1L ^ l)), (long)2389131333431458518L, (long)l), (long)2388300000939119326L, (long)l);
            CallSite callSite3 = callSite = AutoSorter.m("R", (Object)AutoSorter.m("F", (Object)module_2EA83D, (long)2389067482438455897L, (long)l), (long)2390976012192965321L, (long)l);
            while (AutoSorter.m("R", (Object)callSite3, (long)2389218112787318098L, (long)l) == null) {
                block18: {
                    CallSite callSite4;
                    block19: {
                        Object object2;
                        block16: {
                            int n;
                            block17: {
                                block14: {
                                    block15: {
                                        Rusherhack$158 c_ED19922 = (Rusherhack$158)((Object)AutoSorter.m("R", (Object)callSite, (long)2391030166763862411L, (long)l));
                                        if (callSite2 != null) break block13;
                                        callSite4 = AutoSorter.m("R", (Object)AutoSorter.m("F", (Object)AutoSorter.m("p", (long)2392475628883406101L, (long)l), (long)2392856008498360443L, (long)l), (double)((double)AutoSorter.m("R", (Object)AutoSorter.m("F", (Object)c_ED19922, (long)2391883019289660929L, (long)l), (long)2382814446697441062L, (long)l)), (double)((double)AutoSorter.m("R", (Object)AutoSorter.m("F", (Object)c_ED19922, (long)2391883019289660929L, (long)l), (long)2387261850700934748L, (long)l)), (double)((double)AutoSorter.m("R", (Object)AutoSorter.m("F", (Object)c_ED19922, (long)2391883019289660929L, (long)l), (long)2392889929340879183L, (long)l)), (long)2388796923164545219L, (long)l);
                                        try {
                                            try {
                                                object2 = callSite4 == object ? 0 : (callSite4 > object ? 1 : -1);
                                                if (callSite2 != null) break block14;
                                                if (object2 <= 0) break block15;
                                            }
                                            catch (class_151 class_1512) {
                                                throw (Throwable)AutoSorter.m("\u00aa", (Object)class_1512, (long)2385238159699009764L, (long)l);
                                            }
                                            callSite3 = callSite;
                                            continue;
                                        }
                                        catch (class_151 class_1513) {
                                            throw (Throwable)AutoSorter.m("\u00aa", (Object)class_1513, (long)2385238159699009764L, (long)l);
                                        }
                                    }
                                    Object object3 = c_ED19922;
                                    AutoSorter.m("\u00aa", (Object)object3, (long)2394274782735990931L, (long)l);
                                    object2 = InventoryUtils.findItem(((Rusherhack$158)object3)::string70, (3 ^ 3) != 0, (3 ^ 3) != 0);
                                }
                                try {
                                    try {
                                        n = -1;
                                        if (callSite2 != null) break block16;
                                        if (object2 == n) break block17;
                                    }
                                    catch (class_151 class_1514) {
                                        throw (Throwable)AutoSorter.m("\u00aa", (Object)class_1514, (long)2385238159699009764L, (long)l);
                                    }
                                    object2 = 4 ^ 5;
                                    break block16;
                                }
                                catch (class_151 class_1515) {
                                    throw (Throwable)AutoSorter.m("\u00aa", (Object)class_1515, (long)2385238159699009764L, (long)l);
                                }
                            }
                            object2 = false;
                            n = 1;
                        }
                        Object object4 = object2;
                        try {
                            try {
                                if (callSite2 != null) break block18;
                                if (object4 == null) break block19;
                            }
                            catch (class_151 class_1516) {
                                throw (Throwable)AutoSorter.m("\u00aa", (Object)class_1516, (long)2385238159699009764L, (long)l);
                            }
                            callSite3 = callSite;
                            continue;
                        }
                        catch (class_151 class_1517) {
                            throw (Throwable)AutoSorter.m("\u00aa", (Object)class_1517, (long)2385238159699009764L, (long)l);
                        }
                    }
                    object = callSite4;
                    c_ED1992 = c_ED19922;
                }
                callSite3 = callSite;
            }
            AutoSorter.m("R", (Object)AutoSorter.m("\u00aa", (long)2390625636255164728L, (long)l), (long)2390880101902261780L, (long)l);
        }
        return c_ED1992;
    }

    public AutoSorter() {
        super("AutoSorter", "Sorts items into their appropriate chests", ModuleCategory.MISC);
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x50EB14BEE5FFL;
                    String string = AutoSorter.field187();
                    AutoSorter module_2EA83D = this;
                    AutoSorter module_2EA83D2 = this;
                    AutoSorter module_2EA83D3 = this;
                    AutoSorter module_2EA83D4 = this;
                    AutoSorter module_2EA83D5 = this;
                    long unused0 = 0x450A34DF125EF5E1L ^ l;
                    long unused1 = 0x178B86683039F8B0L ^ l;
                    AutoSorter module_2EA83D6 = this;
                    long unused2 = 0x718447A00309BCFBL ^ l;
                    this.field36 = new EnumSetting<Rusherhack$275>("Selection", Rusherhack$275.PUT);
                    AutoSorter module_2EA83D7 = this;
                    long unused3 = 0x718A5DC189A1D40DL ^ l;
                    module_2EA83D6.field594 = new EnumSetting<Rusherhack$303>("SortMode", Rusherhack$303.EXACT);
                    AutoSorter module_2EA83D8 = this;
                    long unused4 = 0x412BC71704A0154L ^ l;
                    this.field54 = new NumberSetting<Integer>("Delay", 2 ^ 3, 3 >> 2, 4);
                    AutoSorter module_2EA83D9 = this;
                    long unused5 = 0x3DD2CC0107415ECFL ^ l;
                    this.invoke117 = new NumberSetting<Integer>("_NyUhilCrbyJ}_", (int)20, 5 >> 3, (int)20);
                    AutoSorter module_2EA83D10 = this;
                    long unused6 = 0x4E100F3DD0BB21B7L ^ l;
                    this.field598 = new NumberSetting<Integer>("ChestLoadDelay", (int)20, 2 & 5, (int)20);
                    AutoSorter module_2EA83D11 = this;
                    long unused7 = 0x507152AB9D8BEED1L ^ l;
                    this.field292 = new BooleanSetting("Active", 5 >> 3);
                    AutoSorter module_2EA83D12 = this;
                    long unused8 = 0x3414211CB07CA1E4L ^ l;
                    this.field22 = new BooleanSetting("Render", 5 >> 2);
                    AutoSorter module_2EA83D13 = this;
                    long unused9 = 0xF1A63A34A435D39L ^ l;
                    this.field618 = new BooleanSetting("giRsepIoC", (2 & 5) != 0);
                    AutoSorter module_2EA83D14 = this;
                    long unused10 = 0x56F65EEAAC483809L ^ l;
                    this.field286 = new BooleanSetting("Debug", (3 ^ 3) != 0).setHidden((3 >> 1) != 0);
                    AutoSorter module_2EA83D15 = this;
                    this.field43 = new HashSet();
                    AutoSorter module_2EA83D16 = this;
                    module_2EA83D5.invoke131 = new HashSet();
                    module_2EA83D4.field631 = null;
                    module_2EA83D5.field33 = System.currentTimeMillis();
                    module_2EA83D4.field288 = System.currentTimeMillis();
                    module_2EA83D4.field156 = System.currentTimeMillis();
                    module_2EA83D3.invoke94 = null;
                    module_2EA83D3.field195 = null;
                    module_2EA83D2.field101 = 5 >> 3;
                    module_2EA83D2.L = 3 >> 2;
                    AutoSorter module_2EA83D17 = this;
                    module_2EA83D.field165 = new Timer();
                    module_2EA83D.invoke46 = Rusherhack$292.IDLING;
                    module_2EA83D.string110 = null;
                    String string2 = string;
                    try {
                        try {
                            long unused11 = 0x78BC227355ADD371L ^ l;
                            AutoSorter module_2EA83D18 = this;
                            RusherhackImpl49.field381.invoke29().registerField(module_2EA83D18, "ViJpesHhGuHyT^JsEwU", (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)() -> {
                                l = a ^ 0x2045D467858EL;                                return this.field43.stream().map(c_4784AA -> {
                                    l = a ^ 0x35D4F3C0F7A5L;                                    return c_4784AA.string59;
                                }).toList();
                            })))));
                            long unused12 = 0x1FD9B13BCEF89B60L ^ l;
                            AutoSorter module_2EA83D19 = this;
                            RusherhackImpl49.field381.invoke29().registerField(module_2EA83D19, "putContainerBlocks", (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)() -> {
                                l = a ^ 0x42D827D9B357L;                                return this.invoke131.stream().map(c_ED1992 -> {
                                    l = a ^ 0x7667E9A97E2EL;                                    return c_ED1992.string59;
                                }).toList();
                            })))));
                            long unused13 = 0x491A168AC8317055L ^ l;
                            AutoSorter module_2EA83D20 = this;
                            RusherhackImpl49.field381.invoke29().registerField(module_2EA83D20, "isActive", (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)() -> {
                                int n;
                                block7: {
                                    block8: {
                                        l = a ^ 0x617770BDDFB6L;                                        string = AutoSorter.field187();                                        try {
                                            try {
                                                try {
                                                    n = (this.isToggled()) ? 1 : 0;
                                                    if (string != null) break block7;
                                                    if (n != 0) {
                                                    }
                                                    break block8;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw AutoSorter.a(class_1512);
                                                }
                                                if (this.invoke46 == Rusherhack$292.IDLING) break block8;
                                            }
                                            catch (class_151 class_1513) {
                                                throw AutoSorter.a(class_1513);
                                            }
                                            n = 3 & 5;
                                            break block7;
                                        }
                                        catch (class_151 class_1514) {
                                            throw AutoSorter.a(class_1514);
                                        }
                                    }
                                    n = 0;
                                }
                                return n != 0;
                            })))));
                            Setting[] settingArray = new Setting[9];
                            settingArray[5 >> 3] = this.field36;
                            settingArray[3 & 5] = this.field594;
                            settingArray[2] = this.field54;
                            settingArray[3] = this.invoke117;
                            settingArray[4] = this.field598;
                            settingArray[5] = this.field292;
                            settingArray[6] = this.field22;
                            settingArray[7] = this.field618;
                            settingArray[8] = this.field286;
                            this.registerSettings(settingArray);
                            if (string2 == null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw AutoSorter.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw AutoSorter.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    private Rusherhack$44 field616(class_2338 class_23382) {
        Object object;
        block3: {
            block4: {
                long l = a ^ 0x2E57FFAD80E2L;
                String string = AutoSorter.field187();
                AutoSorter module_2EA83D = object2;
                object = object2 = module_2EA83D.field76(class_23382);
                try {
                    if (string != null) break block3;
                    if (object == null) {
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw AutoSorter.a(class_1512);
                }
                Object object2 = module_2EA83D.invoke96(class_23382);
            }
            object = object2;
        }
        return object;
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    /*
     * Exception decompiling
     */
    private Rusherhack$44 method44() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.IfStatement
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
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

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String getMetadata() {
        long l;
        block4: {
            l = a ^ 0x61D4C934E559L;
            String string = AutoSorter.field187();
            try {
                AutoSorter module_2EA83D;
                try {
                    module_2EA83D = this;
                    if (string != null) return module_2EA83D.invoke46.name();
                    if (!((Boolean)module_2EA83D.field292.getValue()).booleanValue()) break block4;
                }
                catch (class_151 class_1512) {
                    throw AutoSorter.a(class_1512);
                }
                module_2EA83D = this;
                return module_2EA83D.invoke46.name();
            }
            catch (class_151 class_1513) {
                throw AutoSorter.a(class_1513);
            }
        }
        long unused0 = 0x7BD696A8F2C45498L ^ l;
        return "Uh]eHoJc";
    }

    private HashMap<Rusherhack$158, List<class_1799>> invoke71() {
        HashMap hashMap;
        long l = a ^ 0x39F1D0E35631L;
        AutoSorter module_2EA83D = hashMap;
        hashMap = new HashMap();
        boolean bl = (5 >> 2) != 0;
        InventoryUtils.loopInventory((iterator, object) -> {
            String string;
            block6: {
                l = a ^ 0x6F7B0CE26263L;                string = AutoSorter.field187();
                module_2EA83D = object2;                Object object2 = object;
                object = module_2EA83D;
                try {
                    int n;
                    try {
                        n = (((class_1799)object2).method_7960()) ? 1 : 0;
                        if (string != null) return n != 0;
                        if (n == 0) break block6;
                    }
                    catch (class_151 class_1512) {
                        throw AutoSorter.a(class_1512);
                    }
                    n = 3 ^ 3;
                    return n != 0;
                }
                catch (class_151 class_1513) {
                    throw AutoSorter.a(class_1513);
                }
            }
            iterator = ((AutoSorter)object).invoke131.iterator();
            block4: while (true) {
                if (!iterator.hasNext()) return false;
                Rusherhack$158 c_ED19922 = iterator.next();
                bl = c_ED19922.string70((class_1799)object2);                do {
                    if (!bl) continue block4;
                    bl = hashMap.computeIfAbsent(c_ED19922, c_ED1992 -> new ArrayList()).add(object2);
                } while (string != null);
                break;
            }
            return false;
        }, bl, ((5 >> 3) != 0), bl, (2 & 5) != 0);
        return hashMap;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field389(EventUpdate var1_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [18[TRYBLOCK]], but top level block is 63[SWITCH]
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
    private void string101(EventPacket$Send object) {
        block14: {
            block15: {
                class_3965 class_39652;
                String string;
                block12: {
                    block13: {
                        block11: {
                            Object object2;
                            block10: {
                                long l = a ^ 0x61D2000B5F1L;
                                string = AutoSorter.field187();
                                AutoSorter module_2EA83D = object3;
                                object2 = object3 = ((EventPacket)object).getPacket();
                                try {
                                    try {
                                        if (string != null) break block10;
                                        if (!(object2 instanceof class_2885)) break block11;
                                    }
                                    catch (class_151 class_1512) {
                                        throw AutoSorter.a(class_1512);
                                    }
                                    object2 = object3;
                                }
                                catch (class_151 class_1513) {
                                    throw AutoSorter.a(class_1513);
                                }
                            }
                            object = (class_2885)object2;
                            try {
                                class_39652 = ((class_2885)object).method_12543();
                                if (string != null) break block12;
                                if (class_39652 != null) break block13;
                            }
                            catch (class_151 class_1514) {
                                throw AutoSorter.a(class_1514);
                            }
                        }
                        return;
                    }
                    class_39652 = ((class_2885)object).method_12543();
                }
                Object object3 = class_39652.method_17777();
                try {
                    try {
                        if (string != null) break block14;
                        if (Globals.mc.field_1687.method_8321((class_2338)object3) instanceof class_1263) break block15;
                    }
                    catch (class_151 class_1515) {
                        throw AutoSorter.a(class_1515);
                    }
                    return;
                }
                catch (class_151 class_1516) {
                    throw AutoSorter.a(class_1516);
                }
            }
            module_2EA83D.field33 = System.currentTimeMillis();
            module_2EA83D.field631 = object3;
        }
    }

    public static void field625(String string) {
        field243 = string;
    }

    public static String field187() {
        return field243;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2199;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoSorter", exception);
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
            AutoSorter.c[n2] = AutoSorter.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoSorter.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoSorter" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4F96;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoSorter", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoSorter.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoSorter.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoSorter" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1A26;
        if (k[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])AutoSorter.l.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    AutoSorter.l.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AutoSorter", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            AutoSorter.k[n2] = l4;
        }
        return k[n2];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = AutoSorter.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoSorter" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (AutoSorter.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 48;
            case 1 -> 62;
            case 2 -> 25;
            case 3 -> 30;
            case 4 -> 53;
            case 5 -> 20;
            case 6 -> 55;
            case 7 -> 12;
            case 8 -> 13;
            case 9 -> 61;
            case 10 -> 57;
            case 11 -> 46;
            case 12 -> 22;
            case 13 -> 52;
            case 14 -> 43;
            case 15 -> 17;
            case 16 -> 27;
            case 17 -> 51;
            case 18 -> 7;
            case 19 -> 11;
            case 20 -> 49;
            case 21 -> 21;
            case 22 -> 40;
            case 23 -> 37;
            case 24 -> 50;
            case 25 -> 35;
            case 26 -> 31;
            case 27 -> 54;
            case 28 -> 58;
            case 29 -> 56;
            case 30 -> 23;
            case 31 -> 28;
            case 32 -> 16;
            case 33 -> 6;
            case 34 -> 44;
            case 35 -> 34;
            case 36 -> 39;
            case 37 -> 32;
            case 38 -> 26;
            case 39 -> 19;
            case 40 -> 2;
            case 41 -> 0;
            case 42 -> 5;
            case 43 -> 24;
            case 44 -> 59;
            case 45 -> 29;
            case 46 -> 8;
            case 47 -> 42;
            case 48 -> 45;
            case 49 -> 63;
            case 50 -> 60;
            case 51 -> 10;
            case 52 -> 38;
            case 53 -> 14;
            case 54 -> 47;
            case 55 -> 1;
            case 56 -> 36;
            case 57 -> 3;
            case 58 -> 15;
            case 59 -> 33;
            case 60 -> 4;
            case 61 -> 9;
            case 62 -> 41;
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
        AutoSorter.n[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = m;
        m[0] = "Ed\u000bp\u001b)Y~\t,\u0001=I}B=\u00055Ox\u0018p\u00001ZzB\u045e";
        objectArray[1] = "2Y$]D-,Q>\u0012\"9+P\u0001Y\u001e";
        objectArray[2] = "W\u0014i\u0016\u0000jI\u001csYgkX\u0007~\u0003Am";
        objectArray[3] = "0p\u000e]^{;\u007f\u001f\u0012?u0t\u001bH";
        objectArray[4] = Boolean.TYPE;
        AutoSorter.n[4] = "java/lang/Boolean";
        objectArray[5] = "}[l\u001aK<aAnFQ(qB%WU wG\u007f\u001aP$bE%\u01d1";
        objectArray[6] = "\u0014\\gKVV\u0014\\p\u0017ZY\u000e\u0017p\tZL\tf!V\b\u0007";
        objectArray[7] = "e\u000eT.\u0006Cn\u0001Ea{[}\u0006L(";
        objectArray[8] = "Z\u0011\u001c\u0003UDF\u000b\u001e_OPV\bUNKXP\r\u000f\u0003N\\E\u000fU\u01e2";
        objectArray[9] = "H`\u000f\u0005'\u001dH`\u0018Y+\u0012R+\u0018G+\u0007UZJ\u001csM";
        objectArray[10] = "E~\u0013\u0018QQE~\u0004D]^_5\u0004Z]KXDV\u0003\r";
        objectArray[11] = "f\u000e)(\u0013ox\u00063gqs\u007f\u001b";
        objectArray[12] = "\u001d\tA\u0015s~\u0016\u0006PZ\u001f}\u0018\u0004R\u00153";
        objectArray[13] = "gc}\u0013AGykg\\'S~jF\u0013\u001f";
        objectArray[14] = "sU0r\u007f~m]*=7~wW2z>e7r3}2\u007fp[(";
        objectArray[15] = "\bZjL]b\u0016Rp\u0003\u0000c\u0010^}@]D\u0016IyL\u001e";
        objectArray[16] = "ly\u0013n\f.rq\t!m9l}\u0006{Q";
        objectArray[17] = Integer.TYPE;
        AutoSorter.n[17] = "java/lang/Integer";
        objectArray[18] = "-=\u000e\b\u0011}-=\u0019T\u001dr7v\u0019J\u001dg0\u0007I\u0017L";
        objectArray[19] = ",f;}U\u0016,f,!Y\u00196-,?Y\f1\\xg\u000e";
        objectArray[20] = "6\u0018\u001b~5J6\u0018\f\"9E,S\f<9P+\"\\fa\u0016";
        objectArray[21] = Void.TYPE;
        AutoSorter.n[21] = "java/lang/Void";
        objectArray[22] = "w{\"\u001a(zka F2n{bkW5}}'+[.f~`&U.fwgk@#\u007f}'\u000b[.f~`&U.fwg";
        objectArray[23] = "#Sh:f\u007f?Ijf|k/J!wxc)O{:uz%\u000fHx{h-M|";
        objectArray[24] = ":S\u0018\u000eJ{:S\u000fRFt \u0018\u000fLFa'i]\u0010\u0015\"m";
        objectArray[25] = "\u001anVDDo\u0006tT\u0018^{\u0016w\u001f\tZs\u0010rEDWj\u001c2D\u001e_v\u00062x\u0004@\u007f\u001bh^\u0018OO\u0001u]\u0019";
        objectArray[26] = "U|%\u0006J\u0000Kt?I\u0002\u0000Q~'\u000e\u000b\u001b\u0011M!\u0002\u0000\u001c\\|'\u0002";
        objectArray[27] = Double.TYPE;
        AutoSorter.n[27] = "java/lang/Double";
        objectArray[28] = ")W.p]/5M,,G;%Ng=C3#K=pN*/\u000b/;N.3W,pB5\"P%;\u0001\u0017)A<2J";
        objectArray[29] = "\u0001\fh#\u001e:\u001d\u0016j\u007f\u0004.\r\u0015!n\u0003=\u000bPcb\u000b(\u0007\u0010h#%\u0003\u0001\u0019hh\u001e";
        objectArray[30] = "~~3\u0013{zbd1Oanrgz^eftb \u0013`ba`z\u0146";
        objectArray[31] = "\u000e^P7J:\u0012DRkP.\u0002G\u0019zT&\u0004BC7Y?\b\u0002Q|Y;\u0014^R7U \u0005Y[|\u0016\u001b\u000eKPu].\u0003@RTW+\u0014@R";
        objectArray[32] = ":\u001e-I\u001bR&\u0004/\u0015\u0001F6\u0007d\u0004\u0006U0B9\u0002\u001dS<\u0002-I:B!\u0018#\t\u000e";
        objectArray[33] = "\u0013<\u0014$O;\u000f&\u0016xU/\u001f%]iQ'\u0019 \u0007$\u0462";
        objectArray[34] = ";qZ5\u0013\u0006'kXi\t\u00127h\u0013x\r\u001a1mI5\b\u001e$o\u0013\u02b0";
        objectArray[35] = ">\u007f\u0005e@X\"e\u00079ZL2fL(^D4c\u0016eS]8#\u00112AY4`L\u0002|B%d\u0004\"QL%d\r%\u007fL?l\u0005.@";
        objectArray[36] = "YR_<2mEH]`(yUK\u0016q/jS\u000eV}4qPI[s4qYN\u0016\\/l_FQq!l_OVF9hS";
        objectArray[37] = "hv?e#!tl=995dov(>&b*+.% nj?e\u0013;hh=*?\u0007bp,\"?3";
        objectArray[38] = Long.TYPE;
        AutoSorter.n[38] = "java/lang/Long";
        objectArray[39] = "\\Jlg\u0004\u0018WE}(c\u001aBN}cX";
        objectArray[40] = "b&\u0014Y\u0013~~<\u0016\u0005\tjn?]\u0014\rbh:\u0007Y\bf}8]\u0228";
        objectArray[41] = "=o\u001f,}\f!u\u001dpg\u00181vVac\u00107s\f,n\t;3\u001egn\r'o\u001d,b\u00166h\u0014g!4=y\rnj:3i\u001de`\u000b+";
        objectArray[42] = "\u000e+Er\u007f\u0012\u00121G.e\u0006\u00022\f?b\u0015\u0004wQ9y\u0013\b7ErH\t\u00144q9y\u0013\b7E";
        objectArray[43] = "5,v23H)6tn)\\95?\u007f.O?pby5I30v2\u000fH7<tn\u0012X.*xr&";
        objectArray[44] = "s{-|#Poa/ 9D\u007fbd1=Lyg>|8Hled\u0462";
        objectArray[45] = "\"~~AJ\u0019\u000bGb[HE\u0011SrX\u0003T\u0016@t\u001d^R\rFx]J\u0019*WeGDY\u001e\t";
        objectArray[46] = "\u001bC5 :#\u0007Y7| 7\u0017Z|m$?\u0011_& !;\u0004]|\u01a6";
        objectArray[47] = "M\"\u0013\u001a@`Q8\u0011FZtA;ZW^|G>\u0000\u001aSeK~\u0007MAaG=Z}t|G<\u0010fWrK#\u0000FK1c3\u0017QAfM\"";
        objectArray[48] = "=\u0014:,&w6\u001b+c[b$\u0001) ";
        objectArray[49] = "\u0019\u001fconS\u0005\u0005a3tG\u0015\u0006*\"sT\u0013Cq5uJ\u0005CI hN#\u0019m-o";
        objectArray[50] = "\u000e\ts+\u0001+\u000e\tdw\r$\u0014Bdi\r1\u0013356[s";
        objectArray[51] = "B\u0014;kE\u001a^\u000e97_\u000eN\rr&[\u0006H\b(kV\u001fDH93R\u0001Y\u0015r&[\u0006H\b(kD\f_\u00039+\u0019*[\u000321d\f_\u00039+\u0013,E\u00072\"R";
        objectArray[52] = "o<\u000f\u001bXyo<\u0018GTvuw\u0018YTcr\u0006O\u0006\u0002";
        objectArray[53] = "<@:*\u007fA<@-vsN&\u000b-hs[!z\u007f6$\u001b";
        objectArray[54] = "8kxXyw$qz\u0004cc4r1\u0015gk2wkXjr>7~\u0015hg$jp\u0004x,0lvXBO>av\u0018Xj\"ut\u0013y@8aR\u0013ew";
        objectArray[55] = "\u0005B&>\r9\u0005B1b\u00016\u001f\t1|\u0001#\u0018xc'Pg";
        objectArray[56] = " ?'\u0017H\u001c ?0KD\u0013:t0UD\u0006=\u0005g\u000f\u0010";
        objectArray[57] = "i\u000b+Sz\fi\u000b<\u000fv\u0003s@<\u0011v\u0016t1nJ'V";
        objectArray[58] = "\u0001<dwZW\u001f4~8\u0012W\u0005>f\u007f\u001bLE\u001f{P\u0001L\b){y\u001a";
        objectArray[59] = "q75b\u0018F}3ij\u001c@=#3b\u0000Z=\u0004(\u007f\r]z9)^\u0018@\u007f%";
        objectArray[60] = "V\nz\u0010|EZ\u000e&\u0018xC\u001a\u001e|\u0010dY\u001a\"X\u0015iSQ\u0019K\u0016f^Q\u0013|";
        objectArray[61] = "\u000b\fjhn\u0011\u0015\u0004p'\u000f\u0014\u0015\u0004sg!\b";
        objectArray[62] = "\u0013\u0007tcp\u000f\u000f\u001dv?j\u001b\u001f\u001e=.m\b\u0019[f9k\u0016\u000f[G$o\u001f\u000e";
        objectArray[63] = "\u0014\u0012*M\u0017B\u0018\u0016vE\u0013DX:\u001aE\u0011D\u0002\u001c6A";
        objectArray[64] = "0[sN8><_/F<8|XdO-';Us\t\u0005\u00013NiN\"6\u0010_iF:8=H";
        objectArray[65] = "q\u000fDJ\"\u0017o\u0007^\u0005o\ru\rGY~\u0007u\u001a\u001c\u007fe\u000f~;\\Bx";
        objectArray[66] = "GK7\u0010\f0[Q5L\u0016$KR~]\u00117M\u0017<Q\u0019\"AW7\u00107\tG^";
        objectArray[67] = ".bvl\"@\u0018Gvl5\u001c\u0014Hl'5\u0002\u0014]kVd]F\u0016#";
        objectArray[68] = "UDI\"\u0019! dB-\bnAjI&\f45";
        objectArray[69] = "\u0013-mA%\u0000f\rfN4O\u0007\u0003mE0\u0015s";
        objectArray[70] = "^\u0018\"\u0014/5R\u001c~\u001c+3\u0012\t\"\u00128?O\n~4\u0018/O\r?\u0010\u001c5]\u0015\u0000\u000f49Y\n#";
        objectArray[71] = ")\u000fQy&/%\u000b\rq\")e\u001eBd:)%\t\rw=!'\u001d\rW=!'";
        objectArray[72] = "\u0018\u001dXnn>\u0004\u0007Z2t*\u0014\u0004\u0011#p\"\u0012\u0001Knu&\u0007\u0003\u0011\u0385";
        objectArray[73] = "@\tM\u001a\u0019X\\\u0013OF\u0003LL\u0010\u0004W\u0007DJ\u0015^\u001a\u0002@_\u0017\u0004\u01c7";
        objectArray[74] = "Y|b\tE\u001fUx>\u0001A\u0019\u0015_q\u0012X\u0004Tsu!a9";
        objectArray[75] = "z\\\u00137\u0010\u0007vXO?\u0014\u00016t#?\u0016\u0001lR\u000f;4\u001awK\b:\u0001\u001a";
        objectArray[76] = "WO>-s\u0013KU<qi\u0007[Vw`m\u000f]S--`\u0016Q\u0013+fo\u0002]OwJS\u0003VY<qd\u0014\u000by";
        objectArray[77] = "U1,q.9U1;-\"6Oz;3\"#H\u000blj{g";
        objectArray[78] = "){P:\u001fy5aRf\u0005m%b\u0019w\u0001e#gC:\f|/'Rb\bb2z\u0019f\bb\"lE:(z#gCF\bb\"lE')";
        objectArray[79] = "&8ue:\u0001&8b96\u000e<sb'6\u001b;\u00027xo";
        objectArray[80] = "\u0013bvQUW\u0013ba\rYX\t)a\u0013YM\u000eX0J\u0000\b";
        objectArray[81] = "(WDJ\u0005N4MF\u0016\u001fZ$N\r\u0007\u001bR\"KWJ\u0016K.\u000bF\u0012\u0012U3V\r\n\u0012O0JQ\u000fY~1@M\u0010'Z$NF\u0010";
        objectArray[82] = "\f\u0015\u0016\u001e{C\f\u0015\u0001BwL\u0016^\u0001\\wY\u0011/P\u0005/\u001c";
        objectArray[83] = "\u001d*?\u0006ba\u001d*(Znn\u0007a(Dn{\u0000\u0010x\u00119=";
        objectArray[84] = "hS\u000e#XKhS\u0019\u007fTDr\u0018\u0019aTQuiH5\r\u0017";
        objectArray[85] = "P\u001d\u0013Z\u000fO\\\u0019OR\u000bI\u001c\t\u0015Z\u0017S\u001c.\u000eG\u001aT[\u0013\u000f";
        objectArray[86] = Float.TYPE;
        AutoSorter.n[86] = "java/lang/Float";
        objectArray[87] = "\u001aV:\u007fu*\u001aV-#y%\u0000\u001d-=y0\u0007lxb.";
        objectArray[88] = " 3yQdw<){\r~c,*0\u001czk*/jQwr&oL\nej*3V\u001eui\u000e\u0011W";
        objectArray[89] = "\u001e\u00177a~4\u0002\r5=d \u0012\u000e~,`(\u0014\u000b$am1\u0018K#6\u007f5\u0014\b~\u0006^.\u0005\u0004$&c/<\u0004>.k$\u0003";
        objectArray[90] = "Z\u001d[%bWZ\u001dLynX@VLgnMG'\u001e99\u0006";
        objectArray[91] = "y&*\u001cJey&=@Fjcm=^F\u007fd\u001co\u0000\u00115";
        objectArray[92] = "\u0011),hXw\u000f,,7i'\u001c9#;>v@m}WPuF&w,Pu\u00191$";
        objectArray[93] = "R`]7\u00174\u001br^\u0007\u0006EV+\u001c>\u00148\u000fuHzozR*\u001f|\u0012#\f~[\u0007";
        objectArray[94] = "Lk&4\u001d\u0012\u0005y%\u0004\u0202c\u000e~ =\u0003\u0003\u0005}6>";
        objectArray[95] = "w\u0018`K\u000e\u001b>\nc{\u051aj4\u0010%\u001cL\u0006u\b&@";
        objectArray[96] = "=O2Pj\u0002t]1`\u01bas?\u0000t^.\f~\u0000w\tj";
        objectArray[97] = "s)l+g}:;o\u001b\u00c5\f1<j\"yl:?|!";
        objectArray[98] = "L[\u0001\u0014,N\u0005I\u0002$\u0564?\nF\u0014X9NIG\u0006\u001e";
        objectArray[99] = "lN\u001c\u0016gw:\u0001\n\u0016eK4\u000b*\u000ff08\u0016\u000eu15(\u001b\u0000Jzp:\rr";
        objectArray[100] = "IL 3O/\u0002Pv9\u007f|\u001eN-n\u0016p'@-~\u0012\u0016CW4h\r)\b\u0012&~\u007f";
        objectArray[101] = "l\u00129^IH:]/^Kt:A+=\u001f\u001e*\u001c8MLJd\u0015W";
        objectArray[102] = " \"y2\u0018fi0z\u0002\u00ab\u0017c*<eZ{\"2?9";
        objectArray[103] = "$p\u001esN\u000fmb\u001dC\u017f~ti\u000frF\u0006}z\u001a|";
        objectArray[104] = ":\u000e\u0001M@'2J\u0000[#;9\n\bMXVz\u001d\u001e\u0019L&)IP\u0010#l>\n\n[\u001c'{\u0018\u001c)";
        objectArray[105] = "Rd4w]PLa4(l\u000bSe?/\u00009\u0000 gtlWGha+\u0017\u0010Uxo2l\u0000\u0007k81W\f\u0000e%H";
        objectArray[106] = "\u0007\u0016z,>7N\u0004y\u001c\u019fF\u0001[x&z$N_mwF";
        objectArray[107] = "_\u001e'{\tP\u0016\f$K\u0494!\u0019\u000327\u001cPZ\u0002 q";
        objectArray[108] = "\u001eOo\u0005<'\u001c\u00155\u0000=[B@/\u000eb7p\u001dhT<[\u001bA(So NMb\u0004\u0005bEPc\u00014aCF!\u0000\u0005";
        objectArray[109] = "\u0013,.\u0018\f\u0000R,-OH\u007fVrxEK'ChhK\\\u007fAzy\u0017@\u0007Hil\u00190ETnxT\u000f\u000e\u0011|n&";
        objectArray[110] = "%\"ABc|zjJ\u0003d\u0006}u^T\u0000;!j\n\u000fbt%\u007f[3n?ntI\bb8`i0";
        objectArray[111] = ",i0q+;wm?u8Az}s\n1&vJf?=(nl\u000fr::(zt'6p\u007f\u00106+k;diu$<q|\u0010";
        objectArray[112] = "\r\u0003$M7\u0007X\u000fn\u001a]\u0019\\\u0013?\u00171+\bWeNf|Z\u00065A-\u0004S\u0015 O]";
        objectArray[113] = "2>\u0016)\nl1\"\u0010)Y\fd2\u0005\f\u0000pq>\t\u0012\u0015e`<yp\the#\u0018.U2y'y";
        objectArray[114] = ")1C),\u0007b-\u0015#\u001c@p0Wt[P\u0019nTdwL&%\u0011va>)1C),\u0007b-\u0015#\u001c";
        objectArray[115] = "&\u000eS+vM$\u0019H<M@#\u001a\\77$'\u0016B:r\u001f\"\rJ6";
        objectArray[116] = "\u0006k\r\u001f W\u00182\n +]\u001aj\u001aMQ\n\u0015rTO!YA<] kN\u0002f\u0016\u001f \u000b\u0010pd";
        objectArray[117] = "\u0013aw WLOlpwh\u0480(;#p\u0006\u001dQo3k\u0016\u0016(";
        objectArray[118] = "7u\u0018\b\u000fC?}F\u0003\u0015%a(^!\u0012L\u007f(X2\u0011Cr(R\u0005v\u001c0\u007fS\u001eMAg8YIv";
        objectArray[119] = "\u001a;\u0014s%bS)\u0017C\u0464\u0013B0\u0017;f/Zv\u0012%]";
        objectArray[120] = "ln\\P\u001do+|L^\u0004\u0014;v@\n\u0012Ch'\u0015^~-,f\u0013\r\u0005j>v\u001d\u0014";
        objectArray[121] = "6u\u001a9;\u0000\u007fg\u0019\t\u01d9qt`\u001c0%\u0011\u007fc\n3";
        objectArray[122] = "hg\u0013@^R#`MG8Cwf\u007f\u001c8\u0015\"#DC\b]gfC\u00108";
        objectArray[123] = "V%]\u0015F\u0017H ]JwLW$VM\u001b~\u0001f\n\u0017I)\u0003?\b\u001aK\u0013UhYMH)TaDM\u000e\u0012XfJPw";
        objectArray[124] = "9\u0005T$!`p\u0017W\u0014\u008b\u0011~\u0016O.e(m\u001aH\u007f";
        objectArray[125] = "Ob\u001ew\tO\u0014f\u0011s\u001a5\u0017`e/\u0013V\u0017}N\u0001\b5JwZu\u001eN\u001f{\u0010\"t\u000f\bfJ:KDMt\\H";
        objectArray[126] = "\b6\bR#GT;\u000f\u0005\u001c\u01a83;\f\u0010{\u0004\b7\u000b\u001ef}";
        objectArray[127] = "%FsEH,\"\f`\b\u0012By\u0011~XN.KE=\u0005\u0016}\u001cE>\u0003[rgE>\\L!\u001c";
        objectArray[128] = "A\rF2Us\u0015\r\u00111?\u03cb$\u0019^$@iTM^sC";
        objectArray[129] = "8\u001c_@\u0007h&Z\u0003N``5^YF\fRf\u001e\u0000\u001d^\u00055@[J\u0019o6P[F`";
        objectArray[130] = "e=%e`\u0001}{ {[Z|*<{2Y\u0006-4wjM~$'bd=";
        objectArray[131] = "Na&.\brQ}z+0$Oe+\u0000L'K\u0003&-K7\u0011a {M4.99<[8\u0011r|.MJ\u0014}:*Bu_8(<0!Giv1H(T|xA";
        objectArray[132] = "\u0003t\u001d[i2Hs\u001eK/M_|\u000fWr!m(I\n)v:(\u0016\no<Ck\u0019]%$:";
        objectArray[133] = "\u0016Vw}\u000e\u001dQC=;m\u0295+\u0012(8\rT\u0012\\ 9S%\u0011R0j\u001f\u001aZ\u0017\"|m";
        objectArray[134] = "\u0013\u0019mu%(\u000b_hk\u001eU<&TKQ\u0014\u0013\u0019mu%(\u000b_hk";
        objectArray[135] = "\u0002,Y\u0005en\nhX\u0013\u0006G%\t9\u001b\u007f\u007f\u001c6H\u0013;~\n";
        objectArray[136] = "!\u0003[:'rh\u0011X\n\u027d\u0003y\bXrd?aN]l";
        objectArray[137] = "J|_\u0001I@\u001e|\b\u0002#\u056e/j\u000e\u0004JW]5SAX0";
        objectArray[138] = "\u001b\f4(7i\u0016Rt%^/\u0004L\f,7>X@t%$+V06-!d\u0006@eyomi\nf8n;\u0019Y2vgT";
        objectArray[139] = "U5+\u0014Y\u001b\u0012:.\t\u0007&7I^3|j7\u0004,E\u0004F\u000f9kJ\u0001[Q";
        objectArray[140] = "mP\u0019_)bs\t\u001e`9yyL\u0019\u001c?\u007f\u0014\u000f\u0015\u001c5}yX\u001d\\6\u0005";
        objectArray[141] = "uK1y5=v[1uL2uU3u \u0000!\u0014o*sWv\u0010!u5lz\u0017/hL";
        objectArray[142] = "^qz`\\\u0011\u0017cyP\u051e`\u0019baj\u0018Y\nnf;";
        objectArray[143] = "\u000e)G\u000e\u0005/Y!\u0007\r}$Z<GcG(H|T\u0013\u0014|\u0006u;";
        objectArray[144] = "bJkRAO+Xhb\u0342>h_r]DL<\u000b \u001a9";
        objectArray[145] = "Gd*3j\u001a\u000ev)\u0003\u045akGwl3-Q\u001bzkd\u0012";
        objectArray[146] = "\u0018_q\u00015\"\u0007C-\u0004\r{\u0003|v\u0010`|\u0004Zj\u001fCg\u001cY\u0010Tsg\u0013O/\u001f6u\u0005=";
        objectArray[147] = "o\u0005^z\u001e\u0010m\u0012Em%\u0003`\u0011_pY\u0014w%SwY\u0018k\u0011E\u000b[\u001bb\u0000]u^\u00155\u0006>e\u001c\u000bj\u0007\u0005i\u001b\u0005w~";
        objectArray[148] = "T-gHa\u0010\f%d\u0016nu\u00028&+v\t\u0004);\u0016w0\u000433\u001e|\u000fml#N.\b\u00177'A*\u001bm";
        objectArray[149] = "|~\u0006\rPR+vF\u000e(_,`<\rXCE!\u0004\u001dCMzjA\u000fU?";
        objectArray[150] = "^M\u000fKW\u0011VEQ@Mw\b\u0010IqS\f\u001b\u001aPuI\u001e\u0003%O]E\u001a\u001c\u00065\u0003E\u0014\t\u0012NG@\u0005\u001cE5";
        objectArray[151] = "*K\"\u0015\u0000xvF%B?\u0502\u0011Is^B}sO%XAB+VbNM}`\u0013pX?";
        objectArray[152] = "\u001e*!&\u001b\u0006_*\"q_y]xgu[yI,n\u007f^BE+`b'";
        objectArray[153] = "L\u0000Y)\u001c^M\r\u0006-Kf\u02bcm[:\u0017\u0000\t]\rk\u0012^I";
        objectArray[154] = "2pqWA\u000b20&\u0000\u0001zd'5z\u001c\u001cw#(W\u0016\u0000\u000bsp\u000b\u0019\u001aztv\\\u0010\u0013\u000b";
        objectArray[155] = "\u0005ahT3uBt\"\u0012P\u02298ukZ74\u0003ylT*M";
        objectArray[156] = "E3#w\b\u0010@7(!\u000em\u001309\u0016\u0015\n\u0002<)#\u0015mE2\u007f>\u0005\u0006Cb?>\u0000m";
        objectArray[157] = " \u000bH-E;'\r\u001f$LJ|_\u000e/B&N\u000fNt\u0014Jr[\u0018~U2{H\rp%";
        objectArray[158] = "LC\u0005i\u000f>\u001a\u0012\u00007O\u000e\u02db.Xq\u000ee\u0007\u0011\u00134\u001csu";
        objectArray[159] = "Vw&%0j^u0,t\u000f\u0005u.6,\u000fVx%96n\b$\u007f%2\u000f\u0001!3034\r&=-J";
        objectArray[160] = "e\u001aW,Q\u001bb\u0002Z=m\u001b6\t8{\u0007\rj\nH(SCce\u0002?\u0010\u0019(ZIz\u0002\u000fZ";
        objectArray[161] = "w\u0013ib yj\u001c\"fO2\u007f\u000bFh+4\u007fw\"k0y}\u0007q?~p\u0012\u0019!s(0)\u0015&}5I";
        objectArray[162] = "h-%\f\u0012x4\u007f3S\u000f\u0012?z$[\u001bY8{5]\u0012\u0012?$,W\u000f)3#\"Jv";
        objectArray[163] = "\"@`I\u0019meU*\u000fz\u016f\u001f\u00035R\b/z\u000b7D\u0001k\u001fTcG\u001d,$XdI\u0000U";
        objectArray[164] = "\\s?z*OB*8E0LH|,E5\u0011Wr/~9\u0016YoV";
        objectArray[165] = "\u0018V=2w#V^<l\u0006\u007fKOd5jM\u0019\u0002:j\u0006 XNo 9k\u001d\\yR";
        objectArray[166] = "g3\u0011L%\"d#\u0011@\\-g-\u0013@0\u001f3lH\u0016bH7l\n\u001d`*xh\u001fL\\&3#\u0014^g*4-\t'";
        objectArray[167] = "\u0019gWg(-\u0001!Ry\u0013I'@s^U^z\u007fTgk*Fg\u0012bu";
        objectArray[168] = "\u0002'5\u001d\u0003@\u001c\"5B2\u001b\u0003&>E^)Qab\u001c2\u0010W(9[\t\u001cP&$\"";
        objectArray[169] = "\u007f\u0013!;\u001b[~\u001e#c&\u0003`3*oI\u0006v\u0003M:X\u001fp\u001drq\u001d\rfo";
        objectArray[170] = "\bX0I<UZSfC\u0003\u000bf\b0Z9\u001b\u0004G4Oh'[\bt\u0019?E\u0014\faH\u0003";
        objectArray[171] = "\u001b|!\u001cI^Rn\",\u0573/Yj3\u0013@HG34";
        objectArray[172] = "&BNu!^zOI\"\u001e\u018e\u001d\u001d\u001f>#\u000efH\u0013ttd'_\u000e.l[l\u001a\u001c8\u001e";
        objectArray[173] = "\u0015EK~'L\\WHN\u0539=\u0013\bItc_\\\f\\%_S\u0017GW7d_\u0010IJN";
        objectArray[174] = "?_~p\u0016N?Gm/+R?[\u0010\u007fVRjD-0\u0015H:#y2E\tkZy*VVV";
        objectArray[175] = "\f\u001fz{\r)\u0012\u001az$<r\r\u001eq#P@]\\-u<v\u001e[m{S&_\fqD]iY\u001e.+\r(\u000e\u0002\u0011%B.\u001c]~u\u0003y\u0000bp:\u0005k_\r {Rw`";
        objectArray[176] = "QU!P\u0012P\u0004Yk\u0007xN\u0000E:\n\u0014|T\u0001`SD+\u0006P0\\\bS\u000fC%Rx";
        objectArray[177] = "kK~5K\u00047Fybt\u0430PC*oEN(J9zK>";
        objectArray[178] = "\f%/\t@j\u0001{o\u0004)2\u0013ew\u0001E\u0000G!-_\u0012W\u0015p}WY/\u001cchY)m\u0014f'\tY>@(.f[kFv~[V5\u0006{\u0017";
        objectArray[179] = "Rav1]\u001d\u001bsu\u0001\u0241l\u0011i3f\u001f\u0000Pq0:";
        objectArray[180] = "IrUIdzApC@ \u001f\u001d{^;p&\u0002zK\u0000|!\fg2";
        objectArray[181] = "Z:\u0010L^\u000eGk\u000fD;\u000bIe\u0016G|\u001b j\u0002@\n\u0005Xc\u0011U\u0004uZ:\u0010L^\u000eGk\u000fD;";
        objectArray[182] = "fV\u0011$ikn\u0012\u00102\n}fC\u0010&c~\u001cD\u0018*;jdM\u000b?5\u001a";
        objectArray[183] = "HM\u0003j`R\u001dN\u0014*m*\u000b\u001c\u001b1nC\u001b\u0015\u001fZ7\u0014K\u0000\u0015ajC\f\nBZ2F\nL\u0018!gJ@\u001brc0D\u0012\u001dN5\u007fR\u0012\u001fr";
        objectArray[184] = "e\u00108\u007fQq{I?@[jf\u001b8% \u007f`\u0018o}Y\u007fx\u000b0@";
        objectArray[185] = ";\u0001lCB@&\u000e'G-\u001f3\u0019CII\r3e'JR@1\u0015t\u001e\u001cI^";
        objectArray[186] = "(F/z\u00061qDa9]J~MbT\u000e5\u0011\u0019y;Wv+O.j\u0000u\u0011";
        objectArray[187] = "^^G|`J\u001bKAl\u0004ndj4\u0007\u007fD\u001dJ\u001bf:Q\u001bZ";
        objectArray[188] = "7BB\u000fbn~PA?\u0573\u001f0^B\u0002pdeR\bU\u001a$o\u000f\t\u0000 xb\b^?";
        objectArray[189] = "E\u001a\u000fa};B\u0002\u0002pA)\u001b\u0017\r\f*;\u0010T\u0010t#(\u0005Z`";
        objectArray[190] = "\"u\u001aQ\u007f\u0013~f\u0004\u00044lt{\nbm\u0007x{\n:=\btwFU5\t|s\u000f:";
        objectArray[191] = "Kfy-/+Cn'&5M\u001d;?\u0004?1\u00127%3\u001c \u0012?==17ros'j)\u00183!154r";
        objectArray[192] = "l\u0001ZlI\u001er\u0004Z3xEm\u0000Q4\u0014w;B\rnG 9\u001b\u000fcD\u001aoL^4G nEC4\u0001\u001bbBM)x";
        objectArray[193] = "/\u0002\u001fwWp&[\u00168jw%\u000eC+= {]\u001eGS~(\u001f\u001a.\u0012`-\u001d\u001c";
        objectArray[194] = "7`\u001240\u0019~r\u0011\u0004\u0403h7sT4wRk~Sc";
        objectArray[195] = "!>'\u0013\u000f.(g.\\2)+2{Oe~to #\u000b%v4&_\t\u007f,1'";
        objectArray[196] = "+EO\u0012IUlJJ\u000f\u0017hn\u00134\u0013N\fs\u000fq\u000bO\u0015+\u0012\u0011\u0000L\u0003(t\b\u0017WQt\u0014\u0003\u0014AR\u0012";
        objectArray[197] = "nD\u0014oq%qXHjIvjG\u001ec\u0012yiZuk w?V\rb3b1&O~4v|\u0019\u0004;&`\u000eHLr.d5DK|3\u001d";
        objectArray[198] = " \r~\u001e{\u007f=\u00025\u001a\u0014\u01abESq\u0000\u007f=z\u00184\u0012iO+P}\u001amt'Ws\u0007\u0014";
        objectArray[199] = "d$BX0pa(J__;n+M6'-sp^[b;h=!\u000bb99qCDf,hMO\u000f-'zvC\b#:\u0003";
        objectArray[200] = "E*\u0006Or,E2\u0015\u0010O)K\u0012\t\n3U\u0013)\u0007\u001cs<\u00141\n\rO";
        objectArray[201] = "c\u0017(\u0005'w{Q-\u001b\u001c-i\t=}!vyVl\u001fnrl\u0007P";
        objectArray[202] = "\u0013\u001d2xBNR\u00037zD'O\u0017\"d\u0018K}@n5A'F\u00075;N\u0019X\u00025d\u007f\u001eS\u000b`g\u0004YA\u001bn~\u007f\u001eOG$u\u0006]@\u0010nm\u007f\u001eP\u001f<5C\u0017I\b2d\u007f";
        objectArray[203] = "G\u001c}=\u001d{\u000e\u000e~\r\u0517\n@\u0000}0\u000fq\u0015\f7g";
        objectArray[204] = "\u001c\u0014}_\u0017pH\u0014*\\}\u019cy\u001av\u001d\u000fj\u001dZnX\u0016\u0000";
        objectArray[205] = "ocu_hUp\u007f)ZP\thflq6\u0013bghW*\u001c\u000f8(\u0000`\bc=(U;\u001c\u000f;jM;\u001f0p/_-m5\u007fi[\"R~:{MPWq|\u007fBo\u001c4ni0j\u0013rjf\u000f!V`|\u0014^i\u001fhx/Rn\u0011u\u0001";
        objectArray[206] = "n\u0014;F0bm\b=Fc\u00028\u0018(|>d;\u0018.K)\u0002n\u001a3T)gf\u0018%]m\u0002";
        objectArray[207] = "\u0011Cl>J1XQo\u000ev@AZ}?B8HIh1";
        objectArray[208] = "\u0019V7?\u001ec\u0007\u000f0\u0000\u0006h\f0dj\u00104\u000f@7>^=`\n }\u0004v_Aeo\u0012\u0004";
        objectArray[209] = "\tph\u0013:RU}oD\u0005\u047c2*5Gk\u0014Sti\u001dw\u00102}lQb\u0011\tqk_\u007fh";
        objectArray[210] = "\u0003O\u007f\u0003(r\u001e@4\u0007G\u0399f\u0011p\u001d,0YZ5\u000f:B";
        objectArray[211] = "]W\u00035\u0018\u000b\t\u0003Qre\u0016\u0001Na0\u000f\u0006\\]\u0011c[HU2[`\u001aI\u0003B\b4T@l";
        objectArray[212] = "kA\u0006hVd?\u0015T/+}=B\u0018>Jp!g\t&+,0[T8[\u007fd\u0015]W\u0011h'O\u0016hZ-5Yd";
        objectArray[213] = "/\u001e\u000e$\u000b\u0012v\u001c@gPiy\u0015C\u0003\u000b\u0015}\u0018?b\rW&D\u00054Z\u0006qG?";
        objectArray[214] = "M~LFn\\\ffO\u001aTKXz2@8\\X`r\u001b*M^tMPo_H\u0006\nYjW\u000fjKAi\u000b5";
        objectArray[215] = "#-56t3d8\u007fp\u0017\u041f\u001eno.yw\u007f03tes\u001e968pr%516m\u000b";
        objectArray[216] = ",$*\u0003f/e6)3\u0506^*.kO}fm;!\t\u001e";
        objectArray[217] = "\\K8Y\u0010.\u0000F?\u000e/\u03dfg\u0017z\u0006B(\u000e\u0010b\u000bS\u0014\t\u0011w\u000eV/\u0005\u0016y\u0013/";
        objectArray[218] = "Nl3M&rIt>\\\u001ag\u0016Z&Zsjq*6_$'\u001aw=Np|q*6_$'\u001aw=Np|q";
        objectArray[219] = "+D\u0015\u00039\u0010bV\u00163\u0420a,X\u0015\u000e+\u001ayT_YAZs\t^\f{\u0006~\u000e\t3";
        objectArray[220] = "{a\u0016K%\n'3\u0000\u00148`#*5\u001e=\u0000#7\u0002w{\u001e?:\u001fH0[-,m";
        objectArray[221] = "[ x>Rs\n<0h q\\452Zfw*.\u0015]oUMr9_;^=!m\u001121w\",\u0010dA$vb\u0019\u000b";
        objectArray[222] = "GL\u0013a\u0000\"\fKMff3XMm \u000195\b\u001bc\u0001d\u0005@^&\u000675";
        objectArray[223] = "RI\u0002\"\u0019u\u001cA\u0003|h\"\rA_.?|T\u0017\u0004BV)ULJ{\u0018!T\u0012";
        objectArray[224] = "#\u001a\u0000kpgv\u0016J<\u001ayr\n\u001b1vK&NAh\"\u001ct\u001f\u0011gjd}\f\u0004i\u001a";
        objectArray[225] = ">\u001f\u0014\u0015\"\n7F\u001dZ\u001f\r4\u0013HIHZjD\u0010%s\u001e>A\u001d\u001bm\u001b>\u001e";
        objectArray[226] = "A)I\f\u0005j\u0005,X\u0019R\u0011\u0003/V-\rx\u001c\u000bL\u000e2x\u0004\"*[\u0006j\u00119\u0010\u0002\u0001a\u001a.*\fSc\u001f;\u0011\u0000Tm\u0002B";
        objectArray[227] = "\u0003E\u001eK\u001at\u000b\u0001\u001f]yB7r~U\u0000e\u001d_\u000f]Dd\u000b";
        objectArray[228] = "'\u0014\u0017\u0017\tYc\u0011\u0006\u0002^\"q\u0012\b6\u0001Kz\u007fM\u0015\u001dKeE\u0014\u0012\u0016@r\u007f";
        objectArray[229] = "WeI\u001ag&J4V\u0012\u0002<K\"l\u0015f @^Y\u0015hl]&P\u0006}b-";
        objectArray[230] = "{v5u\u0003\u0018|n8d?\u0010?D?`C\u0000D3$eT\u0003{xawBq";
        objectArray[231] = "8\u0002Et|(9L\\.\u0011U\u00154h\u0013\u0011e:\u001b\u0018\"!dt\u0002B";
        objectArray[232] = "DQ\u0002f\u0017\\\rC\u0001V\u0094-\u0002L\u0017*\u0002\\AM\u0005l";
        objectArray[233] = "ML m6cJJwd?\u0012\u0011\u0018fo1~#H&4f\u0012\u001f\u001cp>&j\u0016\u000fe0V,\u0011Lz~ob\u0019M$\u000f";
        objectArray[234] = "2Ci\u001aaowUrW\u001eC\f`^'fo:\u0013fJ#y!^";
        objectArray[235] = "Q\u0005\tP\u001c\u000eO\\\u000eo\u0016\bZ\u000e`\u0004\u0004\u0003\u0019\u0013\u0018\r\u0017\u0016\u0017c";
        objectArray[236] = "\u001fNI\u000f\t;_V\f\u0016c%\rC\u0015\u0006\u001f2\u001ab\u0015\u0010\u00073`\u0016\u001e\u0002S0\u0010EJLZ_]\u0011\rG_=\u0012\u0015\u0018\u0016c/P@\u0011\u0014\u000f-\u0018V\u001e}\rf\u0012K\rF\u0001a\u001cVt";
        objectArray[237] = "u\u0018\t\u0018TWsHI\u0018Q<#\u001aO0D])\u001eI\u0019tU6\u0016O\u000fXQLN\u0003ROE*F\u000b\fD_L";
        objectArray[238] = "\u001cm+5B)U\u007f(\u0005\u0125X\u001bq+8P#N}ao:cD `:\u0000?I'7\u0005";
        objectArray[239] = "4*+BDo*:)\u000b5{9)0\u001eSl\u00182/\u001epq 7+\b5i!.s\u0015Ub\"8ps";
        objectArray[240] = "II[\u0019'a\u0000[X)\u00b0\u0010\u000b_I\u0016.w\u0015\u0006N";
        objectArray[241] = "E]Knm+]\u001bNpVO{bwW\u0010X&EHn.,\u001a]\u000ek0";
        objectArray[242] = "\u001eTHt\u0015CBYO#*\u0143%\u000e\u001a#X\u0003@\u0006\u00185QG%YL6M\u0000\u001eUK8Py";
        objectArray[243] = "\u0012\u0013\u0014\u0015\u0006mN\u001e\u0013B9\u0268)LE^\u0004=R\u0019I\u0014S";
        objectArray[244] = "O>,\u0018-\u001dF~>\u001b@\b>;x\u001az\u0018\\t|\u000f+$\u0003;<Y|FL?)\b@";
        objectArray[245] = "\\6!~`,Us{nxG\u0000a>lm+23|6;G\\5xnj6[3/gcG";
        objectArray[246] = "lA XA;8\u0015r\u001f<\":A:\u001a@$\u001cJ\u000b\rG$;XB]V6mK2\u000e\u0002xd$s\u001aYu:\u0019<YC%]\u001e(\u0018\f&-M|V\u0005I";
        objectArray[247] = "^^\bj\u001cu\u0017L\u000bZ\u0408\u0004YB\bg\u000e\u007f\fNB0";
        objectArray[248] = "a_q'\u000b\u0016\"P&m\u0013o=W0=\u001d\u0003\u000f\u0003sbEPX\u0006 &G\u0005#S,l\u0010o";
        objectArray[249] = "\u0016mLOJ;_\u007fO\u007f\u024fJUe\t\u0018\b&\u0014}\nD";
        objectArray[250] = "NWWqzq\u0011V\u0012`\u001b~J5\u0004{#+\u001c\\\r\"*d";
        Object[] objectArray2 = objectArray;
        objectArray[251] = "\"k\u0001]fLky\u0002m\u01ca=\"xG]!\u0007~u@\n";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoSorter.C(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoSorter.m[n] = clazz = Class.forName(AutoSorter.n[n]);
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
        Field field = AutoSorter.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoSorter.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoSorter.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = AutoSorter.n[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoSorter.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoSorter.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoSorter.o(clazz3, string2, clazz2)) != null) {
                    AutoSorter.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoSorter.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoSorter.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoSorter.D(236678213189413L, 0L);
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
        Method method = AutoSorter.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoSorter.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoSorter.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = AutoSorter.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = AutoSorter.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoSorter.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoSorter.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoSorter.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoSorter.D(236678213189413L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoSorter.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoSorter.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoSorter.D(236678213189413L, 0L);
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
            if (c == 'F' || c == '\u00c0' || c == 'p' || c == '\u00fd') {
                field = AutoSorter.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoSorter.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoSorter.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite m(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoSorter" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoSorter.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoSorter.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoSorter.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle3() {
        try {
            return MethodHandles.lookup().findStatic(AutoSorter.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
    static <T> T m(Object... args) { return null; }
}

