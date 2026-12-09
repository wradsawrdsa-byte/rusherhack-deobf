/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.command;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.core.interfaces.INamed;

public final class CommandData
implements INamed {
    private final String[] կ;
    private final List<CommandData$MethodData> ʁ;
    private CommandData ϖ;
    private final List<CommandData> ĵ;
    private final AbstractCommand ձ;
    private final String ȩ;

    public List<CommandData> getSubCommands() {
        return this.ĵ;
    }

    @Override
    public String getName() {
        return this.ȩ;
    }

    public CommandData(AbstractCommand iNamed) {
        CommandData commandData = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = commandData;
        INamed iNamed3 = iNamed2;
        super((AbstractCommand)iNamed3, ((AbstractCommand)iNamed2).getName().toLowerCase(), ((AbstractCommand)iNamed3).getAliases());
    }

    public List<CommandData$MethodData> getMethods() {
        return this.ʁ;
    }

    public void addMethod(Method method, List<CommandData$ArgumentData> object) {
        CommandData commandData = object2;
        Object object2 = object;
        Object object3 = object = commandData;
        Object object4 = object3;
        List<CommandData$MethodData> list = ((CommandData)object3).ʁ;
        List.add(new CommandData$MethodData(method, (List<CommandData$ArgumentData>)object2));
        List<CommandData$MethodData> list2 = ((CommandData)((Object)list)).ʁ;
        List.sort(Comparator.comparingInt(commandData$MethodData -> {
            List<CommandData$ArgumentData> list = commandData$MethodData.Ͽ;
            return List.size();
        }));
    }

    @Override
    public String[] getAliases() {
        return this.կ;
    }

    /*
     * Exception decompiling
     */
    public CommandData findSubCommand(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : ILOAD - null : trying to set 6 previously set to 5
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

    public void setParent(CommandData commandData) {
        CommandData commandData2;
        CommandData commandData3 = commandData4;
        CommandData commandData4 = commandData;
        commandData = commandData3;
        commandData.ϖ = commandData2 = commandData4;
    }

    public AbstractCommand getCommand() {
        return this.ձ;
    }

    public CommandData(AbstractCommand abstractCommand, String string, String ... stringArray) {
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        String[] stringArray4 = stringArray;
        stringArray.ʁ = new ArrayList<CommandData$MethodData>();
        Object var10_4 = null;
        ((CommandData)stringArray).ϖ = var10_4;
        String[] stringArray5 = stringArray;
        stringArray.ĵ = new ArrayList<CommandData>();
        stringArray.ձ = abstractCommand;
        stringArray.ȩ = string;
        stringArray.կ = stringArray3;
    }

    public CommandData getParent() {
        return this.ϖ;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

