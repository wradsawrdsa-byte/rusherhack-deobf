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
import net.minecraft.class_243;
import net.minecraft.class_2708;
import net.minecraft.class_2828;
import net.minecraft.class_6373;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$179;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class TickShift
extends ToggleableModule {
    private final BooleanSetting field559;
    private final BooleanSetting invoke48;
    private float field491;
    private final NumberSetting<Integer> field397;
    private final EnumSetting<Rusherhack$179> invoke104;
    public static TickShift field189;
    private int field144;
    public boolean field521;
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
    private void field248(EventTimerSpeed object) {
        block11: {
            float f;
            block10: {
                Object object2;
                int n;
                block8: {
                    block9: {
                        long l = a ^ 0x6611131AD0AEL;
                        n = AutoEat.string85();
                        TickShift module_249EE9 = object3;
                        Object object3 = object;
                        object = module_249EE9;
                        try {
                            try {
                                object2 = object;
                                if (n == 0) break block8;
                                if (((TickShift)object2).invoke104.getValue() == Rusherhack$179.TIMER) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw TickShift.a(class_1512);
                            }
                            return;
                        }
                        catch (class_151 class_1513) {
                            throw TickShift.a(class_1513);
                        }
                    }
                    object2 = object;
                }
                try {
                    try {
                        float f2 = ((TickShift)object2).field491 - 1.0f;
                        f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                        if (n == 0) break block10;
                        if (f == false) break block11;
                    }
                    catch (class_151 class_1514) {
                        throw TickShift.a(class_1514);
                    }
                    f = 5 >> 2;
                }
                catch (class_151 class_1515) {
                    throw TickShift.a(class_1515);
                }
            }
            Object object4 = object3;
            ((EventTimerSpeed)object4).setSpeed(((TickShift)object).field491);
            ((EventTimerSpeed)object4).setOverrideTimer((boolean)f);
        }
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x3E59750853BEL;
        TickShift module_249EE9 = this;
        return String.valueOf(Math.min(module_249EE9.field144, (Integer)module_249EE9.field397.getValue()));
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void invoke40(EventUpdate var1_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 17[SWITCH]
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

    public TickShift() {
        super("TickShift", RusherhackImpl15.string74("Queue up movements while standing still"), ModuleCategory.PLAYER);
        long l = a ^ 0x4BADBE7F9763L;
        TickShift module_249EE9 = this;
        long unused0 = 0x15F041E884130F22L ^ l;
        long unused1 = 0x74F08027E716E893L ^ l;
        TickShift module_249EE92 = this;
        long unused2 = 0x166ABDEE6E27C078L ^ l;
        this.invoke104 = new EnumSetting<Rusherhack$179>("Mode", Rusherhack$179.NORMAL);
        TickShift module_249EE93 = this;
        long unused3 = 0x500689E89E27E40L ^ l;
        module_249EE92.field397 = new NumberSetting<Integer>(RusherhackImpl15.string74("I\\~^n"), (int)20, 3 >> 1, (int)100);
        TickShift module_249EE94 = this;
        long unused4 = 0x6005E269C799ABECL ^ l;
        this.invoke48 = new BooleanSetting("AutoDisable", (3 ^ 3) != 0);
        TickShift module_249EE95 = this;
        long unused5 = 0x7868883325A7F4F0L ^ l;
        this.field559 = new BooleanSetting("TickShift", (3 & 5) != 0);
        module_249EE9.field491 = 1.0f;
        field189 = module_249EE9;
        Setting[] settingArray = new Setting[4];
        settingArray[3 & 4] = this.invoke104;
        settingArray[3 >> 1] = this.field397;
        settingArray[2] = this.invoke48;
        settingArray[3] = this.field559;
        module_249EE9.registerSettings(settingArray);
    }

    private boolean field626() {
        boolean bl;
        block21: {
            block22: {
                double d;
                block19: {
                    long l = a ^ 0x192E0D11E3F5L;
                    int n = AutoEat.invoke21();
                    TickShift module_249EE9 = class_2432;
                    class_243 class_2432 = Globals.mc.field_1724.method_18798();
                    try {
                        block20: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        double d2 = class_2432.field_1352 - 0.0;
                                                        d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                                                        if (n != 0) break block19;
                                                        if (d == false) {
                                                        }
                                                        break block20;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw TickShift.a(class_1512);
                                                    }
                                                    double d3 = Math.abs(class_2432.field_1351) - 0.1;
                                                    d = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                                                    if (n != 0) break block19;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw TickShift.a(class_1513);
                                                }
                                                if (d <= 0) {
                                                }
                                                break block20;
                                            }
                                            catch (class_151 class_1514) {
                                                throw TickShift.a(class_1514);
                                            }
                                            double d4 = class_2432.field_1350 - 0.0;
                                            d = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                            if (n != 0) break block19;
                                        }
                                        catch (class_151 class_1515) {
                                            throw TickShift.a(class_1515);
                                        }
                                        if (d == false) {
                                        }
                                        break block20;
                                    }
                                    catch (class_151 class_1516) {
                                        throw TickShift.a(class_1516);
                                    }
                                    bl = PlayerUtils.getInput().hasHorizontalInput();
                                    if (n != 0) break block21;
                                }
                                catch (class_151 class_1517) {
                                    throw TickShift.a(class_1517);
                                }
                                if (!bl) break block22;
                            }
                            catch (class_151 class_1518) {
                                throw TickShift.a(class_1518);
                            }
                        }
                        d = 1.0;
                    }
                    catch (class_151 class_1519) {
                        throw TickShift.a(class_1519);
                    }
                }
                return (boolean)d;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void invoke89(EventPacket$Receive object) {
        Object object2;
        block27: {
            int n;
            block25: {
                int n2;
                block24: {
                    block21: {
                        block22: {
                            Object object3;
                            block23: {
                                long l = a ^ 0x49DC4447FB7FL;
                                n2 = AutoEat.string85();
                                TickShift module_249EE9 = object4;
                                Object object4 = object;
                                object = module_249EE9;
                                try {
                                    try {
                                        try {
                                            try {
                                                n = ((EventPacket)object4).getPacket() instanceof class_2708;
                                                if (n2 == 0) break block21;
                                                if (n == 0) break block22;
                                            }
                                            catch (class_151 class_1512) {
                                                throw TickShift.a(class_1512);
                                            }
                                            object3 = object;
                                            ((TickShift)object).field144 = 5 >> 3;
                                            if (n2 == 0) break block23;
                                        }
                                        catch (class_151 class_1513) {
                                            throw TickShift.a(class_1513);
                                        }
                                        if ((Boolean)((TickShift)object3).invoke48.getValue() == false) return;
                                    }
                                    catch (class_151 class_1514) {
                                        throw TickShift.a(class_1514);
                                    }
                                    object3 = object;
                                }
                                catch (class_151 class_1515) {
                                    throw TickShift.a(class_1515);
                                }
                            }
                            ((ToggleableModule)object3).toggle();
                            return;
                        }
                        n = ((Boolean)((TickShift)object).field559.getValue()).booleanValue();
                    }
                    try {
                        if (n2 == 0) break block24;
                        if (n == 0) {
                            return;
                        }
                    }
                    catch (class_151 class_1516) {
                        throw TickShift.a(class_1516);
                    }
                    n = ((TickShift)object).field626();
                }
                try {
                    try {
                        block26: {
                            try {
                                try {
                                    try {
                                        if (n2 == 0) break block25;
                                        if (n == 0) break block26;
                                    }
                                    catch (class_151 class_1517) {
                                        throw TickShift.a(class_1517);
                                    }
                                    n = ((TickShift)object).field144;
                                    if (n2 == 0) break block25;
                                }
                                catch (class_151 class_1518) {
                                    throw TickShift.a(class_1518);
                                }
                                if (n <= 0) return;
                            }
                            catch (class_151 class_1519) {
                                throw TickShift.a(class_1519);
                            }
                        }
                        object2 = object4;
                        if (n2 == 0) break block27;
                    }
                    catch (class_151 class_15110) {
                        throw TickShift.a(class_15110);
                    }
                    n = ((EventPacket)object2).getPacket() instanceof class_6373;
                }
                catch (class_151 class_15111) {
                    throw TickShift.a(class_15111);
                }
            }
            if (n == 0) return;
            object2 = object4;
        }
        ((EventCancellable)object2).setCancelled((5 >> 2) != 0);
    }

    @Subscribe
    private void field49(EventPacket$Send object) {
        block16: {
            Object object2;
            block17: {
                boolean bl;
                block15: {
                    int n;
                    block13: {
                        block14: {
                            long l = a ^ 0x5687C463FFB9L;
                            n = AutoEat.invoke21();
                            TickShift module_249EE9 = object3;
                            Object object3 = object;
                            object = module_249EE9;
                            try {
                                bl = (Boolean)((TickShift)object).field559.getValue();
                                if (n != 0) break block13;
                                if (!bl) break block14;
                            }
                            catch (class_151 class_1512) {
                                throw TickShift.a(class_1512);
                            }
                            return;
                        }
                        bl = ((TickShift)object).field626();
                    }
                    try {
                        try {
                            try {
                                if (n != 0) break block15;
                                if (bl) break block16;
                            }
                            catch (class_151 class_1513) {
                                throw TickShift.a(class_1513);
                            }
                            object2 = object3;
                            if (n == 0) {
                            }
                            break block17;
                        }
                        catch (class_151 class_1514) {
                            throw TickShift.a(class_1514);
                        }
                        bl = ((EventPacket)object2).getPacket() instanceof class_2828;
                    }
                    catch (class_151 class_1515) {
                        throw TickShift.a(class_1515);
                    }
                }
                if (!bl) break block16;
                object2 = object3;
            }
            ((EventCancellable)object2).setCancelled((4 ^ 5) != 0);
        }
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x36499EE1B0ADL;
        TickShift module_249EE9 = this;
        module_249EE9.field144 = 5 >> 3;
        module_249EE9.field491 = 1.0f;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x55A7;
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
                throw new RuntimeException("org/rusherhack/client/impl/TickShift", exception);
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
            TickShift.c[n2] = TickShift.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TickShift.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TickShift" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1EB2;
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
                throw new RuntimeException("org/rusherhack/client/impl/TickShift", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            TickShift.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = TickShift.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TickShift" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 26;
            case 1 -> 32;
            case 2 -> 12;
            case 3 -> 60;
            case 4 -> 2;
            case 5 -> 41;
            case 6 -> 22;
            case 7 -> 58;
            case 8 -> 53;
            case 9 -> 55;
            case 10 -> 57;
            case 11 -> 24;
            case 12 -> 50;
            case 13 -> 15;
            case 14 -> 9;
            case 15 -> 33;
            case 16 -> 3;
            case 17 -> 28;
            case 18 -> 25;
            case 19 -> 29;
            case 20 -> 11;
            case 21 -> 30;
            case 22 -> 17;
            case 23 -> 39;
            case 24 -> 23;
            case 25 -> 18;
            case 26 -> 61;
            case 27 -> 42;
            case 28 -> 1;
            case 29 -> 13;
            case 30 -> 6;
            case 31 -> 44;
            case 32 -> 56;
            case 33 -> 8;
            case 34 -> 37;
            case 35 -> 54;
            case 36 -> 14;
            case 37 -> 27;
            case 38 -> 16;
            case 39 -> 10;
            case 40 -> 51;
            case 41 -> 49;
            case 42 -> 7;
            case 43 -> 40;
            case 44 -> 48;
            case 45 -> 63;
            case 46 -> 38;
            case 47 -> 19;
            case 48 -> 0;
            case 49 -> 20;
            case 50 -> 5;
            case 51 -> 47;
            case 52 -> 4;
            case 53 -> 62;
            case 54 -> 31;
            case 55 -> 21;
            case 56 -> 35;
            case 57 -> 43;
            case 58 -> 34;
            case 59 -> 59;
            case 60 -> 52;
            case 61 -> 46;
            case 62 -> 36;
            default -> 45;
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
        TickShift.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "A\u001a\u000f\b9;A\u001a\u0018T54[Q\u0018J5!\\ L\u0012b";
        objectArray[1] = "a\u0017>\u0006W\u001fa\u0017)Z[\u0010{\\)D[\u0005|-x\u001c\t";
        objectArray[2] = Double.TYPE;
        TickShift.k[2] = "java/lang/Double";
        objectArray[3] = "\t\u0005.}|L\t\u00059!pC\u0013N9?pV\u0014?ib!";
        objectArray[4] = "\u001ciibmK\u0017fx-\u000eF\u0002`";
        objectArray[5] = "\u001f\u000e<l.]\u0003\u0014>04I\u0013\u0017u!0A\u0015\u0012/l5E\u0000\u0010u\u025a";
        objectArray[6] = Integer.TYPE;
        TickShift.k[6] = "java/lang/Integer";
        objectArray[7] = "2\t1\\d\u0012.\u00133\u0000~\u0006>\u0010x\u0011z\u000e8\u0015\"\\\u007f\n-\u0017x\u04c7";
        objectArray[8] = "\u0001\u0001w\u000b\n-\u0001\u0001`W\u0006\"\u001bJ`I\u00067\u001c;2\u0010V";
        objectArray[9] = "=\br\n6X!\u0012pV,L1\u0011;G(D7\u0014a\n%];T`P-A!TEH%T7\b@P-A!";
        objectArray[10] = "\f;\u001em2_\u0010!\u001c1(K\u0000\"W ,C\u0006'\rm!Z\ng\f7)F\u0010g\u0016!*O\u0000=\nm\u0010F\u00020\u001c1\tD\u0013<\r";
        objectArray[11] = "Im\u00042c<Uw\u0006ny(EtM\u007f} Cq\u00172p9O1$p~+Gs\u0010";
        objectArray[12] = Boolean.TYPE;
        TickShift.k[12] = "java/lang/Boolean";
        objectArray[13] = "\u00079n7\u0002F\f6\u007fxeD\u0019=\u007f3^";
        objectArray[14] = "J[*S{9AT;\u001c\u0017:OV9S;";
        objectArray[15] = "ii\u0012\u0006\t6us\u0010Z\u0013\"ep[K\u00141c5\u0006M\u000f7ou\u0012\u00069,iw\u0010I\u0015\u0010co\u0001A\u0015$";
        objectArray[16] = Float.TYPE;
        TickShift.k[16] = "java/lang/Float";
        objectArray[17] = "d>j\u0010o\u0006x$hLu\u0012h'#]r\u0001nbxJt\u001fxb@_i\u001b^8dRn";
        objectArray[18] = ">\u0012\u0004\u001c_\\5\u001d\u0015S\"D&\u001a\u001c\u001a";
        objectArray[19] = "xb\u0011J\r dx\u0013\u0016\u00174t{X\u0007\u0010'r>\u0005\u0001\u000b!~~\u0011J:;b}%\u0001\u000b!~~\u0011";
        objectArray[20] = "E6U,+AY,Wp1UI/\u001ca6FOjAg-@C*U,\u0017AG&Wp\nQ^0[l>";
        objectArray[21] = "#\u000fTe(w?\u0015V92c/\u0016\u001d(6k)\u0013Ge;r%SU.;v9\u000fVe7m(\b_.tO#\u0019F'?";
        objectArray[22] = "SU9i \u0017zl%s\"K`x5piZgk354\\|m?u \u0017[|\"o.Wo\"";
        objectArray[23] = Void.TYPE;
        TickShift.k[23] = "java/lang/Void";
        objectArray[24] = "\u0015k\u00061\u0013L\tq\u0004m\tX\u0019rO|\rP\u001fw\u00151\bT\nuO\u00c3";
        objectArray[25] = "3F\u001b;\u000fV/\\\u0019g\u0015B?_Rv\u0011J9Z\b;\u03b9";
        objectArray[26] = "}I)\u000ek}aS+RqiqP`CuawU:\u000exx{\u0015(Ex|gI+\u000etgvN\"E7E}_;L|KsO+Gvzk";
        objectArray[27] = "\\Q(B+j@K*\u001e1~PHa\u000f6mV\r<\t-kZM(B\nzGW&\u0002>";
        objectArray[28] = "\u0011\u001cVmh\u000f\u001a\u0013G\"\t\u0001\u0011\u0018Cx";
        objectArray[29] = "\u0019e\u0001 WT\u0005\u007f\u0003|M@\u0015|HmIH\u0013y\u0012 DQ\u001f9\u0000kDU\u0003e\u0003 HN\u0012b\nk\u000bu\u0019p\u0001b@@\u0014{\u0003CJE\u0003{\u0003";
        objectArray[30] = "\u0015\u0019\u001c\r_U\t\u0003\u001eQEA\u0019\u0000U@AI\u001f\u0005\u000f\rLP\u0013E\u001eUHN\u000e\u0018UMHT\r\u0004\tH\u0003e\f\u000e\u0015W}A\u0019\u0000\u001eW";
        objectArray[31] = "JmfqsNJmq-\u007fAP&q3\u007fTWW j'\u0011";
        objectArray[32] = "==G\u0003`\u001c!'E_z\b1$\u000eN}\u001b7aE[w\u0007&aTTb\f|\nVH|\u001d\u0011.NNw\u0005>.BAw";
        objectArray[33] = " )r7uX<3pkoL,0;zkD*5a7f]&upobC;(;zkD*5a7B[*5aMn@*)FibH+";
        objectArray[34] = "gn.|\u0002\u001frjv\u001a\u0005\u0010ugqv7D98'*`D7|x\"\u0011Fb;y\u001a";
        objectArray[35] = "mkZY\u000f\u001e;5\u0014^m\u001d50U\u000e*\r\\hH\u0003\u0000\r$lVZ\ncmkZY\u000f\u001e;5\u0014^m";
        objectArray[36] = "3A;Llfe\bf\u000bS 1\\z]\u00140X\u0004gP>0 \u0000y\t4^3A;Llfe\bf\u000bS";
        objectArray[37] = "( r\u0006P\u0005o*y\u0015)\u000fs#'\b~X-t\u007fdG\b*(!\u0006R\fr";
        objectArray[38] = "GXGxy.\u0006\u001aLu\u0017)\u0017Q6pm-@OXxx'L*\u000f3z}\u0018D\u0007&pq}";
        objectArray[39] = "\u0011r\u000e$\u0000n\t%\u001cxfl\u001eg (\u0002~\u001e\u001b\u001c;\u0006nOu\u0012|\u001dds";
        objectArray[40] = "\u0015\r<V\u007f3O\b:SF\u04b6(\b?I(;F\u000e:[x";
        objectArray[41] = "lmo]\u001fc6hiX&\u0478Qkg\\B6kll^\u001b";
        objectArray[42] = "Q\u0018kDy'\u000b\u001dmA@\u0265l\u001dh[./\u0002\u001bmI~";
        objectArray[43] = "5|D$c83mDy\u001c%<nbvw)<n:z&+,x\u0005\u007fz:h\u0012";
        objectArray[44] = "a\u0005\u0013V+x*\u001d\u0011\u000eK\u0150ZF\r\u000e&z\"B\u0013W,\u0014";
        objectArray[45] = "\u001aC@n\u0002wL\u001d\u000ei`kM\u0000l=\u0004wF|\u000e4\u0000gE\u0004\n*Ym+";
        objectArray[46] = "}qlsd@nu3)]Is*8z4EJ$8j0#$,'g;Br\",q]";
        objectArray[47] = "#'\rb>\n6|W?A\u0010 v\n#=\u00077B\u0006$=\u000b+v\u0010X/\u0007r'\u0013=\"\u0007r{k7(P-cQ1<U&\u0019";
        objectArray[48] = "(\bI\\!hr\rOY\u0018\u0184\u0015XHCubm\\V\u001a\u007f";
        objectArray[49] = "h\u0010\bbz)jEOcB60C\u0017`\u0015aj\u0013J\f{\"<\u0013\u0016bs76\u001f";
        objectArray[50] = "${rbBB7k,9z~\fP\b\u001a>8${rbBB7k,9";
        objectArray[51] = "\u000f\u001bh\u0000\u0000\fRH$\u0003>\f\u0007V\u001e\nX\u001c\u0007N1\u000eRwZK.\u0013X\u0016\fE%\u0005>\u0018\u0003\u00105\u0019\u0004\u001e\u0017\u0015>c";
        objectArray[52] = "K^~.p\fI\u000b9/H\u0013\u0013\ra,\u001fDI]=@q\u0007\u001f]`.y\u0012\u0015Q";
        objectArray[53] = "t\u0012$o&w5P/bH|/\u0006Ub(y#\u000e-f6 )`i>(t \u0018m q~N\\5>%w6X+g/\u0019";
        objectArray[54] = "\bLBz\u001cOCT@\"|\u03e93\u000f\\\"\u0011MK\u000bB{\u001b#";
        objectArray[55] = "x=\u001e9\u0002*$}DdaC]Jt\u0017;\u001bx=\u001e9\u0002*$}Dd";
        objectArray[56] = "^2VY-\\M\"\b\u0002\u0015zp\u0006$2\u0015I@|XPoZP\"\u0003";
        objectArray[57] = "\u0011\u0011O\u000em[\b\u001bUZ\u0012Y\u001a\u0001r\u001f\u007fX\r\u001cY\fNC\u0012\u0010Oa\"C\f\rS\u0000tM\u0007\u001b5\u000e{\u0018\u0017\u0007\u000f\bo\u001d\u001c}";
        objectArray[58] = "3\u0017\u001c\u0002xz1B[\u0003@ekD\u0003\u0000\u001721\u0014]lyqg\u0014\u0002\u0002qdm\u0018";
        objectArray[59] = "Xy\u0005\u0014\u001c\u0003K}ZN%\u001eX!H\u001db\u000e1uT\u000bU\u0006P#Z\u0000C`Xy\u0005\u0014\u001c\u0003K}ZN%";
        objectArray[60] = "\u001b\u0019\n\u0000*\u0011\u000e\u001dRf-\u001e\t\u0010U\n\u001fNJO\tf'\u001aO\u0010H\\!\u000eJ\u001b2";
        objectArray[61] = "CpD{\u0013\u001eHx\u00161lI)k\u0002=\u0010Z\u0011=K`WeByG}S]\u00140\u001a:l";
        objectArray[62] = "XzwPE\u001c\u0002\u007fqU|\u04c2e&wT\f\u001e\u0004py_\u001a";
        objectArray[63] = "\u0019\u0006Rp\u0004wC\u0003Tu=z$WN~EwV\u0000U2D\u0013\u0019\u0017BwYaN\f\u000ev=";
        objectArray[64] = "H \u001a\u001e[nQ*\u0000J$lC0;\tIzBL\n\u0018Zs\u001fv\r\u0013X*.#\tKDm\u0014%\u001dNO\u0017";
        objectArray[65] = "c?\u0010;2\u00069:\u0016>\u000b\u04fe^?\n$4\u0013>\"\u0003\"g";
        objectArray[66] = "3skO|-ivmJE\u0192\u000e\"fQ:pjxcW?";
        objectArray[67] = "x!\u001bS|A\"$\u001dVE\u03f7E E\u0014&\u00158-\b\u0017$";
        objectArray[68] = "O\u001c$F\u0010\u001bG\u001cy\u001cr\nKNvI\u001fvCH#M\bLE\\&Fr";
        objectArray[69] = "]T$`!#\u0012I-m\u00102\u000eJ\\vh \u001f6\"y.'\u0006[pa)%c";
        objectArray[70] = ")1\u0015\n\u000fMs4\u0013\u000f6\u0551\u0014m\u0015\u000eFOu;\u001b\u0005P)";
        objectArray[71] = "! \u00119\u00068 ~E6b3z\u001e\u0015(S4hzR\"X'";
        objectArray[72] = "\u0007w\u0018P\u0003E\f}K\u0014b\u02d5gy\u0003\u0016\u001e\u0006_/JKY9\fkFV]\u0001Z\"\u001b\u0011b";
        objectArray[73] = "T}}URv\u0006ezW7{\u0002o\u0003HMz\u0019s%S^\u007f*r;RK\u001b[u8_Qz\r{3I7";
        Object[] objectArray2 = objectArray;
        objectArray[74] = "\u000b.C\fH\u0001\u0018>\u001dWp\u001c\u001e3\u001d[\u0019\u001fdc\u001c]\u001d\u0015\u001cg\u0002\u0004\u0017{";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TickShift.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                TickShift.j[n] = clazz = Class.forName(k[n]);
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
        Field field = TickShift.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TickShift.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = TickShift.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = TickShift.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TickShift.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TickShift.o(clazz3, string2, clazz2)) != null) {
                    TickShift.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TickShift.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TickShift.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TickShift.D(2007172077616536L, 0L);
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
        Method method = TickShift.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TickShift.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = TickShift.C(l, l2);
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
                clazz3 = TickShift.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TickShift.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TickShift.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        TickShift.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TickShift.D(2007172077616536L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TickShift.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TickShift.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TickShift.D(2007172077616536L, 0L);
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
            if (c == '\u00c0' || c == 'r' || c == '\u00cb' || c == '\u00d6') {
                field = TickShift.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TickShift.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TickShift.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TickShift" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TickShift.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TickShift.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(TickShift.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

