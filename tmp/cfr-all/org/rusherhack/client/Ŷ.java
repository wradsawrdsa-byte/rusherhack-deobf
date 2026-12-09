/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1282
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_151
 *  net.minecraft.class_169
 *  net.minecraft.class_173
 *  net.minecraft.class_176
 *  net.minecraft.class_1799
 *  net.minecraft.class_181
 *  net.minecraft.class_1887
 *  net.minecraft.class_1890
 *  net.minecraft.class_1893
 *  net.minecraft.class_243
 *  net.minecraft.class_47
 *  net.minecraft.class_5321
 *  net.minecraft.class_5819
 *  net.minecraft.class_638
 *  net.minecraft.class_6880
 *  net.minecraft.class_6880$class_6883
 *  net.minecraft.class_7225$class_7226
 *  net.minecraft.class_7871$class_7872
 *  net.minecraft.class_8567
 *  net.minecraft.class_8567$class_8568
 */
package org.rusherhack.client;

import java.util.Optional;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_169;
import net.minecraft.class_173;
import net.minecraft.class_176;
import net.minecraft.class_1799;
import net.minecraft.class_181;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_243;
import net.minecraft.class_47;
import net.minecraft.class_5321;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_7225;
import net.minecraft.class_7871;
import net.minecraft.class_8567;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.ц;

public final class Ŷ
implements Globals {
    private static class_7225.class_7226<class_1887> թ;

    public static class_47 c(int n, class_1297 class_12972, class_1282 class_12822) {
        class_47 class_472;
        class_1297 class_12973 = class_12972;
        int n2 = n;
        class_8567.class_8568 class_85682 = new class_8567.class_8568(null);
        class_1297 class_12974 = class_12973;
        class_8567.class_8568 class_85683 = class_8567.class_8568.method_51874((class_169)class_181.field_1226, (Object)class_12974);
        Integer n3 = n2;
        class_8567.class_8568 class_85684 = class_8567.class_8568.method_51874((class_169)class_181.field_51805, (Object)n3);
        class_169 class_1692 = class_181.field_24424;
        class_243 class_2432 = class_1297.method_73189();
        class_8567.class_8568 class_85685 = class_8567.class_8568.method_51874((class_169)((class_169)class_12973), (Object)class_2432);
        class_1282 class_12823 = class_12822;
        class_8567.class_8568 class_85686 = class_8567.class_8568.method_51874((class_169)class_181.field_1231, (Object)class_12823);
        class_169 class_1693 = class_181.field_1230;
        class_1297 class_12975 = class_1282.method_5529();
        class_8567.class_8568 class_85687 = class_8567.class_8568.method_51877((class_169)((class_169)class_12822), (Object)class_12975);
        class_169 class_1694 = class_181.field_1227;
        class_1297 class_12976 = class_1282.method_5526();
        class_8567.class_8568 class_85688 = class_8567.class_8568.method_51877((class_169)((class_169)class_12822), (Object)class_12976);
        class_12973 = class_8567.class_8568.method_51875((class_176)class_173.field_51801);
        class_47 class_473 = class_472;
        class_12973((class_8567)Globals.mc.field_1687.field_9229, (class_5819)Globals.mc.field_1687, (class_7871.class_7872)class_638.method_30349());
        return class_472;
    }

    public static int Ʈ(class_6880<class_1887> class_17992, class_1799 class_17993) {
        class_1799 class_17994 = class_17992;
        class_17992 = class_17993;
        class_17993 = class_17994;
        class_1799 class_17995 = class_17992;
        return class_1890.method_8225((class_6880)((class_6880)class_17993), (class_1799)class_17995);
    }

    /*
     * Exception decompiling
     */
    public static int Ё(class_5321<class_1887> var0, class_1309 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl42 : CHECKCAST - null : trying to set 1 previously set to 3
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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
    public static float F(class_1309 var0, class_1282 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl13 : INVOKESTATIC - null : trying to set 5 previously set to 2
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    public static float ҋ(class_1309 class_13092) {
        class_1309 class_13093 = class_13092;
        return (float)Ŷ.Ё((class_5321<class_1887>)class_1893.field_38223, class_13093) * 0.15f;
    }

    private static /* synthetic */ Integer lambda$getEnchantLevel$0(class_1799 class_17992, class_6880.class_6883 class_68832) {
        class_1799 class_17993 = class_17992;
        class_17992 = class_68832;
        class_6880.class_6883 class_68833 = class_68832 = class_17993;
        return Ŷ.Ʈ((class_6880<class_1887>)((class_6880)class_17992), (class_1799)class_68833);
    }

    /*
     * Exception decompiling
     */
    private static int Ӹ(class_6880<class_1887> var0, int var1, class_1282 var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl188 : ICONST_0 - null : trying to set 9 previously set to 10
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    public static boolean Լ(class_1309 class_13092) {
        int n = ц.Ĳ();
        class_1309 class_13093 = class_13092;
        if (Ŷ.Ё((class_5321<class_1887>)class_1893.field_9128, class_13093) > 0) {
            return (3 & 5) != 0;
        }
        return false;
    }

    public static int Đ(class_5321<class_1887> class_17992, class_1799 class_17993) {
        class_1799 class_17994 = class_17992;
        class_17992 = class_17993;
        class_17993 = class_17994;
        Optional<class_6880.class_6883<class_1887>> optional = Ŷ.ƽ((class_5321<class_1887>)((class_5321)class_17993));
        Optional<Integer> optional2 = Optional.map(object -> Ŷ.lambda$getEnchantLevel$0(class_17992, (class_6880.class_6883)object));
        Integer n = Optional.orElse(2 & 5);
        return Integer.intValue();
    }

    /*
     * Exception decompiling
     */
    public static float Ő(class_1799 var0, class_1309 var1, float var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl65 : ALOAD_0 - null : trying to set 19 previously set to 13
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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
    public static Optional<class_6880.class_6883<class_1887>> ƽ(class_5321<class_1887> var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl46 : ARETURN - null : trying to set 3 previously set to 6
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    public static boolean ε(class_1799 class_17992) {
        int n = ц.Ĳ();
        class_1799 class_17993 = class_17992;
        if (Ŷ.Đ((class_5321<class_1887>)class_1893.field_9104, class_17993) > 0) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    public static boolean Ȩ(class_1309 class_13092) {
        int n = ц.Վ();
        class_1309 class_13093 = class_13092;
        if (Ŷ.Ё((class_5321<class_1887>)class_1893.field_9105, class_13093) > 0) {
            return 3 >> 1;
        }
        return false;
    }

    private static /* synthetic */ Integer lambda$getEnchantLevel$1(class_1309 class_13092, class_6880.class_6883 class_68832) {
        class_1309 class_13093 = class_13092;
        class_13092 = class_68832;
        class_6880.class_6883 class_68833 = class_68832 = class_13093;
        return class_1890.method_8203((class_6880)((class_6880)class_13092), (class_1309)((class_1309)class_68833));
    }

    /*
     * Exception decompiling
     */
    public static class_7225.class_7226<class_1887> ս() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl20 : GETSTATIC - null : trying to set 0 previously set to 1
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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

    public static boolean ο(class_1799 class_17992) {
        int n = ц.Վ();
        class_1799 class_17993 = class_17992;
        if (Ŷ.Đ((class_5321<class_1887>)class_1893.field_9113, class_17993) > 0) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static /* synthetic */ Integer lambda$wrap$0(class_1309 class_13092, Object object) {
        return Ŷ.lambda$getEnchantLevel$1(class_13092, (class_6880.class_6883)object);
    }
}

