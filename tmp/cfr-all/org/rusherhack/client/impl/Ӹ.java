/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1299
 *  net.minecraft.class_151
 *  net.minecraft.class_1792
 *  net.minecraft.class_2248
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.impl;

import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.internal.EventCommand;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.impl.û_0;
import org.rusherhack.client.impl.Ė;
import org.rusherhack.client.impl.Ę;
import org.rusherhack.client.impl.ŭ;
import org.rusherhack.client.impl.Ų;
import org.rusherhack.client.impl.ƕ;
import org.rusherhack.client.impl.ƪ;
import org.rusherhack.client.impl.ǻ_0;
import org.rusherhack.client.impl.Ȝ;
import org.rusherhack.client.impl.ɮ;
import org.rusherhack.client.impl.ɿ;
import org.rusherhack.client.impl.Π;
import org.rusherhack.client.impl.ι_0;
import org.rusherhack.client.impl.ϝ;
import org.rusherhack.client.impl.Н;
import org.rusherhack.client.impl.ђ;
import org.rusherhack.client.impl.ѥ_0;
import org.rusherhack.client.impl.Ҥ;
import org.rusherhack.client.impl.Ӊ;
import org.rusherhack.client.impl.ӓ_0;
import org.rusherhack.client.impl.ԅ_0;
import org.rusherhack.client.τ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.ICommandSource;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.core.command.processing.CommandProcessor;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.Setting$ValueHolder;

