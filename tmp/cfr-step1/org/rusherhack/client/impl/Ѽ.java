/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.k_0;
import org.rusherhack.client.Ɋ;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.serialize.JsonSerializable;

public final class Ѽ
implements JsonSerializable {
    public Date Қ;
    public String ѕ;
    public static final SimpleDateFormat Ы = new SimpleDateFormat(BlockReference.$("#A3\nx..N&m:T$"));
    public String Ǉ;
    public boolean Ķ;
    public String П;

    @Override
    public boolean deserialize(Object object) {
        Ѽ ѽ = object2;
        Object object2 = object;
        Object object3 = object = ѽ;
        return Ѽ.ը((JsonElement)object2);
    }

    public Ѽ(String string, String object) {
        Date date;
        Object object2;
        String string2;
        String string3;
        Ѽ ѽ = object3;
        Object object3 = object;
        Object object4 = object = ѽ;
        object();
        int n = 2 & 5;
        ((Ѽ)object4).Ķ = n;
        ((Ѽ)object4).Ǉ = string3 = string;
        ((Ѽ)object4).П = string2 = string3;
        ((Ѽ)object).ѕ = object2 = object3;
        Object object5 = object;
        ((Ѽ)object5).Қ = date = new Date();
    }

    public Ѽ(JsonObject object) {
        Ѽ ѽ = ѽ2;
        Ѽ ѽ2 = object;
        Object object2 = object = ѽ;
        int n = 3 ^ 3;
        ((Ѽ)object).Ķ = n;
        Ѽ.ը((JsonElement)ѽ2);
    }

    /*
     * Exception decompiling
     */
    public boolean ը(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl101 : ICONST_1 - null : trying to set 0 previously set to 13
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

    public boolean Ȱ() {
        String string = this.ѕ;
        return String.startsWith(BlockReference.$("%12?1#<9T"));
    }

    public Ѽ(String string, String string2, String string3, Date object) {
        Object object2;
        String string4;
        String string5;
        String string6;
        Ѽ ѽ = object3;
        Object object3 = object;
        Object object4 = object = ѽ;
        Object object5 = object;
        object();
        int n = 3 & 4;
        ((Ѽ)object).Ķ = n;
        ((Ѽ)object5).П = string6 = string3;
        ((Ѽ)object5).Ǉ = string5 = string;
        ((Ѽ)object4).ѕ = string4 = string2;
        ((Ѽ)object4).Қ = object2 = object3;
    }

    public JsonElement Տ() {
        Ѽ ѽ = ѽ2;
        k_0.Ѐ();
        Ѽ ѽ2 = new JsonObject();
        Ѽ ѽ3 = ѽ2;
        Ѽ ѽ4 = ѽ3;
        String string = "6#C\"2\n";
        Ѽ ѽ5 = ѽ3;
        Ѽ ѽ6 = ѽ3;
        String string2 = ").9 =&;*";
        Ѽ ѽ7 = ѽ2;
        Ѽ ѽ8 = ѽ7;
        String string3 = ѽ.П;
        JsonObject.addProperty((String)BlockReference.$(";6"), (String)string3);
        String string4 = ѽ.Ǉ;
        JsonObject.addProperty((String)StringCapture.$((String)((Object)ѽ2)), (String)string4);
        String string5 = Ɋ.ѻ(ѽ.ѕ);
        JsonObject.addProperty((String)BlockReference.$(":<*=!.\"*"), (String)string5);
        Boolean bl = ѽ.Ķ;
        JsonObject.addProperty((String)StringCapture.$((String)((Object)ѽ7)), (Boolean)bl);
        String string6 = BlockReference.$("'$ %\n");
        String string7 = SimpleDateFormat.format(ѽ.Қ);
        JsonObject.addProperty((String)((String)((Object)Ы)), (String)string7);
        return string6;
    }

    @Override
    public Object serialize() {
        Ѽ ѽ = this;
        return Ѽ.Տ();
    }

    public String w() {
        String string = this.ѕ;
        String string2 = StringCapture.$("=*)=*<'; $*!u");
        return String.substring(String.length());
    }

    private static Exception a(Exception exception) {
        return exception;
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

