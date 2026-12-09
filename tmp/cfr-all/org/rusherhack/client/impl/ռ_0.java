/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.client.impl.Ā;
import org.rusherhack.client.impl.Ə;
import org.rusherhack.client.impl.ǻ_0;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ռ
 */
public final class ռ_0
extends Ə {
    public final /* synthetic */ Ā ĭ;
    private static final String ϴ;
    private static final Map h;

    @Override
    public boolean ǖ(String object) {
        ռ_0 ռ_02 = object2;
        Object object2 = object;
        object = ռ_02;
        Object object3 = object2;
        String string = String.toLowerCase();
        return String.startsWith("macro_");
    }

    public ռ_0(Ā object) {
        ռ_0 ռ_02 = object2;
        Object object2 = object;
        object = ռ_02;
        ((ռ_0)object).ĭ = object2;
        ((Ə)object)((Ā)object2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean ը(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl10 : INVOKESTATIC - null : trying to set 11 previously set to 3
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
    public void ͼ(IBindable iBindable, JsonObject jsonObject) {
        Setting[] settingArray = Ā.і();
        ռ_0 ռ_02 = jsonSerializable;
        if (!(iBindable instanceof ǻ_0)) {
            return;
        }
        JsonSerializable jsonSerializable = (ǻ_0)iBindable;
        JsonObject jsonObject2 = jsonObject;
        String string = ԡ.Ǥ("X9V*Z");
        JsonElement jsonElement = ǻ_0.Ō();
        JsonObject.add((String)((String)((Object)jsonSerializable)), (JsonElement)jsonElement);
    }

    @Override
    public boolean deserialize(Object object) {
        ռ_0 ռ_02 = object2;
        Object object2 = object;
        Object object3 = object = ռ_02;
        return ռ_0.ը((JsonElement)object2);
    }

    static {
        h = new HashMap(13);
    }

    private static class_151 a(class_151 class_1512) {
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

