/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl;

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
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_1893;
import net.minecraft.class_2338;
import net.minecraft.class_745;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.GlobalsImpl4;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.Rusherhack$86;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$273;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoEXP
extends ToggleableModule {
    private final BooleanSetting field101;
    private final NumberSetting<Integer> string109;
    private final BooleanSetting invoke137;
    private boolean field522;
    private int field500;
    private final Map<class_1304, class_1799> field622;
    private final BooleanSetting string154;
    private final BooleanSetting field301;
    private final BooleanSetting string124;
    private final EnumSetting<Rusherhack$273> field217;
    private final BooleanSetting string29;
    private final Queue<Runnable> invoke12;
    private final NumberSetting<Float> string17;
    private final BooleanSetting field319;
    private final BooleanSetting field338;
    public static AutoEXP field219;
    private final BooleanSetting string31;
    public boolean field330;
    private final NumberSetting<Integer> string152;
    private final BooleanSetting field138;
    private final Timer field372;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    private static /* synthetic */ boolean lambda$reequipArmor$8(class_1799 class_17992, class_1799 class_17993) {
        long l = a ^ 0x43D7AE83383L;
        class_1799 class_17994 = class_17992;
        class_17992 = class_17993;
        class_17993 = class_17994;
        return class_1799.method_7973(class_17992, class_17993);
    }

    private void invoke29(String object) {
        long l = a ^ 0x28C03378CF2L;
        AutoEXP module_2A52DB = object2;
        Object object2 = object;
        object = module_2A52DB;
        try {
            if (((Boolean)((AutoEXP)object).field301.getValue()).booleanValue()) {
                ChatUtils.print((String)object2);
            }
        }
        catch (class_151 class_1512) {
            throw AutoEXP.a(class_1512);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private void field474() {

    }
    @Override
    public void onEnable() {
        long l = a ^ 0x73B7C8933449L;
        this.field622.clear();
        this.field500 = -1;
    }

    private static /* synthetic */ void lambda$reequipArmor$10(int n) {
        long l = a ^ 0x20E21AE70C3AL;
        InventoryUtils.clickSlot(n, (3 & 5) != 0);
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe(stage=Stage.ALL, priority=-997)
    private void field321(EventPlayerUpdate var1_1) {

    }
    public AutoEXP() {
        super("AutoEXP", "Automatically repair your armor", ModuleCategory.COMBAT);
        long l = a ^ 0x39C526D56D7FL;
        long unused0 = 0x4B85001B14868C02L ^ l;
        long unused1 = 0x707264BC39A3D2F1L ^ l;
        AutoEXP module_2A52DB = this;
        long unused2 = 0x254FC2AF18738AB3L ^ l;
        this.field217 = new EnumSetting<Rusherhack$273>("Mode", Rusherhack$273.MACRO);
        AutoEXP module_2A52DB2 = this;
        long unused3 = 0x5A8FE4E0CCDFDA3AL ^ l;
        long unused4 = 0x4E600B2917EC8D2BL ^ l;
        module_2A52DB.string152 = new NumberSetting<Integer>("Durability%", "The percentage at which armor should be repaired", (int)50, 3 >> 2, (int)99);
        AutoEXP module_2A52DB3 = this;
        long unused5 = 0x4A0AF7E1EDD00165L ^ l;
        long unused6 = 0x2E809E47EE2B8389L ^ l;
        this.field138 = new BooleanSetting("DynamicArmor", "Takes off and reequips armor to reduce xp usage", 3 >> 1);
        AutoEXP module_2A52DB4 = this;
        long unused7 = 0x6B874835C59D6DCFL ^ l;
        this.string109 = new NumberSetting<Integer>("Delay", 5 >> 2, 3 >> 2, (int)20);
        AutoEXP module_2A52DB5 = this;
        long unused8 = 0x1311CA196FDE2B83L ^ l;
        long unused9 = 0x98C06831A38ED37L ^ l;
        this.string31 = new BooleanSetting("PauseAutoArmor", "Pause the AutoArmor module", 3 >> 1);
        AutoEXP module_2A52DB6 = this;
        long unused10 = 0x6ED159679B78207FL ^ l;
        long unused11 = 0x2E356D6C08A7F74EL ^ l;
        this.string154 = new BooleanSetting("Smart", "Pauses while a player is in range", (3 & 5) != 0);
        AutoEXP module_2A52DB7 = this;
        long unused12 = 0x5292949CFF4E148CL ^ l;
        this.string17 = new NumberSetting<Float>("Range", Float.valueOf(10.0f), Float.valueOf(0.0f), Float.valueOf(50.0f));
        AutoEXP module_2A52DB8 = this;
        long unused13 = 0x63D24F1A76F9DF73L ^ l;
        long unused14 = 0x4E3C9BFD55B74C1CL ^ l;
        this.string124 = new BooleanSetting("AllowXCarry", "Stores unequipped armor in your crafting slots", (4 ^ 5) != 0);
        AutoEXP module_2A52DB9 = this;
        long unused15 = 0x3A250BC4879ED632L ^ l;
        long unused16 = 0x672E81DF27AFFB47L ^ l;
        this.field319 = new BooleanSetting("IgnoreElytra", "Don't unequip your elytra if you are flying", (2 ^ 3) != 0);
        AutoEXP module_2A52DB10 = this;
        long unused17 = 0x463DE83AC3568733L ^ l;
        long unused18 = 0x37B8D93557F81736L ^ l;
        this.field101 = new BooleanSetting("AutoSwitch", "Automatically switches to xp bottles", (2 ^ 3) != 0);
        AutoEXP module_2A52DB11 = this;
        long unused19 = 0x524C44CA1C376473L ^ l;
        long unused20 = 0x10B32868188E8739L ^ l;
        this.invoke137 = new BooleanSetting("Silent", "Switch server side only", 3 >> 1);
        AutoEXP module_2A52DB12 = this;
        long unused21 = 0x5596E637BB4359C2L ^ l;
        long unused22 = 0x47116D3B6EA66D5DL ^ l;
        this.field338 = new BooleanSetting("Return", "Returns to the previous item you were holding", (4 ^ 5) != 0).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    l = a ^ 0x2D55D039636EL;                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            bl = (Boolean)this.invoke137.getValue();
                            if (nArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw AutoEXP.a(class_1512);
                        }
                        return (3 >> 1) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw AutoEXP.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        AutoEXP module_2A52DB13 = this;
        AutoEXP module_2A52DB14 = this;
        long unused23 = 0x7E5480B9C4099181L ^ l;
        module_2A52DB14.string29 = new BooleanSetting("Rotate", 3 >> 1);
        AutoEXP module_2A52DB15 = this;
        long unused24 = 0x37B39CC9E91DE714L ^ l;
        module_2A52DB13.field301 = new BooleanSetting("Debug", (3 & 4) != 0).setHidden((2 ^ 3) != 0);
        AutoEXP module_2A52DB16 = this;
        module_2A52DB15.field622 = new HashMap<class_1304, class_1799>();
        AutoEXP module_2A52DB17 = this;
        module_2A52DB13.invoke12 = new ConcurrentLinkedQueue<Runnable>();
        AutoEXP module_2A52DB18 = this;
        this.field372 = new Timer();
        this.field500 = -1;
        field219 = this;
        long unused25 = 0x3CA39DD5F0F40532L ^ l;
        AutoEXP module_2A52DB19 = this;
        RusherhackImpl49.field381.invoke29().registerField(module_2A52DB19, Pair.$("isActive"), (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)() -> {
            int n;
            block9: {
                block10: {
                    l = a ^ 0x46F0A24A0D25L;                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            try {
                                try {
                                    n = (this.isToggled()) ? 1 : 0;
                                    if (nArray != null) break block9;
                                    if (n != 0) {
                                    }
                                    break block10;
                                }
                                catch (class_151 class_1512) {
                                    throw AutoEXP.a(class_1512);
                                }
                                n = (this.field522) ? 1 : 0;
                                if (nArray != null) break block9;
                            }
                            catch (class_151 class_1513) {
                                throw AutoEXP.a(class_1513);
                            }
                            if (n == 0) break block10;
                        }
                        catch (class_151 class_1514) {
                            throw AutoEXP.a(class_1514);
                        }
                        n = 2 ^ 3;
                        break block9;
                    }
                    catch (class_151 class_1515) {
                        throw AutoEXP.a(class_1515);
                    }
                }
                n = 0;
            }
            return n != 0;
        })))));
        Setting[] settingArray = new Setting[5];
        settingArray[3 >> 2] = this.string109;
        settingArray[3 >> 1] = this.string31;
        settingArray[2] = this.string154;
        settingArray[3] = this.string124;
        settingArray[4] = this.field319;
        this.field138.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3 >> 1];
        settingArray2[5 >> 3] = this.string17;
        this.string154.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[2 & 5] = this.invoke137;
        settingArray3[4 ^ 5] = this.field338;
        this.field101.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[6];
        settingArray4[3 & 4] = this.field217;
        settingArray4[4 ^ 5] = this.string152;
        settingArray4[2] = this.field138;
        settingArray4[3] = this.field101;
        settingArray4[4] = this.string29;
        settingArray4[5] = this.field301;
        this.registerSettings(settingArray4);
    }

    @Subscribe
    private void field344(EventUpdate object) {
        long l = a ^ 0x11BBAA7B5A3FL;
        int[] nArray = AutoTotem.field156();
        AutoEXP module_2A52DB = object2;
        Object object2 = object;
        Object object3 = object = module_2A52DB;
        while (true) {
            Object object4;
            block10: {
                try {
                    try {
                        try {
                            if (((AutoEXP)object3).invoke12.isEmpty()) break;
                            object4 = object;
                            if (nArray == null) {
                            }
                            break block10;
                        }
                        catch (class_151 class_1512) {
                            throw AutoEXP.a(class_1512);
                        }
                        if (!((AutoEXP)object4).field372.ticksPassed((Integer)((AutoEXP)object4).string109.getValue())) break;
                    }
                    catch (class_151 class_1513) {
                        throw AutoEXP.a(class_1513);
                    }
                    object4 = ((AutoEXP)object).invoke12.poll();
                }
                catch (class_151 class_1514) {
                    throw AutoEXP.a(class_1514);
                }
            }
            object2 = (Runnable)object4;
            try {
                if (object2 == null) break;
                Object object5 = object;
                object3 = object5;
                object2.run();
                ((AutoEXP)object5).field372.reset();
            }
            catch (class_151 class_1515) {
                throw AutoEXP.a(class_1515);
            }
        }
    }

    @Override
    public void onDisable() {
        long l = a ^ 0x5C1B36B03168L;
        AutoEXP module_2A52DB = this;
        AutoEXP module_2A52DB2 = module_2A52DB;
        module_2A52DB.field474();
        try {
            while (true) {
                if (!module_2A52DB2.invoke12.isEmpty()) {
                    AutoEXP module_2A52DB3 = this;
                    module_2A52DB2 = module_2A52DB3;
                    module_2A52DB3.field344(null);
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw AutoEXP.a(class_1512);
        }
    }

    private static /* synthetic */ void lambda$unequipArmor$6(int n) {
        long l = a ^ 0x5128EDB8217EL;
        InventoryUtils.clickSlot(n, (5 >> 3) != 0);
    }

    /*
     * WARNING - void declaration
     */
    private int field430(Predicate<class_1799> predicate, boolean bl) {
        int n;
        block32: {
            Object object;
            block36: {
                CallSite callSite;
                Object object2;
                int[] nArray;
                long l;
                block30: {
                    block31: {
                        l = a ^ 0x82993979E93L;
                        nArray = AutoTotem.field156();
                        AutoEXP module_2A52DB = this;
                        try {
                            try {
                                object2 = ((Boolean)module_2A52DB.string124.getValue()).booleanValue();
                                if (nArray != null) break block30;
                                if (object2 == 0) break block31;
                            }
                            catch (class_151 class_1512) {
                                throw AutoEXP.a(class_1512);
                            }
                            object2 = 3 & 5;
                            break block30;
                        }
                        catch (class_151 class_1513) {
                            throw AutoEXP.a(class_1513);
                        }
                    }
                    object2 = 9;
                }
                int n2 = object2;
                AutoEXP.d("f", (int)27152, (long)(0x5A5F5845D1FAE9BFL ^ l));
                Object object3 = callSite = AutoEXP.d("f", (int)13379, (long)(0x70FA4EBC413537EAL ^ l));
                while (true) {
                    block35: {
                        block34: {
                            block33: {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (object3 < n2) break;
                                                n = var0_2;
                                                object = 5;
                                                if (nArray != null) break block32;
                                            }
                                            catch (class_151 class_1514) {
                                                throw AutoEXP.a(class_1514);
                                            }
                                            if (nArray != null) break block33;
                                        }
                                        catch (class_151 class_1515) {
                                            throw AutoEXP.a(class_1515);
                                        }
                                        if (n < object) break block34;
                                    }
                                    catch (class_151 class_1516) {
                                        throw AutoEXP.a(class_1516);
                                    }
                                    n = var0_2;
                                    object = 9;
                                }
                                catch (class_151 class_1517) {
                                    throw AutoEXP.a(class_1517);
                                }
                            }
                            try {
                                if (n >= object || nArray != null) {
                                }
                                break block35;
                            }
                            catch (class_151 class_1518) {
                                throw AutoEXP.a(class_1518);
                            }
                        }
                        class_1799 class_17992 = Globals.mc.field_1724.field_7498.method_7611((int)var0_2).method_7677();
                        try {
                            try {
                                object3 = var1_3.test(class_17992);
                                if (nArray != null) continue;
                                if (object3 != null) break block35;
                            }
                            catch (class_151 class_1519) {
                                throw AutoEXP.a(class_1519);
                            }
                            return (int)var0_2;
                        }
                        catch (class_151 class_15110) {
                            throw AutoEXP.a(class_15110);
                        }
                    }
                    object3 = --var0_2;
                }
                try {
                    try {
                        try {
                            try {
                                n = var2_4;
                                if (nArray != null) break block32;
                                if (n != 0) {
                                }
                                break block36;
                            }
                            catch (class_151 class_15111) {
                                throw AutoEXP.a(class_15111);
                            }
                            n = var1_3.test(Globals.mc.field_1724.field_7498.method_34255()) ? 1 : 0;
                            if (nArray != null) break block32;
                        }
                        catch (class_151 class_15112) {
                            throw AutoEXP.a(class_15112);
                        }
                        if (n != 0) {
                        }
                        break block36;
                    }
                    catch (class_151 class_15113) {
                        throw AutoEXP.a(class_15113);
                    }
                    return (int)-999;
                }
                catch (class_151 class_15114) {
                    throw AutoEXP.a(class_15114);
                }
            }
            n = -1;
            object = 1;
        }
        return n;
    }

    private static /* synthetic */ void lambda$reequipArmor$12(class_1304 class_13042) {
        long l = a ^ 0x29D3338DC705L;
        InventoryUtils.clickSlot(InventoryUtils.getInventorySlot(class_13042), (3 & 4) != 0);
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x7BA7237AD75AL;
        return String.valueOf((int)AutoEXP.e("e", (Object)AutoEXP.e("\u00d4", (long)2337679968233227018L, (long)l), (3 ^ 3) != 0, (4 ^ 5) != 0, (long)2340819761643898964L, (long)l));
    }

    private static /* synthetic */ void lambda$unequipArmor$4(int n) {
        long l = a ^ 0x66BEADC36EE1L;
        InventoryUtils.clickSlot(n, (2 ^ 3) != 0);
    }

    @Nullable
    private class_2338 invoke120() {
        block5: {
            class_2338 class_23382;
            long l = a ^ 0x38DBD6C55174L;
            AutoEXP module_2A52DB = iterator;
            Iterator<class_2338> iterator = Globals.mc.field_1724.method_24515().method_10074();
            int[] nArray = AutoTotem.field156();
            try {
                if (!Globals.mc.field_1687.method_22347((class_2338)((Object)iterator))) {
                    return iterator;
                }
            }
            catch (class_151 class_1512) {
                throw AutoEXP.a(class_1512);
            }
            int n = 2 ^ 3;
            iterator = class_2338.method_10097(((class_2338)((Object)iterator)).method_10069(-1, -1, -1), ((class_2338)((Object)iterator)).method_10069(n, n, n)).iterator();
            block2: while (true) {
                if (!iterator.hasNext()) break block5;
                class_23382 = iterator.next();
                do {
                    class_2338 class_23383 = class_23382;
                    if (Globals.mc.field_1687.method_22347(class_23383)) continue block2;
                    class_23382 = class_23383;
                } while (nArray != null);
                break;
            }
            return class_23382;
        }
        return null;
    }

    private static /* synthetic */ void lambda$unequipArmor$3(int n, int n2) {
        long l = a ^ 0x533998B91B21L;
        int n3 = n;
        n = n2;
        n2 = n3;
        InventoryUtils.swapSlots(n2, n - 36);
    }

    private static /* synthetic */ void lambda$reequipArmor$9(class_1304 class_13042) {
        long l = a ^ 0x496ABE3DF945L;
        InventoryUtils.clickSlot(InventoryUtils.getInventorySlot(class_13042), (3 ^ 3) != 0);
    }

    private void field146(List<class_1304> object) {
        Object object2;
        CallSite callSite;
        AutoEXP module_2A52DB;
        CallSite callSite2;
        long l;
        block26: {
            block27: {
                CallSite callSite3;
                block24: {
                    block25: {
                        l = a ^ 0x1BEAC5D2EE9EL;
                        callSite2 = AutoEXP.e("e", (long)1853751328372309378L, (long)l);
                        module_2A52DB = this;
                        try {
                            callSite3 = AutoEXP.e("\u00c4", (Object)((Boolean)((Object)AutoEXP.e("\u00c4", (Object)AutoEXP.e("R", (Object)module_2A52DB, (long)1838201516395423054L, (long)l), (long)1840106442451798429L, (long)l))), (long)1853565519943384610L, (long)l);
                            if (callSite2 != null) break block24;
                            if (callSite3 == null) break block25;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)AutoEXP.e("e", (Object)class_1512, (long)1837519010108701286L, (long)l);
                        }
                        return;
                    }
                    callSite3 = AutoEXP.e("\u00c4", (Object)((Boolean)((Object)AutoEXP.e("\u00c4", (Object)AutoEXP.e("R", (Object)module_2A52DB, (long)1851077375487768970L, (long)l), (long)1840106442451798429L, (long)l))), (long)1853565519943384610L, (long)l);
                }
                if (callSite3 == null) {
                    callSite = AutoEXP.e("e", (Object)AutoEXP.e("R", (Object)AutoEXP.e("\u00d4", (long)1845876357475420732L, (long)l), (long)1837723201353202385L, (long)l), class_12972 -> {
                        boolean bl;
                        block9: {
                            block10: {
                                l = a ^ 0x24CEC251D9A6L;                                int[] nArray = AutoTotem.field156();
                                try {
                                    try {
                                        try {
                                            try {
                                                bl = class_12972 instanceof class_745;
                                                if (nArray != null) break block9;
                                                if (!bl) break block10;
                                            }
                                            catch (class_151 class_1512) {
                                                throw AutoEXP.a(class_1512);
                                            }
                                            bl = class_12972 instanceof GlobalsImpl4;
                                            if (nArray != null) break block9;
                                        }
                                        catch (class_151 class_1513) {
                                            throw AutoEXP.a(class_1513);
                                        }
                                        if (!bl) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1514) {
                                        throw AutoEXP.a(class_1514);
                                    }
                                    return (2 ^ 3) != 0;
                                }
                                catch (class_151 class_1515) {
                                    throw AutoEXP.a(class_1515);
                                }
                            }
                            bl = false;
                        }
                        return bl;
                    }, (long)1852173802147120250L, (long)l);
                    object2 = callSite;
                    try {
                        try {
                            try {
                                if (callSite2 != null) break block26;
                                if (AutoEXP.e("\u00c4", (Object)object2, (long)1837640956735969945L, (long)l) != null) {
                                }
                                break block27;
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)AutoEXP.e("e", (Object)class_1513, (long)1837519010108701286L, (long)l);
                            }
                            if (!(AutoEXP.e("\u00c4", (Object)AutoEXP.e("R", (Object)AutoEXP.e("\u00d4", (long)1845876357475420732L, (long)l), (long)1837723201353202385L, (long)l), (Object)((class_1297)((Object)AutoEXP.e("\u00c4", (Object)callSite, (int)(3 ^ 3), (long)1839018273263487527L, (long)l))), (long)1845539772134079764L, (long)l) < AutoEXP.e("\u00c4", (Object)((Float)((Object)AutoEXP.e("\u00c4", (Object)AutoEXP.e("R", (Object)module_2A52DB, (long)1840024469506542054L, (long)l), (long)1840106442451798429L, (long)l))), (long)1839560109492539406L, (long)l))) break block27;
                        }
                        catch (class_151 class_1514) {
                            throw (Throwable)AutoEXP.e("e", (Object)class_1514, (long)1837519010108701286L, (long)l);
                        }
                        return;
                    }
                    catch (class_151 class_1515) {
                        throw (Throwable)AutoEXP.e("e", (Object)class_1515, (long)1837519010108701286L, (long)l);
                    }
                }
            }
            object2 = object;
        }
        callSite = AutoEXP.e("\u00c4", object2, (long)1840290901436713283L, (long)l);
        block20: while (true) {
            CallSite callSite4 = AutoEXP.e("\u00c4", (Object)callSite, (long)1851557920766505873L, (long)l);
            while (callSite4 == null) {
                CallSite callSite5;
                CallSite callSite6;
                block30: {
                    block33: {
                        Object object3;
                        CallSite callSite7;
                        CallSite callSite8;
                        CallSite callSite9;
                        block31: {
                            block32: {
                                block28: {
                                    block29: {
                                        object = (class_1304)((Object)AutoEXP.e("\u00c4", (Object)callSite, (long)1851252520646904534L, (long)l));
                                        callSite9 = AutoEXP.e("\u00c4", (Object)module_2A52DB, class_1799::method_7960, (boolean)((3 >> 2)) != 0, (long)1851714203166796672L, (long)l);
                                        callSite6 = AutoEXP.e("\u00c4", (Object)AutoEXP.e("\u00c4", (Object)AutoEXP.e("R", (Object)AutoEXP.e("\u00d4", (long)1845876357475420732L, (long)l), (long)1837723201353202385L, (long)l), (Object)object, (long)1853959768522516030L, (long)l), (long)1853309096692232189L, (long)l);
                                        callSite8 = InventoryUtils.getInventorySlot(object);
                                        try {
                                            try {
                                                callSite7 = callSite9;
                                                object3 = 36;
                                                if (callSite2 != null) break block28;
                                                if (callSite7 < object3) break block29;
                                            }
                                            catch (class_151 class_1516) {
                                                throw (Throwable)AutoEXP.e("e", (Object)class_1516, (long)1837519010108701286L, (long)l);
                                            }
                                            AutoEXP.e("\u00c4", (Object)AutoEXP.e("R", (Object)module_2A52DB, (long)1853681745716255302L, (long)l), () -> AutoEXP.lambda$unequipArmor$3((int)callSite8, (int)callSite9), (long)1853922243262011561L, (long)l);
                                            callSite5 = callSite6;
                                            break block30;
                                        }
                                        catch (class_151 class_1517) {
                                            throw (Throwable)AutoEXP.e("e", (Object)class_1517, (long)1837519010108701286L, (long)l);
                                        }
                                    }
                                    callSite7 = callSite9;
                                    object3 = 9;
                                }
                                try {
                                    try {
                                        if (callSite2 != null) break block31;
                                        if (callSite7 < object3) break block32;
                                    }
                                    catch (class_151 class_1518) {
                                        throw (Throwable)AutoEXP.e("e", (Object)class_1518, (long)1837519010108701286L, (long)l);
                                    }
                                    AutoEXP.e("\u00c4", (Object)AutoEXP.e("R", (Object)module_2A52DB, (long)1853681745716255302L, (long)l), () -> AutoEXP.lambda$unequipArmor$4((int)callSite8), (long)1853922243262011561L, (long)l);
                                    callSite5 = callSite6;
                                    break block30;
                                }
                                catch (class_151 class_1519) {
                                    throw (Throwable)AutoEXP.e("e", (Object)class_1519, (long)1837519010108701286L, (long)l);
                                }
                            }
                            try {
                                callSite7 = callSite9;
                                if (callSite2 != null) break block33;
                                object3 = 3 & 5;
                            }
                            catch (class_151 class_15110) {
                                throw (Throwable)AutoEXP.e("e", (Object)class_15110, (long)1837519010108701286L, (long)l);
                            }
                        }
                        try {
                            if (callSite7 < object3) break block20;
                            AutoEXP.e("\u00c4", (Object)AutoEXP.e("R", (Object)module_2A52DB, (long)1853681745716255302L, (long)l), () -> AutoEXP.lambda$unequipArmor$5((int)callSite8), (long)1853922243262011561L, (long)l);
                            callSite7 = AutoEXP.e("\u00c4", (Object)AutoEXP.e("R", (Object)module_2A52DB, (long)1853681745716255302L, (long)l), () -> AutoEXP.lambda$unequipArmor$6((int)callSite9), (long)1853922243262011561L, (long)l);
                        }
                        catch (class_151 class_15111) {
                            throw (Throwable)AutoEXP.e("e", (Object)class_15111, (long)1837519010108701286L, (long)l);
                        }
                    }
                    callSite5 = callSite6;
                }
                callSite4 = AutoEXP.e("\u00c4", (Object)callSite5, (Object)AutoEXP.e("\u00d4", (long)1841205422599332755L, (long)l), (long)1854178814830604014L, (long)l);
                if (callSite2 != null) continue;
                if (callSite4 != null) continue block20;
                AutoEXP module_2A52DB2 = module_2A52DB;
                AutoEXP.e("\u00c4", (Object)AutoEXP.e("R", (Object)module_2A52DB2, (long)1838076115826631847L, (long)l), (Object)object, (Object)callSite6, (long)1838407766724308906L, (long)l);
                module_2A52DB2.setCancelled(AutoEXP.e("\u00c4", (Object)((Boolean)((Object)AutoEXP.e("\u00c4", (Object)AutoEXP.e("R", (Object)module_2A52DB2, (long)1851023278311480691L, (long)l), (long)1840106442451798429L, (long)l))), (long)1853565519943384610L, (long)l));
                if (callSite2 != null) break block20;
                continue block20;
            }
            break;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3687;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoEXP", exception);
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
            AutoEXP.c[n2] = AutoEXP.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoEXP.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoEXP" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6A0F;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoEXP", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoEXP.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoEXP.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoEXP" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 14;
            case 1 -> 58;
            case 2 -> 55;
            case 3 -> 8;
            case 4 -> 35;
            case 5 -> 63;
            case 6 -> 6;
            case 7 -> 50;
            case 8 -> 59;
            case 9 -> 2;
            case 10 -> 4;
            case 11 -> 29;
            case 12 -> 38;
            case 13 -> 39;
            case 14 -> 9;
            case 15 -> 46;
            case 16 -> 25;
            case 17 -> 28;
            case 18 -> 61;
            case 19 -> 21;
            case 20 -> 44;
            case 21 -> 57;
            case 22 -> 31;
            case 23 -> 0;
            case 24 -> 24;
            case 25 -> 26;
            case 26 -> 20;
            case 27 -> 41;
            case 28 -> 36;
            case 29 -> 19;
            case 30 -> 32;
            case 31 -> 34;
            case 32 -> 13;
            case 33 -> 48;
            case 34 -> 30;
            case 35 -> 62;
            case 36 -> 43;
            case 37 -> 11;
            case 38 -> 51;
            case 39 -> 47;
            case 40 -> 18;
            case 41 -> 60;
            case 42 -> 7;
            case 43 -> 37;
            case 44 -> 33;
            case 45 -> 53;
            case 46 -> 40;
            case 47 -> 16;
            case 48 -> 49;
            case 49 -> 5;
            case 50 -> 3;
            case 51 -> 27;
            case 52 -> 22;
            case 53 -> 1;
            case 54 -> 17;
            case 55 -> 54;
            case 56 -> 12;
            case 57 -> 42;
            case 58 -> 45;
            case 59 -> 23;
            case 60 -> 52;
            case 61 -> 10;
            case 62 -> 56;
            default -> 15;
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
        AutoEXP.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "&\u0017=Q+\u0013:\r?\r1\u0007*\u000et\u001c5\u000f,\u000b.Q0\u000b9\tt\u0115";
        objectArray[1] = "WO?>%GWO(b)HM\u0004(|)]Juz%y";
        objectArray[2] = "$:\u0000N4)8 \u0002\u0012.=(#I\u0003*5.&\u0013N/1;$I\u01cd";
        objectArray[3] = "6N";
        objectArray[4] = "\u0000<#'\u00144\u001c&!{\u000e \f%jj\t3\n`7l\u00125\u0006 #'$.\u0000\"!h\b\u0012\n:0`\b&";
        objectArray[5] = "6\u0006##~S6\u00064\u007fr\\,M4arI+<d<#";
        objectArray[6] = "18]>-\\18Jb!S+sJ|!F,\u0002\u001e$v";
        objectArray[7] = "\u0013p\f\u0011Yx\u000fj\u000eMCl\u001fiE\\D\u007f\u0019,\u0018Z_y\u0015l\f\u0011xh\bv\u0002QL";
        objectArray[8] = "\u0005M|\u000bA)\u000eBmD '\u0005Ii\u001e";
        objectArray[9] = "\u0006b0\u007foX\u0006b'#cW\u001c)'=cB\u001bXuf;\b";
        objectArray[10] = "|S6A8\u001db[,\u000e_\u001cs@!Ty\u001a";
        objectArray[11] = "KtpA^4Wnr\u001dD Gm9\fC3A(d\nX5MhpAb4Idr\u001d\u007f$Pr~\u0001K";
        objectArray[12] = "HdC\u001d\u0017\u007fVlYRucQq";
        objectArray[13] = Boolean.TYPE;
        AutoEXP.k[13] = "java/lang/Boolean";
        objectArray[14] = "R);Mv2Y&*\u0002\u001a1W$(M6";
        objectArray[15] = "JqtV}qTyn\u0019\u0002qEeg";
        objectArray[16] = "Rd^9\u001fXLlDvWXVf\\1^C\u0016UZ=UD[d\\=";
        objectArray[17] = Integer.TYPE;
        AutoEXP.k[17] = "java/lang/Integer";
        objectArray[18] = "QtC+e\u0005O|Yd\u0006\u0011K";
        objectArray[19] = "YcjT\\_Yc}\bPPC(}\u0016PEDY/I\u0001\u0002";
        objectArray[20] = "C{>'\\qC{){P~Y0)ePk^As:\u0002)";
        objectArray[21] = "\u0016\u00131/\u007fN\n\t3seZ\u001a\nxbaR\u001c\u000f\"/lK\u0010O#udW\nO\u0001n\u007fW\u001d4\"haH";
        objectArray[22] = "HqI6~\u0010Hq^jr\u001fR:^tr\nUK\f**N";
        objectArray[23] = "Tx$P%\fHb&\f?\u0018Xam\u001d;\u0010^d7P6\tR$6\n>\u0015H$\n\u0010!\u001cU~,\f.,Oc/\r";
        objectArray[24] = "=~VE[\n=~A\u0019W\u0005'5A\u0007W\u0010 D\u001bX\u0005W";
        objectArray[25] = Float.TYPE;
        AutoEXP.k[25] = "java/lang/Float";
        objectArray[26] = " \u0011n}\u007f<+\u001e\u007f2\u0017<%\u0011l";
        objectArray[27] = "r\u000e2}2Fn\u00140!(R~\u0017{0,Zx\u0012!}!CtR\u0012?/Q|\u0010&";
        objectArray[28] = Void.TYPE;
        AutoEXP.k[28] = "java/lang/Void";
        objectArray[29] = "=${|%\r!>y ?\u00191=218\n7xi&>\u0014!xL3>\n";
        objectArray[30] = " 5\u0014\u0000\u000fP+:\u0005OrH8=\f\u0006";
        objectArray[31] = "W^h\u0002gFKDj^}R[G!OyZ]B{\u0002|^H@!\u01c6";
        objectArray[32] = ">\u0015\u0000>^+\u0017,\u001c$\\w\r8\f'\u0017f\n+\nbJ`\u0011-\u0006\"^+6<\u001b8Pk\u0002b";
        objectArray[33] = "nPBEKze_S\n,xpTSA\u0017";
        objectArray[34] = "\u001e5RvBc\u0002/P*Xw\u0012,\u001b;\\\u007f\u0014)AvQf\u0018iS=Qb\u00045Pv]y\u00152Y=\u001e[\u001e#@4UU\u00103P?_d\b";
        objectArray[35] = "\u0013\u0011[v\u0005A\r\u0019A9MA\u0017\u0013Y~DZW2BxGQ\u0018\u001e~b[D\u0015\u0019He";
        objectArray[36] = "\t6&\u0014\u001f\u0015\u0015,$H\u0005\u0001\u0005/oY\u0001\t\u0003*5\u0014\f\u0010\u000fj'_\f\u0014\u00136$\u0014\u0000\u000f\u00021-_C-\t 4V\b";
        objectArray[37] = "Ub\u000e\f\\\u0010|[\u0012\u0016^LfO\u0002\u0015\u0015]a\\\u0004PH[zZ\b\u0010\\\u0010]K\u0015\nRPi\u0015";
        objectArray[38] = "xxI\u001cq\fdbK@k\u0018ta\u0000Ql\u000br$]Ww\r~dI\u001cF\u0017bg}Ww\r~dI";
        objectArray[39] = "kW6n\"vwM428bgN\u007f#<jaK%n\u040f";
        objectArray[40] = "@w9J*o\\m;\u00160{Lnp\u00074sJk*J1w_ip\u01cc";
        objectArray[41] = ">\u0005n4\f\u0013\"\u001flh\u0016\u00072\u001c'y\u0012\u000f4\u0019}4\u001f\u00168Yzc\r\u00124\u001a'S8\u000f4\u001bmH\u001b\u00018\u0004}h\u0007B\u0010\u0014j\u007f\r\u0015>\u0005";
        objectArray[42] = "\b\u0001s\tdC\u0014\u001bqU~W\u0004\u0018:DyD\u0002]uI\u007f[\u0006\u0007}Hx\u0018&\u001d}JwB\u000e\u001cz";
        objectArray[43] = "\u001e\u0015q\n\bn\u0002\u000fsV\u0012z\u0012\f8G\u0015i\u0014IcP\u0013w\u0002IBM\u0017~\u0003";
        objectArray[44] = ".\f,o0i%\u0003= Lp*\u0003;lr`";
        objectArray[45] = "V2\u001d8\u001c\u0012J(\u001fd\u0006\u0006Z+Tu\u0002\u000e\\.\u000e8\u000f\u0017Pn\u001f`\u000b\tM3Tu\u0002\u000e\\.\u000e8+\u0011\\.\u000eC\u001e\u0003X4\u001f";
        objectArray[46] = "\t\u0016+5,\u0006\u0015\f)i6\u0012\u0005\u000fbx2\u001a\u0003\n857\u001e\u0016\bb\u03e4";
        objectArray[47] = "vp";
        objectArray[48] = "/E\u001272 /E\u0005k>/5\u000e\u0005u>:2\u007fW.f{";
        objectArray[49] = "A\u0003{9\u007f9A\u0003les6[Hl{s#\\99$$";
        objectArray[50] = "\u001aDy\u001eR\f\u0006^{BH\u0018\u0016]0SL\u0010\u0010Xj\u001eA\t\u001c\u0018kDI\u0015\u0006\u0018WDE\u0014 Bw\\S";
        objectArray[51] = "\u0014fc=MR\u0014ftaA]\u000e-t\u007fAH\t\\&%\u0015\f";
        objectArray[52] = "L,G6T8L,PjX7VgPtX\"Q\u0016\u0002*\u000fi";
        objectArray[53] = "dv`\u001d,7dvwA 8~=w_ -yL%\u0001wg";
        objectArray[54] = "C.1|_\u0004C.& S\u000bYe&>S\u001e^\u0014wa\u0001U";
        objectArray[55] = "\u001cY%\u000fyJ\u001cY2SuE\u0006\u00122MuP\u0001c`\u0019-\u0010";
        objectArray[56] = "\u00024Y\u0006\t\u0011\u00024NZ\u0005\u001e\u0018\u007fND\u0005\u000b\u001f\u000e\u0018\u001bVI";
        objectArray[57] = "9n\u0001\u0005\u0002+%t\u0003Y\u0018?5wHH\u001f,32\u0003]\u00150\"2\u0015_\u00119325_\u001193";
        objectArray[58] = "&BZ&\"z:XXz8n*[\u0013k?},\u001eSg$f/Y^i$f&^\u0013F?{ VTk1{ _S\\)\u007f,";
        objectArray[59] = "[\u0016P\u001d9\u0015[\u0016GA5\u001aA]G_5\u000fF,\u0015\u000bdN";
        objectArray[60] = "Tn)z>0Ht+&$$Xw`7 ,^r:z-5R2(1-1Nn+z!*_i\"1b\u0011T{)8)$Yp+\u0019#!Np+";
        objectArray[61] = "q%7{pXm?5'jL}<~6nD{9${c]wy#,qY{:~\u001cPBj6$<mCS6>4eHl";
        objectArray[62] = "\u0019<\u0010fZ_/\u0019\u0010fM\u0003#\u0016\n-M\u001d#\u0003\r\\\u001fBrDE";
        objectArray[63] = "\u000f\u0006U\u001ba\"\u0013\u001cWG{6\u0003\u001f\u001cV\u007f>\u0005\u001aF\u001b\u0165";
        objectArray[64] = ")(`_Py52b\u0003Jm%1)\u0012Ne#4s_C|/tb\u0007Gb2))\u0001Nm??u_gz#4s!Nm??u$Rh'.b";
        objectArray[65] = "~\rv&VXb\u0017tzLLr\u0014?kHDt\u0011e&E]xQC}WEt\rYiGFP/X";
        objectArray[66] = "\u0010-8m]T\u001b\")\":L\u001f>/n\u001f]";
        objectArray[67] = "FE\u0000\"zZFE\u0017~vU\\\u000e\u0017`v@[\u007fB?/";
        objectArray[68] = "cH[K@ScHL\u0017L\\y\u0003L\tLI~r\u001eR\u001f\t";
        objectArray[69] = "\u0005|G=od\u0005|Pack\u001f7P\u007fc~\u0018F\u0002$18";
        objectArray[70] = "\tV)\u0017F0\u0015L+K\\$\u0005O`ZX,\u0003J:\u0017U5\u000f\n;M])\u0015\n\rQU13P'UG";
        objectArray[71] = "\u001f~\u000bbp=\u0001v\u0011-\u0013)\u0005;8m*:\f";
        objectArray[72] = "9FW\u000f\"#'NM@_3'";
        objectArray[73] = "\u0001\u0005.F?0\u001d\u001f,\u001a%$\r\u001cg\u000b!,\u000b\u0019=F$(\u001e\u001bg\u0277";
        objectArray[74] = ",c4o\u0007I,b+/h\u050aS\"u%PJ2h/rP";
        objectArray[75] = "qV\u001e\u0000\u007f\u0013/Q\u000e\u001d\u001aQa\u0000\u0014;~Mb\u0012l\u000b*U\"P\u000b\u0000jUpi\u0007Pe\u0016'\u000e\f\u0010eD\u001e\nU_uHw\u0005\u0013[b*";
        objectArray[76] = "@XD\u0011N\u0004\u0007L\u001aF+R\u0010F|\u0007A`\u0011V[\u001bMT\u0007*^CEG\u0019DM\u0011D\\|I\u001eEDY\u0015FXAS;";
        objectArray[77] = "X^R\u001e\t7KE\u0012}\u0536]\fCE\u0005K\"_D@\u001b";
        objectArray[78] = "\u0019t52_@\u000f|:o%28U\u001a\u0019yy\u0019t52_@\u000f|:o";
        objectArray[79] = "5\u0010\u0000m-/\"\u001a@'\u001c(8\bDlG(\"t\u0007p~.>\u0010A|l,5t";
        objectArray[80] = "%:mR\u0004%*2d\u0006:zv%j\u0005VH$h5X:!x>:\\\u0000.p7nb";
        objectArray[81] = "\u0007+NgU\u0015Y,^z0C\u0005h}{]I#sAaL,\u0018e\u0005j\u000b\u0015\u000f,G80\u001dV)S~JV\u0001sQ\u0007\u0001\u0012U{E}JE\u000fy<l\u0000ST-[g@S\u0006\u0014";
        objectArray[82] = "\u0014q7\u0019\u0005K\u0012{g\u001e\u00040Hv'\u0003S\\z$eZ\r0F+$_\rWMk$\r4\tFua\u001aL_\u0012e%\u00134";
        objectArray[83] = "}B\u0018\u0016RR#E\b\u000b7\u0010\u007f\u0001*\u0011K\u0001{\u00071\u0012P\u0017\u0012\u0016Z\t\u000bRu\u001d\u001a\tYkqDU\u0019U\u0002~\u0002Q\u000e7";
        objectArray[84] = "h\u0015\u00119\u0018OdB\u0015b(Raa\t*TIs,S8O\u0003$\u0016\\0FW\u001a\u001dSfGJ`V\u0004<E3";
        objectArray[85] = "I\u0014M'\u0018Z\u0012\u0000P #\b\u001f\fO5J\u0004&\u0002O%NbIU\u00167Z\u0018\u0002\u0002L5#";
        objectArray[86] = "0/X|$\u000eep\u0004x\u001d\u01e9\t>\u0003$%\thtYs%s";
        objectArray[87] = "qQ`(\f;bJ K\u0170QsPe{Fkg^w!";
        objectArray[88] = "\u00125y(kl\u0006;krS1\u0015;lbSk\u001f0>f\"9\u0003+c\u0018bhF:xb)?\u001c8\u0001";
        objectArray[89] = "\u0016=ltL#\u0005&,\u0017\u04acIFlkk]9\u0002&iw";
        objectArray[90] = "\u0005(\u000b)<\u001e\u00163KJ\u04batWp\ru\"L\u00152O*$t";
        objectArray[91] = "qU\u0010\u0001\th5B\u0006\u0006v| @\u001a\u000f\u001aNs\u0005CXvu,\u0002\u0010V\b!<\u0001\u001dhHz*\fDRGr#Xz";
        objectArray[92] = "Mm;\u001f\n\"Be2K4}\u001er<HXON1l\u0015\n\u0018\u001edf\u001e\t`C~#D4)M33VNb\u001ai1/";
        objectArray[93] = "AN\u001f@\u0019\u007f\u001f\u000f\t\rG\u0006\u0016\u0015\u001b\u0014\u0012QIMNI~?B\u0006G\r\u0015v\u0006J\u0016\u0016";
        objectArray[94] = "\u00110\u001a{52\u000e:Tq\f!\f+E0T4\u0016;K'\f6]?\u001ark=\u001d?HK=cP/_1v4\n-&";
        objectArray[95] = "\u001c&):'E\u000f=iY\u011c/Lw.%6_\b=,9";
        objectArray[96] = "\u0017ZI\t\t\u0018LNT\u000e2^OAR\u001buN&\u0014\u0011K]Y\\_F\u0011_ \u0017ZI\t\t\u0018LNT\u000e2";
        objectArray[97] = "_3U5cGMjQ#\u0011S_(\u007f:m]N5_'J[H(_0\u0011RT&J'tN\r,\u000b\\{FK=\r5n\u0004^k2l\u007f^\u000e2M1.\r^T";
        objectArray[98] = "HWE[eoJU\u0005Y \u000e\u0016\u0011\u0014\u0000;g\u0015k\u0013Q\"2H\f\u0018\u0011\"`q";
        objectArray[99] = "y{\u0014u\"\u0006}'\u0017~#~.\"\u0014v\u007f)}sA\"\u0013Gx.\u001e#kC$-\u0015\"";
        objectArray[100] = "R\u001dE\u0001\t.S\u001bF\u0017EQ\u0005@W\u0015Y\u0006[\u001b\nN5!\u001a\u0018WJ\f6SZ\u0005";
        objectArray[101] = "L>N|G\fJ<]g@2\td\\iF_u`\n9MP\u001coL=Z2";
        objectArray[102] = "Wg\u007f\u00025M[0{Y\u0005^H\"O\u001d\u007fXO?g\u0001y@%``\u00075\u000f\u001foh\u000ea1E!?\u0000aNYg~\u0003\u0005";
        objectArray[103] = "\u0016rU\fmi\tw\u0013\u0001\u0007z\t\u0006\r\u001f{jrzVZhb\b1\u0001\u0000j\u001b";
        objectArray[104] = "/9G\r\u007fM9yM\u0016\u000eX/%<\u00077\u001d=!U\bq\u0019*C";
        objectArray[105] = "EpHP8Y\u0011`K]\u0006Y@u\u000bW}'\u0010.M\u0004\u007f\u0017E+\u000bK9'";
        objectArray[106] = "$\u001c\\\r\u007f\u0014:\u0012\u000fJE\u03a6^\u000f[[}T$\u0011U\b:";
        objectArray[107] = "`\u0010\u000b_D\u0011o\u0018\u0002\u000bzN3\u000f\f\b\u0016|aBSTz\u0015=\u0014\\Q@\u001a5\u001d\boDH9CRUK@0\u0017l^D\u00161\n\u0016\u0015\u0013L3s";
        objectArray[108] = "as\b5YTs,Kz;\u0000\u0002)\u0000wPFp6\u00051],ft\u0004!Q^yqB,;";
        objectArray[109] = "7PP|-5(U\u0016qG9:\r\u0010z\u0000)ST\trx9\"\u0006\u0015i%G7PP|-5(U\u0016qG";
        objectArray[110] = "\u0004';menFey2cVXs<2n:j'xj6j='y)6:\u0005e;ki<=";
        objectArray[111] = "pfEdVw$j]8TM&g]W@)4g!4M(vtPfQ3+\n";
        objectArray[112] = "S=pB@B@&0!\u0575(\u0003lw]QXG&uA";
        objectArray[113] = "6\u0001l\u0005\u0015'%\u001a,f\u01e4MfPk\u001a\u0004=\"\u001ai\u0006";
        objectArray[114] = "@uC2\u000b(\u0019p\u001edv<\u00129_\nK>\u001av]{\u0019\"\u0001+#";
        objectArray[115] = "u\u000ey\t`\bs\u000e&\u001c<7#S`5~^#S\u001cW>\nv\u0006}U<JtC\u001c";
        objectArray[116] = "{_u]`\u0013/\b5Cgw#J\"Xo\u000b%LO\u001d:\u0017zK=D?J,6";
        objectArray[117] = "\u0016$`\u001f5\u000f\u0002*rE\r^\u001b)qU\rVF{wMdY\u0000\u007f`/";
        objectArray[118] = "h!J@/?{:\n#\u03dfU}\u007fXR4)z'WX]6:\u007fXA49|{O#";
        objectArray[119] = "Nk\t?q Pa\u0015;\fg[i\u0015;ppL]\u0019<p|Pi\u000f@u$Xz\u0011.fvYat#5\"Yd\u001d,s&N\u0006";
        objectArray[120] = "'\u0016\u001a2\u0004wnNI \u0001OqJV\u0002\u00023w[K?\u0003\nwAC7\b5\u001e\u001e\u00145\u001b%lN\u0012;^*\u001e";
        objectArray[121] = "u('7JR,-za7@#o\u0001bG\\J%y2XY0n.hZ ";
        objectArray[122] = "M57]7&\u000b9%_<B\u0015$8L>>\u0013\"U\tk\"L%'Pn\u007f\u001aX";
        objectArray[123] = "\u0005}#|T\u0014\u0016fc\u001f\u0424~\u0004f'v\u0019\u0017\u0011$2 &OP!1f\\\u0004\u0007{3\u001fMN\u0011 gxF\u000e\u0011r^";
        objectArray[124] = "3z\u0015V\u000e\u007f,p[\\7j\"qD\u001a7sv5F\u0004^|01Qf";
        objectArray[125] = "\u0018\"H;]pZ`\nd[HDvOdV$v\"\u000b<\u000fy!p\u0003{\rqF{C{_HJ+L8\b/AkLj1#\u0011d\u000f=V(Qd]\u0004\bqZ$_<J3\u0018{Y\u0004";
        objectArray[126] = ")Jh1E\\p_n,]$\u0122$o!\u0007Zl\\64\u0001Gt";
        objectArray[127] = "^I8\u00144,M\to\u0018KmV\u001c)\u001b\f}?\u0018+J+w@\u0004m\u000b(\u0013^I8\u00144,M\to\u0018K";
        objectArray[128] = "`WH\u001c\u0003\";\u000e\tV]L\u03eegOO\u0005|g]@G\f(YVO\u0011\r5#\u001d\u0018K\u000fL";
        objectArray[129] = "F_7n9y\u001b\u000ed>_o\u001a]Uo;cIO$='x\u00141dlbi\u000fK/;8kv";
        objectArray[130] = "\u0014dRK\\xJcBV9.\u0016'{F],\u0010'MGy&\u00071IQb%\u001c' @\t>GbGKI>\u0015[";
        objectArray[131] = "[ol3a$\u0005h|.\u0004rY,_5zpR,y)uFP7bSh|\n: -<l\t7\u001e84b\biy3tbZP";
        objectArray[132] = "kHIv\bhm[\u001f52ceWDce08\u0003\u001112`n\u0000\u00112J=tEK";
        objectArray[133] = "n:\tD7\nmj\n]te2=NMn\t\u0000j\b\u00165ZWi\u000bV6\to+I\u0014i\u000fWa\f\u0010f\u001c-*[Jde";
        objectArray[134] = ";\u001bNar/4\u0013G5Lph\u0004I6 B:I\u0017iL$;EF(6ol\u001fDQ";
        objectArray[135] = "\u0004>V\r\u0016\u000f\u0017%\u0016n\u031eeToQ\u0012\u0007\u0015\u0010%S\u000e";
        objectArray[136] = "8*8\u000f\u00048zhzP\u0002\u0000d~?P\u000flV*{\bY?\u0001*zKWl9h8\t\bj\u0001*zKWl9h8\t\bj\u0001**\n\u0017fe~}J\ta\u0001";
        objectArray[137] = "#2\u0017\u0015C;%0\u0004\u000eD\u0005{t6\bIj~b\u0006o\u0017;'`\u0013\u0015\\l}bj";
        objectArray[138] = "x\b\u001a\u0010\u00025k\u0013Zs\u02cb_\"WZ\u001c\t%i\u0000\u0000\u001e";
        objectArray[139] = "7c\u0005h\r(3o\t-\u0012PQ\u0016!\u0011!\u0016A_Bk\u001eoc'Fg\u0012*|";
        objectArray[140] = "XFM\f<XK]\ro\u02e72\b\u0017J\u0013-BL]H\u000f";
        objectArray[141] = "MrB?2m\u0019bA2\fvLo\u001c2`D\u001c\"Fn\fw\u0018.\u0017?~h\u001dh\u001aU";
        objectArray[142] = "l\u0001QFK<\u007f\u001a\u0011%\u01b2V7\u000eN\u0019_)j_\u001dI95>_CGP:x[T%";
        objectArray[143] = "Nl&|n(\n{0{\u0011<\u001fy,r}\u000eH9q,,YK<7*}a\t~uu{Y";
        objectArray[144] = "F#\rerfY;YfCzI-I1\u0004j \"\u0004#\u007f=G)D#-\u0004F#\rerfY;YfC";
        objectArray[145] = "V>01G_I;v<-S[cp7jC2l=%\u0011\u0014Ug}%C-V>01G_I;v<-";
        objectArray[146] = "vJ\u0019\ftW(M\t\u0011\u0011\u0000x\u0013\u0007-m\u0003|u\u001b\u001d(\u0003\"L\fTjQ\u0019DUQ~\u0017c\u000f\u0002\u000b|n(KV\u0003h\u0014c\u001c\f\u0001\u0011\u0005)\nWUv\u000ei\n\u0005l";
        objectArray[147] = "`\u0014r\u001ag*$\u0003d\u001d\u0018>1\u0001x\u0014t\fbD\"C\u0018jb@w\nb!5\u001aus";
        objectArray[148] = "w\u0014F0\u0003H0\u0000\u0018gf\u0018&\u001a{2\u0002\n&f\u0018?\u0003H5\u0017J#\u0018\u0015K";
        objectArray[149] = "(\u007fm\u0001\u001ds;d-b\u014e\u0019|bz\u001a_f/e\u007f\u0004";
        objectArray[150] = "\u0018O7\b#-\u000fEwB\u0012,\u0017F`\u0002\u0012$J\u0014f\u001a{+\f\u0010qx";
        objectArray[151] = "\u000erCt?i\u0005nK7Y=ToBe\u000ej\n<\u001f\t(6QsY9#9Xk";
        objectArray[152] = "T=[At7_!S\u0002\u0012c\u000e ZPE4Q}\u0001<+gT$\u0000S(7W=C";
        objectArray[153] = "\n-4{k$W|g+\r:F.,.q<@Ci{mcG10~05:";
        objectArray[154] = "w[CZ\u0018'|TJBgrkBGL\u000b@<\u000f\u001e\u001age`[BJZy7[\u0016+^/kY\u0016SZshR\u0017+^/w[_P\u0001r;XM+";
        objectArray[155] = "\b\n@\u001aw\u001dV\rP\u0007\u0012O\u0003TY\u0019I@\u0000I2\u0011\"[[\fU\u001ab[\t5\u0003D/K\u001eOH\u0013uIgV\u000bE}F\u000eYMAj$";
        objectArray[156] = "B5qb.\u0007Q.1\u0001\u02d3m\u0012dv}?\u001dV.ta";
        objectArray[157] = ">zPb\\`h.@&U\u0018b|B8BtP.\u0000g\u001a\u00189rYh\u001b\"6zP<%";
        objectArray[158] = "\u000f\rJl\r\u0012\u001c\u0016\n\u000f\u018bx\u001d\t\u000bf\u001c\u001a\u0001\u0002U`";
        objectArray[159] = ">10z\u0002L-*p\u0019\u03ca&) q)II6*?#";
        objectArray[160] = "\u0011I\u0006~0l\u000fGU9\n\u018ak[S'kl\u0002]\u0002zn\u0016";
        objectArray[161] = "mtO;vq~o\u000fX\u020c\u001bmtO;vq~o\u000f";
        objectArray[162] = "r+dv\u0013&v\u007ff/*g\u000eq!\"A!|n$dLKj,%t@9u)cy*";
        objectArray[163] = "X\u000bGK&VL\u0005U\u0011\u001e\rJ&Z\u0003b\u001d1Z\u0001Fq\u0015K\u0011V\u001csl";
        objectArray[164] = "\u0019uyU\u000f[\u001d)z^\u000e#N,yVRt\u001d}-\n>\u001a\u0018 s\u0003F\u001eD#x\u0002";
        objectArray[165] = "\\/\u0011OY^O4Q,\u04904\u0006pQCRNM'\u000bA";
        objectArray[166] = "\"jq=\nA<`m9w\u00077a`\u0004\u0010\u0000;im)\u001e\u0000;`jBN@$8a:JL(}~B\u0013Eglf0\f@!a\f!NC5ee.\bG\"\u0007";
        objectArray[167] = "?Gq5\u0018-b\u0016\"e~=bU\u0013bN-3\u0010ti\u000e-a).m\u001bmqX|q\u00000\u000f";
        objectArray[168] = "MjVLz\fZ`\u0016\u0006K\u0005K\u007f3Q7f\u001fc\nW+\u0002Yo\u0018U f";
        objectArray[169] = "Y:a\u0019%\u0002M4sC\u001d@W>}) \\UegXr@N8\u0019";
        objectArray[170] = "WgOmqiD|\u000f\u000e\u018a\u0003\u00076Hr`sC|Jn";
        objectArray[171] = "7\u00136(\u001ckg\u00158m\u0013\u0019sU7?\ntTJ'?\nxiK[oOb1Ac-\r nG[5O&aO2:\t\"v-";
        objectArray[172] = "]O+Q\u00012N\u000f|]~cX\u0019.O dX\u0003*3\u001er\u0000\u001e#L\u00024A\u001dG";
        objectArray[173] = "\u000b\b\u0000)>\u0006OB\u00025]\r]D:41\u001a]^zdcK_A\u0000/4\u0011]8Ae'\nSH\u0005/%\u00160";
        objectArray[174] = "l%R:v\u001eygGlI\u000bk$WSt\u0013c`U\"&\u000fx=+bwJi&Q) \u0010k_";
        objectArray[175] = "Yo'b_1\u00026f(\u0001_\u0178_'hLn\u001d4n,\u0000?\u0006_ 1Yo^e/9P;`4.-\u0002f\u0007?n-P_";
        objectArray[176] = "{\u0011\u0007=\b' IR(k\u001bV>f\u0016k:{NP2\u0012a#\u001bE";
        objectArray[177] = "g\u000b\u0014sdCt\u0010T\u0010\u007f)s\u0004PvhGt\u000e\f\u0010iG5\f\u0017~nMij";
        objectArray[178] = "\u001bWFSds\u0010KN\u0010\u0002'AJGBUp\u001f\u001d\u001f.> JN\\_z7\\I";
        objectArray[179] = "tbqA>\b)3\"\u0011X\u0016?Av\u0005$\u0006D=-@7\u000e>vz\u001a5w";
        objectArray[180] = "\u0012P\nF\u001eA\rH^E/B\u0012Fm\u0016K^\u0019:XOP\u001fM]S\u000fPMt";
        objectArray[181] = "Qd7N A\u0015.5RCJ\u0007(\u0013S8P\u00005)S?@j3!T1MU9?Jx1Qd7N A\u0015.5RC";
        objectArray[182] = "Vn_\u0001Oz\u0002bG]M@\u0000oG/]1o?_\t\u000f>\u001emC\u0012R@";
        objectArray[183] = "\u001b\u00113LA/\b\ns/\u04b4E\u001b@1\u0013\n\"\u0010\u00001A";
        objectArray[184] = "As6B'H\u0007\u007f$@,,\u0002s1N9A9pTC=U\u0011!=V\u007f@G\u001ee\u0017zC\u0001d.@ Ax";
        objectArray[185] = "d\u0019@`\u001c\u0015w\u0002\u0000\u0003\u050c\u007fd\u001c\u0003s_\u0015s\u0016C9";
        objectArray[186] = "W2~ \u0011\tQc#%k\u001aAf~:\u0017\rVG~,\u000f\f,4{$T\u001e]fg?\t`H0\"*\u0001\u0012W5d'k\u001bOmo3\u0011\u0019WkqA\bY\u0013f}(\u0007\u001f\u0017q\u001f";
        objectArray[187] = "W\rvw\u00123D\u00166\u0014\u011eY\u0007\\qh\u0003)C\u0016st";
        objectArray[188] = "{\u001cL`\u0014%l\u0016\f*%7m\u0004r-A*/\u0006\u0003\u007f]1rxOt@pn\t\u001dh[-\u0010E\u0016u\u001a1a\u0017\nnGO";
        objectArray[189] = "Aa\u00052k\tRzEQ\u0565c\u00110\u0002-z\u0013Uz\u00001";
        objectArray[190] = "\u000f\u0011NeL<\u001c\n\u000e\u0006\u0460V\u0007I\fi\\?\b\u000f\b~>";
        objectArray[191] = "\u001c+hZ\u000b\"\u001a!8]\nY@,x@]5rz8\u001a\u0007d%\u007fgG\ng\u001fpoN^Y";
        objectArray[192] = "Xr\u0013o\u0012o\u001ce\u0005hmp\u0005v\u001dj:!X*I\u0006Tt\baH}R~XfI";
        objectArray[193] = "\u001f\u001fGa(<K\u000fDl\u0016'\u001e\u0002\u0019lz\u0015O@G7-BB@Ddo8\t\u0017\u001ef\u0016";
        objectArray[194] = "L1\u000e\u001cXC_*N\u007f\u0414)\u0018,\u0019\u0007\u001aVK+\u001c\u0019";
        objectArray[195] = "]\u000e\b EX\u0019\u0019\u001e':L\f\u001b\u0002.V~\\XYx:G\u0007\u0015\u001a2_[^\u001f[IZV]\u0007\u00066F\u0010\u001c\u0004b";
        objectArray[196] = "*gi\u001b\u000b79|)x\u01e5]%?)\u0013\u0013/::o\u001ey>x9{\u001a\u00101>=lx";
        objectArray[197] = "\u001e&\u0012k\u007f\u0007G-\fjw?_7\u0011r:?CtM\u007f,M\\q\u000brF\\\u001er\u001fv/SXv\b\u0014";
        Object[] objectArray2 = objectArray;
        objectArray[198] = "t\u0014\u0016i\u0001\u0017u\b\u0002hp\f~iP&\u0015\u0014sS[:\u001dW";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoEXP.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoEXP.j[n] = clazz = Class.forName(k[n]);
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
        Field field = AutoEXP.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoEXP.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoEXP.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoEXP.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoEXP.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoEXP.o(clazz3, string2, clazz2)) != null) {
                    AutoEXP.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoEXP.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoEXP.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoEXP.D(568784272823551L, 0L);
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
        Method method = AutoEXP.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoEXP.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoEXP.C(l, l2);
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
                clazz3 = AutoEXP.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoEXP.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoEXP.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoEXP.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoEXP.D(568784272823551L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoEXP.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoEXP.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoEXP.D(568784272823551L, 0L);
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
            if (c == 'R' || c == '\u00b5' || c == '\u00d4' || c == '\u00c1') {
                field = AutoEXP.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoEXP.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoEXP.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoEXP" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoEXP.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoEXP.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoEXP.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T run(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

