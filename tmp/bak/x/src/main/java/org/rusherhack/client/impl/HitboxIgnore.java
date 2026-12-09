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
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.RusherhackImpl2;
import org.rusherhack.client.impl.JsonConfigurationImpl;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.Rusherhack$131;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Entities;
import org.rusherhack.client.impl.events.game.EventImpl3;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class HitboxIgnore
extends ToggleableModule {
    private final BooleanSetting field280;
    private final BlockListSetting field272;
    private final BooleanSetting field447;
    private final BooleanSetting invoke77;
    private final BooleanSetting string131;
    private final BooleanSetting method6;
    private final BooleanSetting field299;
    private final BooleanSetting string109;
    private final BooleanSetting string120;
    private final BooleanSetting field360;
    public static HitboxIgnore field38;
    private final BooleanSetting field320;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    private boolean field296(class_1297 object) {
        Object object2;
        block63: {
            block64: {
                int n;
                long l;
                block61: {
                    block62: {
                        block59: {
                            block60: {
                                block57: {
                                    block58: {
                                        block55: {
                                            block56: {
                                                block49: {
                                                    block50: {
                                                        Object object3;
                                                        block53: {
                                                            block54: {
                                                                boolean bl;
                                                                block51: {
                                                                    l = a ^ 0x5B7012F4C290L;
                                                                    n = RusherhackImpl33.field192();
                                                                    HitboxIgnore module_0CA42A = object4;
                                                                    Object object4 = object;
                                                                    object = module_0CA42A;
                                                                    try {
                                                                        block52: {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        object2 = object4 instanceof class_1657;
                                                                                                        if (n != 0) break block49;
                                                                                                        if (object2) {
                                                                                                        }
                                                                                                        break block50;
                                                                                                    }
                                                                                                    catch (class_151 class_1512) {
                                                                                                        throw HitboxIgnore.a(class_1512);
                                                                                                    }
                                                                                                    object2 = (Boolean)((HitboxIgnore)object).field299.getValue();
                                                                                                    if (n != 0) break block49;
                                                                                                }
                                                                                                catch (class_151 class_1513) {
                                                                                                    throw HitboxIgnore.a(class_1513);
                                                                                                }
                                                                                                if (object2) {
                                                                                                }
                                                                                                break block50;
                                                                                            }
                                                                                            catch (class_151 class_1514) {
                                                                                                throw HitboxIgnore.a(class_1514);
                                                                                            }
                                                                                            bl = (Boolean)((HitboxIgnore)object).field320.getValue();
                                                                                            if (n != 0) break block51;
                                                                                        }
                                                                                        catch (class_151 class_1515) {
                                                                                            throw HitboxIgnore.a(class_1515);
                                                                                        }
                                                                                        if (bl) {
                                                                                        }
                                                                                        break block52;
                                                                                    }
                                                                                    catch (class_151 class_1516) {
                                                                                        throw HitboxIgnore.a(class_1516);
                                                                                    }
                                                                                    object3 = HitboxIgnore.d("\u00c6", (Object)HitboxIgnore.d("\u00c6", (Object)field479.field381, (long)7791773528905893600L, (long)l), (Object)object4, (long)7793178356336944946L, (long)l);
                                                                                    if (n != 0) break block53;
                                                                                }
                                                                                catch (class_151 class_1517) {
                                                                                    throw HitboxIgnore.a(class_1517);
                                                                                }
                                                                                if (object3 == false) break block54;
                                                                            }
                                                                            catch (class_151 class_1518) {
                                                                                throw HitboxIgnore.a(class_1518);
                                                                            }
                                                                        }
                                                                        bl = true;
                                                                    }
                                                                    catch (class_151 class_1519) {
                                                                        throw HitboxIgnore.a(class_1519);
                                                                    }
                                                                }
                                                                return bl;
                                                            }
                                                            object3 = false;
                                                        }
                                                        return (boolean)object3;
                                                    }
                                                    object2 = object4 instanceof class_1511;
                                                }
                                                try {
                                                    try {
                                                        if (n != 0) break block55;
                                                        if (object2) {
                                                        }
                                                        break block56;
                                                    }
                                                    catch (class_151 class_15110) {
                                                        throw HitboxIgnore.a(class_15110);
                                                    }
                                                    return (Boolean)((HitboxIgnore)object).invoke77.getValue();
                                                }
                                                catch (class_151 class_15111) {
                                                    throw HitboxIgnore.a(class_15111);
                                                }
                                            }
                                            object2 = HitboxIgnore.d("\u00c6", (Object)Entities.string129, (Object)object4, (long)7794830977877070131L, (long)l);
                                        }
                                        try {
                                            try {
                                                if (n != 0) break block57;
                                                if (object2) {
                                                }
                                                break block58;
                                            }
                                            catch (class_151 class_15112) {
                                                throw HitboxIgnore.a(class_15112);
                                            }
                                            return (Boolean)((HitboxIgnore)object).method6.getValue();
                                        }
                                        catch (class_151 class_15113) {
                                            throw HitboxIgnore.a(class_15113);
                                        }
                                    }
                                    object2 = HitboxIgnore.d("\u00c6", (Object)Entities.string129, (Object)object4, (long)7793992879032010286L, (long)l);
                                }
                                try {
                                    try {
                                        if (n != 0) break block59;
                                        if (object2) {
                                        }
                                        break block60;
                                    }
                                    catch (class_151 class_15114) {
                                        throw HitboxIgnore.a(class_15114);
                                    }
                                    return (Boolean)((HitboxIgnore)object).string109.getValue();
                                }
                                catch (class_151 class_15115) {
                                    throw HitboxIgnore.a(class_15115);
                                }
                            }
                            object2 = HitboxIgnore.d("\u00c6", (Object)Entities.string129, (Object)object4, (long)7791677934749798796L, (long)l);
                        }
                        try {
                            try {
                                if (n != 0) break block61;
                                if (object2) {
                                }
                                break block62;
                            }
                            catch (class_151 class_15116) {
                                throw HitboxIgnore.a(class_15116);
                            }
                            return (Boolean)((HitboxIgnore)object).string131.getValue();
                        }
                        catch (class_151 class_15117) {
                            throw HitboxIgnore.a(class_15117);
                        }
                    }
                    object2 = (Boolean)((HitboxIgnore)object).field447.getValue();
                }
                try {
                    try {
                        try {
                            try {
                                if (n != 0) break block63;
                                if (object2) {
                                }
                                break block64;
                            }
                            catch (class_151 class_15118) {
                                throw HitboxIgnore.a(class_15118);
                            }
                            object2 = HitboxIgnore.d("\u00c6", (Object)Entities.string129, (Object)object4, (long)7793901325710971785L, (long)l);
                            if (n != 0) break block63;
                        }
                        catch (class_151 class_15119) {
                            throw HitboxIgnore.a(class_15119);
                        }
                        if (object2) {
                        }
                        break block64;
                    }
                    catch (class_151 class_15120) {
                        throw HitboxIgnore.a(class_15120);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_15121) {
                    throw HitboxIgnore.a(class_15121);
                }
            }
            object2 = false;
        }
        return object2;
    }

    @Subscribe
    private void X(EventImpl3 c_2A19AA) {
        block54: {
            class_239 class_2393;
            HitboxIgnore module_0CA42A;
            block53: {
                int n;
                block52: {
                    class_239.class_240 class_2402;
                    class_239.class_240 class_2403;
                    block49: {
                        block51: {
                            block50: {
                                float f;
                                block48: {
                                    boolean bl;
                                    block47: {
                                        block45: {
                                            block46: {
                                                class_746 class_7462;
                                                block43: {
                                                    block44: {
                                                        block42: {
                                                            long l = a ^ 0xE156B48E354L;
                                                            module_0CA42A = class_2395;
                                                            f = c_2A19AA.field448();
                                                            n = RusherhackImpl33.field192();
                                                            class_239 class_2395 = Globals.mc.field_1765;
                                                            try {
                                                                try {
                                                                    if (class_2395 == null) break block42;
                                                                    class_7462 = Globals.mc.field_1724;
                                                                    if (n != 0) break block43;
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw HitboxIgnore.a(class_1512);
                                                                }
                                                                if (class_7462 != null) break block44;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw HitboxIgnore.a(class_1513);
                                                            }
                                                        }
                                                        return;
                                                    }
                                                    class_7462 = module_0CA42A.field280.getValue();
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            bl = (Boolean)((Object)class_7462);
                                                            if (n != 0) break block45;
                                                            if (bl) {
                                                            }
                                                            break block46;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw HitboxIgnore.a(class_1514);
                                                        }
                                                        bl = ItemUtils.isPickaxe(Globals.mc.field_1724.method_6047());
                                                        if (n != 0) break block45;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw HitboxIgnore.a(class_1515);
                                                    }
                                                    if (bl) break block46;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw HitboxIgnore.a(class_1516);
                                                }
                                                return;
                                            }
                                            bl = (Boolean)module_0CA42A.field360.getValue();
                                        }
                                        try {
                                            try {
                                                if (n != 0) break block47;
                                                if (bl) {
                                                }
                                                break block48;
                                            }
                                            catch (class_151 class_1517) {
                                                throw HitboxIgnore.a(class_1517);
                                            }
                                            bl = Globals.mc.field_1690.field_1904.method_1434();
                                        }
                                        catch (class_151 class_1518) {
                                            throw HitboxIgnore.a(class_1518);
                                        }
                                    }
                                    if (bl) {
                                        return;
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            class_2403 = class_2395.method_17783();
                                            class_2402 = class_239.class_240.field_1331;
                                            if (n != 0) break block49;
                                            if (class_2403 != class_2402) break block50;
                                        }
                                        catch (class_151 class_1519) {
                                            throw HitboxIgnore.a(class_1519);
                                        }
                                        class_2393 = class_2395;
                                        if (n != 0) break block51;
                                    }
                                    catch (class_151 class_15110) {
                                        throw HitboxIgnore.a(class_15110);
                                    }
                                    if (!(class_2393 instanceof class_3966)) break block50;
                                }
                                catch (class_151 class_15111) {
                                    throw HitboxIgnore.a(class_15111);
                                }
                                class_3966 class_39662 = (class_3966)class_2395;
                                try {
                                    if (!((Boolean)module_0CA42A.string120.getValue()).booleanValue()) {
                                        return;
                                    }
                                }
                                catch (class_151 class_15112) {
                                    throw HitboxIgnore.a(class_15112);
                                }
                                class_1297 class_12972 = class_39662.method_17782();
                                try {
                                    if (!module_0CA42A.field296(class_12972)) {
                                        return;
                                    }
                                }
                                catch (class_151 class_15113) {
                                    throw HitboxIgnore.a(class_15113);
                                }
                                double d = PlayerUtils.getBlockReach();
                                Globals.mc.field_1765 = Globals.mc.method_1560().method_5745(d, f, (2 & 5) != 0);
                                return;
                            }
                            class_2393 = class_2395;
                        }
                        try {
                            if (n != 0) break block52;
                            class_2403 = class_2393.method_17783();
                            class_2402 = class_239.class_240.field_1332;
                        }
                        catch (class_151 class_15114) {
                            throw HitboxIgnore.a(class_15114);
                        }
                    }
                    if (class_2403 != class_2402) break block54;
                    class_2393 = class_2395;
                }
                try {
                    try {
                        if (n != 0) break block53;
                        if (!(class_2393 instanceof class_3965)) break block54;
                    }
                    catch (class_151 class_15115) {
                        throw HitboxIgnore.a(class_15115);
                    }
                    class_2393 = class_2395;
                }
                catch (class_151 class_15116) {
                    throw HitboxIgnore.a(class_15116);
                }
            }
            class_3965 class_39652 = (class_3965)class_2393;
            try {
                if (!module_0CA42A.field272.isToggled()) {
                    return;
                }
            }
            catch (class_151 class_15117) {
                throw HitboxIgnore.a(class_15117);
            }
            class_2338 class_23382 = class_39652.method_17777();
            class_2680 class_26802 = Globals.mc.field_1687.method_8320(class_23382);
            try {
                if (module_0CA42A.field272.contains(class_26802.method_26204())) {
                    Globals.mc.field_1765 = null;
                }
            }
            catch (class_151 class_15118) {
                throw HitboxIgnore.a(class_15118);
            }
        }
    }

    public HitboxIgnore() {
        super("HitboxIgnore", "Ignore entity hitboxes when mining", ModuleCategory.MISC);
        block6: {
            long l = a ^ 0x7321D09B0C44L;
            HitboxIgnore module_0CA42A = object;
            long unused0 = 0x5A4B06940DDE2822L ^ l;
            long unused1 = 0x2659677413D5851CL ^ l;
            HitboxIgnore module_0CA42A2 = module_0CA42A;
            long unused2 = 0x6EBB71928279E8C2L ^ l;
            module_0CA42A.field280 = new BooleanSetting("PickaxeOnly", 5 >> 2);
            HitboxIgnore module_0CA42A3 = module_0CA42A;
            long unused3 = 0x1285F4FA3E1932FCL ^ l;
            module_0CA42A2.field360 = new BooleanSetting("RightClickCompatibility", (4 ^ 5) != 0);
            HitboxIgnore module_0CA42A4 = module_0CA42A;
            long unused4 = 0x146D2F7011D133E8L ^ l;
            module_0CA42A.string120 = new BooleanSetting("Entities", (4 ^ 5) != 0);
            HitboxIgnore module_0CA42A5 = module_0CA42A;
            long unused5 = 0x599F833A922D4E3BL ^ l;
            module_0CA42A.field299 = new BooleanSetting("Players", 5 >> 2);
            HitboxIgnore module_0CA42A6 = module_0CA42A;
            long unused6 = 0x20F08F81559F15A0L ^ l;
            module_0CA42A.field320 = new BooleanSetting("OnlyFriends", (3 ^ 3) != 0);
            HitboxIgnore module_0CA42A7 = module_0CA42A;
            long unused7 = 0x5DE212D8274F97AL ^ l;
            module_0CA42A.invoke77 = new BooleanSetting("Crystals", 3 >> 1);
            HitboxIgnore module_0CA42A8 = module_0CA42A;
            long unused8 = 0x40AFDF24FD5F91C8L ^ l;
            module_0CA42A.method6 = new BooleanSetting("Hostiles", (2 & 5) != 0);
            HitboxIgnore module_0CA42A9 = module_0CA42A;
            long unused9 = 0x736D87C9F071485CL ^ l;
            module_0CA42A.string131 = new BooleanSetting("Passives", (2 & 5) != 0);
            HitboxIgnore module_0CA42A10 = module_0CA42A;
            long unused10 = 0x6912302F1A89CFE5L ^ l;
            module_0CA42A.string109 = new BooleanSetting("Neutrals", 3 >> 2);
            HitboxIgnore module_0CA42A11 = module_0CA42A;
            long unused11 = 0x32F536F5BFA9271EL ^ l;
            module_0CA42A.field447 = new BooleanSetting("Vehicles", (3 ^ 3) != 0);
            HitboxIgnore module_0CA42A12 = module_0CA42A;
            long unused12 = 0x12DFFABD8CD82C2L ^ l;
            long unused13 = 0x224613AE0888A5EDL ^ l;
            module_0CA42A.field272 = new BlockListSetting("Blocks", "Configure the blocks for HitboxIgnore", 3 >> 1, new class_2248[3 >> 2]);
            int n = RusherhackImpl33.field192();
            field38 = module_0CA42A;
            String[] stringArray = new String[3 & 5];
            long unused14 = 0x7AE7437581F2BB93L ^ l;
            stringArray[3 >> 2] = "NoEntityMine";
            HitboxIgnore.d("\u00c6", (Object)field38, (Object)stringArray, (long)-6705630406531266453L, (long)l);
            module_0CA42A.field272.setToggled(3 >> 2);
            int n2 = n;
            if (n2 == 0) {
                long unused15 = 0x5B36F2BC338E992DL ^ l;
                long unused16 = 0x10230F09E01F0A63L ^ l;
                Object object = new RusherhackImpl2("hitboxignore", "blocks");
                if (((Configuration)object).getFile().exists()) {
                    INamed iNamed = object;
                    ((JsonConfiguration)iNamed).read((ISerializable)((Object)iNamed));
                    Object object2 = object = ((JsonConfigurationImpl)iNamed).field273().iterator();
                    while (true) {
                        if (!object2.hasNext()) break;
                        Rusherhack$131 c_BA9177 = (Rusherhack$131)object.next();
                        try {
                            if (n2 == 0) {
                                object2 = object;
                                module_0CA42A.field272.add(c_BA9177.field508());
                                continue;
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw HitboxIgnore.a(class_1512);
                        }
                    }
                }
                Setting[] settingArray = new Setting[2 ^ 3];
                settingArray[5 >> 3] = module_0CA42A.field320;
                HitboxIgnore.d("\u00c6", (Object)module_0CA42A.field299, (Object)settingArray, (long)-6709109136695763779L, (long)l);
                Setting[] settingArray2 = new Setting[(int)f];
                settingArray2[5 >> 3] = module_0CA42A.field299;
                settingArray2[2 ^ 3] = module_0CA42A.invoke77;
                settingArray2[2] = module_0CA42A.method6;
                settingArray2[3] = module_0CA42A.string131;
                settingArray2[4] = module_0CA42A.string109;
                settingArray2[5] = module_0CA42A.field447;
                HitboxIgnore.d("\u00c6", (Object)module_0CA42A.string120, (Object)settingArray2, (long)-6709109136695763779L, (long)l);
                Setting[] settingArray3 = new Setting[4];
                settingArray3[5 >> 3] = module_0CA42A.field280;
                settingArray3[2 ^ 3] = module_0CA42A.field360;
                settingArray3[2] = module_0CA42A.string120;
                settingArray3[3] = module_0CA42A.field272;
                HitboxIgnore.d("\u00c6", (Object)module_0CA42A, (Object)settingArray3, (long)-6701831690192583245L, (long)l);
            }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xB89;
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
                throw new RuntimeException("org/rusherhack/client/impl/HitboxIgnore", exception);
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
            HitboxIgnore.c[n2] = HitboxIgnore.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HitboxIgnore.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/HitboxIgnore" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 54;
            case 1 -> 34;
            case 2 -> 36;
            case 3 -> 46;
            case 4 -> 6;
            case 5 -> 12;
            case 6 -> 8;
            case 7 -> 27;
            case 8 -> 0;
            case 9 -> 29;
            case 10 -> 45;
            case 11 -> 4;
            case 12 -> 25;
            case 13 -> 52;
            case 14 -> 43;
            case 15 -> 17;
            case 16 -> 55;
            case 17 -> 38;
            case 18 -> 41;
            case 19 -> 26;
            case 20 -> 3;
            case 21 -> 15;
            case 22 -> 44;
            case 23 -> 20;
            case 24 -> 1;
            case 25 -> 35;
            case 26 -> 31;
            case 27 -> 32;
            case 28 -> 58;
            case 29 -> 56;
            case 30 -> 14;
            case 31 -> 49;
            case 32 -> 60;
            case 33 -> 28;
            case 34 -> 42;
            case 35 -> 21;
            case 36 -> 63;
            case 37 -> 22;
            case 38 -> 40;
            case 39 -> 53;
            case 40 -> 50;
            case 41 -> 9;
            case 42 -> 18;
            case 43 -> 51;
            case 44 -> 57;
            case 45 -> 47;
            case 46 -> 37;
            case 47 -> 33;
            case 48 -> 24;
            case 49 -> 39;
            case 50 -> 19;
            case 51 -> 5;
            case 52 -> 2;
            case 53 -> 59;
            case 54 -> 61;
            case 55 -> 7;
            case 56 -> 62;
            case 57 -> 10;
            case 58 -> 11;
            case 59 -> 23;
            case 60 -> 16;
            case 61 -> 13;
            case 62 -> 48;
            default -> 30;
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
        HitboxIgnore.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "\u0004Dr,9>\u0004Dep51\u001e\u000fen5$\u0019~5;ba";
        objectArray[1] = "\u0000\bXD$\u0006\u0000\bO\u0018(\t\u001aCO\u0006(\u001c\u001d2\u001dXpX";
        objectArray[2] = "^n|g7!Bt~;-5Rw5*)=Trog$$X2n=,8B2R= 9dhr%6";
        objectArray[3] = "\u001eQO:\u001a\u0003\u001eQXf\u0016\f\u0004\u001aXx\u0016\u0019\u0003k\n#NS";
        objectArray[4] = Boolean.TYPE;
        HitboxIgnore.i[4] = "java/lang/Boolean";
        objectArray[5] = "Yl\u0000\u0016V\u0016Yl\u0017JZ\u0019C'\u0017TZ\fDVG\t\u000b";
        objectArray[6] = "\u0014\f\u0007\n\u0006\u000f\u0014\f\u0010V\n\u0000\u000eG\u0010H\n\u0015\t6D\u0010]";
        objectArray[7] = "\u0002Qv)+I\u001eKtu1]\u000eH?d6N\b\rbb-H\u0004Mv)\nY\u0019Wxi>";
        objectArray[8] = "M3y9B?F<hv#1M7l,";
        objectArray[9] = "T_9\"f[T_.~jTN\u0014.`jAIe\u007f:3\u0002";
        objectArray[10] = ".v\u0014\u001c/\u001e.v\u0003@#\u00114=\u0003^#\u00043LR\u0000vO";
        objectArray[11] = Double.TYPE;
        HitboxIgnore.i[11] = "java/lang/Double";
        objectArray[12] = Float.TYPE;
        HitboxIgnore.i[12] = "java/lang/Float";
        objectArray[13] = "JWQ1g\u001aJWFmk\u0015P\u001cFsk\u0000Wm\u0017,3";
        objectArray[14] = "9 ^\u0005\u001c\u0005%:\\Y\u0006\u001159\u0017H\u0002\u00193<M\u0005\u0007\u001d&>\u0017\u0357";
        objectArray[15] = Integer.TYPE;
        HitboxIgnore.i[15] = "java/lang/Integer";
        objectArray[16] = "5\u0015w+[.5\u0015`wW!/^`iW4(/56\u000e";
        objectArray[17] = "~\u001a\"Zt;u\u00153\u0015\u00188{\u00171Z4";
        objectArray[18] = "+\u001f\u000b\u0006\b\r7\u0005\tZ\u0012\u0019'\u0006BK\u0016\u0011!\u0003\u0018\u0006\u0013\u00154\u0001B\u024d";
        objectArray[19] = "t\\dt./hFf(4;xE-93(~\u0000p?(.r@dt\u001e5tBf;2\t~Zw32=";
        objectArray[20] = "Bs\u000fH0]^i\r\u0014*INjF\u0005-ZH/\u001b\u00036\\Do\u000fH\u000eA^u;\u00036\\Do\u000f";
        objectArray[21] = "\rG{p4\n\rGl,8\u0005\u0017\fl28\u0010\u0010}=mj[";
        objectArray[22] = "+E\n\u001c8\t+E\u001d@4\u00061\u000e\u001d^4\u00136\u007fL\u0001lD&L\u001fA&?w\u0014N";
        objectArray[23] = "lzTt;VlzC(7Yv1C67Lq@\u0013jb";
        objectArray[24] = "t )\u0012kfh:+Nqrx9`_uz~<:\u0012xcr|=Ymgr<)\u0012[\u007ft1%pp`o\u0001+Hmzu5";
        objectArray[25] = "B`CzpIB`T&|FX+T8|S_Z\u0006a,";
        objectArray[26] = "\u0011\u0011b\u001fZI\u0011\u0011uCVF\u000bZu]VS\f+%\u0000\u0002";
        objectArray[27] = "Q\u0005sj^?M\u001fq6D+]\u001c:'@#[\u0019`jE'N\u001b:!Z/P\u0003gjK+S\u0012:\u01d8";
        objectArray[28] = "F\u0015|gVqZ\u000f~;LeJ\f5*HmL\togEt@In=MhZIK%E}L\u0015N=MhZ";
        objectArray[29] = "x\u000fh*Z%x\u000f\u007fvV*bD\u007fhV?e5/=\u0001y";
        objectArray[30] = "b\u001d\u0014 sv~\u0007\u0016|ibn\u0004]mmjh\u0001\u0007 `sdA4bnal\u0003\u0000";
        objectArray[31] = "g/\u007fmv0N\u0016cwtlT\u0002st?}S\u0011u1b{H\u0017yqv0o\u0006dkxp[X";
        objectArray[32] = Void.TYPE;
        HitboxIgnore.i[32] = "java/lang/Void";
        objectArray[33] = "3PZ;>L/JXg$X?I\u0013v P9LI;-I5\fHa%U/\fRw&\\?VN;\u001cU=[Xg\u0005W,WI";
        objectArray[34] = "x(&l/'s'7#R?` >j";
        objectArray[35] = "Gi\f\u0013F\u0013[s\u000eO\\\u0007KpE^X\u000fMu\u001f\u0013U\u0016A5\rXU\u0012]i\u000e\u0013Y\tLn\u0007X\u001a+G\u007f\u001eQQ%Io\u000eZ[\u0014Q";
        objectArray[36] = "\u001e\\\u0018blm\u0000T\u0002-\u000bl\u0011O\u000fw-j";
        objectArray[37] = "\u0007BvWk\u0005\u001bXt\u000bq\u0011\u000b[?\u001au\u0019\r^eWx\u0000\u0001\u001er\u0016w\u0016\u0001W?3j\u001f\u0006s~\u0017\u007f\u0019\u000fEc\u0018m\u0019\u0007^";
        objectArray[38] = "\u0019,e\u0014S9\u00056gHI-\u00155,YN>\u0013pq_S%\u00172k@Db?\rgHH-\u001a7x[C \u0013";
        objectArray[39] = "\b\fh4\u0002\u007f\u0014\u0016jh\u0018k\u0004\u0015!y\u001cc\u0002\u0010{4\u0019g\u0017\u0012!\u03d0";
        objectArray[40] = "\u0000j|\u0018\u0001Q\u001cp~D\u001bE\fs5U\u001cV\n6y_\u001d@AZrX\u0017i\u000evzQ\u0016V-yhS";
        objectArray[41] = "vt00\u0002Zh|*\u007f`Foa";
        objectArray[42] = "\u0012}v\u000e\u001de\u000egtR\u0007q\u001ed?C\u0003y\u0018ae\u000e\u000e`\u0014!wE\u000ed\b}t\u000e\u0002\u007f\u0019z}EA]\u0012kdL\n";
        objectArray[43] = "\u001e\u000f >'w76<$%+-\",'n:*1*b3<17&\"'w\u0016&;8)7\"x";
        objectArray[44] = "1T,OX[-N.\u0013BO=Me\u0002FG;H?OK^7\b(\u000eDH7Ae\"E@8O,\u0014XO*O$\u000f";
        objectArray[45] = "Ok;=\u0017\u000fJ$\u000b5U\u0003";
        objectArray[46] = "\u0019dQ\u0003tPlDZ\fe\u001f\u0011\\I\u000blVy";
        objectArray[47] = "('\n\u0014M\u000f4=\bHW\u001b$>CYS\u0013\";\u0019\u0014V\u001779C\u02ba";
        objectArray[48] = "\u00030\u0017e\u001c!\u001f*\u00159\u00065\u000f)^(\u0002=\t,\u0004e\u00079\u001c.^\u046c";
        objectArray[49] = "u\u0004\u000er\u0011\u001bi\u001e\f.\u000b\u000fy\u001dG?\u000f\u0007\u007f\u0018\u001dr\u0002\u001esX\u001a%\u0010\u001a\u007f\u001bG\u00151\u000bv\u0017\u001d5\f\u0000W\u0017\u0007=\u0004\u000bh";
        objectArray[50] = "Sd{WK\u0012O~y\u000bQ\u0006_}2\u001aU\u000eYxhW\u0466";
        objectArray[51] = "N\u0010\u0019f\nHR\n\u001b:\u0010\\B\tP+\u0014TD\f\nf\u0011PQ\u000eP\u01f4";
        objectArray[52] = "\u0007R\t^\u0006F\u0013VHb\u0000[\u0012K\u0010\u000e2\u000fQ\u0014GXe\u000fTPO^\u0015TTS\u001cb";
        objectArray[53] = "tn\u0012'8D4o\u0006uQP%o4k;b$\u007f\u0013w7V2\u0003\u0012'lS7{\u000em0BIf\u000b{0\u0002\"3\u000el(9";
        objectArray[54] = "jlYF/P)&\u000bSDW+\u000e\t\\'_ ;h\r*H?2\u001aO8I7VS\u0007.Z\"g\u0011N5IP";
        objectArray[55] = "JVNy%J\nWZ+LX\u001aGm!(J\u001a;\u000e++T\u0011EAx.Kw";
        objectArray[56] = "\u007fXqAu^}B?T\u001a\u0003\u0019Ty\u0013qCv\f1Kb/~\u000b}Dv@&C%W\u001a";
        objectArray[57] = "4Pe\u0017,ei@t\u001cTK\u0012w^f3r#]m\rnb2V";
        objectArray[58] = "\u0013\r,ZX%\u0016\rxY%tN[$Ir#\u0011\u0006\u007f%O$\u0011Ty]TjUZ";
        objectArray[59] = "9<H1TB qVv&T-jGN_L<=\u0014q\u001b\u0017?b++BC!8@~GT9\u0003";
        objectArray[60] = "Ws\u0000&;{S4P&^\u049c-v\u0001*.2\u0017-\rx2\n";
        objectArray[61] = "UUb@\b=G\u0015-DvhY\b8C\u001fd`\u00068S\u001b\u0002\u0005_6B\u00043G\u0016-Qv";
        objectArray[62] = "?<\u0002g_P|\"^\u007f?C8-\u0018wCE>@\u001a'R\u0018}?\u0004/SED";
        objectArray[63] = "T\u000f\u000e0DX\u0001\r\u0016>&\u04588Y\u0005/\u001a^FO\n,V";
        objectArray[64] = "\u0006`f*5\u0018Za\"l\u000e\u000e\f9e~o\u0003\u0010_$ti\u0006\r!k'l\u0019kd)}b\u0017Z&`fqe";
        objectArray[65] = "Gn\\\\te\u0012lDR\u0016\u04db+8WC*cU.X@f";
        objectArray[66] = "K \u007f SqN +#. \u0016vw3ywH%._\u001f)\u000f!cdB(I`";
        objectArray[67] = "\u001fYXbqCCX\u001c$J_\t:@0%Z\u001f\n'dzT\u001e\u0014\u0016&3O\rf";
        objectArray[68] = "\u0019d+n\u0016sLf3`t\u027dugwqL2\u0005<wr\u001f\u000eNn'f\u0006?\f'<ut";
        objectArray[69] = "\u0014v+cW'At3m5\u0474x  |\t!\u00066/\u007fE";
        objectArray[70] = "*Y\u00187\u0010q?J\u00123/l(L\t(C^|\fRs/2uZ\u0005=\u001ep<A\u0016O";
        objectArray[71] = "3KT\u007f\tk>APleh8fZ~\u0019h'Kxb\u000f\tz\u001cF=Yy!\u001cEne2sLQwTp:WB\u0005";
        objectArray[72] = " F\u00104}3uD\b:\u001f\u0213L\u0013\n9|.%\u0005Hm\"";
        objectArray[73] = "v\u001a\fI\u0005#s\u0010\u0003V93y\u001bXGnd#M\u0006+W1(\u0014\u0000UR;'\u000b";
        objectArray[74] = "C:&|!\u000fQzix_NAde\u007f\u0018^(;(x3B\u0019yac 0C:&|!\u000fQzix_";
        objectArray[75] = "}N~7B[lJbd;ZsU{\"@78\u0004j2I\u0006zMq!;";
        objectArray[76] = "ld\u0015G\u0007)9f\rIe=\u0000>\u0013\u001f\nl9bME\u0018T`>OL]m<`\u0015^e";
        objectArray[77] = "pF|f$xs\u0007r4C\u043b\u0012Kaf,kw\u0003m6(\u001b";
        objectArray[78] = "Hj\u0000<\u001b@\u0014kDz FH)#fORA8\u0013\u0001\u001b\rO9\r0YDT*\u007fdDPDn\u00141AG\\U";
        objectArray[79] = "\t\u0012\u0015UIj\u0006JYOqc\u0007WnM\u0016g\tqI@\u001alj\u001bN\u0019H5\u0014NAG\u0016\f";
        objectArray[80] = "`iRXz\"t/\u0012\u0003\u001c\u0384\u0012!RZ$*|5\u0014\u001a\u007f";
        objectArray[81] = "\u001b{f\u0006=d\u0016qb\u0015Qg\u0010Hb\u001c0m\u000f{B\u001a-g\u0017g\u000fEk}S*\u007f\u001ek~\u0000\u00164L;j\u0019'v\u0005 yk";
        objectArray[82] = "+x&F%J~z>HG\u0409G.-Y{L98\"Z7";
        objectArray[83] = "}g\u0019:-bpm\u001d)AavL\u001d==zdn5'+\u000040\u000bx}po0\b+A;=`\u001c2pyt{\u000f@";
        objectArray[84] = "b\u0007V0Yz7\u0005N>;\u028b\u000eQ]/\u0007|pGR,K";
        objectArray[85] = "l'\u001fy=\u0017a-\u001bjQ\u04c4\u001c:\u001bj+\u0019~7\u0011n8";
        objectArray[86] = "w&~\r\u0013\u0010r&*\u000enA*pv\u001e9\u0016t'.rRS'\u007fu\u000b\u0017R!g";
        objectArray[87] = "BWU\u007f-\u0010CHVvWD\u0011V\b`;vF\u0014R?k!C@\u0001wo\u001b\u0018LSkW";
        objectArray[88] = "h\u0012k\u001d)53\u0012hN\u0015 <TpBy\u0012l\u0017,\u0018\u0015u;\u0018)\u001ck 4Fw%%)>G`@m%nC\u0010\u001e%/=Z!\\l4.(!Bm\u007f!\u0013|C+>Q";
        objectArray[89] = "N*-rfe\u001b(5|\u0004\u00c8\"|&m8c\\j)nt";
        objectArray[90] = "\u0003a6\r/M\bd#\bW\u01e3j1(F/PP:-X*3";
        objectArray[91] = "-t\u0006oVc3|\u00072oz8=\u0017UR\u007f2.\r+\u001d,71k";
        objectArray[92] = "e;z#\u00153yf{z.\"\u001ea%{Ebq9m#V\u000ey>!,Ba!vy?.";
        objectArray[93] = "\u000f?52Tv\u0013d}h24\u001e6lwN#\t\u0002`pN/\u00156v\fO\u007fN3stS5\u0012\"\riV#\u0012bf<S4\nY";
        objectArray[94] = "W5\u0014|o\u000e\u00027\fr\r\u03df;c\u001fc1\bEu\u0010`}";
        objectArray[95] = "|k>p\u000f=bc?-6\"m)\u0015'F>\u0004ic Z05+*;IB";
        objectArray[96] = "m\u0011\u000fVX\u0003h\u0011[U%Y<V\u0003NIkh\u0017]\u0011%\u0005kQ[\u0015U^kR\b)";
        objectArray[97] = "ApF0+{\u0014r^>I\u03c7-&M/u}S0B,9";
        objectArray[98] = "\u0016z~4SrJ{:rhf\u0017)\u00014\u000bh\u0018#\u007f{Xm\u0007E:9\u0002c\ttxp\u0019p{";
        objectArray[99] = "s$UT!Jhj\u0011Z\u0018Wtf\u000bQte)!Q\u000e\u0018_eq\u0019\ra@'}\u00056&O$b\u0011\u0007'P'kk";
        objectArray[100] = "\rA6#.EKF&<\u001fG\u001e\u0006\u0017%{Es\u0004#:vQ\u001f\u0015'&%(";
        objectArray[101] = "mOAS_bhENLcrbN\u0015]4%8\u0018H1\rp3AMO\bz<^";
        objectArray[102] = "E\u0011f \b;\u0018\u0010 axe\u0019\n~}\u0014WMI!*C\u0000\u001a\u001a.xD~\u001f\u0010!gx";
        objectArray[103] = "$\b`USZ8S(\u000f5\u000b4\u0002\u0011\u000fT\u000b#\u0003#kJ\u000e*\u000b%S[\r$\u0001X\u000eQ\u000f9U3[T\u0018!n";
        objectArray[104] = "I|6X9e\u001c~.V[\u02b3%*=Ggc[<2D+";
        objectArray[105] = "N_\u0011J/\u0004\nI\u001d\u0012L\u02261[]\u00125\u0018C\u0018CN-x";
        objectArray[106] = "\u001f\u0003\u00118]4Z\u0002\u0017 :(N\u0003\u001d=V\u001a\u001dGAe:wM\u0001\u0012>H5_\u0000\u001aZ";
        objectArray[107] = "[\u0011o\u0014\u001d\u000f^\u0011;\u0017`^\u0006Gg\u00077\tY\u001b;k\u0001T\u000b\u0016r\u0002\u000f[\\X";
        objectArray[108] = "PH}*p[\u0005Je$\u0012\u00f0<\u001e!(vDAK#0x";
        objectArray[109] = "\u007frx\\ Wq}/\u0012QP\u007f{p\f\u0006\u0007/.(`>Won+\u0018+Dej";
        objectArray[110] = "?R\u0015}n#jP\rs\f\u0234S\u0004\u001eb0%-\u0012\u0011a|";
        objectArray[111] = "\u0007U0C#b\u001aC1\u0013S=\fiz\u0012>:\u001b'9I(dKWbI+7w\u001c0\u0019?.F^y\u0002,\\";
        objectArray[112] = "x^gWJZ Vh\u000e6RvEc\nZ`\"\u0006<R\t7vEh\u001f\rNi\u0007d\u00036";
        objectArray[113] = "\u0011Yg}b\u000bLRu#\u0018\u0003\u001e3%(t\u0019\b\f ( \u001a";
        objectArray[114] = "d_}Z-\u0015iUyIA\u0016oj}[:\u0016j_QG+w-\bo\u0018}\u0007v\blKAL$XxRp\u000emCk ";
        Object[] objectArray2 = objectArray;
        objectArray[115] = "7W\u0002\u0015,,#\u0011BNJ\u049cE\u001fYV2rz\u0011\u0000\u0012qB";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = HitboxIgnore.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                HitboxIgnore.g[n] = clazz = Class.forName(i[n]);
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
        Field field = HitboxIgnore.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = HitboxIgnore.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = HitboxIgnore.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = HitboxIgnore.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HitboxIgnore.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HitboxIgnore.o(clazz3, string2, clazz2)) != null) {
                    HitboxIgnore.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HitboxIgnore.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HitboxIgnore.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HitboxIgnore.D(566147701510409L, 0L);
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
        Method method = HitboxIgnore.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = HitboxIgnore.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = HitboxIgnore.C(l, l2);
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
                clazz3 = HitboxIgnore.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HitboxIgnore.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HitboxIgnore.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        HitboxIgnore.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HitboxIgnore.D(566147701510409L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HitboxIgnore.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HitboxIgnore.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HitboxIgnore.D(566147701510409L, 0L);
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
            if (c == '\u00e1' || c == '\u00ea' || c == 'g' || c == '\u00fa') {
                field = HitboxIgnore.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = HitboxIgnore.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = HitboxIgnore.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/HitboxIgnore" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(HitboxIgnore.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HitboxIgnore.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

