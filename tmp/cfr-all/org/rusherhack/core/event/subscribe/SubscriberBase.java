/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.event.subscribe;

import net.minecraft.class_151;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;

public abstract class SubscriberBase {
    private final int ӵ;
    private final boolean ĕ;
    private Stage ĩ;
    private final EventListener Č;
    private final Object Ή;
    private final boolean Ƕ;
    private static Setting[] Z;

    public SubscriberBase(Object object, Subscribe object2) {
        Stage stage;
        Setting[] settingArray = SubscriberBase.ҭ();
        SubscriberBase subscriberBase = object3;
        Object object3 = object2;
        object2 = subscriberBase;
        object2();
        ((SubscriberBase)object2).Ή = object;
        if (((SubscriberBase)object2).Ή instanceof EventListener) {
            ((SubscriberBase)object2).Č = (EventListener)object;
            v1 = object2;
            ((SubscriberBase)object2).Ƕ = 3 & 5;
        } else {
            v1 = object2;
            Object object4 = object2;
            ((SubscriberBase)object4).Č = null;
            ((SubscriberBase)object4).Ƕ = 3 & 4;
        }
        ((SubscriberBase)object3).ӵ = Subscribe.priority();
        Object object5 = object3;
        Object object6 = object2;
        ((SubscriberBase)object3).ĕ = Subscribe.ignoreCancelled();
        ((SubscriberBase)object2).ĩ = stage = Subscribe.stage();
    }

    /*
     * Exception decompiling
     */
    public boolean shouldInvoke(Event var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl67 : ALOAD - null : trying to set 2 previously set to 3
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

    public int getPriority() {
        return this.ӵ;
    }

    public Object getClassObject() {
        return this.Ή;
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49 : IFLT - null : trying to set 4 previously set to 2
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

    public abstract void invoke(Event var1);

    public boolean shouldIgnoreCancelledEvents() {
        return this.ĕ;
    }

    public static void ư(Setting[] settingArray) {
        Z = settingArray;
    }

    public static Setting[] ҭ() {
        return Z;
    }

    static {
        if (SubscriberBase.ҭ() != null) {
            SubscriberBase.ư(new Setting[2]);
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

