/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.utils;

import java.net.http.HttpRequest;
import java.util.LinkedHashMap;
import net.minecraft.class_151;

public final class WebUtils$FormBuilder {
    private final LinkedHashMap<String, String> Ƚ;

    public WebUtils$FormBuilder add(String string, String object) {
        WebUtils$FormBuilder webUtils$FormBuilder = object2;
        Object object2 = object;
        Object object3 = object = webUtils$FormBuilder;
        Object object4 = object3;
        LinkedHashMap<String, String> linkedHashMap = ((WebUtils$FormBuilder)object3).Ƚ;
        LinkedHashMap.put(string, object2);
        return linkedHashMap;
    }

    public static WebUtils$FormBuilder create() {
        return new WebUtils$FormBuilder();
    }

    public HttpRequest.BodyPublisher buildPublisher() {
        WebUtils$FormBuilder webUtils$FormBuilder = this;
        return HttpRequest.BodyPublishers.ofString(WebUtils$FormBuilder.build());
    }

    private WebUtils$FormBuilder() {
        WebUtils$FormBuilder webUtils$FormBuilder = this;
        webUtils$FormBuilder.Ƚ = new LinkedHashMap();
    }

    /*
     * Exception decompiling
     */
    public String build() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl16 : INVOKESTATIC - null : trying to set 12 previously set to 3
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

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

