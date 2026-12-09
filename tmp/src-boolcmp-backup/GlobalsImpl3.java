/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.doubles.DoubleArrayList
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectArrayMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 */
package org.rusherhack.client;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectArrayMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1282;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2484;
import net.minecraft.class_2680;
import net.minecraft.class_2791;
import net.minecraft.class_2826;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4739;
import org.rusherhack.client.Rusherhack$68;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.accessors.world.IMixinDamageSources;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class GlobalsImpl3
implements Globals {
    private static final class_1282 invoke7;
    private static final Long2ObjectMap<class_2680> field296;
    private static final ThreadLocal<Rusherhack$68> field152;
    private static final Int2ObjectMap<double[]> field92;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static class_2680 string33(class_2338 object) {
        Object object2;
        block4: {
            class_2338 class_23382;
            long l;
            block5: {
                l = a ^ 0x65431BC1F46BL;
                CallSite callSite = GlobalsImpl3.b("\u00d3", (long)3866050106119252678L, (long)l);
                class_23382 = object;
                object2 = object = (class_2680)((Object)GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)3863794003631643563L, (long)l), (long)GlobalsImpl3.b("\u00d0", (Object)class_23382, (long)3859910392521017110L, (long)l), (long)3867550467291144946L, (long)l));
                try {
                    try {
                        if (callSite == false) break block4;
                        if (object2 == null) break block5;
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)3864993657606182911L, (long)l);
                    }
                    return object;
                }
                catch (MatchException matchException) {
                    throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)3864993657606182911L, (long)l);
                }
            }
            object2 = GlobalsImpl3.b("\u00d3", (int)GlobalsImpl3.b("\u00d0", (Object)class_23382, (long)3865375770114484799L, (long)l), (int)GlobalsImpl3.b("\u00d0", (Object)class_23382, (long)3859660891216018430L, (long)l), (int)GlobalsImpl3.b("\u00d0", (Object)class_23382, (long)3862514936012510509L, (long)l), (long)3861264205171870193L, (long)l);
        }
        return object2;
    }

