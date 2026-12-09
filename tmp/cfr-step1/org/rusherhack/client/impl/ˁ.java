/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_151
 *  net.minecraft.class_304
 *  net.minecraft.class_634
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_304;
import net.minecraft.class_634;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.Ţ;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.client.impl.ƌ_0;
import org.rusherhack.client.impl.ͼ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.utils.Timer;

public final class ˁ
extends Enum<ˁ> {
    public static final /* enum */ ˁ JUMP;
    public final Runnable action;
    public static final /* enum */ ˁ SWING;
    public static final /* enum */ ˁ BARITONE;
    public static final /* enum */ ˁ ROTATE;
    public static final /* enum */ ˁ STATS;
    private static final /* synthetic */ ˁ[] ȋ;
    public static final /* enum */ ˁ SNEAK;
    public static final /* enum */ ˁ MOVE;
    private static final Map d;

    private static ˁ[] Ӣ() {
        ˁ[] ˁArray = new ˁ[7];
        ˁArray[3 & 4] = JUMP;
        ˁArray[4 ^ 5] = SWING;
        ˁArray[2] = ROTATE;
        ˁArray[3] = SNEAK;
        ˁArray[4] = MOVE;
        ˁArray[5] = STATS;
        ˁArray[6] = BARITONE;
        return ˁArray;
    }

    static {
        d = new HashMap(13);
        JUMP = new ˁ(() -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : RETURN - null : trying to set 1 previously set to 2
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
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
        });
        SWING = new ˁ(() -> {
            class_746 class_7462 = Globals.mc.field_1724;
            class_746.method_6104((class_1268)class_1268.field_5808);
        });
        ROTATE = new ˁ(() -> {
            class_746 class_7462 = Globals.mc.field_1724;
            class_746 class_7463 = Globals.mc.field_1724;
            float f = class_746.method_36454();
            class_746.method_36456((float)(-180 + (float)(new Random() + Random.nextInt(360))));
        });
        SNEAK = new ˁ(() -> {
            int n = ͼ.ǘ();
            class_304 class_3042 = Globals.mc.field_1690.field_1832;
            class_304 class_3043 = Globals.mc.field_1690.field_1832;
            class_304.method_23481((!class_304.method_1434() ? 4 ^ 5 : 0) != 0);
        });
        MOVE = new ˁ(() -> {
            List<class_304> list = ƌ_0.Ȕ;
            Random random = new Random();
            List<class_304> list2 = ƌ_0.Ȕ;
            class_304 class_3042 = (class_304)List.get(Random.nextInt(List.size()));
            class_304.method_23481((4 ^ 5) != 0);
            Timer timer = ƌ_0.դ;
            Timer.reset();
        });
        STATS = new ˁ(() -> {
            class_634 class_6342 = Globals.mc.field_1724.field_3944;
            class_634.method_45730((String)ż_0.ġ("t!f!t"));
        });
        BARITONE = new ˁ(() -> {
            block0: {
                if (!џ_0.Ƴ) break block0;
                Ţ.Ȧ();
            }
        });
        ȋ = ˁ.Ӣ();
    }

    public static ˁ[] values() {
        return (ˁ[])ȋ.clone();
    }

    public static ˁ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ˁ.class, string2);
    }

    private ˁ(Runnable object) {
        ˁ ˁ2 = object2;
        Object object2 = object;
        object = ˁ2;
        ((ˁ)((Object)object)).action = object2;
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

