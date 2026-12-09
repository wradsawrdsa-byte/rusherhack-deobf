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
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1541;
import net.minecraft.class_1548;
import net.minecraft.class_1657;
import net.minecraft.class_1703;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_2586;
import net.minecraft.class_2587;
import net.minecraft.class_2815;
import net.minecraft.class_465;
import net.minecraft.class_476;
import net.minecraft.class_490;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import org.rusherhack.client.B;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.GLFWKey;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$182;
import org.rusherhack.client.impl.Rusherhack$300;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.AutoCrystal;
import org.rusherhack.client.impl.events.game.EventImpl10;
import org.rusherhack.client.impl.invoke34;
import org.rusherhack.client.field479;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoTotem
extends ToggleableModule {
    private final BooleanSetting method11;
    private final NumberSetting<Integer> field399;
    private final BindSetting field579;
    private final Timer field140;
    private final BooleanSetting string23;
    private final BooleanSetting field240;
    public static AutoTotem field318;
    private boolean field224;
    private final BooleanSetting field505;
    private final BooleanSetting E;
    private final BooleanSetting string34;
    private final NumberSetting<Integer> field26;
    private boolean string24;
    private final BooleanSetting field225;
    private final BooleanSetting string116;
    private final BooleanSetting method40;
    private final Queue<Runnable> field577;
    private final EnumSetting<Rusherhack$182> field127;
    private final BooleanSetting field89;
    private final BooleanSetting field82;
    private final BooleanSetting invoke32;
    private final BooleanSetting w;
    private int field272;
    private final BooleanSetting field76;
    private final EnumSetting<Rusherhack$300> field251;
    private int field232;
    private final NumberSetting<Integer> field154;
    private final BooleanSetting field112;
    private final BooleanSetting field310;
    private final BooleanSetting field276;
    private static int[] field545;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

// [decompilation] body replaced: obfuscated control flow
    private boolean string121() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Subscribe
    private void string96(EventImpl10 object) {
        block12: {
            class_746 class_7462;
            block13: {
                boolean bl;
                block11: {
                    long l = a ^ 0xEBA9EFA45E7L;
                    int[] nArray = AutoTotem.field156();
                    AutoTotem module_9862F5 = object2;
                    Object object2 = object;
                    object = module_9862F5;
                    try {
                        try {
                            try {
                                bl = ((EventImpl10)object2).field23().equals(Globals.mc.field_1724);
                                if (nArray != null) break block11;
                                if (bl) {
                                }
                                break block12;
                            }
                            catch (class_151 class_1512) {
                                throw AutoTotem.a(class_1512);
                            }
                            class_7462 = Globals.mc.field_1724;
                            if (nArray == null) {
                            }
                            break block13;
                        }
                        catch (class_151 class_1513) {
                            throw AutoTotem.a(class_1513);
                        }
                        bl = class_7462.method_45015();
                    }
                    catch (class_151 class_1514) {
                        throw AutoTotem.a(class_1514);
                    }
                }
                try {
                    if (bl) {
                        class_7462 = Globals.mc.field_1724;
                    }
                    break block12;
                }
                catch (class_151 class_1515) {
                    throw AutoTotem.a(class_1515);
                }
            }
            class_7462.method_5673(class_1304.field_6171, (class_1799)((Object)((class_1304)((Object)class_1799.field_8037))));
        }
    }

    public AutoTotem() {
        super("AutoTotem", "Automatically places a totem in your offhand", ModuleCategory.COMBAT);
        long l = a ^ 0x717B85CC06A0L;
        long unused0 = 0x379C95A9CD868466L ^ l;
        long unused1 = 0x2C4B1006CD8096D8L ^ l;
        AutoTotem module_9862F5 = this;
        long unused2 = 0x7031757EFE6711E3L ^ l;
        this.field251 = new EnumSetting<Rusherhack$300>("Mode", Rusherhack$300.NORMAL);
        AutoTotem module_9862F52 = this;
        long unused3 = 0x650BDD87AA10D84EL ^ l;
        module_9862F5.field154 = new NumberSetting<Integer>("Lbekpo", (int)8, 3 & 4, (int)20).setVisibility(() -> {
            long l = a ^ 0x11A75484D793L;
            return ((Rusherhack$300)((Object)((Object)this.field251.getValue()))).equals((Object)Rusherhack$300.HEALTH);
        });
        AutoTotem module_9862F53 = this;
        long unused4 = 0x6E1FA101AE7E862BL ^ l;
        module_9862F53.field127 = new EnumSetting<Rusherhack$182>("AlternateItem", Rusherhack$182.CRYSTAL);
        AutoTotem module_9862F54 = this;
        long unused5 = 0x7D9D452A7033DBBBL ^ l;
        long unused6 = 0x7E9F3EDF0031B656L ^ l;
        module_9862F53.field240 = new BooleanSetting("FqskEhhgl", "Automatically blocks using your shield", (2 ^ 3) != 0).setVisibility(() -> {
            long l = a ^ 0x456BF8EB9CE7L;
            try {
                if (this.field127.getValue() == Rusherhack$182.SHIELD) {
                    return (3 & 5) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw AutoTotem.a(class_1512);
            }
            return false;
        });
        AutoTotem module_9862F55 = this;
        AutoTotem module_9862F56 = this;
        long unused7 = 0x7D6DD4A4CB08AE4EL ^ l;
        long unused8 = 0x5B4D4C956BC8DDD4L ^ l;
        module_9862F56.invoke32 = new BooleanSetting("OnlyInExplosionRange", "Only block your shield near an explosion", (3 & 5) != 0);
        AutoTotem module_9862F57 = this;
        long unused9 = 0x6B31EF67B207A9C4L ^ l;
        module_9862F55.field276 = new BooleanSetting("FhsaujfpbSoai", 5 >> 3);
        AutoTotem module_9862F58 = this;
        long unused10 = 0x31B6AE665D6C82C7L ^ l;
        module_9862F57.field310 = new BooleanSetting("RequiresAutoCrystal", (2 & 5) != 0);
        AutoTotem module_9862F59 = this;
        long unused11 = 0x45FC2F3C891A2AEEL ^ l;
        module_9862F55.E = new BooleanSetting("Wpku`Rwb", (2 ^ 3) != 0).setVisibility(() -> {
            long l = a ^ 0x283B75BDBEECL;
            return ((Rusherhack$182)((Object)((Object)this.field127.getValue()))).item.method_7854().method_57826(class_9334.field_50075);
        });
        AutoTotem module_9862F510 = this;
        long unused12 = 0x68668394135337CCL ^ l;
        module_9862F510.field579 = new BindSetting("KeyHeld", NullKey.INSTANCE);
        AutoTotem module_9862F511 = this;
        long unused13 = 0x3B9A408E3C5FA659L ^ l;
        module_9862F510.method40 = new BooleanSetting("Phc`hb", 3 >> 1).onChange(object -> {
            long l = a ^ 0x262BD9EC48E0L;
            AutoTotem module_9862F5 = object2;
            Object object2 = object;
            object = module_9862F5;
            ((AutoTotem)object).field224 = 5 >> 3;
        });
        AutoTotem module_9862F512 = this;
        AutoTotem module_9862F513 = this;
        long unused14 = 0x513C511A50585CDL ^ l;
        module_9862F513.string34 = new BooleanSetting("TotemWhen", (3 & 5) != 0);
        AutoTotem module_9862F514 = this;
        long unused15 = 0x21B70CCAC25E969AL ^ l;
        module_9862F512.field399 = new NumberSetting<Integer>("Bfhk@nwseigb", (int)20, 3 & 4, (int)20);
        AutoTotem module_9862F515 = this;
        long unused16 = 0x2E585E470C5B1D4CL ^ l;
        module_9862F514.field225 = new BooleanSetting("NonFullArmor", (2 ^ 3) != 0);
        AutoTotem module_9862F516 = this;
        long unused17 = 0x5749DA80418DF672L ^ l;
        module_9862F512.method11 = new BooleanSetting("KaslfhDv~wsek", (2 & 5) != 0);
        AutoTotem module_9862F517 = this;
        long unused18 = 0x1EB95A66933C64E9L ^ l;
        module_9862F512.string23 = new BooleanSetting("HotbarPriority", (3 & 4) != 0);
        AutoTotem module_9862F518 = this;
        long unused19 = 0x25607FE828387BDBL ^ l;
        module_9862F512.field26 = new NumberSetting<Integer>("Cake~", 3 & 4, 2 & 5, (int)20);
        AutoTotem module_9862F519 = this;
        long unused20 = 0x4C4277D993527E58L ^ l;
        module_9862F512.string116 = new BooleanSetting("StopMotion", 3 >> 2);
        AutoTotem module_9862F520 = this;
        long unused21 = 0x634C3EA2DAF40AA5L ^ l;
        module_9862F512.field112 = new BooleanSetting("WskwAfpnj`", 3 >> 1);
        AutoTotem module_9862F521 = this;
        long unused22 = 0x6C01FD168C28D1B0L ^ l;
        module_9862F512.field505 = new BooleanSetting("WhileEating", (3 & 5) != 0).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x439BEB16E6CAL;
                    int[] nArray = AutoTotem.field156();
                    try {
                        try {
                            bl = (Boolean)this.field112.getValue();
                            if (nArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw AutoTotem.a(class_1512);
                        }
                        return (3 & 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw AutoTotem.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        AutoTotem module_9862F522 = this;
        long unused23 = 0x48A76F6672E4F11BL ^ l;
        this.w = new BooleanSetting("FftkutsmhjDlbgl", (2 ^ 3) != 0).setVisibility(() -> {
            long l = a ^ 0x60C32187E030L;
            return ((Rusherhack$300)((Object)((Object)this.field251.getValue()))).equals((Object)Rusherhack$300.HEALTH);
        });
        AutoTotem module_9862F523 = this;
        long unused24 = 0x7391B9AB54F6EB3EL ^ l;
        module_9862F523.field82 = new BooleanSetting("Inventory", (3 & 5) != 0);
        AutoTotem module_9862F524 = this;
        long unused25 = 0x449B8064C36C757CL ^ l;
        this.field76 = new BooleanSetting("Ghjsenjbvt", (2 ^ 3) != 0);
        AutoTotem module_9862F525 = this;
        long unused26 = 0x1605607DBE664F72L ^ l;
        module_9862F524.field89 = new BooleanSetting("Soft", 3 >> 2);
        AutoTotem module_9862F526 = this;
        this.field577 = new ConcurrentLinkedQueue<Runnable>();
        AutoTotem module_9862F527 = this;
        this.field140 = new Timer();
        field318 = this;
        long unused27 = 0x43001764EB62A9C4L ^ l;
        AutoTotem module_9862F528 = this;
        ((RusherhackImpl49)((Object)field479.field381)).invoke29().registerField(module_9862F528, "mtEdpnrb", (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)module_9862F528::field305)))));
        Setting setting = this.w.setHidden((3 & 5) != 0);
        AutoTotem module_9862F529 = this;
        this.field82.setHidden(5 >> 2);
        module_9862F529.field76.setHidden((3 & 5) != 0);
        this.field89.setHidden((4 ^ 5) != 0);
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 ^ 3] = this.invoke32;
        AutoTotem.e("\u00d9", (Object)module_9862F529.field240, (Object)settingArray, (long)7904570329214240013L, (long)l);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 >> 2] = this.field310;
        settingArray2[2 ^ 3] = this.E;
        settingArray2[2] = this.field579;
        AutoTotem.e("\u00d9", (Object)this.field276, (Object)settingArray2, (long)7904570329214240013L, (long)l);
        Setting[] settingArray3 = new Setting[4 ^ 5];
        settingArray3[3 & 4] = this.method40;
        AutoTotem.e("\u00d9", (Object)this.field579, (Object)settingArray3, (long)7904570329214240013L, (long)l);
        Setting[] settingArray4 = new Setting[3];
        settingArray4[3 ^ 3] = this.field399;
        settingArray4[4 ^ 5] = this.field225;
        settingArray4[2] = this.method11;
        AutoTotem.e("\u00d9", (Object)this.string34, (Object)settingArray4, (long)7904570329214240013L, (long)l);
        Setting[] settingArray5 = new Setting[15];
        settingArray5[3 & 4] = this.field251;
        settingArray5[4 ^ 5] = this.field154;
        settingArray5[2] = this.w;
        settingArray5[3] = this.field127;
        settingArray5[4] = this.field240;
        settingArray5[5] = this.field276;
        settingArray5[6] = this.string34;
        settingArray5[7] = this.string23;
        settingArray5[8] = this.field82;
        settingArray5[9] = this.field76;
        settingArray5[10] = this.field26;
        settingArray5[11] = this.field89;
        settingArray5[12] = this.string116;
        settingArray5[13] = this.field112;
        settingArray5[14] = this.field505;
        AutoTotem.e("\u00d9", (Object)this, (Object)settingArray5, (long)7891663183433152511L, (long)l);
    }

    private static /* synthetic */ void lambda$onUpdate$6(int n) {
        int n2;
        long l;
        block2: {
            block3: {
                l = a ^ 0x5F1CDE2D082EL;
                int n3 = n;
                n = n3;
                int[] nArray = AutoTotem.field156();
                try {
                    n2 = Globals.mc.field_1724.method_45015();
                    if (nArray != null) break block2;
                    if (n2 == 0) break block3;
                }
                catch (class_151 class_1512) {
                    throw AutoTotem.a(class_1512);
                }
                n -= 9;
                n += ContainerUtils.getMenuSize(Globals.mc.field_1724.field_7512);
            }
            n2 = n;
        }
        InventoryUtils.swapSlots(n2, (int)40);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=50)
    private void string34(EventUpdate object) {
        int n;
        block115: {
            int[] nArray;
            block113: {
                block114: {
                    long l;
                    block112: {
                        block111: {
                            block110: {
                                int n2;
                                Object object2;
                                block103: {
                                    int n3;
                                    block91: {
                                        block92: {
                                            Object object3;
                                            CallSite callSite;
                                            block108: {
                                                block105: {
                                                    block109: {
                                                        Object object4;
                                                        boolean bl;
                                                        block106: {
                                                            block107: {
                                                                block104: {
                                                                    CallSite callSite2;
                                                                    block102: {
                                                                        CallSite callSite3;
                                                                        Object object5;
                                                                        block116: {
                                                                            block101: {
                                                                                Object object6;
                                                                                block100: {
                                                                                    Object object7;
                                                                                    block98: {
                                                                                        block99: {
                                                                                            block96: {
                                                                                                block97: {
                                                                                                    block95: {
                                                                                                        block93: {
                                                                                                            block89: {
                                                                                                                block90: {
                                                                                                                    l = a ^ 0x5A27F88B9307L;
                                                                                                                    nArray = AutoTotem.field156();
                                                                                                                    AutoTotem module_9862F5 = object5;
                                                                                                                    object5 = object;
                                                                                                                    object = module_9862F5;
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            ((AutoTotem)object).field232 = (int)AutoTotem.e("l", (Object)AutoTotem.e("j", (long)-560356142851015926L, (long)l), (2 & 5) != 0, (3 & 5) != 0, (long)-568986827451458357L, (long)l);
                                                                                                                            n3 = ((AutoTotem)object).field272;
                                                                                                                            if (nArray != null) break block89;
                                                                                                                            if (n3 <= 0) break block90;
                                                                                                                        }
                                                                                                                        catch (class_151 class_1512) {
                                                                                                                            throw AutoTotem.a(class_1512);
                                                                                                                        }
                                                                                                                        Object object8 = object;
                                                                                                                        ((AutoTotem)object8).field577.clear();
                                                                                                                        ((AutoTotem)object8).field140.reset();
                                                                                                                        ((AutoTotem)object8).field272 -= 4 ^ 5;
                                                                                                                        return;
                                                                                                                    }
                                                                                                                    catch (class_151 class_1513) {
                                                                                                                        throw AutoTotem.a(class_1513);
                                                                                                                    }
                                                                                                                }
                                                                                                                n3 = ((AutoTotem)object).field305() ? 1 : 0;
                                                                                                            }
                                                                                                            try {
                                                                                                                block94: {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        if (nArray != null) break block91;
                                                                                                                                        if (n3 != 0) break block92;
                                                                                                                                    }
                                                                                                                                    catch (class_151 class_1514) {
                                                                                                                                        throw AutoTotem.a(class_1514);
                                                                                                                                    }
                                                                                                                                    object7 = (Boolean)((AutoTotem)object).field89.getValue();
                                                                                                                                    if (nArray != null) break block93;
                                                                                                                                }
                                                                                                                                catch (class_151 class_1515) {
                                                                                                                                    throw AutoTotem.a(class_1515);
                                                                                                                                }
                                                                                                                                if (!object7) break block94;
                                                                                                                            }
                                                                                                                            catch (class_151 class_1516) {
                                                                                                                                throw AutoTotem.a(class_1516);
                                                                                                                            }
                                                                                                                            object7 = AutoTotem.e("\u00d9", (Object)AutoTotem.e("\u00d9", (Object)AutoTotem.e("t", (Object)Globals.mc, (long)-561201605703767354L, (long)l), (long)-569032296512493518L, (long)l), (long)-566025623526068838L, (long)l);
                                                                                                                            if (nArray != null) break block93;
                                                                                                                        }
                                                                                                                        catch (class_151 class_1517) {
                                                                                                                            throw AutoTotem.a(class_1517);
                                                                                                                        }
                                                                                                                        if (!object7) return;
                                                                                                                    }
                                                                                                                    catch (class_151 class_1518) {
                                                                                                                        throw AutoTotem.a(class_1518);
                                                                                                                    }
                                                                                                                }
                                                                                                                object7 = AutoTotem.e("\u00d9", (Object)AutoTotem.e("t", (Object)Globals.mc, (long)-561201605703767354L, (long)l), (long)-570311607686528608L, (long)l);
                                                                                                            }
                                                                                                            catch (class_151 class_1519) {
                                                                                                                throw AutoTotem.a(class_1519);
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            if (nArray != null) break block95;
                                                                                                            if (object7) {
                                                                                                                return;
                                                                                                            }
                                                                                                        }
                                                                                                        catch (class_151 class_15110) {
                                                                                                            throw AutoTotem.a(class_15110);
                                                                                                        }
                                                                                                        object7 = Globals.mc.field_1755 instanceof class_476;
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (nArray != null) break block96;
                                                                                                                if (!object7) break block97;
                                                                                                            }
                                                                                                            catch (class_151 class_15111) {
                                                                                                                throw AutoTotem.a(class_15111);
                                                                                                            }
                                                                                                            object7 = (Boolean)((AutoTotem)object).field82.getValue();
                                                                                                            if (nArray != null) break block96;
                                                                                                        }
                                                                                                        catch (class_151 class_15112) {
                                                                                                            throw AutoTotem.a(class_15112);
                                                                                                        }
                                                                                                        if (!object7) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    catch (class_151 class_15113) {
                                                                                                        throw AutoTotem.a(class_15113);
                                                                                                    }
                                                                                                }
                                                                                                object7 = (Boolean)((AutoTotem)object).field76.getValue();
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (nArray != null) break block98;
                                                                                                                if (object7) break block99;
                                                                                                            }
                                                                                                            catch (class_151 class_15114) {
                                                                                                                throw AutoTotem.a(class_15114);
                                                                                                            }
                                                                                                            object7 = Globals.mc.field_1755 instanceof class_490;
                                                                                                            if (nArray != null) break block98;
                                                                                                        }
                                                                                                        catch (class_151 class_15115) {
                                                                                                            throw AutoTotem.a(class_15115);
                                                                                                        }
                                                                                                        if (object7) break block99;
                                                                                                    }
                                                                                                    catch (class_151 class_15116) {
                                                                                                        throw AutoTotem.a(class_15116);
                                                                                                    }
                                                                                                    object7 = Globals.mc.field_1755 instanceof class_465;
                                                                                                    if (nArray != null) break block98;
                                                                                                }
                                                                                                catch (class_151 class_15117) {
                                                                                                    throw AutoTotem.a(class_15117);
                                                                                                }
                                                                                                if (object7) {
                                                                                                    return;
                                                                                                }
                                                                                            }
                                                                                            catch (class_151 class_15118) {
                                                                                                throw AutoTotem.a(class_15118);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            object6 = object;
                                                                                            if (nArray != null) break block100;
                                                                                            object7 = ((AutoTotem)object6).string121();
                                                                                        }
                                                                                        catch (class_151 class_15119) {
                                                                                            throw AutoTotem.a(class_15119);
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        if (!object7) break block101;
                                                                                        object6 = ((AutoTotem)object).field127.getValue();
                                                                                    }
                                                                                    catch (class_151 class_15120) {
                                                                                        throw AutoTotem.a(class_15120);
                                                                                    }
                                                                                }
                                                                                callSite3 = AutoTotem.e("t", (Object)((Object)((Rusherhack$182)((Object)object6))), (long)-564756594703253769L, (long)l);
                                                                                break block116;
                                                                            }
                                                                            callSite3 = AutoTotem.e("j", (long)-560356142851015926L, (long)l);
                                                                        }
                                                                        object5 = callSite3;
                                                                        try {
                                                                            callSite2 = AutoTotem.e("\u00d9", (Object)AutoTotem.e("\u00d9", (Object)AutoTotem.e("t", (Object)Globals.mc, (long)-561201605703767354L, (long)l), (long)-569032296512493518L, (long)l), (Object)object5, (long)-560712901008755768L, (long)l);
                                                                            if (nArray != null) break block102;
                                                                            if (callSite2 != false) {
                                                                                return;
                                                                            }
                                                                        }
                                                                        catch (class_151 class_15121) {
                                                                            throw AutoTotem.a(class_15121);
                                                                        }
                                                                        callSite2 = AutoTotem.e("l", (Object)object5, (boolean)((Boolean)((AutoTotem)object).string23.getValue()), (3 ^ 3) != 0, (long)-565119612847266209L, (long)l);
                                                                    }
                                                                    object2 = callSite2;
                                                                    callSite = callSite2;
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    n2 = -1;
                                                                                    if (nArray != null) break block103;
                                                                                    if (object2 == n2) break block92;
                                                                                }
                                                                                catch (class_151 class_15122) {
                                                                                    throw AutoTotem.a(class_15122);
                                                                                }
                                                                                bl = AutoEat.field70.invoke133();
                                                                                if (nArray != null) break block104;
                                                                            }
                                                                            catch (class_151 class_15123) {
                                                                                throw AutoTotem.a(class_15123);
                                                                            }
                                                                            if (!bl) break block105;
                                                                        }
                                                                        catch (class_151 class_15124) {
                                                                            throw AutoTotem.a(class_15124);
                                                                        }
                                                                        bl = (Boolean)((AutoTotem)object).field112.getValue();
                                                                    }
                                                                    catch (class_151 class_15125) {
                                                                        throw AutoTotem.a(class_15125);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        if (nArray != null) break block106;
                                                                        if (!bl) break block107;
                                                                    }
                                                                    catch (class_151 class_15126) {
                                                                        throw AutoTotem.a(class_15126);
                                                                    }
                                                                    AutoEat.field70.field607 = 3 ^ 3;
                                                                    Globals.mc.field_1690.field_1904.method_23481(5 >> 3);
                                                                    object3 = object;
                                                                    break block108;
                                                                }
                                                                catch (class_151 class_15127) {
                                                                    throw AutoTotem.a(class_15127);
                                                                }
                                                            }
                                                            try {
                                                                object4 = object;
                                                                if (nArray != null) break block109;
                                                                bl = (Boolean)((AutoTotem)object4).field505.getValue();
                                                            }
                                                            catch (class_151 class_15128) {
                                                                throw AutoTotem.a(class_15128);
                                                            }
                                                        }
                                                        if (bl) break block105;
                                                        object4 = object;
                                                    }
                                                    ((AutoTotem)object4).field272 = (int)10;
                                                    return;
                                                }
                                                object3 = object;
                                            }
                                            ((AutoTotem)object3).field577.offer(() -> AutoTotem.lambda$onUpdate$6((int)callSite));
                                        }
                                        n3 = ((AutoTotem)object).field305() ? 1 : 0;
                                    }
                                    n2 = n3;
                                    object2 = n3;
                                }
                                int n4 = n2;
                                while (true) {
                                    try {
                                        try {
                                            try {
                                                if (object2 == 0) break;
                                                Object object9 = object;
                                                n = ((AutoTotem)object9).field140.ticksPassed((Integer)((AutoTotem)object9).field26.getValue()) ? 1 : 0;
                                                if (nArray != null) break block110;
                                            }
                                            catch (class_151 class_15129) {
                                                throw AutoTotem.a(class_15129);
                                            }
                                            if (nArray != null) break block110;
                                        }
                                        catch (class_151 class_15130) {
                                            throw AutoTotem.a(class_15130);
                                        }
                                        if (n == 0) break;
                                    }
                                    catch (class_151 class_15131) {
                                        throw AutoTotem.a(class_15131);
                                    }
                                    Runnable runnable = ((AutoTotem)object).field577.poll();
                                    try {
                                        if (runnable == null) break;
                                        object2 = n4;
                                        runnable.run();
                                        ((AutoTotem)object).field140.reset();
                                    }
                                    catch (class_151 class_15132) {
                                        throw AutoTotem.a(class_15132);
                                    }
                                }
                                n = n4;
                            }
                            try {
                                try {
                                    if (nArray != null) break block111;
                                    if (n == 0) return;
                                }
                                catch (class_151 class_15133) {
                                    throw AutoTotem.a(class_15133);
                                }
                                n = ((AutoTotem)object).field305() ? 1 : 0;
                            }
                            catch (class_151 class_15134) {
                                throw AutoTotem.a(class_15134);
                            }
                        }
                        try {
                            try {
                                if (nArray != null) break block112;
                                if (n != 0) return;
                            }
                            catch (class_151 class_15135) {
                                throw AutoTotem.a(class_15135);
                            }
                            n = Globals.mc.field_1755 instanceof class_465;
                        }
                        catch (class_151 class_15136) {
                            throw AutoTotem.a(class_15136);
                        }
                    }
                    try {
                        try {
                            if (nArray != null) break block113;
                            if (n != 0) break block114;
                        }
                        catch (class_151 class_15137) {
                            throw AutoTotem.a(class_15137);
                        }
                        AutoTotem.e("\u00d9", (Object)AutoTotem.e("t", (Object)AutoTotem.e("t", (Object)Globals.mc, (long)-561201605703767354L, (long)l), (long)-559842639459199998L, (long)l), (Object)new class_2815(((class_1703)((Object)AutoTotem.e("t", (Object)AutoTotem.e("t", (Object)Globals.mc, (long)-561201605703767354L, (long)l), (long)-570502277751517402L, (long)l))).field_7763), (long)-563812766383466336L, (long)l);
                    }
                    catch (class_151 class_15138) {
                        throw AutoTotem.a(class_15138);
                    }
                }
                n = Globals.mc.field_1690.field_1904.method_1434() ? 1 : 0;
            }
            try {
                try {
                    if (nArray != null) break block115;
                    if (n != 0) return;
                }
                catch (class_151 class_15139) {
                    throw AutoTotem.a(class_15139);
                }
                n = ((AutoTotem)object).string24 ? 1 : 0;
            }
            catch (class_151 class_15140) {
                throw AutoTotem.a(class_15140);
            }
        }
        try {
            if (n == 0) return;
            Globals.mc.field_1690.field_1904.method_23481((2 ^ 3) != 0);
            return;
        }
        catch (class_151 class_15141) {
            throw AutoTotem.a(class_15141);
        }
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x7D9C24E14B6DL;
        return String.valueOf(this.field232);
    }

    /*
     * WARNING - void declaration
     */
    @Subscribe
    private void decrypt7(EventKeyboard eventKeyboard) {
        block13: {
            int n;
            block15: {
                block16: {
                    Object t;
                    AutoTotem module_9862F5;
                    int[] nArray;
                    block14: {
                        int n2;
                        block12: {
                            Object t2;
                            long l = a ^ 0x2A59F24D2222L;
                            nArray = AutoTotem.field156();
                            module_9862F5 = this;
                            try {
                                n2 = var1_3.getAction();
                                if (nArray != null) break block12;
                                if (n2 == (4 ^ 5)) {
                                }
                                break block13;
                            }
                            catch (class_151 class_1512) {
                                throw AutoTotem.a(class_1512);
                            }
                            t = t2 = module_9862F5.field579.getValue();
                            try {
                                if (nArray != null) break block14;
                                n2 = t instanceof KeyboardKey;
                            }
                            catch (class_151 class_1513) {
                                throw AutoTotem.a(class_1513);
                            }
                        }
                        if (n2 == 0) break block13;
                        t = var0_2;
                    }
                    KeyboardKey keyboardKey = (KeyboardKey)t;
                    try {
                        try {
                            try {
                                if (var1_3.getKey() != keyboardKey.getKeyCode()) break block13;
                                AutoTotem module_9862F52 = module_9862F5;
                                AutoTotem module_9862F53 = module_9862F52;
                                n = module_9862F52.field224;
                                if (nArray != null) break block15;
                            }
                            catch (class_151 class_1514) {
                                throw AutoTotem.a(class_1514);
                            }
                            if (n != 0) break block16;
                        }
                        catch (class_151 class_1515) {
                            throw AutoTotem.a(class_1515);
                        }
                        n = 5 >> 2;
                        break block15;
                    }
                    catch (class_151 class_1516) {
                        throw AutoTotem.a(class_1516);
                    }
                }
                n = 0;
            }
            module_9862F53.field224 = n;
        }
    }

    @Subscribe(priority=-1337)
    private void field491(EventMove object) {
        block9: {
            boolean bl;
            block8: {
                long l = a ^ 0x73CDDBAE37FBL;
                int[] nArray = AutoTotem.field156();
                AutoTotem module_9862F5 = object2;
                Object object2 = object;
                object = module_9862F5;
                try {
                    try {
                        bl = (Boolean)((AutoTotem)object).string116.getValue();
                        if (nArray != null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw AutoTotem.a(class_1512);
                    }
                    bl = ((AutoTotem)object).field577.isEmpty();
                }
                catch (class_151 class_1513) {
                    throw AutoTotem.a(class_1513);
                }
            }
            try {
                if (!bl) {
                    Object object3 = object2;
                    ((EventMove)object3).setMotion(0.0, Math.min(((EventMove)object3).getY(), 0.0), 0.0);
                }
            }
            catch (class_151 class_1514) {
                throw AutoTotem.a(class_1514);
            }
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void string142(EventMouse$Key var1_1) {

    }
    @Override
    public void onDisable() {
        long l = a ^ 0x5A20312BAD5FL;
        this.field224 = 3 ^ 3;
    }

    public boolean field305() {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0x2CEA04AD7A61L;
                int[] nArray = AutoTotem.field156();
                try {
                    try {
                        try {
                            try {
                                bl = this.isToggled();
                                if (nArray != null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw AutoTotem.a(class_1512);
                            }
                            bl = this.field577.isEmpty();
                            if (nArray != null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw AutoTotem.a(class_1513);
                        }
                        if (!bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw AutoTotem.a(class_1514);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw AutoTotem.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    private boolean invoke125() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Subscribe(stage=Stage.POST, priority=-100)
    private void b(EventPlayerUpdate object) {
        block13: {
            block11: {
                boolean bl;
                block12: {
                    long l = a ^ 0x5EAA7EB3A3AAL;
                    int[] nArray = AutoTotem.field156();
                    AutoTotem module_9862F5 = object2;
                    Object object2 = object;
                    object = module_9862F5;
                    try {
                        try {
                            try {
                                if (((AutoTotem)object).field127.getValue() != Rusherhack$182.SHIELD) break block11;
                                bl = Globals.mc.field_1724.method_6079().method_31574(class_1802.field_8255);
                                if (nArray != null) break block12;
                            }
                            catch (class_151 class_1512) {
                                throw AutoTotem.a(class_1512);
                            }
                            if (bl) {
                            }
                            break block11;
                        }
                        catch (class_151 class_1513) {
                            throw AutoTotem.a(class_1513);
                        }
                        bl = ((AutoTotem)object).invoke125();
                    }
                    catch (class_151 class_1514) {
                        throw AutoTotem.a(class_1514);
                    }
                }
                if (bl) break block13;
            }
            return;
        }
        Globals.mc.field_1761.method_2919(Globals.mc.field_1724, (class_1268)((Object)((class_1657)((Object)class_1268.field_5810))));
    }

    public static void field299(int[] nArray) {
        field545 = nArray;
    }

    public static int[] field156() {
        return field545;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x224;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoTotem", exception);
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
            AutoTotem.c[n2] = AutoTotem.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoTotem.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoTotem" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3074;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoTotem", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoTotem.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoTotem.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoTotem" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 24;
            case 1 -> 1;
            case 2 -> 39;
            case 3 -> 25;
            case 4 -> 59;
            case 5 -> 27;
            case 6 -> 42;
            case 7 -> 56;
            case 8 -> 41;
            case 9 -> 48;
            case 10 -> 28;
            case 11 -> 26;
            case 12 -> 3;
            case 13 -> 0;
            case 14 -> 46;
            case 15 -> 32;
            case 16 -> 5;
            case 17 -> 54;
            case 18 -> 11;
            case 19 -> 6;
            case 20 -> 43;
            case 21 -> 51;
            case 22 -> 37;
            case 23 -> 38;
            case 24 -> 4;
            case 25 -> 35;
            case 26 -> 15;
            case 27 -> 49;
            case 28 -> 21;
            case 29 -> 30;
            case 30 -> 50;
            case 31 -> 57;
            case 32 -> 45;
            case 33 -> 2;
            case 34 -> 7;
            case 35 -> 61;
            case 36 -> 33;
            case 37 -> 44;
            case 38 -> 31;
            case 39 -> 20;
            case 40 -> 17;
            case 41 -> 34;
            case 42 -> 36;
            case 43 -> 22;
            case 44 -> 29;
            case 45 -> 40;
            case 46 -> 13;
            case 47 -> 8;
            case 48 -> 12;
            case 49 -> 62;
            case 50 -> 9;
            case 51 -> 52;
            case 52 -> 63;
            case 53 -> 19;
            case 54 -> 23;
            case 55 -> 58;
            case 56 -> 55;
            case 57 -> 10;
            case 58 -> 16;
            case 59 -> 18;
            case 60 -> 53;
            case 61 -> 14;
            case 62 -> 60;
            default -> 47;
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
        AutoTotem.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "kR42$\u0013wH6n>\u0007gK}\u007f9\u0014a\u000e y\"\u0012mN42\u0005\u0003pT:r1";
        objectArray[1] = "81_h$*3>N'E$85J}";
        objectArray[2] = ">)\u00000l\u000e\"3\u0002lv\u001a20I}r\u001245\u00130w\u0016!7I\u01b3";
        objectArray[3] = "\u0014C\u00142}*\bY\u0016ng>\u0018Z]\u007f`-\u001e\u001f\u0000y{+\u0012_\u00142M0\u0014]\u0016}a\f\u001eE\u0007ua8";
        objectArray[4] = "B\u0005\u00037o\rI\n\u0012x\u0003\u000eG\b\u00107/";
        objectArray[5] = Boolean.TYPE;
        AutoTotem.k[5] = "java/lang/Boolean";
        objectArray[6] = ".;Na:\u001f.;Y=6\u00104pY#6\u00053\u0001\u000bzf";
        objectArray[7] = "&\u007f";
        objectArray[8] = "b\r";
        objectArray[9] = Void.TYPE;
        AutoTotem.k[9] = "java/lang/Void";
        objectArray[10] = "3\u001bUNSq3\u001bB\u0012_~)PB\f_k.!\u0016T\b";
        objectArray[11] = "#\u000ehIJl#\u000e\u007f\u0015Fc9E\u007f\u000bFv>4-P\u00176";
        objectArray[12] = "mu\u001d\u0001c\u001bqo\u001f]y\u000falTL}\u0007gi\u000e\u0001p\u001ek)\u000f[x\u0002q)3Ag\u000bls\u0015]h;vn\u0016\\";
        objectArray[13] = "z\u0003%x^Sz\u00032$R\\`H2:RIg9`a\n\b";
        objectArray[14] = Integer.TYPE;
        AutoTotem.k[14] = "java/lang/Integer";
        objectArray[15] = "\u0002\u0002Wh6r\u0002\u0002@4:}\u0018I@*:h\u001f8\u0010wk";
        objectArray[16] = "8\u000b2}\\z8\u000b%!Pu\"@%?P`%1wd\b*";
        objectArray[17] = "\"O'N\u001d\u0012>U%\u0012\u0007\u0006.Vn\u0003\u0003\u000e(S4N\u0006\n=Qn\u03ee";
        objectArray[18] = "\u0015'`\u001e\u000e\r\u000b/zQq\r\u001a3s";
        objectArray[19] = "=r\nL'\u00016}\u001b\u0003@\u0003#v\u001bH{";
        objectArray[20] = "\u0002w\fBf5\u001em\u000e\u001e|!\u000enE\u000fx)\bk\u001fB}-\u001diE\u0274";
        objectArray[21] = "Z5/-weZ58q{j@~8o{\u007fG\u000fo0-";
        objectArray[22] = "m\u0015\"M}Nq\u000f \u0011gZa\fk\u0000`IgI0\u0017fWqI\u0011\nb^p";
        objectArray[23] = "1f?gU\u001b1f(;Y\u0014+-(%Y\u0001,\\}z\f";
        objectArray[24] = ")Y\u001aWgC)Y\r\u000bkL3\u0012\r\u0015kY4c\\L3\u001c";
        objectArray[25] = "F\u0004@HM9Z\u001eB\u0014W-J\u001d\t\u0005P>LXT\u0003K8@\u0018@Hz\"\\\u001bt\u0003K8@\u0018@";
        objectArray[26] = "Y\u0007Nq\u001f\u0003Y\u0007Y-\u0013\fCLY3\u0013\u0019D=\toF";
        objectArray[27] = ":wchx\u0014:wt4t\u001b <t*t\u000e'M$w ";
        objectArray[28] = "]\u001cvujdA\u0006t)ppQ\u0005?8wcW@b>le[\u0000vuVd_\ft)KtF\u001ax5\u007f";
        objectArray[29] = "N\u000f\u0015\u0006\\6E\u0000\u0004I /J\u0000\u0002\u0005\u001e?";
        objectArray[30] = "62x%\u0000l*(zy\u001ax:+1h\u001ep<.k%\u0013i0nXg\u001d{8,l";
        objectArray[31] = "XZdO:JXZs\u00136EB\u0011s\r6PE`!Yg\u0011";
        objectArray[32] = ":c\u0007Hls1l\u0016\u0007\u000f~$j";
        objectArray[33] = Double.TYPE;
        AutoTotem.k[33] = "java/lang/Double";
        objectArray[34] = "vVR\u0005h^jLPYrJzO\u001bHvB|JA\u0005{[p\nP]\u007fEmW\u001b[vJ`AG\u0005_]|JAfu]|";
        objectArray[35] = "LH`FdMPRb\u001a~Y@Q)\u000byJF\u0014e\u0001x\\\rQb\u00118qh_~";
        objectArray[36] = "@(`t7w\\2b(-cL1)9)kJ4st$rFte3+f\u00011b#kEc\u001cP\u0011 {";
        objectArray[37] = "C\u001c.\rYD_\u0006,QCPO\u0005g@GXI\u0000=\rJAE@<WB]_@\u0000WN\\y\u001a OX";
        objectArray[38] = "\n~\u001eB\u0019\u007f\u0014v\u0004\r{c\u0013k";
        objectArray[39] = "\u00167?\u0005\b#\b?%Jo\"\u0019$(\u0010I$";
        objectArray[40] = "Hs?1s8Hs(m\u007f7R8(s\u007f\"UIy,'";
        objectArray[41] = "t rab$h:p=x0x9;,|8~<aay<k>;\u001b";
        objectArray[42] = "[\u0015K)$T[\u0015\\u([A^\\k(NF/\u00064z\f";
        objectArray[43] = "JhoQ!\u000fVrm\r;\u001bFq&\u001c?\u0013@t|Q2\nL4{\u001a'\u000eLtoQ\u0011\u0013K~[\u001a'\u000eLto";
        objectArray[44] = Float.TYPE;
        AutoTotem.k[44] = "java/lang/Float";
        objectArray[45] = "\u001c@A\u0018\u0004W\u001c@VD\bX\u0006\u000bVZ\bM\u0001z\u0004\u0007P\u000eJ";
        objectArray[46] = "gqboy6{k`3c\"kh+\"g*mmqoj3a-p5b/{-U-j:mqP5b/{";
        objectArray[47] = "7$p\u001fQ4+>rCK ;=9RO(=8c\u001fB11xbEJ-+x@^Q-<\u0003cXO2";
        objectArray[48] = "u y8\t\u000bu nd\u0005\u0004oknz\u0005\u0011h\u001a4%WV";
        objectArray[49] = "d\nt\bC}x\u0010vTYih\u0013=E]an\u0016g\b\u050f";
        objectArray[50] = ",1\b\u001a,t,1\u001fF {6z\u001fX n1\u000bM\u0001p,";
        objectArray[51] = "0Ss@ns0Sd\u001cb|*\u0018d\u0002bi-i6]3#";
        objectArray[52] = "\u0011*ir\u001dZ\u0011*~.\u0011U\u000ba~0\u0011@\f\u0010,mI\u0003F";
        objectArray[53] = "\t;Gn95\u0015!E2#!\u0005\"\u000e#')\u0003'Tn\"-\u0016%\u000e\u0243";
        objectArray[54] = "E\tO`i\u001aY\u0013M<s\u000eI\u0010\u0006-w\u0006O\u0015\\`\u00d1";
        objectArray[55] = "F<A\u0001\"fZ&C]8rJ%\bL<zL R\u00011c@`@J1g\\<C\u0001=|M;JJ~GF)AC5rK\"Cb?w\\\"C";
        objectArray[56] = "U\u000b\u0001\u001cn\u001fU\u000b\u0016@b\u0010O@\u0016^b\u0005H1D\u00013B";
        objectArray[57] = "%|g<UL%|p`YC?7p~YV8F\"$\r\u0012";
        objectArray[58] = "0+MRK\u0017,1O\u000eQ\u0003<2\u0004\u001fU\u000b:7^RP\u000f/5\u0004\u0019O\u00071-YR^\u00032<\u0004\u0142";
        objectArray[59] = "_V\u001e\b6\u0004CL\u001cT,\u0010SOWE(\u0018UJ\r\b%\u0001Y\n\u001cP!\u001fDWWE(\u0018UJ\r\b-\u001f@Q\r\b\u0001\u0007UJ\rm!\bRK\u0018T ";
        objectArray[60] = "__!Do2__6\u0018c=E\u00146\u0006c(Bed];m";
        objectArray[61] = "c?Srn\u000fc?D.b\u0000ytD0b\u0015~\u0005\u0015o0^";
        objectArray[62] = "!V/\u001f;\"=L-C!6-OfR%>+J<\u001f\u000b";
        objectArray[63] = "9]\u0019\u0017--9]\u000eK!\"#\u0016\u000eU!7$g_\nxv";
        objectArray[64] = "g=zB\u0005?{'x\u001e\u001f+k$3\u000f\u001b#m!iB\u0016:aah\u0018\u001e&{ar\u000e\u001d/k;nB3#e*s\u001f\u001e%f";
        objectArray[65] = ",5X\f0E,5OP<J6~ON<_1\u000f\u001e\u0017e\u001b";
        objectArray[66] = "q\\i)u<q\\~uy3k\u0017~ky&lf+4 ";
        objectArray[67] = "~\u0011W\u00034T~\u0011@_8[dZ@A8Nc+\u0012\u0018m\u0005";
        objectArray[68] = "\u001dB' \fT\u001dB0|\u0000[\u0007\t0b\u0000N\u0000xa<U\u000b";
        objectArray[69] = " R^gBI RI;NF:\u0019I%NS=h\u0018{\u001b\u0018";
        objectArray[70] = "Dmo@\u007f\u0015Dmx\u001cs\u001a^&x\u0002s\u000fYW)X*L";
        objectArray[71] = "jY&ra\u000bjY1.m\u0004p\u001210m\u0011wccn5U";
        objectArray[72] = "!o\b\u0003>[!o\u001f_2T;$\u001fA2A<UM\u001fe\n";
        objectArray[73] = "hf\u001e'n}hf\t{brr-\tebgu\\\\:5";
        objectArray[74] = "_On`aw_Oy<mxE\u0004y\"mmBu+|:'";
        objectArray[75] = "\u0017X@i\u001e\u0006\u000bBB5\u0004\u0012\u001bA\t$\u0000\u001a\u001dDSi\r\u0003\u0011\u0004R3\u0005\u001f\u000b\u0004d(\u0002\u0007\u0019CI\"\u001e&\fCK4";
        objectArray[76] = "r+\u0014\u001d\u001e;y$\u0005Rc#j#\f\u001b";
        objectArray[77] = "\u0017I_}\u001e5>pCg\u001ci$dSdWx#wU!\n~8qYa\u001e5\u001f`D{\u0010u+>";
        objectArray[78] = "7|+\u001en\u0019+f)Bt\r;ebSp\u0005=`8\u001e}\u001c1 *U}\u0018-|)\u001eq\u0003<{ U2!7j9\\y/9z)Ws\u001e!";
        objectArray[79] = "5Cr,c\u000f+Khc+\u000f1Ap$\"\u0014q`k\"!\u001f>LW8=\n3Ka?";
        objectArray[80] = "fCA%0wzYCy*cjZ\bh.kl_R%#r`\u001f@n#v|CC%/mmDJnlOfUSg'";
        objectArray[81] = "\u007fGD/e&V~X5gzLjH6,kKyNsqmP\u007fB3e&wn_)kfC0";
        objectArray[82] = "\t?,\u0004\np\u001776KBp\r=.\fKkM\u001d5\u000bWp\u000e;(";
        objectArray[83] = "z\u0013\u001cbb^f\t\u001e>xJv\nU/|Bp\u000f\u000fb\u044f";
        objectArray[84] = "r<)*(_n&+v2K~%`g6Cx :*3Gm\"`\u01ac";
        objectArray[85] = "\u001dCG\"Y\u0001\u0001YE~C\u0015\u0011Z\u000eoG\u001d\u0017_T\"J\u0004\u001b\u001fUxB\u0018\u0001\u001fOnA\u0011\u0011ES\"x\u0017\u0000^L`I\u0015\u0000";
        objectArray[86] = "]g45\u0002HA}6i\u0018\\Q~}x\u001cTW{'5\u0011M[; b\u0003IWx}R6TWy7I\u0015Z[f'i\t\u0019sv0~\u0003N]g";
        objectArray[87] = "k\u0000dX\\Vw\u001af\u0004FBg\u0019-\u0015AQa\\a\u001f@G*\u0019f\u000f\u0000mq\u001eo=KZ";
        objectArray[88] = "'\u001a.c\u0005d;\u0000,?\u001fp+\u0003g.\u001bx-\u0006=c\u0016a!F;(\u0019u-\u001ag\t\u0005p?%&)\u0012";
        objectArray[89] = "\u0018G<Vm \u0004]>\nw4\u0014^u\u001bs<\u0012[/V~%\u001e\u001b>\u000ez;\u0003Fu\u001bs<\u0012[/Vv;\u0007@/VZ#\u0012[/5p \u0004P\u007f3z,";
        objectArray[90] = "c3<\u001d5f$q\u007fT!\u0019?`{\f+u\r26Tp\u00190n=\u0017!v7}?\u0012L\"=4e\n %jd}l";
        objectArray[91] = "\\eT.fL[4B {09Z\tp}@]aA{mH\u000bZN{*\u000f\u001c6Z<eQe";
        objectArray[92] = "E\f?r,y\u001b\u000ew.\\l\u001b\rb~\u000b=GY<\u0012lhK\u0012bs?hA\u0007";
        objectArray[93] = "WwkN$\u0003\u0015l}I\\E\u0018tu(8Y\u001bf\rB,\u0004\u0000#5\u0017c\u000eX\u001d<\u0003fYY%iLl\u0001g#lO;B\u0001pv\n8>";
        objectArray[94] = "YM\u0006zKJ]\u0010\u0010\u0017E\u001f\n.\u0015}w\u001e\u001a\t\tqC\bfL\u000b+\\\u0014\u0004L\u000ekW\u001ffK\t+K\u000f\u0000\u0018\u0013nHs";
        objectArray[95] = "\bC\u000b\u0011A\u001bVACM1\u0005ZSR\u0016]7\t\u001f\u0002N\u0001`\fH\u000b\u0013W\f\u000b\u001f[\u000b1";
        objectArray[96] = "!s!J_U\"c\u007fZMdSU\nkh8\u0018+.OJ\u001a)(>\u0011Z\b";
        objectArray[97] = "]\u0017\u0000\bd_\u0003\u0015HT\u0014A\u000f\u0007Y\u000fxs\\C\u0006Y\u0014N\u0001AB\u0005{I\u0012CGh";
        objectArray[98] = "\u00065&E2wD.0BJ%[#\u0001\u0004'/}8=\u001e6J\u00073y\u00184+S:1\u001dJqQf\"\u001e&v\u00066:xq-\u000f=&\u0014vz_%@I:pQax\u001cuz\t_";
        objectArray[99] = "\u0016E\u0007csP@\bSsc5J\u0019FnzYxM\u00036$\u000b/M\u0004eo^@OEo,Y/";
        objectArray[100] = "\u001f(C&RV\u001f4\u0014=;B\n4q*RK,/F,;\u001c\u0017rM\u007f\u0003IXx\u0015A";
        objectArray[101] = "J\u0012[Y\u0014\"\u0018\u0015\u001fR-\u0172sN\tYA=\u001fO\u0005_\u001c";
        objectArray[102] = "\r\u001c3XRtOBsF<x\u000fh(P@c\u001d%&B\u0006b\u0019J!Q\u0004gt\u001e+\u0018^\u007f\u0018\u0019|HF\u0019";
        objectArray[103] = "\u000f\u007fMp3&\u0007lY4<[S{K)57a(\u000euca6-Pp0=Z*\u0007 ([";
        objectArray[104] = "\tu\\A u\u0002e]\u0016BnTb\t\u0012+bml\t\u0002/\u0004\bbT\u001d$h\u000f5\u0004\u0005B";
        objectArray[105] = "P5]\u0013#BP6\u001d[G\u056e<sJR%FPt\u001d\u0002=";
        objectArray[106] = "e( %f\u0013\"-%\u007fny2#&|2.fyr%dye)!d3I`2/a&";
        objectArray[107] = "Y\u0001\\+v;\u000b\u0006\u0018 O4`[\u000e<3/]V\tz>]\\\n\u0019:=`Q\r_7O";
        objectArray[108] = "q\u0016)p`##\u0011m{Y\u01dfHMu\u007f= q\u0000l\u007f5E";
        objectArray[109] = "\u0017^k7\u001c>\u0016Rmje5Kxf2\u0003=@3?8\u0015)JM{j\u0000(R3<6\b>T_=:\u000ec-";
        objectArray[110] = "[\\ae_L\\Kb/nZ^I0mnBH_ej\nZ\tK],\t\u0004RA1+^TJ'";
        objectArray[111] = "vz\rQ\u0005\u0011qi\u000fTh\u001bqeWM\u0004)!&\u0007\u0010V~`}O\u0013\n\u000e yNPhE{ UL\u0004B,pM*";
        objectArray[112] = "/\u0007?X\u00112p\u0001g_/+ \u0001cCw>:\u0011mT/f1Pg\u0006\u00173~Z?8\u00140x\bfT\u0013g(\u0010\u0000";
        objectArray[113] = "N\u001b\u0018\r>+\fEX\u0013P'Ly\u0018\u0013**7H\u0004N++XO\u0017L.F\fE^\u00166*\u000b\u0012\u000e\u000eP";
        objectArray[114] = "+88j\u001a\u0000u:p6j\u001ey(am\u0006,*l:0j\u0005/j>s\u0006\u0011h%`\n";
        objectArray[115] = "\u000f\u0010>9>A\u0004\u0000?n\\N\\\u0004rj\u001b^5[h>>VY\\?n&0\u000f\u0010>9>A\u0004\u0000?n\\";
        objectArray[116] = "\u001c7Lf\u000b\u0005N0\bm2\u024f%k\u001ef^\u001aIj\u0012`\u0003";
        objectArray[117] = "-U{?I\u001c\u007fR?4p\u0123\u0014\t)?\u001c\u0003x\b%9A";
        objectArray[118] = "Tl$3vZ\u0006k`8O\u02bam1|g-Z\u00016+75<";
        objectArray[119] = "+3!b\u0003[y4ei:\u04ac\u0012osbVD~n\u007fd\u000b";
        objectArray[120] = "rZIWU\u0005t\u000b\u0015\u00058\u0001l]x\u0006YGvG\u001eUC\u0002u;";
        objectArray[121] = "e\u001f6r}VuC4{\u001fKj\u0004\u0017xdQm\u0019-xcA\u0007A(cbK=\u001f4|uI\u0007\u001a.ftRa\nrd}0";
        objectArray[122] = "$s,\u0014'/v's\n F\u03d5\u0016,\u0001z6y\u007f~U%(~";
        objectArray[123] = "0x%w\u0002+oo#xRE%\u0000!r\u001e;w1h~\u0004#m\u0000!r\u001e;w1h~\u0004#m\u0000";
        objectArray[124] = "=O`\u0001BXoH$\n{\u0194\u0004\u00132\u0001\u0017Gh\u0012>\u0007J";
        objectArray[125] = "@D\fSh\u0017[B\fN\u0004DRY7JaLE~\u0002YoHD%\u0007Q8\u0012GJ\u0010PyY?";
        objectArray[126] = "YI\"\u001er\\\u000bNf\u0015Kw`\u0015p\u001e'C\f\u0014|\u0018z";
        objectArray[127] = ")\"m\rW=pk=\u0004\u001c\f\u007f6+/\fpq<1fV|*<i^\u00033 dW";
        objectArray[128] = "io<>\ru\u007fb&\u007fbx{w\u0012$\u001evjj29bnw7f:\ryvv-B";
        objectArray[129] = "Ib?ePrWx=da&Xo!96u\u0001:zha4]z|7\u0011tY{?";
        objectArray[130] = "v/\u0011YyA`\"\u000b\u0018\u0016Ld78AqHj\u0006\u0014Yw_h&\t%-D0)\u0014I*\u0013`1r\\w\u001f03\u001dKv^{K";
        objectArray[131] = "\bz\u000b\t'\\\t#\u0006RNV\u001fc\u001ac1H\n+\u001b\u0007)\t\u001e\u0013";
        objectArray[132] = "x\u0016\"Wg5!_r^,\u0004.\u0002dv*x=\b~<ft{\b&\u00043;qP\u0018";
        objectArray[133] = "V7FA\u0000fQ E\u000b1|Y!\u0013I1)\\p\u001dOWzF5\u001e3";
        objectArray[134] = "wj\u001brd?%m_y]\u0171N6Ir1 \"7Etl";
        objectArray[135] = ":L1S`H<K1\u0010t#yC0Mv_nT\u0004Aq_bH0W\r\u001a`\u0012/Ko\u001aeR$@\r\u001db\u00128PkNxW;,";
        objectArray[136] = "P)b\u0004\u0010{Qpo_ywC;I\u0003\tk*{hW\u001bqF|?\u0007\u0003\u0017";
        objectArray[137] = "W\u001c\u000fO&#\u0005\u001bKD\u001f\u01dan@]Os<\u0002AQI.";
        objectArray[138] = "%\u0012b\u0000F#l\u0012/\rW@y\u0014l\u0012A,KC/B\u001bz\u001c@{\u0018Z-,E`\u0016_8\u001cBwKD&pE \u001b\\@";
        objectArray[139] = "b\u000fq4J)>\u0014mm+%g\u001ew8|{<N.T\u001a'?\u0013m5N.w\u0016";
        objectArray[140] = "alU\u0010\nv?n\u001dLzh3|\f\u0017\u0016Z`8ROzse>S\t\u0016g\"q\rp";
        objectArray[141] = "k=J`)yp;J}E*y vj!!X=C\u007f,#\u007f18}~{+%Ti94u\\";
        objectArray[142] = "\u0019_dW*%FY<P\u0014:\u001aI6K\u0014~\u0016\u000e<Kr-\fK?7";
        objectArray[143] = "Ez ,Lt\u00113bq\\\u0012\u0019&'|U~+{`&\n\u0012Eu0nY}G4:-^\u0012E )nRq\f dcC\u0012";
        objectArray[144] = "\u0016x.,\fdD\u007fj'5\u0500/uj}G3^r}~\r";
        objectArray[145] = "eLA7a\u0012eO\u0001\u007f\u0005\u0175\t]L?}\u0014k]O\u007f5";
        objectArray[146] = "\u0019Z\u0013ap\u001aE\bQ5dk`.f\u0018R+ Z\u0016`3\u0015Q\u0006D\"g\u0001";
        objectArray[147] = "|\u0003!5wP.\u0004e>N\u0158E\u0005`a<\u000b)\nl$2";
        objectArray[148] = "H6\u0003\u000f\u0010TH6\u001b\u000fzdx\u0015%23k\".\f\u0013\u001bEY.\f\u000b\u001b";
        objectArray[149] = "],\u0004!\fVZ{V \u001a+\u05ea\u0016W-_P\tyP>]UdmT.[D\\'D)\u0005+_q\u0004,\u0003GX&T4e";
        objectArray[150] = "b+2\b[\"'es\u0019\u0012\u001d4z?\"Ba:p%k\u0018map}SM\"k(C";
        objectArray[151] = "\by|\u0003\tEZ~8\b0\u01051%.\u0003\\Z]$\"\u0005\u0001";
        objectArray[152] = "iKv%\u0012/;L2.+\u021bP\u0017$%G0<\u0016(#\u001a";
        objectArray[153] = "\u000b):C.\u000fY.~H\u0017\u01192!h\u0011wWW~nIp";
        objectArray[154] = "cX(#&71_l(\u001f\u020cZ\u000fgtxobZ(~ ";
        objectArray[155] = "ss\\<\u0013:#\u007f\u0013x.8{|\bjyo$ T\u0006O*c{\u001emM5j`";
        objectArray[156] = "Cxfyu\u001aDkd|\u0018\u0010Dg<et\"\u0016*b:\u0018NN\">dtI\u0019r&\u0002";
        objectArray[157] = "&hcI]tto'Bdm\u001f41I\bks5=OU";
        objectArray[158] = "\u001aH\roK\u0017HOIdr\u041f#\u0014_o\u001e\bO\u0015SiC";
        objectArray[159] = "\u001bEp\u000b\u000ew\u001e\u001a6OH\n\u00eey5N\u0015f\u001c\u0016a\u0016\u00190Py";
        objectArray[160] = "\u001f:0W\u000b\u0013\u001f=sXM~G{SU\u001a\u0011Bmc2N\u0019\u001fbi^INOz\u000f";
        objectArray[161] = "TV0\u000bn2B[*J\u0001?FN\b\u000fa=Q_SN19[\nh\u0006:)S\\S\t:n\u0014K?\u001d}!J2*\u0016=iS]=\u0017|\"+";
        objectArray[162] = "\u0006%\u001b=(\u000e\u00066Z!\u0014\u0006\n0\u000b\"x4]wWu-c\\+R'r\u000f[|\u0002?\u0014]\u0006p\f9r\u000e\u001c5\u000fE";
        objectArray[163] = "SGHg\u001d\u0011\rE\u0000;m\u000f\u0001W\u0011`\u0001=V\u0017L>PjU\u0015\u001au\u0006\u0005WT\u00106\u0001j";
        objectArray[164] = " `\t\u0017A\u001e?oRP \u0016<F\u0000\u001al\u00108cmPGN%c\u0001W\u0010\u001e=\u0005";
        objectArray[165] = "CWa\u0003=w\u0015\u001bg\u0005h\u000e\u001b\u001cG\u000bmb\u0017\u000b\u0003Wc7\u0018\u0001oP4g\u0000g";
        objectArray[166] = "}PZ~\f)*@F|[R+RC][49d^j[RtU\u000ejR3'U\u0004\u007f6c4\u0005X&\u000e6{\u000f\u0000\u0018";
        objectArray[167] = "+7\u0007\u0000<fb;\u001d\u0018&Wl1\u0013\u0003/\u0010|XF\u000ex0,`\u0013Arh\u0012a\u0018\u000e<)#(\u0014\u0014$3\u0012";
        objectArray[168] = "|\u0018`i(3o\u0017 {V(y\u0015dz\u00118\u0010@i-1h(\u0015&'iV|\u0018`i(3o\u0017 {V";
        objectArray[169] = "\u000e\u0011\u0001[FbL\n\u0017\\>1_\u001d\u000b'B2[{V\n\u0007?@\u001a\u0002\u0003O:>@\u0000_\\9RGW\u000fD_\u0005\u001c^\u0004X3\u0002K\u000e\u001c>nNA\u0000X\u0006;\u0001KXf";
        objectArray[170] = "^yfok}\rylz\u000fr\u000f~3qX#Q-l\u001d>lTti%k#^,";
        objectArray[171] = "Mgt-[t\u0013e<q+j\u001fw-*GXM0pr+6L0<4Tq\u000esu +";
        objectArray[172] = "U\u000bi/\u001c-QV\u007fB\u0014y\u0016mn&\u0006yjL\u007f:Ci\u000eT>.{";
        objectArray[173] = "\u0011|{\u0015\u0016\u0011\u0015.\"Kv\u0010\u0015q\u0018\u0017\u001aJ\u0016xz\u0003\fHJ\u0017~\u001dI\u0017\u001buj\u000bKKtqtN\u0014\u001a\u0016ebLHu";
        objectArray[174] = "2F%'\u000e'2F='d=$Y=FU0aT&'\u00019)Q";
        objectArray[175] = "\u0015ZT\u001eH$EV\u001bZu&\u001dU\u0000H\"qC\u0006]$L%\u0006A\\G\u000b\"\u0019D\u000e";
        objectArray[176] = "\u0006\u001fx\r4\u001fV\u00137I\t\u001d\u000e\u0010,[^JQMw70B\u0014M6Qd\u000bV\u0010&";
        objectArray[177] = "<7_\u0002\u001a\u0004n0\u001b\t#\u03b6\u00053\u0007\u0010H\u0000c#[\u0012A";
        objectArray[178] = "\u0019Q \u001a\u0005:\u000ePaQ}4\u001c]fJ\u00012\u001a0fJ\u0010?\t\\g\u0013\u001dd`";
        objectArray[179] = "\b06g\u00144Z7rl-\u026016w3_o]9{vQ";
        objectArray[180] = "\u000f\"}Lb)H%bI0JS\"{U=&au6\fkJ\u000fteYd%[,i\u000f(J\u000f\"iS7s\u000e*l\u000b&J\u000f!{U 4Mu?\f<J";
        objectArray[181] = "2\u000e3EC\u0017`\twNz\u027f\u000bSk\u0011\u0018\u0017gT<A\u0000";
        objectArray[182] = "BJkG=m\u0010M/L\u0004\u0114{\u00169Ghr\u0017\u00175A5";
        objectArray[183] = "Kr\n&FQ\u0019uN-\u007f\u0174r.X&\u0013N\u001e/T N";
        objectArray[184] = "\rEO\u0004GYQ\u0017\rPS(r;)|pl4EJ\u0005\u0004VE\u0019\u0018GPB";
        objectArray[185] = "\u0003rU\u0010+\u0019S~\u001aT\u0016\u001b\u000b}\u0001FALU.X*m\u001c\n.\n\u0012'\f\rp";
        objectArray[186] = "+\u0001kO\u001c\nyU4Q\u001bc\u018edkZ\u0013\u0007c\u0003<ND\u000exd";
        objectArray[187] = "\u0015)G\t\u0002&\u0011,\u0018\u00009\u007f\u0017:\u0017\u0004UMG|HS\u0006\u001a\u0015=\u0007YI`\u0016$\u0017\u00039$\u001bz\u0010\u001f_w\u0001?\u0013c";
        objectArray[188] = "\u0017\u0001=<\u001aV\n\u0007w<u\u0458l\u0007;<\u000e\u0000U\u001a=v\u000e";
        objectArray[189] = "\n\u001d\u000f\u0003,!X\u001aK\b\u0015\u05423\u0006Y\u0003y)A\u0005U\u000e%";
        objectArray[190] = "o\fE\u0012;-h\u001bFX\n=\u007f:\u001c\u0018v-\u0004L\u001eYh:hKI\tp\\";
        objectArray[191] = "\u000byZ=_0Y~\u001e6f\u02da2\"\u00062\u00023\u000bo\u001f2\nV\f~Y7\u001a0_d\u001c4f";
        objectArray[192] = "#*;M\n\u0010\"\">\u0015\u001b)t&8O\u000b~'wl\u0013g\u0010w)3F^\u0011\u007f,kW";
        objectArray[193] = "\u001d!`\u0017\n\u0000\u001d2!\u000b6\b\u00114p\bZ:Et+S6V\u001bqr\tZQL!jo";
        objectArray[194] = "\u0018\r\u007f[&xD_=\u000f2\tLM>\u000f<r!K;\u001e`tESz\nX2F\r!\u000045\u0011]9f";
        objectArray[195] = "f>\u007fF\t\u007ff>gFc_L\rOc/\u0004f>\u007fF\t\u007ff>gF";
        objectArray[196] = "+pB\u001f\u001e7yw\u0006\u0014'\u01d6\u0012t\u001a\rL3tdF\u000fE";
        objectArray[197] = "FW^\u0010?!\u0014P\u001a\u001b\u0006\u02dc\u007f\u000b\f\u0010j>\u0013\n\u0000\u00167";
        objectArray[198] = "Bx(K#3\u0010\u007fl@\u001a\u0094{|pYq7\u001dl,[x";
        objectArray[199] = "\u0019r\t+J[KuM s\u03f9 .[+\u001fDL/W-B";
        objectArray[200] = ">x@{r'9oC1C.2g\u0018\t<.-;\u0001m$o9\u0003";
        objectArray[201] = "\u000e\u001a4K)KZ\u0013|NWOR\nmL;}\u0000F0\u0017W@\\LvF8GONs+";
        objectArray[202] = "H{8\u007f/\u000f\u001a||t\u0016\u02c1q$a-{P\u0017vfip";
        objectArray[203] = "'\tx{r1sWfkl]_([W[\u001bU#\u00002u%n\u000elf+;~\u0010";
        objectArray[204] = "V)]E&WW%[\u0018_@\u00018pH3W\u0001\"0\u00128\u0002\u000e\"\\\u0015oR\u0016D\nD2W\u0015(\u000bH4\nl";
        objectArray[205] = ".ey2[R.v8.gZ\"pi-\u000bhv00ugA/kbt\u000bG)bnJ\\Xvno&[\u000f&v\t";
        objectArray[206] = "{IoJx\u0014|ZmO\u0015\u0015pG1]BK)\u0011j1\u007f\u0018+Q8^x\u000b)T";
        objectArray[207] = "|\u0010o\u0004>B.\u0017+\u000f\u0007\u023aEG S`\u001a}\u0012oY8";
        objectArray[208] = "G\u0012JS\u0017%\u0017\u001e\u0005\u0017*'O\u001d\u001e\u0005}p\u0011JFi\u0015%\u0017\u0010\n\u0012K'_L";
        objectArray[209] = "\u001bT-4FFN\nt!\u001e,L\u000e{>J{\u001cV)c&\u0015\u0019Tx:L@G\rmb";
        objectArray[210] = "g#+\u0007+43{'Qg[3a4\u0002q ^g1\u0013-&:\u007fp\u0007\u0015`9!+\rygnq3k";
        objectArray[211] = "\u001a\t\bX.\u0012PB\nKI\u02d2kK\n\u000f6\u001aT\bKO5k\u0019XO\u000b.\u000e\u0004\u0000Y\u0006IP\f\u0000TQ%W[PL7x\u001bQ^\b\u000f-T[\u00066IrUT@Z]5\u001a\n9";
        objectArray[212] = ";u\u0006l'\u0017(zF~Y\u00131`!{=\u000f:\u001cNbc\u0015i$\u001b-iMW";
        objectArray[213] = "*\u0016I\u001d\u0016Ft\u0014\u0001AfXx\u0006\u0010\u001a\nj)GHD[=.\u001dI\u001f\u0000Q)J\u0019\u0007f";
        objectArray[214] = "$\u0015*A\u001f\u0018%\u0019,\u001cf\u000fs\u0004\u0019L\u001d\u0015t\u0019#L\u001a\u0005\u001eA&W\u001b\u000f$\u001f:H\f\r\u001eB*@\n\rrC&FWt";
        objectArray[215] = "H)\u0007!l[O:\u0005$\u0001QO6]=mc\u0019s\u0000e=4\u0013&\u0004:\u007fUG/L?\u0001\u000fEs_<m\b\u0012#GZ";
        objectArray[216] = "5Bt\u0003\"r5Q5\u001f\u001ez9Wd\u001crHm\u0017?@\u001e&l\u001b<\u0014!e7\u0015|\u0012\u001e$3\u0012f\u001dr#dB~{";
        objectArray[217] = "R\n6\u001dFH\f\b~A6V\u0000\u001ao\u001aZdS_6@6\b\n_m\u001bZ\u000f]\u000fu}";
        objectArray[218] = "e6\u0006\u0003t05:IGI2m9RU\u001ee3i\u000b9$?m3]]1=i,";
        objectArray[219] = "\u0018V6X3A\u0018Uv\u0010W\u0578t\u0010!\u00195E\u0018\u0017vI-#";
        objectArray[220] = "e3,\u000e=g3\u007f*\bh\u001e\u001b]\u0003;[Y\u0006G\u0002a=.>lw\u0018kb8j\"";
        objectArray[221] = "8\u00165u\u0001\u0013nZ3sTjGk\u000bZu0\u0001\u001fgxWSxI+~Q\u0006";
        objectArray[222] = "\u0001M\u001dak\u000fD\u0003\\p\"0W\u001c\u0010AtA8@\u001c8~\u000e\u0000\u0015S2&0";
        objectArray[223] = "\u00004Kk\u001b&\u0000(\u001cpr2\u0015(aa\u0003\u0016\u001f8O\fC-B3\u001c4\u0016bHk\"";
        objectArray[224] = "{\u0000i))\u00029Vm~8lnfj-!\u0012<W#!;\n&fj-!\u0012<W#!;\n&f";
        objectArray[225] = "*\u0004\u0015k_^}\u0010BbD9i\f\u0011nUE~\u001b0nC]\u007fa\u0001wV\u0001n\u0005\u00196B9*\u000e\u000eqP\bc\u0002\u0014iJ9*\u0006E1MBq^\u0001nD9-\u0000BhR_~\u001a\u0007k.";
        objectArray[226] = "w`M~\u000b\n)b\u0005\"{\u0014%p\u0014y\u0017&u2K%{Hs7\u001a~\u0011\u001d-n\u000f&{\u001b+6\u000fs\u0014\u001c84\n\u001eE\u0010tk\bx\u0016\n1ht";
        objectArray[227] = "\u0010Q^\tU\u0004BV\u001a\u0002l\u0566)\f\u0006]\u000e\u0004E\u000bQ\r\u0016b";
        objectArray[228] = "86\u000fWG\u0014f4G\u000b7\u0001f7R[`T6f\n7X\u000070\r\u000b\\\u0005h9";
        objectArray[229] = "|>n+L\u000b.9* u\u0128Ec6\u007f\u0017\u000b)da/\u000f";
        objectArray[230] = "5bt\u0001\rUk`<]}Kgr-\u0006\u0011y46q^}Di46\f\u0012Cz63a";
        objectArray[231] = "`D<7\u001e\u000bb[5,l\u000e`U!1;Y0\u0000y]\r\tq@y0\r\u001a0\\";
        objectArray[232] = "\"ov{<`|m>'L~p\u007f/| L <t*L\"qgpu!br<\"'Le&=pb qar.\u001b";
        objectArray[233] = "\u0002,iWJ`P+-\\s\u0209;p;W\u001f\u007fWq7QB";
        objectArray[234] = "|5\u0006y88.2Br\u0001\u04d7Eh^-c8)o\t}{^";
        objectArray[235] = "\u0019\u0007O&hL\u0010\u0003\u0019!\u001a\u0012\u0016lI\"*M@\u0000\u0019.e\t";
        objectArray[236] = "d-P8jo86La\u000bca<V4\\=:a\u0002X:a91L9nhq4";
        objectArray[237] = "6\u0011|xe*:J`k\u001e;=\u000bI\u0016x8o\u0015wtl.mI\u0018";
        Object[] objectArray2 = objectArray;
        objectArray[238] = "p\u0018QSKW|CM@0R{\u0002pZLHq\u00185[\\\u0016t\u0011WOJ\u0014(~SQ\u000fKy\u001cGG\r\u0017\u0016\u0018Y\u0002RFt\fO\u0000\u000e)(\u001f\tZLO{\u0005LY0";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoTotem.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoTotem.j[n] = clazz = Class.forName(k[n]);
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
        Field field = AutoTotem.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoTotem.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoTotem.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoTotem.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoTotem.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoTotem.o(clazz3, string2, clazz2)) != null) {
                    AutoTotem.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoTotem.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoTotem.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoTotem.D(92289092098801L, 0L);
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
        Method method = AutoTotem.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoTotem.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoTotem.C(l, l2);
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
                clazz3 = AutoTotem.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoTotem.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoTotem.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoTotem.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoTotem.D(92289092098801L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoTotem.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoTotem.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoTotem.D(92289092098801L, 0L);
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
            if (c == 't' || c == 'T' || c == 'j' || c == 'm') {
                field = AutoTotem.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoTotem.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'l' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoTotem.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoTotem" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTotem.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoTotem.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoTotem.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

