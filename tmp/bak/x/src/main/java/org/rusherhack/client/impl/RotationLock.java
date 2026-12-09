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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.WaypointManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.events.game.EventCancellableImpl18;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class RotationLock
extends ToggleableModule {
    private final BooleanSetting field135;
    private final NumberSetting<Float> invoke78;
    private final BooleanSetting invoke112;
    private final BooleanSetting field358;
    private final NumberSetting<Float> method27;
    private final BooleanSetting field140;
    private final BooleanSetting field427;
    private final NumberSetting<Integer> string52;
    private final BooleanSetting field413;
    private final NumberSetting<Integer> field433;
    private final StringSetting field46;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    public RotationLock() {
        super("RotationLock", "Lock your yaw and pitch", ModuleCategory.PLAYER);
        long l = a ^ 0x73D6D681358AL;
        long unused0 = 0x63F6E6623173EBD0L ^ l;
        long unused1 = 0x2194F7BC75260D19L ^ l;
        RotationLock module_B25C0B = this;
        long unused2 = 0x33A5C557A78CFC83L ^ l;
        this.field140 = new BooleanSetting("Yaw", (2 ^ 3) != 0);
        RotationLock module_B25C0B2 = this;
        long unused3 = 0x51CC589C91C82696L ^ l;
        module_B25C0B.field427 = new BooleanSetting("Custom", (3 & 4) != 0);
        RotationLock module_B25C0B3 = this;
        long unused4 = 0x59E980A7ADC8097DL ^ l;
        this.invoke78 = new NumberSetting<Float>("Yaw", Float.valueOf(0.0f), Float.valueOf(-180.0f), Float.valueOf(180.0f)).incremental(45.0);
        RotationLock module_B25C0B4 = this;
        long unused5 = 0x7313AE4925BC3DBAL ^ l;
        this.string52 = new NumberSetting<Integer>("Angles", (int)8, 4, (int)24).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x2E6B977FF17AL;
                    int n = AutoEat.invoke21();
                    try {
                        try {
                            bl = (Boolean)this.field427.getValue();
                            if (n != 0) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw RotationLock.a(class_1512);
                        }
                        return 3 >> 1;
                    }
                    catch (class_151 class_1513) {
                        throw RotationLock.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        RotationLock module_B25C0B5 = this;
        RotationLock module_B25C0B6 = this;
        long unused6 = 0x4A7222CCDD8AB350L ^ l;
        module_B25C0B6.field358 = new BooleanSetting("Pitch", (2 & 5) != 0);
        RotationLock module_B25C0B7 = this;
        long unused7 = 0x4EB2BBDC7C06859BL ^ l;
        module_B25C0B5.field135 = new BooleanSetting("Custom", (3 ^ 3) != 0);
        RotationLock module_B25C0B8 = this;
        long unused8 = 0x5FE91CC3303BD4DL ^ l;
        module_B25C0B7.method27 = new NumberSetting<Float>("Pitch", Float.valueOf(0.0f), Float.valueOf(-90.0f), Float.valueOf(90.0f)).incremental(1.0);
        RotationLock module_B25C0B9 = this;
        long unused9 = 0x378115A168DFA175L ^ l;
        module_B25C0B5.field433 = new NumberSetting<Integer>("Angles", (int)8, 4, (int)24).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x2F08C3A596C2L;
                    int n = AutoEat.string85();
                    try {
                        try {
                            bl = (Boolean)this.field135.getValue();
                            if (n == 0) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw RotationLock.a(class_1512);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw RotationLock.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        int n = AutoEat.string85();
        RotationLock module_B25C0B10 = this;
        long unused10 = 0x245195F2FEE5985AL ^ l;
        module_B25C0B10.field413 = new BooleanSetting("WaypointLock", (3 ^ 3) != 0);
        RotationLock module_B25C0B11 = this;
        long unused11 = 0x5F4C76DE9E760204L ^ l;
        long unused12 = 0x65959A5CF33E168AL ^ l;
        this.field46 = new StringSetting("Name", "waypoint name here").setNameVisible((3 ^ 3) != 0);
        RotationLock module_B25C0B12 = this;
        long unused13 = 0x156B46C2108A042L ^ l;
        module_B25C0B11.invoke112 = new BooleanSetting("Hard", 3 >> 2);
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.string52;
        settingArray[3 >> 1] = this.field427;
        RotationLock.e("C", (Object)this.field140, (Object)settingArray, (long)8031262069514555491L, (long)l);
        Setting[] settingArray2 = new Setting[4 ^ 5];
        settingArray2[3 ^ 3] = this.invoke78;
        RotationLock.e("C", (Object)this.field427, (Object)settingArray2, (long)8031262069514555491L, (long)l);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 >> 2] = this.field433;
        settingArray3[3 & 5] = this.field135;
        RotationLock.e("C", (Object)this.field358, (Object)settingArray3, (long)8031262069514555491L, (long)l);
        int n2 = n;
        try {
            Setting[] settingArray4 = new Setting[5 >> 2];
            settingArray4[3 & 4] = this.method27;
            RotationLock.e("C", (Object)this.field135, (Object)settingArray4, (long)8031262069514555491L, (long)l);
            Setting[] settingArray5 = new Setting[4 ^ 5];
            settingArray5[3 & 4] = this.field46;
            RotationLock.e("C", (Object)this.field413, (Object)settingArray5, (long)8031262069514555491L, (long)l);
            Setting[] settingArray6 = new Setting[4];
            settingArray6[5 >> 3] = this.field140;
            settingArray6[2 ^ 3] = this.field358;
            settingArray6[2] = this.field413;
            settingArray6[3] = this.invoke112;
            RotationLock.e("C", (Object)this, (Object)settingArray6, (long)8029906192700243832L, (long)l);
            if (!Setting.string87()) {
                AutoEat.string117(++n2);
            }
        }
        catch (class_151 class_1512) {
            throw RotationLock.a(class_1512);
        }
    }

    @Subscribe
    private void field262(EventUpdate object) {
        long l = a ^ 0x4A866B9D2C7FL;
        RotationLock module_B25C0B = object2;
        Object object2 = object;
        object = module_B25C0B;
        ((RotationLock)object).I();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void I() {
        block38: {
            CallSite callSite;
            float f;
            long l;
            block39: {
                boolean bl;
                int n;
                block35: {
                    Object object;
                    block37: {
                        RotationLock module_B25C0B;
                        block36: {
                            float f2;
                            block32: {
                                Object object2;
                                block34: {
                                    block33: {
                                        float f3;
                                        block31: {
                                            int n2;
                                            block29: {
                                                reference var5_5;
                                                block30: {
                                                    float f4;
                                                    block28: {
                                                        int n3;
                                                        block26: {
                                                            reference var0_1;
                                                            block27: {
                                                                l = a ^ 0x68DE527D13CBL;
                                                                module_B25C0B = this;
                                                                var0_1 = 360 / (Integer)module_B25C0B.string52.getValue();
                                                                var5_5 = 360 / (Integer)module_B25C0B.field433.getValue();
                                                                n = AutoEat.string85();
                                                                try {
                                                                    try {
                                                                        n3 = ((Boolean)module_B25C0B.field427.getValue()).booleanValue();
                                                                        if (n == 0) break block26;
                                                                        if (n3 == 0) break block27;
                                                                    }
                                                                    catch (class_151 class_1512) {
                                                                        throw RotationLock.a(class_1512);
                                                                    }
                                                                    f4 = ((Float)module_B25C0B.invoke78.getValue()).floatValue();
                                                                    break block28;
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw RotationLock.a(class_1513);
                                                                }
                                                            }
                                                            n3 = Math.round((float)(RotationLock.e("C", (Object)RotationLock.e("\u00c7", (Object)Globals.mc, (long)5272912946398526520L, (long)l), (long)5271630497467145042L, (long)l) / (float)var0_1)) * var0_1;
                                                        }
                                                        f4 = n3;
                                                    }
                                                    f2 = f4;
                                                    try {
                                                        try {
                                                            n2 = ((Boolean)module_B25C0B.field135.getValue()).booleanValue();
                                                            if (n == 0) break block29;
                                                            if (n2 == 0) break block30;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw RotationLock.a(class_1514);
                                                        }
                                                        f3 = ((Float)module_B25C0B.method27.getValue()).floatValue();
                                                        break block31;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw RotationLock.a(class_1515);
                                                    }
                                                }
                                                n2 = Math.round((float)(RotationLock.e("C", (Object)RotationLock.e("\u00c7", (Object)Globals.mc, (long)5272912946398526520L, (long)l), (long)5271592192339830113L, (long)l) / (float)var5_5)) * var5_5;
                                            }
                                            f3 = n2;
                                        }
                                        f = f3;
                                        try {
                                            bl = (Boolean)module_B25C0B.field413.getValue();
                                            if (n == 0) break block32;
                                            if (!bl) break block33;
                                        }
                                        catch (class_151 class_1516) {
                                            throw RotationLock.a(class_1516);
                                        }
                                        Waypoint waypoint = ((WaypointManagerImpl)((Object)RotationLock.e("C", (Object)field479.field381, (long)5272700278163490579L, (long)l))).getWaypointForCurrentServer((String)module_B25C0B.field46.getValue());
                                        object2 = waypoint;
                                        try {
                                            if (n == 0) break block34;
                                            if (object2 == null) break block33;
                                        }
                                        catch (class_151 class_1517) {
                                            throw RotationLock.a(class_1517);
                                        }
                                        float[] fArray = RotationUtils.getRotations(waypoint.getPos());
                                        f2 = fArray[3 & 4];
                                        f = fArray[5 >> 2];
                                    }
                                    object2 = module_B25C0B.field140.getValue();
                                }
                                bl = (Boolean)object2;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            if (n == 0) break block35;
                                            if (!bl) break block36;
                                        }
                                        catch (class_151 class_1518) {
                                            throw RotationLock.a(class_1518);
                                        }
                                        RotationLock.e("C", (Object)RotationLock.e("\u00c7", (Object)Globals.mc, (long)5272912946398526520L, (long)l), (float)f2, (long)5274505935570307892L, (long)l);
                                        object = RotationLock.e("C", (Object)RotationLock.e("\u00c7", (Object)Globals.mc, (long)5272912946398526520L, (long)l), (long)5274127612621614952L, (long)l);
                                        if (n == 0) break block37;
                                    }
                                    catch (class_151 class_1519) {
                                        throw RotationLock.a(class_1519);
                                    }
                                    if (object == null) break block36;
                                }
                                catch (class_151 class_15110) {
                                    throw RotationLock.a(class_15110);
                                }
                                RotationLock.e("C", (Object)RotationLock.e("C", (Object)RotationLock.e("\u00c7", (Object)Globals.mc, (long)5272912946398526520L, (long)l), (long)5274127612621614952L, (long)l), (float)f2, (long)5274173832844420057L, (long)l);
                            }
                            catch (class_151 class_15111) {
                                throw RotationLock.a(class_15111);
                            }
                        }
                        object = module_B25C0B.field358.getValue();
                    }
                    bl = (Boolean)object;
                }
                try {
                    try {
                        try {
                            if (!bl) break block38;
                            RotationLock.e("C", (Object)RotationLock.e("\u00c7", (Object)Globals.mc, (long)5272912946398526520L, (long)l), (float)f, (long)5275793466874536917L, (long)l);
                            callSite = RotationLock.e("C", (Object)RotationLock.e("\u00c7", (Object)Globals.mc, (long)5272912946398526520L, (long)l), (long)5274127612621614952L, (long)l);
                            if (n == 0) break block39;
                        }
                        catch (class_151 class_15112) {
                            throw RotationLock.a(class_15112);
                        }
                        if (callSite == null) break block38;
                    }
                    catch (class_151 class_15113) {
                        throw RotationLock.a(class_15113);
                    }
                    callSite = RotationLock.e("C", (Object)RotationLock.e("\u00c7", (Object)Globals.mc, (long)5272912946398526520L, (long)l), (long)5274127612621614952L, (long)l);
                }
                catch (class_151 class_15114) {
                    throw RotationLock.a(class_15114);
                }
            }
            RotationLock.e("C", (Object)callSite, (float)f, (long)5275724078455949672L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field460(EventCancellableImpl18 object) {
        block25: {
            Object object2;
            block29: {
                block30: {
                    int n;
                    block31: {
                        int n2;
                        block27: {
                            block26: {
                                block24: {
                                    long l = a ^ 0x3C4FA7C8CFL;
                                    n2 = AutoEat.string85();
                                    RotationLock module_B25C0B = object3;
                                    Object object3 = object;
                                    object = module_B25C0B;
                                    try {
                                        try {
                                            n = ((EventCancellableImpl18)object3).string127().equals(Globals.mc.field_1724);
                                            if (n2 == 0) break block24;
                                            if (n == 0) break block25;
                                        }
                                        catch (class_151 class_1512) {
                                            throw RotationLock.a(class_1512);
                                        }
                                        n = ((Boolean)((RotationLock)object).invoke112.getValue()).booleanValue() ? 1 : 0;
                                    }
                                    catch (class_151 class_1513) {
                                        throw RotationLock.a(class_1513);
                                    }
                                }
                                try {
                                    try {
                                        if (n2 == 0) break block26;
                                        if (n == 0) break block25;
                                    }
                                    catch (class_151 class_1514) {
                                        throw RotationLock.a(class_1514);
                                    }
                                    Object object4 = object;
                                    ((RotationLock)object4).I();
                                    n = ((Boolean)((RotationLock)object4).field140.getValue()).booleanValue() ? 1 : 0;
                                }
                                catch (class_151 class_1515) {
                                    throw RotationLock.a(class_1515);
                                }
                            }
                            try {
                                block28: {
                                    try {
                                        try {
                                            try {
                                                if (n2 == 0) break block27;
                                                if (n == 0) break block28;
                                            }
                                            catch (class_151 class_1516) {
                                                throw RotationLock.a(class_1516);
                                            }
                                            object2 = object3;
                                            if (n2 == 0) break block29;
                                        }
                                        catch (class_151 class_1517) {
                                            throw RotationLock.a(class_1517);
                                        }
                                        if (Math.abs(((EventCancellableImpl18)object2).invoke47()) > 0.0) break block30;
                                    }
                                    catch (class_151 class_1518) {
                                        throw RotationLock.a(class_1518);
                                    }
                                }
                                n = ((Boolean)((RotationLock)object).field358.getValue()).booleanValue() ? 1 : 0;
                            }
                            catch (class_151 class_1519) {
                                throw RotationLock.a(class_1519);
                            }
                        }
                        try {
                            try {
                                try {
                                    if (n2 == 0) break block31;
                                    if (n == 0) break block25;
                                }
                                catch (class_151 class_15110) {
                                    throw RotationLock.a(class_15110);
                                }
                                object2 = object3;
                                if (n2 == 0) break block29;
                            }
                            catch (class_151 class_15111) {
                                throw RotationLock.a(class_15111);
                            }
                            double d = Math.abs(((EventCancellableImpl18)object2).string144()) - 0.0;
                            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                        }
                        catch (class_151 class_15112) {
                            throw RotationLock.a(class_15112);
                        }
                    }
                    if (n <= 0) break block25;
                }
                object2 = object3;
            }
            ((EventCancellable)object2).setCancelled(5 >> 2);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7877;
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
                throw new RuntimeException("org/rusherhack/client/impl/RotationLock", exception);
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
            RotationLock.c[n2] = RotationLock.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RotationLock.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RotationLock" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7DE0;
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
                throw new RuntimeException("org/rusherhack/client/impl/RotationLock", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RotationLock.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RotationLock.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RotationLock" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 21;
            case 1 -> 58;
            case 2 -> 60;
            case 3 -> 5;
            case 4 -> 31;
            case 5 -> 27;
            case 6 -> 1;
            case 7 -> 26;
            case 8 -> 37;
            case 9 -> 47;
            case 10 -> 30;
            case 11 -> 40;
            case 12 -> 3;
            case 13 -> 51;
            case 14 -> 23;
            case 15 -> 52;
            case 16 -> 16;
            case 17 -> 57;
            case 18 -> 32;
            case 19 -> 17;
            case 20 -> 0;
            case 21 -> 19;
            case 22 -> 25;
            case 23 -> 9;
            case 24 -> 39;
            case 25 -> 49;
            case 26 -> 34;
            case 27 -> 15;
            case 28 -> 12;
            case 29 -> 4;
            case 30 -> 63;
            case 31 -> 29;
            case 32 -> 28;
            case 33 -> 42;
            case 34 -> 46;
            case 35 -> 48;
            case 36 -> 54;
            case 37 -> 59;
            case 38 -> 35;
            case 39 -> 43;
            case 40 -> 20;
            case 41 -> 38;
            case 42 -> 36;
            case 43 -> 14;
            case 44 -> 18;
            case 45 -> 10;
            case 46 -> 33;
            case 47 -> 7;
            case 48 -> 13;
            case 49 -> 41;
            case 50 -> 62;
            case 51 -> 6;
            case 52 -> 2;
            case 53 -> 22;
            case 54 -> 56;
            case 55 -> 50;
            case 56 -> 61;
            case 57 -> 45;
            case 58 -> 11;
            case 59 -> 44;
            case 60 -> 53;
            case 61 -> 8;
            case 62 -> 24;
            default -> 55;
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
        RotationLock.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "I\u0001P#AKU\u001bR\u007f[_E\u0018\u0019n_WC\u001dC#ZSV\u001f\u0019\u040b";
        objectArray[1] = "$/G\u0010\u0010z85EL\nn(6\u000e]\r}.sS[\u0016{\"3G\u0010 `$1E_\f\\.)TW\fh";
        objectArray[2] = "i1i+xRu+kwbFe( feUcm}`~So-i+YBr7gkm";
        objectArray[3] = "0\u000euQ\u0012\u001b\u00197iK\u0010G\u0003#yH[V\u00040\u007f\r\u0006P\u001f6sM\u0012\u001b8'nW\u001c[\fy";
        objectArray[4] = Void.TYPE;
        RotationLock.k[4] = "java/lang/Void";
        objectArray[5] = "F\u0018)M\u00186Z\u0002+\u0011\u0002\"J\u0001`\u0000\u00051LD=\u0006\u001e7@\u0004)M$6D\b+\u00119&]\u001e'\r\r";
        objectArray[6] = "\u00163\u0011\u0017w-\u001d<\u0000X\u0010/\b7\u0000\u0013+";
        objectArray[7] = Integer.TYPE;
        RotationLock.k[7] = "java/lang/Integer";
        objectArray[8] = "0IS(s~,SQtij<P\u001aemb:U@(`{6\u0015Rc`\u007f*IQ(ld;NXc/F0_Ajd";
        objectArray[9] = "$$A:\u001au\r\u001d] \u0018)\u0017\tM#S8\u0010\u001aKf\u000e>\u000b\u001cG&\u001au,\rZ<\u00145\u0018S";
        objectArray[10] = "H.\u007f\u007f \u0002H.h#,\rReh=,\u0018U\u0014:d|";
        objectArray[11] = "(Z5,oy4@7pum$C|aqe\"F&,||.\u0006'k3{.F6mj\"\u0010A<fr{\u0004G<vxb3`3ly`\"Z\u0010cni";
        objectArray[12] = " .k\u00025\u0017+!zMH\u000f8&s\u0004";
        objectArray[13] = "(GwB1:4]u\u001e+.$^>\u000f/&\"[dB*\"7Y>\u0274";
        objectArray[14] = "#\u0014\u0012B\u0018l?\u000e\u0010\u001e\u0002x/\r[\u000f\u0006p)\b\u0001B\u000bi%H\u0013\t\u000bm9\u0014\u0010B\u0007v(\u0013\u0019\tDT#\u0002\u0000\u0000\u000fZ-\u0012\u0010\u000b\u0005k5";
        objectArray[15] = "\\1k-\u0017IW>zb\u007fIY1i";
        objectArray[16] = Float.TYPE;
        RotationLock.k[16] = "java/lang/Float";
        objectArray[17] = Boolean.TYPE;
        RotationLock.k[17] = "java/lang/Boolean";
        objectArray[18] = "\u00157n#/^\u001e8\u007flC]\u0010:}#o";
        objectArray[19] = "!\u0013)1i`=\t+mst-\n`|tg+O=zoa'\u000f)1Ha<\b xHp:\u0015'q|";
        objectArray[20] = Double.TYPE;
        RotationLock.k[20] = "java/lang/Double";
        objectArray[21] = ".v<I\u0018\u00030~&\u0006P\u0003*t>AY\u0018jU%GZ\u0013%y\u0019]F\u0006(~/Z";
        objectArray[22] = "Dcfd(lXyd82xHz/)6pN\u007fud;iB?g/;m^cdd9vF|`$>7Jcfd\nuJhd8\b|Mts/4zN";
        objectArray[23] = "-w%\ta\u0012&x4F\u0000\u001c-s0\u001c";
        objectArray[24] = "<w\u001b9-f<w\fe!i&<\f{!|!M\\&p";
        objectArray[25] = ";\u001e$$K\\;\u001e3xGS!U3fGF&$g>\u0010";
        objectArray[26] = "\u001d4(k%}\u001d4?7)r\u0007\u007f?))g\u0000\u000emwq#";
        objectArray[27] = "}Y1\u0003I0aC3_S$q@xNW,wE\"\u0003R(bGx\u051a";
        objectArray[28] = "X\tkPAcD\u0013i\f[wT\u0010\"\u001d_\u007fR\u0015xPRf^U\u007f\u0007@bR\u0016\"\tRoG\u0014e\u0010G8`\u001au\u000e\\\u007fY\u000f";
        objectArray[29] = "-\u0010z-la&\u001fkb\u000fl3\u0019";
        objectArray[30] = "|^*PHi`D(\fR}pGc\u001dVuvB9P[lz\u00028\nSp`\u0002\u001f\u0011N}gE\"\u0010ohz@>";
        objectArray[31] = "\u0015]&WSS\u0015]1\u000b_\\\u000f\u00161\u0015_I\bg`M\r";
        objectArray[32] = "Ey";
        objectArray[33] = "L\u0006-\u0017SaP\u001c/KIu@\u001fdZM}F\u001a>\u0017@dJZ\rUNvB\u00189";
        objectArray[34] = "3clM\u001aa/yn\u0011\u0000u?z%\u0000\u0004}9\u007f\u007fM\u0437";
        objectArray[35] = "\u0019z#{1E\u0005`!'+Q\u0015cj6/Y\u0013f0{*]\u0006dj05U\u0018|7{$Q\u001bmj\u0382";
        objectArray[36] = "\u0006\u0003JTD~\u001a\u0019H\b^j\n\u001a\u0003\u0019Yy\f_H\fSe\u001d_Y\u0003FnG4[\u001fX\u007f*\u0010C\u0019Sg\u0005\u0010O\u0016S";
        objectArray[37] = "jiu\u0017#3|pk&\u03c9K7=0\u001b'50|jC";
        objectArray[38] = "h`\u007f%\u0007gja\u007f\"jc=rM3\u0000Q<bj/\fe*\u001e($\u0018n,}|/\u000f1Q$i>\u000f3o#rv\u001a\n";
        objectArray[39] = "#@Yr6P)]Y{[\u0512DT\u0007pa\u0000.F\u0001lf:";
        objectArray[40] = "mFy\u0001\u0001;hMh\u0018k~8Gt\u0013,nQ\u001e3\u0003\u00070hAdBQ\u0000mFy\u0001\u0001;hMh\u0018k";
        objectArray[41] = "0t\u0012\\p(2u\u0012[\u001d*dv%^y8d\n\u0014Wm+p;@It?\t";
        objectArray[42] = "(OS\u0017#\u0002\"RS\u001eN\u024cO[\r\u0015tR%I\u000b\tsh";
        objectArray[43] = "\b?`v~[Tt`5\u001e\u01739;'7r\u0007\u0000dpv$7";
        objectArray[44] = "\u000f| \"\u0012]T\u007f09)X\u0002\u007f1.EjT=mt\u0016=\u0005=35\u0019]\u0013`?-)\u0007\u0010s4p\u0017\u0000\u000b;!I";
        objectArray[45] = "H9\n\u007f\rVT0]6kZD*\u0007i\u0007h\u0012h[3T?Ch\u0005r[_U5\tjk\u0005V&\u00027U\u0002Mn\u0017\u000e";
        objectArray[46] = ":%dP)P=hvQMD60\u007fG$H\u000f>\u007fW .;)cC1\u0015,9qOM";
        objectArray[47] = "\f\u0001cXn\u0014\u000fMc\r\u0000\t\u0019AB\tf\u0019\u0019Ym\rlr\u001eCq\t|I\tSc\u0005\u0000H\u000bMlY>O\u0010\u0005y`";
        objectArray[48] = "}|\u001fO\u0010Ike\u0001~\u00051&&\u000e\u001e\u0016\bg'\u0014\u0013l\u000e(|\u0005\u0004UO)f\b~";
        objectArray[49] = "B&\u001c>`\u001cT?\u0002\u000f\u0218d\u001d0[},\u000fT5\u001ej";
        objectArray[50] = "\u001b\n&.Ia\u001c\u00194$-r$K )\u001d.\u0014\u0016!1\u0017^\u0014\u0002$d]nI\u0003<n-";
        objectArray[51] = "(\u0014gtV\u001ay\u0000{rf/]$V\u0006<w(\u0014gtV\u001ay\u0000{r";
        objectArray[52] = "H\f.7\u001d^\u0013\u000f>,&[E\u000f?;Ji\u0014Bam\u001a>I\u001c2-@WU\u0015ed&";
        objectArray[53] = ":\u00008\u0018f'8\u00018\u001f\u000b\u0391\u0003\u0014/\u000bb68\u0003?\u0019nJ";
        objectArray[54] = "+\"\f/\u0010*,o\u001e.t*)4\u000e83:@:\r-\u001d({-\u001d?\u0011T+\"\f/\u0010*,o\u001e.t";
        objectArray[55] = "(X8'pO4Qon\u0016C$K51zqr\tik(&#\t7*&F5T;2\u0016\u001c6G0o(\u001b-\u000f%V";
        objectArray[56] = "WK\u000f\bw[AR\u00119\u03c8#\b]HK;HAX\r\\";
        objectArray[57] = "#n0&PKjku1`A~xw9\u0005M~od0`M\"\u007f7n\n_$c0T[]%a=?\u0012X`v\r";
        objectArray[58] = "mb\u001f>}:6a\u000f%F?`a\u000e2*\r6#RhxZg#\f)v:q~\u00001F`rm\u000blxgi%\u001eU";
        objectArray[59] = "\f5\u001a0qw\u000fiS3\u0016e\u0003(3nm\n\n6Zbz2U?Qs\u0016";
        objectArray[60] = "\n>\u001a\u001cU\u001e\u001a6\u001a\rhM\u0007=I\u001f6J\u0007'Mc\u0002\u001d\u0001&\u0010\u0003\u0014@\r> ";
        objectArray[61] = "\u0006\u0000\u0015/X\u0012\u0010\u0019\u000b\u001e\u03c3j[TP#\\\u0014\\\u0015\n{";
        objectArray[62] = "5L@Q\u0017y|I\u0005F'icM#B\\sdP\u0019B[c\u000e\\\rGF\"hS\u0018JC\u00125L@Q\u0017y|I\u0005F'";
        objectArray[63] = "?.^\"LZ=pE/*\u03a8Xy\t.A\u0006b{W5L";
        objectArray[64] = "CNh k*A\u0010s-\r\u01e6$\u001cc1`wH\u001bm)r\u0010";
        objectArray[65] = "\u00000\u001b%\u00196\u00174\u001f&`&n\u007f\u0018gPz^\"\u0019\u007fZ\n^6\u001c*\u0010:\u00037\u0004 `";
        objectArray[66] = "6J%x\u0017| S;I\u04be\u0004k\u001e`t\u0013zl_:,";
        objectArray[67] = "M4#X\u0013%[-=i\u0477]\u0012\"d\u001b_6['!\f";
        objectArray[68] = ".Rt)`98Kj\u0018\u0257AqD3j,*8Av}";
        objectArray[69] = "5\u007f|D\u0018)5h)B##;b Itte5x%C2+d\u007fE\u00181;\u007f";
        objectArray[70] = "/\u0006x\u0015>\u0006&GvJ^U&\u0005I\u001fdPvD#\rbLq~$H2\u0006v\u00146N.\u0001L";
        objectArray[71] = "\u0011]k$\u0017j\rT<mqn\tOo1\n\u0003\u001fRv;\b2KLo/qi\u000eJo)J~\u001eXcU";
        objectArray[72] = "$B~.##._~'N\u04ecCZu-?/*F|zvI";
        objectArray[73] = "\u001fgq}^K\u001al`d4\u0011E~_kP\rN\u0002<8I\u001c\u0013;co\bJ#";
        objectArray[74] = "0\u0002z <\u0000?_ +\u0006\u0001cQ\"=z\u0016te.:z\u001ahQ8F8\u0011|Z>%l\u001ak\u0005C|y\u000bk\u0007}{bC~>";
        objectArray[75] = "\r=K0g\u0003\n3S\"\u0000\u0000\u0002-n4q\u0017\b0W!N\b\u0015\u001aL'z\u0002\t-j0z\u0011\u0002+1my\u0012_!\u00010x\nUQS<qV\b,P`8Uo";
        objectArray[76] = "-Qr\"xFq\u001ara\u0018\u03e0\u001cU5ct\u001a%\nb\"\"*";
        objectArray[77] = "!B\u000fYc\u0005(\u0003\u0001\u0006\u0003E%GXR\u0003U|XB\u000ecC!TZ>>\u0005?V\u000e\u0007aR~\u0000>";
        objectArray[78] = "\u0016\u001ec~\u0004\u0010\u0006\u0016co9S\u0016\u001e$l~C\u007f\u0010gcE\u001d\u001f\u0006:o]-\u0016\u001ec~\u0004\u0010\u0006\u0016co9";
        objectArray[79] = "=\u0007ob)LaLo!I\u0443\f\u0003(#%\u00105\\\u007fbs 6Ab;p\u001e1Z*.I";
        objectArray[80] = "2_h1\tWi\\x*2R?\\y=^`i\u001e%g\u000f78\u001e{&\u0002W.Cw>2";
        objectArray[81] = " 2 :9\u000e*m%mX\u0007!!\u001b?=\u0011\u0012<&72\u0018!]7( \u00150f 82\u0019L12+4\u001d>;m.c|";
        objectArray[82] = "g<y\u000e\u001d\u0001q%g?\u046fy:h<\u0002\u0019\u0007=)fZ";
        objectArray[83] = "\\Hc#H-\u0007Ks8s(QKr/\u001f\u001a\u0007\t.uOMV\tp4C-@T|,s";
        objectArray[84] = "\u001fe['\u001fU\u001d+[`fV\u0011f1~\u001aP\u0000{\f\u007f\u001d9\u0018xZr\n\u0001GqQcf\\\u0006u\biXH@a\n\u0019";
        objectArray[85] = "8q\u000e\u0002-H.h\u00103\u012b0e%K\u000e)Nbd\u0011V";
        objectArray[86] = "3GH@B_%^Vq\u007f'mSB\u0014\u0007\u0019jH\n\u0001>";
        objectArray[87] = "\u0018F(\u001fV_\f]+\n-Q\u0015'z\u0010\u0015UECz\u0007@S";
        objectArray[88] = "wQ70V\u001daH)\u0001\u015ae*\u0005r<R\u001b-D(d";
        Object[] objectArray2 = objectArray;
        objectArray[89] = "\u0011\u000e\u001a4\b~\u0007\u0017\u0004\u0005\u0096\u0006\u0019\n\u001di\u0015t\u0013U\u0018>";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RotationLock.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                RotationLock.j[n] = clazz = Class.forName(k[n]);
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
        Field field = RotationLock.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RotationLock.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = RotationLock.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = RotationLock.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RotationLock.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RotationLock.o(clazz3, string2, clazz2)) != null) {
                    RotationLock.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RotationLock.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RotationLock.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RotationLock.D(1675538431689267L, 0L);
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
        Method method = RotationLock.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RotationLock.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = RotationLock.C(l, l2);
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
                clazz3 = RotationLock.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RotationLock.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RotationLock.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        RotationLock.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RotationLock.D(1675538431689267L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RotationLock.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RotationLock.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RotationLock.D(1675538431689267L, 0L);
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
            if (c == '\u00c7' || c == 'A' || c == '\u00fb' || c == '\u00e1') {
                field = RotationLock.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RotationLock.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'C' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RotationLock.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RotationLock" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RotationLock.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RotationLock.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RotationLock.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

