/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.command.exceptions;

import net.minecraft.class_151;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;

public class CommandException
extends Exception {
    private CommandProcessingSink Ͳ;
    private static Setting[] Ƒ;

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40 : IFLT - null : trying to set 4 previously set to 2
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

    public void setContext(CommandProcessingSink object) {
        Object object2;
        CommandException commandException = object3;
        Object object3 = object;
        object = commandException;
        ((CommandException)object).Ͳ = object2 = object3;
    }

    public CommandException(String string, CommandProcessingSink object) {
        Object object2;
        CommandException commandException = object3;
        Object object3 = object;
        Object object4 = object = commandException;
        ((Exception)object)(string);
        Object var10_3 = null;
        ((CommandException)object4).Ͳ = var10_3;
        ((CommandException)object4).Ͳ = object2 = object3;
        Setting[] settingArray = CommandException.Ǆ();
    }

    public CommandException(String object) {
        CommandException commandException = object2;
        Object object2 = object;
        object = commandException;
        ((Exception)object)((String)object2);
        Object var8_2 = null;
        ((CommandException)object).Ͳ = var8_2;
    }

    public boolean shouldPrintSyntax() {
        return 5 >> 3;
    }

    public CommandProcessingSink getContext() {
        return this.Ͳ;
    }

    public CommandException(String string, CommandProcessingSink commandProcessingSink, Throwable throwable) {
        CommandProcessingSink commandProcessingSink2;
        CommandException commandException = throwable2;
        Throwable throwable2 = throwable;
        throwable = commandException;
        Setting[] settingArray = CommandException.Ǆ();
        Throwable throwable3 = throwable;
        super(string, throwable2);
        Object var11_4 = null;
        ((CommandException)throwable3).Ͳ = var11_4;
        ((CommandException)throwable3).Ͳ = commandProcessingSink2 = commandProcessingSink;
        Setting[] settingArray2 = settingArray;
    }

    public CommandException(String string, Throwable throwable) {
        CommandException commandException = throwable2;
        Throwable throwable2 = throwable;
        throwable = commandException;
        super(string, throwable2);
        Object var9_3 = null;
        ((CommandException)throwable).Ͳ = var9_3;
    }

    public static void t(Setting[] settingArray) {
        Ƒ = settingArray;
    }

    public static Setting[] Ǆ() {
        return Ƒ;
    }

    static {
        if (CommandException.Ǆ() == null) {
            CommandException.t(new Setting[5]);
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

