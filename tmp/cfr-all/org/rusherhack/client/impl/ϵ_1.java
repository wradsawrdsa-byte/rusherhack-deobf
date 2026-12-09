/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_1299
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_1299;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.ž_0;
import org.rusherhack.client.impl.ʀ;
import org.rusherhack.core.serialize.JsonSerializable;

/*
 * Renamed from org.rusherhack.client.impl.ϵ
 */
public final class ϵ_1
extends ʀ {
    public ϵ_1(String string, String object) {
        ϵ_1 ϵ_12 = object2;
        Object object2 = object;
        object = ϵ_12;
        ((ʀ)object)(string, (String)object2);
    }

    private static /* synthetic */ boolean lambda$removeEntity$0(class_1299 object, ž_0 ž_02) {
        class_1299 class_12992 = object;
        object = ž_02;
        ž_02 = class_12992;
        return ((ž_0)object).ӎ.equals((Object)ž_02);
    }

    public void Ԉ(class_1299<?> class_12992) {
        class_1299<?> class_12993 = class_12994;
        class_1299<?> class_12994 = class_12992;
        class_1299<?> class_12995 = class_12992 = class_12993;
        boolean bl = ϵ_1.Ҭ(class_12994);
        class_1299<?> class_12996 = class_12992;
        ʀ.ɖ();
        List.add(new ž_0(class_12994));
    }

    public ϵ_1(String string, File object) {
        ϵ_1 ϵ_12 = object2;
        Object object2 = object;
        object = ϵ_12;
        ((ʀ)object)(string, (File)object2);
    }

    public ž_0 ͷ(JsonElement object) {
        ϵ_1 ϵ_12 = ϵ_13;
        ϵ_1 ϵ_13 = object;
        object = ϵ_12;
        ϵ_1 ϵ_14 = ϵ_13;
        JsonObject jsonObject = JsonElement.getAsJsonObject();
        JsonElement jsonElement = JsonObject.get((String)PlayerMessage.$("\r/(8<8$"));
        Optional optional = class_1299.method_5898((String)JsonElement.getAsString());
        ϵ_13 = (class_1299)Optional.get();
        return new ž_0((class_1299<?>)ϵ_13);
    }

    /*
     * Exception decompiling
     */
    public boolean ƿ(class_1299<?> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl9 : ALOAD_0 - null : trying to set 4 previously set to 2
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

    public boolean Ҭ(class_1299<?> class_12992) {
        class_1299<?> class_12993 = class_12994;
        class_1299<?> class_12994 = class_12992;
        class_1299<?> class_12995 = class_12992 = class_12993;
        List list = ʀ.ɖ();
        return List.removeIf(object -> ϵ_1.lambda$removeEntity$0(class_12994, (ž_0)object));
    }

    @Override
    public JsonSerializable ƀ(JsonElement object) {
        ϵ_1 ϵ_12 = ϵ_13;
        ϵ_1 ϵ_13 = object;
        Object object2 = object = ϵ_12;
        return ϵ_1.ͷ((JsonElement)ϵ_13);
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