public final class Ӹ
extends CommandManager
implements TextSerializable {
    public String ų;
    private final Н р;
    private final TextConfiguration Ѵ;
    private static final ӓ_0 ʋ;
    private static int[] у;
    private static final Map f;

    @Subscribe(priority=-9999)
    private void ӌ(EventCommand object) {
        Ӹ ӹ = object2;
        Object object2 = object;
        object = ӹ;
        Object object3 = object2;
        ӓ_0 ӓ_02 = ʋ;
        ICommandDispatcher<?> iCommandDispatcher = ((CommandManager)object).dispatcher;
        Object object4 = object3;
        String string = EventCommand.getInput();
        EventCommand.setOutput((class_2561)ICommandDispatcher.execute((ICommandSource)object3, string));
    }

    public String Ƌ() {
        Ӹ ӹ = this;
        return Ӹ.getPrefix();
    }

    @Override
    public boolean deserialize(Object object) {
        Ӹ ӹ = object2;
        Object object2 = object;
        Object object3 = object = ӹ;
        return Ӹ.ą((String)object2);
    }

    @Override
    public void registerFeature(AbstractCommand object) {
        Ӹ ӹ = object2;
        Object object2 = object;
        object = ӹ;
        super.registerFeature((AbstractCommand)object2);
        џ_0 џ_02 = џ_0.π;
        Ȝ ȝ = џ_0.Ĥ();
        Ȝ.register((IReferenceable)object2);
    }

    public void ɽ(String object) {
        Ӹ ӹ = object2;
        Object object2 = object;
        Object object3 = object = ӹ;
        boolean bl = Ӹ.ą((String)object2);
        џ_0 џ_02 = џ_0.π;
        џ_0.ʬ();
        û_0.saveConfig(((Ӹ)object).Ѵ);
    }

    @Override
    public Object serialize() {
        Ӹ ӹ = this;
        return Ӹ.Ƌ();
    }

    public boolean ą(String object) {
        String string;
        Object object2;
        Ӹ ӹ = object3;
        Object object3 = object;
        object = ӹ;
        int n = 3 >> 1;
        ((Ӹ)object).ų = object2 = object3;
        ((Ӹ)object).ų = string = Ӹ.getPrefix();
        return (boolean)object;
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        int[] nArray = Ӹ.ś();
        boolean bl2 = bl;
        Ӹ ӹ = this;
        if (!bl2) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    static {
        f = new HashMap(13);
        Ӹ.ʒ(null);
        ʋ = new ӓ_0();
    }

    private void ƥ() {
        Ӹ ӹ = this;
        Ӹ ӹ2 = ӹ;
        Ӹ ӹ3 = ӹ;
        Ӹ ӹ4 = ӹ;
        Ӹ ӹ5 = ӹ;
        Ӹ ӹ6 = ӹ;
        Ӹ ӹ7 = ӹ;
        Ӹ ӹ8 = ӹ;
        Ӹ ӹ9 = ӹ;
        Ӹ ӹ10 = ӹ;
        Ӹ ӹ11 = ӹ;
        Ӹ ӹ12 = ӹ;
        Ӹ ӹ13 = ӹ;
        Ӹ ӹ14 = ӹ;
        Ӹ ӹ15 = ӹ;
        Ӹ ӹ16 = ӹ;
        CommandProcessor commandProcessor = ((CommandManager)ӹ).commandProcessor;
        ι_0 ι_02 = new ι_0();
        CommandProcessor.addArgumentParser(IFeature.class, (IArg)ι_02);
        CommandProcessor commandProcessor2 = ((CommandManager)((Object)commandProcessor)).commandProcessor;
        Ę ę2 = new Ę();
        CommandProcessor.addArgumentParser(Font.class, (IArg)ę2);
        CommandProcessor commandProcessor3 = ((CommandManager)((Object)commandProcessor2)).commandProcessor;
        ϝ ϝ2 = new ϝ();
        CommandProcessor.addArgumentParser(IKey.class, (IArg)ϝ2);
        CommandProcessor commandProcessor4 = ((CommandManager)((Object)commandProcessor3)).commandProcessor;
        Ӊ ӊ = new Ӊ();
        CommandProcessor.addArgumentParser(Setting.class, (IArg)ӊ);
        CommandProcessor commandProcessor5 = ((CommandManager)((Object)commandProcessor4)).commandProcessor;
        ƕ ƕ2 = new ƕ();
        CommandProcessor.addArgumentParser(Setting$ValueHolder.class, (IArg)ƕ2);
        CommandProcessor commandProcessor6 = ((CommandManager)((Object)commandProcessor5)).commandProcessor;
        Ė ė = new Ė();
        CommandProcessor.addArgumentParser(PlayerReference.class, (IArg)ė);
        CommandProcessor commandProcessor7 = ((CommandManager)((Object)commandProcessor6)).commandProcessor;
        Π π2 = new Π();
        CommandProcessor.addArgumentParser(class_1299.class, (IArg)π2);
        CommandProcessor commandProcessor8 = ((CommandManager)((Object)commandProcessor7)).commandProcessor;
        ɮ ɮ2 = new ɮ();
        CommandProcessor.addArgumentParser(class_2248.class, (IArg)ɮ2);
        CommandProcessor commandProcessor9 = ((CommandManager)((Object)commandProcessor8)).commandProcessor;
        Ų ų = new Ų();
        CommandProcessor.addArgumentParser(BlockReference.class, (IArg)ų);
        CommandProcessor commandProcessor10 = ((CommandManager)((Object)commandProcessor9)).commandProcessor;
        ԅ_0 ԅ_02 = new ԅ_0();
        CommandProcessor.addArgumentParser(class_1792.class, (IArg)ԅ_02);
        CommandProcessor commandProcessor11 = ((CommandManager)((Object)commandProcessor10)).commandProcessor;
        ђ ђ2 = new ђ();
        CommandProcessor.addArgumentParser(ItemReference.class, (IArg)ђ2);
        CommandProcessor commandProcessor12 = ((CommandManager)((Object)commandProcessor11)).commandProcessor;
        ɿ ɿ2 = new ɿ();
        CommandProcessor.addArgumentParser(EnchantReference.class, (IArg)ɿ2);
        CommandProcessor commandProcessor13 = ((CommandManager)((Object)commandProcessor12)).commandProcessor;
        ƪ ƪ2 = new ƪ();
        CommandProcessor.addArgumentParser(ǻ_0.class, (IArg)ƪ2);
        CommandProcessor commandProcessor14 = ((CommandManager)((Object)commandProcessor13)).commandProcessor;
        Ҥ ҥ = new Ҥ();
        CommandProcessor.addArgumentParser(Waypoint.class, (IArg)ҥ);
        CommandProcessor commandProcessor15 = ((CommandManager)((Object)commandProcessor14)).commandProcessor;
        ѥ_0 ѥ_02 = new ѥ_0();
        CommandProcessor.addArgumentParser(IModule.class, (IArg)ѥ_02);
        CommandProcessor commandProcessor16 = ((CommandManager)((Object)commandProcessor15)).commandProcessor;
        ѥ_0 ѥ_03 = new ѥ_0();
        CommandProcessor.addArgumentParser(Module.class, (IArg)ѥ_03);
    }

    /*
     * Exception decompiling
     */
    public EventCommand ƴ(String var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl91 : ALOAD_0 - null : trying to set 8 previously set to 9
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

    public Ӹ() {
        String string;
        ŭ ŭ2;
        Ӹ ӹ = this;
        Ӹ ӹ2 = ӹ;
        Ӹ ӹ3 = ӹ;
        Ӹ ӹ4 = this;
        super(RusherHackAPI.createLogger(τ.ˤ("vrXpTsQn")));
        this.Ѵ = TextConfiguration.createConfiguration(SubscriberBase.$("+(%*)),85-!!?"));
        Ӹ ӹ5 = this;
        ((CommandManager)this).dispatcher = ŭ2 = new ŭ(this);
        ӹ.ų = string = "*";
        Ӹ.ƥ();
        Ӹ.ԉ();
        џ_0 џ_02 = џ_0.π;
        û_0 û_02 = џ_0.ʬ();
        Ӹ ӹ6 = this;
        û_0.registerConfig(this.Ѵ, ӹ6);
        Ӹ ӹ7 = this;
        ((Ӹ)((Object)û_02)).р = new Н(this);
        EventBus eventBus = џ_0.Վ;
        EventBus.subscribe(this);
    }

    public Н ӎ() {
        return this.р;
    }

    /*
     * Exception decompiling
     */
    private void ԉ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl301 : ALOAD_0 - null : trying to set 30 previously set to 31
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
    public String getPrefix() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : ARETURN - null : trying to set 1 previously set to 2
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

    public static void ʒ(int[] nArray) {
        у = nArray;
    }

    public static int[] ś() {
        return у;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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

