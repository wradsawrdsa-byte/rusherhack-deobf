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
import net.minecraft.class_1656;
import net.minecraft.class_2596;
import net.minecraft.class_2743;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl44;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$311;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Flight
extends ToggleableModule {
    private final NumberSetting<Double> field438;
    private final NumberSetting<Float> decrypt;
    private final BooleanSetting string13;
    private int field511;
    private final NumberSetting<Double> field235;
    private final NumberSetting<Float> string119;
    private final BooleanSetting field150;
    private final BooleanSetting field432;
    private double field116;
    private int field190;
    private final EnumSetting<Rusherhack$311> field58;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    public Flight() {
        super(RenderImpl7.field245("Vsyxxk"), RusherhackImpl26.field571("knT\"AkFg\\rc\\r`DpI"), ModuleCategory.MOVEMENT);
        long l = a ^ 0x77785EB22D16L;
        long unused0 = 0x289F3A78F930B10AL ^ l;
        long unused1 = 0x56A2B5E098E73701L ^ l;
        Flight module_812EEF = this;
        long unused2 = 0x6CF206748BFE0488L ^ l;
        this.field58 = new EnumSetting<Rusherhack$311>(RenderImpl7.field245("]ptz"), Rusherhack$311.NORMAL);
        Flight module_812EEF2 = this;
        long unused3 = 0x113049D12DBEFFF5L ^ l;
        module_812EEF.string119 = new NumberSetting<Float>("Flight", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(10.0f)).incremental(0.1);
        Flight module_812EEF3 = this;
        long unused4 = 0x7498AE5E47532403L ^ l;
        this.decrypt = new NumberSetting<Float>(RenderImpl7.field245("Iumdvs~|L`zu{"), Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(10.0f)).setVisibility(() -> {
            long l = a ^ 0x42AFEB26AF90L;
            try {
                if (this.field58.getValue() == Rusherhack$311.NORMAL) {
                    return (2 ^ 3) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Flight.a(class_1512);
            }
            return false;
        });
        Flight module_812EEF4 = this;
        Flight module_812EEF5 = this;
        long unused5 = 0x3D1D91BA744114C3L ^ l;
        module_812EEF5.field432 = new BooleanSetting("Fly like a bird", (2 ^ 3) != 0);
        Flight module_812EEF6 = this;
        long unused6 = 0x28FBAEB7AE850D77L ^ l;
        module_812EEF4.field150 = new BooleanSetting(RenderImpl7.field245("RprYyg"), (3 & 5) != 0).setHidden((3 >> 1) != 0);
        Flight module_812EEF7 = this;
        long unused7 = 0x4F7A1D8A8DEF63CBL ^ l;
        module_812EEF6.string13 = new BooleanSetting(RusherhackImpl26.field571("<enc:6d9020e6>"), (2 & 5) != 0);
        Flight module_812EEF8 = this;
        long unused8 = 0x5BCA61E376347B9CL ^ l;
        module_812EEF4.field438 = new NumberSetting<Double>(RenderImpl7.field245("L`zu{"), 1.0, 0.0, 2.0).incremental(0.05);
        Flight module_812EEF9 = this;
        long unused9 = 0x3E976494D2FE6A0FL ^ l;
        module_812EEF4.field235 = new NumberSetting<Double>(RusherhackImpl26.field571("<enc:4a3d0660>"), 2.0, 1.0, 10.0).incremental(0.1);
        this.field116 = 0.0;
        this.field190 = 2 & 5;
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.field438;
        settingArray[2 ^ 3] = this.field235;
        this.string13.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[3 >> 2] = this.field150;
        this.field432.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5];
        settingArray3[3 >> 2] = this.field58;
        settingArray3[2 ^ 3] = this.string119;
        settingArray3[2] = this.decrypt;
        settingArray3[3] = this.field432;
        settingArray3[4] = this.string13;
        this.registerSettings(settingArray3);
    }

    /*
     * Exception decompiling
     */
    private double invoke29() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 7[SWITCH]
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

    @Override
    public String getMetadata() {
        long l = a ^ 0x6F3C3C9D4EABL;
        return this.field58.getDisplayValue();
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field459(EventMove var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 15[SWITCH]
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

    @Subscribe(stage=Stage.POST, priority=-100)
    private void string53(EventPacket$Receive eventPacket$Receive) {
        block13: {
            int n;
            Flight module_812EEF;
            block15: {
                Setting[] settingArray;
                block14: {
                    block12: {
                        long l = a ^ 0x60F8227DAF24L;
                        settingArray = ElytraFly.field22();
                        module_812EEF = class_25962;
                        class_2596<?> class_25962 = eventPacket$Receive.getPacket();
                        try {
                            try {
                                n = class_25962 instanceof class_2743;
                                if (settingArray == null) break block12;
                                if (n != 0) {
                                }
                                break block13;
                            }
                            catch (class_151 class_1512) {
                                throw Flight.a(class_1512);
                            }
                            n = ((class_2743)class_25962).method_11818();
                        }
                        catch (class_151 class_1513) {
                            throw Flight.a(class_1513);
                        }
                    }
                    try {
                        try {
                            if (settingArray == null) break block14;
                            if (n == Globals.mc.field_1724.method_5628()) {
                            }
                            break block13;
                        }
                        catch (class_151 class_1514) {
                            throw Flight.a(class_1514);
                        }
                        n = eventPacket$Receive.isCancelled() ? 1 : 0;
                    }
                    catch (class_151 class_1515) {
                        throw Flight.a(class_1515);
                    }
                }
                try {
                    if (settingArray == null) break block15;
                    if (n != 0) break block13;
                }
                catch (class_151 class_1516) {
                    throw Flight.a(class_1516);
                }
                n = 4;
            }
            Flight module_812EEF2 = module_812EEF;
            module_812EEF2.field116 = 0.0;
            module_812EEF2.field190 = n;
        }
    }

    private double field118(double d) {
        double d2;
        block11: {
            Flight module_812EEF;
            block12: {
                double d3;
                double d4;
                block13: {
                    block14: {
                        long l = a ^ 0x64B71FFB66F6L;
                        d2 = d;
                        Setting[] settingArray = ElytraFly.field22();
                        try {
                            try {
                                try {
                                    module_812EEF = this;
                                    if (settingArray == null) break block11;
                                    if (((Boolean)module_812EEF.string13.getValue()).booleanValue()) {
                                    }
                                    break block12;
                                }
                                catch (class_151 class_1512) {
                                    throw Flight.a(class_1512);
                                }
                                double d5 = this.field116 - d;
                                d4 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                if (settingArray == null) break block13;
                            }
                            catch (class_151 class_1513) {
                                throw Flight.a(class_1513);
                            }
                            if (d4 > 0) {
                            }
                            break block14;
                        }
                        catch (class_151 class_1514) {
                            throw Flight.a(class_1514);
                        }
                        d = this.field116;
                    }
                    d4 = (double)PlayerUtils.getInput().hasHorizontalInput();
                }
                if (d4 != false) {
                    d += (Double)this.field438.getValue() / 20.0;
                } else {
                    this.field116 = d2;
                    return d2;
                }
                if (d3 > (Double)this.field235.getValue()) {
                    d = (Double)this.field235.getValue();
                }
                this.field116 = d;
                return d;
            }
            module_812EEF = this;
        }
        module_812EEF.field116 = d2;
        return d;
    }

    @Override
    public void onDisable() {
        class_746 class_7462;
        block2: {
            Flight module_812EEF;
            block3: {
                long l = a ^ 0x48802957A899L;
                Setting[] settingArray = ElytraFly.field22();
                module_812EEF = class_16562;
                try {
                    class_7462 = Globals.mc.field_1724;
                    if (settingArray == null) break block2;
                    if (class_7462 != null) break block3;
                }
                catch (class_151 class_1512) {
                    throw Flight.a(class_1512);
                }
                return;
            }
            module_812EEF.field190 = 5 >> 3;
            module_812EEF.field116 = ((Float)module_812EEF.string119.getValue()).floatValue();
            class_7462 = Globals.mc.field_1724;
        }
        class_1656 class_16562 = class_7462.method_31549();
        Globals.mc.field_1761.method_2920().method_8382(class_16562);
        class_16562.method_7248(0.05f);
        Globals.mc.field_1724.method_18800(0.0, 0.0, 0.0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void invoke23(EventUpdate object) {
        block26: {
            class_746 class_7462;
            block28: {
                int n;
                block27: {
                    Setting[] settingArray;
                    long l;
                    block25: {
                        block23: {
                            block24: {
                                block21: {
                                    block22: {
                                        l = a ^ 0x2DB8911E4783L;
                                        settingArray = ElytraFly.field22();
                                        Flight module_812EEF = object2;
                                        Object object2 = object;
                                        object = module_812EEF;
                                        try {
                                            try {
                                                n = RusherhackImpl44.string72.method35();
                                                if (settingArray == null) break block21;
                                                if (n == 0) break block22;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Flight.a(class_1512);
                                            }
                                            Object object3 = object;
                                            ((Flight)object3).field116 = 0.0;
                                            ((Flight)object3).field190 = 4;
                                            return;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Flight.a(class_1513);
                                        }
                                    }
                                    n = ((Flight)object).field190;
                                }
                                try {
                                    try {
                                        if (settingArray == null) break block23;
                                        if (n <= 0) break block24;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Flight.a(class_1514);
                                    }
                                    ((Flight)object).field190 -= 5 >> 2;
                                    return;
                                }
                                catch (class_151 class_1515) {
                                    throw Flight.a(class_1515);
                                }
                            }
                            n = ((Boolean)((Flight)object).field432.getValue()).booleanValue() ? 1 : 0;
                        }
                        try {
                            try {
                                if (settingArray == null) break block25;
                                if (n == 0) break block26;
                            }
                            catch (class_151 class_1516) {
                                throw Flight.a(class_1516);
                            }
                            n = Globals.mc.field_1724.method_24828() ? 1 : 0;
                        }
                        catch (class_151 class_1517) {
                            throw Flight.a(class_1517);
                        }
                    }
                    try {
                        try {
                            try {
                                if (settingArray == null) break block27;
                                if (n != 0) break block26;
                            }
                            catch (class_151 class_1518) {
                                throw Flight.a(class_1518);
                            }
                            ((Flight)object).field511 += 5 >> 2;
                            class_7462 = Globals.mc.field_1724;
                            if (settingArray == null) break block28;
                        }
                        catch (class_151 class_1519) {
                            throw Flight.a(class_1519);
                        }
                        n = class_7462.field_6012 % 20;
                    }
                    catch (class_151 class_15110) {
                        throw Flight.a(class_15110);
                    }
                }
                try {
                    if (n == 0) {
                        ((Flight)object).field511 = 3 & 4;
                    }
                }
                catch (class_151 class_15111) {
                    throw Flight.a(class_15111);
                }
                class_7462 = Globals.mc.field_1724;
            }
            class_7462.method_18800(Globals.mc.field_1724.method_18798().field_1352, ((Flight)object).invoke29(), Globals.mc.field_1724.method_18798().field_1350);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x56A2;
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
                throw new RuntimeException("org/rusherhack/client/impl/Flight", exception);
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
            Flight.c[n2] = Flight.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Flight.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Flight" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x41D6;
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
                throw new RuntimeException("org/rusherhack/client/impl/Flight", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Flight.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Flight.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Flight" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 10;
            case 1 -> 27;
            case 2 -> 2;
            case 3 -> 14;
            case 4 -> 8;
            case 5 -> 34;
            case 6 -> 3;
            case 7 -> 56;
            case 8 -> 58;
            case 9 -> 9;
            case 10 -> 40;
            case 11 -> 16;
            case 12 -> 62;
            case 13 -> 0;
            case 14 -> 36;
            case 15 -> 19;
            case 16 -> 45;
            case 17 -> 42;
            case 18 -> 7;
            case 19 -> 25;
            case 20 -> 46;
            case 21 -> 37;
            case 22 -> 32;
            case 23 -> 51;
            case 24 -> 30;
            case 25 -> 60;
            case 26 -> 29;
            case 27 -> 53;
            case 28 -> 49;
            case 29 -> 50;
            case 30 -> 35;
            case 31 -> 38;
            case 32 -> 17;
            case 33 -> 61;
            case 34 -> 4;
            case 35 -> 54;
            case 36 -> 26;
            case 37 -> 33;
            case 38 -> 59;
            case 39 -> 1;
            case 40 -> 44;
            case 41 -> 6;
            case 42 -> 13;
            case 43 -> 21;
            case 44 -> 52;
            case 45 -> 11;
            case 46 -> 48;
            case 47 -> 24;
            case 48 -> 57;
            case 49 -> 18;
            case 50 -> 22;
            case 51 -> 41;
            case 52 -> 47;
            case 53 -> 31;
            case 54 -> 23;
            case 55 -> 39;
            case 56 -> 28;
            case 57 -> 20;
            case 58 -> 15;
            case 59 -> 43;
            case 60 -> 63;
            case 61 -> 12;
            case 62 -> 55;
            default -> 5;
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
        Flight.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "Dm2\u0005+CXw0Y1WHt{H6DN1&N-BBq2\u0005\u001cX^r\u0006N-BBq2";
        objectArray[1] = "~0w\u0000$au?fOYyf8o\u0006";
        objectArray[2] = ">\u0006jR(&\"\u001ch\u000e222\u001f#\u001f6:4\u001ayR3>!\u0018#\u0207";
        objectArray[3] = "O?C\u0011n\u0000S%AMt\u0014C&\n\\p\u001cE#P\u0011u\u0018P!\nMy\u001bD(V\u0011\u0271";
        objectArray[4] = "2UrK649Zc\u0004^47Up";
        objectArray[5] = Float.TYPE;
        Flight.k[5] = "java/lang/Float";
        objectArray[6] = "\u0019\u001dZ-`D\u0005\u0007XqzP\u0015\u0004\u0013`}C\u0013ANffE\u001f\u0001Z-\\D\u001b\rXqAT\u0002\u001bTmu";
        objectArray[7] = "h!ubc:t;w>y.d8</~=b}a)e;n=ubB*s'{\"v";
        objectArray[8] = "BJ\u0015}i<ks\tgk`qg\u0019d qvt\u001f!}wmr\u0013ai<Jc\u000e{g|~=";
        objectArray[9] = Void.TYPE;
        Flight.k[9] = "java/lang/Void";
        objectArray[10] = "\u0006$\u0007|\u00013\u001a>\u0005 \u001b'\n=N1\u001f/\f8\u0014|\u00126\u0000x\u00067\u00122\u001c$\u0005|\u001e)\r#\f7]\u000b\u00062\u0015>\u0016\u0005\b\"\u00055\u001c4\u0010";
        objectArray[11] = "s+jXQLx${\u0017;Ol(p\\";
        objectArray[12] = Double.TYPE;
        Flight.k[12] = "java/lang/Double";
        objectArray[13] = Integer.TYPE;
        Flight.k[13] = "java/lang/Integer";
        objectArray[14] = "\u001d*\u000f8j\f\u0016%\u001ew\u0006\u000f\u0018'\u001c8*";
        objectArray[15] = Boolean.TYPE;
        Flight.k[15] = "java/lang/Boolean";
        objectArray[16] = "W|f1$\u000eKfdm>\u001a[e/|9\t] rz\"\u000fQ`f1\u0014\u0014Wbd~8(]zuv8\u001c";
        objectArray[17] = "{K,M\u0004]gQ.\u0011\u001eIwRe\u0000\u001aAqW?M\u001fEdUe\u00a2";
        objectArray[18] = "ZSP(\nFFIRt\u0010RVJ\u0019e\u0014ZPOC(\u0019C\\\u000fQc\u0019G@SR(\u0015\\QT[cV~ZEBj\u001d";
        objectArray[19] = "_=MPyLv\u0004QJ{\u0010l\u0010AI0\u0001k\u0003G\fm\u0007p\u0005KLyLW\u0014VVw\fcJ";
        objectArray[20] = "'#p5e\u001d;9ri\u007f\t+:9x{\u0001-?c5~\u00058=9\u01bb";
        objectArray[21] = "Z2%'vRD:?h>R^0'/7I\u001e\u0011<)4BQ=\u00003(W\\:64";
        objectArray[22] = "*T=\u001f#q*T*C/~0\u001f*]/k7n~\u0005x";
        objectArray[23] = " \u001b)b\u0000\u0015 \u001b>>\f\u001a:P> \f\u000f=!o{YO";
        objectArray[24] = "P:hXa\u001eP:\u007f\u0004m\u0011Jq\u007f\u001am\u0004M\u0000/G<";
        objectArray[25] = "B;W/Q\u0005^!UsK\u0011N\"\u001ebO\u0019H'D/B\u0000DgUwF\u001eY:\u001eoF\u0004Z&Bj\r5[,^us\u0011N\"Uu";
        objectArray[26] = "axg/\r=axps\u00012{3pm\u0001'|B!4Yb";
        objectArray[27] = "^1?x7oB+=$-{R(v5)sT-,x,wA/v\u0126";
        objectArray[28] = "\u0013=\fUP}:\u0004\u0010OR! \u0010\u0000L\u00190'\u0003\u0006\tD6<\u0005\nIP}\u001b\u0014\u0017S^=/J";
        objectArray[29] = "a[\u0001C\u00122a[\u0016\u001f\u001e={\u0010\u0016\u0001\u001e(|aDXN";
        objectArray[30] = ")}J7E\u001d5gHk_\t%d\u0003zX\u001a#!HoR\u00062!Y`G\rhJ[|Y\u001c\u0005nCzR\u0004*nOuR";
        objectArray[31] = "W\"0G\u00178K82\u001b\r,[;y\n\t$]>#G\u0004=Q~\u0010\u0005\n/Y<$";
        objectArray[32] = "HHXQv;CGI\u001e\u00175HLMD";
        objectArray[33] = "h\u001b0i\u0017ot\u000125\r{d\u0002y$\tsb\u0007#i\u0004jnG\"3\fvtG8%\u000f\u007fd\u001d$i5vf\u001025,tw\u001c#";
        objectArray[34] = ":ylt H1v};CE$p";
        objectArray[35] = "zYM\"2\fzYZ~>\u0003`\u0012Z`>\u0016gc\b:jS";
        objectArray[36] = "\u001dkr<\u0007\u0017\u0001qp`\u001d\u0003\u0011r;q\u0019\u000b\u0017wa<\u001c\u000f\u0002u;\u03d7";
        objectArray[37] = "\u000f&\u001es\u0013+\u0013<\u001c/\t?\u0003?W>\r7\u0005:\rs\b3\u00108W\u01ae";
        objectArray[38] = "v|h}\u0001<jfj!\u001b(ze!0\u001f |`{}\u00129p j%\u0016'm}!#\u001f(`k}}6?|`{\u001e\u001c?|";
        objectArray[39] = "\u001ak4k\u0004_\u0006q67\u001eK\u0016r}&\u001aC\u0010w'k\u0017Z\u001c7&1\u001fF\u00067\u0003)\u0017S\u0010k\u00061\u001fF\u0006";
        objectArray[40] = "Qr";
        objectArray[41] = ";\u000fOP\u000eW;\u000fX\f\u0002X!DX\u0012\u0002M&5\tJP";
        objectArray[42] = "\u007f~'\rVM\u007f~0QZBe50OZWbDe\u0010\r";
        objectArray[43] = "X\"6z^EX\"!&RJBi!8R_E\u0018sm\u0000\u0018";
        objectArray[44] = "Bpf@11\u0012h-D@9Awv\\,\u000b\u00115,\u000b@mJysGy Wb*;";
        objectArray[45] = "\u0018\t\u0012\u000b!\u0004H\u0011Y\u000fP\f\u001b\u000e\u0002\u0017<>OB]A`i\r\t\u0001@ \b\u001d\nS@P";
        objectArray[46] = "?V):.HfI.m\\CnTN~6qoDib:Ey8wz,\u0015>\u0001vc\"Z\u0002\u0006tbfLeSt`b*";
        objectArray[47] = "\u0014\u0014B4\u001b\u0005\u0010\u0012\u0018hr\u007fl(3\u0010?|wvA7N[BIE1\u0014\u0007";
        objectArray[48] = "{\u0007`<{6p\nh2G9\"_q`\u0000)K\u000brr;|5T70<G{\u0007`<{6p\nh2G";
        objectArray[49] = "Y\u001c\u0006s\u00191\u0000\u0003\u0001$k<\t\u000ed#\u000f.\tr_3\u0015+\u0016\u001eD{\u00105d";
        objectArray[50] = "}I{\u0005D&%\nm\u001b-\"pGQ\u0013F.pG\t\u001bD6dU8\u001fUv\u007f;";
        objectArray[51] = "TFQx\u00199\u0004^\u001a|h1WAAd\u0004\u0003\u0000\u0001\u00119XTSRAb\u0012.PT[ch";
        objectArray[52] = "]P\u0007&\u0019,L\u0016\u0011-|$\\\u0001\u0019z+s\u0002RD\u0016\u0000(Y\u0006EvD2B\u001c";
        objectArray[53] = "^$NJ^u\u0016;\fY1\u00fbg=KTXm\\.JN";
        objectArray[54] = "\u00013\f\u0007*p\u0006`A\u0015R~\u000fh\u0015\u0014;r6f\u0015\u0004?\u0014\u0001`\u0011\u0018(n\u0002f\u000b\u0019R";
        objectArray[55] = "H\u000b\u0004Z}\u0004C\u0006\fTA\u0019\u001fJ\u0002\u000f,+\u0011S\u0015\u0006AE\u0006H\u0014P?\u001aC\n\u0013k";
        objectArray[56] = "E\u0006\f\u0003RgJ\u0018ND?Yo=q5{\u001fE\u0006\f\u0003RgJ\u0018ND";
        objectArray[57] = "c#\u0005*rg+<G9\u001dpZ:Glak';\u00126b\u00199e@+od80\u001a(\u001d";
        objectArray[58] = "\u0015n* ]o\u001aphg0p\u0002cs9Ysx>t-UkAsi6\f\u0017";
        objectArray[59] = "6Qnc\u001f\u001dt\u0015*hv\u0242\f\u001c8x\u0018\u0019k\n90v\u0017b\u001e8t\u0011\u0001cVV";
        objectArray[60] = "\u001bF \u0015\nwSYb\u0006e\u015b\"\f \u0017\u00192\\SeU\u001e\t\u0012B!\u0014^wM\u0007c\u0013e";
        objectArray[61] = "oC!\nw\u0000'\\c\u0019\u0018\u046dV\u00054LtA,Zd\u0012#";
        objectArray[62] = "V{5M\u0012\u001d\b#oH#\u000eM&rCE\u00030*eBB\u0016J)cXCl";
        objectArray[63] = "\u001d-M\u0003Z%\u0016*\u0011Tb!\t1}>R$\u001b1\u0017@\raY6,\u0000\u0003;^+KU\u00039ZM";
        objectArray[64] = "?&<\u000bX~/%n\u000b(q%0;W\u007f&\u007f`e;\u0018a;!dEG$y&";
        objectArray[65] = "Du\frE\u0011C&A`=\u000bD-\faz\u001b- \u001el\\\u000fW#\u0018v]uDu\frE\u0011C&A`=";
        objectArray[66] = "1&\nhfF-0A9_@;!\u0010f3rigL1_\u0019jc\u000e9c\u00149-\u0015\u0001aD7g\u0016f4D5cp";
        objectArray[67] = "Wz\u00008'k\b*^o\u0018p\rzA9}|\rmR0\u0018!\u0015nGof~P,@T$zP}\u0004.{*\u000e*;";
        objectArray[68] = "YuLGDZ\tm\u0007C5YVcXPb\t\u000f7\u0006<\u0004QEk@\u0005IL^2";
        objectArray[69] = "P\\#Q\b%@\u0010~\u0005m4G\u001cU\u000b\u00176A\u001cx\r\u000b2N;a\u0007\u00007*Pg\u0015\u0011`T\u000f\"W\u0016[P\u001c!\b\u00000E[b\u0018m";
        objectArray[70] = "3m,B7J8jp\u0015\u000fN'q\u001f\u007f?K5qv\u0001`\u000ewvMAnTpk*\u0014nVt\r";
        objectArray[71] = "\u0006`yZ'9Vx2^V1\u0005giF:\u0003Q+9\u0019nTXev]m*\u0007 4ZVd\u0016du\u001a(;S&r!f*\u0017g2_9oU`\t\u001f75R}nJ77V\u001b";
        objectArray[72] = "i\u0001\u0016\u0002\u0012\u0003{^\u0002\u0004t\u0013n\u001f(Z\u0018\u0004n\u0005hR\u001b\bb\u0019\u0012Q\u001d\u0012cc\u0002Y\nQe\b\u0010\u0006\u001eW\u0003";
        objectArray[73] = "\u0001A mwy\u0006O'=\u001dh\u001ec*jvd\u0001L.`\u001d`\nH\"vgc\fR#\f";
        objectArray[74] = ")K\u0000\\\r\u001bv\u0005HG|\u0007wR\u001bZ\"\u0000wH\u001f&@U-KJ\u001aM\u0006cPr";
        objectArray[75] = "\u000e\u001bw\u001em\bQK)IR\t_\f\u0012\u0013)\u0013X\u0011(\u0013.\u00032\u001d4\u001foH\u000b\f1\u00135r\u000e\u001bw\u001em\bQK)IR";
        objectArray[76] = "wJ}\u001a\u001c,?U?\ts\u0247N\fh\\\u001fm4S8\u0002H";
        objectArray[77] = "8\u000e.L^^fVtIoO7MQD\u0015N,Qw_\u0006K\u001fPi^\u0013/7YqB\u0015U4_kCo";
        objectArray[78] = "\u0005\f+!9h\u0007\u001d##If\u0007\u001f(>%TSZx`y\u0003[\u0005:<5:\u0016\u0018!eI";
        objectArray[79] = "?\u007f\b9^Va'R<o\\?*^5\u000eA6G^9\u000fF#=]?\u0015GY";
        objectArray[80] = "18x\u0018D=\"9bqMk.\u000fz\nZb;2E\u0018F{?Ck\u001fPh,$}\u001e\u0018\u0006";
        objectArray[81] = "\u0010H}%+\u0013XW?6D\u01b3)\u0003e*!\u0011\u0010Nx1x";
        objectArray[82] = "cf%/a\u000br 3$\u0004\u0003b7;sST<`c\u001fj\u0016s!.r:\u000e8%";
        objectArray[83] = "\u001a{#\u000f\u001a/\u0010~=_~{\u0015qF\u0002\u0000a\u0000:8]E#\u0007\u0001vL\u0001bG\u007f)\tCe|18M\u0002%\u0002n}\u000f\u0005\u001e";
        objectArray[84] = "6BUfZ)~]\u0017u5\u01d6\u000fRIe\f1d@\u0016q\n";
        objectArray[85] = "H1\u001a\u001f@>T'QNy3N'\u0004\u001a.b\u0013uQv\u00102O+\u001a\f\u00134U*";
        objectArray[86] = "\u0004,G\u0003[OL3\u0005\u00104\u0434=<[\u0000\rWV.\u0004\u0014\u000b";
        objectArray[87] = "\"\u001c\u0010%|Y&\u0019RdG\u0495I\u0003Ck)\u001d.\u0015B#G\u0013'\u0001Cg \u0005&I-";
        objectArray[88] = "ATlIt\u0010\u0016UaRNQGKaN2FP\u007fmI2JLK{5,RZ\u001b<\f-KTT\u0000\u000b/J\u0010Bg^/H\u0014$";
        objectArray[89] = "u0\u001at?\u0016=/XgP\u0412Lv\u000f2<W6)_lk";
        objectArray[90] = "E6x\\B}U5*\\2r_ \u007f\u0000e%\u0005p#l\u0002bA1 \u0012]'\u00036";
        objectArray[91] = "Jbg+nO\u0002}%8\u0001\u0161s(g)}\n\rw\"kz";
        objectArray[92] = "\u0001uT19s\u000bs^%X\u02c2y7H7>;\u001a \u0002$ ";
        objectArray[93] = "/_gCmig@%P\u0002\u04ba\u0016\u0014\u007fLgk/YbW>";
        objectArray[94] = "-\u001e\u001c\u0014qirPT\u000f\u0000e~\u0004\u0013\u0003Gu\u0017\\RP~#+Q\u0001\u001ee\u001b-\u001e\u001c\u0014qirPT\u000f\u0000";
        objectArray[95] = "i\r@#C3~GS=s\u02fe\u0011\u001eF%\u0012*k\u001d@?\u0013P";
        objectArray[96] = "A&\u0010.i1\t9R=\u0006\u0152x6\f-?)\u0013$S99";
        objectArray[97] = "\u0019\\\\\u0010^aQC\u001e\u00031\u0183 \u0016\\\u0012M$^I\u0019PJ\u001f";
        objectArray[98] = "/\u0010h_g&k\nsE_#>\u000elR3\u0011iC6\r_;bJn\u0005`\u007f6\rv5";
        objectArray[99] = "\u0013i#,9$\u0018n\u007f{\u0001 \u0007u\u0012\u00111%\u0015uyon`WrB/`:Po%z`8T\t";
        objectArray[100] = "\u0014[@VN\u0018M\u000fL\u0014-\u00ebv\u0004D]\u0012\u001cO\u0005]S] ";
        objectArray[101] = "\"P%\u00119Z2\u001cxE\\K5\u0010^L$Y$ly\u0012cKi\u001d'J9NX";
        objectArray[102] = ";\u00009N\u0001i'\u0016r\u001f8d=\u0016'Ko5`Ds'Qe<\u001a9]Rc&\u001b";
        objectArray[103] = "']:\u0004JFoBx\u0017%\u00cf\u001e\u001b/BI\u0007dD\u007f\u001c\u001e";
        objectArray[104] = "WA-zM\u0006\fFjh.\u001dX>r8THVXc~BC";
        objectArray[105] = ";Q~=n(0V\"jV8/MN\u0000f)=M$~9l\u007fJ\u001f";
        objectArray[106] = "x\u0016G\u0000!1(\u000e\f\u0004P9{\u0011W\u001c<\u000b-T\nGa\\q\u0016M\u0012i?m\u0000\u0006CP";
        Object[] objectArray2 = objectArray;
        objectArray[107] = "\u001fB_P\u0007:[\u0016\u0018H7`\u000f\u000f\u0007U[RRHW\b7b\u0019\t\u000e\u000bT~\u000fB_2\td\u0003I\u0001U\\d\u0001Mg";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Flight.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Flight.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Flight.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Flight.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Flight.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Flight.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Flight.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Flight.o(clazz3, string2, clazz2)) != null) {
                    Flight.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Flight.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Flight.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Flight.D(2310153752554583L, 0L);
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
        Method method = Flight.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Flight.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Flight.C(l, l2);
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
                clazz3 = Flight.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Flight.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Flight.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Flight.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Flight.D(2310153752554583L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Flight.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Flight.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Flight.D(2310153752554583L, 0L);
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
            if (c == '\u00d5' || c == '\u00e9' || c == '\u00c2' || c == 'Z') {
                field = Flight.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Flight.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ca' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'h' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Flight.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Flight" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Flight.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Flight.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Flight.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

