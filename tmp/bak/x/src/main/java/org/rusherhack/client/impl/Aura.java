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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1934;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.rusherhack.client.B;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinLivingEntity;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.Rusherhack$77;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.FieldRegistryImpl;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$201;
import org.rusherhack.client.impl.Rusherhack$216;
import org.rusherhack.client.impl.Rusherhack$234;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.Criticals;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.client.impl.invoke34;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Aura
extends ToggleableModule {
    private final BooleanSetting field71;
    private final BooleanSetting string123;
    private final BooleanSetting field521;
    private class_1297 invoke70;
    private final BooleanSetting invoke19;
    private final EnumSetting<Rusherhack$216> field158;
    private final BooleanSetting method41;
    private final BooleanSetting string11;
    private final Timer field19;
    private final NumberSetting<Integer> field598;
    private final NumberSetting<Float> field477;
    private final EnumSetting<Rusherhack$201> string25;
    private final NumberSetting<Float> string69;
    public static Aura field410;
    private final BooleanSetting field503;
    private final BooleanSetting field602;
    private final NullSettingImpl field513;
    private final EnumSetting<Rusherhack$234> field432;
    private final NumberSetting<Float> field392;
    private final BooleanSetting method25;
    private final BooleanSetting field228;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    public Aura() {
        super(RusherhackImpl31.p("NM}Y"), "Automatically attack entities nearby", ModuleCategory.COMBAT);
        block5: {
            Setting[] settingArray;
            Aura module_03EAC8;
            long l;
            block4: {
                l = a ^ 0x1D51356444ECL;
                long unused0 = 0x11931EDF95EED029L ^ l;
                long unused1 = 0x20BFA7D900E16FEEL ^ l;
                Aura module_03EAC82 = this;
                long unused2 = 0x6CC62BBF0B2D640FL ^ l;
                this.string69 = new NumberSetting<Float>(RusherhackImpl31.p("<enc:5406ce9f>"), Float.valueOf(3.0f), Float.valueOf(0.0f), Float.valueOf(6.0f));
                Aura module_03EAC83 = this;
                long unused3 = 0x127BAA9F8B9B735AL ^ l;
                module_03EAC82.invoke19 = new BooleanSetting("HitDelay", 5 >> 2);
                Aura module_03EAC84 = this;
                long unused4 = 0x5415DE97A7718BF5L ^ l;
                this.field432 = new EnumSetting<Rusherhack$234>(RusherhackImpl31.p("<enc:997a59f>"), Rusherhack$234.MULTIPLIER);
                Aura module_03EAC85 = this;
                long unused5 = 0x3F5291850BF82BB8L ^ l;
                this.field477 = new NumberSetting<Float>("Multiplier", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(1.0f)).incremental(0.1).setVisibility(() -> {
                    long l = a ^ 0x6E8D2288B213L;
                    return ((Rusherhack$234)((Object)((Object)this.field432.getValue()))).equals((Object)Rusherhack$234.MULTIPLIER);
                });
                Aura module_03EAC86 = this;
                long unused6 = 0x636B0EBB21BA2BA5L ^ l;
                this.field598 = new NumberSetting<Integer>(RusherhackImpl31.p("<enc:40c0937f>"), 3 >> 1, 3 ^ 3, (int)20).setVisibility(() -> {
                    long l = a ^ 0x2722DB598A1DL;
                    return ((Rusherhack$234)((Object)((Object)this.field432.getValue()))).equals((Object)Rusherhack$234.TICK);
                });
                Aura module_03EAC87 = this;
                Aura module_03EAC88 = this;
                Aura module_03EAC89 = this;
                long unused7 = 0x30D8A8033A14BCE4L ^ l;
                long unused8 = 0x424C0E97D631FF3AL ^ l;
                module_03EAC89.field503 = new BooleanSetting("TPS Sync", RusherhackImpl31.p("<enc:157e14f2>"), 5 >> 3);
                Aura module_03EAC810 = this;
                long unused9 = 0x4DC2B705ED1C4A44L ^ l;
                long unused10 = 0x3AD53631A9B7982AL ^ l;
                module_03EAC88.method41 = new BooleanSetting("AutoBlock", RusherhackImpl31.p("<enc:7589cfc4>"), (3 & 5) != 0);
                Aura module_03EAC811 = this;
                long unused11 = 0x88F35C4B14B426AL ^ l;
                long unused12 = 0xD225010A4624313L ^ l;
                module_03EAC810.field71 = new BooleanSetting("KeepSprint", RusherhackImpl31.p("<enc:3e5a40e7>"), (4 ^ 5) != 0);
                Aura module_03EAC812 = this;
                long unused13 = 0x313A2C114E564C52L ^ l;
                long unused14 = 0x3BDFDC29554FB5AAL ^ l;
                module_03EAC88.string123 = new BooleanSetting("WeaponCheck", RusherhackImpl31.p("<enc:3c9788c>"), (2 & 5) != 0);
                Aura module_03EAC813 = this;
                long unused15 = 0x26F8479F4258D847L ^ l;
                module_03EAC88.field521 = new BooleanSetting("Rotate", (4 ^ 5) != 0);
                Aura module_03EAC814 = this;
                long unused16 = 0x1DFF75AC2E9F4EA9L ^ l;
                module_03EAC88.field392 = new NumberSetting<Float>(RusherhackImpl31.p("<enc:4c2ff77>"), Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
                Aura module_03EAC815 = this;
                long unused17 = 0x79A21CBEE7669407L ^ l;
                long unused18 = 0x5C828E6B28EB9840L ^ l;
                module_03EAC88.field158 = new EnumSetting<Rusherhack$216>("Timing", RusherhackImpl31.p("<enc:5fac8f7e>"), Rusherhack$216.VANILLA);
                Aura module_03EAC816 = this;
                long unused19 = 0x3B66A27CD68F5F6FL ^ l;
                module_03EAC88.field602 = new BooleanSetting("ArmorStands", 3 >> 2);
                Aura module_03EAC817 = this;
                module_03EAC88.field513 = new Rusherhack$77(this).field425((4 ^ 5) != 0, 3 >> 2).field115((2 ^ 3) != 0);
                Aura module_03EAC818 = this;
                long unused20 = 0x3F6B53C6C0822DCBL ^ l;
                module_03EAC88.string25 = new EnumSetting<Rusherhack$201>(RusherhackImpl31.p("<enc:42d060f1>"), Rusherhack$201.ANGLE);
                Aura module_03EAC819 = this;
                long unused21 = 0x26FC5EFCDBEE6A14L ^ l;
                module_03EAC88.string11 = new BooleanSetting("PauseWhileEating", (4 ^ 5) != 0);
                Aura module_03EAC820 = this;
                long unused22 = 0x7C86FB8F3E6763B8L ^ l;
                module_03EAC88.method25 = new BooleanSetting(RusherhackImpl31.p("<enc:595f803>"), 3 >> 1);
                Aura module_03EAC821 = this;
                long unused23 = 0x362A67220A02C4BDL ^ l;
                module_03EAC88.field228 = new BooleanSetting(ElementBase.$("PauseBaritone"), (3 ^ 3) != 0);
                Aura module_03EAC822 = this;
                module_03EAC87.field19 = new Timer();
                Aura.e("C", (Object)module_03EAC87, null, (long)-7062544268052800518L, (long)l);
                field410 = module_03EAC87;
                long unused24 = 0x4E3728F6D980CEFCL ^ l;
                Aura module_03EAC823 = this;
                ((FieldRegistryImpl)((Object)Aura.e("\u00fd", (Object)field479.field381, (long)-7075970234596927279L, (long)l))).registerField(module_03EAC823, RusherhackImpl31.p(">#8%/6"), (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)module_03EAC823::string87)))));
                int[] nArray = AutoTotem.field156();
                Setting[] settingArray2 = new Setting[4];
                settingArray2[2 & 5] = this.field432;
                settingArray2[4 ^ 5] = this.field477;
                settingArray2[2] = this.field598;
                settingArray2[3] = this.field503;
                Aura.e("\u00fd", (Object)this.invoke19, (Object)settingArray2, (long)-7062129925180034345L, (long)l);
                Setting[] settingArray3 = new Setting[2];
                settingArray3[5 >> 3] = this.field392;
                settingArray3[3 & 5] = this.field158;
                Aura.e("\u00fd", (Object)this.field521, (Object)settingArray3, (long)-7062129925180034345L, (long)l);
                Setting[] settingArray4 = new Setting[2];
                settingArray4[3 >> 2] = this.field602;
                settingArray4[5 >> 2] = this.string25;
                Aura.e("\u00fd", (Object)this.field513, (Object)settingArray4, (long)-7062129925180034345L, (long)l);
                int[] nArray2 = nArray;
                try {
                    try {
                        module_03EAC8 = this;
                        Setting[] settingArray5 = new Setting[9];
                        settingArray5[5 >> 3] = this.string69;
                        settingArray5[2 ^ 3] = this.invoke19;
                        settingArray5[2] = this.method41;
                        settingArray5[3] = this.field71;
                        settingArray5[4] = this.string123;
                        settingArray5[5] = this.field521;
                        settingArray5[6] = this.field513;
                        settingArray5[7] = this.string11;
                        settingArray = settingArray5;
                        settingArray5[8] = this.method25;
                        if (nArray2 != null) break block4;
                        Aura.e("\u00fd", (Object)module_03EAC8, (Object)settingArray, (long)-7064309811538446962L, (long)l);
                        if (!field479.field173) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Aura.a(class_1512);
                    }
                    module_03EAC8 = this;
                    Setting[] settingArray6 = new Setting[3 >> 1];
                    settingArray = settingArray6;
                    settingArray6[2 & 5] = this.field228;
                }
                catch (class_151 class_1513) {
                    throw Aura.a(class_1513);
                }
            }
            Aura.e("\u00fd", (Object)module_03EAC8, (Object)settingArray, (long)-7064309811538446962L, (long)l);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public class_1297 string87() {
        long l = a ^ 0x5A5899C82C85L;
        int[] nArray = AutoTotem.field156();
        try {
            Aura module_03EAC8;
            try {
                module_03EAC8 = this;
                if (nArray != null) return module_03EAC8.invoke70;
                if (!module_03EAC8.isToggled()) return null;
            }
            catch (class_151 class_1512) {
                throw Aura.a(class_1512);
            }
            module_03EAC8 = this;
            return module_03EAC8.invoke70;
        }
        catch (class_151 class_1513) {
            throw Aura.a(class_1513);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.POST, priority=-100)
    private void string119(EventPlayerUpdate object) {
        class_310 class_3102;
        long l;
        block35: {
            Object object2;
            block34: {
                int[] nArray;
                block33: {
                    block32: {
                        block29: {
                            Object t;
                            block31: {
                                block30: {
                                    Object object3;
                                    block27: {
                                        l = a ^ 0x64E1A396442BL;
                                        nArray = AutoTotem.field156();
                                        Aura module_03EAC8 = object4;
                                        Object object4 = object;
                                        object = module_03EAC8;
                                        try {
                                            try {
                                                object3 = object;
                                                if (nArray != null) break block27;
                                                if (Aura.e("g", (Object)object3, (long)-7116895943457252547L, (long)l) == null) {
                                                    return;
                                                }
                                            }
                                            catch (class_151 class_1512) {
                                                throw Aura.a(class_1512);
                                            }
                                        }
                                        catch (class_151 class_1513) {
                                            throw Aura.a(class_1513);
                                        }
                                        object3 = object;
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    object2 = ((Aura)object3).invoke32();
                                                    if (nArray != null) break block29;
                                                    if (!object2) break block30;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw Aura.a(class_1514);
                                                }
                                                t = ((Aura)object).field158.getValue();
                                                if (nArray != null) break block31;
                                            }
                                            catch (class_151 class_1515) {
                                                throw Aura.a(class_1515);
                                            }
                                            if (t != Rusherhack$216.SEQUENTIAL) break block30;
                                        }
                                        catch (class_151 class_1516) {
                                            throw Aura.a(class_1516);
                                        }
                                        Object object5 = object;
                                        Aura.e("\u00fd", (Object)object5, (Object)Aura.e("g", (Object)object5, (long)-7116895943457252547L, (long)l), (long)-7118376239582714152L, (long)l);
                                    }
                                    catch (class_151 class_1517) {
                                        throw Aura.a(class_1517);
                                    }
                                }
                                t = ((Aura)object).method41.getValue();
                            }
                            object2 = (Boolean)t;
                        }
                        try {
                            try {
                                if (nArray != null) break block32;
                                if (!object2) return;
                            }
                            catch (class_151 class_1518) {
                                throw Aura.a(class_1518);
                            }
                            object2 = Aura.e("\u00fd", (Object)Aura.e("\u00fd", (Object)Aura.e("g", (Object)Globals.mc, (long)-7130088060747752187L, (long)l), (long)-7117371080192060140L, (long)l), (Object)Aura.e("x", (long)-7119521878253623791L, (long)l), (long)-7129567896195765346L, (long)l);
                        }
                        catch (class_151 class_1519) {
                            throw Aura.a(class_1519);
                        }
                    }
                    try {
                        try {
                            if (nArray != null) break block33;
                            if (!object2) return;
                        }
                        catch (class_151 class_15110) {
                            throw Aura.a(class_15110);
                        }
                        object2 = Aura.e("\u00fd", (Object)Aura.e("g", (Object)Globals.mc, (long)-7130088060747752187L, (long)l), (long)-7129456455059261523L, (long)l);
                    }
                    catch (class_151 class_15111) {
                        throw Aura.a(class_15111);
                    }
                }
                try {
                    try {
                        try {
                            if (nArray != null) break block34;
                            if (object2) return;
                        }
                        catch (class_151 class_15112) {
                            throw Aura.a(class_15112);
                        }
                        class_3102 = Globals.mc;
                        if (nArray != null) break block35;
                    }
                    catch (class_151 class_15113) {
                        throw Aura.a(class_15113);
                    }
                    object2 = Aura.e("\u00fd", (Object)Aura.e("\u00fd", (Object)Aura.e("g", (Object)class_3102, (long)-7130088060747752187L, (long)l), (long)-7118098789443292304L, (long)l), (Object)Aura.e("\u00fd", (Object)Aura.e("g", (Object)Globals.mc, (long)-7130088060747752187L, (long)l), (long)-7117371080192060140L, (long)l), (long)-7117716379608560775L, (long)l);
                }
                catch (class_151 class_15114) {
                    throw Aura.a(class_15114);
                }
            }
            if (object2) return;
            class_3102 = Globals.mc;
        }
        Aura.e("\u00fd", (Object)class_3102.field_1761, (Object)Aura.e("g", (Object)Globals.mc, (long)-7130088060747752187L, (long)l), (Object)((Object)class_1268.field_5810), (long)-7131349320429463255L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe(priority=-1)
    private void string123(EventUpdate object) {
        Object object2;
        long l;
        block69: {
            Object object3;
            block68: {
                boolean bl;
                int[] nArray;
                block66: {
                    block67: {
                        CallSite callSite;
                        block64: {
                            block65: {
                                boolean bl2;
                                block63: {
                                    boolean bl3;
                                    boolean bl4;
                                    block60: {
                                        block62: {
                                            Object object4;
                                            block57: {
                                                block59: {
                                                    class_310 class_3102;
                                                    Object object5;
                                                    block55: {
                                                        block56: {
                                                            block54: {
                                                                int n;
                                                                block52: {
                                                                    block53: {
                                                                        l = a ^ 0x5AA7A5272A43L;
                                                                        nArray = AutoTotem.field156();
                                                                        Aura module_03EAC8 = object5;
                                                                        object5 = object;
                                                                        object = module_03EAC8;
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        n = ((Boolean)((Aura)object).method25.getValue()).booleanValue();
                                                                                        if (nArray != null) break block52;
                                                                                        if (n != 0) {
                                                                                        }
                                                                                        break block53;
                                                                                    }
                                                                                    catch (class_151 class_1512) {
                                                                                        throw Aura.a(class_1512);
                                                                                    }
                                                                                    double d = (double)Aura.e("\u00fd", (Object)Aura.e("g", (Object)Globals.mc, (long)-908345135126727827L, (long)l), (long)-912955853248146524L, (long)l) - 0.0;
                                                                                    n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                                                                    if (nArray != null) break block52;
                                                                                }
                                                                                catch (class_151 class_1513) {
                                                                                    throw Aura.a(class_1513);
                                                                                }
                                                                                if (n <= 0) {
                                                                                }
                                                                                break block53;
                                                                            }
                                                                            catch (class_151 class_1514) {
                                                                                throw Aura.a(class_1514);
                                                                            }
                                                                            ((ToggleableModule)object).toggle();
                                                                            return;
                                                                        }
                                                                        catch (class_151 class_1515) {
                                                                            throw Aura.a(class_1515);
                                                                        }
                                                                    }
                                                                    try {
                                                                        class_3102 = Globals.mc;
                                                                        if (nArray != null) break block54;
                                                                        n = Aura.e("\u00fd", (Object)Aura.e("g", (Object)class_3102, (long)-908345135126727827L, (long)l), (long)-913557788081699431L, (long)l);
                                                                    }
                                                                    catch (class_151 class_1516) {
                                                                        throw Aura.a(class_1516);
                                                                    }
                                                                }
                                                                if (n != 0) return;
                                                                class_3102 = Globals.mc;
                                                            }
                                                            try {
                                                                try {
                                                                    if (nArray != null) break block55;
                                                                    if (class_3102.field_1761.method_2920() != class_1934.field_9219) break block56;
                                                                    return;
                                                                }
                                                                catch (class_151 class_1517) {
                                                                    throw Aura.a(class_1517);
                                                                }
                                                            }
                                                            catch (class_151 class_1518) {
                                                                throw Aura.a(class_1518);
                                                            }
                                                        }
                                                        class_3102 = Globals.mc;
                                                    }
                                                    object5 = Aura.e("\u00fd", (Object)Aura.e("g", (Object)class_3102, (long)-908345135126727827L, (long)l), (long)-906726639103396122L, (long)l);
                                                    try {
                                                        block58: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        object4 = (Boolean)((Aura)object).string123.getValue();
                                                                        if (nArray != null) break block57;
                                                                        if (!object4) break block58;
                                                                    }
                                                                    catch (class_151 class_1519) {
                                                                        throw Aura.a(class_1519);
                                                                    }
                                                                    object4 = Aura.e("n", (Object)object5, (long)-908088391007259146L, (long)l);
                                                                    if (nArray != null) break block57;
                                                                }
                                                                catch (class_151 class_15110) {
                                                                    throw Aura.a(class_15110);
                                                                }
                                                                if (!object4) break block59;
                                                            }
                                                            catch (class_151 class_15111) {
                                                                throw Aura.a(class_15111);
                                                            }
                                                        }
                                                        object4 = true;
                                                        break block57;
                                                    }
                                                    catch (class_151 class_15112) {
                                                        throw Aura.a(class_15112);
                                                    }
                                                }
                                                object4 = 0;
                                            }
                                            bl4 = object4;
                                            try {
                                                block61: {
                                                    try {
                                                        try {
                                                            try {
                                                                bl3 = (Boolean)((Aura)object).string11.getValue();
                                                                if (nArray != null) break block60;
                                                                if (bl3) {
                                                                }
                                                                break block61;
                                                            }
                                                            catch (class_151 class_15113) {
                                                                throw Aura.a(class_15113);
                                                            }
                                                            bl3 = AutoEat.field70.invoke133();
                                                            if (nArray != null) break block60;
                                                        }
                                                        catch (class_151 class_15114) {
                                                            throw Aura.a(class_15114);
                                                        }
                                                        if (bl3) break block62;
                                                    }
                                                    catch (class_151 class_15115) {
                                                        throw Aura.a(class_15115);
                                                    }
                                                }
                                                bl3 = true;
                                                break block60;
                                            }
                                            catch (class_151 class_15116) {
                                                throw Aura.a(class_15116);
                                            }
                                        }
                                        bl3 = false;
                                    }
                                    boolean bl5 = bl3;
                                    try {
                                        bl2 = bl4;
                                        if (nArray != null) break block63;
                                        if (!bl2) return;
                                    }
                                    catch (class_151 class_15117) {
                                        throw Aura.a(class_15117);
                                    }
                                    bl2 = bl5;
                                }
                                if (!bl2) {
                                    return;
                                }
                                try {
                                    Object object6 = object;
                                    Aura.e("C", (Object)object6, (class_1297)((Object)Aura.e("\u00fd", (Object)object6, (long)-912746828422796047L, (long)l)), (long)-913233885322627755L, (long)l);
                                    callSite = Aura.e("g", (Object)object6, (long)-913233885322627755L, (long)l);
                                    if (nArray != null) break block64;
                                    if (callSite != null) break block65;
                                    return;
                                }
                                catch (class_151 class_15118) {
                                    throw Aura.a(class_15118);
                                }
                            }
                            callSite = ((Aura)object).field521.getValue();
                        }
                        try {
                            try {
                                bl = (Boolean)((Object)callSite);
                                if (nArray != null) break block66;
                                if (bl) {
                                }
                                break block67;
                            }
                            catch (class_151 class_15119) {
                                throw Aura.a(class_15119);
                            }
                            Object object7 = object;
                            Aura.e("\u00fd", (Object)RusherHackAPI.getRotationManager(), (Object)Aura.e("g", (Object)object7, (long)-913233885322627755L, (long)l), (float)((Float)((Aura)object7).field392.getValue()).floatValue(), (long)-909311184189796037L, (long)l);
                        }
                        catch (class_151 class_15120) {
                            throw Aura.a(class_15120);
                        }
                    }
                    try {
                        object3 = object;
                        if (nArray != null) break block68;
                        bl = ((Aura)object3).invoke32();
                    }
                    catch (class_151 class_15121) {
                        throw Aura.a(class_15121);
                    }
                }
                try {
                    try {
                        if (!bl) return;
                        object2 = object;
                        if (nArray == null) {
                        }
                        break block69;
                    }
                    catch (class_151 class_15122) {
                        throw Aura.a(class_15122);
                    }
                    object3 = ((Aura)object2).field158.getValue();
                }
                catch (class_151 class_15123) {
                    throw Aura.a(class_15123);
                }
            }
            try {
                if (object3 != Rusherhack$216.VANILLA) return;
                object2 = object;
            }
            catch (class_151 class_15124) {
                throw Aura.a(class_15124);
            }
        }
        Aura.e("\u00fd", (Object)object2, (Object)Aura.e("g", (Object)object2, (long)-913233885322627755L, (long)l), (long)-910205685677553488L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String getMetadata() {
        long l = a ^ 0x7AC3C41EF96BL;
        int[] nArray = AutoTotem.field156();
        try {
            class_1297 class_12972;
            try {
                class_12972 = this.invoke70;
                if (nArray != null) return class_12972.method_5477().getString();
                if (class_12972 == null) return "";
            }
            catch (class_151 class_1512) {
                throw Aura.a(class_1512);
            }
            class_12972 = this.invoke70;
            return class_12972.method_5477().getString();
        }
        catch (class_151 class_1513) {
            throw Aura.a(class_1513);
        }
    }

    private boolean invoke32() {
        boolean bl;
        block37: {
            block38: {
                int[] nArray;
                block33: {
                    float f;
                    int n;
                    Aura module_03EAC8;
                    block34: {
                        float f2;
                        block35: {
                            block36: {
                                float f3;
                                block32: {
                                    block31: {
                                        int n2;
                                        block29: {
                                            block30: {
                                                block27: {
                                                    block28: {
                                                        long l = a ^ 0x5FC76194BE9DL;
                                                        nArray = AutoTotem.field156();
                                                        module_03EAC8 = this;
                                                        try {
                                                            try {
                                                                n2 = Criticals.field473.field573();
                                                                if (nArray != null) break block27;
                                                                if (n2 != 0) {
                                                                }
                                                                break block28;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw Aura.a(class_1512);
                                                            }
                                                            return 5 >> 3;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw Aura.a(class_1513);
                                                        }
                                                    }
                                                    n2 = ((Boolean)module_03EAC8.invoke19.getValue()).booleanValue();
                                                }
                                                try {
                                                    try {
                                                        if (nArray != null) break block29;
                                                        if (n2 == 0) {
                                                        }
                                                        break block30;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw Aura.a(class_1514);
                                                    }
                                                    return 3 >> 1;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw Aura.a(class_1515);
                                                }
                                            }
                                            n2 = ((IMixinLivingEntity)((Object)Globals.mc.field_1724)).getAttackStrengthTicker();
                                        }
                                        n = n2;
                                        try {
                                            if (!((Boolean)module_03EAC8.field503.getValue()).booleanValue()) break block31;
                                            f3 = ServerStateImpl.field482.getTPS() / 20.0f;
                                            break block32;
                                        }
                                        catch (class_151 class_1516) {
                                            throw Aura.a(class_1516);
                                        }
                                    }
                                    f3 = 1.0f;
                                }
                                f = f3;
                                try {
                                    try {
                                        try {
                                            try {
                                                bl = ((Rusherhack$234)((Object)module_03EAC8.field432.getValue())).equals((Object)Rusherhack$234.TICK);
                                                if (nArray != null) break block33;
                                                if (bl) {
                                                }
                                                break block34;
                                            }
                                            catch (class_151 class_1517) {
                                                throw Aura.a(class_1517);
                                            }
                                            float f2 = (float)n - (float)((Integer)module_03EAC8.field598.getValue()).intValue() * f;
                                            f2 = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                                            if (nArray != null) break block35;
                                        }
                                        catch (class_151 class_1518) {
                                            throw Aura.a(class_1518);
                                        }
                                        if (f2 >= 0) {
                                        }
                                        break block36;
                                    }
                                    catch (class_151 class_1519) {
                                        throw Aura.a(class_1519);
                                    }
                                    return (4 ^ 5) != 0;
                                }
                                catch (class_151 class_15110) {
                                    throw Aura.a(class_15110);
                                }
                            }
                            f2 = 0.0f;
                        }
                        return (boolean)f2;
                    }
                    float f5 = Math.max(0.0f, (float)n / Globals.mc.field_1724.method_7279()) * f - ((Float)module_03EAC8.field477.getValue()).floatValue();
                    bl = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
                }
                try {
                    try {
                        if (nArray != null) break block37;
                        if (bl >= false) {
                        }
                        break block38;
                    }
                    catch (class_151 class_15111) {
                        throw Aura.a(class_15111);
                    }
                    return 5 >> 2;
                }
                catch (class_151 class_15112) {
                    throw Aura.a(class_15112);
                }
            }
            bl = false;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    private class_1297 field295() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    private void string95(class_1297 class_12972) {
        Aura module_03EAC8;
        block17: {
            Aura module_03EAC82;
            block18: {
                boolean bl;
                int[] nArray;
                block15: {
                    block16: {
                        long l = a ^ 0x4B6A67A01905L;
                        nArray = AutoTotem.field156();
                        module_03EAC82 = this;
                        try {
                            try {
                                try {
                                    bl = (Boolean)module_03EAC82.field521.getValue();
                                    if (nArray != null) break block15;
                                    if (bl) {
                                    }
                                    break block16;
                                }
                                catch (class_151 class_1512) {
                                    throw Aura.a(class_1512);
                                }
                                bl = RusherHackAPI.getRotationManager().isLookingAt(class_12972);
                                if (nArray != null) break block15;
                            }
                            catch (class_151 class_1513) {
                                throw Aura.a(class_1513);
                            }
                            if (bl) break block16;
                        }
                        catch (class_151 class_1514) {
                            throw Aura.a(class_1514);
                        }
                        return;
                    }
                    bl = Globals.mc.field_1724.method_5624();
                }
                boolean bl2 = bl;
                try {
                    try {
                        try {
                            Globals.mc.field_1761.method_2918(Globals.mc.field_1724, (class_1657)class_12972);
                            Globals.mc.field_1724.method_6104(class_1268.field_5808);
                            module_03EAC8 = module_03EAC82;
                            if (nArray != null) break block17;
                            if (((Boolean)module_03EAC8.field71.getValue()).booleanValue()) {
                            }
                            break block18;
                        }
                        catch (class_151 class_1515) {
                            throw Aura.a(class_1515);
                        }
                        if (!Criticals.field473.string61()) {
                        }
                        break block18;
                    }
                    catch (class_151 class_1516) {
                        throw Aura.a(class_1516);
                    }
                    Globals.mc.field_1724.method_5728(bl2);
                }
                catch (class_151 class_1517) {
                    throw Aura.a(class_1517);
                }
            }
            module_03EAC8 = module_03EAC82;
        }
        module_03EAC8.field19.reset();
    }

    @Subscribe
    private void field396(EventBaritoneControl object) {
        block8: {
            Object object2;
            block7: {
                long l = a ^ 0x513DEBFAC158L;
                int[] nArray = AutoTotem.field156();
                Aura module_03EAC8 = object3;
                Object object3 = object;
                object = module_03EAC8;
                try {
                    try {
                        object2 = object;
                        if (nArray != null) break block7;
                        if (!((Boolean)((Aura)object2).field228.getValue()).booleanValue()) break block8;
                    }
                    catch (class_151 class_1512) {
                        throw Aura.a(class_1512);
                    }
                    object2 = object;
                }
                catch (class_151 class_1513) {
                    throw Aura.a(class_1513);
                }
            }
            try {
                if (((Aura)object2).invoke70 != null) {
                    ((EventCancellable)object3).setCancelled(5 >> 2);
                }
            }
            catch (class_151 class_1514) {
                throw Aura.a(class_1514);
            }
        }
    }

    @Override
    public void onDisable() {
        long l = a ^ 0x5D7FD1D41F59L;
        this.invoke70 = null;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4405;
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
                throw new RuntimeException("org/rusherhack/client/impl/Aura", exception);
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
            Aura.c[n2] = Aura.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Aura.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Aura" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1D2F;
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
                throw new RuntimeException("org/rusherhack/client/impl/Aura", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Aura.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Aura.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Aura" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 19;
            case 1 -> 49;
            case 2 -> 10;
            case 3 -> 20;
            case 4 -> 14;
            case 5 -> 62;
            case 6 -> 40;
            case 7 -> 55;
            case 8 -> 8;
            case 9 -> 63;
            case 10 -> 44;
            case 11 -> 33;
            case 12 -> 1;
            case 13 -> 16;
            case 14 -> 26;
            case 15 -> 3;
            case 16 -> 31;
            case 17 -> 54;
            case 18 -> 56;
            case 19 -> 30;
            case 20 -> 7;
            case 21 -> 18;
            case 22 -> 17;
            case 23 -> 36;
            case 24 -> 23;
            case 25 -> 21;
            case 26 -> 22;
            case 27 -> 38;
            case 28 -> 29;
            case 29 -> 34;
            case 30 -> 2;
            case 31 -> 12;
            case 32 -> 53;
            case 33 -> 42;
            case 34 -> 43;
            case 35 -> 52;
            case 36 -> 4;
            case 37 -> 57;
            case 38 -> 0;
            case 39 -> 48;
            case 40 -> 32;
            case 41 -> 24;
            case 42 -> 58;
            case 43 -> 9;
            case 44 -> 37;
            case 45 -> 61;
            case 46 -> 47;
            case 47 -> 41;
            case 48 -> 11;
            case 49 -> 50;
            case 50 -> 6;
            case 51 -> 13;
            case 52 -> 59;
            case 53 -> 28;
            case 54 -> 45;
            case 55 -> 15;
            case 56 -> 5;
            case 57 -> 60;
            case 58 -> 46;
            case 59 -> 39;
            case 60 -> 27;
            case 61 -> 35;
            case 62 -> 51;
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
        Aura.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "j%]\u000f\u000e\u001ev?_S\u0014\nf<\u0014B\u0013\u0019`yID\b\u001fl9]\u000f/\u000eq#SO\u001b";
        objectArray[1] = "\u0000ZJm\u000f^\u000bU[\"nP\u0000^_x";
        objectArray[2] = "\u0002@ZbI\u0005\tOK-%\u0006\u0007MIb\t";
        objectArray[3] = Boolean.TYPE;
        Aura.k[3] = "java/lang/Boolean";
        objectArray[4] = "\u007f(\u001a9I\u000ec2\u0018eS\u001as1StW\u0012u4\t9R\u0016`6S\u01e7";
        objectArray[5] = "9l;\u007fx\u00119l,#t\u001e#',=t\u000b$V~d$";
        objectArray[6] = "8A\u0003\u0002\u000eP$[\u0001^\u0014D4XJO\u0010L2]\u0010\u0002\u0015H'_J\u0181";
        objectArray[7] = "\bX";
        objectArray[8] = "[\u0007|2e\u0018G\u001d~n\u007f\fW\u001e5\u007fx\u001fQ[~jr\u0003@[oeg\b\u001a0myy\u0019w\u0014u\u007fr\u0001X\u0014ypr";
        objectArray[9] = Void.TYPE;
        Aura.k[9] = "java/lang/Void";
        objectArray[10] = "\u0011@\u0016UO;\u0011@\u0001\tC4\u000b\u000b\u0001\u0017C!\fzSI\u001be";
        objectArray[11] = "[o/\u001d7?Gu-A-+WvfP*8Q3;V1>]s/\u001d\u0007%[q-R+\u0019Qi<Z+-";
        objectArray[12] = "\t\u0002rA\u000e'\t\u0002e\u001d\u0002(\u0013Ie\u0003\u0002=\u001487XZx";
        objectArray[13] = "1\u0000\u0017hr*1\u0000\u00004~%+K\u0000*~0,:Rq&z";
        objectArray[14] = "\\LF\u0019\f7\\LQE\u00008F\u0007Q[\u0000-Av\u0003\u0005Wf";
        objectArray[15] = "\n\u0018Oi\u001dR\n\u0018X5\u0011]\u0010SX+\u0011H\u0017\"\fsF";
        objectArray[16] = "G,\"!?\"G,5}3-]g5c38Z\u0016e>b";
        objectArray[17] = "\u001f\fub'k\u0003\u0016w>=\u007f\u0013\u0015</9w\u0015\u0010fb<s\u0000\u0012<\u04a3";
        objectArray[18] = "f7oh?Af7x43N||x*3[{\r-ud";
        objectArray[19] = "}\u0004.N,Y}\u00049\u0012 VgO9\f C`>kVt\u0007";
        objectArray[20] = "=$Cec-=$T9o\"'oT'o7 \u001e\u0006y8}";
        objectArray[21] = ")\u0000gl\u001b )\u0000p0\u0017/3Kp.\u0017:4:\"uO{";
        objectArray[22] = "\"j.ax]>p,=bI.sg,eZ(6:*~\\$v.aOF8u\u001a*~\\$v.";
        objectArray[23] = "3%OSA\u000b3%X\u000fM\u0004)nX\u0011M\u0011.\u001f\nE\u001cP";
        objectArray[24] = "4GpRR<(]r\u000eH(8^9\u001fL >[cRA92\u001bP\u0010O+:Yd";
        objectArray[25] = "-\u001b;8rD\u0004\"'\"p\u0018\u001e67!;\t\u0019%1df\u000f\u0002#=$rD%2 >|\u0004\u0011l";
        objectArray[26] = "\u0000r\u000f)L\u000e\u000b}\u001ef+\f\u001ev\u001e-\u0010";
        objectArray[27] = Integer.TYPE;
        Aura.k[27] = "java/lang/Integer";
        objectArray[28] = "KO\u001evw/WU\u001c*m;GVW;i3AS\rvd*M\u0013\u001f=d.QO\u001cvh5@H\u0015=+\u0017KY\f4`\u0019EI\u001c?j(]";
        objectArray[29] = "_~\u0006\u0014\u007fxCd\u0004HelSgOYadUb\u0015\u0014d`@`O\u03b2";
        objectArray[30] = "oVEoi+dYT \u00143w^]i";
        objectArray[31] = "$\u001c%(gR8\u0006't}F(\u0005leyN.\u00006(tW\"@$ctS>\u001c'(xH/\u001b.c;j$\n7jp";
        objectArray[32] = "}HU i~TqI:k\"NeY9 3Iv_|}5RpS<i~uaN&g>A?";
        objectArray[33] = "0\nbb)\u007f,\u0010`>3k<\u0013+/4x:Vv)/~6\u0016bb\u0015\u007f2\u001a`>\bo+\fl\"<";
        objectArray[34] = "\u0016+I`<F\n1K<&R\u001a2\u0000-\"Z\u001c7Z`'^\t5\u0000\u0249";
        objectArray[35] = "Y\u0001\u00138f\u0016E\u001b\u0011d|\u0002U\u0018Zux\nS\u001d\u00008\u044b";
        objectArray[36] = ";pk\u0002 3'ji^:'7i\"O>/1lx\u0002;+$n\"\u0184";
        objectArray[37] = "Sa\u0015\u000f\u0018WO{\u0017S\u0002C_x\\B\u0006KY}\u0006\u000f\u0003OL\u007f\\\u047e";
        objectArray[38] = "}s\u000eVk'ai\f\nq3qjG\u001bu;wo\u001dVx\"{/\u001a\u0001j&wlG1_;wm\r*|5{r\u001d\n`vSb\n\u001dj!}s";
        objectArray[39] = "#|uL\u000b\u0005(sd\u0003c\u0005&|w";
        objectArray[40] = Float.TYPE;
        Aura.k[40] = "java/lang/Float";
        objectArray[41] = "\u0002u:c\u007fq\u001eo8?ee\u000els.am\bi)cdi\u001dks\u0460";
        objectArray[42] = Double.TYPE;
        Aura.k[42] = "java/lang/Double";
        objectArray[43] = "\u001b\u000fWD\u0001*\u0005\u0007M\u000bI*\u001f\rUL@1_,NJC:\u0010\u0000rP_/\u001d\u0007DW";
        objectArray[44] = "`\u0017\\Bns|\r^\u001etgl\u000e\u0015\u000fpoj\u000bOB}vfKN\u00052Cc\u0000V\trrM\u0004H\t";
        objectArray[45] = "\u0017J\u0016x\u0010\u0007\u0017J\u0001$\u001c\b\r\u0001\u0001:\u001c\u001d\npPcK_";
        objectArray[46] = "Xz\u000f,!LXz\u0018p-CB1\u0018n-VE@J;\u007f\u0011";
        objectArray[47] = "@l%'Q\u0004\\v'{K\u0010LuljO\u0018Jp6'B\u0001F07}J\u001d\\0\u000b}F\u001czj+eP";
        objectArray[48] = "v'\u0003Ut\u0007j=\u0001\tn\u0013z>J\u0018j\u001b|;\u0010Ug\u0002p{6\u000eu\u001a|',\u001ae\u0019X\u0005-";
        objectArray[49] = "F{\u0001ha`Za\u00034{tJbH%\u007f|Lg\u0012hre@'\u0015?`aLdH\u000fAz]h\u0012/|{dh\b'tp[";
        objectArray[50] = "\u001dz\u0018E\u0014V\u0001`\u001a\u0019\u000eB\u0011cQ\b\nJ\u0017f\u000bE\u000fN\u0002dQ\u0273";
        objectArray[51] = "8:A7j\u001c$ Ckp\b4#\bzt\u00002&R7y\u0019>f@|y\u001d\":C7u\u00063=J|6=8/Au}\b5$CTw\r\"$C";
        objectArray[52] = "?UBusr#O@)if3L\u000b8mn5IQuhj K\u000b\u044e";
        objectArray[53] = "\\b[#]x@xY\u007fGlP{\u0012n@\u007fV>IyFa@>hdBhA";
        objectArray[54] = "2Mi\u000b|).WkWf=>T Fb58Qz\u000bo,4\u0011oFm9.LaW}r8QzLz%svCLv53sgSg2:z`Qg($";
        objectArray[55] = "&5(\u001f\u007f3:/*Ce'*,aRa/,);\u001fl6 i<H~2,*ax^#;1*C^2(3*";
        objectArray[56] = "ZMHW{SQBY\u0018\u0018^DD";
        objectArray[57] = "T\u0010\u0014\u0006\u0003aH\n\u0016Z\u0019uX\t]K\u001d}^\f\u0007\u0006\u0018yK\u000e]\u0217";
        objectArray[58] = "ej\u001c\\\u0001dej\u000b\u0000\rk\u007f!\u000b\u001e\r~xPYA\\4";
        objectArray[59] = "jVp}\u0013!vLr!\t5fO90\r=`Jc}\u0000$l\nb'\b8v\n@<\u00138aqc:\r'";
        objectArray[60] = "v-\u0005|\u00014h%\u001f3c(o8";
        objectArray[61] = "]\u001740\u0006\u0018A\r6l\u001c\fQ\u000e}}\u0018\u0004W\u000b'0\u0015\u001d[K g\u0007\u0019W\b}W&\b^\u0004'w\u001b\u0003\u007f\u0004=\u007f\u0013\b@";
        objectArray[62] = "T\\%8w{T\\2d{tN\u00172z{aIfc%\"";
        objectArray[63] = "c9c\u0012 nc9tN,ayrtP,t~\u0003%\b~";
        objectArray[64] = "{3#~+\u0014e;91L\u0015t 4kj\u0013";
        objectArray[65] = "0\u0014a\u001d\u0005},\u000ecA\u001fi<\r(P\u001ba:\br\u001d\u0431";
        objectArray[66] = "\u0005\u0015\bQ\\Y\u0019\u000f\n\rFM\t\fA\u001cBE\u000f\t\u001bQl";
        objectArray[67] = "Qfhvn]\\ms\u007f\u0001C\fzi}mq^71&\u0001\u0017\u000b9ujj@Yhc\u001a;AQl`k<]\u0002a\t";
        objectArray[68] = "p3d\u001d!Avq%&*Aq\u0016!L\u0018@a1=@,V\u001d(mY.Sx,,D>-#-5J~Ha<0^C";
        objectArray[69] = "->H&J\\{{A/A qoZ-_LC<\u001ev\u0002 o<\u00195W\u001et;L48";
        objectArray[70] = ">ioJ:2ml0QU\u0006\u001bL\u001dr\tM>ioJ:2ml0Q";
        objectArray[71] = "\u000b_qI6]\u0012S3\f\u0007Bh^}\u0011zK\u0014AdIy:\u000bMj\u000bvF\u0014T2\b\u0007";
        objectArray[72] = "TB\u00166\u001eWC\u0004\u000b1~OPD\t5\u0012}\u0003\u0000Vc~\u001bW\u0007\u0015\"\u0015L\u0005V\u0003R";
        objectArray[73] = "\u001aE\u0006)01\r\u0003\u001b.P)\u001eC\u0019*<\u001bL\u0004CpPv\u0014\u000f\u0013$!q\b\\\u001eM";
        objectArray[74] = "\u0007\rOo]?\u0005\u0016E'9iY\u0015FpPe`\u001bF`T\u0003\u0004\u0015\u0012wPr\u0003\tAz9";
        objectArray[75] = "?N<ReGaJ1\u0006\u0003\u0490\u0004H2\u000eyX<H.\u0006a";
        objectArray[76] = "5aqw7mq3u|E\u018c\taa)8(1drr:\u0016";
        objectArray[77] = "\u0001x:4\u0003=\u0016>'3c%\u0005~%7\u000f\u0017V;}lc)Xp%2\u001f9\u0005>'P] \u0001nx5\u001f1\u0004zE";
        objectArray[78] = "$H\u001a,\u000f\u000fzL\u0017xi\u02dd\u001fO\u0017(\u0015\ro\u0000\u0019i\u000f";
        objectArray[79] = "n+wk\u001d\u0002=j$z\u001a2\u021d\u0013's\u0011X>b oBUW";
        objectArray[80] = "\"1:C#\n5w'DC\u0012&7%@/ vt\u007f\u0017CM,{/N2J0(\"'}\u0017\"'xB?\u0006'3E";
        objectArray[81] = "\u000e >x\n\u0010\u0019f#\u007fj\b\n&!{\u0006:Zd{ jW\u0000j+u\u001bP\u001c9&\u001c";
        objectArray[82] = "5\u0006+\u001a\u007fO\"@6\u001d\u001fW1\u00004\u0019sebDoD\u001fIbC,\u0011!Re\u0016-~";
        objectArray[83] = "S\u0000K]@`\u0005G\u001e\u0000=\u020f4\u0001\u0012WW4E\u0006\u000e\u0004Z]";
        objectArray[84] = "'-\u0002aC,%6\b)'nw6\u0012~`~\u001eh\b#Myoo\u0014p@\u0010'-\u0002aC,%6\b)'";
        objectArray[85] = "_\"K9g\u001e\u0001&Fm\u0001\u0202d%F=}\u001c\u0014jH|gs";
        objectArray[86] = "`\u0014*C.2pIdAL hI<O\u001bs9\u001ch#%~{D:_5#5F";
        objectArray[87] = "`D;8\u0011?~\u0013cm|\"`D|0\u0019.`So9|?aHb;\u00188tQw]\u001a(;Jk!\u0004\u007fc\u001f\u0006";
        objectArray[88] = "b./A{a!?!\u0017\u0011~w-<\u001d|\u0002.\":\u0015,gl3?\u0001\u0011";
        objectArray[89] = "\fp\u0004v%{Z5\r\u007f.\u0007P!\u0016}0kbrR#h\u0007NrUe89Uu\u0000dW";
        objectArray[90] = "{\r\rV\u0004Y%\t\u0000\u0002b\u0295@R\u001aU\u0007Y<LM\rR";
        objectArray[91] = "~\u0002m\u001d=g`U5HP`u\u0015\u000e\u0019+zr\b4\u0019,j\u0018\u0014n\u0018.p)P1@l\u001b~\u0002m\u001d=g`U5HP";
        objectArray[92] = "8=\u0018\u0016`wf9\u0015B\u0006\u0485\u0003;\u0016J|h;;\nBd";
        objectArray[93] = "\u0012_l[&L\u000b\u0004y\u0005[\u03e1u[t\u001b`T\u0010B/\u000e>";
        objectArray[94] = "pT>\u001a?r.P3NY\u052fK\u000b)\u0019<r7\u0015~Ai";
        objectArray[95] = "\u007f(63Wv0o/6o6\u0001p;*\u0012k}o\"r\u0011\u001abc,0\u001ef}zt3o";
        objectArray[96] = "r!l\u0017W3egq\u00107+v's\u0014[\u0019$a,B75%dk\u001c\t.\"1js";
        objectArray[97] = "),K81\u001df\"\n\"^\bz!\u0011#2:*aN{^\u0013|%\u001d+$\u0006s3@D";
        objectArray[98] = "jBQec\u00184F\\1\u0005\u0470Q\u0015JcuK1\u001c\u0013!f";
        objectArray[99] = "0\u001c_4/Lc\u001e\u0004$w'fL\u0018\u0007-[h]\u0005'0'0\u001c\u0003u$_7]\u0015#p'";
        objectArray[100] = "75!\u0004\u001b\u0011wc!G\u0016*hh3@x\u00137k$Q\u0001\u0015`d#<";
        objectArray[101] = "3Duhe_e\u0003 5\u0018\fTA:hd\r$\u000e4)~bn\u0018{8q\u0013i\u0004(5\u0018";
        objectArray[102] = "\u007fGMu6B!C@!P\u0426DAC)*]|A_!2";
        objectArray[103] = "|=w\rr,jj+\u0004M$u4u\u001a13b\u0000y\u001d1?~4oa(og6j\u0004,.z&\u0014_-7tfq\u001d<2`[";
        objectArray[104] = "-q\rD\u001crdoH\u001c#c0pmA_e!mP@fe;eXKY\f,4FE@7`2K@#";
        objectArray[105] = "A\u0019,h0aAR%6ZsN\u0006'j\r-\u0015V~\u00067y\u0015W&e0'\u0017[";
        objectArray[106] = "pK\u001a$\u0002~0\u001d\u001ag\u000fE)\u0012\u0003Z\f55{B{Q/ \nEg\u0002\"I";
        objectArray[107] = "Y\u0019\u001bq\u001fO\u0007\u001d\u0016%y\u03febF\fr\u001cO\u001eX[*I";
        objectArray[108] = "F\u0001%\u0005\u001f\u0007\u0018\u0005(Qy\u026c}\u0007+Y\u0003\u0018E\u00077Q\u001b";
        objectArray[109] = "nif\u00188*k=cYkP-<b\u0004+Pi1p\u0005j5+ u\u0011W";
        objectArray[110] = "{1O\u001c\u0002\tp.N]x\u0004y.GD\u0003i9j@G\u0015\u0010?=O@xSgcDI\tT{0I ";
        objectArray[111] = "gv\fn4\u0011xaN5V\u0005tuL3\u0011\u0015\u001dj\u000fa.\u0014#q\b4/{gv\fn4\u0011xaN5V";
        objectArray[112] = "w2JQ\u0015t!u\u001f\fh\u0445\u00103\u0013[\u0002 a4\u000f\b\u000fI*nD\u0001\u00018-r\u0017\fh.+7N\u0016Uxlb\u0013k";
        objectArray[113] = "4V3\u0016^g(\u000b#Yb\u0113F\u0019r\u0015\u001d*7\u0005/\u0005R";
        objectArray[114] = "[M\rL`z\u0005I\u0000\u0018\u0006\u048e`K\u0003\u0010|eXK\u001f\u0018d";
        objectArray[115] = "Q\u0015?S}a\u0018\u000bz\u000bBpL\u0014_\\&v]\tbW\u0007vG\u0001j\\8\u001f\u0018ViC{aM\u0018n_s\u001f";
        objectArray[116] = "\ror}\u000e;\u000b1e9LGQ=n\u0002Ey\u000b,q<^~^-\u001ey\u0000xL; b\u0007-MTe<\u0001?[j~;T>4";
        objectArray[117] = "%dC=Q)%'Wbn/#aLb\u0002\u001dt,\u0016=n5.&\u0014:\u0003q3$Q\u0005";
        objectArray[118] = "A|HD\tn\u001fxE\u0010o\u01a9z\u007fSJ\u0005j\u000bxO\u0019\b\u0003";
        objectArray[119] = "6V5\u0016j\u001duG;@\u0000\u001f?f.Ao\u001a)VI\u0014gN.S8\u0013{\u001d#:";
        objectArray[120] = "|q\f\t/\u001d\"u\u0001]I\u0263Gw\u0002U3\u0002\u007fw\u001e]+";
        objectArray[121] = "X\u001cU?77\u0006\u0018XkQ\u0455c\u001bX;-5\u0013TVz7Z]E@ml?\u001fTEyQ";
        objectArray[122] = "De^]A\u0003\u001aaS\t'\u0156\u007fcP\u0001]\u001cGcL\tE";
        objectArray[123] = "`F\u001535j=\u0001\u0011(y\n6\u0012\u0006\u001e;v0\u0014\u0019\f;p4\u0019\u0015+'V8\u0014\u0019:=\n8\u0003\u0016>%6)\u001e\u0003fG";
        objectArray[124] = "v>85\u000b*eg79j>~`.3-.\u0017e/2\u0003\"+t2'[@v>85\u000b*eg79j";
        objectArray[125] = "\u001a\u0001'\u007f=$\rG:x]<\u001e\u00078|1\u000eL@e$]i\u0013\u001a4t&d\u0018\u0001=\u001b";
        objectArray[126] = "wc\u0016}s,q!WF~-fCG\"l-\u001a$\u0017(v-c\"@'q@";
        objectArray[127] = "G^_\u000bddO\u0006\u0018\rt\u001a\u0011\tX7^A~\u001f\u001aT~u@\u0004\u001d\u0001\u007f\u001a";
        objectArray[128] = "\"rdpP\u0006&#a~0\u000f)!}rgXwr \u001e[\u0018't&}[[3+";
        objectArray[129] = "usa%D\u0007u0uz{\u0001svnz\u00173$;7,{\ben~x\u0003\u0006q`h\u001d\u0012Tljla\u0002\t\"h\u000epC\u0018.psq\u0004\u0018\"\n";
        objectArray[130] = "FOb7-l]Nl0L[d0N\n\bL-\u001d6#5dD\u00067-2";
        objectArray[131] = "0hFLZi7)P\u001a\u000e\u0011h)L\t\\mn/!J\u0005s16\u001a\nSsr;!";
        objectArray[132] = "MeI\u0015\u0016\u0002\u000eiQM\u007fI\u001dhp\u001c\u0019Y\u001dp_\u0018\u00132Js\u000b\u001f\u0016CMoX\u0012\u007f\f\u0010}WH\u001aN\u0001xCu";
        objectArray[133] = "/C!\u0005)JcE,\u0000J\f&\u00179\u001a'+9\u00079\u001a+\u00168{n\u0017p\r1\u000b!\u00191\u0017^\u0000nY2\u001e`\u001bi\f3q`\u001b9\nw\u0014\"\n<\u001eJ";
        objectArray[134] = "\u0019K^*T\u0014\r\u0018^:.\u001c\u001a\u0016_3G\u001f`\u001bB9G\u0019\\\n_,\u001f{";
        objectArray[135] = "\t\nk\u001eC\nW\u000efJ%\u01602\feB_\u0015\n\fyJG";
        objectArray[136] = "\u007fp>5U@!t3a3\u0482D.y5\tPyx>`T";
        objectArray[137] = "u\\\u0003.\u0013wl\u0007\u0016pn\u018e\u0012G\u001az\u0001k}D\u0002\u007f\u0017\u0012";
        objectArray[138] = "\u000bvn\by.Urc\\\u001f\u00fe0v*In,Js~L/\u007f";
        objectArray[139] = "l|wD}1|!9F\u001f#d!aHHp5u=$v}w,gXf 9.";
        objectArray[140] = "~b\u001e\u001c\u0004\u001a f\u0013Hb\u0425E=\t\u001f\u0007\u001a9#^GR";
        objectArray[141] = "V\u0007\u000bJri\u001a\u0001\u0006O\u00113\\{\u001dNr3AP3U\u0011lV\u0005\u0006Fa#XD\u001c)+5\u0017U\u0013X,)DXz";
        objectArray[142] = "tr1CP3*v<\u00176\u056bOt?\u001fL,wt#\u0017T";
        objectArray[143] = "\u001dxJP+iC|G\u0004M\u0199&/QV=:F&\b\u0014.";
        objectArray[144] = "<#\"!@;#4`z\"?\"#vm|8\"9r\u0011Yoy<p/Bh,=\u001f";
        objectArray[145] = "d|eO\u0002Od?q\u0010=Ibyj\u0010Q{543G=@taz\u0012EN`olw\u0003]5ye\u0007LStc\nI]Ec8o\u000bL@w\u0005";
        objectArray[146] = "D>\u0001g>\u001fQ1\u0017:Q\nW)\"w+\u0004\\:yh!\u0002G$\u0005w8ZDU";
        objectArray[147] = "<\u001eg+:\u00108Ob%Z\u00197M~)\rNi\u001a&E3\r)Dz8$K4C";
        objectArray[148] = "()E^*{{h\u0016O-K\u051d\u0011\u0015F&!x`\u0012Zu,\u0011";
        objectArray[149] = "C\u0006<W3E\u0016H;K;;\u001bC\u001dCg^\u000b83UmF\u000bD,L5Ez\u00027\u0015`R\u000b\u0005+Fm;";
        objectArray[150] = "E0 kt\u001a\u0001-\".K\u0019[=\u007f?\u001cF\u0000i*S4\u0017\u0001h$>p\n\u0003-";
        objectArray[151] = "VM'\u007f?\u0003PR:mZ\u0012Rp0t7\u001evX4h=\u0015)\u00047/&\u0003BSe~0s\u0013Rmz3\u0002\u0014N>wZ";
        objectArray[152] = "N5\t\u0018R\t]l\u0006\u00143\u0002Is<\u001aW\u001eB\u000f\u0003\u000f_\nM3\u0012\u0012JR/";
        objectArray[153] = "\u000fey01KM#}jr(\u045d^&i.JO=d/*\u0010\f";
        objectArray[154] = "$\fua\u0011Qs^$wa_x\u001a*z\rm._w\"]:x\u0002p!\u0004Y\u007f\\r-a\u0000rV t\u0010\u0007n\u0005-\u001d";
        objectArray[155] = "+MiB,U%YgTIH*JmU%zz\n2\rIS,Na]3F#X<2";
        objectArray[156] = "0\n\u0018dA,'L\u0005c!44\f\u0007gM\u0006gI^=!k>@\riPl\"\u0013\u0000\u0000";
        objectArray[157] = "\u0006:\taTTX>\u000452\u0163=m\u0012gB\u0007]dK%Q";
        objectArray[158] = "U^\u0010i($I\u0003\u0000&\u0014\u050e'Y\u000b&~<V^\u0017usU";
        objectArray[159] = "5\r$XT}n\u0005oE\u0004\f\u02a2d-\u001a\u001cv}\u0018z\u001c[hhd.BTfe\u0015)^\u0007k\f\u001f*\u001a\u001cc2\u0004-O\u001d\f";
        objectArray[160] = " \u001di4S94Ni$)\u001f\u001fcM\u0006)/hLv1F;;Lf";
        objectArray[161] = "C_!\u0019`\t@G$\u000f\u0019\u001cVR/\re\u000bAs/\u001b}\n;\u0004w\u0018~\u000bB\u0002 \u0017yfXM)\u000bh\u001aGTq\b\u0019\u001f]^0Hw\bPY#v'\u0006RQs\u0013e\u0017WEN";
        objectArray[162] = "W8^_[?\t<S\u000b=\u03b1l:\u001b\u001d\u00034\u0001d\u001f\u0010W";
        objectArray[163] = "\u0015<8+\u001aqC{mvg\u0111r=a!\r%\u0003:}r\u0000L\u0015<8+\u001aqC{mvg";
        objectArray[164] = "dU9\u0001(\u001doJ8@R!^|\u001b=)\u001f~\u000b\"]\"\u0000\u007fJ";
        objectArray[165] = "\u0004 S~O\u0002XtO>NfXrI%S\nj&\r}\tf\u0004 M?E\u001aS&\n!Pf";
        objectArray[166] = "\u000bD\u0006\u0006T(\u0010E\b\u00015\u001a-$62s\u001d!4/\u007f^x\r\u0004\n\u0016Ey\u0003\u0003";
        objectArray[167] = "\u0002 !{\u0006sV~~|\u0000\u001a\u0195\u0011/vDfTa`x\u0005|;j/8\u0006u\u0005q(m\u0007\u001a";
        objectArray[168] = "`\u007f[U \bk`Z\u0014Z-FYf(\u0002,ZP`i!\nz!@\t*\u0015{`";
        objectArray[169] = "MBT\u000bs<\u0002L\u0015\u0011\u001c)\u001eO\u000e\u0010p\u001bN\u0003TF\u001cuLUU\fx)\u0018I\u0015\r\u001c";
        objectArray[170] = "35={9\u0019$s |Y\u000173\"x53dw~ YU0p>o2\u0002b!(\u001f";
        objectArray[171] = "UZvd;\u0015L\u0001c:F\u01cb2\u0003jo,\u0019C\u0004v<!";
        objectArray[172] = "tyeK5#'86Z2\u0013\u0410A6\fclqqeM0}v";
        objectArray[173] = "VR{Mo \bVv\u0019\t$mPxIg}W\u0015uKuMV\u0014=\u001d9w\u0013\u0019?\u000f\t";
        objectArray[174] = "/1 Ybt\"0:^Z+$\u000f*\r' /h.\\\".";
        Object[] objectArray2 = objectArray;
        objectArray[175] = "K\u0012\u000f^\u001bj\u0015\u0016\u0002\n}\u0106p\u0014\u0001\u0002\u0007uH\u0014\u001d\n\u001f";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Aura.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Aura.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Aura.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Aura.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Aura.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Aura.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Aura.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Aura.o(clazz3, string2, clazz2)) != null) {
                    Aura.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Aura.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Aura.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Aura.D(105609662356553L, 0L);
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
        Method method = Aura.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Aura.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Aura.C(l, l2);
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
                clazz3 = Aura.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Aura.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Aura.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Aura.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Aura.D(105609662356553L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Aura.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Aura.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Aura.D(105609662356553L, 0L);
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
            if (c == 'g' || c == 'C' || c == 'x' || c == '\u00f3') {
                field = Aura.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Aura.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Aura.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Aura" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Aura.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Aura.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Aura.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

