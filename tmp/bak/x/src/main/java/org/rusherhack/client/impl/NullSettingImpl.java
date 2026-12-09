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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1496;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_6025;
import net.minecraft.class_746;
import org.rusherhack.client.GlobalsImpl4;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class NullSettingImpl
extends NullSetting
implements Globals {
    public BooleanSetting string158;
    public BooleanSetting field202;
    public BooleanSetting field396;
    public BooleanSetting field260;
    public BooleanSetting field150;
    public BooleanSetting field238;
    public boolean field28;
    public BooleanSetting invoke101;
    public BooleanSetting field510;
    public BooleanSetting invoke13;
    public BooleanSetting method46;
    public BooleanSetting field483;
    public BooleanSetting field491;
    public BooleanSetting field265;
    public BooleanSetting string73;
    public BooleanSetting invoke137;
    public BooleanSetting string5;
    private static int[] field317;
    private static final long b;
    private static final String[] i;
    private static final String[] j;
    private static final Map k;
    private static final Object[] n;
    private static final String[] o;

    public NullSettingImpl field490(boolean bl) {
        NullSettingImpl setting_68FECE;
        block5: {
            NullSettingImpl setting_68FECE2;
            boolean bl2;
            long l;
            block6: {
                l = b ^ 0x95A0ACA92E1L;
                int[] nArray = NullSettingImpl.field339();
                bl2 = bl;
                setting_68FECE2 = this;
                try {
                    try {
                        setting_68FECE = setting_68FECE2;
                        if (nArray != null) break block5;
                        if (setting_68FECE.field483 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw NullSettingImpl.c(class_1512);
                    }
                    setting_68FECE2.getSubSettings().remove(setting_68FECE2.field483);
                }
                catch (class_151 class_1513) {
                    throw NullSettingImpl.c(class_1513);
                }
            }
            long unused0 = 0x10C1219B73FB20D4L ^ l;
            setting_68FECE2.field483 = new BooleanSetting(RusherhackImpl31.p("<enc:1bf5745>"), bl2);
            Setting[] settingArray = new Setting[3 >> 1];
            settingArray[3 >> 2] = setting_68FECE2.field483;
            NullSettingImpl.d("d", (Object)setting_68FECE2, (Object)settingArray, (long)117355159325981550L, (long)l);
            setting_68FECE = setting_68FECE2;
        }
        return setting_68FECE;
    }

    public NullSettingImpl field425(boolean bl, boolean bl2) {
        NullSettingImpl setting_68FECE;
        block37: {
            boolean bl3;
            block39: {
                block38: {
                    NullSettingImpl setting_68FECE2;
                    int[] nArray;
                    block35: {
                        NullSettingImpl setting_68FECE3;
                        block36: {
                            boolean bl4;
                            NullSettingImpl setting_68FECE4;
                            boolean bl5;
                            block33: {
                                block34: {
                                    boolean bl6;
                                    NullSettingImpl setting_68FECE5;
                                    block31: {
                                        block32: {
                                            boolean bl7;
                                            boolean bl8;
                                            NullSettingImpl setting_68FECE6;
                                            block30: {
                                                block28: {
                                                    block29: {
                                                        boolean bl9;
                                                        boolean bl10;
                                                        boolean bl11;
                                                        NullSettingImpl setting_68FECE7;
                                                        block27: {
                                                            block25: {
                                                                block26: {
                                                                    long l = b ^ 0x75A1EAA12861L;
                                                                    nArray = NullSettingImpl.field339();
                                                                    bl5 = bl;
                                                                    setting_68FECE2 = this;
                                                                    try {
                                                                        try {
                                                                            setting_68FECE7 = setting_68FECE2;
                                                                            boolean bl10 = 5 >> 2;
                                                                            bl10 = bl5;
                                                                            if (nArray != null) break block25;
                                                                            if (bl10) break block26;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw NullSettingImpl.c(class_1512);
                                                                        }
                                                                        boolean bl9 = 5 >> 2;
                                                                        bl9 = bl5;
                                                                        break block27;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw NullSettingImpl.c(class_1513);
                                                                    }
                                                                }
                                                                bl10 = false;
                                                            }
                                                            bl9 = bl5;
                                                        }
                                                        try {
                                                            try {
                                                                boolean bl12 = bl5;
                                                                setting_68FECE7.method40(bl11, bl10, bl9, bl12, bl12);
                                                                setting_68FECE2.field490((4 ^ 5) != 0);
                                                                setting_68FECE6 = setting_68FECE2;
                                                                bl8 = bl5;
                                                                if (nArray != null) break block28;
                                                                if (bl8) break block29;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw NullSettingImpl.c(class_1514);
                                                            }
                                                            boolean bl7 = 5 >> 2;
                                                            bl7 = bl5;
                                                            break block30;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw NullSettingImpl.c(class_1515);
                                                        }
                                                    }
                                                    bl8 = false;
                                                }
                                                bl7 = bl5;
                                            }
                                            try {
                                                try {
                                                    setting_68FECE6.field411(bl8, bl7);
                                                    setting_68FECE5 = setting_68FECE2;
                                                    bl6 = bl5;
                                                    if (nArray != null) break block31;
                                                    if (bl6) break block32;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw NullSettingImpl.c(class_1516);
                                                }
                                                bl6 = 3 >> 1;
                                                break block31;
                                            }
                                            catch (class_151 class_1517) {
                                                throw NullSettingImpl.c(class_1517);
                                            }
                                        }
                                        bl6 = false;
                                    }
                                    try {
                                        try {
                                            setting_68FECE5.field130(bl6);
                                            setting_68FECE4 = setting_68FECE2;
                                            bl4 = bl5;
                                            if (nArray != null) break block33;
                                            if (bl4) break block34;
                                        }
                                        catch (class_151 class_1518) {
                                            throw NullSettingImpl.c(class_1518);
                                        }
                                        bl4 = 5 >> 2;
                                        break block33;
                                    }
                                    catch (class_151 class_1519) {
                                        throw NullSettingImpl.c(class_1519);
                                    }
                                }
                                bl4 = false;
                            }
                            try {
                                try {
                                    setting_68FECE4.field525(bl4);
                                    if (nArray != null) break block35;
                                    setting_68FECE3 = setting_68FECE2;
                                    if (!bl5) {
                                    }
                                    break block36;
                                }
                                catch (class_151 class_15110) {
                                    throw NullSettingImpl.c(class_15110);
                                }
                                setting_68FECE3.field572(3 >> 2);
                                setting_68FECE2.field332(3 >> 1);
                                setting_68FECE2.field115(5 >> 2);
                                setting_68FECE2.field548(bl2);
                                return setting_68FECE2;
                            }
                            catch (class_151 class_15111) {
                                throw NullSettingImpl.c(class_15111);
                            }
                        }
                        setting_68FECE3.field104();
                        setting_68FECE2.field308(5 >> 3);
                    }
                    try {
                        try {
                            setting_68FECE = setting_68FECE2;
                            if (nArray == null) break block37;
                            if (!Setting.string140()) break block38;
                        }
                        catch (class_151 class_15112) {
                            throw NullSettingImpl.c(class_15112);
                        }
                        bl3 = false;
                        break block39;
                    }
                    catch (class_151 class_15113) {
                        throw NullSettingImpl.c(class_15113);
                    }
                }
                bl3 = true;
            }
            Setting.field206(bl3);
        }
        return setting_68FECE;
    }

    public boolean f(class_1297 object) {
        boolean bl;
        block308: {
            block307: {
                BooleanSetting booleanSetting;
                int[] nArray;
                block306: {
                    block303: {
                        block304: {
                            boolean bl2;
                            block305: {
                                Object object2;
                                Object object7;
                                block300: {
                                    block301: {
                                        boolean bl3;
                                        block302: {
                                            block297: {
                                                block298: {
                                                    boolean bl4;
                                                    block299: {
                                                        block294: {
                                                            block295: {
                                                                boolean bl5;
                                                                block296: {
                                                                    block285: {
                                                                        block286: {
                                                                            boolean bl6;
                                                                            block289: {
                                                                                Object object3;
                                                                                block287: {
                                                                                    block288: {
                                                                                        class_6025 class_60252;
                                                                                        block292: {
                                                                                            block293: {
                                                                                                block290: {
                                                                                                    block291: {
                                                                                                        block282: {
                                                                                                            block283: {
                                                                                                                boolean bl7;
                                                                                                                block284: {
                                                                                                                    block279: {
                                                                                                                        block280: {
                                                                                                                            boolean bl8;
                                                                                                                            block281: {
                                                                                                                                block264: {
                                                                                                                                    block265: {
                                                                                                                                        boolean bl9;
                                                                                                                                        block277: {
                                                                                                                                            block278: {
                                                                                                                                                IRelationManager iRelationManager;
                                                                                                                                                class_1657 class_16572;
                                                                                                                                                block276: {
                                                                                                                                                    Object object4;
                                                                                                                                                    block274: {
                                                                                                                                                        block275: {
                                                                                                                                                            block270: {
                                                                                                                                                                int n;
                                                                                                                                                                block273: {
                                                                                                                                                                    block272: {
                                                                                                                                                                        block271: {
                                                                                                                                                                            BooleanSetting booleanSetting2;
                                                                                                                                                                            block269: {
                                                                                                                                                                                block267: {
                                                                                                                                                                                    block268: {
                                                                                                                                                                                        Object object5;
                                                                                                                                                                                        block266: {
                                                                                                                                                                                            block260: {
                                                                                                                                                                                                int n2;
                                                                                                                                                                                                block263: {
                                                                                                                                                                                                    block262: {
                                                                                                                                                                                                        block261: {
                                                                                                                                                                                                            BooleanSetting booleanSetting3;
                                                                                                                                                                                                            block259: {
                                                                                                                                                                                                                block256: {
                                                                                                                                                                                                                    int n3;
                                                                                                                                                                                                                    block258: {
                                                                                                                                                                                                                        class_1297 class_12972;
                                                                                                                                                                                                                        block257: {
                                                                                                                                                                                                                            block255: {
                                                                                                                                                                                                                                block254: {
                                                                                                                                                                                                                                    int n4;
                                                                                                                                                                                                                                    block253: {
                                                                                                                                                                                                                                        Object object6;
                                                                                                                                                                                                                                        block252: {
                                                                                                                                                                                                                                            boolean bl10;
                                                                                                                                                                                                                                            block247: {
                                                                                                                                                                                                                                                block248: {
                                                                                                                                                                                                                                                    boolean bl11;
                                                                                                                                                                                                                                                    block251: {
                                                                                                                                                                                                                                                        block250: {
                                                                                                                                                                                                                                                            BooleanSetting booleanSetting4;
                                                                                                                                                                                                                                                            block249: {
                                                                                                                                                                                                                                                                block245: {
                                                                                                                                                                                                                                                                    block246: {
                                                                                                                                                                                                                                                                        block243: {
                                                                                                                                                                                                                                                                            block244: {
                                                                                                                                                                                                                                                                                long l = b ^ 0x1AAAEE585A8EL;
                                                                                                                                                                                                                                                                                nArray = NullSettingImpl.field339();
                                                                                                                                                                                                                                                                                NullSettingImpl setting_68FECE = object7;
                                                                                                                                                                                                                                                                                object7 = object;
                                                                                                                                                                                                                                                                                object = setting_68FECE;
                                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                                        bl10 = ((class_1297)object7).method_5805();
                                                                                                                                                                                                                                                                                        if (nArray != null) break block243;
                                                                                                                                                                                                                                                                                        if (!bl10) {
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        break block244;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    catch (class_151 class_1512) {
                                                                                                                                                                                                                                                                                        throw NullSettingImpl.c(class_1512);
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    return (3 ^ 3) != 0;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                catch (class_151 class_1513) {
                                                                                                                                                                                                                                                                                    throw NullSettingImpl.c(class_1513);
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            bl10 = ((NullSettingImpl)object).field28;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                                    if (nArray != null) break block245;
                                                                                                                                                                                                                                                                                    if (!bl10) break block246;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                catch (class_151 class_1514) {
                                                                                                                                                                                                                                                                                    throw NullSettingImpl.c(class_1514);
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                bl10 = object7 instanceof class_1309;
                                                                                                                                                                                                                                                                                if (nArray != null) break block245;
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            catch (class_151 class_1515) {
                                                                                                                                                                                                                                                                                throw NullSettingImpl.c(class_1515);
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            if (!bl10) break block246;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        catch (class_151 class_1516) {
                                                                                                                                                                                                                                                                            throw NullSettingImpl.c(class_1516);
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        object2 = (class_1309)object7;
                                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                                bl10 = ((class_1309)object2).method_29504();
                                                                                                                                                                                                                                                                                if (nArray != null) break block245;
                                                                                                                                                                                                                                                                                if (bl10) {
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                break block246;
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            catch (class_151 class_1517) {
                                                                                                                                                                                                                                                                                throw NullSettingImpl.c(class_1517);
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            return 5 >> 3;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        catch (class_151 class_1518) {
                                                                                                                                                                                                                                                                            throw NullSettingImpl.c(class_1518);
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    bl10 = object7 instanceof class_746;
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                                if (nArray != null) break block247;
                                                                                                                                                                                                                                                                                if (bl10) {
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                break block248;
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            catch (class_151 class_1519) {
                                                                                                                                                                                                                                                                                throw NullSettingImpl.c(class_1519);
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            booleanSetting4 = ((NullSettingImpl)object).field238;
                                                                                                                                                                                                                                                                            if (nArray != null) break block249;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        catch (class_151 class_15110) {
                                                                                                                                                                                                                                                                            throw NullSettingImpl.c(class_15110);
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        if (booleanSetting4 != null) {
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        break block250;
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    catch (class_151 class_15111) {
                                                                                                                                                                                                                                                                        throw NullSettingImpl.c(class_15111);
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    booleanSetting4 = ((NullSettingImpl)object).field238.getValue();
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                catch (class_151 class_15112) {
                                                                                                                                                                                                                                                                    throw NullSettingImpl.c(class_15112);
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                    bl11 = (Boolean)((Object)booleanSetting4);
                                                                                                                                                                                                                                                                    if (nArray != null) break block251;
                                                                                                                                                                                                                                                                    if (bl11) {
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    break block250;
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                catch (class_151 class_15113) {
                                                                                                                                                                                                                                                                    throw NullSettingImpl.c(class_15113);
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                return (2 ^ 3) != 0;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            catch (class_151 class_15114) {
                                                                                                                                                                                                                                                                throw NullSettingImpl.c(class_15114);
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        bl11 = false;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    return bl11;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                    object6 = object7;
                                                                                                                                                                                                                                                    if (nArray != null) break block252;
                                                                                                                                                                                                                                                    bl10 = object6 instanceof GlobalsImpl4;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                catch (class_151 class_15115) {
                                                                                                                                                                                                                                                    throw NullSettingImpl.c(class_15115);
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (!bl10) break block254;
                                                                                                                                                                                                                                            object6 = object7;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        object2 = (GlobalsImpl4)object6;
                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                n4 = ((GlobalsImpl4)object2).invoke17();
                                                                                                                                                                                                                                                if (nArray != null) break block253;
                                                                                                                                                                                                                                                if (n4 != 0) break block254;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            catch (class_151 class_15116) {
                                                                                                                                                                                                                                                throw NullSettingImpl.c(class_15116);
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            n4 = 2 & 5;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        catch (class_151 class_15117) {
                                                                                                                                                                                                                                            throw NullSettingImpl.c(class_15117);
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    return n4 != 0;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        class_12972 = Globals.mc.field_1724;
                                                                                                                                                                                                                                        if (nArray != null) break block255;
                                                                                                                                                                                                                                        if (class_12972 != null) {
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        break block256;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    catch (class_151 class_15118) {
                                                                                                                                                                                                                                        throw NullSettingImpl.c(class_15118);
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    class_12972 = Globals.mc.field_1724.method_5854();
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                catch (class_151 class_15119) {
                                                                                                                                                                                                                                    throw NullSettingImpl.c(class_15119);
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    if (nArray != null) break block257;
                                                                                                                                                                                                                                    if (class_12972 != null) {
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    break block256;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                catch (class_151 class_15120) {
                                                                                                                                                                                                                                    throw NullSettingImpl.c(class_15120);
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                class_12972 = Globals.mc.field_1724.method_5854();
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (class_151 class_15121) {
                                                                                                                                                                                                                                throw NullSettingImpl.c(class_15121);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                n3 = class_12972.equals(object7);
                                                                                                                                                                                                                                if (nArray != null) break block258;
                                                                                                                                                                                                                                if (n3 == 0) break block256;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (class_151 class_15122) {
                                                                                                                                                                                                                                throw NullSettingImpl.c(class_15122);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            n3 = 3 >> 2;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        catch (class_151 class_15123) {
                                                                                                                                                                                                                            throw NullSettingImpl.c(class_15123);
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    return n3 != 0;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        booleanSetting3 = ((NullSettingImpl)object).field510;
                                                                                                                                                                                                                        if (nArray != null) break block259;
                                                                                                                                                                                                                        if (booleanSetting3 != null) {
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        break block260;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (class_151 class_15124) {
                                                                                                                                                                                                                        throw NullSettingImpl.c(class_15124);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    booleanSetting3 = ((NullSettingImpl)object).field510.getValue();
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (class_151 class_15125) {
                                                                                                                                                                                                                    throw NullSettingImpl.c(class_15125);
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    n2 = ((Boolean)((Object)booleanSetting3)).booleanValue();
                                                                                                                                                                                                                    if (nArray != null) break block261;
                                                                                                                                                                                                                    if (n2 == 0) break block260;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (class_151 class_15126) {
                                                                                                                                                                                                                    throw NullSettingImpl.c(class_15126);
                                                                                                                                                                                                                }
                                                                                                                                                                                                                n2 = object7 instanceof class_1657;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (class_151 class_15127) {
                                                                                                                                                                                                                throw NullSettingImpl.c(class_15127);
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                if (nArray != null) break block262;
                                                                                                                                                                                                                if (n2 == 0) {
                                                                                                                                                                                                                }
                                                                                                                                                                                                                break block260;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (class_151 class_15128) {
                                                                                                                                                                                                                throw NullSettingImpl.c(class_15128);
                                                                                                                                                                                                            }
                                                                                                                                                                                                            n2 = ((class_1297)object7).method_16914();
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (class_151 class_15129) {
                                                                                                                                                                                                            throw NullSettingImpl.c(class_15129);
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            if (nArray != null) break block263;
                                                                                                                                                                                                            if (n2 == 0) break block260;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (class_151 class_15130) {
                                                                                                                                                                                                            throw NullSettingImpl.c(class_15130);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        n2 = 3 ^ 3;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (class_151 class_15131) {
                                                                                                                                                                                                        throw NullSettingImpl.c(class_15131);
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                return n2 != 0;
                                                                                                                                                                                            }
                                                                                                                                                                                            object2 = RusherHackAPI.entities();
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            booleanSetting = ((NullSettingImpl)object).invoke101;
                                                                                                                                                                                                            if (nArray != null) break block264;
                                                                                                                                                                                                            if (booleanSetting == null) break block265;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (class_151 class_15132) {
                                                                                                                                                                                                            throw NullSettingImpl.c(class_15132);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        object5 = object7;
                                                                                                                                                                                                        if (nArray != null) break block266;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (class_151 class_15133) {
                                                                                                                                                                                                        throw NullSettingImpl.c(class_15133);
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (!(object5 instanceof class_1657)) break block265;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (class_151 class_15134) {
                                                                                                                                                                                                    throw NullSettingImpl.c(class_15134);
                                                                                                                                                                                                }
                                                                                                                                                                                                object5 = object7;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (class_151 class_15135) {
                                                                                                                                                                                                throw NullSettingImpl.c(class_15135);
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        class_16572 = (class_1657)object5;
                                                                                                                                                                                        try {
                                                                                                                                                                                            try {
                                                                                                                                                                                                booleanSetting2 = ((NullSettingImpl)object).invoke101;
                                                                                                                                                                                                if (nArray != null) break block267;
                                                                                                                                                                                                if (!((Boolean)booleanSetting2.getValue()).booleanValue()) {
                                                                                                                                                                                                }
                                                                                                                                                                                                break block268;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (class_151 class_15136) {
                                                                                                                                                                                                throw NullSettingImpl.c(class_15136);
                                                                                                                                                                                            }
                                                                                                                                                                                            return 5 >> 3;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (class_151 class_15137) {
                                                                                                                                                                                            throw NullSettingImpl.c(class_15137);
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    booleanSetting2 = ((NullSettingImpl)object).method46;
                                                                                                                                                                                }
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (nArray != null) break block269;
                                                                                                                                                                                        if (booleanSetting2 != null) {
                                                                                                                                                                                        }
                                                                                                                                                                                        break block270;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (class_151 class_15138) {
                                                                                                                                                                                        throw NullSettingImpl.c(class_15138);
                                                                                                                                                                                    }
                                                                                                                                                                                    booleanSetting2 = ((NullSettingImpl)object).method46;
                                                                                                                                                                                }
                                                                                                                                                                                catch (class_151 class_15139) {
                                                                                                                                                                                    throw NullSettingImpl.c(class_15139);
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    n = booleanSetting2.isHidden();
                                                                                                                                                                                    if (nArray != null) break block271;
                                                                                                                                                                                    if (n == 0) {
                                                                                                                                                                                    }
                                                                                                                                                                                    break block270;
                                                                                                                                                                                }
                                                                                                                                                                                catch (class_151 class_15140) {
                                                                                                                                                                                    throw NullSettingImpl.c(class_15140);
                                                                                                                                                                                }
                                                                                                                                                                                n = ((Boolean)((NullSettingImpl)object).method46.getValue()).booleanValue() ? 1 : 0;
                                                                                                                                                                            }
                                                                                                                                                                            catch (class_151 class_15141) {
                                                                                                                                                                                throw NullSettingImpl.c(class_15141);
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                if (nArray != null) break block272;
                                                                                                                                                                                if (n != 0) {
                                                                                                                                                                                }
                                                                                                                                                                                break block270;
                                                                                                                                                                            }
                                                                                                                                                                            catch (class_151 class_15142) {
                                                                                                                                                                                throw NullSettingImpl.c(class_15142);
                                                                                                                                                                            }
                                                                                                                                                                            n = class_16572.method_68878();
                                                                                                                                                                        }
                                                                                                                                                                        catch (class_151 class_15143) {
                                                                                                                                                                            throw NullSettingImpl.c(class_15143);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            if (nArray != null) break block273;
                                                                                                                                                                            if (n == 0) break block270;
                                                                                                                                                                        }
                                                                                                                                                                        catch (class_151 class_15144) {
                                                                                                                                                                            throw NullSettingImpl.c(class_15144);
                                                                                                                                                                        }
                                                                                                                                                                        n = 3 ^ 3;
                                                                                                                                                                    }
                                                                                                                                                                    catch (class_151 class_15145) {
                                                                                                                                                                        throw NullSettingImpl.c(class_15145);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                return n != 0;
                                                                                                                                                            }
                                                                                                                                                            iRelationManager = RusherHackAPI.getRelationManager();
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            object4 = object;
                                                                                                                                                                                            if (nArray != null) break block274;
                                                                                                                                                                                            if (((NullSettingImpl)object4).field150 != null) {
                                                                                                                                                                                            }
                                                                                                                                                                                            break block275;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (class_151 class_15146) {
                                                                                                                                                                                            throw NullSettingImpl.c(class_15146);
                                                                                                                                                                                        }
                                                                                                                                                                                        bl9 = ((NullSettingImpl)object).field150.isHidden();
                                                                                                                                                                                        if (nArray != null) break block276;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (class_151 class_15147) {
                                                                                                                                                                                        throw NullSettingImpl.c(class_15147);
                                                                                                                                                                                    }
                                                                                                                                                                                    if (!bl9) {
                                                                                                                                                                                    }
                                                                                                                                                                                    break block275;
                                                                                                                                                                                }
                                                                                                                                                                                catch (class_151 class_15148) {
                                                                                                                                                                                    throw NullSettingImpl.c(class_15148);
                                                                                                                                                                                }
                                                                                                                                                                                bl9 = (Boolean)((NullSettingImpl)object).field150.getValue();
                                                                                                                                                                                if (nArray != null) break block276;
                                                                                                                                                                            }
                                                                                                                                                                            catch (class_151 class_15149) {
                                                                                                                                                                                throw NullSettingImpl.c(class_15149);
                                                                                                                                                                            }
                                                                                                                                                                            if (bl9) {
                                                                                                                                                                            }
                                                                                                                                                                            break block275;
                                                                                                                                                                        }
                                                                                                                                                                        catch (class_151 class_15150) {
                                                                                                                                                                            throw NullSettingImpl.c(class_15150);
                                                                                                                                                                        }
                                                                                                                                                                        bl9 = iRelationManager.isFriend(class_16572.method_5477().getString());
                                                                                                                                                                        if (nArray != null) break block276;
                                                                                                                                                                    }
                                                                                                                                                                    catch (class_151 class_15151) {
                                                                                                                                                                        throw NullSettingImpl.c(class_15151);
                                                                                                                                                                    }
                                                                                                                                                                    if (bl9) {
                                                                                                                                                                    }
                                                                                                                                                                    break block275;
                                                                                                                                                                }
                                                                                                                                                                catch (class_151 class_15152) {
                                                                                                                                                                    throw NullSettingImpl.c(class_15152);
                                                                                                                                                                }
                                                                                                                                                                return (2 & 5) != 0;
                                                                                                                                                            }
                                                                                                                                                            catch (class_151 class_15153) {
                                                                                                                                                                throw NullSettingImpl.c(class_15153);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        object4 = object;
                                                                                                                                                    }
                                                                                                                                                    bl9 = ((NullSettingImpl)object4).field276();
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        if (nArray != null) break block277;
                                                                                                                                                                        if (bl9) {
                                                                                                                                                                        }
                                                                                                                                                                        break block278;
                                                                                                                                                                    }
                                                                                                                                                                    catch (class_151 class_15154) {
                                                                                                                                                                        throw NullSettingImpl.c(class_15154);
                                                                                                                                                                    }
                                                                                                                                                                    bl9 = (Boolean)((NullSettingImpl)object).string73.getValue();
                                                                                                                                                                    if (nArray != null) break block277;
                                                                                                                                                                }
                                                                                                                                                                catch (class_151 class_15155) {
                                                                                                                                                                    throw NullSettingImpl.c(class_15155);
                                                                                                                                                                }
                                                                                                                                                                if (bl9) {
                                                                                                                                                                }
                                                                                                                                                                break block278;
                                                                                                                                                            }
                                                                                                                                                            catch (class_151 class_15156) {
                                                                                                                                                                throw NullSettingImpl.c(class_15156);
                                                                                                                                                            }
                                                                                                                                                            bl9 = iRelationManager.isEnemy(class_16572.method_5477().getString());
                                                                                                                                                            if (nArray != null) break block277;
                                                                                                                                                        }
                                                                                                                                                        catch (class_151 class_15157) {
                                                                                                                                                            throw NullSettingImpl.c(class_15157);
                                                                                                                                                        }
                                                                                                                                                        if (!bl9) {
                                                                                                                                                        }
                                                                                                                                                        break block278;
                                                                                                                                                    }
                                                                                                                                                    catch (class_151 class_15158) {
                                                                                                                                                        throw NullSettingImpl.c(class_15158);
                                                                                                                                                    }
                                                                                                                                                    return 3 >> 2;
                                                                                                                                                }
                                                                                                                                                catch (class_151 class_15159) {
                                                                                                                                                    throw NullSettingImpl.c(class_15159);
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            bl9 = true;
                                                                                                                                        }
                                                                                                                                        return bl9;
                                                                                                                                    }
                                                                                                                                    booleanSetting = ((NullSettingImpl)object).field483;
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (nArray != null) break block279;
                                                                                                                                                if (booleanSetting != null) {
                                                                                                                                                }
                                                                                                                                                break block280;
                                                                                                                                            }
                                                                                                                                            catch (class_151 class_15160) {
                                                                                                                                                throw NullSettingImpl.c(class_15160);
                                                                                                                                            }
                                                                                                                                            bl8 = object2.isHostileMob((class_1297)object7);
                                                                                                                                            if (nArray != null) break block281;
                                                                                                                                        }
                                                                                                                                        catch (class_151 class_15161) {
                                                                                                                                            throw NullSettingImpl.c(class_15161);
                                                                                                                                        }
                                                                                                                                        if (bl8) {
                                                                                                                                        }
                                                                                                                                        break block280;
                                                                                                                                    }
                                                                                                                                    catch (class_151 class_15162) {
                                                                                                                                        throw NullSettingImpl.c(class_15162);
                                                                                                                                    }
                                                                                                                                    bl8 = (Boolean)((NullSettingImpl)object).field483.getValue();
                                                                                                                                }
                                                                                                                                catch (class_151 class_15163) {
                                                                                                                                    throw NullSettingImpl.c(class_15163);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            return bl8;
                                                                                                                        }
                                                                                                                        booleanSetting = ((NullSettingImpl)object).invoke13;
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (nArray != null) break block282;
                                                                                                                                    if (booleanSetting != null) {
                                                                                                                                    }
                                                                                                                                    break block283;
                                                                                                                                }
                                                                                                                                catch (class_151 class_15164) {
                                                                                                                                    throw NullSettingImpl.c(class_15164);
                                                                                                                                }
                                                                                                                                bl7 = object2.isNeutralMob((class_1297)object7);
                                                                                                                                if (nArray != null) break block284;
                                                                                                                            }
                                                                                                                            catch (class_151 class_15165) {
                                                                                                                                throw NullSettingImpl.c(class_15165);
                                                                                                                            }
                                                                                                                            if (bl7) {
                                                                                                                            }
                                                                                                                            break block283;
                                                                                                                        }
                                                                                                                        catch (class_151 class_15166) {
                                                                                                                            throw NullSettingImpl.c(class_15166);
                                                                                                                        }
                                                                                                                        bl7 = (Boolean)((NullSettingImpl)object).invoke13.getValue();
                                                                                                                    }
                                                                                                                    catch (class_151 class_15167) {
                                                                                                                        throw NullSettingImpl.c(class_15167);
                                                                                                                    }
                                                                                                                }
                                                                                                                return bl7;
                                                                                                            }
                                                                                                            booleanSetting = ((NullSettingImpl)object).invoke137;
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        if (nArray != null) break block285;
                                                                                                                                        if (booleanSetting != null) {
                                                                                                                                        }
                                                                                                                                        break block286;
                                                                                                                                    }
                                                                                                                                    catch (class_151 class_15168) {
                                                                                                                                        throw NullSettingImpl.c(class_15168);
                                                                                                                                    }
                                                                                                                                    if (object2.isPassiveMob((class_1297)object7)) {
                                                                                                                                    }
                                                                                                                                    break block286;
                                                                                                                                }
                                                                                                                                catch (class_151 class_15169) {
                                                                                                                                    throw NullSettingImpl.c(class_15169);
                                                                                                                                }
                                                                                                                                object3 = ((NullSettingImpl)object).field202;
                                                                                                                                if (nArray != null) break block287;
                                                                                                                            }
                                                                                                                            catch (class_151 class_15170) {
                                                                                                                                throw NullSettingImpl.c(class_15170);
                                                                                                                            }
                                                                                                                            if (object3 != null) {
                                                                                                                            }
                                                                                                                            break block288;
                                                                                                                        }
                                                                                                                        catch (class_151 class_15171) {
                                                                                                                            throw NullSettingImpl.c(class_15171);
                                                                                                                        }
                                                                                                                        bl6 = (Boolean)((NullSettingImpl)object).field202.getValue();
                                                                                                                        if (nArray != null) break block289;
                                                                                                                    }
                                                                                                                    catch (class_151 class_15172) {
                                                                                                                        throw NullSettingImpl.c(class_15172);
                                                                                                                    }
                                                                                                                    if (!bl6) break block288;
                                                                                                                }
                                                                                                                catch (class_151 class_15173) {
                                                                                                                    throw NullSettingImpl.c(class_15173);
                                                                                                                }
                                                                                                                bl6 = object7 instanceof class_1321;
                                                                                                                if (nArray != null) break block290;
                                                                                                            }
                                                                                                            catch (class_151 class_15174) {
                                                                                                                throw NullSettingImpl.c(class_15174);
                                                                                                            }
                                                                                                            if (!bl6) break block291;
                                                                                                        }
                                                                                                        catch (class_151 class_15175) {
                                                                                                            throw NullSettingImpl.c(class_15175);
                                                                                                        }
                                                                                                        class_60252 = (class_1321)object7;
                                                                                                        try {
                                                                                                            try {
                                                                                                                bl6 = class_60252.method_6181();
                                                                                                                if (nArray != null) break block290;
                                                                                                                if (bl6) {
                                                                                                                }
                                                                                                                break block291;
                                                                                                            }
                                                                                                            catch (class_151 class_15176) {
                                                                                                                throw NullSettingImpl.c(class_15176);
                                                                                                            }
                                                                                                            return 3 >> 2;
                                                                                                        }
                                                                                                        catch (class_151 class_15177) {
                                                                                                            throw NullSettingImpl.c(class_15177);
                                                                                                        }
                                                                                                    }
                                                                                                    bl6 = object7 instanceof class_1496;
                                                                                                }
                                                                                                try {
                                                                                                    if (nArray != null) break block292;
                                                                                                    if (!bl6) break block293;
                                                                                                }
                                                                                                catch (class_151 class_15178) {
                                                                                                    throw NullSettingImpl.c(class_15178);
                                                                                                }
                                                                                                class_60252 = (class_1496)object7;
                                                                                                try {
                                                                                                    try {
                                                                                                        bl6 = ((class_1496)class_60252).method_6727();
                                                                                                        if (nArray != null) break block292;
                                                                                                        if (bl6) {
                                                                                                        }
                                                                                                        break block293;
                                                                                                    }
                                                                                                    catch (class_151 class_15179) {
                                                                                                        throw NullSettingImpl.c(class_15179);
                                                                                                    }
                                                                                                    return 3 >> 2;
                                                                                                }
                                                                                                catch (class_151 class_15180) {
                                                                                                    throw NullSettingImpl.c(class_15180);
                                                                                                }
                                                                                            }
                                                                                            bl6 = object7 instanceof class_6025;
                                                                                        }
                                                                                        try {
                                                                                            if (nArray != null) break block289;
                                                                                            if (!bl6) break block288;
                                                                                        }
                                                                                        catch (class_151 class_15181) {
                                                                                            throw NullSettingImpl.c(class_15181);
                                                                                        }
                                                                                        class_60252 = (class_6025)object7;
                                                                                        try {
                                                                                            try {
                                                                                                object3 = class_60252.method_66287();
                                                                                                if (nArray != null) break block287;
                                                                                                if (object3 != null) {
                                                                                                }
                                                                                                break block288;
                                                                                            }
                                                                                            catch (class_151 class_15182) {
                                                                                                throw NullSettingImpl.c(class_15182);
                                                                                            }
                                                                                            return (3 ^ 3) != 0;
                                                                                        }
                                                                                        catch (class_151 class_15183) {
                                                                                            throw NullSettingImpl.c(class_15183);
                                                                                        }
                                                                                    }
                                                                                    object3 = ((NullSettingImpl)object).invoke137.getValue();
                                                                                }
                                                                                bl6 = (Boolean)object3;
                                                                            }
                                                                            return bl6;
                                                                        }
                                                                        booleanSetting = ((NullSettingImpl)object).field265;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (nArray != null) break block294;
                                                                                    if (booleanSetting != null) {
                                                                                    }
                                                                                    break block295;
                                                                                }
                                                                                catch (class_151 class_15184) {
                                                                                    throw NullSettingImpl.c(class_15184);
                                                                                }
                                                                                bl5 = object2.isVehicleEntity((class_1297)object7);
                                                                                if (nArray != null) break block296;
                                                                            }
                                                                            catch (class_151 class_15185) {
                                                                                throw NullSettingImpl.c(class_15185);
                                                                            }
                                                                            if (bl5) {
                                                                            }
                                                                            break block295;
                                                                        }
                                                                        catch (class_151 class_15186) {
                                                                            throw NullSettingImpl.c(class_15186);
                                                                        }
                                                                        bl5 = (Boolean)((NullSettingImpl)object).field265.getValue();
                                                                    }
                                                                    catch (class_151 class_15187) {
                                                                        throw NullSettingImpl.c(class_15187);
                                                                    }
                                                                }
                                                                return bl5;
                                                            }
                                                            booleanSetting = ((NullSettingImpl)object).field396;
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (nArray != null) break block297;
                                                                        if (booleanSetting == null) break block298;
                                                                    }
                                                                    catch (class_151 class_15188) {
                                                                        throw NullSettingImpl.c(class_15188);
                                                                    }
                                                                    bl4 = object7 instanceof class_1511;
                                                                    if (nArray != null) break block299;
                                                                }
                                                                catch (class_151 class_15189) {
                                                                    throw NullSettingImpl.c(class_15189);
                                                                }
                                                                if (bl4) {
                                                                }
                                                                break block298;
                                                            }
                                                            catch (class_151 class_15190) {
                                                                throw NullSettingImpl.c(class_15190);
                                                            }
                                                            bl4 = (Boolean)((NullSettingImpl)object).field396.getValue();
                                                        }
                                                        catch (class_151 class_15191) {
                                                            throw NullSettingImpl.c(class_15191);
                                                        }
                                                    }
                                                    return bl4;
                                                }
                                                booleanSetting = ((NullSettingImpl)object).field260;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (nArray != null) break block300;
                                                            if (booleanSetting == null) break block301;
                                                        }
                                                        catch (class_151 class_15192) {
                                                            throw NullSettingImpl.c(class_15192);
                                                        }
                                                        bl3 = object7 instanceof class_1542;
                                                        if (nArray != null) break block302;
                                                    }
                                                    catch (class_151 class_15193) {
                                                        throw NullSettingImpl.c(class_15193);
                                                    }
                                                    if (bl3) {
                                                    }
                                                    break block301;
                                                }
                                                catch (class_151 class_15194) {
                                                    throw NullSettingImpl.c(class_15194);
                                                }
                                                bl3 = (Boolean)((NullSettingImpl)object).field260.getValue();
                                            }
                                            catch (class_151 class_15195) {
                                                throw NullSettingImpl.c(class_15195);
                                            }
                                        }
                                        return bl3;
                                    }
                                    booleanSetting = ((NullSettingImpl)object).string158;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (nArray != null) break block303;
                                                if (booleanSetting != null) {
                                                }
                                                break block304;
                                            }
                                            catch (class_151 class_15196) {
                                                throw NullSettingImpl.c(class_15196);
                                            }
                                            bl2 = object2.isProjectileEntity((class_1297)object7);
                                            if (nArray != null) break block305;
                                        }
                                        catch (class_151 class_15197) {
                                            throw NullSettingImpl.c(class_15197);
                                        }
                                        if (bl2) {
                                        }
                                        break block304;
                                    }
                                    catch (class_151 class_15198) {
                                        throw NullSettingImpl.c(class_15198);
                                    }
                                    bl2 = (Boolean)((NullSettingImpl)object).string158.getValue();
                                }
                                catch (class_151 class_15199) {
                                    throw NullSettingImpl.c(class_15199);
                                }
                            }
                            return bl2;
                        }
                        booleanSetting = ((NullSettingImpl)object).string5;
                    }
                    try {
                        try {
                            if (nArray != null) break block306;
                            if (booleanSetting != null) {
                            }
                            break block307;
                        }
                        catch (class_151 class_151100) {
                            throw NullSettingImpl.c(class_151100);
                        }
                        booleanSetting = ((NullSettingImpl)object).string5.getValue();
                    }
                    catch (class_151 class_151101) {
                        throw NullSettingImpl.c(class_151101);
                    }
                }
                try {
                    try {
                        bl = (Boolean)((Object)booleanSetting);
                        if (nArray != null) break block308;
                        if (bl) {
                        }
                        break block307;
                    }
                    catch (class_151 class_151102) {
                        throw NullSettingImpl.c(class_151102);
                    }
                    return 5 >> 2;
                }
                catch (class_151 class_151103) {
                    throw NullSettingImpl.c(class_151103);
                }
            }
            bl = false;
        }
        return bl;
    }

    public NullSettingImpl field332(boolean bl) {
        NullSettingImpl setting_68FECE;
        block5: {
            NullSettingImpl setting_68FECE2;
            boolean bl2;
            long l;
            block6: {
                l = b ^ 0x382CFF659648L;
                int[] nArray = NullSettingImpl.field339();
                bl2 = bl;
                setting_68FECE2 = this;
                try {
                    try {
                        setting_68FECE = setting_68FECE2;
                        if (nArray != null) break block5;
                        if (setting_68FECE.field260 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw NullSettingImpl.c(class_1512);
                    }
                    setting_68FECE2.getSubSettings().remove(setting_68FECE2.field260);
                }
                catch (class_151 class_1513) {
                    throw NullSettingImpl.c(class_1513);
                }
            }
            long unused0 = 0x38BFCF4312F66913L ^ l;
            setting_68FECE2.field260 = new BooleanSetting(RusherhackImpl31.p("<enc:3c809ee7>"), bl2);
            Setting[] settingArray = new Setting[4 ^ 5];
            settingArray[3 >> 2] = setting_68FECE2.field260;
            NullSettingImpl.d("d", (Object)setting_68FECE2, (Object)settingArray, (long)363063772077637575L, (long)l);
            setting_68FECE = setting_68FECE2;
        }
        return setting_68FECE;
    }

    public NullSettingImpl() {
        long l = b ^ 0x7FAB355D0941L;
        long unused0 = 0x60BBF3F597A66426L ^ l;
        long unused1 = 0x3EBB7A83CFDE2DDFL ^ l;
        this(RusherhackImpl31.p("Ttrreas"), "Configure the entity types to target");
    }

    public NullSettingImpl(String string, String object) {
        long l = b ^ 0x1D5FBE1261DAL;
        NullSettingImpl setting_68FECE = object2;
        Object object2 = object;
        object = setting_68FECE;
        Object object3 = object;
        Object object4 = object;
        Object object5 = object;
        Object object6 = object;
        Object object7 = object;
        Object object8 = object;
        Object object9 = object;
        Object object10 = object;
        ((NullSettingImpl)object).invoke101 = null;
        ((NullSettingImpl)object10).field238 = null;
        ((NullSettingImpl)object10).field150 = null;
        ((NullSettingImpl)object9).field491 = null;
        ((NullSettingImpl)object9).string73 = null;
        ((NullSettingImpl)object8).method46 = null;
        ((NullSettingImpl)object8).field483 = null;
        ((NullSettingImpl)object7).invoke137 = null;
        ((NullSettingImpl)object7).field202 = null;
        ((NullSettingImpl)object6).invoke13 = null;
        ((NullSettingImpl)object6).field265 = null;
        ((NullSettingImpl)object5).field396 = null;
        ((NullSettingImpl)object5).field260 = null;
        ((NullSettingImpl)object4).string158 = null;
        ((NullSettingImpl)object4).string5 = null;
        ((NullSettingImpl)object3).field510 = null;
        ((NullSettingImpl)object3).field28 = 5 >> 3;
        int[] nArray = NullSettingImpl.field339();
        try {
            if (!Setting.string87()) {
                NullSettingImpl.d("\u00cc", (Object)new int[4], (long)-971952312152118655L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw NullSettingImpl.c(class_1512);
        }
    }

    public BooleanSetting string26() {
        long l = b ^ 0x536EB160A0CFL;
        return this.field483;
    }

    public NullSettingImpl field112() {
        NullSettingImpl setting_68FECE;
        block5: {
            block6: {
                long l = b ^ 0x540331D35328L;
                int[] nArray = NullSettingImpl.field339();
                try {
                    try {
                        setting_68FECE = this;
                        if (nArray != null) break block5;
                        if (setting_68FECE.field238 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw NullSettingImpl.c(class_1512);
                    }
                    this.field238.setValue((4 ^ 5) != 0);
                }
                catch (class_151 class_1513) {
                    throw NullSettingImpl.c(class_1513);
                }
            }
            setting_68FECE = this;
        }
        return setting_68FECE;
    }

    public NullSettingImpl field104() {
        long l = b ^ 0x622550FE9519L;
        this.field28 = 3 >> 1;
        return this;
    }

    public NullSettingImpl field411(boolean bl, boolean bl2) {
        NullSettingImpl setting_68FECE;
        block9: {
            long l;
            block10: {
                boolean bl3;
                int[] nArray;
                block7: {
                    NullSettingImpl setting_68FECE2;
                    block8: {
                        l = b ^ 0x3A2ED9ED2CA5L;
                        nArray = NullSettingImpl.field339();
                        bl3 = bl;
                        setting_68FECE = this;
                        try {
                            try {
                                setting_68FECE2 = setting_68FECE;
                                if (nArray != null) break block7;
                                if (setting_68FECE2.invoke137 != null) {
                                }
                                break block8;
                            }
                            catch (class_151 class_1512) {
                                throw NullSettingImpl.c(class_1512);
                            }
                            setting_68FECE.getSubSettings().remove(setting_68FECE.invoke137);
                        }
                        catch (class_151 class_1513) {
                            throw NullSettingImpl.c(class_1513);
                        }
                    }
                    setting_68FECE2 = setting_68FECE;
                }
                try {
                    long unused0 = 0x5B5766AAF789529L ^ l;
                    setting_68FECE2.invoke137 = new BooleanSetting("Passives", bl3);
                    if (nArray != null) break block9;
                    if (!bl2) break block10;
                }
                catch (class_151 class_1514) {
                    throw NullSettingImpl.c(class_1514);
                }
                long unused1 = 0x5806490B2A35C4C6L ^ l;
                BooleanSetting booleanSetting = new BooleanSetting(RusherhackImpl31.p("<enc:57a36189>"), (3 & 5) != 0);
                setting_68FECE.field202 = booleanSetting;
                Setting[] settingArray = new Setting[5 >> 2];
                settingArray[3 >> 2] = booleanSetting;
                NullSettingImpl.d("d", (Object)setting_68FECE.invoke137, (Object)settingArray, (long)-4619322600822635222L, (long)l);
            }
            Setting[] settingArray = new Setting[2 ^ 3];
            settingArray[3 >> 2] = setting_68FECE.invoke137;
            NullSettingImpl.d("d", (Object)setting_68FECE, (Object)settingArray, (long)-4619322600822635222L, (long)l);
        }
        return setting_68FECE;
    }

    public NullSettingImpl field572(boolean bl) {
        NullSettingImpl setting_68FECE;
        block5: {
            NullSettingImpl setting_68FECE2;
            boolean bl2;
            long l;
            block6: {
                l = b ^ 0x32BFC4A2A0A0L;
                int[] nArray = NullSettingImpl.field339();
                bl2 = bl;
                setting_68FECE2 = this;
                try {
                    try {
                        setting_68FECE = setting_68FECE2;
                        if (nArray != null) break block5;
                        if (setting_68FECE.field396 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw NullSettingImpl.c(class_1512);
                    }
                    setting_68FECE2.getSubSettings().remove(setting_68FECE2.field396);
                }
                catch (class_151 class_1513) {
                    throw NullSettingImpl.c(class_1513);
                }
            }
            long unused0 = 0x5770069C94A27295L ^ l;
            setting_68FECE2.field396 = new BooleanSetting("EndCrystals", bl2);
            Setting[] settingArray = new Setting[4 ^ 5];
            settingArray[5 >> 3] = setting_68FECE2.field396;
            NullSettingImpl.d("d", (Object)setting_68FECE2, (Object)settingArray, (long)3738504463435368751L, (long)l);
            setting_68FECE = setting_68FECE2;
        }
        return setting_68FECE;
    }

    public boolean field276() {
        boolean bl;
        block17: {
            block16: {
                BooleanSetting booleanSetting;
                int[] nArray;
                block15: {
                    long l = b ^ 0x2D1976019748L;
                    nArray = NullSettingImpl.field339();
                    try {
                        try {
                            booleanSetting = this.field491;
                            if (nArray != null) break block15;
                            if (booleanSetting != null) {
                            }
                            break block16;
                        }
                        catch (class_151 class_1512) {
                            throw NullSettingImpl.c(class_1512);
                        }
                        booleanSetting = this.field491;
                    }
                    catch (class_151 class_1513) {
                        throw NullSettingImpl.c(class_1513);
                    }
                }
                try {
                    try {
                        try {
                            try {
                                bl = booleanSetting.isHidden();
                                if (nArray != null) break block17;
                                if (!bl) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1514) {
                                throw NullSettingImpl.c(class_1514);
                            }
                            bl = (Boolean)this.field491.getValue();
                            if (nArray != null) break block17;
                        }
                        catch (class_151 class_1515) {
                            throw NullSettingImpl.c(class_1515);
                        }
                        if (bl) {
                        }
                        break block16;
                    }
                    catch (class_151 class_1516) {
                        throw NullSettingImpl.c(class_1516);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1517) {
                    throw NullSettingImpl.c(class_1517);
                }
            }
            bl = false;
        }
        return bl;
    }

    public NullSettingImpl field308(boolean bl) {
        BooleanSetting booleanSetting;
        NullSettingImpl setting_68FECE;
        long l;
        block5: {
            boolean bl2;
            block6: {
                l = b ^ 0x5ADBA308C78DL;
                int[] nArray = NullSettingImpl.field339();
                bl2 = bl;
                setting_68FECE = this;
                try {
                    try {
                        booleanSetting = setting_68FECE.field510;
                        if (nArray != null) break block5;
                        if (booleanSetting != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw NullSettingImpl.c(class_1512);
                    }
                    setting_68FECE.getSubSettings().remove(setting_68FECE.field510);
                }
                catch (class_151 class_1513) {
                    throw NullSettingImpl.c(class_1513);
                }
            }
            long unused0 = 0x1C930DA8B0ADBCFAL ^ l;
            booleanSetting = new BooleanSetting("IgnoreNamed", bl2);
        }
        BooleanSetting booleanSetting2 = booleanSetting;
        setting_68FECE.field510 = booleanSetting2;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 & 4] = booleanSetting2;
        NullSettingImpl.d("d", (Object)setting_68FECE, (Object)settingArray, (long)6110468134931361282L, (long)l);
        return setting_68FECE;
    }

    public BooleanSetting method52() {
        long l = b ^ 0x64DD6FD64138L;
        return this.invoke101;
    }

    public NullSettingImpl invoke35(BooleanSupplier object) {
        NullSettingImpl setting_68FECE = object2;
        Object object2 = object;
        object = setting_68FECE;
        return (NullSettingImpl)super.setVisibility((BooleanSupplier)object2);
    }

    public NullSettingImpl field525(boolean bl) {
        NullSettingImpl setting_68FECE;
        block5: {
            NullSettingImpl setting_68FECE2;
            boolean bl2;
            long l;
            block6: {
                l = b ^ 0x38B2C2318A2DL;
                int[] nArray = NullSettingImpl.field339();
                bl2 = bl;
                setting_68FECE2 = this;
                try {
                    try {
                        setting_68FECE = setting_68FECE2;
                        if (nArray != null) break block5;
                        if (setting_68FECE.field265 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw NullSettingImpl.c(class_1512);
                    }
                    setting_68FECE2.getSubSettings().remove(setting_68FECE2.field265);
                }
                catch (class_151 class_1513) {
                    throw NullSettingImpl.c(class_1513);
                }
            }
            long unused0 = 0x498541685694EDDL ^ l;
            setting_68FECE2.field265 = new BooleanSetting(RusherhackImpl31.p("<enc:443ec909>"), bl2);
            Setting[] settingArray = new Setting[3 & 5];
            settingArray[3 & 4] = setting_68FECE2.field265;
            NullSettingImpl.d("d", (Object)setting_68FECE2, (Object)settingArray, (long)1832081098987021218L, (long)l);
            setting_68FECE = setting_68FECE2;
        }
        return setting_68FECE;
    }

    public NullSettingImpl field380(Runnable runnable) {
        long l = b ^ 0x344BAFC557F9L;
        NullSettingImpl setting_68FECE = this;
        Object object = this = setting_68FECE.getAllSubSettings().iterator();
        try {
            while (true) {
                if (object.hasNext()) {
                    ((Setting)this.next()).onChange(runnable);
                    object = this;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw NullSettingImpl.c(class_1512);
        }
        return setting_68FECE;
    }

    public NullSettingImpl field115(boolean bl) {
        NullSettingImpl setting_68FECE;
        block5: {
            NullSettingImpl setting_68FECE2;
            boolean bl2;
            long l;
            block6: {
                l = b ^ 0x6D6B1F2875F6L;
                int[] nArray = NullSettingImpl.field339();
                bl2 = bl;
                setting_68FECE2 = this;
                try {
                    try {
                        setting_68FECE = setting_68FECE2;
                        if (nArray != null) break block5;
                        if (setting_68FECE.string158 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw NullSettingImpl.c(class_1512);
                    }
                    setting_68FECE2.getSubSettings().remove(setting_68FECE2.string158);
                }
                catch (class_151 class_1513) {
                    throw NullSettingImpl.c(class_1513);
                }
            }
            long unused0 = 0x3593ABE1E31F448CL ^ l;
            setting_68FECE2.string158 = new BooleanSetting("Projectiles", bl2);
            Setting[] settingArray = new Setting[3 >> 1];
            settingArray[5 >> 3] = setting_68FECE2.string158;
            NullSettingImpl.d("d", (Object)setting_68FECE2, (Object)settingArray, (long)-1821835979048231815L, (long)l);
            setting_68FECE = setting_68FECE2;
        }
        return setting_68FECE;
    }

    public NullSettingImpl field130(boolean bl) {
        NullSettingImpl setting_68FECE;
        block5: {
            NullSettingImpl setting_68FECE2;
            boolean bl2;
            long l;
            block6: {
                l = b ^ 0x2C4D0C8B1B80L;
                int[] nArray = NullSettingImpl.field339();
                bl2 = bl;
                setting_68FECE2 = this;
                try {
                    try {
                        setting_68FECE = setting_68FECE2;
                        if (nArray != null) break block5;
                        if (setting_68FECE.invoke13 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw NullSettingImpl.c(class_1512);
                    }
                    setting_68FECE2.getSubSettings().remove(setting_68FECE2.invoke13);
                }
                catch (class_151 class_1513) {
                    throw NullSettingImpl.c(class_1513);
                }
            }
            long unused0 = 0x2FC9D3720469F0F3L ^ l;
            setting_68FECE2.invoke13 = new BooleanSetting("Neutrals", bl2);
            Setting[] settingArray = new Setting[4 ^ 5];
            settingArray[3 & 4] = setting_68FECE2.invoke13;
            NullSettingImpl.d("d", (Object)setting_68FECE2, (Object)settingArray, (long)-8592365671022677489L, (long)l);
            setting_68FECE = setting_68FECE2;
        }
        return setting_68FECE;
    }

    public NullSettingImpl field548(boolean bl) {
        NullSettingImpl setting_68FECE;
        block5: {
            NullSettingImpl setting_68FECE2;
            boolean bl2;
            long l;
            block6: {
                l = b ^ 0x743287406681L;
                int[] nArray = NullSettingImpl.field339();
                bl2 = bl;
                setting_68FECE2 = this;
                try {
                    try {
                        setting_68FECE = setting_68FECE2;
                        if (nArray != null) break block5;
                        if (setting_68FECE.string5 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw NullSettingImpl.c(class_1512);
                    }
                    setting_68FECE2.getSubSettings().remove(setting_68FECE2.string5);
                }
                catch (class_151 class_1513) {
                    throw NullSettingImpl.c(class_1513);
                }
            }
            long unused0 = 0x458C664425BA5982L ^ l;
            setting_68FECE2.string5 = new BooleanSetting(RusherhackImpl31.p("<enc:6ed238c2>"), bl2);
            Setting[] settingArray = new Setting[5 >> 2];
            settingArray[3 >> 2] = setting_68FECE2.string5;
            NullSettingImpl.d("d", (Object)setting_68FECE2, (Object)settingArray, (long)-738431400307994866L, (long)l);
            setting_68FECE = setting_68FECE2;
        }
        return setting_68FECE;
    }

    public NullSettingImpl method40(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        boolean bl6;
        NullSettingImpl setting_68FECE;
        long l;
        block18: {
            block19: {
                int[] nArray;
                block16: {
                    block17: {
                        block14: {
                            block15: {
                                boolean bl7;
                                block12: {
                                    NullSettingImpl setting_68FECE2;
                                    block13: {
                                        l = b ^ 0x74D8128288FAL;
                                        nArray = NullSettingImpl.field339();
                                        bl7 = bl;
                                        setting_68FECE = this;
                                        try {
                                            try {
                                                setting_68FECE2 = setting_68FECE;
                                                if (nArray != null) break block12;
                                                if (setting_68FECE2.invoke101 != null) {
                                                }
                                                break block13;
                                            }
                                            catch (class_151 class_1512) {
                                                throw NullSettingImpl.c(class_1512);
                                            }
                                            setting_68FECE.getSubSettings().remove(setting_68FECE.invoke101);
                                        }
                                        catch (class_151 class_1513) {
                                            throw NullSettingImpl.c(class_1513);
                                        }
                                    }
                                    setting_68FECE2 = setting_68FECE;
                                }
                                try {
                                    long unused0 = 0x54056C021D414BF4L ^ l;
                                    setting_68FECE2.invoke101 = new BooleanSetting(RusherhackImpl31.p("<enc:5c96d290>"), bl7);
                                    bl6 = bl2;
                                    if (nArray != null) break block14;
                                    if (!bl6) break block15;
                                }
                                catch (class_151 class_1514) {
                                    throw NullSettingImpl.c(class_1514);
                                }
                                long unused1 = 0x7552D0D9330CBE16L ^ l;
                                BooleanSetting booleanSetting = new BooleanSetting("Self", (2 & 5) != 0);
                                Setting[] settingArray = new Setting[3 & 5];
                                settingArray[5 >> 3] = booleanSetting;
                                NullSettingImpl.d("d", (Object)setting_68FECE.invoke101, (Object)settingArray, (long)1998349633073914229L, (long)l);
                                setting_68FECE.field238 = booleanSetting;
                            }
                            bl6 = bl3;
                        }
                        try {
                            if (nArray != null) break block16;
                            if (!bl6) break block17;
                        }
                        catch (class_151 class_1515) {
                            throw NullSettingImpl.c(class_1515);
                        }
                        long unused2 = 0x235B87654EC11781L ^ l;
                        BooleanSetting booleanSetting = new BooleanSetting(RusherhackImpl31.p("<enc:35853c37>"), 5 >> 2);
                        Setting[] settingArray = new Setting[3 & 5];
                        settingArray[3 ^ 3] = booleanSetting;
                        NullSettingImpl.d("d", (Object)setting_68FECE.invoke101, (Object)settingArray, (long)1998349633073914229L, (long)l);
                        setting_68FECE.field150 = booleanSetting;
                    }
                    bl6 = bl4;
                }
                try {
                    if (nArray != null) break block18;
                    if (!bl6) break block19;
                }
                catch (class_151 class_1516) {
                    throw NullSettingImpl.c(class_1516);
                }
                long unused3 = 0x68DC4EF772865894L ^ l;
                BooleanSetting booleanSetting = new BooleanSetting("PrioritizeEnemies", (2 ^ 3) != 0);
                long unused4 = 0x7CF59629832B1ADL ^ l;
                BooleanSetting booleanSetting2 = new BooleanSetting(RusherhackImpl31.p("<enc:20865ff2>"), 5 >> 3);
                Setting[] settingArray = new Setting[3 >> 1];
                settingArray[5 >> 3] = booleanSetting;
                NullSettingImpl.d("d", (Object)setting_68FECE.invoke101, (Object)settingArray, (long)1998349633073914229L, (long)l);
                setting_68FECE.field491 = booleanSetting;
                Setting[] settingArray2 = new Setting[4 ^ 5];
                settingArray2[2 & 5] = booleanSetting2;
                NullSettingImpl.d("d", (Object)setting_68FECE.field491, (Object)settingArray2, (long)1998349633073914229L, (long)l);
                setting_68FECE.string73 = booleanSetting2;
            }
            bl6 = bl5;
        }
        if (bl6) {
            long unused5 = 0x612E7E0875F29374L ^ l;
            BooleanSetting booleanSetting = new BooleanSetting("IgnoreCreative", 3 >> 1);
            Setting[] settingArray = new Setting[3 >> 1];
            settingArray[5 >> 3] = booleanSetting;
            NullSettingImpl.d("d", (Object)setting_68FECE.invoke101, (Object)settingArray, (long)1998349633073914229L, (long)l);
            setting_68FECE.method46 = booleanSetting;
        }
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[5 >> 3] = setting_68FECE.invoke101;
        NullSettingImpl.d("d", (Object)setting_68FECE, (Object)settingArray, (long)1998349633073914229L, (long)l);
        return setting_68FECE;
    }

    public static void field244(int[] nArray) {
        field317 = nArray;
    }

    public static int[] field339() {
        return field317;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }

    private static String c(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x22E9;
        if (j[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])k.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/NullSettingImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = i[n2].getBytes("ISO-8859-1");
            NullSettingImpl.j[n2] = NullSettingImpl.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return j[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NullSettingImpl.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/NullSettingImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (o[n3] != null) {
            return n3;
        }
        Object object = NullSettingImpl.n[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 16;
            case 1 -> 54;
            case 2 -> 36;
            case 3 -> 28;
            case 4 -> 44;
            case 5 -> 41;
            case 6 -> 7;
            case 7 -> 52;
            case 8 -> 40;
            case 9 -> 46;
            case 10 -> 32;
            case 11 -> 26;
            case 12 -> 30;
            case 13 -> 62;
            case 14 -> 24;
            case 15 -> 50;
            case 16 -> 20;
            case 17 -> 14;
            case 18 -> 22;
            case 19 -> 19;
            case 20 -> 15;
            case 21 -> 25;
            case 22 -> 11;
            case 23 -> 53;
            case 24 -> 34;
            case 25 -> 48;
            case 26 -> 47;
            case 27 -> 0;
            case 28 -> 5;
            case 29 -> 8;
            case 30 -> 13;
            case 31 -> 59;
            case 32 -> 38;
            case 33 -> 63;
            case 34 -> 6;
            case 35 -> 55;
            case 36 -> 49;
            case 37 -> 27;
            case 38 -> 42;
            case 39 -> 56;
            case 40 -> 39;
            case 41 -> 23;
            case 42 -> 61;
            case 43 -> 2;
            case 44 -> 60;
            case 45 -> 9;
            case 46 -> 43;
            case 47 -> 12;
            case 48 -> 1;
            case 49 -> 35;
            case 50 -> 45;
            case 51 -> 57;
            case 52 -> 3;
            case 53 -> 33;
            case 54 -> 31;
            case 55 -> 18;
            case 56 -> 58;
            case 57 -> 51;
            case 58 -> 21;
            case 59 -> 17;
            case 60 -> 37;
            case 61 -> 10;
            case 62 -> 29;
            default -> 4;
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
        NullSettingImpl.o[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = n;
        n[0] = "+kVy~G7qT%dS'r\u001f4c@!7B2xF-wVy_W0mX9k";
        objectArray[1] = "|;.eb\u0017U\u00022\u007f`KO\u0016\"|+ZH\u0005$9v\\S\u0003(yb\u0017t\u00125clW@L";
        objectArray[2] = Void.TYPE;
        NullSettingImpl.o[2] = "java/lang/Void";
        objectArray[3] = "\u0005<\u0014 #l\u0019&\u0016|9x\t%]m=p\u000f \u0007 8t\u001a\"]\u0386";
        objectArray[4] = ";uM\u00075?0z\\HH'#}U\u0001";
        objectArray[5] = "Y4\u0001gGlG<\u001b(%p@!";
        objectArray[6] = "^+j6nAU${y\u0002B[&y6.";
        objectArray[7] = Boolean.TYPE;
        NullSettingImpl.o[7] = "java/lang/Boolean";
        objectArray[8] = "Rp=>\n\u0019Nj?b\u0010\r^its\u0014\u0005Xl.>\u0011\u0001Mnt\u0217";
        objectArray[9] = "0\t";
        objectArray[10] = "\u0010D\u000e\u0015DE\u0010D\u0019IHJ\n\u000f\u0019WH_\r~K\u000e\u0018";
        objectArray[11] = "Ed$\ru\u001fY~&Qo\u000bI}m@h\u0018O80Fs\u001eCx$\rE\u0005Ez&Bi9Ob7Ji\r";
        objectArray[12] = "8Eb=~\u001a3Jsr\u001f\u00148Aw(";
        objectArray[13] = "u0\u001aZ'<k8\u0000\u0015o<q2\u0018Rf'1\u0013\u0003Te,~??Ny9s8\tI";
        objectArray[14] = "#\u0001S\\rO(\u000eB\u0013\u000eV'\u000eD_0F";
        objectArray[15] = "ROS0Q\nNUQlK\u001e^V\u001a}O\u0016XS@0B\u000fT\u0013Aw\r\bTSPqTQ^RZjF\u0007I\u0013wqM\u000bXE@_@\u000bTRZ";
        objectArray[16] = "W:9!C>I2#n$?X).4\u00029";
        objectArray[17] = "\u001dk";
        objectArray[18] = "<\u000b\u0010]^Q \u0011\u0012\u0001DE0\u0012Y\u0010@M6\u0017\u0003]\u028a";
        objectArray[19] = "\u000f\u0010\u001e^\u001d8\u000f\u0010\t\u0002\u00117\u0015[\t\u001c\u0011\"\u0012*]DF";
        objectArray[20] = "C]X<W&C]O`[)Y\u0016O~[<^g\u001d \u0003x";
        objectArray[21] = "\u0006G\u001b`H\u000b\u001a]\u0019<R\u001f\n^R-V\u0017\f[\b`[\u000e\u0000\u001b.;I\u0016\fG4/Y\u0015(e5";
        objectArray[22] = "23_\nGp.)]V]d>*\u0016GYl8/L\nTu4oK]Fq8,\u0016a[q45QAF";
        objectArray[23] = "5\f^^\u001a\u001e5\fI\u0002\u0016\u0011/GI\u001c\u0016\u0004(6\u0019AG";
        objectArray[24] = "g!w\r@\u0014{;uQZ\u0000k8>@^\bm=d\rS\u0011a}cZA\u0015m>>j`\u0004d2dJ]\u000fE2~BU\u0004z";
        objectArray[25] = "4\u0019\u0013~484\u0019\u0004\"87.R\u0004<8\")#Vcih";
        objectArray[26] = "B!\u0010:?\u0007B!\u0007f3\bXj\u0007x3\u001d_\u001bU'`_";
        objectArray[27] = "+T/{:8+T8'671\u001f896\"6njcbf";
        objectArray[28] = "\u0013`\u0001!*J\u0013`\u0016}&E\t+\u0016c&P\u000eZG:q\u0012";
        objectArray[29] = "lw?e\u001frlw(9\u0013}v<('\u0013hqM}{@.";
        objectArray[30] = "0G_m}|0GH1qs*\fH/qf-}\u001as%-m";
        objectArray[31] = "@\u0019x^\u0006m@\u0019o\u0002\nbZRo\u001c\nw]#=DR2";
        objectArray[32] = "X^x1\u0000lDDzm\u001axTG1|\u001epRBk1\u0013i^\u0002Xs\u001d{V@l";
        objectArray[33] = "/p$\u001987z&oVQ\u0129D+%_8r:}(\u0001:\n";
        objectArray[34] = "R\u0006\u0002rY`W[\u001f\u001d_kWl\u0006wmjGK\u001a{Y|;\u000eE~K=C\t\u0006`F\u0007\u0002H\u0000{J}\\^Cb6";
        objectArray[35] = "L#\rOgYKuJ\n\u0003BM3\u0017\u0010op\u001d\u007fJK\u0003JK0I\rf\u001dJ2Nw";
        objectArray[36] = "\u001e#T\u0007\"=\u001a \\\f@.$'\u0019\u0018|/IvX\u001f.V\u001f!]]9;N`Z\u000f@";
        objectArray[37] = "3|RfTW6!O\tT]&\u0013BmF]Z}NcT\f<<\u0012cV0";
        objectArray[38] = "`WY\u001e\u001f2<FS\u0010}\u0136]\u001aX\u0018\u0014-#LUF\u0016U`WY\u001e\u001f2<FS\u0010}";
        objectArray[39] = "w\u0001:\u0013_N+\u00100\u001d=\u01c6J@1AF[/N1V\u0002)w\u0001:\u0013_N+\u00100\u001d=";
        objectArray[40] = "JeHlU\u0001\u0016tBb7\u01e7w%Gh\u000f\\\u0006l\u001a/Q";
        objectArray[41] = "6da\"\u0017#juk,u\u0080\u000b$n&M~zm3a\u0013";
        objectArray[42] = "Y\u0018`uji[AmwWhLnq1+s^LY+=\tZCcr-l\rBauW4\u0007\u0010u4)b\nNwL";
        objectArray[43] = "\u0013gk>NiN\u007f4mprHjio\u0019~qdi\u007f\u001d\u0018\u0012=5k\bfD0kip";
        objectArray[44] = "7\u000bG\u001c\tC1P\u0017\u0011t\u001cp\u0003\fD\b\u001avn\u001c\u0012\u0019\u00075T\u001a_O\u001f\f";
        objectArray[45] = "Sy:0\u0006ZP%)9cT_>7>\u000ff\f{g`c\f\u0002z>!\u001dZ\u000f$<Y";
        objectArray[46] = "n\u0017\u0007=Y;2\u0006\r3;\u04abSZ\u0006;R$-\f\u000beP\\n\u0017\u0007=Y;2\u0006\r3;";
        objectArray[47] = "\u001a^I\\Ka\u001f\u0003T3\u01c0\u0006N_\bZ\\x\u0018RVX$?\f\u0014VO^a\u001aWO3";
        objectArray[48] = "sUDTO>.CQ@4;|@\\UX\t/\f\f\r\u0004^,\f\u0004[L z\u0001ZY4";
        objectArray[49] = "MDV\u0013~\u0015\u0011U\\\u001d\u001c\u0170p\u0004Y\u0017$H\u0001M\u0004Pz";
        objectArray[50] = "~\u001c\u000e\u000ea\u0004{A\u0013a\u050fc*\u001dO\bv\u001d|\u0010\u0011\n\u000e";
        objectArray[51] = "\u001ehA 4(ByK.V\u04f1#%@&?7]sMx=O\u001ehA 4(ByK.V";
        objectArray[52] = "\n&\u0003\u0001\r\u0014V7\t\u000fo\u013f7kB\u000eQ\u0011P7S\u0004_s";
        objectArray[53] = "+_SW\u000b\u001awNYYi\u04d1\u0016\u001f\\SQGgV\u0001\u0014\u000f";
        objectArray[54] = "=39vQ\u001b3<:s4N3-:*X|`o`}\u000b+:>((\u000e\u001ankep4";
        objectArray[55] = "(Bt'P[-\u001fiHPQ=(p\"dQ=\u000fl.PGAHhy\u000eA\u007fN3)\u0003<";
        objectArray[56] = ")|64[Tum<:9\u0473\u0014<90\u0001\teudw_";
        objectArray[57] = "17J.l*m&@ \u000e\u021f\fzK(g5r,FveM";
        objectArray[58] = ".[\r\u0006P\b+\u0006\u0010i\u03e4ozZL\u0000G\u0011,W\u0012\u0002?";
        objectArray[59] = "rRZ\u001e7w/J\u0005M\tx'\\AONhN\u0005\f\u001a`~0S\u0001Db\u0006rRZ\u001e7w/J\u0005M\t";
        objectArray[60] = "E\u0015nK \u0017I[~Y@K,\\:P|\u001eA\r{W.g\u0017Z~\u00159\nF\u001byG@";
        objectArray[61] = "\u001165\u0017(*F77\u0010R*\u0011!*N>\u0018Amr\u0014RrLe#Q,$A;!)";
        objectArray[62] = "\"\u0013q\f90~\u0002{\u0002[\u01ba\u001fS~\bcmn\u001a#O=";
        objectArray[63] = "o\u0015Y\u0004\u000ePjHDk\u0006QMDI\r\u000eZ\u0006M\u001bR\u0019Q{\u001e\u0010\t\u001c7o\u0015Y\u0004\u000ePjHDk";
        objectArray[64] = "\u0010TKnq\u001f\u0016\u000f\u001bc\f[FT\u001d!a!\u001bT\u001000GZ\b\u00102\f\u001c\u001b\t\u0013'rJ\u0016W\u0011_";
        objectArray[65] = "\tv%\u0002\u0012bUg/\fp\u057946*\u0006H?E\u007fwA\u0016";
        objectArray[66] = "\bm\u0017W)?T|\u001dYK\u02715-\u0018SsbDdE\u0014-";
        objectArray[67] = "+W\u0004\u000bY3\"\u0011T\u0017%?$Q4\u0015_1/BoR\u0018)uT\u0002\u0003Y.'-";
        objectArray[68] = "G|Mf&N\u001bmGhD\u0456z<Bb|\u0013\u000bu\u001f%\"";
        objectArray[69] = "d'\u000b)\u0007886U8=.o*W)\\.rVXeAz46Z<Lx\t";
        objectArray[70] = "i\u000f>Ml\u00075\u001e4C\u000e\u0243T\u0014e\u00146\\7\u001d`\u0001?`m\u0000t\u0015r\u001a3\u00167\f\u000e";
        objectArray[71] = "l}|LdS;+\u007fL\u001d]b/ KJ\n<xx'q_yz Yv\t>?";
        objectArray[72] = "M[\u001e\u001a\r5\u0011J\u0014\u0014o\u032dp@ECWn\u0013I@V^R";
        objectArray[73] = "Uo2Z\u0007I\t~8Te\u0398hv8]\u001dH\u0015%3\u0006\u0018.Uo2Z\u0007I\t~8Te";
        objectArray[74] = ".*A\u0005:$,sL\u0007\u0007%;BG[e)+f\\Xj\t&f\\@vD-qB\u0002}!zp@\u0005\u0007yp\"TDy/}|V<";
        objectArray[75] = "\u00159\b$.j\u0017`\u0005&\u0013k\u0000I\u0013fok\u001fd1zy\n\u0016b\u000b#ioAc\t$\u00137K1\u001demaFo\u001f\u001d";
        objectArray[76] = "B\u0019\u0015.\u0013h\u0015\u0018\u0017)i`V\u000f\u0003t\u0012\r\u001f\u0017\u0000\u007fUk^K\u0000}i0\u001fJ\u0003h\u0017f\u0012\u0014\u0001\u0010";
        objectArray[77] = "Z\u001cdx\u0000=\\Q2`9a]Su\u0002\tbZL5dH>ZN\t";
        objectArray[78] = "\u0004{gp-9\u0004xb%\u0014h\u0010Ok,qxk908(p\u0006hq?z\tV25(lw\u0000?k*\u0014";
        objectArray[79] = "]:M~D}\u0001+Gp&q`uC)\u0016f\u0019,A\"_\u001a_u\u0015pZc\u0006w\u001e9&";
        objectArray[80] = "jA\u001e\u00109Hh\u0018\u0013\u0012\u0004I\u007f)\u000bR\u007fIz\u001c'Nn(i\u001a\u001d\u0017~M>\u001b\u001f\u0010\u0004\u00154I\u000bQzC9\u0017\t)";
        objectArray[81] = "\u001b7VGzX\u001d3\b]\u0015A\u0016)\r]ysAdP\u0002)$FeUSmZ\u0010h\u000bQ\u0015";
        objectArray[82] = "0rM[{TlcGU\u0019\u028e\r?L]pKsiA\u0003r30rM[{TlcGU\u0019";
        objectArray[83] = "r(J\u0012\u0016[.9@\u001ct\u0542OhE\u0016L\u0006>!\u0018Q\u0012";
        objectArray[84] = "}\u001e{w\u0003'*\u001fypy'}\td.\u0015\u0015)K5pEB-E< \u0001<{Hb\"y";
        objectArray[85] = "LT\u0001\u007fx8I\t\u001c\u0010v$e\u0004\u0014|z9%XH(~'[\u000eEv|_";
        objectArray[86] = "\u0015SYK]\u001eHEL_&\u001b\u001aFAJJ)J\u0006\u001e\u0012&\u001c\rQCQE\u0015K\u0001_-";
        objectArray[87] = "\u0017EH$\u0019\u0005\u0011\b\u001e< _\u0014\u0001c3PC}G\u0015fIG\u0003\u0011\u00188K?";
        objectArray[88] = "tNoV\bp(_eXj\u0257I\u000e`RR-8G=\u0015\f";
        objectArray[89] = "S~v\u000b{\u0011V#kd{\u001bF\u0006k\u0000O\u000bP\u0014b\u0018h\u0017\\ td/\u0013\u000b~rZ)H[s\u000f";
        objectArray[90] = "\u000fh496\u0010Sy>7T\u02ee2%5?=\u000fLs8a?w\u000fh496\u0010Sy>7T";
        objectArray[91] = "n\u0011I\u001e9H2\u0000C\u0010[\u0451S\\H\u00182W-\nEF0/n\u0011I\u001e9H2\u0000C\u0010[";
        objectArray[92] = "t\u001b\u0011C\"5(\n\u001bM@\u0482IV\u0010E)*7\u0000\u001d\u001b+Rt\u001b\u0011C\"5(\n\u001bM@";
        objectArray[93] = "N'\r'e\u0010\u00126\u0007)\u0007\u012asj\f!n\u000f\r<\u0001\u007flwN'\r'e\u0010\u00126\u0007)\u0007";
        objectArray[94] = "@%\u0018+\u0019_Ex\u0005D\rUUJ\b \u000bU)$\u0004.\u0019\u0004OeX.\u001b8\u0010k\u001a\"\nBN}Y;v";
        objectArray[95] = "nz\u000677;2k\f9U\u021aS:\t3mf\"sTt3";
        objectArray[96] = "?^r\u0001=lcO,\u0010\u0007x?S\u0015\u0010c~.N(\u001bB~4F \u0010}\u0017=V%L>'=U \u0019\u0007";
        objectArray[97] = "JA\u0000%\u0013]\u0016P\n+q\u03eaw\u0001\u000f!I\u0000\u0006HRf\u0017";
        objectArray[98] = "79?WW4k(5Y5\u0433\ny0S\ri{0m\u0014S";
        objectArray[99] = "\u001a\b\u001es`OBT\u001e=\f\u001a\u0012INj`(A\n\u00142\fBO\rGur\u0014BSE\r";
        objectArray[100] = "kR\u0002iT$i\u000b\u000fki%~<\u00130\b/a\u000f36\u0015%y\u0013~=\u0002;;\u0018\u001bj\u00039<bC`Q-}\u001c\u0015m\u000f/\u0005";
        objectArray[101] = ":_\u0015;,^fN\u001f5N\u04b1\u0007\u001f\u001a?v\u0003vVGx(";
        objectArray[102] = "\u0017pUX\u0018\u001fKa_Vz\u03bc*=T^\u0013\u0000TkY\u0000\u0011x\u00170\\\u000f\u0002\u0006A=\u0002\rzE\u001a8\r\u001e\u0004\u0013\u0017f\u000ffGH\u0012i\u001c\u0018\u0011ELkd[J@Cx\u001a\rG\u001eA\u0000Y\u0016KFHg\u0005\u0007AH*";
        objectArray[103] = "6NyP\u000erj_s^l\u02fc\u000b\u000evTT/zG+\u0013\n";
        objectArray[104] = "z\r^\u0010  &\u001cT\u001eB\u0084G@_\u0016+?9\u0016RH)";
        objectArray[105] = "c\u000b\tVSNc\b\f\u0003j\u001fw<\u0019\u0006\u0007\u0018`rXZ\u0013Bu\u001f\t\u001b\u0014\u0010\fOS_\u0003\u0006r\u0019^\u0001\u0001~";
        objectArray[106] = "\u0013`\u007fN\rC\u0004 |\u001c1_\u001d\u001dn\u0018\tQ\u000f}9N\nQ";
        Object[] objectArray2 = objectArray;
        objectArray[107] = "y\u0001\u0014IL\n%\u0010\u001eG.\u0389DL\u0015OG\u0015:\u001a\u0018\u0011EmyA\u001d\u001eV\u0013/LC\u001c.P4@\u001b\u0015I\f%J\u0015w";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NullSettingImpl.m(l, l2);
            object = NullSettingImpl.n[n];
            try {
                if (!(object instanceof String)) break block2;
                NullSettingImpl.n[n] = clazz = Class.forName(o[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = NullSettingImpl.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NullSettingImpl.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = NullSettingImpl.m(l, l2);
        Object object = NullSettingImpl.n[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = NullSettingImpl.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NullSettingImpl.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NullSettingImpl.g(clazz3, string2, clazz2)) != null) {
                    NullSettingImpl.n[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NullSettingImpl.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NullSettingImpl.n[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NullSettingImpl.n(875441187717674L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = NullSettingImpl.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NullSettingImpl.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = NullSettingImpl.m(l, l2);
        Object object = NullSettingImpl.n[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = o[n];
                int n3 = string2.indexOf(8);
                clazz3 = NullSettingImpl.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NullSettingImpl.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NullSettingImpl.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        NullSettingImpl.n[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NullSettingImpl.n(875441187717674L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NullSettingImpl.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NullSettingImpl.n[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NullSettingImpl.n(875441187717674L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fb' || c == '\u00c5' || c == '\u00dd' || c == '\u00d6') {
                field = NullSettingImpl.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NullSettingImpl.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NullSettingImpl.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/NullSettingImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NullSettingImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NullSettingImpl.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

