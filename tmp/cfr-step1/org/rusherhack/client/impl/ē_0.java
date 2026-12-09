/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11909
 *  net.minecraft.class_151
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_437
 */
package org.rusherhack.client.impl;

import net.minecraft.class_11909;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.Ѩ;
import org.rusherhack.client.impl.Ҡ;
import org.rusherhack.client.impl.Ӳ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;

/*
 * Renamed from org.rusherhack.client.impl.ē
 */
public abstract class ē_0
extends class_437
implements Globals,
INamed,
IReferenceable {
    private class_437 Ȑ;
    private IGraphic ķ;
    private final String ē;
    private String ǎ;
    private static int ҙ;

    /*
     * Exception decompiling
     */
    public void ȉ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49 : RETURN - null : trying to set 4 previously set to 14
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

    public void method_25426() {
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        Ѩ ѩ = Ҡ.b();
        Ӳ.ӣ(3 >> 1);
        super.method_25426();
    }

    @Override
    public String getName() {
        return this.ē;
    }

    public void ȓ(class_332 class_3322, int n, int n2, float f) {
        float f2 = f;
        ē_0 ē_02 = this;
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        Ѩ ѩ = Ҡ.b();
        double d2 = n2;
        double d3 = n;
        Ӳ.render(new RenderContext(class_3322, f2), d3, d2);
    }

    public void Ŝ(String object) {
        Object object2;
        ē_0 ē_02 = object3;
        Object object3 = object;
        object = ē_02;
        ((ē_0)object).ǎ = object2 = object3;
    }

    public void R(IGraphic object) {
        Object object2;
        ē_0 ē_02 = object3;
        Object object3 = object;
        object = ē_02;
        ((ē_0)object).ķ = object2 = object3;
    }

    public ē_0(String object, IGraphic iGraphic) {
        Object object2;
        Object object3;
        ē_0 ē_02 = object4;
        Object object4 = object;
        object = ē_02;
        Object v1 = null;
        Object object5 = object;
        Object object6 = object;
        Object object7 = object4;
        object((class_2561)class_2561.method_43470((String)object7));
        String string = PlayerInput.$("b");
        ((ē_0)((Object)String.replace((CharSequence)((CharSequence)Scrollbar.$((String)"")), (CharSequence)((CharSequence)string)))).ē = String.toLowerCase();
        ((ē_0)object6).ǎ = object3 = object7;
        ((ē_0)object6).ķ = object2 = object4;
        IGraphic iGraphic2 = iGraphic;
        ((ē_0)object).Ȑ = iGraphic2;
    }

    @Override
    public String getDisplayName() {
        return this.ǎ;
    }

    @Override
    public String getReferenceKey() {
        String string = Scrollbar.$(";U`O-N+Y kO");
        (5 >> 3)[this] = ē_0.getName();
        Object[] objectArray = new Object[5 >> 2];
        return String.format((String)objectArray, objectArray);
    }

    public float Ǩ() {
        return 1.0f;
    }

    public void method_25419() {
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        Ѩ ѩ = Ҡ.b();
        Ӳ.ӣ(3 >> 2);
        class_310 class_3102 = Globals.mc;
        class_310.method_1507((class_437)this.Ȑ);
        Object var7_1 = null;
        this.Ȑ = var7_1;
    }

    /*
     * Exception decompiling
     */
    public boolean method_25402(class_11909 var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55 : ALOAD - null : trying to set 6 previously set to 7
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

    public boolean method_25421() {
        int n = ē_0.Ғ();
        if (this.Ȑ != null) {
            class_437 class_4372 = this.Ȑ;
            return class_437.method_25421();
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    public void method_25410(int var1, int var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27 : ALOAD_2 - null : trying to set 0 previously set to 1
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

    /*
     * Exception decompiling
     */
    public void method_25394(class_332 var1, int var2, int var3, float var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl57 : ALOAD - null : trying to set 0 previously set to 2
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

    public void ʰ(class_437 class_4372) {
        int n = ē_0.Ғ();
        ē_0 ē_02 = ē_03;
        ē_0 ē_03 = class_4372;
        class_4372 = ē_02;
        if (ē_03 instanceof ē_0) {
            ē_03 = ē_03.Ȑ;
        }
        ē_0 ē_04 = ē_03;
        ((ē_0)class_4372).Ȑ = ē_04;
    }

    public ē_0(String object) {
        ē_0 ē_02 = object2;
        Object object2 = object;
        object = ē_02;
        ((ē_0)object)((String)object2, null);
    }

    /*
     * Exception decompiling
     */
    public void method_25393() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl21 : ALOAD_0 - null : trying to set 0 previously set to 1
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

    public boolean method_25403(class_11909 object, double d2, double d3) {
        ē_0 ē_02 = ē_03;
        ē_0 ē_03 = object;
        object = ē_02;
        return super.method_25403((class_11909)ē_03, d2, d3);
    }

    public IGraphic Ƚ() {
        return this.ķ;
    }

    public void method_25420(class_332 class_3322, int n, int n2, float f) {
        float f2 = f;
        ē_0 ē_02 = this;
    }

    public boolean method_25406(class_11909 object) {
        ē_0 ē_02 = ē_03;
        ē_0 ē_03 = object;
        object = ē_02;
        return super.method_25406((class_11909)ē_03);
    }

    public static void Ψ(int n) {
        ҙ = n;
    }

    public static int Ғ() {
        return ҙ;
    }

    public static int ϵ() {
        int n = ē_0.Ғ();
        if (n == 0) {
            return 66;
        }
        return 0;
    }

    static {
        if (ē_0.ϵ() == 0) {
            ē_0.Ψ(59);
        }
    }

    private static class_151 b(class_151 class_1512) {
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

