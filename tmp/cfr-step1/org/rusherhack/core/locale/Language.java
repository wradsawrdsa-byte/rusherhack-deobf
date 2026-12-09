/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.locale;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.core.interfaces.INamed;

public final class Language
implements INamed {
    private final Locale Ź;
    private final HashMap<String, String> ѹ;
    private final String ʲ;
    private String ҥ;
    private static String Ѣ;

    @Override
    public String getName() {
        return this.ʲ;
    }

    public Language(String string, String string2, Locale object) {
        String string3;
        Language language = object2;
        Object object2 = object;
        Object object3 = object = language;
        object();
        Object object4 = object;
        ((Language)object).ѹ = new HashMap();
        ((Language)object).ʲ = string;
        ((Language)object3).ҥ = string3 = string2;
        ((Language)object3).Ź = object2;
        String string4 = Language.ǰ();
    }

    public String translate(String object) {
        Language language = object2;
        Object object2 = object;
        object = language;
        HashMap<String, String> hashMap = ((Language)object).ѹ;
        return (String)HashMap.get(object2);
    }

    public Map<String, String> getMap() {
        return this.ѹ;
    }

    /*
     * Exception decompiling
     */
    public boolean equals(Object var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl61 : ICONST_0 - null : trying to set 1 previously set to 2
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

    public Language(String string, String object) {
        Language language = object2;
        Object object2 = object;
        object = language;
        String string2 = string;
        ((Language)object)(string2, (String)object2, Locale.forLanguageTag(string2));
    }

    public void add(String string, String object) {
        Language language = object2;
        Object object2 = object;
        object = language;
        HashMap<String, String> hashMap = ((Language)object).ѹ;
        HashMap.put(string, object2);
    }

    public static Language getDefaultLanguage() {
        return new Language(Locale.getDefault());
    }

    @Override
    public String getDisplayName() {
        return this.ҥ;
    }

    public int hashCode() {
        String string = this.ʲ;
        int n = String.hashCode();
        return this.Ź ^ Locale.hashCode();
    }

    public Language(String string, Locale object) {
        Language language = object2;
        Object object2 = object;
        object = language;
        ((Language)object)(string, ((Locale)object2).getDisplayLanguage(), (Locale)object2);
    }

    public void setDisplayName(String object) {
        Object object2;
        Language language = object3;
        Object object3 = object;
        object = language;
        ((Language)object).ҥ = object2 = object3;
    }

    public Language(Locale object) {
        Language language = object2;
        Object object2 = object;
        object = language;
        ((Language)object)(((Locale)object2).toLanguageTag(), ((Locale)object2).getDisplayLanguage(), (Locale)object2);
    }

    public String translate(String string, String object) {
        Language language = object2;
        Object object2 = object;
        object = language;
        HashMap<String, String> hashMap = ((Language)object).ѹ;
        return (String)HashMap.getOrDefault(string, object2);
    }

    public Locale getLocale() {
        return this.Ź;
    }

    public static void Ҩ(String string) {
        Ѣ = string;
    }

    public static String ǰ() {
        return Ѣ;
    }

    static {
        if (Language.ǰ() == null) {
            Language.Ҩ("oCDAbc");
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

