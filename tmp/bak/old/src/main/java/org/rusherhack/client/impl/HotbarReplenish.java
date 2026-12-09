/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2653;
import net.minecraft.class_465;
import net.minecraft.class_490;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.RusherhackImpl5;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$160;
import org.rusherhack.client.impl.Rusherhack$180;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class HotbarReplenish
extends ToggleableModule {
    private final EnumSetting<Rusherhack$180> field566;
    private final ListSetting<class_1792> field340;
    private final WeakHashMap<Integer, Long> field230;
    private final Queue<Runnable> field482;
    private final BooleanSetting string139;
    private final Timer field374;
    private final BooleanSetting field64;
    private final NumberSetting<Integer> invoke84;
    private final BooleanSetting string89;
    private final NumberSetting<Integer> field75;
    private final ListSetting<class_1792> field255;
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

    public HotbarReplenish() {
        super("HotbarReplenish", RenderImpl7.field245("Automatically replenishes items in your hotbar"), ModuleCategory.COMBAT);
        block19: {
            Rusherhack$160 c_F7B658;
            Iterator iterator;
            Iterator iterator2;
            int[] nArray;
            HotbarReplenish module_BE0AEA;
            long l;
            block17: {
                RusherhackImpl5 c_238D57;
                block18: {
                    boolean bl;
                    RusherhackImpl5 c_238D572;
                    block15: {
                        block16: {
                            l = a ^ 0x70F3E59A64A6L;
                            module_BE0AEA = iterator2;
                            long unused0 = 0x5F4290E41CE8BFD6L ^ l;
                            long unused1 = 0x504FEDD352E5E09AL ^ l;
                            HotbarReplenish module_BE0AEA2 = module_BE0AEA;
                            long unused2 = 0x6237D82C3E9E8319L ^ l;
                            module_BE0AEA.field566 = new EnumSetting<Rusherhack$180>("Mode", Rusherhack$180.WHITELIST);
                            HotbarReplenish module_BE0AEA3 = module_BE0AEA;
                            long unused3 = 0x19C87068E24130E9L ^ l;
                            class_1792[] class_1792Array = new class_1792[8];
                            class_1792Array[5 >> 3] = HotbarReplenish.e("\u00cc", (long)-8119900427122725511L, (long)l);
                            class_1792Array[4 ^ 5] = HotbarReplenish.e("\u00cc", (long)-8119783038840406433L, (long)l);
                            class_1792Array[2] = HotbarReplenish.e("\u00cc", (long)-8116753802688228639L, (long)l);
                            class_1792Array[3] = HotbarReplenish.e("\u00cc", (long)-8117668616362073512L, (long)l);
                            class_1792Array[4] = HotbarReplenish.e("\u00cc", (long)-8117408463758175435L, (long)l);
                            class_1792Array[5] = HotbarReplenish.e("\u00cc", (long)-8117811664311069388L, (long)l);
                            class_1792Array[6] = HotbarReplenish.e("V", (Object)HotbarReplenish.e("\u00cc", (long)-8117581157230123786L, (long)l), (long)-8118381741619720240L, (long)l);
                            class_1792Array[7] = HotbarReplenish.e("V", (Object)HotbarReplenish.e("\u00cc", (long)-8113450158433273434L, (long)l), (long)-8118381741619720240L, (long)l);
                            module_BE0AEA2.field340 = new ItemListSetting(RenderImpl7.field245("Hxvdz|vck"), class_1792Array).setVisibility(() -> {
                                long l = a ^ 0x2E29CDA69754L;
                                return ((Rusherhack$180)((Object)((Object)this.field566.getValue()))).equals((Object)Rusherhack$180.WHITELIST);
                            });
                            HotbarReplenish module_BE0AEA4 = module_BE0AEA;
                            long unused4 = 0x2B8DD4B05F9908CCL ^ l;
                            module_BE0AEA4.field255 = new ItemListSetting("Blacklist", new class_1792[2 & 5]).setVisibility(() -> {
                                long l = a ^ 0x6670BDBE34BCL;
                                return ((Rusherhack$180)((Object)((Object)this.field566.getValue()))).equals((Object)Rusherhack$180.BLACKLIST);
                            });
                            nArray = AutoTotem.field156();
                            HotbarReplenish module_BE0AEA5 = module_BE0AEA;
                            HotbarReplenish module_BE0AEA6 = module_BE0AEA;
                            long unused5 = 0x5FC2ED814E466CA4L ^ l;
                            module_BE0AEA6.string89 = new BooleanSetting(RenderImpl7.field245("Hxv|zY{|z"), (3 ^ 3) != 0);
                            HotbarReplenish module_BE0AEA7 = module_BE0AEA;
                            long unused6 = 0x75E8B7924597E2EEL ^ l;
                            module_BE0AEA5.field64 = new BooleanSetting("Inventory", (3 & 4) != 0);
                            HotbarReplenish module_BE0AEA8 = module_BE0AEA;
                            long unused7 = 0x79C5889813994B44L ^ l;
                            module_BE0AEA7.string139 = new BooleanSetting(RenderImpl7.field245("Pvyx~~{"), 3 >> 2);
                            HotbarReplenish module_BE0AEA9 = module_BE0AEA;
                            long unused8 = 0x40708EC25952B3F3L ^ l;
                            module_BE0AEA5.invoke84 = new NumberSetting<Integer>("Threshold", (int)12, 5 >> 2, (int)63);
                            HotbarReplenish module_BE0AEA10 = module_BE0AEA;
                            long unused9 = 0x14FD9C653F438B36L ^ l;
                            module_BE0AEA5.field75 = new NumberSetting<Integer>(RenderImpl7.field245("[usqf"), 5 >> 2, 3 >> 2, (int)20);
                            HotbarReplenish module_BE0AEA11 = module_BE0AEA;
                            module_BE0AEA5.field482 = new ConcurrentLinkedQueue<Runnable>();
                            HotbarReplenish module_BE0AEA12 = module_BE0AEA;
                            module_BE0AEA.field230 = new WeakHashMap();
                            HotbarReplenish module_BE0AEA13 = module_BE0AEA;
                            module_BE0AEA.field374 = new Timer();
                            Setting[] settingArray = new Setting[8];
                            settingArray[3 & 4] = module_BE0AEA.field566;
                            settingArray[2 ^ 3] = module_BE0AEA.field255;
                            settingArray[2] = module_BE0AEA.field340;
                            settingArray[3] = module_BE0AEA.string89;
                            settingArray[4] = module_BE0AEA.field64;
                            settingArray[5] = module_BE0AEA.string139;
                            settingArray[6] = module_BE0AEA.invoke84;
                            settingArray[7] = module_BE0AEA.field75;
                            HotbarReplenish.e("V", (Object)module_BE0AEA, (Object)settingArray, (long)-8116133526827943540L, (long)l);
                            long unused10 = 0xA747980764EEEF7L ^ l;
                            long unused11 = 0x680D7ED6650E841L ^ l;
                            RusherhackImpl5 c_238D573 = new RusherhackImpl5("hotbarreplenish", RenderImpl7.field245("vdz}l"));
                            long unused12 = 0x45333EDD582D62C5L ^ l;
                            long unused13 = 0x331ADFA23A8E00FDL ^ l;
                            c_238D572 = new RusherhackImpl5("hotbarreplenish", RenderImpl7.field245("}|~st|vck"));
                            try {
                                bl = ((File)((Object)HotbarReplenish.e("V", (Object)c_238D573, (long)-8117345333620297959L, (long)l))).exists();
                                if (nArray != null) break block15;
                                if (!bl) break block16;
                            }
                            catch (class_151 class_1512) {
                                throw HotbarReplenish.a(class_1512);
                            }
                            RusherhackImpl5 c_238D574 = c_238D573;
                            HotbarReplenish.e("V", (Object)c_238D574, (Object)c_238D574, (long)-8117918556299517106L, (long)l);
                            iterator2 = HotbarReplenish.e("V", (Object)c_238D574, (long)-8113606602448939653L, (long)l).iterator();
                            iterator = iterator2;
                            while (true) {
                                if (!iterator.hasNext()) break;
                                c_F7B658 = (Rusherhack$160)iterator2.next();
                                try {
                                    iterator = iterator2;
                                    module_BE0AEA.field340.add((class_1792)((Object)HotbarReplenish.e("V", (Object)c_F7B658, (long)-8116079474648487987L, (long)l)));
                                    if (nArray == null) {
                                        continue;
                                    }
                                    break block17;
                                }
                                catch (class_151 class_1513) {
                                    throw HotbarReplenish.a(class_1513);
                                }
                            }
                            HotbarReplenish.e("V", (Object)HotbarReplenish.e("V", (Object)HotbarReplenish.e("V", (Object)field479.field381, (long)-8116411205410696543L, (long)l), (long)-8121780504574692844L, (long)l), module_BE0AEA.field340, (long)-8117499831367110307L, (long)l);
                        }
                        try {
                            c_238D57 = c_238D572;
                            if (nArray != null) break block18;
                            bl = ((File)((Object)HotbarReplenish.e("V", (Object)c_238D57, (long)-8117345333620297959L, (long)l))).exists();
                        }
                        catch (class_151 class_1514) {
                            throw HotbarReplenish.a(class_1514);
                        }
                    }
                    try {
                        if (bl) {
                            RusherhackImpl5 c_238D575 = c_238D572;
                            c_238D57 = c_238D575;
                            HotbarReplenish.e("V", (Object)c_238D575, (Object)c_238D575, (long)-8117918556299517106L, (long)l);
                        }
                        break block19;
                    }
                    catch (class_151 class_1515) {
                        throw HotbarReplenish.a(class_1515);
                    }
                }
                iterator = HotbarReplenish.e("V", (Object)c_238D57, (long)-8113606602448939653L, (long)l).iterator();
            }
            iterator2 = iterator;
            Iterator iterator3 = iterator2;
            while (true) {
                if (!iterator3.hasNext()) break;
                c_F7B658 = (Rusherhack$160)iterator2.next();
                try {
                    if (nArray == null) {
                        iterator3 = iterator2;
                        module_BE0AEA.field255.add((class_1792)((Object)HotbarReplenish.e("V", (Object)c_F7B658, (long)-8116079474648487987L, (long)l)));
                        continue;
                    }
                    break block19;
                }
                catch (class_151 class_1516) {
                    throw HotbarReplenish.a(class_1516);
                }
            }
            HotbarReplenish.e("V", (Object)HotbarReplenish.e("V", (Object)HotbarReplenish.e("V", (Object)field479.field381, (long)-8116411205410696543L, (long)l), (long)-8121780504574692844L, (long)l), module_BE0AEA.field255, (long)-8117499831367110307L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field401(EventPacket$Receive eventPacket$Receive) {
        int n;
        HotbarReplenish module_BE0AEA;
        block14: {
            Integer n2;
            WeakHashMap<Integer, Long> weakHashMap;
            int[] nArray;
            block13: {
                Object object;
                block12: {
                    long l = a ^ 0x692F149709FBL;
                    nArray = AutoTotem.field156();
                    module_BE0AEA = this;
                    object = this = eventPacket$Receive.getPacket();
                    try {
                        try {
                            if (nArray != null) break block12;
                            if (!(object instanceof class_2653)) return;
                        }
                        catch (class_151 class_1512) {
                            throw HotbarReplenish.a(class_1512);
                        }
                        object = this;
                    }
                    catch (class_151 class_1513) {
                        throw HotbarReplenish.a(class_1513);
                    }
                }
                class_2653 class_26532 = (class_2653)object;
                n = class_26532.method_11450();
                try {
                    try {
                        weakHashMap = module_BE0AEA.field230;
                        n2 = n;
                        if (nArray != null) break block13;
                        if (!weakHashMap.containsKey(n2)) return;
                    }
                    catch (class_151 class_1514) {
                        throw HotbarReplenish.a(class_1514);
                    }
                    weakHashMap = module_BE0AEA.field230;
                    n2 = n;
                }
                catch (class_151 class_1515) {
                    throw HotbarReplenish.a(class_1515);
                }
            }
            long l = weakHashMap.get(n2);
            try {
                try {
                    if (nArray != null) return;
                    if (System.currentTimeMillis() - l > j) break block14;
                }
                catch (class_151 class_1516) {
                    throw HotbarReplenish.a(class_1516);
                }
                eventPacket$Receive.setCancelled(3 >> 1);
                return;
            }
            catch (class_151 class_1517) {
                throw HotbarReplenish.a(class_1517);
            }
        }
        module_BE0AEA.field230.remove(n);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field426(EventUpdate object) {
        int n;
        Object object2;
        int n2;
        int n3;
        int n4;
        int[] nArray;
        block132: {
            int n5;
            long l;
            block127: {
                block131: {
                    int n6;
                    int n7;
                    int n8;
                    int[] nArray2;
                    int n9;
                    Object object3;
                    block107: {
                        block108: {
                            block106: {
                                block105: {
                                    int n10;
                                    int n11;
                                    block103: {
                                        block104: {
                                            block101: {
                                                block102: {
                                                    block99: {
                                                        l = a ^ 0x4381639D7203L;
                                                        nArray = AutoTotem.field156();
                                                        HotbarReplenish module_BE0AEA = object4;
                                                        Object object4 = object;
                                                        object = module_BE0AEA;
                                                        try {
                                                            block100: {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            n11 = Globals.mc.field_1755 instanceof class_465;
                                                                            if (nArray != null) break block99;
                                                                            if (n11 == 0) break block100;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw HotbarReplenish.a(class_1512);
                                                                        }
                                                                        n11 = ((Boolean)((HotbarReplenish)object).field64.getValue()).booleanValue() ? 1 : 0;
                                                                        if (nArray != null) break block99;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw HotbarReplenish.a(class_1513);
                                                                    }
                                                                    if (n11 == 0) return;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw HotbarReplenish.a(class_1514);
                                                                }
                                                            }
                                                            n11 = ((Boolean)((HotbarReplenish)object).field64.getValue()).booleanValue() ? 1 : 0;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw HotbarReplenish.a(class_1515);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (nArray != null) break block101;
                                                                        if (n11 == 0) break block102;
                                                                    }
                                                                    catch (class_151 class_1516) {
                                                                        throw HotbarReplenish.a(class_1516);
                                                                    }
                                                                    n11 = Globals.mc.field_1755 instanceof class_490;
                                                                    if (nArray != null) break block101;
                                                                }
                                                                catch (class_151 class_1517) {
                                                                    throw HotbarReplenish.a(class_1517);
                                                                }
                                                                if (n11 != 0) break block102;
                                                            }
                                                            catch (class_151 class_1518) {
                                                                throw HotbarReplenish.a(class_1518);
                                                            }
                                                            n11 = Globals.mc.field_1755 instanceof class_465;
                                                            if (nArray != null) break block101;
                                                        }
                                                        catch (class_151 class_1519) {
                                                            throw HotbarReplenish.a(class_1519);
                                                        }
                                                        if (n11 != 0) {
                                                            return;
                                                        }
                                                    }
                                                    catch (class_151 class_15110) {
                                                        throw HotbarReplenish.a(class_15110);
                                                    }
                                                }
                                                n11 = ((HotbarReplenish)object).field482.isEmpty() ? 1 : 0;
                                            }
                                            try {
                                                try {
                                                    if (nArray != null) break block103;
                                                    if (n11 != 0) break block104;
                                                }
                                                catch (class_151 class_15111) {
                                                    throw HotbarReplenish.a(class_15111);
                                                }
                                                n11 = 2 ^ 3;
                                                break block103;
                                            }
                                            catch (class_151 class_15112) {
                                                throw HotbarReplenish.a(class_15112);
                                            }
                                        }
                                        n11 = 0;
                                    }
                                    int n12 = n10 = n11;
                                    while (true) {
                                        try {
                                            try {
                                                try {
                                                    if (n12 == 0) break;
                                                    Object object3 = object;
                                                    object3 = ((HotbarReplenish)object3).field374.ticksPassed((Integer)((HotbarReplenish)object3).field75.getValue());
                                                    if (nArray != null) break block105;
                                                }
                                                catch (class_151 class_15113) {
                                                    throw HotbarReplenish.a(class_15113);
                                                }
                                                if (nArray != null) break block105;
                                            }
                                            catch (class_151 class_15114) {
                                                throw HotbarReplenish.a(class_15114);
                                            }
                                            if (object3 == 0) break;
                                        }
                                        catch (class_151 class_15115) {
                                            throw HotbarReplenish.a(class_15115);
                                        }
                                        Runnable runnable = ((HotbarReplenish)object).field482.poll();
                                        try {
                                            if (runnable == null) break;
                                            n12 = n10;
                                            runnable.run();
                                            ((HotbarReplenish)object).field374.reset();
                                        }
                                        catch (class_151 class_15116) {
                                            throw HotbarReplenish.a(class_15116);
                                        }
                                    }
                                    object3 = n10;
                                }
                                try {
                                    if (nArray != null) break block106;
                                    if (object3 != 0) {
                                        return;
                                    }
                                }
                                catch (class_151 class_15117) {
                                    throw HotbarReplenish.a(class_15117);
                                }
                                object3 = (Boolean)((HotbarReplenish)object).string89.getValue();
                            }
                            try {
                                try {
                                    try {
                                        if (nArray != null) break block107;
                                        if (object3 == 0) break block108;
                                    }
                                    catch (class_151 class_15118) {
                                        throw HotbarReplenish.a(class_15118);
                                    }
                                    object3 = PlayerUtils.getInput().hasHorizontalInput();
                                    if (nArray != null) break block107;
                                }
                                catch (class_151 class_15119) {
                                    throw HotbarReplenish.a(class_15119);
                                }
                                if (object3 != 0) {
                                    return;
                                }
                            }
                            catch (class_151 class_15120) {
                                throw HotbarReplenish.a(class_15120);
                            }
                        }
                        object3 = 36;
                    }
                    int n13 = n9 = object3;
                    while (true) {
                        block113: {
                            int n14;
                            block126: {
                                block124: {
                                    int n15;
                                    block125: {
                                        int n16;
                                        block122: {
                                            boolean bl;
                                            block123: {
                                                block120: {
                                                    class_1799 class_17992;
                                                    block121: {
                                                        block114: {
                                                            Object object6;
                                                            block111: {
                                                                CallSite callSite;
                                                                block110: {
                                                                    block109: {
                                                                        try {
                                                                            try {
                                                                                if (!((Boolean)((HotbarReplenish)object).string139.getValue()).booleanValue()) break block109;
                                                                                callSite = 45;
                                                                                if (nArray == null) {
                                                                                    // empty if block
                                                                                }
                                                                                break block110;
                                                                            }
                                                                            catch (class_151 class_15121) {
                                                                                throw HotbarReplenish.a(class_15121);
                                                                            }
                                                                        }
                                                                        catch (class_151 class_15122) {
                                                                            throw HotbarReplenish.a(class_15122);
                                                                        }
                                                                    }
                                                                    callSite = 44;
                                                                }
                                                                if (n13 > callSite) return;
                                                                class_17992 = Globals.mc.field_1724.field_7498.method_7611(n9).method_7677();
                                                                try {
                                                                    block112: {
                                                                        try {
                                                                            try {
                                                                                object6 = ((HotbarReplenish)object).field558(class_17992);
                                                                                if (nArray != null) break block111;
                                                                                if (object6 != 0) break block112;
                                                                            }
                                                                            catch (class_151 class_15123) {
                                                                                throw HotbarReplenish.a(class_15123);
                                                                            }
                                                                            if (nArray == null) break block113;
                                                                        }
                                                                        catch (class_151 class_15124) {
                                                                            throw HotbarReplenish.a(class_15124);
                                                                        }
                                                                    }
                                                                    object6 = 27;
                                                                }
                                                                catch (class_151 class_15125) {
                                                                    throw HotbarReplenish.a(class_15125);
                                                                }
                                                            }
                                                            nArray2 = new int[object6];
                                                            n4 = -1;
                                                            n8 = 3 >> 2;
                                                            reference v32 = 9;
                                                            while (v32 <= 35) {
                                                                reference var6_10;
                                                                block115: {
                                                                    int n17;
                                                                    block118: {
                                                                        int n18;
                                                                        block119: {
                                                                            Object object7;
                                                                            Object object8;
                                                                            block116: {
                                                                                class_1799 class_17993 = Globals.mc.field_1724.field_7498.method_7611((int)var6_10).method_7677();
                                                                                try {
                                                                                    try {
                                                                                        n16 = class_1799.method_31577(class_17992, class_17993) ? 1 : 0;
                                                                                        if (nArray != null) break block114;
                                                                                        if (nArray != null) continue;
                                                                                    }
                                                                                    catch (class_151 class_15126) {
                                                                                        throw HotbarReplenish.a(class_15126);
                                                                                    }
                                                                                    if (n16 == 0) break block115;
                                                                                }
                                                                                catch (class_151 class_15127) {
                                                                                    throw HotbarReplenish.a(class_15127);
                                                                                }
                                                                                n3 = class_17993.method_7947();
                                                                                try {
                                                                                    block117: {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    nArray2[var6_10 - 9] = n3;
                                                                                                    Object object7 = n4;
                                                                                                    object7 = -1;
                                                                                                    if (nArray != null) break block116;
                                                                                                    if (object8 == object7) break block117;
                                                                                                }
                                                                                                catch (class_151 class_15128) {
                                                                                                    throw HotbarReplenish.a(class_15128);
                                                                                                }
                                                                                                int n18 = n3;
                                                                                                n18 = nArray2[n4];
                                                                                                if (nArray != null) break block118;
                                                                                            }
                                                                                            catch (class_151 class_15129) {
                                                                                                throw HotbarReplenish.a(class_15129);
                                                                                            }
                                                                                            if (n17 >= n18) break block119;
                                                                                        }
                                                                                        catch (class_151 class_15130) {
                                                                                            throw HotbarReplenish.a(class_15130);
                                                                                        }
                                                                                    }
                                                                                    Object object7 = var6_10;
                                                                                    object7 = 9;
                                                                                }
                                                                                catch (class_151 class_15131) {
                                                                                    throw HotbarReplenish.a(class_15131);
                                                                                }
                                                                            }
                                                                            n4 = object8 - object7;
                                                                        }
                                                                        int n17 = 1;
                                                                        n17 = 1;
                                                                    }
                                                                    n8 = n17;
                                                                }
                                                                v32 = ++var6_10;
                                                            }
                                                            n16 = n8;
                                                        }
                                                        try {
                                                            try {
                                                                if (nArray != null) break block120;
                                                                if (n16 != 0) break block121;
                                                            }
                                                            catch (class_151 class_15132) {
                                                                throw HotbarReplenish.a(class_15132);
                                                            }
                                                            if (nArray == null) break block113;
                                                        }
                                                        catch (class_151 class_15133) {
                                                            throw HotbarReplenish.a(class_15133);
                                                        }
                                                    }
                                                    n15 = class_17992.method_7914() - class_17992.method_7947();
                                                    n16 = nArray2[n4];
                                                }
                                                try {
                                                    try {
                                                        bl = n15;
                                                        if (nArray != null) break block122;
                                                        if (n16 <= bl) break block123;
                                                    }
                                                    catch (class_151 class_15134) {
                                                        throw HotbarReplenish.a(class_15134);
                                                    }
                                                    n16 = 5 >> 2;
                                                    break block122;
                                                }
                                                catch (class_151 class_15135) {
                                                    throw HotbarReplenish.a(class_15135);
                                                }
                                            }
                                            n16 = 0;
                                            bl = true;
                                        }
                                        n2 = n16;
                                        n3 = n9;
                                        n5 = n4;
                                        try {
                                            try {
                                                Object object9 = object;
                                                ((HotbarReplenish)object9).field230.put(n9, System.currentTimeMillis());
                                                ((HotbarReplenish)object9).field482.add(() -> {
                                                    long l = a ^ 0x254196173244L;
                                                    InventoryUtils.clickSlot(n5 + 9, (2 & 5) != 0);
                                                });
                                                ((HotbarReplenish)object).field482.add(() -> {
                                                    long l = a ^ 0x133B6B6AD319L;
                                                    InventoryUtils.clickSlot(n3, (2 & 5) != 0);
                                                });
                                                n14 = n2;
                                                if (nArray != null) break block124;
                                                if (n14 == 0) break block125;
                                            }
                                            catch (class_151 class_15136) {
                                                throw HotbarReplenish.a(class_15136);
                                            }
                                            ((HotbarReplenish)object).field482.add(() -> {
                                                long l = a ^ 0x7AF621C9E4B7L;
                                                InventoryUtils.clickSlot(n5 + 9, (3 ^ 3) != 0);
                                            });
                                        }
                                        catch (class_151 class_15137) {
                                            throw HotbarReplenish.a(class_15137);
                                        }
                                    }
                                    n14 = n7 = n15 - nArray2[n4];
                                    nArray2[n4] = 3 & 4;
                                }
                                try {
                                    if (nArray != null) break block126;
                                    if (n14 <= 0) {
                                        return;
                                    }
                                }
                                catch (class_151 class_15138) {
                                    throw HotbarReplenish.a(class_15138);
                                }
                                n5 = -1;
                                n14 = 2 & 5;
                            }
                            n6 = n4 = n14;
                            break;
                        }
                        n13 = ++n9;
                    }
                    while (n6 < nArray2.length) {
                        block128: {
                            int n19;
                            block129: {
                                int n20;
                                block130: {
                                    n6 = nArray2[n4];
                                    try {
                                        try {
                                            if (nArray != null) continue;
                                            object2 = n7;
                                            if (nArray != null) break block127;
                                        }
                                        catch (class_151 class_15139) {
                                            throw HotbarReplenish.a(class_15139);
                                        }
                                        if (n6 < object2) break block128;
                                    }
                                    catch (class_151 class_15140) {
                                        throw HotbarReplenish.a(class_15140);
                                    }
                                    n5 = n4;
                                    try {
                                        try {
                                            int n20 = n8;
                                            n20 = n7;
                                            if (nArray != null) break block129;
                                            if (n19 <= n20) break block130;
                                        }
                                        catch (class_151 class_15141) {
                                            throw HotbarReplenish.a(class_15141);
                                        }
                                        n19 = 4 ^ 5;
                                        break block129;
                                    }
                                    catch (class_151 class_15142) {
                                        throw HotbarReplenish.a(class_15142);
                                    }
                                }
                                int n20 = 0;
                                n20 = 1;
                            }
                            n2 = n19;
                            n = n5;
                            break block131;
                        }
                        n6 = ++n4;
                    }
                    n = n5;
                }
                object2 = -1;
            }
            try {
                try {
                    if (nArray != null) break block132;
                    if (n == object2) return;
                }
                catch (class_151 class_15143) {
                    throw HotbarReplenish.a(class_15143);
                }
                n = n5;
                object2 = 9;
            }
            catch (class_151 class_15144) {
                throw HotbarReplenish.a(class_15144);
            }
        }
        n4 = n + object2;
        try {
            int n21;
            try {
                ((HotbarReplenish)object).field482.add(() -> {
                    long l = a ^ 0x3D91AD86267EL;
                    InventoryUtils.clickSlot(n4, (2 & 5) != 0);
                });
                ((HotbarReplenish)object).field482.add(() -> {
                    long l = a ^ 0x6576209E1E0AL;
                    InventoryUtils.clickSlot(n3, 5 >> 3);
                });
                n21 = n2;
                if (nArray != null) return;
                if (n21 == 0) return;
            }
            catch (class_151 class_15145) {
                throw HotbarReplenish.a(class_15145);
            }
            n21 = ((HotbarReplenish)object).field482.add(() -> {
                long l = a ^ 0x46635789CF54L;
                InventoryUtils.clickSlot(n4, 5 >> 3);
            }) ? 1 : 0;
            return;
        }
        catch (class_151 class_15146) {
            throw HotbarReplenish.a(class_15146);
        }
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x1A250EA8CB88L;
        return String.valueOf(this.field75.getValue());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean field558(class_1799 object) {
        int n;
        int[] nArray;
        block42: {
            int n2;
            block43: {
                class_1792 class_17922;
                block40: {
                    block36: {
                        block37: {
                            int n3;
                            block38: {
                                int n4;
                                block39: {
                                    Object object2;
                                    block34: {
                                        block35: {
                                            long l = a ^ 0x39AFBBB1AC34L;
                                            nArray = AutoTotem.field156();
                                            HotbarReplenish module_BE0AEA = object3;
                                            Object object3 = object;
                                            object = module_BE0AEA;
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            boolean bl = ((class_1799)object3).method_7960();
                                                            if (nArray != null) return bl;
                                                            if (bl) return false;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw HotbarReplenish.a(class_1512);
                                                        }
                                                        object2 = object3;
                                                        if (nArray != null) break block34;
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw HotbarReplenish.a(class_1513);
                                                    }
                                                    if (((class_1799)object2).method_7947() <= (Integer)((HotbarReplenish)object).invoke84.getValue()) break block35;
                                                    return false;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw HotbarReplenish.a(class_1514);
                                                }
                                            }
                                            catch (class_151 class_1515) {
                                                throw HotbarReplenish.a(class_1515);
                                            }
                                        }
                                        object2 = object3;
                                    }
                                    class_17922 = ((class_1799)object2).method_7909();
                                    n2 = 4 ^ 5;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    n = ((class_1799)object2).method_7914();
                                                    if (nArray != null) break block36;
                                                    if (n >= (Integer)((HotbarReplenish)object).invoke84.getValue()) break block37;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw HotbarReplenish.a(class_1516);
                                                }
                                                n3 = ((class_1799)object3).method_7947();
                                                n4 = ((class_1799)object3).method_7914();
                                                if (nArray != null) break block38;
                                            }
                                            catch (class_151 class_1517) {
                                                throw HotbarReplenish.a(class_1517);
                                            }
                                            if (n3 >= n4) break block39;
                                        }
                                        catch (class_151 class_1518) {
                                            throw HotbarReplenish.a(class_1518);
                                        }
                                        n3 = 4 ^ 5;
                                        break block38;
                                    }
                                    catch (class_151 class_1519) {
                                        throw HotbarReplenish.a(class_1519);
                                    }
                                }
                                n3 = 0;
                                n4 = 1;
                            }
                            n2 = n3;
                        }
                        n = ((Rusherhack$180)((Object)((HotbarReplenish)object).field566.getValue())).equals((Object)Rusherhack$180.WHITELIST) ? 1 : 0;
                    }
                    try {
                        block41: {
                            try {
                                try {
                                    try {
                                        if (nArray != null) break block40;
                                        if (n == 0) break block41;
                                    }
                                    catch (class_151 class_15110) {
                                        throw HotbarReplenish.a(class_15110);
                                    }
                                    n = ((HotbarReplenish)object).field340.contains(class_17922) ? 1 : 0;
                                    if (nArray != null) break block42;
                                }
                                catch (class_151 class_15111) {
                                    throw HotbarReplenish.a(class_15111);
                                }
                                if (n != 0) break block43;
                            }
                            catch (class_151 class_15112) {
                                throw HotbarReplenish.a(class_15112);
                            }
                        }
                        n = ((Rusherhack$180)((Object)((HotbarReplenish)object).field566.getValue())).equals((Object)Rusherhack$180.BLACKLIST) ? 1 : 0;
                    }
                    catch (class_151 class_15113) {
                        throw HotbarReplenish.a(class_15113);
                    }
                }
                try {
                    try {
                        try {
                            if (nArray != null) return n != 0;
                            if (n == 0) return 0 != 0;
                        }
                        catch (class_151 class_15114) {
                            throw HotbarReplenish.a(class_15114);
                        }
                        n = ((HotbarReplenish)object).field255.contains(class_17922) ? 1 : 0;
                        if (nArray != null) return n != 0;
                    }
                    catch (class_151 class_15115) {
                        throw HotbarReplenish.a(class_15115);
                    }
                    if (n != 0) return 0 != 0;
                }
                catch (class_151 class_15116) {
                    throw HotbarReplenish.a(class_15116);
                }
            }
            n = n2;
        }
        try {
            try {
                if (nArray != null) return n != 0;
                if (n == 0) return 0 != 0;
                return (3 & 5) != 0;
            }
            catch (class_151 class_15117) {
                throw HotbarReplenish.a(class_15117);
            }
        }
        catch (class_151 class_15118) {
            throw HotbarReplenish.a(class_15118);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x26D6;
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
                throw new RuntimeException("org/rusherhack/client/impl/HotbarReplenish", exception);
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
            HotbarReplenish.c[n2] = HotbarReplenish.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HotbarReplenish.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/HotbarReplenish" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5156;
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
                throw new RuntimeException("org/rusherhack/client/impl/HotbarReplenish", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            HotbarReplenish.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = HotbarReplenish.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/HotbarReplenish" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (HotbarReplenish.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 39;
            case 1 -> 12;
            case 2 -> 56;
            case 3 -> 33;
            case 4 -> 63;
            case 5 -> 11;
            case 6 -> 58;
            case 7 -> 38;
            case 8 -> 36;
            case 9 -> 17;
            case 10 -> 49;
            case 11 -> 16;
            case 12 -> 45;
            case 13 -> 6;
            case 14 -> 44;
            case 15 -> 51;
            case 16 -> 40;
            case 17 -> 42;
            case 18 -> 22;
            case 19 -> 3;
            case 20 -> 18;
            case 21 -> 23;
            case 22 -> 62;
            case 23 -> 8;
            case 24 -> 10;
            case 25 -> 55;
            case 26 -> 15;
            case 27 -> 19;
            case 28 -> 53;
            case 29 -> 20;
            case 30 -> 5;
            case 31 -> 34;
            case 32 -> 2;
            case 33 -> 61;
            case 34 -> 32;
            case 35 -> 29;
            case 36 -> 4;
            case 37 -> 59;
            case 38 -> 30;
            case 39 -> 7;
            case 40 -> 60;
            case 41 -> 48;
            case 42 -> 52;
            case 43 -> 46;
            case 44 -> 54;
            case 45 -> 24;
            case 46 -> 21;
            case 47 -> 50;
            case 48 -> 25;
            case 49 -> 43;
            case 50 -> 31;
            case 51 -> 26;
            case 52 -> 1;
            case 53 -> 57;
            case 54 -> 14;
            case 55 -> 27;
            case 56 -> 35;
            case 57 -> 9;
            case 58 -> 47;
            case 59 -> 41;
            case 60 -> 28;
            case 61 -> 0;
            case 62 -> 37;
            default -> 13;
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
        HotbarReplenish.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "bOUJ\u0010J~UW\u0016\n^nV\u001c\u0007\u000eVhSFJ\u0003Od\u0013G\u0010\u000bS~\u0013{\n\u0014ZcI]\u0016\u001bjyT^\u0017";
        objectArray[1] = Integer.TYPE;
        HotbarReplenish.l[1] = "java/lang/Integer";
        objectArray[2] = Boolean.TYPE;
        HotbarReplenish.l[2] = "java/lang/Boolean";
        objectArray[3] = Void.TYPE;
        HotbarReplenish.l[3] = "java/lang/Void";
        objectArray[4] = "\u0005Sh$7}\u0019Ijx-i\tJ!i*z\u000f\u000f|o1|\u0003Oh$\u0016m\u001eUfd\"";
        objectArray[5] = "Or34w2D}\"{\u0016<Ov&!";
        objectArray[6] = "&8:SX\n:\"8\u000fB\u001e*!s\u001eF\u0016,$)SC\u00129&s\u0432";
        objectArray[7] = "N4\u000bC\rQR.\t\u001f\u0017EB-B\u000e\u0010VDh\u001f\b\u000bPH(\u000bC:JT+?\b\u000bPH(\u000b";
        objectArray[8] = "HU\"\u0013B}TO OXiDLk^\\aBI1\u0013YeWKk\u00c8";
        objectArray[9] = ")c\u001a\n\u0017[5y\u0018V\rO%zSG\n\\#?\u000eA\u0011Z/\u007f\u001a\n'A)}\u0018E\u000b}#e\tM\u000bI";
        objectArray[10] = "o\u001a\u0000;,\u0004q\u0012\u001atS\u0004`\u000e\u0013";
        objectArray[11] = "X}QW\u001bXSr@\u0018|ZFy@SG";
        objectArray[12] = "\u0013>~`9\u0005\u0013>i<5\n\tui\"5\u001f\u000e\u0004;ymU";
        objectArray[13] = "Qb\u001e\u0019;_Qb\tE7PK)\t[7ELXY\u0006f";
        objectArray[14] = "Om\u001bb\u001c\u0007Om\f>\u0010\bU&\f \u0010\u001dRWXxG";
        objectArray[15] = "~'d\u0011\r5~'sM\u0001:dlsS\u0001/c\u001d!\bRo";
        objectArray[16] = "|{s\u0012*o|{dN&`f0dP&uaA6\u000bt3";
        objectArray[17] = "1K}\u001b\u0005w-Q\u007fG\u001fc=R4V\u0018p;\u0017iP\u0003v7W}\u001b9w3[\u007fG$g*Ms[\u0010";
        objectArray[18] = "%utc\u0010'.ze,|$ xgcP";
        objectArray[19] = "c\u0001\u00143S1\u007f\u001b\u0016oI%o\u0018]~M-i\u001d\u00073H)|\u001f]\u01b0";
        objectArray[20] = "'>";
        objectArray[21] = ".VR\rq1.VEQ}>4\u001dEO}+3l\u0012\u0010+";
        objectArray[22] = "-(iGZS3 s\b#C&\"WG\u0007N\n(o";
        objectArray[23] = "L?5\u0010!/P%7L;;@&|]<(Fc'J:6Pc\u0006W>?Q";
        objectArray[24] = "4J\u0001y\\\u001f?E\u00106!\n-_\u0012u";
        objectArray[25] = Long.TYPE;
        HotbarReplenish.l[25] = "java/lang/Long";
        objectArray[26] = "Kwf?\u000b^Kwqc\u0007QQ<q}\u0007DVM#$W";
        objectArray[27] = "3-o\u0015q\u0019/7mIk\r?4&Xo\u000591|\u0015b\u001c5q}Oj\u0000/qXWb\u00159-]Oj\u0000/";
        objectArray[28] = "r\np$FMn\u0010rx\\Y~\u00139iXQx\u0016c$UHtVb~]TnVxh^]~\fd$dT|\u0001rx}Vm\rc";
        objectArray[29] = "\u0011X\u0000\u007f`A\u001aW\u00110\u001cX\u0015W\u0017|\"H";
        objectArray[30] = "t\u0002\u001bZdE\u007f\r\n\u0015\u0006Fp\u0004";
        objectArray[31] = "Fj{BL\u000bZpy\u001eV\u001fJs2\u000fR\u0017LvhB_\u000e@6[\u0000Q\u001cHto";
        objectArray[32] = "W>C\u0011\u000b\u000fW>TM\u0007\u0000MuTS\u0007\u0015J\u0004\u0005\tSU";
        objectArray[33] = "N5k\u0016 \tR/iJ:\u001dB,\"[>\u0015D)x\u00163\fHiiN7\u0012U4\"V7\bV(~S|9W\"bL\u0002\u001dB,iL";
        objectArray[34] = "`5U\b\u0017^`5BT\u001bQz~BJ\u001bD}\u000f\u0013\u0013C\u0001";
        objectArray[35] = "lRj\bc)pHhTy=`K#E~.f\u000ehPt2w\u000ey_a9-e{C\u007f(@AcEt0oAoJt";
        objectArray[36] = "H\rB\u0003t\u0013T\u0017@_n\u0007D\u0014\u000bNj\u000fB\u0011Q\u0003g\u0016NQCHg\u0012R\r@\u0003k\tC\nIH(+H\u001bPAc%F\u000b@Ji\u0014^";
        objectArray[37] = "9>\u0016$i8%$\u0014xs,5'_iw$3\"\u0005$r & _\u00f1";
        objectArray[38] = "jlo~+\u001dvvm\"1\tfu&35\u0001`p|~0\u0005ur&\u020c";
        objectArray[39] = "R?\b ~pL7\u0012o\u0019q],\u001f5?w";
        objectArray[40] = ".\u0005V\fi^2\u001fTPsJ\"\u001c\u001fAwB$\u0019E\f\u0444";
        objectArray[41] = "\u0019p\u0013\n0:\u0005j\u0011V*.\u0015iZG-=\u0013,\u0007A6;\u001fl\u0013\n\u000e&\u0005v'A6;\u001fl\u0013";
        objectArray[42] = "9Jt2fZ%Pvn|N5S=\u007fxF3Vg2u_?\u0016pszI?_=Vg@8{|rrF1Ma}`F9V";
        objectArray[43] = "1d\u000e\r\u0001N-~\fQ\u001bZ=}G@\u001cI;8\u001aF\u0001R?z\u0000Y\u0016\u0015\u0017E\fQ\u001aZ2\u007f\u0013B\u0011W;";
        objectArray[44] = "\u0011&v%wZ\r<tymN\u001d??hiF\u001b:e%lB\u000e8?\u0195";
        objectArray[45] = "b\\Q7_\u001db\\FkS\u0012x\u0017FuS\u0007\u007ff\u0014.\u000bF";
        objectArray[46] = "urm)U\u0013kzwf7\u000flg";
        objectArray[47] = "m\u000b+P\u0005rm\u000b<\f\t}w@<\u0012\thp1nFX)";
        objectArray[48] = "}5~DvCa/|\u0018lWq,7\th_w)mDeF{i\u007f\u000feBg5|DiYv2u\u000f*{}#l\u0006a";
        objectArray[49] = "A=Zv4/h\u0004Fl6sr\u0010Vo}bu\u0003P* dn\u0005\\j4/I\u0014Ap:o}J";
        objectArray[50] = "|c\u0002Ty\f|c\u0015\bu\u0003f(\u0015\u0016u\u0016aYDH ]";
        objectArray[51] = "A\u0011CxFG]\u000bA$\\SM\b\n5[@KMM8@W\\\u0005E5QA\u0000*v3RW\\\u0006J5QSL\u000fA";
        objectArray[52] = "#>6\u0017X\t#>!KT\u00069u!UT\u0013>\u0004p\u000b\u0001V";
        objectArray[53] = "r\u000b0v\u001a$n\u00112*\u00000~\u0012y;\u00048x\u0017#v\u0001<m\u0015y*\r?y\u001c%v\u0205";
        objectArray[54] = "J|G\u001b\u0010WAsVTmORt_\u001d";
        objectArray[55] = "UvhT!@Ilj\b;TYo!\u0019?\\_j{T2ES*l\u0015=SSc!9<[\\mh\u000f!TNm`\u0014";
        objectArray[56] = "\u0018\u00151\t]#\u001dZ\u0001\u0001\u001f/";
        objectArray[57] = "\u001fDR\u0003$c\u0003^P_>w\u0013]\u001bN:\u007f\u0015XA\u0003?{\u0000Z\u001b\u02ad";
        objectArray[58] = "g\u000b\fDb\n{\u0011\u000e\u0018x\u001ek\u0012E\t|\u0016m\u0017\u001fDq\u000faW\u001e\u0003>:d\u001c\u0006\u000f~\u000bJ\u0018\u0018\u000f";
        objectArray[59] = "4\u001fiE@\u001e*\u0017s\n\b\u001e0\u001dkM\u0001\u0005p<pK\u0002\u000e?\u0010LQ\u001e\u001b2\u0017zV";
        objectArray[60] = "wxL}PQsqQi;Nt|10\u0003C dKk\n^\"\u0000\r4Y\u0018}zV=D\u001a\u0019";
        objectArray[61] = "\u0012ZW\"\u0007n\u0011T\u0015?y\u007fDB\u001a*>o-\u001f[,\u0018|\u001dJ]%\u001a\u0001\u0012ZW\"\u0007n\u0011T\u0015?y";
        objectArray[62] = "\u0016q0\u0011t?\u000f&\"Q\u001b\n)\u0005\u0006 GA\u0016q0\u0011t?\u000f&\"Q";
        objectArray[63] = "s=\u0017\u0010z\u0010q$\u0006\bC\u020b\u000b>\u0004R$[a9\u001f\u001e{+";
        objectArray[64] = "I\u001f\\=\u001c^N_B-r\b\u001e\u001ex+\u0016\u001a\u001eb\u001az\u0010^\u0017\u0018As\r\\s";
        objectArray[65] = "\r6d\u0005\u00143\u0019mr],6\t/y\u0007@\u0004[m Y,jX8x\u001d\u001c?^1z`Fn\\\"v]R/\\i\u0019";
        objectArray[66] = "V`f\u0014\u0010GU,a\u001a)\u04dbjc<WGW\u000foh\u0002I";
        objectArray[67] = "M\u0007K\u0010gGN\u0016A@\u001c\u0011E\u000bv\u0017w\u001dE\u000b.\u0018\u007f\u0017BJP\u0000q\u001fHw";
        objectArray[68] = "NM\u00115 MQL\u00069E\u000f_D\u0004K8ICPSu\u007fLKPhq&\bSL\u0005*(\u0019\u0002-";
        objectArray[69] = "q\u0018\u000fGgo$\tLV\u0006:}\r\u0011Go6D\u0003\u0011WkP#\b\u0010G>(\u007f\u0005\u0019E\u0006";
        objectArray[70] = "[OS;\u0017\u001d\u001f[R,*\u0018XKD4V\u001e^&D?\u0016\u0002\u001d\u001dC`\u0014G$";
        objectArray[71] = "\u0019Y[\u007f\\\u0004\u001f\u0003\u00066<\u0014\u0007Q_+kJX\u0007\u0007GB\u001e\f_P#X\u001bW\u0003";
        objectArray[72] = "2\u000409z\u000e4X\u000f-'\r?ZT\"$\u0010T\u00003-\"\u0011dU5$ lm[j+{\u00141Vc)CV7Dn'.\r9U?F";
        objectArray[73] = "D\u0012j\n\u00030PSjAlhCS2\u001c\u0000Z\u0011\u0011mDl=I\u00100\u0019]7TC9{";
        objectArray[74] = "VRT-\u0001EHTUis\u01bb:Y\u001c+B\u0011UH@,\u0016!";
        objectArray[75] = "r\u001e\u0006< %v\u0010E`Gfx\u000fwd!vx\u0017X`+\u001d,\u0011Y`\u007fep\u001cPbG'v\u000e]l*|x\u001f\f\r";
        objectArray[76] = "L\u0013Uv\u0014\u001cO_Rx-\u030fpVD>S\u0011M\u0014LcO";
        objectArray[77] = "\u001e::U5S\\2gIY\u0005\u0002.|B8\b\u001eH<\u0013;W\u00012g\u001a&UeqbN4V\u001d-oG6n";
        objectArray[78] = "\u0004)^N|:\u0000 CZ\u00172\u0017-#\u0003/(S5YX&5QQ\u001f\u0007us\u000e+D\u000ehqjm\u001b]..\u00106\u0012@,J";
        objectArray[79] = "i\u0001\f9\u001ehv\u0004\u0002i|du\u001b\u00025\u0010V(\\Rc|\u007f|\r\u00019\u0018eyV]R";
        objectArray[80] = "$f9'qg<4';\u0013d'm,\u001czd=fC\"m=~3z{tz<\u000b";
        objectArray[81] = "5!8\u0019e+5|x\u00043E\u0229\u00189@j;=#i\u001fp;e\u00189@j;=#i\u001fp;e\u0018";
        objectArray[82] = "\u0011QF%\nd\u0016_L3feU,C \u001au.XD=\u000b<V\u0004I4\t\u0004";
        objectArray[83] = "S\u0017\u000b\u001bRp\fJ\u0012\u0000kh]E\r\u001f3}GU\u0003\bk-\u0000E\u000f\u0019[x\u0006L\rdRvYCV\u001c\u000e{PAn";
        objectArray[84] = "SqgmZ\u0007P=`cc\u046co$9d\t\u0002\u001f>{m\u001c";
        objectArray[85] = "DS\n44u\u0011BI%U4FE\r4\u0012$/\u0018\u0012<8rWD\u001f5:JDS\n44u\u0011BI%U";
        objectArray[86] = "4\u0016>5Y\r2L)hH|`\\-)D\u0007\r\u0015.7UDuI#>W|";
        objectArray[87] = "8\u0011,\u0000~c;]+\u000eG\u0508\u0004\u0011~\u000fzs{N(\u0003*";
        objectArray[88] = "L\u0017\"^bsJM\u007f\u0017\u0002cR\u001f&\nU=\tB}f|iY\u0011)\u0002fl\u0002M";
        objectArray[89] = "7l\u00019My4 \u00067t\u03f0\u000blS6Iit3\u0005:\u0019";
        objectArray[90] = "JMR*7.MCX<[6\u0012\u0019VWgv\u0017DV-<\u007f\nF2";
        objectArray[91] = ";\u0000'\u0011\no=ZzXj\u007f%\b#E=!\u007f[x)\u0014u.\u0006,M\u000epuZ";
        objectArray[92] = "5\u001ft.\u0017'6Ss .\u025e\tOo!_-yKf<K";
        objectArray[93] = "noHvg[iaB`\u000bR=3(73Yh;Rl:Dj_\u0011inVi'MdgTQ";
        objectArray[94] = "n.x\u0017%\u0019\u007fr#HB\u0018p)@N!\u001fl.-\u0015/\u000e=O";
        objectArray[95] = "\u000e)lhJ\u0012\fiwc%\u03b7um-o\\\u0010\u0018omtW";
        objectArray[96] = "2\u00047C@ii\u0003<\u0001\u0011S'8wE\u001b-:\u0003'\u001a\u0001-b8wE\u001b-:\u0003'\u001a\u0001-b8";
        objectArray[97] = "@J#6(\b\u0002B~*DNVDG)?TQY})8D;\u0001%8xW_X$)8Z;Ckr:Y\u0006\u0001c/&5";
        objectArray[98] = "^:cA\u0019P\u0002qc\u0001\u007f\rU0\u001a\u0016\u0005\fN,<\r\u0016\t}-\"\f\u0003m\u0005)?\u001cG\u0015Y$6\u001e\u007f";
        objectArray[99] = "\\L'\fS9_\u0000 \u0002j\u0152`Lu\u0003W)\u001f\u0013#\u000f\u0007";
        objectArray[100] = "\u001ab\u000b\u0005\u0013)@\u007f\u0001\u000ex*\u0012\u007fZ\u0006\u0014\u0018F:\u0006\\@OF?Q\u0000\u0005\u007f\u00139X\u0002x";
        objectArray[101] = "\u0019*\u0003pQ\u001cIu\u0019p\t'^z\u0001s\r`N\u0013Y6\u0002\u001eDi\u0002?\u001f\u001c *\\h\u001e\u0016\u001bz\u0003r\u001eN ";
        objectArray[102] = "v|M9\u00182u0J7!\u0438J}\u001e+\\?*z\u0010!J";
        objectArray[103] = "\u001d*o\u0004$P\u00177<\rF\u0004@10\u0001*6\u0016tmYya\u001d*o\u0004$P\u00177<\rFQJr2\u0004w[W!;f\u007f\u0003H h\u001e#\u000eA\"P";
        objectArray[104] = "c+\u0014\u0013o\")~\u0015\u0004\u001063y\u0010\u0007Gam.Hkyg8n\b\r}e(,";
        objectArray[105] = "3V\baP\\0\u001a\u000foi\u0123\u000f\u0003Vh\u0003Y\u007f\u0019\u0014a\u0016";
        objectArray[106] = "}b`\u0019eKz=b\\\\\u0016jp b`He98\u0018;Ax;\\";
        objectArray[107] = "i\fZ-I?kLA&&\u02f6\u0012K^?Xk)IG.@R";
        objectArray[108] = "rdT\\p-q(SRI\u027bN!E\u00147 scMI+";
        objectArray[109] = "\u000bb\u0002\u0014\u001d!\bl@\tc/Rbl\u0018\u00073Y\u001e\u000bM\b/I.^K\u0001-4";
        objectArray[110] = "UX4E\u0010'O\u001a-\u0004+\u020a+\u001d-QH>O\u0007(\n\u0014U";
        objectArray[111] = "i\u0000\r|!\u0016fVVl@Wt\u0003\u0006~<@c7\ny<L\u007f\u0003\u001c\u00051G$\u0016\u001ea}B(Sg?#Px\r\nd-A)l";
        objectArray[112] = "lM\u001dr~ao\u0001\u001a|G\u04ecPC\u0019?%baI\u0004l,\u0000i\u0011\u001bm\u007fx5\u001c\u0012oG";
        objectArray[113] = "\\\r+?\u0017\u0014V\u0010x6u@\u0001\u0016t:\u0019rS[(bu\u001cP\u0001u EIV\bw]";
        objectArray[114] = "Zf\u0004K\u0005.]9\u0006\u000e<uI\u007f~]Li =ZUQ-XaW\\S\u0015";
        objectArray[115] = "=\fI[kWwYHL\u0014Cm^MOC\u00143\u000e\u0014#ySi\u000bV[+\u0010qT";
        objectArray[116] = "S:Sv]WU`\u000e?=GM2W\"j\u0019\u0010a\bNCMF<X*YH\u001d`";
        objectArray[117] = "@\u0006\f\nW4\u0011T\u0001P4\u00149,&yp\u001f&9m\u0007W?M\u0006\u0007V\u00052\u0017";
        objectArray[118] = "h\u001eM\u0011H\b7CT\nq\u0016j\\E\u0012qVdZI\u000f\u001c\rjK\u0018n";
        objectArray[119] = "3jn\u00199cqb3\u0005U7$tT[m<q|.\u0000d!s\u0018m\u000503p`1\b91H";
        objectArray[120] = ")\rM7X2#\u0010\u001e>:ft\u0016\u00122VT&[Jd:}}\u0000\u0011>^gx[MU";
        objectArray[121] = "`n\u0005E.|f4X\fNl~f\u0001\u0011\u00192$3\\}0fuh\u000e\u0019*c.4";
        objectArray[122] = "'\u001c:>\u0000u \u0007vap\u0416^]>a@z2Uk#\bu^]d<\u001d'&\u0001i5\u001f\u001f";
        objectArray[123] = "_*\u001d1O5\bp[cN\r\bsO:HZ_*\u001fb\u001c\r\u0017tL5Fd\bqBe";
        objectArray[124] = "k\u0017=yGvoI<;QG=@}HY#?-8<J 3\\>f]}\"-";
        objectArray[125] = "gu>.iJa/cg\tZy}:z^\u0004\"+e\u0016wPrs5rmU)/";
        objectArray[126] = "&_\u0014-C\u0015,BG$!A{DK(Ms)\t\u0012s!\u001d*SJ2\u0011H,ZHO";
        objectArray[127] = "|_@Z6cq\nJPRya\u0015^O4n@\u000eAO\u0017sx\u000bEYRrbR\u001a\u001ak+{\u0015X\"";
        objectArray[128] = "v2+%\u0006.r0;gz&~`%3-w#<q_\u0013-bhy?\u0007vt0";
        objectArray[129] = "DH\u000bmT2@A\u0016y?)MV\nu^$Qs\u001bm?~\u0012ROxE%\u001bOM\u001c\u0006 O]NdZ-F_v";
        objectArray[130] = " W|r\u0001Q#\u001b{|8Y\u001c\b#`H\tf\n#dJ0}U\u007fp\u0001J\u007fU{r8";
        objectArray[131] = "Dd\u0015\fH\u0005\u0018?O\u000e\u001e<\u0223_\f\u001bNZ@;H\u000fOM}";
        objectArray[132] = "{H\u0005nU\u001eqUVg7J&SZk[xt\u001e\u000447\u0016)JW4OJ$CU\f";
        objectArray[133] = "\u0000oT<:|W5\u0012n;DW6\u00067=\u0013\u0000oWojDH1\u000583-W4\u000bh";
        objectArray[134] = "\u00147F&,g\u0017{A(\u0015\u03ba(f\u001c1j?L9A(q";
        objectArray[135] = ";`\u001eYV?j2\u0013\u000358\u007f~\u0016\rNU:;\u001dPQ/a2\u0000R5ldf\u0012QM0io\u0010i";
        objectArray[136] = "aBA\u0012ww=\u0019\u0016\r\u0016\u007fn\u0000g\u000fnm\u007f|D\u0018/ eA\u0018S/`\u0003";
        objectArray[137] = "p\\'gj\u001etU:s\u0001\u0014sA=hln\"\u001c8/e\u0014y\u0015%-\u0001R&Fcr{\t/[a\u0016";
        objectArray[138] = "p3Ti]\f!aY3>9\r\u0011i\u0014z'\u0016\f5d]\u0007}3_5\u000f\n'";
        objectArray[139] = "\u001fTM.N\u001b\u0007\u0006S2,\u0002\u0012]J&k\u0012{YIv\u0012DB\u0000P1P|\u001fTM.N\u001b\u0007\u0006S2,";
        Object[] objectArray2 = objectArray;
        objectArray[140] = "\ng\u001b\u001a7>\u0014k\\\u001eP$\u0005\u0002P\u001d09\u0011x\u001aH1.";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = HotbarReplenish.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                HotbarReplenish.k[n] = clazz = Class.forName(HotbarReplenish.l[n]);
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
        Field field = HotbarReplenish.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = HotbarReplenish.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = HotbarReplenish.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = HotbarReplenish.l[n];
            int n2 = string.indexOf(8);
            Class clazz = HotbarReplenish.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HotbarReplenish.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HotbarReplenish.o(clazz3, string2, clazz2)) != null) {
                    HotbarReplenish.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HotbarReplenish.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HotbarReplenish.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HotbarReplenish.D(407732238845715L, 0L);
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
        Method method = HotbarReplenish.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = HotbarReplenish.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = HotbarReplenish.C(l, l2);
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
                String string2 = HotbarReplenish.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = HotbarReplenish.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HotbarReplenish.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HotbarReplenish.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        HotbarReplenish.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HotbarReplenish.D(407732238845715L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HotbarReplenish.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HotbarReplenish.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HotbarReplenish.D(407732238845715L, 0L);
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
            if (c == 'y' || c == '\u00eb' || c == '\u00cc' || c == '\u00e4') {
                field = HotbarReplenish.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00eb' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = HotbarReplenish.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = HotbarReplenish.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/HotbarReplenish" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(HotbarReplenish.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HotbarReplenish.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(HotbarReplenish.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

