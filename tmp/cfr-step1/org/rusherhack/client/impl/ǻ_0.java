/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.client.impl.Ω;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ǻ
 */
public final class ǻ_0
implements JsonSerializable,
IBindable,
INamed {
    private final List<String> Ā;
    private String ʍ;
    private static final Map d = new HashMap(13);

    public ǻ_0() {
        String string;
        this.ʍ = string = "unnamed";
        ǻ_0 ǻ_02 = this;
        this.Ā = new ArrayList<String>();
    }

    @Override
    public boolean deserialize(Object object) {
        ǻ_0 ǻ_02 = object2;
        Object object2 = object;
        Object object3 = object = ǻ_02;
        return ǻ_0.ĺ((JsonElement)object2);
    }

    @Override
    public String getBindReference() {
        return "macro_" + this.ʍ;
    }

    /*
     * Exception decompiling
     */
    public boolean ĺ(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl92 : ICONST_1 - null : trying to set 6 previously set to 9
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

    public List<String> ҿ() {
        return this.Ā;
    }

    public int hashCode() {
        String string = this.ʍ;
        return String.hashCode();
    }

    @Override
    public Object serialize() {
        ǻ_0 ǻ_02 = this;
        return ǻ_0.Ō();
    }

    @Override
    public String getName() {
        return this.ʍ;
    }

    public boolean equals(Object object) {
        Setting[] settingArray = Ω.ռ();
        ǻ_0 ǻ_02 = object2;
        Object object2 = object;
        object = ǻ_02;
        if (object2 instanceof ǻ_0) {
            String string = ((ǻ_0)object2).ʍ;
            return String.equals(((ǻ_0)object).ʍ);
        }
        return false;
    }

    public JsonElement Ō() {
        JsonObject jsonObject;
        ǻ_0 ǻ_02 = ǻ_03;
        JsonObject jsonObject2 = jsonObject = new JsonObject();
        String string = ǻ_02.ʍ;
        JsonObject.addProperty((String)ԡ.Ǥ("6T5P"), (String)string);
        Setting[] settingArray = Ω.ռ();
        ǻ_0 ǻ_03 = new JsonArray();
        List<String> list = ǻ_02.Ā;
        List.forEach(arg_0 -> ((JsonArray)ǻ_03).add(arg_0));
        List<String> list2 = list;
        JsonObject jsonObject3 = jsonObject;
        JsonObject jsonObject4 = jsonObject3;
        ǻ_0 ǻ_04 = ǻ_03;
        JsonObject.add((String)ItemUtils.$("U[WR"), (JsonElement)((JsonElement)ǻ_04));
        if (list2 == null) {
            Setting.Ǭ(true);
        }
        return jsonObject3;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void onKeybindEvent() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl8 : ALOAD_0 - null : trying to set 7 previously set to 1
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

    public void б(String object) {
        Object object2;
        ǻ_0 ǻ_02 = object3;
        Object object3 = object;
        object = ǻ_02;
        ((ǻ_0)object).ʍ = object2 = object3;
    }

    private /* synthetic */ void lambda$deserialize$0(JsonElement object) {
        ǻ_0 ǻ_02 = ǻ_03;
        ǻ_0 ǻ_03 = object;
        object = ǻ_02;
        List<String> list = ((ǻ_0)object).Ā;
        ǻ_0 ǻ_04 = ǻ_03;
        List.add(JsonElement.getAsString());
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

