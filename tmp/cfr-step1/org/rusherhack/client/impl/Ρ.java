/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  net.minecraft.class_10799
 *  net.minecraft.class_151
 *  net.minecraft.class_1713
 *  net.minecraft.class_1714
 *  net.minecraft.class_1735
 *  net.minecraft.class_1799
 *  net.minecraft.class_2371
 *  net.minecraft.class_2960
 *  net.minecraft.class_332
 *  net.minecraft.class_3545
 *  net.minecraft.class_465
 */
package org.rusherhack.client.impl;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_10799;
import net.minecraft.class_151;
import net.minecraft.class_1713;
import net.minecraft.class_1714;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3545;
import net.minecraft.class_465;
import org.rusherhack.core.event.subscribe.SubscriberBase;

public final class Ρ
extends class_465<class_1714> {
    private static final class_2960 Ŏ;
    private static final Map d;

    /*
     * Exception decompiling
     */
    public Ρ(class_3545<class_2371<class_1799>, class_1799> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl37 : ALOAD_1 - null : trying to set 7 previously set to 1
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

    public void method_2389(class_332 object, float f, int n, int n2) {
        Ρ ρ = ρ2;
        Ρ ρ2 = object;
        object = ρ;
        Ρ ρ3 = ρ2;
        Object object2 = object;
        int n3 = ((Ρ)((Object)object2)).field_2776;
        int n4 = (((Ρ)((Object)object2)).field_22790 - ((Ρ)((Object)object)).field_2779) / 2;
        Object object3 = object;
        int n5 = 256;
        int n6 = 256;
        int n7 = ((Ρ)((Object)object3)).field_2779;
        int n8 = ((Ρ)((Object)object3)).field_2792;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int n9 = n4;
        int n10 = n3;
        class_2960 class_29602 = Ŏ;
        class_332.method_25290((RenderPipeline)class_10799.field_56883, (class_2960)class_29602, (int)n10, (int)n9, (float)f3, (float)f2, (int)n8, (int)n7, (int)n6, (int)n5);
    }

    static {
        d = new HashMap(13);
        Ŏ = class_2960.method_60656((String)SubscriberBase.$("3-?<2:\";h/2!h+(&3).&\":h+5)!<.& 3)%$\"f7& "));
    }

    public void method_2383(class_1735 class_17352, int n, int n2, class_1713 object) {
        Ρ ρ = ρ2;
        Ρ ρ2 = object;
        object = ρ;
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

