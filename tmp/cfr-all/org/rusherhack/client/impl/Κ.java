/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_419
 *  net.minecraft.class_437
 *  net.minecraft.class_5244
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;
import net.minecraft.class_2561;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_5244;
import org.rusherhack.client.impl.Á;

public final class Κ
extends class_419 {
    private boolean ø;
    private final Future<Boolean> τ;
    private static final Map d = new HashMap(13);

    /*
     * Exception decompiling
     */
    public void method_25393() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl47 : ASTORE - null : trying to set 2 previously set to 5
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

    public Future<Boolean> ȩ() {
        return this.τ;
    }

    public boolean Ҹ() {
        return this.ø;
    }

    public Κ(class_437 class_4372, Future<Boolean> object) {
        Κ κ = object2;
        Object object2 = object;
        Object object3 = object = κ;
        super(class_4372, class_5244.field_26625, (class_2561)class_2561.method_43470((String)Á.Ӿ("\f5\"4?\"%/6$<w24$.8)w!6.;\"3kw&#32*'3>)0g#(w&\"38*63>$6+;>w52j62#/2)#.4&#\"w>82y")));
        int n = 2 & 5;
        ((Κ)((Object)object3)).ø = n;
        ((Κ)((Object)object3)).τ = object2;
    }

    private static InterruptedException a(InterruptedException interruptedException) {
        return interruptedException;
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

