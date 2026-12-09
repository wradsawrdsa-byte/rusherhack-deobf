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
import net.minecraft.class_10042;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2708;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rotations;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RotationManagerImpl
implements IRotationManager,
Globals {
    private boolean invoke39;
    private float field600;
    private boolean field457;
    private float string122;
    private boolean field154;
    private float field552;
    public float invoke98;
    private float field128;
    private boolean field489;
    public float field270;
    private boolean field271;
    public float string26;
    private long invoke78;
    public float field220;
    private static int field582;
    private static final long b;
    private static final Object[] e;
    private static final String[] f;

    public boolean field344() {
        boolean bl;
        block11: {
            block12: {
                boolean bl2;
                block9: {
                    long l = b ^ 0x7148245E1508L;
                    int n = RotationManagerImpl.field84();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl2 = this.field457;
                                        if (n == 0) break block9;
                                        if (!bl2) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw RotationManagerImpl.b(class_1512);
                                    }
                                    bl = this.field271;
                                    if (n == 0) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw RotationManagerImpl.b(class_1513);
                                }
                                if (!bl) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw RotationManagerImpl.b(class_1514);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1515) {
                        throw RotationManagerImpl.b(class_1515);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public void updateRotation(float f, float f2, float f3) {
        block26: {
            boolean bl;
            block28: {
                block27: {
                    RotationManagerImpl c_89894F;
                    int n;
                    block30: {
                        RotationManagerImpl c_89894F2;
                        block25: {
                            float f4;
                            float f5;
                            block24: {
                                float f6;
                                float f7;
                                block22: {
                                    block23: {
                                        RotationManagerImpl c_89894F3;
                                        block29: {
                                            block21: {
                                                float f8;
                                                float f9;
                                                block20: {
                                                    float f10;
                                                    block18: {
                                                        block19: {
                                                            long l = b ^ 0x632BE60A660L;
                                                            n = RotationManagerImpl.field364();
                                                            RotationManagerImpl c_89894F4 = c_89894F = this;
                                                            c_89894F.field552 = class_3532.method_15393(f);
                                                            c_89894F4.string122 = class_3532.method_15393(f2);
                                                            f = c_89894F.field600;
                                                            f2 = c_89894F4.field128;
                                                            f7 = class_3532.method_15381(class_3532.method_15393(c_89894F4.field600), c_89894F.field552);
                                                            try {
                                                                float f11 = f7 - 0.0f;
                                                                f10 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                                                                if (n != 0) break block18;
                                                                if (f10 > 0) {
                                                                }
                                                                break block19;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw RotationManagerImpl.b(class_1512);
                                                            }
                                                            f += Math.min(f7, f3);
                                                            c_89894F3 = c_89894F;
                                                            break block29;
                                                        }
                                                        try {
                                                            f9 = f7;
                                                            f8 = 0.0f;
                                                            if (n != 0) break block20;
                                                            float f12 = f9 - f8;
                                                            f10 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw RotationManagerImpl.b(class_1513);
                                                        }
                                                    }
                                                    try {
                                                        if (f10 >= 0) break block21;
                                                        f9 = f;
                                                        f8 = Math.max(f7, -f3);
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw RotationManagerImpl.b(class_1514);
                                                    }
                                                }
                                                f = f9 + f8;
                                            }
                                            c_89894F3 = c_89894F;
                                        }
                                        f7 = class_3532.method_15381(class_3532.method_15393(c_89894F3.field128), c_89894F.string122);
                                        try {
                                            float f13 = f7 - 0.0f;
                                            f6 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
                                            if (n != 0) break block22;
                                            if (f6 > 0) {
                                            }
                                            break block23;
                                        }
                                        catch (class_151 class_1515) {
                                            throw RotationManagerImpl.b(class_1515);
                                        }
                                        f2 += Math.min(f7, f3);
                                        c_89894F2 = c_89894F;
                                        break block30;
                                    }
                                    try {
                                        f5 = f7;
                                        f4 = 0.0f;
                                        if (n != 0) break block24;
                                        float f14 = f5 - f4;
                                        f6 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
                                    }
                                    catch (class_151 class_1516) {
                                        throw RotationManagerImpl.b(class_1516);
                                    }
                                }
                                try {
                                    if (f6 >= 0) break block25;
                                    f5 = f2;
                                    f4 = Math.max(f7, -f3);
                                }
                                catch (class_151 class_1517) {
                                    throw RotationManagerImpl.b(class_1517);
                                }
                            }
                            f2 = f5 + f4;
                        }
                        c_89894F2 = c_89894F;
                    }
                    try {
                        try {
                            c_89894F2.field220 = f;
                            RotationManagerImpl c_89894F5 = c_89894F;
                            c_89894F5.invoke98 = f2;
                            c_89894F.field489 = (3 >> 1) != 0;
                            c_89894F5.invoke78 = System.currentTimeMillis();
                            c_89894F.field457 = c_89894F.string50();
                            if (n == 0) break block26;
                            if (!Setting.string140()) break block27;
                        }
                        catch (class_151 class_1518) {
                            throw RotationManagerImpl.b(class_1518);
                        }
                        bl = false;
                        break block28;
                    }
                    catch (class_151 class_1519) {
                        throw RotationManagerImpl.b(class_1519);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Subscribe
    private void field429(EventInputTick eventInputTick) {
        block48: {
            int n;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            int n2;
            block47: {
                RotationManagerImpl c_89894F;
                block45: {
                    RotationManagerImpl c_89894F2;
                    block46: {
                        block44: {
                            block42: {
                                boolean bl;
                                block43: {
                                    block41: {
                                        long l = b ^ 0x45FCC0FE99FBL;
                                        n2 = RotationManagerImpl.field84();
                                        c_89894F2 = this;
                                        try {
                                            try {
                                                bl = c_89894F2.field573();
                                                if (n2 == 0) break block41;
                                                if (bl) {
                                                }
                                                break block42;
                                            }
                                            catch (class_151 class_1512) {
                                                throw RotationManagerImpl.b(class_1512);
                                            }
                                            bl = c_89894F2.field457;
                                        }
                                        catch (class_151 class_1513) {
                                            throw RotationManagerImpl.b(class_1513);
                                        }
                                    }
                                    try {
                                        try {
                                            if (n2 == 0) break block43;
                                            if (!bl) {
                                            }
                                            break block44;
                                        }
                                        catch (class_151 class_1514) {
                                            throw RotationManagerImpl.b(class_1514);
                                        }
                                        bl = c_89894F2.field271;
                                    }
                                    catch (class_151 class_1515) {
                                        throw RotationManagerImpl.b(class_1515);
                                    }
                                }
                                if (bl) break block44;
                            }
                            return;
                        }
                        PlayerInput$Builder playerInput$Builder = eventInputTick.getInput();
                        f5 = Globals.mc.field_1724.method_36454();
                        f4 = class_3532.method_15374(f5 * (float)Math.PI / 180.0f);
                        f5 = class_3532.method_15362(f5 * (float)Math.PI / 180.0f);
                        c_89894F = c_89894F2;
                        PlayerInput$Builder playerInput$Builder2 = playerInput$Builder;
                        f3 = playerInput$Builder2.x();
                        float f6 = playerInput$Builder2.y();
                        f2 = f3 * f5 - f6 * f4;
                        f3 = f6 * f5 + f3 * f4;
                        try {
                            try {
                                if (n2 == 0) break block45;
                                if (c_89894F.field489) {
                                }
                                break block46;
                            }
                            catch (class_151 class_1516) {
                                throw RotationManagerImpl.b(class_1516);
                            }
                            f = c_89894F2.field220;
                            break block47;
                        }
                        catch (class_151 class_1517) {
                            throw RotationManagerImpl.b(class_1517);
                        }
                    }
                    c_89894F = c_89894F2;
                }
                f = c_89894F.field270;
            }
            f5 = f;
            f4 = class_3532.method_15374(f5 * (float)Math.PI / 180.0f);
            f5 = class_3532.method_15362(f5 * (float)Math.PI / 180.0f);
            int[] nArray = new int[3];
            nArray[3 ^ 3] = -1;
            nArray[2 ^ 3] = 3 >> 2;
            nArray[2] = 3 & 5;
            int[] nArray2 = nArray;
            float f7 = Float.MAX_VALUE;
            int n3 = 3 & 4;
            int n4 = 2 & 5;
            int n5 = 3 & 4;
            int n6 = 3 & 4;
            int[] nArray3 = nArray2;
            int n7 = nArray2.length;
            int n8 = n = 3 ^ 3;
            block32: while (n8 < n7) {
                int n9 = nArray3[n];
                int[] nArray4 = nArray2;
                int n10 = nArray2.length;
                if (n2 == 0) break block48;
                int n11 = 5 >> 3;
                while (n11 < n10) {
                    int n12;
                    block49: {
                        int n13;
                        block56: {
                            int n14;
                            block57: {
                                int n15;
                                block54: {
                                    int n16;
                                    block55: {
                                        int n17;
                                        block52: {
                                            int n18;
                                            block53: {
                                                int n19;
                                                int n20;
                                                block50: {
                                                    int n21;
                                                    block51: {
                                                        n20 = nArray4[n12];
                                                        float f8 = (float)n9 * f5 - (float)n20 * f4;
                                                        float f9 = (float)n20 * f5 + (float)n9 * f4;
                                                        f8 = f2 - f8;
                                                        f9 = f3 - f9;
                                                        float f10 = f8;
                                                        float f11 = f9;
                                                        f8 = class_3532.method_15355(f10 * f10 + f11 * f11);
                                                        try {
                                                            try {
                                                                n8 = f8 == f7 ? 0 : (f8 < f7 ? -1 : 1);
                                                                if (n2 == 0) continue block32;
                                                                if (n2 == 0) continue;
                                                            }
                                                            catch (class_151 class_1518) {
                                                                throw RotationManagerImpl.b(class_1518);
                                                            }
                                                            if (n8 >= 0) break block49;
                                                        }
                                                        catch (class_151 class_1519) {
                                                            throw RotationManagerImpl.b(class_1519);
                                                        }
                                                        f7 = f8;
                                                        try {
                                                            try {
                                                                n19 = n20;
                                                                n21 = 5 >> 2;
                                                                if (n2 == 0) break block50;
                                                                if (n19 != n21) break block51;
                                                            }
                                                            catch (class_151 class_15110) {
                                                                throw RotationManagerImpl.b(class_15110);
                                                            }
                                                            n19 = 4 ^ 5;
                                                            break block50;
                                                        }
                                                        catch (class_151 class_15111) {
                                                            throw RotationManagerImpl.b(class_15111);
                                                        }
                                                    }
                                                    n19 = 0;
                                                    n21 = 1;
                                                }
                                                n3 = n19;
                                                try {
                                                    try {
                                                        n17 = n20;
                                                        n18 = -1;
                                                        if (n2 == 0) break block52;
                                                        if (n17 != n18) break block53;
                                                    }
                                                    catch (class_151 class_15112) {
                                                        throw RotationManagerImpl.b(class_15112);
                                                    }
                                                    n17 = 3 & 5;
                                                    break block52;
                                                }
                                                catch (class_151 class_15113) {
                                                    throw RotationManagerImpl.b(class_15113);
                                                }
                                            }
                                            n17 = 0;
                                            n18 = 1;
                                        }
                                        n4 = n17;
                                        try {
                                            try {
                                                n15 = n9;
                                                n16 = 2 ^ 3;
                                                if (n2 == 0) break block54;
                                                if (n15 != n16) break block55;
                                            }
                                            catch (class_151 class_15114) {
                                                throw RotationManagerImpl.b(class_15114);
                                            }
                                            n15 = 2 ^ 3;
                                            break block54;
                                        }
                                        catch (class_151 class_15115) {
                                            throw RotationManagerImpl.b(class_15115);
                                        }
                                    }
                                    n15 = 0;
                                    n16 = 1;
                                }
                                n5 = n15;
                                try {
                                    try {
                                        n13 = n9;
                                        n14 = -1;
                                        if (n2 == 0) break block56;
                                        if (n13 != n14) break block57;
                                    }
                                    catch (class_151 class_15116) {
                                        throw RotationManagerImpl.b(class_15116);
                                    }
                                    n13 = 3 & 5;
                                    break block56;
                                }
                                catch (class_151 class_15117) {
                                    throw RotationManagerImpl.b(class_15117);
                                }
                            }
                            n13 = 0;
                            n14 = 1;
                        }
                        n6 = n13;
                    }
                    n11 = ++n12;
                }
                n8 = ++n;
            }
            eventInputTick.getInput().forward(n3 != 0).backwards(n4 != 0).left(n5 != 0).right(n6 != 0);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void field117(class_243 class_2432, class_2338 class_23382, class_2350 class_23502, float f) {
        RotationManagerImpl c_89894F;
        CallSite callSite;
        reference var0_3;
        long l;
        block15: {
            RotationManagerImpl c_89894F2;
            block23: {
                reference var10_12;
                CallSite callSite2;
                RotationManagerImpl object2;
                l = b ^ 0x7884E1A46B56L;
                c_89894F2 = object2;
                CallSite callSite3 = RotationManagerImpl.b("\u00de", (Object)var2_5, (Object)var3_6, (long)4941101545733251952L, (long)l);
                CallSite callSite4 = RotationManagerImpl.b("\u00de", (long)4946015375978349757L, (long)l);
                CallSite callSite5 = callSite2 = RotationManagerImpl.b("\u00de", (Object)var1_4, (Object)callSite3, (long)4942453364138877151L, (long)l);
                var0_3 = callSite5[2 & 5];
                callSite = callSite5[4 ^ 5];
                if (RotationManagerImpl.b("\u00f8", (Object)c_89894F2, (long)4940613227330166316L, (long)l) == false) break block23;
                reference v1 = var10_12 = RotationManagerImpl.b("\u00f8", (Object)RotationManagerImpl.b("\u00f5", (Object)RotationManagerImpl.b("G", (long)4942344866527715974L, (long)l), (long)4949399739478853982L, (long)l), (long)4940572445851618676L, (long)l);
                while (true) {
                    block20: {
                        block22: {
                            CallSite callSite6;
                            block21: {
                                CallSite callSite7;
                                CallSite callSite8;
                                block16: {
                                    block17: {
                                        block19: {
                                            block18: {
                                                try {
                                                    if (!(v1 < RotationManagerImpl.b("\u00f8", (Object)RotationManagerImpl.b("\u00f5", (Object)RotationManagerImpl.b("G", (long)4942344866527715974L, (long)l), (long)4949399739478853982L, (long)l), (long)4940572445851618676L, (long)l) + 360.0f)) break;
                                                    c_89894F = c_89894F2;
                                                    if (callSite4 == false) break block15;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw (Throwable)RotationManagerImpl.b("\u00de", (Object)class_1512, (long)4941569938022346303L, (long)l);
                                                }
                                                callSite6 = RotationManagerImpl.b("\u00f8", (Object)c_89894F, (Object)var1_4, (Object)var2_5, (float)var10_12, (float)callSite, (long)4948497097379890659L, (long)l);
                                                try {
                                                    try {
                                                        try {
                                                            callSite7 = RotationManagerImpl.b("\u00f8", (Object)callSite6, (long)4953927382241200544L, (long)l);                                                            callSite7 = RotationManagerImpl.b("G", (long)4948463412325911494L, (long)l);
                                                            if (callSite4 == false) break block16;
                                                            if (callSite8 == callSite7) break block17;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw (Throwable)RotationManagerImpl.b("\u00de", (Object)class_1513, (long)4941569938022346303L, (long)l);
                                                        }
                                                        v7 = var3_6;
                                                        if (callSite4 == false) break block18;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw (Throwable)RotationManagerImpl.b("\u00de", (Object)class_1514, (long)4941569938022346303L, (long)l);
                                                    }
                                                    if (v7 == null) break block19;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw (Throwable)RotationManagerImpl.b("\u00de", (Object)class_1515, (long)4941569938022346303L, (long)l);
                                                }
                                                v7 = var3_6;
                                            }
                                            if (v7 != RotationManagerImpl.b("\u00f8", (Object)callSite6, (long)4946788295181919540L, (long)l)) break block17;
                                        }
                                        var0_3 = var10_12;
                                        c_89894F = c_89894F2;
                                        break block15;
                                    }
                                    callSite6 = RotationManagerImpl.b("\u00f8", (Object)c_89894F2, (Object)var1_4, (Object)var2_5, (float)(var10_12 - 45.0f), (float)callSite, (long)4948497097379890659L, (long)l);
                                    callSite7 = RotationManagerImpl.b("\u00f8", (Object)callSite6, (long)4953927382241200544L, (long)l);                                    callSite7 = RotationManagerImpl.b("G", (long)4948463412325911494L, (long)l);
                                }
                                try {
                                    try {
                                        if (callSite8 == callSite7) break block20;
                                        v10 = var3_6;
                                        if (callSite4 == false) break block21;
                                    }
                                    catch (class_151 class_1516) {
                                        throw (Throwable)RotationManagerImpl.b("\u00de", (Object)class_1516, (long)4941569938022346303L, (long)l);
                                    }
                                    if (v10 == null) break block22;
                                }
                                catch (class_151 class_1517) {
                                    throw (Throwable)RotationManagerImpl.b("\u00de", (Object)class_1517, (long)4941569938022346303L, (long)l);
                                }
                                v10 = var3_6;
                            }
                            if (v10 != RotationManagerImpl.b("\u00f8", (Object)callSite6, (long)4946788295181919540L, (long)l)) break block20;
                        }
                        var0_3 = var10_12 - 45.0f;
                        c_89894F = c_89894F2;
                        break block15;
                    }
                    v1 = var10_12 + 90.0f;
                }
            }
            c_89894F = c_89894F2;
        }
        RotationManagerImpl.b("\u00f8", (Object)c_89894F, (float)var0_3, (float)callSite, (float)var4_7, (long)4945652338625008287L, (long)l);
    }

    @Subscribe(priority=-999)
    private void field236(EventPlayerUpdate object) {
        float f;
        block15: {
            block17: {
                Object object2;
                Object object3;
                int n;
                block13: {
                    block14: {
                        long l = b ^ 0x30969A1AF73FL;
                        n = RotationManagerImpl.field84();
                        RotationManagerImpl c_89894F = object4;
                        Object object4 = object;
                        object = c_89894F;
                        try {
                            try {
                                object3 = object;
                                if (n == 0) break block13;
                                if (!((RotationManagerImpl)object3).field573()) break block14;
                            }
                            catch (class_151 class_1512) {
                                throw RotationManagerImpl.b(class_1512);
                            }
                            Object object5 = object;
                            object2 = object5;
                            ((EventPlayerUpdate)object4).setYaw(((RotationManagerImpl)object).field220);
                            ((EventPlayerUpdate)object4).setPitch(((RotationManagerImpl)object5).invoke98);
                        }
                        catch (class_151 class_1513) {
                            throw RotationManagerImpl.b(class_1513);
                        }
                    }
                    ((RotationManagerImpl)object).field220 = Globals.mc.field_1724.method_36454();
                    ((RotationManagerImpl)object).field552 = ((RotationManagerImpl)object).field220;
                    object3 = object;
                }
                ((RotationManagerImpl)object3).invoke98 = Globals.mc.field_1724.method_36455();
                ((RotationManagerImpl)object3).string122 = ((RotationManagerImpl)object3).invoke98;
                object2 = object;
                try {
                    block16: {
                        try {
                            try {
                                try {
                                    float f2 = ((EventPlayerUpdate)object4).getYaw() - Globals.mc.field_1724.method_36454();
                                    f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                                    if (n == 0) break block15;
                                    if (f == false) {
                                    }
                                    break block16;
                                }
                                catch (class_151 class_1514) {
                                    throw RotationManagerImpl.b(class_1514);
                                }
                                float f3 = ((EventPlayerUpdate)object4).getPitch() - Globals.mc.field_1724.method_36455();
                                f = f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                                if (n == 0) break block15;
                            }
                            catch (class_151 class_1515) {
                                throw RotationManagerImpl.b(class_1515);
                            }
                            if (f == false) break block17;
                        }
                        catch (class_151 class_1516) {
                            throw RotationManagerImpl.b(class_1516);
                        }
                    }
                    f = 1.0f;
                    break block15;
                }
                catch (class_151 class_1517) {
                    throw RotationManagerImpl.b(class_1517);
                }
            }
            f = 0.0f;
        }
        ((RotationManagerImpl)object2).invoke39 = f;
        Object object6 = object;
        ((RotationManagerImpl)object6).field600 = ((EventPlayerUpdate)object4).getYaw();
        ((RotationManagerImpl)object6).field128 = ((EventPlayerUpdate)object4).getPitch();
    }

    @Override
    public void updateRotation(class_2338 class_23382, class_2350 class_23502, float f) {
        long l = b ^ 0x3726AB73FEA7L;
        RotationManagerImpl c_89894F = callSite;
        CallSite callSite = RotationManagerImpl.b("\u00f8", (Object)RotationManagerImpl.b("\u00f5", (Object)RotationManagerImpl.b("G", (long)-3357446878948247689L, (long)l), (long)-3360103732332471121L, (long)l), (long)-3361296602655237174L, (long)l);
        RotationManagerImpl.b("\u00f8", (Object)c_89894F, (Object)callSite, (Object)class_23382, (Object)class_23502, (float)f, (long)-3359705173665409136L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void updateRotation(class_3965 var1_1, float var2_2) {

    }
    @Override
    public void updateRotation(class_1297 object, float f) {
        long l = b ^ 0x2D9438F24BL;
        RotationManagerImpl c_89894F = object2;
        Object object2 = object;
        object = c_89894F;
        object2 = RotationUtils.getRotations((class_243)((Object)RotationManagerImpl.b("\u00de", (Object)object2, (boolean)((5 >> 2)) != 0, (long)-2481971719641867132L, (long)l)));
        ((RotationManagerImpl)object).updateRotation((float)object2[2 & 5], (float)object2[3 & 5], f);
    }

    @Deprecated
    public boolean j(class_1297 class_12972, float f, float f2) {
        long l = b ^ 0x2A29B4588887L;
        float f3 = f2;
        RotationManagerImpl c_89894F = this;
        return (boolean)RotationManagerImpl.b("\u00de", (Object)class_12972, (float)f, (float)f3, (long)-6377205464799740882L, (long)l);
    }

    public class_3965 decode7(class_2338 class_23382, float f, float f2) {
        long l = b ^ 0x6DA13A7D84C0L;
        RotationManagerImpl c_89894F = callSite;
        CallSite callSite = RotationManagerImpl.b("\u00f8", (Object)RotationManagerImpl.b("\u00f5", (Object)RotationManagerImpl.b("G", (long)-6124709273289765616L, (long)l), (long)-6108611782642391352L, (long)l), (long)-6107694682063527507L, (long)l);
        return RotationManagerImpl.b("\u00f8", (Object)c_89894F, (Object)callSite, (Object)class_23382, (float)f, (float)f2, (long)-6108426176605672843L, (long)l);
    }

    @Subscribe(stage=Stage.ALL, priority=-999)
    private void field350(EventPacket$Send eventPacket$Send) {
        block18: {
            class_2828 class_28282;
            block22: {
                RotationManagerImpl c_89894F;
                RotationManagerImpl c_89894F2;
                block21: {
                    boolean bl;
                    block20: {
                        int n;
                        block19: {
                            Object object;
                            block17: {
                                long l = b ^ 0x1673EB87CD6L;
                                n = RotationManagerImpl.field84();
                                c_89894F2 = this;
                                object = this = eventPacket$Send.getPacket();
                                try {
                                    try {
                                        if (n == 0) break block17;
                                        if (!(object instanceof class_2828)) break block18;
                                    }
                                    catch (class_151 class_1512) {
                                        throw RotationManagerImpl.b(class_1512);
                                    }
                                    object = this;
                                }
                                catch (class_151 class_1513) {
                                    throw RotationManagerImpl.b(class_1513);
                                }
                            }
                            class_28282 = (class_2828)object;
                            try {
                                try {
                                    bl = class_28282.method_36172();
                                    if (n == 0) break block19;
                                    if (bl) {
                                    }
                                    break block18;
                                }
                                catch (class_151 class_1514) {
                                    throw RotationManagerImpl.b(class_1514);
                                }
                                bl = eventPacket$Send.getStage().equals((Object)Stage.PRE);
                            }
                            catch (class_151 class_1515) {
                                throw RotationManagerImpl.b(class_1515);
                            }
                        }
                        try {
                            try {
                                try {
                                    if (n == 0) break block20;
                                    if (!bl) break block21;
                                }
                                catch (class_151 class_1516) {
                                    throw RotationManagerImpl.b(class_1516);
                                }
                                c_89894F = c_89894F2;
                                if (n != 0) {
                                }
                                break block22;
                            }
                            catch (class_151 class_1517) {
                                throw RotationManagerImpl.b(class_1517);
                            }
                            bl = c_89894F.invoke39;
                        }
                        catch (class_151 class_1518) {
                            throw RotationManagerImpl.b(class_1518);
                        }
                    }
                    if (bl) {
                        Object object = this = (IMixinServerboundMovePlayerPacket)((Object)class_28282);
                        object.setYaw(c_89894F2.field600);
                        object.setPitch(c_89894F2.field128);
                    }
                }
                c_89894F = c_89894F2;
            }
            class_2828 class_28283 = class_28282;
            c_89894F2.field270 = class_28283.method_12271(-999.0f);
            c_89894F.string26 = class_28283.method_12270(-999.0f);
        }
    }

    @Subscribe
    private void field577(EventPacket$Receive object) {
        block5: {
            class_2596<?> class_25962;
            block4: {
                long l = b ^ 0x3838E03A383FL;
                int n = RotationManagerImpl.field84();
                RotationManagerImpl c_89894F = class_25963;
                class_2596<?> class_25963 = object;
                object = c_89894F;
                class_25962 = class_25963 = ((EventPacket)((Object)class_25963)).getPacket();
                try {
                    try {
                        if (n == 0) break block4;
                        if (!(class_25962 instanceof class_2708)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RotationManagerImpl.b(class_1512);
                    }
                    class_25962 = class_25963;
                }
                catch (class_151 class_1513) {
                    throw RotationManagerImpl.b(class_1513);
                }
            }
            class_2708 unused0 = (class_2708)class_25962;
            ((RotationManagerImpl)object).invoke39 = 3 & 4;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isLookingAt(class_2338 object, class_2350 class_23502) {
        class_2350 class_23503;
        block7: {
            long l = b ^ 0x51EB1C375A28L;
            int n = RotationManagerImpl.field364();
            RotationManagerImpl c_89894F = object2;
            Object object2 = object;
            object = c_89894F;
            object2 = ((RotationManagerImpl)object).getLookRaycast((class_2338)object2);
            try {
                try {
                    if (((class_3965)object2).method_17783() == class_239.class_240.field_1333) return false;
                    class_23503 = class_23502;
                    if (n != 0) break block7;
                }
                catch (class_151 class_1512) {
                    throw RotationManagerImpl.b(class_1512);
                }
                if (class_23503 == null) return true;
            }
            catch (class_151 class_1513) {
                throw RotationManagerImpl.b(class_1513);
            }
            class_23503 = class_23502;
        }
        try {
            if (class_23503 != ((class_3965)object2).method_17780()) return false;
            return true;
        }
        catch (class_151 class_1514) {
            throw RotationManagerImpl.b(class_1514);
        }
    }

    public boolean string50() {
        long l = b ^ 0x54675EBA2879L;
        return (Boolean)Rotations.field343.invoke107.getValue();
    }

    @Override
    public class_3965 getLookRaycast(class_2338 object) {
        long l = b ^ 0x5BBE53F4E8C0L;
        RotationManagerImpl c_89894F = object2;
        Object object2 = object;
        Object object3 = object = c_89894F;
        return RotationManagerImpl.b("\u00f8", (Object)object3, (Object)object2, (float)RotationManagerImpl.b("\u00f5", (Object)object, (long)-4106785710624917482L, (long)l), (float)RotationManagerImpl.b("\u00f5", (Object)object3, (long)-4090550983334027110L, (long)l), (long)-4105105940306557175L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=-999)
    private void l(EventTravel object) {
        block20: {
            float f;
            Object object2;
            block26: {
                Object object3;
                block24: {
                    block25: {
                        float f2;
                        Object object4;
                        int n;
                        block23: {
                            Object object5;
                            block21: {
                                block22: {
                                    boolean bl;
                                    block18: {
                                        long l = b ^ 0x4307D82FAC50L;
                                        n = RotationManagerImpl.field364();
                                        RotationManagerImpl c_89894F = object6;
                                        Object object6 = object;
                                        object = c_89894F;
                                        try {
                                            block19: {
                                                try {
                                                    try {
                                                        try {
                                                            bl = ((RotationManagerImpl)object).field457;
                                                            if (n != 0) break block18;
                                                            if (bl) break block19;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw RotationManagerImpl.b(class_1512);
                                                        }
                                                        bl = ((RotationManagerImpl)object).field271;
                                                        if (n != 0) break block18;
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw RotationManagerImpl.b(class_1513);
                                                    }
                                                    if (!bl) break block20;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw RotationManagerImpl.b(class_1514);
                                                }
                                            }
                                            bl = ((RotationManagerImpl)object).field573();
                                        }
                                        catch (class_151 class_1515) {
                                            throw RotationManagerImpl.b(class_1515);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                if (!bl) break block20;
                                                object4 = object6;
                                                object5 = object;
                                                if (n != 0) break block21;
                                            }
                                            catch (class_151 class_1516) {
                                                throw RotationManagerImpl.b(class_1516);
                                            }
                                            if (!((RotationManagerImpl)object5).field489) break block22;
                                        }
                                        catch (class_151 class_1517) {
                                            throw RotationManagerImpl.b(class_1517);
                                        }
                                        f2 = ((RotationManagerImpl)object).field220;
                                        break block23;
                                    }
                                    catch (class_151 class_1518) {
                                        throw RotationManagerImpl.b(class_1518);
                                    }
                                }
                                object5 = object;
                            }
                            f2 = ((RotationManagerImpl)object5).field270;
                        }
                        try {
                            try {
                                ((EventTravel)object4).setYaw(f2);
                                object2 = object6;
                                object3 = object;
                                if (n != 0) break block24;
                                if (!((RotationManagerImpl)object3).field489) break block25;
                            }
                            catch (class_151 class_1519) {
                                throw RotationManagerImpl.b(class_1519);
                            }
                            f = ((RotationManagerImpl)object).invoke98;
                            break block26;
                        }
                        catch (class_151 class_15110) {
                            throw RotationManagerImpl.b(class_15110);
                        }
                    }
                    object3 = object;
                }
                f = ((RotationManagerImpl)object3).string26;
            }
            ((EventTravel)object2).setPitch(f);
        }
    }

    @Override
    public boolean isLookingAt(class_1297 object) {
        long l = b ^ 0x484564A2A595L;
        RotationManagerImpl c_89894F = object2;
        Object object2 = object;
        object = c_89894F;
        Object object3 = object;
        return (boolean)RotationManagerImpl.b("\u00f8", (Object)object3, (Object)object2, (float)((RotationManagerImpl)object).field270, (float)((RotationManagerImpl)object3).string26, (long)-8478604077716413349L, (long)l);
    }

    public RotationManagerImpl() {
        long l = b ^ 0x10F4C66D747BL;
        int n = RotationManagerImpl.field364();
        RotationManagerImpl c_89894F = this;
        RotationManagerImpl c_89894F2 = this;
        c_89894F2.field489 = (2 & 5) != 0;
        c_89894F2.field154 = (3 >> 2) != 0;
        this.invoke78 = 0L;
        this.invoke39 = (3 & 4) != 0;
        c_89894F.field457 = this.invoke39;
        c_89894F.field271 = (3 >> 2) != 0;
        int n2 = n;
        try {
            RusherhackImpl49.invoke132.subscribe(this);
            if (Setting.string140()) {
                RotationManagerImpl.field557(++n2);
            }
        }
        catch (class_151 class_1512) {
            throw RotationManagerImpl.b(class_1512);
        }
    }

    private class_3965 string95(class_243 class_2432, class_2338 object, float f, float f2) {
        Object object2;
        block4: {
            block5: {
                long l = b ^ 0x5E5D78C6829EL;
                CallSite callSite = RotationManagerImpl.b("\u00de", (long)-5952035549134016796L, (long)l);
                float f3 = f;
                RotationManagerImpl c_89894F = this;
                class_243 class_2433 = class_2432;
                CallSite callSite2 = RotationManagerImpl.b("\u00f8", (Object)class_2433, (Object)RotationManagerImpl.b("\u00f8", (Object)RotationManagerImpl.b("\u00de", (float)f2, (float)f3, (long)-5951152434204835849L, (long)l), (double)RotationManagerImpl.b("\u00f8", (Object)class_2433, (Object)RotationManagerImpl.b("\u00de", (Object)object, (long)-5950472872605178743L, (long)l), (long)-5947311808172606553L, (long)l), (long)-5953452532726459706L, (long)l), (long)-5953666967295062245L, (long)l);
                class_2338 class_23382 = object;
                object2 = object = RotationManagerImpl.b("\u00de", (Object)class_2433, (Object)callSite2, (Object)class_23382, (Object)RotationManagerImpl.b("\u00f8", (Object)RotationManagerImpl.b("G", (long)-5954151636900328626L, (long)l).snapPoint, (Object)class_23382, (long)-5949370152465772065L, (long)l), (Object)RotationManagerImpl.b("G", (long)-5955941819763034349L, (long)l), (Object)RotationManagerImpl.b("G", (long)-5951070568964137273L, (long)l), (Object)RotationManagerImpl.b("\u00f5", (Object)RotationManagerImpl.b("G", (long)-5954151636900328626L, (long)l), (long)-5951531034239655786L, (long)l).shouldResortLists, (long)-5952079971061797206L, (long)l);
                try {
                    try {
                        if (callSite != false) break block4;
                        if (object2 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RotationManagerImpl.b("\u00de", (Object)class_1512, (long)-5954922588526295049L, (long)l);
                    }
                    CallSite callSite3 = callSite2;
                    return RotationManagerImpl.b("\u00de", (Object)callSite3, (Object)RotationManagerImpl.b("\u00de", (Object)RotationManagerImpl.b("\u00f8", (Object)class_2432, (Object)callSite2, (long)-5949751714422922912L, (long)l), (long)-5951293786584730653L, (long)l), (Object)RotationManagerImpl.b("\u00de", (Object)callSite3, (long)-5947793563404399522L, (long)l), (long)-5949601463093576561L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RotationManagerImpl.b("\u00de", (Object)class_1513, (long)-5954922588526295049L, (long)l);
                }
            }
            object2 = object;
        }
        return object2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string120(EventRenderEntity$State object) {
        Object object2;
        block11: {
            boolean bl;
            int n;
            block10: {
                long l = b ^ 0x13781794CC98L;
                n = RotationManagerImpl.field364();
                RotationManagerImpl c_89894F = object3;
                Object object3 = object;
                object = c_89894F;
                class_1297 class_12972 = ((EventRenderEntity$State)object3).getEntity();
                try {
                    try {
                        bl = class_12972 instanceof class_746;
                        if (n != 0) break block10;
                        if (!bl) return;
                    }
                    catch (class_151 class_1512) {
                        throw RotationManagerImpl.b(class_1512);
                    }
                    bl = class_12972.equals(Globals.mc.field_1724);
                }
                catch (class_151 class_1513) {
                    throw RotationManagerImpl.b(class_1513);
                }
            }
            if (!bl) return;
            object2 = object3 = ((EventRenderEntity$State)object3).getRenderState();
            try {
                try {
                    if (n != 0) break block11;
                    if (!(object2 instanceof class_10042)) return;
                }
                catch (class_151 class_1514) {
                    throw RotationManagerImpl.b(class_1514);
                }
                object2 = object3;
            }
            catch (class_151 class_1515) {
                throw RotationManagerImpl.b(class_1515);
            }
        }
        class_10042 class_100422 = (class_10042)object2;
        try {
            if (!((RotationManagerImpl)object).field573()) return;
            class_10042 class_100423 = class_100422;
            class_100423.field_53446 = ((RotationManagerImpl)object).field220;
            class_100423.field_53448 = ((RotationManagerImpl)object).invoke98;
            return;
        }
        catch (class_151 class_1516) {
            throw RotationManagerImpl.b(class_1516);
        }
    }

    public boolean field573() {
        boolean bl;
        block11: {
            block12: {
                boolean bl2;
                block9: {
                    long l = b ^ 0x5BBCB5716956L;
                    int n = RotationManagerImpl.field364();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl2 = this.field489;
                                        if (n != 0) break block9;
                                        if (!bl2) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw RotationManagerImpl.b(class_1512);
                                    }
                                    bl = this.field154;
                                    if (n != 0) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw RotationManagerImpl.b(class_1513);
                                }
                                if (!bl) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw RotationManagerImpl.b(class_1514);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1515) {
                        throw RotationManagerImpl.b(class_1515);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe(priority=1000, stage=Stage.PRE)
    private void string147(EventUpdate object) {
        long l = b ^ 0x10FD65BAB56AL;
        RotationManagerImpl c_89894F = object2;
        Object object2 = object;
        ((RotationManagerImpl)(object = c_89894F)).field154 = ((RotationManagerImpl)object).field489;
        ((RotationManagerImpl)(object = c_89894F)).invoke39 = 5 >> 3;
        ((RotationManagerImpl)(object = c_89894F)).field489 = ((RotationManagerImpl)(object = c_89894F)).invoke39;
        ((RotationManagerImpl)object).field271 = ((RotationManagerImpl)object).field457;
        ((RotationManagerImpl)object).field457 = 3 ^ 3;
    }

    public static void field557(int n) {
        field582 = n;
    }

    public static int field84() {
        return field582;
    }

    public static int field364() {
        int n = RotationManagerImpl.field84();
        try {
            if (n == 0) {
                return 45;
            }
        }
        catch (class_151 class_1512) {
            throw RotationManagerImpl.b(class_1512);
        }
        return 0;
    }

    static {
        b = RusherhackImpl47.a(-781206256670647260L, 4930470302880073742L, MethodHandles.lookup().lookupClass()).a(217759671831533L);
        long l = b ^ 0x330793F6D213L;
        e = new Object[153];
        f = new String[153];
        RotationManagerImpl.c();
        if (RotationManagerImpl.field84() == 0) {
            RotationManagerImpl.field557(99);
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 31;
            case 1 -> 1;
            case 2 -> 5;
            case 3 -> 21;
            case 4 -> 24;
            case 5 -> 37;
            case 6 -> 16;
            case 7 -> 60;
            case 8 -> 42;
            case 9 -> 32;
            case 10 -> 8;
            case 11 -> 27;
            case 12 -> 0;
            case 13 -> 47;
            case 14 -> 44;
            case 15 -> 25;
            case 16 -> 36;
            case 17 -> 46;
            case 18 -> 14;
            case 19 -> 52;
            case 20 -> 15;
            case 21 -> 43;
            case 22 -> 4;
            case 23 -> 33;
            case 24 -> 13;
            case 25 -> 29;
            case 26 -> 10;
            case 27 -> 28;
            case 28 -> 53;
            case 29 -> 19;
            case 30 -> 30;
            case 31 -> 62;
            case 32 -> 40;
            case 33 -> 17;
            case 34 -> 41;
            case 35 -> 54;
            case 36 -> 26;
            case 37 -> 35;
            case 38 -> 38;
            case 39 -> 58;
            case 40 -> 12;
            case 41 -> 48;
            case 42 -> 51;
            case 43 -> 56;
            case 44 -> 34;
            case 45 -> 39;
            case 46 -> 59;
            case 47 -> 49;
            case 48 -> 6;
            case 49 -> 18;
            case 50 -> 45;
            case 51 -> 50;
            case 52 -> 55;
            case 53 -> 20;
            case 54 -> 63;
            case 55 -> 9;
            case 56 -> 22;
            case 57 -> 11;
            case 58 -> 57;
            case 59 -> 7;
            case 60 -> 2;
            case 61 -> 3;
            case 62 -> 23;
            default -> 61;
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
        RotationManagerImpl.f[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = e;
        e[0] = "\nSy1\u0018<\nSnm\u00143\u0010\u0018ns\u0014&\u0017i>&C`";
        objectArray[1] = "{FS=)T{FDa%[a\rD\u007f%Nf|\u0015 }\u0019vOF`7b'\u0017\u0017";
        objectArray[2] = "\u0011GoR \u0003\r]m\u000e:\u0017\u001d^&\u001f>\u001f\u001b[|R;\u001b\u000eY&\u0128";
        objectArray[3] = Integer.TYPE;
        RotationManagerImpl.f[3] = "java/lang/Integer";
        objectArray[4] = "==g\rQ ==pQ]/'vpO]: \u0007!\u0010\ty";
        objectArray[5] = "\u00199\u00189Ej\u00199\u000feIe\u0003r\u000f{Ip\u0004\u0003^$\u001b;";
        objectArray[6] = "\u001fN\u000eRss\u001fN\u0019\u000e\u007f|\u0005\u0005\u0019\u0010\u007fi\u0002tKI/";
        objectArray[7] = Float.TYPE;
        RotationManagerImpl.f[7] = "java/lang/Float";
        objectArray[8] = "*71kQQ6-37KE&.x&LV k% WP,+1kpA11?+D";
        objectArray[9] = Boolean.TYPE;
        RotationManagerImpl.f[9] = "java/lang/Boolean";
        objectArray[10] = "d`\tEWIoo\u0018\n*\\}u\u001aI";
        objectArray[11] = Long.TYPE;
        RotationManagerImpl.f[11] = "java/lang/Long";
        objectArray[12] = ")\\\u0003]\f:)\\\u0014\u0001\u000053\u0017\u0014\u001f\u0000 4fDFRa";
        objectArray[13] = "kllm\u0004p`c}\"g}ue";
        objectArray[14] = Void.TYPE;
        RotationManagerImpl.f[14] = "java/lang/Void";
        objectArray[15] = "\u001cRm\u001dq)\u001cRzA}&\u0006\u0019z_}3\u0001h+\u0007/";
        objectArray[16] = "T8'R\u0005IT80\u000e\tFNs0\u0010\tSI\u0002aOP\u0012";
        objectArray[17] = "~JLm\u0019VuE]\"xX~NYx";
        objectArray[18] = "=h\u0004~\u0018J!r\u0006\"\u0002^1qM3\u0006V7t\u0017~\u000bO;4\u0016$\u0003S!41?\u001e^&s\f>?K;v\u0010";
        objectArray[19] = "A9";
        objectArray[20] = "nb\u000by*\u007frx\t%0kb{B44cd~\u0018y9zh>\t!=ducB9=~v\u007f\u001e<vOwu\u0002#\bkb{\t#";
        objectArray[21] = "8^Xzh=8^O&d2\"\u0015O8d'%d\u001ea<b";
        objectArray[22] = "h8&!NQh81}B^rs1cBKu\u0002d<\u001b";
        objectArray[23] = "2K!\u0012\n\f2K6N\u0006\u0003(\u00006P\u0006\u0016/qg\n_U";
        objectArray[24] = "z1\u0003;|\u007fz1\u0014gpp`z\u0014ypeg\u000bD,$/07\u001btbeKfC'";
        objectArray[25] = Double.TYPE;
        RotationManagerImpl.f[25] = "java/lang/Double";
        objectArray[26] = ".?.=\u0011D.?9a\u001dK4t9\u007f\u001d^3\u0005i\"L";
        objectArray[27] = "\u001a\b_\u0016+m\u001a\bHJ'b\u0000CHT'w\u00072\u001c\fp";
        objectArray[28] = "Yv\u0019O[MYv\u000e\u0013WBC=\u000e\rWWDL_R\u0001\u0010";
        objectArray[29] = "\u000e.F\u001e2\u0004\u000e.QB>\u000b\u0014eQ\\>\u001e\u0013\u0014\u0001\u0007m[";
        objectArray[30] = "HpG8J>HpPdF1R;PzF$UJ\u0002$\u001e`";
        objectArray[31] = "o\t^*\f*o\tIv\u0000%uBIh\u00000r3\u0019=Tz%\u000fFe\u00120^_\u00132Q";
        objectArray[32] = ">]\"D <\"G \u0018:(2Dk\t> 4A1D\u0414";
        objectArray[33] = "\u001f?b{9 \u0003%`'#4\u0013&+6'<\u0015#q{*%\u0019cB9$7\u0011!v";
        objectArray[34] = "=\u001b1)Q\u001b!\u00013uK\u000f1\u0002xdL\u001c7G3qF\u0000&G\u0013qF\u0000&+#t";
        objectArray[35] = "-b/`h)1x-<r=!{f-v5'~<`\u0445";
        objectArray[36] = "\u007fsJN(!\u007fs]\u0012$.e8]\f$;bI\u000fPu|#";
        objectArray[37] = "ec,s^\byy./D\u001cize>@\u0014o\u007f?sM\rc?.+I\u0013~be/I\u0013nt9si\u000bo\u007f?\u000fI\u0013nt9\u0018B\tce2y\u007f\tke.";
        objectArray[38] = "L\u0015w\u00047oL\u0015`X;`V^`F;uQ/2\u001aj7\u0015";
        objectArray[39] = "?w2{\u0018r#m0'\u0002f3n{6\u0006n5k!{\u000bw9+0#\u000fi$v{%\u0006f)`'{/q5k!\u0005\u0006f)`'\u0000\u001ac1q0";
        objectArray[40] = "\u001b\u001c";
        objectArray[41] = "U\u0000\u001a\u001d:\u0005I\u001a\u0018A \u0011Y\u0019SP$\u0019_\u001c\t\u001d)\u0000S\\\u0018E-\u001eN\u0001SC$\u0011C\u0017\u000f\u001d\r\u0006_\u001c\tg:\u0011L\u0017\u0011";
        objectArray[42] = "+\u000e\u0004\bM\r7\u0014\u0006TW\u0019'\u0017MES\u0011!\u0012\u0017\b^\b-R\u0016RV\u00147R\fDU\u001d'\b\u0010\bo\u0014%\u0005\u0006Tv\u00164\t\u0017\u0002}\r-\u0010\u0007CM";
        objectArray[43] = "c\bJW@X\u007f\u0012H\u000bZLo\u0011\u0003\u001a^Di\u0014YWS]eTH\u000fWCx\t\u0003\u001a^Di\u0014YW[C|\u000fYWw[i\u0014Y0\\]y\u000ey\u0010QF";
        objectArray[44] = "\u0000\u001fLwQ\u0007\u001c\u0005N+K\u0013\f\u0006\u0005:O\u001b\n\u0003_wJ\u001f\u001f\u0001\u0005\u050d";
        objectArray[45] = "\u0017-\u0013#\u0002\t\u000b7\u0011\u007f\u0018\u001d\u001b4Zn\u001f\u000e\u001dq\u0007h\u0004\b\u00111\u0013#2\u0013\u00173\u0011l\u001e/\u001d+\u0000d\u001e\u001b";
        objectArray[46] = "O\bSNn,D\u0007B\u0001\u0002/J\u0005@N.";
        objectArray[47] = "\t(b>\u0005\u001f\u00152`b\u001f\u000b\u00051+s\u0018\u0018\u0003t`f\u0012\u0004\u0012tqi\u0007\u000fH\u001fsu\u0019\u001e";
        objectArray[48] = "_\u001c\u0018Xo0C\u0006\u001a\u0004u$S\u0005Q\u0015r7U@\u001a\u0000x+D@\f\u0002|\"U@,\u0002|\"U";
        objectArray[49] = "c^\u0004\ne$\u007fD\u0006V\u007f0oGMG{8iB\u0017\nv!e\u0002\u0002Gt4\u007f_\fVd\u007f|M\u0000Or%\"e.Mo8b\u007f\u0006Va4~N\fQy5AC\u0015AG=mU\u0006VG0oG\u0006P";
        objectArray[50] = "1RM 1v1RZ|=y+\u0019Zb=l,h\u000b6n'";
        objectArray[51] = "=\u00150\u0000/2)\u00181k03*\u00138\u0007\u0002giLoPU 3\u001db\u0013$b-\b_";
        objectArray[52] = "\\ \u0015\u0010\u0015T\f$LH$\u0142e\u007f\u0015\u001a]A\u0018?L\t@";
        objectArray[53] = "4\u0006_S4\u0017&\u0005LARr\u001e6'R/R5\u001d\u001a@,A'";
        objectArray[54] = "\u00063g[)\u0007V7>\u0003\u0018\u0402?o:Y'\u0015D?>\u0007}";
        objectArray[55] = "\u0013'\u001d4\\'\u0016/[2,>\u00175\u00074@\fCq]i,2\u00143\u0000#P7\u001cu\u0006SL8J\"\u00030E \u00118g";
        objectArray[56] = "\r\u0002sbX\u0013HWp-5M\\Do:Y\u007f\r\t1f\u0005(SJ\u007f$Q\u0012\u000fX?/5\u0014\u000bD00\u000eQ^G\u007f]";
        objectArray[57] = "3\u007f=>ys!;`4I-,:0=%\u001fzxiesH\u007f$2e\"3/ l?I";
        objectArray[58] = "\u0002\u0019p\u0017!\"\u0000\u0016n\u0007\\p\u001a\u0012s\u00055|#\u001cs\u00151\u001aC\u0017uW7a\u0013\u0013+\r\\";
        objectArray[59] = "\f`\u0007A\u0016\u0000Na\u001b\u0011)F\u001a`-\u0014V=J#\u0016\u0004E@\nz\u0005\u0019)T\u001e \u0011\r\u0013@Kr\u0019}";
        objectArray[60] = "}\u007fM6DJ<n\u001f`=\u0013 mA?Q!t,\u001af\u0007v-r\u00113Y\u0015$jJ)=Kr{X4@\u000b+hEX";
        objectArray[61] = "\u001aF:oCmJBc7r\u046f#\u0019:e\u000bx^Ycv\u0016";
        objectArray[62] = "S\u00162<]\t\u0003\u0012kdl\r\u0012\u0018d \u0001*\r\bd \r\u0017\ft1f\u0010O\u0007Ot3\u0013\u0000jN\u007f6\u000b\u001c[\u0014qf]pWKg%\u0000\r\u0017\u0012t8l\u0019\u0003H`,V\rV\u001ah\\";
        objectArray[63] = "WTq\u0019n1\u0015Uj\\\n\u054cj\u0017sA5&\u0011Gw\u001foM";
        objectArray[64] = "c\"=\r\u0002\u0010x.5\u0013~Dq8\n\b\u0017DqD!\t\u0006Zzy3\n\u0015H\u001c";
        objectArray[65] = "86~!\u001b1;jz/ d//\u001c?\\`\"SyaJr..98YoB";
        objectArray[66] = "\u0014xP8\b;\u0011p\u0016>x\"\u0010jJ8\u0014\u0010G*\u001bbCG\u0017tKf\t.\ftC0x.\u0013lM/\u0004+\u001b*K_";
        objectArray[67] = "g;Xqx>7?\u0001)I\u016d^c\u0006~qx%f\u000b)$G";
        objectArray[68] = ":P\u001f#wy>\u0013\ne\u0005sF\u0016Os|n;V\u0016`a\u0002";
        objectArray[69] = "`\u0005jI&n0\u00013\u0011\u0017j!\u000b<UzM>\u001b<Uvp?gh\u0016}n5\u001a(OnsYZjCn{$\u001a3Ps\u0017dX?P{j$\u0001,M\u0017~0[8Y-je\t0)";
        objectArray[70] = "6+iO\u001b4f/0\u0017*\u0541\u000fw4M\u0015&t'0\u0013OM";
        objectArray[71] = "blLl\u0001rgd\njq`joRg&70?\r\u000b\u0018`qeFw\u001dh7c";
        objectArray[72] = "n_[&#2/N\tpZk3MW/6Yg\f\fxc\u000ec\u000e]16s#WN,Z3a[N$'s8HSHg14H[5'h'U7";
        objectArray[73] = "]q?0\u007f\u001aXyy6\u000f\u0003Yc%0c1\r'~o\u000f[\u000bu<;r\u001bRf!W2Y^f)*r\u0000M{E>a\u001cSo9;iZU\u001f";
        objectArray[74] = "\u0001 \u000fNsm\u000f:\u0019\rHs\u000f2\u0004\u001c\u001f$UcPp'b\u0001a[\u0000)x\u0017\"";
        objectArray[75] = "z\u007fTIe\u0018\u007fw\u0012O\u0015\tjlGJndx/IEw\u0015y|\u0013\u0015\u0015Zqs\u0011En\nu-K.";
        objectArray[76] = "(4\u0018eG\u0007x0A=v\u0222\u0011hEgI\u0015j8A9\u0013";
        objectArray[77] = "s0X \\?v/[sl=i2\\t\u0017P{qR{\u000e!z\"\b+lnr-\n{\u0017>vsP\u0010";
        objectArray[78] = "\u0015\u0003`^A\n]Q#Up\u0002E\u000b\u0012\u0019O\r]\u0001oY\u0016\u001e@m/\u001b\u001a\u001eH\u0010oB\t\u0003$P-N\t\u000bY\u0010t]\u0014g";
        objectArray[79] = "'s}:B8}}-l.lp}w:B^ 1-`\u0017\ttom:^uqg+<.3okp1\u001fia;&]";
        objectArray[80] = "`I\u0000\u000bOR0MYS~\u022aY\u0015]\tA@\"EYW\u001b";
        objectArray[81] = "\t\u001e=i,\u0000\nB9g\u0017U\u001e\u0007V\u007fh:NDmo{G\u000e\u001d~r\u0017";
        objectArray[82] = "#>Y\u001a,\u001eq?_\u0002I\u0001 ,T\u0014%3}k\u000eKIXw,\u000b\u001er\u001d\"/Ds&\u000bw9\r\u0014)\\};4";
        objectArray[83] = "\u001cmsNf\u0003Li*\u0016W\u0548%2sD.\u0016Xr*W3";
        objectArray[84] = "zz\u00003on\u007frF5\u001fw~h\u001a3sE*,@l\u001f{}n\u001d$c~u(\u001bTv|is\n(st/uz";
        objectArray[85] = "MhOF?gN4KH\u0004&Zq$P{]\n2\u001f@h Jk\f]\u00044^1\u0018I> \u000bc\u00109";
        objectArray[86] = "70*#o\u0005#=+Hp\u0004 6\"$BPciup\u0015S.<\"$$\t ltH";
        objectArray[87] = "/\u0001:h\u0014S;\f;\u0003\u000bR8\u00072o9\u0006{Xj3nV*\u001d2s\u0012S\"[4\u0003TM.\u000092\u000eC~VU?TC{\nnz\u0001@4g>e\u0001T>\u000b*h\u0000?";
        objectArray[88] = "GS\n+Yg\u000f\u0001I ho\u001fMxlW`\u000fQ\u0005,\u000es\u0012=En\u0002s\u001a@\u00057\u0011nv\u0000G;\u0011f\u000b@\u001e(\f\n";
        objectArray[89] = " K\u000e\fFPpOWTw\u0220\u0019\u0014\u000e\u0006\u000eEdTW\u0015\u0013";
        objectArray[90] = "}\u0010&2?N,\u000e)|BK{\b\u0018+>Mj\u0015%*9$\u007f\u001a8+2Xz\u0012~-B^fN(v9\u0018q\rxL";
        objectArray[91] = "9z\u0006N/9i~_\u0016\u001e\u0383\u0000'_^d=z!\u0000M{";
        objectArray[92] = "~\u0015+>3$kN{<\rcdCo8wysD\u001483\u007frKe9`%\")}:1ui\u0013ioc}\u0019";
        objectArray[93] = ")\u0004\b|bN-G\u001d:\u0010O4\u0010\u0007:\u0010\u000b7\u001dX-k[3C\u0002FlN:E\u0015=h\r/\u0003g";
        objectArray[94] = "k8;.XK;<bvi\u01b5Rdf,VY)4br\f";
        objectArray[95] = "4)4}\u0010>v(/8t-d(\n.\u0010?dT?y\u0013)k%>*Iy\t";
        objectArray[96] = ")W\u0001v\u0019U*\r\u000b&x\u000e&\u0012\u0011x\u0014<pUL Ak\"\u0000\u000bx\b\u0017'\bM~x";
        objectArray[97] = "iL<\u001aO[(]nL6\u00024^0\u0013Z0`\u001fkE\rgd\u001d:\rZ\u001a$D)\u00106ZfH)\u0018K\u001a?[4t";
        objectArray[98] = "JGh\t\u000eS\u001cRu^0UJWT\r[YJW\f\t@[\u001e\u00160\u001f\u000b__+";
        objectArray[99] = "\u0000\u001aOY~\u0013P\u001e\u0016\u0001O\u04be9EOS6\u0006D\u0005\u0016@+";
        objectArray[100] = "Z2\u0016~KS\u00079\u0002/6OZ1\u0002ra\u0018\u0005lY\u001eXOV5\u0003d\nNP-";
        objectArray[101] = "\u0010oFEQhRn]\u00005\u01f0-,D\u001d\n\u007fV|@CP\u0014D{\u001a\u0012E.P.H\u001a5";
        objectArray[102] = "\u0010^\t8X!\u0015K\u001f;c\u0559wID|\u000e!K\\\u001f,\f";
        objectArray[103] = "Aw\t\u0015`@\u0003v\u0015E_\u0006Ww*H#\u0016Z\u000bO\u00165\u0004Vv\u000fO&\u0019:b\u001b\u00152\r\u0000vNG:}";
        objectArray[104] = "\\gA~\u001cVYo\u0007xlOXu[~\u0000}\f1\u0001 lJV9P}\u000fCNbJ\u0019\u0005DOnKe\u0000L\th;";
        objectArray[105] = "HJ>\t]+\u001aX-O\"?F[7\u0012N\r\u0012\u0019nD\u001fZHX:E\u00125MG9\u0016\"9FN+\nSkT]mu";
        objectArray[106] = "\\\u0010'kSMNTzac\u0013CU*h\u000f!\u0017\u0013p0[v\u0013\u0016 v\u000f\u000bSO3kcK\u0011C3c\u001e\u000bHP.\u000f";
        objectArray[107] = "n_&\u001eV$|\\5\f0tg_7\u000bK\u0019u\u001c9\u0004RhtOcT0'|@a\u0004Kwx\u001e;o";
        objectArray[108] = "<\u000bDv\u001b2l\u000f\u001d.*$h\u0015?qM(_\u0000\n}C0yiG,VthR\u0002yU;\u0005\u0002\u001dyA1i\u0016\u0010x*";
        objectArray[109] = "\u0010cL\u0005B\"\u0015k\n\u00032;\u0014qV\u0005^\t@5\u000fS27\u0017wQ\u0012N2\u001f1Wb[0\u0003jF\u001e^8El6";
        objectArray[110] = ",q\tfO\u0011e\u007fIas\u000f5vS3$\\o'\u000bas\\kqN3\u000e\u001c2bS";
        objectArray[111] = ")i\u0000'\\(j,Dy`#9-;.\u00181(Q\u00063\u000fv&*\u0002p\u001a0T";
        objectArray[112] = "\u0006]+\u0005\u0017`GLySn9[O'\f\u0002\u000b\u000f\u000e|VS\\\u000b\f-\u0012\u0002!KU>\u000fna\tY>\u0007\u0013!PJ#k";
        objectArray[113] = "R\rn-\u0002 \u001b\u0003.*>>K\n4xim\u0011[l$>m\u0015\r)xC-L\u001e4";
        objectArray[114] = "'a[,Z]:fH0+M;s}5W]6\u000f\u0018kAO:rX2RRVfLhFFlr\u0019:N6";
        objectArray[115] = "I\u0007Qu\u0011L\u0014\fE$lPI\u0004Ey;\u0007\u0017S\u001d\u0015\u000e\u0007X\u0000@+\r]RP";
        objectArray[116] = "a{>\u001c^\u000e1\u007fgDo\u03d6X#`\u0013WH#&mD\u0002w";
        objectArray[117] = "5\u00062EXquJ.Y?\u04a4H\t*_Qe6\u0006*I\u0002";
        objectArray[118] = "gKedeP7O<<T\u0178^@4~3Y\"E<85)b\u0013&;9\u0012'F%tT\u0013,C=heI\"\u0013k\u0004i\u00164P6y)O'MZm=\u00153Y`yhG;)";
        objectArray[119] = "\u0013kb\u001fJqJ?o\u001bw\u039av7~\u001dG-\u00192a\u001e\u0014\u001dKkk\t\u001b`\u000b2x\u0014w I>x\u001c\n`\u0010-epI\u007f\u0014kj\u000b\u0019{J1\u0001";
        objectArray[120] = "XX\f\"\u001b\u0007\u0018\u0014\u0010>|\u03f5%T\u00069\u001c\u0012W\u0014J%\u0000";
        objectArray[121] = "V\u000f_\u001b\"z\u0006\u000b\u0006C\u0013\u017aoP_\u0011jo\u0012\u0010\u0006\u0002w";
        objectArray[122] = "L:\u0006n\u0005bX7\u0007\u0005\u001ac[<\u000ei(7\u0018cY9\u007fgI&\u000eu\u0003bA`\b\u0005";
        objectArray[123] = "pD[,`{)\u0010V(]\u03d3\u0015\u0012V9:gi\u0017^\u007f<\u0017|\u0015B$-ky\u001d\u0004\"]+/\u0007\u0007.fnz\u0004HC2x/\u0012\u0001$=/%\u00108'=|vD\u0001$6lm{W<2).\u000bY&$j\u0015\u0018U*!hdJG9g\u0017~\u001dW('{j\u0010VC";
        objectArray[124] = "\u0012\u001b!\u001cCJSA \u0011;\u001e\u0006VK\u001a]\u001d\u0006PJ\u000bR\r\u0006*h\u0011DA\u0011\u0013w\u001c\u0006\u001ak";
        objectArray[125] = ">\fn-q!|\u0012{\u0010g1-\rlG0k{R\u0000nl>}\u0011q,r+";
        objectArray[126] = "9i\u001d_`VimD\u0007Q\u0420\u0000bLE6_|gD\u00030/<1^\u0000<\u0014yd]OQ\u0012?a[S,RfrF?l\u0010jrNB,Iyo\"T7@kqN@:A\u0000";
        objectArray[127] = "ffX;pDb%M}\u0002Q}gHhxS\u001a#Uc=TasQ=g?ffX;pDb%M}\u0002";
        objectArray[128] = "nG>iWn7\u00133mj\u02a0\u000b\u001b\"kZ2d\u001e=h\t\u00025\u001a?9\u0001ye\u001eacjke\u0002:v\u0016nmD<\u0006";
        objectArray[129] = "\u000b-P\u0003=H\u000fnEEOCwk\u0000S6_\n+Y@+3";
        objectArray[130] = "\u001d\u00133!\u0001x\u000fWn+1&\u0002V>\"]\u0014V\u0010dz\bCR\u00154<]>\u0012L'!1~P@')L>\tS:E";
        objectArray[131] = "\u001cX&JspL\\\u007f\u0012Bc%\u0006\u007f@\"y_\nc@'\t\u0019\\sJ2s\u0015@sOB";
        objectArray[132] = "Y7p8K\u007f\t3)`z\u0432`k-:Em\u001b;)d\u001f";
        objectArray[133] = ")?c\u0017.kpkn\u0013\u0013\u04b0L<:\u0004,jwyo\u0007c\u0007vrj\u001f\u007f6,|:I\u0013n\"zg\bok*<ax";
        objectArray[134] = ":)a58\u0015<<teB\u000ex<b3$\u0019Y'}3\u0007\u0004a\"y%BZc6b#8\\<%}^";
        objectArray[135] = "\\\b^\\E1_TZR~pK\u0011<B\u0002`FmY\u001c\u0014rJ\u0010\u0019E\u0007o&\u0004\r\u001f\u0013{\u001c\u0010XM\u001b\u000b";
        objectArray[136] = "\u000e,4\"\f&\rv>rm}\u0001i$,\u0001OW+xvP\u0018Q*.2\u0001e\u0011s=/m";
        objectArray[137] = "gKhv\u0014Ac\b}0f^v^{LXXy\u000fl7\b\\'U\u00070\u001dU!B|4^@g0";
        objectArray[138] = "tb9dVj$f`<g\u038dM<<xX~vyi{\u0017\u0013p?l}\u000bn0f\u007f`g.rj\u007fh\u001an+yb\u0004\fu\"k|h\u0018x#\u0000";
        objectArray[139] = "O\u0018r1\u00111\u001f\u001c+i \u04a3v@,>\u0018w\rE!iMH\u001f\u0013q<Pr\u000bF#4 ";
        objectArray[140] = "4\u0010B\u0001\u0004V7\u001bR\u001a;\u00011\u001dM\u000elVoM\u0014S;\u000b0\u001bJ]\u0002\b;\u000bQ";
        objectArray[141] = "MT\u0014f\u001e\u001dN\u000e\u001e6\u007fFB\u0011\u0004h\u0013t\u0014SX2C#\u0012R\u000ev\u0013^R\u000b\u001dk\u007f";
        objectArray[142] = "baL\u00035\u00072e\u0015[\u0004\u018f[=\u0011\u0001;\u0015 m\u0015_a~";
        objectArray[143] = "\u000btFb\u0017qJ.Goo%\u001f9;o\u0013+\u000e4vj\u0010'Bu\u0019o\u000f$\u0011E";
        objectArray[144] = "i\u0005p6\\/8\u001b\u007fx!*o\u001dN/],~\u0000s.ZEk\u000fn/Q9n\u0007()!,l\u001bs8])d]uH[58\u000b.3\u001d\"{[\u0014";
        objectArray[145] = "!WPMc=%\u0014E\u000b\u0011,4G\\\bx<1W?Is$bGD\u0019wz8,C\f~|/WGOk:]";
        objectArray[146] = "`DNr\u000fM!U\u001c$v\u0014=VB{\u001a&i\u0017\u0019#Jq0I\u0012w\u0012\u00129QImvLo@[p\u000b\f6SF\u001c";
        objectArray[147] = "&HX\u0014^mvL\u0001Lo\u024f\u001f\u0017X\u001e\u0016xbW\u0001\r\u000b";
        objectArray[148] = "2[\n_\u0013<&V\u000b4\f=%]\u0002X>if\u0002Z\u000bilcAZYR)6B\u00154";
        objectArray[149] = "\tbnH<eYf7\u0010\r\u049f0=nBtpM}7Qi";
        objectArray[150] = "X\u0001z;\"X\u0006\b:kHDUj+o8AC\u0018vd,\u0010";
        objectArray[151] = "MQ\\<jS\u001dU\u0005d[HtP\u001c1k\u001a\u001bU\u000328*I\f\t%7W\tU\u001a8[\u0017KY\u001a0&W\u0012J\u0007\\eH\u0016\f\b'5LHVc";
        Object[] objectArray2 = objectArray;
        objectArray[152] = "%/'o?H8(4sNX9=\b~1#i~3n\"^)' sNJ=}4gt^h/<\u0017";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RotationManagerImpl.i(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RotationManagerImpl.e[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = RotationManagerImpl.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RotationManagerImpl.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = RotationManagerImpl.i(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RotationManagerImpl.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RotationManagerImpl.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RotationManagerImpl.e(clazz3, string2, clazz2)) != null) {
                    RotationManagerImpl.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RotationManagerImpl.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RotationManagerImpl.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RotationManagerImpl.j(1237554207287895L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RotationManagerImpl.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RotationManagerImpl.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = RotationManagerImpl.i(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = RotationManagerImpl.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RotationManagerImpl.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RotationManagerImpl.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        RotationManagerImpl.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RotationManagerImpl.j(1237554207287895L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RotationManagerImpl.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RotationManagerImpl.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RotationManagerImpl.j(1237554207287895L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f5' || c == '\u00c1' || c == 'G' || c == 'w') {
                field = RotationManagerImpl.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RotationManagerImpl.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RotationManagerImpl.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RotationManagerImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RotationManagerImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

