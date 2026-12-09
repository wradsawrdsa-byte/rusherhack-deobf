/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.feature.window;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.core.interfaces.IPinnable;

public abstract class PinnableWindow
extends Window
implements IPinnable {
    private boolean ҍ;
    private static final Map l = new HashMap(13);

    public PinnableWindow(String object, double d2, double d3) {
        PinnableWindow pinnableWindow = object2;
        Object object2 = object;
        object = pinnableWindow;
        ((Window)object)((String)object2, d2, d3);
        int n = 3 ^ 3;
        ((PinnableWindow)object).ҍ = n;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean deserialize(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49 : ICONST_1 - null : trying to set 2 previously set to 4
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
    public void setPinned(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        PinnableWindow pinnableWindow = this;
        pinnableWindow.ҍ = bl2 = bl3;
    }

    @Override
    public boolean isPinned() {
        return this.ҍ;
    }

    public PinnableWindow(String object, double d2, double d3, double d4, double d5) {
        PinnableWindow pinnableWindow = object2;
        Object object2 = object;
        object = pinnableWindow;
        ((Window)object)((String)object2, d2, d3, d4, d5);
        int n = 5 >> 3;
        ((PinnableWindow)object).ҍ = n;
    }

    @Override
    public JsonElement serialize() {
        JsonElement jsonElement = super.serialize();
        JsonObject jsonObject = JsonElement.getAsJsonObject();
        JsonObject jsonObject2 = jsonObject;
        Boolean bl = this.ҍ;
        JsonObject.addProperty((String)ԡ.Ǥ("(\\6[=Q"), (Boolean)bl);
        return jsonObject;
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

