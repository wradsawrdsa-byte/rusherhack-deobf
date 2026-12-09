/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1937
 *  net.minecraft.class_243
 *  net.minecraft.class_5321
 */
package org.rusherhack.client.impl;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_5321;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.Ͱ;
import org.rusherhack.client.impl.Έ;
import org.rusherhack.core.serialize.TextSerializable;

public final class ւ
extends Record
implements TextSerializable {
    public final class_243 ѷ;
    public final class_5321<class_1937> B;
    private static final Map d = new HashMap(13);

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ւ.class, "B;ѷ", "B", "ѷ"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ւ.class, "B;ѷ", "B", "ѷ"}, this);
    }

    public ւ(class_5321<class_1937> class_53212, class_243 object) {
        ւ ւ2 = ւ3;
        ւ ւ3 = object;
        Object object2 = object = ւ2;
        object2.B = class_53212;
        object2.ѷ = ւ3;
    }

    public class_5321<class_1937> İ() {
        return this.B;
    }

    @Override
    public boolean deserialize(Object object) {
        ւ ւ2 = object2;
        Object object2 = object;
        Object object3 = object = ւ2;
        return ւ.ö((String)object2);
    }

    public String ԡ() {
        String string = Ͱ.Շ();
        ւ ւ2 = string2;
        String string2 = ւ2.B.equals((Object)class_1937.field_25181) ? Έ.p("'$&") : (ւ2.B.equals((Object)class_1937.field_25180) ? PlayerInput.$("XUO") : Έ.p("-<'85%0&&"));
        String string3 = PlayerInput.$("PNOPN");
        Object[] objectArray = new Object[4];
        objectArray[3 & 4] = string2;
        Object[] objectArray2 = objectArray;
        (3 & 5)[ւ2.ѷ] = class_243.method_10216();
        Object[] objectArray3 = objectArray;
        2[ւ2.ѷ] = class_243.method_10214();
        3[ւ2.ѷ] = class_243.method_10215();
        Object[] objectArray4 = objectArray;
        return String.format((String)objectArray, objectArray4);
    }

    public boolean ö(String object) {
        ւ ւ2 = object2;
        Object object2 = object;
        object = ւ2;
        return (2 & 5) != 0;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean equals(Object var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl80 : ICONST_0 - null : trying to set 0 previously set to 1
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

    public class_243 ҫ() {
        return this.ѷ;
    }

    @Override
    public Object serialize() {
        ւ ւ2 = this;
        return ւ.ԡ();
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

