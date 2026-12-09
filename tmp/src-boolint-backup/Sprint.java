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
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.player.EventTravel$Action;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.client.impl.RotationManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoWalk;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.Safewalk;
import org.rusherhack.client.impl.events.game.Game;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Sprint
extends ToggleableModule {
    private final BooleanSetting field138;
    private float field637;
    private final BooleanSetting decrypt8;
    private PlayerInput field98;
    public static Sprint invoke6;
    private final BooleanSetting field373;
    private int f;
    public final BooleanSetting string26;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] g;
    private static final String[] i;

    @Subscribe
    private void method43(EventPlayerUpdate object) {
        block44: {
            Object object2;
            block45: {
                block46: {
                    Object object3;
                    block47: {
                        Setting[] settingArray;
                        block43: {
                            block42: {
                                boolean bl;
                                block41: {
                                    block39: {
                                        block40: {
                                            long l = a ^ 0x592B7681160FL;
                                            settingArray = ElytraFly.field22();
                                            Sprint module_1ECB3E = object4;
                                            Object object4 = object;
                                            object = module_1ECB3E;
                                            try {
                                                try {
                                                    bl = ((Sprint)object).field243();
                                                    if (settingArray == null) break block39;
                                                    if (!bl) {
                                                    }
                                                    break block40;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw Sprint.a(class_1512);
                                                }
                                                ((Sprint)object).f = 2 & 5;
                                                return;
                                            }
                                            catch (class_151 class_1513) {
                                                throw Sprint.a(class_1513);
                                            }
                                        }
                                        bl = ((IMixinLocalPlayer)((Object)Globals.mc.field_1724)).invokeCanStartSprinting();
                                    }
                                    try {
                                        try {
                                            try {
                                                if (settingArray == null) break block41;
                                                if (!bl) break block42;
                                            }
                                            catch (class_151 class_1514) {
                                                throw Sprint.a(class_1514);
                                            }
                                            object2 = object;
                                            if (settingArray != null) {
                                            }
                                            break block43;
                                        }
                                        catch (class_151 class_1515) {
                                            throw Sprint.a(class_1515);
                                        }
                                        bl = (Boolean)((Sprint)object2).field138.getValue();
                                    }
                                    catch (class_151 class_1516) {
                                        throw Sprint.a(class_1516);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            if (bl) break block42;
                                            object2 = object;
                                            if (settingArray != null) {
                                            }
                                            break block43;
                                        }
                                        catch (class_151 class_1517) {
                                            throw Sprint.a(class_1517);
                                        }
                                        if (((Boolean)((Sprint)object2).string26.getValue()).booleanValue()) {
                                        }
                                        break block42;
                                    }
                                    catch (class_151 class_1518) {
                                        throw Sprint.a(class_1518);
                                    }
                                    Globals.mc.field_1724.method_5728((5 >> 2) != 0);
                                }
                                catch (class_151 class_1519) {
                                    throw Sprint.a(class_1519);
                                }
                            }
                            object2 = object;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (settingArray == null) break block44;
                                                        if (((Sprint)object2).field98 == null) break block45;
                                                    }
                                                    catch (class_151 class_15110) {
                                                        throw Sprint.a(class_15110);
                                                    }
                                                    object2 = object;
                                                    if (settingArray != null) {
                                                    }
                                                    break block44;
                                                }
                                                catch (class_151 class_15111) {
                                                    throw Sprint.a(class_15111);
                                                }
                                                if (!((Sprint)object2).field98.hasHorizontalInput()) break block45;
                                            }
                                            catch (class_151 class_15112) {
                                                throw Sprint.a(class_15112);
                                            }
                                            object3 = object;
                                            if (settingArray != null) {
                                            }
                                            break block46;
                                        }
                                        catch (class_151 class_15113) {
                                            throw Sprint.a(class_15113);
                                        }
                                        if (!((Boolean)((Sprint)object3).string26.getValue()).booleanValue()) break block47;
                                    }
                                    catch (class_151 class_15114) {
                                        throw Sprint.a(class_15114);
                                    }
                                    object3 = object;
                                    if (settingArray != null) {
                                    }
                                    break block46;
                                }
                                catch (class_151 class_15115) {
                                    throw Sprint.a(class_15115);
                                }
                                if (!((Boolean)((Sprint)object3).field138.getValue()).booleanValue()) break block47;
                            }
                            catch (class_151 class_15116) {
                                throw Sprint.a(class_15116);
                            }
                            Object object5 = object4;
                            ((EventPlayerUpdate)object5).setYaw(((Sprint)object).field136(((EventPlayerUpdate)object5).getYaw()));
                        }
                        catch (class_151 class_15117) {
                            throw Sprint.a(class_15117);
                        }
                    }
                    object3 = object;
                }
                ((Sprint)object3).f += 5 >> 2;
                return;
            }
            object2 = object;
        }
        ((Sprint)object2).f = 3 >> 2;
    }

    public boolean field243() {
        Object object;
        block32: {
            block33: {
                boolean bl;
                block34: {
                    long l = a ^ 0x466136CFF49FL;
                    Setting[] settingArray = ElytraFly.field22();
                    try {
                        if (Sprint.d("\u00ca", (Object)Globals.mc, (long)5470094712690964391L, (long)l) == null) {
                            return (3 ^ 3) != 0;
                        }
                    }
                    catch (class_151 class_1512) {
                        throw Sprint.a(class_1512);
                    }
                    try {
                        block35: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        object = ((RotationManagerImpl)((Object)Sprint.d("\u00ee", (Object)field479.field381, (long)5472960770124575063L, (long)l))).field344();
                                                                        if (settingArray == null) break block32;
                                                                        if (!object) {
                                                                        }
                                                                        break block33;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw Sprint.a(class_1513);
                                                                    }
                                                                    object = Sprint.d("\u00ee", (Object)Sprint.d("\u00ca", (Object)Globals.mc, (long)5470094712690964391L, (long)l), (long)5473790766029361765L, (long)l);
                                                                    if (settingArray == null) break block32;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw Sprint.a(class_1514);
                                                                }
                                                                if (!object) {
                                                                }
                                                                break block33;
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw Sprint.a(class_1515);
                                                            }
                                                            object = Safewalk.string133();
                                                            if (settingArray == null) break block32;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw Sprint.a(class_1516);
                                                        }
                                                        if (!object) {
                                                        }
                                                        break block33;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw Sprint.a(class_1517);
                                                    }
                                                    bl = (Boolean)this.field373.getValue();
                                                    if (settingArray == null) break block34;
                                                }
                                                catch (class_151 class_1518) {
                                                    throw Sprint.a(class_1518);
                                                }
                                                if (!bl) {
                                                }
                                                break block35;
                                            }
                                            catch (class_151 class_1519) {
                                                throw Sprint.a(class_1519);
                                            }
                                            object = Sprint.d("\u00ee", (Object)Sprint.d("\u00ca", (Object)Globals.mc, (long)5470094712690964391L, (long)l), (long)5470002729816613318L, (long)l);
                                            if (settingArray == null) break block32;
                                        }
                                        catch (class_151 class_15110) {
                                            throw Sprint.a(class_15110);
                                        }
                                        if (!object) {
                                        }
                                        break block33;
                                    }
                                    catch (class_151 class_15111) {
                                        throw Sprint.a(class_15111);
                                    }
                                    object = Sprint.d("\u00ee", (Object)Sprint.d("\u00ca", (Object)Globals.mc, (long)5470094712690964391L, (long)l), (long)5469745625444888732L, (long)l);
                                    if (settingArray == null) break block32;
                                }
                                catch (class_151 class_15112) {
                                    throw Sprint.a(class_15112);
                                }
                                if (object) break block33;
                            }
                            catch (class_151 class_15113) {
                                throw Sprint.a(class_15113);
                            }
                        }
                        bl = true;
                    }
                    catch (class_151 class_15114) {
                        throw Sprint.a(class_15114);
                    }
                }
                return bl;
            }
            object = false;
        }
        return object;
    }

    public boolean string148() {
        int n;
        block21: {
            int n2;
            block22: {
                boolean bl;
                block23: {
                    Setting[] settingArray;
                    block19: {
                        block20: {
                            long l = a ^ 0x42805CA6ECC4L;
                            settingArray = ElytraFly.field22();
                            try {
                                try {
                                    n = (this.field243()) ? 1 : 0;
                                    if (settingArray == null) break block19;
                                    if (n == 0) {
                                    }
                                    break block20;
                                }
                                catch (class_151 class_1512) {
                                    throw Sprint.a(class_1512);
                                }
                                return (2 & 5) != 0;
                            }
                            catch (class_151 class_1513) {
                                throw Sprint.a(class_1513);
                            }
                        }
                        n = (PlayerUtils.getInput().hasHorizontalInput()) ? 1 : 0;
                    }
                    try {
                        block24: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (settingArray == null) break block21;
                                                if (n != 0) {
                                                }
                                                break block22;
                                            }
                                            catch (class_151 class_1514) {
                                                throw Sprint.a(class_1514);
                                            }
                                            bl = (Boolean)this.field138.getValue();
                                            if (settingArray == null) break block23;
                                        }
                                        catch (class_151 class_1515) {
                                            throw Sprint.a(class_1515);
                                        }
                                        if (bl) {
                                        }
                                        break block24;
                                    }
                                    catch (class_151 class_1516) {
                                        throw Sprint.a(class_1516);
                                    }
                                    n2 = this.f;                                    n2 = 3 >> 1;
                                    if (settingArray == null) break block21;
                                }
                                catch (class_151 class_1517) {
                                    throw Sprint.a(class_1517);
                                }
                                if (n <= n2) break block22;
                            }
                            catch (class_151 class_1518) {
                                throw Sprint.a(class_1518);
                            }
                        }
                        bl = true;
                    }
                    catch (class_151 class_1519) {
                        throw Sprint.a(class_1519);
                    }
                }
                return bl;
            }
            n2 = 0;            n2 = 1;
        }
        return n != 0;
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void decode8(Game var1_1) {

    }
    @Subscribe
    private void string143(EventInputTick object) {
        block38: {
            boolean bl;
            block40: {
                Setting[] settingArray;
                block39: {
                    boolean bl2;
                    block37: {
                        boolean bl3;
                        block34: {
                            block36: {
                                long l = a ^ 0x393FF2B04729L;
                                Sprint module_1ECB3E = object2;
                                Object object2 = object;
                                object = module_1ECB3E;
                                object2 = ((EventInputTick)object2).getInput();
                                settingArray = ElytraFly.field22();
                                try {
                                    block35: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    Object object3 = object2;
                                                                    ((Sprint)object).field98 = ((PlayerInput$Builder)object3).build();
                                                                    bl3 = ((PlayerInput$Builder)object3).forward();
                                                                    if (settingArray == null) break block34;
                                                                    if (!bl3) {
                                                                    }
                                                                    break block35;
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw Sprint.a(class_1512);
                                                                }
                                                                bl3 = ((PlayerInput$Builder)object2).backwards();
                                                                if (settingArray == null) break block34;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw Sprint.a(class_1513);
                                                            }
                                                            if (!bl3) {
                                                            }
                                                            break block35;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw Sprint.a(class_1514);
                                                        }
                                                        bl3 = ((PlayerInput$Builder)object2).left();
                                                        if (settingArray == null) break block34;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw Sprint.a(class_1515);
                                                    }
                                                    if (!bl3) {
                                                    }
                                                    break block35;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw Sprint.a(class_1516);
                                                }
                                                bl3 = ((PlayerInput$Builder)object2).right();
                                                if (settingArray == null) break block34;
                                            }
                                            catch (class_151 class_1517) {
                                                throw Sprint.a(class_1517);
                                            }
                                            if (!bl3) break block36;
                                        }
                                        catch (class_151 class_1518) {
                                            throw Sprint.a(class_1518);
                                        }
                                    }
                                    bl3 = true;
                                    break block34;
                                }
                                catch (class_151 class_1519) {
                                    throw Sprint.a(class_1519);
                                }
                            }
                            bl3 = false;
                        }
                        bl2 = bl3;
                        try {
                            try {
                                bl = (Boolean)((Sprint)object).string26.getValue();
                                if (settingArray == null) break block37;
                                if (bl) {
                                }
                                break block38;
                            }
                            catch (class_151 class_15110) {
                                throw Sprint.a(class_15110);
                            }
                            bl = (Boolean)((Sprint)object).field138.getValue();
                        }
                        catch (class_151 class_15111) {
                            throw Sprint.a(class_15111);
                        }
                    }
                    try {
                        if (settingArray == null) break block39;
                        if (!bl) break block38;
                    }
                    catch (class_151 class_15112) {
                        throw Sprint.a(class_15112);
                    }
                    bl = bl2;
                }
                try {
                    try {
                        if (settingArray == null) break block40;
                        if (bl) {
                        }
                        break block38;
                    }
                    catch (class_151 class_15113) {
                        throw Sprint.a(class_15113);
                    }
                    bl = ((Sprint)object).field243();
                }
                catch (class_151 class_15114) {
                    throw Sprint.a(class_15114);
                }
            }
            try {
                if (bl) {
                    Object object4 = object;
                    ((Sprint)object4).field637 = ((Sprint)object4).field560(((Sprint)object4).field98);
                    ((PlayerInput$Builder)object2).forward((2 ^ 3) != 0).backwards((3 >> 2) != 0).left((3 & 4) != 0).right((2 & 5) != 0);
                }
            }
            catch (class_151 class_15115) {
                throw Sprint.a(class_15115);
            }
        }
    }

    public Sprint() {
        super("Sprint", "Automatically sprint", ModuleCategory.MOVEMENT);
        long l = a ^ 0x742FEC5AEBFBL;
        long unused0 = 0x8B7F6320E609F9EL ^ l;
        long unused1 = 0x637D8A5CF3603AEAL ^ l;
        Sprint module_1ECB3E = this;
        long unused2 = 0x628EE0807D5BD769L ^ l;
        this.field373 = new BooleanSetting("Water", (3 & 4) != 0);
        Sprint module_1ECB3E2 = this;
        long unused3 = 0x7C293F6382311C66L ^ l;
        module_1ECB3E.decrypt8 = new BooleanSetting("AutoJump", (2 & 5) != 0);
        Sprint module_1ECB3E3 = this;
        long unused4 = 0x6184D2DDA3F6518BL ^ l;
        long unused5 = 0x1405B660832443B3L ^ l;
        this.string26 = new BooleanSetting("Omnidirectional", "Lets you sprint in all directions", 3 >> 2);
        Sprint module_1ECB3E4 = this;
        long unused6 = 0x907C694F214F4E3L ^ l;
        long unused7 = 0x2DFBD9AC89448B8DL ^ l;
        this.field138 = new BooleanSetting("Strict", "Bypass stricter anticheats", 3 >> 1);
        this.f = 3 >> 2;
        invoke6 = this;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 ^ 3] = this.field138;
        this.string26.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 & 4] = this.field373;
        settingArray2[3 & 5] = this.decrypt8;
        settingArray2[2] = this.string26;
        this.registerSettings(settingArray2);
    }

    public float field560(PlayerInput playerInput) {
        float f;
        block49: {
            float f2;
            block46: {
                float f3;
                block47: {
                    Setting[] settingArray;
                    float f4;
                    block48: {
                        block33: {
                            block34: {
                                float f5;
                                float f6;
                                block45: {
                                    block50: {
                                        float f7;
                                        block41: {
                                            float f8;
                                            float f9;
                                            float f10;
                                            block44: {
                                                float f11;
                                                block42: {
                                                    block43: {
                                                        block40: {
                                                            float f12;
                                                            block35: {
                                                                block36: {
                                                                    float f13;
                                                                    float f14;
                                                                    float f15;
                                                                    block39: {
                                                                        float f16;
                                                                        block37: {
                                                                            block38: {
                                                                                long l = a ^ 0x3B62B940A358L;
                                                                                Sprint module_1ECB3E = this;
                                                                                PlayerInput playerInput2 = playerInput;
                                                                                f7 = playerInput2.y();
                                                                                f4 = playerInput2.x();
                                                                                settingArray = ElytraFly.field22();
                                                                                f2 = Globals.mc.field_1724.method_36454();
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        float f17 = f7 - 0.0f;
                                                                                                        f3 = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
                                                                                                        if (settingArray == null) break block33;
                                                                                                        if (f3 == false) break block34;
                                                                                                    }
                                                                                                    catch (class_151 class_1512) {
                                                                                                        throw Sprint.a(class_1512);
                                                                                                    }
                                                                                                    float f18 = f4 - 0.0f;
                                                                                                    f12 = f18 == 0.0f ? 0 : (f18 > 0.0f ? 1 : -1);
                                                                                                    if (settingArray == null) break block35;
                                                                                                }
                                                                                                catch (class_151 class_1513) {
                                                                                                    throw Sprint.a(class_1513);
                                                                                                }
                                                                                                if (f12 <= 0) break block36;
                                                                                            }
                                                                                            catch (class_151 class_1514) {
                                                                                                throw Sprint.a(class_1514);
                                                                                            }
                                                                                            f15 = f2;
                                                                                            f14 = 90.0f;
                                                                                            float f19 = f7 - 0.0f;
                                                                                            f16 = f19 == 0.0f ? 0 : (f19 > 0.0f ? 1 : -1);
                                                                                            if (settingArray == null) break block37;
                                                                                        }
                                                                                        catch (class_151 class_1515) {
                                                                                            throw Sprint.a(class_1515);
                                                                                        }
                                                                                        if (f16 <= 0) break block38;
                                                                                    }
                                                                                    catch (class_151 class_1516) {
                                                                                        throw Sprint.a(class_1516);
                                                                                    }
                                                                                    f13 = -0.5f;
                                                                                    break block39;
                                                                                }
                                                                                catch (class_151 class_1517) {
                                                                                    throw Sprint.a(class_1517);
                                                                                }
                                                                            }
                                                                            try {
                                                                                f13 = f7;
                                                                                if (settingArray == null) break block39;
                                                                                float f20 = f13 - 0.0f;
                                                                                f16 = f20 == 0.0f ? 0 : (f20 < 0.0f ? -1 : 1);
                                                                            }
                                                                            catch (class_151 class_1518) {
                                                                                throw Sprint.a(class_1518);
                                                                            }
                                                                        }
                                                                        f13 = f16 < 0 ? 0.5f : 0.0f;
                                                                    }
                                                                    f2 = f15 + f14 * f13;
                                                                    f6 = f7;
                                                                    break block50;
                                                                }
                                                                try {
                                                                    f10 = f4;
                                                                    f9 = 0.0f;
                                                                    if (settingArray == null) break block40;
                                                                    float f21 = f10 - f9;
                                                                    f12 = f21 == 0.0f ? 0 : (f21 < 0.0f ? -1 : 1);
                                                                }
                                                                catch (class_151 class_1519) {
                                                                    throw Sprint.a(class_1519);
                                                                }
                                                            }
                                                            try {
                                                                if (f12 >= 0) break block41;
                                                                f10 = f2;
                                                                f9 = -90.0f;
                                                            }
                                                            catch (class_151 class_15110) {
                                                                throw Sprint.a(class_15110);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                float f22 = f7 - 0.0f;
                                                                f11 = f22 == 0.0f ? 0 : (f22 > 0.0f ? 1 : -1);
                                                                if (settingArray == null) break block42;
                                                                if (f11 <= 0) break block43;
                                                            }
                                                            catch (class_151 class_15111) {
                                                                throw Sprint.a(class_15111);
                                                            }
                                                            f8 = -0.5f;
                                                            break block44;
                                                        }
                                                        catch (class_151 class_15112) {
                                                            throw Sprint.a(class_15112);
                                                        }
                                                    }
                                                    try {
                                                        f8 = f7;
                                                        if (settingArray == null) break block44;
                                                        float f23 = f8 - 0.0f;
                                                        f11 = f23 == 0.0f ? 0 : (f23 < 0.0f ? -1 : 1);
                                                    }
                                                    catch (class_151 class_15113) {
                                                        throw Sprint.a(class_15113);
                                                    }
                                                }
                                                f8 = f11 < 0 ? 0.5f : 0.0f;
                                            }
                                            f2 = f10 + f9 * f8;
                                        }
                                        f6 = f7;
                                    }
                                    try {
                                        try {
                                            f5 = 0.0f;
                                            if (settingArray == null) break block45;
                                            if (!(f6 < f5)) break block46;
                                        }
                                        catch (class_151 class_15114) {
                                            throw Sprint.a(class_15114);
                                        }
                                        float f24 = f2 + 180.0f;
                                        f5 = f24;
                                        f6 = f24;
                                    }
                                    catch (class_151 class_15115) {
                                        throw Sprint.a(class_15115);
                                    }
                                }
                                f2 = f5;
                                return f6;
                            }
                            float f25 = f4 - 0.0f;
                            f3 = f25 == 0.0f ? 0 : (f25 > 0.0f ? 1 : -1);
                        }
                        try {
                            if (settingArray == null) break block47;
                            if (f3 <= 0) break block48;
                        }
                        catch (class_151 class_15116) {
                            throw Sprint.a(class_15116);
                        }
                        return f2 -= 90.0f;
                    }
                    try {
                        f = f4;
                        if (settingArray == null) break block49;
                        float f26 = f - 0.0f;
                        f3 = f26 == 0.0f ? 0 : (f26 < 0.0f ? -1 : 1);
                    }
                    catch (class_151 class_15117) {
                        throw Sprint.a(class_15117);
                    }
                }
                if (f3 < 0) {
                    f2 += 90.0f;
                }
            }
            f = f2;
        }
        return f;
    }

    @Subscribe
    private void field374(EventPacket$Send object) {
        block30: {
            boolean bl;
            block34: {
                Setting[] settingArray;
                block33: {
                    block32: {
                        PlayerInput playerInput;
                        block31: {
                            class_2596<?> class_25962;
                            Object object2;
                            block29: {
                                class_2596<?> class_25963;
                                long l = a ^ 0x1E0AFC7E5055L;
                                settingArray = ElytraFly.field22();
                                Sprint module_1ECB3E = object2;
                                object2 = object;
                                object = module_1ECB3E;
                                class_25962 = class_25963 = ((EventPacket)object2).getPacket();
                                try {
                                    try {
                                        if (settingArray == null) break block29;
                                        if (!(class_25962 instanceof class_2828)) break block30;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Sprint.a(class_1512);
                                    }
                                    class_25962 = class_25963;
                                }
                                catch (class_151 class_1513) {
                                    throw Sprint.a(class_1513);
                                }
                            }
                            object2 = (class_2828)class_25962;
                            try {
                                try {
                                    try {
                                        if (!((class_2828)object2).method_36172()) break block30;
                                        playerInput = ((Sprint)object).field98;
                                        if (settingArray == null) break block31;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Sprint.a(class_1514);
                                    }
                                    if (playerInput != null) {
                                    }
                                    break block30;
                                }
                                catch (class_151 class_1515) {
                                    throw Sprint.a(class_1515);
                                }
                                playerInput = ((Sprint)object).field98;
                            }
                            catch (class_151 class_1516) {
                                throw Sprint.a(class_1516);
                            }
                        }
                        try {
                            try {
                                bl = playerInput.hasHorizontalInput();
                                if (settingArray == null) break block32;
                                if (bl) {
                                }
                                break block30;
                            }
                            catch (class_151 class_1517) {
                                throw Sprint.a(class_1517);
                            }
                            bl = (Boolean)((Sprint)object).string26.getValue();
                        }
                        catch (class_151 class_1518) {
                            throw Sprint.a(class_1518);
                        }
                    }
                    try {
                        try {
                            if (settingArray == null) break block33;
                            if (bl) {
                            }
                            break block30;
                        }
                        catch (class_151 class_1519) {
                            throw Sprint.a(class_1519);
                        }
                        bl = (Boolean)((Sprint)object).field138.getValue();
                    }
                    catch (class_151 class_15110) {
                        throw Sprint.a(class_15110);
                    }
                }
                try {
                    try {
                        if (settingArray == null) break block34;
                        if (bl) {
                        }
                        break block30;
                    }
                    catch (class_151 class_15111) {
                        throw Sprint.a(class_15111);
                    }
                    bl = ((Sprint)object).field243();
                }
                catch (class_151 class_15112) {
                    throw Sprint.a(class_15112);
                }
            }
            try {
                if (bl) {
                    ((IMixinServerboundMovePlayerPacket)object2).setYaw(((Sprint)object).field136(((class_2828)object2).method_12271(Globals.mc.field_1724.method_36454())));
                }
            }
            catch (class_151 class_15113) {
                throw Sprint.a(class_15113);
            }
        }
    }

    @Subscribe
    private void field176(EventTravel object) {
        block36: {
            Object object2;
            PlayerInput playerInput;
            block39: {
                boolean bl;
                block38: {
                    Setting[] settingArray;
                    block40: {
                        Object object3;
                        block37: {
                            PlayerInput playerInput2;
                            block35: {
                                Object object4;
                                block34: {
                                    boolean bl2;
                                    block32: {
                                        block33: {
                                            block31: {
                                                block30: {
                                                    long l = a ^ 0x173E6B733207L;
                                                    settingArray = ElytraFly.field22();
                                                    Sprint module_1ECB3E = object5;
                                                    Object object5 = object;
                                                    object = module_1ECB3E;
                                                    try {
                                                        try {
                                                            bl2 = ((Sprint)object).field243();
                                                            if (settingArray == null) break block30;
                                                            if (bl2) {
                                                            }
                                                            break block31;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw Sprint.a(class_1512);
                                                        }
                                                        bl2 = (Boolean)((Sprint)object).string26.getValue();
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw Sprint.a(class_1513);
                                                    }
                                                }
                                                try {
                                                    if (settingArray == null) break block32;
                                                    if (bl2) break block33;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw Sprint.a(class_1514);
                                                }
                                            }
                                            return;
                                        }
                                        try {
                                            object4 = object;
                                            if (settingArray == null) break block34;
                                            bl2 = (Boolean)((Sprint)object4).field138.getValue();
                                        }
                                        catch (class_151 class_1515) {
                                            throw Sprint.a(class_1515);
                                        }
                                    }
                                    if (!bl2) break block40;
                                    object4 = object;
                                }
                                try {
                                    try {
                                        try {
                                            playerInput2 = ((Sprint)object4).field98;
                                            if (settingArray == null) break block35;
                                            if (playerInput2 == null) break block36;
                                        }
                                        catch (class_151 class_1516) {
                                            throw Sprint.a(class_1516);
                                        }
                                        object3 = object;
                                        if (settingArray != null) {
                                        }
                                        break block37;
                                    }
                                    catch (class_151 class_1517) {
                                        throw Sprint.a(class_1517);
                                    }
                                    playerInput2 = ((Sprint)object3).field98;
                                }
                                catch (class_151 class_1518) {
                                    throw Sprint.a(class_1518);
                                }
                            }
                            try {
                                if (!playerInput2.hasHorizontalInput()) break block36;
                                object3 = object;
                            }
                            catch (class_151 class_1519) {
                                throw Sprint.a(class_1519);
                            }
                        }
                        Object object6 = object5;
                        ((EventTravel)object6).setYaw(((Sprint)object3).field136(((EventTravel)object6).getYaw()));
                        return;
                    }
                    playerInput = PlayerUtils.getInput();
                    try {
                        try {
                            try {
                                bl = playerInput.hasHorizontalInput();
                                if (settingArray == null) break block38;
                                if (!bl) break block36;
                            }
                            catch (class_151 class_15110) {
                                throw Sprint.a(class_15110);
                            }
                            object2 = object5;
                            if (settingArray != null) {
                            }
                            break block39;
                        }
                        catch (class_151 class_15111) {
                            throw Sprint.a(class_15111);
                        }
                        bl = ((EventTravel)object2).getAction().equals((Object)EventTravel$Action.JUMP);
                    }
                    catch (class_151 class_15112) {
                        throw Sprint.a(class_15112);
                    }
                }
                if (!bl) break block36;
                object2 = object5;
            }
            ((EventTravel)object2).setYaw(((Sprint)object).field560(playerInput));
        }
    }

    private float field136(float f) {
        long l = a ^ 0x3F6FE12AEB4BL;
        float f2 = f;
        Sprint module_1ECB3E = this;
        float f3 = f2;
        return f3 + class_3532.method_15393(module_1ECB3E.field637 - f3);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3956;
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
                throw new RuntimeException("org/rusherhack/client/impl/Sprint", exception);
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
            Sprint.c[n2] = Sprint.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Sprint.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Sprint" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 13;
            case 1 -> 4;
            case 2 -> 5;
            case 3 -> 39;
            case 4 -> 10;
            case 5 -> 47;
            case 6 -> 27;
            case 7 -> 25;
            case 8 -> 6;
            case 9 -> 31;
            case 10 -> 60;
            case 11 -> 62;
            case 12 -> 58;
            case 13 -> 53;
            case 14 -> 28;
            case 15 -> 8;
            case 16 -> 45;
            case 17 -> 7;
            case 18 -> 19;
            case 19 -> 2;
            case 20 -> 22;
            case 21 -> 48;
            case 22 -> 14;
            case 23 -> 51;
            case 24 -> 12;
            case 25 -> 21;
            case 26 -> 33;
            case 27 -> 0;
            case 28 -> 11;
            case 29 -> 43;
            case 30 -> 57;
            case 31 -> 59;
            case 32 -> 36;
            case 33 -> 17;
            case 34 -> 35;
            case 35 -> 16;
            case 36 -> 34;
            case 37 -> 23;
            case 38 -> 26;
            case 39 -> 50;
            case 40 -> 44;
            case 41 -> 30;
            case 42 -> 1;
            case 43 -> 54;
            case 44 -> 52;
            case 45 -> 56;
            case 46 -> 3;
            case 47 -> 20;
            case 48 -> 38;
            case 49 -> 55;
            case 50 -> 32;
            case 51 -> 29;
            case 52 -> 49;
            case 53 -> 40;
            case 54 -> 42;
            case 55 -> 24;
            case 56 -> 63;
            case 57 -> 18;
            case 58 -> 61;
            case 59 -> 41;
            case 60 -> 15;
            case 61 -> 37;
            case 62 -> 9;
            default -> 46;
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
        Sprint.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "v>2i'\fj$05=\u0018z'{$:\u000b|b&\"!\rp\"2i\u0006\u001cm8<)2";
        objectArray[1] = "\u0015\u0006#\u0013Dc\u001e\t2\\%m\u0015\u00026\u0006";
        objectArray[2] = "EM2q\u0005XYW0-\u001fLIT{<\u001bDOQ!q\u001e@ZS{\u02f3";
        objectArray[3] = Boolean.TYPE;
        Sprint.i[3] = "java/lang/Boolean";
        objectArray[4] = "GT\u007ff$\"L[n)H!BYlfd";
        objectArray[5] = "xT[8F8dNYd\\,tM\u0012uX$rHH8] gJ\u0012\u0166";
        objectArray[6] = "\\\t@(\u0019pu0\\2\u001b,o$L1P=h7Jt\r;s1F4\u0019pT [.\u00170`~";
        objectArray[7] = "dhC(:oxrAt {hq\ne$sntP()jb4Qr!vx4tj)cnhqr!vx";
        objectArray[8] = "w)^\u0016\"\u001dk3\\J8\t{0\u0017[<\u0001}5M\u00161\u0018quLL9\u0004kuVZ:\r{/J\u0016\u0000\u0004y\"\\J\u0019\u0006h.M";
        objectArray[9] = Integer.TYPE;
        Sprint.i[9] = "java/lang/Integer";
        objectArray[10] = "(I\\Lw94S^\u0010m-$P\u0015\u0001j>\"\u0015H\u0007q8.U\\LG#(W^\u0003k\u001f\"OO\u000bk+";
        objectArray[11] = "f\u001cM_g\u0011f\u001cZ\u0003k\u001e|WZ\u001dk\u000b{&\bD;";
        objectArray[12] = Float.TYPE;
        Sprint.i[12] = "java/lang/Float";
        objectArray[13] = "\u0003eU\nXd\u001f\u007fWVBp\u000f|\u001cGFx\tyF\nKa\u00059GPC}\u001f9]F@t\u000fcA\nz}\rnWVc\u007f\u001cbF\u0000hd\u0005{VAX";
        objectArray[14] = "\u007fj^$J\u001fcp\\xP\u000bss\u0017iT\u0003uvM$Y\u001ay6\\|]\u0004dk\u0017iT\u0003uvM$Q\u0004`mM$}\u001cuvMCV\u001aelmc[\u0001";
        objectArray[15] = "\u001ejJ1xL\u001ej]mtC\u0004!]stV\u0003P\r.%";
        objectArray[16] = "1Y^$/`1YIx#o+\u0012If#z,c\u001d>t";
        objectArray[17] = "(\u000b[\u001fXb4\u0011YCBv$\u0012\u0012RF~\"\u0017H\u001fKg.WYGOy3\n\u0012_Oc0\u0016NZ\u0004R1\u001cREzv$\u0012YE";
        objectArray[18] = "_tc\u0013$\u001b_ttO(\u0014E?tQ(\u0001BN%\bpD";
        objectArray[19] = "|\u0011pZ-]|\u0011g\u0006!RfZg\u0018!Ga+6Lr\f";
        objectArray[20] = "(w4jW)4m66M=$n}'I5\"k'jD,.+\u0014(J>&i ";
        objectArray[21] = "h<ATu\u0003t&C\bo\u0017d%\b\u0019k\u001fb RTf\u0006n`G\u0019d\u0013t=I\btXw/E\u0011b\u0002)\u0007k\u0013\u007f\u001fi\u001dC\bq\u0013u,I\u000fi\u0012J!P\u001fW\u001af7C\bW\u0017d%C\u000e";
        objectArray[22] = Void.TYPE;
        Sprint.i[22] = "java/lang/Void";
        objectArray[23] = "e\u0017fp\u0014`y\rd,\u000eti\u000e/=\n|o\u000bup\u000fxz\t/\u0096";
        objectArray[24] = "{\f@5f g\u0016Bi|4w\u0015\txx<q\u0010S5\u044b";
        objectArray[25] = "}6:/;#a,8s!7q/sb%?w*)/ ;b(s\u0155";
        objectArray[26] = "n\u0015:v^Er\u000f8*DQb\fs;@Yd\t)vE]q\u000bs=ZUo\u0013.vKQl\u0002s\u001c";
        objectArray[27] = "tI+\fRqhS)PHexPbALm~U8\fIikWbGVauO?\fGev^b\u05a4";
        objectArray[28] = "\u00020\\\u0014\n\u0000\u00020KH\u0006\u000f\u0018{KV\u0006\u001a\u001f\n\u001b\nS";
        objectArray[29] = ")(J*R\u000f)(]v^\u00003c]h^\u00154\u0012\r5\n";
        objectArray[30] = "W\u001c@ImKK\u0006B\u0015w_[\u0005\t\u0004sW]\u0000SIvSH\u0002\t\u02f2";
        objectArray[31] = "`\b\"\nn\u0012|\u0012 Vt\u0006l\u0011kGp\u000ej\u00141\n}\u0017fT Ry\t{\tkTp\u0006v\u001f7\nY\u0011j\u00141tp\u0006v\u001f7ql\u0003n\u000e ";
        objectArray[32] = "uos\u0011\u001dLiuqM\u0007Xyv:\\\u0003P\u007fs`\u0011\u000eIs3u\\\f\\in{M\u001c\u0017\u007fs`V\u001b@4TYV\u0017PtQ{\\\u000eUJquF\nK";
        objectArray[33] = "\u001a\u0013\u007fpjl\u001a\u0013h,fc\u0000Xh2fv\u0007)8k47";
        objectArray[34] = "D\"a\u0005pum\u001b}\u001fr)w\u000fm\u001c98p\u001ckYd>k\u001ag\u0019puL\u000bz\u0003~5xU";
        objectArray[35] = "\u0002\\\u0016@\u0003U\u001eF\u0014\u001c\u0019A\u000eE_\r\u001dI\b@\u0005@\u0010P\u0004\u0000\u0017\u000b\u0010T\u0018\\\u0014@\u001cO\t[\u001d\u000b_m\u0002J\u0004\u0002\u0014c\fZ\u0014\t\u001eR\u0014";
        objectArray[36] = "~\u00195&^Ub\u00037zDAr\u0000|k@It\u0005&&MPxE4mMTd\u00197&AOu\u001e>m\u0002m~\u000f'dI";
        objectArray[37] = "3u\u007fZMo\u001aLc@O3\u0000XsC\u0004\"\u0007Ku\u0006Y$\u001cMyFMo;\\d\\C/\u000f\u0002";
        objectArray[38] = "\u007fnZ*\u000e\u0003ctXv\u0014\u0017sw\u0013g\u0013\u0004u2^k\u0011\u001bqrY*\u001d\u0004wiPa\u0012\u0002>OIv\u0015\u0018w_\\t\b\u0003by";
        objectArray[39] = "K]66&*@R'y[2SU.0";
        objectArray[40] = "Ig_\r+vU}]Q1bE~\u0016@5jC{L\r8sO;MJwFJpUF7wdtKF";
        objectArray[41] = ">a\u0010\u007fqI\"{\u0012#k]2xY2oU4}\u0003\u007fbL8=\u0012'fR%`Y!o](v\u0005\u007fFJ4}\u0003\u0005q]'v\u001buB_%z\u0018?";
        objectArray[42] = "p\u001foK\u001a*l\u0005m\u0017\u0000>|\u0006&\u0006\u00046z\u0003|K\t/vCm\u0013\r1k\u001e&\u0015\u0004>f\bzK-)z\u0003|1\u001a>i\bd";
        objectArray[43] = "\u001c\u0003/n\u000fiK\b}\u0011\r~N?n{?\u007f^\u0018rw\u000bi\"\u001d\",\u0005|E\tp!\u001d\u0012L\u000e\u007fi\nsI\u001a(qd";
        objectArray[44] = "?\u001dODAW\u007f\u0004\tN0\u05af\u0006P\u001b\u0016N\u0018{\u0010\b\u0017P";
        objectArray[45] = "TJ%@\u000b\nVI|Ot(tqQ`9+o/{@M\bLHyC\u0014\u0007";
        objectArray[46] = "\u0002M\"Ib(PF#]\u0002#RG H\u0002cQG&_df\u0002D+43<QU Ea7PA@";
        objectArray[47] = "SEhPh\u001cW[$R\u0005\u001fTUy\ri-\u0007\u0010#Z\u0005@[F\u007f\u0001cE\bErj";
        objectArray[48] = "U\u0002\u0001Gi~\u0002\tS8mh\u0017;T\\\u007fhk\\\u0004[<nT\u0000@Zl\u0005";
        objectArray[49] = "b\u0015\t\n\u001c\u00048\u0019W\u000b#\niU\b\nO8=\u0014S\\\u0018o4E\n\u0013\u001e\u0012tV\u000b\r#_hK\u0016P^\u001f{J\bm";
        objectArray[50] = "`\u0015&\u0010*\u001f \f`\u001a[\u048fYUx\u0019aP\"\u0014bC7mi\u0004|^f\u0010)\u0017}@[";
        objectArray[51] = "mE'+\u0019@k\u0010\".y\u0010k\t\u0000,\u0012\u001ck\tX.\u001dC\u007f\u001b>8F\u0003fu";
        objectArray[52] = "lS2MXE>X3Y8^4]3OQN1MP\nZ[;]6\u000f\tX66";
        objectArray[53] = "\u000bp\\-6.\u0004{WwTr\nnQv8@\\,\b.n\u0017]p^w?qX#]zT";
        objectArray[54] = "gZ \u000e OcDl\fML`J1S!~7\na\u000e})7T>R&O2\u0007=_M";
        objectArray[55] = "R\u001b\u0005Q^P[\rWS'^P\u0012\rBp\t\u0001AV.EQA\u0016\u0004U_BC\u001e";
        objectArray[56] = "7Eeu'd7W9s\u0018okOagqcRAawu\u00056Jjlsc3\u0019ia\u0018";
        objectArray[57] = "\u0007\u000e(!*P\u0003PhqPE\u0016O\u0002$/>K_13mC\u000bL0-PP\u0011_+#1U\u0005\b3M";
        objectArray[58] = "J!\u000e\u000e\u001f*M.\u0016\u000e{83?\u001d\u0004\u0006x\\>\b@\u0018\u0014I/MC\u0017{H:\t]{";
        objectArray[59] = "b\u001d\t{%LmE]wL\u0469\u0002FWm)NiJOc+q";
        objectArray[60] = "\u0010 YZ\u0001(NqKGb\u0440t{\nD\u0010:\u0005%[V\r";
        objectArray[61] = "Ty<CQ\u0000PgpA<\u0003Si-\u001eP1\u0003*wI<\\\\z+\u0012ZY\u000fy&yR\fRm#\u0018W\u0018\u0005uM";
        objectArray[62] = "Y\u001a[\u0017T\u0002P\f\t\u0015-\f[\u0013S\u0004z[\u000bF\fhO\u0003J\u0017Z\u0013U\u0010H\u001f";
        objectArray[63] = "OU# ; JG>&W+MV-{,F\r\u0012'!<yQV&qW|VD\"t1y\u0005G/\u001f";
        objectArray[64] = "\u0018\u0006'LXOM\u0015b\f:\u04aew^?Y\\\u001e\u0011[lZQu";
        objectArray[65] = "u\r5\n[v4\u0017o\\f|H[`R\u001805\u001bsS\u0006\r";
        objectArray[66] = "]uo\u0013.P]g3\u0015\u0011O\u000f|r\u0001V_f\"m\u0003wZ\u0000'>\u0000z1]uo\u0013.P]g3\u0015\u0011";
        objectArray[67] = "#\u00184t/&c\u0001r~^\u0275\u001a_n+8?|Z=(5T";
        objectArray[68] = "]\u0000W\u0017M0X\u0012J\u0011!\u0014{;h(Z(AA\\N_:\\G";
        objectArray[69] = "DbR\u001b\u0019T\u0004{\u0014\u0011h\u0112}\"\f\u0012R\u001b\u0006c\u0016H\u0004";
        objectArray[70] = "`U\u0002W# 2^\u0003CC+0_\u0000VCk3_\u0006A%n`\\\u000b*";
        objectArray[71] = "TaP<I%\u0014x\u0016689m\"\u0007}\u0003g\\v\u0003t@";
        objectArray[72] = "|$\u0017\u0001:%p<\u0019\u0003\u0005\u03cc\u001c\u007f\u001f\u000bc%zzL\bnN";
        objectArray[73] = "hO\u0011^0%:D\u0010JP:>P\fJ*8Y\u0010\u0011L6??\u0015BO;T";
        objectArray[74] = "\u0010o\u0007c\u0007}\u001f7Son\u0388p4\u0003 \u0012)M;[t\u001e";
        objectArray[75] = "hp],\u0012::{\\8r/4{CQH)6sT7Mz5~?";
        objectArray[76] = "\u0013/1Z?N\u0012v/WF\u0005hi>\f;E\u0007h+H%)\u0012ynK*F\u0013l*UF";
        objectArray[77] = "/N6wr7nTl!O,{SO*5-`Oi1&(SNw03L(J`+$*-\u0019c&O";
        objectArray[78] = "\u001fntR<W\u0012pyGY\tCiDY!\u001bR\u00154Z;\u001bNdfQ:\u000f.";
        objectArray[79] = "\u001bNou\u0010\u001f[W)\u007fa\u0114\"\fi)\u001d\n\u001eY.(\u000b";
        objectArray[80] = "!B\u001bB<da[]HM\u016d\u0018\u000fO\u00103+eO\\\u0011-\u0016(SA\fpkh@@\u0012M";
        objectArray[81] = "#\"8xAe'<tz,f$2)%@Ttqxs,9+!/)J<x\"\"B";
        objectArray[82] = "Y*VH5G_?CGDHQ6UF\u0013\u001f\u000fa\r*.JAa\\L*T\rc";
        objectArray[83] = "L\u0014\u0000Lg \r\u000eZ\u001aZ+qBU\u0014$f\f\u0002F\u0015:[";
        objectArray[84] = "]\u0013\u0002\u0004\n\u001bYMBTp\u001aLR0\u0003\f\u0014FHy\u0013\u000e\u0012\u001eB\u001f\u0016\u001c\u000f\u0018.";
        objectArray[85] = "\u001b{iv^H\u001fe%t3K\u001ckx+_yL('u3\u0014\u0013x~'U\u0011@{sL";
        objectArray[86] = "2\b\u0015h\u0003Tr\u0011Sbr\u039d\u000bJ\u00134\u000eA7\u001fT5\u0018";
        objectArray[87] = "6f?Q$\u000fh7-LG\u0193Rc1L!\u00154fbO,~";
        objectArray[88] = "\fK\u000bq\r\u001e\u0013@Ii7\\\u0006V\u0011mKK\u0011b\u001djKG\rV\u000b\u0016N\u0017VX\u001eqZE[@px]J\u0013W\u0011}I\u001d\u000b9";
        objectArray[89] = "gA\\q@!c\u001f\u001c!: v\u0000vtEO+\u0010Ec\u00072k\u0003D}:";
        objectArray[90] = "ve\\x.\u0004$n]lN\u001b zAl4\u0019G:\\j(\u001e!?\u000fi%uve\\x.\u0004$n]lN";
        objectArray[91] = ")_Akf:&TJ1\u0004f(AL0hT|\u0007\u0016h=\u0003uQN)9~5BO7\u00043)_Rjys:^LW";
        objectArray[92] = "\u000e^\bT]\u0017R_\u001aR;\u0016\u0007A(\u0004DyZQ\u001b\u0013\u0006\u0004\u001aB\u001a\r;";
        objectArray[93] = "\u007f\u00054h7\n?\u001crbF\u0011FGi(7\u0019+\u00114 ?xy\u001d|)'\u0015/@t!F";
        objectArray[94] = "T 1~'h^,;z\u0019\u01315&h{\u007fiS#;xr\u0002[vflwc^b1t\u0019";
        objectArray[95] = "WDy3L3W^\u007f*)\u01726]!$@aMG2&H\f";
        objectArray[96] = "4UU)pltL\u0013#\u0001\u03d2\r\u0017Su}y1B\u0014tk";
        objectArray[97] = "Gm\u0017f#\u0000\u001bl\u0005`E\u0015Nr76:n\u0013b\u0004!x\u0013Sq\u0005?E\u0000Ib\u001e1$\u0005]5\u0006_";
        objectArray[98] = "XpE\u0013\u0003c\n{D\u0007cv\u0004{[nYp\u0006sL\b\\#\u0005~'_\u0006p\u0014uV\r\rq\u0000\u0015";
        objectArray[99] = "\u0007i k6\u0011Ub!\u007fV\nKm&zV]P5x+-\u001cJo.\u0016";
        objectArray[100] = "d+T`Z\u0003b>Ao+\fl7Wn|[3k\u000b\u0002H\u0006a%JbA\u00103'";
        objectArray[101] = "yE\rW0\u0012}[AU]\u0011~U\u001c\n1#(\u0017@Pat#E\u001e\u0013`\tcV\u001f\r]";
        objectArray[102] = "lw\u0002^2L>|\u0003JRW4y\u0003\\;G1i`\u00190R;y\u0006\u001ccQ6\u0012QF0@=c\u0003M1T]";
        objectArray[103] = "\f]Dx]\u001fU\u0005U{2\u00b60\u001f\u00147S\u0013W\u000bF:K}";
        objectArray[104] = "7W\u001d\u0007\u00151jT\u001eEi/g\u0012?\u001c\u0011=vnC\u001cPz7\u0015\u0002\u0006\n,\n";
        objectArray[105] = "%\fZE(\be\u0015\u001cOY\u0104\u001cN\\\u0019%\u001d \u001b\u001b\u00183";
        objectArray[106] = "S2''y%\\h6~H'U\f?6/ Om9#:/";
        objectArray[107] = "\u0000=mI/\u0016@$+C^\u00b19y(An\u0015K91\u0007d";
        objectArray[108] = "2\\\u0005`\u0017UoX\u0019u|^1^\u0010r\u0011t>F,m\u0015E+{\u000fk\u001dY+A\u0011~|\u00055O\u0011z\u001a\u0000fL\u001c\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[109] = "U\u0016d~x\u001e\u0003\u0016a?\u0012YVT[(m\"\u000bDh?/_KWi!\u0012LQDr/sIE\u0013jA";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Sprint.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                Sprint.g[n] = clazz = Class.forName(i[n]);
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
        Field field = Sprint.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Sprint.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Sprint.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Sprint.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Sprint.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Sprint.o(clazz3, string2, clazz2)) != null) {
                    Sprint.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Sprint.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Sprint.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Sprint.D(105962148969243L, 0L);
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
        Method method = Sprint.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Sprint.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Sprint.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = Sprint.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Sprint.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Sprint.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Sprint.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Sprint.D(105962148969243L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Sprint.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Sprint.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Sprint.D(105962148969243L, 0L);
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
            if (c == '\u00ca' || c == '\u00e9' || c == '\u00fb' || c == 'k') {
                field = Sprint.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ca' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Sprint.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Sprint.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Sprint" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Sprint.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Sprint.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

