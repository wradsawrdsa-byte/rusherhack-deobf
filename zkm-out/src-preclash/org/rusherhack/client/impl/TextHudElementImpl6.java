/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.ConfigManagerImpl;
import org.rusherhack.client.impl.Module_DF8A46;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class TextHudElementImpl6
extends TextHudElement {
    private final EnumSetting<ConfigManagerImpl> C_0258;
    private static final Timer Rusherhack$30;
    private static final Map p;

    private String ArgImpl13(long l) {
        int n;
        String[] stringArray = Module_DF8A46.Module_82D0B9();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long l2 = TimeUnit.toHours(l);
        long l3 = l;
        l = (long)(TimeUnit.HOURS - TimeUnit.toMillis(l2));
        long l4 = l3;
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        long l5 = TimeUnit.toMinutes(l);
        Object object = l;
        l = (long)(TimeUnit.MINUTES - TimeUnit.toMillis(l5));
        TimeUnit timeUnit3 = TimeUnit.MILLISECONDS;
        l = TimeUnit.toSeconds(l);
        EnumSetting<ConfigManagerImpl> enumSetting = this.C_0258;
        ConfigManagerImpl ConfigManagerImpl = (ConfigManagerImpl)((Object)Setting.getValue());
        switch (ConfigManagerImpl.ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                Object[] objectArray = new Object[3];
                objectArray[3 >> 2] = l2;
                objectArray[2 ^ 3] = l5;
                objectArray[2] = l;
                Object[] objectArray2 = objectArray;
                return String.format(EnchantReference.$("r&gpUxr&"), objectArray2);
            }
            case 0: 
        }
        String string = "`pe|*a7gi4`pey,z0` gi4`peg w*z!g";
        block4: while (true) {
            n = 0;
            do {
                if (n != 0) continue block4;
                string = ElementBase.$(string);
                n = 3;
            } while (l4 != null);
            break;
        }
        Object[] objectArray = new Object[n];
        objectArray[2 & 5] = l2;
        objectArray[4 ^ 5] = l5;
        objectArray[2] = l;
        Object[] objectArray3 = objectArray;
        return String.format(string, objectArray3);
    }

    public TextHudElementImpl6() {
        TextHudElementImpl6 local_01150032 = this;
        int n = 3 & 5;
        TextHudElementImpl6 local_01150033 = local_01150032;
        super(ElementBase.$("\nz)}+q}(q"), (3 ^ 3) != 0);
        TextHudElementImpl6 local_01150034 = this;
        local_01150034.C_0258 = new EnumSetting<ConfigManagerImpl>(EnchantReference.$("w-C/P6"), ConfigManagerImpl.LONG);
        HudElement.setDescription(ElementBase.$("| 41}(qe`-qed)u<q74-u64'q zex*s\"q!4,z1{e`-qeg f3q74,ze`-}646q6g,{+:eA6q#a)4#{74!q1q7y,z,z\"4-{24(a&|e`,y 4<{04-u3qex r14*z)}+qev r*f 4wvw`e,w.gem*a"));
        Setting[] settingArray = new Setting[local_01150032];
        settingArray[2 & 5] = this.C_0258;
        IFeatureConfigurable.registerSettings(settingArray);
    }

    static {
        p = new HashMap(13);
        Rusherhack$30 = new Timer();
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Rusherhack$57(EventPacket$Receive var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl41 : RETURN - null : trying to set 4 previously set to 5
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
    @Subscribe(stage=Stage.PRE)
    private void URLClassLoaderImpl(EventLoadWorld var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl15 : RETURN - null : trying to set 0 previously set to 1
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
    public String getText() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl16 : LDC - null : trying to set 1 previously set to 3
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

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static String e(byte[] byArray) {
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

