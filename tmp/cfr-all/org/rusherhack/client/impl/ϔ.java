/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_746;
import org.rusherhack.client.impl.Ű;

public final class ϔ {
    private long ɐ;
    private int Ŧ;
    private float ü;
    private int ӑ;
    private int й;
    private float ƛ;
    private boolean λ;
    public final /* synthetic */ Ű Į;
    private static final Map d = new HashMap(13);

    /*
     * Exception decompiling
     */
    public void Ǣ(class_746 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl984 : ALOAD - null : trying to set 52 previously set to 53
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

    public ϔ(Ű object) {
        long l;
        float f;
        float f2;
        int n;
        int n2;
        int n3;
        ϔ ϔ2 = object2;
        Object object2 = object;
        Object object3 = object = ϔ2;
        Object object4 = object;
        Object object5 = object;
        ((ϔ)object).Į = object2;
        object();
        int n4 = 3 >> 2;
        ((ϔ)object5).λ = n4;
        ((ϔ)object5).й = n3 = 5 >> 3;
        ((ϔ)object4).Ŧ = n2 = n3;
        ((ϔ)object4).ӑ = n = 2 & 5;
        ((ϔ)object3).ü = f2 = 0.0f;
        ((ϔ)object3).ƛ = f = 0.0f;
        ((ϔ)object3).ɐ = l = System.currentTimeMillis();
    }

    public void М(boolean bl) {
        long l;
        float f;
        float f2;
        int n;
        int n2;
        int n3;
        ϔ ϔ2;
        boolean bl2 = bl;
        ϔ ϔ3 = ϔ2 = this;
        ϔ ϔ4 = ϔ2;
        int n4 = 5 >> 3;
        ϔ4.λ = n4;
        ϔ3.ӑ = n3 = 3 & 4;
        ϔ4.Ŧ = n2 = n3;
        ϔ3.й = n = n3;
        ϔ ϔ5 = ϔ2;
        ϔ5.ƛ = f2 = 0.0f;
        ϔ5.ü = f = 0.0f;
        ϔ2.ɐ = l = System.currentTimeMillis();
    }

    public float ŷ() {
        return this.ü;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

