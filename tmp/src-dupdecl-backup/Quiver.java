/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Pair
 *  it.unimi.dsi.fastutil.ints.IntObjectPair
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.Pair;
import it.unimi.dsi.fastutil.ints.IntObjectPair;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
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
import java.util.Objects;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1667;
import net.minecraft.class_1675;
import net.minecraft.class_1676;
import net.minecraft.class_1753;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1811;
import net.minecraft.class_1844;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_6880;
import net.minecraft.class_745;
import net.minecraft.class_746;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import org.rusherhack.client.Rusherhack$48;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinAbstractArrow;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.BowAimbot;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.events.game.EventCancellableImpl8;
import org.rusherhack.client.impl.invoke34;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Quiver
extends ToggleableModule {
    private final BooleanSetting field96;
    private final BindSetting field495;
    private final BooleanSetting field637;
    private boolean string40;
    private class_1268 field258;
    private boolean field424;
    private final Map<class_1657, Map<class_1291, IntObjectPair<Timer>>> invoke7;
    private int string88;
    private final BooleanSetting field446;
    private IntObjectPair<class_1799> field514;
    private final Timer field271;
    private class_1293 field289;
    private final BooleanSetting string41;
    private final Map<class_1667, Pair<class_2338, class_1293>> string12;
    private final NumberSetting<Integer> field230;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    private /* synthetic */ boolean lambda$onPostPlayerUpdate$1(class_1799 object) {
        long l = a ^ 0x2C9C7CC80487L;
        Quiver module_BE1216 = object2;
        Object object2 = object;
        object = module_BE1216;
        return class_1799.method_31577((class_1799)object2, (class_1799)((Quiver)object).field514.right());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field312(EventEntity$Remove object) {
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        block29: {
            Object object6;
            int[] nArray;
            block28: {
                Object object7;
                block25: {
                    block26: {
                        Pair<class_2338, class_1293> pair;
                        Object object8;
                        Map<class_1667, Pair<class_2338, class_1293>> map;
                        block24: {
                            Object object9;
                            block23: {
                                long l = a ^ 0x126E10D073A6L;
                                nArray = AutoTotem.field156();
                                Quiver module_BE1216 = object5;
                                object5 = object;
                                object = module_BE1216;
                                object4 = ((EventEntity)object5).getEntity();
                                object9 = object4;
                                try {
                                    try {
                                        if (nArray != null) break block23;
                                        if (!(object9 instanceof class_1667)) return;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Quiver.a(class_1512);
                                    }
                                    object9 = object4;
                                }
                                catch (class_151 class_1513) {
                                    throw Quiver.a(class_1513);
                                }
                            }
                            object5 = (class_1667)object9;
                            try {
                                try {
                                    map = ((Quiver)object).string12;
                                    object8 = object5;
                                    if (nArray != null) break block24;
                                    if (!map.containsKey(object8)) return;
                                }
                                catch (class_151 class_1514) {
                                    throw Quiver.a(class_1514);
                                }
                                map = ((Quiver)object).string12;
                                object8 = object5;
                            }
                            catch (class_151 class_1515) {
                                throw Quiver.a(class_1515);
                            }
                        }
                        object4 = map.get(object8);
                        try {
                            try {
                                try {
                                    try {
                                        object7 = object5;
                                        if (nArray != null) break block25;
                                        if (!((IMixinAbstractArrow)object7).rh_invokeIsInGround()) break block26;
                                    }
                                    catch (class_151 class_1516) {
                                        throw Quiver.a(class_1516);
                                    }
                                    pair = (Pair<class_2338, class_1293>)object4.left();
                                    if (nArray != null) return;
                                }
                                catch (class_151 class_1517) {
                                    throw Quiver.a(class_1517);
                                }
                                if (pair.equals((Object)PlayerUtils.getEyeBlockPos())) {
                                    return;
                                }
                            }
                            catch (class_151 class_1518) {
                                throw Quiver.a(class_1518);
                            }
                        }
                        catch (class_151 class_1519) {
                            throw Quiver.a(class_1519);
                        }
                        pair = ((Quiver)object).string12.remove(object5);
                        return;
                    }
                    object7 = object5;
                }
                object3 = ((class_1297)object7).method_73189();
                class_243 class_2432 = ((class_1297)object7).method_18798();
                class_243 class_2433 = object3;
                Object object6 = object5;
                object6 = object5 = class_1675.method_18077(Globals.mc.field_1687, (class_1676)object6, class_2433, class_2433.method_1019(class_2432), ((class_1297)object6).method_5829().method_18804(class_2432).method_1014(1.0), (Predicate<class_1297>)((Object)((class_1937)((Object)((class_1676)((Object)((class_243)((Object)((class_238)((Object)((Predicate<class_1297>)class_12972 -> class_12972 instanceof class_1309)))))))))));
                try {
                    if (nArray != null) break block28;
                    if (object6 == null) return;
                }
                catch (class_151 class_15110) {
                    throw Quiver.a(class_15110);
                }
                object6 = object5;
            }
            object2 = object3 = ((class_3966)object6).method_17782();
            try {
                try {
                    if (nArray != null) break block29;
                    if (!(object2 instanceof class_745)) return;
                }
                catch (class_151 class_15111) {
                    throw Quiver.a(class_15111);
                }
                object2 = object3;
            }
            catch (class_151 class_15112) {
                throw Quiver.a(class_15112);
            }
        }
        object5 = (class_745)object2;
        object3 = ((Quiver)object).invoke7.getOrDefault(object5, new HashMap());
        object4 = (class_1293)object4.right();
        object3.put(((class_1293)object4).method_5579().comp_349(), IntObjectPair.of((int)((class_1293)object4).method_5584(), (Object)new Timer()));
        ((Quiver)object).invoke7.put((class_1657)object5, (Map<class_1291, IntObjectPair<Timer>>)object3);
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x13E58798D0EDL;
        Quiver module_BE1216 = this;
        Quiver module_BE12162 = this;
        module_BE12162.field424 = (3 & 4) != 0;
        module_BE12162.string40 = (5 >> 3) != 0;
        module_BE1216.field258 = null;
        module_BE1216.string88 = -1;
        this.field514 = null;
        this.field289 = null;
        this.string12.clear();
        this.invoke7.clear();
    }

    public Quiver() {
        super("Quiver", "Shoots yourself with positive potion effects", ModuleCategory.COMBAT);
        long l = a ^ 0x422A586D5A6BL;
        long unused0 = 0x2248568B327DF322L ^ l;
        long unused1 = 0x5EBE2AE5C884D6A6L ^ l;
        Quiver module_BE1216 = this;
        long unused2 = 0x5F8A86A5C208E5D6L ^ l;
        this.field637 = new BooleanSetting("Self", 3 >> 1);
        Quiver module_BE12162 = this;
        long unused3 = 0x2EFA4B3F89336331L ^ l;
        module_BE1216.field230 = new NumberSetting<Integer>("Cooldown", 3 & 4, 3 ^ 3, (int)20);
        Quiver module_BE12163 = this;
        long unused4 = 0x6D309BDA04578F06L ^ l;
        this.field446 = new BooleanSetting("WhileMoving", 5 >> 2);
        Quiver module_BE12164 = this;
        long unused5 = 0x69BE547442B40222L ^ l;
        this.string41 = new BooleanSetting("Automatic", (4 ^ 5) != 0);
        Quiver module_BE12165 = this;
        long unused6 = 0x8F5BB76F230A425L ^ l;
        this.field495 = new BindSetting("Macro", NullKey.INSTANCE).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x25831A2B1EB3L;
                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            bl = (Boolean)this.string41.getValue();
                            if (nArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Quiver.a(class_1512);
                        }
                        return (3 & 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw Quiver.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Quiver module_BE12166 = this;
        long unused7 = 0x3926DC8717864539L ^ l;
        module_BE12166.field96 = new BooleanSetting("Others", (2 & 5) != 0);
        Quiver module_BE12167 = this;
        module_BE12166.field271 = new Timer();
        Quiver module_BE12168 = this;
        module_BE12167.string12 = new HashMap<class_1667, Pair<class_2338, class_1293>>();
        Quiver module_BE12169 = this;
        this.invoke7 = new HashMap<class_1657, Map<class_1291, IntObjectPair<Timer>>>();
        this.string88 = -1;
        Setting[] settingArray = new Setting[4];
        settingArray[3 >> 2] = this.field230;
        settingArray[3 & 5] = this.field446;
        settingArray[2] = this.string41;
        settingArray[3] = this.field495;
        this.field637.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 >> 2] = this.field637;
        settingArray2[3 >> 1] = this.field96;
        this.registerSettings(settingArray2);
    }

    private boolean string111(int n) {
        boolean bl;
        block12: {
            block13: {
                int[] nArray;
                block10: {
                    int n2;
                    block11: {
                        long l = a ^ 0x518E011FD184L;
                        nArray = AutoTotem.field156();
                        n2 = n;
                        Quiver module_BE1216 = this;
                        try {
                            try {
                                bl = Globals.mc.field_1724.method_6030().method_31574(class_1802.field_8102);
                                if (nArray != null) break block10;
                                if (!bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw Quiver.a(class_1512);
                            }
                            return (2 & 5) != 0;
                        }
                        catch (class_151 class_1513) {
                            throw Quiver.a(class_1513);
                        }
                    }
                    double d = (double)class_1753.method_7722(Globals.mc.field_1724.method_6048() + n2) - 0.1;
                    bl = (d == 0.0  ? 0 : (d > 0.0 ? 1 : -1)) != 0;
                }
                try {
                    try {
                        if (nArray != null) break block12;
                        if (bl >= false) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw Quiver.a(class_1514);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw Quiver.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void field174(int n, class_1268 object) {
        block26: {
            block28: {
                class_1269 class_12692;
                block27: {
                    class_1269 class_12693;
                    class_310 class_3102;
                    int[] nArray;
                    block24: {
                        block29: {
                            Quiver module_BE1216;
                            Quiver module_BE12162;
                            block21: {
                                int n2;
                                block22: {
                                    block23: {
                                        long l = a ^ 0x3499C7F6B7FFL;
                                        nArray = AutoTotem.field156();
                                        var0_1 = var2_4;
                                        module_BE12162 = this;
                                        try {
                                            try {
                                                try {
                                                    if (var0_1 != class_1268.field_5808) break block21;
                                                    n2 = module_BE12162.string88;
                                                    if (nArray != null) break block22;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw Quiver.a(class_1512);
                                                }
                                                if (n2 != -1) break block23;
                                            }
                                            catch (class_151 class_1513) {
                                                throw Quiver.a(class_1513);
                                            }
                                            module_BE12162.string88 = InventoryUtils.getSelectedHotbarSlot();
                                        }
                                        catch (class_151 class_1514) {
                                            throw Quiver.a(class_1514);
                                        }
                                    }
                                    n2 = var1_2;
                                }
                                InventoryUtils.setHotbarSlot(n2);
                                module_BE1216 = module_BE12162;
                                break block29;
                            }
                            module_BE1216 = module_BE12162;
                            module_BE12162.string88 = -1;
                        }
                        try {
                            block25: {
                                try {
                                    try {
                                        try {
                                            module_BE1216.field424 = true;
                                            module_BE12162.field258 = var0_1;
                                            Globals.mc.field_1690.field_1904.method_23481((5 >> 3) != 0);
                                            class_3102 = Globals.mc;
                                            if (nArray != null) break block24;
                                            if (class_3102.field_1724.method_6030().method_7960()) break block25;
                                        }
                                        catch (class_151 class_1515) {
                                            throw Quiver.a(class_1515);
                                        }
                                        class_3102 = Globals.mc;
                                        if (nArray != null) break block24;
                                    }
                                    catch (class_151 class_1516) {
                                        throw Quiver.a(class_1516);
                                    }
                                    if (((IMixinLocalPlayer)((Object)class_3102.field_1724)).getUsingItemHand() == var0_1) break block26;
                                }
                                catch (class_151 class_1517) {
                                    throw Quiver.a(class_1517);
                                }
                            }
                            class_3102 = Globals.mc;
                        }
                        catch (class_151 class_1518) {
                            throw Quiver.a(class_1518);
                        }
                    }
                    class_12692 = class_12693 = class_3102.field_1761.method_2919(Globals.mc.field_1724, (class_1268)((Object)((class_1657)((Object)((class_1268)var0_1)))));
                    try {
                        try {
                            if (nArray != null) break block27;
                            if (!(class_12692 instanceof class_1269.class_9860)) break block28;
                        }
                        catch (class_151 class_1519) {
                            throw Quiver.a(class_1519);
                        }
                        class_12692 = class_12693;
                    }
                    catch (class_151 class_15110) {
                        throw Quiver.a(class_15110);
                    }
                }
                try {
                    if (((class_1269.class_9860)class_12692).comp_2909() == class_1269.class_9861.field_52427) {
                        Globals.mc.field_1724.method_6104((class_1268)var0_1);
                    }
                }
                catch (class_151 class_15111) {
                    throw Quiver.a(class_15111);
                }
                Globals.mc.field_1773.field_4012.method_3215((class_1268)var0_1);
            }
            Globals.mc.field_1724.method_6019((class_1268)var0_1);
        }
    }

    @Subscribe
    private void invoke82(EventEntity$Add object) {
        block15: {
            Object object2;
            class_2338 class_23382;
            Object object3;
            Map<class_1667, Pair<class_2338, class_1293>> map;
            Object object4;
            block16: {
                class_1297 class_12972;
                Object object5;
                int[] nArray;
                block14: {
                    class_1297 class_12973;
                    long l = a ^ 0x7ABE9F0E4EBL;
                    nArray = AutoTotem.field156();
                    Quiver module_BE1216 = object5;
                    object5 = object;
                    object = module_BE1216;
                    class_12972 = class_12973 = ((EventEntity)object5).getEntity();
                    try {
                        try {
                            if (nArray != null) break block14;
                            if (!(class_12972 instanceof class_1667)) break block15;
                        }
                        catch (class_151 class_1512) {
                            throw Quiver.a(class_1512);
                        }
                        class_12972 = class_12973;
                    }
                    catch (class_151 class_1513) {
                        throw Quiver.a(class_1513);
                    }
                }
                object5 = (class_1667)class_12972;
                try {
                    try {
                        try {
                            if (!(((class_1676)object5).method_24921() instanceof class_746)) break block15;
                            object4 = object;
                            if (nArray == null) {
                            }
                            break block16;
                        }
                        catch (class_151 class_1514) {
                            throw Quiver.a(class_1514);
                        }
                        if (((Quiver)object4).field289 == null) break block15;
                    }
                    catch (class_151 class_1515) {
                        throw Quiver.a(class_1515);
                    }
                    object4 = object;
                }
                catch (class_151 class_1516) {
                    throw Quiver.a(class_1516);
                }
            }
            try {
                map = ((Quiver)object4).string12;
                object3 = object5;
                if (PlayerUtils.getInput().hasHorizontalInput()) {
                    class_23382 = class_2338.field_10980;
                    object2 = object;
                }
            }
            catch (class_151 class_1517) {
                throw Quiver.a(class_1517);
            }
            class_23382 = PlayerUtils.getEyeBlockPos();
            object2 = object;
            map.put((class_1667)object3, (Pair<class_2338, class_1293>)Pair.of((Object)class_23382, (Object)((Quiver)object2).field289));
            ((Quiver)object).field289 = null;
        }
    }

    @Override
    public void onDisable() {
        long l = a ^ 0x3C4979BBD5CCL;
        this.field435();
    }

    private class_1657 field279() {
        block40: {
            class_310 class_3102;
            long l;
            block41: {
                Object object;
                block39: {
                    int[] nArray;
                    block34: {
                        Object object2;
                        block38: {
                            Quiver module_BE1216;
                            block35: {
                                Object object3;
                                Object object4;
                                Object object5;
                                block36: {
                                    block37: {
                                        l = a ^ 0x14DFF25606C5L;
                                        nArray = AutoTotem.field156();
                                        module_BE1216 = object3;
                                        try {
                                            try {
                                                try {
                                                    object = (Boolean)module_BE1216.field96.getValue();
                                                    if (nArray != null) break block34;
                                                    if (object) {
                                                    }
                                                    break block35;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw Quiver.a(class_1512);
                                                }
                                                object = Quiver.e("\u00cc", (Object)Quiver.e("\u00cc", (Object)Quiver.e("m", (Object)Globals.mc, (long)1543266510537740810L, (long)l), (long)1542087912558998710L, (long)l), (Object)Quiver.e("A", (long)1543907504333766279L, (long)l), (long)1542759939084821565L, (long)l);
                                                if (nArray != null) break block34;
                                            }
                                            catch (class_151 class_1513) {
                                                throw Quiver.a(class_1513);
                                            }
                                            if (object) {
                                            }
                                            break block35;
                                        }
                                        catch (class_151 class_1514) {
                                            throw Quiver.a(class_1514);
                                        }
                                        object4 = object5 = Quiver.e("\u00cc", (Object)BowAimbot.invoke25, (long)1542284574523468451L, (long)l);
                                        try {
                                            if (nArray != null) break block36;
                                            if (!(object4 instanceof class_1657)) break block37;
                                        }
                                        catch (class_151 class_1515) {
                                            throw Quiver.a(class_1515);
                                        }
                                        object3 = (class_1657)object5;
                                        return object3;
                                    }
                                    object4 = Quiver.e("\u00cc", (Object)BowAimbot.invoke25, (long)1542284574523468451L, (long)l);
                                }
                                try {
                                    if (object4 != null) {
                                        return null;
                                    }
                                }
                                catch (class_151 class_1516) {
                                    throw Quiver.a(class_1516);
                                }
                                object3 = Quiver.e("\u00e9", (Object)Quiver.e("m", (Object)Globals.mc, (long)1543266510537740810L, (long)l), (2 & 5) != 0, (int)150, (long)1518662821798082617L, (long)l);
                                object2 = object3;
                                try {
                                    if (nArray != null) break block38;
                                    if (object2 != null) {
                                    }
                                    break block35;
                                }
                                catch (class_151 class_1517) {
                                    throw Quiver.a(class_1517);
                                }
                                object3 = ((Rusherhack$48)object3).invoke69();
                                try {
                                    object = object3 instanceof class_3966;
                                    if (nArray != null) break block34;
                                    if (!object) break block35;
                                }
                                catch (class_151 class_1518) {
                                    throw Quiver.a(class_1518);
                                }
                                object5 = (class_3966)object3;
                                object3 = Quiver.e("\u00cc", (Object)object5, (long)1548469723367500412L, (long)l);
                                try {
                                    try {
                                        object = object3 instanceof class_1657;
                                        if (nArray != null) break block34;
                                        if (!object) break block35;
                                    }
                                    catch (class_151 class_1519) {
                                        throw Quiver.a(class_1519);
                                    }
                                    return (class_1657)object3;
                                }
                                catch (class_151 class_15110) {
                                    throw Quiver.a(class_15110);
                                }
                            }
                            object2 = module_BE1216.field637.getValue();
                        }
                        object = (Boolean)object2;
                    }
                    try {
                        try {
                            try {
                                if (nArray != null) break block39;
                                if (object) {
                                }
                                break block40;
                            }
                            catch (class_151 class_15111) {
                                throw Quiver.a(class_15111);
                            }
                            class_3102 = Globals.mc;
                            if (nArray == null) {
                            }
                            break block41;
                        }
                        catch (class_151 class_15112) {
                            throw Quiver.a(class_15112);
                        }
                        object = class_3102.field_1761.method_2920().method_8388();
                    }
                    catch (class_151 class_15113) {
                        throw Quiver.a(class_15113);
                    }
                }
                if (!object) break block40;
                class_3102 = Globals.mc;
            }
            return Quiver.e("m", (Object)class_3102, (long)1543266510537740810L, (long)l);
        }
        return null;
    }

    @Subscribe
    private void field547(EventCancellableImpl8 object) {
        block9: {
            boolean bl;
            block8: {
                long l = a ^ 0x50F3CEA397D3L;
                int[] nArray = AutoTotem.field156();
                Quiver module_BE1216 = object2;
                Object object2 = object;
                object = module_BE1216;
                try {
                    try {
                        bl = ((Quiver)object).field424;
                        if (nArray != null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw Quiver.a(class_1512);
                    }
                    bl = Globals.mc.field_1724.method_6030().method_31574(class_1802.field_8102);
                }
                catch (class_151 class_1513) {
                    throw Quiver.a(class_1513);
                }
            }
            try {
                if (bl) {
                    ((EventCancellable)object2).setCancelled((3 & 5) != 0);
                }
            }
            catch (class_151 class_1514) {
                throw Quiver.a(class_1514);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean field415(class_1657 class_16572, class_6880<class_1291> class_68802) {
        Quiver module_BE1216;
        Map<class_1291, IntObjectPair<Timer>> map;
        boolean bl;
        Quiver module_BE12162;
        block27: {
            class_1291 class_12912;
            Map<class_1291, IntObjectPair<Timer>> map2;
            int[] nArray;
            block25: {
                block24: {
                    Object object;
                    block22: {
                        long l = a ^ 0x78C8199D2517L;
                        nArray = AutoTotem.field156();
                        module_BE12162 = this;
                        try {
                            try {
                                object = class_16572;
                                if (nArray != null) break block22;
                                if (object instanceof class_746) {
                                    return Globals.mc.field_1724.method_6059(class_68802);
                                }
                            }
                            catch (class_151 class_1512) {
                                throw Quiver.a(class_1512);
                            }
                        }
                        catch (class_151 class_1513) {
                            throw Quiver.a(class_1513);
                        }
                        object = module_BE12162.invoke7.get(class_16572);
                    }
                    map2 = this = (Map)object;
                    try {
                        if (nArray != null) break block24;
                        if (map2 == null) return false;
                    }
                    catch (class_151 class_1514) {
                        throw Quiver.a(class_1514);
                    }
                    map2 = this;
                }
                try {
                    try {
                        class_12912 = class_68802.comp_349();
                        if (nArray != null) break block25;
                        if (!map2.containsKey(class_12912)) {
                            return false;
                        }
                    }
                    catch (class_151 class_1515) {
                        throw Quiver.a(class_1515);
                    }
                }
                catch (class_151 class_1516) {
                    throw Quiver.a(class_1516);
                }
                map2 = this;
                class_12912 = class_68802.comp_349();
            }
            IntObjectPair intObjectPair = (IntObjectPair)map2.get(class_12912);
            int n = intObjectPair.leftInt();
            try {
                try {
                    bl = ((Timer)intObjectPair.right()).ticksPassed(n);
                    if (nArray != null) break block27;
                    if (!bl) {
                        return (3 & 5) != 0;
                    }
                }
                catch (class_151 class_1517) {
                    throw Quiver.a(class_1517);
                }
            }
            catch (class_151 class_1518) {
                throw Quiver.a(class_1518);
            }
            try {
                Map<class_1291, IntObjectPair<Timer>> map3 = this;
                map = map3;
                map3.remove(class_68802.comp_349());
                if (nArray != null) return false;
                bl = map.isEmpty();
            }
            catch (class_151 class_1519) {
                throw Quiver.a(class_1519);
            }
        }
        try {
            module_BE1216 = module_BE12162;
            if (bl) {
                module_BE1216.invoke7.remove(class_16572);
                return false;
            }
        }
        catch (class_151 class_15110) {
            throw Quiver.a(class_15110);
        }
        map = module_BE1216.invoke7.put(class_16572, this);
        return false;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean field180(class_1657 class_16572) {
        int n;
        int n2;
        int[] nArray;
        Predicate<class_1799> predicate;
        Quiver module_BE1216;
        long l;
        block49: {
            block50: {
                int n3;
                block51: {
                    block52: {
                        int n4;
                        block55: {
                            block54: {
                                block53: {
                                    block45: {
                                        Predicate<class_1799> predicate2;
                                        block46: {
                                            Object object2;
                                            block47: {
                                                l = a ^ 0x5FDE3F06819BL;
                                                module_BE1216 = this;
                                                module_BE1216.string12.entrySet().removeIf(object -> {
                                                    boolean bl;
                                                    int[] nArray;
                                                    block12: {
                                                        long l = a ^ 0x2717B7180879L;
                                                        Object object2 = object;
                                                        object = (class_1667)object2.getKey();
                                                        nArray = AutoTotem.field156();
                                                        class_2338 class_23382 = (class_2338)((Pair)object2.getValue()).left();
                                                        try {
                                                            block13: {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            bl = ((IMixinAbstractArrow)object).rh_invokeIsInGround();
                                                                            if (nArray != null) break block12;
                                                                            if (bl) break block13;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw Quiver.a(class_1512);
                                                                        }
                                                                        bl = ((class_1297)object).method_31481();
                                                                        if (nArray != null) return bl;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw Quiver.a(class_1513);
                                                                    }
                                                                    if (!bl) return false;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw Quiver.a(class_1514);
                                                                }
                                                            }
                                                            bl = class_23382.equals(PlayerUtils.getEyeBlockPos());
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw Quiver.a(class_1515);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (nArray != null) return bl;
                                                            if (bl) return false;
                                                            return (2 ^ 3) != 0;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw Quiver.a(class_1516);
                                                        }
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw Quiver.a(class_1517);
                                                    }
                                                });
                                                predicate2 = ((class_1811)class_1802.field_8102).method_20310();
                                                predicate = ((class_1811)class_1802.field_8102).method_19268();
                                                CallSite callSite = -999;
                                                nArray = AutoTotem.field156();
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                n2 = predicate2.test(Globals.mc.field_1724.method_6079());
                                                                if (nArray != null) break block45;
                                                                if (n2 == 0) break block46;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw Quiver.a(class_1512);
                                                            }
                                                            object2 = module_BE1216.string123(Globals.mc.field_1724.method_6079(), (class_1657)((Object)((class_1799)((Object)((class_1657)var1_5)))));
                                                            if (nArray != null) break block47;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw Quiver.a(class_1513);
                                                        }
                                                        if (object2 != 0) {
                                                            return 5 >> 2 != 0;
                                                        }
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw Quiver.a(class_1514);
                                                    }
                                                }
                                                catch (class_151 class_1515) {
                                                    throw Quiver.a(class_1515);
                                                }
                                                object2 = 45;
                                            }
                                            n4 = object2;
                                        }
                                        n2 = predicate2.test(Globals.mc.field_1724.method_6047());
                                    }
                                    try {
                                        Object object3;
                                        int n5;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (nArray != null) break block49;
                                                            if (n2 == 0) break block50;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw Quiver.a(class_1516);
                                                        }
                                                        n3 = module_BE1216.string123(Globals.mc.field_1724.method_6047(), (class_1657)((Object)((class_1799)((Object)((class_1657)var1_5)))));
                                                        if (nArray != null) break block51;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw Quiver.a(class_1517);
                                                    }
                                                    if (n3 == 0) break block52;
                                                }
                                                catch (class_151 class_1518) {
                                                    throw Quiver.a(class_1518);
                                                }
                                                n5 = n4;
                                                object3 = -999;
                                                if (nArray != null) return n5 != 0;
                                            }
                                            catch (class_151 class_1519) {
                                                throw Quiver.a(class_1519);
                                            }
                                            if (n5 != object3) break block53;
                                        }
                                        catch (class_151 class_15110) {
                                            throw Quiver.a(class_15110);
                                        }
                                        int n6 = 2 ^ 3;
                                        object3 = n6;
                                        n5 = n6;
                                        return n5 != 0;
                                    }
                                    catch (class_151 class_15111) {
                                        throw Quiver.a(class_15111);
                                    }
                                }
                                try {
                                    Quiver module_BE12162;
                                    try {
                                        module_BE12162 = module_BE1216;
                                        if (nArray != null) break block54;
                                        if (module_BE12162.field514 != null) break block55;
                                    }
                                    catch (class_151 class_15112) {
                                        throw Quiver.a(class_15112);
                                    }
                                    module_BE12162 = module_BE1216;
                                }
                                catch (class_151 class_15113) {
                                    throw Quiver.a(class_15113);
                                }
                            }
                            int n7 = n4;
                            module_BE12162.field514 = IntObjectPair.of((int)n7, (Object)Globals.mc.field_1724.field_7498.method_7611(n7).method_7677());
                        }
                        InventoryUtils.swapSlots(n4, InventoryUtils.getSelectedHotbarSlot());
                        return (5 >> 2) != 0;
                    }
                    n3 = InventoryUtils.getSelectedHotbarSlot() + 36;
                }
                int n8 = n3;
            }
            n2 = 0;
        }
        int n9 = n = n2;
        while (true) {
            block56: {
                int n10;
                int n11;
                block57: {
                    block58: {
                        block61: {
                            block60: {
                                block59: {
                                    if (n9 >= Globals.mc.field_1724.method_31548().method_5439()) {
                                        return 0 != 0;
                                    }
                                    class_1799 class_17992 = Globals.mc.field_1724.method_31548().method_5438(n);
                                    try {
                                        Object object4;
                                        int n12;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                n9 = predicate.test(class_17992);
                                                                if (nArray != null) return n9 != 0;
                                                                if (nArray != null) continue;
                                                            }
                                                            catch (class_151 class_15114) {
                                                                throw Quiver.a(class_15114);
                                                            }
                                                            if (n9 == 0) break block56;
                                                        }
                                                        catch (class_151 class_15115) {
                                                            throw Quiver.a(class_15115);
                                                        }
                                                        n11 = module_BE1216.string123(class_17992, (class_1657)((Object)((class_1799)((Object)((class_1657)var1_5)))));
                                                        if (nArray != null) break block57;
                                                    }
                                                    catch (class_151 class_15116) {
                                                        throw Quiver.a(class_15116);
                                                    }
                                                    if (n11 == 0) break block58;
                                                }
                                                catch (class_151 class_15117) {
                                                    throw Quiver.a(class_15117);
                                                }
                                                n12 = n10;
                                                object4 = -999;
                                                if (nArray != null) return n12 != 0;
                                            }
                                            catch (class_151 class_15118) {
                                                throw Quiver.a(class_15118);
                                            }
                                            if (n12 != object4) break block59;
                                        }
                                        catch (class_151 class_15119) {
                                            throw Quiver.a(class_15119);
                                        }
                                        int n13 = 3 >> 1;
                                        object4 = n13;
                                        n12 = n13;
                                        return n12 != 0;
                                    }
                                    catch (class_151 class_15120) {
                                        throw Quiver.a(class_15120);
                                    }
                                }
                                try {
                                    Quiver module_BE12163;
                                    try {
                                        module_BE12163 = module_BE1216;
                                        if (nArray != null) break block60;
                                        if (module_BE12163.field514 != null) break block61;
                                    }
                                    catch (class_151 class_15121) {
                                        throw Quiver.a(class_15121);
                                    }
                                    module_BE12163 = module_BE1216;
                                }
                                catch (class_151 class_15122) {
                                    throw Quiver.a(class_15122);
                                }
                            }
                            int n14 = n10;
                            module_BE12163.field514 = IntObjectPair.of((int)n14, (Object)Globals.mc.field_1724.field_7498.method_7611(n14).method_7677());
                        }
                        InventoryUtils.swapSlots(n10, n);
                        return (3 >> 1) != 0;
                    }
                    n11 = InventoryUtils.hotbarToInvSlot(n);
                }
                n10 = n11;
            }
            n9 = ++n;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe(stage=Stage.POST, priority=-100)
    private void string100(EventPlayerUpdate var1_3) {

    }
    @Subscribe
    private void invoke109(EventUpdate eventUpdate) {
        block14: {
            float f;
            float f2;
            block15: {
                int[] nArray;
                block16: {
                    block13: {
                        boolean bl;
                        block12: {
                            long l = a ^ 0x781C5988A191L;
                            nArray = AutoTotem.field156();
                            Quiver module_BE1216 = class_2432;
                            try {
                                try {
                                    bl = module_BE1216.field424;
                                    if (nArray != null) break block12;
                                    if (bl) {
                                    }
                                    break block13;
                                }
                                catch (class_151 class_1512) {
                                    throw Quiver.a(class_1512);
                                }
                                bl = module_BE1216.string111(4 ^ 5);
                            }
                            catch (class_151 class_1513) {
                                throw Quiver.a(class_1513);
                            }
                        }
                        if (bl) break block16;
                    }
                    return;
                }
                f2 = Globals.mc.field_1724.method_36454();
                f = -90.0f;
                try {
                    if (nArray != null) break block14;
                    if (PlayerUtils.getInput().hasHorizontalInput()) {
                    }
                    break block15;
                }
                catch (class_151 class_1514) {
                    throw Quiver.a(class_1514);
                }
                class_243 class_2432 = Globals.mc.field_1724.method_18798();
                f2 = RotationUtils.getRotations(new class_243(Globals.mc.field_1724.method_23317() + class_2432.field_1352, Globals.mc.field_1724.method_23318(), Globals.mc.field_1724.method_23321() + class_2432.field_1350))[5 >> 3];
                f = -60.0f;
            }
            RusherHackAPI.getRotationManager().updateRotation(f2, f);
        }
    }

    private boolean string123(class_1799 object, class_1657 class_16572) {
        boolean bl;
        boolean bl2;
        block48: {
            block50: {
                class_6880<class_1291> class_68803;
                int[] nArray;
                block47: {
                    boolean bl3;
                    Quiver module_BE1216;
                    block46: {
                        boolean bl4;
                        Quiver module_BE12162;
                        block42: {
                            block43: {
                                boolean bl5;
                                block44: {
                                    block45: {
                                        class_6880<class_1291> class_68802;
                                        block40: {
                                            block41: {
                                                class_9331<class_1844> class_93312;
                                                Object object2;
                                                block38: {
                                                    block39: {
                                                        long l = a ^ 0x3306375ADEF0L;
                                                        nArray = AutoTotem.field156();
                                                        module_BE12162 = class_68803;
                                                        try {
                                                            try {
                                                                object2 = object;
                                                                class_93312 = class_9334.field_49651;
                                                                if (nArray != null) break block38;
                                                                if (!object2.method_57826(class_93312)) {
                                                                }
                                                                break block39;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw Quiver.a(class_1512);
                                                            }
                                                            return (3 ^ 3) != 0;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw Quiver.a(class_1513);
                                                        }
                                                    }
                                                    object2 = object;
                                                    class_93312 = class_9334.field_49651;
                                                }
                                                object = object2.method_58694(class_93312);
                                                class_68803 = new ArrayList();
                                                try {
                                                    try {
                                                        Iterable<class_1293> iterable = ((class_1844)object).method_57397();
                                                        class_6880<class_1291> class_68804 = class_68803;
                                                        Objects.requireNonNull(class_68804);
                                                        iterable.forEach(((List)((Object)class_68804))::add);
                                                        class_68802 = class_68803;
                                                        if (nArray != null) break block40;
                                                        if (class_68802.size() != (3 & 5)) {
                                                        }
                                                        break block41;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw Quiver.a(class_1514);
                                                    }
                                                    return (3 >> 2) != 0;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw Quiver.a(class_1515);
                                                }
                                            }
                                            class_68802 = class_68803.get(3 & 4);
                                        }
                                        object = (class_1293)((Object)class_68802);
                                        class_68803 = ((class_1293)object).method_5579();
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        bl4 = class_68803.comp_349().method_5561();
                                                        if (nArray != null) break block42;
                                                        if (!bl4) break block43;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw Quiver.a(class_1516);
                                                    }
                                                    bl5 = class_16572 instanceof class_746;
                                                    if (nArray != null) break block44;
                                                }
                                                catch (class_151 class_1517) {
                                                    throw Quiver.a(class_1517);
                                                }
                                                if (!bl5) {
                                                }
                                                break block45;
                                            }
                                            catch (class_151 class_1518) {
                                                throw Quiver.a(class_1518);
                                            }
                                            return (3 >> 1) != 0;
                                        }
                                        catch (class_151 class_1519) {
                                            throw Quiver.a(class_1519);
                                        }
                                    }
                                    bl5 = false;
                                }
                                return bl5;
                            }
                            try {
                                module_BE1216 = module_BE12162;
                                if (nArray != null) break block46;
                                bl4 = module_BE1216.field415(class_16572, (class_6880<class_1291>)((Object)((class_1657)((Object)class_68803))));
                            }
                            catch (class_151 class_15110) {
                                throw Quiver.a(class_15110);
                            }
                        }
                        try {
                            if (bl4) {
                                return (2 & 5) != 0;
                            }
                        }
                        catch (class_151 class_15111) {
                            throw Quiver.a(class_15111);
                        }
                        module_BE1216 = module_BE12162;
                    }
                    Iterator<Pair<class_2338, class_1293>> iterator = module_BE1216.string12.values().iterator();
                    block30: while (true) {
                        if (!iterator.hasNext()) break block47;
                        class_1293 class_12932 = (class_1293)iterator.next().right();
                        bl3 = class_68803.equals(class_12932.method_5579());
                        do {
                            if (!bl3) continue block30;
                            bl3 = (3 >> 2) != 0;
                        } while (nArray != null);
                        break;
                    }
                    return bl3;
                }
                try {
                    block49: {
                        try {
                            try {
                                try {
                                    module_BE12162.field289 = object;
                                    boolean bl = class_68803.comp_349().method_5573();
                                    bl = class_16572 instanceof class_746;
                                    if (nArray != null) break block48;
                                    if (!bl) {
                                    }
                                    break block49;
                                }
                                catch (class_151 class_15112) {
                                    throw Quiver.a(class_15112);
                                }
                                bl = RusherHackAPI.getRelationManager().isFriend(class_16572);
                                if (nArray != null) break block48;
                            }
                            catch (class_151 class_15113) {
                                throw Quiver.a(class_15113);
                            }
                            if (!bl) break block50;
                        }
                        catch (class_151 class_15114) {
                            throw Quiver.a(class_15114);
                        }
                    }
                    bl = true;
                    break block48;
                }
                catch (class_151 class_15115) {
                    throw Quiver.a(class_15115);
                }
            }
            bl = false;
        }
        try {
            if (bl2 == bl) {
                return (3 & 5) != 0;
            }
        }
        catch (class_151 class_15116) {
            throw Quiver.a(class_15116);
        }
        return false;
    }

    private void string127() {
        block16: {
            class_310 class_3102;
            Quiver module_BE1216;
            block17: {
                boolean bl;
                block15: {
                    long l = a ^ 0x16033C99DD9L;
                    int[] nArray = AutoTotem.field156();
                    module_BE1216 = class_17992;
                    try {
                        if (!module_BE1216.field424) {
                            return;
                        }
                    }
                    catch (class_151 class_1512) {
                        throw Quiver.a(class_1512);
                    }
                    class_1799 class_17992 = Globals.mc.field_1724.method_6030();
                    try {
                        try {
                            try {
                                bl = class_17992.method_31574(class_1802.field_8102);
                                if (nArray != null) break block15;
                                if (bl) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1513) {
                                throw Quiver.a(class_1513);
                            }
                            class_3102 = Globals.mc;
                            if (nArray == null) {
                            }
                            break block17;
                        }
                        catch (class_151 class_1514) {
                            throw Quiver.a(class_1514);
                        }
                        bl = class_3102.field_1724.method_24518(class_17992.method_7909());
                    }
                    catch (class_151 class_1515) {
                        throw Quiver.a(class_1515);
                    }
                }
                if (!bl) break block16;
                class_3102 = Globals.mc;
            }
            class_3102.field_1761.method_2897(Globals.mc.field_1724);
            module_BE1216.field271.reset();
        }
        module_BE1216.field424 = 5 >> 3;
        module_BE1216.field258 = null;
    }

    private void field435() {
        block10: {
            block12: {
                Quiver module_BE1216;
                block11: {
                    long l = a ^ 0x642D4BB6A146L;
                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            try {
                                try {
                                    if (nArray != null) break block10;
                                    if (Globals.mc.field_1724 == null) break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw Quiver.a(class_1512);
                                }
                                module_BE1216 = this;
                                if (nArray == null) {
                                }
                                break block12;
                            }
                            catch (class_151 class_1513) {
                                throw Quiver.a(class_1513);
                            }
                            if (module_BE1216.string88 != -1) {
                            }
                            break block11;
                        }
                        catch (class_151 class_1514) {
                            throw Quiver.a(class_1514);
                        }
                        InventoryUtils.setHotbarSlot(this.string88);
                    }
                    catch (class_151 class_1515) {
                        throw Quiver.a(class_1515);
                    }
                }
                module_BE1216 = this;
            }
            Quiver module_BE1216 = this;
            this.field424 = (3 >> 2) != 0;
            module_BE1216.field258 = null;
            module_BE1216.string88 = -1;
            module_BE1216.field289 = null;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x275C;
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
                throw new RuntimeException("org/rusherhack/client/impl/Quiver", exception);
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
            Quiver.c[n2] = Quiver.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Quiver.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Quiver" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3552;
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
                throw new RuntimeException("org/rusherhack/client/impl/Quiver", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Quiver.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Quiver.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Quiver" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 59;
            case 1 -> 14;
            case 2 -> 15;
            case 3 -> 56;
            case 4 -> 33;
            case 5 -> 12;
            case 6 -> 53;
            case 7 -> 18;
            case 8 -> 16;
            case 9 -> 34;
            case 10 -> 35;
            case 11 -> 46;
            case 12 -> 22;
            case 13 -> 32;
            case 14 -> 1;
            case 15 -> 20;
            case 16 -> 55;
            case 17 -> 3;
            case 18 -> 60;
            case 19 -> 2;
            case 20 -> 51;
            case 21 -> 54;
            case 22 -> 21;
            case 23 -> 24;
            case 24 -> 40;
            case 25 -> 4;
            case 26 -> 41;
            case 27 -> 39;
            case 28 -> 58;
            case 29 -> 9;
            case 30 -> 63;
            case 31 -> 61;
            case 32 -> 44;
            case 33 -> 50;
            case 34 -> 19;
            case 35 -> 17;
            case 36 -> 26;
            case 37 -> 43;
            case 38 -> 25;
            case 39 -> 11;
            case 40 -> 6;
            case 41 -> 47;
            case 42 -> 8;
            case 43 -> 27;
            case 44 -> 38;
            case 45 -> 30;
            case 46 -> 45;
            case 47 -> 13;
            case 48 -> 0;
            case 49 -> 42;
            case 50 -> 5;
            case 51 -> 49;
            case 52 -> 48;
            case 53 -> 31;
            case 54 -> 62;
            case 55 -> 29;
            case 56 -> 23;
            case 57 -> 28;
            case 58 -> 52;
            case 59 -> 7;
            case 60 -> 36;
            case 61 -> 37;
            case 62 -> 57;
            default -> 10;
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
        Quiver.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "'0ix\u000e=;*k$\u0014)+) 5\u0010!-,zx\u0015%8. \u03d9";
        objectArray[1] = "\u0018\u0013^(W(\u0018\u0013It['\u0002XIj[2\u0005)\u001b3\u000b";
        objectArray[2] = "U.f0#\u001aU.ql/\u0015Oeqr/\u0000H\u0014$&vC";
        objectArray[3] = " \u001a\u0001\u0012qQ+\u0015\u0010]\u0010_ \u001e\u0014\u0007";
        objectArray[4] = "k\u0019)Y\r\u001eu\u00113\u0016n\nq";
        objectArray[5] = Boolean.TYPE;
        Quiver.k[5] = "java/lang/Boolean";
        objectArray[6] = "5D\u0015\u001a%C)^\u0017F?W9]\\W8D?\u0018\u0007@>Z)\u0018&]:S(";
        objectArray[7] = Integer.TYPE;
        Quiver.k[7] = "java/lang/Integer";
        objectArray[8] = "+t\u000b \u0010%+t\u001c|\u001c*1?\u001cb\u001c?6NL?M";
        objectArray[9] = "\u00102cr \u000f\u00102t.,\u0000\nyt0,\u0015\r\b h{";
        objectArray[10] = "\u0013M\u0002'q)\u0017P\u00026l)T_M!k5\u000eP@|v.\u000eJ\u0002\u001bq45[F7|4*XE ";
        objectArray[11] = "X5\u0012>g>D/\u0010b}*T,[sy\"R)\u0001>|&G+[\u01bd";
        objectArray[12] = "]L";
        objectArray[13] = "21/c\u00075.+-?\u001d!>(f.\u0019)8-<c\u001404m\u000f!\u001a\"</;";
        objectArray[14] = ")=cB]4)=t\u001eQ;3vt\u0000Q.4\u0007&^\u0006e";
        objectArray[15] = "iD\u0013g ju^\u0011;:~e]Z*=mc\u0018\u0016 <{(]\u00110|VMS\r";
        objectArray[16] = " />\u000b?R<5<W%F,6wF!N*3-\u000b,W&s,Q$K<s\u0010K;B!)6W4r;45V";
        objectArray[17] = Void.TYPE;
        Quiver.k[17] = "java/lang/Void";
        objectArray[18] = "(4d:4l(4sf8c2\u007fsx8v5\u000e!#`<";
        objectArray[19] = "vQ/f\n\njK-:\u0010\u001ezHf+\u0014\u0016|M<f\u0011\u0012iOf\u027a";
        objectArray[20] = "?g\\h}\\?gK4qS%,K*qF\"]\u0019q)\u0007";
        objectArray[21] = "\u000e\u007f\u007fz_~\u0012e}&Ej\u0002f67By\u0004#k1Y\u007f\bc\u007fz~n\u0015yq:J";
        objectArray[22] = "H\u0015Z\u000et{T\u000fXRnoD\f\u0013CjgB\tI\u000eg~NINErzN\tZ\u000eDgI\u0003nErzN\tZ";
        objectArray[23] = "1\u0005A[2\u00141\u0005V\u0007>\u001b+NV\u0019>\u000e,?\u0004CjJ";
        objectArray[24] = "[E.\u0010w^G_,LmJW\\g]jYQ\u0019:[q_]Y.\u0010GD[[,_kxQC=WkL";
        objectArray[25] = "du3y}/oz\"6\u001a-zq\"}!";
        objectArray[26] = "\t~\u0016j$x\u0002q\u0007%H{\fs\u0005jd";
        objectArray[27] = "3oe%\u0016\u0005/ugy\f\u0011?v,h\u000b\u000293qn\u0010\u00045se%*\u00051\u007fgy7\u0015(ike\u0003";
        objectArray[28] = "\u0011\u0001Dl7@\u0011\u0001S0;O\u000bJS.;Z\f;\u0001zj\u001b";
        objectArray[29] = "XH\u0000\r8\u0019DR\u0002Q\"\rTQI@&\u0005RT\u0013\r+\u001c^\u0014\u0012W#\u0000D\u00147O+\u0015RH2W#\u0000D";
        objectArray[30] = "t,4(\u0005Sh66t\u001fGx5}e\u001bO~0'(\u0016Vrp&r\u001eJhp<d\u001dCx* ('Jz'6t>Hk+'";
        objectArray[31] = "O^gtR|QV};\u001a|K\\e|\u0013g\u000bocp\u0018`F^ep";
        objectArray[32] = "\u0006<b-\u007f@\u0006<uqsO\u001cwuosZ\u001b\u0006'5$\u001e";
        objectArray[33] = "Uw3FAkUw$\u001aMdO<$\u0004MqHMvZ\u00155";
        objectArray[34] = "\u001e5@!?t\u0002/B}%`\u0012,\tl!h\u0014)S!,q\u0018iBy(o\u00054\tx\"s\u001d#\tJ;d\u001f3ba9h\u0005>";
        objectArray[35] = "`CUk\u001f8`CB7\u00137z\bB)\u0013\"}y\u0013vAi";
        objectArray[36] = "E\u0018d\u0005\u0004\fA\u0005d\u0014\u0019\f\u0002\n+\u0003\u001e\u0010X\u0005&^:\u0004E\u001e";
        objectArray[37] = "\u000fm\n-L]\u000fm\u001dq@R\u0015&\u001do@G\u0012WO1\u0018\u0007";
        objectArray[38] = "7\"sgHS7\"d;D\\-id%DI*\u00181z\u0013";
        objectArray[39] = "ggS1\fQ{}Qm\u0016Ek~\u001a|\u0011Vm;Qi\u001bJ|;@f\u000eA&PBz\u0010PKtZ|\u001bHdtVs\u001b";
        objectArray[40] = "\u001eYW\u0017H\u000f7`K\rJS-t[\u000e\u0001B*g]K\\D1aQ\u000bH\u000f\u0016pL\u0011FO\".";
        objectArray[41] = "w9#d\u0014Tk#!8\u000e@{ j)\nH}%0d\u0007Qqe\"/\u0007Um9!d\u000bN|>(/Hlw/1&\u0003by?!-\tSa";
        objectArray[42] = "0a[6.\u0005,{Yj4\u0011<x\u0012{0\u0019:}H6=\u00006=Z}=\u0004*aY6?\u001f2~]v8^>a[6\u001e\u001c0pWJ9\u0016:aYv?\u0015";
        objectArray[43] = "!\t2\u000f|\u001b*\u0006#@\u0001\u00039\u0001*\t";
        objectArray[44] = "6Ar\f@C*[pPZW:X;A^_<]a\fSF0\u001dsGSB,Ap\f_Y=FyG\u001c{6W`NW";
        objectArray[45] = "Ep8CB\u0016lI$Y@Jv]4Z\u000b[qN2\u001fV]jH>_B\u0016MY#ELVy\u0007";
        objectArray[46] = "\u00014\u0004lB\u0000\u001d.\u00060X\u0014\r-M!_\u0007\u000bh\u0000-]\u0018\u000f(\u0007lQ\u0007\t3\u000e'^\u0001@\u0015\u00170Y\u001b\t\u0005\u00022D\u0000\u001c#";
        objectArray[47] = "k\u0012d4\u0004\u0004u\u001a~{L\u0004o\u0010f<E\u001f/1}:F\u0014`\u001dA Z\u0001m\u001aw'";
        objectArray[48] = "^\u0017B$LXB\r@xVLR\u000e\u000biQ_TKGcPI\u001f\u000e@s\u0010cD\tIA[T";
        objectArray[49] = "#\u0010}8\u0010s#\u0010jd\u001c|9[jz\u001ci>*8.I.";
        objectArray[50] = "\bv{L,r\u0003yj\u0003Kj\u0007elOn{";
        objectArray[51] = "pbJ8\u0000Xpb]d\fWj)]z\fBmX\u000f$T\u0000";
        objectArray[52] = "\u0011\u0018\u0010\u000f6D\u0011\u0018\u0007S:K\u000bS\u0007M:^\f\"]\u0012h\u0019";
        objectArray[53] = "=>U#Z\r=>B\u007fV\u0002'uBaV\u0017 \u0004\u0018>\u0004U";
        objectArray[54] = "MK&M@7SC<\u0002! MO3X\u001d";
        objectArray[55] = "{\u0004\u001cl(#e\f\u0006#E9}\t\u000fnr?~\u000b";
        objectArray[56] = "?\u0015}\t0)#\u000f\u007fU*=3\f4D.55\tn\t#,9IHR145\u0015RF!7\u00117S";
        objectArray[57] = "!1w3(@=+uo2T-(>~6\\+-d3;E'mcd)A+.>T\bP\"\"dt5[\u0003\"~|=P<";
        objectArray[58] = "Q\u001b\u0000pz\nO\u0013\u001a?\u0018\u0016H\u000e";
        objectArray[59] = "\u007fl\u0007\u001evpad\u001dQ\u0011qp\u007f\u0010\u000b7w";
        objectArray[60] = "ykV@,PgcL\u000fdP}iTHmK=IOOqP~oR";
        objectArray[61] = "\u0018N]\u0019gt\u0018NJEk{\u0002\u0005J[kn\u0005t\u001a\u000e<+";
        objectArray[62] = "g\u001a7\u001cb%{\u00005@x1k\u0003~Q|9m\u0006$\u001cy=x\u0004~S";
        objectArray[63] = "Qf\u0019kQbQf\u000e7]mK-\u000e)]xL\\\\|\u000f?";
        objectArray[64] = "Jq65jgVk4ipsFh\u007fxt{@m%5\u046f";
        objectArray[65] = "\u001c\fJ\u0011?\u0003\u001c\f]M3\f\u0006G]S3\u0019\u00016\f\fk";
        objectArray[66] = "#~eBQW#~r\u001e]X95r\u0000]M>D _\f\u0007";
        objectArray[67] = "`=1`\u0014\u0010|'3<\u000e\u0004l$x-\n\fj!\"`\u02c1";
        objectArray[68] = ",q:/w\u007f2y `\u0014k64\t -x?";
        objectArray[69] = "7Ia!%-+Sc}?9;P(l;1=Ur!6(1\u0015gl4=+Hi}$v=Urf#!vrKf/16zd|#*9XrN%*7L";
        objectArray[70] = "*|\u000fZO*6f\r\u0006U>&eF\u0017Q6 `\u001cZ\\/, \t\u0017^:6}\u0007\u0006Nq `\u001c\u001dI&kG%\u001dE6+B\u0007\u0017\\3\u0015b\t\rX-";
        objectArray[71] = "$i\u0010u\u0010{$i\u0007)\u001ct>\"\u00077\u001ca9SSnJ";
        objectArray[72] = "x'\u000fP\b\u0013x'\u0018\f\u0004\u001cbl\u0018\u0012\u0004\te\u001dLK\\";
        objectArray[73] = "EdM\u0017S\nEdZK_\u0005_/ZU_\u0010X^\b\u000b\bZ";
        objectArray[74] = "IfV'EbIfA{ImS-AeIxT\\\u0013;\u001e2\u0003`Nh[xx:\u001a?\u0018";
        objectArray[75] = "C>q\u0011M\\C>fMASYufSAF^\u00044\r\u0016\f\t8i^SFrb=\t\u0011";
        objectArray[76] = ";vj:I4;v}fE;!=}xE.&L-%\u0011";
        objectArray[77] = "\t5s\u0006{\u001a\t5dZw\u0015\u0013~dDw\u0000\u0014\u000f4\u0018\"";
        objectArray[78] = "TF\u0013^k0TF\u0004\u0002g?N\r\u0004\u001cg*I|VF1l";
        objectArray[79] = "\u000fr%>M[\u000fr2bAT\u001592|AA\u0012H`)\u0013\u0005";
        objectArray[80] = "Q&f3\\\u000fQ&qoP\u0000KmqqP\u0015L\u001c#+\u0006P";
        objectArray[81] = "kYiN\u0005@kY~\u0012\tOq\u0012~\f\tZvc/T[";
        objectArray[82] = "_V\rEa^_V\u001a\u0019mQE\u001d\u001a\u0007mDBlKX4";
        objectArray[83] = Double.TYPE;
        Quiver.k[83] = "java/lang/Double";
        objectArray[84] = "68JV*\u001b68]\n&\u0014,s]\u0014&\u0001+\u0002\bK\u007f";
        objectArray[85] = "%0\r\bH[%0\u001aTDT?{\u001aJDA8\nH\u0011\u0010\u0001";
        objectArray[86] = Float.TYPE;
        Quiver.k[86] = "java/lang/Float";
        objectArray[87] = "e-VA\bgy7T\u001d\u0012si4\u001f\f\u0016{o1EA\u001bbcqB\u0016\tfo2\u001f&(}~>E\u0006\u0015|G>_\u000e\u001dwx";
        objectArray[88] = "t:zv)Th x*3@x#3;7H~&iv:Qrfh,2MhfO7/@o!r6\u000eUr$n";
        objectArray[89] = "u$";
        objectArray[90] = "0\u0018~\u0007|70\u0018i[p8*SiEp--\";\u0011 o";
        objectArray[91] = "E(??VK[ %p+[[";
        objectArray[92] = "%:\u0010e8h%:\u000794g?q\u0007'4r8\u0000U|g2";
        objectArray[93] = "\u0019i/sia\u0019i8/en\u0003\"81e{\u0004Sjj7=";
        objectArray[94] = "=)o|R-=)x ^\"'bx>^7 \u0013*d\tu";
        objectArray[95] = "i\t]\u0014T\u0002m\b\u0015r\u0226:=\f]\r\u0010Zg\u000fW\u001f";
        objectArray[96] = "q\u000e\u000e\u0014O)v\u0001\u000e\u0013~cd\f\u0017t\u001a\u007fg\u001eo\u0012\u0015j+\u001e_\u0011A}eeRD\f(`UQ\u0010\u001bf\u001b\u000eWRFgf\u001f\u000eH\u001e\u0018";
        objectArray[97] = ")(\u001e\u0012z\u0017bs\u001e\u00144'~q\u0019L)p,!J\u0015|'))LN{@\u007f{\u000eJ9";
        objectArray[98] = "\u000f\u00046$4s\b\t+&\nvSS*?k{Ov;'\n'SMj,ez\t\u0005hV1lQL3'qb\tUV";
        objectArray[99] = "3\u007fG\u0006,V &X\u0016]\u00012vx\u0016733f_\n;\u0007%\u001a]\f2\u000eagRT#\n^q\u001b\u0016e\u0017#`B\f=h";
        objectArray[100] = "_-Jy<\u0019[,\u0002\u001f\u0443!\u0007>I/{\u0011\u0004j^a\u0000\u001aK0BzqZEh[\u001f";
        objectArray[101] = "\u0012\u001f{/^N\u0004\u001du?>\u03c3~Ig7GQ\u000f\tio^4";
        objectArray[102] = "W`@*M(V`I1 \u0013kGm\u001e|XW`@*M(V`I1";
        objectArray[103] = "\u001a@:G{\u000b\u001a\u0011l\u0013vvMM8Ly!\u001f\u0014l\u0012\u0015OOS%Uo\u0011OV:\u0015";
        objectArray[104] = "P\r|\u0018`\u0000\u0019\u001ea\u001df~\f\u0019lAx\u0012>N(\u001a&Fi\u0010mNx\u0005\u0013\u0016,Yd~";
        objectArray[105] = "\\\u001e`q~u\u001e\u0000y5\u0014u\u000f\u0007c/xG\\C<y\u0014|X\u001biq$o\u0002\u0011<H";
        objectArray[106] = "\u00184yh,\u001eFizoro\u0141\u000b}juREz#7vU\u001b";
        objectArray[107] = "nY\u000eM\u0017Z1UV\u001e+MfO_HG\u007f4\b\u0006\u001f\u001a(2PDJVNi\b\u0001MR(";
        objectArray[108] = "X\u0006a!{\b\\\u0007)G\u04e70\u0002D!z \tC\u0017s7";
        objectArray[109] = "\u0018\bah\u001f-\u001f\u0005|j!.EE{kz._98`E'GC~$O}Z9";
        objectArray[110] = "MW\u001e7NfIVVQ\u021a^G\u0010V4\u000b9Y_\u0017ar";
        objectArray[111] = "T\"eH\u0002s\u0015)lM\u0015\u000b\b4pP\u001cg:f2\tB\u000bP2~\u0000\u0000;SfiN{2\u0016;m\r\u001f3\u000740S{";
        objectArray[112] = "\u0003j\u001dYY7\u0004e\u001d^h}\u0004}<\u0005\u0014l\u0000{'\u0006\u000fzi<\u0017\u0010X}Y?C\u0007\u0016\u0006\u00029\u0001Z\u0017{\u0013`\u001b\u0002h";
        objectArray[113] = "dmNnWi%>\u001c#0*:8\u001f/0j</C)_7fgAS";
        objectArray[114] = ",8Y\ti\tj6\u0017Lldp)\u0014Sm\bByT\b:d(/\u001a\u0003qT+{\rM\n\b/$\u0002\n:\u001bu.W3";
        objectArray[115] = "D\u0016f\u001a\u000bE@\u0017.|\u024f}X\u0007pAF\u0017J\u0010hE";
        objectArray[116] = "\u0010d\u0004q\"XOh\\\"\u001eO\u0018rUtr}L>\n\".*LmNvcL\u00175\u000bqg*";
        objectArray[117] = "~&'5g~%vr7Y\u007fx\u007f&>0sAq&.4\u0015$i'*<ddg\u007f3Y";
        objectArray[118] = "\"=xo\u000e.$h&oWVp4y|>l*k-\u0004P9u1yvQ2\u007fm%\u0004";
        objectArray[119] = "V&I*\u0011>\\!G>z\u01cdf(\u000b(\u001bl\n`\u001f\"\u0004W";
        objectArray[120] = "H8Qp\u001cV\n&H4vV\u001b!R.\u001adHe\u000bxv\u0002\u000b,M1\u0016X\b&_I\u001d\u000b\u000beM4\fR\u0011=2";
        objectArray[121] = "`\u0005\u001f]QS\"\u001b\u0006\u0019;S3\u001c\u001c\u0003Wa`YDX;\u0007#\u0011\u0003\u001c[] \u001b\u0011dP\u000e#X\u0003\u0019AW9\u0000|";
        objectArray[122] = "~=\u0004]\n]83J\u0018\u000f0\",I\u0007\u000e\\\u0010|\t\\X0z*GW\u0012\u0000y~P\u0019i";
        objectArray[123] = "<\u0007_3{FpOZ3B]#\t\u00071.osHXmB\u0003?\u0010\u001e33C1H\u0007V";
        objectArray[124] = "C\r\u0006QK\u0010PW\f\u0004rEBK\u0006\\\u001ew\u0012\bV\u0001L \u0016\u000e^]LG@\\\u001cY\u000e \u0014F\u0003B\u0017QTH[[r";
        objectArray[125] = "\u001cMpS\bzFSdBwzA\\~B/o[LpUw;KE-BG8\u001fRc9LwENxH\fy\u001dW\u001d";
        objectArray[126] = "\u0003g\\y\f5AyE=f5P~_'\n\u0007\u00079\u0004z_P\u0004f]:[oA}S\u007f\u0007P";
        objectArray[127] = "T({v;fP)3\u0010\u025b^\r*gzx\"W4sk";
        objectArray[128] = "TG\u0002`Xc\u000b\u0007\u0019!)uZ\u00077kDPS\u001c\u0011yq}L{\u001dwI+F\u001cDgUw7";
        objectArray[129] = "u@u\u001f-P9\bp\u001f\u0014KjN-\u001dxy:\u000fsC\u0014\u0015vW4\u001feUx\u000f-z";
        objectArray[130] = "\u001a\t@K\u0007\u000fAY\u0015I9\u001a\u0012SX@~\n{\fTH@\u0001\nLZ\u0010Yd\u001a\t@K\u0007\u000fAY\u0015I9";
        objectArray[131] = "\u007fi\u001c\u001c\u0014\u0016&y\u0000@e\u001fyi\u0018A2H 5L\u0015e\u0016udM\\\u0002Oex\u0011";
        objectArray[132] = "U5]\u0010\u0010\\L4D\u0005sIC\u000e\u0019\u001e\u000b\u0012WaDDC\u0010-4D\u0001OTBi\u001eIM.U5]\u0010\u0010\\L4D\u0005s";
        objectArray[133] = "6yG\u0003p\u001e2x\u000fe\u04d5&?;V\u000fu\u0016,a\\ZLIl8S\u001c+W#y\u0006ewW6xS\u00147Yna6";
        objectArray[134] = "% UUC_!!\u001d3\u0474g{)AJ\u001a\u0016;'\u0019S";
        objectArray[135] = "^?eJB\u0006\u0003dkL\u0006`\u00026)N\u0018\f0be\u001eG\\gb6U\u001a\u001d\u00019n\u0010\u001d\u0019gb1\u001e\u001b]\u0001?j\u0010\u001d\u0019g";
        objectArray[136] = "\u0015iGF-JOjMTUDEyRU\u0002\u0017\u0014,\u00069dWUkNY>T_y";
        objectArray[137] = "R\u0002\r1npS\t\u0007m2\u0002\u0005\f\u000e7gUVW_i4\u0002R\u0002\r1npS\t\u0007m2";
        objectArray[138] = "aS\u0002n\\6sD\u001aj-9uF\u00054A\u000b%\u0007Uo-asHU(\u001db'_\u001bS";
        objectArray[139] = "euhy7Uorfm\\\u02baUp&r%Y$0(*<<";
        objectArray[140] = "? V`\u0005:}>O$o:l9U>\u0003\b:|\be__89\u0004c\f2~7J&\t_";
        objectArray[141] = "\t\u0014\u000b(\u00175K\n\u0012l}5Z\r\bv\u0011\u0007\tIU }iO\u0017\u0013p\u0010<X\u0001\u0011\u0011F!R\b\r`\u0006/\n\u0011h";
        objectArray[142] = ":'qe7f>&9\u0003\u0139^?6\u007fq:95/r8";
        objectArray[143] = "\u000e,Nj3\u0007\t#Nm\u0002X\u0005!C\u0010~[\u0001GK,mQ\u001f=MmzMd|^4{S\u0015<Plb6_6J(gG\u001f8\u00121\u0002\u000b\u000f5\u001f*2\b[\"QQ";
        objectArray[144] = "\u0002K\u0002Q xZ\tE\u001dN{\u000f\r|F4z\u0014\u0011Z]'\u007f'\u0010D\\2\u001b]\u0007YX+j\u001d\t\u0001AN";
        objectArray[145] = "uj\u0003lz:7t\u001a(\u0010:&s\u00002|\bq4[l/_rk\u0002/-`7p\fjq_";
        objectArray[146] = "QSVEZtUR\u001e#\u000fL\rB]D\u00177\tZG\u001dfu]Q@R\u001dqEK\u0019#";
        objectArray[147] = "x0G%$\u0010~+[o2.</V< C\u001b0F< O&1:l;\u0016x3Q8\"\u0016=(:l;\u0016x3Q8\"\u0016=(:>dSy(G/=I!W";
        objectArray[148] = "LM#\u0010bf\u0013A{C^qD[r\u00152C\u0013\u001b#Hg\u0014OE`\b.w\u0010[kM^";
        objectArray[149] = "<\r<|\r91\u0007zlo  A'q\u0003\u0012p\u0002|'PE<[,fV'!Y7so";
        objectArray[150] = "YZ.\u0014V2\\N>\u0003igM[ \u001c\u0005U\u001a\u0017qDim\u001f\u001e%\u0002\u000esP_p{\u0002:]\u001f?\u0006\u0013cGG@";
        objectArray[151] = "4{Ru@8i \\s\u0004^hr\u001eq\u001a2Z&Z(A^4{\u0000k@aq`\u000e.\u001c^4{Ru@8i \\s\u0004^";
        objectArray[152] = "{,4f<pr\"2i\"\u0002-+#I2f?+_-<z~<0pf2|F";
        objectArray[153] = "{\tssg< \u0005xlfX-\b4L 9$\n\tm6=\u0002\f.}[i?\u00147i;3<\u001e%\u0011";
        objectArray[154] = "\u0002\u0004K^Hx\u0005\tV\\vwBxNT\ng9\u000eZI\u000fsHNT\u0011\u0016\u0016";
        objectArray[155] = "6ws0\u0001\"1xs70r:bNlpt v{qkw;`\u00126[alg\"5\u000fv\"\u001c/`B#',,4Um\\";
        objectArray[156] = "C~\ruF\u0006\u0002-_8!X\u0012D\u0001#S\u000f\u0007t\u0002wDA|~[0\u001dE\u0013#\u0001x\u001f?C~\ruF\u0006\u0002-_8!";
        objectArray[157] = "\u001c~K!\u00141\u0005\u007fR4w'\t+IHM$\u001cyO'\u0010~T{5";
        objectArray[158] = "&vuf5)m0b!\u007fOy&i'Gux3%!((\"{'[";
        objectArray[159] = "</\b]mV8.@;\u04f4n2o\u0004\u0003.\u0013#6\u001e[Q";
        objectArray[160] = "T\u0010$\u0018rKEP*[\u001e\u000eGF!_b\u0019Pr-Xb\u0015LF;$`\u0013EO\u007fYoKTK@O&\t\u0012V=^\u007f\u0013J)";
        objectArray[161] = "S?sM\u001ftQd|\u0015O\u0004\u0005ibwCx\u0003x\u007fJBA\u0003bwBI~j=yPT|T;bL\u001ejj";
        objectArray[162] = "#UP<%\u001ch\u0013G{ozz\u0001GG:\nfh\u0007p2\u0003\u007f\u0019G~j\u001a\u001a";
        objectArray[163] = "\u0004\u0002@gg\nQD_\u007f\u0004\u0013\u0007\u0000zt\u007f\t\u0000\u001d@tx\u0019j\u0003Zp|\bW\u0002Bk>h\u0004\u0002@gg\nQD_\u007f\u0004";
        objectArray[164] = "4N_ \u000b|o\u0016\u001a'\u000f\u001acLI!\u001aM4\u0016\u0019}v#iO^xIfrA\u001b$";
        objectArray[165] = "DK:`a]V\\\"d\u0010RP^=:|`\u0000\u001fbl\u0010\u000eED&<}[RR$]";
        objectArray[166] = "\u007f<J6Cc{=\u0002P\u01c2['/I`\u0004k${^.\u007fjg5D(\u001f0d?VP\u0014cg|D-\u0005:}$;";
        objectArray[167] = "I\u0001fX\u0019H\u0013\u001frIfN\u0018\u0000fNf_M\u00063M\u001bN\u0014\u001ck2";
        objectArray[168] = "b\"3)/!f#{O\u0599\u0019g3==\"~m*0t";
        objectArray[169] = " >@\r\u0018?\u007f2\u0018^$(((\u0011\bH\u001axdK^$t!d\u0015RB)zj\u0013\u0016$";
        objectArray[170] = "8\u0012\u001a\u0016vN:I\u0015N&>nD\u000b, ZhU\u0016\u0011+{hO\u001e\u0019 D\u0001\u0010L\u0012tS\u007fIF\u001f5R\u0001";
        objectArray[171] = "#\u0011\u000e|He'\u0010F\u001a\u03a5]{\u0002\r*\u000fmxV\u001ad";
        objectArray[172] = "\u0015/\u0005ZBY\u0012 \u0005]s\u0007\u00128?\f\u0017\u0005\u00148\t\r3\u000f\u0003.\r\u001b(\f\u00188d\\\u0018\u001aO?T_L\r\u0001D";
        objectArray[173] = "Eu\u00034\u0004{AtKR\u0220CB6\u0019)H.YwH<";
        objectArray[174] = "\u007f\u0007Hwbwz\u0013X`]\"k\u0006F\u007f1\u0010<K\u001c ]~6EJ&#'~\u001cFb]";
        objectArray[175] = "\u0018I\u0012x8`\u0018C\u0014\u007f\u0002sD\\\f+U$\u001b\u0000PG;}\u001e\u000eY(9fNA\u0012";
        objectArray[176] = "\u0016|\u00186r;\u0005&\u0012cKn\u0017:\u0018;'\\EwFdK0\u000b#\u00019:p\u0005{\u0018\\";
        objectArray[177] = "\u001b\r1\u0013h\u0010\u001f\fyu\u0152(ED \u0007jFBI=\u0005";
        objectArray[178] = "KE=*Vy\u0010\u0014e.G\u0013\u02d6uf{\u0004+\u0014\r1s\b)\u001fu";
        objectArray[179] = "\u000b\u000f\rEt?\b\u0017[\b}\u0000W\u0004\u001cW\"leV_\r\u007f\u0000\u000f\u0002\u0012\u0007>0\fV\u0005IE9UQYS.mLQ\u001cHE";
        objectArray[180] = "s0\u000e\u007f\u0013W{%UrB2%%HB\u0019N#4U\u007f\u0018IJqWc\u001bO,*\u000f&\u001cKJqLiCB5$Rq\u001c\\J";
        objectArray[181] = ">\u0014T]5`aTO\u001cDv0TmA<d!(H\u001azi3K\u0010X=%]";
        objectArray[182] = "D_\u0004K,/\u001dU\t\n-Q\u001c\u001f.\b <\u001b\b`\u0014##\u0007\u0014\u0003K=(Bd[\u0003$(\u0018\u0015\u001b\r|1}";
        objectArray[183] = "Vwo\u0017\u0007R\bwj\bG(\nvl\u0007\u001dD8 *^G(^fa\u0018\u0002H\u0004ek\nzCWf(\u0018\u0007R\u000e|pg";
        objectArray[184] = "\u0011bt>k\u000f\u0017{gpjdMoy/3\b\u007f8>sd](9t*-\u0001Yyzr4dC:xw+\u0019Rcb/T";
        objectArray[185] = "\u001em;\u001e/vV5,\u001e%\u000eB>?D:bpj|\u001bm4'5!V'~Dj?]b\u000e";
        objectArray[186] = "\n++~\u000bTH52:aTY2( \rf\r~wvQ1\r-3\"\u001cWVuv%\u00181";
        objectArray[187] = "?evkA\u0018j9ar'A-Ap{kG)d\u001d1VE/glqX\u001d6\u0002";
        objectArray[188] = "ldcG#|5t\u007f\u001bRvrtj\u0012)\u001b1n{J(tl43HR zlz\u0013#`t4cv";
        objectArray[189] = "n\u0007L;2McYReU\u000fg\rTf\u0012\u001f\u000eTBye\n>W\u0016n+qn\u0007L;2McYReU";
        objectArray[190] = "=\ft\u0015\u001b\u0019:\u0003t\u0012*F6\u0001yoVE2gy\\\u0017T9\u0019eQU\u0014W\\dKSM&\u001cj\u0013J(l\u0016pWOY,\u0018(N*\u0015<\u0015%U\u001a\u0016h\u0002k.";
        objectArray[191] = "\u00021|Q8.\u0011kv\u0004\u0001{\u0003w|\\mIS;\"\n=\u001eW2$]?y\u0001`fY}\u001eTld\u0007{q\t6,\u0005\u0001";
        objectArray[192] = "J^o\u0013\u001b;Y\u0007p\u0003jjJGU\u0017\u000exJ;1\u0019\u00129]TlCZ;'";
        objectArray[193] = "\u0015F~%+O\u0012Kc'\u0015[C\u0012y)x!\u0014\u0010fkoNIJ.i\u0015\u001bI\u000f\"-zF\u0013G W";
        objectArray[194] = "8Q\u001b\u0005C\u0003<PSc\u0452;=@\u0015\u0011N\\7Y\u0018X";
        objectArray[195] = "0GdU~z{FfX`\u0005r\u001a)J\u001a8b\tk\\*;6\u001e%'";
        objectArray[196] = "T\u000euZ1/S\u0003hX\u000f*\u000bR|R\u000f*WB-Wr;\u000eXu(";
        objectArray[197] = "i~G\"G\u0013itA%}\u00005kYq*Wk8\u0004\u001d\u0004\u0013:i\u0002-\u0001\u0007*~";
        objectArray[198] = "\u0011 FIu\u001a\u0011*@NO\tM5X\u001a\u0018^\u0012h\u0003vv\u0002K3EK,\u0004B$\\";
        objectArray[199] = "\r\u000f\bt%`\b\u001b\u0018c\u001a5\u0019\u000e\u0006|v\u0007NC_*\u001a?KK\u0003b}!\u0004\nV\u001b+-\u0005\r\u001e{q.\u000f\u001ff\"ta\u0016\u0010\u0002#z;\u0015\u0015f";
        objectArray[200] = "\u001f<m5FJ\u0002>v \u007fF\t K,\u0014Hnc;8\u0002S^\"f&\u0019Un1>8GW\u0013 g\"\u001f(";
        objectArray[201] = "K\u0010x<\n1]\u0012v,j\u026e'\u0011x,\u0017+]\u0007z\"\u0007";
        objectArray[202] = "\u000eWP]D,\u0013\u0013U\u0000<zq\u0012G\u001f_+\u0016\u000fH\u0018\u0004V\r\u001fL\u0006A1\u0010\u0010K]<";
        objectArray[203] = "5@\u0004s\u0017\u00154Q\u000b.IqiV\u001arM\u001d[\u0004X-\u0015q`\u0001\u0006x\u0013As[\f-*";
        objectArray[204] = "g\u001a\u0011!\u00198#\u0016@(c p\u0006f.\u00050p\u001eI*\u000f[&\u000bH>\u0006*f\u0005\u0010'c0%\u0007\u00158\u001e!|\u001dMG";
        objectArray[205] = "l%BA\u001f/k(_C!.:heIm,9}_W]AmsZ\u000f[.0)\u0012\r!{0l\u001eIN&j$\u001c3\u001b&/(X\\F|g*\"";
        objectArray[206] = "RZ@\u0012LuV[\bt\u0098M\f\u0013Q\u0006N#\u000b\u001eL\u0004";
        objectArray[207] = "F<3Q'o\u000f/.T!\u0011\u001a(#\b?}(|nRf!\u007f!\"\u0007?j\u0005'c\u0010#\u0011";
        objectArray[208] = ",Zfm%\u0007m\t4 BZ~\u000e+\u0011$B\u0013]<\"rE#^h5<>";
        objectArray[209] = "9\bCi\u0017\u0015gU@nId\u01277G=C\u001c0\f\u0006j\u0018\u001bx7";
        objectArray[210] = "\u001e3zVm&D0pD\u0015(N#oEB{\u001fw3)$;^1sI~8T#";
        objectArray[211] = "6r[u`]1\u007fFw^Md'Fj%34yV8!\\u#\u0001w13";
        objectArray[212] = "ur\u001d4c\u0003.*X3ge\"p\u000b5r2u*[k\u001e\\(s\u001cl!\u00193}Y0";
        objectArray[213] = "_\"e\u001dkU[#-{\u01ebmZ3k\tf\nP*f@";
        objectArray[214] = "uz\u0003\u0019G*7d\u001a]-*&c\u0000GA\u0018u'[\u0018-#q\u007f\n\u0019\u001d0+u_ ";
        objectArray[215] = "7\"2\u0010N |#0\u001dP_asqb\u00174|.vR\u0014`k`\rXM'2db\u0005\u0017o0\u001e";
        objectArray[216] = "\u0017DM|\u0010\u0010\u0013E\u0005\u001a\u03d6(\u001d\u0003\u0005\u007fUO\u0003LD*,\u0011\nZG{AD\u001dLE\u001a\u0017Y\u0017EYkWWO\\<";
        objectArray[217] = "[Y.t5iQ^ `^\u02a8kW/%0k\u0002](+$";
        objectArray[218] = "4_\u0019IJ\\4U\u001fNpOhJ\u0007\u001a'\u00186\u0018XvIMfH\r\u000bI\u001c0\u001c\u0000";
        objectArray[219] = "\u00063Jk\u001bJ\u0010l^9`p0\u000f}\u001e&z;TQ0\u000b\r\r/Go\u001f_";
        objectArray[220] = "\"~W[\u001c[y&\u0012\\\u0018=~pP^\u0006QL$\u0014\u0007P=\"~W[\u001c[y&\u0012\\\u0018=\"~W[\u001c[y&\u0012\\\u0018=";
        objectArray[221] = "\u001bn[$9[\u001d/L8B]\u0012hHCxF\u0007/N,%\u001cO-4x3D\u0006vE8=\u001c\u001f\u0013";
        objectArray[222] = "ZNF_'D\u0003\u0006\u001fSc:\u0006\u0013\u0005S~V4NB\u0003):X\u000f\u001cJ|K\u0018\u0001DS\u0019";
        objectArray[223] = "k\u0011x`V8>\u0006nb7>5\ffL\fici$|Oi(\u0006y&\u0007kR";
        objectArray[224] = "S('\u0012C\u001fT''\u0015rN^?,@\br^\u0002 W)J^?F\u0014\u0019\\\t8v\u0017MKGC{B\u0000\u001eBsx\u0016\u0017P9";
        objectArray[225] = "0k\b`s\u001e7w[;g|lg\u001dek\u0010^3Q=3C\t3\u0000{cCpiPjt\u0002\t3\u0003j~\u0018p3\u0000?l\u0000\t3\u0002~i\u0001ohZ;n\u0005\t3\u0002~i\u0001ohZ;n\u0005\t3\u00055hAon^;n\u0005\tn\u001cjk\u0007sh]}w|04\u0019?~\u0004xl\u000e?t|";
        objectArray[226] = "ZUhT\b\u001b\u0018Kq\u0010b\u001b\tLk\n\u000e)Y\u0001:]bO\u0019At\u0015\u0002\u0015\u001aKfm\u000eD\u0004Z2]\u001d\u001e\u000e\u000f\u000b";
        objectArray[227] = "H`+j3\"Om6h\r#\u001e-K\"j4O+$\u007f0|MQq\u007fup\t>,%=rs";
        objectArray[228] = "o\u0003BL\u0012P?FX\u0013\nn,W[U\f\u0014;|EN+\u00132^\"\u0012\n\u0016j@MOP^h:\u0018O\u0015R,UE\u0015]PV";
        objectArray[229] = "\u001eodhlN\t70y\t@\u0015u\u0018duN\u0004xUdk]\u0002y6;uVG\t";
        objectArray[230] = "Lm\u0010nV6_7\u001a;ocM+\u0010c\u0003Q\u001bnM;P\u0006Lm\u0010nV6_7\u001a;oj\u001a7\u001a=_y@=O\u0004TwE.\u0015u\u0014y\u001d7p";
        objectArray[231] = "gBF8@HgH@?z[;WXk-\fe\u0000\u0000\u0007DP9\u0003Vb\u0006N G";
        objectArray[232] = "RIdM\u0010\u0005VH,+\u0459=YOqYO_\f\tnA";
        objectArray[233] = "\u0004\b*3 $F\u00163wJ$W\u0011)m&\u0016\u0000Qt3zAV\u001ftv$?J\u001266JzK\b0o;:EP)\n";
        objectArray[234] = "\u0012^\u0018\f\u0007\u001b_\u000b\u000b\fy\bnH\u000b\u0004\u001aY\tU\u0004\u0003A$\u0012E\u0000\u001d\u0004C\u000fJ\u0007Fy";
        objectArray[235] = "KOgN!s\tQ~\nKs\u0018Vd\u0010'AK\u00128GK+\u001eX4\f{(JOzw";
        objectArray[236] = "(YU{FC,X\u001d\u001d\u01dd{vPAd\u001f\n6^\u0019}";
        objectArray[237] = "^\u0019&w:gSG8)]:X\u000b\u001d.9&Sw~,/kEG}x8%>";
        objectArray[238] = "\u000b\u001e(J/oJD\u007f\u0005?\u0000SX(\u000f9|U^ELml\u000fV#\u0007+{H\u001cE";
        objectArray[239] = "\fk=mrw\u001f178K\"\r-=`'\u0010[h`8wG\f#`{%9\u0010.\";K|\u00114$b:<\u001fl=\u0007";
        objectArray[240] = "=Sl8\u0015\u00174]j7\u000bekT{\n\u001f\u0014\u0004\u0003`1N\u001fk^:yLe";
        objectArray[241] = "mxly\u0019\u0017/fu=s\u0017>ao'\u001f%m$6}sI\"xv%\u0002\t, o@";
        objectArray[242] = "\b\u0019#'DzN])}Y\u0000K\u000e\"$^mp\rG']oV\u0018=!\u001cxJc|2EyT\u0012<<\u001d`1";
        objectArray[243] = "&V.\u0018\u000eY5\f$M7\f'\u0010.\u0015[>u]vC7\u00058Q2\u001cI\u00195\u0013rr";
        objectArray[244] = "nP&byBi];`GT(\u001dF* Ti\u001b)wz\u001cka|w?\u0010/\u000e!-w\u0012U[!h{V:\u0006{ y,";
        objectArray[245] = "C3w\u0005'\u0010\u001c?/V\u001b\u0007K%&\u0000w5\u001d`zW\"b\u001d(#\u001e~\u0013]&{\u0007\u001b";
        objectArray[246] = "\u001e+:d\u001aP\\5# p[A#=1'\n\u001c\u007fi]INI6 %\bE@37";
        objectArray[247] = "YN/JNo@O6_-g@\u001a1_-'F\rmYBz\u001cEo#";
        objectArray[248] = "\u0014FLS3<\u0010GEMO\"\u0017KPN\u0018|O\u001e\u000e\"#>KZZ\\?3\t\u001a";
        objectArray[249] = "R\u000bP*{\u0013\u0010\u0015In\u0011\u0013\u0001\u0012St}!VU\b*!vU\nQi,I\u0010\u0011_,pv";
        objectArray[250] = "vbq'sg4|hc\u0019g%{ryuUv?.!\u0019nrgx')}(m-\u001e";
        objectArray[251] = "/b\u001fM@L+cW+\u01b0t%%WN\u0005\u0013;j\u0016\u001b|O;\u007f\u0017N\r\u000f5'\u000e+";
        objectArray[252] = "n)q)\u0004\t3#tu\u0017q-\"Mq\u0018\u000f0!wQ\u000501\r`w\u0003\u0017;B!a\u001b\b23aoC\u0011W";
        objectArray[253] = "QAn\tu\u0004SZ>F>k\u0006@8R(<Q\u0010m\nDR\bP$\t/T\u0011Cj\b";
        objectArray[254] = "=QMO\u0013*\u007fOT\u000by*nHN\u0011\u0015\u00188\n\u0012KEO:S\u0016O\u001d$nJ\u0016\n\u0006O";
        objectArray[255] = "'\f\u000e;7;#\rF]\u0410\u0003)L\u0002et~8\u0015\u0018=\u000b";
        objectArray[256] = "-G\u0007:\fJgB\u001eho\u001ew|Bs\u0015D&\u0001By\u0013C";
        Object[] objectArray2 = objectArray;
        objectArray[257] = "v)*MUE.<nL\u00168\u041bC+\u0018\u0018@\u007fxjOCG7C)\u0000MA*2i\u000e\u0015XO~y\u0003\u0018C\u007f}-\u0014V8vsp\u0011GR-\"(\u0015V8";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Quiver.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Quiver.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Quiver.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Quiver.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Quiver.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Quiver.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Quiver.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Quiver.o(clazz3, string2, clazz2)) != null) {
                    Quiver.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Quiver.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Quiver.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Quiver.D(272796022934646L, 0L);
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
        Method method = Quiver.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Quiver.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Quiver.C(l, l2);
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
                clazz3 = Quiver.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Quiver.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Quiver.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Quiver.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Quiver.D(272796022934646L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Quiver.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Quiver.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Quiver.D(272796022934646L, 0L);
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
            if (c == 'm' || c == 'd' || c == 'A' || c == '\u00d4') {
                field = Quiver.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Quiver.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Quiver.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Quiver" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Quiver.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Quiver.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Quiver.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T get(Object... args) {
        return null;
    }
    private static <T> T put(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

