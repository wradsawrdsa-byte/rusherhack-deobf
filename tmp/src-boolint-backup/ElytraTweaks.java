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
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1671;
import net.minecraft.class_1802;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2743;
import net.minecraft.class_2818;
import net.minecraft.class_2828;
import net.minecraft.class_2848;
import net.minecraft.class_2886;
import net.minecraft.class_3959;
import net.minecraft.class_4050;
import net.minecraft.class_6374;
import net.minecraft.class_7202;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.accessors.entity.IMixinFireworkRocketEntity;
import org.rusherhack.client.api.accessors.world.IMixinClientLevel;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$239;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.events.game.EventCancellableImpl5;
import org.rusherhack.client.impl.events.game.EventCancellableImpl13;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.client.impl.field134;
import org.rusherhack.client.impl.field190;
import org.rusherhack.client.impl.field255;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ElytraTweaks
extends ToggleableModule {
    public final NumberSetting<Double> string76;
    private final BooleanSetting field307;
    public static ElytraTweaks q;
    private final BooleanSetting field488;
    public final BooleanSetting field49;
    public final NumberSetting<Double> invoke32;
    public boolean field476;
    private final BooleanSetting field275;
    private int field540;
    private final Timer string8;
    private double field447;
    private boolean field296;
    private boolean field130;
    private class_243 method40;
    private int field258;
    public long field529;
    private final BooleanSetting field402;
    private boolean field563;
    private final NumberSetting<Integer> field580;
    private final BooleanSetting method54;
    private final BooleanSetting invoke;
    private boolean field395;
    private final Queue<class_2596<?>> field227;
    private final Timer method12;
    private final HashSet<class_1923> field449;
    private final NumberSetting<Integer> field129;
    private boolean invoke98;
    private final BooleanSetting v;
    private int field538;
    private class_1268 field169;
    private int invoke9;
    private final BooleanSetting field380;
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
    public void onDisable() {
        long l = a ^ 0x58D8B70B8A21L;
        ElytraTweaks module_1C12D4 = this;
        module_1C12D4.field258 = -1;
        module_1C12D4.field314();
        module_1C12D4.field227.clear();
    }

// [decompilation] body replaced: obfuscated control flow
    public static boolean method35() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Subscribe
    private void method47(EventCancellableImpl13 object) {
        block11: {
            block10: {
                boolean bl;
                block9: {
                    long l = a ^ 0x4056F8AB3937L;
                    Setting[] settingArray = ElytraFly.field22();
                    ElytraTweaks module_1C12D4 = object2;
                    Object object2 = object;
                    object = module_1C12D4;
                    try {
                        try {
                            bl = (Boolean)((ElytraTweaks)object).field488.getValue();
                            if (settingArray == null) break block9;
                            if (bl) {
                            }
                            break block10;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                        bl = ((ElytraTweaks)object).method12.passed(1500.0);
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                }
                if (!bl) break block11;
            }
            return;
        }
        ((EventCancellable)object2).setCancelled((2 ^ 3) != 0);
    }

    @Subscribe
    private void D(EventEntity$Remove eventEntity$Remove) {
        block19: {
            long l = a ^ 0x3AAD55140E6CL;
            Setting[] settingArray = ElytraFly.field22();
            ElytraTweaks module_1C12D4 = object2;
            if (((Boolean)module_1C12D4.method54.getValue()).booleanValue()) {
                int n;
                block21: {
                    class_1309 class_13092;
                    block20: {
                        Object object;
                        block18: {
                            object = object2 = eventEntity$Remove.getEntity();
                            try {
                                try {
                                    if (settingArray == null) break block18;
                                    if (!(object instanceof class_1671)) break block19;
                                }
                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                }
                                object = object2;
                            }
                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                            }
                        }
                        Object object2 = (IMixinFireworkRocketEntity)((Object)((class_1671)object));
                        try {
                            try {
                                class_13092 = object2.getAttachedEntity();
                                if (settingArray == null) break block20;
                                if (class_13092 != null) {
                                }
                                break block19;
                            }
                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                            }
                            class_13092 = object2.getAttachedEntity();
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                    }
                    try {
                        try {
                            n = (class_13092.equals(Globals.mc.field_1724)) ? 1 : 0;
                            if (settingArray == null) break block21;
                            if (n != 0) {
                            }
                            break block19;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                        n = module_1C12D4.field258;
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                }
                try {
                    if (n != -1) {
                        module_1C12D4.field395 = (3 >> 1) != 0;
                        eventEntity$Remove.setCancelled(module_1C12D4.field395);
                    }
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string144(EventPlayerUpdate object) {
        block16: {
            Object object2;
            block17: {
                Object object3;
                int n;
                Setting[] settingArray;
                long l;
                block15: {
                    block14: {
                        l = a ^ 0x3B1BDB9176F3L;
                        settingArray = ElytraFly.field22();
                        ElytraTweaks module_1C12D4 = object4;
                        Object object4 = object;
                        object = module_1C12D4;
                        try {
                            n = (((Boolean)((ElytraTweaks)object).field49.getValue()).booleanValue()) ? 1 : 0;
                            if (settingArray == null) break block14;
                            if (n == 0) {
                                return;
                            }
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                        n = ((ElytraTweaks)object).field540;
                    }
                    try {
                        object3 = -1;
                        if (settingArray == null) break block15;
                        if (n == object3) {
                            return;
                        }
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                    try {
                        object2 = object;
                        if (settingArray == null) break block16;
                        n = ((ElytraTweaks)object2).field540;
                        object3 = 36;
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                }
                try {
                    try {
                        try {
                            if (n < object3) break block17;
                            object2 = object;
                            if (settingArray == null) break block16;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                        if (((ElytraTweaks)object2).field540 > 44) break block17;
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                    InventoryUtils.swapSlots((int)6, ((ElytraTweaks)object).field540 - 36);
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                }
            }
            ((ElytraTweaks)object).field538 = (Integer)((ElytraTweaks)object).field580.getValue();
            object2 = object;
        }
        ((ElytraTweaks)object2).field540 = -1;
    }

    @Subscribe
    private void field348(EventRender3D object) {
        block12: {
            class_746 class_7462;
            block13: {
                boolean bl;
                block11: {
                    long l = a ^ 0x572BFC1857CCL;
                    Setting[] settingArray = ElytraFly.field22();
                    ElytraTweaks module_1C12D4 = object2;
                    Object object2 = object;
                    object = module_1C12D4;
                    try {
                        try {
                            try {
                                bl = (Boolean)((ElytraTweaks)object).field49.getValue();
                                if (settingArray == null) break block11;
                                if (bl) {
                                }
                                break block12;
                            }
                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                            }
                            class_7462 = Globals.mc.field_1724;
                            if (settingArray != null) {
                            }
                            break block13;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                        bl = class_7462.method_18376().equals(class_4050.field_18077);
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                }
                try {
                    if (bl) {
                        class_7462 = Globals.mc.field_1724;
                    }
                    break block12;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                }
            }
            class_7462.method_18380(class_4050.field_18076);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void field122(int n) {
        Object object;
        block31: {
            Setting[] settingArray;
            long l;
            block29: {
                class_1268 class_12682;
                block30: {
                    class_1268 class_12683;
                    block28: {
                        block27: {
                            int n2;
                            block32: {
                                CallSite callSite;
                                block21: {
                                    block22: {
                                        int n3;
                                        block25: {
                                            CallSite callSite2;
                                            block26: {
                                                int n4;
                                                block24: {
                                                    block23: {
                                                        l = a ^ 0x21E968AB98F2L;
                                                        settingArray = ElytraFly.field22();
                                                        ElytraTweaks module_1C12D4 = this;
                                                        try {
                                                            try {
                                                                try {
                                                                    n2 = var1_4;
                                                                    callSite = 36;
                                                                    if (settingArray == null) break block21;
                                                                    if (n2 >= callSite) break block22;
                                                                }
                                                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                                }
                                                                n2 = (((Boolean)module_1C12D4.invoke.getValue()).booleanValue()) ? 1 : 0;
                                                                if (settingArray == null) break block23;
                                                            }
                                                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                            }
                                                            if (n2 == 0) return;
                                                        }
                                                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                        }
                                                        n2 = var1_4;
                                                    }
                                                    try {
                                                        n4 = -1;
                                                        if (settingArray == null) break block24;
                                                        if (n2 == n4) {
                                                            return;
                                                        }
                                                    }
                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                    }
                                                    n2 = InventoryUtils.findItemHotbar(class_1802.field_8162);                                                    n2 = n2;
                                                    n2 = n5;
                                                }
                                                int n6 = n4;
                                                try {
                                                    n3 = -1;
                                                    if (settingArray == null) break block25;
                                                    if (n2 != n3) break block26;
                                                }
                                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                }
                                                callSite2 = 8;
                                            }
                                            InventoryUtils.swapSlots((int)var1_4, (int)callSite2);
                                            Object v10 = callSite2 + 36;

                                            n2 = v10;                                            n2 = v10;
                                        }
                                        int n7 = n3;
                                        break block32;
                                    }
                                    Object v11 = var1_4;

                                    callSite = v11;
                                    n2 = v11;
                                }
                                CallSite callSite3 = callSite;
                            }
                            try {
                                if (n2 >= 45) break block27;
                                class_12683 = class_1268.field_5808;
                                break block28;
                            }
                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                            }
                        }
                        class_12683 = class_1268.field_5810;
                    }
                    class_12682 = class_12683;
                    try {
                        try {
                            if (settingArray == null) break block29;
                            if (class_12682 != class_1268.field_5808) break block30;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                        InventoryUtils.setHotbarSlot((int)(var5_10 - 36));
                        ((IMixinMultiPlayerGameMode)((Object)Globals.mc.field_1761)).invokeEnsureHasSentCarriedItem();
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                }
                class_7202 class_72022 = ((IMixinClientLevel)((Object)Globals.mc.field_1687)).invokeGetBlockStatePredictionHandler();
                int n8 = class_72022.method_41937().method_41942();
                class_72022.close();
                Globals.mc.field_1724.field_3944.method_52787(new class_2886(class_12682, n8, RusherHackAPI.getServerState().getPlayerYaw(), RusherHackAPI.getServerState().getPlayerPitch()));
            }
            try {
                try {
                    v17 = var1_4;
                    object = 36;
                    if (settingArray == null) break block31;
                    if (v17 >= object) return;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                }
                v17 = var1_4;
                object = InventoryUtils.getSelectedHotbarSlot();
            }
            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
            }
        }
        InventoryUtils.swapSlots((int)v17, (int)object);
    }

    @Subscribe
    private void field198(EventMove eventMove) {
        ElytraTweaks module_1C12D4;
        ElytraTweaks module_1C12D42;
        block12: {
            block13: {
                boolean bl;
                block14: {
                    long l = a ^ 0x2B1FC3D31A22L;
                    Setting[] settingArray = ElytraFly.field22();
                    module_1C12D42 = class_2432;
                    try {
                        try {
                            try {
                                module_1C12D4 = module_1C12D42;
                                if (settingArray == null) break block12;
                                if (((Boolean)module_1C12D4.field275.getValue()).booleanValue()) {
                                }
                                break block13;
                            }
                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                            }
                            bl = Globals.mc.field_1724.method_6128();
                            if (settingArray == null) break block14;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                        if (bl) {
                        }
                        break block13;
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                    bl = ElytraTweaks.method35();
                }
                if (bl) {
                    EventMove eventMove2 = eventMove;
                    class_243 class_2432 = eventMove2.getMotion();
                    eventMove2.setMotion(class_2432.field_1352 * module_1C12D42.field447, class_2432.field_1351 * module_1C12D42.field447, class_2432.field_1350 * module_1C12D42.field447);
                    module_1C12D42.field447 = Math.min(module_1C12D42.field447 + (Double)module_1C12D42.string76.getValue() / 20.0, (Double)module_1C12D42.invoke32.getValue());
                    module_1C12D42.method40 = eventMove.getMotion();
                    return;
                }
            }
            module_1C12D4 = module_1C12D42;
            module_1C12D42.field447 = 1.0;
        }
        try {
            if (module_1C12D4.method40 != null) {
                eventMove.setMotion(module_1C12D42.method40);
                Globals.mc.field_1724.method_18799(module_1C12D42.method40);
                module_1C12D42.method40 = null;
            }
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.ALL)
    private void field419(EventUpdate object) {
        Object object2;
        long l;
        block76: {
            Object object3;
            Object object4;
            int n;
            Setting[] settingArray;
            block75: {
                block74: {
                    block73: {
                        int n2;
                        block72: {
                            block68: {
                                block69: {
                                    block70: {
                                        block67: {
                                            block66: {
                                                Object object5;
                                                block61: {
                                                    boolean bl;
                                                    block59: {
                                                        block60: {
                                                            block62: {
                                                                block65: {
                                                                    CallSite callSite;
                                                                    block63: {
                                                                        block64: {
                                                                            l = a ^ 0x43A781B3D163L;
                                                                            settingArray = field134.field22();
                                                                            ElytraTweaks module_1C12D4 = object6;
                                                                            Object object6 = object;
                                                                            object = module_1C12D4;
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    bl = ((EventUpdate)object6).getStage().equals((Object)Stage.PRE);
                                                                                                    if (settingArray == null) break block59;
                                                                                                    if (!bl) break block60;
                                                                                                }
                                                                                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                                                    throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                                                                }
                                                                                                object5 = object;                                                                                                object5 = object5;
                                                                                                object7u0419.e("H", (Object)object4, (int)-1, (long)-7119297184557092730L, (long)l);
                                                                                                ElytraTweaks.e("H", (Object)object7, (boolean)((5 >> 2)) != 0, (long)-7116106113484524281L, (long)l);
                                                                                                if (settingArray == null) break block61;
                                                                                            }
                                                                                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                                                throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                                                            }
                                                                                            if (!((Boolean)((Setting)((Object)ElytraTweaks.e("y", (Object)object5, (long)-7124586376656823632L, (long)l))).getValue()).booleanValue()) break block62;
                                                                                        }
                                                                                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                                            throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                                                        }
                                                                                        Object object8 = object;
                                                                                        callSite = ElytraTweaks.e("y", (Object)object8, (long)-7132697024611674115L, (long)l);                                                                                        callSite = callSite;
                                                                                        ElytraTweaks.e("H", (Object)object8, (int)(callSite2 + (3 & 5)), (long)-7132697024611674115L, (long)l);
                                                                                        if (settingArray == null) break block63;
                                                                                    }
                                                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                                        throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                                                    }
                                                                                    if (callSite >= (Integer)((Setting)((Object)ElytraTweaks.e("y", (Object)object, (long)-7116343797176445879L, (long)l))).getValue()) break block64;
                                                                                }
                                                                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                                    throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                                                }
                                                                                object5 = object;                                                                                object5 = object5;
                                                                                ElytraTweaks.e("H", (Object)object9, (boolean)((5 >> 2)) != 0, (long)-7132784411176529474L, (long)l);
                                                                                break block61;
                                                                            }
                                                                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                                throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                                            }
                                                                        }
                                                                        try {
                                                                            object5 = object;
                                                                            if (settingArray == null) break block61;
                                                                            callSite = ElytraTweaks.e("y", (Object)object5, (long)-7129225311801648493L, (long)l);
                                                                        }
                                                                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                            throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                                        }
                                                                    }
                                                                    try {
                                                                        if (callSite <= 0) break block65;
                                                                        object5 = object;                                                                        object5 = object5;
                                                                        ElytraTweaks.e("H", (Object)object10, (int)(ElytraTweaks.e("y", (Object)object10, (long)-7129225311801648493L, (long)l) - (3 >> 1)), (long)-7129225311801648493L, (long)l);
                                                                        ElytraTweaks.e("H", (Object)object10, (2 & 5) != 0, (long)-7132784411176529474L, (long)l);
                                                                        break block61;
                                                                    }
                                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                        throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                                    }
                                                                }
                                                                Object object11 = object;
                                                                object11 = object;
                                                                ElytraTweaks.e("H", (Object)object11, (int)(3 >> 2), (long)-7132697024611674115L, (long)l);
                                                                ElytraTweaks.e("H", (Object)object11, (boolean)((3 >> 1)) != 0, (long)-7132784411176529474L, (long)l);
                                                                break block61;
                                                            }
                                                            object5 = object;                                                            object5 = object5;
                                                            ElytraTweaks.e("H", (Object)object12, (3 & 5) != 0, (long)-7132784411176529474L, (long)l);
                                                            break block61;
                                                        }
                                                        bl = ((EventUpdate)object6).getStage().equals((Object)Stage.POST);
                                                    }
                                                    try {
                                                        if (bl) {
                                                            ElytraTweaks.e("H", (Object)object, (boolean)((5 >> 3)) != 0, (long)-7116106113484524281L, (long)l);
                                                        }
                                                    }
                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                        throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                    }
                                                    object5 = object;
                                                }
                                                try {
                                                    try {
                                                        n2 = (((Boolean)((Setting)((Object)ElytraTweaks.e("y", (Object)object5, (long)-7122828091568130875L, (long)l))).getValue()).booleanValue()) ? 1 : 0;
                                                        if (settingArray == null) break block66;
                                                        if (n2 == 0) return;
                                                    }
                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                        throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                    }
                                                    n2 = (((EventUpdate)object6).getStage().equals((Object)Stage.ON)) ? 1 : 0;
                                                }
                                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                    throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                }
                                            }
                                            try {
                                                if (settingArray == null) break block67;
                                                if (n2 == 0) {
                                                    return;
                                                }
                                            }
                                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                            }
                                            n2 = (((ToggleableModule)((Object)field134.field539)).isToggled()) ? 1 : 0;
                                        }
                                        try {
                                            block71: {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (settingArray == null) break block68;
                                                                    if (n2 == 0) break block69;
                                                                }
                                                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                    throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                                }
                                                                n2 = ((Object)((Object)((Rusherhack$239)((Object)field134.field539.field121.getValue())))).equals(field190.PACKET) ? 1 : 0;
                                                                if (settingArray == null) break block70;
                                                            }
                                                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                            }
                                                            if (n2 == 0) break block71;
                                                        }
                                                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                            throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                        }
                                                        n2 = field134.field539.field168;
                                                        if (settingArray == null) break block70;
                                                    }
                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                        throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                    }
                                                    if (n2 > 0) return;
                                                }
                                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                    throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                                }
                                            }
                                            n2 = field134.field539.string17 ? 1 : 0;
                                        }
                                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                            throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                        }
                                    }
                                    try {
                                        if (settingArray == null) break block68;
                                        if (n2 != 0) {
                                            return;
                                        }
                                    }
                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                        throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                                    }
                                }
                                n2 = ElytraTweaks.e("\u00df", (Object)ElytraTweaks.e("y", (Object)Globals.mc, (long)-7124240093511178073L, (long)l), (Object)class_1304.field_6174, (long)-7132635537435499117L, (long)l).isToggled();
                            }
                            try {
                                if (settingArray == null) break block72;
                                if (n2 != 0) {
                                    return;
                                }
                            }
                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                            }
                            n2 = InventoryUtils.findItem(ItemUtils::isGlideable, (3 & 5) != 0, (boolean)((Predicate)(3 ^ 3)));
                        }
                        n = n2;
                        try {
                            object4 = ElytraTweaks.e("y", (Object)object, (long)-7132784411176529474L, (long)l);
                            if (settingArray == null) break block73;
                            if (object4 != null) {
                                return;
                            }
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                        }
                        ElytraTweaks.e("H", (Object)object, (long)System.currentTimeMillis(), (long)-7123043773807068524L, (long)l);
                        object4 = n;
                    }
                    try {
                        try {
                            object3 = 36;
                            if (settingArray == null) break block74;
                            if (object4 < object3) return;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                        }
                        object3 = n;                        object3 = 44;
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                    }
                }
                try {
                    try {
                        if (settingArray == null) break block75;
                        if (object4 > object3) return;
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                    }
                    object3 = 6;                    object3 = n - 36;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                }
            }
            try {
                try {
                    InventoryUtils.swapSlots((int)object4, (int)object3);
                    object2 = object;                    object2 = object2;
                    object13.addAliases((int)n);
                    ElytraTweaks.e("\u00df", (Object)ElytraTweaks.e("y", (Object)ElytraTweaks.e("y", (Object)Globals.mc, (long)-7124240093511178073L, (long)l), (long)-7108685044005062994L, (long)l), (Object)new class_2848((class_1297)((Object)ElytraTweaks.e("y", (Object)Globals.mc, (long)-7124240093511178073L, (long)l)), class_2848.class_2849.field_12982), (long)-7122271595977720986L, (long)l);
                    if (settingArray == null) break block76;
                    if (ElytraTweaks.e("y", (Object)object2, (long)-7116724023535937914L, (long)l) == null) return;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
                }
                ElytraTweaks.e("\u00df", (Object)ElytraTweaks.e("y", (Object)ElytraTweaks.e("y", (Object)Globals.mc, (long)-7124240093511178073L, (long)l), (long)-7108685044005062994L, (long)l), (Object)new class_2886((class_1268)((Object)ElytraTweaks.e("y", (Object)object, (long)-7116724023535937914L, (long)l)), 2 & 5, (float)field255.field482.getPlayerYaw(), (float)field255.field482.getPlayerPitch()), (long)-7122271595977720986L, (long)l);
                object2 = object;
            }
            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                throw (Throwable)ElytraTweaks.e("K", (Object)arrayIndexOutOfBoundsException, (long)-7120293265491459852L, (long)l);
            }
        }
        ElytraTweaks.e("H", (Object)object2, null, (long)-7116724023535937914L, (long)l);
    }

    @Subscribe
    private void field87(EventPacket$Send object) {
        block26: {
            Object object2;
            Object object3;
            Setting[] settingArray;
            block24: {
                boolean bl;
                block22: {
                    block23: {
                        long l = a ^ 0x653561CC9F7BL;
                        settingArray = ElytraFly.field22();
                        ElytraTweaks module_1C12D4 = object3;
                        object3 = object;
                        object = module_1C12D4;
                        try {
                            try {
                                try {
                                    try {
                                        bl = (Boolean)((ElytraTweaks)object).method54.getValue();
                                        if (settingArray == null) break block22;
                                        if (bl) {
                                        }
                                        break block23;
                                    }
                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                    }
                                    bl = ((EventPacket)object3).getPacket() instanceof class_6374;
                                    if (settingArray == null) break block22;
                                }
                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                }
                                if (bl) {
                                }
                                break block23;
                            }
                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                            }
                            ((ElytraTweaks)object).field130 = 3 & 5;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                    }
                    try {
                        object2 = object;
                        if (settingArray == null) break block24;
                        bl = (Boolean)((ElytraTweaks)object2).field49.getValue();
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                }
                if (!bl) break block26;
                object2 = object;
            }
            if (((ElytraTweaks)object2).field169 == null) {
                class_2596<?> class_25962;
                block25: {
                    class_2596<?> class_25963;
                    class_25962 = class_25963 = ((EventPacket)object3).getPacket();
                    try {
                        try {
                            if (settingArray == null) break block25;
                            if (!(class_25962 instanceof class_2886)) break block26;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                        class_25962 = class_25963;
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                }
                object3 = (class_2886)class_25962;
                try {
                    if (Globals.mc.field_1724.method_5998(((class_2886)object3).method_12551()).method_31574(class_1802.field_8639)) {
                        ((ElytraTweaks)object).field169 = ((class_2886)object3).method_12551();
                    }
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                }
            }
        }
    }

    @Subscribe(stage=Stage.POST, priority=-100)
    private void field86(EventPacket$Receive eventPacket$Receive) {
        block14: {
            int n;
            block15: {
                Setting[] settingArray;
                block13: {
                    long l = a ^ 0x12F9C136AFBDL;
                    settingArray = ElytraFly.field22();
                    ElytraTweaks module_1C12D4 = class_25962;
                    class_2596<?> class_25962 = eventPacket$Receive.getPacket();
                    try {
                        try {
                            n = (class_25962 instanceof class_2743) ? 1 : 0;
                            if (settingArray == null) break block13;
                            if (n != 0) {
                            }
                            break block14;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                        n = ((class_2743)class_25962).method_11818();
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                }
                try {
                    try {
                        if (settingArray == null) break block15;
                        if (n == Globals.mc.field_1724.method_5628()) {
                        }
                        break block14;
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                    n = eventPacket$Receive.isCancelled() ? 1 : 0;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                }
            }
            try {
                if (n == 0) {
                    module_1C12D4.field447 = 1.0;
                }
            }
            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.ALL)
    private void field479(EventCancellableImpl5 object) {
        int n;
        Object object2;
        block33: {
            block34: {
                Setting[] settingArray;
                block30: {
                    int n2;
                    block31: {
                        block29: {
                            block28: {
                                long l = a ^ 0x7E9A00B85038L;
                                settingArray = ElytraFly.field22();
                                ElytraTweaks module_1C12D4 = object3;
                                Object object3 = object;
                                object = module_1C12D4;
                                try {
                                    n2 = (((Boolean)((ElytraTweaks)object).field49.getValue()).booleanValue()) ? 1 : 0;
                                    if (settingArray == null) break block28;
                                    if (n2 == 0) {
                                        return;
                                    }
                                }
                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                }
                                n2 = (ElytraFly.field539.isToggled()) ? 1 : 0;
                            }
                            try {
                                try {
                                    if (settingArray == null) break block29;
                                    if (n2 == 0) break block30;
                                }
                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                }
                                n2 = ((Rusherhack$239)((Object)ElytraFly.field539.field121.getValue())).equals((Object)Rusherhack$239.PACKET) ? 1 : 0;
                            }
                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                            }
                        }
                        try {
                            block32: {
                                try {
                                    try {
                                        try {
                                            if (settingArray == null) break block31;
                                            if (n2 == 0) break block32;
                                        }
                                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                        }
                                        n2 = ElytraFly.field539.field168;
                                        if (settingArray == null) break block31;
                                    }
                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                    }
                                    if (n2 > 0) return;
                                }
                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                }
                            }
                            n2 = (ElytraFly.field539.string17) ? 1 : 0;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                    }
                    if (n2 != 0) {
                        return;
                    }
                }
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        object2 = object3;
                                        n = ((ElytraTweaks)object).field563;
                                        if (settingArray == null) break block33;
                                        if (n == 0) break block34;
                                    }
                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                    }
                                    n = (((Event)object3).getStage().equals((Object)Stage.ON)) ? 1 : 0;
                                    if (settingArray == null) break block33;
                                }
                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                }
                                if (n == 0) break block34;
                            }
                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                            }
                            n = ((ElytraTweaks)object).field476;
                            if (settingArray == null) break block33;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                        if (n == 0) break block34;
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                    n = 3 >> 1;
                    break block33;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                }
            }
            n = 0;
        }
        ((EventCancellableImpl5)object2).method35(n != 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field497(EventUpdate eventUpdate) {
        Object object;
        block72: {
            int n;
            block73: {
                CallSite callSite;
                ElytraTweaks module_1C12D4;
                Setting[] settingArray;
                block68: {
                    Object object2;
                    int n2;
                    long l;
                    block69: {
                        Object object3;
                        CallSite callSite2;
                        block70: {
                            block71: {
                                Object object4;
                                CallSite callSite3;
                                block66: {
                                    block67: {
                                        Object object5;
                                        Object object6;
                                        block64: {
                                            block65: {
                                                block63: {
                                                    block62: {
                                                        block60: {
                                                            block59: {
                                                                block58: {
                                                                    block57: {
                                                                        block55: {
                                                                            block56: {
                                                                                l = a ^ 0x5427ABA5400AL;
                                                                                settingArray = ElytraFly.field22();
                                                                                module_1C12D4 = callSite4;
                                                                                try {
                                                                                    try {
                                                                                        object6 = module_1C12D4.field296;
                                                                                        if (settingArray == null) break block55;
                                                                                        if (object6 == 0) break block56;
                                                                                    }
                                                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                                                    }
                                                                                    ElytraTweaks module_1C12D42 = module_1C12D4;
                                                                                    module_1C12D4.field395 = (5 >> 3) != 0;
                                                                                    module_1C12D4.field258 = -1;
                                                                                    module_1C12D4.field314();
                                                                                    module_1C12D42.invoke98 = (3 >> 2) != 0;
                                                                                    module_1C12D42.field296 = (3 >> 2) != 0;
                                                                                }
                                                                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                                                }
                                                                            }
                                                                            object6 = (Boolean)module_1C12D4.field488.getValue();
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (settingArray == null) break block57;
                                                                                if (object6 == 0) return;
                                                                            }
                                                                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                                            }
                                                                            object6 = module_1C12D4.method12.passed(1000.0);
                                                                        }
                                                                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                                        }
                                                                    }
                                                                    try {
                                                                        if (settingArray == null) break block58;
                                                                        if (object6 == 0) return;
                                                                    }
                                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                                    }
                                                                    object6 = ElytraTweaks.method35();
                                                                }
                                                                try {
                                                                    try {
                                                                        if (settingArray == null) break block59;
                                                                        if (object6 != 0) return;
                                                                    }
                                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                                    }
                                                                    object6 = (Boolean)module_1C12D4.field307.getValue();
                                                                }
                                                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                                }
                                                            }
                                                            try {
                                                                block61: {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (settingArray == null) break block60;
                                                                                if (object6 != 0) break block61;
                                                                            }
                                                                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                                            }
                                                                            object6 = ElytraTweaks.e("\u00df", (Object)ElytraTweaks.e("y", (Object)Globals.mc, (long)885110027121932750L, (long)l), (long)894092729024021783L, (long)l);
                                                                            if (settingArray == null) break block60;
                                                                        }
                                                                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                                        }
                                                                        if (object6 != 0) return;
                                                                    }
                                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                                    }
                                                                }
                                                                object6 = ElytraTweaks.e("\u00df", (Object)ElytraTweaks.e("y", (Object)Globals.mc, (long)885110027121932750L, (long)l), (long)885256587651251285L, (long)l);
                                                            }
                                                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (settingArray == null) break block62;
                                                                if (object6 != 0) return;
                                                            }
                                                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                            }
                                                            object6 = ElytraTweaks.e("\u00df", (Object)ElytraTweaks.e("y", (Object)Globals.mc, (long)885110027121932750L, (long)l), (Object)ElytraTweaks.e("\u00e3", (long)895497895903744433L, (long)l), (long)887509803290390195L, (long)l);
                                                        }
                                                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                        }
                                                    }
                                                    try {
                                                        if (settingArray == null) break block63;
                                                        if (object6 != 0) {
                                                            return;
                                                        }
                                                    }
                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                    }
                                                    boolean bl = (3 >> 1) != 0;
                                                    object6 = ElytraTweaks.e("K", (Object)ElytraTweaks.e("\u00e3", (long)886711109815226523L, (long)l), (boolean)bl, (boolean)bl, (long)890268759236361934L, (long)l);
                                                }
                                                n2 = object6;
                                                try {
                                                    try {
                                                        object5 = ((Boolean)module_1C12D4.invoke.getValue()).booleanValue();
                                                        if (settingArray == null) break block64;
                                                        if (object5 == 0) break block65;
                                                    }
                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                    }
                                                    object5 = 3 >> 2;
                                                    break block64;
                                                }
                                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                }
                                            }
                                            object5 = 36;
                                        }
                                        if (object6 < object5) {
                                            return;
                                        }
                                        n = InventoryUtils.getSelectedHotbarSlot();
                                        CallSite callSite4 = ElytraTweaks.e("\u00df", (Object)ElytraTweaks.e("y", (Object)Globals.mc, (long)885110027121932750L, (long)l), (Object)class_1304.field_6174, (long)894771863732024570L, (long)l);
                                        object4 = callSite3 = ElytraTweaks.e("\u00df", (Object)callSite4, (Object)ElytraTweaks.e("\u00e3", (long)878548151710611033L, (long)l), (long)886486060036693240L, (long)l);
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (settingArray == null) break block66;
                                                        if (object4 == null) break block67;
                                                    }
                                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                    }
                                                    object4 = callSite4.isToggled();
                                                    if (settingArray == null) break block66;
                                                }
                                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                                }
                                                if (object4 == null) break block67;
                                            }
                                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                            }
                                            object4 = 2 ^ 3;
                                            break block66;
                                        }
                                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                        }
                                    }
                                    object4 = false;
                                }
                                object2 = object4;
                                boolean bl = (3 & 5) != 0;
                                callSite = ElytraTweaks.e("K", (Object)ElytraTweaks.e("\u00e3", (long)878548151710611033L, (long)l), (boolean)bl, (boolean)bl, (long)890268759236361934L, (long)l);
                                try {
                                    try {
                                        try {
                                            try {
                                                object = callSite3;
                                                if (settingArray == null) break block68;
                                                if (object == null) break block69;
                                            }
                                            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                                throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                            }
                                            callSite2 = callSite;
                                            object3 = ((Boolean)module_1C12D4.invoke.getValue()).booleanValue();
                                            if (settingArray == null) break block70;
                                        }
                                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                        }
                                        if (object3 == 0) break block71;
                                    }
                                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                    }
                                    object3 = 3 >> 2;
                                    break block70;
                                }
                                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                                }
                            }
                            object3 = 36;
                        }
                        if (callSite2 < object3) {
                            return;
                        }
                        module_1C12D4.field122((int)callSite);
                    }
                    ElytraTweaks.e("\u00df", (Object)ElytraTweaks.e("y", (Object)ElytraTweaks.e("y", (Object)Globals.mc, (long)885110027121932750L, (long)l), (long)878755108419315655L, (long)l), (Object)new class_2848((class_1297)((Object)ElytraTweaks.e("y", (Object)Globals.mc, (long)885110027121932750L, (long)l)), class_2848.class_2849.field_12982), (long)883141174858230287L, (long)l);
                    object = object2;
                    ElytraTweaks module_1C12D43 = module_1C12D4;
                    module_1C12D43.field122(n2);
                    module_1C12D43.method12.reset();
                }
                try {
                    try {
                        if (settingArray == null) break block72;
                        if (object != null) break block73;
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                    module_1C12D4.field122((int)callSite);
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                }
            }
            object = n;
        }
        InventoryUtils.setHotbarSlot((int)object);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field592(EventPacket$Receive var1_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [52[UNCONDITIONALDOLOOP]], but top level block is 13[TRYBLOCK]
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

    @Override
    public void onEnable() {
        long l = a ^ 0x777449288F00L;
        ElytraTweaks module_1C12D4 = this;
        ElytraTweaks module_1C12D42 = this;
        ElytraTweaks module_1C12D43 = this;
        module_1C12D43.field258 = -1;
        module_1C12D43.field447 = 1.0;
        module_1C12D42.method40 = null;
        module_1C12D42.field538 = 3 ^ 3;
        module_1C12D4.field540 = -1;
        module_1C12D4.invoke9 = 5 >> 3;
    }

    public ElytraTweaks() {
        super(RenderImpl7.field245("Usikb~Dhu~{l"), RusherhackImpl38.U("Quality of life improvements for elytra flying"), ModuleCategory.MOVEMENT);
        long l = a ^ 0x11788C07267DL;
        ElytraTweaks module_1C12D4 = this;
        ElytraTweaks module_1C12D42 = this;
        ElytraTweaks module_1C12D43 = this;
        ElytraTweaks module_1C12D44 = this;
        long unused0 = 0x10F3B871025D9E4CL ^ l;
        long unused1 = 0x24AB5F85FB405E54L ^ l;
        ElytraTweaks module_1C12D45 = this;
        long unused2 = 0x31384E72BEE92D7L ^ l;
        this.field380 = new BooleanSetting(RenderImpl7.field245("YygBpstukTzcf~|"), (3 & 4) != 0);
        ElytraTweaks module_1C12D46 = this;
        long unused3 = 0x7C96BABC53209557L ^ l;
        module_1C12D45.v = new BooleanSetting(RusherhackImpl38.U("QI]IjH|C"), (2 & 5) != 0);
        ElytraTweaks module_1C12D47 = this;
        long unused4 = 0x32140D5628B61DF9L ^ l;
        this.field49 = new BooleanSetting(RenderImpl7.field245("V~{zVsiv~x"), (3 & 4) != 0);
        ElytraTweaks module_1C12D48 = this;
        long unused5 = 0x1E70F88151849CC5L ^ l;
        this.field402 = new BooleanSetting(RusherhackImpl38.U("djTlR"), (3 ^ 3) != 0);
        ElytraTweaks module_1C12D49 = this;
        long unused6 = 0x67260B006C35B823L ^ l;
        this.field129 = new NumberSetting<Integer>(RenderImpl7.field245("]emck"), (int)20, 2 & 5, (int)20);
        ElytraTweaks module_1C12D410 = this;
        long unused7 = 0x614C0CE879351BC2L ^ l;
        this.field580 = new NumberSetting<Integer>(RusherhackImpl38.U("bzJ~_"), 5, 3 >> 2, (int)20);
        ElytraTweaks module_1C12D411 = this;
        long unused8 = 0x564415DE875C6726L ^ l;
        this.field275 = new BooleanSetting(RenderImpl7.field245("<enc:6f3059ad>"), (2 & 5) != 0);
        ElytraTweaks module_1C12D412 = this;
        long unused9 = 0x1D107B2189159EB8L ^ l;
        this.string76 = new NumberSetting<Double>(RusherhackImpl38.U("uoCzB"), 0.1, 0.01, 1.0).incremental(0.1);
        ElytraTweaks module_1C12D413 = this;
        long unused10 = 0xF53B610FABA21DDL ^ l;
        this.invoke32 = new NumberSetting<Double>(RenderImpl7.field245("]~hL`zu{"), 5.5, 1.0, 10.0).incremental(0.1);
        ElytraTweaks module_1C12D414 = this;
        long unused11 = 0x3889F1D0CB330E06L ^ l;
        long unused12 = 0x35273A0F12BE323BL ^ l;
        this.method54 = new BooleanSetting(RusherhackImpl38.U("XTvKMI|MzR"), RenderImpl7.field245("<enc:7c5024c1>"), (2 ^ 3) != 0);
        ElytraTweaks module_1C12D415 = this;
        long unused13 = 0x329DB29E7941E8ABL ^ l;
        long unused14 = 0x53A6F4B2A1B5282FL ^ l;
        this.field488 = new BooleanSetting(RusherhackImpl38.U("XTvK[OlG}JzT"), RenderImpl7.field245("<enc:595be089>"), (2 & 5) != 0);
        ElytraTweaks module_1C12D416 = this;
        long unused15 = 0x3FCC930F7904FEDAL ^ l;
        this.field307 = new BooleanSetting(RusherhackImpl38.U("PHXTpSqB"), 5 >> 3).setHidden((3 & 5) != 0);
        ElytraTweaks module_1C12D417 = this;
        long unused16 = 0x7F1AF5DD19EBB8D5L ^ l;
        this.invoke = new BooleanSetting(RenderImpl7.field245("V~iuqdpbf"), (4 ^ 5) != 0);
        ElytraTweaks module_1C12D418 = this;
        this.string8 = new Timer();
        ElytraTweaks module_1C12D419 = this;
        this.method12 = new Timer();
        ElytraTweaks module_1C12D420 = this;
        this.field449 = new HashSet();
        ElytraTweaks module_1C12D421 = this;
        this.field227 = new ArrayDeque();
        module_1C12D44.field395 = (2 & 5) != 0;
        module_1C12D44.field258 = -1;
        this.field130 = (3 ^ 3) != 0;
        this.invoke98 = (3 ^ 3) != 0;
        module_1C12D43.field296 = this.invoke98;
        module_1C12D43.field447 = 0.0;
        module_1C12D42.method40 = null;
        module_1C12D42.field563 = (2 & 5) != 0;
        this.field529 = 0L;
        this.field538 = 3 ^ 3;
        module_1C12D4.invoke9 = this.field538;
        module_1C12D4.field540 = -1;
        this.field476 = (5 >> 3) != 0;
        this.field169 = null;
        q = this;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[2 & 5] = this.field402;
        this.field49.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[5 >> 3] = this.field129;
        settingArray2[5 >> 2] = this.field580;
        this.field402.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[2 & 5] = this.string76;
        settingArray3[3 >> 1] = this.invoke32;
        this.field275.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[2];
        settingArray4[3 ^ 3] = this.field307;
        settingArray4[3 & 5] = this.invoke;
        this.field488.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[6];
        settingArray5[3 >> 2] = this.field380;
        settingArray5[4 ^ 5] = this.v;
        settingArray5[2] = this.field49;
        settingArray5[3] = this.field275;
        settingArray5[4] = this.method54;
        settingArray5[5] = this.field488;
        this.registerSettings(settingArray5);
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void field520(EventPlayerUpdate var1_2) {

    }
    private void field314() {
        long l = a ^ 0x1FA5C88CF998L;
        ElytraTweaks module_1C12D4 = iterator;
        Iterator<class_1297> iterator = WorldUtils.getEntities().iterator();
        Setting[] settingArray = ElytraFly.field22();
        block8: while (true) {
            class_1297 class_12972;
            Iterator<class_1297> iterator2 = iterator;
            while (true) {
                class_1309 class_13092;
                block12: {
                    class_1297 class_12973;
                    block11: {
                        if (!iterator2.hasNext()) break block8;
                        class_12973 = (class_1297)iterator.next();
                        try {
                            if (settingArray == null) break block11;
                            if (!(class_12973 instanceof class_1671)) continue block8;
                        }
                        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                            throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                        }
                        class_12973 = class_12972;
                    }
                    IMixinFireworkRocketEntity iMixinFireworkRocketEntity = (IMixinFireworkRocketEntity)((Object)((class_1671)class_12973));
                    try {
                        class_13092 = iMixinFireworkRocketEntity.getAttachedEntity();
                        if (settingArray != null) {
                            if (class_13092 == null) continue block8;
                        }
                        break block12;
                    }
                    catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                        throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                    }
                    class_13092 = iMixinFireworkRocketEntity.getAttachedEntity();
                }
                try {
                    if (class_13092.equals(Globals.mc.field_1724)) break;
                    iterator2 = iterator;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw ElytraTweaks.a(arrayIndexOutOfBoundsException);
                }
            }
            try {
                Globals.mc.field_1687.method_2945(class_12972.method_5628(), class_1297.class_5529.field_26999);
                continue;
            }
            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                int unused0 = 5 >> 2;
                boolean unused1 = module_1C12D4.field296;
                module_1C12D4.field296 = module_1C12D4.field296;
                if (settingArray == null) break;
                continue;
            }
            break;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x31A5;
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
                throw new RuntimeException("org/rusherhack/client/impl/ElytraTweaks", exception);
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
            ElytraTweaks.c[n2] = ElytraTweaks.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ElytraTweaks.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ElytraTweaks" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x718F;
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
                throw new RuntimeException("org/rusherhack/client/impl/ElytraTweaks", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ElytraTweaks.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ElytraTweaks.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ElytraTweaks" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 35;
            case 1 -> 11;
            case 2 -> 14;
            case 3 -> 59;
            case 4 -> 47;
            case 5 -> 13;
            case 6 -> 10;
            case 7 -> 63;
            case 8 -> 32;
            case 9 -> 54;
            case 10 -> 37;
            case 11 -> 23;
            case 12 -> 15;
            case 13 -> 26;
            case 14 -> 36;
            case 15 -> 4;
            case 16 -> 57;
            case 17 -> 12;
            case 18 -> 58;
            case 19 -> 44;
            case 20 -> 1;
            case 21 -> 20;
            case 22 -> 52;
            case 23 -> 29;
            case 24 -> 43;
            case 25 -> 18;
            case 26 -> 55;
            case 27 -> 39;
            case 28 -> 40;
            case 29 -> 46;
            case 30 -> 30;
            case 31 -> 45;
            case 32 -> 16;
            case 33 -> 41;
            case 34 -> 49;
            case 35 -> 38;
            case 36 -> 27;
            case 37 -> 51;
            case 38 -> 8;
            case 39 -> 17;
            case 40 -> 21;
            case 41 -> 24;
            case 42 -> 7;
            case 43 -> 31;
            case 44 -> 60;
            case 45 -> 9;
            case 46 -> 62;
            case 47 -> 19;
            case 48 -> 53;
            case 49 -> 42;
            case 50 -> 5;
            case 51 -> 33;
            case 52 -> 56;
            case 53 -> 2;
            case 54 -> 61;
            case 55 -> 6;
            case 56 -> 48;
            case 57 -> 34;
            case 58 -> 50;
            case 59 -> 22;
            case 60 -> 0;
            case 61 -> 3;
            case 62 -> 28;
            default -> 25;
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
        ElytraTweaks.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = ">\n\u0014v\u0016\\\"\u0010\u0016*\fH2\u0013];\b@4\u0016\u0007v\u0005Y8V\u0006,\rE\"V:6\u0012L?\f\u001c*\u001d|%\u0011\u001f+";
        objectArray[1] = Integer.TYPE;
        ElytraTweaks.k[1] = "java/lang/Integer";
        objectArray[2] = Void.TYPE;
        ElytraTweaks.k[2] = "java/lang/Void";
        objectArray[3] = "\u0007?}3Vp\u001b%\u007foLd\u000b&4~Hl\r#n3Mh\u0018!4\u0404";
        objectArray[4] = "+GWpX\u0013 HF?\"\u00173IVp\u0014\u0013$";
        objectArray[5] = "/:FU(+3 D\t2?##\u000f\u00185,%fR\u001e.*)&FU\u00181/$D\u001a4\r%<U\u001249";
        objectArray[6] = "\u0018\u007f\u0016\u0015[n\u0004e\u0014IAz\u0014f_XEr\u0012c\u0005\u0015Hk\u001e#\u0010XJ~\u0004~\u001eIZ5\u0000b\u0003WM5>@\u0018C@u4a\u0018^Go;h\u0007^E";
        objectArray[7] = "x\u0006\u000bg0\bx\u0006\u001c;<\u0007bM\u001c%<\u0012e<H{mS";
        objectArray[8] = "1\fJR\u001941\f]\u000e\u0015;+G]\u0010\u0015.,6\rMD";
        objectArray[9] = "GUuENNGUb\u0019BA]\u001eb\u0007BTZo6_\u0015";
        objectArray[10] = "\u0003]ZWG+\u001fGX\u000b]?\u000fD\u0013\u001aZ,\t\u0001N\u001cA*\u0005AZWf;\u0018[T\u0017R";
        objectArray[11] = "\u0012\u0005;cFN\u0019\n*,'@\u0012\u0001.v";
        objectArray[12] = "q SL'Aq D\u0010+NkkD\u000e+[l\u001a\u0016Zz\u001a";
        objectArray[13] = "V2m\u0017AvV2zKMyLyzUMlK\b(\u000e\u0015-";
        objectArray[14] = "\u0019m\u0010\"\u0007k\u0019m\u0007~\u000bd\u0003&\u0007`\u000bq\u0004WR?\\";
        objectArray[15] = "\u0002\u001d,\u0018\u0016?\u0002\u001d;D\u001a0\u0018V;Z\u001a%\u001f'n\u0005C";
        objectArray[16] = "1\u0015?pH):\u001a.?$*4\u0018,p\b";
        objectArray[17] = Boolean.TYPE;
        ElytraTweaks.k[17] = "java/lang/Boolean";
        objectArray[18] = "uh\u000e\u000es\u0015ir\fRi\u0001yqGCm\t\u007ft\u001d\u000e`\u0010s4\u001aYr\u0014\u007fwGiR\u0005hl\fRR\u0014{n\f";
        objectArray[19] = Float.TYPE;
        ElytraTweaks.k[19] = "java/lang/Float";
        objectArray[20] = "MX\u001c\f)UMX\u000bP%ZW\u0013\u000bN%OPb^\u0011p";
        objectArray[21] = ".\r)\u0011S\u0010.\r>M_\u001f4F>S_\n37o\n\u0007O";
        objectArray[22] = "=likdU=l~7hZ''~)hO V,w?\u0004";
        objectArray[23] = "\u0016wr\"\u0014\f\nmp~\u000e\u0018\u001an;o\n\u0010\u001cka\"\u0007\t\u0010+to\u0005\u001c\nvz~\u0015W\u001ai|i\b\rWLXe\u001e\u0010\u0017H``\u0012\u0010)itu\u0003\u000b>dxi+\u0016\u001d`";
        objectArray[24] = "\tc~D{N\u0015y|\u0018aZ\u0005z7\teR\u0003\u007fmD`V\u0016}7\u011a";
        objectArray[25] = ",M f6\u0000\u0005t<|4\\\u001f`,\u007f\u007fM\u0018s*:\"K\u0003u&z6\u0000$d;`8@\u0010:";
        objectArray[26] = "@t\u0013B/#\\n\u0011\u001e57LmZ\u000f1?Jh\u0000B<&F(3\u000024Nj\u0007";
        objectArray[27] = "466(+\n(,4t1\u001e8/\u007fe5\u0016>*%(8\u000f2j\u0003s*\u0017>6\u0019g:\u0014\u001a\u0014\u0018";
        objectArray[28] = "{\u000f(9+Z{\u000f?e'UaD?{'@f5m \u007f\n";
        objectArray[29] = ">\u0016X}/\u000e>\u0016O!#\u0001$]O?#\u0014#,\u001ekzQ";
        objectArray[30] = "K\u0019CG\u0018SW\u0003A\u001b\u0002GG\u0000\n\n\u0006OA\u0005PG\u000bVMEA\u001f\u000fHP\u0018\n\u0007\u000fRS\u0004V\u0002DcR\u000eJ\u001d:GG\u0000A\u001d";
        objectArray[31] = "5Rz~T;)Hx\"N/9K33J'?Ni~G>3\u000eh$O\")\u000eJ?T\">ui9J=";
        objectArray[32] = "-A.\u000bH03I4D*,4T";
        objectArray[33] = "\u0001`q\u001f/\u0011\u001fhkPH\u0010\u000esf\nn\u0016";
        objectArray[34] = "3@s\u001bym/ZqGcy?Y:Vgq9\\`\u001bjh5\u001cuVh}/A{Gx69\\`\\\u007far{Y\\sq2t}Gno3@\u007fgd{7W`pel5Fm";
        objectArray[35] = "F}BFR|F}U\u001a^s\\6U\u0004^f[G\u0007[\u000f,";
        objectArray[36] = "9w\\z|\u00039wK&p\f#<K8p\u0019$M\u0019f(]sqD5b\u0019\b'\u001df(";
        objectArray[37] = "S{ \u001fJ!S{7CF.I07]F;NAe\u0003\u001e\u007f";
        objectArray[38] = "lu,(N-po.tT9`leeS*f).pY6w)8r]?f)\u0018r]?f";
        objectArray[39] = "(\u0010b53f(\u0010ui?i2[uw?|5*'(n;";
        objectArray[40] = "/\\I5%^3FKi?J#E\u0000x;B%@Z56[)\u0000Km2E4]\u0000x;B%@Z5\u0012]%@ZN'O!ZK";
        objectArray[41] = "N[;l\u00131ET*#t3P_*hO";
        objectArray[42] = "}ZC\u000euna@ARozqC\nCkrwFP\u000envbD\n\u021f";
        objectArray[43] = ">]pHt-\"Gr\u0014n92D9\u0005j14AcHo5!C9\u01b0";
        objectArray[44] = Long.TYPE;
        ElytraTweaks.k[44] = "java/lang/Long";
        objectArray[45] = "_<?Dv\u007fC&=\u0018lkS%v\tkxU`+\u000fp~Y ?DJ\u007f],=\u0018WoD:1\u0004c";
        objectArray[46] = "j\u0019xtd-v\u0003z(~9f\u000019y*`El?b,l\u0005xtS6p\u0006L?b,l\u0005x";
        objectArray[47] = "[0u#4\u001eP?dlI\u000bB%f/";
        objectArray[48] = "E&f/#QE&qs/^_mqm/KX\u001c 9z\u0000\u000f ~`=Ktq*5w";
        objectArray[49] = "Iv^a\u0011\u0010Ul\\=\u000b\u0004Eo\u0017,\u000f\fCjMa\u0002\u0015O*_*\u0002\u0011Sv\\a\u000e\nBqU*M1Ic^#\u0006\u0004Dh\\\u0002\f\u0001Sh\\";
        objectArray[50] = "}?n\"\u0004'c7tmL'y=l*E<9\u000ej&N;t?l&";
        objectArray[51] = "D9\u00123N\u001eD9\u0005oB\u0011^r\u0005qB\u0004Y\u0003T*\u0017D";
        objectArray[52] = ",\u0012T\u0012M\u00040\bVNW\u0010 \u000b\u001d_P\u0003&NVJZ\u001f7NGEO\u0014m%EYQ\u0005\u0000\u0001]_Z\u001d/\u0001QPZ";
        objectArray[53] = Double.TYPE;
        ElytraTweaks.k[53] = "java/lang/Double";
        objectArray[54] = "{\u000e8\n^l{\u000e/VRcaE/HRvf4~\u0017\u0000=";
        objectArray[55] = "\r\u001c\u0014\n=y\r\u001c\u0003V1v\u0017W\u0003H1c\u0010&R\u0010c";
        objectArray[56] = "z0@0\\Lz0WlPC`{WrPVg\n\u0007'\u0007\u0010";
        objectArray[57] = "\u0007\"!,+s\u0007\"6p'|\u001di6n'i\u001a\u0018g1\u007f>\n+4q5E[se";
        objectArray[58] = "\u001d\u0003\\f^\u0019\u0001\u0019^:D\r\u0011\u001a\u0015+C\u001e\u0017_N<E\u0000\u0001_o!A\t\u0000";
        objectArray[59] = "0A\u0011T0E.I\u000b\u001bVQ)H4Pj";
        objectArray[60] = "n2uN\u0016br(w\u0012\fvb+<\u0003\b~d.fN\rzq,<\u0388";
        objectArray[61] = "\"M\u001c!\u0002\u0011<E\u0006n}\u0011-Y\u000f";
        objectArray[62] = "s[\u001b\u001b*{s[\fG&ti\u0010\fY&ana]\rv*";
        objectArray[63] = "k-4\n1\u0005k-#V=\nqf#H=\u001fv\u0017q\u001dn_";
        objectArray[64] = "h\u000b#\nk=h\u000b4Vg2r@4Hg'u1d\u001d3m\"\r;Eu'Y\\c\u0016";
        objectArray[65] = "+\u0014n\u001b[\u007f7\u000elGAk'\r'VEc!\b}\u001bHz-HlCLd0\u0015'EEk=\u0003{\u001bl|!\b}eEk=\u0003{`Yn%\u0012l";
        objectArray[66] = "\u001b-zu\u0002\t\u001b-m)\u000e\u0006\u0001fm7\u000e\u0013\u0006\u0017?mXQ";
        objectArray[67] = "P+\u0010rtFP+\u0007.xIJ`\u00070x\\M\u0011We,\u0016\u001a-\b=j\\a}]j)";
        objectArray[68] = "\u00121-0*z\u00121:l&u\bz:r&`\u000f\u000bj'r*";
        objectArray[69] = ":>\u0002(QJ:>\u0015t]E u\u0015j]P'\u0004B6\t\u0013";
        objectArray[70] = ">t!\u007f\u0007\u000f\u0017M=e\u0005S\rY-fNB\nJ+#\u0013D\u0011L'c\u0007\u000f6]:y\tO\u0002\u0003";
        objectArray[71] = "*K\"h216Q 4(%&Rk%,- W1h!4,\u0017##!00K h-+!L)#n\t*]0*%\u0007$M !/6<";
        objectArray[72] = "\u000e7bH5\u0003\u00058s\u0007_\u0000\u00114xL";
        objectArray[73] = "QVh59bMLji#v]O!x'~[J{5*gW\ni~*cKVj5&xZQc~eZQ@zw.";
        objectArray[74] = "\u0011R$qq\u000b8k8ksW\"\u007f(h8F%l.-e@>j\"mq\u000b\u0019{?w\u007fK-%";
        objectArray[75] = "yB,j\u0013DeX.6\tPu[e'\rXs^?j\b\\f\\e6\u0004_rU9j\u020c";
        objectArray[76] = "\u0017`\u0014]GW\u001co\u0005\u0012:O\u000fh\f[";
        objectArray[77] = "Ha\u0013Mq/T{\u0011\u0011k;DxZ\u0000o3B}\u0000Mj7W\u007fZ\u03ca";
        objectArray[78] = "F`*:\u0002pZz(f\u0018dJycw\u001clL|9:\u0011u@<(b\u0015k]acd\u001cdPw?:5sL|9Y\u001fsL";
        objectArray[79] = "\u000e{Z\u001f\u0015\n\u0005tKPv\u0007\u0010r";
        objectArray[80] = "l)i-6?l)~q:0vb~o:%q\u0013+;cf";
        objectArray[81] = "\u00159joE4\t#h3_ \u0019 #\"X3\u001fea.P&\u0013%jo~\r\u0015,j$E";
        objectArray[82] = "=\u001cdn\u000f?=\u001cs2\u00030'Ws,\u0003% &\"yTf";
        objectArray[83] = "B\u000e@>[\u0001^\u0014BbA\u0015N\u0017\tsF\u0006HRK\u007fN\u0013D\u0012@>`8B\u001b";
        objectArray[84] = "\u0013\b\b%=sf(\u0003*,<\u0007&\b!(fs";
        objectArray[85] = "\u0013\u0018\u0018|\u0012P\u0013\u0018\u000f \u001e_\tS\u000f>\u001eJ\u000e\"_fN\r";
        objectArray[86] = "-u<u\\\u0006-u+)P\t7>+7P\u001c0Ozl\u0007X";
        objectArray[87] = "U\u001a{'\u0013\fI\u0000y{\t\u0018Y\u00032j\u000e\u000b_Fy\u007f\u0004\u0017NFhp\u0011\u001c\u0014-jl\u000f\r";
        objectArray[88] = "q\u0002A!81m\u0018C}\"%}\u001b\bl&-{\u001eR!#)n\u001c\bj<!p\u0004U!-%s\u0015\b\u040c";
        objectArray[89] = "B\u0014L]jeB\u0014[\u0001fjX_[\u001ff\u007f_.\tA>8";
        objectArray[90] = "|o,C\u001fF`u.\u001f\u0005Rpve\u000e\u0001Zvs?C\fCz3.\u001b\b]gne\u001a\u0002A\u007fye(\u001bV}i\u000e\u0003\u0019Zgd";
        objectArray[91] = "(\u001d\u0007\\<Mr\u0014\u0002!vB%\u0006?EjA7~\u001eZoC'@TQ<=6\u0005\u0006_f\u0003|\u000eU!4@%N\u0015N|P-Ed";
        objectArray[92] = "\"L6\u0018HafS:O/qpQ\u001c\fECqA;\u0010Iwg=~\u001fFh|\u0004x\u001cWv-=~\fF(mR6\u001cN#\u001c";
        objectArray[93] = "\n\u0004Q8\u0005\u001bOY@%\u0000uH[M3\u007f\u000fHXA5AEC\u000b?";
        objectArray[94] = "a9\\[~te-\u001bW~\u0004&=\u0007O-C6TZ\u000bqg`%XS}e`TZ_\u007fmf$^K8afT";
        objectArray[95] = "`gN_@X?eK\u0014{\u04a6ZzMG\u0005\fd0F\u0014";
        objectArray[96] = "\u0010P%={\u001b\u0019\n2:ozL\u0007%<c\u0016~Sfc4A)Sb'\u007fDLTb'a\u0004)";
        objectArray[97] = "[&<T7[\u001d6?]^?x\u0011_N$\u0004A5c\b4\u0007H";
        objectArray[98] = "\u0010Lw`~IJEr\u001d4T\bosa%P\u000etpz39\u000eTvc$\u0007D_%\u001dvD\u001d\u001fer>T\u0015\u0014\u0014";
        objectArray[99] = "\u0015Jk]pd\u0012ZdQgYCJqrr6CJw6,:WM5\\\u007f\"\u0016H`6";
        objectArray[100] = ".Qtn\u0007Oy\b~k\u0016to\u0004or\u000b\u0018\u0017T-8\u0005LfVu4\u0007L\u0017\u0006}4X\u000bm\u0014k9\u001dt";
        objectArray[101] = "\u000f\u001aPu\u001c^C\u0005\u001dumT\\\u0000\u0000b\u0001f\u000b@P?]1Z\u0015];\u0012KH\u0003P~m";
        objectArray[102] = ">E=v=}x\u00057x(@b\u0012qs?,PF5(a@>F<p`1<\u001e0r`@>F<p`1<\u001e0r`@>F<p`1<\u001e0r`@>E=v=}x\u00057x(@";
        objectArray[103] = "x*Z\b\u0001z!+\u001e\u001fgr(kD\u0006\u000b@y.\u0015]]\u0017?lF\u001f\f)ug\u0015a";
        objectArray[104] = "\u001b6M_TBD4H\u0014o\u045c!h\bK\u000f\u0016\u001e6\u000fK\r\u001e";
        objectArray[105] = "]b+e]u\u000f\u007f?peyPh%z\fuif%j\b\u0013\\f|)\u001aiNpqle";
        objectArray[106] = "\u0019\u0002<\fn\u0002\u0014D?L\u0003\r\u001d\u0003`Po?JN<\n\u0003\u0012\u000b\u001d~\\=X\u0000N\u0000Pq\u0007\u0015\u0007a\n\u007f\u0005M\u007f9JjX\u0001\u0010qZbSp";
        objectArray[107] = ":.3\u0016S!>~.\u0006\u0014S\u01a0\u0013,\u0007Kba\"'\u001eQb\u0003*<\u0015\u001d\"lb,\u001d\u0016S";
        objectArray[108] = "])\u001a~\u000f,\u001bi\u0010p\u001a\u0011\nrG\u007f\u0006F](\u0017\"j(]\"I#\u001b*\u0005.K#";
        objectArray[109] = "\u0003Z>\u000bO>\\X;@t\u04509V/LJ~CD9A\u000f";
        objectArray[110] = "*\u007fnb\\\bu}k)g\u00d1\u0010bmz\u0019\\.(f)";
        objectArray[111] = "\r\u001b$9\u0016nA\u0004i9gd^\u0001t.\u000bV\rD-yg{\b\u0004+'\u001ea_\u0013xI\u0005aACe2\u0017bQ\u0019\u0014";
        objectArray[112] = "^eCwh\u0015\u00072Wx)r\u0242\n\u0016w\"C\u0004rJul\u000e\u0007\n\u0016w\"C\u0004rJul\u000e\u0007\n";
        objectArray[113] = "8AT\u0000yI}\u0005U]j*oXH\u0005y}<\b\u001d[\u0015\u0013cXYQd\u00169Z]\u001e";
        objectArray[114] = "\u001b}l\u0018HvB\"pSTHMwo2D!Mw\u0013\u0010B+As/VR(H\u001a";
        objectArray[115] = "l-R22^9z\u0013o5c0y_46\u000f\u0002-\u001bnoXUnX6/\bk$SeQ";
        objectArray[116] = "_))z.d\u001222eCtN!*j\u0014#\u0015}~<CjJ+2k='Q0-";
        objectArray[117] = "78\u0019f\"mh:\u001c-\u0019\u0104\rf]|~361\u0004v{\"";
        objectArray[118] = "4~Q\u001bt;fcE\u000eL#7wF\u0004\u000b3^xRTr\"$jDY7]4~Q\u001bt;fcE\u000eL";
        objectArray[119] = "^\nd(*\u000f\u001a\u0006f,fd\t\u0000f'z3^Q3|)d^\nd(*\u000f\u001a\u0006f,f";
        objectArray[120] = "[%%\u0016\u001djU-9Uq?T'$\u0006&l\u0005rpj\u001f>P6,Q\u00116Lu";
        objectArray[121] = "l\u000by\n\u001d\u0006r\u000ecWy\u001bt\u0004i]\u001c\u0017t\u0013zTyC+^p\b\bAsRr\by\u0004v\u0005)T\u0005\u001as\u001ft0";
        objectArray[122] = "l\u0019)\u0013/\\6]6Hv2\u02fba&\u001d,\f*\u001b4\u000b!IUX0\u001d!C:\u0010 \u0015*2";
        objectArray[123] = "CTF*C\"]\u0002L{#uRAp~JkRGp{_q_=D\u007fAf^SEsRh?";
        objectArray[124] = "\u000fV 2\u007f/J\u000b1/zA_\u0004\"T5q\u000b\u000b &;zZ\u0018N?l|\b\u00174-zqMh";
        objectArray[125] = "ajL\n98-u\u0001\nH22p\u001c\u001d$\u0000f<LBpWf5M\u0019p&dmA\u001bpWf5M\u0019p&dmA\u001bpWf5M\u0019p&dmA\u001bpWfq\u0015J98.a\u001dAH";
        objectArray[126] = "\u0003J^\u0018\fi[G\u001e[\u0003\u0000_AS\u0000Tlm\u0015\u0016P\u0002<:\u0015M\u0001O0K\u0010\u0017\u0003K\u007f:";
        objectArray[127] = "\u001dU:/\u001du[E9&t\u0011#t\u0005L\r3\u0007L0pK#\u0004E";
        objectArray[128] = "g'\u0004\tB_+8I\t3U4=T\u001e_ggy\tH3\t; HIB\fa\"L\u00063[0|\n\u0006II&qOy";
        objectArray[129] = "Pr:\u001d\u0015M\u000fp?V.\u03b6j,xWK\u0017Wj8]E\u0002";
        objectArray[130] = "\u001d/)T\u0007`G&,)Xq\u001f \u000bU[uy=4WQ-H<qU\u000f\u0010\u0012%w\u0017Ij\u00003zR6{\u0010qtVLi\u0006|1)Lk\u001b2!\u0017\u0006`HL";
        objectArray[131] = "\\j\u0011P\u0001'Wx\u0005\u001csrCm\f\u000b\u001f@\u0017(\\UC\u0017Tj\u000e\u0012\u0018)\u001ea]l";
        objectArray[132] = "\u0016t\u0000I|\u001bF-S\u001a\u007fdA%\u0000\u0013,3\u0016\u007fQG@]\u001f)SK?\rFz\u0000H";
        objectArray[133] = "PX\u0010\u0011\u001aZ\u0014\u0018\u0013P\u00021\u0006\u0004\u0005v\u0007X\u0018\u0004\u0003.]WY\u0019\bA\u0011H\u0014\u0019y";
        objectArray[134] = "\u0003 hRpPStk_\u0001^Yaj\flpRcG\u000bfT\\Dq\u0006}Rge`\u0003`TC~j\tAVYsi\u0002{?\u0002\"s\u0006gR[#7\u0011\u0001";
        objectArray[135] = "\u001b3&\bze\u001d0+\f\u0019j\u0013u\r\ned\u0002h-\u0017\u0019`\u001cy.\u0011g:\u0000p,l";
        objectArray[136] = "\u0000=j~\u0004LN$jz8_Q |.o\u0001\ts\"B\t]Auf8EWA,";
        objectArray[137] = "3I61Z\u0010mN63R/k\b5+XSm\u000eX4@\u0012f\u0004!*\b^mt";
        objectArray[138] = "\n\\TL4;\u0014\u0014\u0018GD$\u0002]\u0015 trRN\u0007Rzy\u0003]i";
        objectArray[139] = "\"P\u0006\fodxY\u0003q0u _$\r3q\u0006T\u0019\u001b7nF\u0002\t\u0000fj<N\u0003\u0000?\u0014<H\u0007\u000f5*vCTq";
        objectArray[140] = "V0\u0001Le:\u0013m\u0010Q`T\u0004j\u0002CeTVs\u0006\u001an;\u001ec\u000e\u0011\u001f";
        objectArray[141] = "{e\u0010\rt5$g\u0015FO\u0299A;\u0015\u001e\u007f{.s\u0005\u0016t\n";
        objectArray[142] = "e\u00020\u0011]jb\u0012?\u001dJW&\u00029\u001bC+1\u0015\r\u0017D+=\t9\u00018n2\u0006&\u001a\u0001h1\u00178K8n!\u0006f\u000bW&1\u000emz";
        objectArray[143] = " R|B%+m\u0003#\\\u001e\u0014\u0014$\u0005nBL R|B%+m\u0003#\\";
        objectArray[144] = "x\\=\u0018\u0010U4Cp\u0018a_+Fm\u000f\rm\u007f\n2YP:\u007f\u0000=\r\u0004\u00079@7\u0003\u0011:\u007fGdX\u0010U7WlSa";
        objectArray[145] = "E'Q/XE\u001a%Tdc\u01d9\u007f.F0\u001f\u0016D N,\\";
        objectArray[146] = "\u0017j\u0019wc1\t\"U|\u0013(\u001b`bvc4rpM&-7\bb[+hH";
        objectArray[147] = "\u0000<(}.\u001d\u001ej\",NJ\u0011)\u001e)'T\u0011/\u0017$1%\u00100$1/K\u0011<7?N";
        objectArray[148] = "?\u00003,\u0002#y@9\"\u0017\u001eh[n-\u000bI?\u0001>qg'?\u000b`q\u0016%g\u0007bq";
        objectArray[149] = "z.\u001e\u0006\u0014\u001d-w\u0014\u0003\u0005&9\u007f\u0005\f\t&zo\u0017Q\u0004I2\u007f\u001fZu";
        objectArray[150] = "n\u000f\f\u0010:\u007f1\r\t[\u0001\u0121T\u0016\u0010\u0000;$(\b\u0015\u001af";
        objectArray[151] = "!\u0014\u00057 \u0006zT\n*E\u016aAQ\bl:Fx\u0011\u00163<";
        objectArray[152] = "\u000bp*nRK\u0003&!=K+\\x>0D|\u000b&ni\u0018+\u000bp*nRK\u0003&!=K";
        objectArray[153] = "JC\u0017'G3\u0015Z\u0016=\u0019J\u001e]\u0015;_JJG_mF2\u0016E\u0011 EJJB\u0015eEsKL\u000b&\u0018JJZ\u0006lT%\u0002J\u000eg%";
        objectArray[154] = "`re\u0002\f9?p`I7\u04feZ~tE\ty lbHL";
        objectArray[155] = "W\u0007]l1o\r\u000eX\u0011orO?SumtO\tRQgcY\rDJdxOdDjbaXZ\u000ea1\u001f";
        objectArray[156] = "*\u001a~iiAt\u001d~ka~xC}`x~*Zy9s\u0011bJq2\u0002";
        objectArray[157] = ";V\fS+1=U\u0001WH>3\u0010!W57=\u0017jR*!0\u0011\u0014\b6(2l";
        objectArray[158] = "o6\u0014aS\u0004miCcQ~=7\u001aw}EmiN\u000f\u0013\u001a;*\u001cbKFf6\r\u000f";
        objectArray[159] = "D,\u001dI\u001a3O,\u0010\u0018fdZ1\u001f\u0016\u001d\t\u0013|K\u0011\b{\u001dw\u001a\u0002fbJqH\r\u001cp\\|\rr";
        objectArray[160] = "(t\u0017\u007fr-:w\u0007%\u00033'h\u0005&o\u0001u%[y\u0003=#)[>y/5$\u001eA";
        objectArray[161] = "ehO\"\u0004n>(@?a\u009c\u0005kM)\u00117<mN8\u000ff\u0005";
        objectArray[162] = " N.\"u\u0001r\u001d~z)0|\u00138}s\\NN\u007f'+0c\u0005&c\u007f\u000e)\u000eu\u001d";
        objectArray[163] = "u5[e\u0015\u001b*7^..\u00cdOk\u001f\u007fIEt<FuLT";
        objectArray[164] = "3w5I/;x n\u000fV89\u00110\u001a9=/!W\u001e?d|2-\f)i9M";
        objectArray[165] = "a|mo\u0005\u000b>~h$>\u051a['.m\u0003\u0005d\"/*A";
        objectArray[166] = "3Wti\u0014|a\u0004$1HMo\nb6\u0012!]W%lEMp\u001c|(\u001es:\u0017/V";
        objectArray[167] = "\u0010$]CS=O&X\bh|*\u007f\u001eAU3\u0015z\u001f\u0006\u0017";
        objectArray[168] = "V+GQ}p\u0003|\u0006\fzM\n\u007fJWy!8+\u000e\r qohMU`&Q\"F\u0006\u001e";
        objectArray[169] = "kzrfL\u007f'e?f=u8`\"qQGh\"x&=j.~<}\u0003 %-B";
        objectArray[170] = "gY\u0011T\u0011h+F\\T`b4CAC\fPc\u0003\u001c\u001d]\u0007`\u0006PB\u0003:5Q\u0011\u001f\u0004\u0007";
        objectArray[171] = "CVO\u001dm6\u000fI\u0002\u001d\u001c<\u0010L\u001f\np\u000eD\u0000@\\,YD\nO\byd\u0002JE\u0006lY";
        objectArray[172] = ";&iU\u007f8d$l\u001eD\u04c3\u0001;jM:l?qa\u001e";
        objectArray[173] = "\u001a'/\u00165y\u0013u!\u0013pFf\fA;\f\u000be\u0017\u001fO%vC7 FwxFr";
        objectArray[174] = "W`x\u0002d\rH?9B\u0016KEb;_Q[,|=Ph^\u001266\u0003\u0016NJ8v@.Q\u0015y62";
        objectArray[175] = "LR6\u001fZE\u0016[3b\u0005TN]\u0014\u001e\u0006P(\u00009\u0013SKRL3\u0013\n5CXh\\\u0014OQNe\u0019k^A\fk\u001d\u0011LW\u0001.b\u0011NJO>\\[E\u00191";
        objectArray[176] = "[\u001c\n(:@\u0017\u0003G(KJ\b\u0006Z?'x[C\u0000hKD\fG\u0004'1V\u001aJAX";
        objectArray[177] = "%/\u007f\u0018jYa0sO\rOv\"P\u0018i]v^>A0Cu,0JaP\u001b";
        objectArray[178] = "g\u0000y\u0017 3g]5F:R;\u0003!zdko\u0001\u007f\u000bf3c\u0003\u007fzdko\u0001\u007f\u000bf3c\u0003\u007fzdko\u0001\u007f\u000bf3c\u0003\u007fz";
        objectArray[179] = "vCa\u0004yH\u007fYm\u001f\u0017JcEa\u0005{x5\u0007;Z&/7DhRf@\u007fT`Y\u0017";
        objectArray[180] = "\u0007.e.x[U5x$\u001eD\t)L,uH\t)\u0014(eMU7%#|WUU";
        objectArray[181] = "\u0014&\u0017=9\u001cK$\u0012v\u0002\u0458.*\u0006z<\\T8\u0010wy";
        objectArray[182] = "#=I\u000eC\u001eg1K\n\u000fut7K\u0001\u0013\"#f\u001eZAu#=I\u000eC\u001eg1K\n\u000f";
        objectArray[183] = "\u0019OnzMFL\r6o&DF\u00127{q\u0013\u0018Aj\u0017\u0017RN\u0006#vV\u001a\u001d\u0016";
        objectArray[184] = "U`\u00001q\u000e\u0000\"X$\u001a\f\n=Y0M[U`\u0002\\s\u001fWkP6~YT+";
        objectArray[185] = "c=RzD^<?W1\u007f\u0418Yf\u0011xBPfc\u0010?\u0000";
        objectArray[186] = "IIg\u0016S{\u0013Un\u0014.dPFm\u0011RbV+r\t\u0013i\\RlA_b,";
        objectArray[187] = "5KZb_ojI_)d\u0325\u000fRFr^4sLCh\u0003";
        objectArray[188] = "I{P\u0019y\u0004Mo\u0017\u0015yt\u001cq\u0012\u001a#\u0019.\u007f\u000b\r*tI/^\u0013\u007f\u0005KwR\u0011\u007ft";
        objectArray[189] = "Z*EH\u0004>\u0002cP\u001eE\u000f\u0018\u007fAi\u0011i\b\u007fYF\u0015ccyT\u001fFp\u0019kB\u0012\u0003\u000fZoT\u0012\t`\u0012\u007f\\\u0019x";
        objectArray[190] = "\n?3'50U=6l\u000e\u03d003\"`0pJ!4mu";
        objectArray[191] = "?,r\u001aa\u0002s3?\u001a\u0010\bl6\"\r|:>q{Z!m8pr\u000fuP~0x\u0001`m";
        objectArray[192] = ".\t\n'Y~fQ\u00049A\u0018l\u0005\u0019\f^dv\u000f\u0003I\u0000\"'\r\u0000tFb-\u0003\u0015I\u0000e~X\u0014&HuvSe";
        objectArray[193] = "kd\u0014|brb~\u0018g\fp~b\u0014}`B. N*\foh|\nq2%c/t";
        objectArray[194] = ",%]cU8?&\u001e:+8,eF8G\n|#\u0019o\u0014],b@nIl'{Zn+d<p\u0016.D,,x\u001d_";
        objectArray[195] = "hX;/A\"aB74/ }^;.C\u0012+\u001bdu\u0012EwP4,W$-^6t/|mKk8@4}C`I";
        objectArray[196] = "i\f44\u0006c7\u000b46\u000e\\9]6T]lmR4&Sg<AZ?\u0004anN -\u0012l+1";
        objectArray[197] = "J(d\u000b\u001b\u0012\u000fuu\u0016\u001e|\u0012mG\b\u0019\u0000\u0002\u0016a\u0004\\B\fls\u0012Q\u0007s";
        objectArray[198] = "P\u0016\u0016\u0006\u001b+^\u001e\nEw~_\u0014\u0017\u0016 -\u000e@Kz\u0019\u007f[\u0005\u001fA\u0017wGF";
        objectArray[199] = "\u0011&\u001a\u0011eRJf\u0015\f\u0000\u01caqf\r\u0011~\u0000O,\u0006B";
        objectArray[200] = "\u0000\u0000f['?F@lU2\u0002W[;Z.U\u0000\u0001k\u0004B;\u0000\u000b5\u000639X\u00077\u0006";
        objectArray[201] = "+3\u0001\"?Vck\u000f<'0}?\u0012\t8Ls5\bLf\n\"7\u000bq J(9\u001eL";
        objectArray[202] = "aO\u001e}xv>M\u001b6C\u054f[V\u0002my-'H\u0007w$";
        objectArray[203] = "FZhyCp\u0010\u000e;/3,OO5w^\u0000OJ/n^\r@J\tyU1bX(nR Ep.yVM\u0010L;$B\"X\\3/3";
        objectArray[204] = "\b|:yrb\u000f|:g2\u0007_&,f P\b|z8L>\n<:<)9\n<$|";
        objectArray[205] = "\u0015M%c #S]&jIX*7?z*|\u0005\u000byj)u";
        objectArray[206] = "rH+\"\u001e|)\b$?{\u0487\u0012\u0012},\u0019 +I=#\u0004";
        objectArray[207] = "a?$MZJ8>`Z<L8e!I<\u001e!kjUSV1ca$";
        objectArray[208] = "KIIR?\u000b\u0010\tFOZ\u0113+\u0018L\rdMQ\nZ\u0000!";
        objectArray[209] = "Z\u0010-\u0003`\u0013\u0005\u0012(H[\u0186`\t1\u0013aH\u001c\u00174\t<";
        objectArray[210] = "A0\u00103X\u001dCkL|Tw\u001db\u0000mB\u001b/6F5\u001dKx6Lg\u001a\u0016Id\u001f7BJx";
        objectArray[211] = "J1\u0012y,u\f!\u0011pE$J6\u0018~>I\u0003{Ly+;\rp\u001djE\"ZvOe?0L{\n\u001a";
        objectArray[212] = " \u00071\u0000\u0003OeZ \u001d\u0006!a^;\u0002y\u0011)\u0004<\b\u000b\u001f\"U/f";
        objectArray[213] = "rSzTkJ(]x\f\u0013EtLq]D\u0011+\u0010$\u0000\u0013LgNpIr\u0016iL(";
        objectArray[214] = "\u0000B\u000f_]-\\@A\u0012^UB^V\u0014B.fCC\u000e>lY\u0012\u000e\rF0[\\C\u000e>>P\u001f\u0001\u0011D,F\u0012Dn";
        objectArray[215] = "|\t8Tm\u0013#\u000b=\u001fV\u0262F\u0014;L(Gx^0\u001f";
        objectArray[216] = "\u0017\fC\u001d\rtOEVKLEOOp\u001e\u0017.CP_\u001a\u001dEE]\u0006I\u000e?WK\u000b\fq";
        objectArray[217] = "\f B\u0007Hk\t!\u0005Ey/]gz[\u00158]}:Q\u0010i\u000ed@C\u0006dK\u001b\u0006\u0001\u0001i\u0001$\u0003\u0000F+0";
        objectArray[218] = "\u001f\u0014b$v`@\u0016goM\u02f1%\u0018scs _\nen6_";
        objectArray[219] = ".#++M\u0010q!.`v\u0401\u0014}j`\u0015\u0017e\u007f2l\u0017\u0017";
        objectArray[220] = "k5Sw\u0001\u0013noQsNb90WsfYnf2;\u0001_19@5\n\u000e\"W";
        objectArray[221] = "b\u0001IGcw=\u0003L\fX\u0219XZ\nEeyg_\u000b\u0002'";
        objectArray[222] = "u]\u0003\u0007\u001bn*_\u0006L 8O\u0001K\u0018\u001b0+Q\u0007\u001e\u001cQt\n\u001eFA5$F\u0018A ";
        objectArray[223] = "\u0002BC\u007fO:N]\u000e\u007f>0QX\u0013hR\u0002\u0001\u0015B?>;SA\u000fc\u00055[]L\u000f\\5N\u001a\u0002tN6^@s";
        objectArray[224] = "P1f1/}\u001c.+1^w\u0003+6&2EShgp^y\u0007jh>$k\u0011g-A";
        objectArray[225] = ",dYtQLsf\\?j\u0399\u0016?\u001avWB):\u001b1\u0015";
        objectArray[226] = "2\u0016njlz6\u0006enkEd\u0002iZ79j\u0013d\u0017)?k\t{p %g\u0012\u0015";
        objectArray[227] = "T,+T19\u000b..\u001f\n\u00cfnwhV77Qri\u0011u";
        objectArray[228] = "|2:\u001f<9)e{B;\u0004 f7\u00198h\u00122sCa<Eq0\u001b!o{;;H_";
        objectArray[229] = "\u001ff4\u001a\u0006\bSyy\u001aw\t@m`\u0006 Z\u0010?:j\u001c\u000e\u001c>{\u0010\u000e\u0018\u0011{";
        objectArray[230] = "/%\u0010I8KzgH\\SIpxIH\u0004\u001e./\u0011$mA!e\\K!^le";
        objectArray[231] = "|\"\\\u001d6-# YV\r\u03a4Fy\u001f\u001f0#y|\u001eXr";
        objectArray[232] = "ra\u001d?\r>-c\u0018t6\u0272Hm\fx\b~2\u007f\u001auM";
        objectArray[233] = "\"1kRq\f}3n\u0019J\u0150\u0018=z\u0015tLb/l\u00181";
        objectArray[234] = "(t~9\u001eZ2#ijpM3\"cj'\u001dkp;\u0006\n\u0018+pi\u007f\u0010O<#";
        objectArray[235] = "A[[|\u001f\b\rD\u0016|n\u0002\u0012A\u000bk\u00020F\rP<VgFV\u0004gR\f\u0002Z\u0006c\u001egF@\u0002<\u001f\b\u000eP\n7n";
        objectArray[236] = "$6/tM<.1up5)/7\u0000sI/)+$cx >*5~5!\" rs\u000f*\"-#\u000f";
        objectArray[237] = "{gl[\u001cvz22Pr{m!\b]\u001b{m]*[\u0011wialK\u0012~\u0000";
        objectArray[238] = "\"}Hek\u0012=\"\t%\u0019K?g(<}W4\u001b\f.{T2%F%(*";
        objectArray[239] = "+KgXb?5\u001dm\t\u0002\u046cW^`\u00062go@6\fc";
        objectArray[240] = "UN,[>O\nL)\u0010\u0005\u0273o\u0010jOc\n\u0001U7^~\u000f";
        objectArray[241] = "F]fFv\u0004T^v\u001c\u0007\u001aIAt\u001fk(\u001f\u0004)G;\u007f\u0015Qe@y\u0005Y[e\u0019\u0007\u0014M\u0000*\u0007}\u0006[\rox";
        objectArray[242] = "N\u0018q\u0010;\u0015\u001cK!Hg$\u0012EgO=H \u0018 \u0015d$\rSyQ1\u001aGX*/";
        objectArray[243] = "\u000fq\\[*tVp\u0018LL|_0BU N\u000eu\u0013\ts\u0019\u000fq\\[*tVp\u0018LL";
        objectArray[244] = "Hh'\u007f\u000b\u001f\u00104zc\u001ar\u0014a6e\u000f\u001e&5p5SHq5*5Y\u0011\ti({\u0014\u0012q";
        objectArray[245] = "nIJ{\u000f\u000e1KO04\u02a9T\u0012\ty\t\u0000k\u0017\b>K";
        objectArray[246] = "\u0000!\u001aFY<\r?\u001bM4k\u0006&,I]u\u0006 ,LHo\u000bZ\u0018HVx\n4\u0019DEvk";
        objectArray[247] = "AU\u0018z)`\u001eW\u001d1\u0012\u04eb{O\u0018~`6\u0018^\u001bby";
        objectArray[248] = "uG\u007fe1_*Ez.\n\u0137OZ|}t\u000bq\u0010w.\nY2I7ne\u0011\"A<\u001f";
        objectArray[249] = "\re*sIl\u0000{+x$;\u000bb\u001c|M%\u000bd\u0015q[T\n{&dE:\u000bw5j$";
        objectArray[250] = "\u0016,\u0004Rs}I.\u0001\u0019H\u00a7,wGPus\u0013rF\u00177";
        objectArray[251] = "UYD\\\u0004#\u0003U\u0013\u001b\u0010\u0019\t]TF\u0019u;\r\u0016\u001cN\u0019\u0016KJX\u0015'\\@\u0019&";
        objectArray[252] = "=7:D\u001e.s.:@\"=l*,\u0014uc3|yx\u0013?|\u007f6\u0002_5|&";
        objectArray[253] = "^kqu\n:\u0013:.k10Z+\"pJ]\u0013fvw_/\u001dm'd16JkukK$\\f0\u0014";
        objectArray[254] = "A%60\tFD&#v7\u0016C%2bQ\u0001b>-br\u001cZ;)t7\u0000F!:fT\u0011E=#\u000f";
        objectArray[255] = "ur\u0000\u0010BEv}\u0019K(R{g\u0004\u0014D`/!YN\u00117xt\u0001\u000fD\fv|\u001dL(";
        objectArray[256] = "\"\u000bujQll\u0012unm\u007fs\u0016c::!\"@<V\\}cCy,\u0010wc\u001a";
        objectArray[257] = "\tpH:3yEo\u0005:BsZj\u0018-.A\u000e&Cu|\u0016\u000e}\u0017!~}Jq\u0015%2\u0016";
        objectArray[258] = "J(yyV\u0007O&;%O~.H:u\u0014O\u00100fwZ\u0002\u0013H:u\u0014O\u00100fwZ\u0002\u0013H";
        objectArray[259] = "K)&9Gz\u00076k96{\u0014\"r%a.Ds*I[)\u000esh,H*M*";
        objectArray[260] = "?w2\u0018 >sh\u007f\u0018Q4lmb\u000f=\u0006?/8XhQ8lkX >p|cSQ";
        objectArray[261] = "Iu1h\nM\u0016w4#1\u000bs(.jKILw,o\u0000";
        objectArray[262] = "\u0005^=Zm=AR?^!VQL/X5-<\u0005b\f28N\u000bi]!VW\\o\u000f.,EJbJQ";
        objectArray[263] = "br>m8\u0015=dz7J\u000eh\u001e}aw\u0006hr(#/\u0013";
        objectArray[264] = "f\u001c\u001d'\u0010pkZ\u001eg}\u007fb\u001dA{\u0011M6^\u001e G\u001a6\u000bXqB#b\u0010\u001f!\u000f\u001a6[]}\u0002{?\u0001Jz\u0016\u001a";
        objectArray[265] = "\u0007O\u001bgSXO\u0017\u0015yK>EC\bLTB_I\u0012\t\n\u0007\u000fMLx\b_\u0003OL\t\n\u0007\u000fMLx\b_\u0003OL\t\n\u0007\u000fMLx\b_\u0003OL\t\nCW\u001e\u0005fBS_\u0015t";
        objectArray[266] = "\u0006x}Yd$\t:q\u001aYw\t=EJ#f\t;E[0d\tAu\\7s\tyxB6xd";
        Object[] objectArray2 = objectArray;
        objectArray[267] = "\u0000O\t#=]R\u001cY{al\\\u0012\u001f|;\u0000nOX&mlC\u0004\u0001b7R\t\u000fR\u001c";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ElytraTweaks.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ElytraTweaks.j[n] = clazz = Class.forName(k[n]);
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
        Field field = ElytraTweaks.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ElytraTweaks.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ElytraTweaks.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ElytraTweaks.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ElytraTweaks.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ElytraTweaks.o(clazz3, string2, clazz2)) != null) {
                    ElytraTweaks.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ElytraTweaks.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ElytraTweaks.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ElytraTweaks.D(835484855137701L, 0L);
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
        Method method = ElytraTweaks.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ElytraTweaks.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ElytraTweaks.C(l, l2);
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
                clazz3 = ElytraTweaks.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ElytraTweaks.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ElytraTweaks.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ElytraTweaks.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ElytraTweaks.D(835484855137701L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ElytraTweaks.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ElytraTweaks.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ElytraTweaks.D(835484855137701L, 0L);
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
            if (c == 'y' || c == 'H' || c == '\u00e3' || c == 'a') {
                field = ElytraTweaks.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ElytraTweaks.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ElytraTweaks.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ElytraTweaks" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ElytraTweaks.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElytraTweaks.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ElytraTweaks.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

