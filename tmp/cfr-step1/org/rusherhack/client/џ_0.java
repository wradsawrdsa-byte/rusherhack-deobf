/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  oshi.SystemInfo
 */
package org.rusherhack.client;

import java.io.File;
import java.nio.file.Path;
import java.util.Map;
import org.rusherhack.client.G;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.impl.Á;
import org.rusherhack.client.impl.û_0;
import org.rusherhack.client.impl.Ā;
import org.rusherhack.client.impl.Ŕ;
import org.rusherhack.client.impl.ƨ;
import org.rusherhack.client.impl.Ƽ;
import org.rusherhack.client.impl.ǘ_0;
import org.rusherhack.client.impl.Ǳ;
import org.rusherhack.client.impl.Ȝ;
import org.rusherhack.client.impl.ɠ_0;
import org.rusherhack.client.impl.ʁ;
import org.rusherhack.client.impl.ʫ;
import org.rusherhack.client.impl.Ω;
import org.rusherhack.client.impl.Ҡ;
import org.rusherhack.client.impl.Ӹ;
import org.rusherhack.client.impl.ԧ;
import org.rusherhack.client.impl.Է;
import org.rusherhack.client.Ĺ;
import org.rusherhack.client.ˤ;
import org.rusherhack.client.τ;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.logging.Logger;
import oshi.SystemInfo;

/*
 * Renamed from org.rusherhack.client.џ
 */
public final class џ_0 {
    public static final long ӣ;
    private final Á Ą;
    private static final File Ù;
    private final ʫ Ϭ;
    private final ɠ_0 Ξ;
    public static final boolean Ք;
    private final Ȝ ɖ;
    private final Ƽ Ѻ;
    private final ˤ Ě;
    private final JsonConfiguration У;
    public static final SystemInfo ą;
    private final Ҡ Р;
    private final Ā ý;
    private final Ӹ ո;
    public static џ_0 π;
    private final Ĺ Ȗ;
    private final û_0 ǿ;
    private final Ǳ ϼ;
    public static final boolean ծ;
    private final ԧ ҟ;
    public static final EventBus Վ;
    public static final boolean Ƴ;
    private final ʁ Ī;
    public static final File ˠ;
    private final Ŕ γ;
    private final Ω ԛ;
    private final ǘ_0 ք;
    private final Է w;
    private final ƨ Ï;
    public static final Path Č;
    public static final Logger Ԥ;
    private static final G č;
    private static final Map d;

    /*
     * Exception decompiling
     */
    public static void Ѫ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl19 : NEW - null : trying to set 0 previously set to 1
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

    public Է Ǿ() {
        return this.w;
    }

    public ɠ_0 ҁ() {
        return this.Ξ;
    }

    public Ȝ Ĥ() {
        return this.ɖ;
    }

    public ʁ Ū() {
        return this.Ī;
    }

    public ˤ İ() {
        return this.Ě;
    }

    public Ā ӡ() {
        return this.ý;
    }

    public ʫ Ֆ() {
        return this.Ϭ;
    }

    public Ӹ ü() {
        return this.ո;
    }

    public Ω ѐ() {
        return this.ԛ;
    }

    public Ŕ А() {
        return this.γ;
    }

    /*
     * Exception decompiling
     */
    private џ_0() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl158 : ILOAD - null : trying to set 15 previously set to 14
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

    public ԧ Ü() {
        return this.ҟ;
    }

    public Ǳ ę() {
        return this.ϼ;
    }

    public Ĺ ȴ() {
        return this.Ȗ;
    }

    public Ƽ Ӗ() {
        return this.Ѻ;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl209 : ILOAD - null : trying to set 0 previously set to 7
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

    public void a() {
        EventBus eventBus = Վ;
        Stage stage = Stage.POST;
        EventBus.post((Event)new EventQuit(EventQuit$Reason.GAME_QUIT), stage);
        int[] nArray = τ.Ș();
        Stage stage2 = Stage.ON;
        EventBus.post((Event)new EventRusherHack$Unload(), stage2);
        EventBus eventBus2 = Վ;
        û_0 û_02 = this.ǿ;
        û_0.save();
        EventBus eventBus3 = Վ;
        Stage stage3 = Stage.POST;
        EventBus.post((Event)new EventRusherHack$Unload(), stage3);
        EventBus eventBus4 = Վ;
        EventBus.clear();
        Logger logger = Ԥ;
        Logger.info(τ.ˤ("ghFuPo}|VvNArEmPy"));
    }

    public ƨ Ɣ() {
        return this.Ï;
    }

    public ǘ_0 ȟ() {
        return this.ք;
    }

    public Ҡ Է() {
        return this.Р;
    }

    public û_0 ʬ() {
        return this.ǿ;
    }

    /*
     * Exception decompiling
     */
    public void Ć() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl100 : GETSTATIC - null : trying to set 10 previously set to 11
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

