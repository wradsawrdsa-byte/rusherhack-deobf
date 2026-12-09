/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.accessors.world.IMixinClipContext;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class GlobalsImpl11
implements Globals {
    private static final Int2ObjectMap<class_243[]> field591;
    private static int field406;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static class_243 method36(class_1297 object, boolean bl) {
        CallSite callSite;
        block34: {
            int n;
            int n2;
            CallSite callSite2;
            Object object2;
            CallSite callSite3;
            CallSite callSite4;
            CallSite callSite5;
            CallSite callSite6;
            CallSite callSite7;
            CallSite callSite8;
            long l;
            block32: {
                block33: {
                    l = a ^ 0x1B05F3E46378L;
                    Object class_12972 = object;
                    callSite8 = GlobalsImpl11.b("k", (Object)class_12972, (long)4389888260653777132L, (long)l);
                    callSite7 = GlobalsImpl11.b("k", (Object)callSite8, (long)4389752693334996270L, (long)l);
                    CallSite callSite9 = callSite8;
                    callSite6 = GlobalsImpl11.b("\u00a5", (Object)GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("\u00da", (Object)GlobalsImpl11.b("W", (long)4390462670625422481L, (long)l), (long)4389133021842885693L, (long)l), (long)4386384657990118493L, (long)l), (Object)callSite9, (long)4382819619045515686L, (long)l);
                    callSite5 = GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("\u00da", (Object)GlobalsImpl11.b("W", (long)4390462670625422481L, (long)l), (long)4389133021842885693L, (long)l), (long)4386384657990118493L, (long)l);
                    callSite4 = GlobalsImpl11.b("\u00a5", (Object)GlobalsImpl11.b("\u00da", (Object)GlobalsImpl11.b("W", (long)4390462670625422481L, (long)l), (long)4389133021842885693L, (long)l), (long)4387873091374318870L, (long)l);
                    callSite3 = GlobalsImpl11.b("\u00a5", (Object)callSite9, (double)2.0, (long)4388592969037743184L, (long)l);
                    object2 = callSite7;
                    callSite2 = GlobalsImpl11.b("\u00a5", (long)4383949518918274590L, (long)l);
                    try {
                        try {
                            n2 = ((CallSite)callSite3).length;
                            if (callSite2 == false) break block32;
                            if (n2 != 0) break block33;
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                        }
                        return object2;
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                    }
                }
                CallSite callSite10 = callSite3;
                callSite10[3 & 4] = GlobalsImpl11.b("k", (Object)callSite6, (Object)GlobalsImpl11.b("k", (Object)callSite8, (long)4386326997253615087L, (long)l), (long)4384548441042133623L, (long)l);
                callSite3 = callSite10;
                n2 = ((CallSite)callSite10).length;
            }
            int n3 = n2;
            int n4 = n = 5 >> 3;
            while (n4 < n3) {
                block37: {
                    Object object3;
                    block41: {
                        Object object4;
                        block38: {
                            Object object5;
                            block40: {
                                block35: {
                                    object = callSite3[n];
                                    object = GlobalsImpl11.b("k", (Object)object, (Object)GlobalsImpl11.b("k", (Object)callSite8, (long)4386326997253615087L, (long)l), (long)4388222023741712826L, (long)l);
                                    try {
                                        block36: {
                                            try {
                                                try {
                                                    try {
                                                        callSite = callSite5;
                                                        if (callSite2 == false) break block34;
                                                        reference tmp0 = GlobalsImpl11.b("k", (Object)callSite, (Object)object, (long)4388520344708207297L, (long)l) - GlobalsImpl11.b("k", (Object)callSite5, (Object)object2, (long)4388520344708207297L, (long)l);
                                                        object4 = tmp0 == 0 ? 0 : (tmp0 > 0 ? 1 : -1);
                                                        if (callSite2 == false) break block35;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                                    }
                                                    if (object4 <= 0) break block36;
                                                }
                                                catch (MatchException matchException) {
                                                    throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                                }
                                                if (callSite2 != false) break block37;
                                            }
                                            catch (MatchException matchException) {
                                                throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                            }
                                        }
                                        object4 = bl;
                                    }
                                    catch (MatchException matchException) {
                                        throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                    }
                                }
                                try {
                                    try {
                                        block39: {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (callSite2 == false) break block38;
                                                                    if (object4 == false) break block39;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                                                }
                                                                object4 = GlobalsImpl11.b("k", (Object)object2, (Object)callSite7, (long)4384205352493895417L, (long)l);
                                                                if (callSite2 == false) break block38;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                                            }
                                                            if (object4 != false) break block39;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                                        }
                                                        object5 = callSite5;                                                        object5 = object;
                                                        if (callSite2 == false) break block40;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                                    }
                                                    if (GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("\u00a5", (Object)object3, (Object)object5, (Object)GlobalsImpl11.b("W", (long)4390108457697137184L, (long)l), (Object)GlobalsImpl11.b("W", (long)4383838857397300310L, (long)l), (Object)callSite4, (long)4389725862814730582L, (long)l), (long)4381782628947992690L, (long)l) != GlobalsImpl11.b("W", (long)4387693617630743432L, (long)l)) break block39;
                                                }
                                                catch (MatchException matchException) {
                                                    throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                                }
                                                if (callSite2 != false) break block37;
                                            }
                                            catch (MatchException matchException) {
                                                throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                            }
                                        }
                                        object3 = object;
                                        if (callSite2 == false) break block41;
                                    }
                                    catch (MatchException matchException) {
                                        throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                    }
                                    object5 = callSite6;
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                                }
                            }
                            object4 = GlobalsImpl11.b("k", (Object)object3, (Object)object5, (long)4384205352493895417L, (long)l);
                        }
                        try {
                            if (object4 != false) {
                                return object;
                            }
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)4388335470643073500L, (long)l);
                        }
                        object3 = object;
                    }
                    object2 = object3;
                }
                n4 = ++n;
            }
            callSite = object2;
        }
        return callSite;
    }

    public static class_3965 string82(class_3959 object) {
        long l = a ^ 0x51F739F03773L;
        class_3959 class_39592 = object;
        object = (IMixinClipContext)((Object)class_39592);
        return GlobalsImpl11.decode2(class_39592.method_17750(), class_39592.method_17747(), object.getBlock(), object.getFluid(), (class_3726)((Object)((class_243)((Object)((class_3959.class_3960)((Object)((class_3959.class_242)((Object)object.getCollisionContext()))))))));
    }

    public static class_3965 method18(class_3959 object, Predicate<class_2338> predicate) {
        long l = a ^ 0x21D12BC1E626L;
        class_3959 class_39593 = object;
        object = (IMixinClipContext)((Object)class_39593);
        class_3959 class_39594 = class_39593;
        return class_1922.method_17744(class_39593.method_17750(), class_39593.method_17747(), class_39594, (arg_0, arg_1) -> GlobalsImpl11.lambda$raycast$0(predicate, (IMixinClipContext)object, class_39594, arg_0, arg_1), (class_243)((Object)((BiFunction)((Object)((Function<class_3959, class_3965>)class_39592 -> {
            l = a ^ 0x5E8A891FDAF8L;            return GlobalsImpl11.method11(class_39592.method_17750(), class_39592.method_17747());
        })))));
    }

    public static class_3965 method40(class_243 object, class_243 class_2432, class_2338 class_23382, class_2680 class_26802, class_3959.class_3960 class_39602, class_3959.class_242 class_2422, class_3726 object2) {
        Object object3;
        Object object4;
        CallSite callSite;
        Object object5;
        long l;
        block24: {
            CallSite callSite2;
            block25: {
                CallSite callSite3;
                CallSite callSite4;
                block22: {
                    CallSite callSite5;
                    CallSite callSite6;
                    block23: {
                        l = a ^ 0x6D228309AF90L;
                        callSite4 = GlobalsImpl11.b("\u00a5", (long)-1135297452913229066L, (long)l);
                        class_243 class_2433 = object;
                        object = object2;
                        object2 = class_2433;
                        object = GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("k", (Object)class_39602, (Object)class_26802, (Object)GlobalsImpl11.b("\u00da", (Object)GlobalsImpl11.b("W", (long)-1151099961818976135L, (long)l), (long)-1150421224166829498L, (long)l), (Object)class_23382, (Object)object, (long)-1150352499214795652L, (long)l), (Object)object2, (Object)class_2432, (Object)class_23382, (long)-1150219570232657721L, (long)l);
                        try {
                            if (object == null || class_39602 == GlobalsImpl11.b("W", (long)-1138927152654566004L, (long)l)) break block22;
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-1148969880184120012L, (long)l);
                        }
                        callSite6 = callSite3 = GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("k", (Object)class_26802, (Object)GlobalsImpl11.b("\u00da", (Object)GlobalsImpl11.b("W", (long)-1151099961818976135L, (long)l), (long)-1150421224166829498L, (long)l), (Object)class_23382, (long)-1151984745599485298L, (long)l), (Object)object2, (Object)class_2432, (Object)class_23382, (long)-1150219570232657721L, (long)l);
                        try {
                            if (callSite4 == false) break block23;
                            if (callSite6 == null) break block22;
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-1148969880184120012L, (long)l);
                        }
                        callSite6 = callSite3;
                    }
                    Object object6 = object2;
                    CallSite callSite7 = GlobalsImpl11.b("k", (Object)object6, (Object)GlobalsImpl11.b("k", (Object)object, (long)-1152405887367141591L, (long)l), (long)-1148595854148002263L, (long)l);
                    object5 = GlobalsImpl11.b("k", (Object)object6, (Object)GlobalsImpl11.b("k", (Object)callSite6, (long)-1152405887367141591L, (long)l), (long)-1148595854148002263L, (long)l);
                    if (callSite5 < callSite7) {
                        object = GlobalsImpl11.b("k", (Object)object, (Object)GlobalsImpl11.b("k", (Object)callSite3, (long)-1138337162097882868L, (long)l), (long)-1149286458521624854L, (long)l);
                    }
                }
                try {
                    if (class_2422 == GlobalsImpl11.b("W", (long)-1135206097438269250L, (long)l)) {
                        return object;
                    }
                }
                catch (MatchException matchException) {
                    throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-1148969880184120012L, (long)l);
                }
                callSite3 = GlobalsImpl11.b("k", (Object)class_26802, (long)-1152454931935212368L, (long)l);
                try {
                    if (GlobalsImpl11.b("k", (Object)((Object)class_2422), (Object)callSite3, (long)-1148440140655854868L, (long)l) == false) {
                        return object;
                    }
                }
                catch (MatchException matchException) {
                    throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-1148969880184120012L, (long)l);
                }
                callSite = callSite2 = GlobalsImpl11.b("k", (Object)callSite3, (Object)GlobalsImpl11.b("\u00da", (Object)GlobalsImpl11.b("W", (long)-1151099961818976135L, (long)l), (long)-1150421224166829498L, (long)l), (Object)class_23382, (long)-1138695741686963777L, (long)l);
                try {
                    try {
                        if (callSite4 == false) break block24;
                        if (callSite != GlobalsImpl11.b("\u00a5", (long)-1136368030519582668L, (long)l)) break block25;
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-1148969880184120012L, (long)l);
                    }
                    return object;
                }
                catch (MatchException matchException) {
                    throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-1148969880184120012L, (long)l);
                }
            }
            callSite = callSite2;
        }
        CallSite callSite8 = GlobalsImpl11.b("k", (Object)callSite, (Object)object2, (Object)class_2432, (Object)class_23382, (long)-1150219570232657721L, (long)l);
        try {
            object4 = object == null ? Double.MAX_VALUE : (Object)GlobalsImpl11.b("k", (Object)object2, (Object)GlobalsImpl11.b("k", (Object)object, (long)-1152405887367141591L, (long)l), (long)-1148595854148002263L, (long)l);
        }
        catch (MatchException matchException) {
            throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-1148969880184120012L, (long)l);
        }
        object5 = object4;
        try {
            object3 = callSite8 == null ? Double.MAX_VALUE : (Object)GlobalsImpl11.b("k", (Object)object2, (Object)GlobalsImpl11.b("k", (Object)callSite8, (long)-1152405887367141591L, (long)l), (long)-1148595854148002263L, (long)l);
        }
        catch (MatchException matchException) {
            throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-1148969880184120012L, (long)l);
        }
        double d = object3;
        try {
            if (object5 <= d) {
                return object;
            }
        }
        catch (MatchException matchException) {
            throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-1148969880184120012L, (long)l);
        }
        return callSite8;
    }

    /*
     * Exception decompiling
     */
    public static boolean method44(class_2338 var0, class_2350 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[TRYBLOCK]], but top level block is 13[SWITCH]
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

    private static class_243 method10(class_243 object, class_238 object2) {
        long l = a ^ 0x5ADD93957F54L;
        class_243 class_2432 = object;
        object = object2;
        Object object3 = object2 = class_2432;
        float f = class_3532.method_15363((float)((class_243)object3).field_1352, (float)((class_238)object).field_1323, (float)((class_238)object).field_1320);
        float f2 = class_3532.method_15363((float)((class_243)object3).field_1351, (float)((class_238)object).field_1322, (float)((class_238)object).field_1325);
        float f3 = class_3532.method_15363((float)((class_243)object3).field_1350, (float)((class_238)object).field_1321, (float)((class_238)object).field_1324);
        return new class_243(f, f2, f3);
    }

    public static float string77(class_2338 object) {
        class_2338 class_23382;
        class_238 class_2384;
        block7: {
            Object object2;
            class_2338 class_23383;
            block5: {
                block6: {
                    long l = a ^ 0x2BE9529B0AA7L;
                    int n = GlobalsImpl11.invoke132();
                    class_23383 = object;
                    object2 = object = GlobalsImpl11.b("k", (Object)class_23383.sortMode, (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)6142812268047759217L, (long)l), (Object)class_23383, (long)6125560863116968899L, (long)l);
                    try {
                        try {
                            if (n != 0) break block5;
                            if (((class_265)object2).method_1110()) {
                            }
                            break block6;
                        }
                        catch (MatchException matchException) {
                            throw GlobalsImpl11.a(matchException);
                        }
                        class_2384 = class_259.method_1077().method_1107();
                        class_23382 = class_23383;
                        break block7;
                    }
                    catch (MatchException matchException) {
                        throw GlobalsImpl11.a(matchException);
                    }
                }
                object2 = object;
            }
            class_2384 = ((class_265)object2).method_1107();
            class_23382 = class_23383;
        }
        return GlobalsImpl11.string160(class_2384.method_996(class_23382));
    }

    private static /* synthetic */ class_3965 lambda$raycast$0(Predicate object, IMixinClipContext iMixinClipContext, class_3959 class_39592, class_3959 class_39593, class_2338 class_23382) {
        long l;
        block11: {
            block12: {
                Predicate predicate;
                block10: {
                    Predicate predicate2;
                    block9: {
                        l = a ^ 0x7645808331EFL;
                        int n = GlobalsImpl11.invoke132();
                        predicate = object;
                        try {
                            predicate2 = predicate;
                            if (n != 0) break block9;
                            if (predicate2 == null) break block10;
                        }
                        catch (MatchException matchException) {
                            throw GlobalsImpl11.a(matchException);
                        }
                        predicate2 = predicate;
                    }
                    try {
                        if (!predicate2.test(class_23382)) {
                            return null;
                        }
                    }
                    catch (MatchException matchException) {
                        throw GlobalsImpl11.a(matchException);
                    }
                }
                object = class_23382.sortMode;
                try {
                    try {
                        if (GlobalsImpl11.b("k", (Object)object, (long)7947550002647367980L, (long)l) == false) break block11;
                        if (predicate != null) break block12;
                    }
                    catch (MatchException matchException) {
                        throw GlobalsImpl11.a(matchException);
                    }
                    return null;
                }
                catch (MatchException matchException) {
                    throw GlobalsImpl11.a(matchException);
                }
            }
            object = GlobalsImpl11.b("W", (long)7960737254308950219L, (long)l).comparator;
        }
        return GlobalsImpl11.b("\u00a5", (Object)class_39593.method_17750(), (Object)class_39593.method_17747(), (Object)class_23382, (Object)object, (Object)iMixinClipContext.getBlock(), (Object)((Object)iMixinClipContext.getFluid()), (Object)((IMixinClipContext)((Object)class_39592)).getCollisionContext(), (long)7961522253571111420L, (long)l);
    }

    private static boolean m(class_238 object, float f, float f2) {
        class_238 class_2384;
        block5: {
            int n;
            block4: {
                long l = a ^ 0xBB0526A038DL;
                class_2384 = object;
                object = GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)6637256432115756232L, (long)l), (long)6641262637666995368L, (long)l);
                int n2 = GlobalsImpl11.invoke132();
                try {
                    try {
                        n = class_2384.method_1006((class_243)object);
                        if (n2 != 0) break block4;
                        if (n == 0) break block5;
                    }
                    catch (MatchException matchException) {
                        throw GlobalsImpl11.a(matchException);
                    }
                    n = 4 ^ 5;
                }
                catch (MatchException matchException) {
                    throw GlobalsImpl11.a(matchException);
                }
            }
            return n != 0;
        }
        Object object2 = object;
        class_243 class_2432 = ((class_243)object2).method_1019(class_243.method_1030(f2, f).method_1021(((class_243)object2).method_1022(class_2384.method_1005())));
        return class_2384.method_992((class_243)object, class_2432).isPresent();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static class_243 decode10(class_2338 object, @Nullable class_2350 class_23502, boolean bl) {
        int n;
        double d;
        CallSite callSite;
        double d2;
        Object object2;
        class_238 class_2384;
        Object object3;
        Object object4;
        int n2;
        long l;
        block53: {
            block51: {
                boolean bl2;
                block52: {
                    block50: {
                        class_2350 class_23503;
                        block48: {
                            class_238 class_2387;
                            block47: {
                                Object object5;
                                block45: {
                                    block46: {
                                        l = a ^ 0x46796F2A979L;
                                        n2 = GlobalsImpl11.invoke132();
                                        object4 = object;
                                        object5 = object3 = GlobalsImpl11.b("k", (Object)object4.sortMode, (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)-657093742694738769L, (long)l), (Object)object4, (long)-658525378474221539L, (long)l);
                                        try {
                                            try {
                                                if (n2 != 0) break block45;
                                                if (!((class_265)object5).method_1110()) break block46;
                                            }
                                            catch (MatchException matchException) {
                                                throw GlobalsImpl11.a(matchException);
                                            }
                                            class_2387 = class_259.method_1077().method_1107();
                                            break block47;
                                        }
                                        catch (MatchException matchException) {
                                            throw GlobalsImpl11.a(matchException);
                                        }
                                    }
                                    object5 = object3;
                                }
                                class_2387 = ((class_265)object5).method_1107();
                            }
                            class_2384 = class_2387;
                            object2 = class_2384.method_996((class_2338)object4).method_1005();
                            try {
                                try {
                                    class_23503 = class_23502;
                                    if (n2 != 0) break block48;
                                    if (class_23503 == null) {
                                        return object2;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw GlobalsImpl11.a(matchException);
                                }
                            }
                            catch (MatchException matchException) {
                                throw GlobalsImpl11.a(matchException);
                            }
                            class_23503 = class_23502;
                        }
                        object = class_23503.method_62676();
                        d2 = ((class_265)object3).method_1105(class_23502.method_10166()) / 2.0;
                        object3 = ((class_243)object2).method_1031(((class_243)object).field_1352 * d2, ((class_243)object).field_1351 * d2, ((class_243)object).field_1350 * d2);
                        try {
                            if (!bl) {
                                return object3;
                            }
                        }
                        catch (MatchException matchException) {
                            throw GlobalsImpl11.a(matchException);
                        }
                        callSite = GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)-655192000005994948L, (long)l), (long)-657931293862943140L, (long)l);
                        object2 = object3;
                        object = GlobalsImpl11.b("\u00a5", (Object)callSite, (Object)object2, (Object)class_3959.class_3960.field_17559, (Object)((Object)class_3959.class_242.field_1348), (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)-655192000005994948L, (long)l), (long)-654151317534378365L, (long)l);
                        try {
                            try {
                                bl2 = ((class_3965)object).method_17783().equals((Object)class_239.class_240.field_1332);
                                if (n2 != 0) break block50;
                                if (!bl2) break block51;
                            }
                            catch (MatchException matchException) {
                                throw GlobalsImpl11.a(matchException);
                            }
                            bl2 = ((class_3965)object).method_17777().equals(object4);
                        }
                        catch (MatchException matchException) {
                            throw GlobalsImpl11.a(matchException);
                        }
                    }
                    try {
                        try {
                            if (n2 != 0) break block52;
                            if (!bl2) break block51;
                        }
                        catch (MatchException matchException) {
                            throw GlobalsImpl11.a(matchException);
                        }
                        bl2 = ((class_3965)object).method_17780().equals(class_23502);
                    }
                    catch (MatchException matchException) {
                        throw GlobalsImpl11.a(matchException);
                    }
                }
                try {
                    if (!bl2) break block51;
                    d = ((class_243)((Object)callSite)).method_1025((class_243)object2);
                    break block53;
                }
                catch (MatchException matchException) {
                    throw GlobalsImpl11.a(matchException);
                }
            }
            d = Double.MAX_VALUE;
        }
        d2 = d;
        object = class_2350.values();
        int n3 = ((class_2350[])object).length;
        int n4 = n = 3 & 4;
        while (n4 < n3) {
            block56: {
                double d3;
                class_243 class_2432;
                block57: {
                    class_243 class_2433;
                    block54: {
                        class_2433 = object[n];
                        try {
                            block55: {
                                try {
                                    try {
                                        if (n2 != 0) break block54;
                                        if (!((class_2350)((Object)class_2433)).method_10166().equals(class_23502.method_10166())) break block55;
                                    }
                                    catch (MatchException matchException) {
                                        throw GlobalsImpl11.a(matchException);
                                    }
                                    if (n2 == 0) break block56;
                                }
                                catch (MatchException matchException) {
                                    throw GlobalsImpl11.a(matchException);
                                }
                            }
                            class_2433 = class_2432;
                        }
                        catch (MatchException matchException) {
                            throw GlobalsImpl11.a(matchException);
                        }
                    }
                    Object object6 = ((class_2350)((Object)class_2433)).method_62676();
                    d3 = class_2384.method_990(((class_2350)((Object)class_2432)).method_10166()) / 3.0;
                    class_2432 = ((class_243)object3).method_1031(((class_243)object6).field_1352 * d3, ((class_243)object6).field_1351 * d3, ((class_243)object6).field_1350 * d3);
                    CallSite callSite2 = callSite;
                    d3 = ((class_243)((Object)callSite2)).method_1025(class_2432);
                    object6 = GlobalsImpl11.b("\u00a5", (Object)callSite2, (Object)class_2432, (Object)class_3959.class_3960.field_17559, (Object)((Object)class_3959.class_242.field_1348), (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)-655192000005994948L, (long)l), (long)-654151317534378365L, (long)l);
                    try {
                        block58: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    n4 = ((class_3965)object6).method_17783().equals((Object)class_239.class_240.field_1332) ? 1 : 0;
                                                    if (n2 != 0) break block57;
                                                    if (n4 == 0) break block58;
                                                }
                                                catch (MatchException matchException) {
                                                    throw GlobalsImpl11.a(matchException);
                                                }
                                                n4 = ((class_3965)object6).method_17777().equals(object4) ? 1 : 0;
                                                if (n2 != 0) continue;
                                            }
                                            catch (MatchException matchException) {
                                                throw GlobalsImpl11.a(matchException);
                                            }
                                            if (n4 == 0) break block56;
                                        }
                                        catch (MatchException matchException) {
                                            throw GlobalsImpl11.a(matchException);
                                        }
                                        n4 = ((class_3965)object6).method_17780().equals(class_23502) ? 1 : 0;
                                        if (n2 != 0) break block57;
                                    }
                                    catch (MatchException matchException) {
                                        throw GlobalsImpl11.a(matchException);
                                    }
                                    if (n4 != 0) break block58;
                                }
                                catch (MatchException matchException) {
                                    throw GlobalsImpl11.a(matchException);
                                }
                                if (n2 == 0) break block56;
                            }
                            catch (MatchException matchException) {
                                throw GlobalsImpl11.a(matchException);
                            }
                        }
                        n4 = d3 == d2 ? 0 : (d3 < d2 ? -1 : 1);
                    }
                    catch (MatchException matchException) {
                        throw GlobalsImpl11.a(matchException);
                    }
                }
                try {
                    if (n2 != 0) continue;
                    if (n4 >= 0) break block56;
                }
                catch (MatchException matchException) {
                    throw GlobalsImpl11.a(matchException);
                }
                object2 = class_2432;
                d2 = d3;
            }
            n4 = ++n;
        }
        return object2;
    }

    public static class_3965 method31(class_243 object, class_243 class_2432, class_3959.class_3960 class_39602, class_3959.class_242 class_2422, class_1297 object2) {
        long l = a ^ 0x35A03DE612B1L;
        class_243 class_2433 = object;
        object = object2;
        object2 = class_2433;
        return GlobalsImpl11.decode2((class_243)object2, class_2432, class_39602, class_2422, (class_3726)((Object)((class_243)((Object)((class_3959.class_3960)((Object)((class_3959.class_242)((Object)((class_3726)((Object)GlobalsImpl11.b("\u00a5", (Object)object, (long)5561371534282388703L, (long)l)))))))))));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static class_3965 decode2(class_243 class_2432, class_243 class_2433, class_3959.class_3960 class_39602, class_3959.class_242 class_2422, class_3726 class_37262) {
        CallSite callSite;
        double d;
        double d2;
        double d3;
        int n;
        int n2;
        int n3;
        class_2818 class_28182;
        class_2338.class_2339 class_23392;
        int n4;
        int n5;
        int n6;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        int n7;
        long l;
        block79: {
            double d9;
            block78: {
                double d10;
                double d11;
                block77: {
                    block76: {
                        double d12;
                        double d13;
                        block75: {
                            block74: {
                                double d14;
                                block73: {
                                    int n8;
                                    block71: {
                                        block72: {
                                            double d15;
                                            block70: {
                                                int n9;
                                                block68: {
                                                    block69: {
                                                        double d16;
                                                        block67: {
                                                            int n10;
                                                            block65: {
                                                                block66: {
                                                                    block64: {
                                                                        CallSite callSite2;
                                                                        block63: {
                                                                            l = a ^ 0x453E3572867DL;
                                                                            n7 = GlobalsImpl11.string19();
                                                                            class_243 class_2434 = class_2432;
                                                                            class_2432 = class_2433;
                                                                            class_2433 = class_2434;
                                                                            try {
                                                                                class_243 class_2435;
                                                                                class_243 class_2436;
                                                                                try {
                                                                                    class_2436 = class_2433;
                                                                                    class_2435 = class_2432;
                                                                                    if (n7 == 0) return GlobalsImpl11.method11(class_2436, class_2435);
                                                                                    if (!class_2436.equals(class_2435)) break block63;
                                                                                }
                                                                                catch (MatchException matchException) {
                                                                                    throw GlobalsImpl11.a(matchException);
                                                                                }
                                                                                class_2436 = class_2433;
                                                                                class_2435 = class_2432;
                                                                                return GlobalsImpl11.method11(class_2436, class_2435);
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw GlobalsImpl11.a(matchException);
                                                                            }
                                                                        }
                                                                        d8 = class_3532.method_16436(-1.0E-7, class_2432.field_1352, class_2433.field_1352);
                                                                        d7 = class_3532.method_16436(-1.0E-7, class_2432.field_1351, class_2433.field_1351);
                                                                        d6 = class_3532.method_16436(-1.0E-7, class_2432.field_1350, class_2433.field_1350);
                                                                        d5 = class_3532.method_16436(-1.0E-7, class_2433.field_1352, class_2432.field_1352);
                                                                        d4 = class_3532.method_16436(-1.0E-7, class_2433.field_1351, class_2432.field_1351);
                                                                        d9 = class_3532.method_16436(-1.0E-7, class_2433.field_1350, class_2432.field_1350);
                                                                        n6 = class_3532.method_15357(d5);
                                                                        n5 = class_3532.method_15357(d4);
                                                                        n4 = class_3532.method_15357(d9);
                                                                        class_23392 = new class_2338.class_2339(n6, n5, n4);
                                                                        class_28182 = (class_2818)((Object)GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)-2745566428247852117L, (long)l), (int)(class_23392.method_10263() >> 4), (int)(class_23392.method_10260() >> 4), (Object)GlobalsImpl11.b("W", (long)-2747043906080584498L, (long)l), (3 & 4) != 0, (long)-2749709453006029592L, (long)l));
                                                                        try {
                                                                            if (class_28182 == null) {
                                                                                return GlobalsImpl11.method11(class_2433, class_2432);
                                                                            }
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw GlobalsImpl11.a(matchException);
                                                                        }
                                                                        class_2338.class_2339 class_23393 = class_23392;
                                                                        CallSite callSite3 = callSite2 = GlobalsImpl11.b("\u00a5", (Object)class_2433, (Object)class_2432, (Object)class_23393, (Object)GlobalsImpl11.b("k", (Object)class_28182, (Object)class_23393, (long)-2748419354637472197L, (long)l), (Object)class_39602, (Object)((Object)class_2422), (Object)class_37262, (long)-2742919542353654162L, (long)l);
                                                                        try {
                                                                            if (n7 == 0) return callSite3;
                                                                            if (callSite3 == null) break block64;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw GlobalsImpl11.a(matchException);
                                                                        }
                                                                        callSite3 = callSite2;
                                                                        return callSite3;
                                                                    }
                                                                    d7 -= d4;
                                                                    d6 -= d9;
                                                                    n3 = class_3532.method_17822(d8 -= d5);
                                                                    n2 = class_3532.method_17822(d7);
                                                                    n = class_3532.method_17822(d6);
                                                                    try {
                                                                        try {
                                                                            n10 = n3;
                                                                            if (n7 == 0) break block65;
                                                                            if (n10 != 0) break block66;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw GlobalsImpl11.a(matchException);
                                                                        }
                                                                        d16 = Double.MAX_VALUE;
                                                                        break block67;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw GlobalsImpl11.a(matchException);
                                                                    }
                                                                }
                                                                n10 = n3;
                                                            }
                                                            d16 = (double)n10 / d8;
                                                        }
                                                        d3 = d16;
                                                        try {
                                                            try {
                                                                n9 = n2;
                                                                if (n7 == 0) break block68;
                                                                if (n9 != 0) break block69;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw GlobalsImpl11.a(matchException);
                                                            }
                                                            d15 = Double.MAX_VALUE;
                                                            break block70;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw GlobalsImpl11.a(matchException);
                                                        }
                                                    }
                                                    n9 = n2;
                                                }
                                                d15 = (double)n9 / d7;
                                            }
                                            d8 = d15;
                                            try {
                                                try {
                                                    n8 = n;
                                                    if (n7 == 0) break block71;
                                                    if (n8 != 0) break block72;
                                                }
                                                catch (MatchException matchException) {
                                                    throw GlobalsImpl11.a(matchException);
                                                }
                                                d14 = Double.MAX_VALUE;
                                                break block73;
                                            }
                                            catch (MatchException matchException) {
                                                throw GlobalsImpl11.a(matchException);
                                            }
                                        }
                                        n8 = n;
                                    }
                                    d14 = (double)n8 / d6;
                                }
                                d7 = d14;
                                try {
                                    d13 = d3;
                                    if (n3 <= 0) break block74;
                                    d12 = 1.0 - class_3532.method_15385(d5);
                                    break block75;
                                }
                                catch (MatchException matchException) {
                                    throw GlobalsImpl11.a(matchException);
                                }
                            }
                            d12 = class_3532.method_15385(d5);
                        }
                        d6 = d13 * d12;
                        try {
                            d11 = d8;
                            if (n2 <= 0) break block76;
                            d10 = 1.0 - class_3532.method_15385(d4);
                            break block77;
                        }
                        catch (MatchException matchException) {
                            throw GlobalsImpl11.a(matchException);
                        }
                    }
                    d10 = class_3532.method_15385(d4);
                }
                d5 = d11 * d10;
                try {
                    d2 = d7;
                    if (n <= 0) break block78;
                    d = 1.0 - class_3532.method_15385(d9);
                    break block79;
                }
                catch (MatchException matchException) {
                    throw GlobalsImpl11.a(matchException);
                }
            }
            d = class_3532.method_15385(d9);
        }
        d4 = d2 * d;
        block58: while (true) {
            CallSite callSite4;
            double d17 = d6;
            while (true) {
                class_2818 class_28183;
                block90: {
                    block91: {
                        block88: {
                            int n11;
                            int n12;
                            block89: {
                                class_2338.class_2339 class_23394;
                                block92: {
                                    double d18;
                                    block86: {
                                        block87: {
                                            block82: {
                                                block83: {
                                                    double d19;
                                                    block84: {
                                                        block85: {
                                                            block81: {
                                                                try {
                                                                    block80: {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (d17 <= 1.0) break block80;
                                                                                            double d20 = d5 - 1.0;
                                                                                            d18 = d20 == 0.0 ? 0 : (d20 < 0.0 ? -1 : 1);
                                                                                            if (n7 == 0) break block81;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw GlobalsImpl11.a(matchException);
                                                                                        }
                                                                                        if (n7 == 0) break block81;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw GlobalsImpl11.a(matchException);
                                                                                    }
                                                                                    if (d18 <= 0) break block80;
                                                                                }
                                                                                catch (MatchException matchException) {
                                                                                    throw GlobalsImpl11.a(matchException);
                                                                                }
                                                                                double d21 = d4 - 1.0;
                                                                                d18 = d21 == 0.0 ? 0 : (d21 < 0.0 ? -1 : 1);
                                                                                if (n7 == 0) break block81;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw GlobalsImpl11.a(matchException);
                                                                            }
                                                                            if (d18 > 0) return GlobalsImpl11.method11(class_2433, class_2432);
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw GlobalsImpl11.a(matchException);
                                                                        }
                                                                    }
                                                                    d18 = d6 == d5 ? 0 : (d6 < d5 ? -1 : 1);
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw GlobalsImpl11.a(matchException);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (n7 == 0) break block82;
                                                                        if (d18 >= 0) break block83;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw GlobalsImpl11.a(matchException);
                                                                    }
                                                                    d19 = d6 == d4 ? 0 : (d6 < d4 ? -1 : 1);
                                                                    if (n7 == 0) break block84;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw GlobalsImpl11.a(matchException);
                                                                }
                                                                if (d19 >= 0) break block85;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw GlobalsImpl11.a(matchException);
                                                            }
                                                            n6 += n3;
                                                            d6 += d3;
                                                            class_23394 = class_23392;
                                                            break block92;
                                                        }
                                                        d19 = n4 + n;
                                                    }
                                                    n4 = (int)d19;
                                                    d4 += d7;
                                                    class_23394 = class_23392;
                                                    break block92;
                                                }
                                                d18 = d5 == d4 ? 0 : (d5 < d4 ? -1 : 1);
                                            }
                                            try {
                                                if (n7 == 0) break block86;
                                                if (d18 >= 0) break block87;
                                            }
                                            catch (MatchException matchException) {
                                                throw GlobalsImpl11.a(matchException);
                                            }
                                            n5 += n2;
                                            d5 += d8;
                                            class_23394 = class_23392;
                                            break block92;
                                        }
                                        d18 = n4 + n;
                                    }
                                    n4 = (int)d18;
                                    d4 += d7;
                                    class_23394 = class_23392;
                                }
                                class_23394.method_10103(n6, n5, n4);
                                n12 = n6 >> 4;
                                n11 = n4 >> 4;
                                try {
                                    try {
                                        try {
                                            class_28183 = class_28182;
                                            if (n7 == 0) break block88;
                                            if (GlobalsImpl11.b("\u00da", (Object)GlobalsImpl11.b("k", (Object)class_28183, (long)-2746918728431039935L, (long)l), (long)-2745603806280908102L, (long)l) != n12) break block89;
                                        }
                                        catch (MatchException matchException) {
                                            throw GlobalsImpl11.a(matchException);
                                        }
                                        class_28183 = class_28182;
                                        if (n7 == 0) break block90;
                                    }
                                    catch (MatchException matchException) {
                                        throw GlobalsImpl11.a(matchException);
                                    }
                                    if (GlobalsImpl11.b("\u00da", (Object)GlobalsImpl11.b("k", (Object)class_28183, (long)-2746918728431039935L, (long)l), (long)-2750381329880184230L, (long)l) == n11) break block91;
                                }
                                catch (MatchException matchException) {
                                    throw GlobalsImpl11.a(matchException);
                                }
                            }
                            class_28183 = (class_2818)((Object)GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)-2745566428247852117L, (long)l), (int)n12, (int)n11, (Object)GlobalsImpl11.b("W", (long)-2747043906080584498L, (long)l), (boolean)((3 >> 2)) != 0, (long)-2749709453006029592L, (long)l));
                        }
                        try {
                            try {
                                if (n7 == 0) break block90;
                                if (class_28183 == null) {
                                    return GlobalsImpl11.method11(class_2433, class_2432);
                                }
                            }
                            catch (MatchException matchException) {
                                throw GlobalsImpl11.a(matchException);
                            }
                        }
                        catch (MatchException matchException) {
                            throw GlobalsImpl11.a(matchException);
                        }
                    }
                    class_28183 = class_28182;
                }
                callSite4 = GlobalsImpl11.b("k", (Object)class_28183, (Object)class_23392, (long)-2748419354637472197L, (long)l);
                try {
                    if (GlobalsImpl11.b("k", (Object)callSite4, (long)-2749045266622302530L, (long)l) == false) break;
                    d17 = d6;
                }
                catch (MatchException matchException) {
                    throw GlobalsImpl11.a(matchException);
                }
            }
            callSite = callSite4 = GlobalsImpl11.b("\u00a5", (Object)class_2433, (Object)class_2432, (Object)class_23392, (Object)callSite4, (Object)class_39602, (Object)((Object)class_2422), (Object)class_37262, (long)-2742919542353654162L, (long)l);
            do {
                if (callSite == null) continue block58;
                callSite = callSite4;
            } while (n7 == 0);
            break;
        }
        return callSite;
    }

    private static int method39(class_238 class_2384, double d) {
        long l = a ^ 0x6F028F3DDCEBL;
        class_238 class_2387 = class_2384;
        Object object = Double.hashCode(class_2387.method_17939());
        object = 31 * object + Double.hashCode(class_2387.method_17940());
        object = 31 * object + Double.hashCode(class_2387.method_17941());
        reference v0 = 31 * object + Double.hashCode(d);
        object = v0;
        return (int)v0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(4761514116331831058L, -671431701261197277L, MethodHandles.lookup().lookupClass()).a(237646918587869L);
        long l = a ^ 0x3AE75A7D49C7L;
        e = new Object[187];
        f = new String[187];
        GlobalsImpl11.b();
        d = new HashMap(13);
        GlobalsImpl11.string120(67);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "A^\u00a4wdA\t3*\u001a\u00b1U\u00884\u000b\u00a1";
        int n2 = "A^\u00a4wdA\t3*\u001a\u00b1U\u00884\u000b\u00a1".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        b = lArray;
        c = new Integer[2];
        field591 = new Int2ObjectOpenHashMap();
    }

    @Deprecated
    public static boolean string17(class_243 class_2432) {
        long l = a ^ 0x5F0A77FB0CFDL;
        try {
            if (GlobalsImpl11.string82(new class_3959((class_243)((Object)GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)6011198522148168632L, (long)l), (long)6006347887899182040L, (long)l)), class_2432, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)((Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)6011198522148168632L, (long)l)))).method_17783() != class_239.class_240.field_1333) {
                return (2 ^ 3) != 0;
            }
        }
        catch (MatchException matchException) {
            throw GlobalsImpl11.a(matchException);
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Deprecated
    public static boolean string48(class_2338 class_23382) {
        long l = a ^ 0x6C282AE91299L;
        class_2338 class_23383 = class_23382;
        class_2338 class_23384 = class_23383;
        float f = GlobalsImpl11.string77(class_23384) + 1.74f;
        CallSite callSite = GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)5550724024388861404L, (long)l), (long)5566139862638403004L, (long)l);
        float[] fArray = RotationUtils.getRotations(class_243.method_24953(class_23384));
        int n = GlobalsImpl11.string19();
        Object object = ((class_243)((Object)callSite)).method_1019(((IMixinEntity)((Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)5550724024388861404L, (long)l))).invokeCalculateViewVector(fArray[3 & 5], fArray[5 >> 3]).method_1021(f));
        object = GlobalsImpl11.string82(new class_3959((class_243)((Object)callSite), (class_243)object, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)((Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)5550724024388861404L, (long)l))));
        try {
            try {
                boolean bl;
                try {
                    if (((class_3965)object).method_17783() == class_239.class_240.field_1333) return true;
                    bl = class_23383.equals(((class_3965)object).method_17777());
                    if (n == 0) return bl;
                }
                catch (MatchException matchException) {
                    throw GlobalsImpl11.a(matchException);
                }
                if (bl) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw GlobalsImpl11.a(matchException);
            }
        }
        catch (MatchException matchException) {
            throw GlobalsImpl11.a(matchException);
        }
    }

    public static class_243 method51(class_2338 object, @Nullable class_2350 class_23502) {
        class_2350 class_23503;
        class_243 class_2432;
        CallSite callSite;
        block12: {
            block13: {
                class_2338 class_23382;
                class_238 class_2384;
                int n;
                block11: {
                    CallSite callSite2;
                    class_2338 class_23383;
                    block9: {
                        block10: {
                            long l = a ^ 0x32FF0ED590EL;
                            n = GlobalsImpl11.invoke132();
                            class_23383 = object;
                            callSite2 = callSite = GlobalsImpl11.b("k", (Object)class_23383.sortMode, (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)474725074181792984L, (long)l), (Object)class_23383, (long)480607390755524714L, (long)l);
                            try {
                                try {
                                    if (n != 0) break block9;
                                    if (((class_265)((Object)callSite2)).method_1110()) {
                                    }
                                    break block10;
                                }
                                catch (MatchException matchException) {
                                    throw GlobalsImpl11.a(matchException);
                                }
                                class_2384 = class_259.method_1077().method_1107();
                                class_23382 = class_23383;
                                break block11;
                            }
                            catch (MatchException matchException) {
                                throw GlobalsImpl11.a(matchException);
                            }
                        }
                        callSite2 = callSite;
                    }
                    class_2384 = ((class_265)((Object)callSite2)).method_1107();
                    class_23382 = class_23383;
                }
                class_2432 = class_2384.method_996(class_23382).method_1005();
                try {
                    try {
                        class_23503 = class_23502;
                        if (n != 0) break block12;
                        if (class_23503 != null) break block13;
                    }
                    catch (MatchException matchException) {
                        throw GlobalsImpl11.a(matchException);
                    }
                    return class_2432;
                }
                catch (MatchException matchException) {
                    throw GlobalsImpl11.a(matchException);
                }
            }
            class_23503 = class_23502;
        }
        object = class_23503.method_62676();
        double d = ((class_265)((Object)callSite)).method_1105(class_23502.method_10166()) / 2.0;
        return class_2432.method_1031(((class_243)object).field_1352 * d, ((class_243)object).field_1351 * d, ((class_243)object).field_1350 * d);
    }

    private static class_3965 method11(class_243 class_2432, class_243 class_2433) {
        long l = a ^ 0x5E595A365341L;
        class_243 class_2434 = class_2432;
        class_2432 = class_2433;
        class_2433 = class_2434;
        class_243 class_2435 = class_2432;
        return GlobalsImpl11.b("\u00a5", (Object)class_2435, (Object)GlobalsImpl11.b("\u00a5", (Object)GlobalsImpl11.b("k", (Object)class_2433, (Object)class_2432, (long)927828174222201422L, (long)l), (long)928260340835621028L, (long)l), (Object)GlobalsImpl11.b("\u00a5", (Object)class_2435, (long)930454971638240337L, (long)l), (long)929201403751621684L, (long)l);
    }

    private static /* synthetic */ double lambda$getSamplePoints$2(class_243 class_2432, class_243 class_2433) {
        long l = a ^ 0x7EF508F20D98L;
        class_243 class_2434 = class_2432;
        class_2432 = class_2433;
        class_2433 = class_2434;
        return class_2432.method_1025(class_2433);
    }

    private static float string160(class_238 class_2384) {
        long l = a ^ 0x67D798B484E3L;
        CallSite callSite = GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("\u00da", (Object)GlobalsImpl11.b("W", (long)-2633072668178556150L, (long)l), (long)-2633996751795573850L, (long)l), (long)-2646729781841130554L, (long)l);
        return (float)GlobalsImpl11.b("k", (Object)callSite, (Object)GlobalsImpl11.b("\u00a5", (Object)callSite, (Object)class_2384, (long)-2645411874622749123L, (long)l), (long)-2642301254779785109L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static class_243[] method17(class_238 object, double d) {
        double d2;
        double d3;
        double d4;
        double d5;
        CallSite callSite;
        double d6;
        double d7;
        Object object2;
        long l;
        block23: {
            class_243[] class_243Array;
            Object object3;
            block21: {
                block22: {
                    l = a ^ 0x7EBC4808C9CAL;
                    object2 = object;
                    object2 = GlobalsImpl11.b("k", (Object)object2, (double)(-GlobalsImpl11.b("\u00da", (Object)object2, (long)-7608890186573217569L, (long)l)), (double)(-GlobalsImpl11.b("\u00da", (Object)object2, (long)-7612864997517149569L, (long)l)), (double)(-GlobalsImpl11.b("\u00da", (Object)object2, (long)-7608426678014489598L, (long)l)), (long)-7615246146107266499L, (long)l);
                    d6 = 1.0 / ((GlobalsImpl11.b("\u00da", (Object)object2, (long)-7613569716444027509L, (long)l) - GlobalsImpl11.b("\u00da", (Object)object2, (long)-7608890186573217569L, (long)l)) * d7 + 1.0);
                    callSite = GlobalsImpl11.b("\u00a5", (long)-7607734918313833423L, (long)l);
                    d5 = 1.0 / ((GlobalsImpl11.b("\u00da", (Object)object2, (long)-7615215271763648372L, (long)l) - GlobalsImpl11.b("\u00da", (Object)object2, (long)-7612864997517149569L, (long)l)) * d7 + 1.0);
                    d4 = 1.0 / ((GlobalsImpl11.b("\u00da", (Object)object2, (long)-7610262261602424689L, (long)l) - GlobalsImpl11.b("\u00da", (Object)object2, (long)-7608426678014489598L, (long)l)) * d7 + 1.0);
                    try {
                        double d8;
                        block20: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                d8 = d6 - 0.0;                                                d8 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                                                if (callSite != false) return new class_243[d8];
                                                if (d8 < 0) break block20;
                                            }
                                            catch (MatchException matchException) {
                                                throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-7614432046584038546L, (long)l);
                                            }
                                            d8 = d5 - 0.0;                                            d8 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                                            if (callSite != false) return new class_243[d8];
                                        }
                                        catch (MatchException matchException) {
                                            throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-7614432046584038546L, (long)l);
                                        }
                                        if (d8 < 0) break block20;
                                    }
                                    catch (MatchException matchException) {
                                        throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-7614432046584038546L, (long)l);
                                    }
                                    double d11 = d4 - 0.0;
                                    object3 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                                    if (callSite != false) break block21;
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-7614432046584038546L, (long)l);
                                }
                                if (object3 >= 0) break block22;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-7614432046584038546L, (long)l);
                            }
                        }
                        d8 = 0.0;
                        return new class_243[d8];
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-7614432046584038546L, (long)l);
                    }
                }
                object3 = GlobalsImpl11.b("\u00a5", (Object)object2, (double)d7, (long)-7614923258790830786L, (long)l);
            }
            d3 = object3;
            class_243[] class_243Array2 = class_243Array = (class_243[])GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("W", (long)-7612772043099905549L, (long)l), (int)d3, (long)-7613059517395158301L, (long)l);
            try {
                if (callSite != false) return class_243Array2;
                if (class_243Array2 == null) break block23;
            }
            catch (MatchException matchException) {
                throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-7614432046584038546L, (long)l);
            }
            class_243Array2 = class_243Array;
            return class_243Array2;
        }
        d7 = (1.0 - GlobalsImpl11.b("\u00a5", (double)(1.0 / d6), (long)-7615442242279600863L, (long)l) * d6) / 2.0;
        double d12 = (1.0 - GlobalsImpl11.b("\u00a5", (double)(1.0 / d5), (long)-7615442242279600863L, (long)l) * d5) / 2.0;
        double d13 = (1.0 - GlobalsImpl11.b("\u00a5", (double)(1.0 / d4), (long)-7615442242279600863L, (long)l) * d4) / 2.0;
        ArrayList arrayList = new ArrayList();
        double d14 = d2 = 0.0;
        while (d14 <= 1.0) {
            double d15;
            block24: {
                double d16;
                CallSite callSite2 = GlobalsImpl11.b("\u00a5", (double)(d2 + d7), (double)GlobalsImpl11.b("\u00da", (Object)object2, (long)-7608890186573217569L, (long)l), (double)GlobalsImpl11.b("\u00da", (Object)object2, (long)-7613569716444027509L, (long)l), (long)-7608220022373137853L, (long)l);
                double d17 = d16 = 0.0;
                block17: while (d17 <= 1.0) {
                    CallSite callSite3 = GlobalsImpl11.b("\u00a5", (double)(d16 + d12), (double)GlobalsImpl11.b("\u00da", (Object)object2, (long)-7612864997517149569L, (long)l), (double)GlobalsImpl11.b("\u00da", (Object)object2, (long)-7615215271763648372L, (long)l), (long)-7608220022373137853L, (long)l);
                    d14 = 0.0;                    d14 = 0.0;
                    if (callSite == false) {
                        double d18 = d15;
                        while (d14 <= 1.0) {
                            CallSite callSite4 = GlobalsImpl11.b("\u00a5", (double)(d18 + d13), (double)GlobalsImpl11.b("\u00da", (Object)object2, (long)-7608426678014489598L, (long)l), (double)GlobalsImpl11.b("\u00da", (Object)object2, (long)-7610262261602424689L, (long)l), (long)-7608220022373137853L, (long)l);
                            GlobalsImpl11.b("k", arrayList, (Object)new class_243((double)callSite2, (double)callSite3, (double)callSite4), (long)-7608603381533415567L, (long)l);
                            d18 += d4;
                            try {
                                d17 = d18;
                                if (callSite != false) continue block17;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)GlobalsImpl11.b("\u00a5", (Object)matchException, (long)-7614432046584038546L, (long)l);
                            }
                        }
                        d17 = d16 + d5;
                        continue;
                    }
                    break block24;
                }
                d14 = d2 + d6;                d14 = d14;
                d14 = d19;
            }
            d2 = d15;
        }
        CallSite callSite5 = GlobalsImpl11.b("k", (Object)object2, (long)-7612792661310218340L, (long)l);
        GlobalsImpl11.b("k", arrayList, (Object)GlobalsImpl11.b("\u00a5", arg_0 -> GlobalsImpl11.lambda$getSamplePoints$2((class_243)((Object)callSite5), arg_0), (long)-7610506804540651623L, (long)l), (long)-7612009451553318999L, (long)l);
        class_243[] class_243Array = (class_243[])GlobalsImpl11.b("k", arrayList, (Object)new class_243[2 & 5], (long)-7614037161443724860L, (long)l);
        GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("W", (long)-7612772043099905549L, (long)l), (int)d3, (Object)class_243Array, (long)-7608379717649510954L, (long)l);
        return class_243Array;
    }

    public static boolean decode6(class_1297 class_12972, float f, float f2) {
        long l = a ^ 0x50A19406D092L;
        float f3 = f2;
        class_1297 class_12973 = class_12972;
        return (boolean)GlobalsImpl11.b("\u00a5", (Object)GlobalsImpl11.b("k", (Object)class_12973, (long)-8140731619698822394L, (long)l), (float)f, (float)f3, (long)-8128941250199960188L, (long)l);
    }

    public static float string36(class_1297 class_12972) {
        long l = a ^ 0x7A100CE26C49L;
        return GlobalsImpl11.string160((class_238)((Object)GlobalsImpl11.b("k", (Object)class_12972, (long)3737254353856827357L, (long)l)));
    }

    public static boolean B(class_2338 object, float f, float f2) {
        class_2338 class_23382;
        long l;
        block8: {
            Object object2;
            block7: {
                l = a ^ 0x508DD3869023L;
                int n = GlobalsImpl11.invoke132();
                class_23382 = object;
                object2 = object = class_23382.sortMode;
                try {
                    try {
                        if (n != 0) break block7;
                        if (GlobalsImpl11.b("k", (Object)object2, (long)-3492690671927156512L, (long)l) == false) break block8;
                    }
                    catch (MatchException matchException) {
                        throw GlobalsImpl11.a(matchException);
                    }
                    object2 = GlobalsImpl11.b("W", (long)-3479560046692003577L, (long)l).comparator;
                }
                catch (MatchException matchException) {
                    throw GlobalsImpl11.a(matchException);
                }
            }
            object = object2;
        }
        CallSite callSite = GlobalsImpl11.b("k", (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)-3480685809223123098L, (long)l), (long)-3493427635326050554L, (long)l);
        try {
            CallSite callSite2 = callSite;
            if (GlobalsImpl11.b("\u00a5", (Object)callSite2, (Object)((class_243)((Object)callSite2)).method_1019(class_243.method_1030(f2, f).method_1021(((class_243)((Object)callSite2)).method_1022(class_243.method_24953(class_23382)))), (Object)class_23382, (Object)object, (Object)class_3959.class_3960.field_17559, (Object)((Object)class_3959.class_242.field_1345), (Object)GlobalsImpl11.b("\u00a5", (Object)GlobalsImpl11.b("\u00da", (Object)Globals.mc, (long)-3480685809223123098L, (long)l), (long)-3476901112693492147L, (long)l), (long)-3480960876612380624L, (long)l) != null) {
                return (2 ^ 3) != 0;
            }
        }
        catch (MatchException matchException) {
            throw GlobalsImpl11.a(matchException);
        }
        return false;
    }

    public static void string120(int n) {
        field406 = n;
    }

    public static int string19() {
        return field406;
    }

    public static int invoke132() {
        int n = GlobalsImpl11.string19();
        try {
            if (n == 0) {
                return 24;
            }
        }
        catch (MatchException matchException) {
            throw GlobalsImpl11.a(matchException);
        }
        return 0;
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4488;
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
                throw new RuntimeException("org/rusherhack/client/GlobalsImpl11", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GlobalsImpl11.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = GlobalsImpl11.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl11" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 20;
            case 1 -> 16;
            case 2 -> 34;
            case 3 -> 45;
            case 4 -> 37;
            case 5 -> 13;
            case 6 -> 1;
            case 7 -> 54;
            case 8 -> 17;
            case 9 -> 44;
            case 10 -> 7;
            case 11 -> 52;
            case 12 -> 35;
            case 13 -> 31;
            case 14 -> 61;
            case 15 -> 49;
            case 16 -> 55;
            case 17 -> 58;
            case 18 -> 8;
            case 19 -> 57;
            case 20 -> 32;
            case 21 -> 18;
            case 22 -> 48;
            case 23 -> 23;
            case 24 -> 10;
            case 25 -> 46;
            case 26 -> 21;
            case 27 -> 43;
            case 28 -> 5;
            case 29 -> 19;
            case 30 -> 41;
            case 31 -> 59;
            case 32 -> 63;
            case 33 -> 15;
            case 34 -> 14;
            case 35 -> 51;
            case 36 -> 56;
            case 37 -> 50;
            case 38 -> 9;
            case 39 -> 36;
            case 40 -> 39;
            case 41 -> 62;
            case 42 -> 33;
            case 43 -> 11;
            case 44 -> 3;
            case 45 -> 24;
            case 46 -> 0;
            case 47 -> 40;
            case 48 -> 30;
            case 49 -> 2;
            case 50 -> 47;
            case 51 -> 12;
            case 52 -> 29;
            case 53 -> 42;
            case 54 -> 6;
            case 55 -> 25;
            case 56 -> 38;
            case 57 -> 53;
            case 58 -> 27;
            case 59 -> 60;
            case 60 -> 26;
            case 61 -> 28;
            case 62 -> 4;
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
        GlobalsImpl11.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] = "Mf\u0003\u0017I\rMf\u0014KE\u0002W-\u0014UE\u0017P\\E\r\u0017";
        objectArray[1] = Double.TYPE;
        GlobalsImpl11.f[1] = "java/lang/Double";
        objectArray[2] = "Wu%Q\u0012\u000bWu2\r\u001e\u0004M>2\u0013\u001e\u0011JOcLG";
        objectArray[3] = "\u0000pF\u007f)y\u000b\u007fW0Cz\u001fs\\{";
        objectArray[4] = Integer.TYPE;
        GlobalsImpl11.f[4] = "java/lang/Integer";
        objectArray[5] = "D'\u000e%9>D'\u0019y51^l\u0019g5$Y\u001dI>ge";
        objectArray[6] = Float.TYPE;
        GlobalsImpl11.f[6] = "java/lang/Float";
        objectArray[7] = "\u0014&Gt[X\u0014&P(WW\u000emP6WB\t\u001c\u0001i\u0005\t";
        objectArray[8] = "r.\u000bT\u001e4r.\u001c\b\u0012;he\u001c\u0016\u0012.o\u0014MIDi";
        objectArray[9] = "w\u001f\u0014bbyw\u001f\u0003>nvmT\u0003 ncj%Su9%";
        objectArray[10] = "q}(@\n4q}?\u001c\u0006;k6?\u0002\u0006.lGn]Rm";
        objectArray[11] = "\u0010 E-\u0004b\u0010 Rq\bm\nkRo\bx\r\u001a\u0002:\\2Z&]b\u001ax!w\u00051";
        objectArray[12] = "\u0016`\\$y\n\u0016`Kxu\u0005\f+Kfu\u0010\u000bZ\u001a9-G\u001biIyg<J1\u0018";
        objectArray[13] = "o)\u0016\u0000\u000bko)\u0001\\\u0007dub\u0001B\u0007qr\u0013Q\u001fV";
        objectArray[14] = "r\u0000G|\u001b\u0004r\u0000P \u0017\u000bhKP>\u0017\u001eo:\u0004f@";
        objectArray[15] = "\u001b\r\u0015{\u0003{\u001b\r\u0002'\u000ft\u0001F\u00029\u000fa\u00067Rl[+Q\u000b\r4\u001da*[Xc^";
        objectArray[16] = " &TZ\u0015(<<V\u0006\u000f<,?\u001d\u0017\u000b4*:GZ\u0421";
        objectArray[17] = "/5F\u0015E`/5QIIo5~QWIz2\u000f\u0001\u0002\u001d0";
        objectArray[18] = "H1\u007fp$}C>n?GpV3aTrrG }xe\u007f";
        objectArray[19] = ";Hcg5}'Ra;/i7Q**+a1Tpg&x=\u0014C%(j5Vw";
        objectArray[20] = ";x:\u007f\u0005\u0004;x-#\t\u000b!3-=\t\u001e&B|g]";
        objectArray[21] = "\u0013MXGV}\u0013MO\u001bZr\t\u0006O\u0005Zg\u000ew\u001eZ\u000e$YK@\bHg\"\u001a\u001f\\\n";
        objectArray[22] = "1KA8\u0007x1KVd\u000bw+\u0000Vz\u000bb,q\u0007#S";
        objectArray[23] = "w\u0018F\u000e,5w\u0018QR :mSQL /j\"\u0004\u0013y";
        objectArray[24] = "<y\u0003\u001fq{<y\u0014C}t&2\u0014]}a!CE\u0007$\"";
        objectArray[25] = "eh^r_=ehI.S2\u007f#I0S'xR\u001be\u0000f";
        objectArray[26] = Boolean.TYPE;
        GlobalsImpl11.f[26] = "java/lang/Boolean";
        objectArray[27] = "\u000fLR?\"4\u0013VPc8 \u0003U\u001br<(\u0005PA?\u056e";
        objectArray[28] = Void.TYPE;
        GlobalsImpl11.f[28] = "java/lang/Void";
        objectArray[29] = "H6FuR\u0018V>\\:3\u001dV>_z\u001d\u0001";
        objectArray[30] = "c>\u001f}D~g#\u001flY~$,P{^b~#]&Cy~9\u001fADc8\u0005SbOt~\u0007Px";
        objectArray[31] = "yO\\\u0018bEgGFW\u0000Y`Z";
        objectArray[32] = ",\u0004Z>\u0018\u0002'\u000bKqy\f,\u0000O+";
        objectArray[33] = "$i``pq:az/\u001dk#xws?p!z";
        objectArray[34] = "]074(CC8-{`CY25<iX\u0019\u0005.\u0011iCU=$\u0013sXT%(:h";
        objectArray[35] = "\f\u0019t{`=\u0007\u0016e4\u00030\u0012\u0010";
        objectArray[36] = "\u0006``eY<s@kjHs\u0012N`aL)f";
        objectArray[37] = "Ly\u0013\f\u0011e9Y\u0018\u0003\u0000*XW\u0013\b\u0004p,";
        objectArray[38] = "\u000blZ`qP\u000blM<}_\u0011'M\"}J\u0016V\u001dy.\u000f";
        objectArray[39] = "\u001bM-^0h\u001bM:\u0002<g\u0001\u0006:\u001c<r\u0006whBd6";
        objectArray[40] = "8l:tN9\u000eI:tYe\u0002F ?Y{\u0002S'N\b#P\u001b";
        objectArray[41] = "k1zv\u0019\\w+x*\u0003Hg(3;\u0007@a-iv\nYmm|;\bLw0r*\u0018\u0007s,o4\u000f\u0007M\u000et \u0002GG/t((Fj7x \u001f";
        objectArray[42] = "$]\u000eJbh\u0012x\u000eJu4\u001ew\u0014\u0001u*\u001eb\u0013p$uJ![";
        objectArray[43] = "\u00067=kG5\u0018?'$\u000f5\u00025?c\u0006.B\u0014\"L\u001c.\u000f\"\"e\u0007";
        objectArray[44] = "3\u001e\u0013wVX-\u0016\t8\u001eX7\u001c\u0011\u007f\u0017Cw9\u0010x\u001bY0\u0010\u000b";
        objectArray[45] = "s;QF\u007f;s;F\u001as4ipF\u0004s!n\u0001\u0016^#b";
        objectArray[46] = "o\\lm\u0002To\\{1\u000e[u\u0017{/\u000eNrf*q[\u000b";
        objectArray[47] = "B;w;\u0011mB;`g\u001dbXp`y\u001dw_\u00011'H<";
        objectArray[48] = "N\u0011`uy@P\u0019z:1@J\u0013b}8[\n dq3\\G\u0011bq";
        objectArray[49] = "#3\u0018\u001d4\u001b#3\u000fA8\u00149x\u000f_8\u0001>\t^\u000bhJ";
        objectArray[50] = "O^m/\"JO^zs.EU\u0015zm.PRd+2|\u001b\u0005Xu`<P~\t*2v";
        objectArray[51] = "*4L;\u0001I*4[g\rF0\u007f[y\rS7\u000e\t,^\u0013";
        objectArray[52] = "RVR\u0004ZlRVEXVcH\u001dEFVvOl\u0014\u0012\u00073";
        objectArray[53] = "\u0005\u0016cdv5\u0005\u0016t8z:\u001f]t&z/\u0018,%}\"m";
        objectArray[54] = "\n\"n<qp\n\"y`}\u007f\u0010iy~}j\u0017\u0018(!$+";
        objectArray[55] = "K~{g\u0013#Wdy;\t7Gg2*\r?Abhg\u0000&M\"i=\b:W\"N&\u00157Pes'4\"M`o";
        objectArray[56] = "z8";
        objectArray[57] = "5)~>m&)3|bw2907ss:?5m>~#3uxs|6)(vbl}?5myk*t\u0012Tyg:4\u001ewdv'#";
        objectArray[58] = ")m?Nsm5w=\u0012iy%tv\u0003mq#q,N\u01e4";
        objectArray[59] = "le";
        objectArray[60] = "f\u0012We)nf\u0013\u001bzF42\u0016Gx*\u0006fU\u0016#~Q'\u0010\\\"7)<\u0013\u001f\u001f";
        objectArray[61] = "\u000f\u0006\u0004;\u0004\u0001N\u0019^8v\u001a\\\u001d\u0002b\u001a(\b^]5M\u007f\u0001\u0003\\d\n\u0007Z\u0001\u0001jv";
        objectArray[62] = "'?{\u000fw\u0019\"w$ks\u001d`.y\u0007AI$t$k-\u0001y*\u007f\u0002(I&Nf\u0011mMm6}\u0012.p";
        objectArray[63] = ">M;y\u0007N;\r}hiMm\u000b#]\u000eAip;l\u0012\u0010u\b oQ->\u0000)iYA>@\u007fvi";
        objectArray[64] = "wm_K\t@-zEZgTva@Z\u001d^wktT\u001aUui8T_E!<VI\u0017Mk\u0004^Z\u0000G\u007f{\u0004M\u001aV\u0011";
        objectArray[65] = "\u001f\u001dsb={\u0007\u001eug^z\u0003\u001crj2HWX+5e\u001fT\u0010xrnsTP.m^%\u001e\nm=2%^\\r\rdo\u0004\u001f\"ad/R\u0000\u0012|#~\u0001\u0003vd x\u0004`";
        objectArray[66] = "K3OLa1\u001c/LP\u0002l\u001a2PMn^K\u007f\u000e\u00112\tIqNQ}v\r(AO\u00025\n1VI:b\u00162J*";
        objectArray[67] = "XWun)yXV9qF(\u0000Bax\u0011\u007fZ\u00159\u0014><\u001a\u0012tl%?Y";
        objectArray[68] = "(\u0012OA\u0004\r\"\u0006\rW?\u0013>\u000b~J[\u00182\fTJY74\u0011I@O\u0000S\u000eXQN\u0006m\u0019\\J\u000f|";
        objectArray[69] = "PF5\u0002c5X]&\u0005\u000egDJ0\u0000u\nXV<\tdg\u0001U=\\\u000ekQW?\u0004~eCThd";
        objectArray[70] = "+N\u001a8{e>V\\d\u0007a8R\u0003oP>`\u000f_\u0003=\u007f3@Wo=?e_";
        objectArray[71] = "G:h\u0007y\u0010\u001evjL\u0012\u0012_^}Zi\u001eBz\u0007V~\u0013BfwXl\u0010\u0015\u0006";
        objectArray[72] = "\u000f>D\u0016Ib\u0005p\u001a\n f\f0@\bLTQp\u0018U 9\u0011&__L9Qp@o\u001as\u000b3\u0010\u0003\u001a3], V\u0018n\u0001#R\u0002X}_! \u000eLc\u0007,P\u0000^`PL\u0019VK8X3J\u0013\u0018h\u0005L";
        objectArray[73] = "z\u000b'S[\u0007\u007fCx7_\u0003=\u001a%[mWyA{7B\u0014:G3OY\u0017yz:MAS0\u0002!N\u0002n9\u00009\nK\u0016\"\u0003z7\u0001\u001f$\u001e#^\u0004W{z";
        objectArray[74] = "\b:xzwN\u001b!g1\u001b\u0121bcpd\u007fV\u000bf8;\u001b\u000e\u001a({n$\u000e\u001bdd\u0001 F\u0007<`h%\u000eXX";
        objectArray[75] = "#R-2825\u000e%s\u0002k L!*nYt\b~v\u0002cvN|#ag,\u0001$M";
        objectArray[76] = "3'\u001caC0+$\u001ad 1/&\u001diL\u0003{bG0\u0018Tx*\u0017q\u00108xjAn ";
        objectArray[77] = "\rwW>%8\b?\bZ*0[b^\r}j\u000b?2\">*\u000bwJ9=i";
        objectArray[78] = "T|k7\u001ag\u0001+(z\u001b\u0000\u02f3@)7Mz\u001c{)kKd]";
        objectArray[79] = "v+cw\u0013]v*/h|\u0007\"/sj\u00105~b/\rE\u001a?)|2E\u001bs6\u0013l\u0010\u0002)3cb\u0002\u0001~S";
        objectArray[80] = "<}Z\u0001\u000b\u00186i\u0018\u00170\u0006*dn\tM\b+\u0018\u001f\bI\u0000=)_\u000eYPG";
        objectArray[81] = "\\[w\u00123|\\Z;\r\\&\b_g\u000f0\u0014\\\u001c6TeC\u001dY|U-;\u0006Z?h";
        objectArray[82] = "X/X\\<i]g\u000788m\u001f>ZT\n:_o\u0000\u0003]9YfDAlx\taO\\];\u0012;YY4>Zd=";
        objectArray[83] = ",aoobi{}ls\u00014}`pnm\u0006)$*7:Q*lzv1=*,,i\u0001";
        objectArray[84] = ":fv|\b)ad+rt<sy!y\u000fQoe-p\u001e<6f,%t0fd.}\u0004>tgy\u001d";
        objectArray[85] = " 2O\bMP$h\u0000P#V uQROdt0\b\r#R!iWUS\\3j\u00005";
        objectArray[86] = "Vq.\u0007~>Ej1L\u0012\u03f9<x8\fh&P.0\u0007qG\u0002t1B`9CkkA\u0012";
        objectArray[87] = "M<Pau%M=\u001c~\u001at\u0015)DwM#O~\u001b\u001bb`\u000fyQcycL";
        objectArray[88] = "v6Q!HE|\"\u00137s[`/a)\u0014_nSB-M\u0004d+\u0016 MO\r";
        objectArray[89] = "S*(%HEVbwALA\u0014;*-~\u0015P`uA\u0015M\u000526*H\u0017\u000e2M}HA\u0001 & \u0012J\u0001[v0LH\t2sx\u0013,";
        objectArray[90] = "@Ep\u0005>\"S^oNR\u0161*\u001dy\u0014-kF\u001d9B2[";
        objectArray[91] = "%\u001bD\u001aqAe\u001dTJ\u000b\u001e{\u0013Y\u001f\\I!B\rs4\u0015c\u0017GBt\u0013sG";
        objectArray[92] = "G\n7\u0001@\u001f\u0013\u001f&\u00199E\u0011\u0007(\u001bUwEFsA\u0006 \u0004\u00013AHX\u001f\u0002p|\u0003P\u0016\u0004x\u0010\u0003\u0010@\u001bH";
        objectArray[93] = "B\u000eDz>=L\u0003\u0017v]|\u0014[\u0007*&\u0002\u0001SA{4f\u001a^\u00105]";
        objectArray[94] = "fPC)[fc\u0018\u001cMWv HB6:j<DK'W3?E\u001eM[c=GF=Uq>\u0010&";
        objectArray[95] = "f[J\u0001E=fZ\u0006\u001e*g2_Z\u001cFUn\u0012\u0000{\u0011s:G[\u0012\u0014;e#\u0001\nOf>J\u0004B\u0010\u0002<\u001fUKAaeSW\u0000*";
        objectArray[96] = ")Zz?\n3}Ok'si\u007fWe%\u001f[+\u00159yM\fjQ~\u007f\u0002tqR=B\u000bvi\u0016t:\u0010u*+}8\b1cSf;K\fjQ~\u007f\u0002tqR=B";
        objectArray[97] = "\\q`NG\u0012J-h\u000f}K_olV\u0011y\u000b+3\u000e}C\tm1_\u001eGS\"i1";
        objectArray[98] = "5b29%,}1/r\u001e&(#3nr\u0014tbm5\u001e#}5.ly-y !\t";
        objectArray[99] = "Kv<w\u0015\u0004E{o{v^\u0019;b-\u001alIw8wO;O6g.\u0017RJ~8JI\nJzauG\u0007\u0019v\u0002";
        objectArray[100] = "^\u001bCo\u0019q[S\u001c\u000b\u0016y\b\u000eJ\\A#XR&s\u0002cX\u001b^h\u0001 ";
        objectArray[101] = "xs\u0002gm\u001f};]\u0003i\u001b?b\u0000o[O{8_\u00037\u0007&f\u0006j2Oy\u0002\\ri\u0012\"kY:6v";
        objectArray[102] = "]j) me\tg)k\u0004sUgs|S$\u000b7* \u0004tT4'y| Y4l";
        objectArray[103] = "\t\u0015\u0002yV0\u001a\u000e\u001d2:\u050fcM\u000bhEy\u000fMK>ZI";
        objectArray[104] = "Sm\u007fo\u0000\f@v`$l\u001096~d\u0016\u001a\u00066\u007f(\tu\u0005nk}\u0017\u001eX4`}lIXboo\u0007\u0014\u0002io\u0014\r\u0019Yifd\u0003\u000bZ>\u0006";
        objectArray[105] = "\u001a\u0007\u0014F\u0010}\u001e][\u001e~{\u001a@\n\u001c\u0012IN\u0005RF~s\u0006P\f\u0016A{\u001dC\u000b{\u0006d\f\u0001\u001b\u0003\u001dgO<";
        objectArray[106] = "\ffNW\u0010nH|\u001a\u0006+z\u001fbJ^GHK!\u0015\u0006\u0015\u001f\u0012a\u001a\u0004\u0011s\u0018sE\u0006+#\u000faLZ\u0013t\u0013bP9F$\f#DZB~C{*";
        objectArray[107] = "\u0018T9tD!\u0001Rfo.&\u0010_\u0003nO*\u0011Yn7L+D3bgN)\u001cCluM~|";
        objectArray[108] = "6~6_+o`v=FJf0m&B&Td.y\u0018r\u0003f`#A+jc(|%";
        objectArray[109] = "\u0017\u0007C\u0005sg\u0017\u0006\u000f\u001a\u001c6O\u0012W\u0013Ka\u0015E\n\u007fd\"UBB\u0007\u007f!\u0016";
        objectArray[110] = "tF)&\u000e\u001dlV,i?TjDP#OFh\b<#\u000f\u0010w85xZA}Ul{[\u0014\u0017]1|RFz\u00042}\u0007,";
        objectArray[111] = ".\u0002y\u001d6\bo\u001d#\u001eD\u0013}\u0019\u007fD(!)Z \u0013|v/T!\u001e'I!Yr\u0012D";
        objectArray[112] = "Gf)igo\u0006ysj\u0015t\u0014}/0yF@>ph%\u0011Bp*3txG8uW* G<,h$-\u00140Okhn\u001fbw<tm\u0003\u0001q0s/\u000b\u007f0/),y";
        objectArray[113] = "\u00124Qm&\u0007\u001c0DbC\u0005\u001fp[w/7H2\u0001)~`\u0013`[v#\u0010\u001drX!C";
        objectArray[114] = ",#\u001a0\u000enx6\u000b(w4z.\u0005*\u001b\u0006.o^sLQ+3\b$\f:vi\u0003$wmv?\f6\u001c0,4\fMK0z;\u001e&\u0016jq;eq\u0016<~)\u000e,L7~R";
        objectArray[115] = "C[\\[YlMV\u000fW:4\u0006\u0006\u0003\u0000S7|P\u0012\fEc\u0010PRZZS";
        objectArray[116] = " d<\u0004K:.`)\u000b.8- 6\u001eB\nzbl@\u001e] #fD\u00141*19F.a=#0\u001a\u00166! ,yCf>a8\u001aG<q9V";
        objectArray[117] = "\u0013rvw\u0006M@w46\u0019/E%6U\u0001SC4+h\u0000T*s;j\u0002NCvs5f\u0016\u0011\"s1ZW\u001b%.cf";
        objectArray[118] = "\u0018\u0005\u00145DM\u001b\u000eO|.\u01b5zT\u0003qHNB\u0003\u001frT-\u001aP\u0014sKJ\u0014T\u0001|.";
        objectArray[119] = "OW\u001ed!JOVR{N\u0010\u001bS\u000ey\"\"G\u001eP\u001er\b\tI\r&%\u0014\nUn'6\u0005\f@Q'7I\u0013/";
        objectArray[120] = ":D\u0019\u0002\u001f+mX\u001a\u001e|vkE\u0006\u0003\u0010D?\u0001\\Z@\u0013<I\f\u001bL\u007f<\tZ\u0004|";
        objectArray[121] = "OPxjZ[\u0018L{v9\u000e\nPnhBc\u0016LbaS\u000eOOc49\u0002\u001fMalI\f\rN6\f";
        objectArray[122] = "U@_x14\\DL#O;ISB}#\t\u0014\u0014\u0018\"ObYPDyw5ESX\u001a/fNRG}!b[]\"";
        objectArray[123] = "so&x\u0019+`t93u\u03c6\u00191\"|\u00131!f>\u007f\u000fR%l2j\u000e9x69ju";
        objectArray[124] = "c(u\fF\u0019c)9\u0013)C7,e\u0011Eqdi<L\u0014&a!`\u0012HOdi?v";
        objectArray[125] = "-\u0013g4Y?)I(l79-Tyn[\u000by\u0010(77$:S$xO?9\u0010\u0019qM'}YajNd@Pcr\n-8K`171{V$gT5!\u0019|\t";
        objectArray[126] = "\u0001\n\u0003\b@kA\f\u0013X:4_\u0002\u001e\rmc\u0005SGa\u0005?G\u0006\u0000PE9WV";
        objectArray[127] = "z\u0010~\u0019\u0003\u001f+T1\u000b\u007f\u001e~Ta\u001c\u0013,(\u0013<DF{(Yd\u001f\u001e\u0012-\u0011;{";
        objectArray[128] = ")l+0;~'ax<X${!uj4\u0016/e,3fA{,yk5~s7jlX";
        objectArray[129] = "n\u0017\u00140\tR}\f\u000b{e\u0382\u0004L\u0015;\u001fD;L\u0014w\u0000+|\u000f\u0016v\u0014Sg\fUK_[n\n]'_\u001b8\u0015m";
        objectArray[130] = "_=BRz5J%\u0004\u000e\u00061L![\u0005Qn\u0014|\u0006i</G3\u000f\u0005<o\u0011,";
        objectArray[131] = "I[L\u001aB<\u0015CB\u0001/7\u0019VY\u0011x`F\u000b\u0002}A+\u001cBT\u001cKeB^";
        objectArray[132] = "y?T\\\u0012_-2T\u0017{H}#j\fCMm:\r\u0002GXb_\n\u0013K\u001a*3\u0000\u0001\u0014\u0018\u0010c\u0017\u0013\u001dD(4\u000b\u0010\u0001'i2\u0016\u001d\u0001\u0019~6\r\\{J+!W\u0002\u0018Nqn\u000fl";
        objectArray[133] = "\r\rf\u0016V\u0012\tW)N8\u0014\rJxLT&Y\u000f \u00148H\u0018FbD\u0007H\u0019\n}+";
        objectArray[134] = "\u0018\r\nH\u0016%\u001cWE\u0010x#\u0018J\u0014\u0012\u0014\u0011L\u000eEOx}\u0004S\u0010\u0014\u0011xL\ftN\t#\u0011W\u001dKA|u\n\t\n\u001e%M]\u0015\t\u0002FKQ\u0012K\n8\nNHHx";
        objectArray[135] = "tNI\u0001&YgUVJJ\u0163\u001e\u0017A\u001f.Aw\u0012\t@J\u001boIT\u001b#\u001e'\u00160D-F ^N\u00052\u001c#,";
        objectArray[136] = "\u001a\u0012c\u001a\t\u001f\t\t|Qe\u0516pIb\u0011\u001f\tOIc]\u0000fL\u0011w\b\u001e\r\u0011K|\be";
        objectArray[137] = ">\u0005qByfoA>P\u0005g:AnGiUh\u00067\u00104\u0002lLkDdki\u00044 ";
        objectArray[138] = "a?\u0011W;X; \u0001E\u0007Jb$\u001cO\u0007\\|8FD\u007fG\u007f{{M}_;2\u0003V~\u001c\u0006";
        objectArray[139] = "\u0001Y-\fx7WQ&\u0015\u0019>\u0007J=\u0011u\fS\tbJ&[QG8\u0012x2T\u000fgv";
        objectArray[140] = "@D\u001cC\fu@EP\\c/\u0014@\f^\u000f\u001dH\f]9\u001b0\u0002\u0001\u001dA\u00003A<\u0014C\u0018w\bD\u000f@[J\u0001F\u0017\u0004\u00122\u001aET9Z2\tF\u0003\u0006Z3EYl";
        objectArray[141] = "Jt\u0005*\u000fNJuI5`\u001f\u0012a\u0011<7HH6HP\u0018\u000b\b1\u0004(\u0003\bK";
        objectArray[142] = "<\u0006g@SB<\u0007+_<\u0018h\u0002w]P*<F/\u0004<Ft\u001bs[UC<D\u0017[P\u001dc\u001egUB\u001e4~";
        objectArray[143] = "\u001666D\u0007H\u0013~i \b@@#?w_\u001a\u0010}SX\u001cZ\u00106+C\u001f\u0019";
        objectArray[144] = "xw\u0012QQ(}?M5U,?f\u0010Ygx{<N5H;8;\u0006MS8{\u0006LDU%\"oI\f\nA";
        objectArray[145] = "\u0002Z\u0012(G}YXO&;kSUH%l<\t\u0003\u0016I\u000bg\fYP1PeQW";
        objectArray[146] = "\tr \u001f=\u0004\u001ev;^G_\u001dc<\t+mI!e_z:\n$ \u0004-\n\u0001y=\u0004GC\u001dc-\u0014yT\u0019xln";
        objectArray[147] = "[\u0006xx-J\u001a\u0019\"{_Q\b\u001d~!3c\\^!yn4ZP {<\u000bT]sw_\n\u0002\u0007 4!K\u001d]#F";
        objectArray[148] = "C\u0012:<\"`C\u0013v#M1\u001b\u0007.*\u001afAPrF5%\u0001W;>.&B";
        objectArray[149] = "EzlJV\fE{ U9V\u0011~|WUdE=-\u000b\b3\u0004xg\rHK\u001f{$0";
        objectArray[150] = "\u000bNj:\u0015)_\u000eyd\u0017[\\\u0017j>\u0016\f\u000bL7bA[\u000bNj:\u0015)_\u000eyd\u0017";
        objectArray[151] = "Qz9\u0017w<X~*L\t3Mi$\u0012e\u0001\u0019/|M5VRd9Nu<G|\u007f\u0012\t";
        objectArray[152] = "2\u0017Mcy.!\fR(\u0015>X\u001eLce4>\b\u0004~*W3\rOhv1%ER'\u0015";
        objectArray[153] = "\u007f\u007fySz\u0002z7&7~\u00068n{[LR|7-7 \u001a!j}^%R~\u000e'F~\u000f%g\"\u000e!k";
        objectArray[154] = "\u0010\u00102I\u0003'[\u001e$\u000f:g\r\f'6_z\u0005\u001a1[\u0006y\u0004O[WV{\u0006\u0017+YDxQw";
        objectArray[155] = "\u0014*h\u0006iX@?y\u001e\u0010\u0002B'w\u001c|0\u0016f,K-gW!lFa\u001fL\"/{h\u001dTff\u0003s\u001e\u0017[";
        objectArray[156] = "a\u0004QIY-r\u001fN\u00025\u01e3\u000b_PBO;4_Q\u000ePTs\u001cS\u000fD,h\u001f\u00102N8g\u001fE^\r%{Z(";
        objectArray[157] = "x?kBX7}w4&\\3?.iJng{t3&\u0002/&*oO\u0007gyNv\\Bc26m_\u0001^";
        objectArray[158] = "%JDAJi<L\u001bZ {&d\u0004DIvATO\\\u00196\u007fL\u001f_\u001d\u00078\u001c\u001c\u0007\u00119 L\u001f\u0003 ";
        objectArray[159] = "s0E\t}\u000736UY\u0007S!)\\\u0007kauj\u0003]>62-X\u000e<Gv7\f_\u0007W 5Z\u0000wY26\r`";
        objectArray[160] = "Q\n\tM:\u0001B\u0011\u0016\u0006V\u0554;\u000b\u000eOiI\n\u0013\u001eJ&";
        objectArray[161] = "\u0019tj&\u0007\u0018\u0013f5$=\u0011\u0014w:|Q#@4e'\u0001tBz?\u007f\\\u001dG2`\u001b\u0006\u0005\u001co;r\u0003MC\u000b?zX\u0019\u0013ffyYLyv1j\fIBt&$Rt\u0004u?%\u0000\u0005\u000b:!c=\u0011\u0018n7qPH\u001bob\u001b";
        objectArray[162] = "j\u0019@>G%>\fQ&>\u007f<\u0014_$RMhW\u000fy\u0004\u001a)\u0012D~Ob2\u0011\u0007C\u0004j;\u0017\u000f/\u0004*m\b?";
        objectArray[163] = "XO\u001a~a\u0014\u000fS\u0019b\u0002I\tN\u0005\u007fn{]\n_&:,^B\u000fg2@^\u0002Yx\u0002";
        objectArray[164] = "\u0015D\r5Y5I\\\u0003.4>EI\u0018>ci\u001b\u001e@R]h[F\u00006\f,\u0014T";
        objectArray[165] = "\u007f\bf\b\t>\u007f\t*\u0017fd+\fv\u0015\nVwA.r\u000bp*\u0016{M\u0003k9\u0011\u0016\n\u001cz{\u0001n\u0011\u001f9F";
        objectArray[166] = "XOPn\u001d`VKEaxbU\u000bZt\u0014P\u0002I\u0000)G\u0007F\u000f^}Cv\u0002\u0015\n,x";
        objectArray[167] = "Ak\u000b\u0002\u0003:\u0000tQ\u0001q!\u0012p\r[\u001d\u0013F3R\fMDD}\bX\u0010-A5W<";
        objectArray[168] = "ra\u0016\tLUaz\tB \u03e8\u00188\u001e\u0017DMq=VH \u0017if\u000b\u0013I\u0012!9oN]S~`W\u0019APb\u0003\u000fJJQ}d\u0001N_^\u0018j\u000fL\u0010E`>\u0002L[,'f\u0016\u001bZ\u001dg`\u0006K Uu\u007f\u001e\b\u001eBqd_r\u001eK~=\u001d\f_T$>o";
        objectArray[169] = "au(\u0006XX:wu\b$N0zr\u000bs\u0019j,-g\u0014Bovj\u001fO@2x";
        objectArray[170] = " \fa\u001f&u3\u0017~TJ\u0275JUi\u0001.m#P!^J7;\u000b|\u0005#2sT\u0018\r*2z\u0007`Y'21n'\u00013e0_g\u0007#5J\u0014#\u0018 fz\u001f~\u0005 \ft\t~Z8r5\u0016$YJ";
        objectArray[171] = "zhX\u007fj2bx]0[ltj!z+if&Mzk?y\u0016D!>ns{\u001d\"?;\u0019";
        objectArray[172] = ">SoG(\u0006-Hp\fD\u0139T\ngY \u001e=\u000f/\u0006DD%Tr]-Am\u000b\u0016U$AdXn\u0001)A/1)Y=\u0016.\u0000i_-FTH{@5\u0005j_\u007f[t\u007fjVp\u00026\u0001+I*\u0001D";
        objectArray[173] = "+\u0013\u000fRfs%\u0017\u001a]\u0003q&W\u0005HoCq\u0015_\u0015?\u0014+TU\u00129x!F\n\u0010\u0003(6T\u0003L;\u007f*W\u001f/n/5\u0016\u000bLjuzNe";
        objectArray[174] = "\u0015\rX^-H\u0015\f\u0014AB\u0019M\u0018LH\u0015N\u0017O\u0012$:\rWHY\\!\u000e\u0014";
        objectArray[175] = "Q,\n9`UQ-F&\u000f\u000f\u0005(\u001a$c=QlB~\u000fQ\u00191\u001e\"fTQnz";
        objectArray[176] = "y6R=\u001eHw;\u00011}\u001a?z\u0005d\u0006w#f\tm\u0017\u001aze\b8}\u0016*g\n`\r\u00188d]\u0000";
        objectArray[177] = "LE\u000ew#MG\u0018\u0013wI\u0018[\u0002\u0012z%*\u000bNH,IDN\u000e\brvDOB\u0017\u001d";
        objectArray[178] = "\r1\u0019).\"Y<\u0019bG4\u0005<Cu\u0010c[l\u001a(G3\u0004o\u0017p?g\to\\";
        objectArray[179] = "]\u000e}97AE\r{<T@A\u000f|18r\u0015K&ho%\u0016\u0003v)dI\u0016C 6T";
        objectArray[180] = "G\u0013>Gw\u001a\tY,A\u0010\u0011YN6JGN\t\u0013m&`BY\u0013iI(\u0011DX";
        objectArray[181] = "\u0011\u00070L9h\u001f\nc@Z2CJn\u00166\u0000\u0010\f0NdW\u0015Gk\u0015;>\u0010\u000f4q";
        objectArray[182] = ".\u0002\u000b\u0006-ynG^Xa@vXL\u00072-\\WV\u000b,$~B_>0-h`_\u000b-'m>\u000e\u0001<)lUS[7)\u0017\u0002S\r8;|_\t\u00068@,OW\u00040))\u0007\b`";
        objectArray[183] = "6U,H\u001cQ%N3\u0003p\u0455\\\r%Y\u000f\u00180\re\u000f\u0010(>MmYJ\u00180V+Yp";
        objectArray[184] = "\u0000[\u0007=\u001d\u001cAD]>o\u0007S@\u0001d\u00035\u0007\u0003^<Pb\u0002A\u001ee\fZU]\u001dyo";
        objectArray[185] = "{4AhK.q.X5p$|Q\u000en\u0001&z4Rv\u000f=";
        Object[] objectArray2 = objectArray;
        objectArray[186] = "(ETu3O1C\u000bnYZ+X\u0012\n?H+Z\u0000ue_1Knh#\u0019&\u0018^f8_&\"";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GlobalsImpl11.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                GlobalsImpl11.e[n] = clazz = Class.forName(f[n]);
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
        Field field = GlobalsImpl11.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GlobalsImpl11.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = GlobalsImpl11.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = GlobalsImpl11.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GlobalsImpl11.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GlobalsImpl11.c(clazz3, string2, clazz2)) != null) {
                    GlobalsImpl11.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GlobalsImpl11.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GlobalsImpl11.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GlobalsImpl11.f(2286854200456740L, 0L);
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
        Method method = GlobalsImpl11.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GlobalsImpl11.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = GlobalsImpl11.e(l, l2);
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
                clazz3 = GlobalsImpl11.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GlobalsImpl11.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GlobalsImpl11.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        GlobalsImpl11.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GlobalsImpl11.f(2286854200456740L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GlobalsImpl11.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GlobalsImpl11.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GlobalsImpl11.f(2286854200456740L, 0L);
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
            if (c == '\u00da' || c == 'l' || c == 'W' || c == '\u00f6') {
                field = GlobalsImpl11.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00da' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GlobalsImpl11.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = GlobalsImpl11.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GlobalsImpl11.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(GlobalsImpl11.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

