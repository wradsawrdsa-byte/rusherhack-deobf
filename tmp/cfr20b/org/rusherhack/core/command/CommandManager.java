/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.rusherhack.core.command.AbstractCommand
 *  org.rusherhack.core.command.CommandData
 *  org.rusherhack.core.command.ICommandManager
 *  org.rusherhack.core.command.dispatch.ICommandDispatcher
 *  org.rusherhack.core.command.dispatch.StringCommandDispatcher
 *  org.rusherhack.core.command.processing.CommandProcessor
 *  org.rusherhack.core.interfaces.INamed
 *  org.rusherhack.core.logging.ILogger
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

    public CommandManager(CommandProcessor commandProcessor, ICommandDispatcher<?> stringCommandDispatcher, ILogger iLogger) {
        StringCommandDispatcher stringCommandDispatcher2;
        StringCommandDispatcher stringCommandDispatcher3 = stringCommandDispatcher4;
        StringCommandDispatcher stringCommandDispatcher4 = stringCommandDispatcher;
        stringCommandDispatcher = stringCommandDispatcher3;
        StringCommandDispatcher stringCommandDispatcher5 = stringCommandDispatcher;
        stringCommandDispatcher.Ͳ = new HashMap<AbstractCommand, CommandData>();
        stringCommandDispatcher.logger = iLogger;
        if (stringCommandDispatcher4 == null) {
            stringCommandDispatcher4 = new StringCommandDispatcher(stringCommandDispatcher);
        }
        stringCommandDispatcher.commandProcessor = commandProcessor;
        ((CommandManager)stringCommandDispatcher).dispatcher = stringCommandDispatcher2 = stringCommandDispatcher4;
    }

    public CommandManager(CommandProcessor commandProcessor, ILogger object) {
        CommandManager commandManager = commandManager2;
        CommandManager commandManager2 = object;
        object = commandManager;
        super(commandProcessor, null, (ILogger)commandManager2);
    }

    public CommandManager(ILogger object) {
        CommandManager commandManager = commandManager2;
        CommandManager commandManager2 = object;
        object = commandManager;
        super(new CommandProcessor(), null, (ILogger)commandManager2);
    }

    public String getPrefix() {
        return "";
    }

    public CommandProcessor getCommandProcessor() {
        return this.commandProcessor;
    }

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

    public ICommandDispatcher<?> getDispatcher() {
        return this.dispatcher;
    }

    public void registerFeature(AbstractCommand abstractCommand) {
        CommandManager commandManager;
        CommandManager commandManager2 = commandManager = commandManager4;
        CommandManager commandManager3 = commandManager2;
        CommandManager commandManager4 = CommandManager.createCommandData(abstractCommand);
        Map<AbstractCommand, CommandData> map = commandManager2.Ͳ;
        Map.put(abstractCommand, commandManager4);
    }

    public CommandData getCommandData(AbstractCommand object) {
        CommandManager commandManager = commandManager2;
        CommandManager commandManager2 = object;
        object = commandManager;
        Map<AbstractCommand, CommandData> map = ((CommandManager)object).Ͳ;
        return (CommandData)Map.get(commandManager2);
    }

    /*
     * Exception decompiling
     */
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
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

