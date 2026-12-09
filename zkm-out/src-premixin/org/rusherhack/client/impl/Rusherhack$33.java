/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.IdentifierException
 *  net.minecraft.client.player.LocalPlayer
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.impl.method_0170;

public final class Rusherhack$33 {
    private long Module_14C56F;
    private int C_0167;
    private float member_00FC;
    private int C_04D1;
    private int C_0439;
    private float member_019B;
    private boolean C_03BB;
    public final /* synthetic */ method_0170 field_012E;
    private static final Map d = new HashMap(13);

    /*
     * Exception decompiling
     */
    public void method_01E2(LocalPlayer var1) {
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

    public Rusherhack$33(method_0170 object) {
        long l;
        float f;
        float f2;
        int n;
        int n2;
        int n3;
        Rusherhack$33 local_03D40032 = object2;
        Object object2 = object;
        Object object3 = object = local_03D40032;
        Object object4 = object;
        Object object5 = object;
        ((Rusherhack$33)object).field_012E = object2;
        object();
        int n4 = 3 >> 2;
        ((Rusherhack$33)object5).C_03BB = n4;
        ((Rusherhack$33)object5).C_0439 = n3 = 5 >> 3;
        ((Rusherhack$33)object4).C_0167 = n2 = n3;
        ((Rusherhack$33)object4).C_04D1 = n = 2 & 5;
        ((Rusherhack$33)object3).member_00FC = f2 = 0.0f;
        ((Rusherhack$33)object3).member_019B = f = 0.0f;
        ((Rusherhack$33)object3).Module_14C56F = l = System.currentTimeMillis();
    }

    public void C_043C(boolean bl) {
        long l;
        float f;
        float f2;
        int n;
        int n2;
        int n3;
        Rusherhack$33 local_03D40032;
        boolean bl2 = bl;
        Rusherhack$33 local_03D40033 = local_03D40032 = this;
        Rusherhack$33 local_03D40034 = local_03D40032;
        int n4 = 5 >> 3;
        local_03D40034.C_03BB = n4;
        local_03D40033.C_04D1 = n3 = 3 & 4;
        local_03D40034.C_0167 = n2 = n3;
        local_03D40033.C_0439 = n = n3;
        Rusherhack$33 local_03D40035 = local_03D40032;
        local_03D40035.member_019B = f2 = 0.0f;
        local_03D40035.member_00FC = f = 0.0f;
        local_03D40032.Module_14C56F = l = System.currentTimeMillis();
    }

    public float CommandImpl12() {
        return this.member_00FC;
    }

    private static IdentifierException keyCodec(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String keyCodec(byte[] byArray) {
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

