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
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_3486;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$235;
import org.rusherhack.client.impl.Rusherhack$262;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class ResizeableHudElementImpl5
extends ResizeableHudElement {
    private final BooleanSetting field468;
    private final EnumSetting<Rusherhack$235> field216;
    private final BooleanSetting string83;
    private double field60;
    private final EnumSetting<Rusherhack$262> field563;
    private static final long e;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Integer[] r;
    private static final Map s;
    private static final Object[] v;
    private static final String[] w;

    @Override
    public void renderContent(RenderContext object, double d, double d2) {
        block52: {
            CallSite callSite;
            CallSite callSite2;
            CallSite callSite3;
            Object object2;
            CallSite callSite4;
            CallSite callSite5;
            ResizeableHudElementImpl5 c_CEC10E;
            long l;
            block51: {
                CallSite callSite6;
                block50: {
                    Object object3;
                    block48: {
                        block49: {
                            l = e ^ 0x16E77BAA301FL;
                            c_CEC10E = class_17993;
                            callSite5 = ResizeableHudElementImpl5.p("\u00fc", (Object)((Object)((Rusherhack$235)((Object)ResizeableHudElementImpl5.p("\u00fc", (Object)ResizeableHudElementImpl5.p("\u00ff", (Object)c_CEC10E, (long)-6374480733635942629L, (long)l), (long)-6368838087373392876L, (long)l)))), (Object)ResizeableHudElementImpl5.p("Q", (long)-6368709656512669937L, (long)l), (long)-6376803479473672191L, (long)l);
                            callSite4 = ResizeableHudElementImpl5.p("\u00ea", (long)-6375751220248177520L, (long)l);
                            try {
                                try {
                                    object3 = ResizeableHudElementImpl5.p("\u00fc", (Object)((Object)((Rusherhack$262)((Object)ResizeableHudElementImpl5.p("\u00fc", (Object)ResizeableHudElementImpl5.p("\u00ff", (Object)c_CEC10E, (long)-6374611158729497602L, (long)l), (long)-6368838087373392876L, (long)l)))), (Object)ResizeableHudElementImpl5.p("Q", (long)-6375776072976136324L, (long)l), (long)-6375003191664489339L, (long)l);
                                    if (callSite4 != null) break block48;
                                    if (object3 != false) break block49;
                                }
                                catch (class_151 class_1512) {
                                    throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_1512, (long)-6376210666496816478L, (long)l);
                                }
                                object3 = 2 ^ 3;
                                break block48;
                            }
                            catch (class_151 class_1513) {
                                throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_1513, (long)-6376210666496816478L, (long)l);
                            }
                        }
                        object3 = false;
                    }
                    object2 = object3;
                    ResizeableHudElementImpl5 c_CEC10E2 = c_CEC10E;
                    ResizeableHudElementImpl5.p("\u00fc", (Object)c_CEC10E2, (long)-6369251936571251131L, (long)l);
                    callSite3 = ResizeableHudElementImpl5.p("\u00fc", (Object)c_CEC10E2, (long)-6376672768963982662L, (long)l);
                    RenderContext renderContext = object;
                    object = ResizeableHudElementImpl5.p("\u00fc", (Object)renderContext, (long)-6376331042389479761L, (long)l);
                    callSite2 = ResizeableHudElementImpl5.p("\u00fc", (Object)renderContext, (long)-6368518625937262884L, (long)l);
                    callSite = ResizeableHudElementImpl5.p("\u00fc", (Object)callSite3, (long)-6373835061250710366L, (long)l);
                    try {
                        ResizeableHudElementImpl5.p("\u00c8", (Object)c_CEC10E2, (double)callSite, (long)-6375316105067292966L, (long)l);
                        callSite6 = ResizeableHudElementImpl5.p("\u00fc", (Object)((Boolean)((Object)ResizeableHudElementImpl5.p("\u00fc", (Object)ResizeableHudElementImpl5.p("\u00ff", (Object)c_CEC10E2, (long)-6377047164440701231L, (long)l), (long)-6368838087373392876L, (long)l))), (long)-6368212056735879491L, (long)l);
                        if (callSite4 != null) break block50;
                        if (callSite6 == false) break block51;
                    }
                    catch (class_151 class_1514) {
                        throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_1514, (long)-6376210666496816478L, (long)l);
                    }
                    callSite6 = callSite5;
                }
                if (callSite6 != false) {
                    double d3;
                    double d4;
                    ResizeableHudElementImpl5 c_CEC10E3;
                    CallSite callSite7 = ResizeableHudElementImpl5.p("\u00fc", (Object)ResizeableHudElementImpl5.p("Q", (long)-6373894521896501518L, (long)l), (long)-6376084918979350234L, (long)l);
                    try {
                        ResizeableHudElementImpl5 c_CEC10E4 = c_CEC10E;
                        c_CEC10E3 = c_CEC10E4;
                        ResizeableHudElementImpl5.p("\u00fc", (Object)c_CEC10E4, (double)((double)ResizeableHudElementImpl5.p("\u00fc", (Object)callSite7, (long)-6368733576964933024L, (long)l) / 2.0 + 11.0), (long)-6373995141263242782L, (long)l);
                        d4 = (double)(ResizeableHudElementImpl5.p("\u00fc", (Object)callSite7, (long)-6374005983793267555L, (long)l) - 55);
                        d3 = object2 != false ? (double)(callSite + 1.0) : 0.0;
                    }
                    catch (class_151 class_1515) {
                        throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_1515, (long)-6376210666496816478L, (long)l);
                    }
                    ResizeableHudElementImpl5.p("\u00fc", (Object)c_CEC10E3, (double)(d4 - d3 - (double)ResizeableHudElementImpl5.p("\u00fc", (Object)c_CEC10E, (long)-6375206572615060822L, (long)l)), (long)-6376552252253506735L, (long)l);
                }
            }
            ResizeableHudElementImpl5.p("\u00fc", (Object)object, (long)-6375884851189273997L, (long)l);
            int n = 3 ^ 3;
            CallSite callSite8 = ResizeableHudElementImpl5.p("\u00fc", (Object)ResizeableHudElementImpl5.p("\u00ea", (long)-6375634807573763619L, (long)l), (long)-6368151208393975325L, (long)l);
            block42: while (true) {
                CallSite callSite9 = callSite8;
                while (ResizeableHudElementImpl5.p("\u00fc", (Object)callSite9, (long)-6374856236376803991L, (long)l) != false) {
                    class_1799 class_17992;
                    double d5;
                    CallSite callSite10;
                    double d6;
                    CallSite callSite11;
                    CallSite callSite12;
                    Object object4;
                    block69: {
                        Object object5;
                        CallSite callSite13;
                        block67: {
                            block68: {
                                CallSite callSite14;
                                Object object6;
                                block66: {
                                    CallSite callSite15;
                                    block64: {
                                        block65: {
                                            CallSite callSite16;
                                            block63: {
                                                Object object7;
                                                block61: {
                                                    block62: {
                                                        block59: {
                                                            block60: {
                                                                Object object8;
                                                                block57: {
                                                                    block58: {
                                                                        block55: {
                                                                            block56: {
                                                                                Object object9;
                                                                                block53: {
                                                                                    block54: {
                                                                                        class_1799 class_17993 = (class_1799)((Object)ResizeableHudElementImpl5.p("\u00fc", (Object)callSite8, (long)-6375406544764048664L, (long)l));
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    if (callSite4 != null) break block52;
                                                                                                    object9 = callSite5;
                                                                                                    if (callSite4 != null) break block53;
                                                                                                }
                                                                                                catch (class_151 class_1516) {
                                                                                                    throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_1516, (long)-6376210666496816478L, (long)l);
                                                                                                }
                                                                                                if (object9 == false) break block54;
                                                                                            }
                                                                                            catch (class_151 class_1517) {
                                                                                                throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_1517, (long)-6376210666496816478L, (long)l);
                                                                                            }
                                                                                            object9 = n;
                                                                                            break block53;
                                                                                        }
                                                                                        catch (class_151 class_1518) {
                                                                                            throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_1518, (long)-6376210666496816478L, (long)l);
                                                                                        }
                                                                                    }
                                                                                    object9 = false;
                                                                                }
                                                                                object6 = object9;
                                                                                try {
                                                                                    try {
                                                                                        object8 = callSite5;
                                                                                        if (callSite4 != null) break block55;
                                                                                        if (object8 != false) break block56;
                                                                                    }
                                                                                    catch (class_151 class_1519) {
                                                                                        throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_1519, (long)-6376210666496816478L, (long)l);
                                                                                    }
                                                                                    object8 = n;
                                                                                    break block57;
                                                                                }
                                                                                catch (class_151 class_15110) {
                                                                                    throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15110, (long)-6376210666496816478L, (long)l);
                                                                                }
                                                                            }
                                                                            object8 = object2;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (callSite4 != null) break block57;
                                                                                if (object8 != false) {
                                                                                }
                                                                                break block58;
                                                                            }
                                                                            catch (class_151 class_15111) {
                                                                                throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15111, (long)-6376210666496816478L, (long)l);
                                                                            }
                                                                            object8 = (int)callSite + (2 ^ 3);
                                                                            break block57;
                                                                        }
                                                                        catch (class_151 class_15112) {
                                                                            throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15112, (long)-6376210666496816478L, (long)l);
                                                                        }
                                                                    }
                                                                    object8 = false;
                                                                }
                                                                object4 = object8;
                                                                try {
                                                                    try {
                                                                        object7 = ResizeableHudElementImpl5.p("\u00fc", (Object)class_17993, (long)-6374202611828256668L, (long)l);
                                                                        n += 19;
                                                                        if (callSite4 != null) break block59;
                                                                        if (object7 == false) break block60;
                                                                    }
                                                                    catch (class_151 class_15113) {
                                                                        throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15113, (long)-6376210666496816478L, (long)l);
                                                                    }
                                                                    callSite9 = callSite8;
                                                                    continue;
                                                                }
                                                                catch (class_151 class_15114) {
                                                                    throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15114, (long)-6376210666496816478L, (long)l);
                                                                }
                                                            }
                                                            CallSite callSite17 = callSite2;
                                                            ResizeableHudElementImpl5.p("\u00fc", (Object)callSite17, (Object)class_17993, (int)object6, (int)object4, (long)-6374414206735899342L, (long)l);
                                                            ResizeableHudElementImpl5.p("\u00fc", (Object)callSite17, (Object)ResizeableHudElementImpl5.p("\u00ff", (Object)ResizeableHudElementImpl5.p("Q", (long)-6373894521896501518L, (long)l), (long)-6374736417195028494L, (long)l), (Object)class_17993, (int)object6, (int)object4, (long)-6368248240870328985L, (long)l);
                                                            object7 = object2;
                                                        }
                                                        try {
                                                            try {
                                                                if (callSite4 != null) break block61;
                                                                if (object7 != false) break block62;
                                                            }
                                                            catch (class_151 class_15115) {
                                                                throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15115, (long)-6376210666496816478L, (long)l);
                                                            }
                                                            callSite9 = callSite8;
                                                            continue;
                                                        }
                                                        catch (class_151 class_15116) {
                                                            throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15116, (long)-6376210666496816478L, (long)l);
                                                        }
                                                    }
                                                    object7 = (int)(ResizeableHudElementImpl5.p("\u00ea", (Object)class_17993, (long)-6376136232143229080L, (long)l) * 100.0f);
                                                }
                                                callSite15 = callSite16 = object7;
                                                try {
                                                    if (callSite4 != null) break block63;
                                                    if (callSite15 < 0) continue block42;
                                                }
                                                catch (class_151 class_15117) {
                                                    throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15117, (long)-6376210666496816478L, (long)l);
                                                }
                                                callSite15 = ResizeableHudElementImpl5.p("\u00fc", (Object)((Object)((Rusherhack$262)((Object)ResizeableHudElementImpl5.p("\u00fc", (Object)ResizeableHudElementImpl5.p("\u00ff", (Object)c_CEC10E, (long)-6374611158729497602L, (long)l), (long)-6368838087373392876L, (long)l)))), (Object)ResizeableHudElementImpl5.p("Q", (long)-6375925509636585084L, (long)l), (long)-6375003191664489339L, (long)l);
                                            }
                                            try {
                                                try {
                                                    if (callSite4 != null) break block64;
                                                    if (callSite15 == false) break block65;
                                                }
                                                catch (class_151 class_15118) {
                                                    throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15118, (long)-6376210666496816478L, (long)l);
                                                }
                                                callSite14 = ResizeableHudElementImpl5.p("\u00ea", (int)callSite16, (long)-6369068982777513411L, (long)l);
                                                break block66;
                                            }
                                            catch (class_151 class_15119) {
                                                throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15119, (long)-6376210666496816478L, (long)l);
                                            }
                                        }
                                        callSite15 = ResizeableHudElementImpl5.p("\u00fc", (Object)class_17993, (long)-6376294577934754848L, (long)l) - ResizeableHudElementImpl5.p("\u00fc", (Object)class_17993, (long)-6374128573325552334L, (long)l);
                                    }
                                    callSite14 = ResizeableHudElementImpl5.p("\u00ea", (int)callSite15, (long)-6369068982777513411L, (long)l);
                                }
                                CallSite callSite18 = callSite14;
                                try {
                                    try {
                                        callSite12 = callSite3;
                                        callSite11 = callSite18;
                                        callSite13 = callSite5;
                                        object5 = object6;
                                        if (callSite4 != null) break block67;
                                        if (callSite13 != false) {
                                        }
                                        break block68;
                                    }
                                    catch (class_151 class_15120) {
                                        throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15120, (long)-6376210666496816478L, (long)l);
                                    }
                                    d6 = (double)(object5 + 8) - ResizeableHudElementImpl5.p("\u00fc", (Object)callSite3, (Object)callSite18, (long)-6368442336863797745L, (long)l) / 2.0;
                                    callSite10 = callSite5;
                                    break block69;
                                }
                                catch (class_151 class_15121) {
                                    throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15121, (long)-6376210666496816478L, (long)l);
                                }
                            }
                            callSite13 = 19;
                        }
                        d6 = (double)(object5 + callSite13);
                        callSite10 = callSite5;
                    }
                    try {
                        if (callSite10 != false) {
                            d5 = (double)object4 - callSite - 1.0;
                            class_17992 = class_17993;
                        }
                    }
                    catch (class_151 class_15122) {
                        throw ResizeableHudElementImpl5.p("\u00ea", (Object)class_15122, (long)-6376210666496816478L, (long)l);
                    }
                    d5 = (double)(object4 + 3);
                    class_17992 = class_17993;
                    ResizeableHudElementImpl5.p("\u00fc", (Object)callSite12, (Object)callSite11, (double)d6, (double)d5, (int)ResizeableHudElementImpl5.p("\u00ea", (Object)class_17992, (long)-6375430667785161861L, (long)l), (long)-6376935785129765825L, (long)l);
                    if (callSite4 != null) break block42;
                    continue block42;
                }
                break;
            }
            ResizeableHudElementImpl5.p("\u00fc", (Object)object, (long)-6375577095380833112L, (long)l);
        }
    }

    public ResizeableHudElementImpl5() {
        super("Armor");
        long l = e ^ 0x575EFB21F27EL;
        long unused0 = 0x7CA0D7C733F5A1DAL ^ l;
        ResizeableHudElementImpl5 c_CEC10E = this;
        long unused1 = 0x426A169FCD9C1707L ^ l;
        this.field563 = new EnumSetting<Rusherhack$262>("XSnG~OpOh_", Rusherhack$262.OFF);
        ResizeableHudElementImpl5 c_CEC10E2 = this;
        long unused2 = 0x37477C2BB728641DL ^ l;
        c_CEC10E.field216 = new EnumSetting<Rusherhack$235>("p:X1", Rusherhack$235.X);
        ResizeableHudElementImpl5 c_CEC10E3 = this;
        long unused3 = 0x36F822985AA6FA1EL ^ l;
        this.field468 = new BooleanSetting("HotbarLock", (2 ^ 3) != 0).setVisibility(() -> {
            long l = e ^ 0x16E05EB02815L;
            return ((Rusherhack$235)((Object)((Object)this.field216.getValue()))).equals((Object)Rusherhack$235.X);
        });
        ResizeableHudElementImpl5 c_CEC10E4 = this;
        long unused4 = 0x6D3D6A2E96ED0948L ^ l;
        this.string83 = new BooleanSetting(EnchantReference.$("p7E-p&[7B6"), (4 ^ 5) != 0).setVisibility(() -> {
            long l = e ^ 0xBA446D0AD7L;
            return ((Rusherhack$235)((Object)((Object)this.field216.getValue()))).equals((Object)Rusherhack$235.X);
        });
        long unused5 = 0x91F033A82EC7547L ^ l;
        ResizeableHudElementImpl5 c_CEC10E5 = this;
        c_CEC10E5.field60 = 9.0;
        c_CEC10E5.setDescription(MathUtils.$("The armor that the player is currently wearing"));
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[5 >> 3] = this.string83;
        ResizeableHudElementImpl5.p("\u00fc", (Object)c_CEC10E5.field468, (Object)settingArray, (long)7349128557782776110L, (long)l);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[2 & 5] = this.field563;
        settingArray2[5 >> 2] = this.field216;
        settingArray2[2] = this.field468;
        ResizeableHudElementImpl5.p("\u00fc", (Object)this, (Object)settingArray2, (long)7341203918053661728L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public double getWidth() {
        double d;
        double d2;
        block8: {
            ResizeableHudElementImpl5 c_CEC10E;
            block7: {
                long l = e ^ 0x6699E7F6E330L;
                Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                try {
                    if (((Rusherhack$235)((Object)this.field216.getValue())).equals((Object)Rusherhack$235.X)) {
                        return 76.0;
                    }
                }
                catch (class_151 class_1512) {
                    throw ResizeableHudElementImpl5.b(class_1512);
                }
                try {
                    try {
                        d2 = 19.0;
                        c_CEC10E = this;
                        if (settingArray != null) break block7;
                        if (((Rusherhack$262)((Object)c_CEC10E.field563.getValue())).equals((Object)Rusherhack$262.OFF)) break block8;
                    }
                    catch (class_151 class_1513) {
                        throw ResizeableHudElementImpl5.b(class_1513);
                    }
                    c_CEC10E = this;
                }
                catch (class_151 class_1514) {
                    throw ResizeableHudElementImpl5.b(class_1514);
                }
            }
            d = c_CEC10E.field60;
            return d2 + d;
        }
        d = 0.0;
        return d2 + d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public double getHeight() {
        double d;
        double d2;
        block8: {
            ResizeableHudElementImpl5 c_CEC10E;
            block7: {
                long l = e ^ 0x78D79BAA56DAL;
                Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                try {
                    if (((Rusherhack$235)((Object)this.field216.getValue())).equals((Object)Rusherhack$235.Y)) {
                        return 76.0;
                    }
                }
                catch (class_151 class_1512) {
                    throw ResizeableHudElementImpl5.b(class_1512);
                }
                try {
                    try {
                        d2 = 19.0;
                        c_CEC10E = this;
                        if (settingArray != null) break block7;
                        if (((Rusherhack$262)((Object)c_CEC10E.field563.getValue())).equals((Object)Rusherhack$262.OFF)) break block8;
                    }
                    catch (class_151 class_1513) {
                        throw ResizeableHudElementImpl5.b(class_1513);
                    }
                    c_CEC10E = this;
                }
                catch (class_151 class_1514) {
                    throw ResizeableHudElementImpl5.b(class_1514);
                }
            }
            d = c_CEC10E.field60;
            return d2 + d;
        }
        d = 0.0;
        return d2 + d;
    }

    @Override
    public boolean shouldUpdateAlignment() {
        return (3 ^ 3) != 0;
    }

    private int field542() {
        int n;
        block57: {
            int n2;
            block58: {
                Setting[] settingArray;
                long l;
                block49: {
                    block50: {
                        int n3;
                        block55: {
                            int n4;
                            block56: {
                                int n5;
                                Object object;
                                block53: {
                                    block54: {
                                        int n6;
                                        block51: {
                                            block52: {
                                                class_1297 class_12972;
                                                class_1297 class_12973;
                                                block45: {
                                                    block46: {
                                                        Object object2;
                                                        block47: {
                                                            int n7;
                                                            block43: {
                                                                block44: {
                                                                    l = e ^ 0x1A08514BD9F3L;
                                                                    settingArray = ResizeableHudElementImpl3.invoke62();
                                                                    ResizeableHudElementImpl5 c_CEC10E = class_12973;
                                                                    try {
                                                                        try {
                                                                            n7 = ((Boolean)c_CEC10E.string83.getValue()).booleanValue();
                                                                            if (settingArray != null) break block43;
                                                                            if (n7 == 0) {
                                                                            }
                                                                            break block44;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw ResizeableHudElementImpl5.b(class_1512);
                                                                        }
                                                                        return 3 >> 2;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw ResizeableHudElementImpl5.b(class_1513);
                                                                    }
                                                                }
                                                                n7 = 0;
                                                            }
                                                            n2 = n7;
                                                            try {
                                                                block48: {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        class_12972 = Globals.mc.field_1724;
                                                                                        if (settingArray != null) break block45;
                                                                                        if (!((class_1657)class_12972).method_68878()) {
                                                                                        }
                                                                                        break block46;
                                                                                    }
                                                                                    catch (class_151 class_1514) {
                                                                                        throw ResizeableHudElementImpl5.b(class_1514);
                                                                                    }
                                                                                    object2 = Globals.mc.field_1724.method_5777(class_3486.field_15517);
                                                                                    if (settingArray != null) break block47;
                                                                                }
                                                                                catch (class_151 class_1515) {
                                                                                    throw ResizeableHudElementImpl5.b(class_1515);
                                                                                }
                                                                                if (object2 == 0) {
                                                                                }
                                                                                break block48;
                                                                            }
                                                                            catch (class_151 class_1516) {
                                                                                throw ResizeableHudElementImpl5.b(class_1516);
                                                                            }
                                                                            class_12972 = Globals.mc.field_1724;
                                                                            if (settingArray == null) {
                                                                            }
                                                                            break block45;
                                                                        }
                                                                        catch (class_151 class_1517) {
                                                                            throw ResizeableHudElementImpl5.b(class_1517);
                                                                        }
                                                                        if (Math.min(class_12972.method_5669(), Globals.mc.field_1724.method_5748()) >= Globals.mc.field_1724.method_5748()) break block46;
                                                                    }
                                                                    catch (class_151 class_1518) {
                                                                        throw ResizeableHudElementImpl5.b(class_1518);
                                                                    }
                                                                }
                                                                object2 = 10;
                                                            }
                                                            catch (class_151 class_1519) {
                                                                throw ResizeableHudElementImpl5.b(class_1519);
                                                            }
                                                        }
                                                        n2 = object2;
                                                    }
                                                    class_12972 = Globals.mc.field_1724.method_5854();
                                                }
                                                class_12973 = class_12972;
                                                try {
                                                    n = class_12972 instanceof class_1309;
                                                    if (settingArray != null) break block49;
                                                    if (n == 0) break block50;
                                                }
                                                catch (class_151 class_15110) {
                                                    throw ResizeableHudElementImpl5.b(class_15110);
                                                }
                                                class_1309 class_13092 = (class_1309)class_12973;
                                                try {
                                                    try {
                                                        n6 = class_13092.method_5709();
                                                        if (settingArray != null) break block51;
                                                        if (n6 != 0) {
                                                        }
                                                        break block52;
                                                    }
                                                    catch (class_151 class_15111) {
                                                        throw ResizeableHudElementImpl5.b(class_15111);
                                                    }
                                                    n6 = (int)(class_13092.method_6063() + 0.5f) / 2;
                                                    break block51;
                                                }
                                                catch (class_151 class_15112) {
                                                    throw ResizeableHudElementImpl5.b(class_15112);
                                                }
                                            }
                                            n6 = 0;
                                        }
                                        object = n6;
                                        try {
                                            n5 = object;
                                            if (settingArray != null) break block53;
                                            if (n5 > 30) {
                                            }
                                            break block54;
                                        }
                                        catch (class_151 class_15113) {
                                            throw ResizeableHudElementImpl5.b(class_15113);
                                        }
                                        object = 30;
                                    }
                                    n5 = (int)Math.ceil((double)object / 10.0);
                                }
                                n4 = n5;
                                try {
                                    try {
                                        try {
                                            n3 = object;
                                            if (settingArray != null) break block55;
                                            if (n3 == 0) {
                                            }
                                            break block56;
                                        }
                                        catch (class_151 class_15114) {
                                            throw ResizeableHudElementImpl5.b(class_15114);
                                        }
                                        n3 = Globals.mc.field_1761.method_2908() ? 1 : 0;
                                        if (settingArray != null) break block55;
                                    }
                                    catch (class_151 class_15115) {
                                        throw ResizeableHudElementImpl5.b(class_15115);
                                    }
                                    if (n3 != 0) {
                                    }
                                    break block56;
                                }
                                catch (class_151 class_15116) {
                                    throw ResizeableHudElementImpl5.b(class_15116);
                                }
                                n4 = 3 >> 1;
                            }
                            n3 = n2 + 10 * n4 - 10;
                        }
                        return n3;
                    }
                    n = Globals.mc.field_1724.method_68878() ? 1 : 0;
                }
                try {
                    try {
                        if (settingArray != null) break block57;
                        if (n != 0) {
                        }
                        break block58;
                    }
                    catch (class_151 class_15117) {
                        throw ResizeableHudElementImpl5.b(class_15117);
                    }
                    return (int)-16;
                }
                catch (class_151 class_15118) {
                    throw ResizeableHudElementImpl5.b(class_15118);
                }
            }
            n = n2;
        }
        return n;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static String e(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2B91;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl5", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = ResizeableHudElementImpl5.n[n2].getBytes("ISO-8859-1");
            ResizeableHudElementImpl5.o[n2] = ResizeableHudElementImpl5.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableHudElementImpl5.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x74BE;
        if (r[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = q[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])s.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl5", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ResizeableHudElementImpl5.r[n2] = n3;
        }
        return r[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableHudElementImpl5.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (w[n3] != null) {
            return n3;
        }
        Object object = v[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 6;
            case 1 -> 27;
            case 2 -> 53;
            case 3 -> 28;
            case 4 -> 61;
            case 5 -> 18;
            case 6 -> 5;
            case 7 -> 46;
            case 8 -> 54;
            case 9 -> 20;
            case 10 -> 13;
            case 11 -> 34;
            case 12 -> 47;
            case 13 -> 49;
            case 14 -> 56;
            case 15 -> 0;
            case 16 -> 57;
            case 17 -> 7;
            case 18 -> 16;
            case 19 -> 26;
            case 20 -> 44;
            case 21 -> 24;
            case 22 -> 32;
            case 23 -> 29;
            case 24 -> 43;
            case 25 -> 42;
            case 26 -> 52;
            case 27 -> 38;
            case 28 -> 11;
            case 29 -> 50;
            case 30 -> 58;
            case 31 -> 10;
            case 32 -> 60;
            case 33 -> 15;
            case 34 -> 25;
            case 35 -> 9;
            case 36 -> 23;
            case 37 -> 19;
            case 38 -> 63;
            case 39 -> 51;
            case 40 -> 21;
            case 41 -> 8;
            case 42 -> 14;
            case 43 -> 59;
            case 44 -> 1;
            case 45 -> 33;
            case 46 -> 36;
            case 47 -> 55;
            case 48 -> 39;
            case 49 -> 4;
            case 50 -> 22;
            case 51 -> 62;
            case 52 -> 45;
            case 53 -> 40;
            case 54 -> 37;
            case 55 -> 30;
            case 56 -> 35;
            case 57 -> 41;
            case 58 -> 2;
            case 59 -> 17;
            case 60 -> 12;
            case 61 -> 3;
            case 62 -> 48;
            default -> 31;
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
        ResizeableHudElementImpl5.w[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = v;
        v[0] = "NEG\rY<NEPQU3T\u000ePOU&S\u007f\u0000\u0017\fc";
        objectArray[1] = "\t#K2\u0003\u007f\t#\\n\u000fp\u0013h\\p\u000fe\u0014\u0019\t$X$";
        objectArray[2] = "r\u001eV5(\u0000r\u001eAi$\u000fhUAw$\u001ao$\u0015/s";
        objectArray[3] = "\u000ediX\u001c\u0002\u000ed~\u0004\u0010\r\u0014/~\u001a\u0010\u0018\u0013^,DH\\";
        objectArray[4] = Boolean.TYPE;
        ResizeableHudElementImpl5.w[4] = "java/lang/Boolean";
        objectArray[5] = "\u001fN&+q=\u001fN1w}2\u0005\u00051i}'\u0002ta4,";
        objectArray[6] = "\u0004,~\"V*\u0004,i~Z%\u001egi`Z0\u0019\u0016<?\r";
        objectArray[7] = "[Tt'\u0014BP[ehwOE]";
        objectArray[8] = Double.TYPE;
        ResizeableHudElementImpl5.w[8] = "java/lang/Double";
        objectArray[9] = "K.e#>~W4g\u007f$jG7,n#yArqh8\u007fM2e#\u001fnP(kc+";
        objectArray[10] = "*2W71I!=FxPG*6B\"";
        objectArray[11] = "y\u00031#Q?y\u0003&\u007f]0cH&a]%d9t>\fo";
        objectArray[12] = Float.TYPE;
        ResizeableHudElementImpl5.w[12] = "java/lang/Float";
        objectArray[13] = "N^GD2\u0010RDE\u0018(\u0004BG\u000e\t,\fDBTD)\bQ@\u000e\u051e";
        objectArray[14] = "_a1>=Z_a&b1UE*&|1@B[t%a";
        objectArray[15] = " Dl`\u0006P+K}/jS%I\u007f`F";
        objectArray[16] = Integer.TYPE;
        ResizeableHudElementImpl5.w[16] = "java/lang/Integer";
        objectArray[17] = "\u001c'-\u0018\u007f\u001a\u0000=/De\u000e\u0010>dUb\u001d\u0016{9Sy\u001b\u001a;-\u0018O\u0000\u001c9/Wc<\u0016!>_c\b";
        objectArray[18] = "Dmi\u001b\u0002JXwkG\u0018^Ht V\u001cVNqz\u001b\u0011OB1IY\u001f]Js}";
        objectArray[19] = "atb@\u0002\u0017}n`\u001c\u0018\u0003mm+\r\u001c\u000bkhq@\u0019\u000f~j+\u044b";
        objectArray[20] = "HbRx{&a[Nbyz{O^a2k|\\X$omgZTd{&@KI~uft\u0015";
        objectArray[21] = "^\\@4?\u0015BFBh%\u0001RE\ty\"\u0012T\u0000T\u007f9\u0014X@@4\b\u000eDCt\u007f9\u0014X@@";
        objectArray[22] = "/m(%j\u001c3w*yp\b#taht\u0000%q;%q\u00040sa\u00e8";
        objectArray[23] = "Y\u0002\u000b\n/^E\u0018\tV5JU\u001bBG1BS\u001e\u0018\n4FF\u001cB\u0202";
        objectArray[24] = "lXZ#4\u001fpBX\u007f.\u000b`A\u0013n*\u0003fDI#'\u001aj\u0004Oh(\u000efX\u0013D\u0014\u000fmNX\u007f'\boO\u000fI";
        objectArray[25] = "+a9T/\u001f7{;\b5\u000b'xp\u00191\u0003!}*T<\u001a-=,\u001f3\u000e!ap3\u000f\u000f*w;\b8\u0018vW";
        objectArray[26] = "\u0006\u0000\u0005PDm\u001a\u001a\u0007\f^y\n\u0019L\u001dZq\f\u001c\u0016PWh\u0000\\\u0017\n_t\u001a\\2\u0012Wa\f\u00007\n_t\u001a";
        objectArray[27] = "\u0019SIrI0\u0007[S=+,\u0000F";
        objectArray[28] = "1w0;%Q3iyX.J,l/&7\f8V#t,U";
        objectArray[29] = "V2\u0007\u00104|]=\u0016_IdN:\u001f\u0016";
        objectArray[30] = "hS+,\u001e\u001fhS<p\u0012\u0010r\u0018<n\u0012\u0005uin2GG";
        objectArray[31] = "D{\u007f\"6\u0002Xa}~,\u0016Hb6o(\u001eNgl\"%\u0007B'ji*\u0013N{6^!\u0019OljO+\u0019_l`x";
        objectArray[32] = "\u000f.{7BY\u000f.lkNV\u0015eluNC\u0012\u0014<*\u001d";
        objectArray[33] = "j03h$\tv*14>\u001df)z%:\u0015`, h?\u0011u.z\u055c";
        objectArray[34] = "H\u0006\u001aw{nH\u0006\r+waRM\r5wtU<_n/>";
        objectArray[35] = "tShQn=hIj\rt)xJ!\u001cp!~O{Q}8r\u000f}\u001ar,~S!\u0019s&o\u000fF9s&osj\u0011x-iD}";
        objectArray[36] = "&E\"@Wi8M8\u000f0h)V5U\u0016n";
        objectArray[37] = "\u0015Y*I\u0001+\u0015Y=\u0015\r$\u000f\u0012=\u000b\r1\bcmU[";
        objectArray[38] = Void.TYPE;
        ResizeableHudElementImpl5.w[38] = "java/lang/Void";
        objectArray[39] = "]=Q'z|A'S{`hQ$\u0018jd`W!B'iy[aPli}G=S'`|Va~|lL^*[lf}";
        objectArray[40] = "\u0007Y\u0014v\u000bz\u001bC\u0016*\u0011n\u000b@];\u0015f\rE\u0007v\u0018\u007f\u0001\u0005\u0006,\u0010c\u001b\u0005:,\u001cb=_\u001a4\n";
        objectArray[41] = "Z'nwtss\u001ermv/i\nbn=>n\u0019d+`8u\u001fhktsR\u000euqz3fP";
        objectArray[42] = "29\t\u0000+\f.#\u000b\\1\u0018> @M6\u000b8e\u001bZ0\u0015.e#O-\u0011\b?\u0007B*";
        objectArray[43] = "5lm\u000bit+dwD!t1no\u0003(oqOt\u0005+d>cH\u001f7q3d~\u0018";
        objectArray[44] = "v#P|Toj9R N{z:\u00191Ih|\u007fQ7Gnl#R|o\\|0C'T\u007fZ>Y4O}l#V0J\u007f";
        objectArray[45] = "e:E5qrL\u0003Y/s.V\u0017I,8?Q\u0004Oie9J\u0002C)qrm\u0013^3\u007f2YM";
        objectArray[46] = "i6$\u0011PDu,&MJPe/m\\NXc*7\u0011CAoj%ZCEs6&\u0011A^k)\"QF\u001fg6$\u0011g_e,\"QVcc\"&MG_e!";
        objectArray[47] = "{w\u0002?b)hj\u0007~\t4yze#o7y|R4\t;i?V3t=dvDN";
        objectArray[48] = "u\u0002\u0010\r\u007fS+[\u0010G\u001f\\'\b+Jun&\u0018\fVyZ0d\u000eXnLwY\u000f\\t^K\u001d\u001cKdH)\r\u000eT|5";
        objectArray[49] = "\f{\u000f\u0006\u0015\fVk]\u0017uXX|\u0004\u001c\u0019j\b0YGu\u0007P}\u001f\u0014\f\\\t9\u0006{";
        objectArray[50] = "'tQl_J!)A52Z-/B;uJD!P/\rB}7^mY$'tQl_J!)A52";
        objectArray[51] = "J{miP'\u0010k?x0s\u001e|fs\\AM06+\u0000\u0016Hkb*Vq\u0019\u007faq0";
        objectArray[52] = "E_\f/\u000et\u001bVM\"|~\u0014F\u00149\u0010LC\u000bLn| \u0012^J8\u001bq\u0006]\u0011^";
        objectArray[53] = "T_\"j\u00147\n\u0006\" t>\u0007E\u001c9\u0010,\u00079}`\u001fnV\b-2\u001a6j";
        objectArray[54] = "\u001c\u0011\u0011\n\fU\tA\u000e\u0018wY\u0015\u0000\u0017\u000e\u001bkD@GWwV\u0017\u0005H\u000fN@\u0019G\u001ci";
        objectArray[55] = "\"\u001ct\u001cG\u000e2\u0012~X97L\u0010q@\u0002\u0019%\u0000\u007fJF";
        objectArray[56] = "4W\u000eAf\u001b$Y\u0004\u0005\u0018#Z[\u000b\u001d#\f3K\u0005\u0017g";
        objectArray[57] = "N\u0007)i<\\V\u0003fc\u0000UP\bnsaQQassiJA\u0001&~r[*";
        objectArray[58] = "\u0018i,s~sDsy}\u0012a\u0012eKoho\u0019vOr~r\u001f\u0019s,|4\u0012wuqlm\u007f$sy~b\u0019`r(u\u000e";
        objectArray[59] = "\u0007B\"MZEDF5G$D]P<Ds\u0013\u0003\u0003a(\u0018ODL*GFF\u0005A";
        objectArray[60] = "\u0003\u0002\u0010#G9QGH#)1^BH6E\u0003\r\u0006\u0016j)dM]Z4N1Z\u0006EQ";
        objectArray[61] = "\u000ejnuf?[gud\r:\u0006vgba\bV3;>4_\u00125~`so\u00123}b\r9\rxm?ge\u0012u?\u0005g0\u00125a<q>Pa\u0007ob&Tl>yld\u0000\n~iq$\u0016hn{n<k";
        objectArray[62] = "?Wp0k\u001d9V&d\u0002G1I\u007flkK\bG\u007f|o-mE\u007f?dJ<Q|d\u0002";
        objectArray[63] = "63uAl1-4p[U=(`hK);.\rj\u001a.357c\u0018?6T";
        objectArray[64] = "uc%29Z~kihU\u0472Dneh;H)d&\"(";
        objectArray[65] = "wbd\tZ>s-'\u0010d8d0:\u000e\u0018/s\u00046\t\u0018#o0 u\u001a-x&gH\u001b)b4[\f\b>r\"9\u001c\u001a!j_";
        objectArray[66] = "L)F\u0002;R\u00103\u0013\fWCQ0\u00059+UJ?\u0015b4\u0010Ec\u0017\f2MU:z_4EG5\u001c\u001b5\u0014LYG\u0001=CG?\u0003\u0000lH+3\u0015\u001bhI\u0012%\u001bY</\u0016:\u0010\u000e;IR;A\u0005W";
        objectArray[67] = "o\u000flgz`0Te`E:3R\fw*&mR5a$d94fr<`4\rp|~4R^cdz9kHm&._";
        objectArray[68] = "{l\u0010IYpkb\u001a\r'tls\u001e\u0016\\\u0019*>\u001cM\u001b(zl\u0019\u0015'\"~jI\u0014@sji\u0012r";
        objectArray[69] = "[x\u001f\"\u007f9@u\u001a4@~$v\u001f#z?JpB3#RG*Nw-<Aw^.@";
        objectArray[70] = "RtSj_lVd\u0004*1nEh$3W}ry\f8\\{Enj3A=Hx\u0017o[hF\u0014";
        objectArray[71] = "\u001a0M\fby\u001e \u001aL\fo\r,/Nen\u001c\u0001t\u000fo~\f<\u0012Kn/\u0007P\r^po\u001d2\u001dLow`";
        objectArray[72] = "\u00117\u0003\u0013\u0000M\u001c%]h\u0000\u0017\u001c\"\u000e?WKL\u007f]hWO\u0017v\u0006\u0003\u001c\tI\u007f";
        objectArray[73] = "'\\7T&J!]a\u0000O\u0004'A!\b\b\u0014N\u001e7\u0001q\u001c)O#\u0002*z'\\7T&J!]a\u0000O";
        objectArray[74] = "\u000e5,?=X\u00161c5\u0001F\r(~EcN\u00031p$>[\u0005?\u0013";
        objectArray[75] = "[\u001d\u0018[U=\u0007\u0002\u0015\to2P\u0007\nV\u0003\u0000\u0002JQ\u000fo=R\u0002UWV+\\@\u00011";
        objectArray[76] = "B\u0015L6y\u0013I\u001d\u0000l\u0015\u0017sC\u0000'rA\u001e\u001d\u001e+x}B\u0000\u00020)\u0010\u001c\u001e\u000e:\u0015";
        objectArray[77] = "VWcd\u001b\"\u0013K4;|<AW\u001f%\u0006:FJ79\u0000\",M5*\u0016iF\u0011*'DS\u001cU0*\u00194IBk5|";
        objectArray[78] = "\u0002-\u0007<\u0004\u001cA)\u00106z\u0016T.\u001d>\u0016$\u0003hCiAs]?\u001b:\u0001\u001aHo\u0004(z";
        objectArray[79] = "Pw(J\u0014{\ngz[t/\u0004p#P\u0018\u001dT2}\u0006t \u0006u|QM6\b7(7";
        objectArray[80] = "xH9<T_h\u0013~-&6Z/O\u001b`2^:IVIS*\u001fvgY\bm\u000e";
        objectArray[81] = "\u0019Akl\n@DTmbiY\u0006JbK\u0000]\u0001Pr\u000e\u000bQ\u0012SaoVD\u0014]\u0002";
        objectArray[82] = "#\u0006\u0016_Hd3]QN:\u0012\u0002u+Z\u0007h&I\u001aJ\\/7";
        objectArray[83] = "9/G0\"\u00069zI2O\u02ebU<D>6Uh=@$$i";
        objectArray[84] = "L\u001dCAoZ@\u0013K\u0019\tU@\u0001i]l]W&\\NbYV}B\u0019nY\u0014\u0010Y\u001ekC-";
        objectArray[85] = "no\fM\u0001e3z\nCb|kg F\u001e~moeM\u0012mn|\u0004\u0010\u0007k`\u001f";
        objectArray[86] = "yx<\u0011+C:|+\u001bUB#j\"\u0018\u0002\u0015}=ztlW)z&E6G{k";
        objectArray[87] = "\u001fu\u00113f'\u0017pSk\u0003\u0129y|L|i\u007f\u0013 Sq;E\u0013uS1e|\u0005{\u0011e\u0003";
        objectArray[88] = "l9\u0003=\u0000ue;\u00128a)yq\u0004R^\u007f\u007f>Dc\u000e-zfx";
        objectArray[89] = "bm1\t\\Fie}S0\u00ddS7l\u0002\\D5smSW";
        objectArray[90] = "l\u0017z\u0007\n\u0018g\u001f6]f\u04b0]\u001a+\u001fY\u0010d\f%]\rv";
        objectArray[91] = "'fLVDm-%\u0006E8{ d)YCa'y\u0013YDqMd\u0007]\u0003or \u0007HR\u0000'fLVDm-%\u0006E8";
        objectArray[92] = "$\u0018,T\u0004qv]tTjyyXtA\u0006K)\u001b,\u0017j'\u007f@*@\rvkCq&";
        objectArray[93] = "\b\u0017>\u000657\u0018Ly\u0017Gk\u001eWj\b<\u0006X\u001ahS{7\bHm\u000bG=\fN=\n l\u0018Mfl";
        objectArray[94] = "a\u000eP'\u0013|;\u001e\u00026s(5\t[=\u001f\u001aeJ\u0004esta\u0013\u000b>\u0018?'M\u0002ZH&<K]=\u00192?\u0010;";
        objectArray[95] = "fMJF\u0017`oO[Cv:w\u000ewD\u0006&\u001eNZMH<y\u001fNN\u0013Z";
        objectArray[96] = "\u0002:/L\u0018r\t2c\u0016t\u03af37o\u0016\u001a`^=,\\\t";
        objectArray[97] = "62\\#N-u6K)0,l B*g{2r\u001cFI}t(XvI{w*";
        objectArray[98] = "F\u0001x\u001dv1\u001c\u0011*\f\u0016e\u0012\u0006s\u0007zWBE/P\u0016j\u0010\u0003,\u0006/|\u001eAx`";
        objectArray[99] = "\u0004\u0015\u0018\u007f\u0001-\u000f\u001dT%m\u04bb5\u001c\u001bw\u0014)\r\rKn\u0000";
        objectArray[100] = "\u0010i?bZfO26ee2@3;\u0018X:G>3~\u001c;\u00165_%\u00063A>9a\u0007bJR";
        objectArray[101] = ";\fLZ\u0013g0\u0004\u0000\u0000\u007f\u01f9\n\u0005OR\u0006c2\u0014\u001fK\u0012";
        objectArray[102] = "(&.\u0001-\u0003}+5\u0010F\u0006 :'\u0016*4p\u007f{Kyc+ 5\u001b|\tw?8IF\t\"?x\u0017\u007f\u001f,},q,\f4y!H:\u0002v-G\b*\u001f6;%\u00188\u0000.F";
        objectArray[103] = "8\u0010\u0011ow4<\u0000F/\u0019\"/\fd<b28\u0011P-x>$pKnwc/\u001eM3g:B\tD-b$ \u0019V2zY";
        objectArray[104] = "(xI<8PlnN'A\rTp\r.{L:vP>\"!7,\\z,O1qL#A";
        objectArray[105] = "\u0006y\u0014\u000eW\bZf\u0019\\m\u0007\rc\u0006\u0003\u00015_.X\\mY\u000b{X\u0002\n\b\u001fx\u0003d";
        objectArray[106] = ">?E6\u001c\tb Hd&\u00065%W;J4gh\u000em&\t7 \b:\u001f\u001f9b\\\\";
        objectArray[107] = "51\u0012\t\u000b. a\r\u001bp\"< \u0014\r\u001c\u0010maLPp->%K\fI;0g\u001fj";
        objectArray[108] = "^B%.K&ZRrn%0I^GlL1Xr\u001c-F!HNziGpC\"e|Y0Y@unF($";
        objectArray[109] = "09).\u007f$:1vl\u0012'0^+jh'%1hn\u007f-";
        Object[] objectArray2 = objectArray;
        objectArray[110] = "`EL'\u0015h<_\u0019)yzjI> \u001fiGX\u0011(\u0019i\u0007\b\u0013-\u0015yaL\u0012|\u001e\u0015";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableHudElementImpl5.S(l, l2);
            object = v[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableHudElementImpl5.v[n] = clazz = Class.forName(w[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = ResizeableHudElementImpl5.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableHudElementImpl5.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ResizeableHudElementImpl5.S(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            String string = w[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableHudElementImpl5.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableHudElementImpl5.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableHudElementImpl5.w(clazz3, string2, clazz2)) != null) {
                    ResizeableHudElementImpl5.v[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableHudElementImpl5.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableHudElementImpl5.v[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableHudElementImpl5.T(734444441136996L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ResizeableHudElementImpl5.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableHudElementImpl5.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ResizeableHudElementImpl5.S(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = w[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableHudElementImpl5.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableHudElementImpl5.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableHudElementImpl5.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableHudElementImpl5.v[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableHudElementImpl5.T(734444441136996L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableHudElementImpl5.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableHudElementImpl5.v[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableHudElementImpl5.T(734444441136996L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == '\u00c8' || c == 'Q' || c == 't') {
                field = ResizeableHudElementImpl5.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableHudElementImpl5.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableHudElementImpl5.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite p(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl5.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl5.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl5.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

