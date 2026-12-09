/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.û_0;
import org.rusherhack.client.impl.ʀ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.serialize.JsonSerializable;

public final class Ӛ
extends ʀ {
    private static final Map p = new HashMap(13);

    /*
     * Exception decompiling
     */
    public Waypoint Ͻ(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl107 : NEW - null : trying to set 18 previously set to 17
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

    public void ͷ(Waypoint jsonSerializable) {
        Ӛ ӛ = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = ӛ;
        super.ý(jsonSerializable2);
        џ_0 џ_02 = џ_0.π;
        û_0 û_02 = џ_0.ʬ();
        û_0.saveConfig((Configuration)((Object)jsonSerializable));
    }

    @Override
    public void ý(JsonSerializable jsonSerializable) {
        Ӛ ӛ = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        JsonSerializable jsonSerializable3 = jsonSerializable = ӛ;
        Ӛ.ͷ((Waypoint)jsonSerializable2);
    }

    @Override
    public JsonSerializable ƀ(JsonElement object) {
        Ӛ ӛ = ӛ2;
        Ӛ ӛ2 = object;
        Object object2 = object = ӛ;
        return Ӛ.Ͻ((JsonElement)ӛ2);
    }

    public Ӛ() {
        super(WindowViewHandlerBase.$("xipm"));
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

