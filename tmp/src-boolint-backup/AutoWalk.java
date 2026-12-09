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
import net.minecraft.class_1304;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.RusherhackImpl44;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$315;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AutoWalk
extends ToggleableModule {
    private final NumberSetting<Float> field544;
    private final BooleanSetting decode4;
    private final BooleanSetting a;
    private final EnumSetting<Rusherhack$315> field439;
    private final BooleanSetting invoke22;
    public static AutoWalk field434;
    private final BooleanSetting field298;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    @Subscribe
    private void field442(EventInputTick object) {
        block11: {
            block10: {
                boolean bl;
                block9: {
                    long l = b ^ 0x281304B2DDADL;
                    Setting[] settingArray = ElytraFly.field22();
                    AutoWalk module_940F2C = object2;
                    Object object2 = object;
                    object = module_940F2C;
                    try {
                        try {
                            bl = ((AutoWalk)object).field202();
                            if (settingArray == null) break block9;
                            if (bl) {
                            }
                            break block10;
                        }
                        catch (class_151 class_1512) {
                            throw AutoWalk.a(class_1512);
                        }
                        bl = ((Rusherhack$315)((Object)((AutoWalk)object).field439.getValue())).equals((Object)Rusherhack$315.NORMAL);
                    }
                    catch (class_151 class_1513) {
                        throw AutoWalk.a(class_1513);
                    }
                }
                if (bl) break block11;
            }
            return;
        }
        ((EventInputTick)object2).getInput().forward((3 & 5) != 0);
    }

    @Subscribe
    private void field570(EventUpdate object) {
        int n;
        Object object2;
        block10: {
            long l;
            block11: {
                Setting[] settingArray;
                block8: {
                    block9: {
                        block6: {
                            block7: {
                                l = b ^ 0x17F1A6A90F3AL;
                                settingArray = ElytraFly.field22();
                                AutoWalk module_940F2C = object2;
                                object2 = object;
                                object = module_940F2C;
                                try {
                                    n = (((Rusherhack$315)((Object)((AutoWalk)object).field439.getValue())).equals((Object)Rusherhack$315.BARITONE)) ? 1 : 0;
                                    if (settingArray == null) break block6;
                                    if (n != 0) break block7;
                                }
                                catch (class_151 class_1512) {
                                    throw AutoWalk.a(class_1512);
                                }
                                return;
                            }
                            n = ((AutoWalk)object).field202();
                        }
                        try {
                            if (settingArray == null) break block8;
                            if (n != 0) break block9;
                        }
                        catch (class_151 class_1513) {
                            throw AutoWalk.a(class_1513);
                        }
                        return;
                    }
                    n = Globals.mc.field_1724.field_6012 % 20;
                }
                try {
                    if (settingArray == null) break block10;
                    if (n == 0) break block11;
                }
                catch (class_151 class_1514) {
                    throw AutoWalk.a(class_1514);
                }
                return;
            }
            ;
            n = Math.round(Globals.mc.field_1724.method_36454() / 45.0f) * 45;
        }
        object2 = GlobalsImpl12.method27(n, 10.0f);
        class_243 class_2432 = Globals.mc.field_1724.method_73189().method_1031(0.0, 0.2, 0.0);
        object2 = new class_2338(class_3532.method_15357(class_2432.field_1352), class_3532.method_15357(class_2432.field_1351), class_3532.method_15357(class_2432.field_1350)).method_10069((int)((class_243)object2).field_1352, 3 ^ 3, (int)((class_243)object2).field_1350);
        RusherhackImpl44.string72.invoke76((class_2338)object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AutoWalk() {
        super(RusherhackImpl15.string74("thArb|Yv"), "Automatically walks", ModuleCategory.MOVEMENT);
        block4: {
            long l;
            block5: {
                l = b ^ 0x7B77C9C8FC4EL;
                Setting[] settingArray = ElytraFly.field22();
                AutoWalk module_940F2C = this;
                long unused0 = 0x14DF5CBF79BC50F6L ^ l;
                long unused1 = 0x34764A110AA18B3L ^ l;
                AutoWalk module_940F2C2 = this;
                long unused2 = 0x6140973CF0430370L ^ l;
                module_940F2C.field439 = new EnumSetting<Rusherhack$315>(RusherhackImpl15.string74("xrQx"), Rusherhack$315.NORMAL);
                AutoWalk module_940F2C3 = this;
                long unused3 = 0x1D4E157927794670L ^ l;
                module_940F2C2.invoke22 = new BooleanSetting("OnlyElytra", (3 ^ 3) != 0);
                AutoWalk module_940F2C4 = this;
                long unused4 = 0x621DDFAE06A18BD6L ^ l;
                module_940F2C.a = new BooleanSetting(RusherhackImpl15.string74("e|@nPJ]tYxp|At[z"), (2 ^ 3) != 0);
                AutoWalk module_940F2C5 = this;
                long unused5 = 0x3E34C6881A3177FL ^ l;
                module_940F2C.decode4 = new BooleanSetting("PauseOnLag", (3 ^ 3) != 0);
                AutoWalk module_940F2C6 = this;
                long unused6 = 0x68386C3C0C3EC637L ^ l;
                module_940F2C.field544 = new NumberSetting<Float>(RusherhackImpl15.string74("YPqTd"), Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(5.0f));
                AutoWalk module_940F2C7 = this;
                long unused7 = 0x3F6283F9ADD61356L ^ l;
                module_940F2C.field298 = new BooleanSetting("N h0m", 5 >> 3).setHidden((3 & 5) != 0);
                field434 = module_940F2C;
                Setting[] settingArray2 = settingArray;
                try {
                    try {
                        if (settingArray2 == null) break block4;
                        if (!field479.field173) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw AutoWalk.a(class_1512);
                    }
                    Setting[] settingArray3 = new Setting[3 & 5];
                    settingArray3[3 & 4] = this.field439;
                    this.registerSettings(settingArray3);
                }
                catch (class_151 class_1513) {
                    throw AutoWalk.a(class_1513);
                }
            }
            Setting[] settingArray = new Setting[2 ^ 3];
            settingArray[3 & 4] = this.field544;
            this.decode4.addSubSettings(settingArray);
            Setting[] settingArray4 = new Setting[4];
            settingArray4[3 >> 2] = this.invoke22;
            settingArray4[5 >> 2] = this.a;
            settingArray4[2] = this.decode4;
            settingArray4[3] = this.field298;
            this.registerSettings(settingArray4);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean field202() {
        boolean bl;
        Setting[] settingArray;
        block49: {
            AutoWalk module_940F2C;
            block50: {
                block47: {
                    boolean bl2;
                    long l;
                    block48: {
                        block46: {
                            block44: {
                                block43: {
                                    l = b ^ 0x1B849D020EAAL;
                                    settingArray = ElytraFly.field22();
                                    module_940F2C = class_17992;
                                    try {
                                        int n;
                                        try {
                                            n = (module_940F2C.isToggled()) ? 1 : 0;
                                            if (settingArray == null) return n != 0;
                                            if (n != 0) break block43;
                                        }
                                        catch (class_151 class_1512) {
                                            throw AutoWalk.a(class_1512);
                                        }
                                        n = 3 & 4;
                                        return n != 0;
                                    }
                                    catch (class_151 class_1513) {
                                        throw AutoWalk.a(class_1513);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            if (Globals.mc.field_1724 == null) return false;
                                            bl2 = module_940F2C.string92();
                                            if (settingArray == null) break block44;
                                        }
                                        catch (class_151 class_1514) {
                                            throw AutoWalk.a(class_1514);
                                        }
                                        if (bl2) {
                                            return false;
                                        }
                                    }
                                    catch (class_151 class_1515) {
                                        throw AutoWalk.a(class_1515);
                                    }
                                }
                                catch (class_151 class_1516) {
                                    throw AutoWalk.a(class_1516);
                                }
                                bl2 = ((Rusherhack$315)((Object)module_940F2C.field439.getValue())).equals((Object)Rusherhack$315.NORMAL);
                            }
                            try {
                                try {
                                    if (settingArray == null) break block46;
                                    if (bl2) {
                                    }
                                    break block47;
                                }
                                catch (class_151 class_1517) {
                                    throw AutoWalk.a(class_1517);
                                }
                                bl2 = RusherhackImpl44.string72.method35();
                            }
                            catch (class_151 class_1518) {
                                throw AutoWalk.a(class_1518);
                            }
                        }
                        try {
                            try {
                                if (settingArray == null) break block48;
                                if (bl2) {
                                }
                                break block47;
                            }
                            catch (class_151 class_1519) {
                                throw AutoWalk.a(class_1519);
                            }
                            bl2 = (Boolean)module_940F2C.field298.getValue();
                        }
                        catch (class_151 class_15110) {
                            throw AutoWalk.a(class_15110);
                        }
                    }
                    try {
                        try {
                            if (settingArray == null) return bl2;
                            if (!bl2) return false;
                        }
                        catch (class_151 class_15111) {
                            throw AutoWalk.a(class_15111);
                        }
                        long unused0 = 0x13CCCD9E35112239L ^ l;
                        ChatUtils.print("baritone active " + (String)((Object)AutoWalk.e("\u00e6", (long)-2275995618030634369L, (long)l)));
                        return false;
                    }
                    catch (class_151 class_15112) {
                        throw AutoWalk.a(class_15112);
                    }
                }
                class_1799 class_17992 = Globals.mc.field_1724.method_6118(class_1304.field_6174);
                try {
                    try {
                        try {
                            try {
                                bl = (Boolean)module_940F2C.invoke22.getValue();
                                if (settingArray == null) break block49;
                                if (bl) {
                                }
                                break block50;
                            }
                            catch (class_151 class_15113) {
                                throw AutoWalk.a(class_15113);
                            }
                            bl = ItemUtils.isGlideable(class_17992);
                            if (settingArray == null) break block49;
                        }
                        catch (class_151 class_15114) {
                            throw AutoWalk.a(class_15114);
                        }
                        if (bl) {
                            return 5 >> 3 != 0;
                        }
                    }
                    catch (class_151 class_15115) {
                        throw AutoWalk.a(class_15115);
                    }
                }
                catch (class_151 class_15116) {
                    throw AutoWalk.a(class_15116);
                }
            }
            bl = (Boolean)module_940F2C.a.getValue();
        }
        try {
            try {
                try {
                    try {
                        if (settingArray == null) return bl;
                        if (!bl) return true;
                    }
                    catch (class_151 class_15117) {
                        throw AutoWalk.a(class_15117);
                    }
                    bl = AutoEat.field70.invoke133();
                    if (settingArray == null) return bl;
                }
                catch (class_151 class_15118) {
                    throw AutoWalk.a(class_15118);
                }
                if (!bl) return true;
                return (3 ^ 3) != 0;
            }
            catch (class_151 class_15119) {
                throw AutoWalk.a(class_15119);
            }
        }
        catch (class_151 class_15120) {
            throw AutoWalk.a(class_15120);
        }
    }

    private boolean string92() {
        int n;
        block10: {
            block11: {
                long l = b ^ 0x64E64D7BD24EL;
                Setting[] settingArray = ElytraFly.field22();
                try {
                    try {
                        try {
                            try {
                                n = (((Boolean)this.decode4.getValue()).booleanValue()) ? 1 : 0;
                                if (settingArray == null) break block10;
                                if (n != 0) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw AutoWalk.a(class_1512);
                            }
                            float f = (float)(System.currentTimeMillis() - ServerStateImpl.field482.getLastUpdate()) - ((Float)this.field544.getValue()).floatValue() * 1000.0f;
                            n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                            if (settingArray == null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw AutoWalk.a(class_1513);
                        }
                        if (n > 0) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw AutoWalk.a(class_1514);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw AutoWalk.a(class_1515);
                }
            }
            n = 0;
        }
        return n != 0;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5143;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AutoWalk", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            AutoWalk.e[n2] = AutoWalk.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoWalk.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoWalk" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5D04;
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AutoWalk", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoWalk.i[n2] = n3;
        }
        return i[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoWalk.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoWalk" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (AutoWalk.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 48;
            case 1 -> 49;
            case 2 -> 28;
            case 3 -> 60;
            case 4 -> 15;
            case 5 -> 50;
            case 6 -> 23;
            case 7 -> 30;
            case 8 -> 16;
            case 9 -> 0;
            case 10 -> 46;
            case 11 -> 8;
            case 12 -> 25;
            case 13 -> 43;
            case 14 -> 55;
            case 15 -> 19;
            case 16 -> 27;
            case 17 -> 61;
            case 18 -> 13;
            case 19 -> 33;
            case 20 -> 14;
            case 21 -> 29;
            case 22 -> 11;
            case 23 -> 47;
            case 24 -> 1;
            case 25 -> 53;
            case 26 -> 2;
            case 27 -> 59;
            case 28 -> 3;
            case 29 -> 62;
            case 30 -> 26;
            case 31 -> 58;
            case 32 -> 6;
            case 33 -> 52;
            case 34 -> 34;
            case 35 -> 4;
            case 36 -> 42;
            case 37 -> 36;
            case 38 -> 54;
            case 39 -> 44;
            case 40 -> 63;
            case 41 -> 41;
            case 42 -> 31;
            case 43 -> 38;
            case 44 -> 32;
            case 45 -> 12;
            case 46 -> 7;
            case 47 -> 5;
            case 48 -> 35;
            case 49 -> 20;
            case 50 -> 45;
            case 51 -> 57;
            case 52 -> 18;
            case 53 -> 56;
            case 54 -> 22;
            case 55 -> 51;
            case 56 -> 24;
            case 57 -> 17;
            case 58 -> 9;
            case 59 -> 40;
            case 60 -> 39;
            case 61 -> 21;
            case 62 -> 10;
            default -> 37;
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
        AutoWalk.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "XI(\u0016O_XI?JCPB\u0002?TCEEsk\f\u0014";
        objectArray[1] = "\u0011L\u0014kx\u001e\u0011L\u00037t\u0011\u000b\u0007\u0003)t\u0004\fvQv%C";
        objectArray[2] = "GLM\n\u0019kGLZV\u0015d]\u0007ZH\u0015qZv\b\u0013M;";
        objectArray[3] = "O>/7*\u0016S$-k0\u0002C'fz4\nE\"<71\u000eP f\u0201";
        objectArray[4] = "\nLk\u0019C\u0002\u0016ViEY\u0016\u0006U\"T]\u001e\u0000Px\u0019X\u001a\u0015R\"\u02a2";
        objectArray[5] = "TAk~Q\u000fH[i\"K\u001bXX\"3L\b^\u001d\u007f5W\u000eR]k~a\u0015T_i1M)^Gx9M\u001d";
        objectArray[6] = "XPcbq\u0018DJa>k\fTI*/o\u0004RLpbj\u0000GN*\u01bf";
        objectArray[7] = Boolean.TYPE;
        AutoWalk.l[7] = "java/lang/Boolean";
        objectArray[8] = "\f)f\bj\u0018\f)qTf\u0017\u0016bqJf\u0002\u0011\u0013!\u00177";
        objectArray[9] = "0%\b\b:5,?\nT !<<AE'2:y\u001cC<469\b\b\u001b%+#\u0006H/";
        objectArray[10] = "\u001a\u0015\fJ0O\u0011\u001a\u001d\u0005QA\u001a\u0011\u0019_";
        objectArray[11] = "MZ#\u001b\nFMZ4G\u0006IW\u00114Y\u0006\\P`f\u0000V";
        objectArray[12] = "'<\r[u\u0013;&\u000f\u0007o\u0007+%D\u0016k\u000f- \u001e[n\u000b8\"D\u018c";
        objectArray[13] = "vnD}^7}aU224scW}\u001e";
        objectArray[14] = "SI}:K\u0005OS\u007ffQ\u0011_P4wU\u0019YUn:P\u001dLW4\u0164";
        objectArray[15] = "\u0015\u0001Y5A}<8E/C!&,U,\b0!?SiU6:9_)A}\u001d(B3O=)v";
        objectArray[16] = " (BG==<2@\u001b'),1\u000b\n#!*4QG.8&tC\f.<:(@G\"'+/I\fa\u001c =B\u0005*)-6@$ ,:6@";
        objectArray[17] = "ree(J\rn\u007fgtP\u0019~|,eW\nx9qcL\ftye(}\u0016hzQcL\ftye";
        objectArray[18] = "iD\u007fQWlu^}\rMxe]6\u001cIpcXlQDio\u0018m\u000bLuu\u0018Q\u000b@tSBq\u0013V";
        objectArray[19] = "eCcj!pyYa6;diZ*'?lo_pj2uc\u001fq0:iy\u001fG,2q_Em( ";
        objectArray[20] = "} xs\u007fvv/i<\u0002ne(`u";
        objectArray[21] = Void.TYPE;
        AutoWalk.l[21] = "java/lang/Void";
        objectArray[22] = "}\u007f\u00160'\u0006ae\u0014l=\u0012qf_}9\u001awc\u000504\u0003{#6r:\u0011sa\u0002";
        objectArray[23] = "\b[9Xk\u007f\u0014A;\u0004qk\u0004Bp\u0015uc\u0002G*Xpg\u0017Ep\u043b";
        objectArray[24] = "mya\u001a<\\qccF&Ha`(W\"@ger\u001a'Drg(\u03f1";
        objectArray[25] = "!Z$\u000b@;=@&WZ/-CmF^'+F7\u000bS>'\u00066Q[\"=\u0006,GX+-\\0\u000bb\"/Q&W{ >]7\u0001p;'D'@@";
        objectArray[26] = ",Z3\u0010\u0001E0@1L\u001bQ Cz]\u001fY&F \u0010\u0012@*\u00061H\u0016^7[z]\u001fY&F \u0010\u001a^3] \u00106F&F w\u001d@6\\\u0000W\u0010[";
        objectArray[27] = "Nw+j>cEx:%VcKw)";
        objectArray[28] = Float.TYPE;
        AutoWalk.l[28] = "java/lang/Float";
        objectArray[29] = ":\u0015R7&!\u0013,N-$}\t8^.ol\u000e+Xk2j\u0015-T+&!2<I1(a\u0006b";
        objectArray[30] = "#<1?g\u0003?&3c}\u0017/%xry\u001f) \"?t\u0006%`0tt\u00029<3?x\u0019(;:t;;#*#}p5-:3vz\u00045";
        objectArray[31] = "8u\u0006f5)$o\u0004:/=4lO++52i\u0015f&,>)\u0013-)82uO\u001a\"23b\u0013\u000b(2#b\u0019<";
        objectArray[32] = "K\u0013\neS\u0011W\t\b9I\u0005G\nC(N\u0016AO\u001e.U\u0010M\u000f\neo\u0011I\u0003\b9r\u0001P\u0015\u0004%F";
        objectArray[33] = "\u000f-\r@\u001d(\u00137\u000f\u001c\u0007<\u00034D\r\u00034\u00051\u001e@\u0430";
        objectArray[34] = "Act\u0003]o]yv_G{Mz=NCsK\u007fg\u0003NjG?uHNn[cv\u0003BuJd\u007fH\u0001WAufAJ";
        objectArray[35] = "97k$X#\u0010\u000ew>Z\u007f\n\u001ag=\u0011n\r\taxLh\u0016\u000fm8X#1\u001ep\"Vc\u0005@";
        objectArray[36] = "6L@EEi*VB\u0019_}:U\t\b[u<PSE\u03f3";
        objectArray[37] = "FDyFf\u000bMKh\t\u0005\u0006XM";
        objectArray[38] = Integer.TYPE;
        AutoWalk.l[38] = "java/lang/Integer";
        objectArray[39] = "H<d\u0001\u001d\bH<s]\u0011\u0007RwsC\u0011\u0012U\u0006\"\u001cCY";
        objectArray[40] = "\u0010\u0012;\u0017\u0017)\u0010\u0012,K\u001b&\nY,U\u001b3\r(|\fIr";
        objectArray[41] = Double.TYPE;
        AutoWalk.l[41] = "java/lang/Double";
        objectArray[42] = "`N{nS}`Nl2_rz\u0005l,_g}t=t\r";
        objectArray[43] = "(\\\u0018Ky\u00074F\u001a\u0017c\u0013$EQ\u0006g\u001b\"@\u000bKI";
        objectArray[44] = "K(\n66P@'\u001byKER=\u0019:";
        objectArray[45] = Long.TYPE;
        AutoWalk.l[45] = "java/lang/Long";
        objectArray[46] = "dcrN\u0000fxyp\u0012\u001arhz;\u0003\u001ezn\u007faN\u001b~{};\u025f";
        objectArray[47] = "E/(\u007fX \u0000sh# -\u0017/McJ\u001f\u0016?j\u007fF+\u0000CqaA|\u0015{uc\u0011){.fw\u001c|\u0019#gc\u001cD";
        objectArray[48] = "4\rBq\ti<PP<wC\u0017jo\u0004:@\f4Fx\u00176.[N%\u0005{";
        objectArray[49] = "K>q-+P\u000eb1qS[\u0018.\u0011%7I\u0018Rp|4E\u00176& (Zu";
        objectArray[50] = "oF@\n{k8\u0002W_\u0002\u04cfT\u001e[Xy,=\u0003\u0016\u0019`";
        objectArray[51] = "Vp\u0005C$hPb\u0006J\u00188Dl.Fc+th\u0006Fd:)n\u0012\u0010v1[z\u0014\u0014|W";
        objectArray[52] = "0\u0013np.Z<_'!\u0015G!Q6)yuu\u0015mw\u0015Y+A--vYwG9NnE V5-n\u0019&BV5rN7N55.H#-*p-\u001cwU&<dML";
        objectArray[53] = "\u00106\u000e*X~Yw\u001e-$%Fa\u0010+M)\u007fo\u0010;IO\u001dw\u001a7Ip@t\u0011:$";
        objectArray[54] = "N\u0004>\u00189*BHwI\u0002<SWbJUk\t\u0007?&y5^AeEyiXU";
        objectArray[55] = "CoV\u00161N\u0014+ACH\u0429xi\f\u001f&I\u0006>H\bs";
        objectArray[56] = "tI\u0014=Ng}H\u0013P\u0010`1\u0018J<\"2vA\u001dauqs@\u0013k\r}?\tBP";
        objectArray[57] = "\u0001dswZ\"\bet\u001a\u0004%D5-v6v\u0001lz\u001aXw_5{t\u0007+F(J#\u001a8Q9 ![*FU";
        objectArray[58] = "/oP\u0006N\u0012##\u0019Wu\u00042<\fT\"ShlR8\u000e\r?*\u000b[\u000eQ9>";
        objectArray[59] = "%\u001c\u000eGk\u0010l]\u001e@\u0017_}H\tFPO\u0014\u0010\u0005EfL+M\u0006Nk!%\u001c\u000eGk\u0010l]\u001e@\u0017";
        objectArray[60] = "?\u0013E`\u001dj8\u001bB,\"\u0240C\u0001\u000b?\\gy\r\u001e1L\u000b!\u0011\u0018 N1-\u0004\u00160\"w}[GeZ{1\u0012\u0016^";
        objectArray[61] = "}3S/E\u00187&\u000e(%:\n\u0017&^a|}3S/E\u00187&\u000e(";
        objectArray[62] = "ub`\u001f0\u000e\"&wJI\u0019Nd|\u0001+L4aw\u001b%";
        objectArray[63] = "0\u0015M\u00138c9\u0014J~mhd@\u0018)=10\u001et\u0007c5r\u0018\t\u0013{pe";
        objectArray[64] = "i\b\u001b'\u00145#\u001dF t< \u000bB{\u000fQfFLn\u001650\u001aPqtm(\u0018ZrK0+\u0013W\u001f";
        objectArray[65] = "\u001dk#&Z[J/4s#\u0431&=)*BGG*{'R";
        objectArray[66] = "Ue\rg;\u0016Z>Hb[\u0011EL\u0015m7\u001dWi\u0015a[IEs\u0018`1K\u0004a\u000f\fg\u0001Pr\u001c3:\u0002[\u007fq";
        objectArray[67] = "7\ft=;,2\u0007n3\u0007-a\u000bD>k:a\u0011\u0004cv8}\u001a;>u3pw?$w40\r:/m:\f";
        objectArray[68] = "kju\u0003\u001f\u00051l/\u0003b\u0005m2\u007fD<\u0002m({8\u0000\u0019h+z\u0002\f\ff;\u0016";
        objectArray[69] = "F.i\\\u001ahAr,Rs\u02e0>xfG\u00121\u0001})P\u0001\fRd|LN3W+k_s";
        objectArray[70] = "L4\u000f\\\u0010\u001f\u0014k\u0018\\}\u03b0p(@\u0006\f\u0013\u001e(\u0018\u001d\u0010\u007f\u001d\"\u0017_E\u001d\u0010#\u0003_}";
        objectArray[71] = "X\\\"Nfc\u0003P,G\u001bsTFRKcaE:sU\"%VT-Bfz9";
        objectArray[72] = "2oo*\u0006\u0010,k+flM%m31\u0000\u007fq,hkS(3v?-\u000fK3*99lQ(-(j\u0011E0h?V";
        objectArray[73] = "R\u001c\u0014+!t\u0005X\u0003~X\u0154i\u001a\b5:6\u0013\u001f\u0003/4";
        objectArray[74] = "4Y[TH\u0005,O^A8\u0012PRQFY\u0003oW\u001eQJ><NKM\u0005\u00019\u0001\\^8";
        objectArray[75] = "6>0P.9w&&\u0013Smj\"/\u0007\u0004:4uwkj22\"p\u0001c35";
        objectArray[76] = "pR\u0006:v\"'\u0016\u0011o\u000f\u01d0KT\u001a$m`1Q\u0011>c";
        objectArray[77] = "Tc]BrS\u0003'J\u0017\u000bDoaA\u0012pQT!\u0001Bp-P%\u0004Ww\u0016\u0010eTW\u000b";
        objectArray[78] = "\u0006W!\u0018\b]Y\u000b8\u00059]^\u0005\"\u0014n\r\u0006Wzx\u0000\fX\bw\u0016_PA\u0015";
        objectArray[79] = "yjQ_uc..F\n\f\u0294BlMAn!8iF[`";
        objectArray[80] = "\u0010\u000b^\u001f\"\u0005\u0016\u0019]\u0016\u001e\u0451o\u0014Q\u001cr\u0006P\u0012C\u001f{";
        objectArray[81] = "q\u0014\u0006ZE`&P\u0011\u000f<\u01f3J\u0015\u0010ZMsuH\u0013Q@\u001e";
        objectArray[82] = "\u0015/9\u0018\u0010\u000e\u0010+/[,\u0015\u001e# \u001cP\u0002\t\u0017,\u001bP\u000e\u0015#:gK\u0010\u0012t/_O\u0012B!A\n\\\u0006Ot#\u0007]\u0012OL";
        objectArray[83] = "Ap$\u0001\tH\u001b)8Q4\u0572{*/TEDDw,_H)";
        objectArray[84] = "YqvaV@\u0007f2>9@^s01CB95>6HC\u0006h==E.YqvaV@\u0007f2>9";
        objectArray[85] = "BLur\u001b\u0018N\u0000<# \u000e_\u001f) wY\u0005OuL[\u0007R\t./[[T\u001d";
        objectArray[86] = "Ku.WU\u001a\u001b#-\u0013m\u02ed+s4]RIK+kJR";
        objectArray[87] = "m\u0003T\u007f\u0019xwO\u0005twgsNRxw\u007ffRJxMss\\Z\u0014\u000e}(H\bi\u001aem_4";
        objectArray[88] = "i,\u0012\u001fuNit\t\u0003\u0019E~n\u0017\tuw**OP( jrK\u0015%]~j\u000e\u0002\u0019Ys.\fRdMkk\u001bn`@/iK\u0013tXj~w\u0014'Eb~\u0019\u0014\u007f^~\u0012";
        objectArray[89] = "M)9DEZ\u0017p%\u0014x\u013ewu%\u0005C\u0006\u0016/|\u0019\u0013";
        objectArray[90] = "y%]+A\u0016##\u0007+<\u0006r~C}{\u0016\u001bxLqB\u0014!tY\u007fRxy%]+A\u0016##\u0007+<";
        objectArray[91] = "]E(_<]\u0005\u001a?_Q\u0293a\u001f(\u000e P^B+\u0005-=";
        objectArray[92] = "mX\u0001*\u001a\u0007p\u001eSs%\u0014m^D$C\u0003LE[$`\u001et@_2%\u0001h\u001bP/W\u0015n\u001fZI";
        objectArray[93] = "-(%\u001a\u007fxzl2O\u0006\u03f4\u0016)3\u001awk)t0\u0011z\u0006";
        objectArray[94] = "\u0001,J9\u0018\f\b-MTF\u000bD}\u00148t]\u0006!Nh#\u0004J|\r8\u0019\b_r\u001dT";
        objectArray[95] = "`+\u0004@{%ghHP\u001f\u01e0\u0005e\tSn6:8\nXc";
        objectArray[96] = "\u0002X]y\\\u0018\rX_\"m\u00aak\u0002R!U\u000fS\u0006Pq\u0000a";
        objectArray[97] = "n\u0001\u0019EY_?T\u0002FaY\u007fb\u0001V\u000e\\iRf\u0005\u0010VuSYX\u0013]x>";
        objectArray[98] = "{TH\u00015pf\u000f\u000b\\_qmTR\u0019_eg_UX``(HFe2y~\t\f\u0007?xj\t4";
        objectArray[99] = "\u000e\f\u0003g\u00108\u001b\u0007[aol\u000bj_w\u00142\u001dP\u001eo\u0002q";
        objectArray[100] = "^$,3n?A#.c\u000e\u04f61r'cok\u000ewht|V";
        Object[] objectArray2 = objectArray;
        objectArray[101] = "i{qv`\u0007#n,q\u0000)\u0010_\u0000\u0012G%\u0014\u0005q00[9a;%m\\";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoWalk.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoWalk.k[n] = clazz = Class.forName(AutoWalk.l[n]);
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
        Field field = AutoWalk.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoWalk.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoWalk.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = AutoWalk.l[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoWalk.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoWalk.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoWalk.o(clazz3, string2, clazz2)) != null) {
                    AutoWalk.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoWalk.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoWalk.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoWalk.D(735444511089999L, 0L);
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
        Method method = AutoWalk.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoWalk.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoWalk.C(l, l2);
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
                String string2 = AutoWalk.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = AutoWalk.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoWalk.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoWalk.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoWalk.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoWalk.D(735444511089999L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoWalk.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoWalk.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoWalk.D(735444511089999L, 0L);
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
            if (c == '\u00f3' || c == 's' || c == 'I' || c == 'a') {
                field = AutoWalk.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 's' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoWalk.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoWalk.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoWalk" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoWalk.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoWalk.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoWalk.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

