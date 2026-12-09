/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.impl;

import java.text.SimpleDateFormat;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.RichTextView;
import org.rusherhack.client.impl.ϓ;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.utils.MathUtils;

public final class Ө
extends RichTextView {
    public final /* synthetic */ ϓ ӿ;
    private static final SimpleDateFormat M = new SimpleDateFormat(MathUtils.$("Tn&KqoU2uOu"));

    @Override
    public void add(String string, int n) {
        Ө ө;
        int n2 = n;
        Ө ө2 = ө = this;
        int n3 = n2;
        Ө.add((class_2561)class_2561.method_43470((String)string), n3);
    }

    public Ө(ϓ ϓ2, String string, Window iScrollable) {
        Ө ө = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = ө;
        ((Ө)iScrollable).ӿ = ϓ2;
        super(string, (Window)iScrollable2);
    }

    public Ө(ϓ ϓ2, Window iScrollable) {
        Ө ө = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = ө;
        ((Ө)iScrollable).ӿ = ϓ2;
        super((Window)iScrollable2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void add(class_2561 var1, int var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl61 : ALOAD_1 - null : trying to set 4 previously set to 6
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

    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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