// [decompilation] body replaced: obfuscated control flow
    private static boolean method13(double var0, double var2_2, double var4_3, class_243 var6_4, class_3726 var7_6, boolean var8_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public static float decrypt7(class_1511 class_15112, class_1309 class_13092, boolean bl, int n) {
        long l = a ^ 0x7012641A9E7L;
        int n2 = n;
        class_1511 class_15113 = class_15112;
        return (float)GlobalsImpl3.b("\u00d3", (Object)GlobalsImpl3.b("\u00d0", (Object)class_15113, (long)7502461482113011002L, (long)l), (float)6.0f, (Object)GlobalsImpl3.b("\u00ee", (long)7504919435611307690L, (long)l), (Object)class_13092, (boolean)bl, (int)n2, (long)7506938578907906853L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    public static class_2680 decode7(int var0, int var1_2, int var2_3) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    private static class_3965 method28(double d, double d2, double d3, class_243 object, class_2338 class_23382, class_3726 object2, boolean bl) {
        Object object3;
        Object object4;
        long l;
        block20: {
            reference v0;
            CallSite callSite;
            block18: {
                CallSite callSite2;
                block19: {
                    block17: {
                        l = a ^ 0xF7F81274143L;
                        callSite = GlobalsImpl3.b("\u00d3", (long)-9186240142134310835L, (long)l);
                        object4 = object;
                        object = GlobalsImpl3.b("\u00d3", (Object)class_23382, (long)-9185168347431627650L, (long)l);
                        try {
                            v0 = object.sortMode;
                            if (callSite != false) break block17;
                            if (v0 != false) return null;
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-9184144220986301737L, (long)l);
                        }
                        v0 = (reference)bl;
                    }
                    try {
                        try {
                            try {
                                try {
                                    if (callSite != false) break block18;
                                    if (v0 == false) break block19;
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-9184144220986301737L, (long)l);
                                }
                                reference v0 = GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00d0", (Object)object, (long)-9183038658244277614L, (long)l), (long)-9186016734774583059L, (long)l) - 1200.0f;
                                v0 = v0 == 0 ? 0 : (v0 < 0 ? -1 : 1);
                                if (callSite != false) break block18;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-9184144220986301737L, (long)l);
                            }
                            if (v0 >= 0) break block19;
                            return null;
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-9184144220986301737L, (long)l);
                        }
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-9184144220986301737L, (long)l);
                    }
                }
                v0 = (callSite2 = GlobalsImpl3.b("\u00d0", (Object)object4, (double)d, (double)d2, (double)d3, (long)-9172040341373652555L, (long)l) - 1.0E-7) == 0 ? 0 : (callSite2 < 0 ? -1 : 1);
            }
            try {
                if (v0 < 0) {
                    return null;
                }
            }
            catch (MatchException matchException) {
                throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-9184144220986301737L, (long)l);
            }
            object3 = object2 = GlobalsImpl3.b("\u00d0", (Object)object, (Object)GlobalsImpl3.b("\u00a4", (Object)GlobalsImpl3.b("\u00ee", (long)-9172101945818530416L, (long)l), (long)-9171094761120926150L, (long)l), (Object)class_23382, (Object)object2, (long)-9173003877808726874L, (long)l);
            try {
                try {
                    if (callSite != false) return GlobalsImpl3.b("\u00d0", (Object)object3, (Object)new class_243(d, d2, d3), (Object)object4, (Object)class_23382, (long)-9170767276720161830L, (long)l);
                    if (GlobalsImpl3.b("\u00d0", (Object)object3, (long)-9183496179507812567L, (long)l) == false) break block20;
                    return null;
                }
                catch (MatchException matchException) {
                    throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-9184144220986301737L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-9184144220986301737L, (long)l);
            }
        }
        object3 = object2;
        return GlobalsImpl3.b("\u00d0", (Object)object3, (Object)new class_243(d, d2, d3), (Object)object4, (Object)class_23382, (long)-9170767276720161830L, (long)l);
    }

    private static float decrypt4(class_243 class_2432, class_1309 object, boolean bl, int n) {
        Object object2;
        int n2;
        block10: {
            long l = a ^ 0x16061E42001DL;
            CallSite callSite = GlobalsImpl3.b("\u00d3", (long)-4477156117477865197L, (long)l);
            class_243 class_2433 = class_2432;
            CallSite callSite2 = GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00d0", (Object)((IMixinEntity)object), (long)-4476191424976268636L, (long)l), (Object)GlobalsImpl3.b("\u00d3", (Object)object, (int)n, (long)-4473591676697172859L, (long)l), (long)-4476706193485026879L, (long)l);
            CallSite callSite3 = GlobalsImpl3.b("\u00d3", (Object)callSite2, (long)-4476431616992998100L, (long)l);
            try {
                if (((CallSite)callSite3).length == 0) {
                    return 0.0f;
                }
            }
            catch (MatchException matchException) {
                throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-4479599470358371447L, (long)l);
            }
            object = GlobalsImpl3.b("\u00d3", (Object)object, (long)-4476356529742146351L, (long)l);
            int n3 = 5 >> 3;
            object2 = n2 = 2 & 5;
            while (true) {
                block11: {
                    try {
                        try {
                            try {
                                if (object2 >= ((CallSite)callSite3).length) break;
                                object2 = GlobalsImpl3.b("\u00d3", (double)(callSite3[n2] + GlobalsImpl3.b("\u00a4", (Object)callSite2, (long)-4480959065259493923L, (long)l)), (double)(callSite3[n2 + (5 >> 2)] + GlobalsImpl3.b("\u00a4", (Object)callSite2, (long)-4473685468628656442L, (long)l)), (double)(callSite3[n2 + 2] + GlobalsImpl3.b("\u00a4", (Object)callSite2, (long)-4477931802126842820L, (long)l)), (Object)class_2433, (Object)object, (boolean)bl, (long)-4479639634297284669L, (long)l);
                                if (callSite != false) break block10;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-4479599470358371447L, (long)l);
                            }
                            if (callSite != false) continue;
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-4479599470358371447L, (long)l);
                        }
                        if (object2 == 0) break block11;
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-4479599470358371447L, (long)l);
                    }
                    ++n3;
                }
                object2 = n2 += 3;
            }
            n2 = ((CallSite)callSite3).length / 3;
            object2 = n3;
        }
        return (float)object2 / (float)n2;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static class_2338[] method26(class_2338 object, boolean bl) {
        class_2338[] class_2338Array;
        Object object2;
        Object object3;
        long l;
        block22: {
            block23: {
                CallSite callSite;
                block18: {
                    block19: {
                        block21: {
                            block20: {
                                l = a ^ 0x3E23F8DEB2ECL;
                                callSite = GlobalsImpl3.b("\u00d3", (long)8296091717808303169L, (long)l);
                                object3 = object;
                                object = GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00a4", (Object)GlobalsImpl3.b("\u00ee", (long)8293682987307421247L, (long)l), (long)8292966103677207957L, (long)l), (Object)object3, (long)8299125863343454370L, (long)l);
                                try {
                                    try {
                                        try {
                                            try {
                                                object2 = GlobalsImpl3.b("\u00d0", (Object)object, (long)8298602208532837791L, (long)l);
                                                if (callSite == false) break block18;
                                                if (object2 != false) break block19;
                                            }
                                            catch (MatchException matchException) {
                                                throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)8296875306403123576L, (long)l);
                                            }
                                            object2 = object.alignment instanceof class_4739;
                                            if (callSite == false) break block20;
                                        }
                                        catch (MatchException matchException) {
                                            throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)8296875306403123576L, (long)l);
                                        }
                                        if (object2 != false) break block21;
                                    }
                                    catch (MatchException matchException) {
                                        throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)8296875306403123576L, (long)l);
                                    }
                                    object2 = object.alignment instanceof class_2484;
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)8296875306403123576L, (long)l);
                                }
                            }
                            try {
                                if (callSite == false) break block18;
                                if (object2 == false) break block19;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)8296875306403123576L, (long)l);
                            }
                        }
                        object3 = GlobalsImpl3.b("\u00d0", (Object)object3, (long)8299618657772188419L, (long)l);
                    }
                    object2 = bl;
                }
                try {
                    try {
                        if (callSite == false) break block22;
                        if (object2 != false) {
                        }
                        break block23;
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)8296875306403123576L, (long)l);
                    }
                    class_2338[] class_2338Array2 = new class_2338[5];
                    class_2338Array2[2 & 5] = object3;
                    class_2338Array2[3 & 5] = GlobalsImpl3.b("\u00d0", (Object)object3, (Object)GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)8298347243510000738L, (long)l), (long)8293892175689223927L, (long)l), (long)8298807560742582121L, (long)l);
                    class_2338Array2[2] = GlobalsImpl3.b("\u00d0", (Object)object3, (Object)GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)8296421436697878989L, (long)l), (long)8293892175689223927L, (long)l), (long)8298807560742582121L, (long)l);
                    class_2338Array2[3] = GlobalsImpl3.b("\u00d0", (Object)object3, (Object)GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)8299810825301895165L, (long)l), (long)8293892175689223927L, (long)l), (long)8298807560742582121L, (long)l);
                    class_2338Array2[4] = GlobalsImpl3.b("\u00d0", (Object)object3, (Object)GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)8298163121049129697L, (long)l), (long)8293892175689223927L, (long)l), (long)8298807560742582121L, (long)l);
                    return class_2338Array2;
                }
                catch (MatchException matchException) {
                    throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)8296875306403123576L, (long)l);
                }
            }
            object2 = 4;
        }
        try {
            class_2338[] class_2338Array3 = new class_2338[object2];
            class_2338Array3[3 & 4] = GlobalsImpl3.b("\u00d0", (Object)object3, (Object)GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)8298347243510000738L, (long)l), (long)8293892175689223927L, (long)l), (long)8298807560742582121L, (long)l);
            class_2338Array3[3 >> 1] = GlobalsImpl3.b("\u00d0", (Object)object3, (Object)GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)8296421436697878989L, (long)l), (long)8293892175689223927L, (long)l), (long)8298807560742582121L, (long)l);
            class_2338Array3[2] = GlobalsImpl3.b("\u00d0", (Object)object3, (Object)GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)8299810825301895165L, (long)l), (long)8293892175689223927L, (long)l), (long)8298807560742582121L, (long)l);
            class_2338Array = class_2338Array3;
            class_2338Array3[3] = GlobalsImpl3.b("\u00d0", (Object)object3, (Object)GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)8298163121049129697L, (long)l), (long)8293892175689223927L, (long)l), (long)8298807560742582121L, (long)l);
            if (GlobalsImpl3.b("\u00d3", (long)8291484149497260072L, (long)l) == false) {
                GlobalsImpl3.b("\u00d3", (int)(++var4_4), (long)8294219141662430978L, (long)l);
            }
        }
        catch (MatchException matchException) {
            throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)8296875306403123576L, (long)l);
        }
        return class_2338Array;
    }

    /*
     * Exception decompiling
     */
    public static float method55(class_243 var0, float var1_2, class_1282 var2_4, class_1309 var3_6, boolean var4_7, int var5_8) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Nonsensical loop would be emitted - failure
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:438)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static double[] string70(class_238 object) {
        double d;
        double d2;
        double d3;
        double d4;
        CallSite callSite;
        double d5;
        Object object2;
        long l;
        block23: {
            Object object3;
            block21: {
                block22: {
                    l = a ^ 0x4457CFC51564L;
                    Object object4 = object2 = object;
                    object2 = GlobalsImpl3.b("\u00d0", (Object)object4, (double)(-GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3122897618294595420L, (long)l)), (double)(-GlobalsImpl3.b("\u00a4", (Object)object4, (long)-3129134685841994817L, (long)l)), (double)(-GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3124826814044106427L, (long)l)), (long)-3127073350453087241L, (long)l);
                    d5 = 1.0 / ((GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3127636863003655032L, (long)l) - GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3122897618294595420L, (long)l)) * 2.0 + 1.0);
                    callSite = GlobalsImpl3.b("\u00d3", (long)-3124195861202674582L, (long)l);
                    d4 = 1.0 / ((GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3127130174290915325L, (long)l) - GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3129134685841994817L, (long)l)) * 2.0 + 1.0);
                    d3 = 1.0 / ((GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3121677126100648008L, (long)l) - GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3124826814044106427L, (long)l)) * 2.0 + 1.0);
                    try {
                        double d6;
                        block20: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                d6 = d5 - 0.0;                                                d6 = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                                                if (callSite != false) return new double[d6];
                                                if (d6 < 0) break block20;
                                            }
                                            catch (MatchException matchException) {
                                                throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-3122095883843930384L, (long)l);
                                            }
                                            d6 = d4 - 0.0;                                            d6 = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                                            if (callSite != false) return new double[d6];
                                        }
                                        catch (MatchException matchException) {
                                            throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-3122095883843930384L, (long)l);
                                        }
                                        if (d6 < 0) break block20;
                                    }
                                    catch (MatchException matchException) {
                                        throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-3122095883843930384L, (long)l);
                                    }
                                    double d9 = d3 - 0.0;
                                    object3 = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                    if (callSite != false) break block21;
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-3122095883843930384L, (long)l);
                                }
                                if (object3 >= 0) break block22;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-3122095883843930384L, (long)l);
                            }
                        }
                        d6 = 0.0;
                        return new double[d6];
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-3122095883843930384L, (long)l);
                    }
                }
                object3 = GlobalsImpl3.b("\u00d0", (Object)object2, (long)-3125623507502120946L, (long)l);
            }
            d2 = object3;
            double[] dArray = (double[])GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)-3129051517462022765L, (long)l), (int)d2, (long)-3128663149298988555L, (long)l);
            Object object5 = dArray;
            object = dArray;
            try {
                if (callSite != false) return object5;
                if (object5 == null) break block23;
            }
            catch (MatchException matchException) {
                throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-3122095883843930384L, (long)l);
            }
            object5 = object;
            return object5;
        }
        double d10 = (1.0 - GlobalsImpl3.b("\u00d3", (double)(1.0 / d5), (long)-3126794104278676106L, (long)l) * d5) / 2.0;
        double d11 = (1.0 - GlobalsImpl3.b("\u00d3", (double)(1.0 / d3), (long)-3126794104278676106L, (long)l) * d3) / 2.0;
        object = new DoubleArrayList();
        double d12 = d = 0.0;
        while (d12 <= 1.0) {
            double d13;
            block24: {
                double d14;
                reference var18_12 = GlobalsImpl3.b("\u00d3", (double)d, (double)GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3122897618294595420L, (long)l), (double)GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3127636863003655032L, (long)l), (long)-3123427330036002990L, (long)l) + d10;
                double d15 = d14 = 0.0;
                block17: while (d15 <= 1.0) {
                    CallSite callSite2 = GlobalsImpl3.b("\u00d3", (double)d14, (double)GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3129134685841994817L, (long)l), (double)GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3127130174290915325L, (long)l), (long)-3123427330036002990L, (long)l);
                    d12 = 0.0;                    d12 = 0.0;
                    if (callSite == false) {
                        double d16 = d13;
                        while (d12 <= 1.0) {
                            reference var26_16 = GlobalsImpl3.b("\u00d3", (double)d16, (double)GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3124826814044106427L, (long)l), (double)GlobalsImpl3.b("\u00a4", (Object)object2, (long)-3121677126100648008L, (long)l), (long)-3123427330036002990L, (long)l) + d11;
                            GlobalsImpl3.b("\u00d0", (Object)object, (double)var18_12, (long)-3124155551837177048L, (long)l);
                            GlobalsImpl3.b("\u00d0", (Object)object, (double)callSite2, (long)-3124155551837177048L, (long)l);
                            GlobalsImpl3.b("\u00d0", (Object)object, (double)var26_16, (long)-3124155551837177048L, (long)l);
                            d16 += d3;
                            try {
                                d15 = d16;
                                if (callSite != false) continue block17;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-3122095883843930384L, (long)l);
                            }
                        }
                        d15 = d14 + d4;
                        continue;
                    }
                    break block24;
                }
                d12 = d + d5;                d12 = d12;
                d12 = d17;
            }
            d = d13;
        }
        CallSite callSite3 = GlobalsImpl3.b("\u00d0", (Object)object, (long)-3122791851591317528L, (long)l);
        GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)-3129051517462022765L, (long)l), (int)d2, (Object)callSite3, (long)-3124898104141032040L, (long)l);
        return callSite3;
    }

    public static float decrypt(class_2338 class_23382, class_1309 class_13092, boolean bl, int n) {
        long l = a ^ 0x305013E5555EL;
        int n2 = n;
        class_2338 class_23383 = class_23382;
        return (float)GlobalsImpl3.b("\u00d3", (Object)GlobalsImpl3.b("\u00d3", (Object)class_23383, (double)1.0, (long)-7736057829049935893L, (long)l), (float)6.0f, (Object)GlobalsImpl3.b("\u00ee", (long)-7737215874025815533L, (long)l), (Object)class_13092, (boolean)bl, (int)n2, (long)-7739656360045854820L, (long)l);
    }

    public static void method58(class_2338 object, class_2680 object2) {
        block4: {
            Object object3;
            long l;
            block5: {
                l = a ^ 0xA06FC3927AEL;
                CallSite callSite = GlobalsImpl3.b("\u00d3", (long)-1845465037458523901L, (long)l);
                class_2338 class_23382 = object;
                object = object2;
                object2 = class_23382;
                try {
                    try {
                        object3 = object;
                        if (callSite == false) break block4;
                        if (object3 != null) break block5;
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-1844690219346312134L, (long)l);
                    }
                    GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)-1847712346155825042L, (long)l), (long)GlobalsImpl3.b("\u00d0", (Object)object2, (long)-1849775169074817837L, (long)l), (long)-1847231785469479269L, (long)l);
                    return;
                }
                catch (MatchException matchException) {
                    throw (Throwable)GlobalsImpl3.b("\u00d3", (Object)matchException, (long)-1844690219346312134L, (long)l);
                }
            }
            object3 = GlobalsImpl3.b("\u00d0", (Object)GlobalsImpl3.b("\u00ee", (long)-1847712346155825042L, (long)l), (long)GlobalsImpl3.b("\u00d0", (Object)object2, (long)-1849775169074817837L, (long)l), (Object)object, (long)-1845759913260981086L, (long)l);
        }
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3C97;
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/GlobalsImpl3", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GlobalsImpl3.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = GlobalsImpl3.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 28;
            case 1 -> 33;
            case 2 -> 24;
            case 3 -> 56;
            case 4 -> 53;
            case 5 -> 40;
            case 6 -> 49;
            case 7 -> 3;
            case 8 -> 1;
            case 9 -> 41;
            case 10 -> 16;
            case 11 -> 27;
            case 12 -> 39;
            case 13 -> 14;
            case 14 -> 59;
            case 15 -> 62;
            case 16 -> 44;
            case 17 -> 11;
            case 18 -> 34;
            case 19 -> 23;
            case 20 -> 5;
            case 21 -> 60;
            case 22 -> 48;
            case 23 -> 8;
            case 24 -> 36;
            case 25 -> 32;
            case 26 -> 54;
            case 27 -> 18;
            case 28 -> 2;
            case 29 -> 19;
            case 30 -> 17;
            case 31 -> 57;
            case 32 -> 45;
            case 33 -> 10;
            case 34 -> 43;
            case 35 -> 26;
            case 36 -> 46;
            case 37 -> 35;
            case 38 -> 30;
            case 39 -> 52;
            case 40 -> 61;
            case 41 -> 25;
            case 42 -> 6;
            case 43 -> 20;
            case 44 -> 50;
            case 45 -> 63;
            case 46 -> 15;
            case 47 -> 55;
            case 48 -> 7;
            case 49 -> 9;
            case 50 -> 37;
            case 51 -> 38;
            case 52 -> 4;
            case 53 -> 13;
            case 54 -> 0;
            case 55 -> 58;
            case 56 -> 21;
            case 57 -> 31;
            case 58 -> 12;
            case 59 -> 51;
            case 60 -> 47;
            case 61 -> 29;
            case 62 -> 42;
            default -> 22;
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
        GlobalsImpl3.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] = "<\u000fS_oG \u0015Q\u0003uS0\u0016\u001a\u0012q[6\u0013@_\u0523";
        objectArray[1] = "\n*\u0015pFM\u000e7\u0015a[MM8Zv\\Q\u00177W+AJ\u0017-\u0015LFPQ\u0011YoMG\u0017\u0013Zu";
        objectArray[2] = "\bo\u001c/\u0001E\fr\u001c>\u001cEO}S)\u001bY\u0015r^t\u000bC\u0014y^?\u001c\u0002%tG8\u0003I-rA.";
        objectArray[3] = "R`";
        objectArray[4] = "I}_t\u000bWI}H(\u0007XS6H6\u0007MTG\u0019i^";
        objectArray[5] = Double.TYPE;
        GlobalsImpl3.f[5] = "java/lang/Double";
        objectArray[6] = Boolean.TYPE;
        GlobalsImpl3.f[6] = "java/lang/Boolean";
        objectArray[7] = ".eXH&22\u007fZ\u0014<&\"|\u0011\u00058.$yKH\u0412";
        objectArray[8] = Integer.TYPE;
        GlobalsImpl3.f[8] = "java/lang/Integer";
        objectArray[9] = ">Kx[=U5Di\u0014\\[>OmN";
        objectArray[10] = "Q9,5t\u0019Q9;ix\u0016Kr;wx\u0003L\u0003k.*B";
        objectArray[11] = "VC\u001d0aR]L\f\u007f\u0002_HA\u0003\u00147]YR\u001f8 P";
        objectArray[12] = "v*\f5qN}%\u001dz\u0012Ch#";
        objectArray[13] = "\u001a%j\\6\u0011\u001a%}\u0000:\u001e\u0000n}\u001e:\u000b\u0007\u001f/AkA";
        objectArray[14] = " \u0010nJc3 \u0010y\u0016o<:[y\bo)=*,\\6j";
        objectArray[15] = "FxTQqUFxC\r}Z\\3C\u0013}O[B\u0011M%\u000f";
        objectArray[16] = "t9j[OJt9}\u0007CEnr}\u0019CPi\u0003/G\u001a\u0013";
        objectArray[17] = Float.TYPE;
        GlobalsImpl3.f[17] = "java/lang/Float";
        objectArray[18] = "\u0011\u001aWusQ\u0011\u001a@)\u007f^\u000bQ@7\u007fK\f \u0012i(\u000f";
        objectArray[19] = ",XDl$Y,XS0(V6\u0013S.(C1b\u0003sy";
        objectArray[20] = "GG^#9_GGI\u007f5P]\fIa5EZ}\u001c>l";
        objectArray[21] = " oGd\u0005W oP8\tX:$P&\tM=U\u000b{X\r";
        objectArray[22] = "q3E1`sq3Rml|kxRslil\t\u0007';(";
        objectArray[23] = "v\u000eO\u0012\u001fxv\u000eXN\u0013wlEXP\u0013bk4\n\u000eJ#";
        objectArray[24] = "R.Pg.NN4R;4Z^7\u0019*0RX2Cg\u043b";
        objectArray[25] = "Z`";
        objectArray[26] = "^ \n&\u0011\u0005^ \u001dz\u001d\nDk\u001dd\u001d\u001fC\u001aK9OX";
        objectArray[27] = "_dn{x%_dy't*E/y9t?B^+c {";
        objectArray[28] = "e\u001a\u001e#<ry\u0000\u001c\u007f&fi\u0003Wn\"no\u0006\r#\u0138";
        objectArray[29] = "3\u0015w\u000e\u001bM/\u000fuR\u0001Y?\f>C\u0005Q9\td\u000e\u047f";
        objectArray[30] = "% ?N\u0007y% (\u0012\u000bv?k(\f\u000bc8\u001ayTY";
        objectArray[31] = "\u001a|9r|r\u001a|..p}\u00007.0ph\u0007F|n(/";
        objectArray[32] = "!&\u001eTs\t=<\u001c\bi\u001d-?W\u0019m\u0015+:\rT`\f'z>\u0016n\u001e/8\n";
        objectArray[33] = "@gkw\u001bJ@g|+\u0017EZ,|5\u0017P]](k@\u0013";
        objectArray[34] = " ->dR@ -)8^O:f)&^Z=\u0017{s\r\u001e";
        objectArray[35] = "`5\u0016kl\u001ad(\u0016zq\u001a''Ymv\u0006}(T0n\u001cg&K0N\u001cg&\nQ`\u0019l\"LSc\u0003";
        objectArray[36] = Long.TYPE;
        GlobalsImpl3.f[36] = "java/lang/Long";
        objectArray[37] = "\u001c.=\u000evD\u001c.*RzK\u0006e*Lz^\u0001\u0014{\u0013(\u0015";
        objectArray[38] = "|~\"?k2|~5cg=f55}g(aDd'>k";
        objectArray[39] = "HP=s\u0004gHP*/\bhR\u001b*1\b}Ujzd_;";
        objectArray[40] = "\u001cBkO\u0017o\u001cB|\u0013\u001b`\u0006\t|\r\u001bu\u0001x-RC\"\u0011K~\u0012\tY@\u0013/";
        objectArray[41] = "\u00038;9\u0012g\u00038,e\u001eh\u0019s,{\u001e}\u001e\u0002}$L6I>#v\f}2o|$F";
        objectArray[42] = "~A\u007f]|ZuNn\u0012\u0016YaBeY";
        objectArray[43] = "WJmc7ZWJz?;UM\u0001z!;@Jp*zh\u0005";
        objectArray[44] = "D^xz\npD^o&\u0006\u007f^\u0015o8\u0006jYd;`Q";
        objectArray[45] = "HJ\u000bK%oCE\u001a\u0004_kPN\u001cNGlAJ\u0011";
        objectArray[46] = ".\u001e\u0015\u0005k@0\u0016\u000fJ#@*\u001c\u0017\r*[j,\u0016\u00145Y-\u001a\u0011";
        objectArray[47] = "wQRLi\fwQE\u0010e\u0003m\u001aE\u000ee\u0016jk\u001eS5T";
        objectArray[48] = "U?W\u000fA\u001dU?@SM\u0012Ot@MM\u0007H\u0005\u0016\u0012\u001eE";
        objectArray[49] = "\t\u001f3@\u00031\t\u001f$\u001c\u000f>\u0013T$\u0002\u000f+\u0014%\u007f_^a";
        objectArray[50] = "\n\u0012VT;\u0005\u0016\bT\b!\u0011\u0006\u000b\u001f\u0019%\u0019\u0000\u000eET(\u0000\fNP\u0019*\u0015\u0016\u0013^\b:^\u0012\u000fC\u0016-^,-X\u0002 \u001e!\u0001\\\u001b.\u00156\u000fD\b*\u0015\u0016";
        objectArray[51] = "Wd\u0018*\nbWd\u000fv\u0006mM/\u000fh\u0006xJ^]6^<";
        objectArray[52] = "Cl1*3KCl&v?DY'&h?Q^Vw7f\u0010";
        objectArray[53] = "\u0005\\p:2\u000b\u0005\\gf>\u0004\u001f\u0017gx>\u0011\u0018f6&kZ";
        objectArray[54] = "/i\u0007Qc|/i\u0010\ros5\"\u0010\u0013of2SBF<'";
        objectArray[55] = "\u0013#\u0010\u001a\u0006p\u0013#\u0007F\n\u007f\th\u0007X\nj\u000e\u0019V\u0002^";
        objectArray[56] = "@\"\u001es\u0004\u0018\\8\u001c/\u001e\fL;W>\u001a\u0004J>\rs\u00af";
        objectArray[57] = "\u001bs\n#\u0011Z\u001bs\u001d\u007f\u001dU\u00018\u001da\u001d@\u0006IO4O\u0004";
        objectArray[58] = "LSV\u0013}+LSAOq$V\u0018AQq1Qi\u0010\n)s";
        objectArray[59] = "L\u0011g/\u001a\u007fL\u0011ps\u0016pVZpm\u0016eQ+!9E ";
        objectArray[60] = ";Z&-]a;Z1qQn!\u00111oQ{&``1\u0004>";
        objectArray[61] = "o\u000b\u0011h&}o\u000b\u00064*ru@\u0006**gr1W~{\"";
        objectArray[62] = "l\b{gCRZ-{gT\u000eV\"a,T\u0010V7f]\u0005D\u0005r.";
        objectArray[63] = "\u0014}";
        objectArray[64] = "\u0019j\u0018?\u0005b\u0005p\u001ac\u001fv\u0015sQr\u001b~\u0013v\u000b?\u0016g\u001f6\u001er\u0014r\u0005k\u0010c\u00049\u0013v\u000bx\u0003nXQ2x\u000f~\u0018]\u0011e\u001ec\u000f";
        objectArray[65] = "Px\\^W\u000bPxK\u0002[\u0004J3K\u001c[\u0011MB\u001c@\u000eZ";
        objectArray[66] = "_Tx:yzCNzfcnSM1wd}U\blq\u007f{YHx:XjDRvzl";
        objectArray[67] = "M%44R\u0000M%#h^\u000fWn#v^\u001aP\u001fr)\nY";
        objectArray[68] = Void.TYPE;
        GlobalsImpl3.f[68] = "java/lang/Void";
        objectArray[69] = "AT\u00142N/AT\u0003nB [\u001f\u0003pB5\\nQ)\u0012w";
        objectArray[70] = "l\u0012R\u007f\u001a\"\"U\u0017x&$0S\t$J\u0016a\u0012Ry\u001bA4\u001e\u000fy^=d\u0014P~&}f^\u00039K9,\u0016\nC";
        objectArray[71] = "\u0018\u0002\u0000 4x\t\u001d\n%Mo\u000f\u0010\u0007&!][SXqv\n\u0018\u0013\b8<j\u0004R[+M";
        objectArray[72] = "c!(\u0010\u0006\u0001//6{\u0578p144GOLju/J=\u001a/rr\u0019P\u000e3s({R\u0010;qpBW\u001e63OJ\u0000Knt,\u0004G\u000eiHs\u001eA\u000e0s#\u0005FKRu=\u0019_\u0002/!+BDp85uF_\u001d,)t\u001c=";
        objectArray[73] = "$z\nNJMq'\u0006BuR5v\nX\u001cQO'\u0019\\\u0017G2s\u000f\u0007\f5";
        objectArray[74] = "lj\f4\"^.+Vf\u001dW},\u000e>qe)hWa&2-\"\f;oOy4W \u001d\u000fb2\f+`[ti\u0017Y @r2\u001c$tV))n%'P}o\u0002gf\n/P";
        objectArray[75] = "l\u0006\u0011'+BlP\u00106A\u001c6[L'\u0016Kl\f\u0014K}I&\\R&9\u0003nU";
        objectArray[76] = ".\u0011#@'\u0014b\u001f=+\u0174e#C5Af\bg\t}H\u001cY$\t.Qq\u001dnA'+ ^n\u0012>Fd\u0014&\u001bDH`\u001e#\nx\u0013!\u0005.x9\u0014{\u001dx\u0006y@w\u0014\u001fD!Wb\u0007$\u0014:P'e#\u001d8U~^s\u0006?\u0010\u001c";
        objectArray[77] = "\u0002\u001dC\u0014\f3N\u0013]\u007f^B\u0003JI\u0014P>L\tEB7r\r\u0019O\u0018K=N\u0015\u0019\u007f";
        objectArray[78] = "s\u0005\u0017\"yv|S\u0017\"\u0001xsA\u000e mJ.\u0001V}\u0001 l_\f5|tz\u0004\u0017G<o|_\u001c:hy'Dn~?c{T^ydvr]n{da`_U+\u007ff%=W{1ao\f\u0012xd-u=";
        objectArray[79] = "H\u000b\u0000{_|\u0013J\u001bv-.J\u001a\u001f+zy\u0010JBG\u0011{Z\u001d\u0001*U1\u0012\u0014";
        objectArray[80] = ">,{<|!p'r`\u00042-9\u0015:a3$:%ytlqE";
        objectArray[81] = "\u001bUCi\u000e+U\u0012\u0006n2-G\u0014\u00182^\u001f\u0014PEd2!\u001b\u000eB-Nq\u0011QEU\u000e-V\u0016\u001an^6QSx";
        objectArray[82] = "w\u0012YgUT/\u001e\u001dk\u0016,+B\u001fkO@\u0019\u0014S1\u0019\u0016N\u0013\u0006wVNuC\u001dp\u0013,";
        objectArray[83] = "%M\u0014yL\u0000gK\u0016|*\u001f1\bJwF-eL\u0010.\u0011za\u0006HrX\u00075\u0010\u0013i*";
        objectArray[84] = "\u001dB\u0010v\u0017U\u0018L\u001d4(\t\u001f^\u0019(D;O\u001f@s(P\u0017^\u0007-\u0013\u0000\fYBO";
        objectArray[85] = "0\b_2|t?^_2\u0004z0LF0hHf\t\u0018o=\u001f`BD5vb4T\u001f.\u0004#8LX5?s#K\u001dW";
        objectArray[86] = "+\u0015\\\tPq/\u0015\u0010\u0014\u0004\u0010wB\u001d\u000bY|E\u0016XR\u0006\u0010.J\u001d\u0015\\+~Q\u001aP>";
        objectArray[87] = "N_$wB~\u001b\t`w\u0004C\u0019W3z\u0012\u0014N\u000ff%CCN_$wB~\u001b\t`w\u0004";
        objectArray[88] = "`\u0006\u0002>Z/,\b\u001cU\u01e4^/\u0006\u000bm\u0019\"a\r\u00021";
        objectArray[89] = "-\u0002H252-TI#_lw_\u00152\b;-\bJ^c9gX\u000b3's/Q";
        objectArray[90] = "Cs+\u001fi!\u0001wi\\\u0002\u0170~qa\u0003`8\u0003%wX{J";
        objectArray[91] = "\u0010\u0018QrK=\u0012\u0005O7.#N+K7D;D.V0G.)^\u001cv\u0013=I\u001c\u001c1\u0011g)";
        objectArray[92] = ",+\u00128\u001bLv;\u00158kO\u007f%\ra\u0007}+dV;T*.b\u001cl\u0011Gj(Tek\u0017`;\u000ft\u0016Cv`\u0014\u0006";
        objectArray[93] = "TFW3e\u0017\\\u0016\fq\u0001\u0012@QR.m \u0017\u0013\bq=w\u0014\u0014\b.j\u001cR_K,lw";
        objectArray[94] = "\u0018:e\fjN\u0004|zHPZ\u00029\u001e\r4F\u0011tb\noD\u001fE \u0010>F\u0000uc\u0005a\u0013\u007f{{\u001b4]O8nDa\"";
        objectArray[95] = ",|(3]\u0005.\"#?%\f7}a'_\nP$\"?O\u001d=`hwFgl#h$_\n(i -%Z\"z{<X\u000e4!`N";
        objectArray[96] = "Ul~\nL\u0004\u000f|y\n<\u0007\u0006baSP5R =\u000f\u0002bW%p^F\u000f\u0013o8W<^PokNQ\u001a\u001a'b4\u0000Y\u001at{YD\u0013R}\u0001\b\u0007\u0013\u0001dlLM[\b\u001e";
        objectArray[97] = "n|\u0005\u0015\u0018tcy]\t{{?\u007f`\u0013\u0006$c{\r\u0007\u001a%9\u0019\n\u0004A#<t\u001e\u0018@y^s\u001dCF|3g\u0001B\u001c\u001e";
        objectArray[98] = "_&>\u0018\u0002D\u0011a{\u001f>B\u0003geCRpP#4\u001a>\u001a\u001cygVCN\n\"|$";
        objectArray[99] = "\"vH=,C7)O=N\u0014.\u007fFk\u0019Fu(\u001e<N\u00146pLw>\u0011>mO";
        objectArray[100] = "\u000b$\u001cP6~I\"\u001eUPa\u001faB^<SK%\u001a\tl\u0004\u000b$\u001cP6~I\"\u001eUP";
        objectArray[101] = "e\tW~\u000bG#B\u0014|\r,9]\u0011y\u0007@\u000b\u0001P'\\,%[\bc\u0004L-\u000bS!`";
        objectArray[102] = "H<\bUn0\u0001wSY,[\u0014`\u0017Is7&6S\u0016)dqn\u0017R()M5VI%[J=RE~kJkST\u0014";
        objectArray[103] = "m\u0017Z}>\u001e8A\u001e}x#:\u001fMpntmG\u0018/3#m\u0017Z}>\u001e8A\u001e}x";
        objectArray[104] = "OSKY\u0006mD\u0018V\u000egdO\u0004S\u000f00\u0015V\r^gc\u001f\u000f\r\u001b\u001b3\u0015P\n";
        objectArray[105] = "\u0003j{3xhOdeX\u021c\u0019\u000e8m29tJr%;C%\trv\".aC:\u007fX\u007f\"Cif5;h\u000b`\u001c;?b\u000eq `~y\u0003\u0003ea}pTy'g\u007fu2~#?;~L>w32\u0019\u000ef`&!\"^}gcCc\\d}!1rCnxX";
        objectArray[106] = ";\u001b^m5n`ZE`G<9\nA=\u0010kcZ\u001dQ{i)\r_<?#a\u0004";
        objectArray[107] = "S;\f;\u001ak\u001f5\u0012P\u00c9\u001a\r2\u0002i\u001e#\b<\u000f+";
        objectArray[108] = "y;(Q@mld/Q\":u2&\u0007uh.e~W\":m=,\u001bR?e /";
        objectArray[109] = "\rk\fs+:\u0002=\fsS4\r/\u0015q?\u0006PhO.S(Ym\u001cp)j_o\u0019\u0016*:\u0005)\u0011v\"j^ku";
        objectArray[110] = "JAX\u0016_\u0000H\\FS:\u000b\u001fR%\u0012\u0001\u0013\u0019DHVK[\u0010>\u0019KF\u001c\u0011\u0005IPAYs";
        objectArray[111] = "]o\u0006/\u0011U\u001fkDlz\u0578`mL3\u0018L\u001d9Zh\u0003>";
        objectArray[112] = "B|::,V^:%~\u0016UH\u007fA;r^K2=<)\\E\u0003\u007f&x^Z3<3'\u000b%";
        objectArray[113] = "\u0010_g\u0017\u001b9RYe\u0012}&\u0004\u001a9\u0019\u0011\u0014P^aNDCP^!\u0004\u001d=\u0017\u001e%\u0003\u001aC\u0010_g\u0017\u001b9RYe\u0012}";
        objectArray[114] = "#hZBR\u0005e#\u0019@Tn\u007f<\u001cE^\u0002M`]\u001f\u0001np,Z\u0018[\u0003d0[B9";
        objectArray[115] = "PwJn\r?_!Jnu1P3Sl\u0019\u0003\u0006v\r3OT\u0000=Qi\u0007)T+\nruiO-Qy\b=YvJ\u000b";
        objectArray[116] = "\u001c$]B\u0000i\u001cr\\Sj7Fy\u0000B=`\u001c.].VbV~\u001eC\u0012(\u001ew";
        objectArray[117] = ",}E}[o./O#jwh8$y\u0018mw6Y-\u000e6lD\u001a!\u0004kjtY4[>\u0015zA*\u000ep%9Tu[\u000f";
        objectArray[118] = "\u0010p257\u001e\u0018 iwS\u001b\u0004g7(?)S%mvn~U~+11E\u0005e,tS";
        objectArray[119] = "\f^&\rv[\u0001[~\u0011\u0015TUKC\u000bh\u000b\u0001Y.\u001ft\n[;)\u001c/\f^V=\u0000.V<Q>[(SQE\"Zr1";
        objectArray[120] = "x1wt&$oxgmE9\u007fues)\u000b/4:$Ea`kgf85v0|\u0014";
        objectArray[121] = "&T`\r|Z)\u0002`\r\u0004T&\u0010y\u000fhfw\\(V?1:Qb\u0016<\buRk\b\u0004";
        objectArray[122] = "0\u0003]\u0003\u0014\u0002eU\u0019\u0003R?g\u000bJ\u000eDh0S\u001fV\u0013?0\u0003]\u0003\u0014\u0002eU\u0019\u0003R";
        objectArray[123] = "B@%\u0012~VM\u0016%\u0012\u0006XB\u0004<\u0010jj\u001fDdH\u0006VO\u0019,H~\u0003\u0012\u0015 w";
        objectArray[124] = "#\\\u0011/\u0011{#\u0005\u0001`C\u0019\u0434gE\"\u0011{h\u001a\u00114J`";
        objectArray[125] = "sd\u0011.\u007f\u0012e{Qj\u0013\u0007vrM9DT&'\u0016UzXq%Q)*R.\"";
        objectArray[126] = "V#%tY^\u001a-;\u001f\u01fa/\u001es|v\u0004U\\u~sbV\f/8{\u0002^\\tz\u001f";
        objectArray[127] = "\u0010.\u0007\u0018\bzExC\u0018NGG&\u0010\u0015X\u0010\u0010~EJ\bG\u0010.\u0007\u0018\bzExC\u0018N";
        objectArray[128] = "z6\u0015\u000fu?80\u0017\n\u0013 nsK\u0001\u007f\u0012:7\u0011X/E>}I\u0004a8jk\u0012\u001f\u0013";
        objectArray[129] = "\nQ?\u001b_5D\u0016z\u001cc3V\u0010d@\u000f\u0001\u0005U=\u001dc?\n\n>_\u001fo\u0000U9'\tnI\fg_\u001e'Y\u0015\u0004";
        objectArray[130] = "$0\u0001vQP61X4l\u000f#6\u0002+\u0000=svSsl\u00003p_.\u0001\u0014/q\u0005L\u0006\u0017tw\u0000!\u0012\u000bu-b&\u0011Ps(\u000f2\rQ)J";
        objectArray[131] = "#u\u0004\u0003f4##\u0005\u0012\fdq>]$khuE\u0000\u001dnfj8T\u000b5}\u0018";
        objectArray[132] = "4I@\\%so\b[QW*:I[\u0007;\u0018m\u000b\u0007YoOn\rC\u001a71)MG\u001d0Ok\u000eJ\n-\"/D\u0002\u0003W,+N\u0007\u0012kwjU\n`";
        objectArray[133] = "c\u001dNY }!\u001bL\\FbwX\u0010W*P#\u001cH\u000e}\u0007b@\u0014^w{e\u001b\u0016PF";
        objectArray[134] = "p\bxV\\R'Pr\u0015&\u0005}\u0000|\u0006qR\"]'jKSe\b`\u0001D\u0005e\b";
        objectArray[135] = "\u0017\tA|0\f\u0002VF|R[\u001b\u0000O*\u0005\t@W\u0017{R[\u0003\u000fE6\"^\u000b\u0012F";
        objectArray[136] = "J/m\u001e30\u0016*i\u001a-\u000b\u0016)q\u0004(g${6]\u007f:s'q\u001fsyO|0\u0004~\u000b";
        objectArray[137] = "\u001a%w\u001eO\u001f\u001a|gQ\u001d}\u03da\u001e'\\\u0017\u0011^f\u007fPS\u001d\u001d";
        objectArray[138] = "y$\f*O\u000b!(H&\fs%tJ&U\u001f\u0017 \f|\u000fO@$D$P\u0001=pR\u007fKs}kT$@\u000e)}\u000f?2N2{T4O\u001a$ OFK\u0018%cR&CH~!6";
        objectArray[139] = "U\u0015b\u001e%fQ\u0015.\u0003q\u0007\tB#\u001c,k;\u0016gMq\u0007\u000fS$@9;T\u0012?MKd\u0010Tc\u000ew?QOn|2>RF9\u0006p8PC_\u0006%`\rV-\u0017:j\b/";
        objectArray[140] = "\u000f=\"trk\n3/6M7\r!+*!\u0005\\mt}|R\u000e$)#=\"\u000b,4 Mn\u0005!5/v>\u001e&pM";
        objectArray[141] = "=^\u0007l~\u00152\u001c\u0010mB\u000f2\u001b\u001f4.=aWOlrjc\u0002\u0003- Q3\u0019\u0004hB";
        objectArray[142] = "V\u00067@7t\u000e@\"\u0007c\u0015\u0001Z\"\u001e?BV\u0003uFh\u0015V\u0002u\u001d8~\u0010I6\u001f>";
        objectArray[143] = "\\d[~3FNe\u0002<\u000e\u0019[bX#b+\u000b\"\tz\u000eM\u000b%\u0004xm\u0003L`\u0003Dd\u0001\f#Z)p\u001d\ry8+n\u0015\u000f!\u0001.`\u0018M\u001eR94ATsF%5\u001b6tE~3\u001e[`Y\u007fi|\\c\u0002yl\u0011H\u007f\u0003#\u000e";
        objectArray[144] = "'p\\2Y**u\u0004.:.sr^$:|,dS$W8f,Z^\u0006{f\u007fC3B1.v9";
        objectArray[145] = "(q_BVn((O\r\u0004\f\u048bJ\u000bOVnc7_Y\ru";
        objectArray[146] = "ATkn^\u007fT\u000bln<(M]e8kz\u0016\n=m<(URo$L-]Ol";
        objectArray[147] = "t_m)<\u001bt\u0006}fny\u0225d=jdD)\n56b\u0004 ";
        objectArray[148] = "SSx\u0012/\u007fS\u0005y\u0003E*\u0005\u001f!\u0019)\u0018YSp~yt\u0019\t;\u0013=>Q\u0000AB~>\u0002\u0019,\u00064v\u000bc}E4%\u0012\u000e9\u000f|,hXqG)%XX'F8O";
        objectArray[149] = "_<|l\u0014\u0011_j}}~O\u0005a!l)\u0018_6x\u0000B\u001a\u0015f?m\u0006P]o";
        objectArray[150] = "-%\u007fdyja+a\u000f\u03dc\u001b!>zm0fu(!vB&n.z}?rxua\u000f\u007fi~.jr+\u007f%5\u0018v)~f(x~y%$L";
        objectArray[151] = "v#\u001b(\u0004\".e\u000eoPC!\u007f\u000ev\f\u0014v&Z(\\Cv'Yu\u000b(0l\u001aw\r";
        objectArray[152] = "\u0003/2x\u0005bXn)uw0\u0001>-( g[nsDKe\u001193)\u000f/Y0";
        objectArray[153] = "v`\u0011_Vvt.\u0000GQ\u0006\u0394QVXQx-j\u0006CV=O";
        objectArray[154] = "\u000eG8BXEBI&)\u02d34\u0004\u001efE\t\u0004\u0004HgTc\r\u000f\u0012bK\u0003O\u000fU`\u0011c";
        objectArray[155] = "As\u000b-\u001f+\u0001'\u0007$x0Q0\f2\u0014\u0002\u0005rUdEUN,\u001d2\u0014j[>\u0013lx(\u0003+\u00142\u0006hW'\u001dU";
        objectArray[156] = "cd\u0015\u000e}\u000ec2\u0014\u001f\u0017P99H\u000e@\u0007cn\u0014b+\u0005)>V\u000foOa7";
        objectArray[157] = " M\u0010$0*x\u0011\u0001:qHv\u0010\u0010\u0012m-t\u001b\u0017?k.b}Uoo4c\u0016\u001c$48!}";
        objectArray[158] = "n(\u00174Cpis\u0002=J@9w\u00045F\u0017n,Yi\u0011@n(\u00174Cpis\u0002=J";
        objectArray[159] = "<_S\u0013\u000b^1Z\u000b\u000fhOu@J\u007fT\u000f}PL\u0012\u0010E5Y6CSEf@[\u0007\u0019\ro:";
        objectArray[160] = "QfR\u00125\u0019\u001f!\u0017\u0015\t\u001f\r'\tIe-_`P\u001e8z\u0003'\u0012\u0012{FXf\t\u001f\t";
        objectArray[161] = "pNA%CZl\b^ayLzT]\"\u00146oU^2HJh\u000e\\<y\br_^#IKg\u0000\u000b\\";
        objectArray[162] = "Lu\u001a\u00146j\u0016e\u001d\u0014Fi\u001f{\u0005M*[K:^\u001a{\fN<\u0014@<a\nv\\IF0Iv\u000fP+t\u0003>\u0006*";
        objectArray[163] = "*E0<\u0005hq\u0004+1w1$E+g\u001b\u0003p\u0001q=w75BwrKltYz\u0000Ko8S1m\u000f%pZK";
        objectArray[164] = ")eKQv\u0004);Y\u001dK\u001c\" YF'.rb\u0004\u0010K\u001epeEJq\u000b(bF!w\u001c3\"[\u001a'\u00074g9";
        objectArray[165] = "W\u0002p9D)W[`v\u0016K\u04089$4D)\u001cDp\"\u001f2";
        objectArray[166] = "\u0000\"wdDv\u0000{g+\u0016\u0014\u01e9\u0019''\u0016hH(b$C$R";
        objectArray[167] = "p=H\u0017b\u0000*-O\u0017\u0012\u0003#3WN~1wp\u0007\u0013(frtFCh\u000b6>\u000eJ\u0012[<-U[o\u000f*vN)";
        objectArray[168] = "\nr\f{g\u0017Ht\u000e~\u0001\b\u001e7Rum:Js\b,9mN9Pps\u0010\u001a/\u000bk\u0001";
        objectArray[169] = "\u0017`F&[#@8Le!t\u001ahBvv#D?\u001a\u001a\\g\u001a\u007f@ \u0019v\u0006d";
        objectArray[170] = "a/2(3\u0018/!f3PO\u007f'<:\u0007\u001d$qclPQ};*n!\u0011q.c";
        objectArray[171] = "6\u0003$6N@>S\u007ft*E\"\u0014!+FwuVx}\u0016 vQ<w\u0016F0U1}S 6Q\u007f%LZtW} *]p\u000f9+T\u001d$\u00030L\u0013\u001ar\n/-\u0017\u001a>\u0017{L";
        objectArray[172] = "\u0006>s\"|_\u001a\u007f 1\rQ\u001d,x7Z\u0006Gz'[w@\u00138m;k\u0001@+";
        objectArray[173] = "vo\u0004+F\u0012d!\u0014:$\u02e7\u0019\u007f\u0001|\u0018\u001e&c\u0005x\u001c";
        objectArray[174] = "+u%c\t()'/=8'\u007f0DgJ*p>93\\qkLz?V,m|9*\ty\u0012";
        objectArray[175] = "He\\#Ve\u00168Dg6O+n\u0006a\n=H A$\r\u0001D?Rc\t8A1_!6kVe\u00068[\u007fJd\\Z";
        objectArray[176] = "]D?.*z\u0011J!E\u012a\u000bU\u00149| kWF3\"";
        objectArray[177] = " ?#'[C i\"61\u001dzb~'fJ 5 K\rHje`&I\u0002\"l";
        objectArray[178] = "|Z=~isoS%`\u0017\u0270\u001f\u0002{'+,|L<b,\u0010\"A$~emvW\u007fe\u0017scHzn+(\"Sw\u001c";
        objectArray[179] = "\u001b{\f0\u000f(Wu\u0012[\u01c1YIn\u0010gFe\u0012/\u000bj4h\u0017)WgW&PlP[\b<Vl\t`X'Q)kfF;H`\u00162P`S\u0012\u0001&\u000edH\u007f\u0015:\u000f>*";
        objectArray[180] = "\u00159BK\u001ee[2K\u0017ff\n,L2\u0000x\u00171E\u0017ffT+F\u001d\u0005t\bi\u0011s\u0018p\u0005hT\u000fV{\f4,";
        objectArray[181] = "zcAF9G?`\u0014\n#v&2\rZ/\u001a\u0014fK\u0002pHCfOH1\u0018%$\u001cSpGC";
        objectArray[182] = "rIQi,0p\u0014\u001daQhf\nJa<Rg\tWi<\tp\u0017\\pix0\u001bI9Q{`\u0005Jnnnr\u000b\u0014\u0002#iq\u0013A=6{\u007fM-m1`9K\u0014h?m{t";
        objectArray[183] = "}tXi\"M?p\u001a*I\u045b@v\u0012u+T=\"\u0004.0&y!\n*-H|*](2&";
        objectArray[184] = ".%=dZJs?d|b\u0015 Dj{\u0002L1}=#\b\u000f";
        objectArray[185] = "%j\" '\u001c~+9-UE+j9{9w\u007f.c,U\u001c}g3f8X7/:\u001ci\u001b7|#q-Q\u007fuY nQ,l4d$\u0019%\u0016e'$J<{!mlCF";
        objectArray[186] = "FNS;\u001d\u0014\n@MP\u0255e\u0010XO)\u001c\t\f\u001ePm";
        Object[] objectArray2 = objectArray;
        objectArray[187] = "Ys`O|8\f%$O:\u0005\u0005wfF'i7$ \u0018\u007f8`#\"^:e\u001edbZ=b`";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GlobalsImpl3.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                GlobalsImpl3.e[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = GlobalsImpl3.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GlobalsImpl3.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = GlobalsImpl3.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = GlobalsImpl3.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GlobalsImpl3.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GlobalsImpl3.c(clazz3, string2, clazz2)) != null) {
                    GlobalsImpl3.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GlobalsImpl3.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GlobalsImpl3.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GlobalsImpl3.f(672647282662365L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = GlobalsImpl3.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GlobalsImpl3.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = GlobalsImpl3.e(l, l2);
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
                clazz3 = GlobalsImpl3.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GlobalsImpl3.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GlobalsImpl3.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        GlobalsImpl3.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GlobalsImpl3.f(672647282662365L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GlobalsImpl3.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GlobalsImpl3.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GlobalsImpl3.f(672647282662365L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a4' || c == '\u00e2' || c == '\u00ee' || c == '\u00d1') {
                field = GlobalsImpl3.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GlobalsImpl3.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = GlobalsImpl3.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GlobalsImpl3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(GlobalsImpl3.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

