/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.rusherhack.client.impl.µ;
import org.rusherhack.client.impl.á_0;
import org.rusherhack.client.impl.ļ_0;
import org.rusherhack.client.impl.ʀ;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.utils.StringUtils;

public final class Ƅ
extends ʀ {
    public final /* synthetic */ µ ȁ;
    private static final Map p = new HashMap(13);

    public void Ӡ(á_0 jsonSerializable) {
        Ƅ ƅ = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        JsonSerializable jsonSerializable3 = jsonSerializable = ƅ;
        List list = ʀ.ɖ();
        boolean bl = List.remove(jsonSerializable2);
        Int2ObjectMap<ļ_0> cfr_ignored_0 = µ.ǣ.ġ;
        Int2ObjectMap.clear();
    }

    @Override
    public void ý(JsonSerializable jsonSerializable) {
        Ƅ ƅ = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        JsonSerializable jsonSerializable3 = jsonSerializable = ƅ;
        Ƅ.Ӈ((á_0)jsonSerializable2);
    }

    public void č() {
        Ƅ ƅ = this;
        List list = ʀ.ɖ();
        List.clear();
        Int2ObjectMap<ļ_0> int2ObjectMap = µ.ǣ.ġ;
        Int2ObjectMap.clear();
    }

    @Override
    public JsonSerializable ƀ(JsonElement object) {
        Ƅ ƅ = ƅ2;
        Ƅ ƅ2 = object;
        Object object2 = object = ƅ;
        return Ƅ.չ((JsonElement)ƅ2);
    }

    public Ƅ(µ µ2, String object) {
        Ƅ ƅ = object2;
        Object object2 = object;
        object = ƅ;
        ((Ƅ)object).ȁ = µ2;
        ((ʀ)object)(StringUtils.$("$>#5#"), (String)object2);
    }

    /*
     * Exception decompiling
     */
    public á_0 չ(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl110 : ALOAD_0 - null : trying to set 29 previously set to 22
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

    public void Ӈ(á_0 jsonSerializable) {
        Ƅ ƅ = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = ƅ;
        super.ý(jsonSerializable2);
        Int2ObjectMap<ļ_0> int2ObjectMap = µ.ǣ.ġ;
        Int2ObjectMap.clear();
    }

    private static Exception b(Exception exception) {
        return exception;
    }

    private static String d(byte[] byArray) {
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

