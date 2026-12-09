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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_239;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_2885;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_743;
import net.minecraft.class_744;
import net.minecraft.class_746;
import net.minecraft.class_8143;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.Rusherhack$126;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$151;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.events.game.EventImpl9;
import org.rusherhack.client.impl.events.game.EventCancellableImpl18;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl7;
import org.rusherhack.client.impl.invoke67;
import org.rusherhack.client.impl.string92;
import org.rusherhack.client.field479;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Freecam
extends ToggleableModule {
    private final BindSetting method56;
    private final BooleanSetting string34;
    private final BooleanSetting method18;
    public static Freecam field626;
    private Rusherhack$151 string150;
    private final BooleanSetting string109;
    private final NumberSetting<Double> invoke60;
    private final class_743 field498;
    private long field502;
    private final BooleanSetting field329;
    private class_1297 field346;
    private class_1297 field407;
    private final Rusherhack$126 field21;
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=100)
    private void field40(EventInputTick eventInputTick) {
        block34: {
            boolean bl;
            Freecam module_E42AA4;
            long l;
            block33: {
                String string;
                boolean bl2;
                block30: {
                    Object object;
                    block31: {
                        block32: {
                            block28: {
                                block29: {
                                    Object object2;
                                    block26: {
                                        block27: {
                                            Object object3;
                                            block25: {
                                                Freecam module_E42AA42;
                                                block23: {
                                                    block24: {
                                                        l = a ^ 0x5749161D91E2L;
                                                        module_E42AA4 = object4;
                                                        bl2 = (Boolean)module_E42AA4.string109.getValue();
                                                        string = Search.field608();
                                                        try {
                                                            try {
                                                                module_E42AA42 = module_E42AA4;
                                                                if (string == null) break block23;
                                                                if (!((IKey)module_E42AA42.method56.getValue()).isKeyDown()) break block24;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw Freecam.a(class_1512);
                                                            }
                                                            object3 = Globals.mc.field_1724;
                                                            break block25;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw Freecam.a(class_1513);
                                                        }
                                                    }
                                                    module_E42AA42 = module_E42AA4;
                                                }
                                                object3 = ((invoke67)((Object)module_E42AA42)).string150;
                                            }
                                            Object object4 = object3;
                                            try {
                                                try {
                                                    object2 = object4;
                                                    if (string == null) break block26;
                                                    if (!((class_1297)object2).equals(((invoke67)((Object)module_E42AA4)).string150)) break block27;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw Freecam.a(class_1514);
                                                }
                                                object2 = Globals.mc.field_1724;
                                                break block26;
                                            }
                                            catch (class_151 class_1515) {
                                                throw Freecam.a(class_1515);
                                            }
                                        }
                                        object2 = ((invoke67)((Object)module_E42AA4)).string150;
                                    }
                                    object = object2;
                                    try {
                                        try {
                                            bl = bl2;
                                            if (string == null) break block28;
                                            if (!bl) break block29;
                                        }
                                        catch (class_151 class_1516) {
                                            throw Freecam.a(class_1516);
                                        }
                                        long unused0 = 0x7A06474E89FF6C4BL ^ l;
                                        long unused1 = 0x25CE7135689DFCF6L ^ l;
                                        ChatUtils.print("ce: " + String.valueOf(object4) + " nie: " + String.valueOf(object));
                                    }
                                    catch (class_151 class_1517) {
                                        throw Freecam.a(class_1517);
                                    }
                                }
                                bl = ((class_746)object4).field_3913 instanceof class_743;
                            }
                            try {
                                try {
                                    try {
                                        if (string == null) break block30;
                                        if (bl) break block31;
                                    }
                                    catch (class_151 class_1518) {
                                        throw Freecam.a(class_1518);
                                    }
                                    if (!bl2) break block32;
                                }
                                catch (class_151 class_1519) {
                                    throw Freecam.a(class_1519);
                                }
                                long unused2 = 0x52273948017440F6L ^ l;
                                ChatUtils.print("ce1 ");
                            }
                            catch (class_151 class_15110) {
                                throw Freecam.a(class_15110);
                            }
                        }
                        ((class_746)object4).field_3913 = module_E42AA4.field498;
                    }
                    bl = ((class_746)object).field_3913 instanceof class_743;
                }
                try {
                    if (string == null) break block33;
                    if (!bl) break block34;
                }
                catch (class_151 class_15111) {
                    throw Freecam.a(class_15111);
                }
                bl = bl2;
            }
            try {
                if (bl) {
                    long unused3 = 0x35A2F9ED315CA63FL ^ l;
                    ChatUtils.print(")!\"yg");
                }
            }
            catch (class_151 class_15112) {
                throw Freecam.a(class_15112);
            }
            module_E42AA4.field21.field_54155 = class_10185.field_54098;
            ((class_746)object).field_3913 = module_E42AA4.field21;
        }
    }

    public boolean invoke10() {
        long l = a ^ 0x27AD4E3C9C1AL;
        return ((IKey)this.method56.getValue()).isKeyDown();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onEnable() {
        class_638 class_6384;
        block9: {
            long l;
            block10: {
                l = a ^ 0x58AF4C1D39F6L;
                String string = Search.field608();
                try {
                    block8: {
                        try {
                            try {
                                try {
                                    if (string == null) return;
                                    if (Globals.mc.field_1724 == null) break block8;
                                }
                                catch (class_151 class_1512) {
                                    throw Freecam.a(class_1512);
                                }
                                class_6384 = Globals.mc.field_1687;
                                if (string == null) break block9;
                            }
                            catch (class_151 class_1513) {
                                throw Freecam.a(class_1513);
                            }
                            if (class_6384 != null) break block10;
                        }
                        catch (class_151 class_1514) {
                            throw Freecam.a(class_1514);
                        }
                    }
                    this.toggle();
                    return;
                }
                catch (class_151 class_1515) {
                    throw Freecam.a(class_1515);
                }
            }
            this.field346 = Globals.mc.method_1560();
            Freecam module_E42AA4 = this;
            ((invoke67)((Object)module_E42AA4)).string150 = (string92)((Object)new Rusherhack$151());
            ((class_1297)((Object)((invoke67)((Object)this)).string150)).method_5838((int)-42069);
            Globals.mc.method_1504((class_1297)((Object)((invoke67)((Object)this)).string150));
            class_6384 = Globals.mc.field_1687;
        }
        class_6384.method_53875((class_1297)((Object)((invoke67)((Object)this)).string150));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe(ignoreCancelled=true, priority=-50)
    private void field261(EventPacket$Send object) {
        Object object2;
        Freecam module_E42AA4;
        block13: {
            long l = a ^ 0x580EA38B3DB3L;
            String string = Search.field608();
            module_E42AA4 = object3;
            if (!((Boolean)module_E42AA4.string34.getValue()).booleanValue()) return;
            object2 = object3 = ((EventPacket)object).getPacket();
            try {
                try {
                    if (string == null) break block13;
                    if (!(object2 instanceof class_2885)) return;
                }
                catch (class_151 class_1512) {
                    throw Freecam.a(class_1512);
                }
                object2 = object3;
            }
            catch (class_151 class_1513) {
                throw Freecam.a(class_1513);
            }
        }
        class_2885 class_28852 = (class_2885)object2;
        try {
            if (class_28852.method_12543() == null) {
                return;
            }
        }
        catch (class_151 class_1514) {
            throw Freecam.a(class_1514);
        }
        try {
            if (System.currentTimeMillis() - module_E42AA4.field502 > j) {
                return;
            }
        }
        catch (class_151 class_1515) {
            throw Freecam.a(class_1515);
        }
        Object object3 = class_28852.method_12543();
        try {
            if (((RusherhackImpl49)((Object)field479.field381)).field433().isLookingAt((class_3965)object3)) {
                return;
            }
        }
        catch (class_151 class_1516) {
            throw Freecam.a(class_1516);
        }
        object = RotationUtils.getRotations(((class_239)object3).method_17784());
        Globals.mc.field_1724.field_3944.method_52787(new class_2828.class_2831((float)object[3 & 4], (float)object[2 ^ 3], Globals.mc.field_1724.method_24828(), Globals.mc.field_1724.field_5976));
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Subscribe
    private void field425(EventMove object) {
        Freecam module_E42AA4 = object2;
        Object object2 = object;
        object = module_E42AA4;
    }

    @Subscribe
    private void method40(EventMouse$Key object) {
        block9: {
            int n;
            int n2;
            block8: {
                long l = a ^ 0x6DCFFF7A4E16L;
                String string = Search.field608();
                Freecam module_E42AA4 = object2;
                Object object2 = object;
                object = module_E42AA4;
                try {
                    try {
                        n2 = ((EventMouse$Key)object2).getAction();
                        n = 3 & 5;
                        if (string == null) break block8;
                        if (n2 == n) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw Freecam.a(class_1512);
                    }
                    n2 = ((EventMouse$Key)object2).getButton();
                    n = 2 ^ 3;
                }
                catch (class_151 class_1513) {
                    throw Freecam.a(class_1513);
                }
            }
            try {
                if (n2 == n) {
                    ((Freecam)object).field502 = System.currentTimeMillis();
                }
            }
            catch (class_151 class_1514) {
                throw Freecam.a(class_1514);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string117(EventInteract object) {
        block5: {
            Object object2;
            block4: {
                long l = a ^ 0x685E879A6449L;
                String string = Search.field608();
                Freecam module_E42AA4 = object3;
                Object object3 = object;
                object = module_E42AA4;
                try {
                    try {
                        object2 = object3;
                        if (string == null) break block4;
                        if (!(((EventInteract)object2).getTargetEntity() instanceof class_746)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Freecam.a(class_1512);
                    }
                    object2 = object3;
                }
                catch (class_151 class_1513) {
                    throw Freecam.a(class_1513);
                }
            }
            ((EventCancellable)object2).setCancelled((2 ^ 3) != 0);
        }
    }

    public Freecam() {
        super("Freecam", "Control the camera separately from the player", ModuleCategory.RENDER);
        long l = a ^ 0x566130EE0B83L;
        long unused0 = 0x20314BBB0006A1B0L ^ l;
        long unused1 = 0x7C8660194D015C8FL ^ l;
        Freecam module_E42AA4 = this;
        long unused2 = 0x3B1E9C317C0D9CA0L ^ l;
        this.invoke60 = new NumberSetting<Double>("Speed", 1.0, 0.1, 10.0);
        Freecam module_E42AA42 = this;
        long unused3 = 0x3C8721D29050CA25L ^ l;
        long unused4 = 0x5B7687D4961E62B9L ^ l;
        module_E42AA4.string34 = new BooleanSetting("Rotate", "Rotates when you try using a block", (3 & 4) != 0);
        Freecam module_E42AA43 = this;
        long unused5 = 0x4AFF578C7D1D842DL ^ l;
        long unused6 = 0x6099FCB86D76F936L ^ l;
        this.field329 = new BooleanSetting("Spectate", "Lets you spectate from any entity's POV", (2 & 5) != 0).onChange(object -> {
            block5: {
                block4: {
                    l = a ^ 0x53834EB8A63EL;                    String string = Search.field608();
                    module_E42AA4 = object2;                    Object object2 = object;
                    object = module_E42AA4;
                    try {
                        Object object3;
                        try {
                            object3 = object;
                            if (string == null) break block4;
                            if (((Freecam)object3).field407 == null) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw Freecam.a(class_1512);
                        }
                        Globals.mc.method_1504((class_1297)((Object)((invoke67)object).string150));
                        object3 = object;
                    }
                    catch (class_151 class_1513) {
                        throw Freecam.a(class_1513);
                    }
                }
                ((Freecam)object3).field407 = null;
            }
        });
        Freecam module_E42AA44 = this;
        Freecam module_E42AA45 = this;
        Freecam module_E42AA46 = this;
        Freecam module_E42AA47 = this;
        long unused7 = 0x7FD1154D7A29AAB1L ^ l;
        long unused8 = 0x5262649EB6C4F2D2L ^ l;
        module_E42AA47.method56 = new BindSetting("Control", "Temporarily control the player while this key is held", NullKey.INSTANCE);
        Freecam module_E42AA48 = this;
        long unused9 = 0x41DF966F83EEA84AL ^ l;
        module_E42AA47.method18 = new BooleanSetting("DisableOnDmg", 5 >> 3);
        Freecam module_E42AA49 = this;
        long unused10 = 0x50A4D322149ED387L ^ l;
        module_E42AA48.string109 = new BooleanSetting("Debug", 3 >> 2).setHidden((4 ^ 5) != 0);
        Freecam module_E42AA410 = this;
        module_E42AA46.field498 = new class_743(Globals.mc.field_1690);
        Freecam module_E42AA411 = this;
        module_E42AA46.field21 = new Rusherhack$126();
        module_E42AA46.field346 = null;
        module_E42AA45.field407 = null;
        ((invoke67)((Object)module_E42AA45)).string150 = null;
        module_E42AA44.field502 = 0L;
        field626 = module_E42AA44;
        Setting[] settingArray = new Setting[6];
        settingArray[3 >> 2] = this.invoke60;
        settingArray[3 & 5] = this.string34;
        settingArray[2] = this.field329;
        settingArray[3] = this.method56;
        settingArray[4] = this.method18;
        settingArray[5] = this.string109;
        module_E42AA44.registerSettings(settingArray);
    }

    @Subscribe
    private void field600(EventUpdate object) {
        Freecam module_E42AA4 = object2;
        Object object2 = object;
        object = module_E42AA4;
    }

    @Subscribe
    private void field41(EventLoadWorld object) {
        long l = a ^ 0x526966DF381EL;
        Freecam module_E42AA4 = object2;
        Object object2 = object;
        object = module_E42AA4;
        ((ToggleableModule)object).toggle();
    }

    @Subscribe
    private void field528(EventQuit object) {
        long l = a ^ 0xF7AFCA7093DL;
        Freecam module_E42AA4 = object2;
        Object object2 = object;
        object = module_E42AA4;
        ((ToggleableModule)object).toggle();
    }

    @Override
    public void onDisable() {
        CallSite callSite;
        long l;
        block9: {
            block10: {
                block8: {
                    class_310 class_3102;
                    String string;
                    block7: {
                        l = a ^ 0x7703B23E3CD7L;
                        string = Search.field608();
                        try {
                            try {
                                class_3102 = Globals.mc;
                                if (string == null) break block7;
                                if (Freecam.e("\u00f5", (Object)class_3102, (long)-4161248084236547137L, (long)l) != null) {
                                }
                                break block8;
                            }
                            catch (class_151 class_1512) {
                                throw Freecam.a(class_1512);
                            }
                            class_3102 = Globals.mc;
                        }
                        catch (class_151 class_1513) {
                            throw Freecam.a(class_1513);
                        }
                    }
                    try {
                        callSite = Freecam.e("\u00f5", (Object)class_3102, (long)-4158981969741431874L, (long)l);
                        if (string == null) break block9;
                        if (callSite != null) break block10;
                    }
                    catch (class_151 class_1514) {
                        throw Freecam.a(class_1514);
                    }
                }
                return;
            }
            Freecam.e("\u00ec", (Object)Globals.mc, (Object)Freecam.e("\u00f5", (Object)this, (long)-4158658227537373092L, (long)l), (long)-4159193513181105907L, (long)l);
            callSite = Freecam.e("\u00f5", (Object)Globals.mc, (long)-4158981969741431874L, (long)l);
        }
        Freecam.e("\u00ec", (Object)callSite, (int)-42069, (Object)((Object)class_1297.class_5529.field_26999), (long)-4158740411419214777L, (long)l);
        Freecam.e("\u00ec", (Object)((invoke67)((Object)this)).string150, (Object)((Object)class_1297.class_5529.field_26999), (long)-4144805006913069543L, (long)l);
        ((invoke67)((Object)this)).string150 = (string92)((Object)null);
        Freecam module_E42AA4 = this;
        Freecam.e("H", (Object)Freecam.e("\u00f5", (Object)Globals.mc, (long)-4161248084236547137L, (long)l), (class_744)module_E42AA4.field498, (long)-4157829162016595471L, (long)l);
        module_E42AA4.registerSettings(null);
    }

    @Subscribe
    private void string130(EventMouse$Key object) {
        block23: {
            class_239 class_2393;
            Object object2;
            block22: {
                class_239 class_2395;
                String string;
                block24: {
                    block21: {
                        int n;
                        int n2;
                        block20: {
                            block18: {
                                block19: {
                                    long l = a ^ 0x66DC4E167B60L;
                                    string = Search.field608();
                                    Freecam module_E42AA4 = object2;
                                    object2 = object;
                                    object = module_E42AA4;
                                    try {
                                        n2 = (((Boolean)((Freecam)object).field329.getValue()).booleanValue()) ? 1 : 0;
                                        if (string == null) break block18;
                                        if (n2 != 0) break block19;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Freecam.a(class_1512);
                                    }
                                    return;
                                }
                                n2 = ((EventMouse$Key)object2).getButton();
                            }
                            try {
                                try {
                                    n = 2;
                                    if (string == null) break block20;
                                    if (n2 == n) {
                                    }
                                    break block21;
                                }
                                catch (class_151 class_1513) {
                                    throw Freecam.a(class_1513);
                                }
                                n2 = ((EventMouse$Key)object2).getAction();
                                n = 5 >> 2;
                            }
                            catch (class_151 class_1514) {
                                throw Freecam.a(class_1514);
                            }
                        }
                        if (n2 == n) break block24;
                    }
                    return;
                }
                class_2393 = class_2395 = Globals.mc.field_1765;
                try {
                    try {
                        if (string == null) break block22;
                        if (!(class_2393 instanceof class_3966)) break block23;
                    }
                    catch (class_151 class_1515) {
                        throw Freecam.a(class_1515);
                    }
                    class_2393 = class_2395;
                }
                catch (class_151 class_1516) {
                    throw Freecam.a(class_1516);
                }
            }
            object2 = (class_3966)class_2393;
            try {
                if (!((class_3966)object2).method_17782().equals(Globals.mc.field_1724)) {
                    ((Freecam)object).field407 = ((class_3966)object2).method_17782();
                    Globals.mc.method_1504(((Freecam)object).field407);
                    return;
                }
            }
            catch (class_151 class_1517) {
                throw Freecam.a(class_1517);
            }
        }
        Globals.mc.method_1504((class_1297)((Object)((invoke67)object).string150));
    }

    @Subscribe
    private void string114(EventCancellableImpl18 object) {
        Object object2;
        block4: {
            block5: {
                long l = a ^ 0x102F5A276154L;
                String string = Search.field608();
                Freecam module_E42AA4 = object3;
                Object object3 = object;
                object = module_E42AA4;
                try {
                    try {
                        object2 = object;
                        if (string == null) break block4;
                        if (!((IKey)((Freecam)object2).method56.getValue()).isKeyDown()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Freecam.a(class_1512);
                    }
                    return;
                }
                catch (class_151 class_1513) {
                    throw Freecam.a(class_1513);
                }
            }
            ((EventCancellable)object3).setCancelled((5 >> 2) != 0);
            object2 = object;
        }
        ((class_1297)((Object)((invoke67)object2).string150)).method_5872(((EventCancellableImpl18)object3).invoke47(), ((EventCancellableImpl18)object3).string144());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void field549(EventPacket$Receive object) {
        int n;
        block8: {
            long l = a ^ 0x7D0BCE656D2CL;
            String string = Search.field608();
            Freecam module_E42AA4 = class_25962;
            class_2596<?> class_25962 = object;
            object = module_E42AA4;
            if (!((Boolean)((Freecam)object).method18.getValue()).booleanValue()) return;
            class_25962 = ((EventPacket)((Object)class_25962)).getPacket();
            try {
                try {
                    n = (class_25962 instanceof class_8143) ? 1 : 0;
                    if (string != null) {
                        if (n == 0) return;
                    }
                    break block8;
                }
                catch (class_151 class_1512) {
                    throw Freecam.a(class_1512);
                }
                n = ((class_8143)class_25962).comp_1267();
            }
            catch (class_151 class_1513) {
                throw Freecam.a(class_1513);
            }
        }
        try {
            if (n != Globals.mc.field_1724.method_5628()) {
                return;
            }
        }
        catch (class_151 class_1514) {
            throw Freecam.a(class_1514);
        }
        ((ToggleableModule)object).toggle();
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL)
    private void field162(EventRender2D var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 4[SWITCH]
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
    private void field238(EventImpl9 object) {
        long l = a ^ 0x404F8E4F4D7EL;
        Freecam module_E42AA4 = object2;
        Object object2 = object;
        object = module_E42AA4;
        ((ToggleableModule)object).toggle();
    }

    @Subscribe
    private void field434(EventCancellableImpl7 object) {
        long l = a ^ 0x6CD600C7B521L;
        Freecam module_E42AA4 = object2;
        Object object2 = object;
        object = module_E42AA4;
        ((EventCancellable)object2).setCancelled((3 >> 1) != 0);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4775;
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
                throw new RuntimeException("org/rusherhack/client/impl/Freecam", exception);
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
            Freecam.c[n2] = Freecam.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Freecam.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Freecam" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4067;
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
                throw new RuntimeException("org/rusherhack/client/impl/Freecam", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Freecam.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Freecam.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Freecam" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Freecam.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 16;
            case 2 -> 35;
            case 3 -> 45;
            case 4 -> 37;
            case 5 -> 51;
            case 6 -> 31;
            case 7 -> 2;
            case 8 -> 46;
            case 9 -> 21;
            case 10 -> 0;
            case 11 -> 41;
            case 12 -> 28;
            case 13 -> 26;
            case 14 -> 17;
            case 15 -> 58;
            case 16 -> 50;
            case 17 -> 40;
            case 18 -> 13;
            case 19 -> 8;
            case 20 -> 24;
            case 21 -> 27;
            case 22 -> 39;
            case 23 -> 15;
            case 24 -> 62;
            case 25 -> 12;
            case 26 -> 9;
            case 27 -> 48;
            case 28 -> 4;
            case 29 -> 43;
            case 30 -> 23;
            case 31 -> 47;
            case 32 -> 19;
            case 33 -> 59;
            case 34 -> 53;
            case 35 -> 7;
            case 36 -> 38;
            case 37 -> 52;
            case 38 -> 61;
            case 39 -> 63;
            case 40 -> 54;
            case 41 -> 3;
            case 42 -> 55;
            case 43 -> 60;
            case 44 -> 18;
            case 45 -> 22;
            case 46 -> 11;
            case 47 -> 34;
            case 48 -> 57;
            case 49 -> 6;
            case 50 -> 56;
            case 51 -> 20;
            case 52 -> 5;
            case 53 -> 42;
            case 54 -> 44;
            case 55 -> 1;
            case 56 -> 14;
            case 57 -> 30;
            case 58 -> 36;
            case 59 -> 29;
            case 60 -> 25;
            case 61 -> 32;
            case 62 -> 49;
            default -> 33;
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
        Freecam.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "];,\u0012qLA!.NkXQ\"e_oPW'?\u0012bI[g-YbMG;.\u0012nVV<'Y-m].,PfXP%.ql]G%.";
        objectArray[1] = Void.TYPE;
        Freecam.l[1] = "java/lang/Void";
        objectArray[2] = "K2h&\u007fyK2\u007fzsvQy\u007fdscV\b/1$&";
        objectArray[3] = "EH6+L\u0005EH!w@\n_\u0003!i@\u001fXrs7\u0018[";
        objectArray[4] = ">(\u0013@ \u0010\"2\u0011\u001c:\u000421Z\r>\f44\u0000@3\u00158t\u0011\u00187\u000b%)Z\r>\f44\u0000@;\u000b!/\u0000@\u0017\u001344\u0000#=\u0010\"?P%7\u001c";
        objectArray[5] = Integer.TYPE;
        Freecam.l[5] = "java/lang/Integer";
        objectArray[6] = "=\u0010\fvhB=\u0010\u001b*dM'[\u001b4dX *Ki5";
        objectArray[7] = "\r_`BX \r_w\u001eT/\u0017\u0014w\u0000T:\u0010e#X\u0003";
        objectArray[8] = "V\u001dH;8\\J\u0007Jg\"HZ\u0004\u0001v%[\\A\\p>]P\u0001H;\u0019LM\u001bF{-";
        objectArray[9] = "$\u001bO#Hw/\u0014^l)y$\u001fZ6";
        objectArray[10] = "!pm`x~=jo<bj-i$-fb+l~`cf>n$\u02d2";
        objectArray[11] = "v\u0002\u0018*#\u0007j\u0018\u001av9\u0013z\u001bQg>\u0000|^\fa%\u0006p\u001e\u0018*\u0013\u001dv\u001c\u001ae?!|\u0004\u000bm?\u0015";
        objectArray[12] = "\u001e\r\f)\u001e\u001b\u0002\u0017\u000eu\u0004\u000f\u0012\u0014Ed\u0000\u0007\u0014\u0011\u001f)\u0005\u0003\u0001\u0013E\u03fd";
        objectArray[13] = Boolean.TYPE;
        Freecam.l[13] = "java/lang/Boolean";
        objectArray[14] = "O\u0012l\u0016\\(S\bnJF<C\u000b%[B4E\u000e\u007f\u0016G0P\f%\u0348";
        objectArray[15] = "Tri\u001aJv_}xU7nLzq\u001c";
        objectArray[16] = "\u000f\b8Vy]\u0004\u0007)\u0019\u0015^\n\u0005+V9";
        objectArray[17] = "\u001c\rA)[[\u001c\rVuWT\u0006FVkWA\u00017\u00042\u0007";
        objectArray[18] = "9\u001aJm^#%\u0000H1D75\u0003\u0003 @?3\u0006YmM&?Fj/C47\u0004^";
        objectArray[19] = "Yli\u001e\u0002`Yl~B\u000eoC'~\\\u000ezDV/\u0003V";
        objectArray[20] = "i\u0014U\u0010s=u\u000eWLi)e\r\u001c]m!c\bF\u0010`8oHT[`<s\u0014W\u0010l'b\u0013^[/\u0005i\u0002GRd\u000bg\u0012WYn:\u007f";
        objectArray[21] = ";4\u0010\u001aHT0;\u0001U\"W$7\n\u001e";
        objectArray[22] = Double.TYPE;
        Freecam.l[22] = "java/lang/Double";
        objectArray[23] = "\u0013+9D2\u001f\u000f1;\u0018(\u000b\u001f2p\t,\u0003\u00197*D!\u001a\u0015w-\u000f4\u001e\u001579D\u0002\u0003\u0012=\r\u000f4\u001e\u001579";
        objectArray[24] = "\u0010N)y\u001dY\fT+%\u0007M\u001cW`4\u0000^\u001a\u0012-8\u0002A\u001eR*y\nT\u001cY>#\u0006C\u0011O`\u0013\u0006_\u000f]:4\u0007i\u0007_+'\u001bE\u0010R";
        objectArray[25] = "/\u0000az\u001e&/\u0000v&\u0012)5Kv8\u0012<2:&eF";
        objectArray[26] = Long.TYPE;
        Freecam.l[26] = "java/lang/Long";
        objectArray[27] = "^2TQlGB(V\rvSR+\u001d\u001cr[T.GQ\u007fBXnU\u001a\u007fFD2VQs]U5_\u001a0\u007f^$F\u0013{";
        objectArray[28] = "TE]{%n}|Aa'2ghQbl#`{W'1%{}[g%n\\lF}+.h2";
        objectArray[29] = "\u0016=M6Pf\n'OjJr\u001a$\u0004{Ma\u001caY}Vg\u0010!M6lf\u0014-Ojqv\r;CvE";
        objectArray[30] = "\u0012\\<\u0003\u007f\u0015\fT&L7\u0015\u0016^>\u000b>\u000eV~%\f\"\u0015\u0015X8";
        objectArray[31] = "\u0014\u0006\u0002;R@\b\u001c\u0000gHT\u0018\u001fKvOG\u001eZ\u0007|NQU\u001f\u0000l\u000e{\u000e\u0018\t^EL";
        objectArray[32] = "Ff\u0011\u0011 zZ|\u0013M:nJ\u007fX\\=}L:\u0013I7a]:\u0005J0|Jf\u001f]7!za\u0014L1}@v\u0013M\u0010nZq";
        objectArray[33] = "\u001a\u0011?\u001d:V\u001a\u0011(A6Y\u0000Z(_6L\u0007+}\u0000c";
        objectArray[34] = "\"\u00132]g'\"\u0013%\u0001k(8X%\u001fk=?)tF3x";
        objectArray[35] = "\u0001R\t\u0010zi\u001dH\u000bL`}\rK@]du\u000bN\u001a\u0010il\u0007\u000e\u001dG{h\u000bM@wZs\u001aA\u001aWgr#A\u0000_oy\u001c";
        objectArray[36] = "\u0005\u0010j[\u0013~\u0005\u0010}\u0007\u001fq\u001f[}\u0019\u001fd\u0018*-LH\"";
        objectArray[37] = "PT^\u0011<8[[O^A-IAM\u001d";
        objectArray[38] = "\u001bYyw#Z\u0007C{+9N\u0017@0:=F\u0011Ejw0_\u001d\u0005{/4A\u0000X074[\u0003Dl2\u007fj\u0002Np-\u0001N\u0017@{-";
        objectArray[39] = " \u0011(\u0006GM \u0011?ZKB:Z?DKW=+n\u001c\u0019";
        objectArray[40] = "\u0000YLh\"q\u001cCN48e\f@\u0005%<m\nE_h1t\u0006\u0005^29h\u001c\u0005y)$e\u001bBD(\u0005p\u0006GX";
        objectArray[41] = "`\u0005";
        objectArray[42] = "\u000f\u001c\u00005u#\u0013\u0006\u0002io7\u0003\u0005Ixk?\u0005\u0000\u00135\u0458";
        objectArray[43] = "\u00049u,<_\u0018#wp&K\b <a\"C\u000e%f,'G\u001b'<\u0156";
        objectArray[44] = "N\u0005\\[\u0016,N\u0005K\u0007\u001a#TNK\u0019\u001a6S?\u001aMCp";
        objectArray[45] = "uH\\1\\(iR^mF<yQ\u0015|A/\u007f\u0014Yv@94Q^f\u0000\u0014Q_B";
        objectArray[46] = "[au/\u0019)G{ws\u0003=Wx<b\u00075Q}f/\n,]=ww\u000e2@`<q\u0007=Mv`/.*Q}fH\u0005(Qasb\u001f";
        objectArray[47] = "v^%#I0jD'\u007fS$zGlnT7|\u0002'{^+m\u00026tK 7i4hU1ZM,n^)uM a^";
        objectArray[48] = "a\u0013(0.sa\u0013?l\"|{X?r\"i|)d/w)";
        objectArray[49] = "Xo;f#WXo,:/XB$,$/MEUy{v";
        objectArray[50] = "$\u001e[\u0006C\u00148\u0004YZY\u0000(\u0007\u0012K^\u0013.BY^T\u000f?BO\\P\u0006.Bo\\P\u0006.";
        objectArray[51] = "-\u0015=\u0006\u0018|1\u000f?Z\u0002h!\ftK\u0006`'\t.\u0006\u000by+I?^\u000fg6\u0014tZ\u000fg&\u0002(\u0006/\u007f'\t.z\u000fg&\u0002(\u001a.";
        objectArray[52] = "P972\u0010fL#5n\nr\\ ~\u007f\u000ezZ%$2\u000b~O'~\u04ac";
        objectArray[53] = "zY";
        objectArray[54] = "60#nl\u0003**!2v\u0017:)j#r\u001f<,0nw\u001b).j\u0010";
        objectArray[55] = "r-?\u0005TGr-(YXHhf(GX]o\u0017z\u001b\b\u0016)";
        objectArray[56] = "V^\u0015+a\rV^\u0002wm\u0002L\u0015\u0002im\u0017KdV18";
        objectArray[57] = "\u001eT5rB\u0002\u001eT\".N\r\u0004\u001f\"0N\u0018\u0003nvh\u001c";
        objectArray[58] = "AA(Iu)][*\u0015o=MXa\u0004k5K];If,G\u001d:\u0013n0]\u001d\f\u000ff({G&\u000bt";
        objectArray[59] = "\tGDb\u0000\n\tGS>\f\u0005\u0013\fS \f\u0010\u0014}\u0001~TTCA\\-\u001e\u00108\u0017\u0005~T";
        objectArray[60] = "y}Q}\u0011\u000eegS!\u000b\u001aud\u00180\u000f\u0012saB}\n\u0016fc\u00186\u0015\u001ex{E}\u0004\u001a{j\u0018\u0384";
        objectArray[61] = "\\&\u007f\u001a\u000e&\u001fgv\u001f`r\r*pC\f@]h*\u0014`,\u0000g)]\u001epY7z$";
        objectArray[62] = "\u0018u\u001cFH(Gw\u0015Uw0LpDX\u001b\u0002\u00183\u001b\u000fMU\u001b3\u0019@\u00054\\7_\u0003w";
        objectArray[63] = "i\u0007H\u0000[F1F\rQ\u0012!>\\\u001f\\\u0006vm\u0001K\u0005W!i\u0007OF\u0012K6P\u000eXR";
        objectArray[64] = ";\u0006\u001emE[\u007f\u000eBitT>,Iu8R:\t$5\u0013R.\u0013\u0018fEXyo";
        objectArray[65] = "GpFmPi\u001b1Yc\r\u0010\u0556MX{\u001es@3Vm\\-~";
        objectArray[66] = "l\f@s%HiMP7\u0014\bkPO!S\u0018\u0002ZT3wH|TBq)vl\f@s%HiMP7\u0014";
        objectArray[67] = "1+k^\u0001G<>$\u0006fJa.EU\u0002XaR%^WZ2k'N\u001eH\f";
        objectArray[68] = "&K=`\u001a#,\rgy~t1V\u007fKG%h\f\u0007'\u001e.oJy{G~<3";
        objectArray[69] = "n-'Z`S2l8T=*\u0273\u00109L.Iin7Zl\u0017W";
        objectArray[70] = "hU~Y?\u0004=\u0001a\u0002\u0003\u0443W[v_`\u0002'\r0Tj";
        objectArray[71] = " \u001cFw\u0000-c\u001b\u0006l1{4\u0004b~Zw4\u0004:qCl!\u0005\u0002sNrhx";
        objectArray[72] = "X\u00030pW\u001c\u001bB9u9H\t\u000f?)Uz^Oot\t-U\u00148%E\u0011\u0006B2r9";
        objectArray[73] = "Hz\u001e@\b;InDHh/\u0015{\u0018J?xJ&C&\u0019.\u0011k\u0002D\u0002+\u000f{";
        objectArray[74] = "\u0015_2HmQ@\u000b-\u0013Q\u04b3*\u000f\u007fKoKL\u0002.Ek";
        objectArray[75] = "3*f\b?\nh'\u007f\u001a]\u001b>,g\u00064\u0017\u0007\"g\u00160qh,d\u0000!M;znW]";
        objectArray[76] = "g=r(\u0002w|8l8|p{.w2\u0010B,c+h|.vc.,\u0002r/3}UE)ihr/\u001e)v hU\u0004qocr3\u000eshR";
        objectArray[77] = "@%>&9&\u0015q!}\u0005\u03d9\u007f.p}z-\u001eit;9";
        objectArray[78] = "mf\u000bv\"o; \u0000|]x4T\u000b|;p?\u001f\u000f|fgo|Sq |R \u0012u>`\"vT~4\u001f";
        objectArray[79] = "\u001fgv\tKn\u000e\u007fz\u001bq\u041bc~t\bJc\b{r\u0007I\u0003";
        objectArray[80] = " ~Klt9/}\\~E#2{qj#32c^n)Xn`]h9d=6W?E ;~\u000bf#*9y:";
        objectArray[81] = "d\u0000\b}ew;WIc%\u001d3[XgqJ`\u0006\r2-\u001dd\u0000\b}ew;WIc%";
        objectArray[82] = "{\u0000=tp}z\u0014g|\u0010i&\u0001;~G>xRb\u0012|j8\u0016$-zv6\u0006";
        objectArray[83] = "|KEX?7uIT\u0001EbwYO])P'\u001f\u0010\nz\u0007|WWB8?~ZI\u000bE\u007f~\\\u001e_#u|[/";
        objectArray[84] = ".lO]<1`\u007fS\\V)ssQ[:\u001b#?\n\fVw~>\bE(+'n[<.(g>TZ$*`\u000f";
        objectArray[85] = "T\u001b=\u0013JJ\u0001O\"Hv\u054bk\u0015}\u0004\u0010\u000f\u0012@)\u001bK";
        objectArray[86] = "/r5\u0006j\\z&*]V\u029f\u0010|=\u00005Z`*{\u000b?";
        objectArray[87] = "Y\"FA p\u0002/_SBuZ'^O\u0005e3rDE)w\u000f!\u0012O~\u000bY\"FA p\u0002/_SB";
        objectArray[88] = "3\te5)N<\u001e!)FI8\u0018\u007f5/JBO~b\u007fW<\u0013'2,.";
        objectArray[89] = "j8,J \u001b)y%OND7%'\u0018\u0019\u0011gqxtw\u0010&r>\u001frG,.9";
        objectArray[90] = "h/P2\u001dB={Oi!\u04beW'\u001a2QZ%qY1\\A";
        objectArray[91] = "\u0012\u0004m/u\u0000^Bh]l^AVw0\u0010AJ@\"8vKHG\u0013";
        objectArray[92] = "5@'\u007f\t\u001bn@87\u0013ab\u001d5!\u000066Bit]a5@'\u007f\t\u001bn@87\u0013";
        objectArray[93] = "\u0000\u001c\u00052\u0011\u0012Z_O:k)\"=bB-#)fZqPQ\u001e\u001c\u00002\u001aY";
        objectArray[94] = "6H~\u0004Fd`\u000eu\u000e9odM^\u0006UxdW\u001eV^sbM\"\u0005\by51!\u001eYwvAwXR}\t";
        objectArray[95] = "V85Qa\u0013G 9C[\u03b6* m\u000e8DG1u\u0002*";
        objectArray[96] = "2,\u0003Fd`t-C\u0012<\f\u00c9\u0014\u0001\u001b;hf}[\u001cgvh";
        objectArray[97] = "VF%]sPP\u0007fCB\u00053\u0011#]0KV\u00027_!)Z\u0002;M LI\u00169\\B";
        objectArray[98] = "b\"Uy\u0003!tz\u000fh`4r9Q~\f\u0006&\u007f\f%[Qg|\u0000wP#t,\t``";
        objectArray[99] = "\b\u0014gC\u0007\u0015T\u0002lZ~\u0010\u0014/dA\u001d\u0010\t\u0004JZ~\tVZm\u0016\f\u001a\u0006Sz&O\u0016\b\u0000\u007f\u001a\u001c@\u0002W\u0003";
        objectArray[100] = "Pb\u0005|\u0000AI&Z~kICahe\u0011ICayj\u0017GRl46T\u001bQoUqP]\u0012\u001d";
        objectArray[101] = "3\u0006\u0001d-\u0014 \u0012\u0003uO\u000f3\u0018\u001e{\b\u001fZB\u0001'0Oc@\u0011n\"q3\u0006\u0001d-\u0014 \u0012\u0003uO";
        objectArray[102] = "'|2\u001a\u0016@'+#\u001fgTq=\u0000\u0012\u001bZ{'IB\u0007\n%87\u001e^ZvA";
        objectArray[103] = "\u001b\u0018?\u000ekFNL UW\u00f7$\u0010tRo\u000eCH5\u0017>G";
        objectArray[104] = "\u0012wmh.JQ6dm@\u0015Ojf:\u0017F\u001f8<Vq\u001cIl~j\"JC;";
        objectArray[105] = "1]#v\u0001A0Iy~aUl\\%|6\u00022\u000b}\u0010]Kb\u000f/!\u001e\nk\n";
        objectArray[106] = ">iS~bRk=L%^\u03c4\u0001b\u001d%!Y`%\u0019cb";
        objectArray[107] = "Z\u0001(\u001b\u000f\u0014\u000fU7@3\u0500e^+\u0014U\u0017\u0014Q+\u0004T";
        objectArray[108] = "mNU\u0011\u0001u*J\u0013Rsy.\f\u0001\n\b\u0014i\u0013Y\u0011M-k\u0003\u0010\u0003s%0\u0016\u0003\u0012Ovf\u001cTn";
        objectArray[109] = "Uc\u001e!\u0001\u001eHj\u00164~\u000e:x\u0003/\f@_k\u0017-\u001d\"Sk\u001b?\u001cG@\u007f\u0019.~";
        objectArray[110] = "\u00020A@\u001c\u0011\u0002gPEm\u0005Tqp^\u0011\u0016^k:\u0018\r[\u0000tDDT\u000bS\r";
        objectArray[111] = ".B`d\u0002B=\u0012is2U;\u00071m^goDn:\u000e0,E6:P\f4\u00184u2";
        objectArray[112] = "=f0#6c&c.3Hd!u59$Vq2eau\u0001v6h!:`12.bHy(pd;.s*wU";
        objectArray[113] = "`0y3\u001e'#qp6p{%=\u007fi\u000b\u0016b\"'rN/`2n`p';'}qLtm-*\r";
        objectArray[114] = "eT`\u0016o\u00077\u0004q\u0011\u0014\u001cjP`\u0004h\u000b}dl\u0003h\u0007aPz\u007fv\u001b8\u00069\u0015{\n<\u0003\u0001\u0007p\u001f6Zg\rr\u0018\u0007";
        objectArray[115] = "+Is\u0012F\u001f~\u001dlIz\u01f9\u0014G{\u0014\u0019\u0019d\u0011=\u001f\u0013";
        objectArray[116] = "\u0010,\u001fe_kEx\u0000>c{/w\u0011{\u001e\"Vz\u000bl\u001d\u0012Eb\u0016~SkHx\u0001}c";
        objectArray[117] = "`ZZ`+PaN\u0000hKO1JXa'}e\u000b\u0006>K\u0010c\u000bGt*WgM\u0004\u0006";
        objectArray[118] = "SB\u001e\u0005RQRVD\r2N\u0002R\u001c\u0004^|V\u0013D_2\u0011P\u0013\u0003\u0011SVTU@cJO\u0016\u001f\u0019\u0005@M\u0011.";
        objectArray[119] = "S\u0006\u0003w\u000b\u0006\u0001\b\t7{:s\u007f=\u000b!`S\u0006\u0003w\u000b\u0006\u0001\b\t7";
        objectArray[120] = "\u0002l\u0019HCtL\u007f\u0005I)l_s\u0007NE^\u000f?X\u0013)gTp\u0004\u0017WiB2Z)GoMlYWIy\u000f2gQMp\u0003j\u0001[Ow2";
        objectArray[121] = "\u001bH\u0007Edw\u000e\t\u0016\u0006Y-\u001f\u0002\u0013\u0015?:>\u0019\f\u0015\u001c'\u0006\u001c\b\u0003Y'^\u001dW\u001b?*\u000f\u0013Sx";
        objectArray[122] = "pQDg\f\t%\u0005[<0\u053aOPV\u007fQ\u001a2\u001eEcP";
        objectArray[123] = "C~'\u0013Z8P> S'\u0518*.4NU5O= LDW";
        objectArray[124] = "|)\u0007\"\u001fG)}\u0018y#\u01f0C'\u000f$@A3qI/J";
        objectArray[125] = "L_6\u0006},\u000f\u001e?\u0003\u0013s\u0011B=TD&A\u0013e8us\u001aM#\b|q\u000b\u0014";
        objectArray[126] = "f9\u001e2bwg-D:\u0002c;8\u00188U4ddDTbn;e\u0015l:l'4";
        objectArray[127] = "\u001b*+/<v\u0018$v-\u0002$\u0004:\u00150k$\u0004F?1y-\u0006&0&=1i";
        objectArray[128] = "5\u0019d%\u000e9)\u00168k|f#[Y<\u0000`2Fd=\u0007\t4\u0019dk\u001e5,Df$|r*V;j\rp3I:[";
        objectArray[129] = "5v?tJ\u0010`\" /v\u02e1\n$**\u0006\u000428.w\f";
        objectArray[130] = "\u0005r\u001c^xXKa\u0000_\u0012@Xm\u0002X~r\b/_\u0007\u0012\u001c\tnXZhG\tq\u0010@\u0012]QhSZtWSob";
        objectArray[131] = "Qo\u000e\u0002H\u0016\u0010k\u000f\u000b^.\u0010)\u000e\u0016X.\u0001)\r\u0002FK\u0012=\u000f\u0013$V\f*^\u0015B\\\u000e-o";
        Object[] objectArray2 = objectArray;
        objectArray[132] = "\tfOqo\u001d\u000b|Ue\n\u0003\t\u0017\u0018`h\u0000\u0002m\u0019t2\b";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Freecam.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                Freecam.k[n] = clazz = Class.forName(Freecam.l[n]);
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
        Field field = Freecam.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Freecam.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Freecam.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = Freecam.l[n];
            int n2 = string.indexOf(8);
            Class clazz = Freecam.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Freecam.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Freecam.o(clazz3, string2, clazz2)) != null) {
                    Freecam.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Freecam.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Freecam.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Freecam.D(663736127473346L, 0L);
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
        Method method = Freecam.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Freecam.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Freecam.C(l, l2);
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
                String string2 = Freecam.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = Freecam.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Freecam.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Freecam.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Freecam.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Freecam.D(663736127473346L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Freecam.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Freecam.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Freecam.D(663736127473346L, 0L);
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
            if (c == '\u00f5' || c == 'H' || c == 'i' || c == '\u00f8') {
                field = Freecam.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Freecam.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Freecam.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Freecam" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Freecam.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Freecam.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Freecam.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

