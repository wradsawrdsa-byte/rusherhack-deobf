/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.utils.objects;

import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;

public final class Dimension
extends Enum<Dimension> {
    public static final /* enum */ Dimension NETHER;
    public static final /* enum */ Dimension OVERWORLD;
    private final String ӳ;
    public static final /* enum */ Dimension END;
    private static final /* synthetic */ Dimension[] ĸ;

    private Dimension(String object) {
        Dimension dimension = object2;
        Object object2 = object;
        object = dimension;
        ((Dimension)((Object)object)).ӳ = object2;
    }

    public boolean isEnd() {
        if (this == END) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    public boolean isOverworld() {
        if (this == OVERWORLD) {
            return 5 >> 2;
        }
        return false;
    }

    public static Dimension valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Dimension.class, string2);
    }

    public boolean isLoaded() {
        Dimension dimension = this;
        return Dimension.equals((Object)Dimension.getLoaded());
    }

    static {
        OVERWORLD = new Dimension(PlayerReference.$("2J)"));
        NETHER = new Dimension(PlayerReference.$(">F$"));
        END = new Dimension(PlayerReference.$("2J#"));
        ĸ = Dimension.Ȉ();
    }

    public static Dimension[] values() {
        return (Dimension[])ĸ.clone();
    }

    public String getDisplayName() {
        return this.ӳ;
    }

    /*
     * Exception decompiling
     */
    public static Dimension getLoaded() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl43 : IFEQ - null : trying to set 3 previously set to 4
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

    private static Dimension[] Ȉ() {
        Dimension[] dimensionArray = new Dimension[3];
        dimensionArray[3 >> 2] = OVERWORLD;
        dimensionArray[3 >> 1] = NETHER;
        dimensionArray[2] = END;
        return dimensionArray;
    }

    public boolean isNether() {
        if (this == NETHER) {
            return 3 >> 1;
        }
        return false;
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

