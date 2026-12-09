/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  org.rusherhack.client.api.config.Configuration
 *  org.rusherhack.core.serialize.ISerializable
 */
package org.rusherhack.client.api.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.core.serialize.ISerializable;

public class JsonConfiguration
extends Configuration {
    public static final Gson GSON;
    private static int Ȃ;
    private static final Map j;

    public static JsonConfiguration createConfiguration(String string, String string2) {
        File file;
        JsonConfiguration jsonConfiguration;
        String string3 = string;
        string = string2;
        string2 = string3;
        JsonConfiguration jsonConfiguration2 = jsonConfiguration;
        JsonConfiguration jsonConfiguration3 = jsonConfiguration;
        ((File)((Object)Path.resolve(string2)))(Path.toFile(), string + ".json");
        file = new JsonConfiguration((String)((Object)file), (File)((Object)Configuration.CONFIG_DIRECTORY));
        return string2 + "/" + string;
    }

    public JsonConfiguration(String string, File object) {
        JsonConfiguration jsonConfiguration = object2;
        Object object2 = object;
        object = jsonConfiguration;
        super(string, (File)object2);
    }

    public JsonConfiguration(File object) {
        JsonConfiguration jsonConfiguration = object2;
        Object object2 = object;
        object = jsonConfiguration;
        super((File)object2);
    }

    public static JsonConfiguration createConfiguration(String string) {
        File file;
        JsonConfiguration jsonConfiguration;
        JsonConfiguration jsonConfiguration2 = jsonConfiguration;
        ((File)((Object)Configuration.CONFIG_DIRECTORY))(Path.toFile(), string + ".json");
        ((JsonConfiguration)((Object)string))((String)((Object)file), file);
        return jsonConfiguration;
    }

    /*
     * Exception decompiling
     */
    public void read(ISerializable<?> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl76 : ALOAD - null : trying to set 0 previously set to 1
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
        j = new HashMap(13);
        JsonConfiguration.ɔ(0);
        GsonBuilder gsonBuilder = new GsonBuilder();
        GsonBuilder gsonBuilder2 = GsonBuilder.setPrettyPrinting();
        GsonBuilder gsonBuilder3 = GsonBuilder.serializeNulls();
        GSON = GsonBuilder.create();
    }

    /*
     * Exception decompiling
     */
    public void write(ISerializable<?> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: non catch before exception catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2354)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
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

    public static void ɔ(int n) {
        Ȃ = n;
    }

    public static int ѳ() {
        return Ȃ;
    }

    public static int ɺ() {
        int n = JsonConfiguration.ѳ();
        if (n == 0) {
            return 123;
        }
        return 0;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

