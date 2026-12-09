/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  net.minecraft.class_1297
 *  net.minecraft.class_1922
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2374
 *  net.minecraft.class_238
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_2680
 *  net.minecraft.class_3532
 *  net.minecraft.class_3726
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 *  net.minecraft.class_746
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.world.IMixinClipContext;

/*
 * Exception performing whole class GlobalsImpl11 ignored.
 */
public final class member_0446
implements Globals {
    private static final Int2ObjectMap<class_243[]> Module_E56D34;
    private static int C_03E7;
    private static final Map d;

    /*
     * Exception decompiling
     */
    public static class_243 Module_0FEF57(class_1297 var0, boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl82 : ILOAD - null : trying to set 14 previously set to 7
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public static class_3965 C_03B6(class_3959 object) {
        class_3959 class_39592 = object;
        object = (IMixinClipContext)class_39592;
        class_3959 class_39593 = class_39592;
        class_243 class_2432 = class_3959.method_17750();
        class_3959 class_39594 = class_39592;
        class_243 class_2433 = class_3959.method_17747();
        Object object2 = object;
        class_3726 class_37262 = IMixinClipContext.getCollisionContext();
        Object object3 = object;
        class_3959.class_242 class_2422 = IMixinClipContext.getFluid();
        Object object4 = object;
        return member_0446.Rusherhack$53((class_243)IMixinClipContext.getBlock(), (class_243)object4, (class_3959.class_3960)class_2422, (class_3959.class_242)object3, class_37262);
    }

    public static class_3965 Module_C30314(class_3959 object, Predicate<class_2338> predicate) {
        class_3959 class_39593 = object;
        object = (IMixinClipContext)class_39593;
        class_3959 class_39594 = class_39593;
        class_243 class_2432 = class_3959.method_17750();
        class_3959 class_39595 = class_39593;
        Object object2 = object;
        Predicate<class_2338> predicate2 = predicate;
        Function<class_3959, class_3965> function = class_39592 -> {
            class_3959 class_39593 = class_39592;
            class_243 class_2432 = class_3959.method_17750();
            class_243 class_2433 = class_3959.method_17747();
            return member_0446.member_014B((class_243)class_39592, class_2433);
        };
        BiFunction<Object, Object, class_3965> biFunction = (arg_0, arg_1) -> member_0446.lambda$wrap$0(predicate2, (IMixinClipContext)object2, class_39595, arg_0, arg_1);
        class_3959 class_39596 = class_39595;
        class_243 class_2433 = class_3959.method_17747();
        return (class_3965)class_1922.method_17744((class_243)((class_243)class_39593), (class_243)class_2433, (Object)class_39596, biFunction, function);
    }

    /*
     * Exception decompiling
     */
    public static class_3965 member_03CC(class_243 var0, class_243 var1, class_2338 var2, class_2680 var3, class_3959.class_3960 var4, class_3959.class_242 var5, class_3726 var6) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl182 : DSTORE - null : trying to set 17 previously set to 15
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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
     * Exception decompiling
     */
    public static boolean disconnectCommand(class_2338 var0, class_2350 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl104 : ILOAD - null : trying to set 5 previously set to 6
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    private static class_243 member_011E(class_243 class_2432, class_238 class_2383) {
        class_243 class_2433 = class_2432;
        class_2432 = class_2383;
        class_238 class_2384 = class_2383 = class_2433;
        float f = class_3532.method_15363((float)((float)((class_243)class_2384).field_1352), (float)((float)((class_238)class_2432).field_1323), (float)((float)((class_238)class_2432).field_1320));
        float f2 = class_3532.method_15363((float)((float)((class_243)class_2384).field_1351), (float)((float)((class_238)class_2432).field_1322), (float)((float)((class_238)class_2432).field_1325));
        float f3 = class_3532.method_15363((float)((float)((class_243)class_2384).field_1350), (float)((float)((class_238)class_2432).field_1321), (float)((float)((class_238)class_2432).field_1324));
        return new class_243((double)f, (double)f2, (double)f3);
    }

    /*
     * Exception decompiling
     */
    public static float member_039C(class_2338 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : INVOKESTATIC - null : trying to set 2 previously set to 3
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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
     * Exception decompiling
     */
    private static /* synthetic */ class_3965 lambda$raycast$0(Predicate var0, IMixinClipContext var1, class_3959 var2, class_3959 var3, class_2338 var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl43 : ALOAD_3 - null : trying to set 2 previously set to 3
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static boolean m(class_238 class_2383, float f, float f2) {
        class_238 class_2384;
        block3: {
            int n;
            block2: {
                class_2384 = class_2383;
                int n2 = member_0446.Rusherhack$109();
                class_2383 = class_746.method_33571();
                class_746 class_7462 = Globals.mc.field_1724;
                class_238 class_2385 = class_2384;
                n = class_238.method_1006((class_243)((class_243)class_2383));
                if (class_7462 != false) break block2;
                if (n == 0) break block3;
                n = 4 ^ 5;
            }
            return n != 0;
        }
        class_238 class_2386 = class_2383;
        class_238 class_2387 = class_2386;
        class_243 class_2432 = class_243.method_1030((float)f2, (float)f);
        class_238 class_2388 = class_2386;
        class_238 class_2389 = class_2384;
        class_243 class_2433 = class_243.method_1019((class_243)class_243.method_1021((double)class_243.method_1022((class_243)class_238.method_1005())));
        class_238 class_23810 = class_2384;
        class_243 class_2434 = class_2433;
        Optional optional = class_238.method_992((class_243)((class_243)class_2383), (class_243)class_2434);
        return Optional.isPresent();
    }

    /*
     * Exception decompiling
     */
    public static class_243 Rusherhack$17(class_2338 var0, @Nullable class_2350 var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl178 : ILOAD - null : trying to set 32 previously set to 18
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public static class_3965 C_0271(class_243 class_2432, class_243 class_2433, class_3959.class_3960 class_39602, class_3959.class_242 class_2422, class_1297 class_12972) {
        class_243 class_2434 = class_2432;
        class_2432 = class_12972;
        class_12972 = class_2434;
        class_3726 class_37262 = class_3726.method_16195((class_1297)((class_1297)class_2432));
        class_3959.class_242 class_2423 = class_2422;
        class_3959.class_3960 class_39603 = class_39602;
        class_243 class_2435 = class_2433;
        return member_0446.Rusherhack$53((class_243)class_12972, class_2435, class_39603, class_2423, class_37262);
    }

    /*
     * Exception decompiling
     */
    public static class_3965 Rusherhack$53(class_243 var0, class_243 var1, class_3959.class_3960 var2, class_3959.class_242 var3, class_3726 var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl304 : DCONST_1 - null : trying to set 12 previously set to 6
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    private static int member_03A1(class_238 class_2383, double d2) {
        class_238 class_2384;
        class_238 class_2385 = class_2384 = class_2383;
        Object object = Double.hashCode(class_238.method_17939());
        int n = 31 * object;
        object = class_2384 + Double.hashCode(class_238.method_17940());
        int n2 = 31 * object;
        object = class_2384 + Double.hashCode(class_238.method_17941());
        object = 31 * object + Double.hashCode(d2);
        return object;
    }

    static {
        d = new HashMap(13);
        member_0446.EventImpl6(67);
        Module_E56D34 = new Int2ObjectOpenHashMap();
    }

    @Deprecated
    public static boolean Render$21(class_243 class_2432) {
        class_3959 class_39592;
        class_3959 class_39593 = class_39592;
        Globals.mc.field_1724(class_746.method_33571(), class_2432, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)Globals.mc.field_1724);
        class_3965 class_39652 = member_0446.C_03B6(class_39592);
        if (class_3965.method_17783() != class_239.class_240.field_1333) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Deprecated
    public static boolean member_01E8(class_2338 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl82 : ICONST_1 - null : trying to set 5 previously set to 7
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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
     * Exception decompiling
     */
    public static class_243 RusherhackImpl11(class_2338 var0, @Nullable class_2350 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : INVOKESTATIC - null : trying to set 2 previously set to 3
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    private static class_3965 member_014B(class_243 class_2432, class_243 class_2433) {
        class_243 class_2434 = class_2432;
        class_2432 = class_2433;
        class_243 class_2435 = class_2433 = class_2434;
        class_243 class_2436 = class_2432;
        class_2338 class_23382 = class_2338.method_49638((class_2374)((class_2374)class_2436));
        class_2350 class_23502 = class_2350.method_58251((class_243)class_243.method_1020((class_243)class_2432));
        return class_3965.method_17778((class_243)class_2436, (class_2350)class_23502, (class_2338)class_23382);
    }

    private static /* synthetic */ double lambda$getSamplePoints$2(class_243 class_2432, class_243 class_2433) {
        class_243 class_2434 = class_2432;
        class_2432 = class_2433;
        class_2433 = class_2434;
        class_243 class_2435 = class_2432;
        return class_243.method_1025((class_243)class_2433);
    }

    private static float C_0578(class_238 class_2383) {
        class_746 class_7462 = Globals.mc.field_1724;
        class_243 class_2432 = class_746.method_33571();
        class_243 class_2433 = class_2432;
        class_238 class_2384 = class_2383;
        return (float)class_243.method_1022((class_243)member_0446.member_011E(class_2432, class_2384));
    }

    /*
     * Exception decompiling
     */
    public static class_243[] member_01BF(class_238 var0, double var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl211 : DCONST_1 - null : trying to set 4 previously set to 3
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public static boolean C_03CE(class_1297 class_12972, float f, float f2) {
        class_1297 class_12973;
        float f3 = f2;
        class_1297 class_12974 = class_12973 = class_12972;
        float f4 = f3;
        float f5 = f;
        return member_0446.m(class_1297.method_5829(), f5, f4);
    }

    public static float JsonConfigurationImpl(class_1297 class_12972) {
        class_1297 class_12973 = class_12972;
        return member_0446.C_0578(class_1297.method_5829());
    }

    /*
     * Exception decompiling
     */
    public static boolean B(class_2338 var0, float var1, float var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25 : GETSTATIC - null : trying to set 1 previously set to 2
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.GlobalsImpl11.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public static void EventImpl6(int n) {
        C_03E7 = n;
    }

    public static int Rusherhack$9() {
        return C_03E7;
    }

    public static int Rusherhack$109() {
        int n = member_0446.Rusherhack$9();
        if (n == 0) {
            return 24;
        }
        return 0;
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static /* synthetic */ class_3965 lambda$wrap$0(Predicate predicate, IMixinClipContext iMixinClipContext, class_3959 class_39592, Object object, Object object2) {
        return member_0446.lambda$raycast$0(predicate, iMixinClipContext, class_39592, (class_3959)object, (class_2338)object2);
    }

    private static /* synthetic */ double lambda$wrap$1(class_243 class_2432, Object object) {
        return member_0446.lambda$getSamplePoints$2(class_2432, (class_243)object);
    }
}

