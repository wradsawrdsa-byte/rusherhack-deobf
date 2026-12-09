/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.ICommandManager;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.core.command.dispatch.StringCommandDispatcher;
import org.rusherhack.core.command.processing.CommandProcessor;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.ILogger;

public class CommandManager
implements ICommandManager {
    public ICommandDispatcher<?> dispatcher;
    public final ILogger logger;
    private final Map<AbstractCommand, CommandData> Ͳ;
    public final CommandProcessor commandProcessor;

    public CommandManager(CommandProcessor commandProcessor, ICommandDispatcher<?> object, ILogger iLogger) {
        Object object2;
        CommandManager commandManager = object3;
        Object object3 = object;
        object = commandManager;
        object();
        Object object4 = object;
        ((CommandManager)object).Ͳ = new HashMap<AbstractCommand, CommandData>();
        ((CommandManager)object).logger = iLogger;
        if (object3 == null) {
            object3 = new StringCommandDispatcher((CommandManager)object);
        }
        ((CommandManager)object).commandProcessor = commandProcessor;
        ((CommandManager)object).dispatcher = object2 = object3;
    }

    public CommandManager(CommandProcessor commandProcessor, ILogger object) {
        CommandManager commandManager = object2;
        Object object2 = object;
        object = commandManager;
        ((CommandManager)object)(commandProcessor, null, (ILogger)object2);
    }

    public CommandManager(ILogger object) {
        CommandManager commandManager = object2;
        Object object2 = object;
        object = commandManager;
        ((CommandManager)object)(new CommandProcessor(), null, (ILogger)object2);
    }

    @Override
    public String getPrefix() {
        return "";
    }

    @Override
    public CommandProcessor getCommandProcessor() {
        return this.commandProcessor;
    }

    @Override
    public List<AbstractCommand> getFeatures() {
        ArrayList arrayList;
        CommandManager commandManager = this;
        ArrayList arrayList2 = arrayList;
        ((ArrayList)((Object)commandManager.Ͳ))(Map.keySet());
        Object object = this = arrayList;
        List.sort(Comparator.comparing(INamed::getName));
        return this;
    }

    public ILogger getLogger() {
        return this.logger;
    }

    /*
     * Exception decompiling
     */
    public CommandData createCommandData(AbstractCommand var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl18 : IFNULL - null : trying to set 4 previously set to 1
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

    @Override
    public ICommandDispatcher<?> getDispatcher() {
        return this.dispatcher;
    }

    @Override
    public void registerFeature(AbstractCommand abstractCommand) {
        CommandManager commandManager;
        CommandManager commandManager2 = commandManager = commandData;
        CommandManager commandManager3 = commandManager2;
        CommandData commandData = CommandManager.createCommandData(abstractCommand);
        Map<AbstractCommand, CommandData> map = commandManager2.Ͳ;
        Map.put(abstractCommand, commandData);
    }

    public CommandData getCommandData(AbstractCommand object) {
        CommandManager commandManager = object2;
        Object object2 = object;
        object = commandManager;
        Map<AbstractCommand, CommandData> map = ((CommandManager)object).Ͳ;
        return (CommandData)Map.get(object2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public Optional<AbstractCommand> getFeature(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32 : ILOAD - null : trying to set 7 previously set to 6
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
    public CommandData getCommandData(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33 : ILOAD - null : trying to set 8 previously set to 7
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

    private static Throwable a(Throwable throwable) {
        return throwable;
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

