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
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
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
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_247;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2828;
import net.minecraft.class_2886;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.Rusherhack$14;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$181;
import org.rusherhack.client.impl.Rusherhack$185;
import org.rusherhack.client.impl.Rusherhack$266;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.LogoutSpots;
import org.rusherhack.client.impl.invoke34;
import org.rusherhack.client.impl.invoke43;
import org.rusherhack.client.impl.field330;
import org.rusherhack.client.impl.string108;
import org.rusherhack.client.impl.string134;
import org.rusherhack.core.bind.BindManagerBase;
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

public final class AutoTrap
extends ToggleableModule {
    private class_3965 field366;
    private final NumberSetting<Float> method15;
    private final BooleanSetting field310;
    private final Timer invoke128;
    private final Timer string160;
    private final NumberSetting<Integer> field307;
    private final NumberSetting<Float> field126;
    private final NumberSetting<Integer> field179;
    private final BooleanSetting invoke121;
    private final BooleanSetting method47;
    private final BooleanSetting field202;
    private final BooleanSetting field460;
    private final BooleanSetting i;
    private final BooleanSetting field196;
    private final EnumSetting<Rusherhack$181> field597;
    private int field155;
    private class_1657 invoke64;
    private final EnumSetting<Rusherhack$185> field38;
    private final BooleanSetting invoke12;
    private final NumberSetting<Float> field365;
    private final BooleanSetting field363;
    private final EnumSetting<Rusherhack$266> invoke26;
    private final NumberSetting<Float> field518;
    private class_2338 field353;
    private final ColorSetting field538;
    private SortedSet<class_2338> field613;
    private final BooleanSetting p;
    private final BooleanSetting string116;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

// [decompilation] body replaced: obfuscated control flow
    private boolean decode4(class_2338 var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    private boolean string126(class_1297 object) {
        double d;
        block23: {
            block24: {
                double d2;
                block21: {
                    Object object2;
                    Object object3;
                    int[] nArray;
                    block19: {
                        block20: {
                            long l = a ^ 0x7FFD5A7D0009L;
                            nArray = AutoTotem.field156();
                            AutoTrap module_82CD12 = object3;
                            object3 = object;
                            object = module_82CD12;
                            try {
                                try {
                                    object2 = object3;
                                    if (nArray != null) break block19;
                                    if (object2 == null) {
                                    }
                                    break block20;
                                }
                                catch (class_151 class_1512) {
                                    throw AutoTrap.a(class_1512);
                                }
                                return (3 & 4) != 0;
                            }
                            catch (class_151 class_1513) {
                                throw AutoTrap.a(class_1513);
                            }
                        }
                        object2 = object3;
                    }
                    object3 = ((class_1297)object2).method_18798();
                    try {
                        block22: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                double d3 = ((class_243)object3).field_1352 - 0.0;
                                                d2 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                                                if (nArray != null) break block21;
                                                if (d2 == false) {
                                                }
                                                break block22;
                                            }
                                            catch (class_151 class_1514) {
                                                throw AutoTrap.a(class_1514);
                                            }
                                            double d4 = ((class_243)object3).field_1351 - 0.0;
                                            d2 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                            if (nArray != null) break block21;
                                        }
                                        catch (class_151 class_1515) {
                                            throw AutoTrap.a(class_1515);
                                        }
                                        if (d2 <= 0) {
                                        }
                                        break block22;
                                    }
                                    catch (class_151 class_1516) {
                                        throw AutoTrap.a(class_1516);
                                    }
                                    double d5 = ((class_243)object3).field_1350 - 0.0;
                                    d = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                    if (nArray != null) break block23;
                                }
                                catch (class_151 class_1517) {
                                    throw AutoTrap.a(class_1517);
                                }
                                if (d == false) break block24;
                            }
                            catch (class_151 class_1518) {
                                throw AutoTrap.a(class_1518);
                            }
                        }
                        d2 = 1.0;
                    }
                    catch (class_151 class_1519) {
                        throw AutoTrap.a(class_1519);
                    }
                }
                return (boolean)d2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    @Subscribe
    private void string72(EventRender3D object) {
        block7: {
            long l = a ^ 0x4CF6DD277ED9L;
            int[] nArray = invoke34.field156();
            AutoTrap module_82CD12 = iterator;
            Iterator iterator = object;
            object = module_82CD12;
            try {
                if (!((Boolean)((Setting)((Object)AutoTrap.e("\u00c5", (Object)object, (long)-5688041902954428199L, (long)l))).getValue()).booleanValue()) {
                    return;
                }
            }
            catch (class_151 class_1512) {
                throw (Throwable)AutoTrap.e("X", (Object)class_1512, (long)-5687657188954805020L, (long)l);
            }
            IRenderer3D iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
            iRenderer3D.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
            Iterator iterator2 = iterator = AutoTrap.e("\u00c5", (Object)object, (long)-5692257604747904158L, (long)l).iterator();
            while (true) {
                if (!iterator2.hasNext()) break;
                class_2338 class_23382 = (class_2338)iterator.next();
                try {
                    if (nArray == null) {
                        iterator2 = iterator;
                        class_2338 class_23383 = class_23382;
                        iRenderer3D.drawBox(class_23383, class_23383.equals(AutoTrap.e("\u00c5", (Object)object, (long)-5685555635608183724L, (long)l)), 5 >> 2, (int)((class_2338)((ColorSetting)((Object)AutoTrap.e("\u00c5", (Object)object, (long)-5685251898586453777L, (long)l))).getValueRGB()));
                        continue;
                    }
                    break block7;
                }
                catch (class_151 class_1513) {
                    throw (Throwable)AutoTrap.e("X", (Object)class_1513, (long)-5687657188954805020L, (long)l);
                }
            }
            iRenderer3D.end();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private SortedSet<class_2338> field555(class_1657 treeSet) {
        block27: {
            boolean bl;
            class_2338 class_23383;
            Iterator iterator;
            AutoTrap module_82CD12;
            int[] nArray;
            block22: {
                boolean bl2;
                TreeSet<class_2338> treeSet2;
                HashSet<Object> hashSet;
                block21: {
                    long l = a ^ 0x3546206D3E39L;
                    nArray = AutoTotem.field156();
                    module_82CD12 = object;
                    TreeSet<class_2338> treeSet3 = treeSet;
                    Object object = ((class_1297)((Object)treeSet3)).method_24515();
                    if (Math.abs(((class_1297)((Object)treeSet3)).method_23318() - Math.floor(((class_1297)((Object)treeSet)).method_23318())) > 0.2) {
                        object = ((class_2338)object).method_10084();
                    }
                    treeSet = new TreeSet<class_2338>(Comparator.comparingDouble(GlobalsImpl11::string77));
                    TreeSet<class_2338> treeSet4 = new TreeSet<class_2338>(Comparator.comparingDouble(GlobalsImpl11::string77));
                    hashSet = new HashSet<Object>();
                    hashSet.add(object);
                    module_82CD12.field177((class_2338)object, treeSet4, (Set<class_2338>)((Object)((class_2338)((Object)hashSet))));
                    object = (class_2338)treeSet4.first();
                    iterator = treeSet4.iterator();
                    block16: while (iterator.hasNext()) {
                        treeSet2 = iterator.next();
                        do {
                            class_23383 = (class_2338)((Object)treeSet2);
                            if (WorldUtils.isReplaceble(class_23383.method_10086(2))) continue block16;
                            object = class_23383;
                            treeSet2 = treeSet4;
                        } while (nArray != null);
                        break block21;
                    }
                    treeSet2 = treeSet4;
                }
                iterator = treeSet2.iterator();
                while (iterator.hasNext()) {
                    block25: {
                        boolean bl3;
                        block26: {
                            block23: {
                                class_23383 = (class_2338)iterator.next();
                                try {
                                    block24: {
                                        try {
                                            try {
                                                try {
                                                    bl2 = class_23383.equals(object);
                                                    if (nArray != null) break block22;
                                                    if (nArray != null) break block23;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw AutoTrap.a(class_1512);
                                                }
                                                if (bl2) break block24;
                                            }
                                            catch (class_151 class_1513) {
                                                throw AutoTrap.a(class_1513);
                                            }
                                            if (module_82CD12.invoke26.getValue() == Rusherhack$266.EXPOSED) break block23;
                                        }
                                        catch (class_151 class_1514) {
                                            throw AutoTrap.a(class_1514);
                                        }
                                    }
                                    treeSet.add(class_23383);
                                }
                                catch (class_151 class_1515) {
                                    throw AutoTrap.a(class_1515);
                                }
                            }
                            try {
                                try {
                                    bl3 = class_23383.equals(object);
                                    if (nArray != null) break block25;
                                    if (bl3) break block26;
                                }
                                catch (class_151 class_1516) {
                                    throw AutoTrap.a(class_1516);
                                }
                                if (module_82CD12.invoke26.getValue() == Rusherhack$266.MINIMAL) continue;
                            }
                            catch (class_151 class_1517) {
                                throw AutoTrap.a(class_1517);
                            }
                        }
                        bl3 = treeSet.add(class_23383.method_10086(5 >> 2));
                    }
                    if (nArray == null) continue;
                    break;
                }
                bl2 = treeSet.add(((class_2338)object).method_10086(2));
                iterator = hashSet.iterator();
            }
            while (iterator.hasNext()) {
                block28: {
                    class_23383 = (class_2338)iterator.next();
                    try {
                        try {
                            treeSet.add(class_23383.method_10086(2));
                            bl = (Boolean)module_82CD12.field460.getValue();
                            if (nArray != null) break block27;
                            if (nArray != null) break block28;
                        }
                        catch (class_151 class_1518) {
                            throw AutoTrap.a(class_1518);
                        }
                        if (!bl) continue;
                    }
                    catch (class_151 class_1519) {
                        throw AutoTrap.a(class_1519);
                    }
                    treeSet.add(class_23383.method_10086(3));
                }
                if (nArray == null) continue;
                break;
            }
            bl = treeSet.removeIf(class_23382 -> {
                block5: {
                    block6: {
                        long l = a ^ 0x6508DBB41AE6L;
                        nArray = AutoTotem.field156();                        try {
                            try {
                                bl = WorldUtils.isReplaceble(class_23382);
                                if (nArray != null) break block5;
                                if (!bl) {
                                }
                                break block6;
                            }
                            catch (class_151 class_1512) {
                                throw AutoTrap.a(class_1512);
                            }
                            return (2 ^ 3) != 0;
                        }
                        catch (class_151 class_1513) {
                            throw AutoTrap.a(class_1513);
                        }
                    }
                    bl = false;
                }
                return bl;
            });
        }
        return treeSet;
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
                        long l = a ^ 0xE63A69109A8L;
                        nArray = AutoTotem.field156();
                        try {
                            try {
                                class_7462 = Globals.mc.field_1724;
                                if (nArray != null) break block12;
                                if (class_7462 == null) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw AutoTrap.a(class_1512);
                            }
                            class_7462 = this.string116.getValue();
                        }
                        catch (class_151 class_1513) {
                            throw AutoTrap.a(class_1513);
                        }
                    }
                    try {
                        try {
                            n = (((Boolean)((Object)class_7462)).booleanValue()) ? 1 : 0;
                            if (nArray != null) break block14;
                            if (n == 0) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw AutoTrap.a(class_1514);
                        }
                        n = this.field155;
                    }
                    catch (class_151 class_1515) {
                        throw AutoTrap.a(class_1515);
                    }
                }
                try {
                    try {
                        if (nArray != null) break block15;
                        if (n == -1) break block13;
                    }
                    catch (class_151 class_1516) {
                        throw AutoTrap.a(class_1516);
                    }
                    n = this.field155;
                }
                catch (class_151 class_1517) {
                    throw AutoTrap.a(class_1517);
                }
            }
            InventoryUtils.setHotbarSlot(n);
        }
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x21CF58B20C89L;
        AutoTrap module_82CD12 = this;
        this.field613.clear();
        this.invoke64 = null;
        module_82CD12.field353 = null;
        module_82CD12.field155 = -1;
    }

    public AutoTrap() {
        super("AutoTrap", "Automatically traps enemies with obsidian", ModuleCategory.COMBAT);
        long l = a ^ 0x6EA96C7BB21CL;
        long unused0 = 0x353D92AE685B98F5L ^ l;
        long unused1 = 0x11541BD1DE375C98L ^ l;
        AutoTrap module_82CD12 = this;
        long unused2 = 0x11B83202488063AAL ^ l;
        this.field38 = new EnumSetting<field330>(BindManagerBase.$("Mode"), field330.ACTIVE);
        AutoTrap module_82CD122 = this;
        long unused3 = 0x22B91D6FD91E93E7L ^ l;
        module_82CD12.field307 = new NumberSetting<Integer>(ElementBase.$("Y*b P x$m"), (int)10, 3 ^ 3, (int)20).setVisibility(() -> {
            l = a ^ 0x5DDA56CEC17AL;            try {
                if (this.field38.getValue() == Rusherhack$185.ACTIVE) {
                    return (4 ^ 5) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw AutoTrap.a(class_1512);
            }
            return false;
        });
        AutoTrap module_82CD123 = this;
        AutoTrap module_82CD124 = this;
        long unused4 = 0x25889F950CB3F6CEL ^ l;
        module_82CD124.invoke26 = new EnumSetting<string134>(BindManagerBase.$("TrapType"), string134.NORMAL);
        AutoTrap module_82CD125 = this;
        long unused5 = 0x628A802674AED2B2L ^ l;
        module_82CD123.i = new BooleanSetting(ElementBase.$("R7} z!D7{1q&`"), 5 >> 2);
        AutoTrap module_82CD126 = this;
        long unused6 = 0x16D5CCC07C6ADD29L ^ l;
        module_82CD125.invoke12 = new BooleanSetting(BindManagerBase.$("IgnoreSelf"), (4 ^ 5) != 0);
        AutoTrap module_82CD127 = this;
        long unused7 = 0x380113F4CA21A326L ^ l;
        module_82CD123.field202 = new BooleanSetting(ElementBase.$("X*s*a1G5{1g"), (3 & 4) != 0);
        AutoTrap module_82CD128 = this;
        long unused8 = 0x3EAED9F7CA7652C9L ^ l;
        module_82CD123.field363 = new BooleanSetting(BindManagerBase.$("Dynamic"), (3 & 4) != 0);
        AutoTrap module_82CD129 = this;
        long unused9 = 0x1EA5732FDA87BEDBL ^ l;
        module_82CD123.field460 = new BooleanSetting(ElementBase.$("AntiStep"), 5 >> 3);
        AutoTrap module_82CD1210 = this;
        long unused10 = 0x42CEC33D889CE0C9L ^ l;
        module_82CD123.field365 = new NumberSetting<Float>(BindManagerBase.$("EnemyRange"), Float.valueOf(5.0f), Float.valueOf(0.0f), Float.valueOf(6.0f));
        AutoTrap module_82CD1211 = this;
        long unused11 = 0x5827C2123AD969C3L ^ l;
        module_82CD123.method15 = new NumberSetting<Float>(ElementBase.$("PlaceRange"), Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        AutoTrap module_82CD1212 = this;
        long unused12 = 0x453FC4646664AEF5L ^ l;
        module_82CD123.field518 = new NumberSetting<Float>(BindManagerBase.$("WallRange"), Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        AutoTrap module_82CD1213 = this;
        long unused13 = 0x55A7F6AAABBB20A3L ^ l;
        module_82CD123.field179 = new NumberSetting<Integer>(ElementBase.$("PlaceDelay"), 3 >> 2, 2 & 5, (int)20);
        AutoTrap module_82CD1214 = this;
        long unused14 = 0x10AB0DA8C01FDAB2L ^ l;
        module_82CD123.field196 = new BooleanSetting(BindManagerBase.$("StrictDir"), (2 ^ 3) != 0);
        AutoTrap module_82CD1215 = this;
        long unused15 = 0x34DD8A1D37999E17L ^ l;
        module_82CD123.invoke121 = new BooleanSetting(ElementBase.$("Rotate"), (3 & 5) != 0);
        AutoTrap module_82CD1216 = this;
        long unused16 = 0x1B16A376B4D2800AL ^ l;
        module_82CD123.field126 = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
        AutoTrap module_82CD1217 = this;
        long unused17 = 0x3722C68B745DDFD3L ^ l;
        long unused18 = 0x234866A4D84385D8L ^ l;
        module_82CD123.field597 = new EnumSetting<string108>(ElementBase.$("Timing"), BindManagerBase.$("Rotation timing method used for placements"), string108.VANILLA);
        AutoTrap module_82CD1218 = this;
        long unused19 = 0x6C35913097BE4F53L ^ l;
        long unused20 = 0x5765F40B9BCEB225L ^ l;
        module_82CD123.method47 = new BooleanSetting(ElementBase.$("Swap"), BindManagerBase.$("Automatically swaps to obsidian"), (4 ^ 5) != 0);
        AutoTrap module_82CD1219 = this;
        long unused21 = 0x147577DA789DD91BL ^ l;
        long unused22 = 0x77EFB0F0029FB3CFL ^ l;
        module_82CD123.field310 = new BooleanSetting(ElementBase.$("Silent"), BindManagerBase.$("Swap server side only"), 5 >> 2);
        AutoTrap module_82CD1220 = this;
        long unused23 = 0x24058321832A430CL ^ l;
        long unused24 = 0x4EB6041B4594C9F0L ^ l;
        module_82CD123.string116 = new BooleanSetting(ElementBase.$("Return"), BindManagerBase.$("Returns to the previous item you were holding"), 3 >> 1).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    l = a ^ 0x5239A8486CC2L;                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            bl = (Boolean)this.field310.getValue();
                            if (nArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw AutoTrap.a(class_1512);
                        }
                        return 3 >> 1;
                    }
                    catch (class_151 class_1513) {
                        throw AutoTrap.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        AutoTrap module_82CD1221 = this;
        AutoTrap module_82CD1222 = this;
        AutoTrap module_82CD1223 = this;
        long unused25 = 0x5176BE006AAA14C8L ^ l;
        module_82CD1223.p = new BooleanSetting(ElementBase.$("Render"), (4 ^ 5) != 0);
        AutoTrap module_82CD1224 = this;
        long unused26 = 0x396E4183AE7375B2L ^ l;
        module_82CD1222.field538 = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, (int)((Color)((Object)50)))).setThemeSync((3 >> 1) != 0);
        AutoTrap module_82CD1225 = this;
        module_82CD1224.string160 = new Timer();
        AutoTrap module_82CD1226 = this;
        module_82CD1222.invoke128 = new Timer();
        AutoTrap module_82CD1227 = this;
        module_82CD1221.setFocused(new TreeSet());
        AutoTrap.e("\u00c2", (Object)module_82CD1221, (int)-1, (long)9068995811868616147L, (long)l);
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = AutoTrap.e("\u00c5", (Object)this, (long)9074765244232766132L, (long)l);
        settingArray[3 >> 1] = AutoTrap.e("\u00c5", (Object)this, (long)9066886250863250260L, (long)l);
        AutoTrap.e("\u00c5", (Object)module_82CD1221, (long)9062759410286363602L, (long)l).addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 >> 2] = AutoTrap.e("\u00c5", (Object)this, (long)9061834608746040153L, (long)l);
        settingArray2[3 & 5] = AutoTrap.e("\u00c5", (Object)this, (long)9062264958247130921L, (long)l);
        AutoTrap.e("\u00c5", (Object)this, (long)9067305633570329692L, (long)l).addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[3 & 4] = AutoTrap.e("\u00c5", (Object)this, (long)9069352287771517994L, (long)l);
        AutoTrap.e("\u00c5", (Object)this, (long)9067195589204214812L, (long)l).addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[16];
        settingArray4[5 >> 3] = AutoTrap.e("\u00c5", (Object)this, (long)9063917130847264505L, (long)l);
        settingArray4[5 >> 2] = AutoTrap.e("\u00c5", (Object)this, (long)9075090470422745055L, (long)l);
        settingArray4[2] = AutoTrap.e("\u00c5", (Object)this, (long)9063169823240614083L, (long)l);
        settingArray4[3] = AutoTrap.e("\u00c5", (Object)this, (long)9065303330499843257L, (long)l);
        settingArray4[4] = AutoTrap.e("\u00c5", (Object)this, (long)9075522779716373110L, (long)l);
        settingArray4[5] = AutoTrap.e("\u00c5", (Object)this, (long)9063229003082182926L, (long)l);
        settingArray4[6] = AutoTrap.e("\u00c5", (Object)this, (long)9063395938851382389L, (long)l);
        settingArray4[7] = AutoTrap.e("\u00c5", (Object)this, (long)9065622351901405778L, (long)l);
        settingArray4[8] = AutoTrap.e("\u00c5", (Object)this, (long)9075349021929002409L, (long)l);
        settingArray4[9] = AutoTrap.e("\u00c5", (Object)this, (long)9069606694030543009L, (long)l);
        settingArray4[10] = AutoTrap.e("\u00c5", (Object)this, (long)9061973684895941287L, (long)l);
        settingArray4[11] = AutoTrap.e("\u00c5", (Object)this, (long)9069864039598485830L, (long)l);
        settingArray4[12] = AutoTrap.e("\u00c5", (Object)this, (long)9076567781402803714L, (long)l);
        settingArray4[13] = AutoTrap.e("\u00c5", (Object)this, (long)9062759410286363602L, (long)l);
        settingArray4[14] = AutoTrap.e("\u00c5", (Object)this, (long)9067305633570329692L, (long)l);
        settingArray4[15] = AutoTrap.e("\u00c5", (Object)this, (long)9067195589204214812L, (long)l);
        this.registerSettings(settingArray4);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void method53(class_3965 class_39652, int n) {
        int n2;
        AutoTrap module_82CD12;
        block45: {
            int[] nArray;
            block43: {
                class_1268 class_12682;
                long l;
                block44: {
                    int n3;
                    int n4;
                    block42: {
                        block40: {
                            class_1268 class_12683;
                            block39: {
                                block38: {
                                    int n5;
                                    block46: {
                                        block36: {
                                            Boolean bl;
                                            block37: {
                                                class_239.class_240 class_2402;
                                                block33: {
                                                    block34: {
                                                        class_3965 class_39653;
                                                        block35: {
                                                            int n6;
                                                            block32: {
                                                                l = a ^ 0x4F90282ECE2CL;
                                                                nArray = AutoTotem.field156();
                                                                n4 = n;
                                                                module_82CD12 = this;
                                                                try {
                                                                    AutoTrap module_82CD122 = module_82CD12;
                                                                    n6 = (module_82CD122.string160.ticksPassed((Integer)module_82CD122.field179.getValue())) ? 1 : 0;
                                                                    if (nArray != null) break block32;
                                                                    if (n6 == 0) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw AutoTrap.a(class_1512);
                                                                }
                                                                n6 = 0;
                                                            }
                                                            n3 = n6;
                                                            class_3965 class_39654 = RusherHackAPI.getRotationManager().getLookRaycast(class_39652.method_17777());
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            class_2402 = class_39654.method_17783();
                                                                            if (nArray != null) break block33;
                                                                            if (class_2402 == class_239.class_240.field_1333) break block34;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw AutoTrap.a(class_1513);
                                                                        }
                                                                        class_39653 = class_39652;
                                                                        if (nArray != null) break block35;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw AutoTrap.a(class_1514);
                                                                    }
                                                                    if (class_39653.method_17780() != class_39654.method_17780()) break block36;
                                                                }
                                                                catch (class_151 class_1515) {
                                                                    throw AutoTrap.a(class_1515);
                                                                }
                                                                class_39653 = class_39654;
                                                            }
                                                            catch (class_151 class_1516) {
                                                                throw AutoTrap.a(class_1516);
                                                            }
                                                        }
                                                        class_39652 = class_39653;
                                                        n5 = n4;
                                                        break block46;
                                                    }
                                                    class_2402 = module_82CD12.invoke121.getValue();
                                                }
                                                try {
                                                    try {
                                                        bl = (Boolean)((Object)class_2402);
                                                        if (nArray != null) break block37;
                                                        if (!bl.booleanValue()) break block36;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw AutoTrap.a(class_1517);
                                                    }
                                                    bl = module_82CD12.field597.getValue();
                                                }
                                                catch (class_151 class_1518) {
                                                    throw AutoTrap.a(class_1518);
                                                }
                                            }
                                            if (bl != Rusherhack$181.INSTANT) return;
                                            n3 = 5 >> 2;
                                            n5 = n4;
                                            break block46;
                                        }
                                        n5 = n4;
                                    }
                                    try {
                                        if (n5 >= 45) break block38;
                                        class_12683 = class_1268.field_5808;
                                        break block39;
                                    }
                                    catch (class_151 class_1519) {
                                        throw AutoTrap.a(class_1519);
                                    }
                                }
                                class_12683 = class_1268.field_5810;
                            }
                            class_12682 = class_12683;
                            try {
                                AutoTrap module_82CD123;
                                block41: {
                                    try {
                                        try {
                                            try {
                                                module_82CD123 = module_82CD12;
                                                if (nArray != null) break block40;
                                                if (module_82CD123.field155 == -1) break block41;
                                            }
                                            catch (class_151 class_15110) {
                                                throw AutoTrap.a(class_15110);
                                            }
                                            module_82CD123 = module_82CD12;
                                            if (nArray != null) break block40;
                                        }
                                        catch (class_151 class_15111) {
                                            throw AutoTrap.a(class_15111);
                                        }
                                        if (!((Boolean)module_82CD123.field310.getValue()).booleanValue()) break block42;
                                    }
                                    catch (class_151 class_15112) {
                                        throw AutoTrap.a(class_15112);
                                    }
                                }
                                module_82CD123 = module_82CD12;
                            }
                            catch (class_151 class_15113) {
                                throw AutoTrap.a(class_15113);
                            }
                        }
                        module_82CD123.field155 = InventoryUtils.getSelectedHotbarSlot();
                    }
                    try {
                        if (class_12682 == class_1268.field_5808) {
                            InventoryUtils.setHotbarSlot(n4 - 36);
                        }
                    }
                    catch (class_151 class_15114) {
                        throw AutoTrap.a(class_15114);
                    }
                    try {
                        n2 = n3;
                        if (nArray != null) break block43;
                        if (n2 == 0) break block44;
                    }
                    catch (class_151 class_15115) {
                        throw AutoTrap.a(class_15115);
                    }
                    float[] fArray = RotationUtils.getRotations(class_39652.method_17784());
                    AutoTrap.e("\u00ed", (Object)AutoTrap.e("\u00c5", (Object)AutoTrap.e("\u00c5", (Object)Globals.mc, (long)138232860361716690L, (long)l), (long)136627101081199532L, (long)l), (Object)new class_2828.class_2831(fArray[5 >> 3], fArray[3 >> 1], (boolean)AutoTrap.e("\u00ed", (Object)AutoTrap.e("\u00c5", (Object)Globals.mc, (long)138232860361716690L, (long)l), (long)128890511996156522L, (long)l), (boolean)AutoTrap.e("\u00c5", (Object)AutoTrap.e("\u00c5", (Object)Globals.mc, (long)138232860361716690L, (long)l), (long)138337393766101671L, (long)l)), (long)139142859603703097L, (long)l);
                    ((IMixinMultiPlayerGameMode)((Object)Globals.mc.field_1761)).invokeEnsureHasSentCarriedItem();
                    int n7 = 2 & 5;
                    AutoTrap.e("\u00ed", (Object)AutoTrap.e("\u00c5", (Object)AutoTrap.e("\u00c5", (Object)Globals.mc, (long)138232860361716690L, (long)l), (long)136627101081199532L, (long)l), (Object)new class_2886(class_12682, n7, fArray[n7], fArray[3 >> 1]), (long)139142859603703097L, (long)l);
                }
                AutoTrap.e("X", (Object)class_39652, (Object)((Object)class_12682), (3 & 5) != 0, (long)127012570335136987L, (long)l);
                module_82CD12.string160.reset();
                n2 = ((Boolean)module_82CD12.field310.getValue()).booleanValue() ? 1 : 0;
            }
            try {
                if (nArray != null) break block45;
                if (n2 == 0) return;
            }
            catch (class_151 class_15116) {
                throw AutoTrap.a(class_15116);
            }
            n2 = -1;
        }
        InventoryUtils.setHotbarSlot(module_82CD12.field155);
        module_82CD12.field155 = n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void field177(class_2338 class_23382, Set<class_2338> set, Set<class_2338> set2) {
        int n;
        long l = a ^ 0x3D0ADD8B5AA5L;
        AutoTrap module_82CD12 = object;
        class_2350[] class_2350Array = class_2350.values();
        int n2 = class_2350Array.length;
        int[] nArray = AutoTotem.field156();
        int n3 = n = 5 >> 3;
        while (true) {
            block18: {
                block19: {
                    if (n3 >= n2) {
                        return;
                    }
                    Object object = class_2350Array[n];
                    try {
                        if (((class_2350)object).method_10166() == class_2350.class_2351.field_11052 && nArray == null) break block18;
                    }
                    catch (class_151 class_1512) {
                        throw AutoTrap.a(class_1512);
                    }
                    object = class_23382.method_10081(((class_2350)object).method_62675());
                    try {
                        block20: {
                            try {
                                try {
                                    n3 = module_82CD12.decode4((class_2338)object) ? 1 : 0;
                                    if (nArray != null) break block19;
                                    if (n3 == 0) break block20;
                                }
                                catch (class_151 class_1513) {
                                    throw AutoTrap.a(class_1513);
                                }
                                set.add((class_2338)object);
                                if (nArray == null) break block18;
                            }
                            catch (class_151 class_1514) {
                                throw AutoTrap.a(class_1514);
                            }
                        }
                        n3 = ((Boolean)module_82CD12.field363.getValue()).booleanValue() ? 1 : 0;
                    }
                    catch (class_151 class_1515) {
                        throw AutoTrap.a(class_1515);
                    }
                }
                try {
                    block21: {
                        try {
                            try {
                                try {
                                    if (nArray != null) continue;
                                    if (n3 == 0) break block18;
                                }
                                catch (class_151 class_1516) {
                                    throw AutoTrap.a(class_1516);
                                }
                                if (set2.add((class_2338)object)) break block21;
                            }
                            catch (class_151 class_1517) {
                                throw AutoTrap.a(class_1517);
                            }
                            if (nArray == null) break block18;
                        }
                        catch (class_151 class_1518) {
                            throw AutoTrap.a(class_1518);
                        }
                    }
                    module_82CD12.field177((class_2338)object, set, (Set<class_2338>)((Object)((class_2338)((Object)set2))));
                }
                catch (class_151 class_1519) {
                    throw AutoTrap.a(class_1519);
                }
            }
            n3 = ++n;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String getMetadata() {
        long l = a ^ 0x29DFB35BEF9AL;
        int[] nArray = AutoTotem.field156();
        try {
            class_1657 class_16572;
            try {
                class_16572 = this.invoke64;
                if (nArray != null) return class_16572.method_5477().getString();
                if (class_16572 == null) return "";
            }
            catch (class_151 class_1512) {
                throw AutoTrap.a(class_1512);
            }
            class_16572 = this.invoke64;
            return class_16572.method_5477().getString();
        }
        catch (class_151 class_1513) {
            throw AutoTrap.a(class_1513);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe(priority=-3)
    public void invoke24(EventUpdate var1_2) {

    }
    private class_1657 invoke123() {
        block41: {
            block37: {
                block38: {
                    var1_1 = AutoTrap.a ^ 17280852519724L;
                    var3_2 = AutoTotem.field156();
                    var4_3 = this;
                    try {
                        if (((Boolean)var4_3.invoke12.getValue()).booleanValue()) {
                            v0 = null;
                        }
                    }
                    catch (class_151 v1) {
                        throw AutoTrap.a(v1);
                    }
                    v0 = Globals.mc.field_1724;
                    var7_4 = v0;
                    var5_5 = ((Float)var4_3.field365.getValue()).floatValue();
                    try {
                        v2 /* !! */  = (Boolean)var4_3.field202.getValue();
                        if (var3_2 != null) break block37;
                        if (v2 /* !! */ .booleanValue()) {
                        }
                        break block38;
                    }
                    catch (class_151 v3) {
                        throw AutoTrap.a(v3);
                    }
                    block28: while (true) {
                        block40: {
                            v4 = this;
                            while (true) {
                                block39: {
                                    if (!v4.hasNext()) break block28;
                                    var8_6 = (Rusherhack$14)this.next();
                                    try {
                                        try {
                                            try {
                                                v5 = RusherHackAPI.getRelationManager().isFriend(var8_6.Y().method_5477().getString());
                                                if (var3_2 == null) {
                                                    if (var3_2 != null) break block39;
                                                }
;
                                            }
                                            catch (class_151 v6) {
                                                throw AutoTrap.a(v6);
                                            }
                                            if (!v5) break;
                                        }
                                        catch (class_151 v7) {
                                            throw AutoTrap.a(v7);
                                        }
                                        v8 = (Boolean)var4_3.i.getValue();
                                    }
                                    catch (class_151 v9) {
                                        throw AutoTrap.a(v9);
                                    }
                                }
                                try {
                                    if (!v8) break;
                                    v4 = this;
                                }
                                catch (class_151 v10) {
                                    throw AutoTrap.a(v10);
                                }
                            }
                            var9_7 = GlobalsImpl11.string36(var8_6.Y());
                            try {
                                v11 = var9_7;
                                if (var3_2 != null) break block40;
                                if (!(v11 <= var5_5)) continue;
                            }
                            catch (class_151 v12) {
                                throw AutoTrap.a(v12);
                            }
                            v11 = var9_7;
                        }
                        var5_5 = v11;
                        var7_4 = var8_6.Y();
                        if (var3_2 != null) break;
                    }
                }
                v2 /* !! */  = var4_3.field365.getValue();
            }
            var5_5 = ((Float)v2 /* !! */ ).floatValue();
            block30: while (true) {
                block45: {
                    v13 = this;
                    while (true) {
                        block44: {
                            block42: {
                                block43: {
                                    v5 = v13.hasNext();
lbl148:
                                    // 2 sources

                                    if (!v5) break block30;
                                    v14 /* !! */  = this.next();
                                    try {
                                        try {
                                            try {
                                                if (var3_2 != null) break block41;
                                                v15 = v14 /* !! */  instanceof class_746;
                                                if (var3_2 != null) break block42;
                                            }
                                            catch (class_151 v16) {
                                                throw AutoTrap.a(v16);
                                            }
                                            if (!v15) break block43;
                                        }
                                        catch (class_151 v17) {
                                            throw AutoTrap.a(v17);
                                        }
                                        v13 = this;
                                    }
                                    catch (class_151 v18) {
                                        throw AutoTrap.a(v18);
                                    }
                                }
                                v15 = RusherHackAPI.getRelationManager().isFriend(var8_6.method_5477().getString());
                            }
                            try {
                                try {
                                    if (var3_2 == null) {
                                        if (!v15) break;
                                    }
                                    break block44;
                                }
                                catch (class_151 v19) {
                                    throw AutoTrap.a(v19);
                                }
                                v15 = (Boolean)var4_3.i.getValue();
                            }
                            catch (class_151 v20) {
                                throw AutoTrap.a(v20);
                            }
                        }
                        try {
                            if (!v15) break;
                            v13 = this;
                        }
                        catch (class_151 v21) {
                            throw AutoTrap.a(v21);
                        }
                    }
                    var9_7 = GlobalsImpl11.string36((class_1297)var8_6);
                    try {
                        v22 = var9_7;
                        if (var3_2 != null) break block45;
                        if (!(v22 <= var5_5)) continue;
                    }
                    catch (class_151 v23) {
                        throw AutoTrap.a(v23);
                    }
                    v22 = var9_7;
                }
                var5_5 = v22;
                var7_4 = var8_6;
                if (var3_2 != null) break;
            }
            v14 /* !! */  = var7_4;
        }
        return v14 /* !! */ ;
    }

    @Subscribe(stage=Stage.POST)
    private void string144(EventPlayerUpdate object) {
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
                                    l = a ^ 0x3D48D26CEA17L;
                                    nArray = invoke34.field156();
                                    AutoTrap module_82CD12 = object6;
                                    object6 = object;
                                    object = module_82CD12;
                                    try {
                                        try {
                                            object5 = object;
                                            if (nArray != null) break block21;
                                            if (((Setting)((Object)AutoTrap.e("\u00c5", (Object)object5, (long)2729004215501624159L, (long)l))).getValue() != string108.SEQUENTIAL) break block22;
                                        }
                                        catch (class_151 class_1512) {
                                            throw (Throwable)AutoTrap.e("X", (Object)class_1512, (long)2728917860216567850L, (long)l);
                                        }
                                        object5 = object;
                                    }
                                    catch (class_151 class_1513) {
                                        throw (Throwable)AutoTrap.e("X", (Object)class_1513, (long)2728917860216567850L, (long)l);
                                    }
                                }
                                if (AutoTrap.e("\u00c5", (Object)object5, (long)2737310252756669128L, (long)l) == null) break block22;
                                boolean bl = (3 >> 1) != 0;
                                object4 = callSite = AutoTrap.e("X", (Object)AutoTrap.e("\u00fb", (long)2737908950470268252L, (long)l), (boolean)bl, (boolean)bl, (long)2724259318936692728L, (long)l);
                                try {
                                    try {
                                        try {
                                            if (nArray != null) break block23;
                                            if (object4 < 36) break block24;
                                        }
                                        catch (class_151 class_1514) {
                                            throw (Throwable)AutoTrap.e("X", (Object)class_1514, (long)2728917860216567850L, (long)l);
                                        }
                                        object2 = object;
                                        if (nArray == null) {
                                        }
                                        break block25;
                                    }
                                    catch (class_151 class_1515) {
                                        throw (Throwable)AutoTrap.e("X", (Object)class_1515, (long)2728917860216567850L, (long)l);
                                    }
                                    object4 = (Boolean)((Setting)((Object)AutoTrap.e("\u00c5", (Object)object2, (long)2728857634060684375L, (long)l))).getValue();
                                }
                                catch (class_151 class_1516) {
                                    throw (Throwable)AutoTrap.e("X", (Object)class_1516, (long)2728917860216567850L, (long)l);
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (object4 == null) break block26;
                                        callSite2 = callSite;
                                        object3 = InventoryUtils.getSelectedHotbarSlot() + 36;
                                        if (nArray != null) break block27;
                                    }
                                    catch (class_151 class_1517) {
                                        throw (Throwable)AutoTrap.e("X", (Object)class_1517, (long)2728917860216567850L, (long)l);
                                    }
                                    if (callSite2 == object3) break block26;
                                }
                                catch (class_151 class_1518) {
                                    throw (Throwable)AutoTrap.e("X", (Object)class_1518, (long)2728917860216567850L, (long)l);
                                }
                                callSite2 = callSite;
                                object3 = 45;
                            }
                            catch (class_151 class_1519) {
                                throw (Throwable)AutoTrap.e("X", (Object)class_1519, (long)2728917860216567850L, (long)l);
                            }
                        }
                        if (callSite2 == object3) break block26;
                    }
                    return;
                }
                object2 = object;
            }
            AutoTrap.e("\u00ed", (Object)object2, (Object)AutoTrap.e("\u00c5", (Object)object2, (long)2737310252756669128L, (long)l), (int)callSite, (long)2722394198813765035L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x34A6;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoTrap", exception);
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
            AutoTrap.c[n2] = AutoTrap.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoTrap.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoTrap" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1403;
        if (g[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoTrap", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoTrap.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoTrap.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoTrap" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (AutoTrap.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 2;
            case 1 -> 30;
            case 2 -> 58;
            case 3 -> 3;
            case 4 -> 51;
            case 5 -> 25;
            case 6 -> 50;
            case 7 -> 12;
            case 8 -> 55;
            case 9 -> 4;
            case 10 -> 14;
            case 11 -> 23;
            case 12 -> 8;
            case 13 -> 24;
            case 14 -> 22;
            case 15 -> 5;
            case 16 -> 34;
            case 17 -> 10;
            case 18 -> 61;
            case 19 -> 16;
            case 20 -> 45;
            case 21 -> 42;
            case 22 -> 63;
            case 23 -> 56;
            case 24 -> 53;
            case 25 -> 13;
            case 26 -> 60;
            case 27 -> 31;
            case 28 -> 1;
            case 29 -> 0;
            case 30 -> 15;
            case 31 -> 43;
            case 32 -> 21;
            case 33 -> 33;
            case 34 -> 49;
            case 35 -> 9;
            case 36 -> 48;
            case 37 -> 59;
            case 38 -> 62;
            case 39 -> 28;
            case 40 -> 32;
            case 41 -> 35;
            case 42 -> 26;
            case 43 -> 40;
            case 44 -> 37;
            case 45 -> 52;
            case 46 -> 39;
            case 47 -> 36;
            case 48 -> 44;
            case 49 -> 17;
            case 50 -> 18;
            case 51 -> 29;
            case 52 -> 57;
            case 53 -> 41;
            case 54 -> 7;
            case 55 -> 46;
            case 56 -> 6;
            case 57 -> 11;
            case 58 -> 20;
            case 59 -> 38;
            case 60 -> 27;
            case 61 -> 47;
            case 62 -> 54;
            default -> 19;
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
        AutoTrap.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "\u001b\u0016O\u0007j-\u0007\fM[p9\u0017\u000f\u0006Jt1\u0011\n\\\u0007q5\u0004\b\u0006\u0246";
        objectArray[1] = "hQnl3BvYt#NXpD}iNRv";
        objectArray[2] = "\r-\n3w:\u00117\bom.\u00014C~i&\u00071\u00193d?\u000bq\u001fxk+\u0007-CTW*\f;\bo`=Q\u001b";
        objectArray[3] = Void.TYPE;
        AutoTrap.l[3] = "java/lang/Void";
        objectArray[4] = "cng/NOcnpsB@y%pmBU~T!2\u0010\u001e";
        objectArray[5] = "o#_Z\u0002+d,N\u0015c%o'JO";
        objectArray[6] = Boolean.TYPE;
        AutoTrap.l[6] = "java/lang/Boolean";
        objectArray[7] = ",\\\u0004%\bt,\\\u0013y\u0004{6\u0017\u0013g\u0004n1fD>]*";
        objectArray[8] = "\fjc\b\u000b.\u0010paT\u0011:\u0000s*E\u00152\u0006vp\b\u0018+\n6aP\u001c5\u0017k*T\u001c5\u0007}v\b<-\u0006vpt\u001c5\u0007}v\u0015=";
        objectArray[9] = "F+\u0019\u000f\u0013nZ1\u001bS\tzJ2PB\u000eiLw\rD\u0015o@7\u0019\u000f2~]-\u0017O\u0006";
        objectArray[10] = "\u0007P\"{\f\u0005\u0007P5'\u0000\n\u001d\u001b59\u0000\u001f\u001ajg`P";
        objectArray[11] = "tg-\u0002Jbh}/^Pvx~dOT~~{>\u0002Ygr;9ILcr{-\u0002{xwz8\u007f]co|$K";
        objectArray[12] = "\u001c\u0003m\u0011Q)\u0002\u000bw^6(\u0013\u0010z\u0004\u0010.";
        objectArray[13] = Integer.TYPE;
        AutoTrap.l[13] = "java/lang/Integer";
        objectArray[14] = "JY1>diVC3b~}F@xsyn@\u0005%ubhLE1>TsJG3qxO@_\"yx{";
        objectArray[15] = "Jwo&#KAx~iOHOz|&c";
        objectArray[16] = "#;JZpL?!H\u0006jX/\"\u0003\u0017nP)'YZkT<%\u0003\u01d9";
        objectArray[17] = "ek";
        objectArray[18] = "\u0000GAwd\u0016\u0000GV+h\u0019\u001a\fV5h\f\u001d}\u0007o<";
        objectArray[19] = Double.TYPE;
        AutoTrap.l[19] = "java/lang/Double";
        objectArray[20] = "m\u001e*0Ypm\u001e=lU\u007fwU=rUjp$h-\f";
        objectArray[21] = "N\u001aU[\u0011;N\u001aB\u0007\u001d4TQB\u0019\u001d!S \u0010GEe";
        objectArray[22] = "[B,d\u0004\u0013[B;8\b\u001cA\t;&\b\tFxjyQ";
        objectArray[23] = "-pxF\u0018`3xb\tz|4e";
        objectArray[24] = "\u0012jJ[\u001d\r\u0012j]\u0007\u0011\u0002\b!]\u0019\u0011\u0017\u000fP\f@I";
        objectArray[25] = "\u0010?4Df~\u0010?#\u0018jq\nt#\u0006jd\r\u0005s[;";
        objectArray[26] = "\u0016Fk\u0001S\u0011\u0016F|]_\u001e\f\r|C_\u000b\u000b|-\u001b\t";
        objectArray[27] = "\u0007\u0004n\u0004\u0018\\\u0007\u0004yX\u0014S\u001dOyF\u0014F\u001a>+\u001c@\u0002";
        objectArray[28] = "jGqFg\u0015v]s\u001a}\u0001f^8\u000by\t`[bFt\u0010l\u001bQ\u0004z\u0002dYe";
        objectArray[29] = "JsO\t?EJsXU3JP8XK3_WI\b\u001ed\u0019";
        objectArray[30] = "\u0012p7U\u001bj\u0012p \t\u0017e\b; \u0017\u0017p\u000fJqHO'\u001fy\"\b\u0005\\N!s";
        objectArray[31] = "91S18 91Dm4/#zDs4:$\u000b\u0010+c";
        objectArray[32] = "\"~uA\u0000,>dw\u001d\u001a8.g<\f\u001e0(bfA\u0013)$\"g\u001b\u001b5>\"[\u0001\u0004<#x}\u001d\u000b\f9e~\u001c";
        objectArray[33] = "]%\u0013<`\b]%\u0004`l\u0007Gn\u0004~l\u0012@\u001fQ!;";
        objectArray[34] = "$D\u000eM6@$D\u0019\u0011:O>\u000f\u0019\u000f:Z9~HWh";
        objectArray[35] = "]l\b\fR\u0015Vc\u0019C5\u0017Ch\u0019\b\u000e";
        objectArray[36] = "`sx\u0015hv|izIrblj1Xvjjok\u0015{sf/MNikjsWZyhNQV";
        objectArray[37] = ",\u0014R\u001et\u00100\u000ePBn\u0004 \r\u001bSj\f&\bA\u001eg\u0015*HFIu\u0011&\u000b\u001byT\n7\u0007AYi\u000b\u000e\u0007[Qa\u00001";
        objectArray[38] = "\u0005\u0006R!\n\u0002\u0019\u001cP}\u0010\u0016\t\u001f\u001bl\u0014\u001e\u000f\u001aA!\u0011\u001a\u001a\u0018\u001b\u043c";
        objectArray[39] = "sHV5a oRTi{4\u007fQ\u001fx|'y\u0014Doz9o\u0014er~0n";
        objectArray[40] = "\u0007\u007fy\u001ehd\u0007\u007fnBdk\u001d4n\\d~\u001aE;\u00031";
        objectArray[41] = "\u0010f?=`!\u0010f(al.\n-(\u007fl;\r\\y&4~";
        objectArray[42] = "!a)\u0018hW={+DrC-x`UuP+==SnV'})\u0018TW#q+DIG:g'X}";
        objectArray[43] = "\u001cA vlE\u001cA7*`J\u0006\n74`_\u0001{ej7\u0014";
        objectArray[44] = "7`44Yh+z6hC|;y}yGt=|'4Jm1<2yHx+a<hX3;~:\u007fEiv[\u001esSt6_&v_t\b~2cNo\u001fs>\u007ffr<w";
        objectArray[45] = "dC$\u001c\u0005ddC3@\tk~\b3^\t~yyb\u0001]=";
        objectArray[46] = "l6TF` p,V\u001az4`/\u001d\u000b}'fj@\rf!j*TFW;v)`\rf!j*T";
        objectArray[47] = "m:!\u0017!rq #K;fa#hZ?ng&2\u0017\u0099";
        objectArray[48] = ",50g\u0017\u00130/2;\r\u0007 ,y*\t\u000f&)#g\u0004\u0016*i\"=\f\n0i\u0005&\u0011\u00077.8'0\u0012*+$";
        objectArray[49] = "<[";
        objectArray[50] = ":\\\u0019KTp$T\u0003\u0004)`$";
        objectArray[51] = "b<u.\u0015\u0004T\u0019u.\u0002XX\u0016oe\u0002FX\u0003h\u0014S\u0019\f@ ";
        objectArray[52] = "J=\\%LsJ=Ky@|PvKg@iW\u0007\u001a8\u0019(";
        objectArray[53] = "@X\u001c2AT@X\u000bnM[Z\u0013\u000bpMN]bZ/\u0019\r\n^\u0004}_Nq\u000f[)\u001d";
        objectArray[54] = "iS=V\u001c\u0001b\\,\u0019\u007f\fwZ";
        objectArray[55] = "F\f{6&\u0015X\u0004ayK\u000fA\u001dl%i\u0014C\u001f";
        objectArray[56] = "\u0018p,sXF\u0006x6<\u0010F\u001cr.{\u0019]\\E5V\u0019F\u0010}?T\u0003]\u0011e3}\u0018";
        objectArray[57] = "c\u00123L&n}\u001a)\u0003nng\u00101Dgu'#7Hlrj\u00121H";
        objectArray[58] = "\\^ \u0019\u001b\f@D\"E\u0001\u0018PGiT\u0005\u0010VB3\u0019\u0000\u0014C@i\u04d0";
        objectArray[59] = "X\u001aP=tCD\u0000RanWT\u0003\u0019pj_R\u0006C=gF^FBgoZDF`|tZS=CzjE";
        objectArray[60] = "\n9]&\u001d\u0003\n9Jz\u0011\f\u0010rJd\u0011\u0019\u0017\u0003\u001b=F[";
        objectArray[61] = "H:=FaIC5,\t\u001cQP2%@";
        objectArray[62] = "~M\u000ev;\"bW\f*!6rTG;%>tQ\u001dv :aSG\u04f6";
        objectArray[63] = "y>H9_^g6Rv2D\u007f3[;\u0005B|1";
        objectArray[64] = " uMU]\t>}W\u001a>\u001d:";
        objectArray[65] = "\fk,V\u001b\u0016\u0010q.\n\u0001\u0002\u0000re\u001b\u0005\n\u0006w?V\b\u0013\n78\u0001\u001a\u0017\u0006te1;\u0006\u000fx?\u0011\u0006\r.x%\u0019\u000e\u0006\u0011";
        objectArray[66] = "3e\u000b\u001e-\u0002/\u007f\tB7\u0016?|BS3\u001e9y\u0018\u001e6\u001a,{B\u04a8";
        objectArray[67] = "\u001d!5Hsh\u0001;7\u0014i|\u00118|\u0005mt\u0017=&H\u0447";
        objectArray[68] = Float.TYPE;
        AutoTrap.l[68] = "java/lang/Float";
        objectArray[69] = "+r\u0005\u0018\u0005n }\u0014Wmn.r\u0007";
        objectArray[70] = "\u0012\u001d\u0005\u001b\u0002\\\u000e\u0007\u0007G\u0018H\u001e\u0004LV\u001c@\u0018\u0001\u0016\u001b\u0019D\r\u0003L\u0286";
        objectArray[71] = "l|+s,Ypf)/6M`eb>2Ef`8s7Asbb\u026f";
        objectArray[72] = "vp\u000bl\u00161vp\u001c0\u001a>l;\u001c.\u001a+kJNuBj";
        objectArray[73] = ">3\u0019DW!>3\u000e\u0018[.$x\u000e\u0006[;#\t\\R\nz";
        objectArray[74] = "P7%\b$\u0004L-'T>\u0010\\.lE9\u0003Zk,I\"\u0018Y,!G\"\u0018P+lh9\u0005V#+E7\u0005V*,r/\u0001Z";
        objectArray[75] = "\u001a\u0018k\u0017Sx\u0006\u0002iKIl\u0016\u0001\"ZMd\u0010\u0004x\u0017@}\u001cDj\\@y\u0000\u0018i\u0017Lb\u0011\u001f`\\\u000f@\u001a\u000eyUD";
        objectArray[76] = "4\f;YF2(\u00169\u0005\\&8\u0015r\u0014X.>\u0010(YU72P:\u0012U3.\f9YY(?\u000b0\u0012\u001a\u00134\u0019;\u001bQ&9\u00129:[#.\u00129";
        objectArray[77] = "\u0015Y 54 \tC\"i.4\u0019@ix*<\u001fE35'%\u0013\u00052rh\u0010\u0016N*~(!8J4~";
        objectArray[78] = ".\u007f9n+\u001f2e;21\u000b\"fp#6\u0018$#<)7\u000eoO7.=' c?'<\u0018\u0003l-%";
        objectArray[79] = "0fU\f\u0019\u0018,|WP\u0003\f<\u007f\u001cA\u0007\u0004:zF\f\u0002\u0000/x\u001c\u023a";
        objectArray[80] = ">E,p\u0001d#PtR@i;V";
        objectArray[81] = "N\u0011d^8jg(xD:6}<hGq'z/n\u0002,!a)bB8jF8\u007fX6*rf";
        objectArray[82] = " W8a\u0003G<M:=\u0019S,Nq,\u001d[*K+a\u0010B&\u000b9*\u0010F:W:a\u001c]+P3*_\u007f A*#\u0014q.Q:(\u001e@6";
        objectArray[83] = "2\u0017Y]\u0017V,\u001fC\u0012_V6\u0015[UVMv4@SUF9\u0018|IIS4\u001fJN";
        objectArray[84] = "vpft\u000f[_Izn\r\u0007E]jmF\u0016BNl(\u001b\u0010YH`h\u000f[~Y}r\u0001\u001bJ\u0007";
        objectArray[85] = "(cA\rM\u001b4yCQW\u000f$z\b@P\u001c\"?SWV\u00024?eLS\u00015DRJS\u001d";
        objectArray[86] = "L#MP\u0004@\u00109\u0018.\u01e6)N5L\u0014\n\u0014\u0018?\u0017Aj\u0015J>\u001eD\bV\raM.";
        objectArray[87] = "\u0016\"].Q>O<\u0012%0:D276Z\bE\"\u0010*V<S^U.T,D1\u0010:Y<P^Vu\n9L2\\u@=(";
        objectArray[88] = "X\u0005ung?\u0005\u000bx1\f$V\u0016eg`\u0016\u0002U:07A_\u0000ki4~I\u000b8c\f";
        objectArray[89] = "Goz}\u0015`\u001c<sc\u0007Q\u0389\u0003!$\u001c:\u0014abcCi~";
        objectArray[90] = "+2u\u0010\u0007ocl#V\u000f\u000fY\u0011\u000fe/S\u0012o.\u0010Ynr'pF\u001ff";
        objectArray[91] = "\u000fh~FL\u0002\t,%NNz]5'L\u001f\u0000W4-x\u0011\u0007\\6/4OA\u000e(3W\u001f\u0011Zmz4O@\n xLI\u0004Q(z4";
        objectArray[92] = "m}\u0004 s^jdHs\u0018Z?gkp|H?AzS\u0018\u0004jqM)`X8eQ\u0019";
        objectArray[93] = "|ss\u0014xu# ?G\u00196teN\u0010e'pcU\u0013~1\u0019(6\u001da}atd\t}M#'4\u001d}!)'~\u0019\u0019";
        objectArray[94] = "'z\\q#:zcKjGa.`[p+Sy \u000b-w\u0004\u007f#]|-f<d\u0002/G";
        objectArray[95] = "3\u0015+/\u0013h4S/5+y=\u000bw<Bu\u0004\u0005w,F\u0013fSu:Aq%\u0014*i+";
        objectArray[96] = "\u0010\u0006/G\b2L\u001cz9\u01b1[@Eg\u0006W)PC&Z";
        objectArray[97] = "MN2M:)\u0016_+\u0016\u0002\u01c9'_cOakD\rc\u000e\u007fS";
        objectArray[98] = "\u0019!\u0019?\u001en@&Ulon\u001e6\fo89DfQ\u0003\u0003eN+\u0002m\u0011o\u0002$";
        objectArray[99] = "<;^<\u000bVz:B'i}\b\u0006{\u001a/z\u0004\u0016bW\u0010B=4D'VC!/";
        objectArray[100] = "\u001452O#tB?i\u001aC,B$k\u0012/\u001e\u0016`3E}I\u001e`a\rs1B2u\u0011CrBa1\u0015~$H:du";
        objectArray[101] = "w.\t\u001a=R+4\\d\u04f9;#6T\n\"Isl\b\\S\u0007q3Z\u000e1D6l\td";
        objectArray[102] = "?\u0011G1c\u00133\u001eB[d\u00189\u0017T[1\u0018,\u0010E6i\u00003\u0000(";
        objectArray[103] = "0f-K#el|x5\u03ee\fjre[&r7|h\u0004";
        objectArray[104] = "\u0013\u0013p\u001b+\u0011OF'\u0019')D\u001c&\u0012-~\u001aG{OA\u0010G\u001c!\u0007qYJLs\u000b";
        objectArray[105] = "f2{[_<:kn\u000489ip\u007fZT\u000b>0\"\u0004\u0005\\?a&\u0007Xaik}R8";
        objectArray[106] = "B\u001d\u001e\u001e\u001cK\u001bCRM\u001346)57)4B\u001d\u001e\u001e\u001cK\u001bCRM\u0013";
        objectArray[107] = "/\u000b\n\u00014r9\u0000\u0002\u001fM14\u0001\u0013\u001a\u0015$.\u0011\u001d\rM|m\u0000\bQ5 ?\u0014\u0014aqr3\u0001\u001a\u000325lRp";
        objectArray[108] = "<qg\u0017\"\u0000,r\u007fNI\r(gEJ.\u0001\u001frpF \u00199\u001b:@pX%&lJ+\rExn]'\t;%`Pxb";
        objectArray[109] = "j*\u001d\u0003n\u000760H}\u0570n)0_\u001dyQ?;W\u0003";
        objectArray[110] = "U'.)\u0016\u0019\u0003-u|vA\u00036wt\u001asWr--M$_r}kF\\\u0003 iwv";
        objectArray[111] = "2\u0001y(d\u0017%Z\u007f-\u0018\u00102F!#t\"f\n}y&u0^{\u007fiI.V:.\u0018";
        objectArray[112] = "\u0010cM_/NJt\n\u001fAG@y1\u000e=RLu/\u001b(CN\u0005IY>\u0014F8\u0011\u001d J-";
        objectArray[113] = "\bK\rO'YTQX1\u03eb0MPZ\u000f YXTU\\";
        objectArray[114] = "daZf\u0010\u001bc'^|(\u001ed|\u001fuo\u000e\r$]~C\nog\u001a!\u0010`daZf\u0010\u001bc'^|(";
        objectArray[115] = "P`\u0017\u0016'\u000b\fzBh\u0147b\u0000#_Wx\u0010\u0010%\u001e\u000b";
        objectArray[116] = "Ru3h\u0014\u0012Zb1kx\u0005Pn2}\u00147\u0004*m*x\u000eQ.7`\u0001\tMx<\u001a\u0013\u0003]v*}\u001b\u0012YyR";
        objectArray[117] = "\u0015r/|=\u001c]!t-\u0003\u0138e!x4m\u0015\u001b|v92~\u0018.&\u007f~@\u001b\"v\u007f\u0003BZ$|.a\u0001\u001d{/D?A\u0003)}&|\u0006\\z\u0017";
        objectArray[118] = "wYy\u0018A\u0000tU)\u0018<PkX,Ok\u0003:\rx#AR;\u000e5\u001dB^k\u000e";
        objectArray[119] = "H%I\u0019is]!FJ\u0000{R.\\JewR9OC\u0000vQtVMnd[8Y'|z[{ONi~T(&";
        objectArray[120] = "\b[^wAK\u0003\u000e[q?K\bYQxh\u001cW\u0004\u0004*?D\u0006_VjQOSZP";
        objectArray[121] = ">:O4YZb \u001aJ\u015a3{!\u0018t^Zn%\u0017'";
        objectArray[122] = "\u0006\u001fG8>\u0006Q\u0010X;hgC\u0017Q-`\n?J\u0000xn\u0003S@\u00002jg";
        objectArray[123] = "]$H\u0001fW\u00065QZ^\u02ab7b\u0017Y5GU!P\u0006f-";
        objectArray[124] = "M*3\u0013jf\u00110fm\u0518\u000f\u000e0q\r}0\u0018;y\u0013";
        objectArray[125] = "J[@\u0017\\f\u0016A\u0015i\u02aa\u000f\u000f@\u0017W[f\u001aD\u0018\u0004";
        objectArray[126] = "E[Ewl\u000fP_J$\u0005\u001dTGt(~\u0007SZN(y\u00179\u0002N5oY[\u0003X-g\u00029GJ&;\u000fPRN)hf";
        objectArray[127] = "\u000f\u0017z\u001b\fFM\u0014x\u0005Y9\u001aw:^W\u0007_\u0007r\rKZGw:^W\u0007_\u0007r\rKZGw";
        objectArray[128] = "/E,\n~|s_ytq\u0015\u007f\u0006dK!go\u0000%\u0017";
        objectArray[129] = "4\u001b[\u00163\u00107NY\u001aI\n#\u0016I\u00162t8\u0016\bE6\t0HJ\u001dI";
        objectArray[130] = "*h^G-~z2\u0002\u0011\\a>vRM'\f|jTU1a$rKE\\0xmPC>s?2\u0003)";
        objectArray[131] = "[f$\u001e<'Wm BG0\u0006f2'|7\u0004j#J$/\u001bzN";
        objectArray[132] = "\\e<\u0016XrTr>\u00154e^~=\u0003XW\n:b[4kPb9\u001cScAf6d";
        objectArray[133] = "\u000ei\u0016\u0001mxXcMT\r XxO\\a\u0012\f<\u0017\u000b1E\u000ei\u0016\u0001mxXcMT\r";
        objectArray[134] = "m\u0014k5\\\u001fj\r'f7\u000f?\u000e\u0006lZ\u0011?)+j\\tnM<g]\u0016-\nc47K4Ccg\\L-\u000f0\f";
        objectArray[135] = "9\u000fI!mIe\u0015\u001c_\u044a iL\u0001`2RyJ@<";
        objectArray[136] = "\rhx~\u00156\fez?CDNj|c\u00048Y}Ho\u00038Ua|y\u007f}Qcln\u00108En|z\u007f~\n=yf\u0013t\nw}\u0002";
        objectArray[137] = "}S\u0011HVV!ID6\u02a8?&\u0016MP__zOX\u000f";
        objectArray[138] = "\u0014oS\"W\u0015Q\u007fQ'-\u0018\u0001y`9Q\u001e\u0010d]8h\u001e\nlU3Ww\u0015o\\dF\u0015\u0005lD=-";
        objectArray[139] = "rM\u0014(\u0001D.WAV\u057e-(Y\\8\u0004SuWQgo\u001cs\\Tf\u0017@!HHVU\u0013q\\H:_\u0013;X,";
        objectArray[140] = "|=#jS?p6'6(.%6\u000f>X2Lqv5C$.21j\u0010N";
        objectArray[141] = "GH#9F\rKG&SU\n^R2>n\t;\fw2EVFMvlR\u0003;\ts5D\rYJ4j\u0017g";
        objectArray[142] = "(\u007f)a \u0000g~z4L\u001d%loe0\u001b#\u0001%|&E\"p)w\"\u0019Y";
        objectArray[143] = "b\u0005\bRG\u0001$\u0004\u0014I%0]:,pc-\u001b\u0018\u0014AN\u0013k^\u0015]U";
        objectArray[144] = "lNt\u0007(W>\ng\u000eZG/^`\"=[U\frQ`KhZx\n5+i\by\u00030I*O&PZ\u0017jQt\u00028T-\u000e'hk\u0013?O/\u00107A+S\u001fRd\u0011?SsXd[;7";
        objectArray[145] = "h=\tV\u0007^1:E\u0005v^o*\u001c\u0006!\t5z@j\u001aU?7\u0012\u0004\b_s8";
        objectArray[146] = "D\u000f)wT;R\u0004!i-~S\u0015>k->\u0000T9sA4\u0000\u001e=\u0017";
        objectArray[147] = "\u0005L;q\u0001e\\N>-V\ty1\u0016\rz@xpipT4\u0002\u001c0rQhU";
        objectArray[148] = "\n:g:gMJ*#l|5\u0136[ b|\fV#`r8ZM";
        objectArray[149] = "o\u0013ei=)5\nl+>Y(\u0011ok/\u001e8x2|84;Hbxr hx2},&)\bhd%d*x";
        objectArray[150] = "\u0005|+\u0010$\u0003SvpED[SmrM(i\u0007)*\u001a}>\u0007),\u001auBQ.pD$>\u0005|+\u0010$\u0003SvpED";
        objectArray[151] = "q<v\u0004?\u0012(>sXh~\u0005PE~Z3\u0004\u0000$\u0005jCvl}\u0007o\u001f!";
        objectArray[152] = "\u0016\u001dXq\u0004hDYKxv~B\u000bRxv)\u0011\u001b\u000fuKqU\u0005Q\u001eL*\u0015\u000eWrF*_\n3";
        objectArray[153] = "C[*'k\u0000OT/Mk\u0006S&~,m\u0016RK&4r\u0006?\u001az+i\u0000]Y=t:j";
        objectArray[154] = "\u0006~Ur\u007f\u001eCnWw\u0005\u0013\u0013hfca\u0015\u0002u[h@\u0015\u0018}Sc\u007f|G%X?gD\u0002q\u00025b|";
        objectArray[155] = "Hq!\u0015\u001a5\u0018+}Ck\"Hn$\u001c\u0007\u0010\u001e+xKRG\u0019-\"\u0010\u0001%Zj}Ck";
        objectArray[156] = " v:@;A\u007f%v\u0013Z\u0016(`\u001cN>\u0014.`*O\u001a\u001e9v.Y\u0001\u001d\"`G\u0012b\u0013=,?N0\u0007!\u001c";
        objectArray[157] = "WhAy$4\nfL&O/Y{Qp#\u001d\r8\u000e'wJJn^z5.I;\\vO";
        objectArray[158] = "X\u0014\u001d \u001f\u001f\u0004M\b\u007fx\u001aWV\u0019!\u0014(\u0000\u0011B\u007fH\u007fVOH6\u0012\u0011DE\u00049x";
        objectArray[159] = "d\"\f^]m88Y \u00e5\u0004\"4Q\u0019P<7fMQ";
        objectArray[160] = "7O\"\bTE+\u0015y\t0\u0011*UI\u000eL\u0017;Ht\u000fK~!SbUA\u0010xT.\u00060\u000fvKy\u0010Q\u0013-Dxi";
        objectArray[161] = "%?D,N\u0006 0X>RvU\u001fe\u0013h;\u001cmR/H\u000elh]3Z\u0012";
        objectArray[162] = "{\u001d\f$\u0010h'\u0007YZ\u011c\u0001=\u000bQc\u001d9(YM+";
        objectArray[163] = "\"\u0006\f\u0003 gfM\u0004\u001a8\u001cu^\f\u0007+K\"\u0006Y^}\u001c\"\u0006\f\u0003 gfM\u0004\u001a8";
        objectArray[164] = "\u0016FlF0\u0011P\u001cxP=pSYtZz\bFYpZj\u0001/\u001a\u007fLpMN\u0012t\u0004y\u0017/\u0012%Vy@WNwBep\u0016AmM<\u0011\u001eJ%Dfp";
        objectArray[165] = "^ws\u000f;E\u0002m&q\u01b8,\u000e4;Nd^\u001e2z\u0012";
        objectArray[166] = "~'f}\u000e1(-=(ni(6? \u0002[|reyR\ftr5?^t( !#n";
        objectArray[167] = "D(i*a\u000e\u00182<T\u03a0g\u0014k!k>\u0015\u0004m`7";
        objectArray[168] = "\u0003\u0000CZ<S\u000b\u000b\u000bSf2q3zm\u0001\u000bX\u0012B\u0016`\u0003SZKL";
        objectArray[169] = "B\u001dw<bX\u001e\u0007\"B\u05551\u0007\u001b (e[\u000b\u0014%";
        objectArray[170] = "\u00013]5\"hSwN<Py^&6`n.R.ZjndVJ";
        objectArray[171] = "O\u007fB**V\u0019u\u0019\u007fJ\u0006\ro\u0012t1kOs\u0014l'\u0006\u0017k\u000b|JWKt\u0010z(\u0014\f+C\u0010";
        objectArray[172] = "YX/\u00038\u007f\u0005Bz}\u055e\u0016\t\u001bgBgd\u0019\u001d&\u001e";
        objectArray[173] = "nfNT\u007f,ye@G\u001ai`bAG]y\t7\u0004@b'qkVT~\u0017nfNT\u007f,ye@G\u001a";
        objectArray[174] = "CCi\b9Y\u001c\u0010%[X\u000fGOx*$\fC)-\u00069\u000bW\u0019d\u000biY[)(T>\nLKk\u0013aY&\u0015+\r3\u000bDVlR`a\u0017\u0011~\u0013h\u0019KCj\u000fX";
        objectArray[175] = "Vh#\u0006u@\u000fvl\r\u0014B\u0005hL\npP\u0005\u0014)\u0002{Q\u0005yq\u001adAh";
        objectArray[176] = "s\u0003=6BN{\u001299:Lu\u001c=5V~!Xll:E}Q-8TWw\u001d\"RVL)\u00107<DFe\u001f]>_\u0018h\n3,UTg`61ZM`\u0007> ^B\u0018";
        objectArray[177] = "G7\\`$m\u001b-\t\u001e\u02d1\u0004\u0017t\u0014!{v\u0007rU}";
        objectArray[178] = ")U\u0019m{`*\u0000\u001ba\u0001a:@\u0016gmSn\u0004O>?\u0004n\u0005\u001b`f\u007f*N\u0013y~\u0004";
        objectArray[179] = "\u000eV(\u001c\rWRL}b\u04c7>KM\u007f\\\nW^Ip\u000f";
        objectArray[180] = "9|x)J*5s}CH$(hmC\u0019~\u007fks/\u0013~5o\u0017";
        objectArray[181] = "\u0002\u0013\u001cY \u0014\u000bX\u001a\u001bCF\u0003\u0004\u0007\r\u0014\u0011]WZa%\u0010\u0004S\u000fZ'Q]\r";
        objectArray[182] = "7&NHv0>mH\n\u0015b61U\u001cB5il\u000epx7o0M\u0012oli5";
        objectArray[183] = "\rvK)\"WQl\u001eW\u0422>]5\u0003h}LM3B4";
        objectArray[184] = "&a\u0010s\u00069\u007f.\u0004-\u0016DN^\u0018.\u0010\"x>Dw\u0005}\u001f";
        objectArray[185] = "4Cz\u001a\u0000\u0014<R~\u0015x\u00162\\z\u0019\u0014$f\u0019\"Ax\u001d3\u001c\u007f\u0004\u0001\u001a/Jt~";
        objectArray[186] = ">*$a\u0016) \"e0gt-#d3\u001br+N.*\r,*?\"!\tpQ";
        objectArray[187] = "\t\u0011pzM=RByd_\f\u0215}.pEj_Lu#LtM";
        objectArray[188] = "_'\u0006WJ@\u0006%\u0003\u000b\u001d, \\7/=hf\"Q\u0001I\u0012\n{S\u0004\u0015E";
        objectArray[189] = "B`P4\u000f,\u0018w\u0017ta%\u0012z3a\u0007&\u0012|\u0004vas\u0006m\u0006~\u001d!B~\u000f\f";
        objectArray[190] = "3;cV?Zca?\u0000NM3$f_\"\u007fgh9\t~(8\"w\u0004?Fa%;WN";
        objectArray[191] = "t\u0005u\u0012Dr*\u000e-KY\u0015#[+\u001c@\u0015!Z}\u000bP{3P1\u0004:y(\u000e<\u0011Tk\"B3{";
        objectArray[192] = "]D\u0013][\u0003\u0017\u000fXB>YJBJGRk\u001a\u0004\u0015\u0010\u0001<[\u0006JG\u0005GN\\\u0012G>\u0006\u0019\u0004@DR\f\u0019ND ";
        objectArray[193] = "E9R;\u001ax\u0019#\u0007E\u01c6\u0011G/S\u007f\u0014,\u0011%\b*t`\u0002~\u0007)\b/\u0003-RE\u0005o@/\u00069Jn\u0013zj\u007fJ+\u0016&\u0006uJa\u0012B";
        objectArray[194] = "\u001e%-A\u0019|Ug<C^\u0005Fc\u0016P\u001eaNs!W\u0002h'#!\u0004\\e\u001au+_\t\u0005\u001b'*V\fgX`u\u0005f";
        objectArray[195] = "xF_Unv$\\\n+\u01b6\u001f=]\b\u0015iv(Y\u0007F";
        objectArray[196] = "\b\u0005>>M\u0014\r\n\",Qdt'\b\u001ard\b\u0005>>M\u0014\r\n\",Q";
        objectArray[197] = "\bFBZZ\u0014NG^A8:8d{u|-q[^IS\u0006\u0001\u001d_UH";
        objectArray[198] = "\u0002O\u0013N=\n\u0001CCN@Z\u001eNF\u0019\u0017\tO\u001a\u001au=XN\u0018_K>T\u001e\u0018";
        objectArray[199] = "Y#&C\u001cp\tw$\u001aT\u001d\u001ez,\u000eHf`*x\u0019O'\u0005qu\u001e\u001al`";
        objectArray[200] = "e#\u0014L\u0016\u0001<$X\u001fg\u0001b4\u0001\u001c0V8d_p\u000b\n2)\u000f\u001e\u0019\u0000~&";
        objectArray[201] = "\u0005\u001201\u007fM\u001e\u0003e0NU\u001e\u0011i0#y\u001e\u0014s)#t\u0011\u0014U>(H3\u0006t)/Y\u0014.r>+4BQ49*XHQ~=N";
        objectArray[202] = "_Fg|\u007fK\u0003\\2\u0002\u04d0\"Y[n;zI^B\"h";
        objectArray[203] = "\u001b3`t*MDns&,(\u01b0\u0002&{(\u0016_gy&;DY";
        objectArray[204] = "WV{`BDV[y!\u00146\u0015TvpnQ\u0012X~}C_\u0012Xwz(\u000f\u0000H~sWV^\u0004-|(\u000fP^.uXG\u0003Bsm(\fP\u0003zxD\u0006PI~\u001c";
        objectArray[205] = "{g\u00178XT$:\u0004j^1\u0544VQ6K\u0001{;\u0001bIX3V";
        objectArray[206] = "ET:RX\u0002\u0019No,\u03a6kGB;\u0016VV\u0011H`C";
        objectArray[207] = "j\u001bR.Ww6\u0001\u0007P\u01ab\u001e/\u0000\u0005nPw:\u0004\n=";
        objectArray[208] = "Q\u000fEo\u0013\u007f\n\u001e\\4+\u02ad;\u001f_1\u0015=ADN(N";
        objectArray[209] = " \fz\u0013\u0016/z\u0015sQ\u0015_w\u0003s\u0005\u0015\u0001p\u0003i\u0001ifs\u001dy\u0001Y6wWmRi";
        objectArray[210] = "\n\nbIU\u0011\rFw\u001bGp\\Zy)P\nRQjr\u0015NT\tl\u0002]\u001dHTtr";
        objectArray[211] = "zG\n\u00152\u0015,MQ@RM,VSH>\u007fx\u0012\t\u0011j(p\u0012YWbP,@MKR";
        objectArray[212] = "\u0007\u001c84\rBZ\u0005//i\u0012\u0002\u0017;>>AREaRUC\u0005\u001150\u0016\u0004ZB";
        objectArray[213] = "5\u00066QG`<M0\u0013$24\u0011-\u0005sejFui@:2\u001a-W\u001d#%\u0001";
        objectArray[214] = "w\u0004\u001d^#5)\u000fE\u0007>R'T_717\u007fNNY#=3A$[8c>TJI2/1>";
        objectArray[215] = "Pr\u001fIlv\fhJ7\u019b\u001fX1MO2g\u0004cYS";
        objectArray[216] = "\u0010fFy\u000b\u000f@<\u001a/z\u0013\u001chG{-GF5\u001b(zABcH}\u0018\u0002\u0005<\u001b";
        objectArray[217] = "J\r{nPP\u0017\u0003v1;KD\u001ekgWy\u0010]40\u0007.O\u0018z<J@\u0016\u001f6o;";
        objectArray[218] = "wXDf\u0015,`[JupvvDhq\u0014j}8\u0007 \u001ao @[r\u000es\u0010";
        objectArray[219] = "\u0002N)4\f\u001eWMs?_#\u0017/q`S\u001dR_93O@J/q`S\u001dR_93O@J/";
        objectArray[220] = "Wik.n6\fdl{%S\u000f%l>=/\t#\u0001t$9W\"px/=\u000bY";
        objectArray[221] = "\u0005n\u0016jq$\u0015hW6@-\u0001*84;7\u00067\u00024<'lo\u0002)*i\u000en\u00141\"2l?^%\u007fg\u001e/Xd#V";
        objectArray[222] = "\u000f\u000b\t{\u0002\u001b\u0019\u0000Zq:J\n\f\u0003~m\u001dPZ\\\u0012^N\u0005\b_-HEV\u0002";
        objectArray[223] = "(:\b8V'tc\u001dg1\"'x\f9]\u0010w8Sa1~wcW'Py;v\u000551";
        objectArray[224] = "F,q?~`C#m-b\u0010\"\u0001P\u0000BG:\u0000R\f\u0006)\u0014:r9v,\u001b&`%";
        objectArray[225] = "s8\u000e.rm/\"[P\u0517\u0004(}R6{dt$Gi\u001c";
        objectArray[226] = "\u0016,ybsgV<=4h\u001f\u0574M;dptE/x#/'/";
        objectArray[227] = "A\u001cW\u000f\u001aPM\u0013Re\u0012FP\u001bQ\u0019\u0014@=QH\u000fJAL]C\u000b\u0016:";
        objectArray[228] = "\u001aY\rK8wFCX5\u04be\u001eA\u001cQS1~\u001dED\fVb^M_\\<nQH5";
        objectArray[229] = "\u0001n\u0011j\u0018)\ty\u0013it>\u0003u\u0010\u007f\u0018\fW1O$t0\ri\u0014`\u00138\u001cm\u001b\u0018\u001f8\u000em\b\u007f\u0017)\nbpy\u001b0\rw\u001erN5\u000b\tL'\u00120\u0004k\u000f`Mcn";
        objectArray[230] = "_A!\u0004%[H\u001a'\u0001Y\\_\u0006y\u000f5n\u0002A\"UYTQ\u001fw\u0019+\u0004\u000bC!h7U\u000e\u001fc\u00110IX\u0014\u0019\u0007=\u0003\t\u000b%\u00195BXz";
        objectArray[231] = "\u0013\u001aSXkx\\\u001b\u0000\r\u0007m\u000e\bo\u000efk\u001e\t\u0002V~t\u000edS\nao\b\u0006\u0010M><b";
        objectArray[232] = "0lM[Q*lv\u0018%VC6,\u0014L\u0006-8*KI?|2v\u001c\u001cQr4)\u0019%";
        objectArray[233] = "&1:,W\u001fz+oR\u0507v`'gkZNuu{#";
        objectArray[234] = "$f\u001fI}u#f\u0017Ld\u0016\u01b3\fKHsxl~\u001b\u0012/.\u001d5LQ{{-eH\u001bo(\u001d";
        objectArray[235] = "k\u007fBpv?;%\u001e&\u0007(k`Gyk\u001a;,\u001d/\u0007#j Bd~$vvI\u001e";
        objectArray[236] = "\\6i>a\r\u0001/~%\u0005]Y=j4R\b\tl2X\u007fI\u0001-kg5\u0002J2";
        objectArray[237] = "'&\u0004K71{<Q5!XweL\nh*gc\rV";
        objectArray[238] = "S[z+f|\u001b\b!zX\u03d2#P/*b~\u001e\u0006%q7\u001e\u001fT$x2|\\\u0013{+XrFZ2y6`L\u0016=\u00134{\u0012\u001b(}&q^\u0014Bp7nM\u0000<-9c\u0012k";
        objectArray[239] = ")\u0011fgKmu\u000b3\u0019\u0476\u0004yR.&\u0014viToz";
        objectArray[240] = "jo\u0013mDS7a\u001e2/Hd|\u0003dCz0?\\<\u0010-2mZ9O\u0010dg\u0001l/";
        objectArray[241] = "x2L; \u0011#2T-\u0019Kq_M.f\u0016ycDe`T";
        objectArray[242] = "[nB5Ik\u001e:\u0018?LS\u0003$h~J>\u00043&=\u00154\\6VuF(\u0001.&8\u00145\t5D{SjZ_";
        objectArray[243] = "\u001c$\u000fg@;\u001fq\rk::\u000f1\u0000mV\b\\w^5\u0007_[u^:\u000b#\rr\u0002dZ_";
        Object[] objectArray2 = objectArray;
        objectArray[244] = ",+yr\u0018.<(a+s1--v4\u001e\u00162=v4\u0012+3A|'\u0003\">?!)\u000e}Uxu2\u001e!e(qx\nrU{!r\u0019(9q!8\u001dL";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoTrap.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoTrap.k[n] = clazz = Class.forName(AutoTrap.l[n]);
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
        Field field = AutoTrap.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoTrap.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoTrap.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = AutoTrap.l[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoTrap.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoTrap.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoTrap.o(clazz3, string2, clazz2)) != null) {
                    AutoTrap.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoTrap.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoTrap.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoTrap.D(356777672661841L, 0L);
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
        Method method = AutoTrap.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoTrap.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoTrap.C(l, l2);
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
                String string2 = AutoTrap.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = AutoTrap.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoTrap.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoTrap.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoTrap.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoTrap.D(356777672661841L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoTrap.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoTrap.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoTrap.D(356777672661841L, 0L);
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
            if (c == '\u00c5' || c == '\u00c2' || c == '\u00fb' || c == 'u') {
                field = AutoTrap.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoTrap.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoTrap.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoTrap" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTrap.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoTrap.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoTrap.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T add(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

