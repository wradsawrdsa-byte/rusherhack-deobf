/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_151
 */
package org.rusherhack.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.URI;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;

public final class ͻ {
    private static final HashMap<String, String> ʅ;
    private static final Map d;

    private static /* synthetic */ void lambda$resolvePlayerName$0(String object) {
        String string = object;
        try {
            HttpResponse.BodyHandler<JsonObject> bodyHandler = WebUtils.ofJson(JsonObject.class);
            Object object2 = object = WebUtils.sendGetRequest(URI.create("https://sessionserver.mojang.com/session/minecraft/profile/" + string), bodyHandler);
            JsonObject jsonObject = (JsonObject)HttpResponse.body();
            JsonElement jsonElement = JsonObject.get((String)DrawMode.$("jfib"));
            String string2 = JsonElement.getAsString();
            HashMap<String, String> hashMap = ʅ;
            HashMap.put(string, string2);
            return;
        }
        catch (Exception exception) {
            HashMap<String, String> hashMap = ʅ;
            String string3 = string;
            HashMap.put(string3, string3);
            Logger logger = џ_0.Ԥ;
            Object[] objectArray = new Object[4 ^ 5];
            objectArray[5 >> 3] = exception;
            Object[] objectArray2 = objectArray;
            ILog.warn("Failed to resolve username for " + string, objectArray2);
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static String ձ(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23 : LDC - null : trying to set 2 previously set to 3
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

    static {
        d = new HashMap(13);
        ʅ = new HashMap();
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

    private static /* synthetic */ void lambda$wrap$0(String string) {
        ͻ.lambda$resolvePlayerName$0(string);
    }
}

