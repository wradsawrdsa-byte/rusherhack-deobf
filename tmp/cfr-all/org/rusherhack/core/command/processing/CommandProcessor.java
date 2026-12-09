/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.processing;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.argument.parser.impl.BooleanArg;
import org.rusherhack.core.command.argument.parser.impl.ColorArg;
import org.rusherhack.core.command.argument.parser.impl.DoubleArg;
import org.rusherhack.core.command.argument.parser.impl.EnumArg;
import org.rusherhack.core.command.argument.parser.impl.IntegerArg;
import org.rusherhack.core.command.argument.parser.impl.StringArg;
import org.rusherhack.core.command.argument.parser.impl.StringCapturerArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.command.processing.ICommandProcessor;
import org.rusherhack.core.setting.Setting;

public final class CommandProcessor
implements ICommandProcessor {
    private final Map<Predicate<Class<?>>, IArg<?>> Ʋ;

    public CommandProcessor() {
        Setting[] settingArray = CommandProcessingSink.ճ();
        CommandProcessor commandProcessor = this;
        CommandProcessor commandProcessor2 = commandProcessor;
        Class<String> clazz = String.class;
        CommandProcessor commandProcessor3 = commandProcessor;
        CommandProcessor commandProcessor4 = commandProcessor;
        CommandProcessor commandProcessor5 = this;
        CommandProcessor commandProcessor6 = commandProcessor5;
        Class<Integer> clazz2 = Integer.class;
        CommandProcessor commandProcessor7 = commandProcessor5;
        CommandProcessor commandProcessor8 = this;
        CommandProcessor commandProcessor9 = this;
        commandProcessor8.Ʋ = new HashMap();
        BooleanArg booleanArg = new BooleanArg();
        CommandProcessor.addArgumentParser(Boolean.class, (IArg)booleanArg);
        BooleanArg booleanArg2 = new BooleanArg();
        CommandProcessor.addArgumentParser(Boolean.TYPE, (IArg)booleanArg2);
        DoubleArg doubleArg = new DoubleArg();
        CommandProcessor.addArgumentParser((Class)((Object)commandProcessor8), (IArg)doubleArg);
        DoubleArg doubleArg2 = new DoubleArg();
        CommandProcessor.addArgumentParser(Double.TYPE, (IArg)doubleArg2);
        IntegerArg integerArg = new IntegerArg();
        CommandProcessor.addArgumentParser((Class)((Object)commandProcessor8), (IArg)integerArg);
        IntegerArg integerArg2 = new IntegerArg();
        CommandProcessor.addArgumentParser(Integer.TYPE, (IArg)integerArg2);
        StringArg stringArg = new StringArg();
        CommandProcessor.addArgumentParser(Double.class, (IArg)stringArg);
        EnumArg enumArg = new EnumArg();
        CommandProcessor.addArgumentParser(Class::isEnum, (IArg)enumArg);
        CommandProcessor commandProcessor10 = commandProcessor5;
        CommandProcessor commandProcessor11 = this;
        Class<StringCapture> clazz3 = StringCapture.class;
        CommandProcessor commandProcessor12 = commandProcessor11;
        ColorArg colorArg = new ColorArg();
        CommandProcessor.addArgumentParser(Color.class, (IArg)colorArg);
        StringCapturerArg stringCapturerArg = new StringCapturerArg();
        CommandProcessor.addArgumentParser((Class)((Object)commandProcessor11), (IArg)stringCapturerArg);
        if (commandProcessor10 != null) {
            Setting.Ǭ(false);
        }
    }

    private static /* synthetic */ boolean lambda$addArgumentParser$0(Class clazz, Class clazz2) {
        Class clazz3 = clazz;
        clazz = clazz2;
        clazz2 = clazz3;
        return clazz.equals(clazz2);
    }

    @Override
    public void addArgumentParser(Predicate<Class<?>> predicate, IArg<?> object) {
        CommandProcessor commandProcessor = object2;
        Object object2 = object;
        object = commandProcessor;
        Map<Predicate<Class<?>>, IArg<?>> map = ((CommandProcessor)object).Ʋ;
        Map.put(predicate, object2);
    }

    @Override
    public void addArgumentParser(Class<?> clazz, IArg<?> object2) {
        CommandProcessor commandProcessor = object3;
        Object object3 = object2;
        object2 = commandProcessor;
        Map<Predicate<Class<?>>, IArg<?>> map = ((CommandProcessor)object2).Ʋ;
        Class<?> clazz2 = clazz;
        Map.put(object -> CommandProcessor.lambda$addArgumentParser$0(clazz2, (Class)object), object3);
    }

    /*
     * Exception decompiling
     */
    public CommandProcessingSink processCommand(CommandManager var1, String var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25 : INVOKESTATIC - null : trying to set 5 previously set to 2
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
    @Override
    public IArg<?> getArgumentParser(Class<?> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl20 : CHECKCAST - null : trying to set 8 previously set to 6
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
}

