/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.notification.type;

import net.minecraft.class_151;
import org.rusherhack.core.notification.NotificationType;

public abstract class Notification {
    private final String Ҝ;
    private final NotificationType ȶ;
    private final int Р;
    private static String Ѯ;

    public NotificationType getType() {
        return this.ȶ;
    }

    public Notification(String string, NotificationType notificationType, int n) {
        Notification notification;
        int n2 = n;
        Notification notification2 = notification = this;
        notification.Ҝ = string;
        notification2.ȶ = notificationType;
        notification2.Р = n2;
    }

    public Notification(String string, NotificationType object) {
        Notification notification = notificationType;
        NotificationType notificationType = object;
        object = notification;
        NotificationType notificationType2 = notificationType;
        super(string, notificationType2, notificationType2.getTypeID());
    }

    public int getID() {
        return this.Р;
    }

    public String getText() {
        return this.Ҝ;
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : IFLT - null : trying to set 4 previously set to 2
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

    public static void Ŏ(String string) {
        Ѯ = string;
    }

    public static String Ի() {
        return Ѯ;
    }

    static {
        if (Notification.Ի() == null) {
            Notification.Ŏ("gz0IO");
        }
    }

    private static class_151 d(class_151 class_1512) {
        return class_1512;
    }
}

