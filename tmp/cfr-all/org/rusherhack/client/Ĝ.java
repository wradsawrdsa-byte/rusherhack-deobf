/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client;

import java.io.DataOutput;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.context.ContextAction;

public final class Ĝ
implements DataOutput {
    private int Ә;
    public static final Ĝ ԛ;
    private static final Map d;

    @Override
    public void writeBoolean(boolean bl) {
        Ĝ ĝ2;
        boolean bl2 = bl;
        Ĝ ĝ3 = ĝ2 = this;
        Ĝ.Ղ(5 >> 2);
    }

    @Override
    public void write(byte[] object) {
        Ĝ ĝ2 = object2;
        Object object2 = object;
        Object object3 = object = (Object)ĝ2;
        Object object4 = object2;
        Objects.requireNonNull(object4, WindowContentHandlerBase.$(""));
        Ĝ.Ղ(((Object)object4).length);
    }

    public void ʷ() {
        int n;
        this.Ә = n = 3 >> 2;
    }

    @Override
    public void writeByte(int n) {
        Ĝ ĝ2;
        int n2 = n;
        Ĝ ĝ3 = ĝ2 = this;
        Ĝ.Ղ(3 >> 1);
    }

    @Override
    public void writeDouble(double d2) {
        Ĝ ĝ2 = this;
        Ĝ.Ղ(8);
    }

    @Override
    public void writeFloat(float f) {
        Ĝ ĝ2;
        float f2 = f;
        Ĝ ĝ3 = ĝ2 = this;
        Ĝ.Ղ(4);
    }

    @Override
    public void writeShort(int n) {
        Ĝ ĝ2;
        int n2 = n;
        Ĝ ĝ3 = ĝ2 = this;
        Ĝ.Ղ(2);
    }

    @Override
    public void writeBytes(String object) {
        Ĝ ĝ2 = object2;
        Object object2 = object;
        object = ĝ2;
        Object object3 = Objects.requireNonNull(object2, WindowContentHandlerBase.$("\t"));
        Object object4 = object;
        Ĝ.Ղ(String.length());
    }

    @Override
    public void writeInt(int n) {
        Ĝ ĝ2;
        int n2 = n;
        Ĝ ĝ3 = ĝ2 = this;
        Ĝ.Ղ(4);
    }

    public int Җ() {
        return this.Ә;
    }

    @Override
    public void writeChars(String object) {
        Ĝ ĝ2 = object2;
        Object object2 = object;
        object = ĝ2;
        Object object3 = Objects.requireNonNull(object2, ContextAction.$(""));
        Object object4 = object;
        Ĝ.Ղ(Math.multiplyExact(String.length(), 2));
    }

    @Override
    public void writeChar(int n) {
        Ĝ ĝ2;
        int n2 = n;
        Ĝ ĝ3 = ĝ2 = this;
        Ĝ.Ղ(2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void writeUTF(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27 : ALOAD_1 - null : trying to set 3 previously set to 1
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

    @Override
    public void write(int n) {
        Ĝ ĝ2;
        int n2 = n;
        Ĝ ĝ3 = ĝ2 = this;
        Ĝ.Ղ(2 ^ 3);
    }

    private void Ղ(int n) {
        int n2;
        int n3 = n;
        Ĝ ĝ2 = this;
        ĝ2.Ә = n2 = Math.addExact(ĝ2.Ә, n3);
    }

    static {
        d = new HashMap(13);
        ԛ = new Ĝ();
    }

    @Override
    public void writeLong(long l) {
        Ĝ ĝ2 = this;
        Ĝ.Ղ(8);
    }

    @Override
    public void write(byte[] byArray, int n, int n2) {
        int n3 = n2;
        Ĝ ĝ2 = this;
        Objects.requireNonNull(byArray, ContextAction.$(""));
        int n4 = Objects.checkFromIndexSize(n, n3, byArray.length);
        Ĝ.Ղ(n3);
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

