/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2350
 *  net.minecraft.class_243
 */
package org.rusherhack.client.impl.render;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.class_151;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import org.rusherhack.client.impl.render.ԡ;

public final class ɼ {
    private final class_243 ƀ;
    private final class_2350 ϳ;
    private final class_243 ѥ;
    private final class_243 Ѷ;
    private final class_243 Ő;
    private static final DecimalFormat ӏ;
    private static final Map d;

    public class_243[] ȡ() {
        class_243[] class_243Array = new class_243[4];
        class_243Array[3 >> 2] = this.ѥ;
        class_243Array[2 ^ 3] = this.Ѷ;
        class_243Array[2] = this.ƀ;
        class_243Array[3] = this.Ő;
        return class_243Array;
    }

    public class_243 U() {
        return this.Ѷ;
    }

    /*
     * Exception decompiling
     */
    private boolean ȱ(class_243 var1, class_243 var2, class_243 var3, class_243 var4, class_243 var5, class_243 var6, class_243 var7, class_243 var8) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl69 : ICONST_0 - null : trying to set 3 previously set to 4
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

    public String toString() {
        String string = super.toString();
        class_243 class_2432 = this.ѥ;
        String string2 = class_243.toString();
        class_243 class_2433 = this.Ѷ;
        String string3 = class_243.toString();
        class_243 class_2434 = this.ƀ;
        String string4 = class_243.toString();
        class_243 class_2435 = this.Ő;
        return class_243.toString() + "{topLeft=" + (String)class_2435 + ", topRight=" + string4 + ", bottomLeft=" + (String)class_2434 + ", bottomRight=" + string3 + "}";
    }

    public class_243 Ȟ() {
        return this.ƀ;
    }

    public ɼ(class_243 class_2432, class_243 class_2433, class_243 class_2434, class_243 class_2435, class_2350 object) {
        ɼ ɼ2 = ɼ3;
        ɼ ɼ3 = object;
        Object object2 = object = ɼ2;
        Object object3 = object;
        object.ѥ = class_2432;
        object3.Ѷ = class_2433;
        object3.Ő = class_2434;
        object2.ƀ = class_2435;
        object2.ϳ = ɼ3;
    }

    public class_2350 ԛ() {
        return this.ϳ;
    }

    static {
        d = new HashMap(13);
        ӏ = new DecimalFormat();
    }

    public int hashCode() {
        String[] stringArray = ԡ.ì();
        Object[] objectArray = new Object[4];
        objectArray[2 & 5] = this.ѥ;
        objectArray[5 >> 2] = this.Ѷ;
        objectArray[2] = this.ƀ;
        objectArray[3] = this.Ő;
        return Objects.hash(objectArray);
    }

    public class_243 ւ() {
        return this.Ő;
    }

    /*
     * Exception decompiling
     */
    private boolean Ʉ(ɼ var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl239 : ICONST_1 - null : trying to set 3 previously set to 4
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

    public class_243 Ђ() {
        return this.ѥ;
    }

    public boolean equals(Object object) {
        String[] stringArray = ԡ.ì();
        object = object2;
        if (object == (object2 = object)) {
            return 3 >> 1;
        }
        if (object2 == null || object.getClass() != object2.getClass()) {
            return false;
        }
        Object object2 = (ɼ)object2;
        Object object3 = object;
        return ɼ.Ʉ((ɼ)object2);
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

