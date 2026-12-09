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
import net.minecraft.class_10185;
import net.minecraft.class_1041;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2692;
import net.minecraft.class_2708;
import net.minecraft.class_2793;
import net.minecraft.class_2824;
import net.minecraft.class_2833;
import net.minecraft.class_2836;
import net.minecraft.class_2851;
import net.minecraft.class_3675;
import net.minecraft.class_3928;
import net.minecraft.class_4587;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundPlayerInputPacket;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$296;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.field134;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class BoatFly
extends ToggleableModule {
    private final BooleanSetting field72;
    private final NumberSetting<Float> field199;
    private final BooleanSetting field521;
    private long field139;
    private final NumberSetting<Integer> field292;
    private final NumberSetting<Float> field462;
    private final Timer invoke38;
    private final NumberSetting<Float> method43;
    private final NumberSetting<Float> invoke54;
    private final NumberSetting<Integer> field188;
    private final Timer field127;
    public final BooleanSetting field494;
    private final NumberSetting<Integer> string113;
    private final Timer field206;
    private int string109;
    private int field490;
    private final BooleanSetting field354;
    private final NumberSetting<Float> field44;
    private final EnumSetting<Rusherhack$296> field588;
    public static BoatFly field235;
    private boolean field496;
    private final BooleanSetting invoke35;
    private final NumberSetting<Integer> field540;
    private boolean field411;
    private final Timer field289;
    private final BooleanSetting field39;
    private int field218;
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

    @Override
    public void onDisable() {
    }

    @Subscribe
    private void field559(EventPlayerUpdate object) {
        block5: {
            long l = a ^ 0x470F9E3A60DFL;
            BoatFly module_7C0FA7 = object2;
            Object object2 = object;
            object = module_7C0FA7;
            object2 = Globals.mc.field_1724.method_49694();
            try {
                try {
                    if (((Boolean)((BoatFly)object).field39.getValue()).booleanValue() && object2 != null) {
                    }
                    break block5;
                }
                catch (class_151 class_1512) {
                    throw BoatFly.a(class_1512);
                }
                Globals.mc.field_1724.field_3944.method_52787(new class_2836((3 & 4) != 0, (2 & 5) != 0));
                Globals.mc.field_1724.field_3944.method_52787(new class_2833(((class_1297)object2).method_73189(), ((class_1297)object2).method_36454(), ((class_1297)object2).method_36455(), ((class_1297)object2).method_24828()));
                Globals.mc.field_1724.field_3944.method_52787(class_2824.method_34207((class_1297)object2, (5 >> 3) != 0, (class_1268)((Object)((class_1297)((Object)class_1268.field_5810)))));
                int n = ((BoatFly)object).field218;
                ((BoatFly)object).field218 = n + (3 & 5);
                Globals.mc.field_1724.field_3944.method_52787(new class_2793(n));
            }
            catch (class_151 class_1513) {
                throw BoatFly.a(class_1513);
            }
        }
    }

    @Subscribe
    private void string137(EventPacket$Send object) {
        block35: {
            boolean bl;
            Object object2;
            Setting[] settingArray;
            long l;
            block36: {
                block34: {
                    block30: {
                        block31: {
                            block33: {
                                Object object3;
                                block32: {
                                    l = a ^ 0x53778A4FD153L;
                                    settingArray = field134.field22();
                                    BoatFly module_7C0FA7 = object2;
                                    object2 = object;
                                    object = module_7C0FA7;
                                    try {
                                        if (BoatFly.e("\u00d6", (Object)BoatFly.e("\u00fa", (Object)Globals.mc, (long)6018760220128652490L, (long)l), (long)6033002457530663934L, (long)l) == null) {
                                            return;
                                        }
                                    }
                                    catch (class_151 class_1512) {
                                        throw (Throwable)BoatFly.e("\u00c7", (Object)class_1512, (long)6034671017569237034L, (long)l);
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    bl = ((EventPacket)object2).getPacket() instanceof class_2836;
                                                    if (settingArray == null) break block30;
                                                    if (!bl) break block31;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw (Throwable)BoatFly.e("\u00c7", (Object)class_1513, (long)6034671017569237034L, (long)l);
                                                }
                                                object3 = BoatFly.e("\u00fa", (Object)object, (long)6018953811575693192L, (long)l);
                                                if (settingArray == null) break block32;
                                            }
                                            catch (class_151 class_1514) {
                                                throw (Throwable)BoatFly.e("\u00c7", (Object)class_1514, (long)6034671017569237034L, (long)l);
                                            }
                                            if (object3 <= 0) {
                                            }
                                            break block33;
                                        }
                                        catch (class_151 class_1515) {
                                            throw (Throwable)BoatFly.e("\u00c7", (Object)class_1515, (long)6034671017569237034L, (long)l);
                                        }
                                        object3 = (Boolean)((Setting)((Object)BoatFly.e("\u00fa", (Object)object, (long)6016838789296865188L, (long)l))).getValue();
                                    }
                                    catch (class_151 class_1516) {
                                        throw (Throwable)BoatFly.e("\u00c7", (Object)class_1516, (long)6034671017569237034L, (long)l);
                                    }
                                }
                                try {
                                    if (object3 == null) {
                                        ((EventCancellable)object2).setCancelled((5 >> 2) != 0);
                                    }
                                }
                                catch (class_151 class_1517) {
                                    throw (Throwable)BoatFly.e("\u00c7", (Object)class_1517, (long)6034671017569237034L, (long)l);
                                }
                            }
                            return;
                        }
                        bl = (Boolean)((Setting)((Object)BoatFly.e("\u00fa", (Object)object, (long)6032735986060864586L, (long)l))).getValue();
                    }
                    try {
                        try {
                            if (settingArray == null) break block34;
                            if (bl) {
                            }
                            break block35;
                        }
                        catch (class_151 class_1518) {
                            throw (Throwable)BoatFly.e("\u00c7", (Object)class_1518, (long)6034671017569237034L, (long)l);
                        }
                        bl = class_3675.method_15987(Globals.mc.method_22683(), (int)((class_1041)((Object)342)));
                    }
                    catch (class_151 class_1519) {
                        throw (Throwable)BoatFly.e("\u00c7", (Object)class_1519, (long)6034671017569237034L, (long)l);
                    }
                }
                try {
                    try {
                        if (settingArray == null) break block36;
                        if (!bl) {
                        }
                        break block35;
                    }
                    catch (class_151 class_15110) {
                        throw (Throwable)BoatFly.e("\u00c7", (Object)class_15110, (long)6034671017569237034L, (long)l);
                    }
                    bl = class_3675.method_15987(Globals.mc.method_22683(), (int)((class_1041)((Object)346)));
                }
                catch (class_151 class_15111) {
                    throw (Throwable)BoatFly.e("\u00c7", (Object)class_15111, (long)6034671017569237034L, (long)l);
                }
            }
            if (!bl) {
                Object object4;
                block37: {
                    object4 = object2 = ((EventPacket)object2).getPacket();
                    try {
                        try {
                            if (settingArray == null) break block37;
                            if (!(object4 instanceof class_2851)) break block35;
                        }
                        catch (class_151 class_15112) {
                            throw (Throwable)BoatFly.e("\u00c7", (Object)class_15112, (long)6034671017569237034L, (long)l);
                        }
                        object4 = object2;
                    }
                    catch (class_151 class_15113) {
                        throw (Throwable)BoatFly.e("\u00c7", (Object)class_15113, (long)6034671017569237034L, (long)l);
                    }
                }
                class_2851 class_28512 = (class_2851)object4;
                object2 = class_28512.comp_3139();
                ((IMixinServerboundPlayerInputPacket)((Object)class_28512)).setInput(new InputBuilder((class_10185)object2).shift((3 ^ 3) != 0).build());
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void field362(class_4587 class_45872) {
        block5: {
            float f;
            BoatFly module_7C0FA7;
            block4: {
                long l = a ^ 0xE637105B4A4L;
                Setting[] settingArray = ElytraFly.field22();
                BoatFly module_7C0FA72 = this;
                try {
                    try {
                        module_7C0FA7 = module_7C0FA72;
                        if (settingArray == null) break block4;
                        if (!module_7C0FA7.field496) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw BoatFly.a(class_1512);
                    }
                    module_7C0FA7 = module_7C0FA72.field462.getValue();
                }
                catch (class_151 class_1513) {
                    throw BoatFly.a(class_1513);
                }
            }
            float f2 = f = ((Float)((Object)module_7C0FA7)).floatValue();
            class_45872.method_22905(f2, f2, f2);
        }
    }

    @Subscribe
    private void field634(EventMove$Mount eventMove$Mount) {
        BoatFly module_7C0FA7;
        double d;
        Object object;
        block34: {
            BoatFly module_7C0FA72;
            block31: {
                Object object2;
                block32: {
                    boolean bl;
                    block30: {
                        Setting[] settingArray;
                        block28: {
                            PlayerInput playerInput;
                            block29: {
                                block33: {
                                    block27: {
                                        BoatFly module_7C0FA73;
                                        int n;
                                        block25: {
                                            block26: {
                                                long l = a ^ 0x382470752F12L;
                                                module_7C0FA72 = object;
                                                object = eventMove$Mount.getEntity();
                                                settingArray = ElytraFly.field22();
                                                playerInput = PlayerUtils.getInput();
                                                try {
                                                    try {
                                                        n = (((Boolean)module_7C0FA72.field494.getValue()).booleanValue()) ? 1 : 0;
                                                        if (settingArray == null) break block25;
                                                        if (n != 0) {
                                                        }
                                                        break block26;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw BoatFly.a(class_1512);
                                                    }
                                                    ((class_1297)object).method_36456(Globals.mc.field_1724.method_36454());
                                                }
                                                catch (class_151 class_1513) {
                                                    throw BoatFly.a(class_1513);
                                                }
                                            }
                                            try {
                                                eventMove$Mount.setMotion(class_243.field_1353);
                                                module_7C0FA73 = module_7C0FA72;
                                                if (settingArray == null) break block27;
                                                n = module_7C0FA73.string109;
                                            }
                                            catch (class_151 class_1514) {
                                                throw BoatFly.a(class_1514);
                                            }
                                        }
                                        if (n <= 0) break block33;
                                        module_7C0FA73 = module_7C0FA72;
                                    }
                                    module_7C0FA73.string109 -= 4 ^ 5;
                                    Globals.mc.field_1724.field_3944.method_52787(class_2824.method_34207((class_1297)object, (5 >> 3) != 0, (class_1268)((Object)((class_1297)((Object)class_1268.field_5810)))));
                                    return;
                                }
                                d = 0.0;
                                try {
                                    bl = playerInput.jumping();
                                    if (settingArray == null) break block28;
                                    if (bl) {
                                    }
                                    break block29;
                                }
                                catch (class_151 class_1515) {
                                    throw BoatFly.a(class_1515);
                                }
                                d = ((Float)module_7C0FA72.method43.getValue()).floatValue();
                                module_7C0FA7 = module_7C0FA72;
                                break block34;
                            }
                            bl = playerInput.sneaking();
                        }
                        try {
                            try {
                                try {
                                    if (settingArray == null) break block30;
                                    if (bl) {
                                    }
                                    break block31;
                                }
                                catch (class_151 class_1516) {
                                    throw BoatFly.a(class_1516);
                                }
                                object2 = (Boolean)module_7C0FA72.field72.getValue();
                                if (settingArray != null) {
                                }
                                break block32;
                            }
                            catch (class_151 class_1517) {
                                throw BoatFly.a(class_1517);
                            }
                            bl = (Boolean)object2;
                        }
                        catch (class_151 class_1518) {
                            throw BoatFly.a(class_1518);
                        }
                    }
                    try {
                        if (bl) {
                            object2 = module_7C0FA72.method43.getValue();
                        }
                        break block31;
                    }
                    catch (class_151 class_1519) {
                        throw BoatFly.a(class_1519);
                    }
                }
                d = -((Float)object2).floatValue();
            }
            module_7C0FA7 = module_7C0FA72;
        }
        object = PlayerUtils.getDirectionalSpeed(((Float)module_7C0FA7.field44.getValue()).floatValue());
        eventMove$Mount.setMotion((double)object[3 ^ 3], d, (double)object[3 & 5]);
    }

    public BoatFly() {
        super("BoatFly", "Fly with boats", ModuleCategory.MOVEMENT);
        long l = a ^ 0x2AEBF175C41CL;
        long unused0 = 0x1F297D0A9813C26EL ^ l;
        long unused1 = 0x3BC7883930D9D927L ^ l;
        BoatFly module_7C0FA7 = this;
        long unused2 = 0x771B8C19599870E8L ^ l;
        this.field44 = new NumberSetting<Float>("Speed", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(10.0f)).incremental(0.1);
        BoatFly module_7C0FA72 = this;
        long unused3 = 0x418BF5FBEC79AB99L ^ l;
        module_7C0FA7.method43 = new NumberSetting<Float>("Vertical", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(10.0f)).incremental(0.1);
        BoatFly module_7C0FA73 = this;
        long unused4 = 0x2CAEBCE369CE734FL ^ l;
        this.field494 = new BooleanSetting("r@LpU^", (2 ^ 3) != 0);
        BoatFly module_7C0FA74 = this;
        long unused5 = 0x198A76DA97FE180EL ^ l;
        this.field72 = new BooleanSetting("Duck", (2 & 5) != 0);
        BoatFly module_7C0FA75 = this;
        long unused6 = 0xED990F711BB4F32L ^ l;
        this.field39 = new BooleanSetting("gwy", (3 ^ 3) != 0);
        BoatFly module_7C0FA76 = this;
        long unused7 = 0x3CD01CB2211BC023L ^ l;
        this.field540 = new NumberSetting<Integer>("TicksToPause", (int)10, 5 >> 3, (int)20);
        BoatFly module_7C0FA77 = this;
        long unused8 = 0x1A8065831D11700FL ^ l;
        this.field188 = new NumberSetting<Integer>("ConsecutiveLagBacks", 5 >> 3, 3 & 4, 5);
        BoatFly module_7C0FA78 = this;
        long unused9 = 0x1F1BEAA07C821CB9L ^ l;
        this.field354 = new BooleanSetting("AntiKick", (3 & 5) != 0);
        BoatFly module_7C0FA79 = this;
        long unused10 = 0x3620EB84461125F3L ^ l;
        this.field588 = new EnumSetting<Rusherhack$296>("Mode", Rusherhack$296.GLIDE);
        BoatFly module_7C0FA710 = this;
        long unused11 = 0x345EF44ECFE186A2L ^ l;
        this.invoke54 = ((NumberSetting)new NumberSetting<Float>("Glide", Float.valueOf(0.1f), Float.valueOf(0.0f), Float.valueOf(5.0f)).setVisibility(() -> {
            l = a ^ 0x26D8A5BBF10EL;            return ((Rusherhack$296)((Object)((Object)this.field588.getValue()))).equals((Object)Rusherhack$296.GLIDE);
        })).incremental(0.1);
        BoatFly module_7C0FA711 = this;
        long unused12 = 0x4E87EEDC8BB6ABE3L ^ l;
        this.field199 = ((NumberSetting)new NumberSetting<Float>("Offset", Float.valueOf(0.05f), Float.valueOf(0.0f), Float.valueOf(1.0f)).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    l = a ^ 0x5FDCF0021F58L;                    Setting[] settingArray = ElytraFly.field22();
                    try {
                        try {
                            bl = ((Rusherhack$296)((Object)((Object)this.field588.getValue()))).equals((Object)Rusherhack$296.GLIDE);
                            if (settingArray == null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw BoatFly.a(class_1512);
                        }
                        return (5 >> 2) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw BoatFly.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        })).incremental(0.01);
        BoatFly module_7C0FA712 = this;
        long unused13 = 0xBCD7999E9A61310L ^ l;
        this.field292 = new NumberSetting<Integer>("Frequency", 5, 2 & 5, (int)20).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    l = a ^ 0x6DA730177265L;                    Setting[] settingArray = ElytraFly.field22();
                    try {
                        try {
                            bl = ((Rusherhack$296)((Object)((Object)this.field588.getValue()))).equals((Object)Rusherhack$296.GLIDE);
                            if (settingArray == null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw BoatFly.a(class_1512);
                        }
                        return (5 >> 2) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw BoatFly.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        BoatFly module_7C0FA713 = this;
        BoatFly module_7C0FA714 = this;
        BoatFly module_7C0FA715 = this;
        long unused14 = 0x3EFEE62FC905C31CL ^ l;
        module_7C0FA715.field521 = new BooleanSetting("Ascending", 5 >> 2);
        BoatFly module_7C0FA716 = this;
        long unused15 = 0x409E08B35306DE57L ^ l;
        module_7C0FA714.string113 = new NumberSetting<Integer>("Frequency", (int)10, 3 ^ 3, (int)20);
        BoatFly module_7C0FA717 = this;
        long unused16 = 0xEA24BECEE1C3309L ^ l;
        module_7C0FA716.invoke35 = new BooleanSetting("ToggleOnDisconnect", (3 & 4) != 0);
        BoatFly module_7C0FA718 = this;
        long unused17 = 0x15B55FD70F7C13A8L ^ l;
        module_7C0FA714.field462 = new NumberSetting<Float>("BoatScale", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(3.0f)).incremental(0.1);
        BoatFly module_7C0FA719 = this;
        module_7C0FA714.invoke38 = new Timer();
        BoatFly module_7C0FA720 = this;
        module_7C0FA714.field289 = new Timer();
        BoatFly module_7C0FA721 = this;
        module_7C0FA713.field206 = new Timer();
        module_7C0FA713.field411 = (3 >> 2) != 0;
        module_7C0FA713.field139 = System.currentTimeMillis();
        BoatFly module_7C0FA722 = this;
        this.field127 = new Timer();
        this.field496 = (3 & 4) != 0;
        field235 = this;
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.field540;
        settingArray[3 & 5] = this.field188;
        this.field39.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[4 ^ 5];
        settingArray2[3 >> 2] = this.string113;
        this.field521.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5];
        settingArray3[3 ^ 3] = this.field588;
        settingArray3[3 >> 1] = this.invoke54;
        settingArray3[2] = this.field199;
        settingArray3[3] = this.field292;
        settingArray3[4] = this.field521;
        this.field354.addSubSettings(settingArray3);
        Setting[] settingArray4 = ElytraFly.field22();
        Setting[] settingArray5 = new Setting[8];
        settingArray5[2 & 5] = this.field44;
        settingArray5[2 ^ 3] = this.method43;
        settingArray5[2] = this.field494;
        settingArray5[3] = this.field72;
        settingArray5[4] = this.field39;
        settingArray5[5] = this.field354;
        settingArray5[6] = this.invoke35;
        settingArray5[7] = this.field462;
        this.registerSettings(settingArray5);
        Setting[] settingArray6 = settingArray4;
        try {
            if (Setting.string140()) {
                BoatFly.e("\u00c7", (Object)new Setting[2], (long)5112315918463885345L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw BoatFly.a(class_1512);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe(priority=-901)
    private void string104(EventMove$Mount var1_1) {

    }
    @Subscribe(stage=Stage.ALL)
    private void field463(EventRenderEntity object) {
        boolean bl;
        block12: {
            block13: {
                Setting[] settingArray;
                block10: {
                    block11: {
                        long l = a ^ 0x2142691CEA38L;
                        settingArray = ElytraFly.field22();
                        BoatFly module_7C0FA7 = object2;
                        Object object2 = object;
                        object = module_7C0FA7;
                        try {
                            bl = ((EventRenderEntity)object2).getEntity().equals(Globals.mc.field_1724.method_49694());
                            if (settingArray == null) break block10;
                            if (bl) break block11;
                        }
                        catch (class_151 class_1512) {
                            throw BoatFly.a(class_1512);
                        }
                        return;
                    }
                    bl = ((EventRenderEntity)object2).getStage().equals((Object)Stage.PRE);
                }
                try {
                    try {
                        if (settingArray == null) break block12;
                        if (bl) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1513) {
                        throw BoatFly.a(class_1513);
                    }
                    ((BoatFly)object).field496 = 4 ^ 5;
                    return;
                }
                catch (class_151 class_1514) {
                    throw BoatFly.a(class_1514);
                }
            }
            bl = ((EventRenderEntity)object2).getStage().equals((Object)Stage.POST);
        }
        try {
            if (bl) {
                ((BoatFly)object).field496 = 3 ^ 3;
            }
        }
        catch (class_151 class_1515) {
            throw BoatFly.a(class_1515);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field443(EventQuit object) {
        block5: {
            Object object2;
            block4: {
                long l = a ^ 0x24371BD68FE2L;
                Setting[] settingArray = ElytraFly.field22();
                BoatFly module_7C0FA7 = object3;
                Object object3 = object;
                object = module_7C0FA7;
                try {
                    try {
                        object2 = object;
                        if (settingArray == null) break block4;
                        if (!((Boolean)((BoatFly)object2).invoke35.getValue()).booleanValue()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw BoatFly.a(class_1512);
                    }
                    object2 = object;
                }
                catch (class_151 class_1513) {
                    throw BoatFly.a(class_1513);
                }
            }
            ((ToggleableModule)object2).toggle();
        }
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x17799EE418CL;
        this.field490 = 3 >> 2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void string106(EventPacket$Receive eventPacket$Receive) {
        block59: {
            Timer timer;
            block58: {
                BoatFly module_7C0FA7;
                BoatFly module_7C0FA72;
                Setting[] settingArray;
                block57: {
                    block54: {
                        BoatFly module_7C0FA73;
                        int n;
                        block55: {
                            block53: {
                                block52: {
                                    block46: {
                                        block47: {
                                            class_2708 class_27082;
                                            block51: {
                                                BoatFly module_7C0FA74;
                                                int n2;
                                                block50: {
                                                    block49: {
                                                        block48: {
                                                            Object object;
                                                            block45: {
                                                                long l = a ^ 0x5DBD9171F155L;
                                                                settingArray = ElytraFly.field22();
                                                                module_7C0FA72 = this;
                                                                object = this = Globals.mc.field_1724.method_49694();
                                                                try {
                                                                    try {
                                                                        if (settingArray == null) break block45;
                                                                        if (object == null) return;
                                                                    }
                                                                    catch (class_151 class_1512) {
                                                                        throw BoatFly.a(class_1512);
                                                                    }
                                                                    object = module_7C0FA72.field39.getValue();
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw BoatFly.a(class_1513);
                                                                }
                                                            }
                                                            try {
                                                                if (!((Boolean)object).booleanValue()) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw BoatFly.a(class_1514);
                                                            }
                                                            class_2596<?> class_25962 = eventPacket$Receive.getPacket();
                                                            try {
                                                                n = (class_25962 instanceof class_2708) ? 1 : 0;
                                                                if (settingArray == null) break block46;
                                                                if (n == 0) break block47;
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw BoatFly.a(class_1515);
                                                            }
                                                            class_27082 = (class_2708)class_25962;
                                                            try {
                                                                try {
                                                                    n2 = (Globals.mc.field_1724.method_5805()) ? 1 : 0;
                                                                    if (settingArray == null) break block48;
                                                                    if (n2 == 0) return;
                                                                }
                                                                catch (class_151 class_1516) {
                                                                    throw BoatFly.a(class_1516);
                                                                }
                                                                n2 = Globals.mc.field_1687.method_8477(Globals.mc.field_1724.method_24515()) ? 1 : 0;
                                                            }
                                                            catch (class_151 class_1517) {
                                                                throw BoatFly.a(class_1517);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (settingArray == null) break block49;
                                                                if (n2 == 0) return;
                                                            }
                                                            catch (class_151 class_1518) {
                                                                throw BoatFly.a(class_1518);
                                                            }
                                                            n2 = (Globals.mc.field_1755 instanceof class_3928) ? 1 : 0;
                                                        }
                                                        catch (class_151 class_1519) {
                                                            throw BoatFly.a(class_1519);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                if (settingArray == null) break block50;
                                                                if (n2 != 0) return;
                                                            }
                                                            catch (class_151 class_15110) {
                                                                throw BoatFly.a(class_15110);
                                                            }
                                                            module_7C0FA74 = module_7C0FA72;
                                                            if (settingArray == null) break block51;
                                                        }
                                                        catch (class_151 class_15111) {
                                                            throw BoatFly.a(class_15111);
                                                        }
                                                        n2 = module_7C0FA74.field218;
                                                    }
                                                    catch (class_151 class_15112) {
                                                        throw BoatFly.a(class_15112);
                                                    }
                                                }
                                                if (n2 > 0) {
                                                    eventPacket$Receive.setCancelled((4 ^ 5) != 0);
                                                    return;
                                                }
                                                module_7C0FA74 = module_7C0FA72;
                                            }
                                            module_7C0FA74.field218 = class_27082.comp_3133();
                                            return;
                                        }
                                        n = (eventPacket$Receive.getPacket() instanceof class_2692) ? 1 : 0;
                                    }
                                    try {
                                        try {
                                            if (settingArray == null) break block52;
                                            if (n == 0) return;
                                        }
                                        catch (class_151 class_15113) {
                                            throw BoatFly.a(class_15113);
                                        }
                                        n = (Integer)module_7C0FA72.field188.getValue();
                                    }
                                    catch (class_151 class_15114) {
                                        throw BoatFly.a(class_15114);
                                    }
                                }
                                try {
                                    try {
                                        if (settingArray == null) break block53;
                                        if (n == 0) break block54;
                                    }
                                    catch (class_151 class_15115) {
                                        throw BoatFly.a(class_15115);
                                    }
                                    module_7C0FA72.field490 += 3 >> 1;
                                    long l = System.currentTimeMillis() - module_7C0FA72.field139 - j;
                                    n = l == 0L ? 0 : (l < 0L ? -1 : 1);
                                }
                                catch (class_151 class_15116) {
                                    throw BoatFly.a(class_15116);
                                }
                            }
                            try {
                                block56: {
                                    try {
                                        try {
                                            module_7C0FA73 = module_7C0FA72;
                                            if (settingArray == null) break block55;
                                            module_7C0FA7 = module_7C0FA73;
                                            if (n <= 0) break block56;
                                        }
                                        catch (class_151 class_15117) {
                                            throw BoatFly.a(class_15117);
                                        }
                                        module_7C0FA7.field139 = System.currentTimeMillis();
                                        module_7C0FA7 = module_7C0FA72;
                                        if (settingArray != null) break block57;
                                    }
                                    catch (class_151 class_15118) {
                                        throw BoatFly.a(class_15118);
                                    }
                                }
                                n = module_7C0FA7.field490;
                                module_7C0FA73 = module_7C0FA72.field188.getValue();
                            }
                            catch (class_151 class_15119) {
                                throw BoatFly.a(class_15119);
                            }
                        }
                        try {
                            if (n > (Integer)((Object)module_7C0FA73)) {
                                module_7C0FA72.string109 = (Integer)module_7C0FA72.field540.getValue();
                                return;
                            }
                        }
                        catch (class_151 class_15120) {
                            throw BoatFly.a(class_15120);
                        }
                    }
                    module_7C0FA7 = module_7C0FA72;
                }
                try {
                    try {
                        timer = module_7C0FA7.field206;
                        if (settingArray == null) break block58;
                        if (!timer.passed(650.0)) break block59;
                    }
                    catch (class_151 class_15121) {
                        throw BoatFly.a(class_15121);
                    }
                    Globals.mc.field_1724.field_3944.method_52787(new class_2833(((class_1297)this).method_73189(), ((class_1297)this).method_36454(), ((class_1297)this).method_36455(), ((class_1297)this).method_24828()));
                    module_7C0FA72.string109 = (Integer)module_7C0FA72.field540.getValue();
                    timer = module_7C0FA72.field206;
                }
                catch (class_151 class_15122) {
                    throw BoatFly.a(class_15122);
                }
            }
            timer.reset();
            return;
        }
        eventPacket$Receive.setCancelled((3 & 5) != 0);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4A37;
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
                throw new RuntimeException("org/rusherhack/client/impl/BoatFly", exception);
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
            BoatFly.c[n2] = BoatFly.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BoatFly.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BoatFly" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x55C0;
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
                throw new RuntimeException("org/rusherhack/client/impl/BoatFly", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BoatFly.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BoatFly.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BoatFly" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (BoatFly.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 4;
            case 1 -> 15;
            case 2 -> 11;
            case 3 -> 24;
            case 4 -> 38;
            case 5 -> 61;
            case 6 -> 17;
            case 7 -> 57;
            case 8 -> 60;
            case 9 -> 31;
            case 10 -> 41;
            case 11 -> 12;
            case 12 -> 1;
            case 13 -> 2;
            case 14 -> 22;
            case 15 -> 54;
            case 16 -> 19;
            case 17 -> 46;
            case 18 -> 59;
            case 19 -> 7;
            case 20 -> 21;
            case 21 -> 8;
            case 22 -> 37;
            case 23 -> 32;
            case 24 -> 18;
            case 25 -> 42;
            case 26 -> 63;
            case 27 -> 25;
            case 28 -> 23;
            case 29 -> 56;
            case 30 -> 40;
            case 31 -> 58;
            case 32 -> 30;
            case 33 -> 20;
            case 34 -> 3;
            case 35 -> 6;
            case 36 -> 35;
            case 37 -> 28;
            case 38 -> 27;
            case 39 -> 10;
            case 40 -> 26;
            case 41 -> 47;
            case 42 -> 62;
            case 43 -> 16;
            case 44 -> 36;
            case 45 -> 34;
            case 46 -> 5;
            case 47 -> 0;
            case 48 -> 39;
            case 49 -> 29;
            case 50 -> 33;
            case 51 -> 44;
            case 52 -> 48;
            case 53 -> 13;
            case 54 -> 53;
            case 55 -> 9;
            case 56 -> 50;
            case 57 -> 14;
            case 58 -> 51;
            case 59 -> 49;
            case 60 -> 55;
            case 61 -> 52;
            case 62 -> 45;
            default -> 43;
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
        BoatFly.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "|^\u0006Mu{|^\u0011\u0011ytf\u0015\u0011\u000fyaadEW.";
        objectArray[1] = "V\u0019\r\u0000icV\u0019\u001a\\elLR\u001aBeyK#K\u001d72";
        objectArray[2] = "\"\"~46=\"\"ih:28iiv:'?\u0018;(bc";
        objectArray[3] = "x.7\tb\u0007x. Un\bbe Kn\u001de\u0014q\u0013<";
        objectArray[4] = "\u00005U?\u0007B\u001c/Wc\u001dV\f,\u001cr\u0019^\n)F?\u001cZ\u001f+\u001c\u0450";
        objectArray[5] = Long.TYPE;
        BoatFly.l[5] = "java/lang/Long";
        objectArray[6] = "z \u001c\u007fbsz \u000b#n|`k\u000b=nig\u001a[`?";
        objectArray[7] = "\u0010\u0015`\u0016yZ\f\u000fbJcN\u001c\f)[d]\u001aIt]\u007f[\u0016\t`\u0016XJ\u000b\u0013nVl";
        objectArray[8] = "T2\u0014A\u0017/_=\u0005\u000ev!T6\u0001T";
        objectArray[9] = "s~GT\u000fys~P\b\u0003vi5P\u0016\u0003cnD\u0002OS";
        objectArray[10] = Boolean.TYPE;
        BoatFly.l[10] = "java/lang/Boolean";
        objectArray[11] = "(;[ux\u001e(;L)t\u00112pL7t\u00045\u0001\u0019h-";
        objectArray[12] = "L\u001a H xP\u0000\"\u0014:l@\u0003i\u0005>dF\u00063H3}JF\"\u00107cW\u001bi\b7yT\u00075\r|HU\r)\u0012\u0002l@\u0003\"\u0012";
        objectArray[13] = "K=\u000fBj K=\u0018\u001ef/Qv\u0018\u0000f:V\u0007IY>\u007f";
        objectArray[14] = "\u0012W\u000b#Uz\u000eM\t\u007fOn\u001eNBnH}\u0018\u000b\u0019yNc\u000e\u000b8dJj\u000f";
        objectArray[15] = Double.TYPE;
        BoatFly.l[15] = "java/lang/Double";
        objectArray[16] = "r=8S0Ty2)\u001cWVl9)Wl";
        objectArray[17] = Integer.TYPE;
        BoatFly.l[17] = "java/lang/Integer";
        objectArray[18] = "\u0014tPT\u00051\u001f{A\u001bi2\u0011yCTE";
        objectArray[19] = "nO\fDQerU\u000e\u0018KqbVE\tLbd\u0013\u000e\u001cF~u\u0013\u001f\u0013Su/x\u001d\u000fMdB\\\u0005\tF|m\\\t\u0006F";
        objectArray[20] = Void.TYPE;
        BoatFly.l[20] = "java/lang/Void";
        objectArray[21] = "}=aoC9}=v3O6gvv-O#`\u0007!r\u0019";
        objectArray[22] = "\u0017\"P%|9\u000b8Ryf-\u001b;\u0019ha>\u001d~Dnz8\u0011>P%L#\u0017<Rj`\u001f\u001d$Cb`+";
        objectArray[23] = "\u00126\u000e F\u0014\u00126\u0019|J\u001b\b}\u0019bJ\u000e\u000f\fL=\u001f";
        objectArray[24] = "q:7TJ\u0005q: \bF\nkq \u0016F\u001fl\u0000qM\u0017T";
        objectArray[25] = "ImcB\u001f\u0014Bbr\rb\u0001PxpN";
        objectArray[26] = Float.TYPE;
        BoatFly.l[26] = "java/lang/Float";
        objectArray[27] = "\"AM`\u001d(>[O<\u0007<.X\u0004-\u00034(]^`\u00060=_\u0004\u013e";
        objectArray[28] = "\u0000B%tr\r){9npQ3o)m;@4|/(fF/z#hr\r\bk>r|M<5";
        objectArray[29] = "\n\u0019!0\u000b\u0014\u0016\u0003#l\u0011\u0000\u0006\u0000h}\u0016\u0013\u0000E5{\r\u0015\f\u0005!07\u0014\b\t#l*\u0004\u0011\u001f/p\u001e";
        objectArray[30] = "_&\\[\u000b\u001fC<^\u0007\u0011\u000bS?\u0015\u0016\u0015\u0003U:O[\u0018\u001aYz|\u0019\u0016\bQ8H";
        objectArray[31] = "\r^\u0002grI$g\u001e}p\u0015>s\u000e~;\u00049`\b;f\u0002\"f\u0004{rI\u0005w\u0019a|\t1)";
        objectArray[32] = "tCHoOG]zTuM\u001bGnDv\u0006\n@}B3[\f[{NsOG|jSiA\u0007H4";
        objectArray[33] = "\f\u001cbzj\b\u0010\u0006`&p\u001c\u0000\u0005+7t\u0014\u0006\u0000qzy\r\n@c1y\t\u0016\u001c`zu\u0012\u0007\u001bi160\f\np8}>\u0002\u001a`3w\u000f\u001a";
        objectArray[34] = "Jers\u0005 V\u007fp/\u001f4F|;>\u001b<@yas\u0016%L9`)\u001e9V9\\3\u0007 QU`4\u001b1@e";
        objectArray[35] = "1/@\u0011>^: Q^CF)'X\u0017";
        objectArray[36] = "\u0012ou[B\\\u000euw\u0007XH\u001ev<\u0016\\@\u0018sf[YD\rq<\u0425";
        objectArray[37] = "\u0018h=\u0005wz\u0004r?Ymn\u0014qtHif\u0012t.\u0005d\u007f\u001e4<Nd{\u0002h?\u0005h`\u0013o6N+B\u0018~/G`";
        objectArray[38] = "q[ly\u0013yXbpc\u0011%Bv``Z4Eef%\u00072^cje\u0013yyrw\u007f\u001d9M,";
        objectArray[39] = "cFN0\u0018Q\u007f\\Ll\u0002Eo_\u0007}\u0005Vi\u001aJq\u0007ImZM0\u000bVkAD{\u0004P\"g]l\u0003JkwHn\u001eQ~Q";
        objectArray[40] = "\roT\u0002\u001bL\u0006`EMsL\boV";
        objectArray[41] = "_VL\u0010\\\u001fA^V_\u0014\u001f[TN\u0018\u001d\u0004\u001buU\u001e\u001e\u000fTYi\u0004\u0002\u001aY^_\u0003";
        objectArray[42] = "ZRC%\u007f\rFHAye\u0019VK\nhb\nP\u000eWny\f\\NC%H\u0016@Mwny\f\\NC";
        objectArray[43] = "cNmy/C\u007fTo%5WoW$41_iR~y<Fe\u0012l2<ByNoy0YhIf2sbc[m;8WnPo\u001a2RyPo";
        objectArray[44] = ";1\u0003}?\u001e;1\u0014!3\u0011!z\u0014?3\u0004&\u000bCfj@";
        objectArray[45] = "2g,#fR.}.\u007f|F>~enxN8{?#uW4;>y}K.;$o~B>a8#DK<l.\u007f]I-`?";
        objectArray[46] = "\"ce&P\b>ygzJ\u001c.z,kN\u0014(\u007fv&C\r$?g~G\u00139b,xN\u001c4tp&g\u000b(\u007fvEM\u000b(";
        objectArray[47] = "';Am\u0005;';V1\t4=pV/\t!:\u0001\u0004q^j";
        objectArray[48] = "&F\u0011&t\u001e:\\\u0013zn\n*_Xkj\u0002,Z\u0002&g\u001b \u001a\u0013~c\u0005=GXxj\n0Q\u0004&C\u001d,Z\u0002Ei\u001d,\u0010;gs\u0005=";
        objectArray[49] = "\u0016[a{$p\u0016[v'(\u007f\f\u0010v9(j\u000ba'm{-";
        objectArray[50] = "q\u001ecC\u001c{m\u0004a\u001f\u0006o}\u0007*\u000e\u0002g{\u0002pC\u000f~wBq\u0019\u0007bmBT\u0001\u000fw{\u001eQ\u0019\u0007bm";
        objectArray[51] = "0x";
        objectArray[52] = "0hp\u0015\u001f;,rrI\u0005/<q9X\u0002<:4rM\b +4dO\f):4DO\f):";
        objectArray[53] = "S5M-NRO/OqTF_,\u0004`PNY)^-]WUiOuYIH4\u0004qYIX\"X-yQY)^QYIX\"XFRSU3S";
        objectArray[54] = "\u001f\u001bEX<h\u001f\u001bR\u00040g\u0005PR\u001a0r\u0002!\u0003Nd0";
        objectArray[55] = "8\u001f+\u0012n\u007f8\u001f<Nbp\"T<Pbe%%n\f2.c";
        objectArray[56] = "N\u000b+a#\u0006R\u0011)=9\u0012B\u0012b,=\u001aD\u00178a0\u0003HW-,2\u0016R\n#=\"]Q\u0018/$4\u0007\u000f0\u0001&)\u001aO*)='\u0016S\u001b#:?\u0017q\u0015-64\u0001h\u0017<:%#@\u001a'*%";
        objectArray[57] = "/\u0015Vg\u0015G/\u0015A;\u0019H5^A%\u0019]2/\u0011\u007fO\u001b";
        objectArray[58] = "\u0012\u0003/:\u0014\u0019\u0012\u00038f\u0018\u0016\bH8x\u0018\u0003\u000f9j$MA";
        objectArray[59] = "\u001fP\u0005\u000b[4\u001f\u0010\u0013\u0017e#N\u00053\u0004\u000f\u0011O\u0015\u0014\u0018\u0003%Yi\u0011\u0000\u0017{Z\b\u0006\u0012Z#\"\u0004\u0003\u001b\u0018t\u0018\u0007\u0017F\u0003J";
        objectArray[60] = "M\u0002adtQ\fJ`j,5,`\u001d[*\rE\u00057?kED\u000bo";
        objectArray[61] = "eEgc\f]%\fbpg\u01de^\u00126aVLa\u001d!}Y";
        objectArray[62] = "Dy{2P\u001aJ:zgaSD?bf\r+D)(e\nEJ6ika\u0014\u0015%!iPV\u001dyt\u000b";
        objectArray[63] = " (s|\u0011\\z`ph!Dt$bdMv#d29\u0011!&`c;C\u0010dh?n!";
        objectArray[64] = "\u001acz\rz=\u0001sh\f\u00046\u0016z}\u0002m:/t}\u0012i\\N%xWfm\f-$\u0002\u0004";
        objectArray[65] = "\u001d\u007fU\u001dnI]6P\u000e\u0005\u045b&-R\u0000u\u001a\u0017+\u0004\u00129";
        objectArray[66] = "\u000bI'bQxUHqj?oPHxlh8\n\u0018%\u0000Vl\u0000KwnXsAE";
        objectArray[67] = "\u0018f`\t$OX/e\u001aO\u0415#<<\u00105\u001aN$:B)";
        objectArray[68] = "\u0010\u00159wf1\u0010U/kX\u054e-\u0013ld`-\u001cQd85O";
        objectArray[69] = "~\u0015KT\r\u0001}\u0018S\rc\u0019}\u0013ZU\u0005\u0014\u0000I\u001aU[\u00191\u000b\u0012\t\u000e{";
        objectArray[70] = "&f\u0002`'0(%\u00035\u0016}.0\u0003\"Nh4 \r5\u0016jt6\u0010f'l\"$\\Y)9.c\u0002hk1r6`";
        objectArray[71] = "7EA\u0003gI,US\u0002\u0019V5__\f^F\\\u0004\u001a\u0000!JmF\u0012\\t(7EA\u0003gI,US\u0002\u0019";
        objectArray[72] = "6=+Hs,?>6C\u0014 (2%LoMl?-Al?4+uB\u0014ri.tJ%0ar!(";
        objectArray[73] = "Bl\u0000_\u0015m\u0018$\u0003K%u\u0016`\u0011GIG@\"M\u001d\u001b\u0010\u001a-\u001b\u001d^r\tm\u001e\u001f%}\u0010~\f\u001e\u001f~\u0004#\u0017 ";
        objectArray[74] = "aI\u001eh\u0001\u0000yOLt8\fdB\r\u007f]\u0000dU\u001ev8\u0004o\u0018\u0019yV\npY\u0017\u0012[\rkSN\u007fC\u000b9Ow";
        objectArray[75] = "1\ff\\{R'\u00182P\u0015E,\u0001j\\ywzA0\u0003* x\r{D%]\"ExP\u0015\u001fy\u001c2Y$]q@g;jD9\u0007e^uC!\u0019\nKdL&\u0013x]p\u0018*}";
        objectArray[76] = "I\u0017\u0013YE\u0017\t^\u0016J.\u027brG\u0012K\u0017JCIQJB";
        objectArray[77] = "&tb?\u001dd6)\":&b< waK\u001e6$zx\u0018$50'c&";
        objectArray[78] = "MTT\u0012\u001b:UR\u0006\u000e\",CHc\tY6DUY\t^&.OY\u0015\u001a:D\u000eO\u000e@WMTT\u0012\u001b:UR\u0006\u000e\"";
        objectArray[79] = "Q m\\\u0018m\u0010hlR@\t0_\u0007?\u007f0P)c\u0004\u001bq\u0018(m\\";
        objectArray[80] = ">J\u001f\n,\u0007`KI\u0002B\u0010eK@\u0004\u0015G?\u001b\u001fhx\u0012?DJ\u0011&\u0013iL";
        objectArray[81] = "N\u0010rmqL\u000eYw~\u001a\u01d7uBupj\u001fDD#b&";
        objectArray[82] = "\u0019g\u0017_\u0007|Y.\u0012Ll\u0467\"a\u0013NTr\u0013#\u001b\u0012\u0001";
        objectArray[83] = "mC05v'-\n5&\u001d\u0410V\u0019l,gr;\u0001j~{";
        objectArray[84] = "#\u0016A\u000f!\u0006*HY\u0007$;uCC5=RuC?Wy\n%I[\u00161\u000b+\u0011?";
        objectArray[85] = "IOW*#q\u0013\u0007T>\u0013a\tBO1h\fMOG<k~\u0015[\u001f?\u00133H^\u001e7\"q@\u0002KU";
        objectArray[86] = "\u001d;/\u0015hy\u001482\u001e\u000fW>\b\u00048\u000f\u007f\b.(\u0012nv\u000b3#";
        objectArray[87] = "\u001f\u001d>Fq_\u0014\u0018%\u0004\u0016E\u000bO$EjR\u001c{(Bj^\u0000O>>oF\u0014\u0011=_xTYIES}]\u001b\u001e\u007fPi\u0000\u0000 ";
        objectArray[88] = "b\u0014CG\u001cblWB\u0012-)fRL\u0002->`K\\@\u0017=t\u0016G~";
        objectArray[89] = "\u001f\u001e\\]\u000b<\u0016@DU\u000e\u0001IK^q\r}GZS<RqWY\u0012A\b9TM\"";
        objectArray[90] = "H>1$&}E<q5@r@=s\u0001{ \u001cc\u000b={tWg:;-f\u001bX";
        objectArray[91] = "h\u0007Gg3;*\u0003TbO:z[Yc\b*\u0013^\u0015dr?qMUapDh\u0007Gg3;*\u0003TbO";
        objectArray[92] = "dC`[<\u0007$\neHW\u008b_\u0019<B-R2\u0001:\u00101";
        objectArray[93] = "'0\bM\u0000Bgy\r^k\u03bf\u001cgYOZS#hNSU";
        objectArray[94] = "\u0019\u0013]{4\nYZXh_\u0235\"I\u0001b%_OQ\u000709";
        objectArray[95] = "_^pJ\u0005\u0002O\u001e|\u0011{\u00a7>Vw\u0006J\u0014_AeK\u0012l";
        objectArray[96] = "\u0016aS>b\u001d\r*\u000b?\u001d\u0017\rz\bc\u001dDJ+\u0003\u007f&F\r'\u000bi\u001d";
        objectArray[97] = "Sq n(SAi2$\u0014QLd\u0011xlC]\u0018.}}^Ob-pe\u0007!";
        objectArray[98] = "\u0004\u0010z\u000e`\u0003[N:\f4qXA>W9\u001dj\u0015\u007f\u0006nN=\u0015~\bg\bP\u0014,\u000ec\u0018=GyZ.N\fA/Hbq\u0002\u0014#\u000f<@@\u001c\u007fZ^";
        objectArray[99] = "<a>6+S|(;%@\u044b\u00076o4qB89x(~";
        objectArray[100] = "\u0015\u0015SbiuU\\Vq\u0002\u050c.P\t|c}RP\u0010(a";
        objectArray[101] = "|pO\u001aYZ#wZu\u0006N1kC\u00194\u0019q6\u001dHc\u001ar1[\n\u000eB|jNu";
        objectArray[102] = "9{o\u007fDI);c$:\u03cbXsh3\u000b_9dz~S'5as<\u0004\u001d6u.':";
        objectArray[103] = "N'L1eW\u000enI\"\u000e\u0246u}\u0010(t\u0002\u0018e\u0016zh";
        objectArray[104] = "|l\u0005 S-um\u0015e3X]^3\u001e~[F\u0000\u00187Hfz0\u00116X#";
        objectArray[105] = "i~fR &36eF\u0010>=rwJ|\fo5.\u001d![jb,O~\"4czG\u0010";
        objectArray[106] = "\u0013ci\u0012P|\bg-\u001352\u0010ghAr\"yh.AEsHnxS\tL\u0013ci\u0012P|\bg-\u00135";
        objectArray[107] = "{Ex=\rg{\u0005n!3v+\u0000K&Wd+|(?Rp>\u000ep+\nsF";
        objectArray[108] = "nJ9U\\\u0012.\u0003<F7\u0017UM|LFN?\u000ft\u0014\n~k\nlT\u0007\u0014)\u00024\u00187";
        objectArray[109] = ":M\u0012\u0018OZtC\u0018\u0011.\u000egMpIE\u0002gM(\u0011\u0014\u001c7K\u0012_HZp1";
        objectArray[110] = "Zxd:N3\u001a1a)%\u0412a\"8#_f\f:>qC";
        objectArray[111] = "\u0014=~\u001a34\u000ez \u000f\u000f#\u0007}x\u0004c\u0011P;)[2F\u000b0r^t$\u0018pw\\\u000f'[k%\u0018m4\u001bn'cnw\u0000<c\u0001}7\u0005>\u0018\u000ed$\u0017?\"\rpy\f\u0001";
        objectArray[112] = "[HW#\u0019i\\K]or{\u0006C\u0002~%,Y\u001eY\u0012Mn\b\u0014\u0005iMu\u0004\u0015";
        objectArray[113] = "\u0001}>SsX\u0014{:\u0017\u000fN{zz\u0018c\u0002Js`\f6b\u001cgq\u0005oS\u0015}eP\u000f";
        objectArray[114] = ")\u000b\u0004~\u000b\u0015,\u000b\u0016r4\f(\u0019>&R\u001c(\u0001\u0011\"Xwz]\u0014wVF8UH\"4\u001a.\u0007\bq\u000e\u0019:Z\u0013O";
        objectArray[115] = "rM2.-Y2\u00047=F\u012fI\u001ac,wHv\u0015t0x";
        objectArray[116] = "+\"oc([33i&\u0011\u001e8,K>m\u000426\u000ec}^7>w=|\b?Pc2s\u0018kj`&.\u0003U";
        objectArray[117] = "Kn\u001a\\\u001eg\u001enO\u0015'bI/\u001f\u000bKP\u0019i@\\\u0018\u0007\u0015i\u0002Q]=[5D\u0016'jO1\u0002R\u001di[l\u0019l";
        objectArray[118] = "*e14KY5b)*$R4l-\"s\u0001e8qN[X-{&+D_5e";
        objectArray[119] = "ETVGG^\u001aSC(\u0018J\bOZD*\u001bE\u0011\f\u0014}\u001e\u0004^B\u0018\u0000DL]V(";
        objectArray[120] = "T\u00115~8\u0012L\u00003;\u0001WG\u001f\u0005DhA\u001b\r?*f^Z\u0003T)jNW]n*~\u0013Lc";
        objectArray[121] = "^C\u0011\u0014\n)FR\u0017Q3xMM5IOvGWp\u0014_,B_\tJ^zJ1";
        objectArray[122] = "JVJz\u000fw\n\u001fOid\u03ffqPNk\\y@\u0012F7\t";
        objectArray[123] = "`z\u0017!W_ 3\u00122<\u0489[-F#\rNd\"Q?\u0002";
        objectArray[124] = "\u001f\u0017+\"2V_^.1Y\u01d0$Mw;#\u0003IUqi?";
        objectArray[125] = "\u001e1n\"G\u001b\u00007\u007f3xD\u00037C+\u0004J\u0012:\u000et\bZ\u0011{s.@Y\u0005K";
        objectArray[126] = "AQ&x;/\u0000\u0019'vcK\u0015\u0010j.80xTg&53\n\fs~6KGQv\u007f>z\u0005Y**\\";
        objectArray[127] = "|v\u0014]/\u0002uu\tVH\u0004ah\u0012[!\u0007\u001boHP8\\*i\u001eBtc";
        objectArray[128] = "I|R~65\t5Wm]\u024cr~W2-2\u001e>\u001e7>";
        objectArray[129] = "ucE\t=Wg{WC\u0001Ujvy\u0018{WlvT\u001egScQM\u0014lV\u0007cXHoQimG\ta:u{\u0004EgW{cQ\u0005\u0001";
        objectArray[130] = "Z#bi\u0015E] h%~\\\u000b93?\u0012n\\\u007fmhE9_yla\u0007T^+je\u00179";
        objectArray[131] = "\u0005\u0017>F*9G\u0013-CV(\u001aH4S\b/\u001aR0/7w\u0014\u0012&M$7\u0011\u0010]";
        objectArray[132] = "\u000b:G-(MKsB>C\u04e50`\u001b49\u0018]x\u001df%";
        objectArray[133] = "F\u0017%<KC\u0006^ / \u0257}G$.\u0019\u001eLIg/L";
        objectArray[134] = "\u0011a\n>J&Q(\u000f-!\u01ae*1\u000b,\u0018{\u001b?H-M";
        objectArray[135] = "Q\u0007#<mk\u0002T3.}T\u0003Y)'FoQ\u0005}_(nXQ<d*)TY*_";
        objectArray[136] = "`>\u00174Ulc3\u000fm;mx0\u00177Zpq]AlZ.|l\u0003d\u0006{\u001e";
        objectArray[137] = "F3Q\"z6\u0006zT1\u0011\u0125}1\u0013c}jFe\u0014*}";
        objectArray[138] = "F\u0005\u0004h\u0001&A\u0006\u000e$j4\u001b\u000eQ5=cEY\tY[!\u0011\f\u000f \u0004&\u0004";
        objectArray[139] = "C]?\u000f<\u0019X\u0016g\u000eCU%@zO/\u0019\u0014I`[zyB]qR#HKGe\u0007C";
        objectArray[140] = ".\b'9$\u0004q\u000f2V{\u0010c\u0013+:I@/KqV!E~K.gcM\"\u001eL";
        objectArray[141] = ")\u0006\u0002?\u0018\u0010)\u001d\u000e>{\u000e{\u0001\rb\u0017<&AR:{R)G\u0012z\u0016\n'\u001c\u0007\u0005DSwE\u000f4\u0006[+\u0010m";
        objectArray[142] = "sB\u0002ISVhFFH6\u0007\u007f^ \u001eR\u001bt\"\u0015L[\u0016&\u0013\u0013\u001aIZ\u0019";
        objectArray[143] = "M) Piz\r`%C\u0002\u0428v{'Mr)G}q_>";
        objectArray[144] = ",\u007fkO\u0019v+|a\u0003rdqt>\u0012%3/$g~\u001c:-#3O\tv `";
        objectArray[145] = "\u001eE!a%\n^\f$rN\u00b1%\u0012pc\u007f\u001b\u001a\u001dg\u007fp";
        objectArray[146] = "65zGqG-kw[\u001bQ+!}X}F\n:bX^[2?fN\u001b\u0001(jk\u0005 U/#k5";
        objectArray[147] = "\u001aqFY\\\u0019_p\u0003\u001cIpX'\u0006eD\b^6z\u001d\u0018@L:A\u001f_LD,zII\u0012^t@J]OEJ";
        objectArray[148] = "q{w:c@+3t.SX%wf\"?js5:xo=):lx(_:zizS";
        objectArray[149] = "o&\u000epe40!\u001b\u001f1,39\tHd|baepb(nd\u0005%b}'";
        objectArray[150] = "\bH&m#CWO3\u0002|WES*nN\u0001\u0007\u000fp>\u0019[\bYpy{HH\\r\u0002";
        objectArray[151] = "\u001a#)\u0018(\u000b@k*\f\u0018\u0013N/8\u0000t!\u0018mdZ%vBb2Zc\u0014Q\"7X\u0018";
        objectArray[152] = "ZpV0J9\u001a9S#!\u018fa*\n)[l\f2\f{G";
        objectArray[153] = ")\u0007`l>\u001b)F<m@\u0012&=86qF&A?5{\n";
        objectArray[154] = "/Iw\u0012mE7XqWT\u0000<GSO(\u001a6]\u0016A9J?PxO&\u000b1;\u007fEe\u0015:UqZ$\u001bQR{\u0019:\u0010?\\dX4{<PtUjA?D)NT";
        Object[] objectArray2 = objectArray;
        objectArray[155] = "#Q\u0000CAq8\u001aXB>j%JQ\u000e>.}J\u0007\u0010\u000flu\u0016RrXkz\u001a@\u0012C \"\u001b?";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BoatFly.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                BoatFly.k[n] = clazz = Class.forName(BoatFly.l[n]);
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
        Field field = BoatFly.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BoatFly.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = BoatFly.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = BoatFly.l[n];
            int n2 = string.indexOf(8);
            Class clazz = BoatFly.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BoatFly.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BoatFly.o(clazz3, string2, clazz2)) != null) {
                    BoatFly.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BoatFly.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BoatFly.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BoatFly.D(602330304559871L, 0L);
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
        Method method = BoatFly.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BoatFly.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = BoatFly.C(l, l2);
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
                String string2 = BoatFly.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = BoatFly.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BoatFly.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BoatFly.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        BoatFly.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BoatFly.D(602330304559871L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BoatFly.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BoatFly.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BoatFly.D(602330304559871L, 0L);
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
            if (c == '\u00fa' || c == 'm' || c == 'Q' || c == '\u00ea') {
                field = BoatFly.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'm' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BoatFly.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BoatFly.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BoatFly" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BoatFly.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BoatFly.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BoatFly.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

