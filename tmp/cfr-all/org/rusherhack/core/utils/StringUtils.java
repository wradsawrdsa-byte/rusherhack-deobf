/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.utils;

import net.minecraft.class_151;
import org.rusherhack.core.utils.Timer;

public final class StringUtils {
    /*
     * Exception decompiling
     */
    public static String toTitleCase(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : ILOAD - null : trying to set 10 previously set to 4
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
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49 : IFLT - null : trying to set 4 previously set to 2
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
     * Enabled aggressive block sorting
     */
    public static int levenshteinDistance(String string, String object) {
        int n;
        int n2;
        int n3;
        Object object2;
        int[] nArray;
        char[] cArray;
        block7: {
            String string2 = string;
            int n4 = Timer.ƫ();
            String string3 = string2;
            cArray = String.toCharArray();
            Object object3 = object;
            char[] cArray2 = String.toCharArray();
            object = cArray2;
            nArray = new int[cArray2.length + (3 & 5)];
            object2 = object3;
            n2 = n3 = 2 & 5;
            while (n2 < ((Object)object).length + (3 & 5)) {
                int n5 = n3++;
                nArray[n5] = n5;
                n2 = n3;
                if (object2 == false) {
                    continue;
                }
                break block7;
            }
            n2 = 1;
        }
        int n6 = n3 = n2;
        block1: while (true) {
            Object object4 = cArray.length + (2 ^ 3);
            block2: while (n6 < object4) {
                int n7;
                int[] nArray2 = new int[((Object)object).length + (3 >> 1)];
                int[] nArray3 = nArray2;
                n = 3 & 5;
                nArray2[3 >> 2] = n3;
                if (object2 != false) return n;
                int n8 = n7 = n;
                while (n8 < ((Object)object).length + (5 >> 2)) {
                    int n9 = nArray[n7] + (5 >> 2);
                    int n10 = nArray3[n7 - (3 & 5)] + (4 ^ 5);
                    int n11 = nArray[n7 - (3 >> 1)];
                    n8 = cArray[n3 - (2 ^ 3)];
                    if (object2 != false) continue;
                    object4 = object[n7 - (3 >> 1)];
                    if (object2 != false) continue block2;
                    if (n8 != object4) {
                        ++n11;
                    }
                    nArray3[n7++] = Math.min(Math.min(n9, n10), n11);
                    n8 = n7;
                }
                nArray = nArray3;
                n6 = ++n3;
                continue block1;
            }
            break;
        }
        n = nArray[((Object)object).length];
        return n;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

