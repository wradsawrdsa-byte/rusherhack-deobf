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
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1753;
import net.minecraft.class_1771;
import net.minecraft.class_1776;
import net.minecraft.class_1799;
import net.minecraft.class_1823;
import net.minecraft.class_2596;
import net.minecraft.class_2792;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import net.minecraft.class_2848;
import net.minecraft.class_2886;
import net.minecraft.class_4537;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$246;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BowSpam
extends ToggleableModule {
    private final EnumSetting<Rusherhack$246> decode8;
    private final NumberSetting<Integer> string139;
    private final BooleanSetting method19;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    @Subscribe
    private void field83(EventUpdate object) {
        block25: {
            BowSpam module_C08946;
            Object object2;
            double d;
            block28: {
                BowSpam module_C089462;
                block26: {
                    long l;
                    block27: {
                        int[] nArray;
                        block24: {
                            int n;
                            block22: {
                                block23: {
                                    block29: {
                                        block21: {
                                            int n2;
                                            block20: {
                                                l = a ^ 0x4F8290E0ACE1L;
                                                nArray = AutoTotem.field156();
                                                module_C089462 = this;
                                                try {
                                                    try {
                                                        n2 = Globals.mc.field_1724.method_6115();
                                                        if (nArray != null) break block20;
                                                        if (n2 != 0) {
                                                        }
                                                        break block21;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw BowSpam.a(class_1512);
                                                    }
                                                    n2 = (Integer)module_C089462.string139.getValue();
                                                }
                                                catch (class_151 class_1513) {
                                                    throw BowSpam.a(class_1513);
                                                }
                                            }
                                            if (n2 != 0) break block29;
                                        }
                                        return;
                                    }
                                    class_1799 class_17992 = Globals.mc.field_1724.method_6030();
                                    object = class_17992.method_7909();
                                    try {
                                        n = ItemUtils.isRangedWeapon(class_17992);
                                        if (nArray != null) break block22;
                                        if (n != 0) break block23;
                                    }
                                    catch (class_151 class_1514) {
                                        throw BowSpam.a(class_1514);
                                    }
                                    return;
                                }
                                n = Globals.mc.field_1724.method_6048();
                            }
                            int n3 = n;
                            try {
                                double d = (double)class_1753.method_7722(n) - 0.1;
                                d = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                if (nArray != null) break block24;
                                if (d < 0) break block25;
                            }
                            catch (class_151 class_1515) {
                                throw BowSpam.a(class_1515);
                            }
                            d = n3;
                        }
                        try {
                            try {
                                object2 = object instanceof class_1753;
                                if (nArray != null) break block26;
                                if (object2 == 0) break block27;
                            }
                            catch (class_151 class_1516) {
                                throw BowSpam.a(class_1516);
                            }
                            object2 = 3;
                            module_C08946 = module_C089462;
                            break block28;
                        }
                        catch (class_151 class_1517) {
                            throw BowSpam.a(class_1517);
                        }
                    }
                    object2 = 10;
                }
                module_C08946 = module_C089462;
            }
            try {
                if (d >= Math.max(object2, (Integer)module_C08946.string139.getValue())) {
                    Globals.mc.field_1761.method_2897(Globals.mc.field_1724);
                }
            }
            catch (class_151 class_1518) {
                throw BowSpam.a(class_1518);
            }
        }
    }

    public BowSpam() {
        super(RusherhackImpl31.p("z`O\\\\HnU"), "Spam arrows", ModuleCategory.COMBAT);
        long l = a ^ 0xE301747AB7CL;
        long unused0 = 0x2A8031B62E584DF4L ^ l;
        long unused1 = 0x2B49A136B54993DDL ^ l;
        BowSpam module_C08946 = this;
        long unused2 = 0x4F7773A23CF53595L ^ l;
        this.string139 = new NumberSetting<Integer>("BowSpam", 3, 5 >> 3, (int)21);
        BowSpam module_C089462 = this;
        long unused3 = 0x61CDF3ED30A7CD41L ^ l;
        module_C08946.decode8 = new EnumSetting<Rusherhack$246>("Spam arrows", Rusherhack$246.OFF);
        BowSpam module_C089463 = this;
        long unused4 = 0x796A68D6BB4424E6L ^ l;
        this.method19 = new BooleanSetting("Spam arrows", 3 >> 2).setVisibility(() -> {
            long l = a ^ 0x276E4CDEE0E1L;
            try {
                if (this.decode8.getValue() != Rusherhack$246.OFF) {
                    return (2 ^ 3) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw BowSpam.a(class_1512);
            }
            return false;
        });
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[2 & 5] = this.string139;
        this.registerSettings(settingArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field523(EventPacket$Send object) {
        int n;
        int[] nArray;
        long l;
        block21: {
            Object object2;
            block20: {
                l = a ^ 0x66981E06D17BL;
                nArray = AutoTotem.field156();
                BowSpam module_C08946 = object3;
                Object object3 = object;
                object = module_C08946;
                try {
                    try {
                        object2 = object;
                        if (nArray != null) break block20;
                        if (((BowSpam)object2).decode8.getValue() == Rusherhack$246.OFF) return;
                    }
                    catch (class_151 class_1512) {
                        throw BowSpam.a(class_1512);
                    }
                    object2 = object;
                }
                catch (class_151 class_1513) {
                    throw BowSpam.a(class_1513);
                }
            }
            try {
                n = ((BowSpam)object2).string5(((EventPacket)object3).getPacket());
                if (nArray != null) break block21;
                if (n == 0) {
                    return;
                }
            }
            catch (class_151 class_1514) {
                throw BowSpam.a(class_1514);
            }
            try {
                Globals.mc.field_1724.field_3944.method_52787(new class_2848(Globals.mc.field_1724, class_2848.class_2849.field_12981));
                if (nArray != null) return;
                n = ((Rusherhack$246)((Object)((BowSpam)object).decode8.getValue())).ordinal();
            }
            catch (class_151 class_1515) {
                throw BowSpam.a(class_1515);
            }
        }
        block7 : switch (n) {
            case 1: {
                try {
                    Globals.mc.field_1724.field_3944.method_52787(new class_2828.class_2829(Globals.mc.field_1724.method_23317(), Globals.mc.field_1724.method_23318() - 0.0642, Globals.mc.field_1724.method_23321(), (3 ^ 3) != 0, Globals.mc.field_1724.field_5976));
                    if (nArray == null) break;
                }
                catch (class_151 class_1516) {
                    throw BowSpam.a(class_1516);
                }
            }
            case 2: {
                int n2;
                int n3 = n2 = 0;
                try {
                    while (true) {
                        try {
                            if (n3 >= 50) break block7;
                            Globals.mc.field_1724.field_3944.method_52787(new class_2828.class_2829(Globals.mc.field_1724.method_23317() + new Random().nextDouble() / 10000.0, Globals.mc.field_1724.method_23318() + 1.0E-8, Globals.mc.field_1724.method_23321() + new Random().nextDouble() / 10000.0, (3 ^ 3) != 0, Globals.mc.field_1724.field_5976));
                            ++n2;
                            Globals.mc.field_1724.field_3944.method_52787(new class_2828.class_2829(Globals.mc.field_1724.method_23317(), Globals.mc.field_1724.method_23318(), Globals.mc.field_1724.method_23321(), (5 >> 2) != 0, Globals.mc.field_1724.field_5976));
                            if (nArray != null) return;
                        }
                        catch (class_151 class_1517) {
                            throw BowSpam.a(class_1517);
                        }
                        n3 = n2;
                    }
                }
                catch (class_151 class_1518) {
                    throw BowSpam.a(class_1518);
                }
            }
        }
        Globals.mc.field_1724.field_3944.method_52787(new class_2848(Globals.mc.field_1724, class_2848.class_2849.field_12985));
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x3C98B588C985L;
        return String.valueOf(this.string139.getValue());
    }

    private boolean string5(class_2596<?> object) {
        boolean bl;
        block31: {
            block32: {
                boolean bl2;
                block35: {
                    block36: {
                        boolean bl3;
                        block33: {
                            class_2596<class_2792> class_25962;
                            class_2596<class_2792> class_25963;
                            int[] nArray;
                            block28: {
                                class_2596<class_2792> class_25964;
                                block30: {
                                    block29: {
                                        long l = a ^ 0x556E8238F31DL;
                                        nArray = AutoTotem.field156();
                                        BowSpam module_C08946 = class_25963;
                                        class_25963 = object;
                                        object = module_C08946;
                                        try {
                                            bl = class_25963 instanceof class_2846;
                                            if (nArray != null) break block28;
                                            if (!bl) break block29;
                                        }
                                        catch (class_151 class_1512) {
                                            throw BowSpam.a(class_1512);
                                        }
                                        class_25964 = class_25962 = (class_2846)class_25963;
                                        try {
                                            try {
                                                if (nArray != null) break block30;
                                                if (((class_2846)class_25964).method_12363() == class_2846.class_2847.field_12974) {
                                                }
                                                break block29;
                                            }
                                            catch (class_151 class_1513) {
                                                throw BowSpam.a(class_1513);
                                            }
                                            return ItemUtils.isRangedWeapon(Globals.mc.field_1724.method_6030());
                                        }
                                        catch (class_151 class_1514) {
                                            throw BowSpam.a(class_1514);
                                        }
                                    }
                                    class_25964 = class_25963;
                                }
                                bl = class_25964 instanceof class_2886;
                            }
                            try {
                                if (nArray != null) break block31;
                                if (!bl) break block32;
                            }
                            catch (class_151 class_1515) {
                                throw BowSpam.a(class_1515);
                            }
                            class_25962 = (class_2886)class_25963;
                            try {
                                bl = (Boolean)((BowSpam)object).method19.getValue();
                                if (nArray != null) break block31;
                                if (bl) {
                                }
                                break block32;
                            }
                            catch (class_151 class_1516) {
                                throw BowSpam.a(class_1516);
                            }
                            class_25963 = Globals.mc.field_1724.method_5998(((class_2886)class_25962).method_12551()).method_7909();
                            try {
                                block34: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                bl3 = class_25963 instanceof class_1771;
                                                                if (nArray != null) break block33;
                                                                if (bl3) break block34;
                                                            }
                                                            catch (class_151 class_1517) {
                                                                throw BowSpam.a(class_1517);
                                                            }
                                                            bl3 = class_25963 instanceof class_1823;
                                                            if (nArray != null) break block33;
                                                        }
                                                        catch (class_151 class_1518) {
                                                            throw BowSpam.a(class_1518);
                                                        }
                                                        if (bl3) break block34;
                                                    }
                                                    catch (class_151 class_1519) {
                                                        throw BowSpam.a(class_1519);
                                                    }
                                                    bl3 = class_25963 instanceof class_1776;
                                                    if (nArray != null) break block33;
                                                }
                                                catch (class_151 class_15110) {
                                                    throw BowSpam.a(class_15110);
                                                }
                                                if (bl3) break block34;
                                            }
                                            catch (class_151 class_15111) {
                                                throw BowSpam.a(class_15111);
                                            }
                                            bl2 = class_25963 instanceof class_4537;
                                            if (nArray != null) break block35;
                                        }
                                        catch (class_151 class_15112) {
                                            throw BowSpam.a(class_15112);
                                        }
                                        if (!bl2) break block36;
                                    }
                                    catch (class_151 class_15113) {
                                        throw BowSpam.a(class_15113);
                                    }
                                }
                                bl3 = true;
                            }
                            catch (class_151 class_15114) {
                                throw BowSpam.a(class_15114);
                            }
                        }
                        return bl3;
                    }
                    bl2 = false;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3E0E;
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
                throw new RuntimeException("org/rusherhack/client/impl/BowSpam", exception);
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
            BowSpam.c[n2] = BowSpam.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BowSpam.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BowSpam" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4114;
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
                throw new RuntimeException("org/rusherhack/client/impl/BowSpam", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BowSpam.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BowSpam.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BowSpam" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 62;
            case 1 -> 27;
            case 2 -> 49;
            case 3 -> 40;
            case 4 -> 21;
            case 5 -> 25;
            case 6 -> 5;
            case 7 -> 26;
            case 8 -> 38;
            case 9 -> 28;
            case 10 -> 24;
            case 11 -> 11;
            case 12 -> 53;
            case 13 -> 45;
            case 14 -> 32;
            case 15 -> 52;
            case 16 -> 55;
            case 17 -> 48;
            case 18 -> 33;
            case 19 -> 51;
            case 20 -> 37;
            case 21 -> 17;
            case 22 -> 8;
            case 23 -> 22;
            case 24 -> 23;
            case 25 -> 9;
            case 26 -> 54;
            case 27 -> 34;
            case 28 -> 7;
            case 29 -> 59;
            case 30 -> 16;
            case 31 -> 2;
            case 32 -> 42;
            case 33 -> 44;
            case 34 -> 18;
            case 35 -> 31;
            case 36 -> 57;
            case 37 -> 14;
            case 38 -> 56;
            case 39 -> 35;
            case 40 -> 60;
            case 41 -> 58;
            case 42 -> 10;
            case 43 -> 39;
            case 44 -> 0;
            case 45 -> 19;
            case 46 -> 61;
            case 47 -> 43;
            case 48 -> 50;
            case 49 -> 12;
            case 50 -> 29;
            case 51 -> 30;
            case 52 -> 36;
            case 53 -> 41;
            case 54 -> 1;
            case 55 -> 63;
            case 56 -> 20;
            case 57 -> 6;
            case 58 -> 15;
            case 59 -> 46;
            case 60 -> 4;
            case 61 -> 47;
            case 62 -> 3;
            default -> 13;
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
        BowSpam.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "%@.1\u0004X%@9m\bW?\u000b9s\bB8zh']\u0007oF6~\u001aB\u0014\u0017b+^";
        objectArray[1] = "+/gk(P+/p7$_1dp)$J6\u0015$qs";
        objectArray[2] = "\u0018fY\"\u0010l\u0018fN~\u001cc\u0002-N`\u001cv\u0005\\\u001c>K=";
        objectArray[3] = "L\u000b[\\U\u0015L\u000bL\u0000Y\u001aV@L\u001eY\u000fQ1\u001eE\u0001E";
        objectArray[4] = "]62h\\zA,04FnQ/{%BfW*!hGbB({\u0462";
        objectArray[5] = "O94\u0012\u001a\u0002O9#N\u0016\rUr#P\u0016\u0018R\u0003q\tF";
        objectArray[6] = "+q\u0010V[\u007f+q\u0007\nWp1:\u0007\u0014We6KWI\u0006";
        objectArray[7] = "O@*F\u0005eSZ(\u001a\u001fqCYc\u000b\u0018bE\u001c>\r\u0003dI\\*F$uTF$\u0006\u0010";
        objectArray[8] = "\u000b\t<vf\u0002\u0000\u0006-9\u0007\f\u000b\r)c";
        objectArray[9] = "X\u00035X}\bX\u0003\"\u0004q\u0007BH\"\u001aq\u0012E9sN(W";
        objectArray[10] = "U\b\u0011\u000b{HU\b\u0006WwGOC\u0006IwRH2W\u001d\"\u0017";
        objectArray[11] = "Zly\u001fW|QchP;\u007f_aj\u001f\u0017";
        objectArray[12] = Boolean.TYPE;
        BowSpam.k[12] = "java/lang/Boolean";
        objectArray[13] = "=\u0003B\u0018#y!\u0019@D9m1\u001a\u000bU=e7\u001fQ\u00180|;_PB8`!_lB4a\u0007\u0005LZ\"";
        objectArray[14] = "MZ\t\u0002n\u0017Q@\u000b^t\u0003AC@Os\u0010G\u0006\u001dIh\u0016KF\t\u0002^\rMD\u000bMr1G\\\u001aEr\u0005";
        objectArray[15] = "\u0007K(}F}\u001bQ*!\\i\u000bRa0Xa\rW;}]e\u0018Ua\u01fe";
        objectArray[16] = "=(";
        objectArray[17] = "fJ\f@H9zP\u000e\u001cR-jSE\rV%lV\u001f@[<`\u0016,\u0002U.hT\u0018";
        objectArray[18] = "\u007f\u0007p3\u0013V\u007f\u0007go\u001fYeLgq\u001fLb=5*G\r";
        objectArray[19] = "\u0005\u0018]^)G\u0019\u0002_\u00023S\t\u0001\u0014\u00134@\u000fDI\u0015/F\u0003\u0004]^\u0015G\u0007\b_\u0002\bW\u001e\u001eS\u001e<";
        objectArray[20] = "\u0012\u001eW\u0006R\u0011\u0012\u001e@Z^\u001e\bU@D^\u000b\u000f$\u0015\u001b\t";
        objectArray[21] = "?\u000f^`j\u0001?\u000fI<f\u000e%DI\"f\u001b\"5\u001bx2_";
        objectArray[22] = Void.TYPE;
        BowSpam.k[22] = "java/lang/Void";
        objectArray[23] = Integer.TYPE;
        BowSpam.k[23] = "java/lang/Integer";
        objectArray[24] = "s6P\u0003\u0015wx9ALvzm?";
        objectArray[25] = "\u000f`m\u0007\u0007\n\u0004o|H`\b\u0011d|\u0003[";
        objectArray[26] = "If0LG\tIf'\u0010K\u0006S-'\u000eK\u0013T\\uU\u001fS";
        objectArray[27] = Float.TYPE;
        BowSpam.k[27] = "java/lang/Float";
        objectArray[28] = "`lp^O!|vr\u0002U5lu9\u0013Q=jpc^T9\u007fr9\u03e9";
        objectArray[29] = "X)R\u001b{)D3PGa=T0\u001bVf.RuFP}(^5R\u001bL2B6fP}(^5R";
        objectArray[30] = "_z^*oBC`\\vuVSc\u0017gq^UfM*|GY&_a|CEz\\*pXT}Ua3z_lLhxtQ|\\crEI";
        objectArray[31] = "iN\u0014sn4uT\u0016/t eW]>p(cR\u0007su,vP]\u03d5";
        objectArray[32] = "BgkO =Ihz\u0000]%ZosI";
        objectArray[33] = "E\n\u001778M[\u0002\rxpMA\b\u0015?yV\u0001)\u000e9z]N\u00052#fHC\u0002\u0004$";
        objectArray[34] = "[3qCp\"G)s\u001fj6W*8\u000en>Q/bCc']op\bc#A3sCo8P4z\b,\u001a[%c\u0001g";
        objectArray[35] = "we\u0006\nO\u0013^\\\u001a\u0010MODH\n\u0013\u0006^C[\fV[XX]\u0000\u0016O\u0013\u007fL\u001d\fASK\u0012";
        objectArray[36] = "M(0m\"HQ2218\\A1y <TG4#m1MKt1&1IW(2m3RO76-4\u0013C(0m\u0019IG7\u0005&6XP?9 5";
        objectArray[37] = "\u0018@\u0003\u0015(\u0006\u0018@\u0014I$\t\u0002\u000b\u0014W$\u001c\u0005zA\bq";
        objectArray[38] = "\bVT*Q{\bVCv]t\u0012\u001dCh]a\u0015l\u00121\u0005$";
        objectArray[39] = Double.TYPE;
        BowSpam.k[39] = "java/lang/Double";
        objectArray[40] = "@\u0006AR6,^\u000e[\u001dJ8D\u0003X^";
        objectArray[41] = "bO\u0000qnDbO\u0017-bKx\u0004\u00173b^\u007fuFg7\u0015(I\u0018>p^S\u0018Lk:";
        objectArray[42] = "\u001ap\u0015\u0007JY\u0006j\u0017[PM\u0016i\\JTE\u0010l\u0006\u0007Y\\\u001c,\u0017_]B\u0001q\\G]X\u0002m\u0000B\u0016i\u0003g\u001c]hM\u0016i\u0017]";
        objectArray[43] = "op\u001df\u001c/q6N\u000fJtc+AX\u001d/?p\u0011\u000fE*>&\u00155[lm";
        objectArray[44] = "\u0000k\t{e<Sn\u0003'\u00154\u0000y\u000f y\u0006W5^x\u0015<\no\t<o/\u001d<\u000bG{?\ny\u00128|5\u0010wo";
        objectArray[45] = "\rT,Gz\u0007SFn\u0010\u001e\u0003\u0001]*CY\u0013h\u0007oK$E\u0013Z1Os}\rT,Gz\u0007SFn\u0010\u001e";
        objectArray[46] = "n:`(yI5zzr\u0005C:vdviqj;5!\u0005\u001f.x>qc\u001fgnh\u0011?\u0018/v`~\u007f\u001b(;\u0004";
        objectArray[47] = "X!\u0010!~0[6\t\u007f\u001e$bg\u001a|q=\u0019;\u000bk}MY?\u001fun6\u0005.\by\u001e";
        objectArray[48] = "\u0006]Z0F$\u0007Y\u0011hzb\u000fF\u0016a=rfMVb@a\u0000\u001d\u0014r\u001c\u001c\u0006]Z0F$\u0007Y\u0011hz";
        objectArray[49] = "+\u0013{C*j.\u0013nZU\u0010\u000f$Mt\t[+\u0013{C*j.\u0013nZ";
        objectArray[50] = "D9D0#Q^bUw\u001e\u0011 <Xrw\rZbJ0 iE4N`z\u0013\u001b&\f7\u001e";
        objectArray[51] = "{\u0016g>%7 V}dY6#Kgk\u000ees\u0019=\u0007i3;\u001fhe$1&\u001e";
        objectArray[52] = ")\tf\b\u001bes\u0019w\f&tt\u0004\u007f\u0004q#*S'h\u001f*qPg\u0007Djk\n";
        objectArray[53] = ";FI#&\u001d\u007f\u0007Wy\u0017\u001ejKwps\fj7\u0017!rK?LJ\u007fv\u001c\u0007";
        objectArray[54] = "8NGD}] U\\N\u0016O\"F^CA\u0018y\u001a\n\u0012\u0016Z&VQDjB=M[";
        objectArray[55] = "xc]B&A##G\u0018ZK,/Y\u001c6y\u007fk\u0005KZA|=\u0003\u0006<\u0011>-_{";
        objectArray[56] = "\u0007Zl}%\u000b\tQ`\"\u001a\u0001\u0016JV{q\r\u0016J\u000ekc\u0007\u0016J\u007f*yV\u00106";
        objectArray[57] = "\u0006bC)\u0013\t\tk\u0005'(\u0015Tu\\\u007fD'\u00003\u0007&\u0013pX6\fq\u0010JFp_\u0018";
        objectArray[58] = "bCRgL;8SCcq*?NKk&}a\u001d\u0016\u0007\u001c*8\u001f_jO/2C";
        objectArray[59] = "\u0006\f S4L\u0013\u0015gNJ\u0014\u0000\u001aX]w\u001fS\u0017>\r5\u000f\u000fj7\u000f$K\u0014\fgM4\u0017i\u0005e\\p\f\u000fU'L,q";
        objectArray[60] = "\rvY\u0007N)\fr\u0012_rp\u000bu6R\u0016l\u0000\t\u0007\u0006\u001c+\u0010oWD\fwm";
        objectArray[61] = "RN|09f\u0004\u0012xt\u0005m\nN\u007fbla3@\u007frh\u0007]Bb6ne\u0010@\u007f7\u0005";
        objectArray[62] = "\u000fIf,yEGYw6\u001cDErs5sHRww:dBX( mdYZG`nc\u0014>\u0018q*%N\\Us7$%";
        objectArray[63] = "\u0000t\u001e\u007f\u0003\fVu\u001c*b\u000e\u00045+w\u0019\u0014\u0003(\u0011w\u001e\u0004i/\u0017*\u0018M\t3\u0010sXu\u0000t\u001e\u007f\u0003\fVu\u001c*b";
        objectArray[64] = "0>IhGR4h\u0017<xZ:l\u0018*\u0004M-X\u0014-\u0004A1l\u0002Q\u001fPk;\u00176\u001eMn=y?\u0016G+~\u00068\u001c]%\u0003";
        objectArray[65] = ")\tfz\u000e\u00173^,:b\u01b2CY+l\u0003Tz\\ua\u000e(";
        objectArray[66] = ":TRSW\u0015a\u0014H\t+\u001fn\u0018V\rG-=]\u000fW+Jh\u001d\u000f\u0001I\u0007j\u0000\u000ej";
        objectArray[67] = "\u001f#\u0010^+n_ \u0017\u0013OdHa\bE#V\u001a,P\u0013OjF\u007f\u0007_\"yLz\b\"";
        objectArray[68] = "\u0006o\nUwmTz\u001a^Gs\u001ey\tU.pdzU]}i\u0002*\u0017M!\u0014";
        objectArray[69] = "\t.Ry\u001fD\n9K'\u007f\u05333?R:\u0014BP+_-G";
        objectArray[70] = "Bix\u0007zF\u0001:,^\u0002RV)tYn`\u0006o+\u000e=7B,}S~F\u00036,U\u0002YU2hC}^_(f>";
        objectArray[71] = "n\u0001\u0015e[p5A\u000f?'z:M\u0011;KHm\nJf\u001e\u001f-V\u0001dU}gS\b1'";
        objectArray[72] = "7e\u0019;Cpt`\u0017<8t!,\u0005\u0016_o&8\u0014ZBu<d\u000b8\bp51y";
        objectArray[73] = "6a;\u000e&S5v\"PF\u00ea\fe+\\+R}$1\r-.<w+\f-Lqu6\rF";
        objectArray[74] = "\u007f0^G\u001d\u0007!=QEc\u001e,&WF\u000f,x`\n\u001cZ{x#E\u001b\u0003\u001dxjSMc";
        objectArray[75] = ".<!#nru|;y\u0012xzp%}~J)4~\"\u0012')t9~}g*st\u001a";
        objectArray[76] = "\r1\u000b+\\b[m\u000fo`}[2\u0011y'm2f\u0007mYhP+\u0005pX\u0003\r1\u000b+\\b[m\u000fo`";
        objectArray[77] = "QT\u0004\u0016_]\n\u0014\u001eL#\\\t\t\u0004Ct\tYX\\/Z\u000e\u0004]\u0018^\u0019]P\u0004";
        objectArray[78] = "\\,CZ}i\u0007lY\u0000\u0001c\b`G\u0004mQ_'\u001cZ1\u0006\u001f{W[sdU~^\u000e\u0001";
        objectArray[79] = "\u0016eEkG)\u001a9\u0010k,&\u001a'\u001fb@\u0014HdE?,,J5ExJ|\b%\u0019\u0005N/\u0006f\u0007|I|\u00197\u007f";
        objectArray[80] = "\u000ffh\u0003\u0012H]sx\b\"v#R\n\u0007XS\u000b,sUMC\u0000";
        objectArray[81] = "K@\u0012&E\u0000HW\u000bx%\u01a1qTFvL\u001c\b\u0002Gt\u0019";
        objectArray[82] = "\u0014T\u0015]\u00119\u000bS\u0018N~ol[\u0012G\u0017'\u0016\u0005\u0000\u0005@C\tS\u0004U\u001a9WAF\u0002~";
        objectArray[83] = "dt. K\u0002gc7~+\u03ba^j>!G\u0006 c\u007f+@";
        objectArray[84] = "'\\U=)\u000b|HG=K\u0017&-\u0014=6\u0012pRN-'\u0016";
        objectArray[85] = "Be`,p\u0018Z~{&\u001b\nXmy+L]\u00031-~\u001b\u001f\\}v,g\u0007Gf|";
        Object[] objectArray2 = objectArray;
        objectArray[86] = "\rqc2\u00106V1yhl<Y=gl\u0000\u000e\u000ez<2SYN&w3\u001e;\u0004#~fl";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BowSpam.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                BowSpam.j[n] = clazz = Class.forName(k[n]);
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
        Field field = BowSpam.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BowSpam.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = BowSpam.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = BowSpam.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BowSpam.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BowSpam.o(clazz3, string2, clazz2)) != null) {
                    BowSpam.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BowSpam.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BowSpam.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BowSpam.D(611088153178118L, 0L);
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
        Method method = BowSpam.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BowSpam.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = BowSpam.C(l, l2);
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
                clazz3 = BowSpam.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BowSpam.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BowSpam.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        BowSpam.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BowSpam.D(611088153178118L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BowSpam.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BowSpam.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BowSpam.D(611088153178118L, 0L);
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
            if (c == '\u00ff' || c == 's' || c == '\u00e8' || c == '\u00cd') {
                field = BowSpam.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? lookup.findGetter(clazz, string2, clazz2) : (c == 's' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BowSpam.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BowSpam.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BowSpam" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BowSpam.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BowSpam.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BowSpam.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T max(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

