/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_2248
 *  net.minecraft.class_2960
 *  net.minecraft.class_6880$class_6883
 *  net.minecraft.class_7922
 *  net.minecraft.class_7923
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_6880;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import org.rusherhack.client.impl.ʀ;
import org.rusherhack.client.impl.ϊ;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.serialize.JsonSerializable;

public final class Ѡ
extends ʀ {
    @Override
    public JsonSerializable ƀ(JsonElement object) {
        Ѡ ѡ2 = ѡ3;
        Ѡ ѡ3 = object;
        Object object2 = object = ѡ2;
        return Ѡ.ņ((JsonElement)ѡ3);
    }

    /*
     * Exception decompiling
     */
    public boolean Ҁ(class_2248 var1) {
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

    public Ѡ(String string, File object) {
        Ѡ ѡ2 = object2;
        Object object2 = object;
        object = ѡ2;
        ((ʀ)object)(string, (File)object2);
    }

    public Ѡ(String string, String object) {
        Ѡ ѡ2 = object2;
        Object object2 = object;
        object = ѡ2;
        ((ʀ)object)(string, (String)object2);
    }

    private static /* synthetic */ boolean lambda$removeBlock$0(class_2248 object, ϊ ϊ2) {
        class_2248 class_22482 = object;
        object = ϊ2;
        ϊ2 = class_22482;
        return ((ϊ)object).ɚ.equals(ϊ2);
    }

    public boolean ɂ(class_2248 object) {
        Ѡ ѡ2 = ѡ3;
        Ѡ ѡ3 = object;
        Object object2 = object = ѡ2;
        List list = ʀ.ɖ();
        return List.removeIf(arg_0 -> Ѡ.lambda$wrap$0((class_2248)ѡ3, arg_0));
    }

    public ϊ ņ(JsonElement object) {
        Ѡ ѡ2 = ѡ3;
        Ѡ ѡ3 = object;
        object = ѡ2;
        String[] stringArray = ϊ.Ղ();
        Ѡ ѡ4 = ѡ3;
        ѡ3 = JsonElement.getAsJsonObject();
        Ѡ ѡ5 = ѡ4;
        class_7922 class_79222 = class_7923.field_41175;
        Ѡ ѡ6 = ѡ3;
        JsonElement jsonElement = JsonObject.get((String)DispatchException.$("\b*%"));
        Optional optional = class_7922.method_10223((class_2960)class_2960.method_12829((String)JsonElement.getAsString()));
        class_6880.class_6883 class_68832 = (class_6880.class_6883)Optional.get();
        ѡ3 = (class_2248)class_6880.class_6883.comp_349();
        return new ϊ((class_2248)ѡ3);
    }

    public void ȅ(class_2248 object) {
        Ѡ ѡ2 = ѡ3;
        Ѡ ѡ3 = object;
        Object object2 = object = ѡ2;
        boolean bl = Ѡ.ɂ((class_2248)ѡ3);
        Object object3 = object;
        ʀ.ɖ();
        List.add(new ϊ((class_2248)ѡ3));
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

    private static /* synthetic */ boolean lambda$wrap$0(class_2248 class_22482, Object object) {
        return Ѡ.lambda$removeBlock$0(class_22482, (ϊ)object);
    }
}

