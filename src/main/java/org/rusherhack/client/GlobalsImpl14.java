/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Optional;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_169;
import net.minecraft.class_173;
import net.minecraft.class_1799;
import net.minecraft.class_181;
import net.minecraft.class_1887;
import net.minecraft.class_1893;
import net.minecraft.class_2378;
import net.minecraft.class_47;
import net.minecraft.class_5321;
import net.minecraft.class_5819;
import net.minecraft.class_6880;
import net.minecraft.class_7225;
import net.minecraft.class_7871;
import net.minecraft.class_7887;
import net.minecraft.class_7924;
import net.minecraft.class_8103;
import net.minecraft.class_8567;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class GlobalsImpl14
implements Globals {
    private static class_7225.class_7226<class_1887> field621;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static class_47 c(int n, class_1297 class_12972, class_1282 class_12822) {
        long l = a ^ 0x2B5222BECFC0L;
        Object object = class_12972;
        int n2 = n;
        object = new class_8567.class_8568(null).method_51874(class_181.field_1226, (class_169)object).method_51874(class_181.field_51805, (class_169)((Object)Integer.valueOf(n2))).method_51874(class_181.field_24424, (class_169)((Object)GlobalsImpl14.a("z", (Object)object, (long)5836663100380993295L, (long)l))).method_51874(class_181.field_1231, (class_169)((Object)class_12822)).method_51877(class_181.field_1230, (class_169)((Object)GlobalsImpl14.a("z", (Object)class_12822, (long)5830525633118456552L, (long)l))).method_51877(class_181.field_1227, (class_169)((Object)GlobalsImpl14.a("z", (Object)class_12822, (long)5828159717462601115L, (long)l))).method_51875(class_173.field_51801);
        return new class_47((class_8567)object, (class_5819)((Object)GlobalsImpl14.a("\u00cf", (Object)Globals.mc.o, (long)5829742032515010861L, (long)l)), (class_7871.class_7872)((Object)GlobalsImpl14.a("z", (Object)Globals.mc.o, (long)5827927124486630446L, (long)l)));
    }

    public static int method16(class_6880<class_1887> object, class_1799 object2) {
        long l = a ^ 0x24482B91615FL;
        class_6880<class_1887> class_68802 = object;
        object = object2;
        object2 = class_68802;
        return (int)GlobalsImpl14.a("\u00ff", (Object)object2, (Object)object, (long)-108770188621165462L, (long)l);
    }

    public static int method41(class_5321<class_1887> object, class_1309 object2) {
        Object object3;
        block5: {
            block6: {
                long l = a ^ 0x3C878B79B1D1L;
                int n = GlobalsImpl11.string19();
                class_5321<class_1887> class_53212 = object;
                object = object2;
                object2 = class_53212;
                try {
                    try {
                        object3 = GlobalsImpl14.a("\u00cf", (Object)Globals.mc, (long)3382597017976976632L, (long)l);
                        if (n == 0) break block5;
                        if (object3 == null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw GlobalsImpl14.a(class_1512);
                    }
                    return 3 & 4;
                }
                catch (class_151 class_1513) {
                    throw GlobalsImpl14.a(class_1513);
                }
            }
            object3 = GlobalsImpl14.string43((class_5321)object2).map(arg_0 -> GlobalsImpl14.lambda$getEnchantLevel$1((class_1309)object, arg_0)).orElse(2 & 5);
        }
        return (Integer)object3;
    }

    /*
     * Exception decompiling
     */
    public static float F(class_1309 var0, class_1282 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [33[UNCONDITIONALDOLOOP]], but top level block is 35[UNCONDITIONALDOLOOP]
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

    public static float string122(class_1309 class_13092) {
        long l = a ^ 0x3C0C4AE89510L;
        return (float)GlobalsImpl14.a("\u00ff", class_1893.field_38223, (Object)class_13092, (long)733945833095931215L, (long)l) * 0.15f;
    }

    private static /* synthetic */ Integer lambda$getEnchantLevel$0(class_1799 object, class_6880.class_6883 object2) {
        long l = a ^ 0x5AEA71489919L;
        class_1799 class_17992 = object;
        object = object2;
        object2 = class_17992;
        return (int)GlobalsImpl14.a("\u00ff", (Object)object, (Object)object2, (long)447324722921278248L, (long)l);
    }

    private static int decode11(class_6880<class_1887> object, int n, class_1282 object2) {
        int n2;
        block59: {
            block60: {
                int n3;
                block57: {
                    block58: {
                        block55: {
                            block56: {
                                block53: {
                                    block54: {
                                        block51: {
                                            block52: {
                                                block49: {
                                                    block50: {
                                                        long l = a ^ 0x4F6192E7247AL;
                                                        n3 = GlobalsImpl11.invoke132();
                                                        Object object3 = object;
                                                        object = object2;
                                                        object2 = object3;
                                                        try {
                                                            try {
                                                                n2 = ((class_1282)object).method_48789(class_8103.field_42242);
                                                                if (n3 != 0) break block49;
                                                                if (n2 != 0) {
                                                                }
                                                                break block50;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw GlobalsImpl14.a(class_1512);
                                                            }
                                                            return 5 >> 3;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw GlobalsImpl14.a(class_1513);
                                                        }
                                                    }
                                                    n2 = object2.method_40225(class_1893.field_9111);
                                                }
                                                try {
                                                    try {
                                                        if (n3 != 0) break block51;
                                                        if (n2 == 0) break block52;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw GlobalsImpl14.a(class_1514);
                                                    }
                                                    return n;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw GlobalsImpl14.a(class_1515);
                                                }
                                            }
                                            n2 = object2.method_40225(class_1893.field_9095);
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (n3 != 0) break block53;
                                                        if (n2 != 0) {
                                                        }
                                                        break block54;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw GlobalsImpl14.a(class_1516);
                                                    }
                                                    n2 = ((class_1282)object).method_48789(class_8103.field_42246);
                                                    if (n3 != 0) break block53;
                                                }
                                                catch (class_151 class_1517) {
                                                    throw GlobalsImpl14.a(class_1517);
                                                }
                                                if (n2 != 0) {
                                                }
                                                break block54;
                                            }
                                            catch (class_151 class_1518) {
                                                throw GlobalsImpl14.a(class_1518);
                                            }
                                            return n * 2;
                                        }
                                        catch (class_151 class_1519) {
                                            throw GlobalsImpl14.a(class_1519);
                                        }
                                    }
                                    n2 = object2.method_40225(class_1893.field_9129);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (n3 != 0) break block55;
                                                if (n2 != 0) {
                                                }
                                                break block56;
                                            }
                                            catch (class_151 class_15110) {
                                                throw GlobalsImpl14.a(class_15110);
                                            }
                                            n2 = ((class_1282)object).method_48789(class_8103.field_42250) ? 1 : 0;
                                            if (n3 != 0) break block55;
                                        }
                                        catch (class_151 class_15111) {
                                            throw GlobalsImpl14.a(class_15111);
                                        }
                                        if (n2 != 0) {
                                        }
                                        break block56;
                                    }
                                    catch (class_151 class_15112) {
                                        throw GlobalsImpl14.a(class_15112);
                                    }
                                    return n * 3;
                                }
                                catch (class_151 class_15113) {
                                    throw GlobalsImpl14.a(class_15113);
                                }
                            }
                            n2 = object2.method_40225(class_1893.field_9107);
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (n3 != 0) break block57;
                                        if (n2 != 0) {
                                        }
                                        break block58;
                                    }
                                    catch (class_151 class_15114) {
                                        throw GlobalsImpl14.a(class_15114);
                                    }
                                    n2 = ((class_1282)object).method_48789(class_8103.field_42249) ? 1 : 0;
                                    if (n3 != 0) break block57;
                                }
                                catch (class_151 class_15115) {
                                    throw GlobalsImpl14.a(class_15115);
                                }
                                if (n2 != 0) {
                                }
                                break block58;
                            }
                            catch (class_151 class_15116) {
                                throw GlobalsImpl14.a(class_15116);
                            }
                            return n * 2;
                        }
                        catch (class_151 class_15117) {
                            throw GlobalsImpl14.a(class_15117);
                        }
                    }
                    n2 = object2.method_40225(class_1893.field_9096) ? 1 : 0;
                }
                try {
                    try {
                        try {
                            try {
                                if (n3 != 0) break block59;
                                if (n2 != 0) {
                                }
                                break block60;
                            }
                            catch (class_151 class_15118) {
                                throw GlobalsImpl14.a(class_15118);
                            }
                            n2 = ((class_1282)object).method_48789(class_8103.field_42247) ? 1 : 0;
                            if (n3 != 0) break block59;
                        }
                        catch (class_151 class_15119) {
                            throw GlobalsImpl14.a(class_15119);
                        }
                        if (n2 != 0) {
                        }
                        break block60;
                    }
                    catch (class_151 class_15120) {
                        throw GlobalsImpl14.a(class_15120);
                    }
                    return n * 2;
                }
                catch (class_151 class_15121) {
                    throw GlobalsImpl14.a(class_15121);
                }
            }
            n2 = 0;
        }
        return n2;
    }

    public static boolean string148(class_1309 class_13092) {
        Object object;
        block5: {
            block6: {
                long l = a ^ 0x36C85233A890L;
                int n = GlobalsImpl11.string19();
                try {
                    try {
                        object = GlobalsImpl14.a("\u00ff", class_1893.field_9128, (Object)class_13092, (long)4012554558861777103L, (long)l);
                        if (n == 0) break block5;
                        if (object > 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw GlobalsImpl14.a(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw GlobalsImpl14.a(class_1513);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    public static int method9(class_5321<class_1887> object, class_1799 object2) {
        long l = a ^ 0x79B792422387L;
        class_5321<class_1887> class_53212 = object;
        object = object2;
        object2 = class_53212;
        return GlobalsImpl14.string43((class_5321)object2).map(arg_0 -> GlobalsImpl14.lambda$getEnchantLevel$0((class_1799)object, arg_0)).orElse(2 & 5);
    }

    /*
     * Exception decompiling
     */
    public static float decode3(class_1799 var0, class_1309 var1_1, float var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[DOLOOP]], but top level block is 2[TRYBLOCK]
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Optional<class_6880.class_6883<class_1887>> string43(class_5321<class_1887> optional) {
        class_7225.class_7226<class_1887> class_72262;
        Optional<class_2378<class_1887>> optional2;
        int n;
        block14: {
            CallSite callSite;
            long l;
            block13: {
                l = a ^ 0x521D5E16844DL;
                n = GlobalsImpl11.invoke132();
                optional2 = optional;
                try {
                    try {
                        callSite = GlobalsImpl14.a("\u00cf", (Object)Globals.mc, (long)1976245201353507172L, (long)l);
                        if (n != 0) break block13;
                        if (callSite == null) break block14;
                    }
                    catch (class_151 class_1512) {
                        throw GlobalsImpl14.a(class_1512);
                    }
                    callSite = GlobalsImpl14.a("\u00cf", (Object)Globals.mc, (long)1976245201353507172L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw GlobalsImpl14.a(class_1513);
                }
            }
            optional = GlobalsImpl14.a("z", (Object)callSite, (long)1976391499541899171L, (long)l).method_46759(class_7924.field_41265);
            Optional<Object> optional3 = optional;
            try {
                try {
                    if (n != 0) return optional3;
                    if (!optional3.isPresent()) break block14;
                }
                catch (class_151 class_1514) {
                    throw GlobalsImpl14.a(class_1514);
                }
                optional3 = optional.get().method_46746((class_5321)((Object)optional2));
                return optional3;
            }
            catch (class_151 class_1515) {
                throw GlobalsImpl14.a(class_1515);
            }
        }
        try {
            try {
                class_72262 = GlobalsImpl14.invoke139();
                if (n != 0) return class_72262.method_46746((class_5321)((Object)optional2));
                if (class_72262 == null) {
                    return Optional.empty();
                }
            }
            catch (class_151 class_1516) {
                throw GlobalsImpl14.a(class_1516);
            }
        }
        catch (class_151 class_1517) {
            throw GlobalsImpl14.a(class_1517);
        }
        class_72262 = GlobalsImpl14.invoke139();
        return class_72262.method_46746((class_5321)((Object)optional2));
    }

    public static boolean string81(class_1799 class_17992) {
        Object object;
        block5: {
            block6: {
                long l = a ^ 0x39DB5C76A8E9L;
                int n = GlobalsImpl11.string19();
                try {
                    try {
                        object = GlobalsImpl14.a("\u00ff", class_1893.field_9104, (Object)class_17992, (long)4017341932102541939L, (long)l);
                        if (n == 0) break block5;
                        if (object > 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw GlobalsImpl14.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw GlobalsImpl14.a(class_1513);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    public static boolean string57(class_1309 class_13092) {
        Object object;
        block5: {
            block6: {
                long l = a ^ 0x5C7971D52686L;
                int n = GlobalsImpl11.invoke132();
                try {
                    try {
                        object = GlobalsImpl14.a("\u00ff", class_1893.field_9105, (Object)class_13092, (long)-5063981475944065319L, (long)l);
                        if (n != 0) break block5;
                        if (object > 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw GlobalsImpl14.a(class_1512);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1513) {
                    throw GlobalsImpl14.a(class_1513);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    private static /* synthetic */ Integer lambda$getEnchantLevel$1(class_1309 object, class_6880.class_6883 object2) {
        long l = a ^ 0x4E97C40C3030L;
        class_1309 class_13092 = object;
        object = object2;
        object2 = class_13092;
        return (int)GlobalsImpl14.a("\u00ff", (Object)object, (Object)object2, (long)-5832671731293935525L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static class_7225.class_7226<class_1887> invoke139() {
        class_7225.class_7226<class_1887> class_72262;
        block4: {
            block5: {
                long l = a ^ 0x549564A7C77BL;
                int n = GlobalsImpl11.invoke132();
                try {
                    try {
                        class_72262 = field621;
                        if (n != 0) break block4;
                        if (class_72262 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw GlobalsImpl14.a(class_1512);
                    }
                    field621 = class_7887.method_46817().method_46762(class_7924.field_41265);
                }
                catch (class_151 class_1513) {
                    throw GlobalsImpl14.a(class_1513);
                }
            }
            class_72262 = field621;
        }
        return class_72262;
    }

    public static boolean string84(class_1799 class_17992) {
        Object object;
        block5: {
            block6: {
                long l = a ^ 0x36237CD99A97L;
                int n = GlobalsImpl11.invoke132();
                try {
                    try {
                        object = GlobalsImpl14.a("\u00ff", class_1893.field_9113, (Object)class_17992, (long)413901033147715597L, (long)l);
                        if (n != 0) break block5;
                        if (object > 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw GlobalsImpl14.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw GlobalsImpl14.a(class_1513);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    static {
        a = RusherhackImpl47.a(-276217925879228716L, -3574056029191842818L, MethodHandles.lookup().lookupClass()).a(197225065810073L);
        b = new Object[149];
        c = new String[149];
        GlobalsImpl14.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 36;
            case 2 -> 43;
            case 3 -> 2;
            case 4 -> 44;
            case 5 -> 42;
            case 6 -> 57;
            case 7 -> 30;
            case 8 -> 33;
            case 9 -> 54;
            case 10 -> 24;
            case 11 -> 29;
            case 12 -> 13;
            case 13 -> 45;
            case 14 -> 63;
            case 15 -> 40;
            case 16 -> 0;
            case 17 -> 7;
            case 18 -> 41;
            case 19 -> 34;
            case 20 -> 23;
            case 21 -> 53;
            case 22 -> 17;
            case 23 -> 58;
            case 24 -> 48;
            case 25 -> 62;
            case 26 -> 49;
            case 27 -> 5;
            case 28 -> 22;
            case 29 -> 25;
            case 30 -> 4;
            case 31 -> 6;
            case 32 -> 51;
            case 33 -> 3;
            case 34 -> 11;
            case 35 -> 60;
            case 36 -> 14;
            case 37 -> 37;
            case 38 -> 46;
            case 39 -> 19;
            case 40 -> 16;
            case 41 -> 38;
            case 42 -> 28;
            case 43 -> 8;
            case 44 -> 20;
            case 45 -> 59;
            case 46 -> 35;
            case 47 -> 18;
            case 48 -> 55;
            case 49 -> 31;
            case 50 -> 27;
            case 51 -> 1;
            case 52 -> 21;
            case 53 -> 56;
            case 54 -> 12;
            case 55 -> 61;
            case 56 -> 32;
            case 57 -> 39;
            case 58 -> 47;
            case 59 -> 52;
            case 60 -> 9;
            case 61 -> 50;
            case 62 -> 15;
            default -> 26;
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
        GlobalsImpl14.c[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "\u000e\u0018#\u0000\u001d\u0012\u000e\u00184\\\u0011\u001d\u0014S4B\u0011\b\u0013\"a\u0016HK";
        objectArray[1] = "`\"\u00151F\u0003k-\u0004~'\r`&\u0000$";
        objectArray[2] = "Ys6Qz\u0012Ys!\rv\u001dC8!\u0013v\bDIqN'";
        objectArray[3] = "0U\u0015\t4\u00020U\u0002U8\r*\u001e\u0002K8\u0018-oV\u0013o";
        objectArray[4] = "F}Gb\"bXu]-EcInPwce";
        objectArray[5] = "_j\u0011\n\r!_j\u0006V\u0001.E!\u0006H\u0001;BPS\u0017X";
        objectArray[6] = "p\u0004\u000ez=0t\u0019\u000ek 07\u0016A|',m\u0019L!<;s\u0015C{ wV\u0012Jj0-+9N{\u001e8iTea'+`";
        objectArray[7] = Integer.TYPE;
        GlobalsImpl14.c[7] = "java/lang/Integer";
        objectArray[8] = "$\u0002y\u00013 :\ncNQ<=\u0017";
        objectArray[9] = "vBv\u001dn\u0017vBaAb\u0018l\ta_b\rkx;\u00043O";
        objectArray[10] = "r]0\f\u00025r]'P\u000e:h\u0016'N\u000e/og}\u0011\\m";
        objectArray[11] = Boolean.TYPE;
        GlobalsImpl14.c[11] = "java/lang/Boolean";
        objectArray[12] = "\f7Q\u0014 K\u0012?K[][\u0012";
        objectArray[13] = "U\u0011!1\n)U\u00116m\u0006&OZ6s\u00063H+l(Us";
        objectArray[14] = "ln\"\u001f&1ln5C*>v%5]*+qTc\tza";
        objectArray[15] = Float.TYPE;
        GlobalsImpl14.c[15] = "java/lang/Float";
        objectArray[16] = "W-\bL\u000e,W-\u001f\u0010\u0002#Mf\u001f\u000e\u00026J\u0017MUZ|";
        objectArray[17] = "\"md#S2\"ms\u007f_=8&sa_(?W)>\u000eo";
        objectArray[18] = "i\u0006EO,Ii\u0006R\u0013 FsMR\r St<\u0000Yy\u0017";
        objectArray[19] = "9O]NGZ9OJ\u0012KU#\u0004J\fK@$u\u0010S\u0019\u0007";
        objectArray[20] = "W\u0011\u0019+\u0004rW\u0011\u000ew\b}MZ\u000ei\bhJ+T3P#";
        objectArray[21] = "_Cc%\u001a3_Cty\u0016<E\btg\u0016)By/:Gc";
        objectArray[22] = "(\b\u007fRa\u0010(\bh\u000em\u001f2Ch\u0010m\n52:J9N";
        objectArray[23] = "RZL\u001f*\u0000RZ[C&\u000fH\u0011[]&\u001aO`\t\u0003\u007f[";
        objectArray[24] = "/~\fy>\u00183d\u000e%$\f#gE4 \u0004%b\u001fy\u040a";
        objectArray[25] = "V5B\u0013%\\J/@O?HZ,\u000b^;@\\)Q\u0013\u0121";
        objectArray[26] = "azFce\nazQ?i\u0005{1Q!i\u0010|@\u0003\u007f1T";
        objectArray[27] = "j=8f\n~j=/:\u0006qpv/$\u0006dw\u0007x\u007f";
        objectArray[28] = "6\u00135%xM*\t7ybY:\n|hfQ<\u000f&%kH0O\u0015geZ8\r!";
        objectArray[29] = "uQi\u0001\n#uQ~]\u0006,o\u001a~C\u00069hk,\u001aV";
        objectArray[30] = "):\u0019A\u0018\u0014):\u000e\u001d\u0014\u001b3q\u000e\u0003\u0014\u000e4\u0000\\WLM";
        objectArray[31] = "JU\u001dD\u0000\u0015JU\n\u0018\f\u001aP\u001e\n\u0006\f\u000fWoXZ\\E\u0016";
        objectArray[32] = "\u000e@l^oZ\u000e@{\u0002cU\u0014\u000b{\u001cc@\u0013z)C2\u0007";
        objectArray[33] = "U+d_\u001c\rU+s\u0003\u0010\u0002O`s\u001d\u0010\u0017H\u0011#EI]";
        objectArray[34] = "c]C\u0016dpc]TJh\u007fy\u0016TThj~g\u0001\u0000?+";
        objectArray[35] = "Q\b\u0007\u0019jNO\u0000\u001dV\u000bKO\u0000\u001e\u0016%W";
        objectArray[36] = "((\u0003W\u000e2((\u0014\u000b\u0002=2c\u0014\u0015\u0002(5\u0012FAZh";
        objectArray[37] = "<dIoA\f<d^3M\u0003&/^-M\u0016!^\br\u001eT";
        objectArray[38] = "GsK\u001a\u0012{[iIF\boKj\u0002W\fgMoX\u001a\u0001~A/Y@\tb[/|X\u0001wMsy@\tb[";
        objectArray[39] = "gfqu`\fgff)l\u0003}-f7l\u0016z\\4h=\\";
        objectArray[40] = "gK:%hVlD+j\u000fTyO+!4";
        objectArray[41] = "`RGF>\"`RP\u001a2-z\u0019P\u000428}h\u000bYcx";
        objectArray[42] = "G5,S\u001ahY=6\u001cRhC7.[[s\u0003\u0012/\\WiD;4";
        objectArray[43] = "8[\u001av\u0016\u00008[\r*\u001a\u000f\"\u0010\r4\u001a\u001a%aY`C^";
        objectArray[44] = "8=<=Xv8=+aTy\"v+\u007fTl%\u0007\u007f!\u0007*r;$rFl\top$\u0001";
        objectArray[45] = "JP\u0010U9XJP\u0007\t5WP\u001b\u0007\u00175BWjSIf\u0004\u0000V\b\u001a'B{\u0002VIb";
        objectArray[46] = "\u000e]+Z~\u001b\u000e]<\u0006r\u0014\u0014\u0016<\u0018r\u0001\u0013ghM!F";
        objectArray[47] = "\u0001@0\u0017!\u0001\u0001@'K-\u000e\u001b\u000b'U-\u001b\u001czu\u0001}";
        objectArray[48] = "V<\u0017E\u0003\u0002V<\u0000\u0019\u000f\rLw\u0000\u0007\u000f\u0018K\u0006R]W";
        objectArray[49] = "[; Y\u000f\b[;7\u0005\u0003\u0007Ap7\u001b\u0003\u0012F\u0001fCQ";
        objectArray[50] = "*+H6t~*+_jxq0`_txd7\u0011\r/*";
        objectArray[51] = "o fZ`\u0010o q\u0006l\u001fukq\u0018l\nr\u001a#C;";
        objectArray[52] = "@\u0006ir\b8@\u0006~.\u00047ZM~0\u0004\"]<%iSf\n\u0000q=\u0016\"q[(j]";
        objectArray[53] = "e]vys\u0016e]a%\u007f\u0019\u007f\u0016a;\u007f\fxg7c+J";
        objectArray[54] = "j\u0019g+fQj\u0019pwj^pRpijKw#+0=\u000f";
        objectArray[55] = "k[3*,_k[$v Pq\u0010$h Evau7v\u000e";
        objectArray[56] = "\u0005\u0010U-Tq\u000b\u001bO.;\u0442e\fX7\u00074\u001e\u0010\u0013lBK\u001f\u0015PjC4\u000f\u0014C/;vT\u000fT-G\"Z\u0014YW";
        objectArray[57] = "7)_?i\u0002 )\u001f`UL%wYc\u0012\\L.\u0015u)H0z\u001bn$27)_?i\u0002 )\u001f`U";
        objectArray[58] = "SbMTE\u001bO9\r\u0017t\u0006_.\\L\u00184\ri\u0005\u001bEcC=\u0007S\u0018\bO\"\rJt";
        objectArray[59] = "_\u0006\u007f{3\u0002N\bx`L\u001eX\u001fyn ,\bS'8p{\n\u0002ct6\u001eR\u0004akL\u000bT\u0006us|\u001fS\u0004\u0019";
        objectArray[60] = "ZQPg\u0012pS\r\u0001y~/S\u0011Z}\u0012\u001d\u000eW\u0002!~*\u0007\u001d\u0005+FpLR:`\u001f2\u0003\u0015Ep\u001e!Fm\u0007+\u00056D\u0011S%\u001e;>";
        objectArray[61] = "?\n`iJvf\u0014mnvs`\u0000vl! 8S/1v\"`\u0017oz\u0013zf\u0015p";
        objectArray[62] = "5\u000eWx\u0017\u0010<R\u0006f{O<N]b\u0017}o\n\u00049A*;W[w\u0004S*Y\\l{\u00150H@\u007f\u001eM6J_\u0005DS0RXk\u0016C4\t=";
        objectArray[63] = ".\tW\u007f\u000f\u000f)X_q\u007fX)\rU#(\nxZ\u0000s\u007fP9\u0019Mu\u0018\u0006!\u0005\u000e";
        objectArray[64] = "\u00014vXoz\u0010hpQ\u001fn\u001ccxQH<G4 \u0007\u001ff\fw`\u0007x0\u0014k#";
        objectArray[65] = "\u000ebOYH\u0000\t3GW8W\tfM\u0005o\u0005X1\u0018T8_\u0019rUS_\t\u0001n\u0016";
        objectArray[66] = "\u000fb.]g:\u001bj6\u0007V#\r'1\u0003:\u0011]fkZV'P*.U.;\u000bjmd";
        objectArray[67] = "MGgL~\u0007G_lN\u0012[QagBiWLE\u001d\u0010k[J\\sB{_\u00119";
        objectArray[68] = "5\u0004a4\u007f[`\u0019pf\u0000\nm\u0017y`W]2J\"\f<Xv\u0005 0q]g\u0017";
        objectArray[69] = "y?\u0016E?bg9\u0000\u0002Ca`2\n\u0015\u0014>9nSy;\u007fac\u0011\u0002'4:&";
        objectArray[70] = "Y9sIa\u000e\u0014<b[\\W\byiQ0e^=2\nm2\\<8\n;Y\u0019yd\b 2";
        objectArray[71] = "nZN'9cj^\u0016,Pq?]01,@;E\f:P#cZ\r-,wmA\u0000W";
        objectArray[72] = "9ZamaG0\\:ht&e\u000fvraJW_3\"9\u001b\u0000\u0010vbd\u001f}\u00056lf&9[dw~E|\u0003;ot&";
        objectArray[73] = "xY5\u0010.\u001b=\u001eh\u0010\u0016\u00169N~\u0005j\u0010?#?VzHtNnVz\fE";
        objectArray[74] = "(J8,\u000b8\"R3.gj\"HB?\u0006`#Nr+\u0001bO";
        objectArray[75] = "6]W(uh1\f_&\u0005?1YUtRm`\u000e\u0000&\u00057!MM\"ba9Q\u000e";
        objectArray[76] = "zk0Z>Nps;XR\u001exm6HR\u0014co)Uo\u001e{d+9";
        objectArray[77] = "\u0011\u001eoArnH\u0000bFNkN\u0014yD\u00198\u0016G#\u0011N:N\u0003`R+bH\u0001\u007f";
        objectArray[78] = "@\f0sJgT\u0004(){~BI/-\u0017L\u0013\u0005pzJ\u001bID66A|\u001f\\*u{$VT//\u0015vFPtJ";
        objectArray[79] = "c_\\\u0019.Xj\u0003\r\u0007B\u0007j\u001fV\u0003.57Y\fYB\u0002>\u0013\tUzXu\\6\u000e'\u0004u\u001cO\u001f)\u0003nc\u000bU9\u001e}\u001f_[\"\u0013\u0007";
        objectArray[80] = "G\b\u0017#+HY\u000e\u0001dWK^\u0005\u000bs\u0000\u0014\u0006PS\u001f/U_T\u0010d3\u001e\u0004\u0011";
        objectArray[81] = "g<xAWbv2\u007fZ(~`%~TDL0i \u000e\u0017\u001bf4cXL&s?pQ(";
        objectArray[82] = "1F^d\u0004y'Z\u0004cd\":SE^^wm\u000e=y\u0005,1L\rm\u0002.]";
        objectArray[83] = "=DBs\u0007<,JEhx :]Df\u0014\u0012j\u001e\u0014;FEh@^|\u0002 0F\\cxz.@Dd\u0016(>D\u001f\u0001";
        objectArray[84] = "z.JW+:d(\\\u0010W9c#V\u0007\u0000f;v\rk/'brM\u00103l97";
        objectArray[85] = "cz;C\u0005F}|-\u0004yEzw'\u0013.\u001a\"#x\u007f\u0001[{&<\u0004\u001d\u0010 c";
        objectArray[86] = "\u0010\u007fdhW(J4+W\u0003}\f&s;1,H|.jfh\u0000&((\u001dtK}mWYi\u0011&q9\u000by\u0015}\u0014";
        objectArray[87] = "\"\u0014\u001f,0?<\u0012\tkL<;\u0019\u0003|\u001bccNW\u00104\":H\u0018k(ia\r";
        objectArray[88] = "wF&\u001cj\f:C7\u000eW^*\u00178\u000f\u0000\u0001q@mcfK+\u001fl\u0019&Z7\u0004";
        objectArray[89] = "QAV{\u000f\u0003V\u0010^u\u007fTVET'(\u0006\u0007\u0012\u0001t\u007f\\FQLq\u0018\n^M\u000f";
        objectArray[90] = "\u0011bW\u0017'\u0007\r/\fR\u0016\u0006\u00002\nCAQ[eQ/f\u0012\u0001:\u0013P,\u0016\u001dc";
        objectArray[91] = "|\fnK>\"d\u0019|\u000b[>b\u000fh\u0016\fl:X2G[(s\u00020\u0005 48Yu";
        objectArray[92] = ":\u0015\u0012b8p&XI'\tq+EO6^&p\u0013\u0013Zye*MV%3a6\u0014";
        objectArray[93] = "<=;,}189c'\u0014#m:G1eLp'a0n|d c\\";
        objectArray[94] = "t pL~ra+cE\u001a*r1m@v\u0018\"r0\u001c+O/<r\u001dy5a,u\u001d\u001a";
        objectArray[95] = "X`q\r@-Vkk\u000e/~8gt\u0014H.RomKR\u0017[|o\u0010\u0016}Se0\n/";
        objectArray[96] = "sP\u001cY`5}[\u0006Z\u000f\u0117\u0013L\u0011C3phPZ\u0018v\u000fyQ\u0007Qpvh_\u0000J\u000f2\"O\u001dYsf,T\u0010#";
        objectArray[97] = "^ZZcfF@\\L$\u001aEGWF3M\u001a\u001e\u000b\u001c_b[F\u0006]$~\u0010\u001dC";
        objectArray[98] = "-\u00075\u0011\u0005q<[3\u0018ue0P;\u0018\"7k\u0007cKum D#N\u0012;8X`";
        objectArray[99] = "g\u001f=\u0007Up|\u0015`\u00111\u0171\u0007\u00180\u0010M1{L>\u000b@K";
        objectArray[100] = "M3*F\"G\u0017xeyx\u0018Hr\rB/N-z;\u001c\u007f\u0005\u001dn<\u001e\u0013";
        objectArray[101] = "n+Xl';p-N+[8w&D<\fm&q\u001ak[.f+\u001c/ 2-pY";
        objectArray[102] = ":\u000b\u0013\u0014\u0019&.Z\u001f\u0012~%*\u001c\u001cO\u0012\u0017{^L\u0011A@9XFW\u001c?{\u0019@C~";
        objectArray[103] = "N';\bpy\u001b:*Z\u000f(\u00164#\\X\u007fHc{05*\u00172z\\l)\ff";
        objectArray[104] = "\"`\u001bBO|(x\u0010@#&?S\u0005ZNA5\u007f\u0004MYq!x\u0006!S  r\u001b\u0011G'\"\u001e";
        objectArray[105] = "4G%c?gm^=4C17R#\rxco\u000b[?$$?S'`&9/7";
        objectArray[106] = "*},u\u0018h60w0)i;-q!~=f|/q)w  p0V=$<)";
        objectArray[107] = "Wi!\u0013/,\u00059$\u0019bR\u000b>%\u0001u>9og^.ln+)\u0001.-\u00157bZkR\t-#\u0002~o\u00035(\u0000\u0012";
        objectArray[108] = "e)\u0013L|@k\"\tO\u0013\u051b\u00053\b\rq\u001ey<^Gj";
        objectArray[109] = "\u0011og\u0012$v\u0005g\u007fH\u0015o\u0013*xLy]Ck\"\u001a\u0015kN'g\u001amw\u0015g$+";
        objectArray[110] = "/Ri\u0011_2~RiUn9y\u0018y.\u001e>q\u0004\u007f\u001e\n9sh";
        objectArray[111] = "\u0007yD2-\u001d\u001b4\u001fw\u001c\u001c\u0016)\u0019fKKM~C\nl\b\u0017!\u0000u&\f\u000bx";
        objectArray[112] = "tu7={U+w*-\u001fGp\u007f->H\u0017(-sRzNo}-.%Lrm";
        objectArray[113] = "B\\0\n)|\u0000\u001d6\u001eKfQ\u0018j\u0012'T\u0000Z5Kq\u0003D\u0014jI4xX_1\fK}Z_h\u00117r\f\u0015su";
        objectArray[114] = "8\u007f\u001c\u0000\u0013s1yG\u0005\u0006\u0012d*\u000b\u001f\u0013~VzNOK.\u00017\r\u001f\u0011o~}\t\u0003H\u0012q&\u0012\u0013\u000e\"e!\u0010\u007fM*j8\u0010\u001eD,1=\u0005\u007f";
        objectArray[115] = "ID\u007f\"#k^D?}\u001f:T\u0002Zz{&_~9\"d'H\u0002m,\u007f*2";
        objectArray[116] = "sk>h\u0003x}`$kl\u01e4\u0013ozbSs+51-l(vi1m\u00159xn*\u0012Qshs9n\u0005}s~C";
        objectArray[117] = "b\u00184\b;\u0016|\u001e\"OG\u0015{\u0015(X\u0010J#B}4?\u000bzD3O#@!\u0001";
        objectArray[118] = "`HWN^:|\u0005\f\u000bo;q\u0018\n\u001a8l*NWv\u001f/p\u0010\u0013\tU+lI";
        objectArray[119] = "(>\"$R2y>\"`c?z\u007f\bv\u0013#\u0013;7z\u0003:}i'~X_";
        objectArray[120] = ",=t'1kb-s'Rp`!qt.vfL0'>.-!a'>j\u001c";
        objectArray[121] = "1~:r!\u000b \"<{Q\u001f,)4{\u0006Mw~l&Q\u0017<=,-6A$!o";
        objectArray[122] = "K\u000f.sSv\u0002^ql=(\u0017\u0012q{Q\u001aDV+%\u0006MG_j`G1\u0013Qqm=|\u0001\u000et,G<\u0010\u0012o\u001cT+\u0002\u0014, R(@\u001f\u0011u[5\u0000S-sXw\u000bn";
        objectArray[123] = "&=?QQ\u00180}%L \u0017 95[L%s}m\u0007\u001crr$/AZ\u0017*\"-^ O7t)\u0004L\np))<";
        objectArray[124] = "Hs\u0012\u000e lAf@\u0000IhEg\u001c\b\u001e:\u00154C_I9Ep\u0005\u001e,aCr\u001a";
        objectArray[125] = "Q\u001b8+\u001bw_Z#}q#Q\u00178s\u001d\u0011\u0000[h,KFR\u0002hu\u0000-U\u0005hoq)\u0005\u0014a%\r=\r\f;\u0014";
        objectArray[126] = "{`\u0019s09`jDeT\u0544\u001bg\u0014d(xg3\u001a\u007f%\u0002";
        objectArray[127] = "I%I\u0005/FXyO\f_RTrG\f\b\u0000\u000f%\u001f^_ZDf_Z8\f\\z\u001c";
        objectArray[128] = "\u001ad\n-X\u001e\u0006)Qhi\u001f\u000b4Wy>LSi\u000b(i\u0001\u00109Vh\u0016K\u0014%\u000f";
        objectArray[129] = "\u000bvQ*td\u0002lAb\u0011s\u001fqqit{\bVDzz\u007f\t\rBri!\nrRszdr0B\"m$\u001eu\u0005\u007fm\u001c";
        objectArray[130] = "\u0005`K\u001fv\u0012\u000bkQ\u001c\u0019\u04d8ed\u000f\u0015&\u0019]>DZ\u0019\u0015T\u007fJ\u001feAZdGev\u0011\u001a=\u0007\u0019b\u0019\u0002g6X(S\u0019~J\f&H\u0014\u0004";
        objectArray[131] = "\u0019\bRcd[F\nOs\u0000J\u0005\u0012Eh{'\f\u000eI`z\u0017\u0018\tK\f?^\u001d\u000fIbmN\u0019T,";
        objectArray[132] = "9\u0011ZOy+%HDLH&*LL]\u001fur\u0011\u0010\bH:7QJ\b5/w_H";
        objectArray[133] = "XOq{4XW\u0019;`PAKU*~<s\u001a\u0017u%n$^Y*%/_B\u0012q`PCXS)umI@X+\u0019";
        objectArray[134] = "R\u0014\u007f.{\u0001\\\u001fe-\u0014P2M3/hAN\u0019=4e;S@s+%CO\u001b3h\u0014T\u000b\u000f;eh@\u0003\u0017aTuF\u0002K8mw\u0006CH\u0002";
        objectArray[135] = "\u007f\"d\u001fDaq)~\u001c+\u052e\u001f8\u007f^I?c7)\u0014R[";
        objectArray[136] = "<(G5\u0003^\".Qr\u007f]%%[e(\u0002}p\u0002\t\u0007C$t@r\u001b\b\u007f1";
        objectArray[137] = "Ek:?\u0002\\L~h1kXH\u007f49<\u000b\u0015+akk\tHh-/\u000eQNj2";
        objectArray[138] = "\u001a\u001c\u001d\u0007\u0015'\u000b\u0012\u001a\u001cj;\u001d\u0005\u001b\u0012\u0006\tK@FJQ^\u0016\b\u0002\tP9@\u0010\u001eJja\t\u0018\u001b\u0010\u00043\u0019\u001c@u";
        objectArray[139] = "\u0004\u0001rba\u001a\r\u0007)gt{XTe}a\u0017j\u0004 -9D=Ic}c\u0006B\u0003ga:{MX|q|KY_~\u001d?CVF~|6E\rCk\u001d";
        objectArray[140] = "D\u001cW,\u0011_\t\u0019F>,\u0006\u0015\\M4@4D\u0010\u001cm\u0017c\u0015PMlFR\u001b\u0011V:,";
        objectArray[141] = "25hdE\b8-cf)P<3\u0012{B[/-haJ\b8KuySV9v\u007faXTU";
        objectArray[142] = "\\H]A\u0017JRCGBx\u01c5<TP[D\u000fGH\u001b\u0000\u0001p[RZX\u0014MQJQZx";
        objectArray[143] = "!O\u0003v\u007f\u001ad\n_tdq}\u001bN*\u007f\u001dOJ\fu%@\u0018\u000eB*$\u000ec\u0012\tqaq\u007f\bH)tLu\u0010C+\u0018";
        objectArray[144] = "i\u0007r\\\n+\u007f\u001b([j~h\u000bqV\u0006L;O)\tT\u001bd\n!\nP\"fJ`\tj$|\u0016qT\u0004vl\u0012*1";
        objectArray[145] = "\u001a\u0001Yx&+\u000b]_qV?\u0007VWq\u0001m\\\u0001\u000e%V7\u0017BO'1a\u000f^\f";
        objectArray[146] = "\u001aJi\u0012b9\u0004L\u007fU\u001e:\u0003GuBIe[\u0013(.f$\u0002\u0016nUzoYS";
        objectArray[147] = "\u0004\u0004f;0<\u0017\u0018&zI(\rtg=5u\u0019K2 $'";
        Object[] objectArray2 = objectArray;
        objectArray[148] = " v@ka\u007fyu[?\\vwf@g0D'+\u0011:f\u0013+a@elikp\\~\\";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GlobalsImpl14.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                GlobalsImpl14.b[n] = clazz = Class.forName(c[n]);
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
        Field field = GlobalsImpl14.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GlobalsImpl14.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = GlobalsImpl14.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = GlobalsImpl14.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GlobalsImpl14.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GlobalsImpl14.c(clazz3, string2, clazz2)) != null) {
                    GlobalsImpl14.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GlobalsImpl14.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GlobalsImpl14.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GlobalsImpl14.f(94555902922404L, 0L);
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
        Method method = GlobalsImpl14.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GlobalsImpl14.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = GlobalsImpl14.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = GlobalsImpl14.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GlobalsImpl14.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GlobalsImpl14.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        GlobalsImpl14.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GlobalsImpl14.f(94555902922404L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GlobalsImpl14.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GlobalsImpl14.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GlobalsImpl14.f(94555902922404L, 0L);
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
            if (c == '\u00cf' || c == '\u00e4' || c == '\u00d0' || c == '\u00d9') {
                field = GlobalsImpl14.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GlobalsImpl14.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = GlobalsImpl14.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GlobalsImpl14.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T get(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

